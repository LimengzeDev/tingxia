package com.google.firebase.platforminfo;

import java.util.HashSet;
import java.util.Set;

public class GlobalLibraryVersionRegistrar {
   private static volatile GlobalLibraryVersionRegistrar INSTANCE;
   private final Set<LibraryVersion> infos = new HashSet<>();

   GlobalLibraryVersionRegistrar() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static GlobalLibraryVersionRegistrar getInstance() {
      GlobalLibraryVersionRegistrar var1 = INSTANCE;
      if (var1 == null) {
         Class<GlobalLibraryVersionRegistrar> var2 = GlobalLibraryVersionRegistrar.class;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label150: {
            try {
               var1 = INSTANCE;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label150;
            }

            GlobalLibraryVersionRegistrar var0 = var1;
            if (var1 == null) {
               try {
                  var0 = new GlobalLibraryVersionRegistrar();
                  INSTANCE = var0;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               return var0;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               break label137;
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   Set<LibraryVersion> getRegisteredVersions() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/platforminfo/GlobalLibraryVersionRegistrar.infos Ljava/util/Set;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/firebase/platforminfo/GlobalLibraryVersionRegistrar.infos Ljava/util/Set;
      // 0b: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 0e: astore 2
      // 0f: aload 1
      // 10: monitorexit
      // 11: aload 2
      // 12: areturn
      // 13: astore 2
      // 14: aload 1
      // 15: monitorexit
      // 16: aload 2
      // 17: athrow
   }

   public void registerVersion(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/platforminfo/GlobalLibraryVersionRegistrar.infos Ljava/util/Set;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/firebase/platforminfo/GlobalLibraryVersionRegistrar.infos Ljava/util/Set;
      // 0b: aload 1
      // 0c: aload 2
      // 0d: invokestatic com/google/firebase/platforminfo/LibraryVersion.create (Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/platforminfo/LibraryVersion;
      // 10: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 15: pop
      // 16: aload 3
      // 17: monitorexit
      // 18: return
      // 19: astore 1
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
   }
}
