package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

public final class bg extends Thread {
   public bf a;
   public boolean b;
   private boolean c = false;
   private boolean d = true;
   private boolean e = false;
   private int f = 1;
   private bg.a g;

   public bg() {
      this.b = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(bf var1) {
      synchronized (this){} // $VF: monitorenter 

      label70: {
         Throwable var10000;
         label74: {
            boolean var2;
            try {
               var2 = this.d;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label74;
            }

            if (var2) {
               // $VF: monitorexit
               return;
            }

            label65:
            try {
               if (this.e && !var1.a()) {
                  al.c("Restart getting main stack trace.");
                  this.d = true;
                  this.e = false;
               }
               break label70;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label65;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }

   public final boolean a() {
      this.c = true;
      if (!this.isAlive()) {
         return false;
      } else {
         try {
            this.interrupt();
         } catch (Exception var2) {
            al.b(var2);
         }

         al.d("MainHandlerChecker is reset to null.");
         this.a = null;
         return true;
      }
   }

   public final boolean b() {
      Handler var4 = new Handler(Looper.getMainLooper());
      bf var3 = this.a;
      if (var3 != null) {
         var3.b = 5000L;
      } else {
         this.a = new bf(var4, var4.getLooper().getThread().getName());
      }

      boolean var2 = this.isAlive();
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         try {
            this.start();
         } catch (Exception var5) {
            al.b(var5);
            return var1;
         }

         return true;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void c() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.d = false;
         al.c("Record stack trace is disabled.");
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void d() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.e = true;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final void run() {
      long var4 = System.currentTimeMillis();

      while (!this.c) {
         Exception var37;
         label141: {
            label140: {
               bf var9;
               try {
                  var9 = this.a;
               } catch (Exception var32) {
                  var37 = var32;
                  boolean var38 = false;
                  break label141;
               } catch (OutOfMemoryError var33) {
                  var10000 = var33;
                  boolean var10001 = false;
                  break label140;
               }

               boolean var3 = false;
               if (var9 == null) {
                  try {
                     al.c("Main handler checker is null. Stop thread monitor.");
                     return;
                  } catch (Exception var10) {
                     var37 = var10;
                     boolean var40 = false;
                     break label141;
                  } catch (OutOfMemoryError var11) {
                     var10000 = var11;
                     boolean var39 = false;
                  }
               } else {
                  label147: {
                     try {
                        if (var9.c) {
                           var9.c = false;
                           var9.d = SystemClock.uptimeMillis();
                           var9.a.post(var9);
                        }
                     } catch (Exception var30) {
                        var37 = var30;
                        boolean var42 = false;
                        break label141;
                     } catch (OutOfMemoryError var31) {
                        var10000 = var31;
                        boolean var41 = false;
                        break label147;
                     }

                     boolean var8;
                     try {
                        this.a(var9);
                        var8 = this.b;
                     } catch (Exception var28) {
                        var37 = var28;
                        boolean var44 = false;
                        break label141;
                     } catch (OutOfMemoryError var29) {
                        var10000 = var29;
                        boolean var43 = false;
                        break label147;
                     }

                     int var1;
                     boolean var2 = true;
                     var1 = var3;
                     label129:
                     if (var8) {
                        label148: {
                           try {
                              if (!this.d) {
                                 break label148;
                              }
                           } catch (Exception var26) {
                              var37 = var26;
                              boolean var46 = false;
                              break label141;
                           } catch (OutOfMemoryError var27) {
                              var10000 = var27;
                              boolean var45 = false;
                              break label147;
                           }

                           long var6;
                           try {
                              var6 = var9.b();
                           } catch (Exception var24) {
                              var37 = var24;
                              boolean var48 = false;
                              break label141;
                           } catch (OutOfMemoryError var25) {
                              var10000 = var25;
                              boolean var47 = false;
                              break label147;
                           }

                           var1 = var3;
                           if (var6 > 1510L) {
                              if (var6 >= 199990L) {
                                 var1 = var3;
                              } else if (var6 <= 5010L) {
                                 try {
                                    this.f = 1;
                                    al.c("timeSinceMsgSent in [2s, 5s], record stack");
                                 } catch (Exception var22) {
                                    var37 = var22;
                                    boolean var50 = false;
                                    break label141;
                                 } catch (OutOfMemoryError var23) {
                                    var10000 = var23;
                                    boolean var49 = false;
                                    break label147;
                                 }

                                 var1 = 1;
                              } else {
                                 try {
                                    var1 = this.f + 1;
                                    this.f = var1;
                                 } catch (Exception var20) {
                                    var37 = var20;
                                    boolean var52 = false;
                                    break label141;
                                 } catch (OutOfMemoryError var21) {
                                    var10000 = var21;
                                    boolean var51 = false;
                                    break label147;
                                 }

                                 if ((var1 & var1 - 1) == 0) {
                                    var1 = var2;
                                 } else {
                                    var1 = 0;
                                 }

                                 if (var1) {
                                    try {
                                       al.c("timeSinceMsgSent in (5s, 200s), should record stack:true");
                                    } catch (Exception var18) {
                                       var37 = var18;
                                       boolean var54 = false;
                                       break label141;
                                    } catch (OutOfMemoryError var19) {
                                       var10000 = var19;
                                       boolean var53 = false;
                                       break label147;
                                    }
                                 }
                              }
                           }
                           break label129;
                        }

                        var1 = var3;
                     }

                     if (var1) {
                        try {
                           var9.d();
                        } catch (Exception var16) {
                           var37 = var16;
                           boolean var56 = false;
                           break label141;
                        } catch (OutOfMemoryError var17) {
                           var10000 = var17;
                           boolean var55 = false;
                           break label147;
                        }
                     }

                     try {
                        if (this.g != null && this.d) {
                           var9.a();
                           var9.b();
                        }
                     } catch (Exception var14) {
                        var37 = var14;
                        boolean var58 = false;
                        break label141;
                     } catch (OutOfMemoryError var15) {
                        var10000 = var15;
                        boolean var57 = false;
                        break label147;
                     }

                     try {
                        ap.b(500L - (System.currentTimeMillis() - var4) % 500L);
                        continue;
                     } catch (Exception var12) {
                        var37 = var12;
                        boolean var60 = false;
                        break label141;
                     } catch (OutOfMemoryError var13) {
                        var10000 = var13;
                        boolean var59 = false;
                     }
                  }
               }
            }

            OutOfMemoryError var35 = var10000;
            al.b(var35);
            continue;
         }

         Exception var36 = var37;
         al.b(var36);
      }
   }

   public interface a {
   }
}
