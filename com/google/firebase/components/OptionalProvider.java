package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

class OptionalProvider<T> implements Provider<T>, Deferred<T> {
   private static final Provider<Object> EMPTY_PROVIDER = OptionalProvider$$ExternalSyntheticLambda2.INSTANCE;
   private static final Deferred.DeferredHandler<Object> NOOP_HANDLER = OptionalProvider$$ExternalSyntheticLambda1.INSTANCE;
   private volatile Provider<T> delegate;
   private Deferred.DeferredHandler<T> handler;

   private OptionalProvider(Deferred.DeferredHandler<T> var1, Provider<T> var2) {
      this.handler = var1;
      this.delegate = var2;
   }

   static <T> OptionalProvider<T> empty() {
      return new OptionalProvider<>((Deferred.DeferredHandler<T>)NOOP_HANDLER, (Provider<T>)EMPTY_PROVIDER);
   }

   static <T> OptionalProvider<T> of(Provider<T> var0) {
      return new OptionalProvider<>(null, var0);
   }

   @Override
   public T get() {
      return this.delegate.get();
   }

   void set(Provider<T> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/components/OptionalProvider.delegate Lcom/google/firebase/inject/Provider;
      // 04: getstatic com/google/firebase/components/OptionalProvider.EMPTY_PROVIDER Lcom/google/firebase/inject/Provider;
      // 07: if_acmpne 2a
      // 0a: aload 0
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/google/firebase/components/OptionalProvider.handler Lcom/google/firebase/inject/Deferred$DeferredHandler;
      // 10: astore 2
      // 11: aload 0
      // 12: aconst_null
      // 13: putfield com/google/firebase/components/OptionalProvider.handler Lcom/google/firebase/inject/Deferred$DeferredHandler;
      // 16: aload 0
      // 17: aload 1
      // 18: putfield com/google/firebase/components/OptionalProvider.delegate Lcom/google/firebase/inject/Provider;
      // 1b: aload 0
      // 1c: monitorexit
      // 1d: aload 2
      // 1e: aload 1
      // 1f: invokeinterface com/google/firebase/inject/Deferred$DeferredHandler.handle (Lcom/google/firebase/inject/Provider;)V 2
      // 24: return
      // 25: astore 1
      // 26: aload 0
      // 27: monitorexit
      // 28: aload 1
      // 29: athrow
      // 2a: new java/lang/IllegalStateException
      // 2d: dup
      // 2e: ldc "provide() can be called only once."
      // 30: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 33: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void whenAvailable(Deferred.DeferredHandler<T> var1) {
      Provider var2 = this.delegate;
      Provider var4 = EMPTY_PROVIDER;
      if (var2 != var4) {
         var1.handle(var2);
      } else {
         var2 = null;
         synchronized (this){} // $VF: monitorenter 

         Provider var3;
         label162: {
            Throwable var10000;
            label163: {
               try {
                  var3 = this.delegate;
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label163;
               }

               if (var3 != var4) {
                  var2 = var3;
               } else {
                  try {
                     Deferred.DeferredHandler var28 = this.handler;
                     OptionalProvider$$ExternalSyntheticLambda0 var5 = new OptionalProvider$$ExternalSyntheticLambda0(var28, var1);
                     this.handler = var5;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var29 = false;
                     break label163;
                  }
               }

               label148:
               try {
                  // $VF: monitorexit
                  break label162;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var30 = false;
                  break label148;
               }
            }

            while (true) {
               Throwable var26 = var10000;

               try {
                  // $VF: monitorexit
                  throw var26;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var31 = false;
                  continue;
               }
            }
         }

         if (var2 != null) {
            var1.handle(var3);
         }
      }
   }
}
