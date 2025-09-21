package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.entity.LocalMedia;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class PictureSelector {
   private final WeakReference<Activity> mActivity;
   private final WeakReference<Fragment> mFragment;

   private PictureSelector(Activity var1) {
      this(var1, null);
   }

   private PictureSelector(Activity var1, Fragment var2) {
      this.mActivity = new WeakReference<>(var1);
      this.mFragment = new WeakReference<>(var2);
   }

   private PictureSelector(Fragment var1) {
      this(var1.getActivity(), var1);
   }

   public static PictureSelector create(Activity var0) {
      return new PictureSelector(var0);
   }

   public static PictureSelector create(Context var0) {
      return new PictureSelector((Activity)var0);
   }

   public static PictureSelector create(Fragment var0) {
      return new PictureSelector(var0);
   }

   public static ArrayList<LocalMedia> obtainSelectorList(Intent var0) {
      if (var0 == null) {
         return new ArrayList<>();
      } else {
         ArrayList var1 = var0.getParcelableArrayListExtra("extra_result_media");
         if (var1 == null) {
            var1 = new ArrayList();
         }

         return var1;
      }
   }

   public static Intent putIntentResult(ArrayList<LocalMedia> var0) {
      return new Intent().putParcelableArrayListExtra("extra_result_media", var0);
   }

   public PictureSelectionQueryModel dataSource(int var1) {
      return new PictureSelectionQueryModel(this, var1);
   }

   Activity getActivity() {
      return this.mActivity.get();
   }

   Fragment getFragment() {
      WeakReference var1 = this.mFragment;
      Fragment var2;
      if (var1 != null) {
         var2 = (Fragment)var1.get();
      } else {
         var2 = null;
      }

      return var2;
   }

   public PictureSelectionCameraModel openCamera(int var1) {
      return new PictureSelectionCameraModel(this, var1);
   }

   public PictureSelectionModel openGallery(int var1) {
      return new PictureSelectionModel(this, var1);
   }

   public PictureSelectionPreviewModel openPreview() {
      return new PictureSelectionPreviewModel(this);
   }

   public PictureSelectionSystemModel openSystemGallery(int var1) {
      return new PictureSelectionSystemModel(this, var1);
   }
}
