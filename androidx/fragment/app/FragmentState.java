package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import androidx.lifecycle.Lifecycle;

final class FragmentState implements Parcelable {
   public static final Creator<FragmentState> CREATOR = new Creator<FragmentState>() {
      public FragmentState createFromParcel(Parcel var1) {
         return new FragmentState(var1);
      }

      public FragmentState[] newArray(int var1) {
         return new FragmentState[var1];
      }
   };
   final Bundle mArguments;
   final String mClassName;
   final int mContainerId;
   final boolean mDetached;
   final int mFragmentId;
   final boolean mFromLayout;
   final boolean mHidden;
   final int mMaxLifecycleState;
   final boolean mRemoving;
   final boolean mRetainInstance;
   Bundle mSavedFragmentState;
   final String mTag;
   final String mWho;

   FragmentState(Parcel var1) {
      this.mClassName = var1.readString();
      this.mWho = var1.readString();
      int var2 = var1.readInt();
      boolean var4 = true;
      boolean var3;
      if (var2 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.mFromLayout = var3;
      this.mFragmentId = var1.readInt();
      this.mContainerId = var1.readInt();
      this.mTag = var1.readString();
      if (var1.readInt() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.mRetainInstance = var3;
      if (var1.readInt() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.mRemoving = var3;
      if (var1.readInt() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.mDetached = var3;
      this.mArguments = var1.readBundle();
      if (var1.readInt() != 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.mHidden = var3;
      this.mSavedFragmentState = var1.readBundle();
      this.mMaxLifecycleState = var1.readInt();
   }

   FragmentState(Fragment var1) {
      this.mClassName = var1.getClass().getName();
      this.mWho = var1.mWho;
      this.mFromLayout = var1.mFromLayout;
      this.mFragmentId = var1.mFragmentId;
      this.mContainerId = var1.mContainerId;
      this.mTag = var1.mTag;
      this.mRetainInstance = var1.mRetainInstance;
      this.mRemoving = var1.mRemoving;
      this.mDetached = var1.mDetached;
      this.mArguments = var1.mArguments;
      this.mHidden = var1.mHidden;
      this.mMaxLifecycleState = var1.mMaxState.ordinal();
   }

   public int describeContents() {
      return 0;
   }

   Fragment instantiate(FragmentFactory var1, ClassLoader var2) {
      Fragment var4 = var1.instantiate(var2, this.mClassName);
      Bundle var3 = this.mArguments;
      if (var3 != null) {
         var3.setClassLoader(var2);
      }

      var4.setArguments(this.mArguments);
      var4.mWho = this.mWho;
      var4.mFromLayout = this.mFromLayout;
      var4.mRestored = true;
      var4.mFragmentId = this.mFragmentId;
      var4.mContainerId = this.mContainerId;
      var4.mTag = this.mTag;
      var4.mRetainInstance = this.mRetainInstance;
      var4.mRemoving = this.mRemoving;
      var4.mDetached = this.mDetached;
      var4.mHidden = this.mHidden;
      var4.mMaxState = Lifecycle.State.values()[this.mMaxLifecycleState];
      Bundle var5 = this.mSavedFragmentState;
      if (var5 != null) {
         var4.mSavedFragmentState = var5;
      } else {
         var4.mSavedFragmentState = new Bundle();
      }

      return var4;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder(128);
      var2.append("FragmentState{");
      var2.append(this.mClassName);
      var2.append(" (");
      var2.append(this.mWho);
      var2.append(")}:");
      if (this.mFromLayout) {
         var2.append(" fromLayout");
      }

      if (this.mContainerId != 0) {
         var2.append(" id=0x");
         var2.append(Integer.toHexString(this.mContainerId));
      }

      String var1 = this.mTag;
      if (var1 != null && !var1.isEmpty()) {
         var2.append(" tag=");
         var2.append(this.mTag);
      }

      if (this.mRetainInstance) {
         var2.append(" retainInstance");
      }

      if (this.mRemoving) {
         var2.append(" removing");
      }

      if (this.mDetached) {
         var2.append(" detached");
      }

      if (this.mHidden) {
         var2.append(" hidden");
      }

      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.mClassName);
      var1.writeString(this.mWho);
      var1.writeInt(this.mFromLayout);
      var1.writeInt(this.mFragmentId);
      var1.writeInt(this.mContainerId);
      var1.writeString(this.mTag);
      var1.writeInt(this.mRetainInstance);
      var1.writeInt(this.mRemoving);
      var1.writeInt(this.mDetached);
      var1.writeBundle(this.mArguments);
      var1.writeInt(this.mHidden);
      var1.writeBundle(this.mSavedFragmentState);
      var1.writeInt(this.mMaxLifecycleState);
   }
}
