package com.just.agentweb;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

public final class AgentActionFragment extends Fragment {
   public static final String FRAGMENT_TAG = "AgentWebActionFragment";
   public static final String KEY_FROM_INTENTION = "KEY_FROM_INTENTION";
   public static final String KEY_URI = "KEY_URI";
   public static final int REQUEST_CODE = 596;
   private static final String TAG = "AgentActionFragment";
   private boolean isViewCreated = false;
   private Action mAction;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void captureCamera() {
      Throwable var10000;
      label152: {
         try {
            if (this.mAction.getChooserListener() == null) {
               this.resetAction();
               return;
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label152;
         }

         File var1;
         try {
            var1 = AgentWebUtils.createImageFile(this.getActivity());
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var24 = false;
            break label152;
         }

         if (var1 == null) {
            try {
               this.mAction.getChooserListener().onChoiceResult(596, 0, null);
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label152;
            }
         }

         label138:
         try {
            Intent var23 = AgentWebUtils.getIntentCaptureCompat(this.getActivity(), var1);
            this.mAction.setUri((Uri)var23.getParcelableExtra("output"));
            this.startActivityForResult(var23, 596);
            return;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var26 = false;
            break label138;
         }
      }

      Throwable var22 = var10000;
      LogUtils.e(TAG, "找不到系统相机");
      if (this.mAction.getChooserListener() != null) {
         this.mAction.getChooserListener().onChoiceResult(596, 0, null);
      }

      this.resetAction();
      if (LogUtils.isDebug()) {
         var22.printStackTrace();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void choose() {
      Throwable var10000;
      label130: {
         try {
            if (this.mAction.getChooserListener() == null) {
               return;
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label130;
         }

         Intent var1;
         try {
            var1 = this.mAction.getIntent();
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var23 = false;
            break label130;
         }

         if (var1 == null) {
            label114:
            try {
               this.resetAction();
               return;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var24 = false;
               break label114;
            }
         } else {
            label120:
            try {
               this.startActivityForResult(var1, 596);
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label120;
            }
         }
      }

      Throwable var22 = var10000;
      LogUtils.i(TAG, "找不到文件选择器");
      this.chooserActionCallback(-1, null);
      if (LogUtils.isDebug()) {
         var22.printStackTrace();
      }
   }

   private void chooserActionCallback(int var1, Intent var2) {
      if (this.mAction.getChooserListener() != null) {
         this.mAction.getChooserListener().onChoiceResult(596, var1, var2);
      }

      this.resetAction();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void recordVideo() {
      Throwable var10000;
      label148: {
         try {
            if (this.mAction.getChooserListener() == null) {
               this.resetAction();
               return;
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label148;
         }

         File var1;
         try {
            var1 = AgentWebUtils.createVideoFile(this.getActivity());
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var24 = false;
            break label148;
         }

         if (var1 == null) {
            label131:
            try {
               this.mAction.getChooserListener().onChoiceResult(596, 0, null);
               this.resetAction();
               return;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var25 = false;
               break label131;
            }
         } else {
            label137:
            try {
               Intent var23 = AgentWebUtils.getIntentVideoCompat(this.getActivity(), var1);
               this.mAction.setUri((Uri)var23.getParcelableExtra("output"));
               this.startActivityForResult(var23, 596);
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label137;
            }
         }
      }

      Throwable var22 = var10000;
      LogUtils.e(TAG, "找不到系统相机");
      if (this.mAction.getChooserListener() != null) {
         this.mAction.getChooserListener().onChoiceResult(596, 0, null);
      }

      this.resetAction();
      if (LogUtils.isDebug()) {
         var22.printStackTrace();
      }
   }

   private void requestPermission(Action var1) {
      ArrayList var5 = var1.getPermissions();
      if (AgentWebUtils.isEmptyCollection(var5)) {
         this.resetAction();
      } else {
         AgentActionFragment.RationaleListener var4 = this.mAction.getRationaleListener();
         boolean var2 = false;
         if (var4 == null) {
            if (this.mAction.getPermissionListener() != null) {
               this.requestPermissions(var5.toArray(new String[0]), 1);
            }
         } else {
            Iterator var6 = var5.iterator();

            while (var6.hasNext()) {
               boolean var3 = this.shouldShowRequestPermissionRationale((String)var6.next());
               var2 = var3;
               if (var3) {
                  var2 = var3;
                  break;
               }
            }

            this.mAction.getRationaleListener().onRationaleResult(var2, new Bundle());
            this.resetAction();
         }
      }
   }

   private void resetAction() {
   }

   private void runAction() {
      Action var1 = this.mAction;
      if (var1 == null) {
         this.resetAction();
      } else {
         if (var1.getAction() == 1) {
            if (VERSION.SDK_INT >= 23) {
               this.requestPermission(this.mAction);
            } else {
               this.resetAction();
            }
         } else if (this.mAction.getAction() == 3) {
            this.captureCamera();
         } else if (this.mAction.getAction() == 4) {
            this.recordVideo();
         } else {
            this.choose();
         }
      }
   }

   public static void start(Activity var0, Action var1) {
      FragmentManager var3 = ((FragmentActivity)var0).getSupportFragmentManager();
      AgentActionFragment var2 = (AgentActionFragment)var3.findFragmentByTag("AgentWebActionFragment");
      AgentActionFragment var4 = var2;
      if (var2 == null) {
         var4 = new AgentActionFragment();
         var3.beginTransaction().add(var4, "AgentWebActionFragment").commitAllowingStateLoss();
      }

      var4.mAction = var1;
      if (var4.isViewCreated) {
         var4.runAction();
      }
   }

   public void onActivityResult(int var1, int var2, Intent var3) {
      Action var4 = this.mAction;
      if (var4 != null) {
         if (var1 == 596) {
            if (var4.getUri() != null) {
               this.chooserActionCallback(var2, new Intent().putExtra("KEY_URI", this.mAction.getUri()));
            } else {
               this.chooserActionCallback(var2, var3);
            }
         }

         this.resetAction();
      }
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (var1 != null) {
         String var3 = TAG;
         StringBuilder var2 = new StringBuilder();
         var2.append("savedInstanceState:");
         var2.append(var1);
         LogUtils.i(var3, var2.toString());
      } else {
         this.isViewCreated = true;
         this.runAction();
      }
   }

   public void onDestroy() {
      super.onDestroy();
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
      if (this.mAction.getPermissionListener() != null) {
         Bundle var4 = new Bundle();
         var4.putInt("KEY_FROM_INTENTION", this.mAction.getFromIntention());
         this.mAction.getPermissionListener().onRequestPermissionsResult(var2, var3, var4);
      }

      this.resetAction();
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
   }

   public interface ChooserListener {
      void onChoiceResult(int var1, int var2, Intent var3);
   }

   public interface PermissionListener {
      void onRequestPermissionsResult(String[] var1, int[] var2, Bundle var3);
   }

   public interface RationaleListener {
      void onRationaleResult(boolean var1, Bundle var2);
   }
}
