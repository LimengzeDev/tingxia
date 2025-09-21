package androidx.core.graphics

import android.graphics.Paint

public inline fun Paint.setBlendMode(blendModeCompat: BlendModeCompat?): Boolean {
   return PaintCompat.setBlendMode(var0, var1);
}

