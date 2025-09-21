package androidx.activity;

import android.app.Activity;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.Field;

final class ImmLeaksCleaner implements LifecycleEventObserver {
   private static final int INIT_FAILED = 2;
   private static final int INIT_SUCCESS = 1;
   private static final int NOT_INITIALIAZED = 0;
   private static Field sHField;
   private static Field sNextServedViewField;
   private static int sReflectedFieldsInitialized;
   private static Field sServedViewField;
   private Activity mActivity;

   ImmLeaksCleaner(Activity var1) {
      this.mActivity = var1;
   }

   private static void initializeReflectiveFields() {
      try {
         sReflectedFieldsInitialized = 2;
         Field var0 = InputMethodManager.class.getDeclaredField("mServedView");
         sServedViewField = var0;
         var0.setAccessible(true);
         var0 = InputMethodManager.class.getDeclaredField("mNextServedView");
         sNextServedViewField = var0;
         var0.setAccessible(true);
         var0 = InputMethodManager.class.getDeclaredField("mH");
         sHField = var0;
         var0.setAccessible(true);
         sReflectedFieldsInitialized = 1;
      } catch (NoSuchFieldException var1) {
      }
   }

   @Override
   public void onStateChanged(LifecycleOwner param1, Lifecycle.Event param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 2
      // 01: getstatic androidx/lifecycle/Lifecycle$Event.ON_DESTROY Landroidx/lifecycle/Lifecycle$Event;
      // 04: if_acmpeq 08
      // 07: return
      // 08: getstatic androidx/activity/ImmLeaksCleaner.sReflectedFieldsInitialized I
      // 0b: ifne 11
      // 0e: invokestatic androidx/activity/ImmLeaksCleaner.initializeReflectiveFields ()V
      // 11: getstatic androidx/activity/ImmLeaksCleaner.sReflectedFieldsInitialized I
      // 14: bipush 1
      // 15: if_icmpne 76
      // 18: aload 0
      // 19: getfield androidx/activity/ImmLeaksCleaner.mActivity Landroid/app/Activity;
      // 1c: ldc "input_method"
      // 1e: invokevirtual android/app/Activity.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 21: checkcast android/view/inputmethod/InputMethodManager
      // 24: astore 2
      // 25: getstatic androidx/activity/ImmLeaksCleaner.sHField Ljava/lang/reflect/Field;
      // 28: aload 2
      // 29: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 2c: astore 1
      // 2d: aload 1
      // 2e: ifnonnull 32
      // 31: return
      // 32: aload 1
      // 33: monitorenter
      // 34: getstatic androidx/activity/ImmLeaksCleaner.sServedViewField Ljava/lang/reflect/Field;
      // 37: aload 2
      // 38: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3b: checkcast android/view/View
      // 3e: astore 3
      // 3f: aload 3
      // 40: ifnonnull 46
      // 43: aload 1
      // 44: monitorexit
      // 45: return
      // 46: aload 3
      // 47: invokevirtual android/view/View.isAttachedToWindow ()Z
      // 4a: ifeq 50
      // 4d: aload 1
      // 4e: monitorexit
      // 4f: return
      // 50: getstatic androidx/activity/ImmLeaksCleaner.sNextServedViewField Ljava/lang/reflect/Field;
      // 53: aload 2
      // 54: aconst_null
      // 55: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 58: aload 1
      // 59: monitorexit
      // 5a: aload 2
      // 5b: invokevirtual android/view/inputmethod/InputMethodManager.isActive ()Z
      // 5e: pop
      // 5f: goto 76
      // 62: astore 2
      // 63: aload 1
      // 64: monitorexit
      // 65: return
      // 66: astore 2
      // 67: goto 72
      // 6a: astore 2
      // 6b: aload 1
      // 6c: monitorexit
      // 6d: return
      // 6e: astore 2
      // 6f: aload 1
      // 70: monitorexit
      // 71: return
      // 72: aload 1
      // 73: monitorexit
      // 74: aload 2
      // 75: athrow
      // 76: return
      // 77: astore 1
      // 78: goto 76
   }
}
