package androidx.appcompat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.View.BaseSavedState;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;

public class AppCompatSpinner extends Spinner implements TintableBackgroundView {
   private static final int[] ATTRS_ANDROID_SPINNERMODE = new int[]{16843505};
   private static final int MAX_ITEMS_MEASURED = 15;
   private static final int MODE_DIALOG = 0;
   private static final int MODE_DROPDOWN = 1;
   private static final int MODE_THEME = -1;
   private static final String TAG = "AppCompatSpinner";
   private final AppCompatBackgroundHelper mBackgroundTintHelper;
   int mDropDownWidth;
   private ForwardingListener mForwardingListener;
   private AppCompatSpinner.SpinnerPopup mPopup;
   private final Context mPopupContext;
   private final boolean mPopupSet;
   private SpinnerAdapter mTempAdapter;
   final Rect mTempRect;

   public AppCompatSpinner(Context var1) {
      this(var1, null);
   }

   public AppCompatSpinner(Context var1, int var2) {
      this(var1, null, R.attr.spinnerStyle, var2);
   }

   public AppCompatSpinner(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.spinnerStyle);
   }

   public AppCompatSpinner(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, -1);
   }

   public AppCompatSpinner(Context var1, AttributeSet var2, int var3, int var4) {
      this(var1, var2, var3, var4, null);
   }

   public AppCompatSpinner(Context param1, AttributeSet param2, int param3, int param4, Theme param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: aload 2
      // 003: iload 3
      // 004: invokespecial android/widget/Spinner.<init> (Landroid/content/Context;Landroid/util/AttributeSet;I)V
      // 007: aload 0
      // 008: new android/graphics/Rect
      // 00b: dup
      // 00c: invokespecial android/graphics/Rect.<init> ()V
      // 00f: putfield androidx/appcompat/widget/AppCompatSpinner.mTempRect Landroid/graphics/Rect;
      // 012: aload 0
      // 013: aload 0
      // 014: invokevirtual androidx/appcompat/widget/AppCompatSpinner.getContext ()Landroid/content/Context;
      // 017: invokestatic androidx/appcompat/widget/ThemeUtils.checkAppCompatTheme (Landroid/view/View;Landroid/content/Context;)V
      // 01a: aload 1
      // 01b: aload 2
      // 01c: getstatic androidx/appcompat/R$styleable.Spinner [I
      // 01f: iload 3
      // 020: bipush 0
      // 021: invokestatic androidx/appcompat/widget/TintTypedArray.obtainStyledAttributes (Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/TintTypedArray;
      // 024: astore 10
      // 026: aload 0
      // 027: new androidx/appcompat/widget/AppCompatBackgroundHelper
      // 02a: dup
      // 02b: aload 0
      // 02c: invokespecial androidx/appcompat/widget/AppCompatBackgroundHelper.<init> (Landroid/view/View;)V
      // 02f: putfield androidx/appcompat/widget/AppCompatSpinner.mBackgroundTintHelper Landroidx/appcompat/widget/AppCompatBackgroundHelper;
      // 032: aload 5
      // 034: ifnull 048
      // 037: aload 0
      // 038: new androidx/appcompat/view/ContextThemeWrapper
      // 03b: dup
      // 03c: aload 1
      // 03d: aload 5
      // 03f: invokespecial androidx/appcompat/view/ContextThemeWrapper.<init> (Landroid/content/Context;Landroid/content/res/Resources$Theme;)V
      // 042: putfield androidx/appcompat/widget/AppCompatSpinner.mPopupContext Landroid/content/Context;
      // 045: goto 06e
      // 048: aload 10
      // 04a: getstatic androidx/appcompat/R$styleable.Spinner_popupTheme I
      // 04d: bipush 0
      // 04e: invokevirtual androidx/appcompat/widget/TintTypedArray.getResourceId (II)I
      // 051: istore 6
      // 053: iload 6
      // 055: ifeq 069
      // 058: aload 0
      // 059: new androidx/appcompat/view/ContextThemeWrapper
      // 05c: dup
      // 05d: aload 1
      // 05e: iload 6
      // 060: invokespecial androidx/appcompat/view/ContextThemeWrapper.<init> (Landroid/content/Context;I)V
      // 063: putfield androidx/appcompat/widget/AppCompatSpinner.mPopupContext Landroid/content/Context;
      // 066: goto 06e
      // 069: aload 0
      // 06a: aload 1
      // 06b: putfield androidx/appcompat/widget/AppCompatSpinner.mPopupContext Landroid/content/Context;
      // 06e: aconst_null
      // 06f: astore 8
      // 071: iload 4
      // 073: istore 7
      // 075: iload 4
      // 077: bipush -1
      // 078: if_icmpne 0f3
      // 07b: aload 1
      // 07c: aload 2
      // 07d: getstatic androidx/appcompat/widget/AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE [I
      // 080: iload 3
      // 081: bipush 0
      // 082: invokevirtual android/content/Context.obtainStyledAttributes (Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;
      // 085: astore 5
      // 087: iload 4
      // 089: istore 6
      // 08b: aload 5
      // 08d: astore 8
      // 08f: aload 5
      // 091: bipush 0
      // 092: invokevirtual android/content/res/TypedArray.hasValue (I)Z
      // 095: ifeq 0a5
      // 098: aload 5
      // 09a: astore 8
      // 09c: aload 5
      // 09e: bipush 0
      // 09f: bipush 0
      // 0a0: invokevirtual android/content/res/TypedArray.getInt (II)I
      // 0a3: istore 6
      // 0a5: iload 6
      // 0a7: istore 7
      // 0a9: aload 5
      // 0ab: ifnull 0f3
      // 0ae: iload 6
      // 0b0: istore 4
      // 0b2: aload 5
      // 0b4: invokevirtual android/content/res/TypedArray.recycle ()V
      // 0b7: iload 4
      // 0b9: istore 7
      // 0bb: goto 0f3
      // 0be: astore 9
      // 0c0: goto 0cc
      // 0c3: astore 1
      // 0c4: goto 0e7
      // 0c7: astore 9
      // 0c9: aconst_null
      // 0ca: astore 5
      // 0cc: aload 5
      // 0ce: astore 8
      // 0d0: ldc "AppCompatSpinner"
      // 0d2: ldc "Could not read android:spinnerMode"
      // 0d4: aload 9
      // 0d6: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0d9: pop
      // 0da: iload 4
      // 0dc: istore 7
      // 0de: aload 5
      // 0e0: ifnull 0f3
      // 0e3: goto 0b2
      // 0e6: astore 1
      // 0e7: aload 8
      // 0e9: ifnull 0f1
      // 0ec: aload 8
      // 0ee: invokevirtual android/content/res/TypedArray.recycle ()V
      // 0f1: aload 1
      // 0f2: athrow
      // 0f3: iload 7
      // 0f5: ifeq 165
      // 0f8: iload 7
      // 0fa: bipush 1
      // 0fb: if_icmpeq 101
      // 0fe: goto 184
      // 101: new androidx/appcompat/widget/AppCompatSpinner$DropdownPopup
      // 104: dup
      // 105: aload 0
      // 106: aload 0
      // 107: getfield androidx/appcompat/widget/AppCompatSpinner.mPopupContext Landroid/content/Context;
      // 10a: aload 2
      // 10b: iload 3
      // 10c: invokespecial androidx/appcompat/widget/AppCompatSpinner$DropdownPopup.<init> (Landroidx/appcompat/widget/AppCompatSpinner;Landroid/content/Context;Landroid/util/AttributeSet;I)V
      // 10f: astore 5
      // 111: aload 0
      // 112: getfield androidx/appcompat/widget/AppCompatSpinner.mPopupContext Landroid/content/Context;
      // 115: aload 2
      // 116: getstatic androidx/appcompat/R$styleable.Spinner [I
      // 119: iload 3
      // 11a: bipush 0
      // 11b: invokestatic androidx/appcompat/widget/TintTypedArray.obtainStyledAttributes (Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/TintTypedArray;
      // 11e: astore 8
      // 120: aload 0
      // 121: aload 8
      // 123: getstatic androidx/appcompat/R$styleable.Spinner_android_dropDownWidth I
      // 126: bipush -2
      // 128: invokevirtual androidx/appcompat/widget/TintTypedArray.getLayoutDimension (II)I
      // 12b: putfield androidx/appcompat/widget/AppCompatSpinner.mDropDownWidth I
      // 12e: aload 5
      // 130: aload 8
      // 132: getstatic androidx/appcompat/R$styleable.Spinner_android_popupBackground I
      // 135: invokevirtual androidx/appcompat/widget/TintTypedArray.getDrawable (I)Landroid/graphics/drawable/Drawable;
      // 138: invokevirtual androidx/appcompat/widget/AppCompatSpinner$DropdownPopup.setBackgroundDrawable (Landroid/graphics/drawable/Drawable;)V
      // 13b: aload 5
      // 13d: aload 10
      // 13f: getstatic androidx/appcompat/R$styleable.Spinner_android_prompt I
      // 142: invokevirtual androidx/appcompat/widget/TintTypedArray.getString (I)Ljava/lang/String;
      // 145: invokevirtual androidx/appcompat/widget/AppCompatSpinner$DropdownPopup.setPromptText (Ljava/lang/CharSequence;)V
      // 148: aload 8
      // 14a: invokevirtual androidx/appcompat/widget/TintTypedArray.recycle ()V
      // 14d: aload 0
      // 14e: aload 5
      // 150: putfield androidx/appcompat/widget/AppCompatSpinner.mPopup Landroidx/appcompat/widget/AppCompatSpinner$SpinnerPopup;
      // 153: aload 0
      // 154: new androidx/appcompat/widget/AppCompatSpinner$1
      // 157: dup
      // 158: aload 0
      // 159: aload 0
      // 15a: aload 5
      // 15c: invokespecial androidx/appcompat/widget/AppCompatSpinner$1.<init> (Landroidx/appcompat/widget/AppCompatSpinner;Landroid/view/View;Landroidx/appcompat/widget/AppCompatSpinner$DropdownPopup;)V
      // 15f: putfield androidx/appcompat/widget/AppCompatSpinner.mForwardingListener Landroidx/appcompat/widget/ForwardingListener;
      // 162: goto 184
      // 165: new androidx/appcompat/widget/AppCompatSpinner$DialogPopup
      // 168: dup
      // 169: aload 0
      // 16a: invokespecial androidx/appcompat/widget/AppCompatSpinner$DialogPopup.<init> (Landroidx/appcompat/widget/AppCompatSpinner;)V
      // 16d: astore 5
      // 16f: aload 0
      // 170: aload 5
      // 172: putfield androidx/appcompat/widget/AppCompatSpinner.mPopup Landroidx/appcompat/widget/AppCompatSpinner$SpinnerPopup;
      // 175: aload 5
      // 177: aload 10
      // 179: getstatic androidx/appcompat/R$styleable.Spinner_android_prompt I
      // 17c: invokevirtual androidx/appcompat/widget/TintTypedArray.getString (I)Ljava/lang/String;
      // 17f: invokeinterface androidx/appcompat/widget/AppCompatSpinner$SpinnerPopup.setPromptText (Ljava/lang/CharSequence;)V 2
      // 184: aload 10
      // 186: getstatic androidx/appcompat/R$styleable.Spinner_android_entries I
      // 189: invokevirtual androidx/appcompat/widget/TintTypedArray.getTextArray (I)[Ljava/lang/CharSequence;
      // 18c: astore 5
      // 18e: aload 5
      // 190: ifnull 1ac
      // 193: new android/widget/ArrayAdapter
      // 196: dup
      // 197: aload 1
      // 198: ldc 17367048
      // 19a: aload 5
      // 19c: invokespecial android/widget/ArrayAdapter.<init> (Landroid/content/Context;I[Ljava/lang/Object;)V
      // 19f: astore 1
      // 1a0: aload 1
      // 1a1: getstatic androidx/appcompat/R$layout.support_simple_spinner_dropdown_item I
      // 1a4: invokevirtual android/widget/ArrayAdapter.setDropDownViewResource (I)V
      // 1a7: aload 0
      // 1a8: aload 1
      // 1a9: invokevirtual androidx/appcompat/widget/AppCompatSpinner.setAdapter (Landroid/widget/SpinnerAdapter;)V
      // 1ac: aload 10
      // 1ae: invokevirtual androidx/appcompat/widget/TintTypedArray.recycle ()V
      // 1b1: aload 0
      // 1b2: bipush 1
      // 1b3: putfield androidx/appcompat/widget/AppCompatSpinner.mPopupSet Z
      // 1b6: aload 0
      // 1b7: getfield androidx/appcompat/widget/AppCompatSpinner.mTempAdapter Landroid/widget/SpinnerAdapter;
      // 1ba: astore 1
      // 1bb: aload 1
      // 1bc: ifnull 1c9
      // 1bf: aload 0
      // 1c0: aload 1
      // 1c1: invokevirtual androidx/appcompat/widget/AppCompatSpinner.setAdapter (Landroid/widget/SpinnerAdapter;)V
      // 1c4: aload 0
      // 1c5: aconst_null
      // 1c6: putfield androidx/appcompat/widget/AppCompatSpinner.mTempAdapter Landroid/widget/SpinnerAdapter;
      // 1c9: aload 0
      // 1ca: getfield androidx/appcompat/widget/AppCompatSpinner.mBackgroundTintHelper Landroidx/appcompat/widget/AppCompatBackgroundHelper;
      // 1cd: aload 2
      // 1ce: iload 3
      // 1cf: invokevirtual androidx/appcompat/widget/AppCompatBackgroundHelper.loadFromAttributes (Landroid/util/AttributeSet;I)V
      // 1d2: return
   }

   int compatMeasureContentWidth(SpinnerAdapter var1, Drawable var2) {
      int var6 = 0;
      if (var1 == null) {
         return 0;
      } else {
         int var9 = MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0);
         int var10 = MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0);
         int var3 = Math.max(0, this.getSelectedItemPosition());
         int var8 = Math.min(var1.getCount(), var3 + 15);
         int var4 = Math.max(0, var3 - (15 - (var8 - var3)));
         View var11 = null;
         var3 = 0;

         while (var4 < var8) {
            int var7 = var1.getItemViewType(var4);
            int var5 = var6;
            if (var7 != var6) {
               var11 = null;
               var5 = var7;
            }

            var11 = var1.getView(var4, var11, this);
            if (var11.getLayoutParams() == null) {
               var11.setLayoutParams(new LayoutParams(-2, -2));
            }

            var11.measure(var9, var10);
            var3 = Math.max(var3, var11.getMeasuredWidth());
            var4++;
            var6 = var5;
         }

         var4 = var3;
         if (var2 != null) {
            var2.getPadding(this.mTempRect);
            var4 = var3 + this.mTempRect.left + this.mTempRect.right;
         }

         return var4;
      }
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      AppCompatBackgroundHelper var1 = this.mBackgroundTintHelper;
      if (var1 != null) {
         var1.applySupportBackgroundTint();
      }
   }

   public int getDropDownHorizontalOffset() {
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      if (var1 != null) {
         return var1.getHorizontalOffset();
      } else {
         return VERSION.SDK_INT >= 16 ? super.getDropDownHorizontalOffset() : 0;
      }
   }

   public int getDropDownVerticalOffset() {
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      if (var1 != null) {
         return var1.getVerticalOffset();
      } else {
         return VERSION.SDK_INT >= 16 ? super.getDropDownVerticalOffset() : 0;
      }
   }

   public int getDropDownWidth() {
      if (this.mPopup != null) {
         return this.mDropDownWidth;
      } else {
         return VERSION.SDK_INT >= 16 ? super.getDropDownWidth() : 0;
      }
   }

   final AppCompatSpinner.SpinnerPopup getInternalPopup() {
      return this.mPopup;
   }

   public Drawable getPopupBackground() {
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      if (var1 != null) {
         return var1.getBackground();
      } else {
         return VERSION.SDK_INT >= 16 ? super.getPopupBackground() : null;
      }
   }

   public Context getPopupContext() {
      return this.mPopupContext;
   }

   public CharSequence getPrompt() {
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      CharSequence var2;
      if (var1 != null) {
         var2 = var1.getHintText();
      } else {
         var2 = super.getPrompt();
      }

      return var2;
   }

   @Override
   public ColorStateList getSupportBackgroundTintList() {
      AppCompatBackgroundHelper var1 = this.mBackgroundTintHelper;
      ColorStateList var2;
      if (var1 != null) {
         var2 = var1.getSupportBackgroundTintList();
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public Mode getSupportBackgroundTintMode() {
      AppCompatBackgroundHelper var1 = this.mBackgroundTintHelper;
      Mode var2;
      if (var1 != null) {
         var2 = var1.getSupportBackgroundTintMode();
      } else {
         var2 = null;
      }

      return var2;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      if (var1 != null && var1.isShowing()) {
         this.mPopup.dismiss();
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (this.mPopup != null && MeasureSpec.getMode(var1) == Integer.MIN_VALUE) {
         this.setMeasuredDimension(
            Math.min(Math.max(this.getMeasuredWidth(), this.compatMeasureContentWidth(this.getAdapter(), this.getBackground())), MeasureSpec.getSize(var1)),
            this.getMeasuredHeight()
         );
      }
   }

   public void onRestoreInstanceState(Parcelable var1) {
      AppCompatSpinner.SavedState var2 = (AppCompatSpinner.SavedState)var1;
      super.onRestoreInstanceState(var2.getSuperState());
      if (var2.mShowDropdown) {
         ViewTreeObserver var3 = this.getViewTreeObserver();
         if (var3 != null) {
            var3.addOnGlobalLayoutListener(new OnGlobalLayoutListener(this) {
               final AppCompatSpinner this$0;

               {
                  this.this$0 = var1;
               }

               public void onGlobalLayout() {
                  if (!this.this$0.getInternalPopup().isShowing()) {
                     this.this$0.showPopup();
                  }

                  ViewTreeObserver var1 = this.this$0.getViewTreeObserver();
                  if (var1 != null) {
                     if (VERSION.SDK_INT >= 16) {
                        var1.removeOnGlobalLayoutListener(this);
                     } else {
                        var1.removeGlobalOnLayoutListener(this);
                     }
                  }
               }
            });
         }
      }
   }

   public Parcelable onSaveInstanceState() {
      AppCompatSpinner.SavedState var2 = new AppCompatSpinner.SavedState(super.onSaveInstanceState());
      AppCompatSpinner.SpinnerPopup var3 = this.mPopup;
      boolean var1;
      if (var3 != null && var3.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.mShowDropdown = var1;
      return var2;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      ForwardingListener var2 = this.mForwardingListener;
      return var2 != null && var2.onTouch(this, var1) ? true : super.onTouchEvent(var1);
   }

   public boolean performClick() {
      AppCompatSpinner.SpinnerPopup var1 = this.mPopup;
      if (var1 != null) {
         if (!var1.isShowing()) {
            this.showPopup();
         }

         return true;
      } else {
         return super.performClick();
      }
   }

   public void setAdapter(SpinnerAdapter var1) {
      if (!this.mPopupSet) {
         this.mTempAdapter = var1;
      } else {
         super.setAdapter(var1);
         if (this.mPopup != null) {
            Context var3 = this.mPopupContext;
            Context var2 = var3;
            if (var3 == null) {
               var2 = this.getContext();
            }

            this.mPopup.setAdapter(new AppCompatSpinner.DropDownAdapter(var1, var2.getTheme()));
         }
      }
   }

   public void setBackgroundDrawable(Drawable var1) {
      super.setBackgroundDrawable(var1);
      AppCompatBackgroundHelper var2 = this.mBackgroundTintHelper;
      if (var2 != null) {
         var2.onSetBackgroundDrawable(var1);
      }
   }

   public void setBackgroundResource(int var1) {
      super.setBackgroundResource(var1);
      AppCompatBackgroundHelper var2 = this.mBackgroundTintHelper;
      if (var2 != null) {
         var2.onSetBackgroundResource(var1);
      }
   }

   public void setDropDownHorizontalOffset(int var1) {
      AppCompatSpinner.SpinnerPopup var2 = this.mPopup;
      if (var2 != null) {
         var2.setHorizontalOriginalOffset(var1);
         this.mPopup.setHorizontalOffset(var1);
      } else if (VERSION.SDK_INT >= 16) {
         super.setDropDownHorizontalOffset(var1);
      }
   }

   public void setDropDownVerticalOffset(int var1) {
      AppCompatSpinner.SpinnerPopup var2 = this.mPopup;
      if (var2 != null) {
         var2.setVerticalOffset(var1);
      } else if (VERSION.SDK_INT >= 16) {
         super.setDropDownVerticalOffset(var1);
      }
   }

   public void setDropDownWidth(int var1) {
      if (this.mPopup != null) {
         this.mDropDownWidth = var1;
      } else if (VERSION.SDK_INT >= 16) {
         super.setDropDownWidth(var1);
      }
   }

   public void setPopupBackgroundDrawable(Drawable var1) {
      AppCompatSpinner.SpinnerPopup var2 = this.mPopup;
      if (var2 != null) {
         var2.setBackgroundDrawable(var1);
      } else if (VERSION.SDK_INT >= 16) {
         super.setPopupBackgroundDrawable(var1);
      }
   }

   public void setPopupBackgroundResource(int var1) {
      this.setPopupBackgroundDrawable(AppCompatResources.getDrawable(this.getPopupContext(), var1));
   }

   public void setPrompt(CharSequence var1) {
      AppCompatSpinner.SpinnerPopup var2 = this.mPopup;
      if (var2 != null) {
         var2.setPromptText(var1);
      } else {
         super.setPrompt(var1);
      }
   }

   @Override
   public void setSupportBackgroundTintList(ColorStateList var1) {
      AppCompatBackgroundHelper var2 = this.mBackgroundTintHelper;
      if (var2 != null) {
         var2.setSupportBackgroundTintList(var1);
      }
   }

   @Override
   public void setSupportBackgroundTintMode(Mode var1) {
      AppCompatBackgroundHelper var2 = this.mBackgroundTintHelper;
      if (var2 != null) {
         var2.setSupportBackgroundTintMode(var1);
      }
   }

   void showPopup() {
      if (VERSION.SDK_INT >= 17) {
         this.mPopup.show(this.getTextDirection(), this.getTextAlignment());
      } else {
         this.mPopup.show(-1, -1);
      }
   }

   class DialogPopup implements AppCompatSpinner.SpinnerPopup, OnClickListener {
      private ListAdapter mListAdapter;
      AlertDialog mPopup;
      private CharSequence mPrompt;
      final AppCompatSpinner this$0;

      DialogPopup(AppCompatSpinner var1) {
         this.this$0 = var1;
      }

      @Override
      public void dismiss() {
         AlertDialog var1 = this.mPopup;
         if (var1 != null) {
            var1.dismiss();
            this.mPopup = null;
         }
      }

      @Override
      public Drawable getBackground() {
         return null;
      }

      @Override
      public CharSequence getHintText() {
         return this.mPrompt;
      }

      @Override
      public int getHorizontalOffset() {
         return 0;
      }

      @Override
      public int getHorizontalOriginalOffset() {
         return 0;
      }

      @Override
      public int getVerticalOffset() {
         return 0;
      }

      @Override
      public boolean isShowing() {
         AlertDialog var2 = this.mPopup;
         boolean var1;
         if (var2 != null) {
            var1 = var2.isShowing();
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onClick(DialogInterface var1, int var2) {
         this.this$0.setSelection(var2);
         if (this.this$0.getOnItemClickListener() != null) {
            this.this$0.performItemClick(null, var2, this.mListAdapter.getItemId(var2));
         }

         this.dismiss();
      }

      @Override
      public void setAdapter(ListAdapter var1) {
         this.mListAdapter = var1;
      }

      @Override
      public void setBackgroundDrawable(Drawable var1) {
         Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
      }

      @Override
      public void setHorizontalOffset(int var1) {
         Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
      }

      @Override
      public void setHorizontalOriginalOffset(int var1) {
         Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
      }

      @Override
      public void setPromptText(CharSequence var1) {
         this.mPrompt = var1;
      }

      @Override
      public void setVerticalOffset(int var1) {
         Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
      }

      @Override
      public void show(int var1, int var2) {
         if (this.mListAdapter != null) {
            AlertDialog.Builder var4 = new AlertDialog.Builder(this.this$0.getPopupContext());
            CharSequence var3 = this.mPrompt;
            if (var3 != null) {
               var4.setTitle(var3);
            }

            AlertDialog var5 = var4.setSingleChoiceItems(this.mListAdapter, this.this$0.getSelectedItemPosition(), this).create();
            this.mPopup = var5;
            ListView var6 = var5.getListView();
            if (VERSION.SDK_INT >= 17) {
               var6.setTextDirection(var1);
               var6.setTextAlignment(var2);
            }

            this.mPopup.show();
         }
      }
   }

   private static class DropDownAdapter implements ListAdapter, SpinnerAdapter {
      private SpinnerAdapter mAdapter;
      private ListAdapter mListAdapter;

      public DropDownAdapter(SpinnerAdapter var1, Theme var2) {
         this.mAdapter = var1;
         if (var1 instanceof ListAdapter) {
            this.mListAdapter = (ListAdapter)var1;
         }

         if (var2 != null) {
            if (VERSION.SDK_INT >= 23 && var1 instanceof android.widget.ThemedSpinnerAdapter) {
               android.widget.ThemedSpinnerAdapter var4 = (android.widget.ThemedSpinnerAdapter)var1;
               if (var4.getDropDownViewTheme() != var2) {
                  var4.setDropDownViewTheme(var2);
               }
            } else if (var1 instanceof ThemedSpinnerAdapter) {
               ThemedSpinnerAdapter var3 = (ThemedSpinnerAdapter)var1;
               if (var3.getDropDownViewTheme() == null) {
                  var3.setDropDownViewTheme(var2);
               }
            }
         }
      }

      public boolean areAllItemsEnabled() {
         ListAdapter var1 = this.mListAdapter;
         return var1 != null ? var1.areAllItemsEnabled() : true;
      }

      public int getCount() {
         SpinnerAdapter var2 = this.mAdapter;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.getCount();
         }

         return var1;
      }

      public View getDropDownView(int var1, View var2, ViewGroup var3) {
         SpinnerAdapter var4 = this.mAdapter;
         if (var4 == null) {
            var2 = null;
         } else {
            var2 = var4.getDropDownView(var1, var2, var3);
         }

         return var2;
      }

      public Object getItem(int var1) {
         SpinnerAdapter var2 = this.mAdapter;
         Object var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = var2.getItem(var1);
         }

         return var3;
      }

      public long getItemId(int var1) {
         SpinnerAdapter var4 = this.mAdapter;
         long var2;
         if (var4 == null) {
            var2 = -1L;
         } else {
            var2 = var4.getItemId(var1);
         }

         return var2;
      }

      public int getItemViewType(int var1) {
         return 0;
      }

      public View getView(int var1, View var2, ViewGroup var3) {
         return this.getDropDownView(var1, var2, var3);
      }

      public int getViewTypeCount() {
         return 1;
      }

      public boolean hasStableIds() {
         SpinnerAdapter var2 = this.mAdapter;
         boolean var1;
         if (var2 != null && var2.hasStableIds()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isEmpty() {
         boolean var1;
         if (this.getCount() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isEnabled(int var1) {
         ListAdapter var2 = this.mListAdapter;
         return var2 != null ? var2.isEnabled(var1) : true;
      }

      public void registerDataSetObserver(DataSetObserver var1) {
         SpinnerAdapter var2 = this.mAdapter;
         if (var2 != null) {
            var2.registerDataSetObserver(var1);
         }
      }

      public void unregisterDataSetObserver(DataSetObserver var1) {
         SpinnerAdapter var2 = this.mAdapter;
         if (var2 != null) {
            var2.unregisterDataSetObserver(var1);
         }
      }
   }

   class DropdownPopup extends ListPopupWindow implements AppCompatSpinner.SpinnerPopup {
      ListAdapter mAdapter;
      private CharSequence mHintText;
      private int mOriginalHorizontalOffset;
      private final Rect mVisibleRect;
      final AppCompatSpinner this$0;

      public DropdownPopup(AppCompatSpinner var1, Context var2, AttributeSet var3, int var4) {
         super(var2, var3, var4);
         this.this$0 = var1;
         this.mVisibleRect = new Rect();
         this.setAnchorView(var1);
         this.setModal(true);
         this.setPromptPosition(0);
         this.setOnItemClickListener(new OnItemClickListener(this, var1) {
            final AppCompatSpinner.DropdownPopup this$1;
            final AppCompatSpinner val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
               this.this$1.this$0.setSelection(var3);
               if (this.this$1.this$0.getOnItemClickListener() != null) {
                  this.this$1.this$0.performItemClick(var2, var3, this.this$1.mAdapter.getItemId(var3));
               }

               this.this$1.dismiss();
            }
         });
      }

      void computeContentWidth() {
         Drawable var8 = this.getBackground();
         int var1 = 0;
         if (var8 != null) {
            var8.getPadding(this.this$0.mTempRect);
            if (ViewUtils.isLayoutRtl(this.this$0)) {
               var1 = this.this$0.mTempRect.right;
            } else {
               var1 = -this.this$0.mTempRect.left;
            }
         } else {
            Rect var10 = this.this$0.mTempRect;
            this.this$0.mTempRect.right = 0;
            var10.left = 0;
         }

         int var7 = this.this$0.getPaddingLeft();
         int var6 = this.this$0.getPaddingRight();
         int var5 = this.this$0.getWidth();
         if (this.this$0.mDropDownWidth == -2) {
            int var4 = this.this$0.compatMeasureContentWidth((SpinnerAdapter)this.mAdapter, this.getBackground());
            int var3 = this.this$0.getContext().getResources().getDisplayMetrics().widthPixels - this.this$0.mTempRect.left - this.this$0.mTempRect.right;
            int var2 = var4;
            if (var4 > var3) {
               var2 = var3;
            }

            this.setContentWidth(Math.max(var2, var5 - var7 - var6));
         } else if (this.this$0.mDropDownWidth == -1) {
            this.setContentWidth(var5 - var7 - var6);
         } else {
            this.setContentWidth(this.this$0.mDropDownWidth);
         }

         if (ViewUtils.isLayoutRtl(this.this$0)) {
            var1 += var5 - var6 - this.getWidth() - this.getHorizontalOriginalOffset();
         } else {
            var1 += var7 + this.getHorizontalOriginalOffset();
         }

         this.setHorizontalOffset(var1);
      }

      @Override
      public CharSequence getHintText() {
         return this.mHintText;
      }

      @Override
      public int getHorizontalOriginalOffset() {
         return this.mOriginalHorizontalOffset;
      }

      boolean isVisibleToUser(View var1) {
         boolean var2;
         if (ViewCompat.isAttachedToWindow(var1) && var1.getGlobalVisibleRect(this.mVisibleRect)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public void setAdapter(ListAdapter var1) {
         super.setAdapter(var1);
         this.mAdapter = var1;
      }

      @Override
      public void setHorizontalOriginalOffset(int var1) {
         this.mOriginalHorizontalOffset = var1;
      }

      @Override
      public void setPromptText(CharSequence var1) {
         this.mHintText = var1;
      }

      @Override
      public void show(int var1, int var2) {
         boolean var3 = this.isShowing();
         this.computeContentWidth();
         this.setInputMethodMode(2);
         super.show();
         ListView var4 = this.getListView();
         var4.setChoiceMode(1);
         if (VERSION.SDK_INT >= 17) {
            var4.setTextDirection(var1);
            var4.setTextAlignment(var2);
         }

         this.setSelection(this.this$0.getSelectedItemPosition());
         if (!var3) {
            ViewTreeObserver var5 = this.this$0.getViewTreeObserver();
            if (var5 != null) {
               OnGlobalLayoutListener var6 = new OnGlobalLayoutListener(this) {
                  final AppCompatSpinner.DropdownPopup this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onGlobalLayout() {
                     AppCompatSpinner.DropdownPopup var1 = this.this$1;
                     if (!var1.isVisibleToUser(var1.this$0)) {
                        this.this$1.dismiss();
                     } else {
                        this.this$1.computeContentWidth();
                        this.this$1.show();
                     }
                  }
               };
               var5.addOnGlobalLayoutListener(var6);
               this.setOnDismissListener(new OnDismissListener(this, var6) {
                  final AppCompatSpinner.DropdownPopup this$1;
                  final OnGlobalLayoutListener val$layoutListener;

                  {
                     this.this$1 = var1;
                     this.val$layoutListener = var2;
                  }

                  public void onDismiss() {
                     ViewTreeObserver var1 = this.this$1.this$0.getViewTreeObserver();
                     if (var1 != null) {
                        var1.removeGlobalOnLayoutListener(this.val$layoutListener);
                     }
                  }
               });
            }
         }
      }
   }

   static class SavedState extends BaseSavedState {
      public static final Creator<AppCompatSpinner.SavedState> CREATOR = new Creator<AppCompatSpinner.SavedState>() {
         public AppCompatSpinner.SavedState createFromParcel(Parcel var1) {
            return new AppCompatSpinner.SavedState(var1);
         }

         public AppCompatSpinner.SavedState[] newArray(int var1) {
            return new AppCompatSpinner.SavedState[var1];
         }
      };
      boolean mShowDropdown;

      SavedState(Parcel var1) {
         super(var1);
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.mShowDropdown = var2;
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeByte((byte)this.mShowDropdown);
      }
   }

   interface SpinnerPopup {
      void dismiss();

      Drawable getBackground();

      CharSequence getHintText();

      int getHorizontalOffset();

      int getHorizontalOriginalOffset();

      int getVerticalOffset();

      boolean isShowing();

      void setAdapter(ListAdapter var1);

      void setBackgroundDrawable(Drawable var1);

      void setHorizontalOffset(int var1);

      void setHorizontalOriginalOffset(int var1);

      void setPromptText(CharSequence var1);

      void setVerticalOffset(int var1);

      void show(int var1, int var2);
   }
}
