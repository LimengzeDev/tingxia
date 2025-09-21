package com.google.android.gms.common;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

public final class AccountPicker {
   private AccountPicker() {
   }

   @Deprecated
   public static Intent newChooseAccountIntent(
      Account var0, ArrayList<Account> var1, String[] var2, boolean var3, String var4, String var5, String[] var6, Bundle var7
   ) {
      Intent var8 = new Intent();
      Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
      var8.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
      var8.setPackage("com.google.android.gms");
      var8.putExtra("allowableAccounts", var1);
      var8.putExtra("allowableAccountTypes", var2);
      var8.putExtra("addAccountOptions", var7);
      var8.putExtra("selectedAccount", var0);
      var8.putExtra("alwaysPromptForAccount", var3);
      var8.putExtra("descriptionTextOverride", var4);
      var8.putExtra("authTokenType", var5);
      var8.putExtra("addAccountRequiredFeatures", var6);
      var8.putExtra("setGmsCoreAccount", false);
      var8.putExtra("overrideTheme", 0);
      var8.putExtra("overrideCustomTheme", 0);
      var8.putExtra("hostedDomainFilter", null);
      return var8;
   }

   public static Intent newChooseAccountIntent(AccountPicker.AccountChooserOptions var0) {
      Intent var2 = new Intent();
      AccountPicker.AccountChooserOptions.zzD(var0);
      AccountPicker.AccountChooserOptions.zze(var0);
      Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
      AccountPicker.AccountChooserOptions.zzd(var0);
      Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
      AccountPicker.AccountChooserOptions.zzB(var0);
      Preconditions.checkArgument(true, "Making the selected account non-clickable is only supported for the theme THEME_DAY_NIGHT_GOOGLE_MATERIAL2");
      AccountPicker.AccountChooserOptions.zzD(var0);
      var2.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
      var2.setPackage("com.google.android.gms");
      var2.putExtra("allowableAccounts", var0.zzc);
      if (var0.zzd != null) {
         var2.putExtra("allowableAccountTypes", var0.zzd.toArray(new String[0]));
      }

      var2.putExtra("addAccountOptions", var0.zzg);
      var2.putExtra("selectedAccount", var0.zza);
      AccountPicker.AccountChooserOptions.zzB(var0);
      var2.putExtra("selectedAccountIsNotClickable", false);
      var2.putExtra("alwaysPromptForAccount", var0.zze);
      var2.putExtra("descriptionTextOverride", var0.zzf);
      AccountPicker.AccountChooserOptions.zzC(var0);
      var2.putExtra("setGmsCoreAccount", false);
      AccountPicker.AccountChooserOptions.zzf(var0);
      var2.putExtra("realClientPackage", null);
      AccountPicker.AccountChooserOptions.zza(var0);
      var2.putExtra("overrideTheme", 0);
      AccountPicker.AccountChooserOptions.zzD(var0);
      var2.putExtra("overrideCustomTheme", 0);
      AccountPicker.AccountChooserOptions.zze(var0);
      var2.putExtra("hostedDomainFilter", null);
      Bundle var1 = new Bundle();
      AccountPicker.AccountChooserOptions.zzD(var0);
      AccountPicker.AccountChooserOptions.zzd(var0);
      AccountPicker.AccountChooserOptions.zzz(var0);
      AccountPicker.AccountChooserOptions.zzA(var0);
      if (!var1.isEmpty()) {
         var2.putExtra("first_party_options_bundle", var1);
      }

      return var2;
   }

   public static class AccountChooserOptions {
      private Account zza;
      private boolean zzb;
      private ArrayList<Account> zzc;
      private ArrayList<String> zzd;
      private boolean zze;
      private String zzf;
      private Bundle zzg;
      private boolean zzh;
      private int zzi;
      private String zzj;
      private boolean zzk;
      private zza zzl;
      private String zzm;
      private boolean zzn;
      private boolean zzo;

      public static class Builder {
         private Account zza;
         private ArrayList<Account> zzb;
         private ArrayList<String> zzc;
         private boolean zzd = false;
         private String zze;
         private Bundle zzf;

         public AccountPicker.AccountChooserOptions build() {
            Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
            Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
            AccountPicker.AccountChooserOptions var1 = new AccountPicker.AccountChooserOptions();
            var1.zzd = this.zzc;
            var1.zzc = this.zzb;
            var1.zze = this.zzd;
            AccountPicker.AccountChooserOptions.zzm(var1, null);
            AccountPicker.AccountChooserOptions.zzp(var1, null);
            var1.zzg = this.zzf;
            var1.zza = this.zza;
            AccountPicker.AccountChooserOptions.zzt(var1, false);
            AccountPicker.AccountChooserOptions.zzu(var1, false);
            AccountPicker.AccountChooserOptions.zzr(var1, null);
            AccountPicker.AccountChooserOptions.zzv(var1, 0);
            var1.zzf = this.zze;
            AccountPicker.AccountChooserOptions.zzx(var1, false);
            AccountPicker.AccountChooserOptions.zzn(var1, false);
            AccountPicker.AccountChooserOptions.zzo(var1, false);
            return var1;
         }

         public AccountPicker.AccountChooserOptions.Builder setAllowableAccounts(List<Account> var1) {
            ArrayList var2;
            if (var1 == null) {
               var2 = null;
            } else {
               var2 = new ArrayList(var1);
            }

            this.zzb = var2;
            return this;
         }

         public AccountPicker.AccountChooserOptions.Builder setAllowableAccountsTypes(List<String> var1) {
            ArrayList var2;
            if (var1 == null) {
               var2 = null;
            } else {
               var2 = new ArrayList(var1);
            }

            this.zzc = var2;
            return this;
         }

         public AccountPicker.AccountChooserOptions.Builder setAlwaysShowAccountPicker(boolean var1) {
            this.zzd = var1;
            return this;
         }

         public AccountPicker.AccountChooserOptions.Builder setOptionsForAddingAccount(Bundle var1) {
            this.zzf = var1;
            return this;
         }

         public AccountPicker.AccountChooserOptions.Builder setSelectedAccount(Account var1) {
            this.zza = var1;
            return this;
         }

         public AccountPicker.AccountChooserOptions.Builder setTitleOverrideText(String var1) {
            this.zze = var1;
            return this;
         }
      }
   }
}
