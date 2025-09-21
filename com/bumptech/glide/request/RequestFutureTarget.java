package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {
   private static final RequestFutureTarget.Waiter DEFAULT_WAITER = new RequestFutureTarget.Waiter();
   private final boolean assertBackgroundThread;
   private GlideException exception;
   private final int height;
   private boolean isCancelled;
   private boolean loadFailed;
   private Request request;
   private R resource;
   private boolean resultReceived;
   private final RequestFutureTarget.Waiter waiter;
   private final int width;

   public RequestFutureTarget(int var1, int var2) {
      this(var1, var2, true, DEFAULT_WAITER);
   }

   RequestFutureTarget(int var1, int var2, boolean var3, RequestFutureTarget.Waiter var4) {
      this.width = var1;
      this.height = var2;
      this.assertBackgroundThread = var3;
      this.waiter = var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private R doGet(Long var1) throws ExecutionException, InterruptedException, TimeoutException {
      synchronized (this){} // $VF: monitorenter 

      label1212: {
         label1211: {
            Throwable var10000;
            label1216: {
               try {
                  if (this.assertBackgroundThread && !this.isDone()) {
                     Util.assertBackgroundThread();
                  }
               } catch (Throwable var183) {
                  var10000 = var183;
                  boolean var10001 = false;
                  break label1216;
               }

               label1208: {
                  label1217: {
                     try {
                        if (this.isCancelled) {
                           break label1217;
                        }

                        if (this.loadFailed) {
                           break label1208;
                        }

                        if (this.resultReceived) {
                           var193 = this.resource;
                           break label1212;
                        }
                     } catch (Throwable var187) {
                        var10000 = var187;
                        boolean var197 = false;
                        break label1216;
                     }

                     if (var1 == null) {
                        try {
                           this.waiter.waitForTimeout(this, 0L);
                        } catch (Throwable var182) {
                           var10000 = var182;
                           boolean var198 = false;
                           break label1216;
                        }
                     } else {
                        label1196: {
                           long var2;
                           long var4;
                           try {
                              if (var1 <= 0L) {
                                 break label1196;
                              }

                              var2 = System.currentTimeMillis();
                              var4 = var1 + var2;
                           } catch (Throwable var186) {
                              var10000 = var186;
                              boolean var199 = false;
                              break label1216;
                           }

                           while (true) {
                              try {
                                 if (this.isDone()) {
                                    break;
                                 }
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 boolean var200 = false;
                                 break label1216;
                              }

                              if (var2 >= var4) {
                                 break;
                              }

                              try {
                                 this.waiter.waitForTimeout(this, var4 - var2);
                                 var2 = System.currentTimeMillis();
                              } catch (Throwable var181) {
                                 var10000 = var181;
                                 boolean var201 = false;
                                 break label1216;
                              }
                           }
                        }
                     }

                     label1184: {
                        label1183: {
                           label1182: {
                              try {
                                 if (!Thread.interrupted()) {
                                    if (this.loadFailed) {
                                       break label1182;
                                    }

                                    if (this.isCancelled) {
                                       break label1183;
                                    }

                                    if (!this.resultReceived) {
                                       break label1184;
                                    }

                                    var189 = this.resource;
                                    break label1211;
                                 }
                              } catch (Throwable var184) {
                                 var10000 = var184;
                                 boolean var202 = false;
                                 break label1216;
                              }

                              try {
                                 InterruptedException var188 = new InterruptedException();
                                 throw var188;
                              } catch (Throwable var178) {
                                 var10000 = var178;
                                 boolean var203 = false;
                                 break label1216;
                              }
                           }

                           try {
                              ExecutionException var192 = new ExecutionException(this.exception);
                              throw var192;
                           } catch (Throwable var177) {
                              var10000 = var177;
                              boolean var206 = false;
                              break label1216;
                           }
                        }

                        try {
                           CancellationException var191 = new CancellationException();
                           throw var191;
                        } catch (Throwable var176) {
                           var10000 = var176;
                           boolean var205 = false;
                           break label1216;
                        }
                     }

                     try {
                        TimeoutException var190 = new TimeoutException();
                        throw var190;
                     } catch (Throwable var175) {
                        var10000 = var175;
                        boolean var204 = false;
                        break label1216;
                     }
                  }

                  try {
                     CancellationException var196 = new CancellationException();
                     throw var196;
                  } catch (Throwable var180) {
                     var10000 = var180;
                     boolean var208 = false;
                     break label1216;
                  }
               }

               label1153:
               try {
                  ExecutionException var194 = new ExecutionException(this.exception);
                  throw var194;
               } catch (Throwable var179) {
                  var10000 = var179;
                  boolean var207 = false;
                  break label1153;
               }
            }

            Throwable var195 = var10000;
            // $VF: monitorexit
            throw var195;
         }

         // $VF: monitorexit
         return (R)var189;
      }

      // $VF: monitorexit
      return (R)var193;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean cancel(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label211: {
         try {
            if (this.isDone()) {
               // $VF: monitorexit
               return false;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label211;
         }

         try {
            this.isCancelled = true;
            this.waiter.notifyAll(this);
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var34 = false;
            break label211;
         }

         Request var2 = null;
         if (var1) {
            try {
               var2 = this.request;
               this.request = null;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var35 = false;
               break label211;
            }
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var36 = false;
            break label211;
         }

         if (var2 != null) {
            var2.clear();
         }

         return true;
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var37 = false;
            continue;
         }
      }
   }

   @Override
   public R get() throws InterruptedException, ExecutionException {
      try {
         return this.doGet(null);
      } catch (TimeoutException var2) {
         throw new AssertionError(var2);
      }
   }

   @Override
   public R get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
      return this.doGet(var3.toMillis(var1));
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Request getRequest() {
      synchronized (this){} // $VF: monitorenter 

      Request var1;
      try {
         var1 = this.request;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   @Override
   public void getSize(SizeReadyCallback var1) {
      var1.onSizeReady(this.width, this.height);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCancelled() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isCancelled;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isDone() {
      synchronized (this){} // $VF: monitorenter 
      boolean var4 = false /* VF: Semaphore variable */;

      boolean var6;
      label44: {
         label43: {
            try {
               var4 = true;
               if (this.isCancelled) {
                  var4 = false;
                  break label43;
               }

               if (this.resultReceived) {
                  var4 = false;
                  break label43;
               }

               var6 = this.loadFailed;
               var4 = false;
            } finally {
               if (var4) {
                  // $VF: monitorexit
               }
            }

            if (!var6) {
               var6 = false;
               break label44;
            }
         }

         var6 = true;
      }

      // $VF: monitorexit
      return var6;
   }

   @Override
   public void onDestroy() {
   }

   @Override
   public void onLoadCleared(Drawable var1) {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onLoadFailed(Drawable var1) {
      synchronized (this){} // $VF: monitorenter 
      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean onLoadFailed(GlideException var1, Object var2, Target<R> var3, boolean var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.loadFailed = true;
         this.exception = var1;
         this.waiter.notifyAll(this);
      } finally {
         // $VF: monitorexit
      }

      return false;
   }

   @Override
   public void onLoadStarted(Drawable var1) {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onResourceReady(R var1, Transition<? super R> var2) {
      synchronized (this){} // $VF: monitorenter 
      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean onResourceReady(R var1, Object var2, Target<R> var3, DataSource var4, boolean var5) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.resultReceived = true;
         this.resource = (R)var1;
         this.waiter.notifyAll(this);
      } finally {
         // $VF: monitorexit
      }

      return false;
   }

   @Override
   public void onStart() {
   }

   @Override
   public void onStop() {
   }

   @Override
   public void removeCallback(SizeReadyCallback var1) {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setRequest(Request var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.request = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   static class Waiter {
      void notifyAll(Object var1) {
         var1.notifyAll();
      }

      void waitForTimeout(Object var1, long var2) throws InterruptedException {
         var1.wait(var2);
      }
   }
}
