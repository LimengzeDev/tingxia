package androidx.fragment.app.strictmode

import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics

object FragmentStrictMode private constructor() {
   @JvmStatic
   public FragmentStrictMode INSTANCE = new FragmentStrictMode();

   private const val TAG: String = "FragmentStrictMode"
   public final var defaultPolicy: androidx.fragment.app.strictmode.FragmentStrictMode.Policy = FragmentStrictMode.Policy.LAX
      internal set


   private fun getNearestPolicy(fragment: Fragment?): androidx.fragment.app.strictmode.FragmentStrictMode.Policy {
      while (var1 != null) {
         if (var1.isAdded()) {
            var var2: FragmentManager = var1.getParentFragmentManager();
            if (var2.getStrictModePolicy() != null) {
               var var3: FragmentStrictMode.Policy = var2.getStrictModePolicy();
               return var3;
            }
         }

         var1 = var1.getParentFragment();
      }

      return defaultPolicy;
   }

   private fun handlePolicyViolation(policy: androidx.fragment.app.strictmode.FragmentStrictMode.Policy, violation: Violation) {
      var var3: Fragment = var2.getFragment();
      var var4: java.lang.String = var3.getClass().getName();
      if (var1.getFlags$fragment_release().contains(FragmentStrictMode.Flag.PENALTY_LOG)) {
         Log.d("FragmentStrictMode", Intrinsics.stringPlus("Policy violation in ", var4), var2);
      }

      if (var1.getListener$fragment_release() != null) {
         this.runOnHostThread(var3, new FragmentStrictMode$$ExternalSyntheticLambda0(var1, var2));
      }

      if (var1.getFlags$fragment_release().contains(FragmentStrictMode.Flag.PENALTY_DEATH)) {
         this.runOnHostThread(var3, new FragmentStrictMode$$ExternalSyntheticLambda1(var4, var2));
      }
   }

   @JvmStatic
   fun `handlePolicyViolation$lambda-0`(var0: FragmentStrictMode.Policy, var1: Violation) {
      var0.getListener$fragment_release().onViolation(var1);
   }

   @JvmStatic
   fun `handlePolicyViolation$lambda-1`(var0: java.lang.String, var1: Violation) {
      Log.e("FragmentStrictMode", Intrinsics.stringPlus("Policy violation with PENALTY_DEATH in ", var0), var1);
      throw var1;
   }

   private fun logIfDebuggingEnabled(violation: Violation) {
      if (FragmentManager.isLoggingEnabled(3)) {
         Log.d("FragmentManager", Intrinsics.stringPlus("StrictMode violation in ", var1.getFragment().getClass().getName()), var1);
      }
   }

