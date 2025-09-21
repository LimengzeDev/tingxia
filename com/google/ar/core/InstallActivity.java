package com.google.ar.core;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import java.util.concurrent.atomic.AtomicReference;

public class InstallActivity extends Activity {
   private static final int BOX_SIZE_DP = 280;
   private static final int INSTALLING_TEXT_BOTTOM_MARGIN_DP = 30;
   static final String INSTALL_BEHAVIOR_KEY = "behavior";
   static final String MESSAGE_TYPE_KEY = "message";
   private static final String TAG = "ARCore-InstallActivity";
   private boolean finished;
   private ArCoreApk.InstallBehavior installBehavior;
   private boolean installStarted;
   private t lastEvent;
   private ArCoreApk.UserMessageType messageType;
   private final ContextThemeWrapper themeWrapper = new ContextThemeWrapper(this, 16974394);
   private boolean waitingForCompletion;

   public InstallActivity() {
      this.lastEvent = t.b;
   }

   private void animateToSpinner() {
      DisplayMetrics var4 = new DisplayMetrics();
      this.getWindowManager().getDefaultDisplay().getMetrics(var4);
      int var1 = (int)(var4.density * 280.0F);
      int var2 = this.getWindow().getDecorView().getWidth();
      int var3 = this.getWindow().getDecorView().getHeight();
      this.setContentView(new RelativeLayout(this));
      this.getWindow().getDecorView().setMinimumWidth(var1);
      ValueAnimator var5 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var5.setDuration(300L);
      var5.addUpdateListener(new q(this, var2, var1, var3));
      var5.addListener(new r(this));
      var5.start();
   }

   private void closeInstaller() {
      this.startActivity(new Intent(this, InstallActivity.class).setFlags(67108864));
   }

   private void finishWithFailure(Exception var1) {
      j.a().a = var1;
      j.a().d();
      this.finished = true;
      super.finish();
   }

   private boolean isOptional() {
      return this.installBehavior == ArCoreApk.InstallBehavior.OPTIONAL;
   }

   private void showEducationDialog() {
      this.setContentView(R.layout.__arcore_education);
      this.findViewById(R.id.__arcore_cancelButton).setOnClickListener(new p(this, 1));
      if (!this.isOptional()) {
         this.findViewById(R.id.__arcore_cancelButton).setVisibility(8);
      }

      this.findViewById(R.id.__arcore_continueButton).setOnClickListener(new p(this, 0));
      TextView var1 = (TextView)this.findViewById(R.id.__arcore_messageText);
      t var2 = t.a;
      ArCoreApk.UserMessageType var3 = ArCoreApk.UserMessageType.APPLICATION;
      ArCoreApk.Availability var4 = ArCoreApk.Availability.UNKNOWN_ERROR;
      if (this.messageType.ordinal() != 1) {
         var1.setText(R.string.__arcore_install_app);
      } else {
         var1.setText(R.string.__arcore_install_feature);
      }
   }

   private void showSpinner() {
      DisplayMetrics var3 = new DisplayMetrics();
      this.getWindowManager().getDefaultDisplay().getMetrics(var3);
      int var1 = (int)(var3.density * 280.0F);
      this.getWindow().setLayout(var1, var1);
      RelativeLayout var2 = new RelativeLayout(this.themeWrapper);
      LayoutParams var5 = new LayoutParams(-2, -2);
      var5.addRule(13);
      ProgressBar var4 = new ProgressBar(this.themeWrapper);
      var4.setIndeterminate(true);
      var4.setLayoutParams(var5);
      var2.addView(var4);
      LayoutParams var7 = new LayoutParams(-2, -2);
      var7.addRule(14);
      var7.addRule(12);
      var7.bottomMargin = (int)(var3.density * 30.0F);
      TextView var6 = new TextView(this.themeWrapper);
      var6.setText(R.string.__arcore_installing);
      var6.setLayoutParams(var7);
      var2.addView(var6);
      this.setContentView(var2);
      this.getWindow().setLayout(var1, var1);
   }

   private void startInstaller() {
      this.installStarted = true;
      this.lastEvent = t.b;
      j.a().b(this).d(this, new s(this));
   }

