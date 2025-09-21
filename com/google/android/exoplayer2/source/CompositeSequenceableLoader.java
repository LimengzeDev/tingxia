package com.google.android.exoplayer2.source;

public class CompositeSequenceableLoader implements SequenceableLoader {
   protected final SequenceableLoader[] loaders;

   public CompositeSequenceableLoader(SequenceableLoader[] var1) {
      this.loaders = var1;
   }

   @Override
   public boolean continueLoading(long var1) {
      boolean var12 = false;

      while (true) {
         long var10 = this.getNextLoadPositionUs();
         if (var10 == Long.MIN_VALUE) {
            break;
         }

         SequenceableLoader[] var15 = this.loaders;
         int var7 = var15.length;
         int var4 = 0;
         boolean var3 = false;

         while (var4 < var7) {
            SequenceableLoader var14 = var15[var4];
            long var8 = var14.getNextLoadPositionUs();
            boolean var6;
            if (var8 != Long.MIN_VALUE && var8 <= var1) {
               var6 = true;
            } else {
               var6 = false;
            }

            boolean var5;
            label30: {
               if (var8 != var10) {
                  var5 = var3;
                  if (!var6) {
                     break label30;
                  }
               }

               var5 = var3 | var14.continueLoading(var1);
            }

            var4++;
            var3 = var5;
         }

         boolean var13 = var12 | var3;
         var12 = var13;
         if (!var3) {
            var12 = var13;
            break;
         }
      }

      return var12;
   }

   @Override
   public final long getBufferedPositionUs() {
      SequenceableLoader[] var9 = this.loaders;
      int var2 = var9.length;
      int var1 = 0;
      long var3 = Long.MAX_VALUE;

      while (var1 < var2) {
         long var7 = var9[var1].getBufferedPositionUs();
         long var5 = var3;
         if (var7 != Long.MIN_VALUE) {
            var5 = Math.min(var3, var7);
         }

         var1++;
         var3 = var5;
      }

      long var10 = var3;
      if (var3 == Long.MAX_VALUE) {
         var10 = Long.MIN_VALUE;
      }

      return var10;
   }

   @Override
   public final long getNextLoadPositionUs() {
      SequenceableLoader[] var9 = this.loaders;
      int var2 = var9.length;
      int var1 = 0;
      long var3 = Long.MAX_VALUE;

      while (var1 < var2) {
         long var7 = var9[var1].getNextLoadPositionUs();
         long var5 = var3;
         if (var7 != Long.MIN_VALUE) {
            var5 = Math.min(var3, var7);
         }

         var1++;
         var3 = var5;
      }

      long var10 = var3;
      if (var3 == Long.MAX_VALUE) {
         var10 = Long.MIN_VALUE;
      }

      return var10;
   }

   @Override
   public boolean isLoading() {
      SequenceableLoader[] var3 = this.loaders;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         if (var3[var1].isLoading()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public final void reevaluateBuffer(long var1) {
      SequenceableLoader[] var5 = this.loaders;
      int var4 = var5.length;

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3].reevaluateBuffer(var1);
      }
   }
}
