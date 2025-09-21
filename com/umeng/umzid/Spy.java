package com.umeng.umzid;

public class Spy {
   public static boolean initSuccess;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      label17:
      try {
         System.loadLibrary("umeng-spy");
         initSuccess = true;
      } catch (Throwable var2) {
         var2.printStackTrace();
         break label17;
      }
   }

   public static String getID() {
      return initSuccess ? getNativeID() : null;
   }

   public static native String getNativeID();

   public static native String getNativeLibraryVersion();

   public static String getVersion() {
      return initSuccess ? getNativeLibraryVersion() : null;
   }
}
