package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Notification.Builder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

class NotificationCompatJellybean {
   static final String EXTRA_ALLOW_GENERATED_REPLIES = "android.support.allowGeneratedReplies";
   static final String EXTRA_DATA_ONLY_REMOTE_INPUTS = "android.support.dataRemoteInputs";
   private static final String KEY_ACTION_INTENT = "actionIntent";
   private static final String KEY_ALLOWED_DATA_TYPES = "allowedDataTypes";
   private static final String KEY_ALLOW_FREE_FORM_INPUT = "allowFreeFormInput";
   private static final String KEY_CHOICES = "choices";
   private static final String KEY_DATA_ONLY_REMOTE_INPUTS = "dataOnlyRemoteInputs";
   private static final String KEY_EXTRAS = "extras";
   private static final String KEY_ICON = "icon";
   private static final String KEY_LABEL = "label";
   private static final String KEY_REMOTE_INPUTS = "remoteInputs";
   private static final String KEY_RESULT_KEY = "resultKey";
   private static final String KEY_SEMANTIC_ACTION = "semanticAction";
   private static final String KEY_SHOWS_USER_INTERFACE = "showsUserInterface";
   private static final String KEY_TITLE = "title";
   public static final String TAG = "NotificationCompat";
   private static Field sActionIconField;
   private static Field sActionIntentField;
   private static Field sActionTitleField;
   private static boolean sActionsAccessFailed;
   private static Field sActionsField;
   private static final Object sActionsLock = new Object();
   private static Field sExtrasField;
   private static boolean sExtrasFieldAccessFailed;
   private static final Object sExtrasLock = new Object();

   private NotificationCompatJellybean() {
   }

   public static SparseArray<Bundle> buildActionExtrasMap(List<Bundle> var0) {
      int var2 = var0.size();
      SparseArray var3 = null;
      int var1 = 0;

      while (var1 < var2) {
         Bundle var5 = (Bundle)var0.get(var1);
         SparseArray var4 = var3;
         if (var5 != null) {
            var4 = var3;
            if (var3 == null) {
               var4 = new SparseArray();
            }

            var4.put(var1, var5);
         }

         var1++;
         var3 = var4;
      }

      return var3;
   }

   private static boolean ensureActionReflectionReadyLocked() {
      if (sActionsAccessFailed) {
         return false;
      } else {
         try {
            if (sActionsField == null) {
               Class var0 = Class.forName("android.app.Notification$Action");
               sActionIconField = var0.getDeclaredField("icon");
               sActionTitleField = var0.getDeclaredField("title");
               sActionIntentField = var0.getDeclaredField("actionIntent");
               Field var3 = Notification.class.getDeclaredField("actions");
               sActionsField = var3;
               var3.setAccessible(true);
            }
         } catch (ClassNotFoundException var1) {
            Log.e("NotificationCompat", "Unable to access notification actions", var1);
            sActionsAccessFailed = true;
         } catch (NoSuchFieldException var2) {
            Log.e("NotificationCompat", "Unable to access notification actions", var2);
            sActionsAccessFailed = true;
         }

         return sActionsAccessFailed ^ true;
      }
   }

   private static RemoteInput fromBundle(Bundle var0) {
      ArrayList var2 = var0.getStringArrayList("allowedDataTypes");
      HashSet var1 = new HashSet();
      if (var2 != null) {
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            var1.add((String)var3.next());
         }
      }

