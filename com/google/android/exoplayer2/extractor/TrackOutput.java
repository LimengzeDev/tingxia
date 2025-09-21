package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

public interface TrackOutput {
   int SAMPLE_DATA_PART_ENCRYPTION = 1;
   int SAMPLE_DATA_PART_MAIN = 0;
   int SAMPLE_DATA_PART_SUPPLEMENTAL = 2;

   void format(Format var1);

   int sampleData(DataReader var1, int var2, boolean var3) throws IOException;

   int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException;

   void sampleData(ParsableByteArray var1, int var2);

   void sampleData(ParsableByteArray var1, int var2, int var3);

   void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6);

   public static final class CryptoData {
      public final int clearBlocks;
      public final int cryptoMode;
      public final int encryptedBlocks;
      public final byte[] encryptionKey;

      public CryptoData(int var1, byte[] var2, int var3, int var4) {
         this.cryptoMode = var1;
         this.encryptionKey = var2;
         this.encryptedBlocks = var3;
         this.clearBlocks = var4;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.cryptoMode != var1.cryptoMode
               || this.encryptedBlocks != var1.encryptedBlocks
               || this.clearBlocks != var1.clearBlocks
               || !Arrays.equals(this.encryptionKey, var1.encryptionKey)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return ((this.cryptoMode * 31 + Arrays.hashCode(this.encryptionKey)) * 31 + this.encryptedBlocks) * 31 + this.clearBlocks;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface SampleDataPart {
   }
}
