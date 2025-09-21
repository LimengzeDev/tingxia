package io.objectbox;

import io.objectbox.reactive.DataObserver;
import io.objectbox.reactive.DataPublisher;
import io.objectbox.reactive.DataPublisherUtils;
import java.util.ArrayDeque;
import java.util.Deque;
import javax.annotation.Nullable;
import org.greenrobot.essentials.collections.MultimapSet;

class ObjectClassPublisher implements DataPublisher<Class>, Runnable {
   final BoxStore boxStore;
   volatile boolean changePublisherRunning;
   private final Deque<ObjectClassPublisher.PublishRequest> changesQueue;
   final MultimapSet<Integer, DataObserver<Class>> observersByEntityTypeId = MultimapSet.create(MultimapSet.SetType.THREAD_SAFE);

   ObjectClassPublisher(BoxStore var1) {
      this.changesQueue = new ArrayDeque<>();
      this.boxStore = var1;
   }

   private void handleObserverException(Class var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Observer failed while processing data for ");
      var2.append(var1);
      var2.append(". Consider using an ErrorObserver");
      RuntimeException var3 = new RuntimeException(var2.toString());
      var3.printStackTrace();
      throw var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void queuePublishRequestAndScheduleRun(@Nullable DataObserver<Class> var1, int[] var2) {
      Deque var3 = this.changesQueue;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            Deque var4 = this.changesQueue;
            ObjectClassPublisher.PublishRequest var5 = new ObjectClassPublisher.PublishRequest(var1, var2);
            var4.add(var5);
            if (!this.changePublisherRunning) {
               this.changePublisherRunning = true;
               this.boxStore.internalScheduleThread(this);
            }

            // $VF: monitorexit
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var19 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var18 = var10000;

         try {
            // $VF: monitorexit
            throw var18;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var20 = false;
            continue;
         }
      }
   }

   private void unsubscribe(DataObserver<Class> var1, int var2) {
      DataPublisherUtils.removeObserverFromCopyOnWriteSet(this.observersByEntityTypeId.get(Integer.valueOf(var2)), var1);
   }

   void publish(int[] var1) {
      this.queuePublishRequestAndScheduleRun(null, var1);
   }

