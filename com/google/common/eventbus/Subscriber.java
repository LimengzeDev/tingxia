package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class Subscriber {
   private EventBus bus;
   private final Executor executor;
   private final Method method;
   final Object target;

   private Subscriber(EventBus var1, Object var2, Method var3) {
      this.bus = var1;
      this.target = Preconditions.checkNotNull(var2);
      this.method = var3;
      var3.setAccessible(true);
      this.executor = var1.executor();
   }

   private SubscriberExceptionContext context(Object var1) {
      return new SubscriberExceptionContext(this.bus, var1, this.target, this.method);
   }

   static Subscriber create(EventBus var0, Object var1, Method var2) {
      Object var3;
      if (isDeclaredThreadSafe(var2)) {
         var3 = new Subscriber(var0, var1, var2);
      } else {
         var3 = new Subscriber.SynchronizedSubscriber(var0, var1, var2);
      }

      return (Subscriber)var3;
   }

   private static boolean isDeclaredThreadSafe(Method var0) {
      boolean var1;
      if (var0.getAnnotation(AllowConcurrentEvents.class) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final void dispatchEvent(Object var1) {
      this.executor.execute(new Runnable(this, var1) {
         final Subscriber this$0;
         final Object val$event;

         {
            this.this$0 = var1;
            this.val$event = var2;
         }

         @Override
         public void run() {
            try {
               this.this$0.invokeSubscriberMethod(this.val$event);
            } catch (InvocationTargetException var2) {
               this.this$0.bus.handleSubscriberException(var2.getCause(), this.this$0.context(this.val$event));
            }
         }
      });
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Subscriber;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.target == var1.target) {
            var2 = var3;
            if (this.method.equals(var1.method)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   @Override
   public final int hashCode() {
      return (this.method.hashCode() + 31) * 31 + System.identityHashCode(this.target);
   }

   void invokeSubscriberMethod(Object var1) throws InvocationTargetException {
      try {
         this.method.invoke(this.target, Preconditions.checkNotNull(var1));
      } catch (IllegalArgumentException var4) {
         String var9 = String.valueOf(var1);
         var1 = new StringBuilder(String.valueOf(var9).length() + 33);
         var1.append("Method rejected target/argument: ");
         var1.append(var9);
         throw new Error(var1.toString(), var4);
      } catch (IllegalAccessException var5) {
         String var3 = String.valueOf(var1);
         var1 = new StringBuilder(String.valueOf(var3).length() + 28);
         var1.append("Method became inaccessible: ");
         var1.append(var3);
         throw new Error(var1.toString(), var5);
      } catch (InvocationTargetException var6) {
         if (var6.getCause() instanceof Error) {
            throw (Error)var6.getCause();
         } else {
            throw var6;
         }
      }
   }

   static final class SynchronizedSubscriber extends Subscriber {
      private SynchronizedSubscriber(EventBus var1, Object var2, Method var3) {
         super(var1, var2, var3);
      }

      @Override
      void invokeSubscriberMethod(Object param1) throws InvocationTargetException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 0: aload 0
         // 1: monitorenter
         // 2: aload 0
         // 3: aload 1
         // 4: invokespecial com/google/common/eventbus/Subscriber.invokeSubscriberMethod (Ljava/lang/Object;)V
         // 7: aload 0
         // 8: monitorexit
         // 9: return
         // a: astore 1
         // b: aload 0
         // c: monitorexit
         // d: aload 1
         // e: athrow
      }
   }
}
