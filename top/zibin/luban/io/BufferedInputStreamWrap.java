package top.zibin.luban.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class BufferedInputStreamWrap extends FilterInputStream {
   public static final int DEFAULT_MARK_READ_LIMIT = 8388608;
   private volatile byte[] buf;
   private int count;
   private int markLimit;
   private int markPos = -1;
   private int pos;

   public BufferedInputStreamWrap(InputStream var1) {
      this(var1, 65536);
   }

   BufferedInputStreamWrap(InputStream var1, int var2) {
      super(var1);
      this.buf = ArrayPoolProvide.getInstance().get(var2);
   }

   private int fillbuf(InputStream var1, byte[] var2) throws IOException {
      int var5 = this.markPos;
      if (var5 != -1) {
         int var4 = this.pos;
         int var3 = this.markLimit;
         if (var4 - var5 < var3) {
            byte[] var6;
            if (var5 == 0 && var3 > var2.length && this.count == var2.length) {
               var4 = var2.length * 2;
               if (var4 <= var3) {
                  var3 = var4;
               }

               var6 = ArrayPoolProvide.getInstance().get(var3);
               System.arraycopy(var2, 0, var6, 0, var2.length);
               this.buf = var6;
               ArrayPoolProvide.getInstance().put(var2);
            } else {
               var6 = var2;
               if (var5 > 0) {
                  System.arraycopy(var2, var5, var2, 0, var2.length - var5);
                  var6 = var2;
               }
            }

            var3 = this.pos - this.markPos;
            this.pos = var3;
            this.markPos = 0;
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
         this.markPos = -1;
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

      label66: {
         Throwable var10000;
         label70: {
            InputStream var4;
            try {
               var4 = this.in;
               if (this.buf == null) {
                  break label66;
               }
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label70;
            }

            if (var4 == null) {
               break label66;
            }

            int var1;
            int var2;
            int var3;
            try {
               var3 = this.count;
               var1 = this.pos;
               var2 = var4.available();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var12 = false;
               break label70;
            }

            // $VF: monitorexit
            return var3 - var1 + var2;
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
      return 0;
   }

   @Override
   public void close() throws IOException {
      if (this.buf != null) {
         ArrayPoolProvide.getInstance().put(this.buf);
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
         this.markLimit = this.buf.length;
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
         this.markLimit = Math.max(this.markLimit, var1);
         this.markPos = this.pos;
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

      int var222;
      label1329: {
         Throwable var10000;
         label1335: {
            byte[] var8;
            try {
               var8 = this.buf;
            } catch (Throwable var218) {
               var10000 = var218;
               boolean var10001 = false;
               break label1335;
            }

            if (var8 == null) {
               label1271:
               try {
                  throw streamClosed();
               } catch (Throwable var209) {
                  var10000 = var209;
                  boolean var241 = false;
                  break label1271;
               }
            } else {
               label1339: {
                  if (var3 == 0) {
                     // $VF: monitorexit
                     return 0;
                  }

                  InputStream var10;
                  try {
                     var10 = this.in;
                  } catch (Throwable var217) {
                     var10000 = var217;
                     boolean var229 = false;
                     break label1339;
                  }

                  if (var10 == null) {
                     label1269:
                     try {
                        throw streamClosed();
                     } catch (Throwable var208) {
                        var10000 = var208;
                        boolean var240 = false;
                        break label1269;
                     }
                  } else {
                     label1340: {
                        int var5;
                        try {
                           var222 = this.pos;
                           var5 = this.count;
                        } catch (Throwable var216) {
                           var10000 = var216;
                           boolean var230 = false;
                           break label1340;
                        }

                        if (var222 < var5) {
                           try {
                              var222 = Math.min(var5 - var222, var3);
                              System.arraycopy(var8, this.pos, var1, var2, var222);
                              this.pos += var222;
                           } catch (Throwable var213) {
                              var10000 = var213;
                              boolean var231 = false;
                              break label1340;
                           }

                           if (var222 == var3) {
                              break label1329;
                           }

                           try {
                              var5 = var10.available();
                           } catch (Throwable var212) {
                              var10000 = var212;
                              boolean var232 = false;
                              break label1340;
                           }

                           if (var5 == 0) {
                              break label1329;
                           }

                           var2 += var222;
                           var222 = var3 - var222;
                        } else {
                           var222 = var3;
                        }

                        while (true) {
                           try {
                              var5 = this.markPos;
                           } catch (Throwable var211) {
                              var10000 = var211;
                              boolean var233 = false;
                              break;
                           }

                           label1323: {
                              int var6;
                              int var7;
                              label1338: {
                                 var6 = -1;
                                 if (var5 == -1) {
                                    try {
                                       if (var222 >= var8.length) {
                                          var7 = var10.read(var1, var2, var222);
                                          break label1338;
                                       }
                                    } catch (Throwable var220) {
                                       var10000 = var220;
                                       boolean var234 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var5 = this.fillbuf(var10, var8);
                                 } catch (Throwable var210) {
                                    var10000 = var210;
                                    boolean var235 = false;
                                    break;
                                 }

                                 if (var5 == -1) {
                                    if (var222 != var3) {
                                       var6 = var3 - var222;
                                    }

                                    // $VF: monitorexit
                                    return var6;
                                 }

                                 byte[] var9 = var8;

                                 label1314: {
                                    try {
                                       if (var8 == this.buf) {
                                          break label1314;
                                       }

                                       var9 = this.buf;
                                    } catch (Throwable var219) {
                                       var10000 = var219;
                                       boolean var236 = false;
                                       break;
                                    }

                                    if (var9 == null) {
                                       try {
                                          throw streamClosed();
                                       } catch (Throwable var207) {
                                          var10000 = var207;
                                          boolean var237 = false;
                                          break;
                                       }
                                    }
                                 }

                                 try {
                                    var5 = Math.min(this.count - this.pos, var222);
                                    System.arraycopy(var9, this.pos, var1, var2, var5);
                                    this.pos += var5;
                                 } catch (Throwable var215) {
                                    var10000 = var215;
                                    boolean var238 = false;
                                    break;
                                 }

                                 var8 = var9;
                                 break label1323;
                              }

                              var5 = var7;
                              if (var7 == -1) {
                                 if (var222 != var3) {
                                    var6 = var3 - var222;
                                 }

                                 // $VF: monitorexit
                                 return var6;
                              }
                           }

                           var222 -= var5;
                           if (var222 == 0) {
                              // $VF: monitorexit
                              return var3;
                           }

                           int var228;
                           try {
                              var228 = var10.available();
                           } catch (Throwable var214) {
                              var10000 = var214;
                              boolean var239 = false;
                              break;
                           }

                           if (var228 == 0) {
                              // $VF: monitorexit
                              return var3 - var222;
                           }

                           var2 += var5;
                        }
                     }
                  }
               }
            }
         }

         Throwable var221 = var10000;
         // $VF: monitorexit
         throw var221;
      }

      // $VF: monitorexit
      return var222;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void release() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.buf != null) {
            ArrayPoolProvide.getInstance().put(this.buf);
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
                  var1 = this.markPos;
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
               var3.append(this.markLimit);
               BufferedInputStreamWrap.InvalidMarkException var25 = new BufferedInputStreamWrap.InvalidMarkException(var3.toString());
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
         label716: {
            byte[] var10;
            try {
               var10 = this.buf;
            } catch (Throwable var142) {
               var10000 = var142;
               boolean var10001 = false;
               break label716;
            }

            label713:
            if (var10 != null) {
               InputStream var9;
               try {
                  var9 = this.in;
               } catch (Throwable var140) {
                  var10000 = var140;
                  boolean var149 = false;
                  break label713;
               }

               label707:
               if (var9 != null) {
                  int var3;
                  int var4;
                  try {
                     var4 = this.count;
                     var3 = this.pos;
                  } catch (Throwable var138) {
                     var10000 = var138;
                     boolean var150 = false;
                     break label707;
                  }

                  label701:
                  if ((long)(var4 - var3) >= var1) {
                     try {
                        this.pos = (int)((long)var3 + var1);
                     } catch (Throwable var132) {
                        var10000 = var132;
                        boolean var151 = false;
                        break label701;
                     }

                     // $VF: monitorexit
                     return var1;
                  } else {
                     label721: {
                        long var5 = (long)var4 - (long)var3;

                        label722: {
                           try {
                              this.pos = var4;
                              if (this.markPos != -1 && var1 <= (long)this.markLimit) {
                                 var3 = this.fillbuf(var9, var10);
                                 break label722;
                              }
                           } catch (Throwable var137) {
                              var10000 = var137;
                              boolean var152 = false;
                              break label721;
                           }

                           try {
                              var1 = var9.skip(var1 - var5);
                           } catch (Throwable var136) {
                              var10000 = var136;
                              boolean var153 = false;
                              break label721;
                           }

                           // $VF: monitorexit
                           return var5 + var1;
                        }

                        if (var3 == -1) {
                           // $VF: monitorexit
                           return var5;
                        }

                        try {
                           var4 = this.count;
                           var3 = this.pos;
                        } catch (Throwable var135) {
                           var10000 = var135;
                           boolean var154 = false;
                           break label721;
                        }

                        label682:
                        if ((long)(var4 - var3) >= var1 - var5) {
                           try {
                              this.pos = (int)((long)var3 + var1 - var5);
                           } catch (Throwable var133) {
                              var10000 = var133;
                              boolean var155 = false;
                              break label682;
                           }

                           // $VF: monitorexit
                           return var1;
                        } else {
                           label723: {
                              long var7 = (long)var4;
                              var1 = (long)var3;

                              try {
                                 this.pos = var4;
                              } catch (Throwable var134) {
                                 var10000 = var134;
                                 boolean var156 = false;
                                 break label723;
                              }

                              // $VF: monitorexit
                              return var5 + var7 - var1;
                           }
                        }
                     }
                  }
               } else {
                  label706:
                  try {
                     throw streamClosed();
                  } catch (Throwable var139) {
                     var10000 = var139;
                     boolean var157 = false;
                     break label706;
                  }
               }
            } else {
               label712:
               try {
                  throw streamClosed();
               } catch (Throwable var141) {
                  var10000 = var141;
                  boolean var158 = false;
                  break label712;
               }
            }
         }

         Throwable var148 = var10000;
         // $VF: monitorexit
         throw var148;
      }
   }

   static class InvalidMarkException extends IOException {
      private static final long serialVersionUID = -4338378848813561759L;

      InvalidMarkException(String var1) {
         super(var1);
      }
   }
}