      return new RemoteInput(
         var0.getString("resultKey"),
         var0.getCharSequence("label"),
         var0.getCharSequenceArray("choices"),
         var0.getBoolean("allowFreeFormInput"),
         0,
         var0.getBundle("extras"),
         var1
      );
   }

   private static RemoteInput[] fromBundleArray(Bundle[] var0) {
      if (var0 == null) {
         return null;
      } else {
         RemoteInput[] var2 = new RemoteInput[var0.length];

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2[var1] = fromBundle(var0[var1]);
         }

         return var2;
      }
   }

   public static NotificationCompat.Action getAction(Notification param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic androidx/core/app/NotificationCompatJellybean.sActionsLock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic androidx/core/app/NotificationCompatJellybean.getActionObjectsLocked (Landroid/app/Notification;)[Ljava/lang/Object;
      // 0a: astore 3
      // 0b: aload 3
      // 0c: ifnull 6b
      // 0f: aload 3
      // 10: iload 1
      // 11: aaload
      // 12: astore 3
      // 13: aload 0
      // 14: invokestatic androidx/core/app/NotificationCompatJellybean.getExtras (Landroid/app/Notification;)Landroid/os/Bundle;
      // 17: astore 0
      // 18: aload 0
      // 19: ifnull 33
      // 1c: aload 0
      // 1d: ldc "android.support.actionExtras"
      // 1f: invokevirtual android/os/Bundle.getSparseParcelableArray (Ljava/lang/String;)Landroid/util/SparseArray;
      // 22: astore 0
      // 23: aload 0
      // 24: ifnull 33
      // 27: aload 0
      // 28: iload 1
      // 29: invokevirtual android/util/SparseArray.get (I)Ljava/lang/Object;
      // 2c: checkcast android/os/Bundle
      // 2f: astore 0
      // 30: goto 35
      // 33: aconst_null
      // 34: astore 0
      // 35: getstatic androidx/core/app/NotificationCompatJellybean.sActionIconField Ljava/lang/reflect/Field;
      // 38: aload 3
      // 39: invokevirtual java/lang/reflect/Field.getInt (Ljava/lang/Object;)I
      // 3c: getstatic androidx/core/app/NotificationCompatJellybean.sActionTitleField Ljava/lang/reflect/Field;
      // 3f: aload 3
      // 40: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 43: checkcast java/lang/CharSequence
      // 46: getstatic androidx/core/app/NotificationCompatJellybean.sActionIntentField Ljava/lang/reflect/Field;
      // 49: aload 3
      // 4a: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 4d: checkcast android/app/PendingIntent
      // 50: aload 0
      // 51: invokestatic androidx/core/app/NotificationCompatJellybean.readAction (ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Action;
      // 54: astore 0
      // 55: aload 2
      // 56: monitorexit
      // 57: aload 0
      // 58: areturn
      // 59: astore 0
      // 5a: goto 6f
      // 5d: astore 0
      // 5e: ldc "NotificationCompat"
      // 60: ldc "Unable to access notification actions"
      // 62: aload 0
      // 63: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 66: pop
      // 67: bipush 1
      // 68: putstatic androidx/core/app/NotificationCompatJellybean.sActionsAccessFailed Z
      // 6b: aload 2
      // 6c: monitorexit
      // 6d: aconst_null
      // 6e: areturn
      // 6f: aload 2
      // 70: monitorexit
      // 71: aload 0
      // 72: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getActionCount(Notification var0) {
      Object var2 = sActionsLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label135: {
         try {
            var23 = getActionObjectsLocked(var0);
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label135;
         }

         int var1;
         if (var23 != null) {
            try {
               var1 = var23.length;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var25 = false;
               break label135;
            }
         } else {
            var1 = 0;
         }

         label123:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var27 = false;
            continue;
         }
      }
   }

   static NotificationCompat.Action getActionFromBundle(Bundle var0) {
      Bundle var2 = var0.getBundle("extras");
      boolean var1;
      if (var2 != null) {
         var1 = var2.getBoolean("android.support.allowGeneratedReplies", false);
      } else {
         var1 = false;
      }

      return new NotificationCompat.Action(
         var0.getInt("icon"),
         var0.getCharSequence("title"),
         (PendingIntent)var0.getParcelable("actionIntent"),
         var0.getBundle("extras"),
         fromBundleArray(getBundleArrayFromBundle(var0, "remoteInputs")),
         fromBundleArray(getBundleArrayFromBundle(var0, "dataOnlyRemoteInputs")),
         var1,
         var0.getInt("semanticAction"),
         var0.getBoolean("showsUserInterface"),
         false
      );
   }

   private static Object[] getActionObjectsLocked(Notification param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic androidx/core/app/NotificationCompatJellybean.sActionsLock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: invokestatic androidx/core/app/NotificationCompatJellybean.ensureActionReflectionReadyLocked ()Z
      // 09: ifne 10
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: aconst_null
      // 0f: areturn
      // 10: getstatic androidx/core/app/NotificationCompatJellybean.sActionsField Ljava/lang/reflect/Field;
      // 13: aload 0
      // 14: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 17: checkcast [Ljava/lang/Object;
      // 1a: astore 0
      // 1b: aload 1
      // 1c: monitorexit
      // 1d: aload 0
      // 1e: areturn
      // 1f: astore 0
      // 20: ldc "NotificationCompat"
      // 22: ldc "Unable to access notification actions"
      // 24: aload 0
      // 25: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 28: pop
      // 29: bipush 1
      // 2a: putstatic androidx/core/app/NotificationCompatJellybean.sActionsAccessFailed Z
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: aconst_null
      // 30: areturn
      // 31: astore 0
      // 32: aload 1
      // 33: monitorexit
      // 34: aload 0
      // 35: athrow
   }

   private static Bundle[] getBundleArrayFromBundle(Bundle var0, String var1) {
      Parcelable[] var2 = var0.getParcelableArray(var1);
      if (!(var2 instanceof Bundle[]) && var2 != null) {
         Bundle[] var3 = Arrays.copyOf(var2, var2.length, Bundle[].class);
         var0.putParcelableArray(var1, var3);
         return var3;
      } else {
         return (Bundle[])var2;
      }
   }

   static Bundle getBundleForAction(NotificationCompat.Action var0) {
      Bundle var3 = new Bundle();
      IconCompat var2 = var0.getIconCompat();
      int var1;
      if (var2 != null) {
         var1 = var2.getResId();
      } else {
         var1 = 0;
      }

      var3.putInt("icon", var1);
      var3.putCharSequence("title", var0.getTitle());
      var3.putParcelable("actionIntent", var0.getActionIntent());
      Bundle var4;
      if (var0.getExtras() != null) {
         var4 = new Bundle(var0.getExtras());
      } else {
         var4 = new Bundle();
      }

      var4.putBoolean("android.support.allowGeneratedReplies", var0.getAllowGeneratedReplies());
      var3.putBundle("extras", var4);
      var3.putParcelableArray("remoteInputs", toBundleArray(var0.getRemoteInputs()));
      var3.putBoolean("showsUserInterface", var0.getShowsUserInterface());
      var3.putInt("semanticAction", var0.getSemanticAction());
      return var3;
   }

   public static Bundle getExtras(Notification param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic androidx/core/app/NotificationCompatJellybean.sExtrasLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: getstatic androidx/core/app/NotificationCompatJellybean.sExtrasFieldAccessFailed Z
      // 09: ifeq 10
      // 0c: aload 3
      // 0d: monitorexit
      // 0e: aconst_null
      // 0f: areturn
      // 10: getstatic androidx/core/app/NotificationCompatJellybean.sExtrasField Ljava/lang/reflect/Field;
      // 13: ifnonnull 44
      // 16: ldc android/app/Notification
      // 18: ldc "extras"
      // 1a: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 1d: astore 1
      // 1e: ldc android/os/Bundle
      // 20: aload 1
      // 21: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 24: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 27: ifne 3b
      // 2a: ldc "NotificationCompat"
      // 2c: ldc_w "Notification.extras field is not of type Bundle"
      // 2f: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 32: pop
      // 33: bipush 1
      // 34: putstatic androidx/core/app/NotificationCompatJellybean.sExtrasFieldAccessFailed Z
      // 37: aload 3
      // 38: monitorexit
      // 39: aconst_null
      // 3a: areturn
      // 3b: aload 1
      // 3c: bipush 1
      // 3d: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 40: aload 1
      // 41: putstatic androidx/core/app/NotificationCompatJellybean.sExtrasField Ljava/lang/reflect/Field;
      // 44: getstatic androidx/core/app/NotificationCompatJellybean.sExtrasField Ljava/lang/reflect/Field;
      // 47: aload 0
      // 48: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 4b: checkcast android/os/Bundle
      // 4e: astore 2
      // 4f: aload 2
      // 50: astore 1
      // 51: aload 2
      // 52: ifnonnull 65
      // 55: new android/os/Bundle
      // 58: astore 1
      // 59: aload 1
      // 5a: invokespecial android/os/Bundle.<init> ()V
      // 5d: getstatic androidx/core/app/NotificationCompatJellybean.sExtrasField Ljava/lang/reflect/Field;
      // 60: aload 0
      // 61: aload 1
      // 62: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 65: aload 3
      // 66: monitorexit
      // 67: aload 1
      // 68: areturn
      // 69: astore 0
      // 6a: ldc "NotificationCompat"
      // 6c: ldc_w "Unable to access notification extras"
      // 6f: aload 0
      // 70: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 73: pop
      // 74: goto 82
      // 77: astore 0
      // 78: ldc "NotificationCompat"
      // 7a: ldc_w "Unable to access notification extras"
      // 7d: aload 0
      // 7e: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 81: pop
      // 82: bipush 1
      // 83: putstatic androidx/core/app/NotificationCompatJellybean.sExtrasFieldAccessFailed Z
      // 86: aload 3
      // 87: monitorexit
      // 88: aconst_null
      // 89: areturn
      // 8a: astore 0
      // 8b: aload 3
      // 8c: monitorexit
      // 8d: aload 0
      // 8e: athrow
   }

   public static NotificationCompat.Action readAction(int var0, CharSequence var1, PendingIntent var2, Bundle var3) {
      boolean var4;
      RemoteInput[] var5;
      RemoteInput[] var6;
      if (var3 != null) {
         var5 = fromBundleArray(getBundleArrayFromBundle(var3, "android.support.remoteInputs"));
         var6 = fromBundleArray(getBundleArrayFromBundle(var3, "android.support.dataRemoteInputs"));
         var4 = var3.getBoolean("android.support.allowGeneratedReplies");
      } else {
         var5 = null;
         var6 = null;
         var4 = false;
      }

      return new NotificationCompat.Action(var0, var1, var2, var3, var5, var6, var4, 0, true, false);
   }

   private static Bundle toBundle(RemoteInput var0) {
      Bundle var1 = new Bundle();
      var1.putString("resultKey", var0.getResultKey());
      var1.putCharSequence("label", var0.getLabel());
      var1.putCharSequenceArray("choices", var0.getChoices());
      var1.putBoolean("allowFreeFormInput", var0.getAllowFreeFormInput());
      var1.putBundle("extras", var0.getExtras());
      Set var2 = var0.getAllowedDataTypes();
      if (var2 != null && !var2.isEmpty()) {
         ArrayList var3 = new ArrayList(var2.size());
         Iterator var4 = var2.iterator();

         while (var4.hasNext()) {
            var3.add((String)var4.next());
         }

         var1.putStringArrayList("allowedDataTypes", var3);
      }

      return var1;
   }

   private static Bundle[] toBundleArray(RemoteInput[] var0) {
      if (var0 == null) {
         return null;
      } else {
         Bundle[] var2 = new Bundle[var0.length];

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2[var1] = toBundle(var0[var1]);
         }

         return var2;
      }
   }

   public static Bundle writeActionAndGetExtras(Builder var0, NotificationCompat.Action var1) {
      IconCompat var3 = var1.getIconCompat();
      int var2;
      if (var3 != null) {
         var2 = var3.getResId();
      } else {
         var2 = 0;
      }

      var0.addAction(var2, var1.getTitle(), var1.getActionIntent());
      Bundle var4 = new Bundle(var1.getExtras());
      if (var1.getRemoteInputs() != null) {
         var4.putParcelableArray("android.support.remoteInputs", toBundleArray(var1.getRemoteInputs()));
      }

      if (var1.getDataOnlyRemoteInputs() != null) {
         var4.putParcelableArray("android.support.dataRemoteInputs", toBundleArray(var1.getDataOnlyRemoteInputs()));
      }

      var4.putBoolean("android.support.allowGeneratedReplies", var1.getAllowGeneratedReplies());
      return var4;
   }
}
