package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.provider.FontRequest;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DefaultEmojiCompatConfig {
   private DefaultEmojiCompatConfig() {
   }

   public static FontRequestEmojiCompatConfig create(Context var0) {
      return (FontRequestEmojiCompatConfig)new DefaultEmojiCompatConfig.DefaultEmojiCompatConfigFactory(null).create(var0);
   }

   public static class DefaultEmojiCompatConfigFactory {
      private static final String DEFAULT_EMOJI_QUERY = "emojicompat-emoji-font";
      private static final String INTENT_LOAD_EMOJI_FONT = "androidx.content.action.LOAD_EMOJI_FONT";
      private static final String TAG = "emoji2.text.DefaultEmojiConfig";
      private final DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper mHelper;

      public DefaultEmojiCompatConfigFactory(DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper var1) {
         if (var1 == null) {
            var1 = getHelperForApi();
         }

         this.mHelper = var1;
      }

      private EmojiCompat.Config configOrNull(Context var1, FontRequest var2) {
         return var2 == null ? null : new FontRequestEmojiCompatConfig(var1, var2);
      }

      private List<List<byte[]>> convertToByteArray(Signature[] var1) {
         ArrayList var4 = new ArrayList();
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4.add(var1[var2].toByteArray());
         }

         return Collections.singletonList(var4);
      }

      private FontRequest generateFontRequestFrom(ProviderInfo var1, PackageManager var2) throws NameNotFoundException {
         String var3 = var1.authority;
         String var4 = var1.packageName;
         return new FontRequest(var3, var4, "emojicompat-emoji-font", this.convertToByteArray(this.mHelper.getSigningSignatures(var2, var4)));
      }

      private static DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper getHelperForApi() {
         if (VERSION.SDK_INT >= 28) {
            return new DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper_API28();
         } else {
            return (DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper)(VERSION.SDK_INT >= 19
               ? new DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper_API19()
               : new DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper());
         }
      }

      private boolean hasFlagSystem(ProviderInfo var1) {
         boolean var2 = true;
         if (var1 == null || var1.applicationInfo == null || (var1.applicationInfo.flags & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      private ProviderInfo queryDefaultInstalledContentProvider(PackageManager var1) {
         for (ResolveInfo var2 : this.mHelper.queryIntentContentProviders(var1, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0)) {
            ProviderInfo var4 = this.mHelper.getProviderInfo(var2);
            if (this.hasFlagSystem(var4)) {
               return var4;
            }
         }

         return null;
      }

      public EmojiCompat.Config create(Context var1) {
         return this.configOrNull(var1, this.queryForDefaultFontRequest(var1));
      }

      FontRequest queryForDefaultFontRequest(Context var1) {
         PackageManager var2 = var1.getPackageManager();
         Preconditions.checkNotNull(var2, "Package manager required to locate emoji font provider");
         ProviderInfo var4 = this.queryDefaultInstalledContentProvider(var2);
         if (var4 == null) {
            return null;
         } else {
            try {
               return this.generateFontRequestFrom(var4, var2);
            } catch (NameNotFoundException var3) {
               Log.wtf("emoji2.text.DefaultEmojiConfig", var3);
               return null;
            }
         }
      }
   }

   public static class DefaultEmojiCompatConfigHelper {
      public ProviderInfo getProviderInfo(ResolveInfo var1) {
         throw new IllegalStateException("Unable to get provider info prior to API 19");
      }

      public Signature[] getSigningSignatures(PackageManager var1, String var2) throws NameNotFoundException {
         return var1.getPackageInfo(var2, 64).signatures;
      }

      public List<ResolveInfo> queryIntentContentProviders(PackageManager var1, Intent var2, int var3) {
         return Collections.emptyList();
      }
   }

   public static class DefaultEmojiCompatConfigHelper_API19 extends DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper {
      @Override
      public ProviderInfo getProviderInfo(ResolveInfo var1) {
         return var1.providerInfo;
      }

      @Override
      public List<ResolveInfo> queryIntentContentProviders(PackageManager var1, Intent var2, int var3) {
         return var1.queryIntentContentProviders(var2, var3);
      }
   }

   public static class DefaultEmojiCompatConfigHelper_API28 extends DefaultEmojiCompatConfig.DefaultEmojiCompatConfigHelper_API19 {
      @Override
      public Signature[] getSigningSignatures(PackageManager var1, String var2) throws NameNotFoundException {
         return var1.getPackageInfo(var2, 64).signatures;
      }
   }
}
