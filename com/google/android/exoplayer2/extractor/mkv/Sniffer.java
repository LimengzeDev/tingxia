package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class Sniffer {
   private static final int ID_EBML = 440786851;
   private static final int SEARCH_LENGTH = 1024;
   private int peekLength;
   private final ParsableByteArray scratch = new ParsableByteArray(8);

   public Sniffer() {
   }

   private long readUint(ExtractorInput var1) throws IOException {
      byte[] var6 = this.scratch.getData();
      int var4 = 0;
      var1.peekFully(var6, 0, 1);
      int var5 = this.scratch.getData()[0] & 255;
      if (var5 == 0) {
         return Long.MIN_VALUE;
      } else {
         int var3 = 128;

         int var2;
         for (var2 = 0; (var5 & var3) == 0; var2++) {
            var3 >>= 1;
         }

         var3 = var5 & ~var3;
         var1.peekFully(this.scratch.getData(), 1, var2);

         while (var4 < var2) {
            byte[] var7 = this.scratch.getData();
            var3 = (var7[++var4] & 255) + (var3 << 8);
         }

         this.peekLength += var2 + 1;
         return (long)var3;
      }
   }

   public boolean sniff(ExtractorInput var1) throws IOException {
      long var7 = var1.getLength();
      long var9 = 1024L;
      long var24;
      int var4 = (var24 = var7 - -1L) == 0L ? 0 : (var24 < 0L ? -1 : 1);
      long var5 = var9;
      if (var4) {
         if (var7 > 1024L) {
            var5 = var9;
         } else {
            var5 = var7;
         }
      }

      int var2 = (int)var5;
      byte[] var15 = this.scratch.getData();
      boolean var14 = false;
      var1.peekFully(var15, 0, 4);
      var5 = this.scratch.readUnsignedInt();

      for (this.peekLength = 4; var5 != 440786851L; var5 = var5 << 8 & -256L | (long)(this.scratch.getData()[0] & 255)) {
         int var3 = this.peekLength + 1;
         this.peekLength = var3;
         if (var3 == var2) {
            return false;
         }

         var1.peekFully(this.scratch.getData(), 0, 1);
      }

      var5 = this.readUint(var1);
      var9 = (long)this.peekLength;
      boolean var13 = var14;
      if (var5 != Long.MIN_VALUE) {
         if (var4 && var9 + var5 >= var7) {
            var13 = var14;
         } else {
            while (true) {
               var2 = this.peekLength;
               var7 = (long)var2;
               long var11 = var9 + var5;
               if (var7 >= var11) {
                  var13 = var14;
                  if ((long)var2 == var11) {
                     var13 = true;
                  }
                  break;
               }

               if (this.readUint(var1) == Long.MIN_VALUE) {
                  return false;
               }

               var7 = this.readUint(var1);
               long var25;
               var2 = (var25 = var7 - 0L) == 0L ? 0 : (var25 < 0L ? -1 : 1);
               if (var2 < 0 || var7 > 2147483647L) {
                  return false;
               }

               if (var2 != 0) {
                  var2 = (int)var7;
                  var1.advancePeekPosition(var2);
                  this.peekLength += var2;
               }
            }
         }
      }

      return var13;
   }
}
