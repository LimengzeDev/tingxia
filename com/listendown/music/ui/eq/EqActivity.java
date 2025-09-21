package com.listendown.music.ui.eq;

import android.os.Bundle;
import android.view.MenuItem;
import com.listendown.music.ui.base.MusicBaseActivity;
import com.nmmedit.protect.NativeUtil;

public class EqActivity extends MusicBaseActivity {
   public static final String PREF_KEY = "equalizer";

   static {
      NativeUtil.classes2Init0(464);
   }

   public static native void loadEqualizerSettings();

   private native void saveEqualizerSettings();

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onMenuItemClick(MenuItem var1);

   protected native void onStop();

   public static class EqualizerSettings {
      public short bassStrength;
      public int presetPos;
      public short reverbPreset;
      public int[] seekbarpos = new int[5];
   }
}