   @Override
   public void publishSingle(DataObserver<Class> var1, @Nullable Object var2) {
      if (var2 != null) {
         int[] var3 = new int[]{this.boxStore.getEntityTypeIdOrThrow((Class<?>)var2)};
         var2 = var3;
      } else {
         var2 = this.boxStore.getAllEntityTypeIds();
      }

      this.queuePublishRequestAndScheduleRun(var1, var2);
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
      // 00: aload 0
      // 01: getfield io/objectbox/ObjectClassPublisher.changesQueue Ljava/util/Deque;
      // 04: astore 4
      // 06: aload 4
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield io/objectbox/ObjectClassPublisher.changesQueue Ljava/util/Deque;
      // 0d: invokeinterface java/util/Deque.pollFirst ()Ljava/lang/Object; 1
      // 12: checkcast io/objectbox/ObjectClassPublisher$PublishRequest
      // 15: astore 5
      // 17: aload 5
      // 19: ifnonnull 2a
      // 1c: aload 0
      // 1d: bipush 0
      // 1e: putfield io/objectbox/ObjectClassPublisher.changePublisherRunning Z
      // 21: aload 4
      // 23: monitorexit
      // 24: aload 0
      // 25: bipush 0
      // 26: putfield io/objectbox/ObjectClassPublisher.changePublisherRunning Z
      // 29: return
      // 2a: aload 4
      // 2c: monitorexit
      // 2d: aload 5
      // 2f: invokestatic io/objectbox/ObjectClassPublisher$PublishRequest.access$000 (Lio/objectbox/ObjectClassPublisher$PublishRequest;)[I
      // 32: astore 6
      // 34: aload 6
      // 36: arraylength
      // 37: istore 2
      // 38: bipush 0
      // 39: istore 1
      // 3a: iload 1
      // 3b: iload 2
      // 3c: if_icmpge 00
      // 3f: aload 6
      // 41: iload 1
      // 42: iaload
      // 43: istore 3
      // 44: aload 5
      // 46: invokestatic io/objectbox/ObjectClassPublisher$PublishRequest.access$100 (Lio/objectbox/ObjectClassPublisher$PublishRequest;)Lio/objectbox/reactive/DataObserver;
      // 49: ifnull 59
      // 4c: aload 5
      // 4e: invokestatic io/objectbox/ObjectClassPublisher$PublishRequest.access$100 (Lio/objectbox/ObjectClassPublisher$PublishRequest;)Lio/objectbox/reactive/DataObserver;
      // 51: invokestatic java/util/Collections.singletonList (Ljava/lang/Object;)Ljava/util/List;
      // 54: astore 4
      // 56: goto 66
      // 59: aload 0
      // 5a: getfield io/objectbox/ObjectClassPublisher.observersByEntityTypeId Lorg/greenrobot/essentials/collections/MultimapSet;
      // 5d: iload 3
      // 5e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 61: invokevirtual org/greenrobot/essentials/collections/MultimapSet.get (Ljava/lang/Object;)Ljava/util/Collection;
      // 64: astore 4
      // 66: aload 4
      // 68: ifnull b1
      // 6b: aload 4
      // 6d: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 72: ifeq 78
      // 75: goto b1
      // 78: aload 0
      // 79: getfield io/objectbox/ObjectClassPublisher.boxStore Lio/objectbox/BoxStore;
      // 7c: iload 3
      // 7d: invokevirtual io/objectbox/BoxStore.getEntityClassOrThrow (I)Ljava/lang/Class;
      // 80: astore 7
      // 82: aload 4
      // 84: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 89: astore 4
      // 8b: aload 4
      // 8d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 92: ifeq b1
      // 95: aload 4
      // 97: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 9c: checkcast io/objectbox/reactive/DataObserver
      // 9f: aload 7
      // a1: invokeinterface io/objectbox/reactive/DataObserver.onData (Ljava/lang/Object;)V 2
      // a6: goto 8b
      // a9: astore 4
      // ab: aload 0
      // ac: aload 7
      // ae: invokespecial io/objectbox/ObjectClassPublisher.handleObserverException (Ljava/lang/Class;)V
      // b1: iinc 1 1
      // b4: goto 3a
      // b7: astore 5
      // b9: aload 4
      // bb: monitorexit
      // bc: aload 5
      // be: athrow
      // bf: astore 4
      // c1: aload 0
      // c2: bipush 0
      // c3: putfield io/objectbox/ObjectClassPublisher.changePublisherRunning Z
      // c6: aload 4
      // c8: athrow
   }

   @Override
   public void subscribe(DataObserver<Class> var1, @Nullable Object var2) {
      if (var2 == null) {
         for (int var5 : this.boxStore.getAllEntityTypeIds()) {
            this.observersByEntityTypeId.putElement(Integer.valueOf(var5), var1);
         }
      } else {
         int var7 = this.boxStore.getEntityTypeIdOrThrow((Class<?>)var2);
         this.observersByEntityTypeId.putElement(Integer.valueOf(var7), var1);
      }
   }

   @Override
   public void unsubscribe(DataObserver<Class> var1, @Nullable Object var2) {
      if (var2 != null) {
         this.unsubscribe(var1, this.boxStore.getEntityTypeIdOrThrow((Class<?>)var2));
      } else {
         var2 = this.boxStore.getAllEntityTypeIds();
         int var4 = var2.length;

         for (int var3 = 0; var3 < var4; var3++) {
            this.unsubscribe(var1, var2[var3]);
         }
      }
   }

   private static class PublishRequest {
      private final int[] entityTypeIds;
      @Nullable
      private final DataObserver<Class> observer;

      PublishRequest(@Nullable DataObserver<Class> var1, int[] var2) {
         this.observer = var1;
         this.entityTypeIds = var2;
      }
   }
}
