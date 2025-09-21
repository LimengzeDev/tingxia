package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Notification.Builder;
import android.media.session.MediaSession.Token;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.BundleCompat;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.media.R;

public class NotificationCompat {
   private NotificationCompat() {
   }

   private static class Api15Impl {
      static void setContentDescription(RemoteViews var0, int var1, CharSequence var2) {
         var0.setContentDescription(var1, var2);
      }
   }

   private static class Api21Impl {
      static android.app.Notification.MediaStyle createMediaStyle() {
         return new android.app.Notification.MediaStyle();
      }

      static android.app.Notification.MediaStyle fillInMediaStyle(android.app.Notification.MediaStyle var0, int[] var1, MediaSessionCompat.Token var2) {
         if (var1 != null) {
            setShowActionsInCompactView(var0, var1);
         }

         if (var2 != null) {
            setMediaSession(var0, (Token)var2.getToken());
         }

         return var0;
      }

      static void setMediaSession(android.app.Notification.MediaStyle var0, Token var1) {
         var0.setMediaSession(var1);
      }

      static void setMediaStyle(Builder var0, android.app.Notification.MediaStyle var1) {
         var0.setStyle(var1);
      }

      static void setShowActionsInCompactView(android.app.Notification.MediaStyle var0, int... var1) {
         var0.setShowActionsInCompactView(var1);
      }
   }

   private static class Api24Impl {
      static android.app.Notification.DecoratedMediaCustomViewStyle createDecoratedMediaCustomViewStyle() {
         return new android.app.Notification.DecoratedMediaCustomViewStyle();
      }
   }

   public static class DecoratedMediaCustomViewStyle extends NotificationCompat.MediaStyle {
      private void setBackgroundColor(RemoteViews var1) {
         int var2;
         if (this.mBuilder.getColor() != 0) {
            var2 = this.mBuilder.getColor();
         } else {
            var2 = this.mBuilder.mContext.getResources().getColor(R.color.notification_material_background_media_default_color);
         }

         var1.setInt(R.id.status_bar_latest_event_content, "setBackgroundColor", var2);
      }

      @Override
      public void apply(NotificationBuilderWithBuilderAccessor var1) {
         if (VERSION.SDK_INT >= 24) {
            NotificationCompat.Api21Impl.setMediaStyle(
               var1.getBuilder(),
               NotificationCompat.Api21Impl.fillInMediaStyle(
                  NotificationCompat.Api24Impl.createDecoratedMediaCustomViewStyle(), this.mActionsToShowInCompact, this.mToken
               )
            );
         } else {
            super.apply(var1);
         }
      }

      @Override
      int getBigContentViewLayoutResource(int var1) {
         if (var1 <= 3) {
            var1 = R.layout.notification_template_big_media_narrow_custom;
         } else {
            var1 = R.layout.notification_template_big_media_custom;
         }

         return var1;
      }

      @Override
      int getContentViewLayoutResource() {
         int var1;
         if (this.mBuilder.getContentView() != null) {
            var1 = R.layout.notification_template_media_custom;
         } else {
            var1 = super.getContentViewLayoutResource();
         }

         return var1;
      }

      @Override
      public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor var1) {
         if (VERSION.SDK_INT >= 24) {
            return null;
         } else {
            RemoteViews var3;
            if (this.mBuilder.getBigContentView() != null) {
               var3 = this.mBuilder.getBigContentView();
            } else {
               var3 = this.mBuilder.getContentView();
            }

            if (var3 == null) {
               return null;
            } else {
               RemoteViews var2 = this.generateBigContentView();
               this.buildIntoRemoteViews(var2, var3);
               if (VERSION.SDK_INT >= 21) {
                  this.setBackgroundColor(var2);
               }

               return var2;
            }
         }
      }

