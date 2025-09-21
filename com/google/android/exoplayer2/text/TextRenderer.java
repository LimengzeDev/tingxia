package com.google.android.exoplayer2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities$-CC;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

public final class TextRenderer extends BaseRenderer implements Callback {
   private static final int MSG_UPDATE_OUTPUT = 0;
   private static final int REPLACEMENT_STATE_NONE = 0;
   private static final int REPLACEMENT_STATE_SIGNAL_END_OF_STREAM = 1;
   private static final int REPLACEMENT_STATE_WAIT_END_OF_STREAM = 2;
   private static final String TAG = "TextRenderer";
   private SubtitleDecoder decoder;
   private final SubtitleDecoderFactory decoderFactory;
   private int decoderReplacementState;
   private long finalStreamEndPositionUs;
   private final FormatHolder formatHolder;
   private boolean inputStreamEnded;
   private SubtitleInputBuffer nextInputBuffer;
   private SubtitleOutputBuffer nextSubtitle;
   private int nextSubtitleEventIndex;
   private final TextOutput output;
   private final Handler outputHandler;
   private boolean outputStreamEnded;
   private Format streamFormat;
   private SubtitleOutputBuffer subtitle;
   private boolean waitingForKeyFrame;

   public TextRenderer(TextOutput var1, Looper var2) {
      this(var1, var2, SubtitleDecoderFactory.DEFAULT);
   }

   public TextRenderer(TextOutput var1, Looper var2, SubtitleDecoderFactory var3) {
      super(3);
      this.output = (TextOutput)Assertions.checkNotNull(var1);
      Handler var4;
      if (var2 == null) {
         var4 = null;
      } else {
         var4 = Util.createHandler(var2, this);
      }

      this.outputHandler = var4;
      this.decoderFactory = var3;
      this.formatHolder = new FormatHolder();
      this.finalStreamEndPositionUs = -9223372036854775807L;
   }

   private void clearOutput() {
      this.updateOutput(Collections.emptyList());
   }

   private long getNextEventTime() {
      int var1 = this.nextSubtitleEventIndex;
      long var2 = Long.MAX_VALUE;
      if (var1 == -1) {
         return Long.MAX_VALUE;
      } else {
         Assertions.checkNotNull(this.subtitle);
         if (this.nextSubtitleEventIndex < this.subtitle.getEventTimeCount()) {
            var2 = this.subtitle.getEventTime(this.nextSubtitleEventIndex);
         }

         return var2;
      }
   }

