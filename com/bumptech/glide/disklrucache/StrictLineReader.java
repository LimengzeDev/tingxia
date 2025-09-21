package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

class StrictLineReader implements Closeable {
   private static final byte CR = 13;
   private static final byte LF = 10;
   private byte[] buf;
   private final Charset charset;
   private int end;
   private final InputStream in;
   private int pos;

   public StrictLineReader(InputStream var1, int var2, Charset var3) {
      if (var1 == null || var3 == null) {
         throw null;
      } else if (var2 < 0) {
         throw new IllegalArgumentException("capacity <= 0");
      } else if (var3.equals(Util.US_ASCII)) {
         this.in = var1;
         this.charset = var3;
         this.buf = new byte[var2];
      } else {
         throw new IllegalArgumentException("Unsupported encoding");
      }
   }

   public StrictLineReader(InputStream var1, Charset var2) {
      this(var1, 8192, var2);
   }

   private void fillBuf() throws IOException {
      InputStream var2 = this.in;
      byte[] var3 = this.buf;
      int var1 = var2.read(var3, 0, var3.length);
      if (var1 != -1) {
         this.pos = 0;
         this.end = var1;
      } else {
         throw new EOFException();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      InputStream var2 = this.in;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.buf != null) {
               this.buf = null;
               this.in.close();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   public boolean hasUnterminatedLine() {
      boolean var1;
      if (this.end == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String readLine() throws IOException {
      InputStream var4 = this.in;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label1117: {
         label1112: {
            try {
               if (this.buf != null) {
                  if (this.pos >= this.end) {
                     this.fillBuf();
                  }
                  break label1112;
               }
            } catch (Throwable var188) {
               var10000 = var188;
               boolean var10001 = false;
               break label1117;
            }

            try {
               IOException var5 = new IOException("LineReader is closed");
               throw var5;
            } catch (Throwable var187) {
               var10000 = var187;
               boolean var198 = false;
               break label1117;
            }
         }

         int var1;
         try {
            var1 = this.pos;
         } catch (Throwable var185) {
            var10000 = var185;
            boolean var199 = false;
            break label1117;
         }

         while (true) {
            byte[] var6;
            try {
               if (var1 == this.end) {
                  break;
               }

               var6 = this.buf;
            } catch (Throwable var186) {
               var10000 = var186;
               boolean var200 = false;
               break label1117;
            }

            if (var6[var1] == 10) {
               int var3;
               try {
                  var3 = this.pos;
               } catch (Throwable var178) {
                  var10000 = var178;
                  boolean var201 = false;
                  break label1117;
               }

               int var2;
               label1058: {
                  if (var1 != var3) {
                     var2 = var1 - 1;
                     if (var6[var2] == 13) {
                        break label1058;
                     }
                  }

                  var2 = var1;
               }

               try {
                  String var192 = new String(var6, var3, var2 - var3, this.charset.name());
                  this.pos = var1 + 1;
                  // $VF: monitorexit
                  return var192;
               } catch (Throwable var177) {
                  var10000 = var177;
                  boolean var202 = false;
                  break label1117;
               }
            }

            var1++;
         }

         ByteArrayOutputStream var193;
         try {
            var193 = new ByteArrayOutputStream(this, this.end - this.pos + 80) {
               final StrictLineReader this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public String toString() {
                  int var1;
                  if (this.count > 0 && this.buf[this.count - 1] == 13) {
                     var1 = this.count - 1;
                  } else {
                     var1 = this.count;
                  }

                  try {
                     return new String(this.buf, 0, var1, this.this$0.charset.name());
                  } catch (UnsupportedEncodingException var3) {
                     throw new AssertionError(var3);
                  }
               }
            };
         } catch (Throwable var183) {
            var10000 = var183;
            boolean var203 = false;
            break label1117;
         }

         label1090:
         while (true) {
            try {
               byte[] var196 = this.buf;
               var1 = this.pos;
               var193.write(var196, var1, this.end - var1);
               this.end = -1;
               this.fillBuf();
               var1 = this.pos;
            } catch (Throwable var182) {
               var10000 = var182;
               boolean var204 = false;
               break;
            }

            while (true) {
               byte[] var197;
               try {
                  if (var1 == this.end) {
                     break;
                  }

                  var197 = this.buf;
               } catch (Throwable var184) {
                  var10000 = var184;
                  boolean var205 = false;
                  break label1090;
               }

               if (var197[var1] == 10) {
                  int var191;
                  try {
                     var191 = this.pos;
                  } catch (Throwable var181) {
                     var10000 = var181;
                     boolean var206 = false;
                     break label1090;
                  }

                  if (var1 != var191) {
                     try {
                        var193.write(var197, var191, var1 - var191);
                     } catch (Throwable var180) {
                        var10000 = var180;
                        boolean var207 = false;
                        break label1090;
                     }
                  }

                  try {
                     this.pos = var1 + 1;
                     String var195 = var193.toString();
                     // $VF: monitorexit
                     return var195;
                  } catch (Throwable var179) {
                     var10000 = var179;
                     boolean var208 = false;
                     break label1090;
                  }
               }

               var1++;
            }
         }
      }

      while (true) {
         Throwable var194 = var10000;

         try {
            // $VF: monitorexit
            throw var194;
         } catch (Throwable var176) {
            var10000 = var176;
            boolean var209 = false;
            continue;
         }
      }
   }
}
