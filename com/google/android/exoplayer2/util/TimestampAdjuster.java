package com.google.android.exoplayer2.util;

public final class TimestampAdjuster {
   private static final long MAX_PTS_PLUS_ONE = 8589934592L;
   public static final long MODE_NO_OFFSET = Long.MAX_VALUE;
   public static final long MODE_SHARED = 9223372036854775806L;
   private long firstSampleTimestampUs;
   private long lastUnadjustedTimestampUs;
   private final ThreadLocal<Long> nextSampleTimestampUs = new ThreadLocal<>();
   private long timestampOffsetUs;

   public TimestampAdjuster(long var1) {
      this.reset(var1);
   }

   public static long ptsToUs(long var0) {
      return var0 * 1000000L / 90000L;
   }

   public static long usToNonWrappedPts(long var0) {
      return var0 * 90000L / 1000000L;
   }

   public static long usToWrappedPts(long var0) {
      return usToNonWrappedPts(var0) % 8589934592L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long adjustSampleTimestamp(long var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 == -9223372036854775807L) {
         // $VF: monitorexit
         return -9223372036854775807L;
      } else {
         long var28;
         label130: {
            Throwable var10000;
            label129: {
               label134: {
                  long var5;
                  try {
                     if (this.timestampOffsetUs != -9223372036854775807L) {
                        break label134;
                     }

                     var5 = this.firstSampleTimestampUs;
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var10001 = false;
                     break label129;
                  }

                  var28 = var5;
                  if (var5 == 9223372036854775806L) {
                     try {
                        var28 = Assertions.checkNotNull(this.nextSampleTimestampUs.get());
                     } catch (Throwable var26) {
                        var10000 = var26;
                        boolean var29 = false;
                        break label129;
                     }
                  }

                  try {
                     this.timestampOffsetUs = var28 - var1;
                     this.notifyAll();
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var30 = false;
                     break label129;
                  }
               }

               label118:
               try {
                  this.lastUnadjustedTimestampUs = var1;
                  var28 = this.timestampOffsetUs;
                  break label130;
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var31 = false;
                  break label118;
               }
            }

            Throwable var7 = var10000;
            // $VF: monitorexit
            throw var7;
         }

         // $VF: monitorexit
         return var1 + var28;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long adjustTsTimestamp(long var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 == -9223372036854775807L) {
         // $VF: monitorexit
         return -9223372036854775807L;
      } else {
         label144: {
            Throwable var10000;
            label149: {
               long var5;
               try {
                  var5 = this.lastUnadjustedTimestampUs;
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var10001 = false;
                  break label149;
               }

               long var3;
               var3 = var1;
               label139:
               if (var5 != -9223372036854775807L) {
                  long var7;
                  try {
                     var7 = usToNonWrappedPts(var5);
                     var3 = (4294967296L + var7) / 8589934592L;
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var34 = false;
                     break label149;
                  }

                  var5 = (var3 - 1L) * 8589934592L + var1;
                  var1 += var3 * 8589934592L;
                  var3 = var1;

                  try {
                     if (Math.abs(var5 - var7) >= Math.abs(var1 - var7)) {
                        break label139;
                     }
                  } catch (Throwable var28) {
                     var10000 = var28;
                     boolean var35 = false;
                     break label149;
                  }

                  var3 = var5;
               }

               label130:
               try {
                  var1 = this.adjustSampleTimestamp(ptsToUs(var3));
                  break label144;
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var36 = false;
                  break label130;
               }
            }

            Throwable var9 = var10000;
            // $VF: monitorexit
            throw var9;
         }

         // $VF: monitorexit
         return var1;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getFirstSampleTimestampUs() {
      synchronized (this){} // $VF: monitorenter 
      boolean var7 = false /* VF: Semaphore variable */;

      long var3;
      try {
         var7 = true;
         var3 = this.firstSampleTimestampUs;
         var7 = false;
      } finally {
         if (var7) {
            // $VF: monitorexit
         }
      }

      long var1;
      label30: {
         if (var3 != Long.MAX_VALUE) {
            var1 = var3;
            if (var3 != 9223372036854775806L) {
               break label30;
            }
         }

         var1 = -9223372036854775807L;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getLastAdjustedTimestampUs() {
      synchronized (this){} // $VF: monitorenter 

      long var16;
      label76: {
         Throwable var10000;
         label75: {
            try {
               var16 = this.lastUnadjustedTimestampUs;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label75;
            }

            if (var16 != -9223372036854775807L) {
               label69:
               try {
                  var16 += this.timestampOffsetUs;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var17 = false;
                  break label69;
               }
            } else {
               label71:
               try {
                  var16 = this.getFirstSampleTimestampUs();
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var18 = false;
                  break label71;
               }
            }
            break label76;
         }

         Throwable var3 = var10000;
         // $VF: monitorexit
         throw var3;
      }

      // $VF: monitorexit
      return var16;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getTimestampOffsetUs() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.timestampOffsetUs;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void reset(long var1) {
      synchronized (this){} // $VF: monitorenter 

      label57: {
         Throwable var10000;
         label61: {
            try {
               this.firstSampleTimestampUs = var1;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label61;
            }

            if (var1 == Long.MAX_VALUE) {
               var1 = 0L;
            } else {
               var1 = -9223372036854775807L;
            }

            label52:
            try {
               this.timestampOffsetUs = var1;
               this.lastUnadjustedTimestampUs = -9223372036854775807L;
               break label57;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label52;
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
   public void sharedInitializeOrWait(boolean var1, long var2) throws InterruptedException {
      synchronized (this){} // $VF: monitorenter 

      label175: {
         Throwable var10000;
         label179: {
            boolean var4;
            label173: {
               label172: {
                  try {
                     if (this.firstSampleTimestampUs == 9223372036854775806L) {
                        break label172;
                     }
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var10001 = false;
                     break label179;
                  }

                  var4 = false;
                  break label173;
               }

               var4 = true;
            }

            long var5;
            try {
               Assertions.checkState(var4);
               var5 = this.timestampOffsetUs;
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var28 = false;
               break label179;
            }

            if (var5 != -9223372036854775807L) {
               // $VF: monitorexit
               return;
            }

            if (var1) {
               label157:
               try {
                  this.nextSampleTimestampUs.set(var2);
                  break label175;
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var29 = false;
                  break label157;
               }
            } else {
               while (true) {
                  try {
                     if (this.timestampOffsetUs != -9223372036854775807L) {
                        break label175;
                     }

                     this.wait();
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var30 = false;
                     break;
                  }
               }
            }
         }

         Throwable var7 = var10000;
         // $VF: monitorexit
         throw var7;
      }

      // $VF: monitorexit
   }
}
