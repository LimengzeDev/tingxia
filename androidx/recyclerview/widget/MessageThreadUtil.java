package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

class MessageThreadUtil<T> implements ThreadUtil<T> {
   @Override
   public ThreadUtil.BackgroundCallback<T> getBackgroundProxy(ThreadUtil.BackgroundCallback<T> var1) {
      return new ThreadUtil.BackgroundCallback<T>(this, var1) {
         static final int LOAD_TILE = 3;
         static final int RECYCLE_TILE = 4;
         static final int REFRESH = 1;
         static final int UPDATE_RANGE = 2;
         private Runnable mBackgroundRunnable;
         AtomicBoolean mBackgroundRunning;
         private final Executor mExecutor;
         final MessageThreadUtil.MessageQueue mQueue;
         final MessageThreadUtil this$0;
         final ThreadUtil.BackgroundCallback val$callback;

         {
            this.this$0 = var1;
            this.val$callback = var2;
            this.mQueue = new MessageThreadUtil.MessageQueue();
            this.mExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
            this.mBackgroundRunning = new AtomicBoolean(false);
            this.mBackgroundRunnable = new Runnable(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public void run() {
                  while (true) {
                     MessageThreadUtil.SyncQueueItem var3 = this.this$1.mQueue.next();
                     if (var3 == null) {
                        this.this$1.mBackgroundRunning.set(false);
                        return;
                     }

                     int var1 = var3.what;
                     if (var1 != 1) {
                        if (var1 != 2) {
                           if (var1 != 3) {
                              if (var1 != 4) {
                                 StringBuilder var4 = new StringBuilder();
                                 var4.append("Unsupported message, what=");
                                 var4.append(var3.what);
                                 Log.e("ThreadUtil", var4.toString());
                              } else {
                                 TileList.Tile var2 = (TileList.Tile)var3.data;
                                 this.this$1.val$callback.recycleTile(var2);
                              }
                           } else {
                              this.this$1.val$callback.loadTile(var3.arg1, var3.arg2);
                           }
                        } else {
                           this.this$1.mQueue.removeMessages(2);
                           this.this$1.mQueue.removeMessages(3);
                           this.this$1.val$callback.updateRange(var3.arg1, var3.arg2, var3.arg3, var3.arg4, var3.arg5);
                        }
                     } else {
                        this.this$1.mQueue.removeMessages(1);
                        this.this$1.val$callback.refresh(var3.arg1);
                     }
                  }
               }
            };
         }

         private void maybeExecuteBackgroundRunnable() {
            if (this.mBackgroundRunning.compareAndSet(false, true)) {
               this.mExecutor.execute(this.mBackgroundRunnable);
            }
         }

         private void sendMessage(MessageThreadUtil.SyncQueueItem var1) {
            this.mQueue.sendMessage(var1);
            this.maybeExecuteBackgroundRunnable();
         }

         private void sendMessageAtFrontOfQueue(MessageThreadUtil.SyncQueueItem var1) {
            this.mQueue.sendMessageAtFrontOfQueue(var1);
            this.maybeExecuteBackgroundRunnable();
         }

         @Override
         public void loadTile(int var1, int var2) {
            this.sendMessage(MessageThreadUtil.SyncQueueItem.obtainMessage(3, var1, var2));
         }

         @Override
         public void recycleTile(TileList.Tile<T> var1) {
            this.sendMessage(MessageThreadUtil.SyncQueueItem.obtainMessage(4, 0, var1));
         }

         @Override
         public void refresh(int var1) {
            this.sendMessageAtFrontOfQueue(MessageThreadUtil.SyncQueueItem.obtainMessage(1, var1, null));
         }

         @Override
         public void updateRange(int var1, int var2, int var3, int var4, int var5) {
            this.sendMessageAtFrontOfQueue(MessageThreadUtil.SyncQueueItem.obtainMessage(2, var1, var2, var3, var4, var5, null));
         }
      };
   }

