package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

public class Storage {
   private static final Lock zaa = new ReentrantLock();
   private static Storage zab;
   private final Lock zac = new ReentrantLock();
   private final SharedPreferences zad;

   Storage(Context var1) {
      this.zad = var1.getSharedPreferences("com.google.android.gms.signin", 0);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Storage getInstance(Context var0) {
      Preconditions.checkNotNull(var0);
      Lock var1 = zaa;
      var1.lock();
      boolean var4 = false /* VF: Semaphore variable */;

      try {
         var4 = true;
         if (zab == null) {
            Storage var2 = new Storage(var0.getApplicationContext());
            zab = var2;
         }

         var6 = zab;
         var4 = false;
      } finally {
         if (var4) {
            zaa.unlock();
         }
      }

      var1.unlock();
      return var6;
   }

   private static final String zae(String var0, String var1) {
      int var2 = String.valueOf(var1).length();
      StringBuilder var3 = new StringBuilder(var0.length() + 1 + var2);
      var3.append(var0);
      var3.append(":");
      var3.append(var1);
      return var3.toString();
   }

   public void clear() {
      this.zac.lock();

      try {
         this.zad.edit().clear().apply();
      } finally {
         this.zac.unlock();
      }
   }

   public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
      String var2 = this.zaa("defaultGoogleSignInAccount");
      boolean var1 = TextUtils.isEmpty(var2);
      Object var3 = null;
      GoogleSignInAccount var6;
      if (var1) {
         var6 = (GoogleSignInAccount)var3;
      } else {
         String var4 = this.zaa(zae("googleSignInAccount", var2));
         var6 = (GoogleSignInAccount)var3;
         if (var4 != null) {
            try {
               var6 = GoogleSignInAccount.zab(var4);
            } catch (JSONException var5) {
               var6 = (GoogleSignInAccount)var3;
            }
         }
      }

      return var6;
   }

   public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
      String var2 = this.zaa("defaultGoogleSignInAccount");
      boolean var1 = TextUtils.isEmpty(var2);
      Object var3 = null;
      GoogleSignInOptions var6;
      if (var1) {
         var6 = (GoogleSignInOptions)var3;
      } else {
         String var4 = this.zaa(zae("googleSignInOptions", var2));
         var6 = (GoogleSignInOptions)var3;
         if (var4 != null) {
            try {
               var6 = GoogleSignInOptions.zab(var4);
            } catch (JSONException var5) {
               var6 = (GoogleSignInOptions)var3;
            }
         }
      }

      return var6;
   }

   public String getSavedRefreshToken() {
      return this.zaa("refreshToken");
   }

   public void saveDefaultGoogleSignInAccount(GoogleSignInAccount var1, GoogleSignInOptions var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.zad("defaultGoogleSignInAccount", var1.zac());
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      String var3 = var1.zac();
      this.zad(zae("googleSignInAccount", var3), var1.zad());
      this.zad(zae("googleSignInOptions", var3), var2.zaf());
   }

   protected final String zaa(String var1) {
      this.zac.lock();

      try {
         var1 = this.zad.getString(var1, null);
      } finally {
         this.zac.unlock();
      }

      return var1;
   }

   protected final void zab(String var1) {
      this.zac.lock();

      try {
         this.zad.edit().remove(var1).apply();
      } finally {
         this.zac.unlock();
      }
   }

   public final void zac() {
      String var1 = this.zaa("defaultGoogleSignInAccount");
      this.zab("defaultGoogleSignInAccount");
      if (!TextUtils.isEmpty(var1)) {
         this.zab(zae("googleSignInAccount", var1));
         this.zab(zae("googleSignInOptions", var1));
      }
   }

   protected final void zad(String var1, String var2) {
      this.zac.lock();

      try {
         this.zad.edit().putString(var1, var2).apply();
      } finally {
         this.zac.unlock();
      }
   }
}
