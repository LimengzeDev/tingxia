package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.Window;
import android.view.ViewGroup.LayoutParams;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.collection.ArraySet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;

public abstract class AppCompatDelegate {
   static final boolean DEBUG = false;
   public static final int FEATURE_ACTION_MODE_OVERLAY = 10;
   public static final int FEATURE_SUPPORT_ACTION_BAR = 108;
   public static final int FEATURE_SUPPORT_ACTION_BAR_OVERLAY = 109;
   @Deprecated
   public static final int MODE_NIGHT_AUTO = 0;
   public static final int MODE_NIGHT_AUTO_BATTERY = 3;
   @Deprecated
   public static final int MODE_NIGHT_AUTO_TIME = 0;
   public static final int MODE_NIGHT_FOLLOW_SYSTEM = -1;
   public static final int MODE_NIGHT_NO = 1;
   public static final int MODE_NIGHT_UNSPECIFIED = -100;
   public static final int MODE_NIGHT_YES = 2;
   static final String TAG = "AppCompatDelegate";
   private static final ArraySet<WeakReference<AppCompatDelegate>> sActivityDelegates = new ArraySet<>();
   private static final Object sActivityDelegatesLock = new Object();
   private static int sDefaultNightMode;

   AppCompatDelegate() {
   }

   static void addActiveDelegate(AppCompatDelegate param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic androidx/appcompat/app/AppCompatDelegate.sActivityDelegatesLock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic androidx/appcompat/app/AppCompatDelegate.removeDelegateFromActives (Landroidx/appcompat/app/AppCompatDelegate;)V
      // 0a: getstatic androidx/appcompat/app/AppCompatDelegate.sActivityDelegates Landroidx/collection/ArraySet;
      // 0d: astore 3
      // 0e: new java/lang/ref/WeakReference
      // 11: astore 2
      // 12: aload 2
      // 13: aload 0
      // 14: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 17: aload 3
      // 18: aload 2
      // 19: invokevirtual androidx/collection/ArraySet.add (Ljava/lang/Object;)Z
      // 1c: pop
      // 1d: aload 1
      // 1e: monitorexit
      // 1f: return
      // 20: astore 0
      // 21: aload 1
      // 22: monitorexit
      // 23: aload 0
      // 24: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void applyDayNightToActiveDelegates() {
      Object var0 = sActivityDelegatesLock;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label197: {
         Iterator var1;
         try {
            var1 = sActivityDelegates.iterator();
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var10001 = false;
            break label197;
         }

         while (true) {
            AppCompatDelegate var2;
            try {
               if (!var1.hasNext()) {
                  break;
               }

               var2 = (AppCompatDelegate)((WeakReference)var1.next()).get();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var34 = false;
               break label197;
            }

            if (var2 != null) {
               try {
                  var2.applyDayNight();
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var35 = false;
                  break label197;
               }
            }
         }

         label179:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var36 = false;
            break label179;
         }
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var37 = false;
            continue;
         }
      }
   }

   public static AppCompatDelegate create(Activity var0, AppCompatCallback var1) {
      return new AppCompatDelegateImpl(var0, var1);
   }

   public static AppCompatDelegate create(Dialog var0, AppCompatCallback var1) {
      return new AppCompatDelegateImpl(var0, var1);
   }

   public static AppCompatDelegate create(Context var0, Activity var1, AppCompatCallback var2) {
      return new AppCompatDelegateImpl(var0, var1, var2);
   }

   public static AppCompatDelegate create(Context var0, Window var1, AppCompatCallback var2) {
      return new AppCompatDelegateImpl(var0, var1, var2);
   }

   public static int getDefaultNightMode() {
      return sDefaultNightMode;
   }

   public static boolean isCompatVectorFromResourcesEnabled() {
      return VectorEnabledTintResources.isCompatVectorFromResourcesEnabled();
   }

   static void removeActivityDelegate(AppCompatDelegate param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic androidx/appcompat/app/AppCompatDelegate.sActivityDelegatesLock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic androidx/appcompat/app/AppCompatDelegate.removeDelegateFromActives (Landroidx/appcompat/app/AppCompatDelegate;)V
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 0
      // 0e: aload 1
      // 0f: monitorexit
      // 10: aload 0
      // 11: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void removeDelegateFromActives(AppCompatDelegate var0) {
      Object var1 = sActivityDelegatesLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label215: {
         Iterator var2;
         try {
            var2 = sActivityDelegates.iterator();
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label215;
         }

         while (true) {
            AppCompatDelegate var3;
            try {
               if (!var2.hasNext()) {
                  break;
               }

               var3 = (AppCompatDelegate)((WeakReference)var2.next()).get();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var35 = false;
               break label215;
            }

            if (var3 == var0 || var3 == null) {
               try {
                  var2.remove();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var36 = false;
                  break label215;
               }
            }
         }

         label195:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var37 = false;
            break label195;
         }
      }

      while (true) {
         Throwable var34 = var10000;

         try {
            // $VF: monitorexit
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var38 = false;
            continue;
         }
      }
   }

   public static void setCompatVectorFromResourcesEnabled(boolean var0) {
      VectorEnabledTintResources.setCompatVectorFromResourcesEnabled(var0);
   }

   public static void setDefaultNightMode(int var0) {
      if (var0 != -1 && var0 != 0 && var0 != 1 && var0 != 2 && var0 != 3) {
         Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
      } else if (sDefaultNightMode != var0) {
         sDefaultNightMode = var0;
         applyDayNightToActiveDelegates();
      }
   }

   public abstract void addContentView(View var1, LayoutParams var2);

   public abstract boolean applyDayNight();

   @Deprecated
   public void attachBaseContext(Context var1) {
   }

   public Context attachBaseContext2(Context var1) {
      this.attachBaseContext(var1);
      return var1;
   }

   public abstract View createView(View var1, String var2, Context var3, AttributeSet var4);

   public abstract <T extends View> T findViewById(int var1);

   public abstract ActionBarDrawerToggle.Delegate getDrawerToggleDelegate();

   public int getLocalNightMode() {
      return -100;
   }

   public abstract MenuInflater getMenuInflater();

   public abstract ActionBar getSupportActionBar();

   public abstract boolean hasWindowFeature(int var1);

   public abstract void installViewFactory();

   public abstract void invalidateOptionsMenu();

   public abstract boolean isHandleNativeActionModesEnabled();

   public abstract void onConfigurationChanged(Configuration var1);

   public abstract void onCreate(Bundle var1);

   public abstract void onDestroy();

   public abstract void onPostCreate(Bundle var1);

   public abstract void onPostResume();

   public abstract void onSaveInstanceState(Bundle var1);

   public abstract void onStart();

   public abstract void onStop();

   public abstract boolean requestWindowFeature(int var1);

   public abstract void setContentView(int var1);

   public abstract void setContentView(View var1);

   public abstract void setContentView(View var1, LayoutParams var2);

   public abstract void setHandleNativeActionModesEnabled(boolean var1);

   public abstract void setLocalNightMode(int var1);

   public abstract void setSupportActionBar(Toolbar var1);

   public void setTheme(int var1) {
   }

   public abstract void setTitle(CharSequence var1);

   public abstract ActionMode startSupportActionMode(ActionMode.Callback var1);

   @Retention(RetentionPolicy.SOURCE)
   public @interface NightMode {
   }
}
