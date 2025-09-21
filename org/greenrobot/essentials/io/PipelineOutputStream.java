package org.greenrobot.essentials.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class PipelineOutputStream extends OutputStream {
   final CircularByteBuffer buffer;
   boolean closedIn;
   boolean closedOut;
   private final PipelineOutputStream.PipelineInputStream inputStream;

   public PipelineOutputStream() {
      this(8192);
   }

   public PipelineOutputStream(int var1) {
      this.buffer = new CircularByteBuffer(var1);
      this.inputStream = new PipelineOutputStream.PipelineInputStream(this);
   }

   private void checkPipelineInput() throws IOException {
      if (this.closedIn) {
         throw new IOException("PipelineInputStream was closed (broken pipeline)");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.closedOut = true;
         this.notifyBuffer();
      } finally {
         // $VF: monitorexit
      }
   }

   public InputStream getInputStream() {
      return this.inputStream;
   }

   void notifyBuffer() {
      this.notifyAll();
   }

   void waitForBuffer() throws IOException {
      try {
         this.wait();
      } catch (InterruptedException var2) {
         throw new IOException(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(int var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label99: {
            try {
               this.checkPipelineInput();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (!this.buffer.put((byte)var1)) {
                     this.waitForBuffer();
                     this.checkPipelineInput();
                     continue;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var15 = false;
                  break;
               }

               try {
                  this.notifyBuffer();
                  break label100;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break;
               }
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(byte[] var1, int var2, int var3) throws IOException {
      synchronized (this){} // $VF: monitorenter 
      int var4 = 0;

      while (var4 != var3) {
         Throwable var10000;
         label99: {
            int var5;
            try {
               this.checkPipelineInput();
               var5 = this.buffer.put(var1, var2 + var4, var3 - var4);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label99;
            }

            if (var5 > 0) {
               var4 += var5;

               label92:
               try {
                  this.notifyBuffer();
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var19 = false;
                  break label92;
               }
            } else {
               label95:
               try {
                  this.waitForBuffer();
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var20 = false;
                  break label95;
               }
            }
            continue;
         }

         Throwable var18 = var10000;
         // $VF: monitorexit
         throw var18;
      }

      // $VF: monitorexit
   }

   protected class PipelineInputStream extends InputStream {
      final PipelineOutputStream this$0;

      protected PipelineInputStream(PipelineOutputStream var1) {
         this.this$0 = var1;
      }

      @Override
      public int available() throws IOException {
         return this.this$0.buffer.available();
      }

      @Override
      public void close() throws IOException {
         this.this$0.closedIn = true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public int read() throws IOException {
         PipelineOutputStream var2 = this.this$0;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label194: {
            int var1;
            try {
               var1 = this.this$0.buffer.get();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label194;
            }

            while (true) {
               if (var1 != -1) {
                  try {
                     this.this$0.notifyBuffer();
                     // $VF: monitorexit
                     return var1;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var36 = false;
                     break;
                  }
               }

               try {
                  if (this.this$0.closedOut) {
                     // $VF: monitorexit
                     return -1;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var34 = false;
                  break;
               }

               try {
                  this.this$0.waitForBuffer();
                  var1 = this.this$0.buffer.get();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var35 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         int var4 = -1;
         if (var3 == 0) {
            byte var37;
            if (this.this$0.closedOut) {
               var37 = (byte)var4;
            } else {
               var37 = 0;
            }

            return var37;
         } else {
            PipelineOutputStream var5 = this.this$0;
            synchronized (var5){} // $VF: monitorenter 

            Throwable var10000;
            while (true) {
               try {
                  var4 = this.this$0.buffer.get(var1, var2, var3);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break;
               }

               if (var4 == 0) {
                  try {
                     if (this.this$0.closedOut) {
                        // $VF: monitorexit
                        return -1;
                     }
                  } catch (Throwable var35) {
                     var10000 = var35;
                     boolean var39 = false;
                     break;
                  }

                  try {
                     this.this$0.waitForBuffer();
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var40 = false;
                     break;
                  }
               }

               if (var4 != 0) {
                  try {
                     this.this$0.notifyBuffer();
                     // $VF: monitorexit
                     return var4;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var41 = false;
                     break;
                  }
               }
            }

            while (true) {
               Throwable var36 = var10000;

               try {
                  // $VF: monitorexit
                  throw var36;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var42 = false;
                  continue;
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public long skip(long var1) throws IOException {
         int var4 = (int)Math.min(var1, 2147483647L);
         PipelineOutputStream var6 = this.this$0;
         synchronized (var6){} // $VF: monitorenter 
         int var3 = 0;

         while (true) {
            Throwable var10000;
            label317:
            if (var3 < var4) {
               int var5;
               try {
                  var5 = this.this$0.buffer.skip(var4 - var3);
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var10001 = false;
                  break label317;
               }

               label310:
               if (var5 == 0) {
                  label305: {
                     try {
                        if (this.this$0.closedOut) {
                           break label305;
                        }
                     } catch (Throwable var60) {
                        var10000 = var60;
                        boolean var66 = false;
                        break label310;
                     }

                     try {
                        this.this$0.waitForBuffer();
                        continue;
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var67 = false;
                        break label310;
                     }
                  }

                  var1 = (long)var3;

                  label297:
                  try {
                     // $VF: monitorexit
                     return var1;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var68 = false;
                     break label297;
                  }
               } else {
                  var3 += var5;

                  label308:
                  try {
                     this.this$0.notifyBuffer();
                     continue;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var69 = false;
                     break label308;
                  }
               }
            } else {
               var1 = (long)var3;

               label315:
               try {
                  // $VF: monitorexit
                  return var1;
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var70 = false;
                  break label315;
               }
            }

            while (true) {
               Throwable var7 = var10000;

               try {
                  // $VF: monitorexit
                  throw var7;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var71 = false;
                  continue;
               }
            }
         }
      }
   }
}
