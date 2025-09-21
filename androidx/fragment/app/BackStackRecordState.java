package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Map;

final class BackStackRecordState implements Parcelable {
   public static final Creator<BackStackRecordState> CREATOR = new Creator<BackStackRecordState>() {
      public BackStackRecordState createFromParcel(Parcel var1) {
         return new BackStackRecordState(var1);
      }

      public BackStackRecordState[] newArray(int var1) {
         return new BackStackRecordState[var1];
      }
   };
   private static final String TAG = "FragmentManager";
   final int mBreadCrumbShortTitleRes;
   final CharSequence mBreadCrumbShortTitleText;
   final int mBreadCrumbTitleRes;
   final CharSequence mBreadCrumbTitleText;
   final int[] mCurrentMaxLifecycleStates;
   final ArrayList<String> mFragmentWhos;
   final int mIndex;
   final String mName;
   final int[] mOldMaxLifecycleStates;
   final int[] mOps;
   final boolean mReorderingAllowed;
   final ArrayList<String> mSharedElementSourceNames;
   final ArrayList<String> mSharedElementTargetNames;
   final int mTransition;

   BackStackRecordState(Parcel var1) {
      this.mOps = var1.createIntArray();
      this.mFragmentWhos = var1.createStringArrayList();
      this.mOldMaxLifecycleStates = var1.createIntArray();
      this.mCurrentMaxLifecycleStates = var1.createIntArray();
      this.mTransition = var1.readInt();
      this.mName = var1.readString();
      this.mIndex = var1.readInt();
      this.mBreadCrumbTitleRes = var1.readInt();
      this.mBreadCrumbTitleText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      this.mBreadCrumbShortTitleRes = var1.readInt();
      this.mBreadCrumbShortTitleText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      this.mSharedElementSourceNames = var1.createStringArrayList();
      this.mSharedElementTargetNames = var1.createStringArrayList();
      boolean var2;
      if (var1.readInt() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mReorderingAllowed = var2;
   }

   BackStackRecordState(BackStackRecord var1) {
      int var4 = var1.mOps.size();
      this.mOps = new int[var4 * 6];
      if (var1.mAddToBackStack) {
         this.mFragmentWhos = new ArrayList<>(var4);
         this.mOldMaxLifecycleStates = new int[var4];
         this.mCurrentMaxLifecycleStates = new int[var4];
         int var2 = 0;

         for (int var11 = 0; var2 < var4; var11++) {
            FragmentTransaction.Op var8 = var1.mOps.get(var2);
            int[] var7 = this.mOps;
            int var5 = var11 + 1;
            var7[var11] = var8.mCmd;
            ArrayList var9 = this.mFragmentWhos;
            String var13;
            if (var8.mFragment != null) {
               var13 = var8.mFragment.mWho;
            } else {
               var13 = null;
            }

            var9.add(var13);
            var7 = this.mOps;
            int var10 = var5 + 1;
            var7[var5] = var8.mFromExpandedOp;
            var7 = this.mOps;
            int var6 = var10 + 1;
            var7[var10] = var8.mEnterAnim;
            var7 = this.mOps;
            var5 = var6 + 1;
            var7[var6] = var8.mExitAnim;
            var7 = this.mOps;
            var11 = var5 + 1;
            var7[var5] = var8.mPopEnterAnim;
            this.mOps[var11] = var8.mPopExitAnim;
            this.mOldMaxLifecycleStates[var2] = var8.mOldMaxState.ordinal();
            this.mCurrentMaxLifecycleStates[var2] = var8.mCurrentMaxState.ordinal();
            var2++;
         }

         this.mTransition = var1.mTransition;
         this.mName = var1.mName;
         this.mIndex = var1.mIndex;
         this.mBreadCrumbTitleRes = var1.mBreadCrumbTitleRes;
         this.mBreadCrumbTitleText = var1.mBreadCrumbTitleText;
         this.mBreadCrumbShortTitleRes = var1.mBreadCrumbShortTitleRes;
         this.mBreadCrumbShortTitleText = var1.mBreadCrumbShortTitleText;
         this.mSharedElementSourceNames = var1.mSharedElementSourceNames;
         this.mSharedElementTargetNames = var1.mSharedElementTargetNames;
         this.mReorderingAllowed = var1.mReorderingAllowed;
      } else {
         throw new IllegalStateException("Not on back stack");
      }
   }

   private void fillInBackStackRecord(BackStackRecord var1) {
      int var3 = 0;
      int var2 = 0;

      while (true) {
         int var4 = this.mOps.length;
         boolean var5 = true;
         if (var3 >= var4) {
            var1.mTransition = this.mTransition;
            var1.mName = this.mName;
            var1.mAddToBackStack = true;
            var1.mBreadCrumbTitleRes = this.mBreadCrumbTitleRes;
            var1.mBreadCrumbTitleText = this.mBreadCrumbTitleText;
            var1.mBreadCrumbShortTitleRes = this.mBreadCrumbShortTitleRes;
            var1.mBreadCrumbShortTitleText = this.mBreadCrumbShortTitleText;
            var1.mSharedElementSourceNames = this.mSharedElementSourceNames;
            var1.mSharedElementTargetNames = this.mSharedElementTargetNames;
            var1.mReorderingAllowed = this.mReorderingAllowed;
            return;
         }

         FragmentTransaction.Op var6 = new FragmentTransaction.Op();
         int[] var7 = this.mOps;
         var4 = var3 + 1;
         var6.mCmd = var7[var3];
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Instantiate ");
            var13.append(var1);
            var13.append(" op #");
            var13.append(var2);
            var13.append(" base fragment #");
            var13.append(this.mOps[var4]);
            Log.v("FragmentManager", var13.toString());
         }

         var6.mOldMaxState = Lifecycle.State.values()[this.mOldMaxLifecycleStates[var2]];
         var6.mCurrentMaxState = Lifecycle.State.values()[this.mCurrentMaxLifecycleStates[var2]];
         var7 = this.mOps;
         var3 = var4 + 1;
         if (var7[var4] == 0) {
            var5 = false;
         }

         var6.mFromExpandedOp = var5;
         var7 = this.mOps;
         var4 = var3 + 1;
         var6.mEnterAnim = var7[var3];
         var7 = this.mOps;
         var3 = var4 + 1;
         var6.mExitAnim = var7[var4];
         var7 = this.mOps;
         var4 = var3 + 1;
         var6.mPopEnterAnim = var7[var3];
         var6.mPopExitAnim = this.mOps[var4];
         var1.mEnterAnim = var6.mEnterAnim;
         var1.mExitAnim = var6.mExitAnim;
         var1.mPopEnterAnim = var6.mPopEnterAnim;
         var1.mPopExitAnim = var6.mPopExitAnim;
         var1.addOp(var6);
         var2++;
         var3 = var4 + 1;
      }
   }

