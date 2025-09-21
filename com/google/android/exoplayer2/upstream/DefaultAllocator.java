package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.Allocator.AllocationNode;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class DefaultAllocator implements Allocator {
   private static final int AVAILABLE_EXTRA_CAPACITY = 100;
   private int allocatedCount;
   private Allocation[] availableAllocations;
   private int availableCount;
   private final int individualAllocationSize;
   private final byte[] initialAllocationBlock;
   private int targetBufferSize;
   private final boolean trimOnReset;

   public DefaultAllocator(boolean var1, int var2) {
      this(var1, var2, 0);
   }

   public DefaultAllocator(boolean var1, int var2, int var3) {
      boolean var6 = true;
      int var4 = 0;
      boolean var5;
      if (var2 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Assertions.checkArgument(var5);
      if (var3 >= 0) {
         var5 = var6;
      } else {
         var5 = false;
      }

      Assertions.checkArgument(var5);
      this.trimOnReset = var1;
      this.individualAllocationSize = var2;
      this.availableCount = var3;
      this.availableAllocations = new Allocation[var3 + 100];
      if (var3 > 0) {
         for (this.initialAllocationBlock = new byte[var3 * var2]; var4 < var3; var4++) {
            this.availableAllocations[var4] = new Allocation(this.initialAllocationBlock, var4 * var2);
         }
      } else {
         this.initialAllocationBlock = null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Allocation allocate() {
      synchronized (this){} // $VF: monitorenter 

      Allocation[] var37;
      label194: {
         Throwable var10000;
         label193: {
            int var1;
            try {
               this.allocatedCount++;
               var1 = this.availableCount;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label193;
            }

            if (var1 > 0) {
               label198: {
                  try {
                     var37 = this.availableAllocations;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var39 = false;
                     break label198;
                  }

                  var1--;

                  label178:
                  try {
                     this.availableCount = var1;
                     var37 = (Allocation)Assertions.checkNotNull(var37[var1]);
                     this.availableAllocations[this.availableCount] = null;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var40 = false;
                     break label178;
                  }
               }
            } else {
               label199: {
                  Allocation var3;
                  Allocation[] var4;
                  try {
                     var3 = new Allocation(new byte[this.individualAllocationSize], 0);
                     var1 = this.allocatedCount;
                     var4 = this.availableAllocations;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var41 = false;
                     break label199;
                  }

                  var37 = var3;

                  try {
                     if (var1 <= var4.length) {
                        break label194;
                     }

                     this.availableAllocations = Arrays.copyOf(var4, var4.length * 2);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var42 = false;
                     break label199;
                  }

                  var37 = var3;
               }
            }
            break label194;
         }

         Throwable var38 = var10000;
         // $VF: monitorexit
         throw var38;
      }

      // $VF: monitorexit
      return var37;
   }

   @Override
   public int getIndividualAllocationLength() {
      return this.individualAllocationSize;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int getTotalBytesAllocated() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      int var2;
      try {
         var2 = this.allocatedCount;
         var1 = this.individualAllocationSize;
      } finally {
         // $VF: monitorexit
      }

      return var2 * var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void release(Allocation var1) {
      synchronized (this){} // $VF: monitorenter 

      label52: {
         Throwable var10000;
         label56: {
            int var2;
            Allocation[] var3;
            try {
               var3 = this.availableAllocations;
               var2 = this.availableCount++;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label56;
            }

            var3[var2] = var1;

            label47:
            try {
               this.allocatedCount--;
               this.notifyAll();
               break label52;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label47;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void release(AllocationNode var1) {
      synchronized (this){} // $VF: monitorenter 

      while (true) {
         Throwable var10000;
         if (var1 != null) {
            label46:
            try {
               Allocation[] var3 = this.availableAllocations;
               int var2 = this.availableCount++;
               var3[var2] = var1.getAllocation();
               this.allocatedCount--;
               var1 = var1.next();
               continue;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label46;
            }
         } else {
            label48:
            try {
               this.notifyAll();
               break;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var11 = false;
               break label48;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void reset() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.trimOnReset) {
            this.setTargetBufferSize(0);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setTargetBufferSize(int var1) {
      synchronized (this){} // $VF: monitorenter 

      label108: {
         Throwable var10000;
         label112: {
            boolean var2;
            label106: {
               label105: {
                  try {
                     if (var1 < this.targetBufferSize) {
                        break label105;
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var10001 = false;
                     break label112;
                  }

                  var2 = false;
                  break label106;
               }

               var2 = true;
            }

            try {
               this.targetBufferSize = var1;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var16 = false;
               break label112;
            }

            if (!var2) {
               break label108;
            }

            label95:
            try {
               this.trim();
               break label108;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label95;
            }
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void trim() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label521: {
         int var1;
         int var3;
         try {
            var1 = Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize);
            var3 = this.allocatedCount;
         } catch (Throwable var79) {
            var10000 = var79;
            boolean var10001 = false;
            break label521;
         }

         int var2 = 0;

         int var4;
         try {
            var3 = Math.max(0, var1 - var3);
            var4 = this.availableCount;
         } catch (Throwable var78) {
            var10000 = var78;
            boolean var86 = false;
            break label521;
         }

         if (var3 >= var4) {
            // $VF: monitorexit
            return;
         }

         var1 = var3;

         label522: {
            try {
               if (this.initialAllocationBlock == null) {
                  break label522;
               }
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var87 = false;
               break label521;
            }

            var1 = var4 - 1;

            while (var2 <= var1) {
               label524: {
                  Allocation var7;
                  try {
                     var7 = Assertions.checkNotNull(this.availableAllocations[var2]);
                     if (var7.data == this.initialAllocationBlock) {
                        break label524;
                     }
                  } catch (Throwable var76) {
                     var10000 = var76;
                     boolean var88 = false;
                     break label521;
                  }

                  label525: {
                     Allocation var5;
                     try {
                        var5 = Assertions.checkNotNull(this.availableAllocations[var1]);
                        if (var5.data != this.initialAllocationBlock) {
                           break label525;
                        }
                     } catch (Throwable var75) {
                        var10000 = var75;
                        boolean var89 = false;
                        break label521;
                     }

                     Allocation[] var6;
                     try {
                        var6 = this.availableAllocations;
                     } catch (Throwable var74) {
                        var10000 = var74;
                        boolean var90 = false;
                        break label521;
                     }

                     var6[var2] = var5;
                     var6[var1] = var7;
                     var1--;
                     var2++;
                     continue;
                  }

                  var1--;
                  continue;
               }

               var2++;
            }

            try {
               var2 = Math.max(var3, var2);
               var3 = this.availableCount;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var91 = false;
               break label521;
            }

            var1 = var2;
            if (var2 >= var3) {
               // $VF: monitorexit
               return;
            }
         }

         try {
            Arrays.fill(this.availableAllocations, var1, this.availableCount, null);
            this.availableCount = var1;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var92 = false;
            break label521;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var85 = var10000;
      // $VF: monitorexit
      throw var85;
   }
}