   @Override
   public ThreadUtil.MainThreadCallback<T> getMainThreadProxy(ThreadUtil.MainThreadCallback<T> var1) {
      return new ThreadUtil.MainThreadCallback<T>(this, var1) {
         static final int ADD_TILE = 2;
         static final int REMOVE_TILE = 3;
         static final int UPDATE_ITEM_COUNT = 1;
         private final Handler mMainThreadHandler;
         private Runnable mMainThreadRunnable;
         final MessageThreadUtil.MessageQueue mQueue;
         final MessageThreadUtil this$0;
         final ThreadUtil.MainThreadCallback val$callback;

         {
            this.this$0 = var1;
            this.val$callback = var2;
            this.mQueue = new MessageThreadUtil.MessageQueue();
            this.mMainThreadHandler = new Handler(Looper.getMainLooper());
            this.mMainThreadRunnable = new Runnable(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public void run() {
                  for (MessageThreadUtil.SyncQueueItem var2 = this.this$1.mQueue.next(); var2 != null; var2 = this.this$1.mQueue.next()) {
                     int var1 = var2.what;
                     if (var1 != 1) {
                        if (var1 != 2) {
                           if (var1 != 3) {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Unsupported message, what=");
                              var3.append(var2.what);
                              Log.e("ThreadUtil", var3.toString());
                           } else {
                              this.this$1.val$callback.removeTile(var2.arg1, var2.arg2);
                           }
                        } else {
                           TileList.Tile var4 = (TileList.Tile)var2.data;
                           this.this$1.val$callback.addTile(var2.arg1, var4);
                        }
                     } else {
                        this.this$1.val$callback.updateItemCount(var2.arg1, var2.arg2);
                     }
                  }
               }
            };
         }

         private void sendMessage(MessageThreadUtil.SyncQueueItem var1) {
            this.mQueue.sendMessage(var1);
            this.mMainThreadHandler.post(this.mMainThreadRunnable);
         }

         @Override
         public void addTile(int var1, TileList.Tile<T> var2) {
            this.sendMessage(MessageThreadUtil.SyncQueueItem.obtainMessage(2, var1, var2));
         }

         @Override
         public void removeTile(int var1, int var2) {
            this.sendMessage(MessageThreadUtil.SyncQueueItem.obtainMessage(3, var1, var2));
         }

         @Override
         public void updateItemCount(int var1, int var2) {
            this.sendMessage(MessageThreadUtil.SyncQueueItem.obtainMessage(1, var1, var2));
         }
      };
   }

