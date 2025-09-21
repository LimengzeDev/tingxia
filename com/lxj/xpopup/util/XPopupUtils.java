package com.lxj.xpopup.util;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.provider.MediaStore.Images.Media;
import android.provider.Settings.Global;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Allocation.MipmapControl;
import android.renderscript.RenderScript.RSMessageHandler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.Toast;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.BubbleAttachPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.DrawerPopupView;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executors;

public class XPopupUtils {
   private static final char[] HEX_DIGITS_LOWER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
   private static final char[] HEX_DIGITS_UPPER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   private static int correctKeyboardHeight;
   private static int sDecorViewDelta;

   public static void applyPopupSize(ViewGroup var0, int var1, int var2, int var3, int var4, Runnable var5) {
      var0.post(new Runnable(var0, var1, var3, var2, var4, var5) {
         final Runnable val$afterApplySize;
         final ViewGroup val$content;
         final int val$maxHeight;
         final int val$maxWidth;
         final int val$popupHeight;
         final int val$popupWidth;

         {
            this.val$content = var1;
            this.val$maxWidth = var2;
            this.val$popupWidth = var3;
            this.val$maxHeight = var4;
            this.val$popupHeight = var5;
            this.val$afterApplySize = var6;
         }

         @Override
         public void run() {
            LayoutParams var4 = this.val$content.getLayoutParams();
            View var5 = this.val$content.getChildAt(0);
            LayoutParams var3 = var5.getLayoutParams();
            int var1 = this.val$content.getMeasuredWidth();
            int var2 = this.val$maxWidth;
            if (var2 > 0) {
               var4.width = Math.min(var1, var2);
               var1 = this.val$popupWidth;
               if (var1 > 0) {
                  var4.width = Math.min(var1, this.val$maxWidth);
                  var3.width = Math.min(this.val$popupWidth, this.val$maxWidth);
               }
            } else {
               var1 = this.val$popupWidth;
               if (var1 > 0) {
                  var4.width = var1;
                  var3.width = this.val$popupWidth;
               }
            }

            var1 = this.val$content.getMeasuredHeight();
            var2 = this.val$maxHeight;
            if (var2 > 0) {
               var4.height = Math.min(var1, var2);
               var1 = this.val$popupHeight;
               if (var1 > 0) {
                  var4.height = Math.min(var1, this.val$maxHeight);
                  var3.height = Math.min(this.val$popupHeight, this.val$maxHeight);
               }
            } else {
               var1 = this.val$popupHeight;
               if (var1 > 0) {
                  var4.height = var1;
                  var3.height = this.val$popupHeight;
               }
            }

            var5.setLayoutParams(var3);
            this.val$content.setLayoutParams(var4);
            this.val$content.post(new Runnable(this) {
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  if (this.this$0.val$afterApplySize != null) {
                     this.this$0.val$afterApplySize.run();
                  }
               }
            });
         }
      });
   }

   public static String bytes2HexString(byte[] var0, boolean var1) {
      if (var0 == null) {
         return "";
      } else {
         char[] var6;
         if (var1) {
            var6 = HEX_DIGITS_UPPER;
         } else {
            var6 = HEX_DIGITS_LOWER;
         }

         int var4 = var0.length;
         if (var4 <= 0) {
            return "";
         } else {
            char[] var7 = new char[var4 << 1];
            int var2 = 0;

            for (int var3 = 0; var2 < var4; var2++) {
               int var5 = var3 + 1;
               var7[var3] = var6[var0[var2] >> 4 & 15];
               var3 = var5 + 1;
               var7[var5] = var6[var0[var2] & 15];
            }

            return new String(var7);
         }
      }
   }

   public static int calculateInSampleSize(Options var0, int var1, int var2) {
      int var5 = var0.outHeight;
      int var4 = var0.outWidth;

      byte var3;
      for (var3 = 1; var5 > var2 || var4 > var1; var3 <<= 1) {
         var5 >>= 1;
         var4 >>= 1;
      }

      return var3;
   }

   public static Activity context2Activity(View var0) {
      for (Context var1 = var0.getContext(); var1 instanceof ContextWrapper; var1 = ((ContextWrapper)var1).getBaseContext()) {
         if (var1 instanceof Activity) {
            return (Activity)var1;
         }
      }

      return null;
   }

   public static BitmapDrawable createBitmapDrawable(Resources var0, int var1, int var2) {
      Bitmap var5 = Bitmap.createBitmap(var1, 20, Config.ARGB_4444);
      Canvas var4 = new Canvas(var5);
      Paint var3 = new Paint();
      var3.setColor(var2);
      var4.drawRect(0.0F, 0.0F, (float)var5.getWidth(), 4.0F, var3);
      var3.setColor(0);
      var4.drawRect(0.0F, 4.0F, (float)var5.getWidth(), 20.0F, var3);
      BitmapDrawable var6 = new BitmapDrawable(var0, var5);
      var6.setGravity(80);
      return var6;
   }

   public static Drawable createDrawable(int var0, float var1) {
      GradientDrawable var2 = new GradientDrawable();
      var2.setShape(0);
      var2.setColor(var0);
      var2.setCornerRadius(var1);
      return var2;
   }

   public static Drawable createDrawable(int var0, float var1, float var2, float var3, float var4) {
      GradientDrawable var5 = new GradientDrawable();
      var5.setShape(0);
      var5.setColor(var0);
      var5.setCornerRadii(new float[]{var1, var1, var2, var2, var3, var3, var4, var4});
      return var5;
   }

   public static StateListDrawable createSelector(Drawable var0, Drawable var1) {
      StateListDrawable var2 = new StateListDrawable();
      var2.addState(new int[]{16842908}, var1);
      var2.addState(new int[0], var0);
      return var2;
   }

   public static int dp2px(Context var0, float var1) {
      return (int)(var1 * var0.getResources().getDisplayMetrics().density + 0.5F);
   }

   public static void findAllEditText(ArrayList<EditText> var0, ViewGroup var1) {
      for (int var2 = 0; var2 < var1.getChildCount(); var2++) {
         View var3 = var1.getChildAt(var2);
         if (var3 instanceof EditText && var3.getVisibility() == 0) {
            var0.add((EditText)var3);
         } else if (var3 instanceof ViewGroup) {
            findAllEditText(var0, (ViewGroup)var3);
         }
      }
   }

   public static int getAppHeight(Context var0) {
      WindowManager var2 = (WindowManager)var0.getSystemService("window");
      if (var2 == null) {
         return -1;
      } else {
         Point var1 = new Point();
         var2.getDefaultDisplay().getSize(var1);
         return var1.y;
      }
   }

   public static Bitmap getBitmap(File var0, int var1, int var2) {
      if (var0 == null) {
         return null;
      } else {
         Options var3 = new Options();
         var3.inJustDecodeBounds = true;
         BitmapFactory.decodeFile(var0.getAbsolutePath(), var3);
         var3.inSampleSize = calculateInSampleSize(var3, var1, var2);
         var3.inJustDecodeBounds = false;
         return BitmapFactory.decodeFile(var0.getAbsolutePath(), var3);
      }
   }

   public static int getDecorViewInvisibleHeight(Window var0) {
      View var3 = var0.getDecorView();
      Rect var2 = new Rect();
      var3.getWindowVisibleDisplayFrame(var2);
      int var1 = Math.abs(var3.getBottom() - var2.bottom);
      if (var1 <= getNavBarHeight()) {
         sDecorViewDelta = var1;
         return 0;
      } else {
         return var1 - sDecorViewDelta;
      }
   }

   public static int[] getImageSize(File var0) {
      if (var0 == null) {
         return new int[]{0, 0};
      } else {
         Options var1 = new Options();
         var1.inJustDecodeBounds = true;
         BitmapFactory.decodeFile(var0.getAbsolutePath(), var1);
         return new int[]{var1.outWidth, var1.outHeight};
      }
   }

   public static String getImageType(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ifnonnull 007
      // 004: ldc ""
      // 006: areturn
      // 007: aconst_null
      // 008: astore 3
      // 009: aconst_null
      // 00a: astore 4
      // 00c: aload 4
      // 00e: astore 1
      // 00f: new java/io/FileInputStream
      // 012: astore 2
      // 013: aload 4
      // 015: astore 1
      // 016: aload 2
      // 017: aload 0
      // 018: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 01b: bipush 12
      // 01d: newarray 8
      // 01f: astore 0
      // 020: aload 2
      // 021: aload 0
      // 022: invokevirtual java/io/InputStream.read ([B)I
      // 025: bipush -1
      // 026: if_icmpeq 109
      // 029: aload 0
      // 02a: bipush 1
      // 02b: invokestatic com/lxj/xpopup/util/XPopupUtils.bytes2HexString ([BZ)Ljava/lang/String;
      // 02e: invokevirtual java/lang/String.toUpperCase ()Ljava/lang/String;
      // 031: astore 0
      // 032: aload 0
      // 033: ldc_w "FFD8FF"
      // 036: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 039: ifeq 04c
      // 03c: aload 2
      // 03d: invokevirtual java/io/InputStream.close ()V
      // 040: goto 048
      // 043: astore 0
      // 044: aload 0
      // 045: invokevirtual java/io/IOException.printStackTrace ()V
      // 048: ldc_w "jpg"
      // 04b: areturn
      // 04c: aload 0
      // 04d: ldc_w "89504E47"
      // 050: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 053: ifeq 066
      // 056: aload 2
      // 057: invokevirtual java/io/InputStream.close ()V
      // 05a: goto 062
      // 05d: astore 0
      // 05e: aload 0
      // 05f: invokevirtual java/io/IOException.printStackTrace ()V
      // 062: ldc_w "png"
      // 065: areturn
      // 066: aload 0
      // 067: ldc_w "47494638"
      // 06a: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 06d: ifeq 080
      // 070: aload 2
      // 071: invokevirtual java/io/InputStream.close ()V
      // 074: goto 07c
      // 077: astore 0
      // 078: aload 0
      // 079: invokevirtual java/io/IOException.printStackTrace ()V
      // 07c: ldc_w "gif"
      // 07f: areturn
      // 080: aload 0
      // 081: ldc_w "49492A00"
      // 084: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 087: ifne 0f9
      // 08a: aload 0
      // 08b: ldc_w "4D4D002A"
      // 08e: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 091: ifeq 097
      // 094: goto 0f9
      // 097: aload 0
      // 098: ldc_w "424D"
      // 09b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 09e: ifeq 0b1
      // 0a1: aload 2
      // 0a2: invokevirtual java/io/InputStream.close ()V
      // 0a5: goto 0ad
      // 0a8: astore 0
      // 0a9: aload 0
      // 0aa: invokevirtual java/io/IOException.printStackTrace ()V
      // 0ad: ldc_w "bmp"
      // 0b0: areturn
      // 0b1: aload 0
      // 0b2: ldc_w "52494646"
      // 0b5: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0b8: ifeq 0d5
      // 0bb: aload 0
      // 0bc: ldc_w "57454250"
      // 0bf: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0c2: ifeq 0d5
      // 0c5: aload 2
      // 0c6: invokevirtual java/io/InputStream.close ()V
      // 0c9: goto 0d1
      // 0cc: astore 0
      // 0cd: aload 0
      // 0ce: invokevirtual java/io/IOException.printStackTrace ()V
      // 0d1: ldc_w "webp"
      // 0d4: areturn
      // 0d5: aload 0
      // 0d6: ldc_w "00000100"
      // 0d9: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0dc: ifne 0e9
      // 0df: aload 0
      // 0e0: ldc_w "00000200"
      // 0e3: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0e6: ifeq 109
      // 0e9: aload 2
      // 0ea: invokevirtual java/io/InputStream.close ()V
      // 0ed: goto 0f5
      // 0f0: astore 0
      // 0f1: aload 0
      // 0f2: invokevirtual java/io/IOException.printStackTrace ()V
      // 0f5: ldc_w "ico"
      // 0f8: areturn
      // 0f9: aload 2
      // 0fa: invokevirtual java/io/InputStream.close ()V
      // 0fd: goto 105
      // 100: astore 0
      // 101: aload 0
      // 102: invokevirtual java/io/IOException.printStackTrace ()V
      // 105: ldc_w "tiff"
      // 108: areturn
      // 109: aload 2
      // 10a: invokevirtual java/io/InputStream.close ()V
      // 10d: goto 13b
      // 110: astore 0
      // 111: aload 2
      // 112: astore 1
      // 113: goto 13e
      // 116: astore 1
      // 117: aload 2
      // 118: astore 0
      // 119: aload 1
      // 11a: astore 2
      // 11b: goto 125
      // 11e: astore 0
      // 11f: goto 13e
      // 122: astore 2
      // 123: aload 3
      // 124: astore 0
      // 125: aload 0
      // 126: astore 1
      // 127: aload 2
      // 128: invokevirtual java/io/IOException.printStackTrace ()V
      // 12b: aload 0
      // 12c: ifnull 13b
      // 12f: aload 0
      // 130: invokevirtual java/io/InputStream.close ()V
      // 133: goto 13b
      // 136: astore 0
      // 137: aload 0
      // 138: invokevirtual java/io/IOException.printStackTrace ()V
      // 13b: ldc ""
      // 13d: areturn
      // 13e: aload 1
      // 13f: ifnull 14e
      // 142: aload 1
      // 143: invokevirtual java/io/InputStream.close ()V
      // 146: goto 14e
      // 149: astore 1
      // 14a: aload 1
      // 14b: invokevirtual java/io/IOException.printStackTrace ()V
      // 14e: aload 0
      // 14f: athrow
   }

   public static int getNavBarHeight() {
      Resources var1 = Resources.getSystem();
      int var0 = var1.getIdentifier("navigation_bar_height", "dimen", "android");
      return var0 != 0 ? var1.getDimensionPixelSize(var0) : 0;
   }

   public static int getRotateDegree(String var0) {
      int var1;
      try {
         ExifInterface var2 = new ExifInterface(var0);
         var1 = var2.getAttributeInt("Orientation", 1);
      } catch (IOException var3) {
         var3.printStackTrace();
         return -1;
      }

      if (var1 != 3) {
         if (var1 != 6) {
            return var1 != 8 ? 0 : 270;
         } else {
            return 90;
         }
      } else {
         return 180;
      }
   }

   public static int getScreenHeight(Context var0) {
      WindowManager var1 = (WindowManager)var0.getSystemService("window");
      if (var1 == null) {
         return -1;
      } else {
         Point var2 = new Point();
         if (VERSION.SDK_INT >= 17) {
            var1.getDefaultDisplay().getRealSize(var2);
         } else {
            var1.getDefaultDisplay().getSize(var2);
         }

         return var2.y;
      }
   }

   public static int getStatusBarHeight() {
      Resources var0 = Resources.getSystem();
      return var0.getDimensionPixelSize(var0.getIdentifier("status_bar_height", "dimen", "android"));
   }

   public static int getWindowWidth(Context var0) {
      return ((WindowManager)var0.getSystemService("window")).getDefaultDisplay().getWidth();
   }

   public static boolean hasSetKeyListener(View var0) {
      boolean var1 = false;

      try {
         Method var2 = Class.forName("android.view.View").getDeclaredMethod("getListenerInfo");
         if (!var2.isAccessible()) {
            var2.setAccessible(true);
         }

         Object var6 = var2.invoke(var0);
         Field var4 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnKeyListener");
         if (!var4.isAccessible()) {
            var4.setAccessible(true);
         }

         var5 = var4.get(var6);
      } catch (Exception var3) {
         return var1;
      }

      if (var5 != null) {
         var1 = true;
      }

      return var1;
   }

   private static boolean isBottomPartShadow(BasePopupView var0) {
      boolean var1;
      if (var0 instanceof PartShadowPopupView && ((PartShadowPopupView)var0).isShowUp) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isInRect(float var0, float var1, Rect var2) {
      boolean var3;
      if (var0 >= (float)var2.left && var0 <= (float)var2.right && var1 >= (float)var2.top && var1 <= (float)var2.bottom) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static boolean isLayoutRtl(Context var0) {
      int var1 = VERSION.SDK_INT;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 17) {
         Locale var4;
         if (VERSION.SDK_INT >= 24) {
            var4 = var0.getResources().getConfiguration().getLocales().get(0);
         } else {
            var4 = var0.getResources().getConfiguration().locale;
         }

         var2 = var3;
         if (TextUtils.getLayoutDirectionFromLocale(var4) == 1) {
            var2 = true;
         }
      }

      return var2;
   }

   public static boolean isNavBarVisible(Window var0) {
      ViewGroup var8 = (ViewGroup)var0.getDecorView();
      int var2 = var8.getChildCount();
      boolean var7 = false;
      boolean var6 = false;
      int var1 = 0;

      boolean var4;
      while (true) {
         if (var1 >= var2) {
            var4 = false;
            break;
         }

         View var9 = var8.getChildAt(var1);
         int var3 = var9.getId();
         if (var3 != -1 && "navigationBarBackground".equals(var0.getContext().getResources().getResourceEntryName(var3)) && var9.getVisibility() == 0) {
            var4 = true;
            break;
         }

         var1++;
      }

      boolean var5 = var4;
      if (var4) {
         label37:
         if (FuckRomUtils.isSamsung() && VERSION.SDK_INT >= 17 && VERSION.SDK_INT < 29) {
            try {
               var1 = Global.getInt(var0.getContext().getContentResolver(), "navigationbar_hide_bar_enabled");
            } catch (Exception var10) {
               break label37;
            }

            var4 = var6;
            if (var1 == 0) {
               var4 = true;
            }

            return var4;
         }

         var4 = var7;
         if ((var8.getSystemUiVisibility() & 2) == 0) {
            var4 = true;
         }

         var5 = var4;
      }

      return var5;
   }

   private static boolean isTopPartShadow(BasePopupView var0) {
      boolean var1;
      if (var0 instanceof PartShadowPopupView && !((PartShadowPopupView)var0).isShowUp) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void moveDown(BasePopupView var0) {
      if (!(var0 instanceof PositionPopupView) && !(var0 instanceof AttachPopupView) && !(var0 instanceof BubbleAttachPopupView)) {
         if (var0 instanceof PartShadowPopupView && !isBottomPartShadow(var0)) {
            var0.getPopupImplView().animate().translationY(0.0F).setDuration(100L).start();
         } else {
            var0.getPopupContentView().animate().translationY(0.0F).setDuration(100L).start();
         }
      }
   }

   public static void moveUpToKeyboard(int var0, BasePopupView var1) {
      correctKeyboardHeight = var0;
      var1.post(new Runnable(var1) {
         final BasePopupView val$pv;

         {
            this.val$pv = var1;
         }

         @Override
         public void run() {
            XPopupUtils.moveUpToKeyboardInternal(XPopupUtils.correctKeyboardHeight, this.val$pv);
         }
      });
   }

   private static void moveUpToKeyboardInternal(int var0, BasePopupView var1) {
      if (var1.popupInfo != null
         && var1.popupInfo.isMoveUpToKeyboard
         && !(var1 instanceof PositionPopupView)
         && !(var1 instanceof AttachPopupView)
         && !(var1 instanceof BubbleAttachPopupView)) {
         ArrayList var9 = new ArrayList();
         findAllEditText(var9, var1);
         Object var10 = null;
         Iterator var11 = var9.iterator();

         do {
            var22 = (EditText)var10;
            if (!var11.hasNext()) {
               break;
            }

            var22 = (EditText)var11.next();
         } while (!var22.isFocused());

         int var5 = var1.getPopupContentView().getHeight();
         int var4 = var1.getPopupContentView().getWidth();
         int var3 = var5;
         int var2 = var4;
         if (var1.getPopupImplView() != null) {
            var3 = Math.min(var5, var1.getPopupImplView().getMeasuredHeight());
            var2 = Math.min(var4, var1.getPopupImplView().getMeasuredWidth());
         }

         int var7 = var1.getMeasuredHeight();
         byte var6 = 0;
         if (var22 != null) {
            var10 = new int[2];
            var22.getLocationInWindow((int[])var10);
            var4 = (int)((Object[])var10)[1];
            var5 = var22.getMeasuredHeight() + var4;
         } else {
            var4 = 0;
            var5 = 0;
         }

         boolean var8 = var1 instanceof FullScreenPopupView;
         if ((var8 || var2 == getWindowWidth(var1.getContext()) && var3 == var7) && var5 + var0 < var7) {
            return;
         }

         label89: {
            label118: {
               if (var8) {
                  var0 = var5 + var0 - var7;
                  if (var22 != null && var0 > 0) {
                     break label118;
                  }
               } else {
                  if (var1 instanceof CenterPopupView) {
                     var2 = (var3 + var7) / 2 + var0 - var7;
                     var0 = var2;
                     if (var22 != null) {
                        var3 = var4 - var2;
                        var0 = var2;
                        if (var3 < 0) {
                           var0 = var2 + (var3 - getStatusBarHeight());
                        }
                     }

                     var2 = Math.max(0, var0);
                     break label89;
                  }

                  if (var1 instanceof BottomPopupView) {
                     var2 = var0;
                     if (var22 != null) {
                        var3 = var4 - var0;
                        var2 = var0;
                        if (var3 < 0) {
                           var2 = var0 + (var3 - getStatusBarHeight());
                        }
                     }
                     break label89;
                  }

                  if (!isBottomPartShadow(var1) && !(var1 instanceof DrawerPopupView)) {
                     if (isTopPartShadow(var1)) {
                        var2 = var5 + var0 - var7;
                        var0 = var6;
                        if (var22 != null) {
                           var0 = var6;
                           if (var2 > 0) {
                              var0 = var2;
                           }
                        }

                        if (var0 != 0) {
                           var1.getPopupImplView()
                              .animate()
                              .translationY((float)(-var0))
                              .setDuration(200L)
                              .setInterpolator(new OvershootInterpolator(0.0F))
                              .start();
                        }

                        return;
                     }
                  } else {
                     var0 = var5 + var0 - var7;
                     if (var22 != null && var0 > 0) {
                        break label118;
                     }
                  }
               }

               var2 = 0;
               break label89;
            }

            var2 = var0;
         }

         if (var2 == 0 && var1.getPopupContentView().getTranslationY() != 0.0F) {
            return;
         }

         var1.getPopupContentView().animate().translationY((float)(-var2)).setDuration(200L).setInterpolator(new OvershootInterpolator(0.0F)).start();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Bitmap renderScriptBlur(Context var0, Bitmap var1, float var2, boolean var3) {
      if (!var3) {
         var1 = var1.copy(var1.getConfig(), true);
      }

      boolean var11 = false /* VF: Semaphore variable */;

      RenderScript var4;
      try {
         var11 = true;
         var4 = RenderScript.create(var0);
         var11 = false;
      } finally {
         if (var11) {
            Object var16 = null;
            if (var16 != null) {
               var16.destroy();
            }
         }
      }

      try {
         RSMessageHandler var14 = new RSMessageHandler();
         var4.setMessageHandler(var14);
         Allocation var5 = Allocation.createFromBitmap(var4, var1, MipmapControl.MIPMAP_NONE, 1);
         Allocation var15 = Allocation.createTyped(var4, var5.getType());
         ScriptIntrinsicBlur var6 = ScriptIntrinsicBlur.create(var4, Element.U8_4(var4));
         var6.setInput(var5);
         var6.setRadius(var2);
         var6.forEach(var15);
         var15.copyTo(var1);
      } finally {
         ;
      }

      if (var4 != null) {
         var4.destroy();
      }

      return var1;
   }

   public static Bitmap rotate(Bitmap var0, int var1, float var2, float var3) {
      if (var1 == 0) {
         return var0;
      } else {
         Matrix var4 = new Matrix();
         var4.setRotate((float)var1, var2, var3);
         return Bitmap.createBitmap(var0, 0, 0, var0.getWidth(), var0.getHeight(), var4, true);
      }
   }

   public static void saveBmpToAlbum(Context var0, XPopupImageLoader var1, Object var2) {
      Executors.newSingleThreadExecutor()
         .execute(
            new Runnable(var1, var0, var2) {
               final Context val$context;
               final XPopupImageLoader val$imageLoader;
               final Object val$uri;

               {
                  this.val$imageLoader = var1;
                  this.val$context = var2;
                  this.val$uri = var3;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  File var2 = this.val$imageLoader.getImageFile(this.val$context, this.val$uri);
                  if (var2 == null) {
                     Context var168 = this.val$context;
                     XPopupUtils.showToast(var168, var168.getString(R.string.xpopup_image_not_exist));
                  } else {
                     Exception var10000;
                     label680: {
                        File var4;
                        try {
                           var4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), this.val$context.getPackageName());
                           if (!var4.exists()) {
                              var4.mkdirs();
                           }
                        } catch (Exception var160) {
                           var10000 = var160;
                           boolean var10001 = false;
                           break label680;
                        }

                        label681: {
                           File var1;
                           label682: {
                              try {
                                 StringBuilder var3 = new StringBuilder();
                                 var3.append(System.currentTimeMillis());
                                 var3.append(".");
                                 var3.append(XPopupUtils.getImageType(var2));
                                 var1 = new File(var4, var3.toString());
                                 if (VERSION.SDK_INT < 29) {
                                    if (var1.exists()) {
                                       var1.delete();
                                    }
                                    break label682;
                                 }
                              } catch (Exception var159) {
                                 var10000 = var159;
                                 boolean var179 = false;
                                 break label680;
                              }

                              ContentValues var171;
                              label659: {
                                 try {
                                    var171 = new ContentValues();
                                    var171.put("_display_name", var1.getName());
                                    var171.put("mime_type", "image/*");
                                    if (Environment.getExternalStorageState().equals("mounted")) {
                                       var161 = Media.EXTERNAL_CONTENT_URI;
                                       break label659;
                                    }
                                 } catch (Exception var158) {
                                    var10000 = var158;
                                    boolean var180 = false;
                                    break label680;
                                 }

                                 try {
                                    var161 = Media.INTERNAL_CONTENT_URI;
                                 } catch (Exception var154) {
                                    var10000 = var154;
                                    boolean var181 = false;
                                    break label680;
                                 }
                              }

                              Uri var6;
                              try {
                                 StringBuilder var176 = new StringBuilder();
                                 var176.append(Environment.DIRECTORY_DCIM);
                                 var176.append("/");
                                 var176.append(this.val$context.getPackageName());
                                 var171.put("relative_path", var176.toString());
                                 var171.put("is_pending", 1);
                                 var6 = this.val$context.getContentResolver().insert(var161, var171);
                              } catch (Exception var153) {
                                 var10000 = var153;
                                 boolean var182 = false;
                                 break label680;
                              }

                              if (var6 == null) {
                                 try {
                                    Context var164 = this.val$context;
                                    XPopupUtils.showToast(var164, var164.getString(R.string.xpopup_saved_fail));
                                    return;
                                 } catch (Exception var139) {
                                    var10000 = var139;
                                    boolean var188 = false;
                                    break label680;
                                 }
                              }

                              try {
                                 var177 = this.val$context.getContentResolver();
                                 var162 = var177.openOutputStream(var6);
                              } catch (Exception var152) {
                                 var10000 = var152;
                                 boolean var183 = false;
                                 break label680;
                              }

                              try {
                                 FileInputStream var5 = new FileInputStream(var2);
                                 XPopupUtils.writeFileFromIS(var162, var5);
                              } catch (Throwable var151) {
                                 Throwable var172 = var151;

                                 try {
                                    throw var172;
                                 } finally {
                                    if (var162 != null) {
                                       try {
                                          var162.close();
                                       } catch (Throwable var142) {
                                          Throwable var163 = var142;

                                          label610:
                                          try {
                                             var172.addSuppressed(var163);
                                             break label610;
                                          } catch (Exception var141) {
                                             var10000 = var141;
                                             boolean var184 = false;
                                             break label680;
                                          }
                                       }
                                    }

                                    try {
                                       ;
                                    } catch (Exception var140) {
                                       var10000 = var140;
                                       boolean var185 = false;
                                       break label680;
                                    }
                                 }
                              }

                              if (var162 != null) {
                                 try {
                                    var162.close();
                                 } catch (Exception var150) {
                                    var10000 = var150;
                                    boolean var186 = false;
                                    break label680;
                                 }
                              }

                              try {
                                 var171.clear();
                                 var171.put("is_pending", 0);
                                 var177.update(var6, var171, null, null);
                                 break label681;
                              } catch (Exception var149) {
                                 var10000 = var149;
                                 boolean var187 = false;
                                 break label680;
                              }
                           }

                           FileOutputStream var173;
                           try {
                              var1.createNewFile();
                              var173 = new FileOutputStream(var1);
                           } catch (Exception var157) {
                              var10000 = var157;
                              boolean var189 = false;
                              break label680;
                           }

                           try {
                              FileInputStream var178 = new FileInputStream(var2);
                              XPopupUtils.writeFileFromIS(var173, var178);
                           } catch (Throwable var156) {
                              Throwable var169 = var156;

                              try {
                                 throw var169;
                              } finally {
                                 try {
                                    var173.close();
                                 } catch (Throwable var147) {
                                    Throwable var174 = var147;

                                    label627:
                                    try {
                                       var169.addSuppressed(var174);
                                       break label627;
                                    } catch (Exception var146) {
                                       var10000 = var146;
                                       boolean var190 = false;
                                       break label680;
                                    }
                                 }

                                 try {
                                    throw var1;
                                 } catch (Exception var144) {
                                    var10000 = var144;
                                    boolean var191 = false;
                                    break label680;
                                 }
                              }
                           }

                           try {
                              var173.close();
                              Intent var175 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                              StringBuilder var170 = new StringBuilder();
                              var170.append("file://");
                              var170.append(var1.getAbsolutePath());
                              var175.setData(Uri.parse(var170.toString()));
                              this.val$context.sendBroadcast(var175);
                           } catch (Exception var155) {
                              var10000 = var155;
                              boolean var192 = false;
                              break label680;
                           }
                        }

                        try {
                           Context var167 = this.val$context;
                           XPopupUtils.showToast(var167, var167.getString(R.string.xpopup_saved_to_gallery));
                           return;
                        } catch (Exception var148) {
                           var10000 = var148;
                           boolean var193 = false;
                        }
                     }

                     Exception var165 = var10000;
                     var165.printStackTrace();
                     Context var166 = this.val$context;
                     XPopupUtils.showToast(var166, var166.getString(R.string.xpopup_saved_fail));
                  }
               }
            }
         );
   }

   public static void setCursorDrawableColor(EditText var0, int var1) {
   }

   public static void setWidthHeight(View var0, int var1, int var2) {
      if (var1 > 0 || var2 > 0) {
         LayoutParams var3 = var0.getLayoutParams();
         if (var1 > 0) {
            var3.width = var1;
         }

         if (var2 > 0) {
            var3.height = var2;
         }

         var0.setLayoutParams(var3);
      }
   }

   private static void showToast(Context var0, String var1) {
      new Handler(Looper.getMainLooper()).post(new Runnable(var0, var1) {
         final Context val$context;
         final String val$text;

         {
            this.val$context = var1;
            this.val$text = var2;
         }

         @Override
         public void run() {
            Context var1 = this.val$context;
            if (var1 != null) {
               Toast.makeText(var1, this.val$text, 0).show();
            }
         }
      });
   }

   public static Bitmap view2Bitmap(View var0) {
      if (var0 == null) {
         return null;
      } else {
         boolean var1 = var0.isDrawingCacheEnabled();
         boolean var2 = var0.willNotCacheDrawing();
         var0.setDrawingCacheEnabled(true);
         var0.setWillNotCacheDrawing(false);
         Bitmap var3 = var0.getDrawingCache();
         if (var3 == null) {
            var0.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
            var0.layout(0, 0, var0.getMeasuredWidth(), var0.getMeasuredHeight());
            var0.buildDrawingCache();
            var3 = var0.getDrawingCache();
            if (var3 != null) {
               var3 = Bitmap.createBitmap(var3);
            } else {
               var3 = Bitmap.createBitmap(var0.getMeasuredWidth(), var0.getMeasuredHeight(), Config.ARGB_8888);
               var0.draw(new Canvas(var3));
            }
         } else {
            var3 = Bitmap.createBitmap(var3);
         }

         var0.destroyDrawingCache();
         var0.setWillNotCacheDrawing(var2);
         var0.setDrawingCacheEnabled(var1);
         return var3;
      }
   }

   private static boolean writeFileFromIS(OutputStream param0, InputStream param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 5
      // 03: aconst_null
      // 04: astore 6
      // 06: aload 6
      // 08: astore 3
      // 09: new java/io/BufferedOutputStream
      // 0c: astore 4
      // 0e: aload 6
      // 10: astore 3
      // 11: aload 4
      // 13: aload 0
      // 14: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
      // 17: sipush 8192
      // 1a: newarray 8
      // 1c: astore 0
      // 1d: aload 1
      // 1e: aload 0
      // 1f: bipush 0
      // 20: sipush 8192
      // 23: invokevirtual java/io/InputStream.read ([BII)I
      // 26: istore 2
      // 27: iload 2
      // 28: bipush -1
      // 29: if_icmpeq 37
      // 2c: aload 4
      // 2e: aload 0
      // 2f: bipush 0
      // 30: iload 2
      // 31: invokevirtual java/io/OutputStream.write ([BII)V
      // 34: goto 1d
      // 37: aload 1
      // 38: invokevirtual java/io/InputStream.close ()V
      // 3b: goto 43
      // 3e: astore 0
      // 3f: aload 0
      // 40: invokevirtual java/io/IOException.printStackTrace ()V
      // 43: aload 4
      // 45: invokevirtual java/io/OutputStream.close ()V
      // 48: goto 50
      // 4b: astore 0
      // 4c: aload 0
      // 4d: invokevirtual java/io/IOException.printStackTrace ()V
      // 50: bipush 1
      // 51: ireturn
      // 52: astore 0
      // 53: aload 4
      // 55: astore 3
      // 56: goto 91
      // 59: astore 3
      // 5a: aload 4
      // 5c: astore 0
      // 5d: aload 3
      // 5e: astore 4
      // 60: goto 6c
      // 63: astore 0
      // 64: goto 91
      // 67: astore 4
      // 69: aload 5
      // 6b: astore 0
      // 6c: aload 0
      // 6d: astore 3
      // 6e: aload 4
      // 70: invokevirtual java/io/IOException.printStackTrace ()V
      // 73: aload 1
      // 74: invokevirtual java/io/InputStream.close ()V
      // 77: goto 7f
      // 7a: astore 1
      // 7b: aload 1
      // 7c: invokevirtual java/io/IOException.printStackTrace ()V
      // 7f: aload 0
      // 80: ifnull 8f
      // 83: aload 0
      // 84: invokevirtual java/io/OutputStream.close ()V
      // 87: goto 8f
      // 8a: astore 0
      // 8b: aload 0
      // 8c: invokevirtual java/io/IOException.printStackTrace ()V
      // 8f: bipush 0
      // 90: ireturn
      // 91: aload 1
      // 92: invokevirtual java/io/InputStream.close ()V
      // 95: goto 9d
      // 98: astore 1
      // 99: aload 1
      // 9a: invokevirtual java/io/IOException.printStackTrace ()V
      // 9d: aload 3
      // 9e: ifnull ad
      // a1: aload 3
      // a2: invokevirtual java/io/OutputStream.close ()V
      // a5: goto ad
      // a8: astore 1
      // a9: aload 1
      // aa: invokevirtual java/io/IOException.printStackTrace ()V
      // ad: aload 0
      // ae: athrow
   }
}
