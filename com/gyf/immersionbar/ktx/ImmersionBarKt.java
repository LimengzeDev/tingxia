package com.gyf.immersionbar.ktx

import android.app.Activity
import android.app.Dialog
import android.app.DialogFragment
import android.app.Fragment
import android.view.View
import androidx.fragment.app.FragmentActivity
import com.gyf.immersionbar.ImmersionBar
import java.util.Arrays
import kotlin.jvm.functions.Function1

public final val isSupportNavigationIconDark: Boolean
   public final get() {
      return ImmersionBar.isSupportNavigationIconDark();
   }

public final val isSupportStatusBarDarkFont: Boolean
   public final get() {
      return ImmersionBar.isSupportStatusBarDarkFont();
   }

public final val actionBarHeight: Int
   public final get() {
      return ImmersionBar.getActionBarHeight(var0);
   }

public final val actionBarHeight: Int
   public final get() {
      return ImmersionBar.getActionBarHeight(var0);
   }

public final val actionBarHeight: Int
   public final get() {
      return ImmersionBar.getActionBarHeight(var0);
   }

public final val checkFitsSystemWindows: Boolean
   public final get() {
      return ImmersionBar.checkFitsSystemWindows(var0);
   }

public final val hasNavigationBar: Boolean
   public final get() {
      return ImmersionBar.hasNavigationBar(var0);
   }

public final val hasNavigationBar: Boolean
   public final get() {
      return ImmersionBar.hasNavigationBar(var0);
   }

public final val hasNavigationBar: Boolean
   public final get() {
      return ImmersionBar.hasNavigationBar(var0);
   }

public final val hasNavigationBar: Boolean
   public final get() {
      return ImmersionBar.hasNavigationBar(var0);
   }

public final val hasNotchScreen: Boolean
   public final get() {
      return ImmersionBar.hasNotchScreen(var0);
   }

public final val hasNotchScreen: Boolean
   public final get() {
      return ImmersionBar.hasNotchScreen(var0);
   }

public final val hasNotchScreen: Boolean
   public final get() {
      return ImmersionBar.hasNotchScreen(var0);
   }

public final val hasNotchScreen: Boolean
   public final get() {
      return ImmersionBar.hasNotchScreen(var0);
   }

public final val isGesture: Boolean
   public final get() {
      return ImmersionBar.isGesture(var0);
   }

public final val isGesture: Boolean
   public final get() {
      return ImmersionBar.isGesture(var0);
   }

public final val isGesture: Boolean
   public final get() {
      return ImmersionBar.isGesture(var0);
   }

public final val isNavigationAtBottom: Boolean
   public final get() {
      return ImmersionBar.isNavigationAtBottom(var0);
   }

public final val isNavigationAtBottom: Boolean
   public final get() {
      return ImmersionBar.isNavigationAtBottom(var0);
   }

public final val isNavigationAtBottom: Boolean
   public final get() {
      return ImmersionBar.isNavigationAtBottom(var0);
   }

public final val navigationBarHeight: Int
   public final get() {
      return ImmersionBar.getNavigationBarHeight(var0);
   }

public final val navigationBarHeight: Int
   public final get() {
      return ImmersionBar.getNavigationBarHeight(var0);
   }

public final val navigationBarHeight: Int
   public final get() {
      return ImmersionBar.getNavigationBarHeight(var0);
   }

public final val navigationBarHeight: Int
   public final get() {
      return ImmersionBar.getNavigationBarHeight(var0);
   }

public final val navigationBarWidth: Int
   public final get() {
      return ImmersionBar.getNavigationBarWidth(var0);
   }

public final val navigationBarWidth: Int
   public final get() {
      return ImmersionBar.getNavigationBarWidth(var0);
   }

public final val navigationBarWidth: Int
   public final get() {
      return ImmersionBar.getNavigationBarWidth(var0);
   }

public final val navigationBarWidth: Int
   public final get() {
      return ImmersionBar.getNavigationBarWidth(var0);
   }

public final val notchHeight: Int
   public final get() {
      return ImmersionBar.getNotchHeight(var0);
   }

public final val notchHeight: Int
   public final get() {
      return ImmersionBar.getNotchHeight(var0);
   }

