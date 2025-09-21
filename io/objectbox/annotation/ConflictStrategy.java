package io.objectbox.annotation;

public enum ConflictStrategy {
   FAIL,
   REPLACE;
   private static final ConflictStrategy[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ConflictStrategy var0 = new ConflictStrategy();
      FAIL = var0;
      ConflictStrategy var1 = new ConflictStrategy();
      REPLACE = var1;
      $VALUES = new ConflictStrategy[]{var0, var1};
   }
}
