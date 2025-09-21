package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.luck.picture.lib.R;

public class PictureWindowAnimationStyle implements Parcelable {
   public static final Creator<PictureWindowAnimationStyle> CREATOR = new Creator<PictureWindowAnimationStyle>() {
      public PictureWindowAnimationStyle createFromParcel(Parcel var1) {
         return new PictureWindowAnimationStyle(var1);
      }

      public PictureWindowAnimationStyle[] newArray(int var1) {
         return new PictureWindowAnimationStyle[var1];
      }
   };
   public int activityEnterAnimation;
   public int activityExitAnimation;
   public int activityPreviewEnterAnimation;
   public int activityPreviewExitAnimation;

   public PictureWindowAnimationStyle() {
   }

   public PictureWindowAnimationStyle(int var1, int var2) {
      this.activityEnterAnimation = var1;
      this.activityExitAnimation = var2;
      this.activityPreviewEnterAnimation = var1;
      this.activityPreviewExitAnimation = var2;
   }

   protected PictureWindowAnimationStyle(Parcel var1) {
      this.activityEnterAnimation = var1.readInt();
      this.activityExitAnimation = var1.readInt();
      this.activityPreviewEnterAnimation = var1.readInt();
      this.activityPreviewExitAnimation = var1.readInt();
   }

   public static PictureWindowAnimationStyle ofDefaultWindowAnimationStyle() {
      return new PictureWindowAnimationStyle(R.anim.ps_anim_enter, R.anim.ps_anim_exit);
   }

   public int describeContents() {
      return 0;
   }

   public int getActivityEnterAnimation() {
      return this.activityEnterAnimation;
   }

   public int getActivityExitAnimation() {
      return this.activityExitAnimation;
   }

   public int getActivityPreviewEnterAnimation() {
      return this.activityPreviewEnterAnimation;
   }

   public int getActivityPreviewExitAnimation() {
      return this.activityPreviewExitAnimation;
   }

   public void setActivityEnterAnimation(int var1) {
      this.activityEnterAnimation = var1;
   }

   public void setActivityExitAnimation(int var1) {
      this.activityExitAnimation = var1;
   }

   public void setActivityPreviewEnterAnimation(int var1) {
      this.activityPreviewEnterAnimation = var1;
   }

   public void setActivityPreviewExitAnimation(int var1) {
      this.activityPreviewExitAnimation = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.activityEnterAnimation);
      var1.writeInt(this.activityExitAnimation);
      var1.writeInt(this.activityPreviewEnterAnimation);
      var1.writeInt(this.activityPreviewExitAnimation);
   }
}
