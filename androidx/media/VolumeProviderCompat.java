package androidx.media;

import android.media.VolumeProvider;
import android.os.Build.VERSION;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class VolumeProviderCompat {
   public static final int VOLUME_CONTROL_ABSOLUTE = 2;
   public static final int VOLUME_CONTROL_FIXED = 0;
   public static final int VOLUME_CONTROL_RELATIVE = 1;
   private VolumeProviderCompat.Callback mCallback;
   private final String mControlId;
   private final int mControlType;
   private int mCurrentVolume;
   private final int mMaxVolume;
   private VolumeProvider mVolumeProviderFwk;

   public VolumeProviderCompat(int var1, int var2, int var3) {
      this(var1, var2, var3, null);
   }

   public VolumeProviderCompat(int var1, int var2, int var3, String var4) {
      this.mControlType = var1;
      this.mMaxVolume = var2;
      this.mCurrentVolume = var3;
      this.mControlId = var4;
   }

   public final int getCurrentVolume() {
      return this.mCurrentVolume;
   }

   public final int getMaxVolume() {
      return this.mMaxVolume;
   }

   public final int getVolumeControl() {
      return this.mControlType;
   }

   public final String getVolumeControlId() {
      return this.mControlId;
   }

   public Object getVolumeProvider() {
      if (this.mVolumeProviderFwk == null) {
         if (VERSION.SDK_INT >= 30) {
            this.mVolumeProviderFwk = new VolumeProvider(this, this.mControlType, this.mMaxVolume, this.mCurrentVolume, this.mControlId) {
               final VolumeProviderCompat this$0;

               {
                  this.this$0 = var1;
               }

               public void onAdjustVolume(int var1) {
                  this.this$0.onAdjustVolume(var1);
               }

               public void onSetVolumeTo(int var1) {
                  this.this$0.onSetVolumeTo(var1);
               }
            };
         } else if (VERSION.SDK_INT >= 21) {
            this.mVolumeProviderFwk = new VolumeProvider(this, this.mControlType, this.mMaxVolume, this.mCurrentVolume) {
               final VolumeProviderCompat this$0;

               {
                  this.this$0 = var1;
               }

               public void onAdjustVolume(int var1) {
                  this.this$0.onAdjustVolume(var1);
               }

               public void onSetVolumeTo(int var1) {
                  this.this$0.onSetVolumeTo(var1);
               }
            };
         }
      }

      return this.mVolumeProviderFwk;
   }

   public void onAdjustVolume(int var1) {
   }

   public void onSetVolumeTo(int var1) {
   }

   public void setCallback(VolumeProviderCompat.Callback var1) {
      this.mCallback = var1;
   }

   public final void setCurrentVolume(int var1) {
      this.mCurrentVolume = var1;
      if (VERSION.SDK_INT >= 21) {
         VolumeProviderCompat.Api21Impl.setCurrentVolume((VolumeProvider)this.getVolumeProvider(), var1);
      }

      VolumeProviderCompat.Callback var2 = this.mCallback;
      if (var2 != null) {
         var2.onVolumeChanged(this);
      }
   }

   private static class Api21Impl {
      static void setCurrentVolume(VolumeProvider var0, int var1) {
         var0.setCurrentVolume(var1);
      }
   }

   public abstract static class Callback {
      public abstract void onVolumeChanged(VolumeProviderCompat var1);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ControlType {
   }
}