   @JvmStatic
   public fun onFragmentReuse(fragment: Fragment, previousFragmentId: String) {
      var var4: Violation = new FragmentReuseViolation(var0, var1);
      var var3: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var4);
      var var2: FragmentStrictMode.Policy = var3.getNearestPolicy(var0);
      if (var2.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_REUSE)
         && var3.shouldHandlePolicyViolation(var2, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var4.getClass())) {
         var3.handlePolicyViolation(var2, var4);
      }
   }

   @JvmStatic
   public fun onFragmentTagUsage(fragment: Fragment, container: ViewGroup?) {
      var var4: Violation = new FragmentTagUsageViolation(var0, var1);
      var var3: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var4);
      var var2: FragmentStrictMode.Policy = var3.getNearestPolicy(var0);
      if (var2.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE)
         && var3.shouldHandlePolicyViolation(var2, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var4.getClass())) {
         var3.handlePolicyViolation(var2, var4);
      }
   }

   @JvmStatic
   public fun onGetRetainInstanceUsage(fragment: Fragment) {
      var var3: Violation = new GetRetainInstanceUsageViolation(var0);
      var var2: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var3);
      var var1: FragmentStrictMode.Policy = var2.getNearestPolicy(var0);
      if (var1.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE)
         && var2.shouldHandlePolicyViolation(var1, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var3.getClass())) {
         var2.handlePolicyViolation(var1, var3);
      }
   }

   @JvmStatic
   public fun onGetTargetFragmentRequestCodeUsage(fragment: Fragment) {
      var var1: Violation = new GetTargetFragmentRequestCodeUsageViolation(var0);
      var var2: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var1);
      var var3: FragmentStrictMode.Policy = var2.getNearestPolicy(var0);
      if (var3.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE)
         && var2.shouldHandlePolicyViolation(var3, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var1.getClass())) {
         var2.handlePolicyViolation(var3, var1);
      }
   }

   @JvmStatic
   public fun onGetTargetFragmentUsage(fragment: Fragment) {
      var var3: Violation = new GetTargetFragmentUsageViolation(var0);
      var var2: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var3);
      var var1: FragmentStrictMode.Policy = var2.getNearestPolicy(var0);
      if (var1.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE)
         && var2.shouldHandlePolicyViolation(var1, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var3.getClass())) {
         var2.handlePolicyViolation(var1, var3);
      }
   }

   @JvmStatic
   public fun onSetRetainInstanceUsage(fragment: Fragment) {
      var var1: Violation = new SetRetainInstanceUsageViolation(var0);
      var var2: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var1);
      var var3: FragmentStrictMode.Policy = var2.getNearestPolicy(var0);
      if (var3.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE)
         && var2.shouldHandlePolicyViolation(var3, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var1.getClass())) {
         var2.handlePolicyViolation(var3, var1);
      }
   }

   @JvmStatic
   public fun onSetTargetFragmentUsage(violatingFragment: Fragment, targetFragment: Fragment, requestCode: Int) {
      var var5: Violation = new SetTargetFragmentUsageViolation(var0, var1, var2);
      var var4: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var5);
      var var3: FragmentStrictMode.Policy = var4.getNearestPolicy(var0);
      if (var3.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE)
         && var4.shouldHandlePolicyViolation(var3, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var5.getClass())) {
         var4.handlePolicyViolation(var3, var5);
      }
   }

   @JvmStatic
   public fun onSetUserVisibleHint(fragment: Fragment, isVisibleToUser: Boolean) {
      var var3: Violation = new SetUserVisibleHintViolation(var0, var1);
      var var4: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var3);
      var var2: FragmentStrictMode.Policy = var4.getNearestPolicy(var0);
      if (var2.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT)
         && var4.shouldHandlePolicyViolation(var2, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var3.getClass())) {
         var4.handlePolicyViolation(var2, var3);
      }
   }

   @JvmStatic
   public fun onWrongFragmentContainer(fragment: Fragment, container: ViewGroup) {
      var var3: Violation = new WrongFragmentContainerViolation(var0, var1);
      var var2: FragmentStrictMode = INSTANCE;
      INSTANCE.logIfDebuggingEnabled(var3);
      var var4: FragmentStrictMode.Policy = var2.getNearestPolicy(var0);
      if (var4.getFlags$fragment_release().contains(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER)
         && var2.shouldHandlePolicyViolation(var4, (Class<? extends Fragment>)var0.getClass(), (Class<? extends Violation>)var3.getClass())) {
         var2.handlePolicyViolation(var4, var3);
      }
   }

   private fun runOnHostThread(fragment: Fragment, runnable: Runnable) {
      if (var1.isAdded()) {
         var var3: Handler = var1.getParentFragmentManager().getHost().getHandler();
         if (var3.getLooper() == Looper.myLooper()) {
            var2.run();
         } else {
            var3.post(var2);
         }
      } else {
         var2.run();
      }
   }

   private fun shouldHandlePolicyViolation(
      policy: androidx.fragment.app.strictmode.FragmentStrictMode.Policy,
      fragmentClass: Class<out Fragment>,
      violationClass: Class<out Violation>
   ): Boolean {
      var var4: java.util.Set = var1.getMAllowedViolations$fragment_release().get(var2);
      if (var4 == null) {
         return true;
      } else {
         return (var3.getSuperclass() == Violation::class.java || !CollectionsKt.contains(var4, var3.getSuperclass())) && var4.contains(var3) xor true;
      }
   }

   public fun onPolicyViolation(violation: Violation) {
      this.logIfDebuggingEnabled(var1);
      var var2: Fragment = var1.getFragment();
      var var3: FragmentStrictMode.Policy = this.getNearestPolicy(var2);
      if (this.shouldHandlePolicyViolation(var3, (Class<? extends Fragment>)var2.getClass(), (Class<? extends Violation>)var1.getClass())) {
         this.handlePolicyViolation(var3, var1);
      }
   }

   internal enum class Flag {
      @JvmStatic
      DETECT_FRAGMENT_REUSE,
      @JvmStatic
      DETECT_FRAGMENT_TAG_USAGE,
      @JvmStatic
      DETECT_RETAIN_INSTANCE_USAGE,
      @JvmStatic
      DETECT_SET_USER_VISIBLE_HINT,
      @JvmStatic
      DETECT_TARGET_FRAGMENT_USAGE,
      @JvmStatic
      DETECT_WRONG_FRAGMENT_CONTAINER,
      @JvmStatic
      PENALTY_DEATH,
      @JvmStatic
      PENALTY_LOG;
      @JvmStatic
      private FragmentStrictMode.Flag[] $VALUES = $values();

   }

   fun interface OnViolationListener {
      public abstract fun onViolation(violation: Violation) {
      }
   }

   class Policy internal constructor(flags: Set<androidx.fragment.app.strictmode.FragmentStrictMode.Flag>,
      listener: androidx.fragment.app.strictmode.FragmentStrictMode.OnViolationListener?,
      allowedViolations: Map<Class<out Fragment>, MutableSet<Class<out Violation>>>
   ) {
      @JvmStatic
      public FragmentStrictMode.Policy.Companion Companion = new FragmentStrictMode.Policy.Companion(null);
      @JvmStatic
      public FragmentStrictMode.Policy LAX = new FragmentStrictMode.Policy(SetsKt.emptySet(), null, MapsKt.emptyMap());

      internal final val flags: Set<androidx.fragment.app.strictmode.FragmentStrictMode.Flag>
      internal final val listener: androidx.fragment.app.strictmode.FragmentStrictMode.OnViolationListener?
      internal final val mAllowedViolations: Map<Class<out Fragment>, Set<Class<out Violation>>>

      init {
         this.flags = var1;
         this.listener = var2;
         var var4: java.util.Map = new LinkedHashMap();

         for (Entry var5 : var3.entrySet()) {
            var4.put(var5.getKey() as Class<*>, var5.getValue() as java.util.Set);
         }

         this.mAllowedViolations = var4;
      }

      class Builder {
         private final val flags: MutableSet<androidx.fragment.app.strictmode.FragmentStrictMode.Flag> = (new LinkedHashSet()) as java.util.Set
         private final var listener: androidx.fragment.app.strictmode.FragmentStrictMode.OnViolationListener?
         private final val mAllowedViolations: MutableMap<Class<out Fragment>, MutableSet<Class<out Violation>>> = (new LinkedHashMap()) as java.util.Map


         public fun allowViolation(fragmentClass: Class<out Fragment>, violationClass: Class<out Violation>): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            var var4: java.util.Set = this.mAllowedViolations.get(var1);
            var var3: java.util.Set = var4;
            if (var4 == null) {
               var3 = new LinkedHashSet();
            }

            var3.add(var2);
            this.mAllowedViolations.put(var1, var3);
            return this;
         }

         public fun build(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy {
            if (this.listener == null && !this.flags.contains(FragmentStrictMode.Flag.PENALTY_DEATH)) {
               this.penaltyLog();
            }

            return new FragmentStrictMode.Policy(this.flags, this.listener, this.mAllowedViolations);
         }

         public fun detectFragmentReuse(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_FRAGMENT_REUSE);
            return this;
         }

         public fun detectFragmentTagUsage(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE);
            return this;
         }

         public fun detectRetainInstanceUsage(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_RETAIN_INSTANCE_USAGE);
            return this;
         }

         public fun detectSetUserVisibleHint(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_SET_USER_VISIBLE_HINT);
            return this;
         }

         public fun detectTargetFragmentUsage(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_TARGET_FRAGMENT_USAGE);
            return this;
         }

         public fun detectWrongFragmentContainer(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER);
            return this;
         }

         public fun penaltyDeath(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.PENALTY_DEATH);
            return this;
         }

         public fun penaltyListener(listener: androidx.fragment.app.strictmode.FragmentStrictMode.OnViolationListener): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.listener = var1;
            return this;
         }

         public fun penaltyLog(): androidx.fragment.app.strictmode.FragmentStrictMode.Policy.Builder {
            this.flags.add(FragmentStrictMode.Flag.PENALTY_LOG);
            return this;
         }
      }

      internal companion object Companion private constructor() {
         public final val LAX: androidx.fragment.app.strictmode.FragmentStrictMode.Policy

      }
   }
}
