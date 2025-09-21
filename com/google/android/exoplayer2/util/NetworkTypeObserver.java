package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

public final class NetworkTypeObserver {
   private static NetworkTypeObserver staticInstance;
   private final CopyOnWriteArrayList<WeakReference<NetworkTypeObserver.Listener>> listeners;
   private final Handler mainHandler = new Handler(Looper.getMainLooper());
   private int networkType;
   private final Object networkTypeLock;

   private NetworkTypeObserver(Context var1) {
      this.listeners = new CopyOnWriteArrayList<>();
      this.networkTypeLock = new Object();
      this.networkType = 0;
      IntentFilter var2 = new IntentFilter();
      var2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
      var1.registerReceiver(new NetworkTypeObserver.Receiver(this), var2);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NetworkTypeObserver getInstance(Context var0) {
      Class<NetworkTypeObserver> var1 = NetworkTypeObserver.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (staticInstance == null) {
            NetworkTypeObserver var2 = new NetworkTypeObserver(var0);
            staticInstance = var2;
         }

         var5 = staticInstance;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   private static int getMobileNetworkType(NetworkInfo var0) {
      switch (var0.getSubtype()) {
         case 1:
         case 2:
            return 3;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 14:
         case 15:
         case 17:
            return 4;
         case 13:
            return 5;
         case 16:
         case 19:
         default:
            return 6;
         case 18:
            return 2;
         case 20:
            byte var1;
            if (Util.SDK_INT >= 29) {
               var1 = 9;
            } else {
               var1 = 0;
            }

            return var1;
      }
   }

   private static int getNetworkTypeFromConnectivityManager(Context var0) {
      ConnectivityManager var4 = (ConnectivityManager)var0.getSystemService("connectivity");
      int var1 = 0;
      if (var4 == null) {
         return 0;
      } else {
         try {
            var5 = var4.getActiveNetworkInfo();
         } catch (SecurityException var3) {
            return var1;
         }

         byte var2 = 1;
         var1 = var2;
         if (var5 != null) {
            if (var5.isConnected()) {
               var1 = var5.getType();
               if (var1 != 0) {
                  if (var1 == 1) {
                     return 2;
                  }

                  if (var1 != 4 && var1 != 5) {
                     if (var1 != 6) {
                        if (var1 != 9) {
                           return 8;
                        }

                        return 7;
                     }

                     return 5;
                  }
               }

               return getMobileNetworkType(var5);
            }

            var1 = var2;
         }

         return var1;
      }
   }

   private void removeClearedReferences() {
      for (WeakReference var1 : this.listeners) {
         if (var1.get() == null) {
            this.listeners.remove(var1);
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void resetForTests() {
      Class<NetworkTypeObserver> var1 = NetworkTypeObserver.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         staticInstance = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void updateNetworkType(int var1) {
      Object var2 = this.networkTypeLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label131: {
         try {
            if (this.networkType == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label131;
         }

         try {
            this.networkType = var1;
            // $VF: monitorexit
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var19 = false;
            break label131;
         }

         for (WeakReference var4 : this.listeners) {
            NetworkTypeObserver.Listener var18 = (NetworkTypeObserver.Listener)var4.get();
            if (var18 != null) {
               var18.onNetworkTypeChanged(var1);
            } else {
               this.listeners.remove(var4);
            }
         }

         return;
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var20 = false;
            continue;
         }
      }
   }

   public int getNetworkType() {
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
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/util/NetworkTypeObserver.networkTypeLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/util/NetworkTypeObserver.networkType I
      // 0b: istore 1
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 3
      // 11: aload 2
      // 12: monitorexit
      // 13: aload 3
      // 14: athrow
   }

   public void register(NetworkTypeObserver.Listener var1) {
      this.removeClearedReferences();
      this.listeners.add(new WeakReference<>(var1));
      this.mainHandler.post(new NetworkTypeObserver$$ExternalSyntheticLambda0(this, var1));
   }

   public static final class Config {
      private static volatile boolean disable5GNsaDisambiguation;

      private Config() {
      }

      public static void disable5GNsaDisambiguation() {
         disable5GNsaDisambiguation = true;
      }
   }

   public interface Listener {
      void onNetworkTypeChanged(int var1);
   }

   private final class Receiver extends BroadcastReceiver {
      final NetworkTypeObserver this$0;

      private Receiver(NetworkTypeObserver var1) {
         this.this$0 = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void onReceive(Context var1, Intent var2) {
         int var3;
         var3 = NetworkTypeObserver.getNetworkTypeFromConnectivityManager(var1);
         label39:
         if (Util.SDK_INT >= 29 && !NetworkTypeObserver.Config.disable5GNsaDisambiguation && var3 == 5) {
            label33: {
               try {
                  var8 = Assertions.checkNotNull((TelephonyManager)var1.getSystemService("phone"));
                  var7 = this.this$0.new TelephonyManagerListener(this.this$0);
                  if (Util.SDK_INT < 31) {
                     var8.listen(var7, 1);
                     break label33;
                  }
               } catch (RuntimeException var6) {
                  boolean var10001 = false;
                  break label39;
               }

               try {
                  var8.listen(var7, 1048576);
               } catch (RuntimeException var5) {
                  boolean var9 = false;
                  break label39;
               }
            }

            try {
               var8.listen(var7, 0);
               return;
            } catch (RuntimeException var4) {
               boolean var10 = false;
            }
         }

         this.this$0.updateNetworkType(var3);
      }
   }

   private class TelephonyManagerListener extends PhoneStateListener {
      final NetworkTypeObserver this$0;

      private TelephonyManagerListener(NetworkTypeObserver var1) {
         this.this$0 = var1;
      }

      public void onDisplayInfoChanged(TelephonyDisplayInfo var1) {
         int var2 = var1.getOverrideNetworkType();
         boolean var4;
         if (var2 != 3 && var2 != 4) {
            var4 = 0;
         } else {
            var4 = 1;
         }

         NetworkTypeObserver var3 = this.this$0;
         if (var4) {
            var4 = 10;
         } else {
            var4 = 5;
         }

         var3.updateNetworkType(var4);
      }

      public void onServiceStateChanged(ServiceState var1) {
         String var3;
         if (var1 == null) {
            var3 = "";
         } else {
            var3 = var1.toString();
         }

         boolean var2;
         if (!var3.contains("nrState=CONNECTED") && !var3.contains("nrState=NOT_RESTRICTED")) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         NetworkTypeObserver var4 = this.this$0;
         if (var2) {
            var2 = 10;
         } else {
            var2 = 5;
         }

         var4.updateNetworkType(var2);
      }
   }
}
