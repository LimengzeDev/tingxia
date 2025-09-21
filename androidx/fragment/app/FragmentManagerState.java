package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;

final class FragmentManagerState implements Parcelable {
   public static final Creator<FragmentManagerState> CREATOR = new Creator<FragmentManagerState>() {
      public FragmentManagerState createFromParcel(Parcel var1) {
         return new FragmentManagerState(var1);
      }

      public FragmentManagerState[] newArray(int var1) {
         return new FragmentManagerState[var1];
      }
   };
   ArrayList<String> mActive;
   ArrayList<String> mAdded;
   BackStackRecordState[] mBackStack;
   int mBackStackIndex;
   ArrayList<String> mBackStackStateKeys;
   ArrayList<BackStackState> mBackStackStates;
   ArrayList<FragmentManager.LaunchedFragmentInfo> mLaunchedFragments;
   String mPrimaryNavActiveWho = null;
   ArrayList<String> mResultKeys;
   ArrayList<Bundle> mResults;
   ArrayList<FragmentState> mSavedState;

   public FragmentManagerState() {
      this.mBackStackStateKeys = new ArrayList<>();
      this.mBackStackStates = new ArrayList<>();
      this.mResultKeys = new ArrayList<>();
      this.mResults = new ArrayList<>();
   }

   public FragmentManagerState(Parcel var1) {
      this.mBackStackStateKeys = new ArrayList<>();
      this.mBackStackStates = new ArrayList<>();
      this.mResultKeys = new ArrayList<>();
      this.mResults = new ArrayList<>();
      this.mSavedState = var1.createTypedArrayList(FragmentState.CREATOR);
      this.mActive = var1.createStringArrayList();
      this.mAdded = var1.createStringArrayList();
      this.mBackStack = (BackStackRecordState[])var1.createTypedArray(BackStackRecordState.CREATOR);
      this.mBackStackIndex = var1.readInt();
      this.mPrimaryNavActiveWho = var1.readString();
      this.mBackStackStateKeys = var1.createStringArrayList();
      this.mBackStackStates = var1.createTypedArrayList(BackStackState.CREATOR);
      this.mResultKeys = var1.createStringArrayList();
      this.mResults = var1.createTypedArrayList(Bundle.CREATOR);
      this.mLaunchedFragments = var1.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
   }

   public int describeContents() {
      return 0;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeTypedList(this.mSavedState);
      var1.writeStringList(this.mActive);
      var1.writeStringList(this.mAdded);
      var1.writeTypedArray(this.mBackStack, var2);
      var1.writeInt(this.mBackStackIndex);
      var1.writeString(this.mPrimaryNavActiveWho);
      var1.writeStringList(this.mBackStackStateKeys);
      var1.writeTypedList(this.mBackStackStates);
      var1.writeStringList(this.mResultKeys);
      var1.writeTypedList(this.mResults);
      var1.writeTypedList(this.mLaunchedFragments);
   }
}
