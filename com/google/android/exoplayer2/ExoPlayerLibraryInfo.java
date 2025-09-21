package com.google.android.exoplayer2;

import java.util.HashSet;

public final class ExoPlayerLibraryInfo {
   public static final boolean ASSERTIONS_ENABLED = true;
   public static final String TAG = "ExoPlayerLib";
   public static final boolean TRACE_ENABLED = true;
   public static final String VERSION = "2.17.1";
   public static final int VERSION_INT = 2017001;
   public static final String VERSION_SLASHY = "ExoPlayerLib/2.17.1";
   private static final HashSet<String> registeredModules = new HashSet<>();
   private static String registeredModulesString = "goog.exo.core";

   private ExoPlayerLibraryInfo() {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void registerModule(String var0) {
      Class<ExoPlayerLibraryInfo> var3 = ExoPlayerLibraryInfo.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         if (registeredModules.add(var0)) {
            String var4 = registeredModulesString;
            int var2 = String.valueOf(var4).length();
            int var1 = String.valueOf(var0).length();
            StringBuilder var5 = new StringBuilder(var2 + 2 + var1);
            var5.append(var4);
            var5.append(", ");
            var5.append(var0);
            registeredModulesString = var5.toString();
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String registeredModules() {
      Class<ExoPlayerLibraryInfo> var0 = ExoPlayerLibraryInfo.class;
      synchronized (var0){} // $VF: monitorenter 

      String var1;
      try {
         var1 = registeredModulesString;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
