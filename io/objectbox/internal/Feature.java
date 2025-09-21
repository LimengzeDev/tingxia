package io.objectbox.internal;

public enum Feature {
   ADMIN,
   DEBUG_LOG,
   RESULT_ARRAY,
   SYNC,
   SYNC_SERVER,
   TIME_SERIES,
   TREES;

   private static final Feature[] $VALUES;
   public final int id;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Feature var3 = new Feature(1);
      RESULT_ARRAY = var3;
      Feature var5 = new Feature(2);
      TIME_SERIES = var5;
      Feature var1 = new Feature(3);
      SYNC = var1;
      Feature var0 = new Feature(4);
      DEBUG_LOG = var0;
      Feature var4 = new Feature(5);
      ADMIN = var4;
      Feature var6 = new Feature(6);
      TREES = var6;
      Feature var2 = new Feature(7);
      SYNC_SERVER = var2;
      $VALUES = new Feature[]{var3, var5, var1, var0, var4, var6, var2};
   }

   private Feature(int var3) {
      this.id = var3;
   }
}
