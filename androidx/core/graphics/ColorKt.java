package androidx.core.graphics

import android.graphics.Color
import android.graphics.ColorSpace
import android.graphics.ColorSpace.Named

public final val alpha: Int
   public final inline get() {
      return var0 shr 24 and 255;
   }

public final val alpha: Float
   public final inline get() {
      return Color.alpha(var0);
   }

public final val blue: Int
   public final inline get() {
      return var0 and 255;
   }

public final val blue: Float
   public final inline get() {
      return Color.blue(var0);
   }

public final val colorSpace: ColorSpace
   public final inline get() {
      var var2: ColorSpace = Color.colorSpace(var0);
      return var2;
   }

public final val green: Int
   public final inline get() {
      return var0 shr 8 and 255;
   }

public final val green: Float
   public final inline get() {
      return Color.green(var0);
   }

public final val isSrgb: Boolean
   public final inline get() {
      return Color.isSrgb(var0);
   }

public final val isWideGamut: Boolean
   public final inline get() {
      return Color.isWideGamut(var0);
   }

public final val luminance: Float
   public final inline get() {
      return Color.luminance(var0);
   }

public final val luminance: Float
   public final inline get() {
      return Color.luminance(var0);
   }

public final val red: Int
   public final inline get() {
      return var0 shr 16 and 255;
   }

public final val red: Float
   public final inline get() {
      return Color.red(var0);
   }

public inline operator fun Long.component1(): Float {
   return Color.red(var0);
}

public inline operator fun Color.component1(): Float {
   return var0.getComponent(0);
}

public inline operator fun Int.component1(): Int {
   return var0 shr 24 and 255;
}

public inline operator fun Long.component2(): Float {
   return Color.green(var0);
}

public inline operator fun Color.component2(): Float {
   return var0.getComponent(1);
}

public inline operator fun Int.component2(): Int {
   return var0 shr 16 and 255;
}

public inline operator fun Long.component3(): Float {
   return Color.blue(var0);
}

public inline operator fun Color.component3(): Float {
   return var0.getComponent(2);
}

public inline operator fun Int.component3(): Int {
   return var0 shr 8 and 255;
}

public inline operator fun Long.component4(): Float {
   return Color.alpha(var0);
}

public inline operator fun Color.component4(): Float {
   return var0.getComponent(3);
}

public inline operator fun Int.component4(): Int {
   return var0 and 255;
}

public inline infix fun Int.convertTo(colorSpace: Named): Long {
   return Color.convert(var0, ColorSpace.get(var1));
}

public inline infix fun Int.convertTo(colorSpace: ColorSpace): Long {
   return Color.convert(var0, var1);
}

public inline infix fun Long.convertTo(colorSpace: Named): Long {
   return Color.convert(var0, ColorSpace.get(var2));
}

public inline infix fun Long.convertTo(colorSpace: ColorSpace): Long {
   return Color.convert(var0, var2);
}

public inline infix fun Color.convertTo(colorSpace: Named): Color {
   var0 = var0.convert(ColorSpace.get(var1));
   return var0;
}

public inline infix fun Color.convertTo(colorSpace: ColorSpace): Color {
   var0 = var0.convert(var1);
   return var0;
}

public operator fun Color.plus(c: Color): Color {
   var0 = ColorUtils.compositeColors(var1, var0);
   return var0;
}

public inline fun Int.toColor(): Color {
   var var1: Color = Color.valueOf(var0);
   return var1;
}

public inline fun Long.toColor(): Color {
   var var2: Color = Color.valueOf(var0);
   return var2;
}

public inline fun Long.toColorInt(): Int {
   return Color.toArgb(var0);
}

public inline fun String.toColorInt(): Int {
   return Color.parseColor(var0);
}

public inline fun Int.toColorLong(): Long {
   return Color.pack(var0);
}

