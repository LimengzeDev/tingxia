package org.greenrobot.essentials.io;

public class CircularByteBuffer {
   private int available;
   private final byte[] buffer;
   private final int capacity;
   private int idxGet;
   private int idxPut;

   public CircularByteBuffer() {
      this(8192);
   }

   public CircularByteBuffer(int var1) {
      this.capacity = var1;
      this.buffer = new byte[var1];
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int available() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.available;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public int capacity() {
      return this.capacity;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.available = 0;
         this.idxPut = 0;
         this.idxGet = 0;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int free() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      int var2;
      try {
         var2 = this.capacity;
         var1 = this.available;
      } finally {
         // $VF: monitorexit
      }

      return var2 - var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int get() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         int var1;
         try {
            var1 = this.available;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label96;
         }

         if (var1 == 0) {
            // $VF: monitorexit
            return -1;
         }

         int var2;
         byte[] var4;
         try {
            var4 = this.buffer;
            var2 = this.idxGet;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var18 = false;
            break label96;
         }

         byte var3 = var4[var2];

         try {
            this.idxGet = (var2 + 1) % this.capacity;
            this.available = var1 - 1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var19 = false;
            break label96;
         }

         // $VF: monitorexit
         return var3;
      }

      Throwable var17 = var10000;
      // $VF: monitorexit
      throw var17;
   }

   public int get(byte[] var1) {
      return this.get(var1, 0, var1.length);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int get(byte[] var1, int var2, int var3) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label388: {
         int var4;
         try {
            var4 = this.available;
         } catch (Throwable var78) {
            var10000 = var78;
            boolean var10001 = false;
            break label388;
         }

         if (var4 == 0) {
            // $VF: monitorexit
            return 0;
         }

         int var5;
         try {
            var5 = this.idxGet;
            var4 = this.idxPut;
         } catch (Throwable var77) {
            var10000 = var77;
            boolean var84 = false;
            break label388;
         }

         if (var5 >= var4) {
            try {
               var4 = this.capacity;
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var85 = false;
               break label388;
            }
         }

         int var6;
         try {
            var5 = Math.min(var4 - var5, var3);
            System.arraycopy(this.buffer, this.idxGet, var1, var2, var5);
            var6 = this.idxGet + var5;
            this.idxGet = var6;
         } catch (Throwable var75) {
            var10000 = var75;
            boolean var86 = false;
            break label388;
         }

         var4 = var5;

         label367: {
            try {
               if (var6 != this.capacity) {
                  break label367;
               }

               var3 = Math.min(var3 - var5, this.idxPut);
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var87 = false;
               break label388;
            }

            if (var3 > 0) {
               try {
                  System.arraycopy(this.buffer, 0, var1, var2 + var5, var3);
                  this.idxGet = var3;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var88 = false;
                  break label388;
               }

               var4 = var5 + var3;
            } else {
               try {
                  this.idxGet = 0;
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var89 = false;
                  break label388;
               }

               var4 = var5;
            }
         }

         try {
            this.available -= var4;
         } catch (Throwable var71) {
            var10000 = var71;
            boolean var90 = false;
            break label388;
         }

         // $VF: monitorexit
         return var4;
      }

      Throwable var79 = var10000;
      // $VF: monitorexit
      throw var79;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int peek() {
      synchronized (this){} // $VF: monitorenter 
      boolean var4 = false /* VF: Semaphore variable */;

      byte var1;
      label30: {
         try {
            var4 = true;
            if (this.available > 0) {
               var1 = this.buffer[this.idxGet];
               var4 = false;
               break label30;
            }

            var4 = false;
         } finally {
            if (var4) {
               // $VF: monitorexit
            }
         }

         var1 = -1;
      }

      // $VF: monitorexit
      return var1;
   }

   public int put(byte[] var1) {
      return this.put(var1, 0, var1.length);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int put(byte[] var1, int var2, int var3) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label347: {
         int var4;
         int var5;
         try {
            var5 = this.available;
            var4 = this.capacity;
         } catch (Throwable var62) {
            var10000 = var62;
            boolean var10001 = false;
            break label347;
         }

         if (var5 == var4) {
            // $VF: monitorexit
            return 0;
         }

         int var6;
         try {
            var6 = this.idxPut;
            var5 = this.idxGet;
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var69 = false;
            break label347;
         }

         if (var6 < var5) {
            var4 = var5;
         }

         try {
            var5 = Math.min(var4 - var6, var3);
            System.arraycopy(var1, var2, this.buffer, this.idxPut, var5);
            var6 = this.idxPut + var5;
            this.idxPut = var6;
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var70 = false;
            break label347;
         }

         var4 = var5;

         label328: {
            try {
               if (var6 != this.capacity) {
                  break label328;
               }

               var3 = Math.min(var3 - var5, this.idxGet);
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var71 = false;
               break label347;
            }

            if (var3 > 0) {
               try {
                  System.arraycopy(var1, var2 + var5, this.buffer, 0, var3);
                  this.idxPut = var3;
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var72 = false;
                  break label347;
               }

               var4 = var5 + var3;
            } else {
               try {
                  this.idxPut = 0;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var73 = false;
                  break label347;
               }

               var4 = var5;
            }
         }

         try {
            this.available += var4;
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var74 = false;
            break label347;
         }

         // $VF: monitorexit
         return var4;
      }

      Throwable var63 = var10000;
      // $VF: monitorexit
      throw var63;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean put(byte var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         int var2;
         int var3;
         try {
            var2 = this.available;
            var3 = this.capacity;
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label96;
         }

         if (var2 == var3) {
            // $VF: monitorexit
            return false;
         }

         int var4;
         byte[] var5;
         try {
            var5 = this.buffer;
            var4 = this.idxPut;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var19 = false;
            break label96;
         }

         var5[var4] = var1;

         try {
            this.idxPut = (var4 + 1) % var3;
            this.available = var2 + 1;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var20 = false;
            break label96;
         }

         // $VF: monitorexit
         return true;
      }

      Throwable var18 = var10000;
      // $VF: monitorexit
      throw var18;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] rawBuffer() {
      synchronized (this){} // $VF: monitorenter 

      byte[] var1;
      try {
         var1 = this.buffer;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int rawIndexGet() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.idxGet;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int rawIndexPut() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.idxPut;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int skip(int var1) {
      synchronized (this){} // $VF: monitorenter 

      int var2;
      label62: {
         Throwable var10000;
         label67: {
            int var3;
            try {
               var3 = this.available;
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label67;
            }

            var2 = var1;
            if (var1 > var3) {
               var2 = var3;
            }

            label57:
            try {
               this.idxGet = (this.idxGet + var2) % this.capacity;
               this.available = var3 - var2;
               break label62;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var11 = false;
               break label57;
            }
         }

         Throwable var4 = var10000;
         // $VF: monitorexit
         throw var4;
      }

      // $VF: monitorexit
      return var2;
   }
}
