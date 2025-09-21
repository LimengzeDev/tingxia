package org.jaudiotagger.audio.aiff;

public class ExtDouble {
   byte[] _rawData;

   public ExtDouble(byte[] var1) {
      this._rawData = var1;
   }

   public double toDouble() {
      byte[] var14 = this._rawData;
      byte var9 = var14[0];
      byte var8 = var14[0];
      byte var7 = var14[1];
      long var10 = 0L;
      byte var6 = 55;

      for (int var5 = 2; var5 < 9; var5++) {
         var10 |= ((long)this._rawData[var5] & 255L) << var6;
         var6 -= 8;
      }

      long var12 = (long)(this._rawData[9] >>> 1);
      double var3 = Math.pow(2.0, (double)(((var7 | var8 << 8) & 32767) - 16445)) * (double)(var10 | var12);
      double var1 = var3;
      if (var9 >> 7 != 0) {
         var1 = -var3;
      }

      return var1;
   }
}
