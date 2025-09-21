package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities$-CC;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public final class MetadataRenderer extends BaseRenderer implements Callback {
   private static final int MSG_INVOKE_RENDERER = 0;
   private static final String TAG = "MetadataRenderer";
   private final MetadataInputBuffer buffer;
   private MetadataDecoder decoder;
   private final MetadataDecoderFactory decoderFactory;
   private boolean inputStreamEnded;
   private final MetadataOutput output;
   private final Handler outputHandler;
   private boolean outputStreamEnded;
   private Metadata pendingMetadata;
   private long pendingMetadataTimestampUs;
   private long subsampleOffsetUs;

   public MetadataRenderer(MetadataOutput var1, Looper var2) {
      this(var1, var2, MetadataDecoderFactory.DEFAULT);
   }

   public MetadataRenderer(MetadataOutput var1, Looper var2, MetadataDecoderFactory var3) {
      super(5);
      this.output = (MetadataOutput)Assertions.checkNotNull(var1);
      Handler var4;
      if (var2 == null) {
         var4 = null;
      } else {
         var4 = Util.createHandler(var2, this);
      }

      this.outputHandler = var4;
      this.decoderFactory = (MetadataDecoderFactory)Assertions.checkNotNull(var3);
      this.buffer = new MetadataInputBuffer();
      this.pendingMetadataTimestampUs = -9223372036854775807L;
   }

   private void decodeWrappedMetadata(Metadata var1, List<Metadata.Entry> var2) {
      for (int var3 = 0; var3 < var1.length(); var3++) {
         Format var4 = var1.get(var3).getWrappedMetadataFormat();
         if (var4 != null && this.decoderFactory.supportsFormat(var4)) {
            MetadataDecoder var6 = this.decoderFactory.createDecoder(var4);
            byte[] var5 = (byte[])Assertions.checkNotNull(var1.get(var3).getWrappedMetadataBytes());
            this.buffer.clear();
            this.buffer.ensureSpaceForWrite(var5.length);
            ((ByteBuffer)Util.castNonNull(this.buffer.data)).put(var5);
            this.buffer.flip();
            Metadata var7 = var6.decode(this.buffer);
            if (var7 != null) {
               this.decodeWrappedMetadata(var7, var2);
            }
         } else {
            var2.add(var1.get(var3));
         }
      }
   }

   private void invokeRenderer(Metadata var1) {
      Handler var2 = this.outputHandler;
      if (var2 != null) {
         var2.obtainMessage(0, var1).sendToTarget();
      } else {
         this.invokeRendererInternal(var1);
      }
   }

   private void invokeRendererInternal(Metadata var1) {
      this.output.onMetadata(var1);
   }

   private boolean outputMetadata(long var1) {
      Metadata var4 = this.pendingMetadata;
      boolean var3;
      if (var4 != null && this.pendingMetadataTimestampUs <= var1) {
         this.invokeRenderer(var4);
         this.pendingMetadata = null;
         this.pendingMetadataTimestampUs = -9223372036854775807L;
         var3 = true;
      } else {
         var3 = false;
      }

      if (this.inputStreamEnded && this.pendingMetadata == null) {
         this.outputStreamEnded = true;
      }

      return var3;
   }

   private void readMetadata() {
      if (!this.inputStreamEnded && this.pendingMetadata == null) {
         this.buffer.clear();
         FormatHolder var2 = this.getFormatHolder();
         int var1 = this.readSource(var2, this.buffer, 0);
         if (var1 == -4) {
            if (this.buffer.isEndOfStream()) {
               this.inputStreamEnded = true;
            } else {
               this.buffer.subsampleOffsetUs = this.subsampleOffsetUs;
               this.buffer.flip();
               Metadata var3 = ((MetadataDecoder)Util.castNonNull(this.decoder)).decode(this.buffer);
               if (var3 != null) {
                  ArrayList var4 = new ArrayList(var3.length());
                  this.decodeWrappedMetadata(var3, var4);
                  if (!var4.isEmpty()) {
                     this.pendingMetadata = new Metadata(var4);
                     this.pendingMetadataTimestampUs = this.buffer.timeUs;
                  }
               }
            }
         } else if (var1 == -5) {
            this.subsampleOffsetUs = ((Format)Assertions.checkNotNull(var2.format)).subsampleOffsetUs;
         }
      }
   }

   @Override
   public String getName() {
      return "MetadataRenderer";
   }

   public boolean handleMessage(Message var1) {
      if (var1.what == 0) {
         this.invokeRendererInternal((Metadata)var1.obj);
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
      this.pendingMetadata = null;
      this.pendingMetadataTimestampUs = -9223372036854775807L;
      this.decoder = null;
   }

   @Override
   protected void onPositionReset(long var1, boolean var3) {
      this.pendingMetadata = null;
      this.pendingMetadataTimestampUs = -9223372036854775807L;
      this.inputStreamEnded = false;
      this.outputStreamEnded = false;
   }

   @Override
   protected void onStreamChanged(Format[] var1, long var2, long var4) {
      this.decoder = this.decoderFactory.createDecoder(var1[0]);
   }

   @Override
   public void render(long var1, long var3) {
      boolean var5 = true;

      while (var5) {
         this.readMetadata();
         var5 = this.outputMetadata(var1);
      }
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
         return RendererCapabilities$-CC.create(0);
      }
   }
}
