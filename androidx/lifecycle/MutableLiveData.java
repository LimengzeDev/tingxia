package androidx.lifecycle;

public class MutableLiveData<T> extends LiveData<T> {
   public MutableLiveData() {
   }

   public MutableLiveData(T var1) {
      super((T)var1);
   }

   @Override
   public void postValue(T var1) {
      super.postValue((T)var1);
   }

   @Override
   public void setValue(T var1) {
      super.setValue((T)var1);
   }
}
