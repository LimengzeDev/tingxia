package com.listendown.music.ext

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import okhttp3.FormBody

public final val dp: Int
   public final get() {
   }

@JvmSynthetic
fun `$r8$lambda$B4qQJGApgoTKTn3RXFQQHwmE7Bk`(var0: AppCompatImageView, var1: ValueAnimator) {
   setSizeAnimated$lambda-3$lambda-1(var0, var1);
}

@JvmSynthetic
fun `$r8$lambda$BjRXVmgljGZd_P1ydDK4tSVjUhQ`(var0: AppCompatImageView, var1: ValueAnimator) {
   setSizeAnimated$lambda-3$lambda-2(var0, var1);
}

@JvmSynthetic
fun `$r8$lambda$HZFLYSSv6maJOny307-qGfndPKA`(var0: View, var1: ValueAnimator) {
   animateHeightSequentially$lambda-5$lambda-4(var0, var1);
}

@JvmSynthetic
fun `$r8$lambda$Qz_6N_aAwmz7WvtSKuZ7NdI3vQs`(var0: View, var1: ValueAnimator) {
   smoothTransitionHeight$lambda-11$lambda-10(var0, var1);
}

@JvmSynthetic
fun `$r8$lambda$ZsjWS0bOjrBICi-sX4qDxu_94ao`(var0: View, var1: ValueAnimator) {
   animateHeight$lambda-9(var0, var1);
}

@JvmSynthetic
fun `$r8$lambda$aA-fxY2zqVobJvDDOc23qDI5RSM`(var0: AppCompatImageView, var1: Int, var2: Int, var3: Long) {
   setSizeAnimated$lambda-3(var0, var1, var2, var3);
}

@JvmSynthetic
fun `$r8$lambda$xyiaQvm8lJig2LXaf7hOb4d3Nxs`(var0: View, var1: ValueAnimator) {
   animateHeightWithOthers$lambda-7$lambda-6(var0, var1);
}

public fun View.animateHeight(newHeight: Int, duration: Long) {
}

@JvmSynthetic
fun `animateHeight$default`(var0: View, var1: Int, var2: Long, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = 300L;
   }

   animateHeight(var0, var1, var2);
}

fun `animateHeight$lambda-9`(var0: View, var1: ValueAnimator)

public fun View.animateHeightSequentially(newHeight: Int, onCompletion: () -> Unit) {
}

fun `animateHeightSequentially$lambda-5$lambda-4`(var0: View, var1: ValueAnimator)

public fun View.animateHeightWithOthers(newHeight: Int, otherAnimations: AnimatorSet, duration: Long) {
}

@JvmSynthetic
fun `animateHeightWithOthers$default`(var0: View, var1: Int, var2: AnimatorSet, var3: Long, var5: Int, var6: Any) {
   if ((var5 and 4) != 0) {
      var3 = 300L;
   }

   animateHeightWithOthers(var0, var1, var2, var3);
}

fun `animateHeightWithOthers$lambda-7$lambda-6`(var0: View, var1: ValueAnimator)

public fun View.createVisibilityAnimator(visibility: Int): ObjectAnimator {
}

public fun Int.dpToPx(context: Context): Int {
}

public fun Int.formatTime(): String {
}

public fun View.hideKeyboard() {
}

public fun Double.roundTo2DecimalPlaces(): Double {
}

public fun Double.roundTo5DecimalPlaces(): Double {
}

public fun Double.roundToEffectiveDecimalPlaces(): Double {
}

public fun String.sanitizeFileName(): String {
}

public fun saveImageIfIsPhotoFromPath(context: Context, string: String): Boolean {
}

public fun String.saveImageIfIsPhotoFromPath(context: Context): Boolean {
}

public fun View.setHeight(newHeight: Int) {
}

public fun TextView.setHtmlText(htmlText: String) {
}

public fun FrameLayout.setPaddingTop(paddingTop: Int) {
}

public fun LinearLayout.setPaddingTop(paddingTop: Int) {
}

public fun AppCompatImageView.setSize(width: Int, height: Int) {
}

public fun AppCompatImageView.setSizeAnimated(newWidth: Int, newHeight: Int, duration: Long) {
}

@JvmSynthetic
fun `setSizeAnimated$default`(var0: AppCompatImageView, var1: Int, var2: Int, var3: Long, var5: Int, var6: Any) {
   if ((var5 and 4) != 0) {
      var3 = 300L;
   }

   setSizeAnimated(var0, var1, var2, var3);
}

fun `setSizeAnimated$lambda-3`(var0: AppCompatImageView, var1: Int, var2: Int, var3: Long)

fun `setSizeAnimated$lambda-3$lambda-1`(var0: AppCompatImageView, var1: ValueAnimator)

fun `setSizeAnimated$lambda-3$lambda-2`(var0: AppCompatImageView, var1: ValueAnimator)

public fun TextView.setUnderlinedText(htmlText: String) {
}

public fun View.showKeyboard() {
}

public fun View.smoothTransitionHeight(newHeight: Int, duration: Long) {
}

@JvmSynthetic
fun `smoothTransitionHeight$default`(var0: View, var1: Int, var2: Long, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = 300L;
   }

   smoothTransitionHeight(var0, var1, var2);
}

fun `smoothTransitionHeight$lambda-11$lambda-10`(var0: View, var1: ValueAnimator)

public fun String?.strLen(): Int {
}

public fun FormBody.toJson(): String {
}

public fun View.toggleSoftInput() {
}

