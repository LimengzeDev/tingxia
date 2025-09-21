package androidx.core.location

import android.location.Location

public inline operator fun Location.component1(): Double {
   return var0.getLatitude();
}

public inline operator fun Location.component2(): Double {
   return var0.getLongitude();
}

