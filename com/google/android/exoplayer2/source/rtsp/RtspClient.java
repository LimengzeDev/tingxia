package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableList.Builder;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;

final class RtspClient implements Closeable {
   private static final long DEFAULT_RTSP_KEEP_ALIVE_INTERVAL_MS = 30000L;
   public static final int RTSP_STATE_INIT = 0;
   public static final int RTSP_STATE_PLAYING = 2;
   public static final int RTSP_STATE_READY = 1;
   public static final int RTSP_STATE_UNINITIALIZED = -1;
   private static final String TAG = "RtspClient";
   private final boolean debugLoggingEnabled;
   private boolean hasPendingPauseRequest;
   private boolean hasUpdatedTimelineAndTracks;
   private RtspClient.KeepAliveMonitor keepAliveMonitor;
   private RtspMessageChannel messageChannel;
   private final RtspClient.MessageSender messageSender;
   private final SparseArray<RtspRequest> pendingRequests;
   private long pendingSeekPositionUs;
   private final ArrayDeque<RtspMediaPeriod.RtpLoadInfo> pendingSetupRtpLoadInfos;
   private final RtspClient.PlaybackEventListener playbackEventListener;
   private boolean receivedAuthorizationRequest;
   private RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo;
   private RtspAuthenticationInfo rtspAuthenticationInfo;
   private int rtspState;
   private String sessionId;
   private final RtspClient.SessionInfoListener sessionInfoListener;
   private final SocketFactory socketFactory;
   private Uri uri;
   private final String userAgent;

   public RtspClient(RtspClient.SessionInfoListener var1, RtspClient.PlaybackEventListener var2, String var3, Uri var4, SocketFactory var5, boolean var6) {
      this.sessionInfoListener = var1;
      this.playbackEventListener = var2;
      this.userAgent = var3;
      this.socketFactory = var5;
      this.debugLoggingEnabled = var6;
      this.pendingSetupRtpLoadInfos = new ArrayDeque<>();
      this.pendingRequests = new SparseArray();
      this.messageSender = new RtspClient.MessageSender(this);
      this.uri = RtspMessageUtil.removeUserInfo(var4);
      this.messageChannel = new RtspMessageChannel(new RtspClient.MessageListener(this));
      this.rtspAuthUserInfo = RtspMessageUtil.parseUserInfo(var4);
      this.pendingSeekPositionUs = -9223372036854775807L;
      this.rtspState = -1;
   }

   private static ImmutableList<RtspMediaTrack> buildTrackList(SessionDescription var0, Uri var1) {
      Builder var3 = new Builder();

      for (int var2 = 0; var2 < var0.mediaDescriptionList.size(); var2++) {
         MediaDescription var4 = (MediaDescription)var0.mediaDescriptionList.get(var2);
         if (RtpPayloadFormat.isFormatSupported(var4)) {
            var3.add(new RtspMediaTrack(var4, var1));
         }
      }

      return var3.build();
   }

   private void continueSetupRtspTrack() {
      RtspMediaPeriod.RtpLoadInfo var1 = this.pendingSetupRtpLoadInfos.pollFirst();
      if (var1 == null) {
         this.playbackEventListener.onRtspSetupCompleted();
      } else {
         this.messageSender.sendSetupRequest(var1.getTrackUri(), var1.getTransport(), this.sessionId);
      }
   }

   private void dispatchRtspError(Throwable var1) {
      RtspMediaSource.RtspPlaybackException var2;
      if (var1 instanceof RtspMediaSource.RtspPlaybackException) {
         var2 = (RtspMediaSource.RtspPlaybackException)var1;
      } else {
         var2 = new RtspMediaSource.RtspPlaybackException(var1);
      }

      if (this.hasUpdatedTimelineAndTracks) {
         this.playbackEventListener.onPlaybackError(var2);
      } else {
         this.sessionInfoListener.onSessionTimelineRequestFailed(Strings.nullToEmpty(var1.getMessage()), var1);
      }
   }

