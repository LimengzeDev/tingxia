package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import java.util.concurrent.TimeoutException;

public final class PlayerMessage {
   private final Clock clock;
   private boolean deleteAfterDelivery;
   private boolean isCanceled;
   private boolean isDelivered;
   private boolean isProcessed;
   private boolean isSent;
   private Looper looper;
   private int mediaItemIndex;
   private Object payload;
   private long positionMs;
   private final PlayerMessage.Sender sender;
   private final PlayerMessage.Target target;
   private final Timeline timeline;
   private int type;

   public PlayerMessage(PlayerMessage.Sender var1, PlayerMessage.Target var2, Timeline var3, int var4, Clock var5, Looper var6) {
      this.sender = var1;
      this.target = var2;
      this.timeline = var3;
      this.looper = var6;
      this.clock = var5;
      this.mediaItemIndex = var4;
      this.positionMs = -9223372036854775807L;
      this.deleteAfterDelivery = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean blockUntilDelivered() throws InterruptedException {
      synchronized (this){} // $VF: monitorenter 

      boolean var23;
      label161: {
         Throwable var10000;
         label165: {
            label159: {
               label158: {
                  try {
                     Assertions.checkState(this.isSent);
                     if (this.looper.getThread() != Thread.currentThread()) {
                        break label158;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var10001 = false;
                     break label165;
                  }

                  var23 = false;
                  break label159;
               }

               var23 = true;
            }

            try {
               Assertions.checkState(var23);
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var24 = false;
               break label165;
            }

            while (true) {
               try {
                  if (this.isProcessed) {
                     break;
                  }

                  this.wait();
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label165;
               }
            }

            label142:
            try {
               var23 = this.isDelivered;
               break label161;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label142;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
      return var23;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean blockUntilDelivered(long var1) throws InterruptedException, TimeoutException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label301: {
         boolean var7;
         label296: {
            label295: {
               try {
                  Assertions.checkState(this.isSent);
                  if (this.looper.getThread() != Thread.currentThread()) {
                     break label295;
                  }
               } catch (Throwable var50) {
                  var10000 = var50;
                  boolean var10001 = false;
                  break label301;
               }

               var7 = false;
               break label296;
            }

            var7 = true;
         }

         long var5;
         try {
            Assertions.checkState(var7);
            var5 = this.clock.elapsedRealtime();
         } catch (Throwable var49) {
            var10000 = var49;
            boolean var54 = false;
            break label301;
         }

         long var3 = var1;

         while (true) {
            try {
               var7 = this.isProcessed;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var55 = false;
               break;
            }

            if (var7 || var3 <= 0L) {
               if (var7) {
                  try {
                     var7 = this.isDelivered;
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var57 = false;
                     break;
                  }

                  // $VF: monitorexit
                  return var7;
               } else {
                  try {
                     TimeoutException var53 = new TimeoutException("Message delivery timed out.");
                     throw var53;
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var58 = false;
                     break;
                  }
               }
            }

            try {
               this.clock.onThreadBlocked();
               this.wait(var3);
               var3 = var5 + var1 - this.clock.elapsedRealtime();
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var56 = false;
               break;
            }
         }
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public PlayerMessage cancel() {
      synchronized (this){} // $VF: monitorenter 

      try {
         Assertions.checkState(this.isSent);
         this.isCanceled = true;
         this.markAsProcessed(false);
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public boolean getDeleteAfterDelivery() {
      return this.deleteAfterDelivery;
   }

   public Looper getLooper() {
      return this.looper;
   }

   public int getMediaItemIndex() {
      return this.mediaItemIndex;
   }

   public Object getPayload() {
      return this.payload;
   }

   public long getPositionMs() {
      return this.positionMs;
   }

   public PlayerMessage.Target getTarget() {
      return this.target;
   }

   public Timeline getTimeline() {
      return this.timeline;
   }

   public int getType() {
      return this.type;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isCanceled() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isCanceled;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void markAsProcessed(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.isDelivered |= var1;
         this.isProcessed = true;
         this.notifyAll();
      } finally {
         // $VF: monitorexit
      }
   }

   public PlayerMessage send() {
      Assertions.checkState(this.isSent ^ true);
      if (this.positionMs == -9223372036854775807L) {
         Assertions.checkArgument(this.deleteAfterDelivery);
      }

      this.isSent = true;
      this.sender.sendMessage(this);
      return this;
   }

   public PlayerMessage setDeleteAfterDelivery(boolean var1) {
      Assertions.checkState(this.isSent ^ true);
      this.deleteAfterDelivery = var1;
      return this;
   }

   @Deprecated
   public PlayerMessage setHandler(Handler var1) {
      return this.setLooper(var1.getLooper());
   }

   public PlayerMessage setLooper(Looper var1) {
      Assertions.checkState(this.isSent ^ true);
      this.looper = var1;
      return this;
   }

   public PlayerMessage setPayload(Object var1) {
      Assertions.checkState(this.isSent ^ true);
      this.payload = var1;
      return this;
   }

   public PlayerMessage setPosition(int var1, long var2) {
      boolean var5 = this.isSent;
      boolean var4 = true;
      Assertions.checkState(var5 ^ true);
      if (var2 == -9223372036854775807L) {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      if (var1 < 0 || !this.timeline.isEmpty() && var1 >= this.timeline.getWindowCount()) {
         throw new IllegalSeekPositionException(this.timeline, var1, var2);
      } else {
         this.mediaItemIndex = var1;
         this.positionMs = var2;
         return this;
      }
   }

   public PlayerMessage setPosition(long var1) {
      Assertions.checkState(this.isSent ^ true);
      this.positionMs = var1;
      return this;
   }

   public PlayerMessage setType(int var1) {
      Assertions.checkState(this.isSent ^ true);
      this.type = var1;
      return this;
   }

   public interface Sender {
      void sendMessage(PlayerMessage var1);
   }

   public interface Target {
      void handleMessage(int var1, Object var2) throws ExoPlaybackException;
   }
}
