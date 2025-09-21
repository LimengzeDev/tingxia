package androidx.core.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collection;

public final class PathUtils {
   private PathUtils() {
   }

   public static Collection<PathSegment> flatten(Path var0) {
      return flatten(var0, 0.5F);
   }

   public static Collection<PathSegment> flatten(Path var0, float var1) {
      float[] var12 = var0.approximate(var1);
      int var8 = var12.length / 3;
      ArrayList var11 = new ArrayList(var8);

      for (int var7 = 1; var7 < var8; var7++) {
         int var10 = var7 * 3;
         int var9 = (var7 - 1) * 3;
         float var6 = var12[var10];
         var1 = var12[var10 + 1];
         float var5 = var12[var10 + 2];
         float var3 = var12[var9];
         float var4 = var12[var9 + 1];
         float var2 = var12[var9 + 2];
         if (var6 != var3 && (var1 != var4 || var5 != var2)) {
            var11.add(new PathSegment(new PointF(var4, var2), var3, new PointF(var1, var5), var6));
         }
      }

      return var11;
   }
}
