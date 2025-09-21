package androidx.core.util

import android.util.Size
import android.util.SizeF

public inline operator fun SizeF.component1(): Float {
   return var0.getWidth();
}

public inline operator fun Size.component1(): Int {
   return var0.getWidth();
}

public inline operator fun SizeF.component2(): Float {
   return var0.getHeight();
}

public inline operator fun Size.component2(): Int {
   return var0.getHeight();
}

