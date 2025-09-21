package okhttp3.internal.http2

import okio.BufferedSource

interface PushObserver {
   @JvmStatic
   PushObserver CANCEL = new PushObserver.Companion.PushObserverCancel();
   @JvmStatic
   PushObserver.Companion Companion = new PushObserver.Companion(null);

   @Throws(java/io/IOException::class)
   public abstract fun onData(streamId: Int, source: BufferedSource, byteCount: Int, last: Boolean): Boolean {
   }

   public abstract fun onHeaders(streamId: Int, responseHeaders: List<Header>, last: Boolean): Boolean {
   }

   public abstract fun onRequest(streamId: Int, requestHeaders: List<Header>): Boolean {
   }

   public abstract fun onReset(streamId: Int, errorCode: ErrorCode) {
   }

   companion object Companion private constructor() {
      @JvmStatic
      PushObserver.Companion $$INSTANCE;

      public final val CANCEL: PushObserver


      private class PushObserverCancel : PushObserver {
         @Throws(java/io/IOException::class)
         public override fun onData(streamId: Int, source: BufferedSource, byteCount: Int, last: Boolean): Boolean {
            var2.skip((long)var3);
            return true;
         }

         public override fun onHeaders(streamId: Int, responseHeaders: List<Header>, last: Boolean): Boolean {
            return true;
         }

         public override fun onRequest(streamId: Int, requestHeaders: List<Header>): Boolean {
            return true;
         }

         public override fun onReset(streamId: Int, errorCode: ErrorCode) {
         }
      }
   }
}
