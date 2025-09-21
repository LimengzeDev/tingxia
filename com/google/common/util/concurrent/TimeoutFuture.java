package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class TimeoutFuture<V> extends FluentFuture.TrustedFuture<V> {
   @CheckForNull
   private ListenableFuture<V> delegateRef;
   @CheckForNull
   private ScheduledFuture<?> timer;

   private TimeoutFuture(ListenableFuture<V> var1) {
      this.delegateRef = Preconditions.checkNotNull(var1);
   }

   static <V> ListenableFuture<V> create(ListenableFuture<V> var0, long var1, TimeUnit var3, ScheduledExecutorService var4) {
      TimeoutFuture var6 = new TimeoutFuture(var0);
      TimeoutFuture.Fire var5 = new TimeoutFuture.Fire(var6);
      var6.timer = var4.schedule(var5, var1, var3);
      var0.addListener(var5, MoreExecutors.directExecutor());
      return var6;
   }

   @Override
   protected void afterDone() {
      this.maybePropagateCancellationTo(this.delegateRef);
      ScheduledFuture var1 = this.timer;
      if (var1 != null) {
         var1.cancel(false);
      }

      this.delegateRef = null;
      this.timer = null;
   }

   @CheckForNull
   @Override
   protected String pendingToString() {
      ListenableFuture var3 = this.delegateRef;
      ScheduledFuture var5 = this.timer;
      if (var3 != null) {
         String var4 = String.valueOf(var3);
         StringBuilder var6 = new StringBuilder(String.valueOf(var4).length() + 14);
         var6.append("inputFuture=[");
         var6.append(var4);
         var6.append("]");
         var4 = var6.toString();
         String var7 = var4;
         if (var5 != null) {
            long var1 = var5.getDelay(TimeUnit.MILLISECONDS);
            var7 = var4;
            if (var1 > 0L) {
               var4 = String.valueOf(var4);
               StringBuilder var8 = new StringBuilder(String.valueOf(var4).length() + 43);
               var8.append(var4);
               var8.append(", remaining delay=[");
               var8.append(var1);
               var8.append(" ms]");
               var7 = var8.toString();
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private static final class Fire<V> implements Runnable {
      @CheckForNull
      TimeoutFuture<V> timeoutFutureRef;

      Fire(TimeoutFuture<V> var1) {
         this.timeoutFutureRef = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void run() {
         TimeoutFuture var9 = this.timeoutFutureRef;
         if (var9 != null) {
            ListenableFuture var8 = var9.delegateRef;
            if (var8 != null) {
               this.timeoutFutureRef = null;
               if (var8.isDone()) {
                  var9.setFuture(var8);
               } else {
                  label2430: {
                     Throwable var10000;
                     label2440: {
                        ScheduledFuture var10;
                        try {
                           var10 = var9.timer;
                           var9.timer = null;
                        } catch (Throwable var517) {
                           var10000 = var517;
                           boolean var10001 = false;
                           break label2440;
                        }

                        String var521;
                        label2441: {
                           String var6;
                           label2442: {
                              String var7 = "Timed out";
                              var521 = var7;
                              if (var10 != null) {
                                 var6 = var7;

                                 long var3;
                                 try {
                                    var3 = Math.abs(var10.getDelay(TimeUnit.MILLISECONDS));
                                 } catch (Throwable var516) {
                                    var10000 = var516;
                                    boolean var528 = false;
                                    break label2442;
                                 }

                                 var521 = var7;
                                 if (var3 > 10L) {
                                    var6 = var7;

                                    int var1;
                                    try {
                                       var1 = "Timed out".length();
                                    } catch (Throwable var515) {
                                       var10000 = var515;
                                       boolean var529 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519 = new StringBuilder;
                                    } catch (Throwable var514) {
                                       var10000 = var514;
                                       boolean var530 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519./* $VF: Unable to resugar constructor */<init>(var1 + 66);
                                    } catch (Throwable var513) {
                                       var10000 = var513;
                                       boolean var531 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519.append("Timed out");
                                    } catch (Throwable var512) {
                                       var10000 = var512;
                                       boolean var532 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519.append(" (timeout delayed by ");
                                    } catch (Throwable var511) {
                                       var10000 = var511;
                                       boolean var533 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519.append(var3);
                                    } catch (Throwable var510) {
                                       var10000 = var510;
                                       boolean var534 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var519.append(" ms after scheduled time)");
                                    } catch (Throwable var509) {
                                       var10000 = var509;
                                       boolean var535 = false;
                                       break label2442;
                                    }

                                    var6 = var7;

                                    try {
                                       var521 = var519.toString();
                                    } catch (Throwable var508) {
                                       var10000 = var508;
                                       boolean var536 = false;
                                       break label2442;
                                    }
                                 }
                              }

                              var6 = var521;

                              try {
                                 var526 = String.valueOf(var521);
                              } catch (Throwable var507) {
                                 var10000 = var507;
                                 boolean var537 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              String var11;
                              try {
                                 var11 = String.valueOf(var8);
                              } catch (Throwable var506) {
                                 var10000 = var506;
                                 boolean var538 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              int var2;
                              try {
                                 var2 = String.valueOf(var526).length();
                              } catch (Throwable var505) {
                                 var10000 = var505;
                                 boolean var539 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              int var518;
                              try {
                                 var518 = String.valueOf(var11).length();
                              } catch (Throwable var504) {
                                 var10000 = var504;
                                 boolean var540 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              try {
                                 var524 = new StringBuilder;
                              } catch (Throwable var503) {
                                 var10000 = var503;
                                 boolean var541 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              try {
                                 var524./* $VF: Unable to resugar constructor */<init>(var2 + 2 + var518);
                              } catch (Throwable var502) {
                                 var10000 = var502;
                                 boolean var542 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              try {
                                 var524.append(var526);
                              } catch (Throwable var501) {
                                 var10000 = var501;
                                 boolean var543 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              try {
                                 var524.append(": ");
                              } catch (Throwable var500) {
                                 var10000 = var500;
                                 boolean var544 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              try {
                                 var524.append(var11);
                              } catch (Throwable var499) {
                                 var10000 = var499;
                                 boolean var545 = false;
                                 break label2442;
                              }

                              var6 = var521;

                              label2357:
                              try {
                                 var521 = var524.toString();
                                 break label2441;
                              } catch (Throwable var498) {
                                 var10000 = var498;
                                 boolean var546 = false;
                                 break label2357;
                              }
                           }

                           Throwable var520 = var10000;

                           try {
                              TimeoutFuture.TimeoutFutureException var525 = new TimeoutFuture.TimeoutFutureException(var6);
                              var9.setException(var525);
                              throw var520;
                           } catch (Throwable var496) {
                              var10000 = var496;
                              boolean var547 = false;
                              break label2440;
                           }
                        }

                        label2353:
                        try {
                           TimeoutFuture.TimeoutFutureException var523 = new TimeoutFuture.TimeoutFutureException(var521);
                           var9.setException(var523);
                           break label2430;
                        } catch (Throwable var497) {
                           var10000 = var497;
                           boolean var548 = false;
                           break label2353;
                        }
                     }

                     Throwable var522 = var10000;
                     var8.cancel(true);
                     throw var522;
                  }

                  var8.cancel(true);
               }
            }
         }
      }
   }

   private static final class TimeoutFutureException extends TimeoutException {
      private TimeoutFutureException(String var1) {
         super(var1);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Throwable fillInStackTrace() {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.setStackTrace(new StackTraceElement[0]);
         } finally {
            // $VF: monitorexit
         }

         return this;
      }
   }
}
