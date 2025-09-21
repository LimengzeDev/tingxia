package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

public class FontRequestEmojiCompatConfig extends EmojiCompat.Config {
   private static final FontRequestEmojiCompatConfig.FontProviderHelper DEFAULT_FONTS_CONTRACT = new FontRequestEmojiCompatConfig.FontProviderHelper();

   public FontRequestEmojiCompatConfig(Context var1, FontRequest var2) {
      super(new FontRequestEmojiCompatConfig.FontRequestMetadataLoader(var1, var2, DEFAULT_FONTS_CONTRACT));
   }

   public FontRequestEmojiCompatConfig(Context var1, FontRequest var2, FontRequestEmojiCompatConfig.FontProviderHelper var3) {
      super(new FontRequestEmojiCompatConfig.FontRequestMetadataLoader(var1, var2, var3));
   }

   @Deprecated
   public FontRequestEmojiCompatConfig setHandler(Handler var1) {
      if (var1 == null) {
         return this;
      } else {
         this.setLoadingExecutor(ConcurrencyHelpers.convertHandlerToExecutor(var1));
         return this;
      }
   }

   public FontRequestEmojiCompatConfig setLoadingExecutor(Executor var1) {
      ((FontRequestEmojiCompatConfig.FontRequestMetadataLoader)this.getMetadataRepoLoader()).setExecutor(var1);
      return this;
   }

   public FontRequestEmojiCompatConfig setRetryPolicy(FontRequestEmojiCompatConfig.RetryPolicy var1) {
      ((FontRequestEmojiCompatConfig.FontRequestMetadataLoader)this.getMetadataRepoLoader()).setRetryPolicy(var1);
      return this;
   }

   public static class ExponentialBackoffRetryPolicy extends FontRequestEmojiCompatConfig.RetryPolicy {
      private long mRetryOrigin;
      private final long mTotalMs;

      public ExponentialBackoffRetryPolicy(long var1) {
         this.mTotalMs = var1;
      }

      @Override
      public long getRetryDelay() {
         if (this.mRetryOrigin == 0L) {
            this.mRetryOrigin = SystemClock.uptimeMillis();
            return 0L;
         } else {
            long var1 = SystemClock.uptimeMillis() - this.mRetryOrigin;
            return var1 > this.mTotalMs ? -1L : Math.min(Math.max(var1, 1000L), this.mTotalMs - var1);
         }
      }
   }

   public static class FontProviderHelper {
      public Typeface buildTypeface(Context var1, FontsContractCompat.FontInfo var2) throws NameNotFoundException {
         return FontsContractCompat.buildTypeface(var1, null, new FontsContractCompat.FontInfo[]{var2});
      }

      public FontsContractCompat.FontFamilyResult fetchFonts(Context var1, FontRequest var2) throws NameNotFoundException {
         return FontsContractCompat.fetchFonts(var1, null, var2);
      }

      public void registerObserver(Context var1, Uri var2, ContentObserver var3) {
         var1.getContentResolver().registerContentObserver(var2, false, var3);
      }

      public void unregisterObserver(Context var1, ContentObserver var2) {
         var1.getContentResolver().unregisterContentObserver(var2);
      }
   }

   private static class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {
      private static final String S_TRACE_BUILD_TYPEFACE = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
      EmojiCompat.MetadataRepoLoaderCallback mCallback;
      private final Context mContext;
      private Executor mExecutor;
      private final FontRequestEmojiCompatConfig.FontProviderHelper mFontProviderHelper;
      private final Object mLock = new Object();
      private Handler mMainHandler;
      private Runnable mMainHandlerLoadCallback;
      private ThreadPoolExecutor mMyThreadPoolExecutor;
      private ContentObserver mObserver;
      private final FontRequest mRequest;
      private FontRequestEmojiCompatConfig.RetryPolicy mRetryPolicy;

