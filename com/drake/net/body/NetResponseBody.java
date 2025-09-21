package com.drake.net.body

import android.os.SystemClock
import com.drake.net.component.Progress
import com.drake.net.interfaces.ProgressListener
import java.io.IOException
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.functions.Function0
import okhttp3.MediaType
import okhttp3.ResponseBody
import okio.Buffer
import okio.BufferedSource
import okio.ForwardingSource
import okio.Okio
import okio.Source

class NetResponseBody(body: ResponseBody, progressListeners: ConcurrentLinkedQueue<ProgressListener>?, complete: (() -> Unit)?) : ResponseBody {
   private final val body: ResponseBody
   private final val bufferedSource: BufferedSource
      private final get() {
         return this.bufferedSource$delegate.getValue() as BufferedSource;
      }

   private final val complete: (() -> Unit)?
   private final val contentLength: Long
      private final get() {
         return (this.contentLength$delegate.getValue() as java.lang.Number).longValue();
      }

   private final val progress: Progress
   private final val progressListeners: ConcurrentLinkedQueue<ProgressListener>?

   init {
      this.body = var1;
      this.progressListeners = var2;
      this.complete = var3;
      this.progress = new Progress();
      this.bufferedSource$delegate = LazyKt.lazy((new Function0<BufferedSource>(this) {
         final NetResponseBody this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final BufferedSource invoke() {
            return Okio.buffer(NetResponseBody.access$toProgress(this.this$0, NetResponseBody.access$getBody$p(this.this$0).source() as Source) as Source);
         }
      }) as Function0);
      this.contentLength$delegate = LazyKt.lazy((new Function0<java.lang.Long>(this) {
         final NetResponseBody this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.lang.Long invoke() {
            return NetResponseBody.access$getBody$p(this.this$0).contentLength();
         }
      }) as Function0);
   }

   private fun Source.toProgress(): <unrepresentable> {
      return new ForwardingSource(var1, this) {
         private long readByteCount;
         final NetResponseBody this$0;

         {
            super(var1);
            this.this$0 = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public long read(Buffer var1, long var2) throws IOException {
            var var10000: Exception;
            label133: {
               try {
                  var2 = super.read(var1, var2);
                  var26 = NetResponseBody.access$getProgressListeners$p(this.this$0);
               } catch (Exception var25) {
                  var10000 = var25;
                  break label133;
               }

               var var4: Boolean;
               label123: {
                  label122: {
                     if (var26 != null) {
                        try {
                           if (!var26.isEmpty()) {
                              break label122;
                           }
                        } catch (Exception var24) {
                           var10000 = var24;
                           break label133;
                        }
                     }

                     var4 = true;
                     break label123;
                  }

                  var4 = false;
               }

               if (!var4) {
                  var var7: Long;
                  try {
                     var7 = this.readByteCount;
                  } catch (Exception var19) {
                     var10000 = var19;
                     break label133;
                  }

                  var var48: Long;
                  var4 = (boolean)(if ((var48 = var2 - -1L) == 0L) 0 else (if (var48 < 0L) -1 else 1));
                  var var5: Long;
                  if (var2 != -1L) {
                     var5 = var2;
                  } else {
                     var5 = 0L;
                  }

                  var var35: java.util.Iterator;
                  try {
                     this.readByteCount = var7 + var5;
                     var7 = SystemClock.elapsedRealtime();
                     var var11: java.lang.Iterable = NetResponseBody.access$getProgressListeners$p(this.this$0);
                     var27 = this.this$0;
                     var35 = var11.iterator();
                  } catch (Exception var18) {
                     var10000 = var18;
                     break label133;
                  }

                  while (true) {
                     var var9: Long;
                     var var12: ProgressListener;
                     try {
                        if (!var35.hasNext()) {
                           break;
                        }

                        var12 = var35.next() as ProgressListener;
                        var9 = var12.getIntervalByteCount();
                     } catch (Exception var20) {
                        var10000 = var20;
                        break label133;
                     }

                     if (var4) {
                        var5 = var2;
                     } else {
                        var5 = 0L;
                     }

                     label109: {
                        try {
                           var12.setIntervalByteCount(var9 + var5);
                           var5 = var7 - var12.getElapsedTime();
                           if (NetResponseBody.access$getProgress$p(var27).getFinish()) {
                              continue;
                           }

                           if (this.readByteCount == NetResponseBody.access$getContentLength(var27)) {
                              break label109;
                           }
                        } catch (Exception var23) {
                           var10000 = var23;
                           break label133;
                        }

                        if (var4) {
                           try {
                              if (var5 < var12.getInterval()) {
                                 continue;
                              }
                           } catch (Exception var21) {
                              var10000 = var21;
                              break label133;
                           }
                        }
                     }

                     label103: {
                        label102: {
                           try {
                              if (this.readByteCount == NetResponseBody.access$getContentLength(var27)) {
                                 break label102;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              break label133;
                           }

                           if (var4) {
                              break label103;
                           }
                        }

                        try {
                           NetResponseBody.access$getProgress$p(var27).setFinish$net_release(true);
                        } catch (Exception var17) {
                           var10000 = var17;
                           break label133;
                        }
                     }

                     try {
                        var var13: Progress = NetResponseBody.access$getProgress$p(var27);
                        var13.setCurrentByteCount$net_release(this.readByteCount);
                        var13.setTotalByteCount$net_release(NetResponseBody.access$getContentLength(var27));
                        var13.setIntervalByteCount$net_release(var12.getIntervalByteCount());
                        var13.setIntervalTime$net_release(var5);
                        var12.onProgress(var13);
                        var12.setElapsedTime(var7);
                        var12.setIntervalByteCount(0L);
                     } catch (Exception var16) {
                        var10000 = var16;
                        break label133;
                     }
                  }
               }

               if (var2 != -1L) {
                  return var2;
               }

               try {
                  var28 = NetResponseBody.access$getComplete$p(this.this$0);
               } catch (Exception var15) {
                  var10000 = var15;
                  break label133;
               }

               if (var28 == null) {
                  return var2;
               }

               try {
                  var28.invoke();
                  return var2;
               } catch (Exception var14) {
                  var10000 = var14;
               }
            }

            var var29: Function0 = NetResponseBody.access$getComplete$p(this.this$0);
            if (var29 != null) {
               var29.invoke();
            }

            throw var10000;
         }
      };
   }

   public open fun contentLength(): Long {
      return this.getContentLength();
   }

   public open fun contentType(): MediaType? {
      return this.body.contentType();
   }

   public open fun source(): BufferedSource {
      return this.getBufferedSource();
   }
}
