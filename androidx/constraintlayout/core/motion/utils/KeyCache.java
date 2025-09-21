package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;
import java.util.HashMap;

public class KeyCache {
   HashMap<Object, HashMap<String, float[]>> map = new HashMap<>();

   public float getFloatValue(Object var1, String var2, int var3) {
      if (!this.map.containsKey(var1)) {
         return Float.NaN;
      } else {
         var1 = this.map.get(var1);
         if (var1 != null && var1.containsKey(var2)) {
            float[] var5 = (float[])var1.get(var2);
            if (var5 == null) {
               return Float.NaN;
            }

            if (var5.length > var3) {
               return var5[var3];
            }
         }

         return Float.NaN;
      }
   }

   public void setFloatValue(Object var1, String var2, int var3, float var4) {
      if (!this.map.containsKey(var1)) {
         HashMap var6 = new HashMap();
         float[] var5 = new float[var3 + 1];
         var5[var3] = var4;
         var6.put(var2, var5);
         this.map.put(var1, var6);
      } else {
         HashMap var9 = this.map.get(var1);
         HashMap var8 = var9;
         if (var9 == null) {
            var8 = new HashMap();
         }

         if (!var8.containsKey(var2)) {
            float[] var10 = new float[var3 + 1];
            var10[var3] = var4;
            var8.put(var2, var10);
            this.map.put(var1, var8);
         } else {
            float[] var11 = (float[])var8.get(var2);
            var1 = var11;
            if (var11 == null) {
               var1 = new float[0];
            }

            float[] var12 = var1;
            if (var1.length <= var3) {
               var12 = Arrays.copyOf(var1, var3 + 1);
            }

            var12[var3] = var4;
            var8.put(var2, var12);
         }
      }
   }
}
