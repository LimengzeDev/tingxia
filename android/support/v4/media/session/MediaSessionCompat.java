package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.VolumeProvider;
import android.media.AudioAttributes.Builder;
import android.media.RemoteControlClient.MetadataEditor;
import android.media.RemoteControlClient.OnMetadataUpdateListener;
import android.media.RemoteControlClient.OnPlaybackPositionUpdateListener;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.core.app.BundleCompat;
import androidx.core.os.BuildCompat;
import androidx.media.MediaSessionManager;
import androidx.media.VolumeProviderCompat;
import androidx.media.session.MediaButtonReceiver;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class MediaSessionCompat {
   public static final String ACTION_ARGUMENT_CAPTIONING_ENABLED = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED";
   public static final String ACTION_ARGUMENT_EXTRAS = "android.support.v4.media.session.action.ARGUMENT_EXTRAS";
   public static final String ACTION_ARGUMENT_MEDIA_ID = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID";
   public static final String ACTION_ARGUMENT_PLAYBACK_SPEED = "android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED";
   public static final String ACTION_ARGUMENT_QUERY = "android.support.v4.media.session.action.ARGUMENT_QUERY";
   public static final String ACTION_ARGUMENT_RATING = "android.support.v4.media.session.action.ARGUMENT_RATING";
   public static final String ACTION_ARGUMENT_REPEAT_MODE = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE";
   public static final String ACTION_ARGUMENT_SHUFFLE_MODE = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE";
   public static final String ACTION_ARGUMENT_URI = "android.support.v4.media.session.action.ARGUMENT_URI";
   public static final String ACTION_FLAG_AS_INAPPROPRIATE = "android.support.v4.media.session.action.FLAG_AS_INAPPROPRIATE";
   public static final String ACTION_FOLLOW = "android.support.v4.media.session.action.FOLLOW";
   public static final String ACTION_PLAY_FROM_URI = "android.support.v4.media.session.action.PLAY_FROM_URI";
   public static final String ACTION_PREPARE = "android.support.v4.media.session.action.PREPARE";
   public static final String ACTION_PREPARE_FROM_MEDIA_ID = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID";
   public static final String ACTION_PREPARE_FROM_SEARCH = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH";
   public static final String ACTION_PREPARE_FROM_URI = "android.support.v4.media.session.action.PREPARE_FROM_URI";
   public static final String ACTION_SET_CAPTIONING_ENABLED = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED";
   public static final String ACTION_SET_PLAYBACK_SPEED = "android.support.v4.media.session.action.SET_PLAYBACK_SPEED";
   public static final String ACTION_SET_RATING = "android.support.v4.media.session.action.SET_RATING";
   public static final String ACTION_SET_REPEAT_MODE = "android.support.v4.media.session.action.SET_REPEAT_MODE";
   public static final String ACTION_SET_SHUFFLE_MODE = "android.support.v4.media.session.action.SET_SHUFFLE_MODE";
   public static final String ACTION_SKIP_AD = "android.support.v4.media.session.action.SKIP_AD";
   public static final String ACTION_UNFOLLOW = "android.support.v4.media.session.action.UNFOLLOW";
   public static final String ARGUMENT_MEDIA_ATTRIBUTE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE";
   public static final String ARGUMENT_MEDIA_ATTRIBUTE_VALUE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE_VALUE";
   private static final String DATA_CALLING_PACKAGE = "data_calling_pkg";
   private static final String DATA_CALLING_PID = "data_calling_pid";
   private static final String DATA_CALLING_UID = "data_calling_uid";
   private static final String DATA_EXTRAS = "data_extras";
   @Deprecated
   public static final int FLAG_HANDLES_MEDIA_BUTTONS = 1;
   public static final int FLAG_HANDLES_QUEUE_COMMANDS = 4;
   @Deprecated
   public static final int FLAG_HANDLES_TRANSPORT_CONTROLS = 2;
   public static final String KEY_EXTRA_BINDER = "android.support.v4.media.session.EXTRA_BINDER";
   public static final String KEY_SESSION2_TOKEN = "android.support.v4.media.session.SESSION_TOKEN2";
   public static final String KEY_TOKEN = "android.support.v4.media.session.TOKEN";
   private static final int MAX_BITMAP_SIZE_IN_DP = 320;
   public static final int MEDIA_ATTRIBUTE_ALBUM = 1;
   public static final int MEDIA_ATTRIBUTE_ARTIST = 0;
   public static final int MEDIA_ATTRIBUTE_PLAYLIST = 2;
   public static final int PENDING_INTENT_FLAG_MUTABLE;
   static final String TAG = "MediaSessionCompat";
   static int sMaxBitmapSize;
   private final ArrayList<MediaSessionCompat.OnActiveChangeListener> mActiveListeners = new ArrayList<>();
   private final MediaControllerCompat mController;
   private final MediaSessionCompat.MediaSessionImpl mImpl;

   static {
      int var0;
      if (BuildCompat.isAtLeastS()) {
         var0 = 33554432;
      } else {
         var0 = 0;
      }

      PENDING_INTENT_FLAG_MUTABLE = var0;
   }

   private MediaSessionCompat(Context var1, MediaSessionCompat.MediaSessionImpl var2) {
      this.mImpl = var2;
      this.mController = new MediaControllerCompat(var1, this);
   }

   public MediaSessionCompat(Context var1, String var2) {
      this(var1, var2, null, null);
   }

   public MediaSessionCompat(Context var1, String var2, ComponentName var3, PendingIntent var4) {
      this(var1, var2, var3, var4, null);
   }

   public MediaSessionCompat(Context var1, String var2, ComponentName var3, PendingIntent var4, Bundle var5) {
      this(var1, var2, var3, var4, var5, null);
   }

   public MediaSessionCompat(Context var1, String var2, ComponentName var3, PendingIntent var4, Bundle var5, VersionedParcelable var6) {
      if (var1 != null) {
         if (!TextUtils.isEmpty(var2)) {
            ComponentName var7 = var3;
            if (var3 == null) {
               var3 = MediaButtonReceiver.getMediaButtonReceiverComponent(var1);
               var7 = var3;
               if (var3 == null) {
                  Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                  var7 = var3;
               }
            }

            PendingIntent var11 = var4;
            if (var7 != null) {
               var11 = var4;
               if (var4 == null) {
                  Intent var12 = new Intent("android.intent.action.MEDIA_BUTTON");
                  var12.setComponent(var7);
                  var11 = PendingIntent.getBroadcast(var1, 0, var12, PENDING_INTENT_FLAG_MUTABLE);
               }
            }

            if (VERSION.SDK_INT >= 21) {
               if (VERSION.SDK_INT >= 29) {
                  this.mImpl = new MediaSessionCompat.MediaSessionImplApi29(var1, var2, var6, var5);
               } else if (VERSION.SDK_INT >= 28) {
                  this.mImpl = new MediaSessionCompat.MediaSessionImplApi28(var1, var2, var6, var5);
               } else if (VERSION.SDK_INT >= 22) {
                  this.mImpl = new MediaSessionCompat.MediaSessionImplApi22(var1, var2, var6, var5);
               } else {
                  this.mImpl = new MediaSessionCompat.MediaSessionImplApi21(var1, var2, var6, var5);
               }

               Looper var8;
               if (Looper.myLooper() != null) {
                  var8 = Looper.myLooper();
               } else {
                  var8 = Looper.getMainLooper();
               }

               Handler var9 = new Handler(var8);
               this.setCallback(new MediaSessionCompat.Callback(this) {
                  final MediaSessionCompat this$0;

                  {
                     this.this$0 = var1;
                  }
               }, var9);
               this.mImpl.setMediaButtonReceiver(var11);
            } else if (VERSION.SDK_INT >= 19) {
               this.mImpl = new MediaSessionCompat.MediaSessionImplApi19(var1, var2, var7, var11, var6, var5);
            } else if (VERSION.SDK_INT >= 18) {
               this.mImpl = new MediaSessionCompat.MediaSessionImplApi18(var1, var2, var7, var11, var6, var5);
            } else {
               this.mImpl = new MediaSessionCompat.MediaSessionImplBase(var1, var2, var7, var11, var6, var5);
            }

            this.mController = new MediaControllerCompat(var1, this);
            if (sMaxBitmapSize == 0) {
               sMaxBitmapSize = (int)(TypedValue.applyDimension(1, 320.0F, var1.getResources().getDisplayMetrics()) + 0.5F);
            }
         } else {
            throw new IllegalArgumentException("tag must not be null or empty");
         }
      } else {
         throw new IllegalArgumentException("context must not be null");
      }
   }

   public static void ensureClassLoader(Bundle var0) {
      if (var0 != null) {
         var0.setClassLoader(MediaSessionCompat.class.getClassLoader());
      }
   }

   public static MediaSessionCompat fromMediaSession(Context var0, Object var1) {
      if (VERSION.SDK_INT >= 21 && var0 != null && var1 != null) {
         if (VERSION.SDK_INT >= 29) {
            var1 = new MediaSessionCompat.MediaSessionImplApi29(var1);
         } else if (VERSION.SDK_INT >= 28) {
            var1 = new MediaSessionCompat.MediaSessionImplApi28(var1);
         } else {
            var1 = new MediaSessionCompat.MediaSessionImplApi21(var1);
         }

         return new MediaSessionCompat(var0, (MediaSessionCompat.MediaSessionImpl)var1);
      } else {
         return null;
      }
   }

   static PlaybackStateCompat getStateWithUpdatedPosition(PlaybackStateCompat var0, MediaMetadataCompat var1) {
      PlaybackStateCompat var10 = var0;
      if (var0 != null) {
         long var2 = var0.getPosition();
         long var4 = -1L;
         if (var2 == -1L) {
            var10 = var0;
         } else {
            if (var0.getState() != 3 && var0.getState() != 4 && var0.getState() != 5) {
               return var0;
            }

            var2 = var0.getLastPositionUpdateTime();
            var10 = var0;
            if (var2 > 0L) {
               long var8 = SystemClock.elapsedRealtime();
               long var6 = (long)(var0.getPlaybackSpeed() * (float)(var8 - var2)) + var0.getPosition();
               var2 = var4;
               if (var1 != null) {
                  var2 = var4;
                  if (var1.containsKey("android.media.metadata.DURATION")) {
                     var2 = var1.getLong("android.media.metadata.DURATION");
                  }
               }

               if (var2 < 0L || var6 <= var2) {
                  if (var6 < 0L) {
                     var2 = 0L;
                  } else {
                     var2 = var6;
                  }
               }

               var10 = new PlaybackStateCompat.Builder(var0).setState(var0.getState(), var2, var0.getPlaybackSpeed(), var8).build();
            }
         }
      }

      return var10;
   }

   public static Bundle unparcelWithClassLoader(Bundle var0) {
      if (var0 == null) {
         return null;
      } else {
         ensureClassLoader(var0);

         try {
            var0.isEmpty();
            return var0;
         } catch (BadParcelableException var1) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
         }
      }
   }

   public void addOnActiveChangeListener(MediaSessionCompat.OnActiveChangeListener var1) {
      if (var1 != null) {
         this.mActiveListeners.add(var1);
      } else {
         throw new IllegalArgumentException("Listener may not be null");
      }
   }

   public String getCallingPackage() {
      return this.mImpl.getCallingPackage();
   }

   public MediaControllerCompat getController() {
      return this.mController;
   }

   public final MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
      return this.mImpl.getCurrentControllerInfo();
   }

   public Object getMediaSession() {
      return this.mImpl.getMediaSession();
   }

   public Object getRemoteControlClient() {
      return this.mImpl.getRemoteControlClient();
   }

   public MediaSessionCompat.Token getSessionToken() {
      return this.mImpl.getSessionToken();
   }

   public boolean isActive() {
      return this.mImpl.isActive();
   }

   public void release() {
      this.mImpl.release();
   }

   public void removeOnActiveChangeListener(MediaSessionCompat.OnActiveChangeListener var1) {
      if (var1 != null) {
         this.mActiveListeners.remove(var1);
      } else {
         throw new IllegalArgumentException("Listener may not be null");
      }
   }

   public void sendSessionEvent(String var1, Bundle var2) {
      if (!TextUtils.isEmpty(var1)) {
         this.mImpl.sendSessionEvent(var1, var2);
      } else {
         throw new IllegalArgumentException("event cannot be null or empty");
      }
   }

   public void setActive(boolean var1) {
      this.mImpl.setActive(var1);
      Iterator var2 = this.mActiveListeners.iterator();

      while (var2.hasNext()) {
         ((MediaSessionCompat.OnActiveChangeListener)var2.next()).onActiveChanged();
      }
   }

   public void setCallback(MediaSessionCompat.Callback var1) {
      this.setCallback(var1, null);
   }

   public void setCallback(MediaSessionCompat.Callback var1, Handler var2) {
      if (var1 == null) {
         this.mImpl.setCallback(null, null);
      } else {
         MediaSessionCompat.MediaSessionImpl var3 = this.mImpl;
         if (var2 == null) {
            var2 = new Handler();
         }

         var3.setCallback(var1, var2);
      }
   }

   public void setCaptioningEnabled(boolean var1) {
      this.mImpl.setCaptioningEnabled(var1);
   }

   public void setExtras(Bundle var1) {
      this.mImpl.setExtras(var1);
   }

   public void setFlags(int var1) {
      this.mImpl.setFlags(var1);
   }

   public void setMediaButtonReceiver(PendingIntent var1) {
      this.mImpl.setMediaButtonReceiver(var1);
   }

   public void setMetadata(MediaMetadataCompat var1) {
      this.mImpl.setMetadata(var1);
   }

   public void setPlaybackState(PlaybackStateCompat var1) {
      this.mImpl.setPlaybackState(var1);
   }

   public void setPlaybackToLocal(int var1) {
      this.mImpl.setPlaybackToLocal(var1);
   }

   public void setPlaybackToRemote(VolumeProviderCompat var1) {
      if (var1 != null) {
         this.mImpl.setPlaybackToRemote(var1);
      } else {
         throw new IllegalArgumentException("volumeProvider may not be null!");
      }
   }

   public void setQueue(List<MediaSessionCompat.QueueItem> var1) {
      if (var1 != null) {
         HashSet var5 = new HashSet();

         for (MediaSessionCompat.QueueItem var2 : var1) {
            if (var2 == null) {
               throw new IllegalArgumentException("queue shouldn't have null items");
            }

            if (var5.contains(var2.getQueueId())) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Found duplicate queue id: ");
               var3.append(var2.getQueueId());
               Log.e("MediaSessionCompat", var3.toString(), new IllegalArgumentException("id of each queue item should be unique"));
            }

            var5.add(var2.getQueueId());
         }
      }

      this.mImpl.setQueue(var1);
   }

   public void setQueueTitle(CharSequence var1) {
      this.mImpl.setQueueTitle(var1);
   }

   public void setRatingType(int var1) {
      this.mImpl.setRatingType(var1);
   }

   public void setRepeatMode(int var1) {
      this.mImpl.setRepeatMode(var1);
   }

   public void setSessionActivity(PendingIntent var1) {
      this.mImpl.setSessionActivity(var1);
   }

   public void setShuffleMode(int var1) {
      this.mImpl.setShuffleMode(var1);
   }

   public abstract static class Callback {
      final android.media.session.MediaSession.Callback mCallbackFwk;
      MediaSessionCompat.Callback.CallbackHandler mCallbackHandler;
      final Object mLock = new Object();
      private boolean mMediaPlayPausePendingOnHandler;
      WeakReference<MediaSessionCompat.MediaSessionImpl> mSessionImpl;

      public Callback() {
         if (VERSION.SDK_INT >= 21) {
            this.mCallbackFwk = new MediaSessionCompat.Callback.MediaSessionCallbackApi21(this);
         } else {
            this.mCallbackFwk = null;
         }

         this.mSessionImpl = new WeakReference<>(null);
      }

      void handleMediaPlayPauseIfPendingOnHandler(MediaSessionCompat.MediaSessionImpl var1, Handler var2) {
         if (this.mMediaPlayPausePendingOnHandler) {
            boolean var5 = false;
            this.mMediaPlayPausePendingOnHandler = false;
            var2.removeMessages(1);
            PlaybackStateCompat var8 = var1.getPlaybackState();
            long var6;
            if (var8 == null) {
               var6 = 0L;
            } else {
               var6 = var8.getActions();
            }

            boolean var3;
            if (var8 != null && var8.getState() == 3) {
               var3 = true;
            } else {
               var3 = false;
            }

            boolean var4;
            if ((516L & var6) != 0L) {
               var4 = true;
            } else {
               var4 = false;
            }

            if ((var6 & 514L) != 0L) {
               var5 = true;
            }

            if (var3 && var5) {
               this.onPause();
            } else if (!var3 && var4) {
               this.onPlay();
            }
         }
      }

      public void onAddQueueItem(MediaDescriptionCompat var1) {
      }

      public void onAddQueueItem(MediaDescriptionCompat var1, int var2) {
      }

      public void onCommand(String var1, Bundle var2, ResultReceiver var3) {
      }

      public void onCustomAction(String var1, Bundle var2) {
      }

      public void onFastForward() {
      }

      public boolean onMediaButtonEvent(Intent param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: getstatic android/os/Build$VERSION.SDK_INT I
         // 03: bipush 27
         // 05: if_icmplt 0a
         // 08: bipush 0
         // 09: ireturn
         // 0a: aload 0
         // 0b: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mLock Ljava/lang/Object;
         // 0e: astore 7
         // 10: aload 7
         // 12: monitorenter
         // 13: aload 0
         // 14: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mSessionImpl Ljava/lang/ref/WeakReference;
         // 17: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
         // 1a: checkcast android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl
         // 1d: astore 5
         // 1f: aload 0
         // 20: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mCallbackHandler Landroid/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler;
         // 23: astore 6
         // 25: aload 7
         // 27: monitorexit
         // 28: aload 5
         // 2a: ifnull d8
         // 2d: aload 6
         // 2f: ifnonnull 35
         // 32: goto d8
         // 35: aload 1
         // 36: ldc "android.intent.extra.KEY_EVENT"
         // 38: invokevirtual android/content/Intent.getParcelableExtra (Ljava/lang/String;)Landroid/os/Parcelable;
         // 3b: checkcast android/view/KeyEvent
         // 3e: astore 7
         // 40: aload 7
         // 42: ifnull d8
         // 45: aload 7
         // 47: invokevirtual android/view/KeyEvent.getAction ()I
         // 4a: ifeq 50
         // 4d: goto d8
         // 50: aload 5
         // 52: invokeinterface android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl.getCurrentControllerInfo ()Landroidx/media/MediaSessionManager$RemoteUserInfo; 1
         // 57: astore 1
         // 58: aload 7
         // 5a: invokevirtual android/view/KeyEvent.getKeyCode ()I
         // 5d: istore 2
         // 5e: iload 2
         // 5f: bipush 79
         // 61: if_icmpeq 74
         // 64: iload 2
         // 65: bipush 85
         // 67: if_icmpeq 74
         // 6a: aload 0
         // 6b: aload 5
         // 6d: aload 6
         // 6f: invokevirtual android/support/v4/media/session/MediaSessionCompat$Callback.handleMediaPlayPauseIfPendingOnHandler (Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImpl;Landroid/os/Handler;)V
         // 72: bipush 0
         // 73: ireturn
         // 74: aload 7
         // 76: invokevirtual android/view/KeyEvent.getRepeatCount ()I
         // 79: ifne ce
         // 7c: aload 0
         // 7d: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mMediaPlayPausePendingOnHandler Z
         // 80: ifeq b5
         // 83: aload 6
         // 85: bipush 1
         // 86: invokevirtual android/os/Handler.removeMessages (I)V
         // 89: aload 0
         // 8a: bipush 0
         // 8b: putfield android/support/v4/media/session/MediaSessionCompat$Callback.mMediaPlayPausePendingOnHandler Z
         // 8e: aload 5
         // 90: invokeinterface android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl.getPlaybackState ()Landroid/support/v4/media/session/PlaybackStateCompat; 1
         // 95: astore 1
         // 96: aload 1
         // 97: ifnonnull 9f
         // 9a: lconst_0
         // 9b: lstore 3
         // 9c: goto a4
         // 9f: aload 1
         // a0: invokevirtual android/support/v4/media/session/PlaybackStateCompat.getActions ()J
         // a3: lstore 3
         // a4: lload 3
         // a5: ldc2_w 32
         // a8: land
         // a9: lconst_0
         // aa: lcmp
         // ab: ifeq d6
         // ae: aload 0
         // af: invokevirtual android/support/v4/media/session/MediaSessionCompat$Callback.onSkipToNext ()V
         // b2: goto d6
         // b5: aload 0
         // b6: bipush 1
         // b7: putfield android/support/v4/media/session/MediaSessionCompat$Callback.mMediaPlayPausePendingOnHandler Z
         // ba: aload 6
         // bc: aload 6
         // be: bipush 1
         // bf: aload 1
         // c0: invokevirtual android/os/Handler.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // c3: invokestatic android/view/ViewConfiguration.getDoubleTapTimeout ()I
         // c6: i2l
         // c7: invokevirtual android/os/Handler.sendMessageDelayed (Landroid/os/Message;J)Z
         // ca: pop
         // cb: goto d6
         // ce: aload 0
         // cf: aload 5
         // d1: aload 6
         // d3: invokevirtual android/support/v4/media/session/MediaSessionCompat$Callback.handleMediaPlayPauseIfPendingOnHandler (Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImpl;Landroid/os/Handler;)V
         // d6: bipush 1
         // d7: ireturn
         // d8: bipush 0
         // d9: ireturn
         // da: astore 1
         // db: aload 7
         // dd: monitorexit
         // de: aload 1
         // df: athrow
      }

      public void onPause() {
      }

      public void onPlay() {
      }

      public void onPlayFromMediaId(String var1, Bundle var2) {
      }

      public void onPlayFromSearch(String var1, Bundle var2) {
      }

      public void onPlayFromUri(Uri var1, Bundle var2) {
      }

      public void onPrepare() {
      }

      public void onPrepareFromMediaId(String var1, Bundle var2) {
      }

      public void onPrepareFromSearch(String var1, Bundle var2) {
      }

      public void onPrepareFromUri(Uri var1, Bundle var2) {
      }

      public void onRemoveQueueItem(MediaDescriptionCompat var1) {
      }

      @Deprecated
      public void onRemoveQueueItemAt(int var1) {
      }

      public void onRewind() {
      }

      public void onSeekTo(long var1) {
      }

      public void onSetCaptioningEnabled(boolean var1) {
      }

      public void onSetPlaybackSpeed(float var1) {
      }

      public void onSetRating(RatingCompat var1) {
      }

      public void onSetRating(RatingCompat var1, Bundle var2) {
      }

      public void onSetRepeatMode(int var1) {
      }

      public void onSetShuffleMode(int var1) {
      }

      public void onSkipToNext() {
      }

      public void onSkipToPrevious() {
      }

      public void onSkipToQueueItem(long var1) {
      }

      public void onStop() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void setSessionImpl(MediaSessionCompat.MediaSessionImpl var1, Handler var2) {
         Object var5 = this.mLock;
         synchronized (var5){} // $VF: monitorenter 

         Throwable var10000;
         label186: {
            MediaSessionCompat.Callback.CallbackHandler var37;
            try {
               WeakReference var3 = new WeakReference<>(var1);
               this.mSessionImpl = var3;
               var37 = this.mCallbackHandler;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var10001 = false;
               break label186;
            }

            Object var4 = null;
            if (var37 != null) {
               try {
                  var37.removeCallbacksAndMessages(null);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var39 = false;
                  break label186;
               }
            }

            var37 = (MediaSessionCompat.Callback.CallbackHandler)var4;
            if (var1 != null) {
               if (var2 == null) {
                  var37 = (MediaSessionCompat.Callback.CallbackHandler)var4;
               } else {
                  try {
                     var37 = new MediaSessionCompat.Callback.CallbackHandler(this, var2.getLooper());
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var40 = false;
                     break label186;
                  }
               }
            }

            label170:
            try {
               this.mCallbackHandler = var37;
               // $VF: monitorexit
               return;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var41 = false;
               break label170;
            }
         }

         while (true) {
            Throwable var36 = var10000;

            try {
               // $VF: monitorexit
               throw var36;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var42 = false;
               continue;
            }
         }
      }

      private class CallbackHandler extends Handler {
         private static final int MSG_MEDIA_PLAY_PAUSE_KEY_DOUBLE_TAP_TIMEOUT = 1;
         final MediaSessionCompat.Callback this$0;

         CallbackHandler(MediaSessionCompat.Callback var1, Looper var2) {
            super(var2);
            this.this$0 = var1;
         }

         public void handleMessage(Message param1) {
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
            // 00: aload 1
            // 01: getfield android/os/Message.what I
            // 04: bipush 1
            // 05: if_icmpne 6b
            // 08: aload 0
            // 09: getfield android/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 0c: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mLock Ljava/lang/Object;
            // 0f: astore 2
            // 10: aload 2
            // 11: monitorenter
            // 12: aload 0
            // 13: getfield android/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 16: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mSessionImpl Ljava/lang/ref/WeakReference;
            // 19: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
            // 1c: checkcast android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl
            // 1f: astore 3
            // 20: aload 0
            // 21: getfield android/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 24: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mCallbackHandler Landroid/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler;
            // 27: astore 4
            // 29: aload 2
            // 2a: monitorexit
            // 2b: aload 3
            // 2c: ifnull 65
            // 2f: aload 0
            // 30: getfield android/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 33: aload 3
            // 34: invokeinterface android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl.getCallback ()Landroid/support/v4/media/session/MediaSessionCompat$Callback; 1
            // 39: if_acmpne 65
            // 3c: aload 4
            // 3e: ifnonnull 44
            // 41: goto 65
            // 44: aload 3
            // 45: aload 1
            // 46: getfield android/os/Message.obj Ljava/lang/Object;
            // 49: checkcast androidx/media/MediaSessionManager$RemoteUserInfo
            // 4c: invokeinterface android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo (Landroidx/media/MediaSessionManager$RemoteUserInfo;)V 2
            // 51: aload 0
            // 52: getfield android/support/v4/media/session/MediaSessionCompat$Callback$CallbackHandler.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 55: aload 3
            // 56: aload 4
            // 58: invokevirtual android/support/v4/media/session/MediaSessionCompat$Callback.handleMediaPlayPauseIfPendingOnHandler (Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImpl;Landroid/os/Handler;)V
            // 5b: aload 3
            // 5c: aconst_null
            // 5d: invokeinterface android/support/v4/media/session/MediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo (Landroidx/media/MediaSessionManager$RemoteUserInfo;)V 2
            // 62: goto 6b
            // 65: return
            // 66: astore 1
            // 67: aload 2
            // 68: monitorexit
            // 69: aload 1
            // 6a: athrow
            // 6b: return
         }
      }

      private class MediaSessionCallbackApi21 extends android.media.session.MediaSession.Callback {
         final MediaSessionCompat.Callback this$0;

         MediaSessionCallbackApi21(MediaSessionCompat.Callback var1) {
            this.this$0 = var1;
         }

         private void clearCurrentControllerInfo(MediaSessionCompat.MediaSessionImpl var1) {
            var1.setCurrentControllerInfo(null);
         }

         private MediaSessionCompat.MediaSessionImplApi21 getSessionImplIfCallbackIsSet() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$Callback$MediaSessionCallbackApi21.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mLock Ljava/lang/Object;
            // 07: astore 2
            // 08: aload 2
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$Callback$MediaSessionCallbackApi21.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$Callback.mSessionImpl Ljava/lang/ref/WeakReference;
            // 11: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
            // 14: checkcast android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21
            // 17: astore 1
            // 18: aload 2
            // 19: monitorexit
            // 1a: aload 1
            // 1b: ifnull 2c
            // 1e: aload 0
            // 1f: getfield android/support/v4/media/session/MediaSessionCompat$Callback$MediaSessionCallbackApi21.this$0 Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 22: aload 1
            // 23: invokevirtual android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.getCallback ()Landroid/support/v4/media/session/MediaSessionCompat$Callback;
            // 26: if_acmpne 2c
            // 29: goto 2e
            // 2c: aconst_null
            // 2d: astore 1
            // 2e: aload 1
            // 2f: areturn
            // 30: astore 1
            // 31: aload 2
            // 32: monitorexit
            // 33: aload 1
            // 34: athrow
         }

         private void setCurrentControllerInfo(MediaSessionCompat.MediaSessionImpl var1) {
            if (VERSION.SDK_INT < 28) {
               String var3 = var1.getCallingPackage();
               String var2 = var3;
               if (TextUtils.isEmpty(var3)) {
                  var2 = "android.media.session.MediaController";
               }

               var1.setCurrentControllerInfo(new MediaSessionManager.RemoteUserInfo(var2, -1, -1));
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public void onCommand(String var1, Bundle var2, ResultReceiver var3) {
            MediaSessionCompat.MediaSessionImplApi21 var8 = this.getSessionImplIfCallbackIsSet();
            if (var8 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var8);

               label119: {
                  label118: {
                     boolean var5;
                     try {
                        var5 = var1.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER");
                     } catch (BadParcelableException var21) {
                        boolean var10001 = false;
                        break label118;
                     }

                     Object var7 = null;
                     Object var6 = null;
                     label115:
                     if (var5) {
                        try {
                           var7 = new Bundle();
                           var25 = var8.getSessionToken();
                           var22 = var25.getExtraBinder();
                        } catch (BadParcelableException var11) {
                           boolean var29 = false;
                           break label115;
                        }

                        IBinder var23;
                        if (var22 == null) {
                           var23 = (IBinder)var6;
                        } else {
                           try {
                              var23 = var22.asBinder();
                           } catch (BadParcelableException var10) {
                              boolean var30 = false;
                              break label115;
                           }
                        }

                        try {
                           BundleCompat.putBinder((Bundle)var7, "android.support.v4.media.session.EXTRA_BINDER", var23);
                           ParcelUtils.putVersionedParcelable((Bundle)var7, "android.support.v4.media.session.SESSION_TOKEN2", var25.getSession2Token());
                           var3.send(0, (Bundle)var7);
                           break label119;
                        } catch (BadParcelableException var9) {
                           boolean var31 = false;
                        }
                     } else {
                        label114: {
                           try {
                              var5 = var1.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM");
                           } catch (BadParcelableException var20) {
                              boolean var32 = false;
                              break label114;
                           }

                           if (var5) {
                              try {
                                 this.this$0
                                    .onAddQueueItem(
                                       (MediaDescriptionCompat)var2.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION")
                                    );
                                 break label119;
                              } catch (BadParcelableException var12) {
                                 boolean var33 = false;
                              }
                           } else {
                              label110: {
                                 try {
                                    var5 = var1.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT");
                                 } catch (BadParcelableException var19) {
                                    boolean var34 = false;
                                    break label110;
                                 }

                                 if (var5) {
                                    try {
                                       this.this$0
                                          .onAddQueueItem(
                                             (MediaDescriptionCompat)var2.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"),
                                             var2.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX")
                                          );
                                       break label119;
                                    } catch (BadParcelableException var13) {
                                       boolean var35 = false;
                                    }
                                 } else {
                                    label126: {
                                       try {
                                          if (var1.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                                             this.this$0
                                                .onRemoveQueueItem(
                                                   (MediaDescriptionCompat)var2.getParcelable(
                                                      "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                                                   )
                                                );
                                             break label119;
                                          }
                                       } catch (BadParcelableException var18) {
                                          boolean var36 = false;
                                          break label126;
                                       }

                                       int var4;
                                       label102: {
                                          try {
                                             if (var1.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                                                if (var8.mQueue == null) {
                                                   break label119;
                                                }

                                                var4 = var2.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                                                break label102;
                                             }
                                          } catch (BadParcelableException var17) {
                                             boolean var37 = false;
                                             break label126;
                                          }

                                          try {
                                             this.this$0.onCommand(var1, var2, var3);
                                             break label119;
                                          } catch (BadParcelableException var16) {
                                             boolean var38 = false;
                                             break label126;
                                          }
                                       }

                                       MediaSessionCompat.QueueItem var24 = (MediaSessionCompat.QueueItem)var7;
                                       if (var4 >= 0) {
                                          var24 = (MediaSessionCompat.QueueItem)var7;

                                          try {
                                             if (var4 < var8.mQueue.size()) {
                                                var24 = var8.mQueue.get(var4);
                                             }
                                          } catch (BadParcelableException var15) {
                                             boolean var39 = false;
                                             break label126;
                                          }
                                       }

                                       if (var24 == null) {
                                          break label119;
                                       }

                                       try {
                                          this.this$0.onRemoveQueueItem(var24.getDescription());
                                          break label119;
                                       } catch (BadParcelableException var14) {
                                          boolean var40 = false;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
               }

               this.clearCurrentControllerInfo(var8);
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public void onCustomAction(String var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var6 = this.getSessionImplIfCallbackIsSet();
            if (var6 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var6);

               label119: {
                  label125: {
                     boolean var5;
                     try {
                        var5 = var1.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                     } catch (BadParcelableException var13) {
                        boolean var10001 = false;
                        break label125;
                     }

                     if (var5) {
                        try {
                           Uri var23 = (Uri)var2.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                           var2 = var2.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                           MediaSessionCompat.ensureClassLoader(var2);
                           this.this$0.onPlayFromUri(var23, var2);
                           break label119;
                        } catch (BadParcelableException var7) {
                           boolean var41 = false;
                        }
                     } else {
                        label127: {
                           try {
                              if (var1.equals("android.support.v4.media.session.action.PREPARE")) {
                                 this.this$0.onPrepare();
                                 break label119;
                              }
                           } catch (BadParcelableException var18) {
                              boolean var31 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                 var1 = var2.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                 var2 = var2.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                 MediaSessionCompat.ensureClassLoader(var2);
                                 this.this$0.onPrepareFromMediaId(var1, var2);
                                 break label119;
                              }
                           } catch (BadParcelableException var12) {
                              boolean var32 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                 var1 = var2.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                 var2 = var2.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                 MediaSessionCompat.ensureClassLoader(var2);
                                 this.this$0.onPrepareFromSearch(var1, var2);
                                 break label119;
                              }
                           } catch (BadParcelableException var17) {
                              boolean var33 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                 Uri var20 = (Uri)var2.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                 var2 = var2.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                 MediaSessionCompat.ensureClassLoader(var2);
                                 this.this$0.onPrepareFromUri(var20, var2);
                                 break label119;
                              }
                           } catch (BadParcelableException var11) {
                              boolean var34 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                 var5 = var2.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                                 this.this$0.onSetCaptioningEnabled(var5);
                                 break label119;
                              }
                           } catch (BadParcelableException var16) {
                              boolean var35 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                 int var29 = var2.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                                 this.this$0.onSetRepeatMode(var29);
                                 break label119;
                              }
                           } catch (BadParcelableException var10) {
                              boolean var36 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                 int var4 = var2.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                                 this.this$0.onSetShuffleMode(var4);
                                 break label119;
                              }
                           } catch (BadParcelableException var15) {
                              boolean var37 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.SET_RATING")) {
                                 RatingCompat var19 = (RatingCompat)var2.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                 var2 = var2.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                 MediaSessionCompat.ensureClassLoader(var2);
                                 this.this$0.onSetRating(var19, var2);
                                 break label119;
                              }
                           } catch (BadParcelableException var9) {
                              boolean var38 = false;
                              break label127;
                           }

                           try {
                              if (var1.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                 float var3 = var2.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0F);
                                 this.this$0.onSetPlaybackSpeed(var3);
                                 break label119;
                              }
                           } catch (BadParcelableException var14) {
                              boolean var39 = false;
                              break label127;
                           }

                           try {
                              this.this$0.onCustomAction(var1, var2);
                              break label119;
                           } catch (BadParcelableException var8) {
                              boolean var40 = false;
                           }
                        }
                     }
                  }

                  Log.e("MediaSessionCompat", "Could not unparcel the data.");
               }

               this.clearCurrentControllerInfo(var6);
            }
         }

         public void onFastForward() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onFastForward();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public boolean onMediaButtonEvent(Intent var1) {
            MediaSessionCompat.MediaSessionImplApi21 var4 = this.getSessionImplIfCallbackIsSet();
            boolean var2 = false;
            if (var4 == null) {
               return false;
            } else {
               this.setCurrentControllerInfo(var4);
               boolean var3 = this.this$0.onMediaButtonEvent(var1);
               this.clearCurrentControllerInfo(var4);
               if (var3 || super.onMediaButtonEvent(var1)) {
                  var2 = true;
               }

               return var2;
            }
         }

         public void onPause() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onPause();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onPlay() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onPlay();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onPlayFromMediaId(String var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPlayFromMediaId(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onPlayFromSearch(String var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPlayFromSearch(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onPlayFromUri(Uri var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPlayFromUri(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onPrepare() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onPrepare();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onPrepareFromMediaId(String var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPrepareFromMediaId(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onPrepareFromSearch(String var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPrepareFromSearch(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onPrepareFromUri(Uri var1, Bundle var2) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               MediaSessionCompat.ensureClassLoader(var2);
               this.setCurrentControllerInfo(var3);
               this.this$0.onPrepareFromUri(var1, var2);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onRewind() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onRewind();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onSeekTo(long var1) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               this.setCurrentControllerInfo(var3);
               this.this$0.onSeekTo(var1);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onSetPlaybackSpeed(float var1) {
            MediaSessionCompat.MediaSessionImplApi21 var2 = this.getSessionImplIfCallbackIsSet();
            if (var2 != null) {
               this.setCurrentControllerInfo(var2);
               this.this$0.onSetPlaybackSpeed(var1);
               this.clearCurrentControllerInfo(var2);
            }
         }

         public void onSetRating(Rating var1) {
            MediaSessionCompat.MediaSessionImplApi21 var2 = this.getSessionImplIfCallbackIsSet();
            if (var2 != null) {
               this.setCurrentControllerInfo(var2);
               this.this$0.onSetRating(RatingCompat.fromRating(var1));
               this.clearCurrentControllerInfo(var2);
            }
         }

         public void onSetRating(Rating var1, Bundle var2) {
         }

         public void onSkipToNext() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onSkipToNext();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onSkipToPrevious() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onSkipToPrevious();
               this.clearCurrentControllerInfo(var1);
            }
         }

         public void onSkipToQueueItem(long var1) {
            MediaSessionCompat.MediaSessionImplApi21 var3 = this.getSessionImplIfCallbackIsSet();
            if (var3 != null) {
               this.setCurrentControllerInfo(var3);
               this.this$0.onSkipToQueueItem(var1);
               this.clearCurrentControllerInfo(var3);
            }
         }

         public void onStop() {
            MediaSessionCompat.MediaSessionImplApi21 var1 = this.getSessionImplIfCallbackIsSet();
            if (var1 != null) {
               this.setCurrentControllerInfo(var1);
               this.this$0.onStop();
               this.clearCurrentControllerInfo(var1);
            }
         }
      }
   }

   interface MediaSessionImpl {
      MediaSessionCompat.Callback getCallback();

      String getCallingPackage();

      MediaSessionManager.RemoteUserInfo getCurrentControllerInfo();

      Object getMediaSession();

      PlaybackStateCompat getPlaybackState();

      Object getRemoteControlClient();

      MediaSessionCompat.Token getSessionToken();

      boolean isActive();

      void release();

      void sendSessionEvent(String var1, Bundle var2);

      void setActive(boolean var1);

      void setCallback(MediaSessionCompat.Callback var1, Handler var2);

      void setCaptioningEnabled(boolean var1);

      void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo var1);

      void setExtras(Bundle var1);

      void setFlags(int var1);

      void setMediaButtonReceiver(PendingIntent var1);

      void setMetadata(MediaMetadataCompat var1);

      void setPlaybackState(PlaybackStateCompat var1);

      void setPlaybackToLocal(int var1);

      void setPlaybackToRemote(VolumeProviderCompat var1);

      void setQueue(List<MediaSessionCompat.QueueItem> var1);

      void setQueueTitle(CharSequence var1);

      void setRatingType(int var1);

      void setRepeatMode(int var1);

      void setSessionActivity(PendingIntent var1);

      void setShuffleMode(int var1);
   }

   static class MediaSessionImplApi18 extends MediaSessionCompat.MediaSessionImplBase {
      private static boolean sIsMbrPendingIntentSupported;

      MediaSessionImplApi18(Context var1, String var2, ComponentName var3, PendingIntent var4, VersionedParcelable var5, Bundle var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      int getRccTransportControlFlagsFromActions(long var1) {
         int var4 = super.getRccTransportControlFlagsFromActions(var1);
         int var3 = var4;
         if ((var1 & 256L) != 0L) {
            var3 = var4 | 256;
         }

         return var3;
      }

      @Override
      void registerMediaButtonEventReceiver(PendingIntent var1, ComponentName var2) {
         if (sIsMbrPendingIntentSupported) {
            try {
               this.mAudioManager.registerMediaButtonEventReceiver(var1);
            } catch (NullPointerException var4) {
               Log.w("MediaSessionCompat", "Unable to register media button event receiver with PendingIntent, falling back to ComponentName.");
               sIsMbrPendingIntentSupported = false;
            }
         }

         if (!sIsMbrPendingIntentSupported) {
            super.registerMediaButtonEventReceiver(var1, var2);
         }
      }

      @Override
      public void setCallback(MediaSessionCompat.Callback var1, Handler var2) {
         super.setCallback(var1, var2);
         if (var1 == null) {
            this.mRcc.setPlaybackPositionUpdateListener(null);
         } else {
            OnPlaybackPositionUpdateListener var3 = new OnPlaybackPositionUpdateListener(this) {
               final MediaSessionCompat.MediaSessionImplApi18 this$0;

               {
                  this.this$0 = var1;
               }

               public void onPlaybackPositionUpdate(long var1) {
                  this.this$0.postToHandler(18, -1, -1, Long.valueOf(var1), null);
               }
            };
            this.mRcc.setPlaybackPositionUpdateListener(var3);
         }
      }

      @Override
      void setRccState(PlaybackStateCompat var1) {
         long var5 = var1.getPosition();
         float var2 = var1.getPlaybackSpeed();
         long var9 = var1.getLastPositionUpdateTime();
         long var11 = SystemClock.elapsedRealtime();
         long var3 = var5;
         if (var1.getState() == 3) {
            long var7 = 0L;
            var3 = var5;
            if (var5 > 0L) {
               var3 = var7;
               if (var9 > 0L) {
                  var7 = var11 - var9;
                  var3 = var7;
                  if (var2 > 0.0F) {
                     var3 = var7;
                     if (var2 != 1.0F) {
                        var3 = (long)((float)var7 * var2);
                     }
                  }
               }

               var3 = var5 + var3;
            }
         }

         this.mRcc.setPlaybackState(this.getRccStateFromState(var1.getState()), var3, var2);
      }

      @Override
      void unregisterMediaButtonEventReceiver(PendingIntent var1, ComponentName var2) {
         if (sIsMbrPendingIntentSupported) {
            this.mAudioManager.unregisterMediaButtonEventReceiver(var1);
         } else {
            super.unregisterMediaButtonEventReceiver(var1, var2);
         }
      }
   }

   static class MediaSessionImplApi19 extends MediaSessionCompat.MediaSessionImplApi18 {
      MediaSessionImplApi19(Context var1, String var2, ComponentName var3, PendingIntent var4, VersionedParcelable var5, Bundle var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      MetadataEditor buildRccMetadata(Bundle var1) {
         MetadataEditor var4 = super.buildRccMetadata(var1);
         long var2;
         if (this.mState == null) {
            var2 = 0L;
         } else {
            var2 = this.mState.getActions();
         }

         if ((var2 & 128L) != 0L) {
            var4.addEditableKey(268435457);
         }

         if (var1 == null) {
            return var4;
         } else {
            if (var1.containsKey("android.media.metadata.YEAR")) {
               var4.putLong(8, var1.getLong("android.media.metadata.YEAR"));
            }

            if (var1.containsKey("android.media.metadata.RATING")) {
               var4.putObject(101, var1.getParcelable("android.media.metadata.RATING"));
            }

            if (var1.containsKey("android.media.metadata.USER_RATING")) {
               var4.putObject(268435457, var1.getParcelable("android.media.metadata.USER_RATING"));
            }

            return var4;
         }
      }

      @Override
      int getRccTransportControlFlagsFromActions(long var1) {
         int var4 = super.getRccTransportControlFlagsFromActions(var1);
         int var3 = var4;
         if ((var1 & 128L) != 0L) {
            var3 = var4 | 512;
         }

         return var3;
      }

      @Override
      public void setCallback(MediaSessionCompat.Callback var1, Handler var2) {
         super.setCallback(var1, var2);
         if (var1 == null) {
            this.mRcc.setMetadataUpdateListener(null);
         } else {
            OnMetadataUpdateListener var3 = new OnMetadataUpdateListener(this) {
               final MediaSessionCompat.MediaSessionImplApi19 this$0;

               {
                  this.this$0 = var1;
               }

               public void onMetadataUpdate(int var1, Object var2) {
                  if (var1 == 268435457 && var2 instanceof Rating) {
                     this.this$0.postToHandler(19, -1, -1, RatingCompat.fromRating(var2), null);
                  }
               }
            };
            this.mRcc.setMetadataUpdateListener(var3);
         }
      }
   }

   static class MediaSessionImplApi21 implements MediaSessionCompat.MediaSessionImpl {
      MediaSessionCompat.Callback mCallback;
      boolean mCaptioningEnabled;
      boolean mDestroyed;
      final RemoteCallbackList<IMediaControllerCallback> mExtraControllerCallbacks;
      final Object mLock = new Object();
      MediaMetadataCompat mMetadata;
      PlaybackStateCompat mPlaybackState;
      List<MediaSessionCompat.QueueItem> mQueue;
      int mRatingType;
      MediaSessionManager.RemoteUserInfo mRemoteUserInfo;
      int mRepeatMode;
      final MediaSession mSessionFwk;
      Bundle mSessionInfo;
      int mShuffleMode;
      final MediaSessionCompat.Token mToken;

      MediaSessionImplApi21(Context var1, String var2, VersionedParcelable var3, Bundle var4) {
         this.mDestroyed = false;
         this.mExtraControllerCallbacks = new RemoteCallbackList();
         MediaSession var5 = this.createFwkMediaSession(var1, var2, var4);
         this.mSessionFwk = var5;
         this.mToken = new MediaSessionCompat.Token(var5.getSessionToken(), new MediaSessionCompat.MediaSessionImplApi21.ExtraSession(this), var3);
         this.mSessionInfo = var4;
         this.setFlags(3);
      }

      MediaSessionImplApi21(Object var1) {
         this.mDestroyed = false;
         this.mExtraControllerCallbacks = new RemoteCallbackList();
         if (var1 instanceof MediaSession) {
            var1 = var1;
            this.mSessionFwk = var1;
            this.mToken = new MediaSessionCompat.Token(var1.getSessionToken(), new MediaSessionCompat.MediaSessionImplApi21.ExtraSession(this));
            this.mSessionInfo = null;
            this.setFlags(3);
         } else {
            throw new IllegalArgumentException("mediaSession is not a valid MediaSession object");
         }
      }

      public MediaSession createFwkMediaSession(Context var1, String var2, Bundle var3) {
         return new MediaSession(var1, var2);
      }

      @Override
      public MediaSessionCompat.Callback getCallback() {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mCallback Landroid/support/v4/media/session/MediaSessionCompat$Callback;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      @Override
      public String getCallingPackage() {
         if (VERSION.SDK_INT < 24) {
            return null;
         } else {
            try {
               return (String)this.mSessionFwk.getClass().getMethod("getCallingPackage").invoke(this.mSessionFwk);
            } catch (Exception var2) {
               Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", var2);
               return null;
            }
         }
      }

      @Override
      public MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mRemoteUserInfo Landroidx/media/MediaSessionManager$RemoteUserInfo;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      @Override
      public Object getMediaSession() {
         return this.mSessionFwk;
      }

      @Override
      public PlaybackStateCompat getPlaybackState() {
         return this.mPlaybackState;
      }

      @Override
      public Object getRemoteControlClient() {
         return null;
      }

      @Override
      public MediaSessionCompat.Token getSessionToken() {
         return this.mToken;
      }

      @Override
      public boolean isActive() {
         return this.mSessionFwk.isActive();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void release() {
         this.mDestroyed = true;
         this.mExtraControllerCallbacks.kill();
         label25:
         if (VERSION.SDK_INT == 27) {
            Exception var10000;
            label27: {
               Handler var4;
               try {
                  Field var1 = this.mSessionFwk.getClass().getDeclaredField("mCallback");
                  var1.setAccessible(true);
                  var4 = (Handler)var1.get(this.mSessionFwk);
               } catch (Exception var3) {
                  var10000 = var3;
                  boolean var10001 = false;
                  break label27;
               }

               if (var4 == null) {
                  break label25;
               }

               try {
                  var4.removeCallbacksAndMessages(null);
                  break label25;
               } catch (Exception var2) {
                  var10000 = var2;
                  boolean var6 = false;
               }
            }

            Exception var5 = var10000;
            Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", var5);
         }

         this.mSessionFwk.setCallback(null);
         this.mSessionFwk.release();
      }

      @Override
      public void sendSessionEvent(String var1, Bundle var2) {
         if (VERSION.SDK_INT < 23) {
            for (int var3 = this.mExtraControllerCallbacks.beginBroadcast() - 1; var3 >= 0; var3--) {
               IMediaControllerCallback var4 = (IMediaControllerCallback)this.mExtraControllerCallbacks.getBroadcastItem(var3);

               try {
                  var4.onEvent(var1, var2);
               } catch (RemoteException var5) {
               }
            }

            this.mExtraControllerCallbacks.finishBroadcast();
         }

         this.mSessionFwk.sendSessionEvent(var1, var2);
      }

      @Override
      public void setActive(boolean var1) {
         this.mSessionFwk.setActive(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void setCallback(MediaSessionCompat.Callback var1, Handler var2) {
         Object var4 = this.mLock;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label229: {
            MediaSession var5;
            try {
               this.mCallback = var1;
               var5 = this.mSessionFwk;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var10001 = false;
               break label229;
            }

            android.media.session.MediaSession.Callback var3;
            if (var1 == null) {
               var3 = null;
            } else {
               try {
                  var3 = var1.mCallbackFwk;
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var49 = false;
                  break label229;
               }
            }

            try {
               var5.setCallback(var3, var2);
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var50 = false;
               break label229;
            }

            if (var1 != null) {
               try {
                  var1.setSessionImpl(this, var2);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var51 = false;
                  break label229;
               }
            }

            label211:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var52 = false;
               break label211;
            }
         }

         while (true) {
            Throwable var48 = var10000;

            try {
               // $VF: monitorexit
               throw var48;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var53 = false;
               continue;
            }
         }
      }

      @Override
      public void setCaptioningEnabled(boolean var1) {
         if (this.mCaptioningEnabled != var1) {
            this.mCaptioningEnabled = var1;

            for (int var2 = this.mExtraControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
               IMediaControllerCallback var3 = (IMediaControllerCallback)this.mExtraControllerCallbacks.getBroadcastItem(var2);

               try {
                  var3.onCaptioningEnabledChanged(var1);
               } catch (RemoteException var4) {
               }
            }

            this.mExtraControllerCallbacks.finishBroadcast();
         }
      }

      @Override
      public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplApi21.mRemoteUserInfo Landroidx/media/MediaSessionManager$RemoteUserInfo;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      @Override
      public void setExtras(Bundle var1) {
         this.mSessionFwk.setExtras(var1);
      }

      @Override
      public void setFlags(int var1) {
         this.mSessionFwk.setFlags(var1 | 1 | 2);
      }

      @Override
      public void setMediaButtonReceiver(PendingIntent var1) {
         this.mSessionFwk.setMediaButtonReceiver(var1);
      }

      @Override
      public void setMetadata(MediaMetadataCompat var1) {
         this.mMetadata = var1;
         MediaSession var2 = this.mSessionFwk;
         MediaMetadata var3;
         if (var1 == null) {
            var3 = null;
         } else {
            var3 = (MediaMetadata)var1.getMediaMetadata();
         }

         var2.setMetadata(var3);
      }

      @Override
      public void setPlaybackState(PlaybackStateCompat var1) {
         this.mPlaybackState = var1;

         for (int var2 = this.mExtraControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mExtraControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onPlaybackStateChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mExtraControllerCallbacks.finishBroadcast();
         MediaSession var6 = this.mSessionFwk;
         PlaybackState var5;
         if (var1 == null) {
            var5 = null;
         } else {
            var5 = (PlaybackState)var1.getPlaybackState();
         }

         var6.setPlaybackState(var5);
      }

      @Override
      public void setPlaybackToLocal(int var1) {
         Builder var2 = new Builder();
         var2.setLegacyStreamType(var1);
         this.mSessionFwk.setPlaybackToLocal(var2.build());
      }

      @Override
      public void setPlaybackToRemote(VolumeProviderCompat var1) {
         this.mSessionFwk.setPlaybackToRemote((VolumeProvider)var1.getVolumeProvider());
      }

      @Override
      public void setQueue(List<MediaSessionCompat.QueueItem> var1) {
         this.mQueue = var1;
         if (var1 == null) {
            this.mSessionFwk.setQueue(null);
         } else {
            ArrayList var2 = new ArrayList();
            Iterator var3 = var1.iterator();

            while (var3.hasNext()) {
               var2.add((android.media.session.MediaSession.QueueItem)((MediaSessionCompat.QueueItem)var3.next()).getQueueItem());
            }

            this.mSessionFwk.setQueue(var2);
         }
      }

      @Override
      public void setQueueTitle(CharSequence var1) {
         this.mSessionFwk.setQueueTitle(var1);
      }

      @Override
      public void setRatingType(int var1) {
         this.mRatingType = var1;
      }

      @Override
      public void setRepeatMode(int var1) {
         if (this.mRepeatMode != var1) {
            this.mRepeatMode = var1;

            for (int var2 = this.mExtraControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
               IMediaControllerCallback var3 = (IMediaControllerCallback)this.mExtraControllerCallbacks.getBroadcastItem(var2);

               try {
                  var3.onRepeatModeChanged(var1);
               } catch (RemoteException var4) {
               }
            }

            this.mExtraControllerCallbacks.finishBroadcast();
         }
      }

      @Override
      public void setSessionActivity(PendingIntent var1) {
         this.mSessionFwk.setSessionActivity(var1);
      }

      @Override
      public void setShuffleMode(int var1) {
         if (this.mShuffleMode != var1) {
            this.mShuffleMode = var1;

            for (int var2 = this.mExtraControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
               IMediaControllerCallback var3 = (IMediaControllerCallback)this.mExtraControllerCallbacks.getBroadcastItem(var2);

               try {
                  var3.onShuffleModeChanged(var1);
               } catch (RemoteException var4) {
               }
            }

            this.mExtraControllerCallbacks.finishBroadcast();
         }
      }

      class ExtraSession extends IMediaSession.Stub {
         final MediaSessionCompat.MediaSessionImplApi21 this$0;

         ExtraSession(MediaSessionCompat.MediaSessionImplApi21 var1) {
            this.this$0 = var1;
         }

         @Override
         public void addQueueItem(MediaDescriptionCompat var1) {
            throw new AssertionError();
         }

         @Override
         public void addQueueItemAt(MediaDescriptionCompat var1, int var2) {
            throw new AssertionError();
         }

         @Override
         public void adjustVolume(int var1, int var2, String var3) {
            throw new AssertionError();
         }

         @Override
         public void fastForward() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public Bundle getExtras() {
            throw new AssertionError();
         }

         @Override
         public long getFlags() {
            throw new AssertionError();
         }

         @Override
         public PendingIntent getLaunchPendingIntent() {
            throw new AssertionError();
         }

         @Override
         public MediaMetadataCompat getMetadata() {
            throw new AssertionError();
         }

         @Override
         public String getPackageName() {
            throw new AssertionError();
         }

         @Override
         public PlaybackStateCompat getPlaybackState() {
            return MediaSessionCompat.getStateWithUpdatedPosition(this.this$0.mPlaybackState, this.this$0.mMetadata);
         }

         @Override
         public List<MediaSessionCompat.QueueItem> getQueue() {
            return null;
         }

         @Override
         public CharSequence getQueueTitle() {
            throw new AssertionError();
         }

         @Override
         public int getRatingType() {
            return this.this$0.mRatingType;
         }

         @Override
         public int getRepeatMode() {
            return this.this$0.mRepeatMode;
         }

         @Override
         public Bundle getSessionInfo() {
            Bundle var1;
            if (this.this$0.mSessionInfo == null) {
               var1 = null;
            } else {
               var1 = new Bundle(this.this$0.mSessionInfo);
            }

            return var1;
         }

         @Override
         public int getShuffleMode() {
            return this.this$0.mShuffleMode;
         }

         @Override
         public String getTag() {
            throw new AssertionError();
         }

         @Override
         public ParcelableVolumeInfo getVolumeAttributes() {
            throw new AssertionError();
         }

         @Override
         public boolean isCaptioningEnabled() {
            return this.this$0.mCaptioningEnabled;
         }

         @Override
         public boolean isShuffleModeEnabledRemoved() {
            return false;
         }

         @Override
         public boolean isTransportControlEnabled() {
            throw new AssertionError();
         }

         @Override
         public void next() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void pause() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void play() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void playFromMediaId(String var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void playFromSearch(String var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void playFromUri(Uri var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void prepare() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void prepareFromMediaId(String var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void prepareFromSearch(String var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void prepareFromUri(Uri var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void previous() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void rate(RatingCompat var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void rateWithExtras(RatingCompat var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void registerCallbackListener(IMediaControllerCallback var1) {
            if (!this.this$0.mDestroyed) {
               MediaSessionManager.RemoteUserInfo var2 = new MediaSessionManager.RemoteUserInfo(
                  "android.media.session.MediaController", getCallingPid(), getCallingUid()
               );
               this.this$0.mExtraControllerCallbacks.register(var1, var2);
            }
         }

         @Override
         public void removeQueueItem(MediaDescriptionCompat var1) {
            throw new AssertionError();
         }

         @Override
         public void removeQueueItemAt(int var1) {
            throw new AssertionError();
         }

         @Override
         public void rewind() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void seekTo(long var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void sendCommand(String var1, Bundle var2, MediaSessionCompat.ResultReceiverWrapper var3) {
            throw new AssertionError();
         }

         @Override
         public void sendCustomAction(String var1, Bundle var2) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public boolean sendMediaButton(KeyEvent var1) {
            throw new AssertionError();
         }

         @Override
         public void setCaptioningEnabled(boolean var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void setPlaybackSpeed(float var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void setRepeatMode(int var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void setShuffleMode(int var1) throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void setShuffleModeEnabledRemoved(boolean var1) throws RemoteException {
         }

         @Override
         public void setVolumeTo(int var1, int var2, String var3) {
            throw new AssertionError();
         }

         @Override
         public void skipToQueueItem(long var1) {
            throw new AssertionError();
         }

         @Override
         public void stop() throws RemoteException {
            throw new AssertionError();
         }

         @Override
         public void unregisterCallbackListener(IMediaControllerCallback var1) {
            this.this$0.mExtraControllerCallbacks.unregister(var1);
         }
      }
   }

   static class MediaSessionImplApi22 extends MediaSessionCompat.MediaSessionImplApi21 {
      MediaSessionImplApi22(Context var1, String var2, VersionedParcelable var3, Bundle var4) {
         super(var1, var2, var3, var4);
      }

      MediaSessionImplApi22(Object var1) {
         super(var1);
      }

      @Override
      public void setRatingType(int var1) {
         this.mSessionFwk.setRatingType(var1);
      }
   }

   static class MediaSessionImplApi28 extends MediaSessionCompat.MediaSessionImplApi22 {
      MediaSessionImplApi28(Context var1, String var2, VersionedParcelable var3, Bundle var4) {
         super(var1, var2, var3, var4);
      }

      MediaSessionImplApi28(Object var1) {
         super(var1);
      }

      @Override
      public final MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
         return new MediaSessionManager.RemoteUserInfo(this.mSessionFwk.getCurrentControllerInfo());
      }

      @Override
      public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo var1) {
      }
   }

   static class MediaSessionImplApi29 extends MediaSessionCompat.MediaSessionImplApi28 {
      MediaSessionImplApi29(Context var1, String var2, VersionedParcelable var3, Bundle var4) {
         super(var1, var2, var3, var4);
      }

      MediaSessionImplApi29(Object var1) {
         super(var1);
         this.mSessionInfo = ((MediaSession)var1).getController().getSessionInfo();
      }

      @Override
      public MediaSession createFwkMediaSession(Context var1, String var2, Bundle var3) {
         return new MediaSession(var1, var2, var3);
      }
   }

   static class MediaSessionImplBase implements MediaSessionCompat.MediaSessionImpl {
      static final int RCC_PLAYSTATE_NONE = 0;
      final AudioManager mAudioManager;
      volatile MediaSessionCompat.Callback mCallback;
      boolean mCaptioningEnabled;
      private final Context mContext;
      final RemoteCallbackList<IMediaControllerCallback> mControllerCallbacks;
      boolean mDestroyed;
      Bundle mExtras;
      int mFlags;
      private MediaSessionCompat.MediaSessionImplBase.MessageHandler mHandler;
      boolean mIsActive;
      int mLocalStream;
      final Object mLock = new Object();
      private final ComponentName mMediaButtonReceiverComponentName;
      private final PendingIntent mMediaButtonReceiverIntent;
      MediaMetadataCompat mMetadata;
      final String mPackageName;
      List<MediaSessionCompat.QueueItem> mQueue;
      CharSequence mQueueTitle;
      int mRatingType;
      final RemoteControlClient mRcc;
      private MediaSessionManager.RemoteUserInfo mRemoteUserInfo;
      int mRepeatMode;
      PendingIntent mSessionActivity;
      final Bundle mSessionInfo;
      int mShuffleMode;
      PlaybackStateCompat mState;
      private final MediaSessionCompat.MediaSessionImplBase.MediaSessionStub mStub;
      final String mTag;
      private final MediaSessionCompat.Token mToken;
      private VolumeProviderCompat.Callback mVolumeCallback;
      VolumeProviderCompat mVolumeProvider;
      int mVolumeType;

      public MediaSessionImplBase(Context var1, String var2, ComponentName var3, PendingIntent var4, VersionedParcelable var5, Bundle var6) {
         this.mControllerCallbacks = new RemoteCallbackList();
         this.mDestroyed = false;
         this.mIsActive = false;
         this.mFlags = 3;
         this.mVolumeCallback = new VolumeProviderCompat.Callback(this) {
            final MediaSessionCompat.MediaSessionImplBase this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onVolumeChanged(VolumeProviderCompat var1) {
               if (this.this$0.mVolumeProvider == var1) {
                  ParcelableVolumeInfo var2 = new ParcelableVolumeInfo(
                     this.this$0.mVolumeType, this.this$0.mLocalStream, var1.getVolumeControl(), var1.getMaxVolume(), var1.getCurrentVolume()
                  );
                  this.this$0.sendVolumeInfoChanged(var2);
               }
            }
         };
         if (var3 != null) {
            this.mContext = var1;
            this.mPackageName = var1.getPackageName();
            this.mSessionInfo = var6;
            this.mAudioManager = (AudioManager)var1.getSystemService("audio");
            this.mTag = var2;
            this.mMediaButtonReceiverComponentName = var3;
            this.mMediaButtonReceiverIntent = var4;
            MediaSessionCompat.MediaSessionImplBase.MediaSessionStub var7 = new MediaSessionCompat.MediaSessionImplBase.MediaSessionStub(this);
            this.mStub = var7;
            this.mToken = new MediaSessionCompat.Token(var7, null, var5);
            this.mRatingType = 0;
            this.mVolumeType = 1;
            this.mLocalStream = 3;
            this.mRcc = new RemoteControlClient(var4);
         } else {
            throw new IllegalArgumentException("MediaButtonReceiver component may not be null");
         }
      }

      private void sendCaptioningEnabled(boolean var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onCaptioningEnabledChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendEvent(String var1, Bundle var2) {
         for (int var3 = this.mControllerCallbacks.beginBroadcast() - 1; var3 >= 0; var3--) {
            IMediaControllerCallback var4 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var3);

            try {
               var4.onEvent(var1, var2);
            } catch (RemoteException var5) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendExtras(Bundle var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onExtrasChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendMetadata(MediaMetadataCompat var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onMetadataChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendQueue(List<MediaSessionCompat.QueueItem> var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onQueueChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendQueueTitle(CharSequence var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onQueueTitleChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendRepeatMode(int var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onRepeatModeChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendSessionDestroyed() {
         for (int var1 = this.mControllerCallbacks.beginBroadcast() - 1; var1 >= 0; var1--) {
            IMediaControllerCallback var2 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var1);

            try {
               var2.onSessionDestroyed();
            } catch (RemoteException var3) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
         this.mControllerCallbacks.kill();
      }

      private void sendShuffleMode(int var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onShuffleModeChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      private void sendState(PlaybackStateCompat var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onPlaybackStateChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      void adjustVolume(int var1, int var2) {
         if (this.mVolumeType == 2) {
            VolumeProviderCompat var3 = this.mVolumeProvider;
            if (var3 != null) {
               var3.onAdjustVolume(var1);
            }
         } else {
            this.mAudioManager.adjustStreamVolume(this.mLocalStream, var1, var2);
         }
      }

      MetadataEditor buildRccMetadata(Bundle var1) {
         MetadataEditor var4 = this.mRcc.editMetadata(true);
         if (var1 == null) {
            return var4;
         } else {
            if (var1.containsKey("android.media.metadata.ART")) {
               Bitmap var3 = (Bitmap)var1.getParcelable("android.media.metadata.ART");
               Bitmap var2 = var3;
               if (var3 != null) {
                  var2 = var3.copy(var3.getConfig(), false);
               }

               var4.putBitmap(100, var2);
            } else if (var1.containsKey("android.media.metadata.ALBUM_ART")) {
               Bitmap var6 = (Bitmap)var1.getParcelable("android.media.metadata.ALBUM_ART");
               Bitmap var5 = var6;
               if (var6 != null) {
                  var5 = var6.copy(var6.getConfig(), false);
               }

               var4.putBitmap(100, var5);
            }

            if (var1.containsKey("android.media.metadata.ALBUM")) {
               var4.putString(1, var1.getString("android.media.metadata.ALBUM"));
            }

            if (var1.containsKey("android.media.metadata.ALBUM_ARTIST")) {
               var4.putString(13, var1.getString("android.media.metadata.ALBUM_ARTIST"));
            }

            if (var1.containsKey("android.media.metadata.ARTIST")) {
               var4.putString(2, var1.getString("android.media.metadata.ARTIST"));
            }

            if (var1.containsKey("android.media.metadata.AUTHOR")) {
               var4.putString(3, var1.getString("android.media.metadata.AUTHOR"));
            }

            if (var1.containsKey("android.media.metadata.COMPILATION")) {
               var4.putString(15, var1.getString("android.media.metadata.COMPILATION"));
            }

            if (var1.containsKey("android.media.metadata.COMPOSER")) {
               var4.putString(4, var1.getString("android.media.metadata.COMPOSER"));
            }

            if (var1.containsKey("android.media.metadata.DATE")) {
               var4.putString(5, var1.getString("android.media.metadata.DATE"));
            }

            if (var1.containsKey("android.media.metadata.DISC_NUMBER")) {
               var4.putLong(14, var1.getLong("android.media.metadata.DISC_NUMBER"));
            }

            if (var1.containsKey("android.media.metadata.DURATION")) {
               var4.putLong(9, var1.getLong("android.media.metadata.DURATION"));
            }

            if (var1.containsKey("android.media.metadata.GENRE")) {
               var4.putString(6, var1.getString("android.media.metadata.GENRE"));
            }

            if (var1.containsKey("android.media.metadata.TITLE")) {
               var4.putString(7, var1.getString("android.media.metadata.TITLE"));
            }

            if (var1.containsKey("android.media.metadata.TRACK_NUMBER")) {
               var4.putLong(0, var1.getLong("android.media.metadata.TRACK_NUMBER"));
            }

            if (var1.containsKey("android.media.metadata.WRITER")) {
               var4.putString(11, var1.getString("android.media.metadata.WRITER"));
            }

            return var4;
         }
      }

      @Override
      public MediaSessionCompat.Callback getCallback() {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mCallback Landroid/support/v4/media/session/MediaSessionCompat$Callback;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      @Override
      public String getCallingPackage() {
         return null;
      }

      @Override
      public MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mRemoteUserInfo Landroidx/media/MediaSessionManager$RemoteUserInfo;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      @Override
      public Object getMediaSession() {
         return null;
      }

      String getPackageNameForUid(int var1) {
         String var3 = this.mContext.getPackageManager().getNameForUid(var1);
         String var2 = var3;
         if (TextUtils.isEmpty(var3)) {
            var2 = "android.media.session.MediaController";
         }

         return var2;
      }

      @Override
      public PlaybackStateCompat getPlaybackState() {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mState Landroid/support/v4/media/session/PlaybackStateCompat;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      int getRccStateFromState(int var1) {
         switch (var1) {
            case 0:
               return 0;
            case 1:
               return 1;
            case 2:
               return 2;
            case 3:
               return 3;
            case 4:
               return 4;
            case 5:
               return 5;
            case 6:
            case 8:
               return 8;
            case 7:
               return 9;
            case 9:
               return 7;
            case 10:
            case 11:
               return 6;
            default:
               return -1;
         }
      }

      int getRccTransportControlFlagsFromActions(long var1) {
         byte var4;
         if ((1L & var1) != 0L) {
            var4 = 32;
         } else {
            var4 = 0;
         }

         int var3 = var4;
         if ((2L & var1) != 0L) {
            var3 = var4 | 16;
         }

         var4 = var3;
         if ((4L & var1) != 0L) {
            var4 = var3 | 4;
         }

         var3 = var4;
         if ((8L & var1) != 0L) {
            var3 = var4 | 2;
         }

         var4 = var3;
         if ((16L & var1) != 0L) {
            var4 = var3 | 1;
         }

         var3 = var4;
         if ((32L & var1) != 0L) {
            var3 = var4 | 128;
         }

         var4 = var3;
         if ((64L & var1) != 0L) {
            var4 = var3 | 64;
         }

         var3 = var4;
         if ((var1 & 512L) != 0L) {
            var3 = var4 | 8;
         }

         return var3;
      }

      @Override
      public Object getRemoteControlClient() {
         return null;
      }

      @Override
      public MediaSessionCompat.Token getSessionToken() {
         return this.mToken;
      }

      @Override
      public boolean isActive() {
         return this.mIsActive;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void postToHandler(int var1, int var2, int var3, Object var4, Bundle var5) {
         Object var6 = this.mLock;
         synchronized (var6){} // $VF: monitorenter 

         Throwable var10000;
         label320: {
            MediaSessionCompat.MediaSessionImplBase.MessageHandler var7;
            try {
               var7 = this.mHandler;
            } catch (Throwable var79) {
               var10000 = var79;
               boolean var10001 = false;
               break label320;
            }

            if (var7 != null) {
               try {
                  var4 = var7.obtainMessage(var1, var2, var3, var4);
                  var84 = new Bundle();
                  var1 = Binder.getCallingUid();
                  var84.putInt("data_calling_uid", var1);
                  var84.putString("data_calling_pkg", this.getPackageNameForUid(var1));
                  var1 = Binder.getCallingPid();
               } catch (Throwable var78) {
                  var10000 = var78;
                  boolean var85 = false;
                  break label320;
               }

               if (var1 > 0) {
                  try {
                     var84.putInt("data_calling_pid", var1);
                  } catch (Throwable var77) {
                     var10000 = var77;
                     boolean var86 = false;
                     break label320;
                  }
               } else {
                  try {
                     var84.putInt("data_calling_pid", -1);
                  } catch (Throwable var76) {
                     var10000 = var76;
                     boolean var87 = false;
                     break label320;
                  }
               }

               if (var5 != null) {
                  try {
                     var84.putBundle("data_extras", var5);
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var88 = false;
                     break label320;
                  }
               }

               try {
                  var4.setData(var84);
                  var4.sendToTarget();
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var89 = false;
                  break label320;
               }
            }

            label300:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var90 = false;
               break label300;
            }
         }

         while (true) {
            Throwable var83 = var10000;

            try {
               // $VF: monitorexit
               throw var83;
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var91 = false;
               continue;
            }
         }
      }

      void registerMediaButtonEventReceiver(PendingIntent var1, ComponentName var2) {
         this.mAudioManager.registerMediaButtonEventReceiver(var2);
      }

      @Override
      public void release() {
         this.mIsActive = false;
         this.mDestroyed = true;
         this.updateMbrAndRcc();
         this.sendSessionDestroyed();
         this.setCallback(null, null);
      }

      @Override
      public void sendSessionEvent(String var1, Bundle var2) {
         this.sendEvent(var1, var2);
      }

      void sendVolumeInfoChanged(ParcelableVolumeInfo var1) {
         for (int var2 = this.mControllerCallbacks.beginBroadcast() - 1; var2 >= 0; var2--) {
            IMediaControllerCallback var3 = (IMediaControllerCallback)this.mControllerCallbacks.getBroadcastItem(var2);

            try {
               var3.onVolumeInfoChanged(var1);
            } catch (RemoteException var4) {
            }
         }

         this.mControllerCallbacks.finishBroadcast();
      }

      @Override
      public void setActive(boolean var1) {
         if (var1 != this.mIsActive) {
            this.mIsActive = var1;
            this.updateMbrAndRcc();
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void setCallback(MediaSessionCompat.Callback var1, Handler var2) {
         Object var4 = this.mLock;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label364: {
            MediaSessionCompat.MediaSessionImplBase.MessageHandler var3;
            try {
               var3 = this.mHandler;
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var10001 = false;
               break label364;
            }

            if (var3 != null) {
               try {
                  var3.removeCallbacksAndMessages(null);
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var63 = false;
                  break label364;
               }
            }

            if (var1 != null && var2 != null) {
               try {
                  var3 = new MediaSessionCompat.MediaSessionImplBase.MessageHandler(this, var2.getLooper());
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var64 = false;
                  break label364;
               }
            } else {
               var3 = null;
            }

            try {
               this.mHandler = var3;
               if (this.mCallback != var1 && this.mCallback != null) {
                  this.mCallback.setSessionImpl(null, null);
               }
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var65 = false;
               break label364;
            }

            try {
               this.mCallback = var1;
               if (this.mCallback != null) {
                  this.mCallback.setSessionImpl(this, var2);
               }
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var66 = false;
               break label364;
            }

            label338:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var67 = false;
               break label338;
            }
         }

         while (true) {
            Throwable var61 = var10000;

            try {
               // $VF: monitorexit
               throw var61;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var68 = false;
               continue;
            }
         }
      }

      @Override
      public void setCaptioningEnabled(boolean var1) {
         if (this.mCaptioningEnabled != var1) {
            this.mCaptioningEnabled = var1;
            this.sendCaptioningEnabled(var1);
         }
      }

      @Override
      public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mRemoteUserInfo Landroidx/media/MediaSessionManager$RemoteUserInfo;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      @Override
      public void setExtras(Bundle var1) {
         this.mExtras = var1;
         this.sendExtras(var1);
      }

      @Override
      public void setFlags(int param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: iload 1
         // 09: bipush 1
         // 0a: ior
         // 0b: bipush 2
         // 0c: ior
         // 0d: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mFlags I
         // 10: aload 2
         // 11: monitorexit
         // 12: return
         // 13: astore 3
         // 14: aload 2
         // 15: monitorexit
         // 16: aload 3
         // 17: athrow
      }

      @Override
      public void setMediaButtonReceiver(PendingIntent var1) {
      }

      @Override
      public void setMetadata(MediaMetadataCompat param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 1
         // 01: astore 2
         // 02: aload 1
         // 03: ifnull 15
         // 06: new android/support/v4/media/MediaMetadataCompat$Builder
         // 09: dup
         // 0a: aload 1
         // 0b: getstatic android/support/v4/media/session/MediaSessionCompat.sMaxBitmapSize I
         // 0e: invokespecial android/support/v4/media/MediaMetadataCompat$Builder.<init> (Landroid/support/v4/media/MediaMetadataCompat;I)V
         // 11: invokevirtual android/support/v4/media/MediaMetadataCompat$Builder.build ()Landroid/support/v4/media/MediaMetadataCompat;
         // 14: astore 2
         // 15: aload 0
         // 16: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 19: astore 1
         // 1a: aload 1
         // 1b: monitorenter
         // 1c: aload 0
         // 1d: aload 2
         // 1e: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mMetadata Landroid/support/v4/media/MediaMetadataCompat;
         // 21: aload 1
         // 22: monitorexit
         // 23: aload 0
         // 24: aload 2
         // 25: invokespecial android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.sendMetadata (Landroid/support/v4/media/MediaMetadataCompat;)V
         // 28: aload 0
         // 29: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mIsActive Z
         // 2c: ifne 30
         // 2f: return
         // 30: aload 2
         // 31: ifnonnull 39
         // 34: aconst_null
         // 35: astore 1
         // 36: goto 3e
         // 39: aload 2
         // 3a: invokevirtual android/support/v4/media/MediaMetadataCompat.getBundle ()Landroid/os/Bundle;
         // 3d: astore 1
         // 3e: aload 0
         // 3f: aload 1
         // 40: invokevirtual android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.buildRccMetadata (Landroid/os/Bundle;)Landroid/media/RemoteControlClient$MetadataEditor;
         // 43: invokevirtual android/media/RemoteControlClient$MetadataEditor.apply ()V
         // 46: return
         // 47: astore 2
         // 48: aload 1
         // 49: monitorexit
         // 4a: aload 2
         // 4b: athrow
      }

      @Override
      public void setPlaybackState(PlaybackStateCompat param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mState Landroid/support/v4/media/session/PlaybackStateCompat;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: aload 0
         // 0f: aload 1
         // 10: invokespecial android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.sendState (Landroid/support/v4/media/session/PlaybackStateCompat;)V
         // 13: aload 0
         // 14: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mIsActive Z
         // 17: ifne 1b
         // 1a: return
         // 1b: aload 1
         // 1c: ifnonnull 32
         // 1f: aload 0
         // 20: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mRcc Landroid/media/RemoteControlClient;
         // 23: bipush 0
         // 24: invokevirtual android/media/RemoteControlClient.setPlaybackState (I)V
         // 27: aload 0
         // 28: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mRcc Landroid/media/RemoteControlClient;
         // 2b: bipush 0
         // 2c: invokevirtual android/media/RemoteControlClient.setTransportControlFlags (I)V
         // 2f: goto 46
         // 32: aload 0
         // 33: aload 1
         // 34: invokevirtual android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.setRccState (Landroid/support/v4/media/session/PlaybackStateCompat;)V
         // 37: aload 0
         // 38: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mRcc Landroid/media/RemoteControlClient;
         // 3b: aload 0
         // 3c: aload 1
         // 3d: invokevirtual android/support/v4/media/session/PlaybackStateCompat.getActions ()J
         // 40: invokevirtual android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.getRccTransportControlFlagsFromActions (J)I
         // 43: invokevirtual android/media/RemoteControlClient.setTransportControlFlags (I)V
         // 46: return
         // 47: astore 1
         // 48: aload 2
         // 49: monitorexit
         // 4a: aload 1
         // 4b: athrow
      }

      @Override
      public void setPlaybackToLocal(int var1) {
         VolumeProviderCompat var3 = this.mVolumeProvider;
         if (var3 != null) {
            var3.setCallback(null);
         }

         this.mLocalStream = var1;
         this.mVolumeType = 1;
         int var2 = this.mVolumeType;
         var1 = this.mLocalStream;
         this.sendVolumeInfoChanged(
            new ParcelableVolumeInfo(var2, var1, 2, this.mAudioManager.getStreamMaxVolume(var1), this.mAudioManager.getStreamVolume(this.mLocalStream))
         );
      }

      @Override
      public void setPlaybackToRemote(VolumeProviderCompat var1) {
         if (var1 != null) {
            VolumeProviderCompat var2 = this.mVolumeProvider;
            if (var2 != null) {
               var2.setCallback(null);
            }

            this.mVolumeType = 2;
            this.mVolumeProvider = var1;
            this.sendVolumeInfoChanged(
               new ParcelableVolumeInfo(
                  this.mVolumeType,
                  this.mLocalStream,
                  this.mVolumeProvider.getVolumeControl(),
                  this.mVolumeProvider.getMaxVolume(),
                  this.mVolumeProvider.getCurrentVolume()
               )
            );
            var1.setCallback(this.mVolumeCallback);
         } else {
            throw new IllegalArgumentException("volumeProvider may not be null");
         }
      }

      @Override
      public void setQueue(List<MediaSessionCompat.QueueItem> var1) {
         this.mQueue = var1;
         this.sendQueue(var1);
      }

      @Override
      public void setQueueTitle(CharSequence var1) {
         this.mQueueTitle = var1;
         this.sendQueueTitle(var1);
      }

      @Override
      public void setRatingType(int var1) {
         this.mRatingType = var1;
      }

      void setRccState(PlaybackStateCompat var1) {
         this.mRcc.setPlaybackState(this.getRccStateFromState(var1.getState()));
      }

      @Override
      public void setRepeatMode(int var1) {
         if (this.mRepeatMode != var1) {
            this.mRepeatMode = var1;
            this.sendRepeatMode(var1);
         }
      }

      @Override
      public void setSessionActivity(PendingIntent param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mSessionActivity Landroid/app/PendingIntent;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      @Override
      public void setShuffleMode(int var1) {
         if (this.mShuffleMode != var1) {
            this.mShuffleMode = var1;
            this.sendShuffleMode(var1);
         }
      }

      void setVolumeTo(int var1, int var2) {
         if (this.mVolumeType == 2) {
            VolumeProviderCompat var3 = this.mVolumeProvider;
            if (var3 != null) {
               var3.onSetVolumeTo(var1);
            }
         } else {
            this.mAudioManager.setStreamVolume(this.mLocalStream, var1, var2);
         }
      }

      void unregisterMediaButtonEventReceiver(PendingIntent var1, ComponentName var2) {
         this.mAudioManager.unregisterMediaButtonEventReceiver(var2);
      }

      void updateMbrAndRcc() {
         if (this.mIsActive) {
            this.registerMediaButtonEventReceiver(this.mMediaButtonReceiverIntent, this.mMediaButtonReceiverComponentName);
            this.mAudioManager.registerRemoteControlClient(this.mRcc);
            this.setMetadata(this.mMetadata);
            this.setPlaybackState(this.mState);
         } else {
            this.unregisterMediaButtonEventReceiver(this.mMediaButtonReceiverIntent, this.mMediaButtonReceiverComponentName);
            this.mRcc.setPlaybackState(0);
            this.mAudioManager.unregisterRemoteControlClient(this.mRcc);
         }
      }

      private static final class Command {
         public final String command;
         public final Bundle extras;
         public final ResultReceiver stub;

         public Command(String var1, Bundle var2, ResultReceiver var3) {
            this.command = var1;
            this.extras = var2;
            this.stub = var3;
         }
      }

      class MediaSessionStub extends IMediaSession.Stub {
         final MediaSessionCompat.MediaSessionImplBase this$0;

         MediaSessionStub(MediaSessionCompat.MediaSessionImplBase var1) {
            this.this$0 = var1;
         }

         @Override
         public void addQueueItem(MediaDescriptionCompat var1) {
            this.postToHandler(25, var1);
         }

         @Override
         public void addQueueItemAt(MediaDescriptionCompat var1, int var2) {
            this.postToHandler(26, var1, var2);
         }

         @Override
         public void adjustVolume(int var1, int var2, String var3) {
            this.this$0.adjustVolume(var1, var2);
         }

         @Override
         public void fastForward() throws RemoteException {
            this.postToHandler(16);
         }

         @Override
         public Bundle getExtras() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mExtras Landroid/os/Bundle;
            // 11: astore 2
            // 12: aload 1
            // 13: monitorexit
            // 14: aload 2
            // 15: areturn
            // 16: astore 2
            // 17: aload 1
            // 18: monitorexit
            // 19: aload 2
            // 1a: athrow
         }

         @Override
         public long getFlags() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
            // 07: astore 3
            // 08: aload 3
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mFlags I
            // 11: i2l
            // 12: lstore 1
            // 13: aload 3
            // 14: monitorexit
            // 15: lload 1
            // 16: lreturn
            // 17: astore 4
            // 19: aload 3
            // 1a: monitorexit
            // 1b: aload 4
            // 1d: athrow
         }

         @Override
         public PendingIntent getLaunchPendingIntent() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mSessionActivity Landroid/app/PendingIntent;
            // 11: astore 2
            // 12: aload 1
            // 13: monitorexit
            // 14: aload 2
            // 15: areturn
            // 16: astore 2
            // 17: aload 1
            // 18: monitorexit
            // 19: aload 2
            // 1a: athrow
         }

         @Override
         public MediaMetadataCompat getMetadata() {
            return this.this$0.mMetadata;
         }

         @Override
         public String getPackageName() {
            return this.this$0.mPackageName;
         }

         @Override
         public PlaybackStateCompat getPlaybackState() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mState Landroid/support/v4/media/session/PlaybackStateCompat;
            // 11: astore 3
            // 12: aload 0
            // 13: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 16: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mMetadata Landroid/support/v4/media/MediaMetadataCompat;
            // 19: astore 2
            // 1a: aload 1
            // 1b: monitorexit
            // 1c: aload 3
            // 1d: aload 2
            // 1e: invokestatic android/support/v4/media/session/MediaSessionCompat.getStateWithUpdatedPosition (Landroid/support/v4/media/session/PlaybackStateCompat;Landroid/support/v4/media/MediaMetadataCompat;)Landroid/support/v4/media/session/PlaybackStateCompat;
            // 21: areturn
            // 22: astore 2
            // 23: aload 1
            // 24: monitorexit
            // 25: aload 2
            // 26: athrow
         }

         @Override
         public List<MediaSessionCompat.QueueItem> getQueue() {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
            //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 04: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase$MediaSessionStub.this$0 Landroid/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase;
            // 0e: getfield android/support/v4/media/session/MediaSessionCompat$MediaSessionImplBase.mQueue Ljava/util/List;
            // 11: astore 2
            // 12: aload 1
            // 13: monitorexit
            // 14: aload 2
            // 15: areturn
            // 16: astore 2
            // 17: aload 1
            // 18: monitorexit
            // 19: aload 2
            // 1a: athrow
         }

         @Override
         public CharSequence getQueueTitle() {
            return this.this$0.mQueueTitle;
         }

         @Override
         public int getRatingType() {
            return this.this$0.mRatingType;
         }

         @Override
         public int getRepeatMode() {
            return this.this$0.mRepeatMode;
         }

         @Override
         public Bundle getSessionInfo() {
            Bundle var1;
            if (this.this$0.mSessionInfo == null) {
               var1 = null;
            } else {
               var1 = new Bundle(this.this$0.mSessionInfo);
            }

            return var1;
         }

         @Override
         public int getShuffleMode() {
            return this.this$0.mShuffleMode;
         }

         @Override
         public String getTag() {
            return this.this$0.mTag;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // $VF: Could not create synchronized statement, marking monitor enters and exits
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public ParcelableVolumeInfo getVolumeAttributes() {
            Object var6 = this.this$0.mLock;
            synchronized (var6){} // $VF: monitorenter 

            Throwable var10000;
            label185: {
               int var4;
               int var5;
               VolumeProviderCompat var7;
               try {
                  var5 = this.this$0.mVolumeType;
                  var4 = this.this$0.mLocalStream;
                  var7 = this.this$0.mVolumeProvider;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var10001 = false;
                  break label185;
               }

               int var1;
               int var2;
               int var3;
               if (var5 == 2) {
                  try {
                     var3 = var7.getVolumeControl();
                     var1 = var7.getMaxVolume();
                     var2 = var7.getCurrentVolume();
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var39 = false;
                     break label185;
                  }
               } else {
                  try {
                     var1 = this.this$0.mAudioManager.getStreamMaxVolume(var4);
                     var2 = this.this$0.mAudioManager.getStreamVolume(var4);
                  } catch (Throwable var35) {
                     var10000 = var35;
                     boolean var40 = false;
                     break label185;
                  }

                  var3 = 2;
               }

               label169:
               try {
                  // $VF: monitorexit
                  return new ParcelableVolumeInfo(var5, var4, var3, var1, var2);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var41 = false;
                  break label169;
               }
            }

            while (true) {
               Throwable var38 = var10000;

               try {
                  // $VF: monitorexit
                  throw var38;
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var42 = false;
                  continue;
               }
            }
         }

         @Override
         public boolean isCaptioningEnabled() {
            return this.this$0.mCaptioningEnabled;
         }

         @Override
         public boolean isShuffleModeEnabledRemoved() {
            return false;
         }

         @Override
         public boolean isTransportControlEnabled() {
            return true;
         }

         @Override
         public void next() throws RemoteException {
            this.postToHandler(14);
         }

         @Override
         public void pause() throws RemoteException {
            this.postToHandler(12);
         }

         @Override
         public void play() throws RemoteException {
            this.postToHandler(7);
         }

         @Override
         public void playFromMediaId(String var1, Bundle var2) throws RemoteException {
            this.postToHandler(8, var1, var2);
         }

         @Override
         public void playFromSearch(String var1, Bundle var2) throws RemoteException {
            this.postToHandler(9, var1, var2);
         }

         @Override
         public void playFromUri(Uri var1, Bundle var2) throws RemoteException {
            this.postToHandler(10, var1, var2);
         }

         void postToHandler(int var1) {
            this.this$0.postToHandler(var1, 0, 0, null, null);
         }

         void postToHandler(int var1, int var2) {
            this.this$0.postToHandler(var1, var2, 0, null, null);
         }

         void postToHandler(int var1, Object var2) {
            this.this$0.postToHandler(var1, 0, 0, var2, null);
         }

         void postToHandler(int var1, Object var2, int var3) {
            this.this$0.postToHandler(var1, var3, 0, var2, null);
         }

         void postToHandler(int var1, Object var2, Bundle var3) {
            this.this$0.postToHandler(var1, 0, 0, var2, var3);
         }

         @Override
         public void prepare() throws RemoteException {
            this.postToHandler(3);
         }

         @Override
         public void prepareFromMediaId(String var1, Bundle var2) throws RemoteException {
            this.postToHandler(4, var1, var2);
         }

         @Override
         public void prepareFromSearch(String var1, Bundle var2) throws RemoteException {
            this.postToHandler(5, var1, var2);
         }

         @Override
         public void prepareFromUri(Uri var1, Bundle var2) throws RemoteException {
            this.postToHandler(6, var1, var2);
         }

         @Override
         public void previous() throws RemoteException {
            this.postToHandler(15);
         }

         @Override
         public void rate(RatingCompat var1) throws RemoteException {
            this.postToHandler(19, var1);
         }

         @Override
         public void rateWithExtras(RatingCompat var1, Bundle var2) throws RemoteException {
            this.postToHandler(31, var1, var2);
         }

         @Override
         public void registerCallbackListener(IMediaControllerCallback var1) {
            if (this.this$0.mDestroyed) {
               try {
                  var1.onSessionDestroyed();
               } catch (Exception var4) {
               }
            } else {
               int var2 = getCallingUid();
               MediaSessionManager.RemoteUserInfo var3 = new MediaSessionManager.RemoteUserInfo(
                  this.this$0.getPackageNameForUid(var2), getCallingPid(), getCallingUid()
               );
               this.this$0.mControllerCallbacks.register(var1, var3);
            }
         }

         @Override
         public void removeQueueItem(MediaDescriptionCompat var1) {
            this.postToHandler(27, var1);
         }

         @Override
         public void removeQueueItemAt(int var1) {
            this.postToHandler(28, var1);
         }

         @Override
         public void rewind() throws RemoteException {
            this.postToHandler(17);
         }

         @Override
         public void seekTo(long var1) throws RemoteException {
            this.postToHandler(18, var1);
         }

         @Override
         public void sendCommand(String var1, Bundle var2, MediaSessionCompat.ResultReceiverWrapper var3) {
            ResultReceiver var4;
            if (var3 == null) {
               var4 = null;
            } else {
               var4 = var3.mResultReceiver;
            }

            this.postToHandler(1, new MediaSessionCompat.MediaSessionImplBase.Command(var1, var2, var4));
         }

         @Override
         public void sendCustomAction(String var1, Bundle var2) throws RemoteException {
            this.postToHandler(20, var1, var2);
         }

         @Override
         public boolean sendMediaButton(KeyEvent var1) {
            this.postToHandler(21, var1);
            return true;
         }

         @Override
         public void setCaptioningEnabled(boolean var1) throws RemoteException {
            this.postToHandler(29, var1);
         }

         @Override
         public void setPlaybackSpeed(float var1) throws RemoteException {
            this.postToHandler(32, var1);
         }

         @Override
         public void setRepeatMode(int var1) throws RemoteException {
            this.postToHandler(23, var1);
         }

         @Override
         public void setShuffleMode(int var1) throws RemoteException {
            this.postToHandler(30, var1);
         }

         @Override
         public void setShuffleModeEnabledRemoved(boolean var1) throws RemoteException {
         }

         @Override
         public void setVolumeTo(int var1, int var2, String var3) {
            this.this$0.setVolumeTo(var1, var2);
         }

         @Override
         public void skipToQueueItem(long var1) {
            this.postToHandler(11, var1);
         }

         @Override
         public void stop() throws RemoteException {
            this.postToHandler(13);
         }

         @Override
         public void unregisterCallbackListener(IMediaControllerCallback var1) {
            this.this$0.mControllerCallbacks.unregister(var1);
         }
      }

      class MessageHandler extends Handler {
         private static final int KEYCODE_MEDIA_PAUSE = 127;
         private static final int KEYCODE_MEDIA_PLAY = 126;
         private static final int MSG_ADD_QUEUE_ITEM = 25;
         private static final int MSG_ADD_QUEUE_ITEM_AT = 26;
         private static final int MSG_ADJUST_VOLUME = 2;
         private static final int MSG_COMMAND = 1;
         private static final int MSG_CUSTOM_ACTION = 20;
         private static final int MSG_FAST_FORWARD = 16;
         private static final int MSG_MEDIA_BUTTON = 21;
         private static final int MSG_NEXT = 14;
         private static final int MSG_PAUSE = 12;
         private static final int MSG_PLAY = 7;
         private static final int MSG_PLAY_MEDIA_ID = 8;
         private static final int MSG_PLAY_SEARCH = 9;
         private static final int MSG_PLAY_URI = 10;
         private static final int MSG_PREPARE = 3;
         private static final int MSG_PREPARE_MEDIA_ID = 4;
         private static final int MSG_PREPARE_SEARCH = 5;
         private static final int MSG_PREPARE_URI = 6;
         private static final int MSG_PREVIOUS = 15;
         private static final int MSG_RATE = 19;
         private static final int MSG_RATE_EXTRA = 31;
         private static final int MSG_REMOVE_QUEUE_ITEM = 27;
         private static final int MSG_REMOVE_QUEUE_ITEM_AT = 28;
         private static final int MSG_REWIND = 17;
         private static final int MSG_SEEK_TO = 18;
         private static final int MSG_SET_CAPTIONING_ENABLED = 29;
         private static final int MSG_SET_PLAYBACK_SPEED = 32;
         private static final int MSG_SET_REPEAT_MODE = 23;
         private static final int MSG_SET_SHUFFLE_MODE = 30;
         private static final int MSG_SET_VOLUME = 22;
         private static final int MSG_SKIP_TO_ITEM = 11;
         private static final int MSG_STOP = 13;
         final MediaSessionCompat.MediaSessionImplBase this$0;

         public MessageHandler(MediaSessionCompat.MediaSessionImplBase var1, Looper var2) {
            super(var2);
            this.this$0 = var1;
         }

         private void onMediaButtonEvent(KeyEvent var1, MediaSessionCompat.Callback var2) {
            if (var1 != null && var1.getAction() == 0) {
               long var4;
               if (this.this$0.mState == null) {
                  var4 = 0L;
               } else {
                  var4 = this.this$0.mState.getActions();
               }

               int var3 = var1.getKeyCode();
               label47:
               if (var3 == 79) {
                  Log.w("MediaSessionCompat", "KEYCODE_MEDIA_PLAY_PAUSE and KEYCODE_HEADSETHOOK are handled already");
               } else if (var3 == 126) {
                  if ((var4 & 4L) != 0L) {
                     var2.onPlay();
                  }
               } else if (var3 == 127) {
                  if ((var4 & 2L) != 0L) {
                     var2.onPause();
                  }
               } else {
                  switch (var3) {
                     case 85:
                        break label47;
                     case 86:
                        if ((var4 & 1L) != 0L) {
                           var2.onStop();
                        }
                        break;
                     case 87:
                        if ((var4 & 32L) != 0L) {
                           var2.onSkipToNext();
                        }
                        break;
                     case 88:
                        if ((var4 & 16L) != 0L) {
                           var2.onSkipToPrevious();
                        }
                        break;
                     case 89:
                        if ((var4 & 8L) != 0L) {
                           var2.onRewind();
                        }
                        break;
                     case 90:
                        if ((var4 & 64L) != 0L) {
                           var2.onFastForward();
                        }
                  }
               }
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public void handleMessage(Message var1) {
            MediaSessionCompat.Callback var2 = this.this$0.mCallback;
            if (var2 != null) {
               Bundle var3 = var1.getData();
               MediaSessionCompat.ensureClassLoader(var3);
               this.this$0
                  .setCurrentControllerInfo(
                     new MediaSessionManager.RemoteUserInfo(
                        var3.getString("data_calling_pkg"), var3.getInt("data_calling_pid"), var3.getInt("data_calling_uid")
                     )
                  );
               var3 = var3.getBundle("data_extras");
               MediaSessionCompat.ensureClassLoader(var3);

               label6426: {
                  Throwable var10000;
                  label6425: {
                     label6424: {
                        label6423: {
                           label6422: {
                              label6432: {
                                 label6420: {
                                    label6419: {
                                       label6418: {
                                          label6417: {
                                             label6416: {
                                                label6415: {
                                                   label6414: {
                                                      label6413: {
                                                         label6412: {
                                                            label6411: {
                                                               label6410: {
                                                                  label6409: {
                                                                     label6408: {
                                                                        label6407: {
                                                                           label6406: {
                                                                              label6405: {
                                                                                 label6404: {
                                                                                    label6403: {
                                                                                       label6402: {
                                                                                          label6401: {
                                                                                             label6400: {
                                                                                                label6399: {
                                                                                                   label6398: {
                                                                                                      label6397: {
                                                                                                         label6396: {
                                                                                                            label6395: {
                                                                                                               try {
                                                                                                                  switch (var1.what) {
                                                                                                                     case 1:
                                                                                                                        break;
                                                                                                                     case 2:
                                                                                                                        break label6395;
                                                                                                                     case 3:
                                                                                                                        break label6396;
                                                                                                                     case 4:
                                                                                                                        break label6397;
                                                                                                                     case 5:
                                                                                                                        break label6398;
                                                                                                                     case 6:
                                                                                                                        break label6399;
                                                                                                                     case 7:
                                                                                                                        break label6400;
                                                                                                                     case 8:
                                                                                                                        break label6401;
                                                                                                                     case 9:
                                                                                                                        break label6402;
                                                                                                                     case 10:
                                                                                                                        break label6403;
                                                                                                                     case 11:
                                                                                                                        break label6404;
                                                                                                                     case 12:
                                                                                                                        break label6405;
                                                                                                                     case 13:
                                                                                                                        break label6406;
                                                                                                                     case 14:
                                                                                                                        break label6407;
                                                                                                                     case 15:
                                                                                                                        break label6408;
                                                                                                                     case 16:
                                                                                                                        break label6409;
                                                                                                                     case 17:
                                                                                                                        break label6410;
                                                                                                                     case 18:
                                                                                                                        break label6411;
                                                                                                                     case 19:
                                                                                                                        break label6412;
                                                                                                                     case 20:
                                                                                                                        break label6413;
                                                                                                                     case 21:
                                                                                                                        break label6414;
                                                                                                                     case 22:
                                                                                                                        break label6415;
                                                                                                                     case 23:
                                                                                                                        break label6416;
                                                                                                                     case 24:
                                                                                                                     default:
                                                                                                                        break label6426;
                                                                                                                     case 25:
                                                                                                                        break label6417;
                                                                                                                     case 26:
                                                                                                                        break label6418;
                                                                                                                     case 27:
                                                                                                                        break label6419;
                                                                                                                     case 28:
                                                                                                                        break label6420;
                                                                                                                     case 29:
                                                                                                                        break label6432;
                                                                                                                     case 30:
                                                                                                                        break label6422;
                                                                                                                     case 31:
                                                                                                                        break label6423;
                                                                                                                     case 32:
                                                                                                                        break label6424;
                                                                                                                  }
                                                                                                               } catch (Throwable var1125) {
                                                                                                                  var10000 = var1125;
                                                                                                                  boolean var10001 = false;
                                                                                                                  break label6425;
                                                                                                               }

                                                                                                               try {
                                                                                                                  MediaSessionCompat.MediaSessionImplBase.Command var1129 = (MediaSessionCompat.MediaSessionImplBase.Command)var1.obj;
                                                                                                                  var2.onCommand(
                                                                                                                     var1129.command,
                                                                                                                     var1129.extras,
                                                                                                                     var1129.stub
                                                                                                                  );
                                                                                                                  break label6426;
                                                                                                               } catch (Throwable var1124) {
                                                                                                                  var10000 = var1124;
                                                                                                                  boolean var1163 = false;
                                                                                                                  break label6425;
                                                                                                               }
                                                                                                            }

                                                                                                            try {
                                                                                                               this.this$0.adjustVolume(var1.arg1, 0);
                                                                                                               break label6426;
                                                                                                            } catch (Throwable var1123) {
                                                                                                               var10000 = var1123;
                                                                                                               boolean var1162 = false;
                                                                                                               break label6425;
                                                                                                            }
                                                                                                         }

                                                                                                         try {
                                                                                                            var2.onPrepare();
                                                                                                            break label6426;
                                                                                                         } catch (Throwable var1122) {
                                                                                                            var10000 = var1122;
                                                                                                            boolean var1161 = false;
                                                                                                            break label6425;
                                                                                                         }
                                                                                                      }

                                                                                                      try {
                                                                                                         var2.onPrepareFromMediaId((String)var1.obj, var3);
                                                                                                         break label6426;
                                                                                                      } catch (Throwable var1121) {
                                                                                                         var10000 = var1121;
                                                                                                         boolean var1160 = false;
                                                                                                         break label6425;
                                                                                                      }
                                                                                                   }

                                                                                                   try {
                                                                                                      var2.onPrepareFromSearch((String)var1.obj, var3);
                                                                                                      break label6426;
                                                                                                   } catch (Throwable var1120) {
                                                                                                      var10000 = var1120;
                                                                                                      boolean var1159 = false;
                                                                                                      break label6425;
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   var2.onPrepareFromUri((Uri)var1.obj, var3);
                                                                                                   break label6426;
                                                                                                } catch (Throwable var1119) {
                                                                                                   var10000 = var1119;
                                                                                                   boolean var1158 = false;
                                                                                                   break label6425;
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                var2.onPlay();
                                                                                                break label6426;
                                                                                             } catch (Throwable var1118) {
                                                                                                var10000 = var1118;
                                                                                                boolean var1157 = false;
                                                                                                break label6425;
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             var2.onPlayFromMediaId((String)var1.obj, var3);
                                                                                             break label6426;
                                                                                          } catch (Throwable var1117) {
                                                                                             var10000 = var1117;
                                                                                             boolean var1156 = false;
                                                                                             break label6425;
                                                                                          }
                                                                                       }

                                                                                       try {
                                                                                          var2.onPlayFromSearch((String)var1.obj, var3);
                                                                                          break label6426;
                                                                                       } catch (Throwable var1116) {
                                                                                          var10000 = var1116;
                                                                                          boolean var1155 = false;
                                                                                          break label6425;
                                                                                       }
                                                                                    }

                                                                                    try {
                                                                                       var2.onPlayFromUri((Uri)var1.obj, var3);
                                                                                       break label6426;
                                                                                    } catch (Throwable var1115) {
                                                                                       var10000 = var1115;
                                                                                       boolean var1154 = false;
                                                                                       break label6425;
                                                                                    }
                                                                                 }

                                                                                 try {
                                                                                    var2.onSkipToQueueItem((Long)var1.obj);
                                                                                    break label6426;
                                                                                 } catch (Throwable var1114) {
                                                                                    var10000 = var1114;
                                                                                    boolean var1153 = false;
                                                                                    break label6425;
                                                                                 }
                                                                              }

                                                                              try {
                                                                                 var2.onPause();
                                                                                 break label6426;
                                                                              } catch (Throwable var1113) {
                                                                                 var10000 = var1113;
                                                                                 boolean var1152 = false;
                                                                                 break label6425;
                                                                              }
                                                                           }

                                                                           try {
                                                                              var2.onStop();
                                                                              break label6426;
                                                                           } catch (Throwable var1112) {
                                                                              var10000 = var1112;
                                                                              boolean var1151 = false;
                                                                              break label6425;
                                                                           }
                                                                        }

                                                                        try {
                                                                           var2.onSkipToNext();
                                                                           break label6426;
                                                                        } catch (Throwable var1111) {
                                                                           var10000 = var1111;
                                                                           boolean var1150 = false;
                                                                           break label6425;
                                                                        }
                                                                     }

                                                                     try {
                                                                        var2.onSkipToPrevious();
                                                                        break label6426;
                                                                     } catch (Throwable var1110) {
                                                                        var10000 = var1110;
                                                                        boolean var1149 = false;
                                                                        break label6425;
                                                                     }
                                                                  }

                                                                  try {
                                                                     var2.onFastForward();
                                                                     break label6426;
                                                                  } catch (Throwable var1109) {
                                                                     var10000 = var1109;
                                                                     boolean var1148 = false;
                                                                     break label6425;
                                                                  }
                                                               }

                                                               try {
                                                                  var2.onRewind();
                                                                  break label6426;
                                                               } catch (Throwable var1108) {
                                                                  var10000 = var1108;
                                                                  boolean var1147 = false;
                                                                  break label6425;
                                                               }
                                                            }

                                                            try {
                                                               var2.onSeekTo((Long)var1.obj);
                                                               break label6426;
                                                            } catch (Throwable var1107) {
                                                               var10000 = var1107;
                                                               boolean var1146 = false;
                                                               break label6425;
                                                            }
                                                         }

                                                         try {
                                                            var2.onSetRating((RatingCompat)var1.obj);
                                                            break label6426;
                                                         } catch (Throwable var1106) {
                                                            var10000 = var1106;
                                                            boolean var1145 = false;
                                                            break label6425;
                                                         }
                                                      }

                                                      try {
                                                         var2.onCustomAction((String)var1.obj, var3);
                                                         break label6426;
                                                      } catch (Throwable var1105) {
                                                         var10000 = var1105;
                                                         boolean var1144 = false;
                                                         break label6425;
                                                      }
                                                   }

                                                   try {
                                                      KeyEvent var1131 = (KeyEvent)var1.obj;
                                                      Intent var1127 = new Intent("android.intent.action.MEDIA_BUTTON");
                                                      var1127.putExtra("android.intent.extra.KEY_EVENT", var1131);
                                                      if (!var2.onMediaButtonEvent(var1127)) {
                                                         this.onMediaButtonEvent(var1131, var2);
                                                      }
                                                      break label6426;
                                                   } catch (Throwable var1104) {
                                                      var10000 = var1104;
                                                      boolean var1143 = false;
                                                      break label6425;
                                                   }
                                                }

                                                try {
                                                   this.this$0.setVolumeTo(var1.arg1, 0);
                                                   break label6426;
                                                } catch (Throwable var1103) {
                                                   var10000 = var1103;
                                                   boolean var1142 = false;
                                                   break label6425;
                                                }
                                             }

                                             try {
                                                var2.onSetRepeatMode(var1.arg1);
                                                break label6426;
                                             } catch (Throwable var1102) {
                                                var10000 = var1102;
                                                boolean var1141 = false;
                                                break label6425;
                                             }
                                          }

                                          try {
                                             var2.onAddQueueItem((MediaDescriptionCompat)var1.obj);
                                             break label6426;
                                          } catch (Throwable var1101) {
                                             var10000 = var1101;
                                             boolean var1140 = false;
                                             break label6425;
                                          }
                                       }

                                       try {
                                          var2.onAddQueueItem((MediaDescriptionCompat)var1.obj, var1.arg1);
                                          break label6426;
                                       } catch (Throwable var1100) {
                                          var10000 = var1100;
                                          boolean var1139 = false;
                                          break label6425;
                                       }
                                    }

                                    try {
                                       var2.onRemoveQueueItem((MediaDescriptionCompat)var1.obj);
                                       break label6426;
                                    } catch (Throwable var1099) {
                                       var10000 = var1099;
                                       boolean var1138 = false;
                                       break label6425;
                                    }
                                 }

                                 label6275: {
                                    try {
                                       if (this.this$0.mQueue == null) {
                                          break label6426;
                                       }

                                       if (var1.arg1 >= 0 && var1.arg1 < this.this$0.mQueue.size()) {
                                          var1126 = this.this$0.mQueue.get(var1.arg1);
                                          break label6275;
                                       }
                                    } catch (Throwable var1098) {
                                       var10000 = var1098;
                                       boolean var1136 = false;
                                       break label6425;
                                    }

                                    var1126 = null;
                                 }

                                 if (var1126 == null) {
                                    break label6426;
                                 }

                                 try {
                                    var2.onRemoveQueueItem(var1126.getDescription());
                                    break label6426;
                                 } catch (Throwable var1097) {
                                    var10000 = var1097;
                                    boolean var1137 = false;
                                    break label6425;
                                 }
                              }

                              try {
                                 var2.onSetCaptioningEnabled((Boolean)var1.obj);
                                 break label6426;
                              } catch (Throwable var1096) {
                                 var10000 = var1096;
                                 boolean var1135 = false;
                                 break label6425;
                              }
                           }

                           try {
                              var2.onSetShuffleMode(var1.arg1);
                              break label6426;
                           } catch (Throwable var1095) {
                              var10000 = var1095;
                              boolean var1134 = false;
                              break label6425;
                           }
                        }

                        try {
                           var2.onSetRating((RatingCompat)var1.obj, var3);
                           break label6426;
                        } catch (Throwable var1094) {
                           var10000 = var1094;
                           boolean var1133 = false;
                           break label6425;
                        }
                     }

                     label6257:
                     try {
                        var2.onSetPlaybackSpeed((Float)var1.obj);
                        break label6426;
                     } catch (Throwable var1093) {
                        var10000 = var1093;
                        boolean var1132 = false;
                        break label6257;
                     }
                  }

                  Throwable var1128 = var10000;
                  this.this$0.setCurrentControllerInfo(null);
                  throw var1128;
               }

               this.this$0.setCurrentControllerInfo(null);
            }
         }
      }
   }

   public interface OnActiveChangeListener {
      void onActiveChanged();
   }

   public static final class QueueItem implements Parcelable {
      public static final Creator<MediaSessionCompat.QueueItem> CREATOR = new Creator<MediaSessionCompat.QueueItem>() {
         public MediaSessionCompat.QueueItem createFromParcel(Parcel var1) {
            return new MediaSessionCompat.QueueItem(var1);
         }

         public MediaSessionCompat.QueueItem[] newArray(int var1) {
            return new MediaSessionCompat.QueueItem[var1];
         }
      };
      public static final int UNKNOWN_ID = -1;
      private final MediaDescriptionCompat mDescription;
      private final long mId;
      private android.media.session.MediaSession.QueueItem mItemFwk;

      private QueueItem(android.media.session.MediaSession.QueueItem var1, MediaDescriptionCompat var2, long var3) {
         if (var2 != null) {
            if (var3 != -1L) {
               this.mDescription = var2;
               this.mId = var3;
               this.mItemFwk = var1;
            } else {
               throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
         } else {
            throw new IllegalArgumentException("Description cannot be null");
         }
      }

      QueueItem(Parcel var1) {
         this.mDescription = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(var1);
         this.mId = var1.readLong();
      }

      public QueueItem(MediaDescriptionCompat var1, long var2) {
         this(null, var1, var2);
      }

      public static MediaSessionCompat.QueueItem fromQueueItem(Object var0) {
         if (var0 != null && VERSION.SDK_INT >= 21) {
            var0 = var0;
            return new MediaSessionCompat.QueueItem(
               var0,
               MediaDescriptionCompat.fromMediaDescription(MediaSessionCompat.QueueItem.Api21Impl.getDescription(var0)),
               MediaSessionCompat.QueueItem.Api21Impl.getQueueId(var0)
            );
         } else {
            return null;
         }
      }

      public static List<MediaSessionCompat.QueueItem> fromQueueItemList(List<?> var0) {
         if (var0 != null && VERSION.SDK_INT >= 21) {
            ArrayList var1 = new ArrayList();
            Iterator var2 = var0.iterator();

            while (var2.hasNext()) {
               var1.add(fromQueueItem(var2.next()));
            }

            return var1;
         } else {
            return null;
         }
      }

      public int describeContents() {
         return 0;
      }

      public MediaDescriptionCompat getDescription() {
         return this.mDescription;
      }

      public long getQueueId() {
         return this.mId;
      }

      public Object getQueueItem() {
         if (this.mItemFwk == null && VERSION.SDK_INT >= 21) {
            android.media.session.MediaSession.QueueItem var1 = MediaSessionCompat.QueueItem.Api21Impl.createQueueItem(
               (MediaDescription)this.mDescription.getMediaDescription(), this.mId
            );
            this.mItemFwk = var1;
            return var1;
         } else {
            return this.mItemFwk;
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("MediaSession.QueueItem {Description=");
         var1.append(this.mDescription);
         var1.append(", Id=");
         var1.append(this.mId);
         var1.append(" }");
         return var1.toString();
      }

      public void writeToParcel(Parcel var1, int var2) {
         this.mDescription.writeToParcel(var1, var2);
         var1.writeLong(this.mId);
      }

      private static class Api21Impl {
         static android.media.session.MediaSession.QueueItem createQueueItem(MediaDescription var0, long var1) {
            return new android.media.session.MediaSession.QueueItem(var0, var1);
         }

         static MediaDescription getDescription(android.media.session.MediaSession.QueueItem var0) {
            return var0.getDescription();
         }

         static long getQueueId(android.media.session.MediaSession.QueueItem var0) {
            return var0.getQueueId();
         }
      }
   }

   static final class ResultReceiverWrapper implements Parcelable {
      public static final Creator<MediaSessionCompat.ResultReceiverWrapper> CREATOR = new Creator<MediaSessionCompat.ResultReceiverWrapper>() {
         public MediaSessionCompat.ResultReceiverWrapper createFromParcel(Parcel var1) {
            return new MediaSessionCompat.ResultReceiverWrapper(var1);
         }

         public MediaSessionCompat.ResultReceiverWrapper[] newArray(int var1) {
            return new MediaSessionCompat.ResultReceiverWrapper[var1];
         }
      };
      ResultReceiver mResultReceiver;

      ResultReceiverWrapper(Parcel var1) {
         this.mResultReceiver = (ResultReceiver)ResultReceiver.CREATOR.createFromParcel(var1);
      }

      public ResultReceiverWrapper(ResultReceiver var1) {
         this.mResultReceiver = var1;
      }

      public int describeContents() {
         return 0;
      }

      public void writeToParcel(Parcel var1, int var2) {
         this.mResultReceiver.writeToParcel(var1, var2);
      }
   }

   public static final class Token implements Parcelable {
      public static final Creator<MediaSessionCompat.Token> CREATOR = new Creator<MediaSessionCompat.Token>() {
         public MediaSessionCompat.Token createFromParcel(Parcel var1) {
            Object var2;
            if (VERSION.SDK_INT >= 21) {
               var2 = var1.readParcelable(null);
            } else {
               var2 = var1.readStrongBinder();
            }

            return new MediaSessionCompat.Token(var2);
         }

         public MediaSessionCompat.Token[] newArray(int var1) {
            return new MediaSessionCompat.Token[var1];
         }
      };
      private IMediaSession mExtraBinder;
      private final Object mInner;
      private final Object mLock = new Object();
      private VersionedParcelable mSession2Token;

      Token(Object var1) {
         this(var1, null, null);
      }

      Token(Object var1, IMediaSession var2) {
         this(var1, var2, null);
      }

      Token(Object var1, IMediaSession var2, VersionedParcelable var3) {
         this.mInner = var1;
         this.mExtraBinder = var2;
         this.mSession2Token = var3;
      }

      public static MediaSessionCompat.Token fromBundle(Bundle var0) {
         Object var1 = null;
         if (var0 == null) {
            return null;
         } else {
            var0.setClassLoader(MediaSessionCompat.Token.class.getClassLoader());
            IMediaSession var3 = IMediaSession.Stub.asInterface(BundleCompat.getBinder(var0, "android.support.v4.media.session.EXTRA_BINDER"));
            VersionedParcelable var2 = ParcelUtils.getVersionedParcelable(var0, "android.support.v4.media.session.SESSION_TOKEN2");
            MediaSessionCompat.Token var4 = (MediaSessionCompat.Token)var0.getParcelable("android.support.v4.media.session.TOKEN");
            MediaSessionCompat.Token var5;
            if (var4 == null) {
               var5 = (MediaSessionCompat.Token)var1;
            } else {
               var5 = new MediaSessionCompat.Token(var4.mInner, var3, var2);
            }

            return var5;
         }
      }

      public static MediaSessionCompat.Token fromToken(Object var0) {
         return fromToken(var0, null);
      }

      public static MediaSessionCompat.Token fromToken(Object var0, IMediaSession var1) {
         if (var0 == null || VERSION.SDK_INT < 21) {
            return null;
         } else if (var0 instanceof android.media.session.MediaSession.Token) {
            return new MediaSessionCompat.Token(var0, var1);
         } else {
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
         }
      }

      public int describeContents() {
         return 0;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaSessionCompat.Token)) {
            return false;
         } else {
            MediaSessionCompat.Token var3 = (MediaSessionCompat.Token)var1;
            var1 = this.mInner;
            if (var1 == null) {
               if (var3.mInner != null) {
                  var2 = false;
               }

               return var2;
            } else {
               Object var5 = var3.mInner;
               return var5 == null ? false : var1.equals(var5);
            }
         }
      }

      public IMediaSession getExtraBinder() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$Token.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$Token.mExtraBinder Landroid/support/v4/media/session/IMediaSession;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      public VersionedParcelable getSession2Token() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$Token.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield android/support/v4/media/session/MediaSessionCompat$Token.mSession2Token Landroidx/versionedparcelable/VersionedParcelable;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      public Object getToken() {
         return this.mInner;
      }

      @Override
      public int hashCode() {
         Object var1 = this.mInner;
         return var1 == null ? 0 : var1.hashCode();
      }

      public void setExtraBinder(IMediaSession param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$Token.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$Token.mExtraBinder Landroid/support/v4/media/session/IMediaSession;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      public void setSession2Token(VersionedParcelable param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield android/support/v4/media/session/MediaSessionCompat$Token.mLock Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: putfield android/support/v4/media/session/MediaSessionCompat$Token.mSession2Token Landroidx/versionedparcelable/VersionedParcelable;
         // 0c: aload 2
         // 0d: monitorexit
         // 0e: return
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public Bundle toBundle() {
         Bundle var2 = new Bundle();
         var2.putParcelable("android.support.v4.media.session.TOKEN", this);
         Object var1 = this.mLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label228: {
            IMediaSession var3;
            try {
               var3 = this.mExtraBinder;
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var10001 = false;
               break label228;
            }

            if (var3 != null) {
               try {
                  BundleCompat.putBinder(var2, "android.support.v4.media.session.EXTRA_BINDER", var3.asBinder());
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var48 = false;
                  break label228;
               }
            }

            try {
               var47 = this.mSession2Token;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var49 = false;
               break label228;
            }

            if (var47 != null) {
               try {
                  ParcelUtils.putVersionedParcelable(var2, "android.support.v4.media.session.SESSION_TOKEN2", var47);
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var50 = false;
                  break label228;
               }
            }

            label210:
            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var51 = false;
               break label210;
            }
         }

         while (true) {
            Throwable var46 = var10000;

            try {
               // $VF: monitorexit
               throw var46;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var52 = false;
               continue;
            }
         }
      }

      public void writeToParcel(Parcel var1, int var2) {
         if (VERSION.SDK_INT >= 21) {
            var1.writeParcelable((Parcelable)this.mInner, var2);
         } else {
            var1.writeStrongBinder((IBinder)this.mInner);
         }
      }
   }
}
