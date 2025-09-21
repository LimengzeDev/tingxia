package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class RecyclableBufferedInputStream extends FilterInputStream {
   private volatile byte[] buf;
   private final ArrayPool byteArrayPool;
   private int count;
   private int marklimit;
   private int markpos = -1;
   private int pos;

   public RecyclableBufferedInputStream(InputStream var1, ArrayPool var2) {
      this(var1, var2, 65536);
   }

   RecyclableBufferedInputStream(InputStream var1, ArrayPool var2, int var3) {
      super(var1);
      this.byteArrayPool = var2;
      this.buf = var2.get(var3, byte[].class);
   }

   private int fillbuf(InputStream var1, byte[] var2) throws IOException {
      int var4 = this.markpos;
      if (var4 != -1) {
         int var5 = this.pos;
         int var3 = this.marklimit;
         if (var5 - var4 < var3) {
            byte[] var6;
            if (var4 == 0 && var3 > var2.length && this.count == var2.length) {
               var4 = var2.length * 2;
               if (var4 <= var3) {
                  var3 = var4;
               }

               var6 = this.byteArrayPool.get(var3, byte[].class);
               System.arraycopy(var2, 0, var6, 0, var2.length);
               this.buf = var6;
               this.byteArrayPool.put(var2);
            } else {
               var6 = var2;
               if (var4 > 0) {
                  System.arraycopy(var2, var4, var2, 0, var2.length - var4);
                  var6 = var2;
               }
            }

            var3 = this.pos - this.markpos;
            this.pos = var3;
            this.markpos = 0;
            this.count = 0;
            var4 = var1.read(var6, var3, var6.length - var3);
            var3 = this.pos;
            if (var4 > 0) {
               var3 += var4;
            }

            this.count = var3;
            return var4;
         }
      }

      int var7 = var1.read(var2);
      if (var7 > 0) {
         this.markpos = -1;
         this.pos = 0;
         this.count = var7;
      }

      return var7;
   }

   private static IOException streamClosed() throws IOException {
      throw new IOException("BufferedInputStream is closed");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int available() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label87: {
         label86: {
            InputStream var4;
            try {
               var4 = this.in;
               if (this.buf == null) {
                  break label86;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label87;
            }

            if (var4 != null) {
               int var1;
               int var2;
               int var3;
               try {
                  var1 = this.count;
                  var3 = this.pos;
                  var2 = var4.available();
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var18 = false;
                  break label87;
               }

               // $VF: monitorexit
               return var1 - var3 + var2;
            }
         }

         label80:
         try {
            throw streamClosed();
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var19 = false;
            break label80;
         }
      }

      Throwable var17 = var10000;
      // $VF: monitorexit
      throw var17;
   }

   @Override
   public void close() throws IOException {
      if (this.buf != null) {
         this.byteArrayPool.put(this.buf);
         this.buf = null;
      }

      InputStream var1 = this.in;
      this.in = null;
      if (var1 != null) {
         var1.close();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void fixMarkLimit() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.marklimit = this.buf.length;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void mark(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.marklimit = Math.max(this.marklimit, var1);
         this.markpos = this.pos;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label395: {
         InputStream var3;
         byte[] var4;
         try {
            var4 = this.buf;
            var3 = this.in;
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var10001 = false;
            break label395;
         }

         label387:
         if (var4 != null && var3 != null) {
            label381: {
               int var1;
               try {
                  if (this.pos < this.count) {
                     break label381;
                  }

                  var1 = this.fillbuf(var3, var4);
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var66 = false;
                  break label387;
               }

               if (var1 == -1) {
                  // $VF: monitorexit
                  return -1;
               }
            }

            byte[] var63 = var4;

            label373: {
               try {
                  if (var4 == this.buf) {
                     break label373;
                  }

                  var63 = this.buf;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var67 = false;
                  break label387;
               }

               if (var63 == null) {
                  try {
                     throw streamClosed();
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var68 = false;
                     break label387;
                  }
               }
            }

            int var2;
            int var61;
            try {
               var61 = this.count;
               var2 = this.pos;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var69 = false;
               break label387;
            }

            if (var61 - var2 <= 0) {
               // $VF: monitorexit
               return -1;
            }

            try {
               this.pos = var2 + 1;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var70 = false;
               break label387;
            }

            byte var62 = var63[var2];
            // $VF: monitorexit
            return var62 & 0xFF;
         } else {
            label384:
            try {
               throw streamClosed();
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var65 = false;
               break label384;
            }
         }
      }

      Throwable var64 = var10000;
      // $VF: monitorexit
      throw var64;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      int var253;
      label1518: {
         Throwable var10000;
         label1524: {
            byte[] var8;
            try {
               var8 = this.buf;
            } catch (Throwable var248) {
               var10000 = var248;
               boolean var10001 = false;
               break label1524;
            }

            if (var8 == null) {
               label1456:
               try {
                  throw streamClosed();
               } catch (Throwable var238) {
                  var10000 = var238;
                  boolean var277 = false;
                  break label1456;
               }
            } else {
               label1528: {
                  if (var3 == 0) {
                     // $VF: monitorexit
                     return 0;
                  }

                  InputStream var10;
                  try {
                     var10 = this.in;
                  } catch (Throwable var247) {
                     var10000 = var247;
                     boolean var264 = false;
                     break label1528;
                  }

                  if (var10 == null) {
                     label1454:
                     try {
                        throw streamClosed();
                     } catch (Throwable var237) {
                        var10000 = var237;
                        boolean var276 = false;
                        break label1454;
                     }
                  } else {
                     label1529: {
                        int var5;
                        try {
                           var5 = this.pos;
                           var253 = this.count;
                        } catch (Throwable var246) {
                           var10000 = var246;
                           boolean var265 = false;
                           break label1529;
                        }

                        if (var5 < var253) {
                           if (var253 - var5 >= var3) {
                              var253 = var3;
                           } else {
                              var253 -= var5;
                           }

                           try {
                              System.arraycopy(var8, var5, var1, var2, var253);
                              this.pos += var253;
                           } catch (Throwable var242) {
                              var10000 = var242;
                              boolean var266 = false;
                              break label1529;
                           }

                           if (var253 == var3) {
                              break label1518;
                           }

                           try {
                              var5 = var10.available();
                           } catch (Throwable var241) {
                              var10000 = var241;
                              boolean var267 = false;
                              break label1529;
                           }

                           if (var5 == 0) {
                              break label1518;
                           }

                           var5 = var2 + var253;
                           var2 = var3 - var253;
                           var253 = var5;
                        } else {
                           var253 = var2;
                           var2 = var3;
                        }

                        while (true) {
                           int var6;
                           try {
                              var6 = this.markpos;
                           } catch (Throwable var240) {
                              var10000 = var240;
                              boolean var268 = false;
                              break;
                           }

                           label1512: {
                              int var7;
                              label1527: {
                                 var5 = -1;
                                 if (var6 == -1) {
                                    try {
                                       if (var2 >= var8.length) {
                                          var7 = var10.read(var1, var253, var2);
                                          break label1527;
                                       }
                                    } catch (Throwable var250) {
                                       var10000 = var250;
                                       boolean var269 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var6 = this.fillbuf(var10, var8);
                                 } catch (Throwable var239) {
                                    var10000 = var239;
                                    boolean var270 = false;
                                    break;
                                 }

                                 if (var6 == -1) {
                                    if (var2 != var3) {
                                       var5 = var3 - var2;
                                    }

                                    // $VF: monitorexit
                                    return var5;
                                 }

                                 byte[] var9 = var8;

                                 label1503: {
                                    try {
                                       if (var8 == this.buf) {
                                          break label1503;
                                       }

                                       var9 = this.buf;
                                    } catch (Throwable var249) {
                                       var10000 = var249;
                                       boolean var271 = false;
                                       break;
                                    }

                                    if (var9 == null) {
                                       try {
                                          throw streamClosed();
                                       } catch (Throwable var236) {
                                          var10000 = var236;
                                          boolean var272 = false;
                                          break;
                                       }
                                    }
                                 }

                                 try {
                                    var5 = this.count;
                                    var6 = this.pos;
                                 } catch (Throwable var245) {
                                    var10000 = var245;
                                    boolean var273 = false;
                                    break;
                                 }

                                 if (var5 - var6 >= var2) {
                                    var5 = var2;
                                 } else {
                                    var5 -= var6;
                                 }

                                 try {
                                    System.arraycopy(var9, var6, var1, var253, var5);
                                    this.pos += var5;
                                 } catch (Throwable var244) {
                                    var10000 = var244;
                                    boolean var274 = false;
                                    break;
                                 }

                                 var6 = var5;
                                 var8 = var9;
                                 break label1512;
                              }

                              var6 = var7;
                              if (var7 == -1) {
                                 if (var2 != var3) {
                                    var5 = var3 - var2;
                                 }

                                 // $VF: monitorexit
                                 return var5;
                              }
                           }

                           var2 -= var6;
                           if (var2 == 0) {
                              // $VF: monitorexit
                              return var3;
                           }

                           try {
                              var5 = var10.available();
                           } catch (Throwable var243) {
                              var10000 = var243;
                              boolean var275 = false;
                              break;
                           }

                           if (var5 == 0) {
                              // $VF: monitorexit
                              return var3 - var2;
                           }

                           var253 += var6;
                        }
                     }
                  }
               }
            }
         }

         Throwable var251 = var10000;
         // $VF: monitorexit
         throw var251;
      }

      // $VF: monitorexit
      return var253;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void release() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.buf != null) {
            this.byteArrayPool.put(this.buf);
            this.buf = null;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void reset() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label130: {
         int var1;
         label129: {
            try {
               if (this.buf != null) {
                  var1 = this.markpos;
                  break label129;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label130;
            }

            try {
               IOException var2 = new IOException("Stream is closed");
               throw var2;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var26 = false;
               break label130;
            }
         }

         label120:
         if (-1 != var1) {
            try {
               this.pos = var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label120;
            }

            // $VF: monitorexit
            return;
         } else {
            label119:
            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("Mark has been invalidated, pos: ");
               var3.append(this.pos);
               var3.append(" markLimit: ");
               var3.append(this.marklimit);
               RecyclableBufferedInputStream.InvalidMarkException var25 = new RecyclableBufferedInputStream.InvalidMarkException(var3.toString());
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var28 = false;
               break label119;
            }
         }
      }

      Throwable var24 = var10000;
      // $VF: monitorexit
      throw var24;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long skip(long var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 
      if (var1 < 1L) {
         // $VF: monitorexit
         return 0L;
      } else {
         Throwable var10000;
         label828: {
            byte[] var9;
            try {
               var9 = this.buf;
            } catch (Throwable var166) {
               var10000 = var166;
               boolean var10001 = false;
               break label828;
            }

            label825:
            if (var9 != null) {
               InputStream var10;
               try {
                  var10 = this.in;
               } catch (Throwable var164) {
                  var10000 = var164;
                  boolean var173 = false;
                  break label825;
               }

               label819:
               if (var10 != null) {
                  int var3;
                  int var4;
                  try {
                     var4 = this.count;
                     var3 = this.pos;
                  } catch (Throwable var162) {
                     var10000 = var162;
                     boolean var174 = false;
                     break label819;
                  }

                  label813:
                  if ((long)(var4 - var3) >= var1) {
                     try {
                        this.pos = (int)((long)var3 + var1);
                     } catch (Throwable var155) {
                        var10000 = var155;
                        boolean var175 = false;
                        break label813;
                     }

                     // $VF: monitorexit
                     return var1;
                  } else {
                     label833: {
                        long var5 = (long)var4 - (long)var3;

                        label834: {
                           try {
                              this.pos = var4;
                              if (this.markpos != -1 && var1 <= (long)this.marklimit) {
                                 var3 = this.fillbuf(var10, var9);
                                 break label834;
                              }
                           } catch (Throwable var161) {
                              var10000 = var161;
                              boolean var176 = false;
                              break label833;
                           }

                           try {
                              var1 = var10.skip(var1 - var5);
                           } catch (Throwable var160) {
                              var10000 = var160;
                              boolean var177 = false;
                              break label833;
                           }

                           if (var1 > 0L) {
                              try {
                                 this.markpos = -1;
                              } catch (Throwable var159) {
                                 var10000 = var159;
                                 boolean var178 = false;
                                 break label833;
                              }
                           }

                           // $VF: monitorexit
                           return var5 + var1;
                        }

                        if (var3 == -1) {
                           // $VF: monitorexit
                           return var5;
                        }

                        try {
                           var3 = this.count;
                           var4 = this.pos;
                        } catch (Throwable var158) {
                           var10000 = var158;
                           boolean var179 = false;
                           break label833;
                        }

                        label790:
                        if ((long)(var3 - var4) >= var1 - var5) {
                           try {
                              this.pos = (int)((long)var4 + var1 - var5);
                           } catch (Throwable var156) {
                              var10000 = var156;
                              boolean var180 = false;
                              break label790;
                           }

                           // $VF: monitorexit
                           return var1;
                        } else {
                           label835: {
                              long var7 = (long)var3;
                              var1 = (long)var4;

                              try {
                                 this.pos = var3;
                              } catch (Throwable var157) {
                                 var10000 = var157;
                                 boolean var181 = false;
                                 break label835;
                              }

                              // $VF: monitorexit
                              return var5 + var7 - var1;
                           }
                        }
                     }
                  }
               } else {
                  label818:
                  try {
                     throw streamClosed();
                  } catch (Throwable var163) {
                     var10000 = var163;
                     boolean var182 = false;
                     break label818;
                  }
               }
            } else {
               label824:
               try {
                  throw streamClosed();
               } catch (Throwable var165) {
                  var10000 = var165;
                  boolean var183 = false;
                  break label824;
               }
            }
         }

         Throwable var172 = var10000;
         // $VF: monitorexit
         throw var172;
      }
   }

   static class InvalidMarkException extends IOException {
      private static final long serialVersionUID = -4338378848813561757L;

      InvalidMarkException(String var1) {
         super(var1);
      }
   }
}
