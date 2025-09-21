package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public final class zak implements Callback {
   final ArrayList<GoogleApiClient.ConnectionCallbacks> zaa;
   @NotOnlyInitialized
   private final zaj zab;
   private final ArrayList<GoogleApiClient.ConnectionCallbacks> zac = new ArrayList<>();
   private final ArrayList<GoogleApiClient.OnConnectionFailedListener> zad;
   private volatile boolean zae;
   private final AtomicInteger zaf;
   private boolean zag;
   private final Handler zah;
   private final Object zai;

   public zak(Looper var1, zaj var2) {
      this.zaa = new ArrayList<>();
      this.zad = new ArrayList<>();
      this.zae = false;
      this.zaf = new AtomicInteger(0);
      this.zag = false;
      this.zai = new Object();
      this.zab = var2;
      this.zah = new com.google.android.gms.internal.base.zaq(var1, this);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean handleMessage(Message var1) {
      if (var1.what == 1) {
         GoogleApiClient.ConnectionCallbacks var18 = (GoogleApiClient.ConnectionCallbacks)var1.obj;
         Object var17 = this.zai;
         synchronized (var17){} // $VF: monitorenter 

         Throwable var10000;
         label114: {
            try {
               if (this.zae && this.zab.isConnected() && this.zac.contains(var18)) {
                  var18.onConnected(null);
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label114;
            }

            label111:
            try {
               // $VF: monitorexit
               return true;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var20 = false;
               break label111;
            }
         }

         while (true) {
            Throwable var19 = var10000;

            try {
               // $VF: monitorexit
               throw var19;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var21 = false;
               continue;
            }
         }
      } else {
         int var2 = var1.what;
         StringBuilder var16 = new StringBuilder(45);
         var16.append("Don't know how to handle message: ");
         var16.append(var2);
         Exception var3 = new Exception();
         Log.wtf("GmsClientEvents", var16.toString(), var3);
         return false;
      }
   }

   public final void zaa() {
      this.zae = false;
      this.zaf.incrementAndGet();
   }

   public final void zab() {
      this.zae = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zac(ConnectionResult var1) {
      Preconditions.checkHandlerThread(this.zah, "onConnectionFailure must only be called on the Handler thread");
      this.zah.removeMessages(1);
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label314: {
         int var2;
         Iterator var49;
         try {
            ArrayList var4 = new ArrayList<>(this.zad);
            var2 = this.zaf.get();
            var49 = var4.iterator();
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var10001 = false;
            break label314;
         }

         label308: {
            while (true) {
               GoogleApiClient.OnConnectionFailedListener var5;
               try {
                  if (!var49.hasNext()) {
                     break;
                  }

                  var5 = (GoogleApiClient.OnConnectionFailedListener)var49.next();
                  if (!this.zae || this.zaf.get() != var2) {
                     break label308;
                  }
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var50 = false;
                  break label314;
               }

               try {
                  if (this.zad.contains(var5)) {
                     var5.onConnectionFailed(var1);
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var52 = false;
                  break label314;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var53 = false;
               break label314;
            }
         }

         label286:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var51 = false;
            break label286;
         }
      }

      while (true) {
         Throwable var48 = var10000;

         try {
            // $VF: monitorexit
            throw var48;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var54 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zad(Bundle var1) {
      Preconditions.checkHandlerThread(this.zah, "onConnectionSuccess must only be called on the Handler thread");
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label258: {
         int var2;
         Iterator var37;
         try {
            Preconditions.checkState(this.zag ^ true);
            this.zah.removeMessages(1);
            this.zag = true;
            Preconditions.checkState(this.zaa.isEmpty());
            ArrayList var4 = new ArrayList<>(this.zac);
            var2 = this.zaf.get();
            var37 = var4.iterator();
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label258;
         }

         while (true) {
            GoogleApiClient.ConnectionCallbacks var5;
            label249:
            try {
               if (var37.hasNext()) {
                  var5 = (GoogleApiClient.ConnectionCallbacks)var37.next();
                  if (this.zae && this.zab.isConnected() && this.zaf.get() == var2) {
                     break label249;
                  }
               }
               break;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var38 = false;
               break label258;
            }

            try {
               if (!this.zaa.contains(var5)) {
                  var5.onConnected(var1);
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var40 = false;
               break label258;
            }
         }

         label232:
         try {
            this.zaa.clear();
            this.zag = false;
            // $VF: monitorexit
            return;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var39 = false;
            break label232;
         }
      }

      while (true) {
         Throwable var36 = var10000;

         try {
            // $VF: monitorexit
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var41 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zae(int var1) {
      Preconditions.checkHandlerThread(this.zah, "onUnintentionalDisconnection must only be called on the Handler thread");
      this.zah.removeMessages(1);
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label245: {
         int var2;
         Iterator var5;
         try {
            this.zag = true;
            ArrayList var4 = new ArrayList<>(this.zac);
            var2 = this.zaf.get();
            var5 = var4.iterator();
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label245;
         }

         while (true) {
            GoogleApiClient.ConnectionCallbacks var36;
            label236:
            try {
               if (var5.hasNext()) {
                  var36 = (GoogleApiClient.ConnectionCallbacks)var5.next();
                  if (this.zae && this.zaf.get() == var2) {
                     break label236;
                  }
               }
               break;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var38 = false;
               break label245;
            }

            try {
               if (this.zac.contains(var36)) {
                  var36.onConnectionSuspended(var1);
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var40 = false;
               break label245;
            }
         }

         label221:
         try {
            this.zaa.clear();
            this.zag = false;
            // $VF: monitorexit
            return;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var39 = false;
            break label221;
         }
      }

      while (true) {
         Throwable var37 = var10000;

         try {
            // $VF: monitorexit
            throw var37;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var41 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zaf(GoogleApiClient.ConnectionCallbacks var1) {
      Preconditions.checkNotNull(var1);
      Handler var3 = (Handler)this.zai;
      synchronized (var3){} // $VF: monitorenter 

      label166: {
         Throwable var10000;
         label167: {
            label159: {
               try {
                  if (this.zac.contains(var1)) {
                     String var5 = String.valueOf(var1);
                     int var2 = String.valueOf(var5).length();
                     StringBuilder var4 = new StringBuilder(var2 + 62);
                     var4.append("registerConnectionCallbacks(): listener ");
                     var4.append(var5);
                     var4.append(" is already registered");
                     Log.w("GmsClientEvents", var4.toString());
                     break label159;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label167;
               }

               try {
                  this.zac.add(var1);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var28 = false;
                  break label167;
               }
            }

            label150:
            try {
               // $VF: monitorexit
               break label166;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var29 = false;
               break label150;
            }
         }

         while (true) {
            Throwable var26 = var10000;

            try {
               // $VF: monitorexit
               throw var26;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var30 = false;
               continue;
            }
         }
      }

      if (this.zab.isConnected()) {
         var3 = this.zah;
         var3.sendMessage(var3.obtainMessage(1, var1));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zag(GoogleApiClient.OnConnectionFailedListener var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label145: {
         label139: {
            try {
               if (this.zad.contains(var1)) {
                  String var4 = String.valueOf(var1);
                  int var2 = String.valueOf(var4).length();
                  StringBuilder var25 = new StringBuilder(var2 + 67);
                  var25.append("registerConnectionFailedListener(): listener ");
                  var25.append(var4);
                  var25.append(" is already registered");
                  Log.w("GmsClientEvents", var25.toString());
                  break label139;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label145;
            }

            try {
               this.zad.add(var1);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var27 = false;
               break label145;
            }
         }

         label130:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var28 = false;
            break label130;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var29 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zah(GoogleApiClient.ConnectionCallbacks var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label151: {
         label145: {
            try {
               if (!this.zac.remove(var1)) {
                  String var25 = String.valueOf(var1);
                  int var2 = String.valueOf(var25).length();
                  StringBuilder var4 = new StringBuilder(var2 + 52);
                  var4.append("unregisterConnectionCallbacks(): listener ");
                  var4.append(var25);
                  var4.append(" not found");
                  Log.w("GmsClientEvents", var4.toString());
                  break label145;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label151;
            }

            try {
               if (this.zag) {
                  this.zaa.add(var1);
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var27 = false;
               break label151;
            }
         }

         label136:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var28 = false;
            break label136;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var29 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zai(GoogleApiClient.OnConnectionFailedListener var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.zai;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!this.zad.remove(var1)) {
               String var17 = String.valueOf(var1);
               int var2 = String.valueOf(var17).length();
               StringBuilder var4 = new StringBuilder(var2 + 57);
               var4.append("unregisterConnectionFailedListener(): listener ");
               var4.append(var17);
               var4.append(" not found");
               Log.w("GmsClientEvents", var4.toString());
            }
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var19 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var18 = var10000;

         try {
            // $VF: monitorexit
            throw var18;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var20 = false;
            continue;
         }
      }
   }

   public final boolean zaj(GoogleApiClient.ConnectionCallbacks param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: aload 0
      // 06: getfield com/google/android/gms/common/internal/zak.zai Ljava/lang/Object;
      // 09: astore 3
      // 0a: aload 3
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/google/android/gms/common/internal/zak.zac Ljava/util/ArrayList;
      // 10: aload 1
      // 11: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 14: istore 2
      // 15: aload 3
      // 16: monitorexit
      // 17: iload 2
      // 18: ireturn
      // 19: astore 1
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
   }

   public final boolean zak(GoogleApiClient.OnConnectionFailedListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: aload 0
      // 06: getfield com/google/android/gms/common/internal/zak.zai Ljava/lang/Object;
      // 09: astore 3
      // 0a: aload 3
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/google/android/gms/common/internal/zak.zad Ljava/util/ArrayList;
      // 10: aload 1
      // 11: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 14: istore 2
      // 15: aload 3
      // 16: monitorexit
      // 17: iload 2
      // 18: ireturn
      // 19: astore 1
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
   }
}