   private void handleDecoderError(SubtitleDecoderException var1) {
      String var2 = String.valueOf(this.streamFormat);
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 39);
      var3.append("Subtitle decoding failed. streamFormat=");
      var3.append(var2);
      Log.e("TextRenderer", var3.toString(), var1);
      this.clearOutput();
      this.replaceDecoder();
   }

   private void initDecoder() {
      this.waitingForKeyFrame = true;
      this.decoder = this.decoderFactory.createDecoder((Format)Assertions.checkNotNull(this.streamFormat));
   }

   private void invokeUpdateOutputInternal(List<Cue> var1) {
      this.output.onCues(var1);
   }

   private void releaseBuffers() {
      this.nextInputBuffer = null;
      this.nextSubtitleEventIndex = -1;
      SubtitleOutputBuffer var1 = this.subtitle;
      if (var1 != null) {
         var1.release();
         this.subtitle = null;
      }

      var1 = this.nextSubtitle;
      if (var1 != null) {
         var1.release();
         this.nextSubtitle = null;
      }
   }

   private void releaseDecoder() {
      this.releaseBuffers();
      ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).release();
      this.decoder = null;
      this.decoderReplacementState = 0;
   }

   private void replaceDecoder() {
      this.releaseDecoder();
      this.initDecoder();
   }

   private void updateOutput(List<Cue> var1) {
      Handler var2 = this.outputHandler;
      if (var2 != null) {
         var2.obtainMessage(0, var1).sendToTarget();
      } else {
         this.invokeUpdateOutputInternal(var1);
      }
   }

   @Override
   public String getName() {
      return "TextRenderer";
   }

   public boolean handleMessage(Message var1) {
      if (var1.what == 0) {
         this.invokeUpdateOutputInternal((List<Cue>)var1.obj);
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean isEnded() {
      return this.outputStreamEnded;
   }

   @Override
   public boolean isReady() {
      return true;
   }

   @Override
   protected void onDisabled() {
      this.streamFormat = null;
      this.finalStreamEndPositionUs = -9223372036854775807L;
      this.clearOutput();
      this.releaseDecoder();
   }

   @Override
   protected void onPositionReset(long var1, boolean var3) {
      this.clearOutput();
      this.inputStreamEnded = false;
      this.outputStreamEnded = false;
      this.finalStreamEndPositionUs = -9223372036854775807L;
      if (this.decoderReplacementState != 0) {
         this.replaceDecoder();
      } else {
         this.releaseBuffers();
         ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).flush();
      }
   }

   @Override
   protected void onStreamChanged(Format[] var1, long var2, long var4) {
      this.streamFormat = var1[0];
      if (this.decoder != null) {
         this.decoderReplacementState = 1;
      } else {
         this.initDecoder();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void render(long var1, long var3) {
      if (this.isCurrentStreamFinal()) {
         var3 = this.finalStreamEndPositionUs;
         if (var3 != -9223372036854775807L && var1 >= var3) {
            this.releaseBuffers();
            this.outputStreamEnded = true;
         }
      }

      if (!this.outputStreamEnded) {
         if (this.nextSubtitle == null) {
            ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).setPositionUs(var1);

            try {
               this.nextSubtitle = ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException var10) {
               this.handleDecoderError(var10);
               return;
            }
         }

         if (this.getState() == 2) {
            boolean var5;
            if (this.subtitle != null) {
               var3 = this.getNextEventTime();

               for (var5 = 0; var3 <= var1; var5 = 1) {
                  this.nextSubtitleEventIndex++;
                  var3 = this.getNextEventTime();
               }
            } else {
               var5 = 0;
            }

            SubtitleOutputBuffer var9 = this.nextSubtitle;
            boolean var6 = (boolean)var5;
            if (var9 != null) {
               if (var9.isEndOfStream()) {
                  var6 = (boolean)var5;
                  if (!var5) {
                     var6 = (boolean)var5;
                     if (this.getNextEventTime() == Long.MAX_VALUE) {
                        if (this.decoderReplacementState == 2) {
                           this.replaceDecoder();
                           var6 = (boolean)var5;
                        } else {
                           this.releaseBuffers();
                           this.outputStreamEnded = true;
                           var6 = (boolean)var5;
                        }
                     }
                  }
               } else {
                  var6 = (boolean)var5;
                  if (var9.timeUs <= var1) {
                     SubtitleOutputBuffer var8 = this.subtitle;
                     if (var8 != null) {
                        var8.release();
                     }

                     this.nextSubtitleEventIndex = var9.getNextEventTimeIndex(var1);
                     this.subtitle = var9;
                     this.nextSubtitle = null;
                     var6 = true;
                  }
               }
            }

            if (var6) {
               Assertions.checkNotNull(this.subtitle);
               this.updateOutput(this.subtitle.getCues(var1));
            }

            if (this.decoderReplacementState != 2) {
               SubtitleDecoderException var10000;
               while (true) {
                  try {
                     if (this.inputStreamEnded) {
                        return;
                     }

                     var27 = this.nextInputBuffer;
                  } catch (SubtitleDecoderException var19) {
                     var10000 = var19;
                     boolean var10001 = false;
                     break;
                  }

                  SubtitleInputBuffer var25 = var27;
                  if (var27 == null) {
                     try {
                        var25 = ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).dequeueInputBuffer();
                     } catch (SubtitleDecoderException var18) {
                        var10000 = var18;
                        boolean var29 = false;
                        break;
                     }

                     if (var25 == null) {
                        return;
                     }

                     try {
                        this.nextInputBuffer = var25;
                     } catch (SubtitleDecoderException var17) {
                        var10000 = var17;
                        boolean var30 = false;
                        break;
                     }
                  }

                  try {
                     if (this.decoderReplacementState == 1) {
                        var25.setFlags(4);
                        ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).queueInputBuffer(var25);
                        this.nextInputBuffer = null;
                        this.decoderReplacementState = 2;
                        return;
                     }
                  } catch (SubtitleDecoderException var20) {
                     var10000 = var20;
                     boolean var31 = false;
                     break;
                  }

                  try {
                     var5 = this.readSource(this.formatHolder, var25, 0);
                  } catch (SubtitleDecoderException var16) {
                     var10000 = var16;
                     boolean var32 = false;
                     break;
                  }

                  if (var5 != -4) {
                     if (var5 == -3) {
                        return;
                     }
                  } else {
                     label181: {
                        try {
                           if (var25.isEndOfStream()) {
                              this.inputStreamEnded = true;
                              this.waitingForKeyFrame = false;
                              break label181;
                           }
                        } catch (SubtitleDecoderException var15) {
                           var10000 = var15;
                           boolean var33 = false;
                           break;
                        }

                        try {
                           var28 = this.formatHolder.format;
                        } catch (SubtitleDecoderException var13) {
                           var10000 = var13;
                           boolean var34 = false;
                           break;
                        }

                        if (var28 == null) {
                           return;
                        }

                        boolean var7;
                        label129: {
                           label128: {
                              try {
                                 var25.subsampleOffsetUs = var28.subsampleOffsetUs;
                                 var25.flip();
                                 var7 = this.waitingForKeyFrame;
                                 if (!var25.isKeyFrame()) {
                                    break label128;
                                 }
                              } catch (SubtitleDecoderException var14) {
                                 var10000 = var14;
                                 boolean var35 = false;
                                 break;
                              }

                              var24 = false;
                              break label129;
                           }

                           var24 = true;
                        }

                        try {
                           this.waitingForKeyFrame = var7 & var24;
                        } catch (SubtitleDecoderException var12) {
                           var10000 = var12;
                           boolean var36 = false;
                           break;
                        }
                     }

                     try {
                        if (!this.waitingForKeyFrame) {
                           ((SubtitleDecoder)Assertions.checkNotNull(this.decoder)).queueInputBuffer(var25);
                           this.nextInputBuffer = null;
                        }
                     } catch (SubtitleDecoderException var11) {
                        var10000 = var11;
                        boolean var37 = false;
                        break;
                     }
                  }
               }

               SubtitleDecoderException var26 = var10000;
               this.handleDecoderError(var26);
            }
         }
      }
   }

   public void setFinalStreamEndPositionUs(long var1) {
      Assertions.checkState(this.isCurrentStreamFinal());
      this.finalStreamEndPositionUs = var1;
   }

   @Override
   public int supportsFormat(Format var1) {
      if (this.decoderFactory.supportsFormat(var1)) {
         byte var2;
         if (var1.cryptoType == 0) {
            var2 = 4;
         } else {
            var2 = 2;
         }

         return RendererCapabilities$-CC.create(var2);
      } else {
         return MimeTypes.isText(var1.sampleMimeType) ? RendererCapabilities$-CC.create(1) : RendererCapabilities$-CC.create(0);
      }
   }
}
