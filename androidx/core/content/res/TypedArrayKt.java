package androidx.core.content.res

import android.content.res.ColorStateList
import android.content.res.TypedArray
import android.graphics.Typeface
import android.graphics.drawable.Drawable

private fun TypedArray.checkAttribute(index: Int) {
   if (!var0.hasValue(var1)) {
      throw new IllegalArgumentException("Attribute not defined in set.");
   }
}

public fun TypedArray.getBooleanOrThrow(index: Int): Boolean {
   checkAttribute(var0, var1);
   return var0.getBoolean(var1, false);
}

public fun TypedArray.getColorOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getColor(var1, 0);
}

public fun TypedArray.getColorStateListOrThrow(index: Int): ColorStateList {
   checkAttribute(var0, var1);
   var var2: ColorStateList = var0.getColorStateList(var1);
   if (var2 != null) {
      return var2;
   } else {
      throw (new IllegalStateException("Attribute value was not a color or color state list.".toString())) as java.lang.Throwable;
   }
}

public fun TypedArray.getDimensionOrThrow(index: Int): Float {
   checkAttribute(var0, var1);
   return var0.getDimension(var1, 0.0F);
}

public fun TypedArray.getDimensionPixelOffsetOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getDimensionPixelOffset(var1, 0);
}

public fun TypedArray.getDimensionPixelSizeOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getDimensionPixelSize(var1, 0);
}

public fun TypedArray.getDrawableOrThrow(index: Int): Drawable {
   checkAttribute(var0, var1);
   var var2: Drawable = var0.getDrawable(var1);
   return var2;
}

public fun TypedArray.getFloatOrThrow(index: Int): Float {
   checkAttribute(var0, var1);
   return var0.getFloat(var1, 0.0F);
}

public fun TypedArray.getFontOrThrow(index: Int): Typeface {
   checkAttribute(var0, var1);
   var var2: Typeface = var0.getFont(var1);
   return var2;
}

public fun TypedArray.getIntOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getInt(var1, 0);
}

public fun TypedArray.getIntegerOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getInteger(var1, 0);
}

public fun TypedArray.getResourceIdOrThrow(index: Int): Int {
   checkAttribute(var0, var1);
   return var0.getResourceId(var1, 0);
}

public fun TypedArray.getStringOrThrow(index: Int): String {
   checkAttribute(var0, var1);
   var var2: java.lang.String = var0.getString(var1);
   if (var2 != null) {
      return var2;
   } else {
      throw (new IllegalStateException("Attribute value could not be coerced to String.".toString())) as java.lang.Throwable;
   }
}

public fun TypedArray.getTextArrayOrThrow(index: Int): Array<CharSequence> {
   checkAttribute(var0, var1);
   var var2: Array<java.lang.CharSequence> = var0.getTextArray(var1);
   return var2;
}

public fun TypedArray.getTextOrThrow(index: Int): CharSequence {
   checkAttribute(var0, var1);
   var var2: java.lang.CharSequence = var0.getText(var1);
   if (var2 != null) {
      return var2;
   } else {
      throw (new IllegalStateException("Attribute value could not be coerced to CharSequence.".toString())) as java.lang.Throwable;
   }
}

public inline fun <R> TypedArray.use(block: (TypedArray) -> R): R {
   var var2: Any = var1.invoke(var0);
   var0.recycle();
   return (R)var2;
}

