package com.danikula.videocache;

import java.lang.Thread.State;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class ProxyCache {
   private static final Logger LOG = LoggerFactory.getLogger("ProxyCache");
   private static final int MAX_READ_SOURCE_ATTEMPTS = 1;
   private final Cache cache;
   private volatile int percentsAvailable;
   private final AtomicInteger readSourceErrorsCount;
   private final Source source;
   private volatile Thread sourceReaderThread;
   private final Object stopLock;
   private volatile boolean stopped;
   private final Object wc = new Object();

   public ProxyCache(Source var1, Cache var2) {
      this.stopLock = new Object();
      this.percentsAvailable = -1;
      this.source = Preconditions.checkNotNull(var1);
      this.cache = Preconditions.checkNotNull(var2);
      this.readSourceErrorsCount = new AtomicInteger();
   }

   private void checkReadSourceErrorsCount() throws ProxyCacheException {
      int var1 = this.readSourceErrorsCount.get();
      if (var1 >= 1) {
         this.readSourceErrorsCount.set(0);
         StringBuilder var2 = new StringBuilder();
         var2.append("Error reading source ");
         var2.append(var1);
         var2.append(" times");
         throw new ProxyCacheException(var2.toString());
      }
   }

   private void closeSource() {
      try {
         this.source.close();
      } catch (ProxyCacheException var3) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Error closing source ");
         var1.append(this.source);
         this.onError(new ProxyCacheException(var1.toString(), var3));
      }
   }

   private boolean isStopped() {
      boolean var1;
      if (!Thread.currentThread().isInterrupted() && !this.stopped) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void notifyNewCacheDataAvailable(long param1, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: lload 1
      // 02: lload 3
      // 03: invokevirtual com/danikula/videocache/ProxyCache.onCacheAvailable (JJ)V
      // 06: aload 0
      // 07: getfield com/danikula/videocache/ProxyCache.wc Ljava/lang/Object;
      // 0a: astore 5
      // 0c: aload 5
      // 0e: monitorenter
      // 0f: aload 0
      // 10: getfield com/danikula/videocache/ProxyCache.wc Ljava/lang/Object;
      // 13: invokevirtual java/lang/Object.notifyAll ()V
      // 16: aload 5
      // 18: monitorexit
      // 19: return
      // 1a: astore 6
      // 1c: aload 5
      // 1e: monitorexit
      // 1f: aload 6
      // 21: athrow
   }

   private void onSourceRead() {
      this.percentsAvailable = 100;
      this.onCachePercentsAvailableChanged(this.percentsAvailable);
   }

   private void readSource() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: ldc2_w -1
      // 003: lstore 8
      // 005: lconst_0
      // 006: lstore 2
      // 007: lload 8
      // 009: lstore 6
      // 00b: aload 0
      // 00c: getfield com/danikula/videocache/ProxyCache.cache Lcom/danikula/videocache/Cache;
      // 00f: invokeinterface com/danikula/videocache/Cache.available ()J 1
      // 014: lstore 4
      // 016: lload 8
      // 018: lstore 6
      // 01a: lload 4
      // 01c: lstore 2
      // 01d: aload 0
      // 01e: getfield com/danikula/videocache/ProxyCache.source Lcom/danikula/videocache/Source;
      // 021: lload 4
      // 023: invokeinterface com/danikula/videocache/Source.open (J)V 3
      // 028: lload 8
      // 02a: lstore 6
      // 02c: lload 4
      // 02e: lstore 2
      // 02f: aload 0
      // 030: getfield com/danikula/videocache/ProxyCache.source Lcom/danikula/videocache/Source;
      // 033: invokeinterface com/danikula/videocache/Source.length ()J 1
      // 038: lstore 8
      // 03a: lload 8
      // 03c: lstore 6
      // 03e: lload 4
      // 040: lstore 2
      // 041: sipush 8192
      // 044: newarray 8
      // 046: astore 11
      // 048: lload 8
      // 04a: lstore 6
      // 04c: lload 4
      // 04e: lstore 2
      // 04f: aload 0
      // 050: getfield com/danikula/videocache/ProxyCache.source Lcom/danikula/videocache/Source;
      // 053: aload 11
      // 055: invokeinterface com/danikula/videocache/Source.read ([B)I 2
      // 05a: istore 1
      // 05b: iload 1
      // 05c: bipush -1
      // 05d: if_icmpeq 0c5
      // 060: lload 8
      // 062: lstore 6
      // 064: lload 4
      // 066: lstore 2
      // 067: aload 0
      // 068: getfield com/danikula/videocache/ProxyCache.stopLock Ljava/lang/Object;
      // 06b: astore 10
      // 06d: lload 8
      // 06f: lstore 6
      // 071: lload 4
      // 073: lstore 2
      // 074: aload 10
      // 076: monitorenter
      // 077: aload 0
      // 078: invokespecial com/danikula/videocache/ProxyCache.isStopped ()Z
      // 07b: ifeq 08e
      // 07e: aload 10
      // 080: monitorexit
      // 081: aload 0
      // 082: invokespecial com/danikula/videocache/ProxyCache.closeSource ()V
      // 085: aload 0
      // 086: lload 4
      // 088: lload 8
      // 08a: invokespecial com/danikula/videocache/ProxyCache.notifyNewCacheDataAvailable (JJ)V
      // 08d: return
      // 08e: aload 0
      // 08f: getfield com/danikula/videocache/ProxyCache.cache Lcom/danikula/videocache/Cache;
      // 092: aload 11
      // 094: iload 1
      // 095: invokeinterface com/danikula/videocache/Cache.append ([BI)V 3
      // 09a: aload 10
      // 09c: monitorexit
      // 09d: lload 4
      // 09f: iload 1
      // 0a0: i2l
      // 0a1: ladd
      // 0a2: lstore 4
      // 0a4: lload 8
      // 0a6: lstore 6
      // 0a8: lload 4
      // 0aa: lstore 2
      // 0ab: aload 0
      // 0ac: lload 4
      // 0ae: lload 8
      // 0b0: invokespecial com/danikula/videocache/ProxyCache.notifyNewCacheDataAvailable (JJ)V
      // 0b3: goto 048
      // 0b6: astore 11
      // 0b8: aload 10
      // 0ba: monitorexit
      // 0bb: lload 8
      // 0bd: lstore 6
      // 0bf: lload 4
      // 0c1: lstore 2
      // 0c2: aload 11
      // 0c4: athrow
      // 0c5: lload 8
      // 0c7: lstore 6
      // 0c9: lload 4
      // 0cb: lstore 2
      // 0cc: aload 0
      // 0cd: invokespecial com/danikula/videocache/ProxyCache.tryComplete ()V
      // 0d0: lload 8
      // 0d2: lstore 6
      // 0d4: lload 4
      // 0d6: lstore 2
      // 0d7: aload 0
      // 0d8: invokespecial com/danikula/videocache/ProxyCache.onSourceRead ()V
      // 0db: lload 8
      // 0dd: lstore 6
      // 0df: lload 4
      // 0e1: lstore 2
      // 0e2: goto 0f5
      // 0e5: astore 10
      // 0e7: aload 0
      // 0e8: getfield com/danikula/videocache/ProxyCache.readSourceErrorsCount Ljava/util/concurrent/atomic/AtomicInteger;
      // 0eb: invokevirtual java/util/concurrent/atomic/AtomicInteger.incrementAndGet ()I
      // 0ee: pop
      // 0ef: aload 0
      // 0f0: aload 10
      // 0f2: invokevirtual com/danikula/videocache/ProxyCache.onError (Ljava/lang/Throwable;)V
      // 0f5: aload 0
      // 0f6: invokespecial com/danikula/videocache/ProxyCache.closeSource ()V
      // 0f9: aload 0
      // 0fa: lload 2
      // 0fb: lload 6
      // 0fd: invokespecial com/danikula/videocache/ProxyCache.notifyNewCacheDataAvailable (JJ)V
      // 100: return
      // 101: astore 10
      // 103: aload 0
      // 104: invokespecial com/danikula/videocache/ProxyCache.closeSource ()V
      // 107: aload 0
      // 108: lload 2
      // 109: lload 6
      // 10b: invokespecial com/danikula/videocache/ProxyCache.notifyNewCacheDataAvailable (JJ)V
      // 10e: aload 10
      // 110: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void readSourceAsync() throws ProxyCacheException {
      synchronized (this){} // $VF: monitorenter 

      label134: {
         Throwable var10000;
         label138: {
            boolean var1;
            label132: {
               label131: {
                  try {
                     if (this.sourceReaderThread != null && this.sourceReaderThread.getState() != State.TERMINATED) {
                        break label131;
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label138;
                  }

                  var1 = false;
                  break label132;
               }

               var1 = true;
            }

            try {
               if (this.stopped || this.cache.isCompleted()) {
                  break label134;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label138;
            }

            if (var1) {
               break label134;
            }

            label118:
            try {
               ProxyCache.SourceReaderRunnable var4 = new ProxyCache.SourceReaderRunnable(this);
               StringBuilder var17 = new StringBuilder();
               var17.append("Source reader for ");
               var17.append(this.source);
               Thread var3 = new Thread(var4, var17.toString());
               this.sourceReaderThread = var3;
               this.sourceReaderThread.start();
               break label134;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               break label118;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void tryComplete() throws ProxyCacheException {
      Object var1 = this.stopLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         try {
            if (!this.isStopped() && this.cache.available() == this.source.length()) {
               this.cache.complete();
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label101;
         }

         label98:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label98;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void waitForSourceData() throws ProxyCacheException {
      Object var1 = this.wc;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label131: {
         label130: {
            InterruptedException var2;
            try {
               try {
                  this.wc.wait(1000L);
                  break label130;
               } catch (InterruptedException var27) {
                  var2 = var27;
               }
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label131;
            }

            try {
               ProxyCacheException var3 = new ProxyCacheException("Waiting source data is interrupted!", var2);
               throw var3;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var30 = false;
               break label131;
            }
         }

         label124:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var31 = false;
            break label124;
         }
      }

      while (true) {
         Throwable var29 = var10000;

         try {
            // $VF: monitorexit
            throw var29;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var32 = false;
            continue;
         }
      }
   }

   protected void onCacheAvailable(long var1, long var3) {
      boolean var7 = true;
      long var10;
      int var8 = (var10 = var3 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      boolean var5;
      if (var8 == 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      if (var5) {
         var5 = 100;
      } else {
         var5 = (int)((float)var1 / (float)var3 * 100.0F);
      }

      boolean var6;
      if (var5 != this.percentsAvailable) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var8 < 0) {
         var7 = false;
      }

      if (var7 && var6) {
         this.onCachePercentsAvailableChanged(var5);
      }

      this.percentsAvailable = var5;
   }

   protected void onCachePercentsAvailableChanged(int var1) {
   }

   protected final void onError(Throwable var1) {
      if (var1 instanceof InterruptedProxyCacheException) {
         LOG.debug("ProxyCache is interrupted");
      } else {
         LOG.error("ProxyCache error", var1);
      }
   }

   public int read(byte[] var1, long var2, int var4) throws ProxyCacheException {
      ProxyCacheUtils.assertBuffer(var1, var2, var4);

      while (!this.cache.isCompleted() && this.cache.available() < (long)var4 + var2 && !this.stopped) {
         this.readSourceAsync();
         this.waitForSourceData();
         this.checkReadSourceErrorsCount();
      }

      var4 = this.cache.read(var1, var2, var4);
      if (this.cache.isCompleted() && this.percentsAvailable != 100) {
         this.percentsAvailable = 100;
         this.onCachePercentsAvailableChanged(100);
      }

      return var4;
   }

   public void shutdown() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/danikula/videocache/ProxyCache.stopLock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: getstatic com/danikula/videocache/ProxyCache.LOG Lorg/slf4j/Logger;
      // 0a: astore 3
      // 0b: new java/lang/StringBuilder
      // 0e: astore 2
      // 0f: aload 2
      // 10: invokespecial java/lang/StringBuilder.<init> ()V
      // 13: aload 2
      // 14: ldc_w "Shutdown proxy for "
      // 17: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a: pop
      // 1b: aload 2
      // 1c: aload 0
      // 1d: getfield com/danikula/videocache/ProxyCache.source Lcom/danikula/videocache/Source;
      // 20: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 23: pop
      // 24: aload 3
      // 25: aload 2
      // 26: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 29: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;)V 2
      // 2e: aload 0
      // 2f: bipush 1
      // 30: putfield com/danikula/videocache/ProxyCache.stopped Z
      // 33: aload 0
      // 34: getfield com/danikula/videocache/ProxyCache.sourceReaderThread Ljava/lang/Thread;
      // 37: ifnull 41
      // 3a: aload 0
      // 3b: getfield com/danikula/videocache/ProxyCache.sourceReaderThread Ljava/lang/Thread;
      // 3e: invokevirtual java/lang/Thread.interrupt ()V
      // 41: aload 0
      // 42: getfield com/danikula/videocache/ProxyCache.cache Lcom/danikula/videocache/Cache;
      // 45: invokeinterface com/danikula/videocache/Cache.close ()V 1
      // 4a: goto 53
      // 4d: astore 2
      // 4e: aload 0
      // 4f: aload 2
      // 50: invokevirtual com/danikula/videocache/ProxyCache.onError (Ljava/lang/Throwable;)V
      // 53: aload 1
      // 54: monitorexit
      // 55: return
      // 56: astore 2
      // 57: aload 1
      // 58: monitorexit
      // 59: aload 2
      // 5a: athrow
   }

   private class SourceReaderRunnable implements Runnable {
      final ProxyCache this$0;

      private SourceReaderRunnable(ProxyCache var1) {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         this.this$0.readSource();
      }
   }
}