public final val notchHeight: Int
   public final get() {
      return ImmersionBar.getNotchHeight(var0);
   }

public final val statusBarHeight: Int
   public final get() {
      return ImmersionBar.getStatusBarHeight(var0);
   }

public final val statusBarHeight: Int
   public final get() {
      return ImmersionBar.getStatusBarHeight(var0);
   }

public final val statusBarHeight: Int
   public final get() {
      return ImmersionBar.getStatusBarHeight(var0);
   }

public final val statusBarHeight: Int
   public final get() {
      return ImmersionBar.getStatusBarHeight(var0);
   }

fun destroyImmersionBar(var0: Activity, var1: Dialog) {
   destroyImmersionBar$default(var0, var1, false, 2, null);
}

public fun Activity.destroyImmersionBar(dialog: Dialog, isOnly: Boolean) {
   ImmersionBar.destroy(var0, var1, var2);
}

fun destroyImmersionBar(var0: Fragment, var1: Dialog) {
   destroyImmersionBar$default(var0, var1, false, 2, null);
}

public fun Fragment.destroyImmersionBar(dialog: Dialog, isOnly: Boolean) {
   var var3: Activity = var0.getActivity();
   if (var3 != null) {
      ImmersionBar.destroy(var3, var1, var2);
   }
}

fun destroyImmersionBar(var0: androidx.fragment.app.Fragment, var1: Dialog) {
   destroyImmersionBar$default(var0, var1, false, 2, null);
}

public fun androidx.fragment.app.Fragment.destroyImmersionBar(dialog: Dialog, isOnly: Boolean) {
   var var3: FragmentActivity = var0.getActivity();
   if (var3 != null) {
      ImmersionBar.destroy(var3 as Activity, var1, var2);
   }
}

@JvmSynthetic
fun `destroyImmersionBar$default`(var0: Activity, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   destroyImmersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `destroyImmersionBar$default`(var0: Fragment, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   destroyImmersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `destroyImmersionBar$default`(var0: androidx.fragment.app.Fragment, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   destroyImmersionBar(var0, var1, var2);
}

public fun Activity.fitsStatusBarView(view: View) {
   ImmersionBar.setStatusBarView(var0, var1);
}

public fun Fragment.fitsStatusBarView(view: View) {
   ImmersionBar.setStatusBarView(var0, var1);
}

public fun androidx.fragment.app.Fragment.fitsStatusBarView(view: View) {
   ImmersionBar.setStatusBarView(var0, var1);
}

public fun Activity.fitsTitleBar(vararg view: View) {
   ImmersionBar.setTitleBar(var0, Arrays.copyOf(var1, var1.length));
}

public fun Fragment.fitsTitleBar(vararg view: View) {
   ImmersionBar.setTitleBar(var0, Arrays.copyOf(var1, var1.length));
}

public fun androidx.fragment.app.Fragment.fitsTitleBar(vararg view: View) {
   ImmersionBar.setTitleBar(var0, Arrays.copyOf(var1, var1.length));
}

public fun Activity.fitsTitleBarMarginTop(vararg view: View) {
   ImmersionBar.setTitleBarMarginTop(var0, Arrays.copyOf(var1, var1.length));
}

public fun Fragment.fitsTitleBarMarginTop(vararg view: View) {
   ImmersionBar.setTitleBarMarginTop(var0, Arrays.copyOf(var1, var1.length));
}

public fun androidx.fragment.app.Fragment.fitsTitleBarMarginTop(vararg view: View) {
   ImmersionBar.setTitleBarMarginTop(var0, Arrays.copyOf(var1, var1.length));
}

public fun Activity.hideStatusBar() {
   ImmersionBar.hideStatusBar(var0.getWindow());
}

public fun Fragment.hideStatusBar() {
   var var1: Activity = var0.getActivity();
   if (var1 != null) {
      ImmersionBar.hideStatusBar(var1.getWindow());
   }
}

public fun androidx.fragment.app.Fragment.hideStatusBar() {
   var var1: FragmentActivity = var0.getActivity();
   if (var1 != null) {
      ImmersionBar.hideStatusBar(var1.getWindow());
   }
}

fun immersionBar(var0: Activity) {
   immersionBar$default(var0, false, 1, null);
}

fun immersionBar(var0: Activity, var1: Dialog) {
   immersionBar$default(var0, var1, false, 2, null);
}

fun immersionBar(var0: Activity, var1: Dialog, var2: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, var1, false, var2, 2, null);
}

public fun Activity.immersionBar(dialog: Dialog, isOnly: Boolean) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1, var2);
   var3.init();
}