   public void finish() {
      this.finishWithFailure(new UnavailableUserDeclinedInstallationException());
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      StringBuilder var4 = new StringBuilder(27);
      var4.append("activityResult: ");
      var4.append(var2);
      Log.i("ARCore-InstallActivity", var4.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      RuntimeException var10000;
      if (var1 != null) {
         try {
            FatalException var18 = new FatalException("Install activity was suspended and recreated.");
            this.finishWithFailure(var18);
            return;
         } catch (RuntimeException var5) {
            var10000 = var5;
            boolean var27 = false;
         }
      } else {
         label76: {
            ArCoreApk.InstallBehavior var3;
            try {
               this.messageType = (ArCoreApk.UserMessageType)this.getIntent().getSerializableExtra("message");
               var3 = (ArCoreApk.InstallBehavior)this.getIntent().getSerializableExtra("behavior");
               this.installBehavior = var3;
               var13 = this.messageType;
            } catch (RuntimeException var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label76;
            }

            label68:
            if (var13 != null && var3 != null) {
               try {
                  this.setTheme(16974394);
                  this.getWindow().requestFeature(1);
                  this.setFinishOnTouchOutside(this.isOptional());
                  if (this.messageType == ArCoreApk.UserMessageType.USER_ALREADY_INFORMED) {
                     this.showSpinner();
                     return;
                  }
               } catch (RuntimeException var12) {
                  var10000 = var12;
                  boolean var22 = false;
                  break label68;
               }

               int var2;
               try {
                  AtomicReference var15 = new AtomicReference<>(ArCoreApk.Availability.UNKNOWN_CHECKING);
                  u var19 = j.a().b(this);
                  o var4 = new o(var15);
                  var19.b(this, var4);
                  t var20 = t.a;
                  var2 = ((ArCoreApk.Availability)var15.get()).ordinal();
               } catch (RuntimeException var9) {
                  var10000 = var9;
                  boolean var23 = false;
                  break label68;
               }

               if (var2 != 0) {
                  if (var2 == 3) {
                     try {
                        UnavailableDeviceNotCompatibleException var16 = new UnavailableDeviceNotCompatibleException();
                        this.finishWithFailure(var16);
                        return;
                     } catch (RuntimeException var6) {
                        var10000 = var6;
                        boolean var24 = false;
                        break label68;
                     }
                  }
               } else {
                  try {
                     Log.w("ARCore-InstallActivity", "Preliminary compatibility check failed.");
                  } catch (RuntimeException var8) {
                     var10000 = var8;
                     boolean var25 = false;
                     break label68;
                  }
               }

               try {
                  this.showEducationDialog();
                  return;
               } catch (RuntimeException var7) {
                  var10000 = var7;
                  boolean var26 = false;
               }
            } else {
               try {
                  Log.e("ARCore-InstallActivity", "missing intent data.");
                  FatalException var14 = new FatalException("Install activity launched without config data.");
                  this.finishWithFailure(var14);
                  return;
               } catch (RuntimeException var10) {
                  var10000 = var10;
                  boolean var21 = false;
               }
            }
         }
      }

      RuntimeException var17 = var10000;
      this.finishWithFailure(new FatalException("Exception starting install flow", var17));
   }

   public void onDestroy() {
      if (!this.finished) {
         j.a().d();
      }

      super.onDestroy();
   }

   protected void onNewIntent(Intent var1) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void onResume() {
      super.onResume();
      if (!this.installStarted) {
         if (this.messageType == ArCoreApk.UserMessageType.USER_ALREADY_INFORMED) {
            this.startInstaller();
         }
      } else if (!this.finished) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label277: {
            label278: {
               try {
                  if (this.lastEvent == t.b) {
                     this.finish();
                     break label278;
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var10001 = false;
                  break label277;
               }

               try {
                  if (this.lastEvent == t.a) {
                     this.waitingForCompletion = true;
                     break label278;
                  }
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var32 = false;
                  break label277;
               }

               try {
                  this.finishWithFailure(j.a().a);
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var33 = false;
                  break label277;
               }
            }

            label249:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var34 = false;
               break label249;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var35 = false;
               continue;
            }
         }
      }
   }

   protected void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putBoolean("didResume", true);
   }
}
