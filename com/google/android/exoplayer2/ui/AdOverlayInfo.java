package com.google.android.exoplayer2.ui;

import android.view.View;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class AdOverlayInfo {
   public static final int PURPOSE_CLOSE_AD = 2;
   public static final int PURPOSE_CONTROLS = 1;
   public static final int PURPOSE_NOT_VISIBLE = 4;
   public static final int PURPOSE_OTHER = 3;
   public final int purpose;
   public final String reasonDetail;
   public final View view;

   @Deprecated
   public AdOverlayInfo(View var1, int var2) {
      this(var1, var2, null);
   }

   @Deprecated
   public AdOverlayInfo(View var1, int var2, String var3) {
      this.view = var1;
      this.purpose = var2;
      this.reasonDetail = var3;
   }

   public static final class Builder {
      private String detailedReason;
      private final int purpose;
      private final View view;

      public Builder(View var1, int var2) {
         this.view = var1;
         this.purpose = var2;
      }

      public AdOverlayInfo build() {
         return new AdOverlayInfo(this.view, this.purpose, this.detailedReason);
      }

      public AdOverlayInfo.Builder setDetailedReason(String var1) {
         this.detailedReason = var1;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface Purpose {
   }
}
