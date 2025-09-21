package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabw;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.api.internal.zacc;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.base.zal;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class GoogleApiAvailability extends GoogleApiAvailabilityLight {
   public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
   public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   private static final Object zaa = new Object();
   private static final GoogleApiAvailability zab = new GoogleApiAvailability();
   private String zac;

   public static GoogleApiAvailability getInstance() {
      return zab;
   }

   public static final Task<Map<ApiKey<?>, String>> zai(HasApiKey<?> var0, HasApiKey<?>... var1) {
      Preconditions.checkNotNull(var0, "Requested API must not be null.");
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         Preconditions.checkNotNull(var1[var2], "Requested API must not be null.");
      }

      ArrayList var4 = new ArrayList(var1.length + 1);
      var4.add(var0);
      var4.addAll(Arrays.asList(var1));
      return GoogleApiManager.zal().zao(var4);
   }

   public Task<Void> checkApiAvailability(GoogleApi<?> var1, GoogleApi<?>... var2) {
      return zai(var1, var2).onSuccessTask(com.google.android.gms.common.zab.zaa);
   }

   public Task<Void> checkApiAvailability(HasApiKey<?> var1, HasApiKey<?>... var2) {
      return zai(var1, var2).onSuccessTask(com.google.android.gms.common.zaa.zaa);
   }

   @Override
   public int getClientVersion(Context var1) {
      return super.getClientVersion(var1);
   }

   public Dialog getErrorDialog(Activity var1, int var2, int var3) {
      return this.getErrorDialog(var1, var2, var3, null);
   }

   public Dialog getErrorDialog(Activity var1, int var2, int var3, OnCancelListener var4) {
      return this.zaa(var1, var2, zag.zab(var1, this.getErrorResolutionIntent(var1, var2, "d"), var3), var4);
   }

   public Dialog getErrorDialog(Fragment var1, int var2, int var3) {
      return this.getErrorDialog(var1, var2, var3, null);
   }

   public Dialog getErrorDialog(Fragment var1, int var2, int var3, OnCancelListener var4) {
      Intent var5 = this.getErrorResolutionIntent(var1.requireContext(), var2, "d");
      return this.zaa(var1.requireContext(), var2, zag.zac(var1, var5, var3), var4);
   }

   @Override
   public Intent getErrorResolutionIntent(Context var1, int var2, String var3) {
      return super.getErrorResolutionIntent(var1, var2, var3);
   }

   @Override
   public PendingIntent getErrorResolutionPendingIntent(Context var1, int var2, int var3) {
      return super.getErrorResolutionPendingIntent(var1, var2, var3);
   }

   public PendingIntent getErrorResolutionPendingIntent(Context var1, ConnectionResult var2) {
      return var2.hasResolution() ? var2.getResolution() : this.getErrorResolutionPendingIntent(var1, var2.getErrorCode(), 0);
   }

   @Override
   public final String getErrorString(int var1) {
      return super.getErrorString(var1);
   }

   @Override
   public int isGooglePlayServicesAvailable(Context var1) {
      return super.isGooglePlayServicesAvailable(var1);
   }

   @Override
   public int isGooglePlayServicesAvailable(Context var1, int var2) {
      return super.isGooglePlayServicesAvailable(var1, var2);
   }

   @Override
   public final boolean isUserResolvableError(int var1) {
      return super.isUserResolvableError(var1);
   }

   public Task<Void> makeGooglePlayServicesAvailable(Activity var1) {
      int var2 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
      Preconditions.checkMainThread("makeGooglePlayServicesAvailable must be called from the main thread");
      var2 = this.isGooglePlayServicesAvailable(var1, var2);
      Task var3;
      if (var2 == 0) {
         var3 = Tasks.forResult(null);
      } else {
         zacc var4 = zacc.zaa(var1);
         var4.zah(new ConnectionResult(var2, null), 0);
         var3 = var4.zad();
      }

      return var3;
   }

   public void setDefaultNotificationChannelId(Context param1, String param2) {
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
      // 00: invokestatic com/google/android/gms/common/util/PlatformVersion.isAtLeastO ()Z
      // 03: ifeq 1a
      // 06: aload 1
      // 07: ldc "notification"
      // 09: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 0c: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f: checkcast android/app/NotificationManager
      // 12: aload 2
      // 13: invokevirtual android/app/NotificationManager.getNotificationChannel (Ljava/lang/String;)Landroid/app/NotificationChannel;
      // 16: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 19: pop
      // 1a: getstatic com/google/android/gms/common/GoogleApiAvailability.zaa Ljava/lang/Object;
      // 1d: astore 1
      // 1e: aload 1
      // 1f: monitorenter
      // 20: aload 0
      // 21: aload 2
      // 22: putfield com/google/android/gms/common/GoogleApiAvailability.zac Ljava/lang/String;
      // 25: aload 1
      // 26: monitorexit
      // 27: return
      // 28: astore 2
      // 29: aload 1
      // 2a: monitorexit
      // 2b: aload 2
      // 2c: athrow
   }

   public boolean showErrorDialogFragment(Activity var1, int var2, int var3) {
      return this.showErrorDialogFragment(var1, var2, var3, null);
   }

   public boolean showErrorDialogFragment(Activity var1, int var2, int var3, OnCancelListener var4) {
      Dialog var5 = this.getErrorDialog(var1, var2, var3, var4);
      if (var5 == null) {
         return false;
      } else {
         this.zad(var1, var5, "GooglePlayServicesErrorDialog", var4);
         return true;
      }
   }

   public void showErrorNotification(Context var1, int var2) {
      this.zae(var1, var2, null, this.getErrorResolutionPendingIntent(var1, var2, 0, "n"));
   }

   public void showErrorNotification(Context var1, ConnectionResult var2) {
      PendingIntent var3 = this.getErrorResolutionPendingIntent(var1, var2);
      this.zae(var1, var2.getErrorCode(), null, var3);
   }

   final Dialog zaa(Context var1, int var2, zag var3, OnCancelListener var4) {
      Builder var5 = null;
      if (var2 == 0) {
         return null;
      } else {
         TypedValue var6 = new TypedValue();
         var1.getTheme().resolveAttribute(16843529, var6, true);
         if ("Theme.Dialog.Alert".equals(var1.getResources().getResourceEntryName(var6.resourceId))) {
            var5 = new Builder(var1, 5);
         }

         Builder var9 = var5;
         if (var5 == null) {
            var9 = new Builder(var1);
         }

         var9.setMessage(com.google.android.gms.common.internal.zac.zad(var1, var2));
         if (var4 != null) {
            var9.setOnCancelListener(var4);
         }

         String var8 = com.google.android.gms.common.internal.zac.zac(var1, var2);
         if (var8 != null) {
            var9.setPositiveButton(var8, var3);
         }

         String var7 = com.google.android.gms.common.internal.zac.zag(var1, var2);
         if (var7 != null) {
            var9.setTitle(var7);
         }

         Log.w(
            "GoogleApiAvailability",
            String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", var2),
            new IllegalArgumentException()
         );
         return var9.create();
      }
   }

   public final Dialog zab(Activity var1, OnCancelListener var2) {
      ProgressBar var4 = new ProgressBar(var1, null, 16842874);
      var4.setIndeterminate(true);
      var4.setVisibility(0);
      Builder var3 = new Builder(var1);
      var3.setView(var4);
      var3.setMessage(com.google.android.gms.common.internal.zac.zad(var1, 18));
      var3.setPositiveButton("", null);
      AlertDialog var5 = var3.create();
      this.zad(var1, var5, "GooglePlayServicesUpdatingDialog", var2);
      return var5;
   }

   public final zabx zac(Context var1, zabw var2) {
      IntentFilter var3 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
      var3.addDataScheme("package");
      zabx var4 = new zabx(var2);
      var1.registerReceiver(var4, var3);
      var4.zaa(var1);
      if (!this.isUninstalledAppPossiblyUpdating(var1, "com.google.android.gms")) {
         var2.zaa();
         var4.zab();
         return null;
      } else {
         return var4;
      }
   }

   final void zad(Activity var1, Dialog var2, String var3, OnCancelListener var4) {
      label14: {
         boolean var5;
         try {
            var5 = var1 instanceof FragmentActivity;
         } catch (NoClassDefFoundError var7) {
            break label14;
         }

         if (var5) {
            FragmentManager var9 = ((FragmentActivity)var1).getSupportFragmentManager();
            SupportErrorDialogFragment.newInstance(var2, var4).show(var9, var3);
            return;
         }
      }

      android.app.FragmentManager var8 = var1.getFragmentManager();
      ErrorDialogFragment.newInstance(var2, var4).show(var8, var3);
   }

   final void zae(Context param1, int param2, String param3, PendingIntent param4) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: ldc_w "GoogleApiAvailability"
      // 003: ldc_w "GMS core API Availability. ConnectionResult=%s, tag=%s"
      // 006: bipush 2
      // 007: anewarray 19
      // 00a: dup
      // 00b: bipush 0
      // 00c: iload 2
      // 00d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 010: aastore
      // 011: dup
      // 012: bipush 1
      // 013: aconst_null
      // 014: aastore
      // 015: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 018: new java/lang/IllegalArgumentException
      // 01b: dup
      // 01c: invokespecial java/lang/IllegalArgumentException.<init> ()V
      // 01f: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 022: pop
      // 023: iload 2
      // 024: bipush 18
      // 026: if_icmpne 02f
      // 029: aload 0
      // 02a: aload 1
      // 02b: invokevirtual com/google/android/gms/common/GoogleApiAvailability.zaf (Landroid/content/Context;)V
      // 02e: return
      // 02f: aload 4
      // 031: ifnonnull 045
      // 034: iload 2
      // 035: bipush 6
      // 037: if_icmpne 044
      // 03a: ldc_w "GoogleApiAvailability"
      // 03d: ldc_w "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead."
      // 040: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 043: pop
      // 044: return
      // 045: aload 1
      // 046: iload 2
      // 047: invokestatic com/google/android/gms/common/internal/zac.zaf (Landroid/content/Context;I)Ljava/lang/String;
      // 04a: astore 6
      // 04c: aload 1
      // 04d: iload 2
      // 04e: invokestatic com/google/android/gms/common/internal/zac.zae (Landroid/content/Context;I)Ljava/lang/String;
      // 051: astore 7
      // 053: aload 1
      // 054: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 057: astore 3
      // 058: aload 1
      // 059: ldc "notification"
      // 05b: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 05e: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 061: checkcast android/app/NotificationManager
      // 064: astore 5
      // 066: new androidx/core/app/NotificationCompat$Builder
      // 069: dup
      // 06a: aload 1
      // 06b: invokespecial androidx/core/app/NotificationCompat$Builder.<init> (Landroid/content/Context;)V
      // 06e: bipush 1
      // 06f: invokevirtual androidx/core/app/NotificationCompat$Builder.setLocalOnly (Z)Landroidx/core/app/NotificationCompat$Builder;
      // 072: bipush 1
      // 073: invokevirtual androidx/core/app/NotificationCompat$Builder.setAutoCancel (Z)Landroidx/core/app/NotificationCompat$Builder;
      // 076: aload 6
      // 078: invokevirtual androidx/core/app/NotificationCompat$Builder.setContentTitle (Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;
      // 07b: new androidx/core/app/NotificationCompat$BigTextStyle
      // 07e: dup
      // 07f: invokespecial androidx/core/app/NotificationCompat$BigTextStyle.<init> ()V
      // 082: aload 7
      // 084: invokevirtual androidx/core/app/NotificationCompat$BigTextStyle.bigText (Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$BigTextStyle;
      // 087: invokevirtual androidx/core/app/NotificationCompat$Builder.setStyle (Landroidx/core/app/NotificationCompat$Style;)Landroidx/core/app/NotificationCompat$Builder;
      // 08a: astore 6
      // 08c: aload 1
      // 08d: invokestatic com/google/android/gms/common/util/DeviceProperties.isWearable (Landroid/content/Context;)Z
      // 090: ifeq 0d1
      // 093: invokestatic com/google/android/gms/common/util/PlatformVersion.isAtLeastKitKatWatch ()Z
      // 096: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (Z)V
      // 099: aload 6
      // 09b: aload 1
      // 09c: invokevirtual android/content/Context.getApplicationInfo ()Landroid/content/pm/ApplicationInfo;
      // 09f: getfield android/content/pm/ApplicationInfo.icon I
      // 0a2: invokevirtual androidx/core/app/NotificationCompat$Builder.setSmallIcon (I)Landroidx/core/app/NotificationCompat$Builder;
      // 0a5: bipush 2
      // 0a6: invokevirtual androidx/core/app/NotificationCompat$Builder.setPriority (I)Landroidx/core/app/NotificationCompat$Builder;
      // 0a9: pop
      // 0aa: aload 1
      // 0ab: invokestatic com/google/android/gms/common/util/DeviceProperties.isWearableWithoutPlayStore (Landroid/content/Context;)Z
      // 0ae: ifeq 0c6
      // 0b1: aload 6
      // 0b3: getstatic com/google/android/gms/base/R$drawable.common_full_open_on_phone I
      // 0b6: aload 3
      // 0b7: getstatic com/google/android/gms/base/R$string.common_open_on_phone I
      // 0ba: invokevirtual android/content/res/Resources.getString (I)Ljava/lang/String;
      // 0bd: aload 4
      // 0bf: invokevirtual androidx/core/app/NotificationCompat$Builder.addAction (ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder;
      // 0c2: pop
      // 0c3: goto 0f4
      // 0c6: aload 6
      // 0c8: aload 4
      // 0ca: invokevirtual androidx/core/app/NotificationCompat$Builder.setContentIntent (Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder;
      // 0cd: pop
      // 0ce: goto 0f4
      // 0d1: aload 6
      // 0d3: ldc_w 17301642
      // 0d6: invokevirtual androidx/core/app/NotificationCompat$Builder.setSmallIcon (I)Landroidx/core/app/NotificationCompat$Builder;
      // 0d9: aload 3
      // 0da: getstatic com/google/android/gms/base/R$string.common_google_play_services_notification_ticker I
      // 0dd: invokevirtual android/content/res/Resources.getString (I)Ljava/lang/String;
      // 0e0: invokevirtual androidx/core/app/NotificationCompat$Builder.setTicker (Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;
      // 0e3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e6: invokevirtual androidx/core/app/NotificationCompat$Builder.setWhen (J)Landroidx/core/app/NotificationCompat$Builder;
      // 0e9: aload 4
      // 0eb: invokevirtual androidx/core/app/NotificationCompat$Builder.setContentIntent (Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder;
      // 0ee: aload 7
      // 0f0: invokevirtual androidx/core/app/NotificationCompat$Builder.setContentText (Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder;
      // 0f3: pop
      // 0f4: invokestatic com/google/android/gms/common/util/PlatformVersion.isAtLeastO ()Z
      // 0f7: ifne 0fd
      // 0fa: goto 16f
      // 0fd: invokestatic com/google/android/gms/common/util/PlatformVersion.isAtLeastO ()Z
      // 100: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (Z)V
      // 103: getstatic com/google/android/gms/common/GoogleApiAvailability.zaa Ljava/lang/Object;
      // 106: astore 3
      // 107: aload 3
      // 108: monitorenter
      // 109: aload 0
      // 10a: getfield com/google/android/gms/common/GoogleApiAvailability.zac Ljava/lang/String;
      // 10d: astore 4
      // 10f: aload 3
      // 110: monitorexit
      // 111: aload 4
      // 113: astore 3
      // 114: aload 4
      // 116: ifnonnull 168
      // 119: ldc_w "com.google.android.gms.availability"
      // 11c: astore 4
      // 11e: aload 5
      // 120: ldc_w "com.google.android.gms.availability"
      // 123: invokevirtual android/app/NotificationManager.getNotificationChannel (Ljava/lang/String;)Landroid/app/NotificationChannel;
      // 126: astore 7
      // 128: aload 1
      // 129: invokestatic com/google/android/gms/common/internal/zac.zab (Landroid/content/Context;)Ljava/lang/String;
      // 12c: astore 1
      // 12d: aload 7
      // 12f: ifnonnull 149
      // 132: aload 5
      // 134: new android/app/NotificationChannel
      // 137: dup
      // 138: ldc_w "com.google.android.gms.availability"
      // 13b: aload 1
      // 13c: bipush 4
      // 13d: invokespecial android/app/NotificationChannel.<init> (Ljava/lang/String;Ljava/lang/CharSequence;I)V
      // 140: invokevirtual android/app/NotificationManager.createNotificationChannel (Landroid/app/NotificationChannel;)V
      // 143: aload 4
      // 145: astore 3
      // 146: goto 168
      // 149: aload 4
      // 14b: astore 3
      // 14c: aload 1
      // 14d: aload 7
      // 14f: invokevirtual android/app/NotificationChannel.getName ()Ljava/lang/CharSequence;
      // 152: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 155: ifne 168
      // 158: aload 7
      // 15a: aload 1
      // 15b: invokevirtual android/app/NotificationChannel.setName (Ljava/lang/CharSequence;)V
      // 15e: aload 5
      // 160: aload 7
      // 162: invokevirtual android/app/NotificationManager.createNotificationChannel (Landroid/app/NotificationChannel;)V
      // 165: aload 4
      // 167: astore 3
      // 168: aload 6
      // 16a: aload 3
      // 16b: invokevirtual androidx/core/app/NotificationCompat$Builder.setChannelId (Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;
      // 16e: pop
      // 16f: aload 6
      // 171: invokevirtual androidx/core/app/NotificationCompat$Builder.build ()Landroid/app/Notification;
      // 174: astore 1
      // 175: iload 2
      // 176: bipush 1
      // 177: if_icmpeq 18b
      // 17a: iload 2
      // 17b: bipush 2
      // 17c: if_icmpeq 18b
      // 17f: iload 2
      // 180: bipush 3
      // 181: if_icmpeq 18b
      // 184: ldc_w 39789
      // 187: istore 2
      // 188: goto 196
      // 18b: getstatic com/google/android/gms/common/GooglePlayServicesUtilLight.sCanceledAvailabilityNotification Ljava/util/concurrent/atomic/AtomicBoolean;
      // 18e: bipush 0
      // 18f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 192: sipush 10436
      // 195: istore 2
      // 196: aload 5
      // 198: iload 2
      // 199: aload 1
      // 19a: invokevirtual android/app/NotificationManager.notify (ILandroid/app/Notification;)V
      // 19d: return
      // 19e: astore 1
      // 19f: aload 3
      // 1a0: monitorexit
      // 1a1: aload 1
      // 1a2: athrow
   }

   final void zaf(Context var1) {
      new zac(this, var1).sendEmptyMessageDelayed(1, 120000L);
   }

   public final boolean zag(Activity var1, LifecycleFragment var2, int var3, int var4, OnCancelListener var5) {
      Dialog var6 = this.zaa(var1, var3, zag.zad(var2, this.getErrorResolutionIntent(var1, var3, "d"), 2), var5);
      if (var6 == null) {
         return false;
      } else {
         this.zad(var1, var6, "GooglePlayServicesErrorDialog", var5);
         return true;
      }
   }

   public final boolean zah(Context var1, ConnectionResult var2, int var3) {
      if (InstantApps.isInstantApp(var1)) {
         return false;
      } else {
         PendingIntent var4 = this.getErrorResolutionPendingIntent(var1, var2);
         if (var4 != null) {
            this.zae(var1, var2.getErrorCode(), null, zal.zaa(var1, 0, GoogleApiActivity.zaa(var1, var4, var3, true), zal.zaa | 134217728));
            return true;
         } else {
            return false;
         }
      }
   }
}
