package androidx.core.graphics

import android.graphics.Point
import android.graphics.PointF

public inline operator fun PointF.component1(): Float {
   return var0.x;
}

public inline operator fun Point.component1(): Int {
   return var0.x;
}

public inline operator fun PointF.component2(): Float {
   return var0.y;
}

public inline operator fun Point.component2(): Int {
   return var0.y;
}

public inline operator fun Point.minus(xy: Int): Point {
   var0 = new Point(var0.x, var0.y);
   var0.offset(-var1, -var1);
   return var0;
}

public inline operator fun Point.minus(p: Point): Point {
   var0 = new Point(var0.x, var0.y);
   var0.offset(-var1.x, -var1.y);
   return var0;
}

public inline operator fun PointF.minus(xy: Float): PointF {
   var0 = new PointF(var0.x, var0.y);
   var0.offset(-var1, -var1);
   return var0;
}

public inline operator fun PointF.minus(p: PointF): PointF {
   var0 = new PointF(var0.x, var0.y);
   var0.offset(-var1.x, -var1.y);
   return var0;
}

public inline operator fun Point.plus(xy: Int): Point {
   var0 = new Point(var0.x, var0.y);
   var0.offset(var1, var1);
   return var0;
}

public inline operator fun Point.plus(p: Point): Point {
   var0 = new Point(var0.x, var0.y);
   var0.offset(var1.x, var1.y);
   return var0;
}

public inline operator fun PointF.plus(xy: Float): PointF {
   var0 = new PointF(var0.x, var0.y);
   var0.offset(var1, var1);
   return var0;
}

public inline operator fun PointF.plus(p: PointF): PointF {
   var0 = new PointF(var0.x, var0.y);
   var0.offset(var1.x, var1.y);
   return var0;
}

public inline fun PointF.toPoint(): Point {
   return new Point((int)var0.x, (int)var0.y);
}

public inline fun Point.toPointF(): PointF {
   return new PointF(var0);
}

public inline operator fun Point.unaryMinus(): Point {
   return new Point(-var0.x, -var0.y);
}

public inline operator fun PointF.unaryMinus(): PointF {
   return new PointF(-var0.x, -var0.y);
}