   private Socket getSocket(Uri var1) throws IOException {
      boolean var3;
      if (var1.getHost() != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      int var2;
      if (var1.getPort() > 0) {
         var2 = var1.getPort();
      } else {
         var2 = 554;
      }

      return this.socketFactory.createSocket((String)Assertions.checkNotNull(var1.getHost()), var2);
   }

   private void maybeLogMessage(List<String> var1) {
      if (this.debugLoggingEnabled) {
         Log.d("RtspClient", Joiner.on("\n").join(var1));
      }
   }

   private static boolean serverSupportsDescribe(List<Integer> var0) {
      boolean var1;
      if (!var0.isEmpty() && !var0.contains(2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void close() throws IOException {
      RtspClient.KeepAliveMonitor var1 = this.keepAliveMonitor;
      if (var1 != null) {
         var1.close();
         this.keepAliveMonitor = null;
         this.messageSender.sendTeardownRequest(this.uri, (String)Assertions.checkNotNull(this.sessionId));
      }

      this.messageChannel.close();
   }

   public int getState() {
      return this.rtspState;
   }

   public void registerInterleavedDataChannel(int var1, RtspMessageChannel.InterleavedBinaryDataListener var2) {
      this.messageChannel.registerInterleavedBinaryDataListener(var1, var2);
   }

   public void retryWithRtpTcp() {
      try {
         this.close();
         RtspClient.MessageListener var2 = new RtspClient.MessageListener(this);
         RtspMessageChannel var1 = new RtspMessageChannel(var2);
         this.messageChannel = var1;
         var1.open(this.getSocket(this.uri));
         this.sessionId = null;
         this.receivedAuthorizationRequest = false;
         this.rtspAuthenticationInfo = null;
      } catch (IOException var3) {
         this.playbackEventListener.onPlaybackError(new RtspMediaSource.RtspPlaybackException(var3));
      }
   }

   public void seekToUs(long var1) {
      if (this.rtspState == 2 && !this.hasPendingPauseRequest) {
         this.messageSender.sendPauseRequest(this.uri, (String)Assertions.checkNotNull(this.sessionId));
      }

      this.pendingSeekPositionUs = var1;
   }

   public void setupSelectedTracks(List<RtspMediaPeriod.RtpLoadInfo> var1) {
      this.pendingSetupRtpLoadInfos.addAll(var1);
      this.continueSetupRtspTrack();
   }

   public void start() throws IOException {
      try {
         this.messageChannel.open(this.getSocket(this.uri));
      } catch (IOException var2) {
         Util.closeQuietly(this.messageChannel);
         throw var2;
      }

      this.messageSender.sendOptionsRequest(this.uri, this.sessionId);
   }

   public void startPlayback(long var1) {
      this.messageSender.sendPlayRequest(this.uri, var1, (String)Assertions.checkNotNull(this.sessionId));
   }

   private final class KeepAliveMonitor implements Runnable, Closeable {
      private final long intervalMs;
      private boolean isStarted;
      private final Handler keepAliveHandler;
      final RtspClient this$0;

      public KeepAliveMonitor(RtspClient var1, long var2) {
         this.this$0 = var1;
         this.intervalMs = var2;
         this.keepAliveHandler = Util.createHandlerForCurrentLooper();
      }

      @Override
      public void close() {
         this.isStarted = false;
         this.keepAliveHandler.removeCallbacks(this);
      }

      @Override
      public void run() {
         this.this$0.messageSender.sendOptionsRequest(this.this$0.uri, this.this$0.sessionId);
         this.keepAliveHandler.postDelayed(this, this.intervalMs);
      }

      public void start() {
         if (!this.isStarted) {
            this.isStarted = true;
            this.keepAliveHandler.postDelayed(this, this.intervalMs);
         }
      }
   }

   private final class MessageListener implements RtspMessageChannel.MessageListener {
      private final Handler messageHandler;
      final RtspClient this$0;

      public MessageListener(RtspClient var1) {
         this.this$0 = var1;
         this.messageHandler = Util.createHandlerForCurrentLooper();
      }

      private void handleRtspMessage(List<String> var1) {
         this.this$0.maybeLogMessage(var1);
         if (RtspMessageUtil.isRtspResponse(var1)) {
            this.handleRtspResponse(var1);
         } else {
            this.handleRtspRequest(var1);
         }
      }

      private void handleRtspRequest(List<String> var1) {
         this.this$0
            .messageSender
            .sendMethodNotAllowedResponse(Integer.parseInt((String)Assertions.checkNotNull(RtspMessageUtil.parseRequest(var1).headers.get("CSeq"))));
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private void handleRtspResponse(List<String> var1) {
         RtspResponse var6 = RtspMessageUtil.parseResponse(var1);
         int var2 = Integer.parseInt((String)Assertions.checkNotNull(var6.headers.get("CSeq")));
         RtspRequest var35 = (RtspRequest)this.this$0.pendingRequests.get(var2);
         if (var35 != null) {
            this.this$0.pendingRequests.remove(var2);
            int var3 = var35.method;

            ParserException var10000;
            label223: {
               int var4;
               try {
                  var4 = var6.status;
               } catch (ParserException var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label223;
               }

               label220:
               if (var4 != 200) {
                  label240: {
                     var2 = 0;
                     if (var4 != 401) {
                        if (var4 == 301 || var4 == 302) {
                           try {
                              if (this.this$0.rtspState != -1) {
                                 this.this$0.rtspState = 0;
                              }
                           } catch (ParserException var18) {
                              var10000 = var18;
                              boolean var62 = false;
                              break label220;
                           }

                           try {
                              var38 = var6.headers.get("Location");
                           } catch (ParserException var17) {
                              var10000 = var17;
                              boolean var63 = false;
                              break label220;
                           }

                           if (var38 == null) {
                              try {
                                 this.this$0.sessionInfoListener.onSessionTimelineRequestFailed("Redirection without new location.", null);
                              } catch (ParserException var16) {
                                 var10000 = var16;
                                 boolean var64 = false;
                                 break label220;
                              }
                           } else {
                              try {
                                 Uri var39 = Uri.parse(var38);
                                 this.this$0.uri = RtspMessageUtil.removeUserInfo(var39);
                                 this.this$0.rtspAuthUserInfo = RtspMessageUtil.parseUserInfo(var39);
                                 this.this$0.messageSender.sendDescribeRequest(this.this$0.uri, this.this$0.sessionId);
                              } catch (ParserException var15) {
                                 var10000 = var15;
                                 boolean var65 = false;
                                 break label220;
                              }
                           }

                           try {
                              return;
                           } catch (ParserException var12) {
                              var10000 = var12;
                              boolean var66 = false;
                              break label220;
                           }
                        }
                     } else {
                        label239: {
                           try {
                              if (this.this$0.rtspAuthUserInfo == null || this.this$0.receivedAuthorizationRequest) {
                                 break label239;
                              }

                              var36 = var6.headers.values("WWW-Authenticate");
                              if (var36.isEmpty()) {
                                 break label240;
                              }
                           } catch (ParserException var20) {
                              var10000 = var20;
                              boolean var57 = false;
                              break label220;
                           }

                           while (true) {
                              try {
                                 if (var2 >= var36.size()) {
                                    break;
                                 }

                                 this.this$0.rtspAuthenticationInfo = RtspMessageUtil.parseWwwAuthenticateHeader((String)var36.get(var2));
                                 if (this.this$0.rtspAuthenticationInfo.authenticationMechanism == 2) {
                                    break;
                                 }
                              } catch (ParserException var19) {
                                 var10000 = var19;
                                 boolean var58 = false;
                                 break label220;
                              }

                              var2++;
                           }

                           try {
                              this.this$0.messageSender.retryLastRequest();
                              this.this$0.receivedAuthorizationRequest = true;
                              return;
                           } catch (ParserException var8) {
                              var10000 = var8;
                              boolean var59 = false;
                              break label220;
                           }
                        }
                     }

                     try {
                        RtspClient var7 = this.this$0;
                        String var5 = RtspMessageUtil.toMethodString(var3);
                        var3 = var6.status;
                        var2 = String.valueOf(var5).length();
                        StringBuilder var54 = new StringBuilder(var2 + 12);
                        var54.append(var5);
                        var54.append(" ");
                        var54.append(var3);
                        RtspMediaSource.RtspPlaybackException var37 = new RtspMediaSource.RtspPlaybackException(var54.toString());
                        var7.dispatchRtspError(var37);
                        return;
                     } catch (ParserException var10) {
                        var10000 = var10;
                        boolean var61 = false;
                        break label220;
                     }
                  }

                  try {
                     throw ParserException.createForMalformedManifest("Missing WWW-Authenticate header in a 401 response.", null);
                  } catch (ParserException var9) {
                     var10000 = var9;
                     boolean var60 = false;
                  }
               } else {
                  switch (var3) {
                     case 1:
                     case 3:
                     case 7:
                     case 8:
                     case 9:
                     case 11:
                     case 12:
                        return;
                     case 2:
                        try {
                           RtspDescribeResponse var47 = new RtspDescribeResponse(var6.status, SessionDescriptionParser.parse(var6.messageBody));
                           this.onDescribeResponseReceived(var47);
                           return;
                        } catch (ParserException var24) {
                           var10000 = var24;
                           boolean var82 = false;
                           break;
                        }
                     case 4:
                        try {
                           RtspOptionsResponse var45 = new RtspOptionsResponse(var6.status, RtspMessageUtil.parsePublicHeader(var6.headers.get("Public")));
                           this.onOptionsResponseReceived(var45);
                           return;
                        } catch (ParserException var21) {
                           var10000 = var21;
                           boolean var81 = false;
                           break;
                        }
                     case 5:
                        try {
                           this.onPauseResponseReceived();
                           return;
                        } catch (ParserException var22) {
                           var10000 = var22;
                           boolean var80 = false;
                           break;
                        }
                     case 6:
                        try {
                           var42 = var6.headers.get("Range");
                        } catch (ParserException var33) {
                           var10000 = var33;
                           boolean var72 = false;
                           break;
                        }

                        RtspSessionTiming var53;
                        if (var42 == null) {
                           try {
                              var53 = RtspSessionTiming.DEFAULT;
                           } catch (ParserException var32) {
                              var10000 = var32;
                              boolean var73 = false;
                              break;
                           }
                        } else {
                           try {
                              var53 = RtspSessionTiming.parseTiming(var42);
                           } catch (ParserException var31) {
                              var10000 = var31;
                              boolean var74 = false;
                              break;
                           }
                        }

                        label236: {
                           label207: {
                              try {
                                 var43 = var6.headers.get("RTP-Info");
                              } catch (ParserException var30) {
                                 boolean var75 = false;
                                 break label207;
                              }

                              if (var43 == null) {
                                 try {
                                    var44 = ImmutableList.of();
                                    break label236;
                                 } catch (ParserException var28) {
                                    boolean var76 = false;
                                 }
                              } else {
                                 try {
                                    var44 = RtspTrackTiming.parseTrackTiming(var43, this.this$0.uri);
                                    break label236;
                                 } catch (ParserException var29) {
                                    boolean var77 = false;
                                 }
                              }
                           }

                           try {
                              var44 = ImmutableList.of();
                           } catch (ParserException var27) {
                              var10000 = var27;
                              boolean var78 = false;
                              break;
                           }
                        }

                        try {
                           RtspPlayResponse var56 = new RtspPlayResponse(var6.status, var53, var44);
                           this.onPlayResponseReceived(var56);
                           return;
                        } catch (ParserException var26) {
                           var10000 = var26;
                           boolean var79 = false;
                           break;
                        }
                     case 10:
                        String var51;
                        try {
                           var51 = var6.headers.get("Session");
                           var41 = var6.headers.get("Transport");
                        } catch (ParserException var25) {
                           var10000 = var25;
                           boolean var69 = false;
                           break;
                        }

                        if (var51 != null && var41 != null) {
                           try {
                              RtspMessageUtil.RtspSessionHeader var52 = RtspMessageUtil.parseSessionHeader(var51);
                              RtspSetupResponse var55 = new RtspSetupResponse(var6.status, var52, var41);
                              this.onSetupResponseReceived(var55);
                              return;
                           } catch (ParserException var23) {
                              var10000 = var23;
                              boolean var71 = false;
                           }
                        } else {
                           try {
                              throw ParserException.createForMalformedManifest("Missing mandatory session or transport header", null);
                           } catch (ParserException var11) {
                              var10000 = var11;
                              boolean var70 = false;
                           }
                        }
                        break;
                     default:
                        label233: {
                           try {
                              var40 = new IllegalStateException;
                           } catch (ParserException var14) {
                              var10000 = var14;
                              boolean var67 = false;
                              break label233;
                           }

                           try {
                              var40./* $VF: Unable to resugar constructor */<init>();
                              throw var40;
                           } catch (ParserException var13) {
                              var10000 = var13;
                              boolean var68 = false;
                           }
                        }
                  }
               }
            }

            ParserException var46 = var10000;
            this.this$0.dispatchRtspError(new RtspMediaSource.RtspPlaybackException(var46));
         }
      }

      private void onDescribeResponseReceived(RtspDescribeResponse var1) {
         RtspSessionTiming var2 = RtspSessionTiming.DEFAULT;
         String var3 = (String)var1.sessionDescription.attributes.get("range");
         if (var3 != null) {
            try {
               var2 = RtspSessionTiming.parseTiming(var3);
            } catch (ParserException var4) {
               this.this$0.sessionInfoListener.onSessionTimelineRequestFailed("SDP format error.", var4);
               return;
            }
         }

         ImmutableList var5 = RtspClient.buildTrackList(var1.sessionDescription, this.this$0.uri);
         if (var5.isEmpty()) {
            this.this$0.sessionInfoListener.onSessionTimelineRequestFailed("No playable track.", null);
         } else {
            this.this$0.sessionInfoListener.onSessionTimelineUpdated(var2, var5);
            this.this$0.hasUpdatedTimelineAndTracks = true;
         }
      }

      private void onOptionsResponseReceived(RtspOptionsResponse var1) {
         if (this.this$0.keepAliveMonitor == null) {
            if (RtspClient.serverSupportsDescribe(var1.supportedMethods)) {
               this.this$0.messageSender.sendDescribeRequest(this.this$0.uri, this.this$0.sessionId);
            } else {
               this.this$0.sessionInfoListener.onSessionTimelineRequestFailed("DESCRIBE not supported.", null);
            }
         }
      }

      private void onPauseResponseReceived() {
         boolean var1;
         if (this.this$0.rtspState == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         Assertions.checkState(var1);
         this.this$0.rtspState = 1;
         this.this$0.hasPendingPauseRequest = false;
         if (this.this$0.pendingSeekPositionUs != -9223372036854775807L) {
            RtspClient var2 = this.this$0;
            var2.startPlayback(Util.usToMs(var2.pendingSeekPositionUs));
         }
      }

      private void onPlayResponseReceived(RtspPlayResponse var1) {
         int var2 = this.this$0.rtspState;
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         Assertions.checkState(var3);
         this.this$0.rtspState = 2;
         if (this.this$0.keepAliveMonitor == null) {
            RtspClient var4 = this.this$0;
            var4.keepAliveMonitor = var4.new KeepAliveMonitor(var4, 30000L);
            this.this$0.keepAliveMonitor.start();
         }

         this.this$0.pendingSeekPositionUs = -9223372036854775807L;
         this.this$0.playbackEventListener.onPlaybackStarted(Util.msToUs(var1.sessionTiming.startTimeMs), var1.trackTimingList);
      }

      private void onSetupResponseReceived(RtspSetupResponse var1) {
         boolean var2;
         if (this.this$0.rtspState != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkState(var2);
         this.this$0.rtspState = 1;
         this.this$0.sessionId = var1.sessionHeader.sessionId;
         this.this$0.continueSetupRtspTrack();
      }

      @Override
      public void onRtspMessageReceived(List<String> var1) {
         this.messageHandler.post(new RtspClient$MessageListener$$ExternalSyntheticLambda0(this, var1));
      }
   }

   private final class MessageSender {
      private int cSeq;
      private RtspRequest lastRequest;
      final RtspClient this$0;

      private MessageSender(RtspClient var1) {
         this.this$0 = var1;
      }

      private RtspRequest getRequestWithCommonHeaders(int var1, String var2, Map<String, String> var3, Uri var4) {
         String var6 = this.this$0.userAgent;
         int var5 = this.cSeq++;
         RtspHeaders.Builder var8 = new RtspHeaders.Builder(var6, var2, var5);
         if (this.this$0.rtspAuthenticationInfo != null) {
            Assertions.checkStateNotNull(this.this$0.rtspAuthUserInfo);

            try {
               var8.add("Authorization", this.this$0.rtspAuthenticationInfo.getAuthorizationHeaderValue(this.this$0.rtspAuthUserInfo, var4, var1));
            } catch (ParserException var7) {
               this.this$0.dispatchRtspError(new RtspMediaSource.RtspPlaybackException(var7));
            }
         }

         var8.addAll(var3);
         return new RtspRequest(var4, var1, var8.build(), "");
      }

      private void sendRequest(RtspRequest var1) {
         int var2 = Integer.parseInt((String)Assertions.checkNotNull(var1.headers.get("CSeq")));
         boolean var3;
         if (this.this$0.pendingRequests.get(var2) == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkState(var3);
         this.this$0.pendingRequests.append(var2, var1);
         ImmutableList var4 = RtspMessageUtil.serializeRequest(var1);
         this.this$0.maybeLogMessage(var4);
         this.this$0.messageChannel.send(var4);
         this.lastRequest = var1;
      }

      private void sendResponse(RtspResponse var1) {
         ImmutableList var2 = RtspMessageUtil.serializeResponse(var1);
         this.this$0.maybeLogMessage(var2);
         this.this$0.messageChannel.send(var2);
      }

      public void retryLastRequest() {
         Assertions.checkStateNotNull(this.lastRequest);
         ImmutableListMultimap var3 = this.lastRequest.headers.asMultiMap();
         HashMap var1 = new HashMap();

         for (String var4 : var3.keySet()) {
            if (!var4.equals("CSeq") && !var4.equals("User-Agent") && !var4.equals("Session") && !var4.equals("Authorization")) {
               var1.put(var4, (String)Iterables.getLast(var3.get(var4)));
            }
         }

         this.sendRequest(this.getRequestWithCommonHeaders(this.lastRequest.method, this.this$0.sessionId, var1, this.lastRequest.uri));
      }

      public void sendDescribeRequest(Uri var1, String var2) {
         this.sendRequest(this.getRequestWithCommonHeaders(2, var2, ImmutableMap.of(), var1));
      }

      public void sendMethodNotAllowedResponse(int var1) {
         this.sendResponse(new RtspResponse(405, new RtspHeaders.Builder(this.this$0.userAgent, this.this$0.sessionId, var1).build()));
         this.cSeq = Math.max(this.cSeq, var1 + 1);
      }

      public void sendOptionsRequest(Uri var1, String var2) {
         this.sendRequest(this.getRequestWithCommonHeaders(4, var2, ImmutableMap.of(), var1));
      }

      public void sendPauseRequest(Uri var1, String var2) {
         boolean var3;
         if (this.this$0.rtspState == 2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkState(var3);
         this.sendRequest(this.getRequestWithCommonHeaders(5, var2, ImmutableMap.of(), var1));
         this.this$0.hasPendingPauseRequest = true;
      }

      public void sendPlayRequest(Uri var1, long var2, String var4) {
         int var5 = this.this$0.rtspState;
         boolean var7 = true;
         boolean var6 = var7;
         if (var5 != 1) {
            if (this.this$0.rtspState == 2) {
               var6 = var7;
            } else {
               var6 = false;
            }
         }

         Assertions.checkState(var6);
         this.sendRequest(this.getRequestWithCommonHeaders(6, var4, ImmutableMap.of("Range", RtspSessionTiming.getOffsetStartTimeTiming(var2)), var1));
      }

      public void sendSetupRequest(Uri var1, String var2, String var3) {
         this.this$0.rtspState = 0;
         this.sendRequest(this.getRequestWithCommonHeaders(10, var3, ImmutableMap.of("Transport", var2), var1));
      }

      public void sendTeardownRequest(Uri var1, String var2) {
         if (this.this$0.rtspState != -1 && this.this$0.rtspState != 0) {
            this.this$0.rtspState = 0;
            this.sendRequest(this.getRequestWithCommonHeaders(12, var2, ImmutableMap.of(), var1));
         }
      }
   }

   public interface PlaybackEventListener {
      void onPlaybackError(RtspMediaSource.RtspPlaybackException var1);

      void onPlaybackStarted(long var1, ImmutableList<RtspTrackTiming> var3);

      void onRtspSetupCompleted();
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface RtspState {
   }

   public interface SessionInfoListener {
      void onSessionTimelineRequestFailed(String var1, Throwable var2);

      void onSessionTimelineUpdated(RtspSessionTiming var1, ImmutableList<RtspMediaTrack> var2);
   }
}