public inline fun Activity.immersionBar(dialog: Dialog, isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var4: ImmersionBar = ImmersionBar.with(var0, var1, var2);
   var3.invoke(var4);
   var4.init();
}

fun immersionBar(var0: Activity, var1: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, false, var1, 1, null);
}

public fun Activity.immersionBar(isOnly: Boolean) {
   var var2: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.init();
}

public inline fun Activity.immersionBar(isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var3);
   var3.init();
}

fun immersionBar(var0: Dialog, var1: Activity) {
   immersionBar$default(var0, var1, false, 2, null);
}

fun immersionBar(var0: Dialog, var1: Activity, var2: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, var1, false, var2, 2, null);
}

public fun Dialog.immersionBar(activity: Activity, isOnly: Boolean) {
   var var3: ImmersionBar = ImmersionBar.with(var1, var0, var2);
   var3.init();
}

public inline fun Dialog.immersionBar(activity: Activity, isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var4: ImmersionBar = ImmersionBar.with(var1, var0, var2);
   var3.invoke(var4);
   var4.init();
}

fun immersionBar(var0: DialogFragment) {
   immersionBar$default(var0, false, 1, null);
}

fun immersionBar(var0: DialogFragment, var1: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, false, var1, 1, null);
}

public fun DialogFragment.immersionBar(isOnly: Boolean) {
   var var2: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.init();
}

public inline fun DialogFragment.immersionBar(isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var3);
   var3.init();
}

fun immersionBar(var0: Fragment) {
   immersionBar$default(var0, false, 1, null);
}

fun immersionBar(var0: Fragment, var1: Dialog) {
   immersionBar$default(var0, var1, false, 2, null);
}

fun immersionBar(var0: Fragment, var1: Dialog, var2: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, var1, false, var2, 2, null);
}

public fun Fragment.immersionBar(dialog: Dialog, isOnly: Boolean) {
   var var3: Activity = var0.getActivity();
   if (var3 != null) {
      var var4: ImmersionBar = ImmersionBar.with(var3, var1, var2);
      var4.init();
   }
}

public inline fun Fragment.immersionBar(dialog: Dialog, isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var4: Activity = var0.getActivity();
   if (var4 != null) {
      var var5: ImmersionBar = ImmersionBar.with(var4, var1, var2);
      var3.invoke(var5);
      var5.init();
   }
}

fun immersionBar(var0: Fragment, var1: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, false, var1, 1, null);
}

public fun Fragment.immersionBar(isOnly: Boolean) {
   var var2: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.init();
}

public inline fun Fragment.immersionBar(isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var3);
   var3.init();
}

fun immersionBar(var0: androidx.fragment.app.DialogFragment) {
   immersionBar$default(var0, false, 1, null);
}

fun immersionBar(var0: androidx.fragment.app.DialogFragment, var1: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, false, var1, 1, null);
}

public fun androidx.fragment.app.DialogFragment.immersionBar(isOnly: Boolean) {
   var var2: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.init();
}

public inline fun androidx.fragment.app.DialogFragment.immersionBar(isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var3);
   var3.init();
}

fun immersionBar(var0: androidx.fragment.app.Fragment) {
   immersionBar$default(var0, false, 1, null);
}

fun immersionBar(var0: androidx.fragment.app.Fragment, var1: Dialog) {
   immersionBar$default(var0, var1, false, 2, null);
}

fun immersionBar(var0: androidx.fragment.app.Fragment, var1: Dialog, var2: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, var1, false, var2, 2, null);
}

