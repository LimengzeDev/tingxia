package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class ExoPlaybackException extends PlaybackException {
   public static final Bundleable.Creator<ExoPlaybackException> CREATOR = ExoPlaybackException$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_IS_RECOVERABLE = 1006;
   private static final int FIELD_RENDERER_FORMAT = 1004;
   private static final int FIELD_RENDERER_FORMAT_SUPPORT = 1005;
   private static final int FIELD_RENDERER_INDEX = 1003;
   private static final int FIELD_RENDERER_NAME = 1002;
   private static final int FIELD_TYPE = 1001;
   public static final int TYPE_REMOTE = 3;
   public static final int TYPE_RENDERER = 1;
   public static final int TYPE_SOURCE = 0;
   public static final int TYPE_UNEXPECTED = 2;
   final boolean isRecoverable;
   public final MediaPeriodId mediaPeriodId;
   public final Format rendererFormat;
   public final int rendererFormatSupport;
   public final int rendererIndex;
   public final String rendererName;
   public final int type;

   private ExoPlaybackException(int var1, Throwable var2, int var3) {
      this(var1, var2, null, var3, null, -1, null, 4, false);
   }

   private ExoPlaybackException(int var1, Throwable var2, String var3, int var4, String var5, int var6, Format var7, int var8, boolean var9) {
      this(deriveMessage(var1, var3, var5, var6, var7, var8), var2, var4, var1, var5, var6, var7, var8, null, SystemClock.elapsedRealtime(), var9);
   }

   private ExoPlaybackException(Bundle var1) {
      super(var1);
      this.type = var1.getInt(keyForField(1001), 2);
      this.rendererName = var1.getString(keyForField(1002));
      this.rendererIndex = var1.getInt(keyForField(1003), -1);
      this.rendererFormat = (Format)BundleableUtil.fromNullableBundle(Format.CREATOR, var1.getBundle(keyForField(1004)));
      this.rendererFormatSupport = var1.getInt(keyForField(1005), 4);
      this.isRecoverable = var1.getBoolean(keyForField(1006), false);
      this.mediaPeriodId = null;
   }

   private ExoPlaybackException(
      String var1, Throwable var2, int var3, int var4, String var5, int var6, Format var7, int var8, MediaPeriodId var9, long var10, boolean var12
   ) {
      super(var1, var2, var3, var10);
      boolean var14 = false;
      boolean var13;
      if (var12 && var4 != 1) {
         var13 = false;
      } else {
         var13 = true;
      }

      label16: {
         Assertions.checkArgument(var13);
         if (var2 == null) {
            var13 = var14;
            if (var4 != 3) {
               break label16;
            }
         }

         var13 = true;
      }

      Assertions.checkArgument(var13);
      this.type = var4;
      this.rendererName = var5;
      this.rendererIndex = var6;
      this.rendererFormat = var7;
      this.rendererFormatSupport = var8;
      this.mediaPeriodId = var9;
      this.isRecoverable = var12;
   }

   public static ExoPlaybackException createForRemote(String var0) {
      return new ExoPlaybackException(3, null, var0, 1001, null, -1, null, 4, false);
   }

   public static ExoPlaybackException createForRenderer(Throwable var0, String var1, int var2, Format var3, int var4, boolean var5, int var6) {
      if (var3 == null) {
         var4 = 4;
      }

      return new ExoPlaybackException(1, var0, null, var6, var1, var2, var3, var4, var5);
   }

   public static ExoPlaybackException createForSource(IOException var0, int var1) {
      return new ExoPlaybackException(0, var0, var1);
   }

   @Deprecated
   public static ExoPlaybackException createForUnexpected(RuntimeException var0) {
      return createForUnexpected(var0, 1000);
   }

   public static ExoPlaybackException createForUnexpected(RuntimeException var0, int var1) {
      return new ExoPlaybackException(2, var0, var1);
   }

   private static String deriveMessage(int var0, String var1, String var2, int var3, Format var4, int var5) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 3) {
               var2 = "Unexpected runtime error";
            } else {
               var2 = "Remote error";
            }
         } else {
            String var10 = String.valueOf(var4);
            String var6 = Util.getFormatSupportString(var5);
            StringBuilder var7 = new StringBuilder(String.valueOf(var2).length() + 53 + String.valueOf(var10).length() + String.valueOf(var6).length());
            var7.append(var2);
            var7.append(" error, index=");
            var7.append(var3);
            var7.append(", format=");
            var7.append(var10);
            var7.append(", format_supported=");
            var7.append(var6);
            var2 = var7.toString();
         }
      } else {
         var2 = "Source error";
      }

      String var11 = var2;
      if (!TextUtils.isEmpty(var1)) {
         var2 = String.valueOf(var2);
         StringBuilder var12 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var1).length());
         var12.append(var2);
         var12.append(": ");
         var12.append(var1);
         var11 = var12.toString();
      }

      return var11;
   }

   ExoPlaybackException copyWithMediaPeriodId(MediaPeriodId var1) {
      return new ExoPlaybackException(
         (String)Util.castNonNull(this.getMessage()),
         this.getCause(),
         this.errorCode,
         this.type,
         this.rendererName,
         this.rendererIndex,
         this.rendererFormat,
         this.rendererFormatSupport,
         var1,
         this.timestampMs,
         this.isRecoverable
      );
   }

   @Override
   public boolean errorInfoEquals(PlaybackException var1) {
      boolean var2 = super.errorInfoEquals(var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ExoPlaybackException var4 = (ExoPlaybackException)Util.castNonNull(var1);
         var2 = var3;
         if (this.type == var4.type) {
            var2 = var3;
            if (Util.areEqual(this.rendererName, var4.rendererName)) {
               var2 = var3;
               if (this.rendererIndex == var4.rendererIndex) {
                  var2 = var3;
                  if (Util.areEqual(this.rendererFormat, var4.rendererFormat)) {
                     var2 = var3;
                     if (this.rendererFormatSupport == var4.rendererFormatSupport) {
                        var2 = var3;
                        if (Util.areEqual(this.mediaPeriodId, var4.mediaPeriodId)) {
                           var2 = var3;
                           if (this.isRecoverable == var4.isRecoverable) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   public Exception getRendererException() {
      int var1 = this.type;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      Assertions.checkState(var2);
      return (Exception)Assertions.checkNotNull(this.getCause());
   }

   public IOException getSourceException() {
      boolean var1;
      if (this.type == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      return (IOException)Assertions.checkNotNull(this.getCause());
   }

   public RuntimeException getUnexpectedException() {
      boolean var1;
      if (this.type == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      return (RuntimeException)Assertions.checkNotNull(this.getCause());
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = super.toBundle();
      var1.putInt(keyForField(1001), this.type);
      var1.putString(keyForField(1002), this.rendererName);
      var1.putInt(keyForField(1003), this.rendererIndex);
      var1.putBundle(keyForField(1004), BundleableUtil.toNullableBundle(this.rendererFormat));
      var1.putInt(keyForField(1005), this.rendererFormatSupport);
      var1.putBoolean(keyForField(1006), this.isRecoverable);
      return var1;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface Type {
   }
}