   public int describeContents() {
      return 0;
   }

   public BackStackRecord instantiate(FragmentManager var1) {
      BackStackRecord var4 = new BackStackRecord(var1);
      this.fillInBackStackRecord(var4);
      var4.mIndex = this.mIndex;

      for (int var2 = 0; var2 < this.mFragmentWhos.size(); var2++) {
         String var3 = this.mFragmentWhos.get(var2);
         if (var3 != null) {
            var4.mOps.get(var2).mFragment = var1.findActiveFragment(var3);
         }
      }

      var4.bumpBackStackNesting(1);
      return var4;
   }

   public BackStackRecord instantiate(FragmentManager var1, Map<String, Fragment> var2) {
      BackStackRecord var4 = new BackStackRecord(var1);
      this.fillInBackStackRecord(var4);

      for (int var3 = 0; var3 < this.mFragmentWhos.size(); var3++) {
         String var6 = this.mFragmentWhos.get(var3);
         if (var6 != null) {
            Fragment var5 = (Fragment)var2.get(var6);
            if (var5 == null) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Restoring FragmentTransaction ");
               var7.append(this.mName);
               var7.append(" failed due to missing saved state for Fragment (");
               var7.append(var6);
               var7.append(")");
               throw new IllegalStateException(var7.toString());
            }

            var4.mOps.get(var3).mFragment = var5;
         }
      }

      return var4;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeIntArray(this.mOps);
      var1.writeStringList(this.mFragmentWhos);
      var1.writeIntArray(this.mOldMaxLifecycleStates);
      var1.writeIntArray(this.mCurrentMaxLifecycleStates);
      var1.writeInt(this.mTransition);
      var1.writeString(this.mName);
      var1.writeInt(this.mIndex);
      var1.writeInt(this.mBreadCrumbTitleRes);
      TextUtils.writeToParcel(this.mBreadCrumbTitleText, var1, 0);
      var1.writeInt(this.mBreadCrumbShortTitleRes);
      TextUtils.writeToParcel(this.mBreadCrumbShortTitleText, var1, 0);
      var1.writeStringList(this.mSharedElementSourceNames);
      var1.writeStringList(this.mSharedElementTargetNames);
      var1.writeInt(this.mReorderingAllowed);
   }
}