public fun androidx.fragment.app.Fragment.immersionBar(dialog: Dialog, isOnly: Boolean) {
   var var3: FragmentActivity = var0.getActivity();
   if (var3 != null) {
      var var4: ImmersionBar = ImmersionBar.with(var3 as Activity, var1, var2);
      var4.init();
   }
}

public inline fun androidx.fragment.app.Fragment.immersionBar(dialog: Dialog, isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var4: FragmentActivity = var0.getActivity();
   if (var4 != null) {
      var var5: ImmersionBar = ImmersionBar.with(var4 as Activity, var1, var2);
      var3.invoke(var5);
      var5.init();
   }
}

fun immersionBar(var0: androidx.fragment.app.Fragment, var1: (ImmersionBar?) -> Unit) {
   immersionBar$default(var0, false, var1, 1, null);
}

public fun androidx.fragment.app.Fragment.immersionBar(isOnly: Boolean) {
   var var2: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.init();
}

public inline fun androidx.fragment.app.Fragment.immersionBar(isOnly: Boolean, block: (ImmersionBar) -> Unit) {
   var var3: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var3);
   var3.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: Activity, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   immersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `immersionBar$default`(var0: Activity, var1: Dialog, var2: Boolean, var3: Function1, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = false;
   }

   var var6: ImmersionBar = ImmersionBar.with(var0, var1, var2);
   var3.invoke(var6);
   var6.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: Activity, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   immersionBar(var0, var1);
}

@JvmSynthetic
fun `immersionBar$default`(var0: Activity, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var5);
   var5.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: Dialog, var1: Activity, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   immersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `immersionBar$default`(var0: Dialog, var1: Activity, var2: Boolean, var3: Function1, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = false;
   }

   var var6: ImmersionBar = ImmersionBar.with(var1, var0, var2);
   var3.invoke(var6);
   var6.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: DialogFragment, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   immersionBar(var0, var1);
}

@JvmSynthetic
fun `immersionBar$default`(var0: DialogFragment, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var5);
   var5.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: Fragment, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   immersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `immersionBar$default`(var0: Fragment, var1: Dialog, var2: Boolean, var3: Function1, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = false;
   }

   var var6: Activity = var0.getActivity();
   if (var6 != null) {
      var var7: ImmersionBar = ImmersionBar.with(var6, var1, var2);
      var3.invoke(var7);
      var7.init();
   }
}

@JvmSynthetic
fun `immersionBar$default`(var0: Fragment, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   immersionBar(var0, var1);
}

@JvmSynthetic
fun `immersionBar$default`(var0: Fragment, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var5);
   var5.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.DialogFragment, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   immersionBar(var0, var1);
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.DialogFragment, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var5);
   var5.init();
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.Fragment, var1: Dialog, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   immersionBar(var0, var1, var2);
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.Fragment, var1: Dialog, var2: Boolean, var3: Function1, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = false;
   }

   var var6: FragmentActivity = var0.getActivity();
   if (var6 != null) {
      var var7: ImmersionBar = ImmersionBar.with(var6 as Activity, var1, var2);
      var3.invoke(var7);
      var7.init();
   }
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.Fragment, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   immersionBar(var0, var1);
}

@JvmSynthetic
fun `immersionBar$default`(var0: androidx.fragment.app.Fragment, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: ImmersionBar = ImmersionBar.with(var0, var1);
   var2.invoke(var5);
   var5.init();
}

public fun Activity.setFitsSystemWindows() {
   ImmersionBar.setFitsSystemWindows(var0);
}

public fun Fragment.setFitsSystemWindows() {
   ImmersionBar.setFitsSystemWindows(var0);
}

public fun androidx.fragment.app.Fragment.setFitsSystemWindows() {
   ImmersionBar.setFitsSystemWindows(var0);
}

public fun Activity.showStatusBar() {
   ImmersionBar.showStatusBar(var0.getWindow());
}

public fun Fragment.showStatusBar() {
   var var1: Activity = var0.getActivity();
   if (var1 != null) {
      ImmersionBar.showStatusBar(var1.getWindow());
   }
}

public fun androidx.fragment.app.Fragment.showStatusBar() {
   var var1: FragmentActivity = var0.getActivity();
   if (var1 != null) {
      ImmersionBar.showStatusBar(var1.getWindow());
   }
}

