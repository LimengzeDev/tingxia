package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

final class SystemHandlerWrapper implements HandlerWrapper {
   private static final int MAX_POOL_SIZE = 50;
   private static final List<SystemHandlerWrapper.SystemMessage> messagePool = new ArrayList<>(50);
   private final Handler handler;

   public SystemHandlerWrapper(Handler var1) {
      this.handler = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static SystemHandlerWrapper.SystemMessage obtainSystemMessage() {
      List var1 = messagePool;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label145: {
         SystemHandlerWrapper.SystemMessage var0;
         label139: {
            try {
               if (var1.isEmpty()) {
                  var0 = new SystemHandlerWrapper.SystemMessage();
                  break label139;
               }
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label145;
            }

            try {
               var0 = (SystemHandlerWrapper.SystemMessage)var1.remove(var1.size() - 1);
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label145;
            }
         }

         label130:
         try {
            // $VF: monitorexit
            return var0;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var24 = false;
            break label130;
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var25 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void recycleMessage(SystemHandlerWrapper.SystemMessage var0) {
      List var1 = messagePool;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (var1.size() < 50) {
               var1.add(var0);
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var14 = var10000;

         try {
            // $VF: monitorexit
            throw var14;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            continue;
         }
      }
   }

   @Override
   public Looper getLooper() {
      return this.handler.getLooper();
   }

   @Override
   public boolean hasMessages(int var1) {
      return this.handler.hasMessages(var1);
   }

   @Override
   public HandlerWrapper.Message obtainMessage(int var1) {
      return obtainSystemMessage().setMessage(this.handler.obtainMessage(var1), this);
   }

   @Override
   public HandlerWrapper.Message obtainMessage(int var1, int var2, int var3) {
      return obtainSystemMessage().setMessage(this.handler.obtainMessage(var1, var2, var3), this);
   }

   @Override
   public HandlerWrapper.Message obtainMessage(int var1, int var2, int var3, Object var4) {
      return obtainSystemMessage().setMessage(this.handler.obtainMessage(var1, var2, var3, var4), this);
   }

   @Override
   public HandlerWrapper.Message obtainMessage(int var1, Object var2) {
      return obtainSystemMessage().setMessage(this.handler.obtainMessage(var1, var2), this);
   }

   @Override
   public boolean post(Runnable var1) {
      return this.handler.post(var1);
   }

   @Override
   public boolean postAtFrontOfQueue(Runnable var1) {
      return this.handler.postAtFrontOfQueue(var1);
   }

   @Override
   public boolean postDelayed(Runnable var1, long var2) {
      return this.handler.postDelayed(var1, var2);
   }

   @Override
   public void removeCallbacksAndMessages(Object var1) {
      this.handler.removeCallbacksAndMessages(var1);
   }

   @Override
   public void removeMessages(int var1) {
      this.handler.removeMessages(var1);
   }

   @Override
   public boolean sendEmptyMessage(int var1) {
      return this.handler.sendEmptyMessage(var1);
   }

   @Override
   public boolean sendEmptyMessageAtTime(int var1, long var2) {
      return this.handler.sendEmptyMessageAtTime(var1, var2);
   }

   @Override
   public boolean sendEmptyMessageDelayed(int var1, int var2) {
      return this.handler.sendEmptyMessageDelayed(var1, (long)var2);
   }

   @Override
   public boolean sendMessageAtFrontOfQueue(HandlerWrapper.Message var1) {
      return ((SystemHandlerWrapper.SystemMessage)var1).sendAtFrontOfQueue(this.handler);
   }

   private static final class SystemMessage implements HandlerWrapper.Message {
      private SystemHandlerWrapper handler;
      private android.os.Message message;

      private SystemMessage() {
      }

      private void recycle() {
         this.message = null;
         this.handler = null;
         SystemHandlerWrapper.recycleMessage(this);
      }

      @Override
      public HandlerWrapper getTarget() {
         return Assertions.checkNotNull(this.handler);
      }

      public boolean sendAtFrontOfQueue(Handler var1) {
         boolean var2 = var1.sendMessageAtFrontOfQueue(Assertions.checkNotNull(this.message));
         this.recycle();
         return var2;
      }

      @Override
      public void sendToTarget() {
         Assertions.checkNotNull(this.message).sendToTarget();
         this.recycle();
      }

      public SystemHandlerWrapper.SystemMessage setMessage(android.os.Message var1, SystemHandlerWrapper var2) {
         this.message = var1;
         this.handler = var2;
         return this;
      }
   }
}
