package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

public final class MediaDescriptionCompat implements Parcelable {
   public static final long BT_FOLDER_TYPE_ALBUMS = 2L;
   public static final long BT_FOLDER_TYPE_ARTISTS = 3L;
   public static final long BT_FOLDER_TYPE_GENRES = 4L;
   public static final long BT_FOLDER_TYPE_MIXED = 0L;
   public static final long BT_FOLDER_TYPE_PLAYLISTS = 5L;
   public static final long BT_FOLDER_TYPE_TITLES = 1L;
   public static final long BT_FOLDER_TYPE_YEARS = 6L;
   public static final Creator<MediaDescriptionCompat> CREATOR = new Creator<MediaDescriptionCompat>() {
      public MediaDescriptionCompat createFromParcel(Parcel var1) {
         return VERSION.SDK_INT < 21
            ? new MediaDescriptionCompat(var1)
            : MediaDescriptionCompat.fromMediaDescription(MediaDescription.CREATOR.createFromParcel(var1));
      }

      public MediaDescriptionCompat[] newArray(int var1) {
         return new MediaDescriptionCompat[var1];
      }
   };
   public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
   public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
   public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
   public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
   public static final long STATUS_DOWNLOADED = 2L;
   public static final long STATUS_DOWNLOADING = 1L;
   public static final long STATUS_NOT_DOWNLOADED = 0L;
   private static final String TAG = "MediaDescriptionCompat";
   private final CharSequence mDescription;
   private MediaDescription mDescriptionFwk;
   private final Bundle mExtras;
   private final Bitmap mIcon;
   private final Uri mIconUri;
   private final String mMediaId;
   private final Uri mMediaUri;
   private final CharSequence mSubtitle;
   private final CharSequence mTitle;

   MediaDescriptionCompat(Parcel var1) {
      this.mMediaId = var1.readString();
      this.mTitle = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      this.mSubtitle = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      this.mDescription = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      ClassLoader var2 = this.getClass().getClassLoader();
      this.mIcon = (Bitmap)var1.readParcelable(var2);
      this.mIconUri = (Uri)var1.readParcelable(var2);
      this.mExtras = var1.readBundle(var2);
      this.mMediaUri = (Uri)var1.readParcelable(var2);
   }

   MediaDescriptionCompat(String var1, CharSequence var2, CharSequence var3, CharSequence var4, Bitmap var5, Uri var6, Bundle var7, Uri var8) {
      this.mMediaId = var1;
      this.mTitle = var2;
      this.mSubtitle = var3;
      this.mDescription = var4;
      this.mIcon = var5;
      this.mIconUri = var6;
      this.mExtras = var7;
      this.mMediaUri = var8;
   }

   public static MediaDescriptionCompat fromMediaDescription(Object var0) {
      Object var3 = null;
      Object var2 = null;
      MediaDescriptionCompat var1 = (MediaDescriptionCompat)var3;
      if (var0 != null) {
         var1 = (MediaDescriptionCompat)var3;
         if (VERSION.SDK_INT >= 21) {
            MediaDescriptionCompat.Builder var4 = new MediaDescriptionCompat.Builder();
            var3 = (MediaDescription)var0;
            var4.setMediaId(MediaDescriptionCompat.Api21Impl.getMediaId((MediaDescription)var3));
            var4.setTitle(MediaDescriptionCompat.Api21Impl.getTitle((MediaDescription)var3));
            var4.setSubtitle(MediaDescriptionCompat.Api21Impl.getSubtitle((MediaDescription)var3));
            var4.setDescription(MediaDescriptionCompat.Api21Impl.getDescription((MediaDescription)var3));
            var4.setIconBitmap(MediaDescriptionCompat.Api21Impl.getIconBitmap((MediaDescription)var3));
            var4.setIconUri(MediaDescriptionCompat.Api21Impl.getIconUri((MediaDescription)var3));
            Bundle var6 = MediaDescriptionCompat.Api21Impl.getExtras((MediaDescription)var3);
            var0 = var6;
            if (var6 != null) {
               var0 = MediaSessionCompat.unparcelWithClassLoader(var6);
            }

            Uri var7;
            if (var0 != null) {
               var7 = (Uri)var0.getParcelable("android.support.v4.media.description.MEDIA_URI");
            } else {
               var7 = null;
            }

            if (var7 != null) {
               if (var0.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && var0.size() == 2) {
                  var0 = (Bundle)var2;
               } else {
                  var0.remove("android.support.v4.media.description.MEDIA_URI");
                  var0.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
               }
            }

            var4.setExtras(var0);
            if (var7 != null) {
               var4.setMediaUri(var7);
            } else if (VERSION.SDK_INT >= 23) {
               var4.setMediaUri(MediaDescriptionCompat.Api23Impl.getMediaUri((MediaDescription)var3));
            }

            var1 = var4.build();
            var1.mDescriptionFwk = (MediaDescription)var3;
         }
      }

      return var1;
   }

   public int describeContents() {
      return 0;
   }

   public CharSequence getDescription() {
      return this.mDescription;
   }

   public Bundle getExtras() {
      return this.mExtras;
   }

   public Bitmap getIconBitmap() {
      return this.mIcon;
   }

   public Uri getIconUri() {
      return this.mIconUri;
   }

