package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.luck.picture.lib.R;
import com.luck.picture.lib.interfaces.OnItemClickListener;
import com.luck.picture.lib.utils.DensityUtil;

public class PhotoItemSelectedDialog extends DialogFragment implements OnClickListener {
   public static final int IMAGE_CAMERA = 0;
   public static final int VIDEO_CAMERA = 1;
   private boolean isCancel = true;
   private PhotoItemSelectedDialog.OnDismissListener onDismissListener;
   private OnItemClickListener onItemClickListener;

   private void initDialogStyle() {
      Dialog var1 = this.getDialog();
      if (var1 != null) {
         Window var2 = var1.getWindow();
         if (var2 != null) {
            var2.setLayout(DensityUtil.getRealScreenWidth(this.getContext()), -2);
            var2.setGravity(80);
            var2.setWindowAnimations(R.style.PictureThemeDialogFragmentAnim);
         }
      }
   }

   public static PhotoItemSelectedDialog newInstance() {
      return new PhotoItemSelectedDialog();
   }

   public void onClick(View var1) {
      int var2 = var1.getId();
      if (this.onItemClickListener != null) {
         if (var2 == R.id.ps_tv_photo) {
            this.onItemClickListener.onItemClick(var1, 0);
            this.isCancel = false;
         } else if (var2 == R.id.ps_tv_video) {
            this.onItemClickListener.onItemClick(var1, 1);
            this.isCancel = false;
         }
      }

      this.dismissAllowingStateLoss();
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      if (this.getDialog() != null) {
         this.getDialog().requestWindowFeature(1);
         if (this.getDialog().getWindow() != null) {
            this.getDialog().getWindow().setBackgroundDrawableResource(17170445);
         }
      }

      return var1.inflate(R.layout.ps_dialog_camera_selected, var2);
   }

   public void onDismiss(DialogInterface var1) {
      super.onDismiss(var1);
      PhotoItemSelectedDialog.OnDismissListener var2 = this.onDismissListener;
      if (var2 != null) {
         var2.onDismiss(this.isCancel, var1);
      }
   }

   public void onStart() {
      super.onStart();
      this.initDialogStyle();
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      TextView var5 = (TextView)var1.findViewById(R.id.ps_tv_photo);
      TextView var3 = (TextView)var1.findViewById(R.id.ps_tv_video);
      TextView var4 = (TextView)var1.findViewById(R.id.ps_tv_cancel);
      var3.setOnClickListener(this);
      var5.setOnClickListener(this);
      var4.setOnClickListener(this);
   }

   public void setOnDismissListener(PhotoItemSelectedDialog.OnDismissListener var1) {
      this.onDismissListener = var1;
   }

   public void setOnItemClickListener(OnItemClickListener var1) {
      this.onItemClickListener = var1;
   }

   public void show(FragmentManager var1, String var2) {
      FragmentTransaction var3 = var1.beginTransaction();
      var3.add(this, var2);
      var3.commitAllowingStateLoss();
   }

   public interface OnDismissListener {
      void onDismiss(boolean var1, DialogInterface var2);
   }
}