      @Override
      public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor var1) {
         if (VERSION.SDK_INT >= 24) {
            return null;
         } else {
            RemoteViews var5 = this.mBuilder.getContentView();
            boolean var4 = true;
            boolean var2;
            if (var5 != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (VERSION.SDK_INT >= 21) {
               boolean var3 = var4;
               if (!var2) {
                  if (this.mBuilder.getBigContentView() != null) {
                     var3 = var4;
                  } else {
                     var3 = false;
                  }
               }

               if (var3) {
                  RemoteViews var6 = this.generateContentView();
                  if (var2) {
                     this.buildIntoRemoteViews(var6, this.mBuilder.getContentView());
                  }

                  this.setBackgroundColor(var6);
                  return var6;
               }
            } else {
               RemoteViews var7 = this.generateContentView();
               if (var2) {
                  this.buildIntoRemoteViews(var7, this.mBuilder.getContentView());
                  return var7;
               }
            }

            return null;
         }
      }

      @Override
      public RemoteViews makeHeadsUpContentView(NotificationBuilderWithBuilderAccessor var1) {
         if (VERSION.SDK_INT >= 24) {
            return null;
         } else {
            RemoteViews var3;
            if (this.mBuilder.getHeadsUpContentView() != null) {
               var3 = this.mBuilder.getHeadsUpContentView();
            } else {
               var3 = this.mBuilder.getContentView();
            }

            if (var3 == null) {
               return null;
            } else {
               RemoteViews var2 = this.generateBigContentView();
               this.buildIntoRemoteViews(var2, var3);
               if (VERSION.SDK_INT >= 21) {
                  this.setBackgroundColor(var2);
               }

               return var2;
            }
         }
      }
   }

   public static class MediaStyle extends androidx.core.app.NotificationCompat.Style {
      private static final int MAX_MEDIA_BUTTONS = 5;
      private static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
      int[] mActionsToShowInCompact = null;
      PendingIntent mCancelButtonIntent;
      boolean mShowCancelButton;
      MediaSessionCompat.Token mToken;

      public MediaStyle() {
      }

      public MediaStyle(androidx.core.app.NotificationCompat.Builder var1) {
         this.setBuilder(var1);
      }

      private RemoteViews generateMediaActionButton(androidx.core.app.NotificationCompat.Action var1) {
         boolean var2;
         if (var1.getActionIntent() == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         RemoteViews var3 = new RemoteViews(this.mBuilder.mContext.getPackageName(), R.layout.notification_media_action);
         var3.setImageViewResource(R.id.action0, var1.getIcon());
         if (!var2) {
            var3.setOnClickPendingIntent(R.id.action0, var1.getActionIntent());
         }

         if (VERSION.SDK_INT >= 15) {
            NotificationCompat.Api15Impl.setContentDescription(var3, R.id.action0, var1.getTitle());
         }

         return var3;
      }

      public static MediaSessionCompat.Token getMediaSession(Notification var0) {
         Bundle var2 = androidx.core.app.NotificationCompat.getExtras(var0);
         if (var2 != null) {
            if (VERSION.SDK_INT >= 21) {
               Parcelable var3 = var2.getParcelable("android.mediaSession");
               if (var3 != null) {
                  return MediaSessionCompat.Token.fromToken(var3);
               }
            } else {
               IBinder var1 = BundleCompat.getBinder(var2, "android.mediaSession");
               if (var1 != null) {
                  Parcel var4 = Parcel.obtain();
                  var4.writeStrongBinder(var1);
                  var4.setDataPosition(0);
                  MediaSessionCompat.Token var5 = (MediaSessionCompat.Token)MediaSessionCompat.Token.CREATOR.createFromParcel(var4);
                  var4.recycle();
                  return var5;
               }
            }
         }

         return null;
      }

      @Override
      public void apply(NotificationBuilderWithBuilderAccessor var1) {
         if (VERSION.SDK_INT >= 21) {
            NotificationCompat.Api21Impl.setMediaStyle(
               var1.getBuilder(),
               NotificationCompat.Api21Impl.fillInMediaStyle(NotificationCompat.Api21Impl.createMediaStyle(), this.mActionsToShowInCompact, this.mToken)
            );
         } else if (this.mShowCancelButton) {
            var1.getBuilder().setOngoing(true);
         }
      }

      RemoteViews generateBigContentView() {
         int var2 = Math.min(this.mBuilder.mActions.size(), 5);
         RemoteViews var4 = this.applyStandardTemplate(false, this.getBigContentViewLayoutResource(var2), false);
         var4.removeAllViews(R.id.media_actions);
         if (var2 > 0) {
            for (int var1 = 0; var1 < var2; var1++) {
               RemoteViews var3 = this.generateMediaActionButton(this.mBuilder.mActions.get(var1));
               var4.addView(R.id.media_actions, var3);
            }
         }

         if (this.mShowCancelButton) {
            var4.setViewVisibility(R.id.cancel_action, 0);
            var4.setInt(R.id.cancel_action, "setAlpha", this.mBuilder.mContext.getResources().getInteger(R.integer.cancel_button_image_alpha));
            var4.setOnClickPendingIntent(R.id.cancel_action, this.mCancelButtonIntent);
         } else {
            var4.setViewVisibility(R.id.cancel_action, 8);
         }

         return var4;
      }

      RemoteViews generateContentView() {
         RemoteViews var4 = this.applyStandardTemplate(false, this.getContentViewLayoutResource(), true);
         int var3 = this.mBuilder.mActions.size();
         int[] var5 = this.mActionsToShowInCompact;
         int var1;
         if (var5 == null) {
            var1 = 0;
         } else {
            var1 = Math.min(var5.length, 3);
         }

         var4.removeAllViews(R.id.media_actions);
         if (var1 > 0) {
            for (int var2 = 0; var2 < var1; var2++) {
               if (var2 >= var3) {
                  throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", var2, var3 - 1));
               }

               RemoteViews var6 = this.generateMediaActionButton(this.mBuilder.mActions.get(this.mActionsToShowInCompact[var2]));
               var4.addView(R.id.media_actions, var6);
            }
         }

         if (this.mShowCancelButton) {
            var4.setViewVisibility(R.id.end_padder, 8);
            var4.setViewVisibility(R.id.cancel_action, 0);
            var4.setOnClickPendingIntent(R.id.cancel_action, this.mCancelButtonIntent);
            var4.setInt(R.id.cancel_action, "setAlpha", this.mBuilder.mContext.getResources().getInteger(R.integer.cancel_button_image_alpha));
         } else {
            var4.setViewVisibility(R.id.end_padder, 0);
            var4.setViewVisibility(R.id.cancel_action, 8);
         }

         return var4;
      }

      int getBigContentViewLayoutResource(int var1) {
         if (var1 <= 3) {
            var1 = R.layout.notification_template_big_media_narrow;
         } else {
            var1 = R.layout.notification_template_big_media;
         }

         return var1;
      }

      int getContentViewLayoutResource() {
         return R.layout.notification_template_media;
      }

      @Override
      public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor var1) {
         return VERSION.SDK_INT >= 21 ? null : this.generateBigContentView();
      }

      @Override
      public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor var1) {
         return VERSION.SDK_INT >= 21 ? null : this.generateContentView();
      }

      public NotificationCompat.MediaStyle setCancelButtonIntent(PendingIntent var1) {
         this.mCancelButtonIntent = var1;
         return this;
      }

      public NotificationCompat.MediaStyle setMediaSession(MediaSessionCompat.Token var1) {
         this.mToken = var1;
         return this;
      }

      public NotificationCompat.MediaStyle setShowActionsInCompactView(int... var1) {
         this.mActionsToShowInCompact = var1;
         return this;
      }

      public NotificationCompat.MediaStyle setShowCancelButton(boolean var1) {
         if (VERSION.SDK_INT < 21) {
            this.mShowCancelButton = var1;
         }

         return this;
      }
   }
}
