package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class DefaultMediaCodecAdapterFactory implements MediaCodecAdapter.Factory {
   private static final int MODE_DEFAULT = 0;
   private static final int MODE_DISABLED = 2;
   private static final int MODE_ENABLED = 1;
   private static final String TAG = "DMCodecAdapterFactory";
   private int asynchronousMode = 0;
   private boolean enableImmediateCodecStartAfterFlush = true;
   private boolean enableSynchronizeCodecInteractionsWithQueueing;

   @Override
   public MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration var1) throws IOException {
      if (this.asynchronousMode == 1 && Util.SDK_INT >= 23 || this.asynchronousMode == 0 && Util.SDK_INT >= 31) {
         int var2 = MimeTypes.getTrackType(var1.format.sampleMimeType);
         String var3 = String.valueOf(Util.getTrackTypeString(var2));
         if (var3.length() != 0) {
            var3 = "Creating an asynchronous MediaCodec adapter for track type ".concat(var3);
         } else {
            var3 = new String("Creating an asynchronous MediaCodec adapter for track type ");
         }

         Log.i("DMCodecAdapterFactory", var3);
         return new AsynchronousMediaCodecAdapter.Factory(var2, this.enableSynchronizeCodecInteractionsWithQueueing, this.enableImmediateCodecStartAfterFlush)
            .createAdapter(var1);
      } else {
         return new SynchronousMediaCodecAdapter.Factory().createAdapter(var1);
      }
   }

   public void experimentalSetImmediateCodecStartAfterFlushEnabled(boolean var1) {
      this.enableImmediateCodecStartAfterFlush = var1;
   }

   public void experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean var1) {
      this.enableSynchronizeCodecInteractionsWithQueueing = var1;
   }

   public DefaultMediaCodecAdapterFactory forceDisableAsynchronous() {
      this.asynchronousMode = 2;
      return this;
   }

   public DefaultMediaCodecAdapterFactory forceEnableAsynchronous() {
      this.asynchronousMode = 1;
      return this;
   }
}