   public Object getMediaDescription() {
      if (this.mDescriptionFwk == null && VERSION.SDK_INT >= 21) {
         android.media.MediaDescription.Builder var2 = MediaDescriptionCompat.Api21Impl.createBuilder();
         MediaDescriptionCompat.Api21Impl.setMediaId(var2, this.mMediaId);
         MediaDescriptionCompat.Api21Impl.setTitle(var2, this.mTitle);
         MediaDescriptionCompat.Api21Impl.setSubtitle(var2, this.mSubtitle);
         MediaDescriptionCompat.Api21Impl.setDescription(var2, this.mDescription);
         MediaDescriptionCompat.Api21Impl.setIconBitmap(var2, this.mIcon);
         MediaDescriptionCompat.Api21Impl.setIconUri(var2, this.mIconUri);
         if (VERSION.SDK_INT < 23 && this.mMediaUri != null) {
            Bundle var1;
            if (this.mExtras == null) {
               var1 = new Bundle();
               var1.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            } else {
               var1 = new Bundle(this.mExtras);
            }

            var1.putParcelable("android.support.v4.media.description.MEDIA_URI", this.mMediaUri);
            MediaDescriptionCompat.Api21Impl.setExtras(var2, var1);
         } else {
            MediaDescriptionCompat.Api21Impl.setExtras(var2, this.mExtras);
         }

         if (VERSION.SDK_INT >= 23) {
            MediaDescriptionCompat.Api23Impl.setMediaUri(var2, this.mMediaUri);
         }

         MediaDescription var3 = MediaDescriptionCompat.Api21Impl.build(var2);
         this.mDescriptionFwk = var3;
         return var3;
      } else {
         return this.mDescriptionFwk;
      }
   }

   public String getMediaId() {
      return this.mMediaId;
   }

   public Uri getMediaUri() {
      return this.mMediaUri;
   }

   public CharSequence getSubtitle() {
      return this.mSubtitle;
   }

   public CharSequence getTitle() {
      return this.mTitle;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mTitle);
      var1.append(", ");
      var1.append(this.mSubtitle);
      var1.append(", ");
      var1.append(this.mDescription);
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      if (VERSION.SDK_INT < 21) {
         var1.writeString(this.mMediaId);
         TextUtils.writeToParcel(this.mTitle, var1, var2);
         TextUtils.writeToParcel(this.mSubtitle, var1, var2);
         TextUtils.writeToParcel(this.mDescription, var1, var2);
         var1.writeParcelable(this.mIcon, var2);
         var1.writeParcelable(this.mIconUri, var2);
         var1.writeBundle(this.mExtras);
         var1.writeParcelable(this.mMediaUri, var2);
      } else {
         ((MediaDescription)this.getMediaDescription()).writeToParcel(var1, var2);
      }
   }

   private static class Api21Impl {
      static MediaDescription build(android.media.MediaDescription.Builder var0) {
         return var0.build();
      }

      static android.media.MediaDescription.Builder createBuilder() {
         return new android.media.MediaDescription.Builder();
      }

      static CharSequence getDescription(MediaDescription var0) {
         return var0.getDescription();
      }

      static Bundle getExtras(MediaDescription var0) {
         return var0.getExtras();
      }

      static Bitmap getIconBitmap(MediaDescription var0) {
         return var0.getIconBitmap();
      }

      static Uri getIconUri(MediaDescription var0) {
         return var0.getIconUri();
      }

      static String getMediaId(MediaDescription var0) {
         return var0.getMediaId();
      }

      static CharSequence getSubtitle(MediaDescription var0) {
         return var0.getSubtitle();
      }

      static CharSequence getTitle(MediaDescription var0) {
         return var0.getTitle();
      }

      static void setDescription(android.media.MediaDescription.Builder var0, CharSequence var1) {
         var0.setDescription(var1);
      }

      static void setExtras(android.media.MediaDescription.Builder var0, Bundle var1) {
         var0.setExtras(var1);
      }

      static void setIconBitmap(android.media.MediaDescription.Builder var0, Bitmap var1) {
         var0.setIconBitmap(var1);
      }

      static void setIconUri(android.media.MediaDescription.Builder var0, Uri var1) {
         var0.setIconUri(var1);
      }

      static void setMediaId(android.media.MediaDescription.Builder var0, String var1) {
         var0.setMediaId(var1);
      }

      static void setSubtitle(android.media.MediaDescription.Builder var0, CharSequence var1) {
         var0.setSubtitle(var1);
      }

      static void setTitle(android.media.MediaDescription.Builder var0, CharSequence var1) {
         var0.setTitle(var1);
      }
   }

   private static class Api23Impl {
      static Uri getMediaUri(MediaDescription var0) {
         return var0.getMediaUri();
      }

      static void setMediaUri(android.media.MediaDescription.Builder var0, Uri var1) {
         var0.setMediaUri(var1);
      }
   }

   public static final class Builder {
      private CharSequence mDescription;
      private Bundle mExtras;
      private Bitmap mIcon;
      private Uri mIconUri;
      private String mMediaId;
      private Uri mMediaUri;
      private CharSequence mSubtitle;
      private CharSequence mTitle;

      public MediaDescriptionCompat build() {
         return new MediaDescriptionCompat(
            this.mMediaId, this.mTitle, this.mSubtitle, this.mDescription, this.mIcon, this.mIconUri, this.mExtras, this.mMediaUri
         );
      }

      public MediaDescriptionCompat.Builder setDescription(CharSequence var1) {
         this.mDescription = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setExtras(Bundle var1) {
         this.mExtras = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setIconBitmap(Bitmap var1) {
         this.mIcon = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setIconUri(Uri var1) {
         this.mIconUri = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setMediaId(String var1) {
         this.mMediaId = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setMediaUri(Uri var1) {
         this.mMediaUri = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setSubtitle(CharSequence var1) {
         this.mSubtitle = var1;
         return this;
      }

      public MediaDescriptionCompat.Builder setTitle(CharSequence var1) {
         this.mTitle = var1;
         return this;
      }
   }
}
