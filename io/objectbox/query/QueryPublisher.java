package io.objectbox.query;

import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.reactive.DataObserver;
import io.objectbox.reactive.DataPublisher;
import io.objectbox.reactive.DataPublisherUtils;
import io.objectbox.reactive.DataSubscription;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

class QueryPublisher<T> implements DataPublisher<List<T>>, Runnable {
   private final QueryPublisher.SubscribedObservers<T> SUBSCRIBED_OBSERVERS;
   private final Box<T> box;
   private DataObserver<Class<T>> objectClassObserver;
   private DataSubscription objectClassSubscription;
   private final Set<DataObserver<List<T>>> observers = new CopyOnWriteArraySet<>();
   private final Deque<DataObserver<List<T>>> publishQueue = new ArrayDeque<>();
   private volatile boolean publisherRunning = false;
   private final Query<T> query;

   QueryPublisher(Query<T> var1, Box<T> var2) {
      this.SUBSCRIBED_OBSERVERS = new QueryPublisher.SubscribedObservers<>();
      this.query = var1;
      this.box = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void queueObserverAndScheduleRun(DataObserver<List<T>> var1) {
      Deque var2 = this.publishQueue;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            this.publishQueue.add(var1);
            if (!this.publisherRunning) {
               this.publisherRunning = true;
               this.box.getStore().internalScheduleThread(this);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   void publish() {
      this.queueObserverAndScheduleRun(this.SUBSCRIBED_OBSERVERS);
   }

   @Override
   public void publishSingle(DataObserver<List<T>> var1, @Nullable Object var2) {
      this.queueObserverAndScheduleRun(var1);
   }

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/ArrayList
      // 03: astore 3
      // 04: aload 3
      // 05: invokespecial java/util/ArrayList.<init> ()V
      // 08: aload 0
      // 09: getfield io/objectbox/query/QueryPublisher.publishQueue Ljava/util/Deque;
      // 0c: astore 2
      // 0d: aload 2
      // 0e: monitorenter
      // 0f: bipush 0
      // 10: istore 1
      // 11: aload 0
      // 12: getfield io/objectbox/query/QueryPublisher.publishQueue Ljava/util/Deque;
      // 15: invokeinterface java/util/Deque.poll ()Ljava/lang/Object; 1
      // 1a: checkcast io/objectbox/reactive/DataObserver
      // 1d: astore 4
      // 1f: aload 4
      // 21: ifnull 41
      // 24: aload 0
      // 25: getfield io/objectbox/query/QueryPublisher.SUBSCRIBED_OBSERVERS Lio/objectbox/query/QueryPublisher$SubscribedObservers;
      // 28: aload 4
      // 2a: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2d: ifeq 35
      // 30: bipush 1
      // 31: istore 1
      // 32: goto 11
      // 35: aload 3
      // 36: aload 4
      // 38: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3d: pop
      // 3e: goto 11
      // 41: iload 1
      // 42: ifne 5b
      // 45: aload 3
      // 46: invokeinterface java/util/List.isEmpty ()Z 1
      // 4b: ifeq 5b
      // 4e: aload 0
      // 4f: bipush 0
      // 50: putfield io/objectbox/query/QueryPublisher.publisherRunning Z
      // 53: aload 2
      // 54: monitorexit
      // 55: aload 0
      // 56: bipush 0
      // 57: putfield io/objectbox/query/QueryPublisher.publisherRunning Z
      // 5a: return
      // 5b: aload 2
      // 5c: monitorexit
      // 5d: aload 0
      // 5e: getfield io/objectbox/query/QueryPublisher.query Lio/objectbox/query/Query;
      // 61: invokevirtual io/objectbox/query/Query.find ()Ljava/util/List;
      // 64: astore 2
      // 65: aload 3
      // 66: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 6b: astore 3
      // 6c: aload 3
      // 6d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 72: ifeq 87
      // 75: aload 3
      // 76: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 7b: checkcast io/objectbox/reactive/DataObserver
      // 7e: aload 2
      // 7f: invokeinterface io/objectbox/reactive/DataObserver.onData (Ljava/lang/Object;)V 2
      // 84: goto 6c
      // 87: iload 1
      // 88: ifeq 00
      // 8b: aload 0
      // 8c: getfield io/objectbox/query/QueryPublisher.observers Ljava/util/Set;
      // 8f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 94: astore 3
      // 95: aload 3
      // 96: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 9b: ifeq 00
      // 9e: aload 3
      // 9f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // a4: checkcast io/objectbox/reactive/DataObserver
      // a7: aload 2
      // a8: invokeinterface io/objectbox/reactive/DataObserver.onData (Ljava/lang/Object;)V 2
      // ad: goto 95
      // b0: astore 3
      // b1: aload 2
      // b2: monitorexit
      // b3: aload 3
      // b4: athrow
      // b5: astore 2
      // b6: aload 0
      // b7: bipush 0
      // b8: putfield io/objectbox/query/QueryPublisher.publisherRunning Z
      // bb: aload 2
      // bc: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void subscribe(DataObserver<List<T>> var1, @Nullable Object var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label168: {
         BoxStore var3;
         try {
            var3 = this.box.getStore();
            if (this.objectClassObserver == null) {
               var2 = new QueryPublisher$$ExternalSyntheticLambda0(this);
               this.objectClassObserver = var2;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label168;
         }

         label171: {
            try {
               if (this.observers.isEmpty()) {
                  if (this.objectClassSubscription != null) {
                     break label171;
                  }

                  this.objectClassSubscription = var3.subscribe(this.box.getEntityClass()).weak().onlyChanges().observer(this.objectClassObserver);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label168;
            }

            try {
               this.observers.add(var1);
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var28 = false;
               break label168;
            }

            // $VF: monitorexit
            return;
         }

         label147:
         try {
            IllegalStateException var25 = new IllegalStateException("Existing subscription found");
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var29 = false;
            break label147;
         }
      }

      Throwable var24 = var10000;
      // $VF: monitorexit
      throw var24;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void unsubscribe(DataObserver<List<T>> var1, @Nullable Object var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         DataPublisherUtils.removeObserverFromCopyOnWriteSet(this.observers, var1);
         if (this.observers.isEmpty()) {
            this.objectClassSubscription.cancel();
            this.objectClassSubscription = null;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   private static class SubscribedObservers<T> implements DataObserver<List<T>> {
      private SubscribedObservers() {
      }

      public void onData(List<T> var1) {
      }
   }
}
