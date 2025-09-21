package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public class DecoderInputBuffer extends Buffer {
   public static final int BUFFER_REPLACEMENT_MODE_DIRECT = 2;
   public static final int BUFFER_REPLACEMENT_MODE_DISABLED = 0;
   public static final int BUFFER_REPLACEMENT_MODE_NORMAL = 1;
   private final int bufferReplacementMode;
   public final CryptoInfo cryptoInfo = new CryptoInfo();
   public ByteBuffer data;
   public Format format;
   private final int paddingSize;
   public ByteBuffer supplementalData;
   public long timeUs;
   public boolean waitingForKeys;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.decoder");
   }

   public DecoderInputBuffer(int var1) {
      this(var1, 0);
   }

   public DecoderInputBuffer(int var1, int var2) {
      this.bufferReplacementMode = var1;
      this.paddingSize = var2;
   }

   private ByteBuffer createReplacementByteBuffer(int var1) {
      int var2 = this.bufferReplacementMode;
      if (var2 == 1) {
         return ByteBuffer.allocate(var1);
      } else if (var2 == 2) {
         return ByteBuffer.allocateDirect(var1);
      } else {
         ByteBuffer var3 = this.data;
         if (var3 == null) {
            var2 = 0;
         } else {
            var2 = var3.capacity();
         }

         throw new DecoderInputBuffer.InsufficientCapacityException(var2, var1);
      }
   }

   public static DecoderInputBuffer newNoDataInstance() {
      return new DecoderInputBuffer(0);
   }

   @Override
   public void clear() {
      super.clear();
      ByteBuffer var1 = this.data;
      if (var1 != null) {
         ((java.nio.Buffer)var1).clear();
      }

      var1 = this.supplementalData;
      if (var1 != null) {
         ((java.nio.Buffer)var1).clear();
      }

      this.waitingForKeys = false;
   }

   @EnsuresNonNull({"data"})
   public void ensureSpaceForWrite(int var1) {
      int var3 = var1 + this.paddingSize;
      ByteBuffer var4 = this.data;
      if (var4 == null) {
         this.data = this.createReplacementByteBuffer(var3);
      } else {
         var1 = var4.capacity();
         int var2 = var4.position();
         var3 += var2;
         if (var1 >= var3) {
            this.data = var4;
         } else {
            ByteBuffer var5 = this.createReplacementByteBuffer(var3);
            var5.order(var4.order());
            if (var2 > 0) {
               ((java.nio.Buffer)var4).flip();
               var5.put(var4);
            }

            this.data = var5;
         }
      }
   }

   public final void flip() {
      ByteBuffer var1 = this.data;
      if (var1 != null) {
         ((java.nio.Buffer)var1).flip();
      }

      var1 = this.supplementalData;
      if (var1 != null) {
         ((java.nio.Buffer)var1).flip();
      }
   }

   public final boolean isEncrypted() {
      return this.getFlag(1073741824);
   }

   @EnsuresNonNull({"supplementalData"})
   public void resetSupplementalData(int var1) {
      ByteBuffer var2 = this.supplementalData;
      if (var2 != null && var2.capacity() >= var1) {
         ((java.nio.Buffer)this.supplementalData).clear();
      } else {
         this.supplementalData = ByteBuffer.allocate(var1);
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface BufferReplacementMode {
   }

   public static final class InsufficientCapacityException extends IllegalStateException {
      public final int currentCapacity;
      public final int requiredCapacity;

      public InsufficientCapacityException(int var1, int var2) {
         StringBuilder var3 = new StringBuilder(44);
         var3.append("Buffer too small (");
         var3.append(var1);
         var3.append(" < ");
         var3.append(var2);
         var3.append(")");
         super(var3.toString());
         this.currentCapacity = var1;
         this.requiredCapacity = var2;
      }
   }
}
