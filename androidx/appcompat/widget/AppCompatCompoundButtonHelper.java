package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

class AppCompatCompoundButtonHelper {
   private ColorStateList mButtonTintList = null;
   private Mode mButtonTintMode = null;
   private boolean mHasButtonTint = false;
   private boolean mHasButtonTintMode = false;
   private boolean mSkipNextApply;
   private final CompoundButton mView;

   AppCompatCompoundButtonHelper(CompoundButton var1) {
      this.mView = var1;
   }

   void applyButtonTint() {
      Drawable var1 = CompoundButtonCompat.getButtonDrawable(this.mView);
      if (var1 != null && (this.mHasButtonTint || this.mHasButtonTintMode)) {
         var1 = DrawableCompat.wrap(var1).mutate();
         if (this.mHasButtonTint) {
            DrawableCompat.setTintList(var1, this.mButtonTintList);
         }

         if (this.mHasButtonTintMode) {
            DrawableCompat.setTintMode(var1, this.mButtonTintMode);
         }

         if (var1.isStateful()) {
            var1.setState(this.mView.getDrawableState());
         }

         this.mView.setButtonDrawable(var1);
      }
   }

   int getCompoundPaddingLeft(int var1) {
      int var2 = var1;
      if (VERSION.SDK_INT < 17) {
         Drawable var3 = CompoundButtonCompat.getButtonDrawable(this.mView);
         var2 = var1;
         if (var3 != null) {
            var2 = var1 + var3.getIntrinsicWidth();
         }
      }

      return var2;
   }

   ColorStateList getSupportButtonTintList() {
      return this.mButtonTintList;
   }

   Mode getSupportButtonTintMode() {
      return this.mButtonTintMode;
   }

   void loadFromAttributes(AttributeSet param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // 04: invokevirtual android/widget/CompoundButton.getContext ()Landroid/content/Context;
      // 07: aload 1
      // 08: getstatic androidx/appcompat/R$styleable.CompoundButton [I
      // 0b: iload 2
      // 0c: bipush 0
      // 0d: invokestatic androidx/appcompat/widget/TintTypedArray.obtainStyledAttributes (Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/TintTypedArray;
      // 10: astore 3
      // 11: aload 0
      // 12: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // 15: astore 4
      // 17: aload 4
      // 19: aload 4
      // 1b: invokevirtual android/widget/CompoundButton.getContext ()Landroid/content/Context;
      // 1e: getstatic androidx/appcompat/R$styleable.CompoundButton [I
      // 21: aload 1
      // 22: aload 3
      // 23: invokevirtual androidx/appcompat/widget/TintTypedArray.getWrappedTypeArray ()Landroid/content/res/TypedArray;
      // 26: iload 2
      // 27: bipush 0
      // 28: invokestatic androidx/core/view/ViewCompat.saveAttributeDataForStyleable (Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V
      // 2b: aload 3
      // 2c: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonCompat I
      // 2f: invokevirtual androidx/appcompat/widget/TintTypedArray.hasValue (I)Z
      // 32: ifeq 58
      // 35: aload 3
      // 36: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonCompat I
      // 39: bipush 0
      // 3a: invokevirtual androidx/appcompat/widget/TintTypedArray.getResourceId (II)I
      // 3d: istore 2
      // 3e: iload 2
      // 3f: ifeq 58
      // 42: aload 0
      // 43: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // 46: astore 1
      // 47: aload 1
      // 48: aload 1
      // 49: invokevirtual android/widget/CompoundButton.getContext ()Landroid/content/Context;
      // 4c: iload 2
      // 4d: invokestatic androidx/appcompat/content/res/AppCompatResources.getDrawable (Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
      // 50: invokevirtual android/widget/CompoundButton.setButtonDrawable (Landroid/graphics/drawable/Drawable;)V
      // 53: bipush 1
      // 54: istore 2
      // 55: goto 5a
      // 58: bipush 0
      // 59: istore 2
      // 5a: iload 2
      // 5b: ifne 86
      // 5e: aload 3
      // 5f: getstatic androidx/appcompat/R$styleable.CompoundButton_android_button I
      // 62: invokevirtual androidx/appcompat/widget/TintTypedArray.hasValue (I)Z
      // 65: ifeq 86
      // 68: aload 3
      // 69: getstatic androidx/appcompat/R$styleable.CompoundButton_android_button I
      // 6c: bipush 0
      // 6d: invokevirtual androidx/appcompat/widget/TintTypedArray.getResourceId (II)I
      // 70: istore 2
      // 71: iload 2
      // 72: ifeq 86
      // 75: aload 0
      // 76: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // 79: astore 1
      // 7a: aload 1
      // 7b: aload 1
      // 7c: invokevirtual android/widget/CompoundButton.getContext ()Landroid/content/Context;
      // 7f: iload 2
      // 80: invokestatic androidx/appcompat/content/res/AppCompatResources.getDrawable (Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
      // 83: invokevirtual android/widget/CompoundButton.setButtonDrawable (Landroid/graphics/drawable/Drawable;)V
      // 86: aload 3
      // 87: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonTint I
      // 8a: invokevirtual androidx/appcompat/widget/TintTypedArray.hasValue (I)Z
      // 8d: ifeq 9e
      // 90: aload 0
      // 91: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // 94: aload 3
      // 95: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonTint I
      // 98: invokevirtual androidx/appcompat/widget/TintTypedArray.getColorStateList (I)Landroid/content/res/ColorStateList;
      // 9b: invokestatic androidx/core/widget/CompoundButtonCompat.setButtonTintList (Landroid/widget/CompoundButton;Landroid/content/res/ColorStateList;)V
      // 9e: aload 3
      // 9f: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonTintMode I
      // a2: invokevirtual androidx/appcompat/widget/TintTypedArray.hasValue (I)Z
      // a5: ifeq bb
      // a8: aload 0
      // a9: getfield androidx/appcompat/widget/AppCompatCompoundButtonHelper.mView Landroid/widget/CompoundButton;
      // ac: aload 3
      // ad: getstatic androidx/appcompat/R$styleable.CompoundButton_buttonTintMode I
      // b0: bipush -1
      // b1: invokevirtual androidx/appcompat/widget/TintTypedArray.getInt (II)I
      // b4: aconst_null
      // b5: invokestatic androidx/appcompat/widget/DrawableUtils.parseTintMode (ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;
      // b8: invokestatic androidx/core/widget/CompoundButtonCompat.setButtonTintMode (Landroid/widget/CompoundButton;Landroid/graphics/PorterDuff$Mode;)V
      // bb: aload 3
      // bc: invokevirtual androidx/appcompat/widget/TintTypedArray.recycle ()V
      // bf: return
      // c0: astore 1
      // c1: aload 3
      // c2: invokevirtual androidx/appcompat/widget/TintTypedArray.recycle ()V
      // c5: aload 1
      // c6: athrow
      // c7: astore 1
      // c8: goto 58
   }

   void onSetButtonDrawable() {
      if (this.mSkipNextApply) {
         this.mSkipNextApply = false;
      } else {
         this.mSkipNextApply = true;
         this.applyButtonTint();
      }
   }

   void setSupportButtonTintList(ColorStateList var1) {
      this.mButtonTintList = var1;
      this.mHasButtonTint = true;
      this.applyButtonTint();
   }

   void setSupportButtonTintMode(Mode var1) {
      this.mButtonTintMode = var1;
      this.mHasButtonTintMode = true;
      this.applyButtonTint();
   }
}
