package com.tencent.bugly.proguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public final class aq extends BroadcastReceiver {
   private static aq d;
   private IntentFilter a;
   private Context b;
   private String c;
   private boolean e = true;

   public aq() {
      this.a = new IntentFilter();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static aq a() {
      Class<aq> var0 = aq.class;
      synchronized (var0){} // $VF: monitorenter 

      aq var4;
      try {
         if (d == null) {
            var4 = new aq();
            d = var4;
         }

         var4 = d;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(Context var1, Intent var2) {
      label639: {
         synchronized (this){} // $VF: monitorenter 
         label616:
         if (var1 != null && var2 != null) {
            Throwable var10000;
            label633: {
               try {
                  if (!var2.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                     break label616;
                  }
               } catch (Throwable var96) {
                  var10000 = var96;
                  boolean var10001 = false;
                  break label633;
               }

               try {
                  if (this.e) {
                     this.e = false;
                     break label639;
                  }
               } catch (Throwable var97) {
                  var10000 = var97;
                  boolean var103 = false;
                  break label633;
               }

               try {
                  var101 = ab.c(this.b);
                  al.c("is Connect BC ".concat(String.valueOf(var101)));
                  StringBuilder var5 = new StringBuilder();
                  var5.append(this.c);
                  al.a("network %s changed to %s", var5.toString(), String.valueOf(var101));
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var104 = false;
                  break label633;
               }

               label608:
               if (var101 == null) {
                  try {
                     this.c = null;
                  } catch (Throwable var89) {
                     var10000 = var89;
                     boolean var105 = false;
                     break label608;
                  }

                  // $VF: monitorexit
                  return true;
               } else {
                  label634: {
                     long var3;
                     ai var6;
                     String var7;
                     ac var102;
                     try {
                        var7 = this.c;
                        this.c = var101;
                        var3 = System.currentTimeMillis();
                        var102 = ac.a();
                        var6 = ai.a();
                        var98 = aa.a(var1);
                     } catch (Throwable var94) {
                        var10000 = var94;
                        boolean var106 = false;
                        break label634;
                     }

                     label603:
                     if (var102 != null && var6 != null && var98 != null) {
                        label635: {
                           try {
                              if (var101.equals(var7) || var3 - var6.a(at.a) <= 30000L) {
                                 break label635;
                              }

                              al.a("try to upload crash on network changed.");
                              var99 = at.a();
                           } catch (Throwable var92) {
                              var10000 = var92;
                              boolean var108 = false;
                              break label603;
                           }

                           if (var99 != null) {
                              try {
                                 var99.a(0L);
                              } catch (Throwable var91) {
                                 var10000 = var91;
                                 boolean var109 = false;
                                 break label603;
                              }
                           }

                           try {
                              al.a("try to upload userinfo on network changed.");
                              s.b.b();
                           } catch (Throwable var90) {
                              var10000 = var90;
                              boolean var110 = false;
                              break label603;
                           }
                        }

                        // $VF: monitorexit
                        return true;
                     } else {
                        label640: {
                           try {
                              al.d("not inited BC not work");
                           } catch (Throwable var93) {
                              var10000 = var93;
                              boolean var107 = false;
                              break label640;
                           }

                           // $VF: monitorexit
                           return true;
                        }
                     }
                  }
               }
            }

            Throwable var100 = var10000;
            // $VF: monitorexit
            throw var100;
         }

         // $VF: monitorexit
         return false;
      }

      // $VF: monitorexit
      return true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.b = var1;
         Runnable var4 = new Runnable(this, this) {
            final aq a;
            final aq b;

            {
               this.b = var1;
               this.a = var2;
            }

            @Override
            public final void run() {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
               //
               // Bytecode:
               // 00: invokestatic com/tencent/bugly/proguard/aq.b ()Lcom/tencent/bugly/proguard/aq;
               // 03: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
               // 06: ldc "Register broadcast receiver of Bugly."
               // 08: bipush 0
               // 09: anewarray 4
               // 0c: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Z
               // 0f: pop
               // 10: aload 0
               // 11: getfield com/tencent/bugly/proguard/aq$1.a Lcom/tencent/bugly/proguard/aq;
               // 14: astore 1
               // 15: aload 1
               // 16: monitorenter
               // 17: aload 0
               // 18: getfield com/tencent/bugly/proguard/aq$1.b Lcom/tencent/bugly/proguard/aq;
               // 1b: invokestatic com/tencent/bugly/proguard/aq.b (Lcom/tencent/bugly/proguard/aq;)Landroid/content/Context;
               // 1e: invokestatic com/tencent/bugly/proguard/aq.b ()Lcom/tencent/bugly/proguard/aq;
               // 21: aload 0
               // 22: getfield com/tencent/bugly/proguard/aq$1.b Lcom/tencent/bugly/proguard/aq;
               // 25: invokestatic com/tencent/bugly/proguard/aq.a (Lcom/tencent/bugly/proguard/aq;)Landroid/content/IntentFilter;
               // 28: ldc "com.tencent.bugly.BuglyBroadcastReceiver.permission"
               // 2a: aconst_null
               // 2b: invokevirtual android/content/Context.registerReceiver (Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;
               // 2e: pop
               // 2f: aload 1
               // 30: monitorexit
               // 31: return
               // 32: astore 2
               // 33: aload 1
               // 34: monitorexit
               // 35: aload 2
               // 36: athrow
               // 37: astore 1
               // 38: aload 1
               // 39: invokevirtual java/lang/Throwable.printStackTrace ()V
               // 3c: return
            }
         };
         ap.a(var4);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (!this.a.hasAction(var1)) {
            this.a.addAction(var1);
         }

         al.c("add action %s", var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         al.a(this.getClass(), "Unregister broadcast receiver of Bugly.");
         var1.unregisterReceiver(this);
         this.b = var1;
      } catch (Throwable var7) {
         Throwable var8 = var7;

         try {
            if (!al.a(var8)) {
               var8.printStackTrace();
            }
         } finally {
            // $VF: monitorexit
         }

         return;
      }

      // $VF: monitorexit
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onReceive(Context var1, Intent var2) {
      try {
         this.a(var1, var2);
      } catch (Throwable var4) {
         if (!al.a(var4)) {
            var4.printStackTrace();
         }

         return;
      }
   }
}
