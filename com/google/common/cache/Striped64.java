package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

@ElementTypesAreNonnullByDefault
abstract class Striped64 extends Number {
   static final int NCPU = Runtime.getRuntime().availableProcessors();
   private static final Unsafe UNSAFE;
   private static final long baseOffset;
   private static final long busyOffset;
   static final Random rng = new Random();
   static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
   transient volatile long base;
   transient volatile int busy;
   @CheckForNull
   transient volatile Striped64.Cell[] cells;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static {
      Exception var10000;
      label25: {
         Unsafe var1;
         try {
            var1 = getUnsafe();
            UNSAFE = var1;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var10001 = false;
            break label25;
         }

         Class<Striped64> var0 = Striped64.class;

         try {
            baseOffset = var1.objectFieldOffset(var0.getDeclaredField("base"));
            busyOffset = var1.objectFieldOffset(var0.getDeclaredField("busy"));
            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var5 = false;
         }
      }

      Exception var4 = var10000;
      throw new Error(var4);
   }

   private static Unsafe getUnsafe() {
      try {
         return Unsafe.getUnsafe();
      } catch (SecurityException var2) {
         try {
            PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
               public Unsafe run() throws Exception {
                  Class<Unsafe> var3 = Unsafe.class;

                  for (Field var5 : var3.getDeclaredFields()) {
                     var5.setAccessible(true);
                     Object var6 = var5.get(null);
                     if (var3.isInstance(var6)) {
                        return var3.cast(var6);
                     }
                  }

                  throw new NoSuchFieldError("the Unsafe");
               }
            };
            return AccessController.doPrivileged(var0);
         } catch (PrivilegedActionException var1) {
            throw new RuntimeException("Could not initialize intrinsics", var1.getCause());
         }
      }
   }

   final boolean casBase(long var1, long var3) {
      return UNSAFE.compareAndSwapLong(this, baseOffset, var1, var3);
   }

   final boolean casBusy() {
      return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
   }

   abstract long fn(long var1, long var3);

   final void internalReset(long var1) {
      Striped64.Cell[] var5 = this.cells;
      this.base = var1;
      if (var5 != null) {
         for (Striped64.Cell var6 : var5) {
            if (var6 != null) {
               var6.value = var1;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void retryUpdate(long var1, @CheckForNull int[] var3, boolean var4) {
      int var5;
      if (var3 == null) {
         ThreadLocal var12 = threadHashCode;
         var3 = new int[1];
         var12.set(var3);
         int var6 = rng.nextInt();
         var5 = var6;
         if (var6 == 0) {
            var5 = 1;
         }

         var3[0] = var5;
      } else {
         var5 = var3[0];
      }

      int var7 = var5;
      int var60 = 0;
      boolean var9 = var4;

      while (true) {
         Striped64.Cell[] var70 = this.cells;
         if (var70 != null) {
            int var8 = var70.length;
            if (var8 > 0) {
               int var68;
               label668: {
                  Striped64.Cell[] var73 = var70[var8 - 1 & var7];
                  if (var73 == null) {
                     if (this.busy == 0) {
                        Striped64.Cell var72 = new Striped64.Cell(var1);
                        if (this.busy == 0 && this.casBusy()) {
                           label635: {
                              Throwable var76;
                              label697: {
                                 try {
                                    var73 = this.cells;
                                 } catch (Throwable var51) {
                                    var76 = var51;
                                    boolean var79 = false;
                                    break label697;
                                 }

                                 if (var73 != null) {
                                    try {
                                       var68 = var73.length;
                                    } catch (Throwable var50) {
                                       var76 = var50;
                                       boolean var80 = false;
                                       break label697;
                                    }

                                    if (var68 > 0) {
                                       var68 = var68 - 1 & var7;
                                       if (var73[var68] == null) {
                                          var73[var68] = var72;
                                          var68 = (boolean)1;
                                          break label635;
                                       }
                                    }
                                 }

                                 var68 = (boolean)0;
                                 break label635;
                              }

                              Throwable var57 = var76;
                              this.busy = 0;
                              throw var57;
                           }

                           this.busy = 0;
                           if (var68) {
                              break;
                           }
                           continue;
                        }
                     }
                  } else {
                     if (!var9) {
                        var4 = true;
                        var68 = var60;
                        break label668;
                     }

                     long var69 = var73.value;
                     if (var73.cas(var69, this.fn(var69, var1))) {
                        break;
                     }

                     if (var8 < NCPU && this.cells == var70) {
                        if (!var60) {
                           var68 = 1;
                           var4 = var9;
                        } else {
                           var4 = var9;
                           var68 = var60;
                           if (this.busy == 0) {
                              var4 = var9;
                              var68 = var60;
                              if (this.casBusy()) {
                                 label656: {
                                    Throwable var77;
                                    label699: {
                                       try {
                                          if (this.cells != var70) {
                                             break label656;
                                          }

                                          var73 = new Striped64.Cell[var8 << 1];
                                       } catch (Throwable var53) {
                                          var77 = var53;
                                          boolean var81 = false;
                                          break label699;
                                       }

                                       for (int var61 = 0; var61 < var8; var61++) {
                                          var73[var61] = var70[var61];
                                       }

                                       label645:
                                       try {
                                          this.cells = var73;
                                          break label656;
                                       } catch (Throwable var52) {
                                          var77 = var52;
                                          boolean var82 = false;
                                          break label645;
                                       }
                                    }

                                    Throwable var58 = var77;
                                    this.busy = 0;
                                    throw var58;
                                 }

                                 this.busy = 0;
                                 var60 = 0;
                                 continue;
                              }
                           }
                        }
                        break label668;
                     }
                  }

                  var68 = 0;
                  var4 = var9;
               }

               var60 = var7 ^ var7 << 13;
               var60 ^= var60 >>> 17;
               var7 = var60 ^ var60 << 5;
               var3[0] = var7;
               var9 = var4;
               var60 = var68;
               continue;
            }
         }

         if (this.busy == 0 && this.cells == var70 && this.casBusy()) {
            boolean var64;
            label685: {
               label684: {
                  Throwable var10000;
                  label700: {
                     Striped64.Cell[] var13;
                     try {
                        if (this.cells != var70) {
                           break label684;
                        }

                        var13 = new Striped64.Cell[2];
                        var70 = new Striped64.Cell(var1);
                     } catch (Throwable var55) {
                        var10000 = var55;
                        boolean var10001 = false;
                        break label700;
                     }

                     var13[var7 & 1] = var70;

                     try {
                        this.cells = var13;
                     } catch (Throwable var54) {
                        var10000 = var54;
                        boolean var78 = false;
                        break label700;
                     }

                     var64 = true;
                     break label685;
                  }

                  Throwable var56 = var10000;
                  this.busy = 0;
                  throw var56;
               }

               var64 = false;
            }

            this.busy = 0;
            if (var64) {
               break;
            }
         } else {
            long var10 = this.base;
            if (this.casBase(var10, this.fn(var10, var1))) {
               break;
            }
         }
      }
   }

   static final class Cell {
      private static final Unsafe UNSAFE;
      private static final long valueOffset;
      volatile long p0;
      volatile long p1;
      volatile long p2;
      volatile long p3;
      volatile long p4;
      volatile long p5;
      volatile long p6;
      volatile long q0;
      volatile long q1;
      volatile long q2;
      volatile long q3;
      volatile long q4;
      volatile long q5;
      volatile long q6;
      volatile long value;

      static {
         try {
            Unsafe var0 = Striped64.getUnsafe();
            UNSAFE = var0;
            valueOffset = var0.objectFieldOffset(Striped64.Cell.class.getDeclaredField("value"));
         } catch (Exception var1) {
            throw new Error(var1);
         }
      }

      Cell(long var1) {
         this.value = var1;
      }

      final boolean cas(long var1, long var3) {
         return UNSAFE.compareAndSwapLong(this, valueOffset, var1, var3);
      }
   }
}
