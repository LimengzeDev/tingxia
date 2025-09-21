package androidx.core.graphics

import android.graphics.Path
import android.graphics.Path.Op

public inline infix fun Path.and(p: Path): Path {
   var var2: Path = new Path();
   var2.op(var0, var1, Op.INTERSECT);
   return var2;
}

public fun Path.flatten(error: Float): Iterable<PathSegment> {
   var var2: java.util.Collection = PathUtils.flatten(var0, var1);
   return var2;
}

@JvmSynthetic
fun `flatten$default`(var0: Path, var1: Float, var2: Int, var3: Any): java.lang.Iterable {
   if ((var2 and 1) != 0) {
      var1 = 0.5F;
   }

   return flatten(var0, var1);
}

public inline operator fun Path.minus(p: Path): Path {
   var0 = new Path(var0);
   var0.op(var1, Op.DIFFERENCE);
   return var0;
}

public inline infix fun Path.or(p: Path): Path {
   var0 = new Path(var0);
   var0.op(var1, Op.UNION);
   return var0;
}

public inline operator fun Path.plus(p: Path): Path {
   var0 = new Path(var0);
   var0.op(var1, Op.UNION);
   return var0;
}

public inline infix fun Path.xor(p: Path): Path {
   var0 = new Path(var0);
   var0.op(var1, Op.XOR);
   return var0;
}

