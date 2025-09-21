package com.listendown.music.widget.lyricView;

import android.text.StaticLayout;
import android.text.TextPaint;
import com.nmmedit.protect.NativeUtil;

public class LrcEntry implements Comparable<LrcEntry> {
   public static final int GRAVITY_CENTER = 0;
   public static final int GRAVITY_LEFT = 1;
   public static final int GRAVITY_RIGHT = 2;
   private float offset = Float.MIN_VALUE;
   private String secondText;
   private StaticLayout staticLayout;
   private String text;
   private long time;

   static {
      NativeUtil.classes2Init0(507);
   }

   LrcEntry(long var1, String var3) {
      this.time = var1;
      this.text = var3;
   }

   LrcEntry(long var1, String var3, String var4) {
      this.time = var1;
      this.text = var3;
      this.secondText = var4;
   }

   private native String getShowText();

   public native int compareTo(LrcEntry var1);

   native int getHeight();

   public native float getOffset();

   native StaticLayout getStaticLayout();

   public native String getText();

   native long getTime();

   native void init(TextPaint var1, int var2, int var3);

   public native void setOffset(float var1);

   native void setSecondText(String var1);
}
