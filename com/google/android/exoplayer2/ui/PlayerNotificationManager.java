package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat.Token;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.app.NotificationCompat.Action;
import androidx.media.app.NotificationCompat.MediaStyle;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Player.Events;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerNotificationManager {
   private static final String ACTION_DISMISS = "com.google.android.exoplayer.dismiss";
   public static final String ACTION_FAST_FORWARD = "com.google.android.exoplayer.ffwd";
   public static final String ACTION_NEXT = "com.google.android.exoplayer.next";
   public static final String ACTION_PAUSE = "com.google.android.exoplayer.pause";
   public static final String ACTION_PLAY = "com.google.android.exoplayer.play";
   public static final String ACTION_PREVIOUS = "com.google.android.exoplayer.prev";
   public static final String ACTION_REWIND = "com.google.android.exoplayer.rewind";
   public static final String ACTION_STOP = "com.google.android.exoplayer.stop";
   public static final String EXTRA_INSTANCE_ID = "INSTANCE_ID";
   private static final int MSG_START_OR_UPDATE_NOTIFICATION = 0;
   private static final int MSG_UPDATE_NOTIFICATION_BITMAP = 1;
   private static int instanceIdCounter;
   private int badgeIconType;
   private androidx.core.app.NotificationCompat.Builder builder;
   private List<Action> builderActions;
   private final String channelId;
   private int color;
   private boolean colorized;
   private final Context context;
   private int currentNotificationTag;
   private final PlayerNotificationManager.CustomActionReceiver customActionReceiver;
   private final Map<String, Action> customActions;
   private int defaults;
   private final PendingIntent dismissPendingIntent;
   private String groupKey;
   private final int instanceId;
   private final IntentFilter intentFilter;
   private boolean isNotificationStarted;
   private final Handler mainHandler;
   private final PlayerNotificationManager.MediaDescriptionAdapter mediaDescriptionAdapter;
   private Token mediaSessionToken;
   private final PlayerNotificationManager.NotificationBroadcastReceiver notificationBroadcastReceiver;
   private final int notificationId;
   private final PlayerNotificationManager.NotificationListener notificationListener;
   private final NotificationManagerCompat notificationManager;
   private final Map<String, Action> playbackActions;
   private Player player;
   private final Listener playerListener;
   private int priority;
   private int smallIconResourceId;
   private boolean useChronometer;
   private boolean useFastForwardAction;
   private boolean useFastForwardActionInCompactView;
   private boolean useNextAction;
   private boolean useNextActionInCompactView;
   private boolean usePlayPauseActions;
   private boolean usePreviousAction;
   private boolean usePreviousActionInCompactView;
   private boolean useRewindAction;
   private boolean useRewindActionInCompactView;
   private boolean useStopAction;
   private int visibility;

   protected PlayerNotificationManager(
      Context var1,
      String var2,
      int var3,
      PlayerNotificationManager.MediaDescriptionAdapter var4,
      PlayerNotificationManager.NotificationListener var5,
      PlayerNotificationManager.CustomActionReceiver var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      String var15
   ) {
      Context var16 = var1.getApplicationContext();
      this.context = var16;
      this.channelId = var2;
      this.notificationId = var3;
      this.mediaDescriptionAdapter = var4;
      this.notificationListener = var5;
      this.customActionReceiver = var6;
      this.smallIconResourceId = var7;
      this.groupKey = var15;
      var3 = instanceIdCounter++;
      this.instanceId = var3;
      this.mainHandler = Util.createHandler(Looper.getMainLooper(), new PlayerNotificationManager$$ExternalSyntheticLambda0(this));
      this.notificationManager = NotificationManagerCompat.from(var16);
      this.playerListener = new PlayerNotificationManager.PlayerListener(this);
      this.notificationBroadcastReceiver = new PlayerNotificationManager.NotificationBroadcastReceiver(this);
      this.intentFilter = new IntentFilter();
      this.usePreviousAction = true;
      this.useNextAction = true;
      this.usePlayPauseActions = true;
      this.useRewindAction = true;
      this.useFastForwardAction = true;
      this.colorized = true;
      this.useChronometer = true;
      this.color = 0;
      this.defaults = 0;
      this.priority = -1;
      this.badgeIconType = 1;
      this.visibility = 1;
      Map var17 = createPlaybackActions(var16, var3, var8, var9, var10, var11, var12, var13, var14);
      this.playbackActions = var17;

      for (String var21 : var17.keySet()) {
         this.intentFilter.addAction(var21);
      }

      Map var19;
      if (var6 != null) {
         var19 = var6.createCustomActions(var16, this.instanceId);
      } else {
         var19 = Collections.emptyMap();
      }

      this.customActions = var19;

      for (String var22 : var19.keySet()) {
         this.intentFilter.addAction(var22);
      }

      this.dismissPendingIntent = createBroadcastIntent("com.google.android.exoplayer.dismiss", var16, this.instanceId);
      this.intentFilter.addAction("com.google.android.exoplayer.dismiss");
   }

   private static PendingIntent createBroadcastIntent(String var0, Context var1, int var2) {
      Intent var4 = new Intent(var0).setPackage(var1.getPackageName());
      var4.putExtra("INSTANCE_ID", var2);
      int var3;
      if (Util.SDK_INT >= 23) {
         var3 = 201326592;
      } else {
         var3 = 134217728;
      }

      return PendingIntent.getBroadcast(var1, var2, var4, var3);
   }

   private static Map<String, Action> createPlaybackActions(Context var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      HashMap var9 = new HashMap();
      var9.put(
         "com.google.android.exoplayer.play",
         new Action(var2, var0.getString(R.string.exo_controls_play_description), createBroadcastIntent("com.google.android.exoplayer.play", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.pause",
         new Action(var3, var0.getString(R.string.exo_controls_pause_description), createBroadcastIntent("com.google.android.exoplayer.pause", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.stop",
         new Action(var4, var0.getString(R.string.exo_controls_stop_description), createBroadcastIntent("com.google.android.exoplayer.stop", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.rewind",
         new Action(var5, var0.getString(R.string.exo_controls_rewind_description), createBroadcastIntent("com.google.android.exoplayer.rewind", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.ffwd",
         new Action(var6, var0.getString(R.string.exo_controls_fastforward_description), createBroadcastIntent("com.google.android.exoplayer.ffwd", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.prev",
         new Action(var7, var0.getString(R.string.exo_controls_previous_description), createBroadcastIntent("com.google.android.exoplayer.prev", var0, var1))
      );
      var9.put(
         "com.google.android.exoplayer.next",
         new Action(var8, var0.getString(R.string.exo_controls_next_description), createBroadcastIntent("com.google.android.exoplayer.next", var0, var1))
      );
      return var9;
   }

   private boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            return false;
         }

         if (this.player != null && this.isNotificationStarted && this.currentNotificationTag == var1.arg1) {
            this.startOrUpdateNotification(this.player, (Bitmap)var1.obj);
         }
      } else {
         Player var3 = this.player;
         if (var3 != null) {
            this.startOrUpdateNotification(var3, null);
         }
      }

      return true;
   }

   private void postStartOrUpdateNotification() {
      if (!this.mainHandler.hasMessages(0)) {
         this.mainHandler.sendEmptyMessage(0);
      }
   }

   private void postUpdateNotificationBitmap(Bitmap var1, int var2) {
      this.mainHandler.obtainMessage(1, var2, -1, var1).sendToTarget();
   }

   private static void setLargeIcon(androidx.core.app.NotificationCompat.Builder var0, Bitmap var1) {
      var0.setLargeIcon(var1);
   }

   private boolean shouldShowPauseButton(Player var1) {
      int var2 = var1.getPlaybackState();
      boolean var3 = true;
      if (var2 == 4 || var1.getPlaybackState() == 1 || !var1.getPlayWhenReady()) {
         var3 = false;
      }

      return var3;
   }

   private void startOrUpdateNotification(Player var1, Bitmap var2) {
      boolean var5 = this.getOngoing(var1);
      androidx.core.app.NotificationCompat.Builder var6 = this.createNotification(var1, this.builder, var5, var2);
      this.builder = var6;
      boolean var4 = false;
      if (var6 == null) {
         this.stopNotification(false);
      } else {
         Notification var7 = var6.build();
         this.notificationManager.notify(this.notificationId, var7);
         if (!this.isNotificationStarted) {
            this.context.registerReceiver(this.notificationBroadcastReceiver, this.intentFilter);
         }

         PlayerNotificationManager.NotificationListener var8 = this.notificationListener;
         if (var8 != null) {
            int var3 = this.notificationId;
            if (var5 || !this.isNotificationStarted) {
               var4 = true;
            }

            var8.onNotificationPosted(var3, var7, var4);
         }

         this.isNotificationStarted = true;
      }
   }

   private void stopNotification(boolean var1) {
      if (this.isNotificationStarted) {
         this.isNotificationStarted = false;
         this.mainHandler.removeMessages(0);
         this.notificationManager.cancel(this.notificationId);
         this.context.unregisterReceiver(this.notificationBroadcastReceiver);
         PlayerNotificationManager.NotificationListener var2 = this.notificationListener;
         if (var2 != null) {
            var2.onNotificationCancelled(this.notificationId, var1);
         }
      }
   }

   protected androidx.core.app.NotificationCompat.Builder createNotification(
      Player var1, androidx.core.app.NotificationCompat.Builder var2, boolean var3, Bitmap var4
   ) {
      if (var1.getPlaybackState() == 1 && var1.getCurrentTimeline().isEmpty()) {
         this.builderActions = null;
         return null;
      } else {
         List var7 = this.getActions(var1);
         ArrayList var8 = new ArrayList(var7.size());

         for (int var5 = 0; var5 < var7.size(); var5++) {
            String var6 = (String)var7.get(var5);
            Action var13;
            if (this.playbackActions.containsKey(var6)) {
               var13 = this.playbackActions.get(var6);
            } else {
               var13 = this.customActions.get(var6);
            }

            if (var13 != null) {
               var8.add(var13);
            }
         }

         if (var2 == null || !var8.equals(this.builderActions)) {
            androidx.core.app.NotificationCompat.Builder var14 = new androidx.core.app.NotificationCompat.Builder(this.context, this.channelId);
            this.builderActions = var8;
            int var11 = 0;

            while (true) {
               var2 = var14;
               if (var11 >= var8.size()) {
                  break;
               }

               var14.addAction((Action)var8.get(var11));
               var11++;
            }
         }

         MediaStyle var17 = new MediaStyle();
         Token var15 = this.mediaSessionToken;
         if (var15 != null) {
            var17.setMediaSession(var15);
         }

         var17.setShowActionsInCompactView(this.getActionIndicesForCompactView(var7, var1));
         var17.setShowCancelButton(var3 ^ true);
         var17.setCancelButtonIntent(this.dismissPendingIntent);
         var2.setStyle(var17);
         var2.setDeleteIntent(this.dismissPendingIntent);
         var2.setBadgeIconType(this.badgeIconType)
            .setOngoing(var3)
            .setColor(this.color)
            .setColorized(this.colorized)
            .setSmallIcon(this.smallIconResourceId)
            .setVisibility(this.visibility)
            .setPriority(this.priority)
            .setDefaults(this.defaults);
         if (Util.SDK_INT >= 21
            && this.useChronometer
            && var1.isPlaying()
            && !var1.isPlayingAd()
            && !var1.isCurrentMediaItemDynamic()
            && var1.getPlaybackParameters().speed == 1.0F) {
            var2.setWhen(System.currentTimeMillis() - var1.getContentPosition()).setShowWhen(true).setUsesChronometer(true);
         } else {
            var2.setShowWhen(false).setUsesChronometer(false);
         }

         var2.setContentTitle(this.mediaDescriptionAdapter.getCurrentContentTitle(var1));
         var2.setContentText(this.mediaDescriptionAdapter.getCurrentContentText(var1));
         var2.setSubText(this.mediaDescriptionAdapter.getCurrentSubText(var1));
         Bitmap var16 = var4;
         if (var4 == null) {
            PlayerNotificationManager.MediaDescriptionAdapter var10 = this.mediaDescriptionAdapter;
            int var12 = this.currentNotificationTag + 1;
            this.currentNotificationTag = var12;
            var16 = var10.getCurrentLargeIcon(var1, new PlayerNotificationManager.BitmapCallback(this, var12));
         }

         setLargeIcon(var2, var16);
         var2.setContentIntent(this.mediaDescriptionAdapter.createCurrentContentIntent(var1));
         String var9 = this.groupKey;
         if (var9 != null) {
            var2.setGroup(var9);
         }

         var2.setOnlyAlertOnce(true);
         return var2;
      }
   }

   protected int[] getActionIndicesForCompactView(List<String> var1, Player var2) {
      int var7 = var1.indexOf("com.google.android.exoplayer.pause");
      int var6 = var1.indexOf("com.google.android.exoplayer.play");
      int var4;
      if (this.usePreviousActionInCompactView) {
         var4 = var1.indexOf("com.google.android.exoplayer.prev");
      } else if (this.useRewindActionInCompactView) {
         var4 = var1.indexOf("com.google.android.exoplayer.rewind");
      } else {
         var4 = -1;
      }

      int var3;
      if (this.useNextActionInCompactView) {
         var3 = var1.indexOf("com.google.android.exoplayer.next");
      } else if (this.useFastForwardActionInCompactView) {
         var3 = var1.indexOf("com.google.android.exoplayer.ffwd");
      } else {
         var3 = -1;
      }

      int[] var9 = new int[3];
      int var5 = 0;
      if (var4 != -1) {
         var9[0] = var4;
         var5 = 1;
      }

      boolean var8 = this.shouldShowPauseButton(var2);
      if (var7 != -1 && var8) {
         var4 = var5 + 1;
         var9[var5] = var7;
      } else {
         var4 = var5;
         if (var6 != -1) {
            var4 = var5;
            if (!var8) {
               var4 = var5 + 1;
               var9[var5] = var6;
            }
         }
      }

      var5 = var4;
      if (var3 != -1) {
         var9[var4] = var3;
         var5 = var4 + 1;
      }

      return Arrays.copyOf(var9, var5);
   }

   protected List<String> getActions(Player var1) {
      boolean var4 = var1.isCommandAvailable(7);
      boolean var5 = var1.isCommandAvailable(11);
      boolean var3 = var1.isCommandAvailable(12);
      boolean var2 = var1.isCommandAvailable(9);
      ArrayList var6 = new ArrayList();
      if (this.usePreviousAction && var4) {
         var6.add("com.google.android.exoplayer.prev");
      }

      if (this.useRewindAction && var5) {
         var6.add("com.google.android.exoplayer.rewind");
      }

      if (this.usePlayPauseActions) {
         if (this.shouldShowPauseButton(var1)) {
            var6.add("com.google.android.exoplayer.pause");
         } else {
            var6.add("com.google.android.exoplayer.play");
         }
      }

      if (this.useFastForwardAction && var3) {
         var6.add("com.google.android.exoplayer.ffwd");
      }

      if (this.useNextAction && var2) {
         var6.add("com.google.android.exoplayer.next");
      }

      PlayerNotificationManager.CustomActionReceiver var7 = this.customActionReceiver;
      if (var7 != null) {
         var6.addAll(var7.getCustomActions(var1));
      }

      if (this.useStopAction) {
         var6.add("com.google.android.exoplayer.stop");
      }

      return var6;
   }

   protected boolean getOngoing(Player var1) {
      int var2 = var1.getPlaybackState();
      boolean var3;
      if ((var2 == 2 || var2 == 3) && var1.getPlayWhenReady()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final void invalidate() {
      if (this.isNotificationStarted) {
         this.postStartOrUpdateNotification();
      }
   }

   public final void setBadgeIconType(int var1) {
      if (this.badgeIconType != var1) {
         if (var1 != 0 && var1 != 1 && var1 != 2) {
            throw new IllegalArgumentException();
         } else {
            this.badgeIconType = var1;
            this.invalidate();
         }
      }
   }

   public final void setColor(int var1) {
      if (this.color != var1) {
         this.color = var1;
         this.invalidate();
      }
   }

   public final void setColorized(boolean var1) {
      if (this.colorized != var1) {
         this.colorized = var1;
         this.invalidate();
      }
   }

   public final void setDefaults(int var1) {
      if (this.defaults != var1) {
         this.defaults = var1;
         this.invalidate();
      }
   }

   public final void setMediaSessionToken(Token var1) {
      if (!Util.areEqual(this.mediaSessionToken, var1)) {
         this.mediaSessionToken = var1;
         this.invalidate();
      }
   }

   public final void setPlayer(Player var1) {
      Looper var4 = Looper.myLooper();
      Looper var5 = Looper.getMainLooper();
      boolean var3 = true;
      boolean var2;
      if (var4 == var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      var2 = var3;
      if (var1 != null) {
         if (var1.getApplicationLooper() == Looper.getMainLooper()) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      Assertions.checkArgument(var2);
      Player var7 = this.player;
      if (var7 != var1) {
         if (var7 != null) {
            var7.removeListener(this.playerListener);
            if (var1 == null) {
               this.stopNotification(false);
            }
         }

         this.player = var1;
         if (var1 != null) {
            var1.addListener(this.playerListener);
            this.postStartOrUpdateNotification();
         }
      }
   }

   public final void setPriority(int var1) {
      if (this.priority != var1) {
         if (var1 != -2 && var1 != -1 && var1 != 0 && var1 != 1 && var1 != 2) {
            throw new IllegalArgumentException();
         } else {
            this.priority = var1;
            this.invalidate();
         }
      }
   }

   public final void setSmallIcon(int var1) {
      if (this.smallIconResourceId != var1) {
         this.smallIconResourceId = var1;
         this.invalidate();
      }
   }

   public final void setUseChronometer(boolean var1) {
      if (this.useChronometer != var1) {
         this.useChronometer = var1;
         this.invalidate();
      }
   }

   public final void setUseFastForwardAction(boolean var1) {
      if (this.useFastForwardAction != var1) {
         this.useFastForwardAction = var1;
         this.invalidate();
      }
   }

   public final void setUseFastForwardActionInCompactView(boolean var1) {
      if (this.useFastForwardActionInCompactView != var1) {
         this.useFastForwardActionInCompactView = var1;
         if (var1) {
            this.useNextActionInCompactView = false;
         }

         this.invalidate();
      }
   }

   public final void setUseNextAction(boolean var1) {
      if (this.useNextAction != var1) {
         this.useNextAction = var1;
         this.invalidate();
      }
   }

   public final void setUseNextActionInCompactView(boolean var1) {
      if (this.useNextActionInCompactView != var1) {
         this.useNextActionInCompactView = var1;
         if (var1) {
            this.useFastForwardActionInCompactView = false;
         }

         this.invalidate();
      }
   }

   public final void setUsePlayPauseActions(boolean var1) {
      if (this.usePlayPauseActions != var1) {
         this.usePlayPauseActions = var1;
         this.invalidate();
      }
   }

   public final void setUsePreviousAction(boolean var1) {
      if (this.usePreviousAction != var1) {
         this.usePreviousAction = var1;
         this.invalidate();
      }
   }

   public final void setUsePreviousActionInCompactView(boolean var1) {
      if (this.usePreviousActionInCompactView != var1) {
         this.usePreviousActionInCompactView = var1;
         if (var1) {
            this.useRewindActionInCompactView = false;
         }

         this.invalidate();
      }
   }

   public final void setUseRewindAction(boolean var1) {
      if (this.useRewindAction != var1) {
         this.useRewindAction = var1;
         this.invalidate();
      }
   }

   public final void setUseRewindActionInCompactView(boolean var1) {
      if (this.useRewindActionInCompactView != var1) {
         this.useRewindActionInCompactView = var1;
         if (var1) {
            this.usePreviousActionInCompactView = false;
         }

         this.invalidate();
      }
   }

   public final void setUseStopAction(boolean var1) {
      if (this.useStopAction != var1) {
         this.useStopAction = var1;
         this.invalidate();
      }
   }

   public final void setVisibility(int var1) {
      if (this.visibility != var1) {
         if (var1 != -1 && var1 != 0 && var1 != 1) {
            throw new IllegalStateException();
         } else {
            this.visibility = var1;
            this.invalidate();
         }
      }
   }

   public final class BitmapCallback {
      private final int notificationTag;
      final PlayerNotificationManager this$0;

      private BitmapCallback(PlayerNotificationManager var1, int var2) {
         this.this$0 = var1;
         this.notificationTag = var2;
      }

      public void onBitmap(Bitmap var1) {
         if (var1 != null) {
            this.this$0.postUpdateNotificationBitmap(var1, this.notificationTag);
         }
      }
   }

   public static class Builder {
      protected int channelDescriptionResourceId;
      protected final String channelId;
      protected int channelImportance;
      protected int channelNameResourceId;
      protected final Context context;
      protected PlayerNotificationManager.CustomActionReceiver customActionReceiver;
      protected int fastForwardActionIconResourceId;
      protected String groupKey;
      protected PlayerNotificationManager.MediaDescriptionAdapter mediaDescriptionAdapter;
      protected int nextActionIconResourceId;
      protected final int notificationId;
      protected PlayerNotificationManager.NotificationListener notificationListener;
      protected int pauseActionIconResourceId;
      protected int playActionIconResourceId;
      protected int previousActionIconResourceId;
      protected int rewindActionIconResourceId;
      protected int smallIconResourceId;
      protected int stopActionIconResourceId;

      public Builder(Context var1, int var2, String var3) {
         boolean var4;
         if (var2 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         this.context = var1;
         this.notificationId = var2;
         this.channelId = var3;
         this.channelImportance = 2;
         this.mediaDescriptionAdapter = new DefaultMediaDescriptionAdapter(null);
         this.smallIconResourceId = R.drawable.exo_notification_small_icon;
         this.playActionIconResourceId = R.drawable.exo_notification_play;
         this.pauseActionIconResourceId = R.drawable.exo_notification_pause;
         this.stopActionIconResourceId = R.drawable.exo_notification_stop;
         this.rewindActionIconResourceId = R.drawable.exo_notification_rewind;
         this.fastForwardActionIconResourceId = R.drawable.exo_notification_fastforward;
         this.previousActionIconResourceId = R.drawable.exo_notification_previous;
         this.nextActionIconResourceId = R.drawable.exo_notification_next;
      }

      @Deprecated
      public Builder(Context var1, int var2, String var3, PlayerNotificationManager.MediaDescriptionAdapter var4) {
         this(var1, var2, var3);
         this.mediaDescriptionAdapter = var4;
      }

      public PlayerNotificationManager build() {
         int var1 = this.channelNameResourceId;
         if (var1 != 0) {
            NotificationUtil.createNotificationChannel(this.context, this.channelId, var1, this.channelDescriptionResourceId, this.channelImportance);
         }

         return new PlayerNotificationManager(
            this.context,
            this.channelId,
            this.notificationId,
            this.mediaDescriptionAdapter,
            this.notificationListener,
            this.customActionReceiver,
            this.smallIconResourceId,
            this.playActionIconResourceId,
            this.pauseActionIconResourceId,
            this.stopActionIconResourceId,
            this.rewindActionIconResourceId,
            this.fastForwardActionIconResourceId,
            this.previousActionIconResourceId,
            this.nextActionIconResourceId,
            this.groupKey
         );
      }

      public PlayerNotificationManager.Builder setChannelDescriptionResourceId(int var1) {
         this.channelDescriptionResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setChannelImportance(int var1) {
         this.channelImportance = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setChannelNameResourceId(int var1) {
         this.channelNameResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setCustomActionReceiver(PlayerNotificationManager.CustomActionReceiver var1) {
         this.customActionReceiver = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setFastForwardActionIconResourceId(int var1) {
         this.fastForwardActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setGroup(String var1) {
         this.groupKey = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setMediaDescriptionAdapter(PlayerNotificationManager.MediaDescriptionAdapter var1) {
         this.mediaDescriptionAdapter = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setNextActionIconResourceId(int var1) {
         this.nextActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setNotificationListener(PlayerNotificationManager.NotificationListener var1) {
         this.notificationListener = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setPauseActionIconResourceId(int var1) {
         this.pauseActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setPlayActionIconResourceId(int var1) {
         this.playActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setPreviousActionIconResourceId(int var1) {
         this.previousActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setRewindActionIconResourceId(int var1) {
         this.rewindActionIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setSmallIconResourceId(int var1) {
         this.smallIconResourceId = var1;
         return this;
      }

      public PlayerNotificationManager.Builder setStopActionIconResourceId(int var1) {
         this.stopActionIconResourceId = var1;
         return this;
      }
   }

   public interface CustomActionReceiver {
      Map<String, Action> createCustomActions(Context var1, int var2);

      List<String> getCustomActions(Player var1);

      void onCustomAction(Player var1, String var2, Intent var3);
   }

   public interface MediaDescriptionAdapter {
      PendingIntent createCurrentContentIntent(Player var1);

      CharSequence getCurrentContentText(Player var1);

      CharSequence getCurrentContentTitle(Player var1);

      Bitmap getCurrentLargeIcon(Player var1, PlayerNotificationManager.BitmapCallback var2);

      CharSequence getCurrentSubText(Player var1);
   }

   private class NotificationBroadcastReceiver extends BroadcastReceiver {
      final PlayerNotificationManager this$0;

      private NotificationBroadcastReceiver(PlayerNotificationManager var1) {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         Player var4 = this.this$0.player;
         if (var4 != null && this.this$0.isNotificationStarted && var2.getIntExtra("INSTANCE_ID", this.this$0.instanceId) == this.this$0.instanceId) {
            String var3 = var2.getAction();
            if ("com.google.android.exoplayer.play".equals(var3)) {
               if (var4.getPlaybackState() == 1) {
                  var4.prepare();
               } else if (var4.getPlaybackState() == 4) {
                  var4.seekToDefaultPosition(var4.getCurrentMediaItemIndex());
               }

               var4.play();
            } else if ("com.google.android.exoplayer.pause".equals(var3)) {
               var4.pause();
            } else if ("com.google.android.exoplayer.prev".equals(var3)) {
               var4.seekToPrevious();
            } else if ("com.google.android.exoplayer.rewind".equals(var3)) {
               var4.seekBack();
            } else if ("com.google.android.exoplayer.ffwd".equals(var3)) {
               var4.seekForward();
            } else if ("com.google.android.exoplayer.next".equals(var3)) {
               var4.seekToNext();
            } else if ("com.google.android.exoplayer.stop".equals(var3)) {
               var4.stop(true);
            } else if ("com.google.android.exoplayer.dismiss".equals(var3)) {
               this.this$0.stopNotification(true);
            } else if (var3 != null && this.this$0.customActionReceiver != null && this.this$0.customActions.containsKey(var3)) {
               this.this$0.customActionReceiver.onCustomAction(var4, var3, var2);
            }
         }
      }
   }

   public interface NotificationListener {
      void onNotificationCancelled(int var1, boolean var2);

      void onNotificationPosted(int var1, Notification var2, boolean var3);
   }

   private class PlayerListener implements Listener {
      final PlayerNotificationManager this$0;

      private PlayerListener(PlayerNotificationManager var1) {
         this.this$0 = var1;
      }

      public void onEvents(Player var1, Events var2) {
         if (var2.containsAny(new int[]{4, 5, 7, 0, 12, 11, 8, 9, 14})) {
            this.this$0.postStartOrUpdateNotification();
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Priority {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Visibility {
   }
}
