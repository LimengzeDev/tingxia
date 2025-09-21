package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader$Loadable;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class RtspMessageChannel implements Closeable {
   public static final Charset CHARSET = Charsets.UTF_8;
   public static final int DEFAULT_RTSP_PORT = 554;
   private static final String TAG = "RtspMessageChannel";
   private volatile boolean closed;
   private final Map<Integer, RtspMessageChannel.InterleavedBinaryDataListener> interleavedBinaryDataListeners;
   private final RtspMessageChannel.MessageListener messageListener;
   private final Loader receiverLoader;
   private RtspMessageChannel.Sender sender;
   private Socket socket;

   public RtspMessageChannel(RtspMessageChannel.MessageListener var1) {
      this.messageListener = var1;
      this.receiverLoader = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");
      this.interleavedBinaryDataListeners = Collections.synchronizedMap(new HashMap<>());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      if (!this.closed) {
         label134: {
            Throwable var10000;
            label139: {
               RtspMessageChannel.Sender var1;
               try {
                  var1 = this.sender;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label139;
               }

               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var24 = false;
                     break label139;
                  }
               }

               try {
                  this.receiverLoader.release();
                  var22 = this.socket;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var25 = false;
                  break label139;
               }

               if (var22 == null) {
                  break label134;
               }

               label122:
               try {
                  var22.close();
                  break label134;
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var26 = false;
                  break label122;
               }
            }

            Throwable var23 = var10000;
            this.closed = true;
            throw var23;
         }

         this.closed = true;
      }
   }

   public void open(Socket var1) throws IOException {
      this.socket = var1;
      this.sender = new RtspMessageChannel.Sender(this, var1.getOutputStream());
      this.receiverLoader.startLoading(new RtspMessageChannel.Receiver(this, var1.getInputStream()), new RtspMessageChannel.LoaderCallbackImpl(this), 0);
   }

   public void registerInterleavedBinaryDataListener(int var1, RtspMessageChannel.InterleavedBinaryDataListener var2) {
      this.interleavedBinaryDataListeners.put(var1, var2);
   }

   public void send(List<String> var1) {
      Assertions.checkStateNotNull(this.sender);
      this.sender.send(var1);
   }

   public interface InterleavedBinaryDataListener {
      void onInterleavedBinaryDataReceived(byte[] var1);
   }

   private final class LoaderCallbackImpl implements Loader$Callback<RtspMessageChannel.Receiver> {
      final RtspMessageChannel this$0;

      private LoaderCallbackImpl(RtspMessageChannel var1) {
         this.this$0 = var1;
      }

      public void onLoadCanceled(RtspMessageChannel.Receiver var1, long var2, long var4, boolean var6) {
      }

      public void onLoadCompleted(RtspMessageChannel.Receiver var1, long var2, long var4) {
      }

      public LoadErrorAction onLoadError(RtspMessageChannel.Receiver var1, long var2, long var4, IOException var6, int var7) {
         if (!this.this$0.closed) {
            this.this$0.messageListener.onReceivingFailed(var6);
         }

         return Loader.DONT_RETRY;
      }
   }

   public interface MessageListener {
      void onReceivingFailed(Exception var1);

      void onRtspMessageReceived(List<String> var1);

      void onSendingFailed(List<String> var1, Exception var2);
   }

   private static final class MessageParser {
      private static final int STATE_READING_BODY = 3;
      private static final int STATE_READING_FIRST_LINE = 1;
      private static final int STATE_READING_HEADER = 2;
      private long messageBodyLength;
      private final List<String> messageLines = new ArrayList<>();
      private int state = 1;

      public MessageParser() {
      }

      private ImmutableList<String> addMessageBody(byte[] var1) {
         boolean var2;
         if (this.state == 3) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkState(var2);
         if (var1.length > 0 && var1[var1.length - 1] == 10) {
            String var3;
            if (var1.length > 1 && var1[var1.length - 2] == 13) {
               var3 = new String(var1, 0, var1.length - 2, RtspMessageChannel.CHARSET);
            } else {
               var3 = new String(var1, 0, var1.length - 1, RtspMessageChannel.CHARSET);
            }

            this.messageLines.add(var3);
            ImmutableList var4 = ImmutableList.copyOf(this.messageLines);
            this.reset();
            return var4;
         } else {
            throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
         }
      }

      private ImmutableList<String> addMessageLine(byte[] var1) throws ParserException {
         boolean var5;
         if (var1.length >= 2 && var1[var1.length - 2] == 13 && var1[var1.length - 1] == 10) {
            var5 = true;
         } else {
            var5 = false;
         }

         Assertions.checkArgument(var5);
         String var6 = new String(var1, 0, var1.length - 2, RtspMessageChannel.CHARSET);
         this.messageLines.add(var6);
         int var2 = this.state;
         if (var2 != 1) {
            if (var2 != 2) {
               throw new IllegalStateException();
            }

            long var3 = RtspMessageUtil.parseContentLengthHeader(var6);
            if (var3 != -1L) {
               this.messageBodyLength = var3;
            }

            if (var6.isEmpty()) {
               if (this.messageBodyLength <= 0L) {
                  ImmutableList var7 = ImmutableList.copyOf(this.messageLines);
                  this.reset();
                  return var7;
               }

               this.state = 3;
            }
         } else if (RtspMessageUtil.isRtspStartLine(var6)) {
            this.state = 2;
         }

         return null;
      }

      private static byte[] parseNextLine(byte var0, DataInputStream var1) throws IOException {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         byte[] var2 = new byte[]{var0, var1.readByte()};
         var3.write(var2);

         while (var2[0] != 13 || var2[1] != 10) {
            var2[0] = var2[1];
            var2[1] = var1.readByte();
            var3.write(var2[1]);
         }

         return var3.toByteArray();
      }

      private void reset() {
         this.messageLines.clear();
         this.state = 1;
         this.messageBodyLength = 0L;
      }

      public ImmutableList<String> parseNext(byte var1, DataInputStream var2) throws IOException {
         ImmutableList var7 = this.addMessageLine(parseNextLine(var1, var2));

         while (var7 == null) {
            if (this.state == 3) {
               long var5 = this.messageBodyLength;
               if (var5 <= 0L) {
                  throw new IllegalStateException("Expects a greater than zero Content-Length.");
               }

               int var3 = Ints.checkedCast(var5);
               boolean var4;
               if (var3 != -1) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               Assertions.checkState(var4);
               byte[] var8 = new byte[var3];
               var2.readFully(var8, 0, var3);
               var7 = this.addMessageBody(var8);
            } else {
               var7 = this.addMessageLine(parseNextLine(var2.readByte(), var2));
            }
         }

         return var7;
      }
   }

   private final class Receiver implements Loader$Loadable {
      private static final byte INTERLEAVED_MESSAGE_MARKER = 36;
      private final DataInputStream dataInputStream;
      private volatile boolean loadCanceled;
      private final RtspMessageChannel.MessageParser messageParser;
      final RtspMessageChannel this$0;

      public Receiver(RtspMessageChannel var1, InputStream var2) {
         this.this$0 = var1;
         this.dataInputStream = new DataInputStream(var2);
         this.messageParser = new RtspMessageChannel.MessageParser();
      }

      private void handleInterleavedBinaryData() throws IOException {
         int var2 = this.dataInputStream.readUnsignedByte();
         int var1 = this.dataInputStream.readUnsignedShort();
         byte[] var4 = new byte[var1];
         this.dataInputStream.readFully(var4, 0, var1);
         RtspMessageChannel.InterleavedBinaryDataListener var3 = this.this$0.interleavedBinaryDataListeners.get(var2);
         if (var3 != null && !this.this$0.closed) {
            var3.onInterleavedBinaryDataReceived(var4);
         }
      }

      private void handleRtspMessage(byte var1) throws IOException {
         if (!this.this$0.closed) {
            this.this$0.messageListener.onRtspMessageReceived(this.messageParser.parseNext(var1, this.dataInputStream));
         }
      }

      @Override
      public void cancelLoad() {
         this.loadCanceled = true;
      }

      @Override
      public void load() throws IOException {
         while (!this.loadCanceled) {
            byte var1 = this.dataInputStream.readByte();
            if (var1 == 36) {
               this.handleInterleavedBinaryData();
            } else {
               this.handleRtspMessage(var1);
            }
         }
      }
   }

   private final class Sender implements Closeable {
      private final OutputStream outputStream;
      private final HandlerThread senderThread;
      private final Handler senderThreadHandler;
      final RtspMessageChannel this$0;

      public Sender(RtspMessageChannel var1, OutputStream var2) {
         this.this$0 = var1;
         this.outputStream = var2;
         HandlerThread var3 = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
         this.senderThread = var3;
         var3.start();
         this.senderThreadHandler = new Handler(var3.getLooper());
      }

      @Override
      public void close() {
         Handler var1 = this.senderThreadHandler;
         HandlerThread var2 = this.senderThread;
         Objects.requireNonNull(var2);
         var1.post(new RtspMessageChannel$Sender$$ExternalSyntheticLambda0(var2));

         try {
            this.senderThread.join();
         } catch (InterruptedException var3) {
            this.senderThread.interrupt();
         }
      }

      public void send(List<String> var1) {
         byte[] var2 = RtspMessageUtil.convertMessageToByteArray(var1);
         this.senderThreadHandler.post(new RtspMessageChannel$Sender$$ExternalSyntheticLambda1(this, var2, var1));
      }
   }
}
