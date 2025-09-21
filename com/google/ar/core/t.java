package com.google.ar.core;

enum t {
   a,
   b,
   c;

   private static final t[] d;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      t var2 = new t();
      a = var2;
      t var1 = new t();
      b = var1;
      t var0 = new t();
      c = var0;
      d = new t[]{var2, var1, var0};
   }
}
