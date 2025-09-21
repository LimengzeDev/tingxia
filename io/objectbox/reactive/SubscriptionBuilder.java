package io.objectbox.reactive;

import javax.annotation.Nullable;

public class SubscriptionBuilder<T> {
   private DataSubscriptionList dataSubscriptionList;
   private ErrorObserver errorObserver;
   private DataObserver<T> observer;
   private boolean onlyChanges;
   private final DataPublisher<T> publisher;
   private final Object publisherParam;
   private Scheduler scheduler;
   private boolean single;
   private DataTransformer<T, Object> transformer;
   private boolean weak;

   public SubscriptionBuilder(DataPublisher<T> var1, @Nullable Object var2) {
      this.publisher = var1;
      this.publisherParam = var2;
   }

   public SubscriptionBuilder<T> dataSubscriptionList(DataSubscriptionList var1) {
      this.dataSubscriptionList = var1;
      return this;
   }

   public DataSubscription observer(DataObserver<T> var1) {
      WeakDataObserver var2;
      if (this.weak) {
         var2 = new WeakDataObserver((DataObserver<T>)var1);
         var1 = var2;
      } else {
         var2 = null;
      }

      this.observer = (DataObserver<T>)var1;
      DataSubscriptionImpl var3 = new DataSubscriptionImpl<>(this.publisher, this.publisherParam, (DataObserver<T>)var1);
      if (var2 != null) {
         var2.setSubscription(var3);
      }

      DataSubscriptionList var4 = this.dataSubscriptionList;
      if (var4 != null) {
         var4.add(var3);
      }

      if (this.transformer != null || this.scheduler != null || this.errorObserver != null) {
         var1 = new SubscriptionBuilder.ActionObserver(this, var3);
      }

      if (this.single) {
         if (this.onlyChanges) {
            throw new IllegalStateException("Illegal combination of single() and onlyChanges()");
         }

         this.publisher.publishSingle((DataObserver<T>)var1, this.publisherParam);
      } else {
         this.publisher.subscribe((DataObserver<T>)var1, this.publisherParam);
         if (!this.onlyChanges) {
            this.publisher.publishSingle((DataObserver<T>)var1, this.publisherParam);
         }
      }

      return var3;
   }

   public SubscriptionBuilder<T> on(Scheduler var1) {
      if (this.scheduler == null) {
         this.scheduler = var1;
         return this;
      } else {
         throw new IllegalStateException("Only one scheduler allowed");
      }
   }

   public SubscriptionBuilder<T> onError(ErrorObserver var1) {
      if (this.errorObserver == null) {
         this.errorObserver = var1;
         return this;
      } else {
         throw new IllegalStateException("Only one errorObserver allowed");
      }
   }

   public SubscriptionBuilder<T> onlyChanges() {
      this.onlyChanges = true;
      return this;
   }

   public SubscriptionBuilder<T> single() {
      this.single = true;
      return this;
   }

   public <TO> SubscriptionBuilder<TO> transform(DataTransformer<T, TO> var1) {
      if (this.transformer == null) {
         this.transformer = var1;
         return (SubscriptionBuilder<TO>)this;
      } else {
         throw new IllegalStateException("Only one transformer allowed");
      }
   }

   public SubscriptionBuilder<T> weak() {
      this.weak = true;
      return this;
   }

   class ActionObserver implements DataObserver<T>, DelegatingObserver<T> {
      private SubscriptionBuilder<T>.ActionObserver.SchedulerRunOnChange schedulerRunOnData;
      private SubscriptionBuilder<T>.ActionObserver.SchedulerRunOnError schedulerRunOnError;
      private final DataSubscriptionImpl subscription;
      final SubscriptionBuilder this$0;

      public ActionObserver(SubscriptionBuilder var1, DataSubscriptionImpl var2) {
         this.this$0 = var1;
         this.subscription = var2;
         if (var1.scheduler != null) {
            this.schedulerRunOnData = new SubscriptionBuilder.ActionObserver.SchedulerRunOnChange(this);
            if (var1.errorObserver != null) {
               this.schedulerRunOnError = new SubscriptionBuilder.ActionObserver.SchedulerRunOnError(this);
            }
         }
      }

      private void callOnError(Throwable var1, String var2) {
         if (this.this$0.errorObserver != null) {
            if (!this.subscription.isCanceled()) {
               if (this.this$0.scheduler != null) {
                  this.this$0.scheduler.run(this.schedulerRunOnError, var1);
               } else {
                  this.this$0.errorObserver.onError(var1);
               }
            }
         } else {
            RuntimeException var3 = new RuntimeException(var2, var1);
            var3.printStackTrace();
            throw var3;
         }
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void transformAndContinue(T var1) {
         if (!this.subscription.isCanceled()) {
            try {
               this.callOnData((T)this.this$0.transformer.transform((T)var1));
            } catch (Throwable var3) {
               this.callOnError(var3, "Transformer failed without an ErrorObserver set");
               return;
            }
         }
      }

      void callOnData(T var1) {
         if (!this.subscription.isCanceled()) {
            if (this.this$0.scheduler != null) {
               this.this$0.scheduler.run(this.schedulerRunOnData, (T)var1);
            } else {
               try {
                  this.this$0.observer.onData((T)var1);
                  return;
               } catch (RuntimeException var2) {
                  var1 = var2;
               } catch (Error var3) {
                  var1 = var3;
               }

               this.callOnError((Throwable)var1, "Observer failed without an ErrorObserver set");
            }
         }
      }

      @Override
      public DataObserver<T> getObserverDelegate() {
         return this.this$0.observer;
      }

      @Override
      public void onData(T var1) {
         if (this.this$0.transformer != null) {
            this.transformAndContinue((T)var1);
         } else {
            this.callOnData((T)var1);
         }
      }

      class SchedulerRunOnChange implements RunWithParam<T> {
         final SubscriptionBuilder.ActionObserver this$1;

         SchedulerRunOnChange(SubscriptionBuilder.ActionObserver var1) {
            this.this$1 = var1;
         }

         @Override
         public void run(T var1) {
            if (!this.this$1.subscription.isCanceled()) {
               try {
                  this.this$1.this$0.observer.onData((T)var1);
                  return;
               } catch (RuntimeException var2) {
                  var1 = var2;
               } catch (Error var3) {
                  var1 = var3;
               }

               this.this$1.callOnError((Throwable)var1, "Observer failed without an ErrorObserver set");
            }
         }
      }

      class SchedulerRunOnError implements RunWithParam<Throwable> {
         final SubscriptionBuilder.ActionObserver this$1;

         SchedulerRunOnError(SubscriptionBuilder.ActionObserver var1) {
            this.this$1 = var1;
         }

         public void run(Throwable var1) {
            if (!this.this$1.subscription.isCanceled()) {
               this.this$1.this$0.errorObserver.onError(var1);
            }
         }
      }
   }
}
