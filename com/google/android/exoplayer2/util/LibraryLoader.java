package com.google.android.exoplayer2.util;

public abstract class LibraryLoader {
   private static final String TAG = "LibraryLoader";
   private boolean isAvailable;
   private boolean loadAttempted;
   private String[] nativeLibraries;

   public LibraryLoader(String... var1) {
      this.nativeLibraries = var1;
   }

   public boolean isAvailable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/android/exoplayer2/util/LibraryLoader.loadAttempted Z
      // 06: ifeq 12
      // 09: aload 0
      // 0a: getfield com/google/android/exoplayer2/util/LibraryLoader.isAvailable Z
      // 0d: istore 3
      // 0e: aload 0
      // 0f: monitorexit
      // 10: iload 3
      // 11: ireturn
      // 12: aload 0
      // 13: bipush 1
      // 14: putfield com/google/android/exoplayer2/util/LibraryLoader.loadAttempted Z
      // 17: aload 0
      // 18: getfield com/google/android/exoplayer2/util/LibraryLoader.nativeLibraries [Ljava/lang/String;
      // 1b: astore 4
      // 1d: aload 4
      // 1f: arraylength
      // 20: istore 2
      // 21: bipush 0
      // 22: istore 1
      // 23: iload 1
      // 24: iload 2
      // 25: if_icmpge 36
      // 28: aload 0
      // 29: aload 4
      // 2b: iload 1
      // 2c: aaload
      // 2d: invokevirtual com/google/android/exoplayer2/util/LibraryLoader.loadLibrary (Ljava/lang/String;)V
      // 30: iinc 1 1
      // 33: goto 23
      // 36: aload 0
      // 37: bipush 1
      // 38: putfield com/google/android/exoplayer2/util/LibraryLoader.isAvailable Z
      // 3b: goto 72
      // 3e: astore 4
      // 40: aload 0
      // 41: getfield com/google/android/exoplayer2/util/LibraryLoader.nativeLibraries [Ljava/lang/String;
      // 44: invokestatic java/util/Arrays.toString ([Ljava/lang/Object;)Ljava/lang/String;
      // 47: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4a: astore 4
      // 4c: aload 4
      // 4e: invokevirtual java/lang/String.length ()I
      // 51: ifeq 60
      // 54: ldc "Failed to load "
      // 56: aload 4
      // 58: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 5b: astore 4
      // 5d: goto 6b
      // 60: new java/lang/String
      // 63: dup
      // 64: ldc "Failed to load "
      // 66: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 69: astore 4
      // 6b: ldc "LibraryLoader"
      // 6d: aload 4
      // 6f: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;)V
      // 72: aload 0
      // 73: getfield com/google/android/exoplayer2/util/LibraryLoader.isAvailable Z
      // 76: istore 3
      // 77: aload 0
      // 78: monitorexit
      // 79: iload 3
      // 7a: ireturn
      // 7b: astore 4
      // 7d: aload 0
      // 7e: monitorexit
      // 7f: aload 4
      // 81: athrow
   }

   protected abstract void loadLibrary(String var1);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setLibraries(String... var1) {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  try {
                     if (!this.loadAttempted) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label54:
            try {
               Assertions.checkState(var2, "Cannot set libraries after loading");
               this.nativeLibraries = var1;
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label54;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }
}
