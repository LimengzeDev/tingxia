package androidx.core.graphics

import android.graphics.Matrix
import android.graphics.Point
import android.graphics.PointF
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Region
import android.graphics.Region.Op

public inline infix fun Rect.and(r: Rect): Rect {
   var0 = new Rect(var0);
   var0.intersect(var1);
   return var0;
}

public inline infix fun RectF.and(r: RectF): RectF {
   var0 = new RectF(var0);
   var0.intersect(var1);
   return var0;
}

public inline operator fun RectF.component1(): Float {
   return var0.left;
}

public inline operator fun Rect.component1(): Int {
   return var0.left;
}

public inline operator fun RectF.component2(): Float {
   return var0.top;
}

public inline operator fun Rect.component2(): Int {
   return var0.top;
}

public inline operator fun RectF.component3(): Float {
   return var0.right;
}

public inline operator fun Rect.component3(): Int {
   return var0.right;
}

public inline operator fun RectF.component4(): Float {
   return var0.bottom;
}

public inline operator fun Rect.component4(): Int {
   return var0.bottom;
}

public inline operator fun Rect.contains(p: Point): Boolean {
   return var0.contains(var1.x, var1.y);
}

public inline operator fun RectF.contains(p: PointF): Boolean {
   return var0.contains(var1.x, var1.y);
}

public inline operator fun Rect.minus(xy: Int): Rect {
   var0 = new Rect(var0);
   var0.offset(-var1, -var1);
   return var0;
}

public inline operator fun Rect.minus(xy: Point): Rect {
   var0 = new Rect(var0);
   var0.offset(-var1.x, -var1.y);
   return var0;
}

public inline operator fun RectF.minus(xy: Float): RectF {
   var0 = new RectF(var0);
   var0.offset(-var1, -var1);
   return var0;
}

public inline operator fun RectF.minus(xy: PointF): RectF {
   var0 = new RectF(var0);
   var0.offset(-var1.x, -var1.y);
   return var0;
}

public inline operator fun Rect.minus(r: Rect): Region {
   var var2: Region = new Region(var0);
   var2.op(var1, Op.DIFFERENCE);
   return var2;
}

public inline operator fun RectF.minus(r: RectF): Region {
   var var2: Rect = new Rect();
   var0.roundOut(var2);
   var var3: Region = new Region(var2);
   var2 = new Rect();
   var1.roundOut(var2);
   var3.op(var2, Op.DIFFERENCE);
   return var3;
}

public inline infix fun Rect.or(r: Rect): Rect {
   var0 = new Rect(var0);
   var0.union(var1);
   return var0;
}

public inline infix fun RectF.or(r: RectF): RectF {
   var0 = new RectF(var0);
   var0.union(var1);
   return var0;
}

public inline operator fun Rect.plus(xy: Int): Rect {
   var0 = new Rect(var0);
   var0.offset(var1, var1);
   return var0;
}

public inline operator fun Rect.plus(xy: Point): Rect {
   var0 = new Rect(var0);
   var0.offset(var1.x, var1.y);
   return var0;
}

public inline operator fun Rect.plus(r: Rect): Rect {
   var0 = new Rect(var0);
   var0.union(var1);
   return var0;
}

public inline operator fun RectF.plus(xy: Float): RectF {
   var0 = new RectF(var0);
   var0.offset(var1, var1);
   return var0;
}

public inline operator fun RectF.plus(xy: PointF): RectF {
   var0 = new RectF(var0);
   var0.offset(var1.x, var1.y);
   return var0;
}

public inline operator fun RectF.plus(r: RectF): RectF {
   var0 = new RectF(var0);
   var0.union(var1);
   return var0;
}

public inline operator fun Rect.times(factor: Int): Rect {
   var0 = new Rect(var0);
   var0.top *= var1;
   var0.left *= var1;
   var0.right *= var1;
   var0.bottom *= var1;
   return var0;
}

public inline operator fun RectF.times(factor: Float): RectF {
   var0 = new RectF(var0);
   var0.top *= var1;
   var0.left *= var1;
   var0.right *= var1;
   var0.bottom *= var1;
   return var0;
}

public inline operator fun RectF.times(factor: Int): RectF {
   var var2: Float = (float)var1;
   var0 = new RectF(var0);
   var0.top *= var2;
   var0.left *= var2;
   var0.right *= var2;
   var0.bottom *= var2;
   return var0;
}

public inline fun RectF.toRect(): Rect {
   var var1: Rect = new Rect();
   var0.roundOut(var1);
   return var1;
}

public inline fun Rect.toRectF(): RectF {
   return new RectF(var0);
}

public inline fun Rect.toRegion(): Region {
   return new Region(var0);
}

public inline fun RectF.toRegion(): Region {
   var var1: Rect = new Rect();
   var0.roundOut(var1);
   return new Region(var1);
}

public inline fun RectF.transform(m: Matrix): RectF {
   var1.mapRect(var0);
   return var0;
}

public inline infix fun Rect.xor(r: Rect): Region {
   var var2: Region = new Region(var0);
   var2.op(var1, Op.XOR);
   return var2;
}

public inline infix fun RectF.xor(r: RectF): Region {
   var var2: Rect = new Rect();
   var0.roundOut(var2);
   var var3: Region = new Region(var2);
   var2 = new Rect();
   var1.roundOut(var2);
   var3.op(var2, Op.XOR);
   return var3;
}

