package com.google.android.exoplayer2.source.rtsp;

import java.util.TreeSet;

final class RtpPacketReorderingQueue {
   static final int MAX_SEQUENCE_LEAP_ALLOWED = 1000;
   private static final int QUEUE_SIZE_THRESHOLD_FOR_RESET = 5000;
   private int lastDequeuedSequenceNumber;
   private int lastReceivedSequenceNumber;
   private final TreeSet<RtpPacketReorderingQueue.RtpPacketContainer> packetQueue = new TreeSet<>(RtpPacketReorderingQueue$$ExternalSyntheticLambda0.INSTANCE);
   private boolean started;

   public RtpPacketReorderingQueue() {
      this.reset();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void addToQueue(RtpPacketReorderingQueue.RtpPacketContainer var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.lastReceivedSequenceNumber = var1.packet.sequenceNumber;
         this.packetQueue.add(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   private static int calculateSequenceNumberShift(int var0, int var1) {
      int var3 = var0 - var1;
      if (Math.abs(var3) > 1000) {
         int var2 = Math.min(var0, var1) - Math.max(var0, var1) + 65535;
         if (var2 < 1000) {
            if (var0 < var1) {
               var0 = var2;
            } else {
               var0 = -var2;
            }

            return var0;
         }
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean offer(RtpPacket var1, long var2) {
      label41: {
         label40: {
            label39: {
               synchronized (this) {
                  if (this.packetQueue.size() >= 5000) {
                     IllegalStateException var7 = new IllegalStateException("Queue size limit of 5000 reached.");
                     throw var7;
                  }

                  int var4 = var1.sequenceNumber;
                  if (!this.started) {
                     this.reset();
                     this.lastDequeuedSequenceNumber = RtpPacket.getPreviousSequenceNumber(var4);
                     this.started = true;
                     RtpPacketReorderingQueue.RtpPacketContainer var9 = new RtpPacketReorderingQueue.RtpPacketContainer(var1, var2);
                     this.addToQueue(var9);
                     break label41;
                  }

                  if (Math.abs(calculateSequenceNumberShift(var4, RtpPacket.getNextSequenceNumber(this.lastReceivedSequenceNumber))) < 1000) {
                     if (calculateSequenceNumberShift(var4, this.lastDequeuedSequenceNumber) <= 0) {
                        break label39;
                     }

                     RtpPacketReorderingQueue.RtpPacketContainer var8 = new RtpPacketReorderingQueue.RtpPacketContainer(var1, var2);
                     this.addToQueue(var8);
                     break label40;
                  }

                  this.lastDequeuedSequenceNumber = RtpPacket.getPreviousSequenceNumber(var4);
                  this.packetQueue.clear();
                  RtpPacketReorderingQueue.RtpPacketContainer var5 = new RtpPacketReorderingQueue.RtpPacketContainer(var1, var2);
                  this.addToQueue(var5);
               }

               // $VF: monitorexit
               return true;
            }

            // $VF: monitorexit
            return false;
         }

         // $VF: monitorexit
         return true;
      }

      // $VF: monitorexit
      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public RtpPacket poll(long var1) {
      synchronized (this){} // $VF: monitorenter 

      RtpPacket var21;
      label111: {
         Throwable var10000;
         label115: {
            boolean var6;
            try {
               var6 = this.packetQueue.isEmpty();
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var10001 = false;
               break label115;
            }

            if (var6) {
               // $VF: monitorexit
               return null;
            }

            int var3;
            label105: {
               long var4;
               try {
                  var7 = this.packetQueue.first();
                  var3 = var7.packet.sequenceNumber;
                  if (var3 == RtpPacket.getNextSequenceNumber(this.lastDequeuedSequenceNumber)) {
                     break label105;
                  }

                  var4 = var7.receivedTimestampMs;
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var22 = false;
                  break label115;
               }

               if (var1 < var4) {
                  // $VF: monitorexit
                  return null;
               }
            }

            label99:
            try {
               this.packetQueue.pollFirst();
               this.lastDequeuedSequenceNumber = var3;
               var21 = var7.packet;
               break label111;
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var23 = false;
               break label99;
            }
         }

         Throwable var20 = var10000;
         // $VF: monitorexit
         throw var20;
      }

      // $VF: monitorexit
      return var21;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void reset() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.packetQueue.clear();
         this.started = false;
         this.lastDequeuedSequenceNumber = -1;
         this.lastReceivedSequenceNumber = -1;
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class RtpPacketContainer {
      public final RtpPacket packet;
      public final long receivedTimestampMs;

      public RtpPacketContainer(RtpPacket var1, long var2) {
         this.packet = var1;
         this.receivedTimestampMs = var2;
      }
   }
}
