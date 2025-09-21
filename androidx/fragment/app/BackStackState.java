package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class BackStackState implements Parcelable {
   public static final Creator<BackStackState> CREATOR = new Creator<BackStackState>() {
      public BackStackState createFromParcel(Parcel var1) {
         return new BackStackState(var1);
      }

      public BackStackState[] newArray(int var1) {
         return new BackStackState[var1];
      }
   };
   final List<String> mFragments;
   final List<BackStackRecordState> mTransactions;

   BackStackState(Parcel var1) {
      this.mFragments = var1.createStringArrayList();
      this.mTransactions = var1.createTypedArrayList(BackStackRecordState.CREATOR);
   }

   BackStackState(List<String> var1, List<BackStackRecordState> var2) {
      this.mFragments = var1;
      this.mTransactions = var2;
   }

   public int describeContents() {
      return 0;
   }

   List<BackStackRecord> instantiate(FragmentManager var1, Map<String, Fragment> var2) {
      HashMap var3 = new HashMap(this.mFragments.size());

      for (String var6 : this.mFragments) {
         Fragment var5 = (Fragment)var2.get(var6);
         if (var5 != null) {
            var3.put(var5.mWho, var5);
         } else {
            FragmentState var9 = var1.getFragmentStore().setSavedState(var6, null);
            if (var9 != null) {
               var5 = var9.instantiate(var1.getFragmentFactory(), var1.getHost().getContext().getClassLoader());
               var3.put(var5.mWho, var5);
            }
         }
      }

      ArrayList var7 = new ArrayList();
      Iterator var8 = this.mTransactions.iterator();

      while (var8.hasNext()) {
         var7.add(((BackStackRecordState)var8.next()).instantiate(var1, var3));
      }

      return var7;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeStringList(this.mFragments);
      var1.writeTypedList(this.mTransactions);
   }
}
