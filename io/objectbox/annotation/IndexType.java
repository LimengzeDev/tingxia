package io.objectbox.annotation;

public enum IndexType {
   DEFAULT,
   HASH,
   HASH64,
   VALUE;
   private static final IndexType[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      IndexType var0 = new IndexType();
      DEFAULT = var0;
      IndexType var1 = new IndexType();
      VALUE = var1;
      IndexType var2 = new IndexType();
      HASH = var2;
      IndexType var3 = new IndexType();
      HASH64 = var3;
      $VALUES = new IndexType[]{var0, var1, var2, var3};
   }
}
