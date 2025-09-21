package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.io.Serializable;

public class ObservableParcelable<T extends Parcelable> extends ObservableField<T> implements Parcelable, Serializable {
   public static final Creator<ObservableParcelable> CREATOR = new Creator<ObservableParcelable>() {
      public ObservableParcelable createFromParcel(Parcel var1) {
         return new ObservableParcelable<>(var1.readParcelable(this.getClass().getClassLoader()));
      }

      public ObservableParcelable[] newArray(int var1) {
         return new ObservableParcelable[var1];
      }
   };
   static final long serialVersionUID = 1L;

   public ObservableParcelable() {
   }

   public ObservableParcelable(T var1) {
      super((T)var1);
   }

   public int describeContents() {
      return 0;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeParcelable(this.get(), 0);
   }
}