      FontRequestMetadataLoader(Context var1, FontRequest var2, FontRequestEmojiCompatConfig.FontProviderHelper var3) {
         Preconditions.checkNotNull(var1, "Context cannot be null");
         Preconditions.checkNotNull(var2, "FontRequest cannot be null");
         this.mContext = var1.getApplicationContext();
         this.mRequest = var2;
         this.mFontProviderHelper = var3;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void cleanUp() {
         Object var1 = this.mLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label356: {
            ContentObserver var2;
            try {
               this.mCallback = null;
               var2 = this.mObserver;
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var10001 = false;
               break label356;
            }

            if (var2 != null) {
               try {
                  this.mFontProviderHelper.unregisterObserver(this.mContext, var2);
                  this.mObserver = null;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var78 = false;
                  break label356;
               }
            }

            try {
               var75 = this.mMainHandler;
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var79 = false;
               break label356;
            }

            if (var75 != null) {
               try {
                  var75.removeCallbacks(this.mMainHandlerLoadCallback);
               } catch (Throwable var71) {
                  var10000 = var71;
                  boolean var80 = false;
                  break label356;
               }
            }

            try {
               this.mMainHandler = null;
               var76 = this.mMyThreadPoolExecutor;
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var81 = false;
               break label356;
            }

            if (var76 != null) {
               try {
                  var76.shutdown();
               } catch (Throwable var69) {
                  var10000 = var69;
                  boolean var82 = false;
                  break label356;
               }
            }

            label331:
            try {
               this.mExecutor = null;
               this.mMyThreadPoolExecutor = null;
               // $VF: monitorexit
               return;
            } catch (Throwable var68) {
               var10000 = var68;
               boolean var83 = false;
               break label331;
            }
         }

         while (true) {
            Throwable var77 = var10000;

            try {
               // $VF: monitorexit
               throw var77;
            } catch (Throwable var67) {
               var10000 = var67;
               boolean var84 = false;
               continue;
            }
         }
      }

      private FontsContractCompat.FontInfo retrieveFontInfo() {
         FontsContractCompat.FontFamilyResult var2;
         try {
            var2 = this.mFontProviderHelper.fetchFonts(this.mContext, this.mRequest);
         } catch (NameNotFoundException var3) {
            throw new RuntimeException("provider not found", var3);
         }

         if (var2.getStatusCode() == 0) {
            FontsContractCompat.FontInfo[] var4 = var2.getFonts();
            if (var4 != null && var4.length != 0) {
               return var4[0];
            } else {
               throw new RuntimeException("fetchFonts failed (empty result)");
            }
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("fetchFonts failed (");
            var1.append(var2.getStatusCode());
            var1.append(")");
            throw new RuntimeException(var1.toString());
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void scheduleRetry(Uri var1, long var2) {
         Object var6 = this.mLock;
         synchronized (var6){} // $VF: monitorenter 

         Throwable var10000;
         label250: {
            Handler var5;
            try {
               var5 = this.mMainHandler;
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var10001 = false;
               break label250;
            }

            Handler var4 = var5;
            if (var5 == null) {
               try {
                  var4 = ConcurrencyHelpers.mainHandlerAsync();
                  this.mMainHandler = var4;
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var52 = false;
                  break label250;
               }
            }

            try {
               if (this.mObserver == null) {
                  ContentObserver var51 = new ContentObserver(this, var4) {
                     final FontRequestEmojiCompatConfig.FontRequestMetadataLoader this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onChange(boolean var1, Uri var2) {
                        this.this$0.loadInternal();
                     }
                  };
                  this.mObserver = var51;
                  this.mFontProviderHelper.registerObserver(this.mContext, var1, var51);
               }
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var53 = false;
               break label250;
            }

            try {
               if (this.mMainHandlerLoadCallback == null) {
                  FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1 var49 = new FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1(
                     this
                  );
                  this.mMainHandlerLoadCallback = var49;
               }
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var54 = false;
               break label250;
            }

            label233:
            try {
               var4.postDelayed(this.mMainHandlerLoadCallback, var2);
               // $VF: monitorexit
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var55 = false;
               break label233;
            }
         }

         while (true) {
            Throwable var50 = var10000;

            try {
               // $VF: monitorexit
               throw var50;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var56 = false;
               continue;
            }
         }
      }

      void createMetadata() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 004: astore 4
         // 006: aload 4
         // 008: monitorenter
         // 009: aload 0
         // 00a: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mCallback Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;
         // 00d: ifnonnull 014
         // 010: aload 4
         // 012: monitorexit
         // 013: return
         // 014: aload 4
         // 016: monitorexit
         // 017: aload 0
         // 018: invokespecial androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.retrieveFontInfo ()Landroidx/core/provider/FontsContractCompat$FontInfo;
         // 01b: astore 5
         // 01d: aload 5
         // 01f: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getResultCode ()I
         // 022: istore 1
         // 023: iload 1
         // 024: bipush 2
         // 025: if_icmpne 064
         // 028: aload 0
         // 029: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 02c: astore 4
         // 02e: aload 4
         // 030: monitorenter
         // 031: aload 0
         // 032: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mRetryPolicy Landroidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy;
         // 035: astore 6
         // 037: aload 6
         // 039: ifnull 056
         // 03c: aload 6
         // 03e: invokevirtual androidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy.getRetryDelay ()J
         // 041: lstore 2
         // 042: lload 2
         // 043: lconst_0
         // 044: lcmp
         // 045: iflt 056
         // 048: aload 0
         // 049: aload 5
         // 04b: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getUri ()Landroid/net/Uri;
         // 04e: lload 2
         // 04f: invokespecial androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.scheduleRetry (Landroid/net/Uri;J)V
         // 052: aload 4
         // 054: monitorexit
         // 055: return
         // 056: aload 4
         // 058: monitorexit
         // 059: goto 064
         // 05c: astore 5
         // 05e: aload 4
         // 060: monitorexit
         // 061: aload 5
         // 063: athrow
         // 064: iload 1
         // 065: ifne 0e5
         // 068: ldc "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
         // 06a: invokestatic androidx/core/os/TraceCompat.beginSection (Ljava/lang/String;)V
         // 06d: aload 0
         // 06e: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mFontProviderHelper Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper;
         // 071: aload 0
         // 072: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mContext Landroid/content/Context;
         // 075: aload 5
         // 077: invokevirtual androidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper.buildTypeface (Landroid/content/Context;Landroidx/core/provider/FontsContractCompat$FontInfo;)Landroid/graphics/Typeface;
         // 07a: astore 4
         // 07c: aload 0
         // 07d: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mContext Landroid/content/Context;
         // 080: aconst_null
         // 081: aload 5
         // 083: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getUri ()Landroid/net/Uri;
         // 086: invokestatic androidx/core/graphics/TypefaceCompatUtil.mmap (Landroid/content/Context;Landroid/os/CancellationSignal;Landroid/net/Uri;)Ljava/nio/ByteBuffer;
         // 089: astore 5
         // 08b: aload 5
         // 08d: ifnull 0ce
         // 090: aload 4
         // 092: ifnull 0ce
         // 095: aload 4
         // 097: aload 5
         // 099: invokestatic androidx/emoji2/text/MetadataRepo.create (Landroid/graphics/Typeface;Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/MetadataRepo;
         // 09c: astore 5
         // 09e: invokestatic androidx/core/os/TraceCompat.endSection ()V
         // 0a1: aload 0
         // 0a2: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 0a5: astore 4
         // 0a7: aload 4
         // 0a9: monitorenter
         // 0aa: aload 0
         // 0ab: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mCallback Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;
         // 0ae: astore 6
         // 0b0: aload 6
         // 0b2: ifnull 0bc
         // 0b5: aload 6
         // 0b7: aload 5
         // 0b9: invokevirtual androidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback.onLoaded (Landroidx/emoji2/text/MetadataRepo;)V
         // 0bc: aload 4
         // 0be: monitorexit
         // 0bf: aload 0
         // 0c0: invokespecial androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.cleanUp ()V
         // 0c3: goto 13c
         // 0c6: astore 5
         // 0c8: aload 4
         // 0ca: monitorexit
         // 0cb: aload 5
         // 0cd: athrow
         // 0ce: new java/lang/RuntimeException
         // 0d1: astore 4
         // 0d3: aload 4
         // 0d5: ldc "Unable to open file."
         // 0d7: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
         // 0da: aload 4
         // 0dc: athrow
         // 0dd: astore 4
         // 0df: invokestatic androidx/core/os/TraceCompat.endSection ()V
         // 0e2: aload 4
         // 0e4: athrow
         // 0e5: new java/lang/RuntimeException
         // 0e8: astore 5
         // 0ea: new java/lang/StringBuilder
         // 0ed: astore 4
         // 0ef: aload 4
         // 0f1: invokespecial java/lang/StringBuilder.<init> ()V
         // 0f4: aload 4
         // 0f6: ldc "fetchFonts result is not OK. ("
         // 0f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0fb: pop
         // 0fc: aload 4
         // 0fe: iload 1
         // 0ff: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // 102: pop
         // 103: aload 4
         // 105: ldc ")"
         // 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 10a: pop
         // 10b: aload 5
         // 10d: aload 4
         // 10f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 112: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
         // 115: aload 5
         // 117: athrow
         // 118: astore 5
         // 11a: aload 0
         // 11b: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 11e: astore 4
         // 120: aload 4
         // 122: monitorenter
         // 123: aload 0
         // 124: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mCallback Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;
         // 127: astore 6
         // 129: aload 6
         // 12b: ifnull 135
         // 12e: aload 6
         // 130: aload 5
         // 132: invokevirtual androidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback.onFailed (Ljava/lang/Throwable;)V
         // 135: aload 4
         // 137: monitorexit
         // 138: aload 0
         // 139: invokespecial androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.cleanUp ()V
         // 13c: return
         // 13d: astore 5
         // 13f: aload 4
         // 141: monitorexit
         // 142: aload 5
         // 144: athrow
         // 145: astore 5
         // 147: aload 4
         // 149: monitorexit
         // 14a: aload 5
         // 14c: athrow
      }

      @Override
      public void load(EmojiCompat.MetadataRepoLoaderCallback param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: ldc "LoaderCallback cannot be null"
         // 03: invokestatic androidx/core/util/Preconditions.checkNotNull (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 06: pop
         // 07: aload 0
         // 08: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 0b: astore 2
         // 0c: aload 2
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: aload 1
         // 10: putfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mCallback Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;
         // 13: aload 2
         // 14: monitorexit
         // 15: aload 0
         // 16: invokevirtual androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.loadInternal ()V
         // 19: return
         // 1a: astore 1
         // 1b: aload 2
         // 1c: monitorexit
         // 1d: aload 1
         // 1e: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void loadInternal() {
         Object var1 = this.mLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label145: {
            try {
               if (this.mCallback == null) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label145;
            }

            try {
               if (this.mExecutor == null) {
                  ThreadPoolExecutor var2 = ConcurrencyHelpers.createBackgroundPriorityExecutor("emojiCompat");
                  this.mMyThreadPoolExecutor = var2;
                  this.mExecutor = var2;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var26 = false;
               break label145;
            }

            label135:
            try {
               Executor var3 = this.mExecutor;
               FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0 var25 = new FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0(
                  this
               );
               var3.execute(var25);
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label135;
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
      }

      public void setExecutor(Executor param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mExecutor Ljava/util/concurrent/Executor;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      public void setRetryPolicy(FontRequestEmojiCompatConfig.RetryPolicy param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield androidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader.mRetryPolicy Landroidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }
   }

   public abstract static class RetryPolicy {
      public abstract long getRetryDelay();
   }
}
