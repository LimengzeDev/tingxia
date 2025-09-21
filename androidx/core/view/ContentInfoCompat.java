package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipData.Item;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.util.Pair;
import android.view.ContentInfo;
import androidx.core.util.Preconditions;
import androidx.core.util.Predicate;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ContentInfoCompat {
   public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
   public static final int SOURCE_APP = 0;
   public static final int SOURCE_AUTOFILL = 4;
   public static final int SOURCE_CLIPBOARD = 1;
   public static final int SOURCE_DRAG_AND_DROP = 3;
   public static final int SOURCE_INPUT_METHOD = 2;
   public static final int SOURCE_PROCESS_TEXT = 5;
   private final ContentInfoCompat.Compat mCompat;

   ContentInfoCompat(ContentInfoCompat.Compat var1) {
      this.mCompat = var1;
   }

   static ClipData buildClipData(ClipDescription var0, List<Item> var1) {
      ClipData var3 = new ClipData(new ClipDescription(var0), (Item)var1.get(0));

      for (int var2 = 1; var2 < var1.size(); var2++) {
         var3.addItem((Item)var1.get(var2));
      }

      return var3;
   }

   static String flagsToString(int var0) {
      return (var0 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(var0);
   }

   static Pair<ClipData, ClipData> partition(ClipData var0, Predicate<Item> var1) {
      int var2 = 0;
      ArrayList var4 = null;

      ArrayList var3;
      for (var3 = null; var2 < var0.getItemCount(); var2++) {
         Item var6 = var0.getItemAt(var2);
         if (var1.test(var6)) {
            ArrayList var5 = var4;
            if (var4 == null) {
               var5 = new ArrayList();
            }

            var5.add(var6);
            var4 = var5;
         } else {
            ArrayList var7 = var3;
            if (var3 == null) {
               var7 = new ArrayList();
            }

            var7.add(var6);
            var3 = var7;
         }
      }

      if (var4 == null) {
         return Pair.create(null, var0);
      } else {
         return var3 == null ? Pair.create(var0, null) : Pair.create(buildClipData(var0.getDescription(), var4), buildClipData(var0.getDescription(), var3));
      }
   }

   public static Pair<ContentInfo, ContentInfo> partition(ContentInfo var0, java.util.function.Predicate<Item> var1) {
      return ContentInfoCompat.Api31Impl.partition(var0, var1);
   }

   static String sourceToString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     return var0 != 5 ? String.valueOf(var0) : "SOURCE_PROCESS_TEXT";
                  } else {
                     return "SOURCE_AUTOFILL";
                  }
               } else {
                  return "SOURCE_DRAG_AND_DROP";
               }
            } else {
               return "SOURCE_INPUT_METHOD";
            }
         } else {
            return "SOURCE_CLIPBOARD";
         }
      } else {
         return "SOURCE_APP";
      }
   }

   public static ContentInfoCompat toContentInfoCompat(ContentInfo var0) {
      return new ContentInfoCompat(new ContentInfoCompat.Compat31Impl(var0));
   }

   public ClipData getClip() {
      return this.mCompat.getClip();
   }

   public Bundle getExtras() {
      return this.mCompat.getExtras();
   }

   public int getFlags() {
      return this.mCompat.getFlags();
   }

   public Uri getLinkUri() {
      return this.mCompat.getLinkUri();
   }

   public int getSource() {
      return this.mCompat.getSource();
   }

   public Pair<ContentInfoCompat, ContentInfoCompat> partition(Predicate<Item> var1) {
      ClipData var5 = this.mCompat.getClip();
      int var2 = var5.getItemCount();
      ContentInfoCompat var4 = null;
      if (var2 == 1) {
         boolean var3 = var1.test(var5.getItemAt(0));
         ContentInfoCompat var7;
         if (var3) {
            var7 = this;
         } else {
            var7 = null;
         }

         if (!var3) {
            var4 = this;
         }

         return Pair.create(var7, var4);
      } else {
         Pair var6 = partition(var5, var1);
         if (var6.first == null) {
            return Pair.create(null, this);
         } else {
            return var6.second == null
               ? Pair.create(this, null)
               : Pair.create(
                  new ContentInfoCompat.Builder(this).setClip((ClipData)var6.first).build(),
                  new ContentInfoCompat.Builder(this).setClip((ClipData)var6.second).build()
               );
         }
      }
   }

   public ContentInfo toContentInfo() {
      return this.mCompat.getWrapped();
   }

   @Override
   public String toString() {
      return this.mCompat.toString();
   }

   private static final class Api31Impl {
      public static Pair<ContentInfo, ContentInfo> partition(ContentInfo var0, java.util.function.Predicate<Item> var1) {
         ClipData var3 = var0.getClip();
         if (var3.getItemCount() == 1) {
            boolean var2 = var1.test(var3.getItemAt(0));
            ContentInfo var5;
            if (var2) {
               var5 = var0;
            } else {
               var5 = null;
            }

            if (var2) {
               var0 = null;
            }

            return Pair.create(var5, var0);
         } else {
            Objects.requireNonNull(var1);
            Pair var4 = ContentInfoCompat.partition(var3, new ContentInfoCompat$Api31Impl$$ExternalSyntheticLambda0(var1));
            if (var4.first == null) {
               return Pair.create(null, var0);
            } else {
               return var4.second == null
                  ? Pair.create(var0, null)
                  : Pair.create(
                     new android.view.ContentInfo.Builder(var0).setClip((ClipData)var4.first).build(),
                     new android.view.ContentInfo.Builder(var0).setClip((ClipData)var4.second).build()
                  );
            }
         }
      }
   }

   public static final class Builder {
      private final ContentInfoCompat.BuilderCompat mBuilderCompat;

      public Builder(ClipData var1, int var2) {
         if (VERSION.SDK_INT >= 31) {
            this.mBuilderCompat = new ContentInfoCompat.BuilderCompat31Impl(var1, var2);
         } else {
            this.mBuilderCompat = new ContentInfoCompat.BuilderCompatImpl(var1, var2);
         }
      }

      public Builder(ContentInfoCompat var1) {
         if (VERSION.SDK_INT >= 31) {
            this.mBuilderCompat = new ContentInfoCompat.BuilderCompat31Impl(var1);
         } else {
            this.mBuilderCompat = new ContentInfoCompat.BuilderCompatImpl(var1);
         }
      }

      public ContentInfoCompat build() {
         return this.mBuilderCompat.build();
      }

      public ContentInfoCompat.Builder setClip(ClipData var1) {
         this.mBuilderCompat.setClip(var1);
         return this;
      }

      public ContentInfoCompat.Builder setExtras(Bundle var1) {
         this.mBuilderCompat.setExtras(var1);
         return this;
      }

      public ContentInfoCompat.Builder setFlags(int var1) {
         this.mBuilderCompat.setFlags(var1);
         return this;
      }

      public ContentInfoCompat.Builder setLinkUri(Uri var1) {
         this.mBuilderCompat.setLinkUri(var1);
         return this;
      }

      public ContentInfoCompat.Builder setSource(int var1) {
         this.mBuilderCompat.setSource(var1);
         return this;
      }
   }

   private interface BuilderCompat {
      ContentInfoCompat build();

      void setClip(ClipData var1);

      void setExtras(Bundle var1);

      void setFlags(int var1);

      void setLinkUri(Uri var1);

      void setSource(int var1);
   }

   private static final class BuilderCompat31Impl implements ContentInfoCompat.BuilderCompat {
      private final android.view.ContentInfo.Builder mPlatformBuilder;

      BuilderCompat31Impl(ClipData var1, int var2) {
         this.mPlatformBuilder = new android.view.ContentInfo.Builder(var1, var2);
      }

      BuilderCompat31Impl(ContentInfoCompat var1) {
         this.mPlatformBuilder = new android.view.ContentInfo.Builder(var1.toContentInfo());
      }

      @Override
      public ContentInfoCompat build() {
         return new ContentInfoCompat(new ContentInfoCompat.Compat31Impl(this.mPlatformBuilder.build()));
      }

      @Override
      public void setClip(ClipData var1) {
         this.mPlatformBuilder.setClip(var1);
      }

      @Override
      public void setExtras(Bundle var1) {
         this.mPlatformBuilder.setExtras(var1);
      }

      @Override
      public void setFlags(int var1) {
         this.mPlatformBuilder.setFlags(var1);
      }

      @Override
      public void setLinkUri(Uri var1) {
         this.mPlatformBuilder.setLinkUri(var1);
      }

      @Override
      public void setSource(int var1) {
         this.mPlatformBuilder.setSource(var1);
      }
   }

   private static final class BuilderCompatImpl implements ContentInfoCompat.BuilderCompat {
      ClipData mClip;
      Bundle mExtras;
      int mFlags;
      Uri mLinkUri;
      int mSource;

      BuilderCompatImpl(ClipData var1, int var2) {
         this.mClip = var1;
         this.mSource = var2;
      }

      BuilderCompatImpl(ContentInfoCompat var1) {
         this.mClip = var1.getClip();
         this.mSource = var1.getSource();
         this.mFlags = var1.getFlags();
         this.mLinkUri = var1.getLinkUri();
         this.mExtras = var1.getExtras();
      }

      @Override
      public ContentInfoCompat build() {
         return new ContentInfoCompat(new ContentInfoCompat.CompatImpl(this));
      }

      @Override
      public void setClip(ClipData var1) {
         this.mClip = var1;
      }

      @Override
      public void setExtras(Bundle var1) {
         this.mExtras = var1;
      }

      @Override
      public void setFlags(int var1) {
         this.mFlags = var1;
      }

      @Override
      public void setLinkUri(Uri var1) {
         this.mLinkUri = var1;
      }

      @Override
      public void setSource(int var1) {
         this.mSource = var1;
      }
   }

   private interface Compat {
      ClipData getClip();

      Bundle getExtras();

      int getFlags();

      Uri getLinkUri();

      int getSource();

      ContentInfo getWrapped();
   }

   private static final class Compat31Impl implements ContentInfoCompat.Compat {
      private final ContentInfo mWrapped;

      Compat31Impl(ContentInfo var1) {
         this.mWrapped = Preconditions.checkNotNull(var1);
      }

      @Override
      public ClipData getClip() {
         return this.mWrapped.getClip();
      }

      @Override
      public Bundle getExtras() {
         return this.mWrapped.getExtras();
      }

      @Override
      public int getFlags() {
         return this.mWrapped.getFlags();
      }

      @Override
      public Uri getLinkUri() {
         return this.mWrapped.getLinkUri();
      }

      @Override
      public int getSource() {
         return this.mWrapped.getSource();
      }

      @Override
      public ContentInfo getWrapped() {
         return this.mWrapped;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ContentInfoCompat{");
         var1.append(this.mWrapped);
         var1.append("}");
         return var1.toString();
      }
   }

   private static final class CompatImpl implements ContentInfoCompat.Compat {
      private final ClipData mClip;
      private final Bundle mExtras;
      private final int mFlags;
      private final Uri mLinkUri;
      private final int mSource;

      CompatImpl(ContentInfoCompat.BuilderCompatImpl var1) {
         this.mClip = Preconditions.checkNotNull(var1.mClip);
         this.mSource = Preconditions.checkArgumentInRange(var1.mSource, 0, 5, "source");
         this.mFlags = Preconditions.checkFlagsArgument(var1.mFlags, 1);
         this.mLinkUri = var1.mLinkUri;
         this.mExtras = var1.mExtras;
      }

      @Override
      public ClipData getClip() {
         return this.mClip;
      }

      @Override
      public Bundle getExtras() {
         return this.mExtras;
      }

      @Override
      public int getFlags() {
         return this.mFlags;
      }

      @Override
      public Uri getLinkUri() {
         return this.mLinkUri;
      }

      @Override
      public int getSource() {
         return this.mSource;
      }

      @Override
      public ContentInfo getWrapped() {
         return null;
      }

      @Override
      public String toString() {
         StringBuilder var3 = new StringBuilder();
         var3.append("ContentInfoCompat{clip=");
         var3.append(this.mClip.getDescription());
         var3.append(", source=");
         var3.append(ContentInfoCompat.sourceToString(this.mSource));
         var3.append(", flags=");
         var3.append(ContentInfoCompat.flagsToString(this.mFlags));
         Uri var1 = this.mLinkUri;
         String var2 = "";
         String var4;
         if (var1 == null) {
            var4 = "";
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(", hasLinkUri(");
            var5.append(this.mLinkUri.toString().length());
            var5.append(")");
            var4 = var5.toString();
         }

         var3.append(var4);
         String var6;
         if (this.mExtras == null) {
            var6 = var2;
         } else {
            var6 = ", hasExtras";
         }

         var3.append(var6);
         var3.append("}");
         return var3.toString();
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Flags {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Source {
   }
}
