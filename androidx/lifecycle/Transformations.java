package androidx.lifecycle;

import androidx.arch.core.util.Function;

public class Transformations {
   private Transformations() {
   }

   public static <X, Y> LiveData<Y> map(LiveData<X> var0, Function<X, Y> var1) {
      MediatorLiveData var2 = new MediatorLiveData();
      var2.addSource(var0, new Observer<X>(var2, var1) {
         final Function val$mapFunction;
         final MediatorLiveData val$result;

         {
            this.val$result = var1;
            this.val$mapFunction = var2;
         }

         @Override
         public void onChanged(X var1) {
            this.val$result.setValue(this.val$mapFunction.apply(var1));
         }
      });
      return var2;
   }

   public static <X, Y> LiveData<Y> switchMap(LiveData<X> var0, Function<X, LiveData<Y>> var1) {
      MediatorLiveData var2 = new MediatorLiveData();
      var2.addSource(var0, new Observer<X>(var1, var2) {
         LiveData<Y> mSource;
         final MediatorLiveData val$result;
         final Function val$switchMapFunction;

         {
            this.val$switchMapFunction = var1;
            this.val$result = var2;
         }

         @Override
         public void onChanged(X var1) {
            var1 = (LiveData)this.val$switchMapFunction.apply(var1);
            LiveData var2 = this.mSource;
            if (var2 != var1) {
               if (var2 != null) {
                  this.val$result.removeSource(var2);
               }

               this.mSource = var1;
               if (var1 != null) {
                  this.val$result.addSource(var1, new Observer<Y>(this) {
                     final <unrepresentable> this$0;

                     {
                        this.this$0 = var1;
                     }

                     @Override
                     public void onChanged(Y var1) {
                        this.this$0.val$result.setValue(var1);
                     }
                  });
               }
            }
         }
      });
      return var2;
   }
}
