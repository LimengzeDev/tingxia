package androidx.core.util

import android.util.Half

public inline fun Double.toHalf(): Half {
   var var2: Half = Half.valueOf((float)var0);
   return var2;
}

public inline fun Float.toHalf(): Half {
   var var1: Half = Half.valueOf(var0);
   return var1;
}

public inline fun String.toHalf(): Half {
   var var1: Half = Half.valueOf(var0);
   return var1;
}

public inline fun Short.toHalf(): Half {
   var var1: Half = Half.valueOf(var0);
   return var1;
}