   static class MessageQueue {
      private MessageThreadUtil.SyncQueueItem mRoot;

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      MessageThreadUtil.SyncQueueItem next() {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label60: {
            MessageThreadUtil.SyncQueueItem var1;
            try {
               var1 = this.mRoot;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label60;
            }

            if (var1 == null) {
               // $VF: monitorexit
               return null;
            }

            try {
               this.mRoot = var1.next;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label60;
            }

            // $VF: monitorexit
            return var1;
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void removeMessages(int var1) {
         synchronized (this){} // $VF: monitorenter 

         label257:
         while (true) {
            Throwable var10000;
            label261: {
               MessageThreadUtil.SyncQueueItem var2;
               try {
                  var2 = this.mRoot;
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label261;
               }

               if (var2 != null) {
                  try {
                     if (var2.what == var1) {
                        var2 = this.mRoot;
                        this.mRoot = var2.next;
                        var2.recycle();
                        continue;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var38 = false;
                     break label261;
                  }
               }

               MessageThreadUtil.SyncQueueItem var3;
               try {
                  var3 = this.mRoot;
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var39 = false;
                  break label261;
               }

               if (var3 == null) {
                  break;
               }

               try {
                  var2 = var3.next;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var40 = false;
                  break label261;
               }

               while (true) {
                  if (var2 == null) {
                     break label257;
                  }

                  MessageThreadUtil.SyncQueueItem var4;
                  label236: {
                     try {
                        var4 = var2.next;
                        if (var2.what == var1) {
                           var3.next = var4;
                           var2.recycle();
                           break label236;
                        }
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var41 = false;
                        break;
                     }

                     var3 = var2;
                  }

                  var2 = var4;
               }
            }

            Throwable var36 = var10000;
            // $VF: monitorexit
            throw var36;
         }

         // $VF: monitorexit
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void sendMessage(MessageThreadUtil.SyncQueueItem var1) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label155: {
            MessageThreadUtil.SyncQueueItem var3;
            try {
               var3 = this.mRoot;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label155;
            }

            MessageThreadUtil.SyncQueueItem var2 = var3;
            label140:
            if (var3 == null) {
               try {
                  this.mRoot = var1;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  break label140;
               }

               // $VF: monitorexit
               return;
            } else {
               label156: {
                  while (true) {
                     try {
                        if (var2.next == null) {
                           break;
                        }

                        var2 = var2.next;
                     } catch (Throwable var22) {
                        var10000 = var22;
                        boolean var25 = false;
                        break label156;
                     }
                  }

                  try {
                     var2.next = var1;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var26 = false;
                     break label156;
                  }

                  // $VF: monitorexit
                  return;
               }
            }
         }

         Throwable var24 = var10000;
         // $VF: monitorexit
         throw var24;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void sendMessageAtFrontOfQueue(MessageThreadUtil.SyncQueueItem var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            var1.next = this.mRoot;
            this.mRoot = var1;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   static class SyncQueueItem {
      private static MessageThreadUtil.SyncQueueItem sPool;
      private static final Object sPoolLock = new Object();
      public int arg1;
      public int arg2;
      public int arg3;
      public int arg4;
      public int arg5;
      public Object data;
      MessageThreadUtil.SyncQueueItem next;
      public int what;

      static MessageThreadUtil.SyncQueueItem obtainMessage(int var0, int var1, int var2) {
         return obtainMessage(var0, var1, var2, 0, 0, 0, null);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static MessageThreadUtil.SyncQueueItem obtainMessage(int var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
         Object var8 = sPoolLock;
         synchronized (var8){} // $VF: monitorenter 

         Throwable var10000;
         label166: {
            MessageThreadUtil.SyncQueueItem var7;
            try {
               var7 = sPool;
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label166;
            }

            if (var7 == null) {
               try {
                  var7 = new MessageThreadUtil.SyncQueueItem();
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var40 = false;
                  break label166;
               }
            } else {
               try {
                  sPool = var7.next;
                  var7.next = null;
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var41 = false;
                  break label166;
               }
            }

            label153:
            try {
               var7.what = var0;
               var7.arg1 = var1;
               var7.arg2 = var2;
               var7.arg3 = var3;
               var7.arg4 = var4;
               var7.arg5 = var5;
               var7.data = var6;
               // $VF: monitorexit
               return var7;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var42 = false;
               break label153;
            }
         }

         while (true) {
            var6 = var10000;

            try {
               // $VF: monitorexit
               throw var6;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var43 = false;
               continue;
            }
         }
      }

      static MessageThreadUtil.SyncQueueItem obtainMessage(int var0, int var1, Object var2) {
         return obtainMessage(var0, var1, 0, 0, 0, 0, var2);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void recycle() {
         this.next = null;
         this.arg5 = 0;
         this.arg4 = 0;
         this.arg3 = 0;
         this.arg2 = 0;
         this.arg1 = 0;
         this.what = 0;
         this.data = null;
         Object var1 = sPoolLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label128: {
            MessageThreadUtil.SyncQueueItem var2;
            try {
               var2 = sPool;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label128;
            }

            if (var2 != null) {
               try {
                  this.next = var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var24 = false;
                  break label128;
               }
            }

            label117:
            try {
               sPool = this;
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label117;
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }
   }
}
