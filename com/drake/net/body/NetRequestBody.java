package com.drake.net.body

import android.os.SystemClock
import com.drake.net.component.Progress
import com.drake.net.interfaces.ProgressListener
import java.io.Closeable
import java.io.IOException
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.functions.Function0
import okhttp3.MediaType
import okhttp3.RequestBody
import okhttp3.internal.Util
import okio.Buffer
import okio.BufferedSink
import okio.ForwardingSink
import okio.Okio
import okio.Sink

class NetRequestBody(body: RequestBody, progressListeners: ConcurrentLinkedQueue<ProgressListener>?) : RequestBody {
   private final val body: RequestBody
   private final val contentLength: Long
      private final get() {
         return (this.contentLength$delegate.getValue() as java.lang.Number).longValue();
      }

   private final val progress: Progress
   private final val progressListeners: ConcurrentLinkedQueue<ProgressListener>?

   init {
      this.body = var1;
      this.progressListeners = var2;
      this.progress = new Progress();
      this.contentLength$delegate = LazyKt.lazy((new Function0<java.lang.Long>(this) {
         final NetRequestBody this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.lang.Long invoke() {
            return NetRequestBody.access$getBody$p(this.this$0).contentLength();
         }
      }) as Function0);
   }

   private fun Sink.toProgress(): <unrepresentable> {
      return new ForwardingSink(var1, this) {
         final NetRequestBody this$0;
         private long writeByteCount;

         {
            super(var1);
            this.this$0 = var2;
         }

         public void write(Buffer var1, long var2) throws IOException {
            super.write(var1, var2);
            var var12: java.util.Collection = NetRequestBody.access$getProgressListeners$p(this.this$0);
            var var4: Boolean;
            if (var12 != null && !var12.isEmpty()) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (!var4) {
               this.writeByteCount += var2;
               var var7: Long = SystemClock.elapsedRealtime();
               var var9: java.lang.Iterable = NetRequestBody.access$getProgressListeners$p(this.this$0);
               var var13: NetRequestBody = this.this$0;

               for (ProgressListener var11 : var9) {
                  var11.setIntervalByteCount(var11.getIntervalByteCount() + var2);
                  var var5: Long = var7 - var11.getElapsedTime();
                  if (!NetRequestBody.access$getProgress$p(var13).getFinish()
                     && (this.writeByteCount == NetRequestBody.access$getContentLength(var13) || var5 >= var11.getInterval())) {
                     if (this.writeByteCount == NetRequestBody.access$getContentLength(var13)) {
                        NetRequestBody.access$getProgress$p(var13).setFinish$net_release(true);
                     }

                     var var10: Progress = NetRequestBody.access$getProgress$p(var13);
                     var10.setCurrentByteCount$net_release(this.writeByteCount);
                     var10.setTotalByteCount$net_release(NetRequestBody.access$getContentLength(var13));
                     var10.setIntervalByteCount$net_release(var11.getIntervalByteCount());
                     var10.setIntervalTime$net_release(var5);
                     var11.onProgress(var10);
                     var11.setElapsedTime(var7);
                     var11.setIntervalByteCount(0L);
                  }
               }
            }
         }
      };
   }

   @Throws(java/io/IOException::class)
   public open fun contentLength(): Long {
      return this.getContentLength();
   }

   public open fun contentType(): MediaType? {
      return this.body.contentType();
   }

   @Throws(java/io/IOException::class)
   public open fun writeTo(sink: BufferedSink) {
      if (var1 !is Buffer
         && !StringsKt.contains$default(var1.toString(), "com.android.tools.profiler.support.network.HttpTracker$OutputStreamTracker", false, 2, null)) {
         var1 = Okio.buffer(this.toProgress(var1 as Sink) as Sink);
         this.body.writeTo(var1);
         Util.closeQuietly(var1 as Closeable);
         if (this.getContentLength() == -1L && this.progressListeners != null) {
            for (ProgressListener var3 : this.progressListeners) {
               var var2: Progress = this.progress;
               this.progress.setFinish$net_release(true);
               var3.onProgress(var2);
            }
         }
      } else {
         this.body.writeTo(var1);
      }
   }
}
