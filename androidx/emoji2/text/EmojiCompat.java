package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class EmojiCompat {
   private static final Object CONFIG_LOCK = new Object();
   public static final String EDITOR_INFO_METAVERSION_KEY = "android.support.text.emoji.emojiCompat_metadataVersion";
   public static final String EDITOR_INFO_REPLACE_ALL_KEY = "android.support.text.emoji.emojiCompat_replaceAll";
   static final int EMOJI_COUNT_UNLIMITED = Integer.MAX_VALUE;
   private static final Object INSTANCE_LOCK = new Object();
   public static final int LOAD_STATE_DEFAULT = 3;
   public static final int LOAD_STATE_FAILED = 2;
   public static final int LOAD_STATE_LOADING = 0;
   public static final int LOAD_STATE_SUCCEEDED = 1;
   public static final int LOAD_STRATEGY_DEFAULT = 0;
   public static final int LOAD_STRATEGY_MANUAL = 1;
   private static final String NOT_INITIALIZED_ERROR_TEXT = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
   public static final int REPLACE_STRATEGY_ALL = 1;
   public static final int REPLACE_STRATEGY_DEFAULT = 0;
   public static final int REPLACE_STRATEGY_NON_EXISTENT = 2;
   private static volatile boolean sHasDoneDefaultConfigLookup;
   private static volatile EmojiCompat sInstance;
   final int[] mEmojiAsDefaultStyleExceptions;
   private final int mEmojiSpanIndicatorColor;
   private final boolean mEmojiSpanIndicatorEnabled;
   private final EmojiCompat.GlyphChecker mGlyphChecker;
   private final EmojiCompat.CompatInternal mHelper;
   private final Set<EmojiCompat.InitCallback> mInitCallbacks;
   private final ReadWriteLock mInitLock = new ReentrantReadWriteLock();
   private volatile int mLoadState = 3;
   private final Handler mMainHandler;
   private final int mMetadataLoadStrategy;
   final EmojiCompat.MetadataRepoLoader mMetadataLoader;
   final boolean mReplaceAll;
   final boolean mUseEmojiAsDefaultStyle;

   private EmojiCompat(EmojiCompat.Config var1) {
      this.mReplaceAll = var1.mReplaceAll;
      this.mUseEmojiAsDefaultStyle = var1.mUseEmojiAsDefaultStyle;
      this.mEmojiAsDefaultStyleExceptions = var1.mEmojiAsDefaultStyleExceptions;
      this.mEmojiSpanIndicatorEnabled = var1.mEmojiSpanIndicatorEnabled;
      this.mEmojiSpanIndicatorColor = var1.mEmojiSpanIndicatorColor;
      this.mMetadataLoader = var1.mMetadataLoader;
      this.mMetadataLoadStrategy = var1.mMetadataLoadStrategy;
      this.mGlyphChecker = var1.mGlyphChecker;
      this.mMainHandler = new Handler(Looper.getMainLooper());
      ArraySet var2 = new ArraySet();
      this.mInitCallbacks = var2;
      if (var1.mInitCallbacks != null && !var1.mInitCallbacks.isEmpty()) {
         var2.addAll(var1.mInitCallbacks);
      }

      Object var3;
      if (VERSION.SDK_INT < 19) {
         var3 = new EmojiCompat.CompatInternal(this);
      } else {
         var3 = new EmojiCompat.CompatInternal19(this);
      }

      this.mHelper = (EmojiCompat.CompatInternal)var3;
      this.loadMetadata();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static EmojiCompat get() {
      Object var1 = INSTANCE_LOCK;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         EmojiCompat var2;
         try {
            var2 = sInstance;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         boolean var0;
         if (var2 != null) {
            var0 = true;
         } else {
            var0 = false;
         }

         label89:
         try {
            Preconditions.checkState(
               var0,
               "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."
            );
            // $VF: monitorexit
            return var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label89;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   public static boolean handleDeleteSurroundingText(InputConnection var0, Editable var1, int var2, int var3, boolean var4) {
      return VERSION.SDK_INT >= 19 ? EmojiProcessor.handleDeleteSurroundingText(var0, var1, var2, var3, var4) : false;
   }

   public static boolean handleOnKeyDown(Editable var0, int var1, KeyEvent var2) {
      return VERSION.SDK_INT >= 19 ? EmojiProcessor.handleOnKeyDown(var0, var1, var2) : false;
   }

   public static EmojiCompat init(Context var0) {
      return init(var0, null);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static EmojiCompat init(Context var0, DefaultEmojiCompatConfig.DefaultEmojiCompatConfigFactory var1) {
      if (sHasDoneDefaultConfigLookup) {
         return sInstance;
      } else {
         if (var1 == null) {
            var1 = new DefaultEmojiCompatConfig.DefaultEmojiCompatConfigFactory(null);
         }

         EmojiCompat.Config var45 = var1.create(var0);
         Object var44 = CONFIG_LOCK;
         synchronized (var44){} // $VF: monitorenter 

         Throwable var10000;
         label257: {
            label258: {
               try {
                  if (sHasDoneDefaultConfigLookup) {
                     break label258;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var10001 = false;
                  break label257;
               }

               if (var45 != null) {
                  try {
                     init(var45);
                  } catch (Throwable var42) {
                     var10000 = var42;
                     boolean var48 = false;
                     break label257;
                  }
               }

               try {
                  sHasDoneDefaultConfigLookup = true;
               } catch (Throwable var41) {
                  var10000 = var41;
                  boolean var49 = false;
                  break label257;
               }
            }

            try {
               var46 = sInstance;
               // $VF: monitorexit
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var50 = false;
               break label257;
            }

            label237:
            try {
               return var46;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var51 = false;
               break label237;
            }
         }

         while (true) {
            Throwable var47 = var10000;

            try {
               // $VF: monitorexit
               throw var47;
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var52 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static EmojiCompat init(EmojiCompat.Config var0) {
      EmojiCompat var2 = sInstance;
      if (var2 == null) {
         Object var3 = INSTANCE_LOCK;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label150: {
            try {
               var2 = sInstance;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label150;
            }

            EmojiCompat var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new EmojiCompat(var0);
                  sInstance = var1;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var26 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label137;
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var28 = false;
               continue;
            }
         }
      } else {
         return var2;
      }
   }

   public static boolean isConfigured() {
      boolean var0;
      if (sInstance != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private boolean isInitialized() {
      int var1 = this.getLoadState();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private void loadMetadata() {
      this.mInitLock.writeLock().lock();

      try {
         if (this.mMetadataLoadStrategy == 0) {
            this.mLoadState = 0;
         }
      } finally {
         this.mInitLock.writeLock().unlock();
      }

      if (this.getLoadState() == 0) {
         this.mHelper.loadMetadata();
      }
   }

   public static EmojiCompat reset(EmojiCompat.Config param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic androidx/emoji2/text/EmojiCompat.INSTANCE_LOCK Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: new androidx/emoji2/text/EmojiCompat
      // 09: astore 2
      // 0a: aload 2
      // 0b: aload 0
      // 0c: invokespecial androidx/emoji2/text/EmojiCompat.<init> (Landroidx/emoji2/text/EmojiCompat$Config;)V
      // 0f: aload 2
      // 10: putstatic androidx/emoji2/text/EmojiCompat.sInstance Landroidx/emoji2/text/EmojiCompat;
      // 13: aload 1
      // 14: monitorexit
      // 15: aload 2
      // 16: areturn
      // 17: astore 0
      // 18: aload 1
      // 19: monitorexit
      // 1a: aload 0
      // 1b: athrow
   }

   public static EmojiCompat reset(EmojiCompat param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic androidx/emoji2/text/EmojiCompat.INSTANCE_LOCK Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 0
      // 07: putstatic androidx/emoji2/text/EmojiCompat.sInstance Landroidx/emoji2/text/EmojiCompat;
      // 0a: getstatic androidx/emoji2/text/EmojiCompat.sInstance Landroidx/emoji2/text/EmojiCompat;
      // 0d: astore 0
      // 0e: aload 1
      // 0f: monitorexit
      // 10: aload 0
      // 11: areturn
      // 12: astore 0
      // 13: aload 1
      // 14: monitorexit
      // 15: aload 0
      // 16: athrow
   }

   public static void skipDefaultConfigurationLookup(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic androidx/emoji2/text/EmojiCompat.CONFIG_LOCK Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: iload 0
      // 07: putstatic androidx/emoji2/text/EmojiCompat.sHasDoneDefaultConfigLookup Z
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 2
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   public String getAssetSignature() {
      Preconditions.checkState(this.isInitialized(), "Not initialized yet");
      return this.mHelper.getAssetSignature();
   }

   public int getEmojiSpanIndicatorColor() {
      return this.mEmojiSpanIndicatorColor;
   }

   public int getLoadState() {
      this.mInitLock.readLock().lock();

      int var1;
      try {
         var1 = this.mLoadState;
      } finally {
         this.mInitLock.readLock().unlock();
      }

      return var1;
   }

   public boolean hasEmojiGlyph(CharSequence var1) {
      Preconditions.checkState(this.isInitialized(), "Not initialized yet");
      Preconditions.checkNotNull(var1, "sequence cannot be null");
      return this.mHelper.hasEmojiGlyph(var1);
   }

   public boolean hasEmojiGlyph(CharSequence var1, int var2) {
      Preconditions.checkState(this.isInitialized(), "Not initialized yet");
      Preconditions.checkNotNull(var1, "sequence cannot be null");
      return this.mHelper.hasEmojiGlyph(var1, var2);
   }

   public boolean isEmojiSpanIndicatorEnabled() {
      return this.mEmojiSpanIndicatorEnabled;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void load() {
      int var1 = this.mMetadataLoadStrategy;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      Preconditions.checkState(var2, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
      if (!this.isInitialized()) {
         this.mInitLock.writeLock().lock();

         Throwable var10000;
         label77: {
            try {
               var1 = this.mLoadState;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label77;
            }

            if (var1 == 0) {
               this.mInitLock.writeLock().unlock();
               return;
            }

            try {
               this.mLoadState = 0;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label77;
            }

            this.mInitLock.writeLock().unlock();
            this.mHelper.loadMetadata();
            return;
         }

         Throwable var3 = var10000;
         this.mInitLock.writeLock().unlock();
         throw var3;
      }
   }

   void onMetadataLoadFailed(Throwable var1) {
      ArrayList var2 = new ArrayList();
      this.mInitLock.writeLock().lock();

      try {
         this.mLoadState = 2;
         var2.addAll(this.mInitCallbacks);
         this.mInitCallbacks.clear();
      } finally {
         this.mInitLock.writeLock().unlock();
      }

      this.mMainHandler.post(new EmojiCompat.ListenerDispatcher(var2, this.mLoadState, var1));
   }

   void onMetadataLoadSuccess() {
      ArrayList var1 = new ArrayList();
      this.mInitLock.writeLock().lock();

      try {
         this.mLoadState = 1;
         var1.addAll(this.mInitCallbacks);
         this.mInitCallbacks.clear();
      } finally {
         this.mInitLock.writeLock().unlock();
      }

      this.mMainHandler.post(new EmojiCompat.ListenerDispatcher(var1, this.mLoadState));
   }

   public CharSequence process(CharSequence var1) {
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = var1.length();
      }

      return this.process(var1, 0, var2);
   }

   public CharSequence process(CharSequence var1, int var2, int var3) {
      return this.process(var1, var2, var3, Integer.MAX_VALUE);
   }

   public CharSequence process(CharSequence var1, int var2, int var3, int var4) {
      return this.process(var1, var2, var3, var4, 0);
   }

   public CharSequence process(CharSequence var1, int var2, int var3, int var4, int var5) {
      Preconditions.checkState(this.isInitialized(), "Not initialized yet");
      Preconditions.checkArgumentNonnegative(var2, "start cannot be negative");
      Preconditions.checkArgumentNonnegative(var3, "end cannot be negative");
      Preconditions.checkArgumentNonnegative(var4, "maxEmojiCount cannot be negative");
      boolean var6;
      if (var2 <= var3) {
         var6 = true;
      } else {
         var6 = false;
      }

      Preconditions.checkArgument(var6, "start should be <= than end");
      if (var1 == null) {
         return null;
      } else {
         if (var2 <= var1.length()) {
            var6 = true;
         } else {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "start should be < than charSequence length");
         if (var3 <= var1.length()) {
            var6 = true;
         } else {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "end should be < than charSequence length");
         CharSequence var7 = var1;
         if (var1.length() != 0) {
            if (var2 == var3) {
               var7 = var1;
            } else {
               if (var5 != 1) {
                  if (var5 != 2) {
                     var6 = this.mReplaceAll;
                  } else {
                     var6 = false;
                  }
               } else {
                  var6 = true;
               }

               var7 = this.mHelper.process(var1, var2, var3, var4, var6);
            }
         }

         return var7;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void registerInitCallback(EmojiCompat.InitCallback var1) {
      Preconditions.checkNotNull(var1, "initCallback cannot be null");
      this.mInitLock.writeLock().lock();

      label101: {
         Throwable var10000;
         label100: {
            label105: {
               try {
                  if (this.mLoadState != 1 && this.mLoadState != 2) {
                     break label105;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label100;
               }

               try {
                  Handler var3 = this.mMainHandler;
                  EmojiCompat.ListenerDispatcher var2 = new EmojiCompat.ListenerDispatcher(var1, this.mLoadState);
                  var3.post(var2);
                  break label101;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var17 = false;
                  break label100;
               }
            }

            label88:
            try {
               this.mInitCallbacks.add(var1);
               break label101;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label88;
            }
         }

         Throwable var16 = var10000;
         this.mInitLock.writeLock().unlock();
         throw var16;
      }

      this.mInitLock.writeLock().unlock();
   }

   public void unregisterInitCallback(EmojiCompat.InitCallback var1) {
      Preconditions.checkNotNull(var1, "initCallback cannot be null");
      this.mInitLock.writeLock().lock();

      try {
         this.mInitCallbacks.remove(var1);
      } finally {
         this.mInitLock.writeLock().unlock();
      }
   }

   public void updateEditorInfo(EditorInfo var1) {
      if (this.isInitialized() && var1 != null) {
         if (var1.extras == null) {
            var1.extras = new Bundle();
         }

         this.mHelper.updateEditorInfoAttrs(var1);
      }
   }

   private static class CompatInternal {
      final EmojiCompat mEmojiCompat;

      CompatInternal(EmojiCompat var1) {
         this.mEmojiCompat = var1;
      }

      String getAssetSignature() {
         return "";
      }

      boolean hasEmojiGlyph(CharSequence var1) {
         return false;
      }

      boolean hasEmojiGlyph(CharSequence var1, int var2) {
         return false;
      }

      void loadMetadata() {
         this.mEmojiCompat.onMetadataLoadSuccess();
      }

      CharSequence process(CharSequence var1, int var2, int var3, int var4, boolean var5) {
         return var1;
      }

      void updateEditorInfoAttrs(EditorInfo var1) {
      }
   }

   private static final class CompatInternal19 extends EmojiCompat.CompatInternal {
      private volatile MetadataRepo mMetadataRepo;
      private volatile EmojiProcessor mProcessor;

      CompatInternal19(EmojiCompat var1) {
         super(var1);
      }

      @Override
      String getAssetSignature() {
         String var2 = this.mMetadataRepo.getMetadataList().sourceSha();
         String var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         return var1;
      }

      @Override
      boolean hasEmojiGlyph(CharSequence var1) {
         boolean var2;
         if (this.mProcessor.getEmojiMetadata(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      boolean hasEmojiGlyph(CharSequence var1, int var2) {
         EmojiMetadata var4 = this.mProcessor.getEmojiMetadata(var1);
         boolean var3;
         if (var4 != null && var4.getCompatAdded() <= var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      void loadMetadata() {
         try {
            EmojiCompat.MetadataRepoLoaderCallback var1 = new EmojiCompat.MetadataRepoLoaderCallback(this) {
               final EmojiCompat.CompatInternal19 this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onFailed(Throwable var1) {
                  this.this$0.mEmojiCompat.onMetadataLoadFailed(var1);
               }

               @Override
               public void onLoaded(MetadataRepo var1) {
                  this.this$0.onMetadataLoadSuccess(var1);
               }
            };
            this.mEmojiCompat.mMetadataLoader.load(var1);
         } catch (Throwable var3) {
            this.mEmojiCompat.onMetadataLoadFailed(var3);
            return;
         }
      }

      void onMetadataLoadSuccess(MetadataRepo var1) {
         if (var1 == null) {
            this.mEmojiCompat.onMetadataLoadFailed(new IllegalArgumentException("metadataRepo cannot be null"));
         } else {
            this.mMetadataRepo = var1;
            this.mProcessor = new EmojiProcessor(
               this.mMetadataRepo,
               new EmojiCompat.SpanFactory(),
               this.mEmojiCompat.mGlyphChecker,
               this.mEmojiCompat.mUseEmojiAsDefaultStyle,
               this.mEmojiCompat.mEmojiAsDefaultStyleExceptions
            );
            this.mEmojiCompat.onMetadataLoadSuccess();
         }
      }

      @Override
      CharSequence process(CharSequence var1, int var2, int var3, int var4, boolean var5) {
         return this.mProcessor.process(var1, var2, var3, var4, var5);
      }

      @Override
      void updateEditorInfoAttrs(EditorInfo var1) {
         var1.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.mMetadataRepo.getMetadataVersion());
         var1.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.mEmojiCompat.mReplaceAll);
      }
   }

   public abstract static class Config {
      int[] mEmojiAsDefaultStyleExceptions;
      int mEmojiSpanIndicatorColor = -16711936;
      boolean mEmojiSpanIndicatorEnabled;
      EmojiCompat.GlyphChecker mGlyphChecker;
      Set<EmojiCompat.InitCallback> mInitCallbacks;
      int mMetadataLoadStrategy = 0;
      final EmojiCompat.MetadataRepoLoader mMetadataLoader;
      boolean mReplaceAll;
      boolean mUseEmojiAsDefaultStyle;

      protected Config(EmojiCompat.MetadataRepoLoader var1) {
         this.mGlyphChecker = new EmojiProcessor.DefaultGlyphChecker();
         Preconditions.checkNotNull(var1, "metadataLoader cannot be null.");
         this.mMetadataLoader = var1;
      }

      protected final EmojiCompat.MetadataRepoLoader getMetadataRepoLoader() {
         return this.mMetadataLoader;
      }

      public EmojiCompat.Config registerInitCallback(EmojiCompat.InitCallback var1) {
         Preconditions.checkNotNull(var1, "initCallback cannot be null");
         if (this.mInitCallbacks == null) {
            this.mInitCallbacks = new ArraySet<>();
         }

         this.mInitCallbacks.add(var1);
         return this;
      }

      public EmojiCompat.Config setEmojiSpanIndicatorColor(int var1) {
         this.mEmojiSpanIndicatorColor = var1;
         return this;
      }

      public EmojiCompat.Config setEmojiSpanIndicatorEnabled(boolean var1) {
         this.mEmojiSpanIndicatorEnabled = var1;
         return this;
      }

      public EmojiCompat.Config setGlyphChecker(EmojiCompat.GlyphChecker var1) {
         Preconditions.checkNotNull(var1, "GlyphChecker cannot be null");
         this.mGlyphChecker = var1;
         return this;
      }

      public EmojiCompat.Config setMetadataLoadStrategy(int var1) {
         this.mMetadataLoadStrategy = var1;
         return this;
      }

      public EmojiCompat.Config setReplaceAll(boolean var1) {
         this.mReplaceAll = var1;
         return this;
      }

      public EmojiCompat.Config setUseEmojiAsDefaultStyle(boolean var1) {
         return this.setUseEmojiAsDefaultStyle(var1, null);
      }

      public EmojiCompat.Config setUseEmojiAsDefaultStyle(boolean var1, List<Integer> var2) {
         this.mUseEmojiAsDefaultStyle = var1;
         if (var1 && var2 != null) {
            this.mEmojiAsDefaultStyleExceptions = new int[var2.size()];
            int var3 = 0;

            for (Integer var4 : var2) {
               this.mEmojiAsDefaultStyleExceptions[var3] = var4;
               var3++;
            }

            Arrays.sort(this.mEmojiAsDefaultStyleExceptions);
         } else {
            this.mEmojiAsDefaultStyleExceptions = null;
         }

         return this;
      }

      public EmojiCompat.Config unregisterInitCallback(EmojiCompat.InitCallback var1) {
         Preconditions.checkNotNull(var1, "initCallback cannot be null");
         Set var2 = this.mInitCallbacks;
         if (var2 != null) {
            var2.remove(var1);
         }

         return this;
      }
   }

   public interface GlyphChecker {
      boolean hasGlyph(CharSequence var1, int var2, int var3, int var4);
   }

   public abstract static class InitCallback {
      public void onFailed(Throwable var1) {
      }

      public void onInitialized() {
      }
   }

   private static class ListenerDispatcher implements Runnable {
      private final List<EmojiCompat.InitCallback> mInitCallbacks;
      private final int mLoadState;
      private final Throwable mThrowable;

      ListenerDispatcher(EmojiCompat.InitCallback var1, int var2) {
         this(Arrays.asList(Preconditions.checkNotNull(var1, "initCallback cannot be null")), var2, null);
      }

      ListenerDispatcher(Collection<EmojiCompat.InitCallback> var1, int var2) {
         this(var1, var2, null);
      }

      ListenerDispatcher(Collection<EmojiCompat.InitCallback> var1, int var2, Throwable var3) {
         Preconditions.checkNotNull(var1, "initCallbacks cannot be null");
         this.mInitCallbacks = new ArrayList<>(var1);
         this.mLoadState = var2;
         this.mThrowable = var3;
      }

      @Override
      public void run() {
         int var3 = this.mInitCallbacks.size();
         int var4 = this.mLoadState;
         int var1 = 0;
         byte var2 = 0;
         if (var4 != 1) {
            for (int var5 = var2; var5 < var3; var5++) {
               this.mInitCallbacks.get(var5).onFailed(this.mThrowable);
            }
         } else {
            while (var1 < var3) {
               this.mInitCallbacks.get(var1).onInitialized();
               var1++;
            }
         }
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface LoadStrategy {
   }

   public interface MetadataRepoLoader {
      void load(EmojiCompat.MetadataRepoLoaderCallback var1);
   }

   public abstract static class MetadataRepoLoaderCallback {
      public abstract void onFailed(Throwable var1);

      public abstract void onLoaded(MetadataRepo var1);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ReplaceStrategy {
   }

   static class SpanFactory {
      EmojiSpan createSpan(EmojiMetadata var1) {
         return new TypefaceEmojiSpan(var1);
      }
   }
}
