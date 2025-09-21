package android.support.v4.media.session;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.media.session.MediaSession.QueueItem;
import android.media.session.MediaSession.Token;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.Build.VERSION;
import android.os.IBinder.DeathRecipient;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.R;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class MediaControllerCompat {
   public static final String COMMAND_ADD_QUEUE_ITEM = "android.support.v4.media.session.command.ADD_QUEUE_ITEM";
   public static final String COMMAND_ADD_QUEUE_ITEM_AT = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT";
   public static final String COMMAND_ARGUMENT_INDEX = "android.support.v4.media.session.command.ARGUMENT_INDEX";
   public static final String COMMAND_ARGUMENT_MEDIA_DESCRIPTION = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION";
   public static final String COMMAND_GET_EXTRA_BINDER = "android.support.v4.media.session.command.GET_EXTRA_BINDER";
   public static final String COMMAND_REMOVE_QUEUE_ITEM = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM";
   public static final String COMMAND_REMOVE_QUEUE_ITEM_AT = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT";
   static final String TAG = "MediaControllerCompat";
   private final MediaControllerCompat.MediaControllerImpl mImpl;
   private final ConcurrentHashMap<MediaControllerCompat.Callback, Boolean> mRegisteredCallbacks = new ConcurrentHashMap<>();
   private final MediaSessionCompat.Token mToken;

   public MediaControllerCompat(Context var1, MediaSessionCompat.Token var2) {
      if (var2 != null) {
         this.mToken = var2;
         if (VERSION.SDK_INT >= 21) {
            this.mImpl = new MediaControllerCompat.MediaControllerImplApi21(var1, var2);
         } else {
            this.mImpl = new MediaControllerCompat.MediaControllerImplBase(var2);
         }
      } else {
         throw new IllegalArgumentException("sessionToken must not be null");
      }
   }

   public MediaControllerCompat(Context var1, MediaSessionCompat var2) {
      if (var2 != null) {
         MediaSessionCompat.Token var3 = var2.getSessionToken();
         this.mToken = var3;
         if (VERSION.SDK_INT >= 29) {
            this.mImpl = new MediaControllerCompat.MediaControllerImplApi29(var1, var3);
         } else if (VERSION.SDK_INT >= 21) {
            this.mImpl = new MediaControllerCompat.MediaControllerImplApi21(var1, var3);
         } else {
            this.mImpl = new MediaControllerCompat.MediaControllerImplBase(var3);
         }
      } else {
         throw new IllegalArgumentException("session must not be null");
      }
   }

   public static MediaControllerCompat getMediaController(Activity var0) {
      Object var1 = var0.getWindow().getDecorView().getTag(R.id.media_controller_compat_view_tag);
      if (var1 instanceof MediaControllerCompat) {
         return (MediaControllerCompat)var1;
      } else {
         return VERSION.SDK_INT >= 21 ? MediaControllerCompat.MediaControllerImplApi21.getMediaController(var0) : null;
      }
   }

   public static void setMediaController(Activity var0, MediaControllerCompat var1) {
      var0.getWindow().getDecorView().setTag(R.id.media_controller_compat_view_tag, var1);
      if (VERSION.SDK_INT >= 21) {
         MediaControllerCompat.MediaControllerImplApi21.setMediaController(var0, var1);
      }
   }

   static void validateCustomAction(String var0, Bundle var1) {
      if (var0 != null) {
         var0.hashCode();
         if ((var0.equals("android.support.v4.media.session.action.FOLLOW") || var0.equals("android.support.v4.media.session.action.UNFOLLOW"))
            && (var1 == null || !var1.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE"))) {
            StringBuilder var2 = new StringBuilder();
            var2.append("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ");
            var2.append(var0);
            var2.append(".");
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }

   public void addQueueItem(MediaDescriptionCompat var1) {
      this.mImpl.addQueueItem(var1);
   }

   public void addQueueItem(MediaDescriptionCompat var1, int var2) {
      this.mImpl.addQueueItem(var1, var2);
   }

   public void adjustVolume(int var1, int var2) {
      this.mImpl.adjustVolume(var1, var2);
   }

   public boolean dispatchMediaButtonEvent(KeyEvent var1) {
      if (var1 != null) {
         return this.mImpl.dispatchMediaButtonEvent(var1);
      } else {
         throw new IllegalArgumentException("KeyEvent may not be null");
      }
   }

   public Bundle getExtras() {
      return this.mImpl.getExtras();
   }

   public long getFlags() {
      return this.mImpl.getFlags();
   }

   public Object getMediaController() {
      return this.mImpl.getMediaController();
   }

   public MediaMetadataCompat getMetadata() {
      return this.mImpl.getMetadata();
   }

   public String getPackageName() {
      return this.mImpl.getPackageName();
   }

   public MediaControllerCompat.PlaybackInfo getPlaybackInfo() {
      return this.mImpl.getPlaybackInfo();
   }

   public PlaybackStateCompat getPlaybackState() {
      return this.mImpl.getPlaybackState();
   }

   public List<MediaSessionCompat.QueueItem> getQueue() {
      return this.mImpl.getQueue();
   }

   public CharSequence getQueueTitle() {
      return this.mImpl.getQueueTitle();
   }

   public int getRatingType() {
      return this.mImpl.getRatingType();
   }

   public int getRepeatMode() {
      return this.mImpl.getRepeatMode();
   }

   public VersionedParcelable getSession2Token() {
      return this.mToken.getSession2Token();
   }

   public PendingIntent getSessionActivity() {
      return this.mImpl.getSessionActivity();
   }

   public Bundle getSessionInfo() {
      return this.mImpl.getSessionInfo();
   }

   public MediaSessionCompat.Token getSessionToken() {
      return this.mToken;
   }

   public int getShuffleMode() {
      return this.mImpl.getShuffleMode();
   }

   public MediaControllerCompat.TransportControls getTransportControls() {
      return this.mImpl.getTransportControls();
   }

   public boolean isCaptioningEnabled() {
      return this.mImpl.isCaptioningEnabled();
   }

   public boolean isSessionReady() {
      return this.mImpl.isSessionReady();
   }

   public void registerCallback(MediaControllerCompat.Callback var1) {
      this.registerCallback(var1, null);
   }

   public void registerCallback(MediaControllerCompat.Callback var1, Handler var2) {
      if (var1 != null) {
         if (this.mRegisteredCallbacks.putIfAbsent(var1, true) != null) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
         } else {
            Handler var3 = var2;
            if (var2 == null) {
               var3 = new Handler();
            }

            var1.setHandler(var3);
            this.mImpl.registerCallback(var1, var3);
         }
      } else {
         throw new IllegalArgumentException("callback must not be null");
      }
   }

   public void removeQueueItem(MediaDescriptionCompat var1) {
      this.mImpl.removeQueueItem(var1);
   }

   @Deprecated
   public void removeQueueItemAt(int var1) {
      List var2 = this.getQueue();
      if (var2 != null && var1 >= 0 && var1 < var2.size()) {
         MediaSessionCompat.QueueItem var3 = (MediaSessionCompat.QueueItem)var2.get(var1);
         if (var3 != null) {
            this.removeQueueItem(var3.getDescription());
         }
      }
   }

   public void sendCommand(String var1, Bundle var2, ResultReceiver var3) {
      if (!TextUtils.isEmpty(var1)) {
         this.mImpl.sendCommand(var1, var2, var3);
      } else {
         throw new IllegalArgumentException("command must neither be null nor empty");
      }
   }

   public void setVolumeTo(int var1, int var2) {
      this.mImpl.setVolumeTo(var1, var2);
   }

   public void unregisterCallback(MediaControllerCompat.Callback var1) {
      if (var1 != null) {
         if (this.mRegisteredCallbacks.remove(var1) == null) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
         } else {
            try {
               this.mImpl.unregisterCallback(var1);
            } finally {
               var1.setHandler(null);
            }
         }
      } else {
         throw new IllegalArgumentException("callback must not be null");
      }
   }

   public abstract static class Callback implements DeathRecipient {
      final android.media.session.MediaController.Callback mCallbackFwk;
      MediaControllerCompat.Callback.MessageHandler mHandler;
      IMediaControllerCallback mIControllerCallback;

      public Callback() {
         if (VERSION.SDK_INT >= 21) {
            this.mCallbackFwk = new MediaControllerCompat.Callback.MediaControllerCallbackApi21(this);
         } else {
            this.mCallbackFwk = null;
            this.mIControllerCallback = new MediaControllerCompat.Callback.StubCompat(this);
         }
      }

      public void binderDied() {
         this.postToHandler(8, null, null);
      }

      public IMediaControllerCallback getIControllerCallback() {
         return this.mIControllerCallback;
      }

      public void onAudioInfoChanged(MediaControllerCompat.PlaybackInfo var1) {
      }

      public void onCaptioningEnabledChanged(boolean var1) {
      }

      public void onExtrasChanged(Bundle var1) {
      }

      public void onMetadataChanged(MediaMetadataCompat var1) {
      }

      public void onPlaybackStateChanged(PlaybackStateCompat var1) {
      }

      public void onQueueChanged(List<MediaSessionCompat.QueueItem> var1) {
      }

      public void onQueueTitleChanged(CharSequence var1) {
      }

      public void onRepeatModeChanged(int var1) {
      }

      public void onSessionDestroyed() {
      }

      public void onSessionEvent(String var1, Bundle var2) {
      }

      public void onSessionReady() {
      }

      public void onShuffleModeChanged(int var1) {
      }

      void postToHandler(int var1, Object var2, Bundle var3) {
         MediaControllerCompat.Callback.MessageHandler var4 = this.mHandler;
         if (var4 != null) {
            var2 = var4.obtainMessage(var1, var2);
            var2.setData(var3);
            var2.sendToTarget();
         }
      }

      void setHandler(Handler var1) {
         if (var1 == null) {
            MediaControllerCompat.Callback.MessageHandler var2 = this.mHandler;
            if (var2 != null) {
               var2.mRegistered = false;
               this.mHandler.removeCallbacksAndMessages(null);
               this.mHandler = null;
            }
         } else {
            MediaControllerCompat.Callback.MessageHandler var3 = new MediaControllerCompat.Callback.MessageHandler(this, var1.getLooper());
            this.mHandler = var3;
            var3.mRegistered = true;
         }
      }

      private static class MediaControllerCallbackApi21 extends android.media.session.MediaController.Callback {
         private final WeakReference<MediaControllerCompat.Callback> mCallback;

         MediaControllerCallbackApi21(MediaControllerCompat.Callback var1) {
            this.mCallback = new WeakReference<>(var1);
         }

         public void onAudioInfoChanged(android.media.session.MediaController.PlaybackInfo var1) {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.onAudioInfoChanged(
                  new MediaControllerCompat.PlaybackInfo(
                     var1.getPlaybackType(),
                     AudioAttributesCompat.wrap(var1.getAudioAttributes()),
                     var1.getVolumeControl(),
                     var1.getMaxVolume(),
                     var1.getCurrentVolume()
                  )
               );
            }
         }

         public void onExtrasChanged(Bundle var1) {
            MediaSessionCompat.ensureClassLoader(var1);
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.onExtrasChanged(var1);
            }
         }

         public void onMetadataChanged(MediaMetadata var1) {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.onMetadataChanged(MediaMetadataCompat.fromMediaMetadata(var1));
            }
         }

         public void onPlaybackStateChanged(PlaybackState var1) {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null && var2.mIControllerCallback == null) {
               var2.onPlaybackStateChanged(PlaybackStateCompat.fromPlaybackState(var1));
            }
         }

         public void onQueueChanged(List<QueueItem> var1) {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.onQueueChanged(MediaSessionCompat.QueueItem.fromQueueItemList(var1));
            }
         }

         public void onQueueTitleChanged(CharSequence var1) {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.onQueueTitleChanged(var1);
            }
         }

         public void onSessionDestroyed() {
            MediaControllerCompat.Callback var1 = this.mCallback.get();
            if (var1 != null) {
               var1.onSessionDestroyed();
            }
         }

         public void onSessionEvent(String var1, Bundle var2) {
            MediaSessionCompat.ensureClassLoader(var2);
            MediaControllerCompat.Callback var3 = this.mCallback.get();
            if (var3 != null && (var3.mIControllerCallback == null || VERSION.SDK_INT >= 23)) {
               var3.onSessionEvent(var1, var2);
            }
         }
      }

      private class MessageHandler extends Handler {
         private static final int MSG_DESTROYED = 8;
         private static final int MSG_EVENT = 1;
         private static final int MSG_SESSION_READY = 13;
         private static final int MSG_UPDATE_CAPTIONING_ENABLED = 11;
         private static final int MSG_UPDATE_EXTRAS = 7;
         private static final int MSG_UPDATE_METADATA = 3;
         private static final int MSG_UPDATE_PLAYBACK_STATE = 2;
         private static final int MSG_UPDATE_QUEUE = 5;
         private static final int MSG_UPDATE_QUEUE_TITLE = 6;
         private static final int MSG_UPDATE_REPEAT_MODE = 9;
         private static final int MSG_UPDATE_SHUFFLE_MODE = 12;
         private static final int MSG_UPDATE_VOLUME = 4;
         boolean mRegistered;
         final MediaControllerCompat.Callback this$0;

         MessageHandler(MediaControllerCompat.Callback var1, Looper var2) {
            super(var2);
            this.this$0 = var1;
            this.mRegistered = false;
         }

         public void handleMessage(Message var1) {
            if (this.mRegistered) {
               switch (var1.what) {
                  case 1:
                     Bundle var2 = var1.getData();
                     MediaSessionCompat.ensureClassLoader(var2);
                     this.this$0.onSessionEvent((String)var1.obj, var2);
                     break;
                  case 2:
                     this.this$0.onPlaybackStateChanged((PlaybackStateCompat)var1.obj);
                     break;
                  case 3:
                     this.this$0.onMetadataChanged((MediaMetadataCompat)var1.obj);
                     break;
                  case 4:
                     this.this$0.onAudioInfoChanged((MediaControllerCompat.PlaybackInfo)var1.obj);
                     break;
                  case 5:
                     this.this$0.onQueueChanged((List<MediaSessionCompat.QueueItem>)var1.obj);
                     break;
                  case 6:
                     this.this$0.onQueueTitleChanged((CharSequence)var1.obj);
                     break;
                  case 7:
                     Bundle var3 = (Bundle)var1.obj;
                     MediaSessionCompat.ensureClassLoader(var3);
                     this.this$0.onExtrasChanged(var3);
                     break;
                  case 8:
                     this.this$0.onSessionDestroyed();
                     break;
                  case 9:
                     this.this$0.onRepeatModeChanged((Integer)var1.obj);
                  case 10:
                  default:
                     break;
                  case 11:
                     this.this$0.onCaptioningEnabledChanged((Boolean)var1.obj);
                     break;
                  case 12:
                     this.this$0.onShuffleModeChanged((Integer)var1.obj);
                     break;
                  case 13:
                     this.this$0.onSessionReady();
               }
            }
         }
      }

      private static class StubCompat extends IMediaControllerCallback.Stub {
         private final WeakReference<MediaControllerCompat.Callback> mCallback;

         StubCompat(MediaControllerCompat.Callback var1) {
            this.mCallback = new WeakReference<>(var1);
         }

         @Override
         public void onCaptioningEnabledChanged(boolean var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(11, var1, null);
            }
         }

         @Override
         public void onEvent(String var1, Bundle var2) throws RemoteException {
            MediaControllerCompat.Callback var3 = this.mCallback.get();
            if (var3 != null) {
               var3.postToHandler(1, var1, var2);
            }
         }

         @Override
         public void onExtrasChanged(Bundle var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(7, var1, null);
            }
         }

         @Override
         public void onMetadataChanged(MediaMetadataCompat var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(3, var1, null);
            }
         }

         @Override
         public void onPlaybackStateChanged(PlaybackStateCompat var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(2, var1, null);
            }
         }

         @Override
         public void onQueueChanged(List<MediaSessionCompat.QueueItem> var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(5, var1, null);
            }
         }

         @Override
         public void onQueueTitleChanged(CharSequence var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(6, var1, null);
            }
         }

         @Override
         public void onRepeatModeChanged(int var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(9, var1, null);
            }
         }

         @Override
         public void onSessionDestroyed() throws RemoteException {
            MediaControllerCompat.Callback var1 = this.mCallback.get();
            if (var1 != null) {
               var1.postToHandler(8, null, null);
            }
         }

         @Override
         public void onSessionReady() throws RemoteException {
            MediaControllerCompat.Callback var1 = this.mCallback.get();
            if (var1 != null) {
               var1.postToHandler(13, null, null);
            }
         }

         @Override
         public void onShuffleModeChanged(int var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               var2.postToHandler(12, var1, null);
            }
         }

         @Override
         public void onShuffleModeChangedRemoved(boolean var1) throws RemoteException {
         }

         @Override
         public void onVolumeInfoChanged(ParcelableVolumeInfo var1) throws RemoteException {
            MediaControllerCompat.Callback var2 = this.mCallback.get();
            if (var2 != null) {
               MediaControllerCompat.PlaybackInfo var3;
               if (var1 != null) {
                  var3 = new MediaControllerCompat.PlaybackInfo(var1.volumeType, var1.audioStream, var1.controlType, var1.maxVolume, var1.currentVolume);
               } else {
                  var3 = null;
               }

               var2.postToHandler(4, var3, null);
            }
         }
      }
   }

   interface MediaControllerImpl {
      void addQueueItem(MediaDescriptionCompat var1);

      void addQueueItem(MediaDescriptionCompat var1, int var2);

      void adjustVolume(int var1, int var2);

      boolean dispatchMediaButtonEvent(KeyEvent var1);

      Bundle getExtras();

      long getFlags();

      Object getMediaController();

      MediaMetadataCompat getMetadata();

      String getPackageName();

      MediaControllerCompat.PlaybackInfo getPlaybackInfo();

      PlaybackStateCompat getPlaybackState();

      List<MediaSessionCompat.QueueItem> getQueue();

      CharSequence getQueueTitle();

      int getRatingType();

      int getRepeatMode();

      PendingIntent getSessionActivity();

      Bundle getSessionInfo();

      int getShuffleMode();

      MediaControllerCompat.TransportControls getTransportControls();

      boolean isCaptioningEnabled();

      boolean isSessionReady();

      void registerCallback(MediaControllerCompat.Callback var1, Handler var2);

      void removeQueueItem(MediaDescriptionCompat var1);

      void sendCommand(String var1, Bundle var2, ResultReceiver var3);

      void setVolumeTo(int var1, int var2);

      void unregisterCallback(MediaControllerCompat.Callback var1);
   }

   static class MediaControllerImplApi21 implements MediaControllerCompat.MediaControllerImpl {
      private HashMap<MediaControllerCompat.Callback, MediaControllerCompat.MediaControllerImplApi21.ExtraCallback> mCallbackMap;
      protected final MediaController mControllerFwk;
      final Object mLock = new Object();
      private final List<MediaControllerCompat.Callback> mPendingCallbacks = new ArrayList<>();
      protected Bundle mSessionInfo;
      final MediaSessionCompat.Token mSessionToken;

      MediaControllerImplApi21(Context var1, MediaSessionCompat.Token var2) {
         this.mCallbackMap = new HashMap<>();
         this.mSessionToken = var2;
         this.mControllerFwk = new MediaController(var1, (Token)var2.getToken());
         if (var2.getExtraBinder() == null) {
            this.requestExtraBinder();
         }
      }

      static MediaControllerCompat getMediaController(Activity var0) {
         MediaController var1 = var0.getMediaController();
         return var1 == null ? null : new MediaControllerCompat(var0, MediaSessionCompat.Token.fromToken(var1.getSessionToken()));
      }

      private void requestExtraBinder() {
         this.sendCommand(
            "android.support.v4.media.session.command.GET_EXTRA_BINDER",
            null,
            new MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver(this)
         );
      }

      static void setMediaController(Activity var0, MediaControllerCompat var1) {
         MediaController var2;
         if (var1 != null) {
            var2 = new MediaController(var0, (Token)var1.getSessionToken().getToken());
         } else {
            var2 = null;
         }

         var0.setMediaController(var2);
      }

      @Override
      public void addQueueItem(MediaDescriptionCompat var1) {
         if ((this.getFlags() & 4L) != 0L) {
            Bundle var2 = new Bundle();
            var2.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", var1);
            this.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM", var2, null);
         } else {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
         }
      }

      @Override
      public void addQueueItem(MediaDescriptionCompat var1, int var2) {
         if ((this.getFlags() & 4L) != 0L) {
            Bundle var3 = new Bundle();
            var3.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", var1);
            var3.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", var2);
            this.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", var3, null);
         } else {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
         }
      }

      @Override
      public void adjustVolume(int var1, int var2) {
         this.mControllerFwk.adjustVolume(var1, var2);
      }

      @Override
      public boolean dispatchMediaButtonEvent(KeyEvent var1) {
         return this.mControllerFwk.dispatchMediaButtonEvent(var1);
      }

      @Override
      public Bundle getExtras() {
         return this.mControllerFwk.getExtras();
      }

      @Override
      public long getFlags() {
         return this.mControllerFwk.getFlags();
      }

      @Override
      public Object getMediaController() {
         return this.mControllerFwk;
      }

      @Override
      public MediaMetadataCompat getMetadata() {
         MediaMetadata var1 = this.mControllerFwk.getMetadata();
         MediaMetadataCompat var2;
         if (var1 != null) {
            var2 = MediaMetadataCompat.fromMediaMetadata(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      @Override
      public String getPackageName() {
         return this.mControllerFwk.getPackageName();
      }

      @Override
      public MediaControllerCompat.PlaybackInfo getPlaybackInfo() {
         android.media.session.MediaController.PlaybackInfo var1 = this.mControllerFwk.getPlaybackInfo();
         MediaControllerCompat.PlaybackInfo var2;
         if (var1 != null) {
            var2 = new MediaControllerCompat.PlaybackInfo(
               var1.getPlaybackType(),
               AudioAttributesCompat.wrap(var1.getAudioAttributes()),
               var1.getVolumeControl(),
               var1.getMaxVolume(),
               var1.getCurrentVolume()
            );
         } else {
            var2 = null;
         }

         return var2;
      }

      @Override
      public PlaybackStateCompat getPlaybackState() {
         if (this.mSessionToken.getExtraBinder() != null) {
            try {
               return this.mSessionToken.getExtraBinder().getPlaybackState();
            } catch (RemoteException var2) {
               Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", var2);
            }
         }

         PlaybackState var1 = this.mControllerFwk.getPlaybackState();
         PlaybackStateCompat var3;
         if (var1 != null) {
            var3 = PlaybackStateCompat.fromPlaybackState(var1);
         } else {
            var3 = null;
         }

         return var3;
      }

      @Override
      public List<MediaSessionCompat.QueueItem> getQueue() {
         List var1 = this.mControllerFwk.getQueue();
         if (var1 != null) {
            var1 = MediaSessionCompat.QueueItem.fromQueueItemList(var1);
         } else {
            var1 = null;
         }

         return var1;
      }

      @Override
      public CharSequence getQueueTitle() {
         return this.mControllerFwk.getQueueTitle();
      }

      @Override
      public int getRatingType() {
         if (VERSION.SDK_INT < 22 && this.mSessionToken.getExtraBinder() != null) {
            try {
               return this.mSessionToken.getExtraBinder().getRatingType();
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in getRatingType.", var3);
            }
         }

         return this.mControllerFwk.getRatingType();
      }

      @Override
      public int getRepeatMode() {
         if (this.mSessionToken.getExtraBinder() != null) {
            try {
               return this.mSessionToken.getExtraBinder().getRepeatMode();
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", var3);
            }
         }

         return -1;
      }

      @Override
      public PendingIntent getSessionActivity() {
         return this.mControllerFwk.getSessionActivity();
      }

      @Override
      public Bundle getSessionInfo() {
         if (this.mSessionInfo != null) {
            return new Bundle(this.mSessionInfo);
         } else {
            if (this.mSessionToken.getExtraBinder() != null) {
               try {
                  this.mSessionInfo = this.mSessionToken.getExtraBinder().getSessionInfo();
               } catch (RemoteException var2) {
                  Log.e("MediaControllerCompat", "Dead object in getSessionInfo.", var2);
                  this.mSessionInfo = Bundle.EMPTY;
               }
            }

            Bundle var1 = MediaSessionCompat.unparcelWithClassLoader(this.mSessionInfo);
            this.mSessionInfo = var1;
            if (var1 == null) {
               var1 = Bundle.EMPTY;
            } else {
               var1 = new Bundle(this.mSessionInfo);
            }

            return var1;
         }
      }

      @Override
      public int getShuffleMode() {
         if (this.mSessionToken.getExtraBinder() != null) {
            try {
               return this.mSessionToken.getExtraBinder().getShuffleMode();
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", var3);
            }
         }

         return -1;
      }

      @Override
      public MediaControllerCompat.TransportControls getTransportControls() {
         android.media.session.MediaController.TransportControls var1 = this.mControllerFwk.getTransportControls();
         if (VERSION.SDK_INT >= 29) {
            return new MediaControllerCompat.TransportControlsApi29(var1);
         } else if (VERSION.SDK_INT >= 24) {
            return new MediaControllerCompat.TransportControlsApi24(var1);
         } else {
            return (MediaControllerCompat.TransportControls)(VERSION.SDK_INT >= 23
               ? new MediaControllerCompat.TransportControlsApi23(var1)
               : new MediaControllerCompat.TransportControlsApi21(var1));
         }
      }

      @Override
      public boolean isCaptioningEnabled() {
         if (this.mSessionToken.getExtraBinder() != null) {
            try {
               return this.mSessionToken.getExtraBinder().isCaptioningEnabled();
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", var3);
            }
         }

         return false;
      }

      @Override
      public boolean isSessionReady() {
         boolean var1;
         if (this.mSessionToken.getExtraBinder() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void processPendingCallbacksLocked() {
         if (this.mSessionToken.getExtraBinder() != null) {
            for (MediaControllerCompat.Callback var3 : this.mPendingCallbacks) {
               MediaControllerCompat.MediaControllerImplApi21.ExtraCallback var1 = new MediaControllerCompat.MediaControllerImplApi21.ExtraCallback(var3);
               this.mCallbackMap.put(var3, var1);
               var3.mIControllerCallback = var1;

               try {
                  this.mSessionToken.getExtraBinder().registerCallbackListener(var1);
               } catch (RemoteException var4) {
                  Log.e("MediaControllerCompat", "Dead object in registerCallback.", var4);
                  break;
               }

               var3.postToHandler(13, null, null);
            }

            this.mPendingCallbacks.clear();
         }
      }

      @Override
      public final void registerCallback(MediaControllerCompat.Callback param1, Handler param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mControllerFwk Landroid/media/session/MediaController;
         // 04: aload 1
         // 05: getfield android/support/v4/media/session/MediaControllerCompat$Callback.mCallbackFwk Landroid/media/session/MediaController$Callback;
         // 08: aload 2
         // 09: invokevirtual android/media/session/MediaController.registerCallback (Landroid/media/session/MediaController$Callback;Landroid/os/Handler;)V
         // 0c: aload 0
         // 0d: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mLock Ljava/lang/Object;
         // 10: astore 2
         // 11: aload 2
         // 12: monitorenter
         // 13: aload 0
         // 14: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
         // 17: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.getExtraBinder ()Landroid/support/v4/media/session/IMediaSession;
         // 1a: ifnull 5b
         // 1d: new android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21$ExtraCallback
         // 20: astore 3
         // 21: aload 3
         // 22: aload 1
         // 23: invokespecial android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.<init> (Landroid/support/v4/media/session/MediaControllerCompat$Callback;)V
         // 26: aload 0
         // 27: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mCallbackMap Ljava/util/HashMap;
         // 2a: aload 1
         // 2b: aload 3
         // 2c: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 2f: pop
         // 30: aload 1
         // 31: aload 3
         // 32: putfield android/support/v4/media/session/MediaControllerCompat$Callback.mIControllerCallback Landroid/support/v4/media/session/IMediaControllerCallback;
         // 35: aload 0
         // 36: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
         // 39: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.getExtraBinder ()Landroid/support/v4/media/session/IMediaSession;
         // 3c: aload 3
         // 3d: invokeinterface android/support/v4/media/session/IMediaSession.registerCallbackListener (Landroid/support/v4/media/session/IMediaControllerCallback;)V 2
         // 42: aload 1
         // 43: bipush 13
         // 45: aconst_null
         // 46: aconst_null
         // 47: invokevirtual android/support/v4/media/session/MediaControllerCompat$Callback.postToHandler (ILjava/lang/Object;Landroid/os/Bundle;)V
         // 4a: goto 6b
         // 4d: astore 1
         // 4e: ldc "MediaControllerCompat"
         // 50: ldc_w "Dead object in registerCallback."
         // 53: aload 1
         // 54: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 57: pop
         // 58: goto 6b
         // 5b: aload 1
         // 5c: aconst_null
         // 5d: putfield android/support/v4/media/session/MediaControllerCompat$Callback.mIControllerCallback Landroid/support/v4/media/session/IMediaControllerCallback;
         // 60: aload 0
         // 61: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mPendingCallbacks Ljava/util/List;
         // 64: aload 1
         // 65: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // 6a: pop
         // 6b: aload 2
         // 6c: monitorexit
         // 6d: return
         // 6e: astore 1
         // 6f: aload 2
         // 70: monitorexit
         // 71: aload 1
         // 72: athrow
      }

      @Override
      public void removeQueueItem(MediaDescriptionCompat var1) {
         if ((this.getFlags() & 4L) != 0L) {
            Bundle var2 = new Bundle();
            var2.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", var1);
            this.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", var2, null);
         } else {
            throw new UnsupportedOperationException("This session doesn't support queue management operations");
         }
      }

      @Override
      public void sendCommand(String var1, Bundle var2, ResultReceiver var3) {
         this.mControllerFwk.sendCommand(var1, var2, var3);
      }

      @Override
      public void setVolumeTo(int var1, int var2) {
         this.mControllerFwk.setVolumeTo(var1, var2);
      }

      @Override
      public final void unregisterCallback(MediaControllerCompat.Callback param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mControllerFwk Landroid/media/session/MediaController;
         // 04: aload 1
         // 05: getfield android/support/v4/media/session/MediaControllerCompat$Callback.mCallbackFwk Landroid/media/session/MediaController$Callback;
         // 08: invokevirtual android/media/session/MediaController.unregisterCallback (Landroid/media/session/MediaController$Callback;)V
         // 0b: aload 0
         // 0c: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mLock Ljava/lang/Object;
         // 0f: astore 2
         // 10: aload 2
         // 11: monitorenter
         // 12: aload 0
         // 13: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
         // 16: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.getExtraBinder ()Landroid/support/v4/media/session/IMediaSession;
         // 19: astore 3
         // 1a: aload 3
         // 1b: ifnull 51
         // 1e: aload 0
         // 1f: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mCallbackMap Ljava/util/HashMap;
         // 22: aload 1
         // 23: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
         // 26: checkcast android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21$ExtraCallback
         // 29: astore 3
         // 2a: aload 3
         // 2b: ifnull 5c
         // 2e: aload 1
         // 2f: aconst_null
         // 30: putfield android/support/v4/media/session/MediaControllerCompat$Callback.mIControllerCallback Landroid/support/v4/media/session/IMediaControllerCallback;
         // 33: aload 0
         // 34: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
         // 37: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.getExtraBinder ()Landroid/support/v4/media/session/IMediaSession;
         // 3a: aload 3
         // 3b: invokeinterface android/support/v4/media/session/IMediaSession.unregisterCallbackListener (Landroid/support/v4/media/session/IMediaControllerCallback;)V 2
         // 40: goto 5c
         // 43: astore 1
         // 44: ldc "MediaControllerCompat"
         // 46: ldc_w "Dead object in unregisterCallback."
         // 49: aload 1
         // 4a: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
         // 4d: pop
         // 4e: goto 5c
         // 51: aload 0
         // 52: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mPendingCallbacks Ljava/util/List;
         // 55: aload 1
         // 56: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
         // 5b: pop
         // 5c: aload 2
         // 5d: monitorexit
         // 5e: return
         // 5f: astore 1
         // 60: aload 2
         // 61: monitorexit
         // 62: aload 1
         // 63: athrow
      }

      private static class ExtraBinderRequestResultReceiver extends ResultReceiver {
         private WeakReference<MediaControllerCompat.MediaControllerImplApi21> mMediaControllerImpl;

         ExtraBinderRequestResultReceiver(MediaControllerCompat.MediaControllerImplApi21 var1) {
            super(null);
            this.mMediaControllerImpl = new WeakReference<>(var1);
         }

         protected void onReceiveResult(int param1, Bundle param2) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver.mMediaControllerImpl Ljava/lang/ref/WeakReference;
            // 04: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
            // 07: checkcast android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21
            // 0a: astore 4
            // 0c: aload 4
            // 0e: ifnull 4c
            // 11: aload 2
            // 12: ifnonnull 18
            // 15: goto 4c
            // 18: aload 4
            // 1a: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mLock Ljava/lang/Object;
            // 1d: astore 3
            // 1e: aload 3
            // 1f: monitorenter
            // 20: aload 4
            // 22: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
            // 25: aload 2
            // 26: ldc "android.support.v4.media.session.EXTRA_BINDER"
            // 28: invokestatic androidx/core/app/BundleCompat.getBinder (Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/IBinder;
            // 2b: invokestatic android/support/v4/media/session/IMediaSession$Stub.asInterface (Landroid/os/IBinder;)Landroid/support/v4/media/session/IMediaSession;
            // 2e: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.setExtraBinder (Landroid/support/v4/media/session/IMediaSession;)V
            // 31: aload 4
            // 33: getfield android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.mSessionToken Landroid/support/v4/media/session/MediaSessionCompat$Token;
            // 36: aload 2
            // 37: ldc "android.support.v4.media.session.SESSION_TOKEN2"
            // 39: invokestatic androidx/versionedparcelable/ParcelUtils.getVersionedParcelable (Landroid/os/Bundle;Ljava/lang/String;)Landroidx/versionedparcelable/VersionedParcelable;
            // 3c: invokevirtual android/support/v4/media/session/MediaSessionCompat$Token.setSession2Token (Landroidx/versionedparcelable/VersionedParcelable;)V
            // 3f: aload 4
            // 41: invokevirtual android/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21.processPendingCallbacksLocked ()V
            // 44: aload 3
            // 45: monitorexit
            // 46: return
            // 47: astore 2
            // 48: aload 3
            // 49: monitorexit
            // 4a: aload 2
            // 4b: athrow
            // 4c: return
         }
      }

      private static class ExtraCallback extends MediaControllerCompat.Callback.StubCompat {
         ExtraCallback(MediaControllerCompat.Callback var1) {
            super(var1);
         }

         @Override
         public void onExtrasChanged(Bundle var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void onMetadataChanged(MediaMetadataCompat var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void onQueueChanged(List<MediaSessionCompat.QueueItem> var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void onQueueTitleChanged(CharSequence var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void onSessionDestroyed() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void onVolumeInfoChanged(ParcelableVolumeInfo var1) throws RemoteException {
            throw new AssertionError();
         }
      }
   }

   static class MediaControllerImplApi29 extends MediaControllerCompat.MediaControllerImplApi21 {
      MediaControllerImplApi29(Context var1, MediaSessionCompat.Token var2) {
         super(var1, var2);
      }

      @Override
      public Bundle getSessionInfo() {
         if (this.mSessionInfo != null) {
            return new Bundle(this.mSessionInfo);
         } else {
            this.mSessionInfo = this.mControllerFwk.getSessionInfo();
            this.mSessionInfo = MediaSessionCompat.unparcelWithClassLoader(this.mSessionInfo);
            Bundle var1;
            if (this.mSessionInfo == null) {
               var1 = Bundle.EMPTY;
            } else {
               var1 = new Bundle(this.mSessionInfo);
            }

            return var1;
         }
      }
   }

   static class MediaControllerImplBase implements MediaControllerCompat.MediaControllerImpl {
      private IMediaSession mBinder;
      private Bundle mSessionInfo;
      private MediaControllerCompat.TransportControls mTransportControls;

      MediaControllerImplBase(MediaSessionCompat.Token var1) {
         this.mBinder = IMediaSession.Stub.asInterface((IBinder)var1.getToken());
      }

      @Override
      public void addQueueItem(MediaDescriptionCompat var1) {
         try {
            if ((this.mBinder.getFlags() & 4L) == 0L) {
               UnsupportedOperationException var3 = new UnsupportedOperationException("This session doesn't support queue management operations");
               throw var3;
            }

            this.mBinder.addQueueItem(var1);
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in addQueueItem.", var2);
         }
      }

      @Override
      public void addQueueItem(MediaDescriptionCompat var1, int var2) {
         try {
            if ((this.mBinder.getFlags() & 4L) == 0L) {
               UnsupportedOperationException var4 = new UnsupportedOperationException("This session doesn't support queue management operations");
               throw var4;
            }

            this.mBinder.addQueueItemAt(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in addQueueItemAt.", var3);
         }
      }

      @Override
      public void adjustVolume(int var1, int var2) {
         try {
            this.mBinder.adjustVolume(var1, var2, null);
         } catch (RemoteException var4) {
            Log.e("MediaControllerCompat", "Dead object in adjustVolume.", var4);
         }
      }

      @Override
      public boolean dispatchMediaButtonEvent(KeyEvent var1) {
         if (var1 != null) {
            try {
               this.mBinder.sendMediaButton(var1);
            } catch (RemoteException var2) {
               Log.e("MediaControllerCompat", "Dead object in dispatchMediaButtonEvent.", var2);
            }

            return false;
         } else {
            throw new IllegalArgumentException("event may not be null.");
         }
      }

      @Override
      public Bundle getExtras() {
         try {
            return this.mBinder.getExtras();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getExtras.", var2);
            return null;
         }
      }

      @Override
      public long getFlags() {
         try {
            return this.mBinder.getFlags();
         } catch (RemoteException var4) {
            Log.e("MediaControllerCompat", "Dead object in getFlags.", var4);
            return 0L;
         }
      }

      @Override
      public Object getMediaController() {
         return null;
      }

      @Override
      public MediaMetadataCompat getMetadata() {
         try {
            return this.mBinder.getMetadata();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getMetadata.", var2);
            return null;
         }
      }

      @Override
      public String getPackageName() {
         try {
            return this.mBinder.getPackageName();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getPackageName.", var2);
            return null;
         }
      }

      @Override
      public MediaControllerCompat.PlaybackInfo getPlaybackInfo() {
         try {
            ParcelableVolumeInfo var1 = this.mBinder.getVolumeAttributes();
            return new MediaControllerCompat.PlaybackInfo(var1.volumeType, var1.audioStream, var1.controlType, var1.maxVolume, var1.currentVolume);
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getPlaybackInfo.", var2);
            return null;
         }
      }

      @Override
      public PlaybackStateCompat getPlaybackState() {
         try {
            return this.mBinder.getPlaybackState();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", var2);
            return null;
         }
      }

      @Override
      public List<MediaSessionCompat.QueueItem> getQueue() {
         try {
            return this.mBinder.getQueue();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getQueue.", var2);
            return null;
         }
      }

      @Override
      public CharSequence getQueueTitle() {
         try {
            return this.mBinder.getQueueTitle();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getQueueTitle.", var2);
            return null;
         }
      }

      @Override
      public int getRatingType() {
         try {
            return this.mBinder.getRatingType();
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in getRatingType.", var3);
            return 0;
         }
      }

      @Override
      public int getRepeatMode() {
         try {
            return this.mBinder.getRepeatMode();
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", var3);
            return -1;
         }
      }

      @Override
      public PendingIntent getSessionActivity() {
         try {
            return this.mBinder.getLaunchPendingIntent();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in getSessionActivity.", var2);
            return null;
         }
      }

      @Override
      public Bundle getSessionInfo() {
         try {
            this.mSessionInfo = this.mBinder.getSessionInfo();
         } catch (RemoteException var2) {
            Log.d("MediaControllerCompat", "Dead object in getSessionInfo.", var2);
         }

         Bundle var1 = MediaSessionCompat.unparcelWithClassLoader(this.mSessionInfo);
         this.mSessionInfo = var1;
         if (var1 == null) {
            var1 = Bundle.EMPTY;
         } else {
            var1 = new Bundle(this.mSessionInfo);
         }

         return var1;
      }

      @Override
      public int getShuffleMode() {
         try {
            return this.mBinder.getShuffleMode();
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", var3);
            return -1;
         }
      }

      @Override
      public MediaControllerCompat.TransportControls getTransportControls() {
         if (this.mTransportControls == null) {
            this.mTransportControls = new MediaControllerCompat.TransportControlsBase(this.mBinder);
         }

         return this.mTransportControls;
      }

      @Override
      public boolean isCaptioningEnabled() {
         try {
            return this.mBinder.isCaptioningEnabled();
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", var3);
            return false;
         }
      }

      @Override
      public boolean isSessionReady() {
         return true;
      }

      @Override
      public void registerCallback(MediaControllerCompat.Callback var1, Handler var2) {
         if (var1 != null) {
            try {
               this.mBinder.asBinder().linkToDeath(var1, 0);
               this.mBinder.registerCallbackListener(var1.mIControllerCallback);
               var1.postToHandler(13, null, null);
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in registerCallback.", var3);
               var1.postToHandler(8, null, null);
            }
         } else {
            throw new IllegalArgumentException("callback may not be null.");
         }
      }

      @Override
      public void removeQueueItem(MediaDescriptionCompat var1) {
         try {
            if ((this.mBinder.getFlags() & 4L) == 0L) {
               UnsupportedOperationException var3 = new UnsupportedOperationException("This session doesn't support queue management operations");
               throw var3;
            }

            this.mBinder.removeQueueItem(var1);
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in removeQueueItem.", var2);
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void sendCommand(String var1, Bundle var2, ResultReceiver var3) {
         RemoteException var10000;
         label31: {
            IMediaSession var4;
            try {
               var4 = this.mBinder;
            } catch (RemoteException var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label31;
            }

            MediaSessionCompat.ResultReceiverWrapper var9;
            if (var3 == null) {
               var9 = null;
            } else {
               try {
                  var9 = new MediaSessionCompat.ResultReceiverWrapper(var3);
               } catch (RemoteException var6) {
                  var10000 = var6;
                  boolean var10 = false;
                  break label31;
               }
            }

            try {
               var4.sendCommand(var1, var2, var9);
               return;
            } catch (RemoteException var5) {
               var10000 = var5;
               boolean var11 = false;
            }
         }

         RemoteException var8 = var10000;
         Log.e("MediaControllerCompat", "Dead object in sendCommand.", var8);
      }

      @Override
      public void setVolumeTo(int var1, int var2) {
         try {
            this.mBinder.setVolumeTo(var1, var2, null);
         } catch (RemoteException var4) {
            Log.e("MediaControllerCompat", "Dead object in setVolumeTo.", var4);
         }
      }

      @Override
      public void unregisterCallback(MediaControllerCompat.Callback var1) {
         if (var1 != null) {
            try {
               this.mBinder.unregisterCallbackListener(var1.mIControllerCallback);
               this.mBinder.asBinder().unlinkToDeath(var1, 0);
            } catch (RemoteException var2) {
               Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", var2);
            }
         } else {
            throw new IllegalArgumentException("callback may not be null.");
         }
      }
   }

   public static final class PlaybackInfo {
      public static final int PLAYBACK_TYPE_LOCAL = 1;
      public static final int PLAYBACK_TYPE_REMOTE = 2;
      private final AudioAttributesCompat mAudioAttrsCompat;
      private final int mCurrentVolume;
      private final int mMaxVolume;
      private final int mPlaybackType;
      private final int mVolumeControl;

      PlaybackInfo(int var1, int var2, int var3, int var4, int var5) {
         this(var1, new AudioAttributesCompat.Builder().setLegacyStreamType(var2).build(), var3, var4, var5);
      }

      PlaybackInfo(int var1, AudioAttributesCompat var2, int var3, int var4, int var5) {
         this.mPlaybackType = var1;
         this.mAudioAttrsCompat = var2;
         this.mVolumeControl = var3;
         this.mMaxVolume = var4;
         this.mCurrentVolume = var5;
      }

      public AudioAttributesCompat getAudioAttributes() {
         return this.mAudioAttrsCompat;
      }

      @Deprecated
      public int getAudioStream() {
         return this.mAudioAttrsCompat.getLegacyStreamType();
      }

      public int getCurrentVolume() {
         return this.mCurrentVolume;
      }

      public int getMaxVolume() {
         return this.mMaxVolume;
      }

      public int getPlaybackType() {
         return this.mPlaybackType;
      }

      public int getVolumeControl() {
         return this.mVolumeControl;
      }
   }

   public abstract static class TransportControls {
      @Deprecated
      public static final String EXTRA_LEGACY_STREAM_TYPE = "android.media.session.extra.LEGACY_STREAM_TYPE";

      TransportControls() {
      }

      public abstract void fastForward();

      public abstract void pause();

      public abstract void play();

      public abstract void playFromMediaId(String var1, Bundle var2);

      public abstract void playFromSearch(String var1, Bundle var2);

      public abstract void playFromUri(Uri var1, Bundle var2);

      public abstract void prepare();

      public abstract void prepareFromMediaId(String var1, Bundle var2);

      public abstract void prepareFromSearch(String var1, Bundle var2);

      public abstract void prepareFromUri(Uri var1, Bundle var2);

      public abstract void rewind();

      public abstract void seekTo(long var1);

      public abstract void sendCustomAction(PlaybackStateCompat.CustomAction var1, Bundle var2);

      public abstract void sendCustomAction(String var1, Bundle var2);

      public abstract void setCaptioningEnabled(boolean var1);

      public void setPlaybackSpeed(float var1) {
      }

      public abstract void setRating(RatingCompat var1);

      public abstract void setRating(RatingCompat var1, Bundle var2);

      public abstract void setRepeatMode(int var1);

      public abstract void setShuffleMode(int var1);

      public abstract void skipToNext();

      public abstract void skipToPrevious();

      public abstract void skipToQueueItem(long var1);

      public abstract void stop();
   }

   static class TransportControlsApi21 extends MediaControllerCompat.TransportControls {
      protected final android.media.session.MediaController.TransportControls mControlsFwk;

      TransportControlsApi21(android.media.session.MediaController.TransportControls var1) {
         this.mControlsFwk = var1;
      }

      @Override
      public void fastForward() {
         this.mControlsFwk.fastForward();
      }

      @Override
      public void pause() {
         this.mControlsFwk.pause();
      }

      @Override
      public void play() {
         this.mControlsFwk.play();
      }

      @Override
      public void playFromMediaId(String var1, Bundle var2) {
         this.mControlsFwk.playFromMediaId(var1, var2);
      }

      @Override
      public void playFromSearch(String var1, Bundle var2) {
         this.mControlsFwk.playFromSearch(var1, var2);
      }

      @Override
      public void playFromUri(Uri var1, Bundle var2) {
         if (var1 != null && !Uri.EMPTY.equals(var1)) {
            Bundle var3 = new Bundle();
            var3.putParcelable("android.support.v4.media.session.action.ARGUMENT_URI", var1);
            var3.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", var2);
            this.sendCustomAction("android.support.v4.media.session.action.PLAY_FROM_URI", var3);
         } else {
            throw new IllegalArgumentException("You must specify a non-empty Uri for playFromUri.");
         }
      }

      @Override
      public void prepare() {
         this.sendCustomAction("android.support.v4.media.session.action.PREPARE", null);
      }

      @Override
      public void prepareFromMediaId(String var1, Bundle var2) {
         Bundle var3 = new Bundle();
         var3.putString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID", var1);
         var3.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", var2);
         this.sendCustomAction("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID", var3);
      }

      @Override
      public void prepareFromSearch(String var1, Bundle var2) {
         Bundle var3 = new Bundle();
         var3.putString("android.support.v4.media.session.action.ARGUMENT_QUERY", var1);
         var3.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", var2);
         this.sendCustomAction("android.support.v4.media.session.action.PREPARE_FROM_SEARCH", var3);
      }

      @Override
      public void prepareFromUri(Uri var1, Bundle var2) {
         Bundle var3 = new Bundle();
         var3.putParcelable("android.support.v4.media.session.action.ARGUMENT_URI", var1);
         var3.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", var2);
         this.sendCustomAction("android.support.v4.media.session.action.PREPARE_FROM_URI", var3);
      }

      @Override
      public void rewind() {
         this.mControlsFwk.rewind();
      }

      @Override
      public void seekTo(long var1) {
         this.mControlsFwk.seekTo(var1);
      }

      @Override
      public void sendCustomAction(PlaybackStateCompat.CustomAction var1, Bundle var2) {
         MediaControllerCompat.validateCustomAction(var1.getAction(), var2);
         this.mControlsFwk.sendCustomAction(var1.getAction(), var2);
      }

      @Override
      public void sendCustomAction(String var1, Bundle var2) {
         MediaControllerCompat.validateCustomAction(var1, var2);
         this.mControlsFwk.sendCustomAction(var1, var2);
      }

      @Override
      public void setCaptioningEnabled(boolean var1) {
         Bundle var2 = new Bundle();
         var2.putBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED", var1);
         this.sendCustomAction("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED", var2);
      }

      @Override
      public void setPlaybackSpeed(float var1) {
         if (var1 != 0.0F) {
            Bundle var2 = new Bundle();
            var2.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", var1);
            this.sendCustomAction("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", var2);
         } else {
            throw new IllegalArgumentException("speed must not be zero");
         }
      }

      @Override
      public void setRating(RatingCompat var1) {
         android.media.session.MediaController.TransportControls var2 = this.mControlsFwk;
         Rating var3;
         if (var1 != null) {
            var3 = (Rating)var1.getRating();
         } else {
            var3 = null;
         }

         var2.setRating(var3);
      }

      @Override
      public void setRating(RatingCompat var1, Bundle var2) {
         Bundle var3 = new Bundle();
         var3.putParcelable("android.support.v4.media.session.action.ARGUMENT_RATING", var1);
         var3.putBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS", var2);
         this.sendCustomAction("android.support.v4.media.session.action.SET_RATING", var3);
      }

      @Override
      public void setRepeatMode(int var1) {
         Bundle var2 = new Bundle();
         var2.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", var1);
         this.sendCustomAction("android.support.v4.media.session.action.SET_REPEAT_MODE", var2);
      }

      @Override
      public void setShuffleMode(int var1) {
         Bundle var2 = new Bundle();
         var2.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", var1);
         this.sendCustomAction("android.support.v4.media.session.action.SET_SHUFFLE_MODE", var2);
      }

      @Override
      public void skipToNext() {
         this.mControlsFwk.skipToNext();
      }

      @Override
      public void skipToPrevious() {
         this.mControlsFwk.skipToPrevious();
      }

      @Override
      public void skipToQueueItem(long var1) {
         this.mControlsFwk.skipToQueueItem(var1);
      }

      @Override
      public void stop() {
         this.mControlsFwk.stop();
      }
   }

   static class TransportControlsApi23 extends MediaControllerCompat.TransportControlsApi21 {
      TransportControlsApi23(android.media.session.MediaController.TransportControls var1) {
         super(var1);
      }

      @Override
      public void playFromUri(Uri var1, Bundle var2) {
         this.mControlsFwk.playFromUri(var1, var2);
      }
   }

   static class TransportControlsApi24 extends MediaControllerCompat.TransportControlsApi23 {
      TransportControlsApi24(android.media.session.MediaController.TransportControls var1) {
         super(var1);
      }

      @Override
      public void prepare() {
         this.mControlsFwk.prepare();
      }

      @Override
      public void prepareFromMediaId(String var1, Bundle var2) {
         this.mControlsFwk.prepareFromMediaId(var1, var2);
      }

      @Override
      public void prepareFromSearch(String var1, Bundle var2) {
         this.mControlsFwk.prepareFromSearch(var1, var2);
      }

      @Override
      public void prepareFromUri(Uri var1, Bundle var2) {
         this.mControlsFwk.prepareFromUri(var1, var2);
      }
   }

   static class TransportControlsApi29 extends MediaControllerCompat.TransportControlsApi24 {
      TransportControlsApi29(android.media.session.MediaController.TransportControls var1) {
         super(var1);
      }

      @Override
      public void setPlaybackSpeed(float var1) {
         if (var1 != 0.0F) {
            this.mControlsFwk.setPlaybackSpeed(var1);
         } else {
            throw new IllegalArgumentException("speed must not be zero");
         }
      }
   }

   static class TransportControlsBase extends MediaControllerCompat.TransportControls {
      private IMediaSession mBinder;

      public TransportControlsBase(IMediaSession var1) {
         this.mBinder = var1;
      }

      @Override
      public void fastForward() {
         try {
            this.mBinder.fastForward();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in fastForward.", var2);
         }
      }

      @Override
      public void pause() {
         try {
            this.mBinder.pause();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in pause.", var2);
         }
      }

      @Override
      public void play() {
         try {
            this.mBinder.play();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in play.", var2);
         }
      }

      @Override
      public void playFromMediaId(String var1, Bundle var2) {
         try {
            this.mBinder.playFromMediaId(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in playFromMediaId.", var3);
         }
      }

      @Override
      public void playFromSearch(String var1, Bundle var2) {
         try {
            this.mBinder.playFromSearch(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in playFromSearch.", var3);
         }
      }

      @Override
      public void playFromUri(Uri var1, Bundle var2) {
         try {
            this.mBinder.playFromUri(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in playFromUri.", var3);
         }
      }

      @Override
      public void prepare() {
         try {
            this.mBinder.prepare();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in prepare.", var2);
         }
      }

      @Override
      public void prepareFromMediaId(String var1, Bundle var2) {
         try {
            this.mBinder.prepareFromMediaId(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in prepareFromMediaId.", var3);
         }
      }

      @Override
      public void prepareFromSearch(String var1, Bundle var2) {
         try {
            this.mBinder.prepareFromSearch(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in prepareFromSearch.", var3);
         }
      }

      @Override
      public void prepareFromUri(Uri var1, Bundle var2) {
         try {
            this.mBinder.prepareFromUri(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in prepareFromUri.", var3);
         }
      }

      @Override
      public void rewind() {
         try {
            this.mBinder.rewind();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in rewind.", var2);
         }
      }

      @Override
      public void seekTo(long var1) {
         try {
            this.mBinder.seekTo(var1);
         } catch (RemoteException var4) {
            Log.e("MediaControllerCompat", "Dead object in seekTo.", var4);
         }
      }

      @Override
      public void sendCustomAction(PlaybackStateCompat.CustomAction var1, Bundle var2) {
         this.sendCustomAction(var1.getAction(), var2);
      }

      @Override
      public void sendCustomAction(String var1, Bundle var2) {
         MediaControllerCompat.validateCustomAction(var1, var2);

         try {
            this.mBinder.sendCustomAction(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in sendCustomAction.", var3);
         }
      }

      @Override
      public void setCaptioningEnabled(boolean var1) {
         try {
            this.mBinder.setCaptioningEnabled(var1);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in setCaptioningEnabled.", var3);
         }
      }

      @Override
      public void setPlaybackSpeed(float var1) {
         if (var1 != 0.0F) {
            try {
               this.mBinder.setPlaybackSpeed(var1);
            } catch (RemoteException var3) {
               Log.e("MediaControllerCompat", "Dead object in setPlaybackSpeed.", var3);
            }
         } else {
            throw new IllegalArgumentException("speed must not be zero");
         }
      }

      @Override
      public void setRating(RatingCompat var1) {
         try {
            this.mBinder.rate(var1);
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in setRating.", var2);
         }
      }

      @Override
      public void setRating(RatingCompat var1, Bundle var2) {
         try {
            this.mBinder.rateWithExtras(var1, var2);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in setRating.", var3);
         }
      }

      @Override
      public void setRepeatMode(int var1) {
         try {
            this.mBinder.setRepeatMode(var1);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in setRepeatMode.", var3);
         }
      }

      @Override
      public void setShuffleMode(int var1) {
         try {
            this.mBinder.setShuffleMode(var1);
         } catch (RemoteException var3) {
            Log.e("MediaControllerCompat", "Dead object in setShuffleMode.", var3);
         }
      }

      @Override
      public void skipToNext() {
         try {
            this.mBinder.next();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in skipToNext.", var2);
         }
      }

      @Override
      public void skipToPrevious() {
         try {
            this.mBinder.previous();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in skipToPrevious.", var2);
         }
      }

      @Override
      public void skipToQueueItem(long var1) {
         try {
            this.mBinder.skipToQueueItem(var1);
         } catch (RemoteException var4) {
            Log.e("MediaControllerCompat", "Dead object in skipToQueueItem.", var4);
         }
      }

      @Override
      public void stop() {
         try {
            this.mBinder.stop();
         } catch (RemoteException var2) {
            Log.e("MediaControllerCompat", "Dead object in stop.", var2);
         }
      }
   }
}
