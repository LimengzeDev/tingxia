package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class PlaybackStateCompat implements Parcelable {
   public static final long ACTION_FAST_FORWARD = 64L;
   public static final long ACTION_PAUSE = 2L;
   public static final long ACTION_PLAY = 4L;
   public static final long ACTION_PLAY_FROM_MEDIA_ID = 1024L;
   public static final long ACTION_PLAY_FROM_SEARCH = 2048L;
   public static final long ACTION_PLAY_FROM_URI = 8192L;
   public static final long ACTION_PLAY_PAUSE = 512L;
   public static final long ACTION_PREPARE = 16384L;
   public static final long ACTION_PREPARE_FROM_MEDIA_ID = 32768L;
   public static final long ACTION_PREPARE_FROM_SEARCH = 65536L;
   public static final long ACTION_PREPARE_FROM_URI = 131072L;
   public static final long ACTION_REWIND = 8L;
   public static final long ACTION_SEEK_TO = 256L;
   public static final long ACTION_SET_CAPTIONING_ENABLED = 1048576L;
   public static final long ACTION_SET_PLAYBACK_SPEED = 4194304L;
   public static final long ACTION_SET_RATING = 128L;
   public static final long ACTION_SET_REPEAT_MODE = 262144L;
   public static final long ACTION_SET_SHUFFLE_MODE = 2097152L;
   @Deprecated
   public static final long ACTION_SET_SHUFFLE_MODE_ENABLED = 524288L;
   public static final long ACTION_SKIP_TO_NEXT = 32L;
   public static final long ACTION_SKIP_TO_PREVIOUS = 16L;
   public static final long ACTION_SKIP_TO_QUEUE_ITEM = 4096L;
   public static final long ACTION_STOP = 1L;
   public static final Creator<PlaybackStateCompat> CREATOR = new Creator<PlaybackStateCompat>() {
      public PlaybackStateCompat createFromParcel(Parcel var1) {
         return new PlaybackStateCompat(var1);
      }

      public PlaybackStateCompat[] newArray(int var1) {
         return new PlaybackStateCompat[var1];
      }
   };
   public static final int ERROR_CODE_ACTION_ABORTED = 10;
   public static final int ERROR_CODE_APP_ERROR = 1;
   public static final int ERROR_CODE_AUTHENTICATION_EXPIRED = 3;
   public static final int ERROR_CODE_CONCURRENT_STREAM_LIMIT = 5;
   public static final int ERROR_CODE_CONTENT_ALREADY_PLAYING = 8;
   public static final int ERROR_CODE_END_OF_QUEUE = 11;
   public static final int ERROR_CODE_NOT_AVAILABLE_IN_REGION = 7;
   public static final int ERROR_CODE_NOT_SUPPORTED = 2;
   public static final int ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = 6;
   public static final int ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = 4;
   public static final int ERROR_CODE_SKIP_LIMIT_REACHED = 9;
   public static final int ERROR_CODE_UNKNOWN_ERROR = 0;
   private static final int KEYCODE_MEDIA_PAUSE = 127;
   private static final int KEYCODE_MEDIA_PLAY = 126;
   public static final long PLAYBACK_POSITION_UNKNOWN = -1L;
   public static final int REPEAT_MODE_ALL = 2;
   public static final int REPEAT_MODE_GROUP = 3;
   public static final int REPEAT_MODE_INVALID = -1;
   public static final int REPEAT_MODE_NONE = 0;
   public static final int REPEAT_MODE_ONE = 1;
   public static final int SHUFFLE_MODE_ALL = 1;
   public static final int SHUFFLE_MODE_GROUP = 2;
   public static final int SHUFFLE_MODE_INVALID = -1;
   public static final int SHUFFLE_MODE_NONE = 0;
   public static final int STATE_BUFFERING = 6;
   public static final int STATE_CONNECTING = 8;
   public static final int STATE_ERROR = 7;
   public static final int STATE_FAST_FORWARDING = 4;
   public static final int STATE_NONE = 0;
   public static final int STATE_PAUSED = 2;
   public static final int STATE_PLAYING = 3;
   public static final int STATE_REWINDING = 5;
   public static final int STATE_SKIPPING_TO_NEXT = 10;
   public static final int STATE_SKIPPING_TO_PREVIOUS = 9;
   public static final int STATE_SKIPPING_TO_QUEUE_ITEM = 11;
   public static final int STATE_STOPPED = 1;
   final long mActions;
   final long mActiveItemId;
   final long mBufferedPosition;
   List<PlaybackStateCompat.CustomAction> mCustomActions;
   final int mErrorCode;
   final CharSequence mErrorMessage;
   final Bundle mExtras;
   final long mPosition;
   final float mSpeed;
   final int mState;
   private PlaybackState mStateFwk;
   final long mUpdateTime;

   PlaybackStateCompat(
      int var1,
      long var2,
      long var4,
      float var6,
      long var7,
      int var9,
      CharSequence var10,
      long var11,
      List<PlaybackStateCompat.CustomAction> var13,
      long var14,
      Bundle var16
   ) {
      this.mState = var1;
      this.mPosition = var2;
      this.mBufferedPosition = var4;
      this.mSpeed = var6;
      this.mActions = var7;
      this.mErrorCode = var9;
      this.mErrorMessage = var10;
      this.mUpdateTime = var11;
      this.mCustomActions = new ArrayList<>(var13);
      this.mActiveItemId = var14;
      this.mExtras = var16;
   }

   PlaybackStateCompat(Parcel var1) {
      this.mState = var1.readInt();
      this.mPosition = var1.readLong();
      this.mSpeed = var1.readFloat();
      this.mUpdateTime = var1.readLong();
      this.mBufferedPosition = var1.readLong();
      this.mActions = var1.readLong();
      this.mErrorMessage = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      this.mCustomActions = var1.createTypedArrayList(PlaybackStateCompat.CustomAction.CREATOR);
      this.mActiveItemId = var1.readLong();
      this.mExtras = var1.readBundle(MediaSessionCompat.class.getClassLoader());
      this.mErrorCode = var1.readInt();
   }

   public static PlaybackStateCompat fromPlaybackState(Object var0) {
      Object var3 = null;
      Object var2 = null;
      PlaybackStateCompat var1 = (PlaybackStateCompat)var3;
      if (var0 != null) {
         var1 = (PlaybackStateCompat)var3;
         if (VERSION.SDK_INT >= 21) {
            var3 = (PlaybackState)var0;
            List var5 = PlaybackStateCompat.Api21Impl.getCustomActions((PlaybackState)var3);
            if (var5 != null) {
               var0 = new ArrayList(var5.size());
               Iterator var6 = var5.iterator();

               while (var6.hasNext()) {
                  var0.add(PlaybackStateCompat.CustomAction.fromCustomAction(var6.next()));
               }
            } else {
               var0 = null;
            }

            Bundle var7 = (Bundle)var2;
            if (VERSION.SDK_INT >= 22) {
               var7 = PlaybackStateCompat.Api22Impl.getExtras((PlaybackState)var3);
               MediaSessionCompat.ensureClassLoader(var7);
            }

            var1 = new PlaybackStateCompat(
               PlaybackStateCompat.Api21Impl.getState((PlaybackState)var3),
               PlaybackStateCompat.Api21Impl.getPosition((PlaybackState)var3),
               PlaybackStateCompat.Api21Impl.getBufferedPosition((PlaybackState)var3),
               PlaybackStateCompat.Api21Impl.getPlaybackSpeed((PlaybackState)var3),
               PlaybackStateCompat.Api21Impl.getActions((PlaybackState)var3),
               0,
               PlaybackStateCompat.Api21Impl.getErrorMessage((PlaybackState)var3),
               PlaybackStateCompat.Api21Impl.getLastPositionUpdateTime((PlaybackState)var3),
               var0,
               PlaybackStateCompat.Api21Impl.getActiveQueueItemId((PlaybackState)var3),
               var7
            );
            var1.mStateFwk = (PlaybackState)var3;
         }
      }

      return var1;
   }

   public static int toKeyCode(long var0) {
      if (var0 == 4L) {
         return 126;
      } else if (var0 == 2L) {
         return 127;
      } else if (var0 == 32L) {
         return 87;
      } else if (var0 == 16L) {
         return 88;
      } else if (var0 == 1L) {
         return 86;
      } else if (var0 == 64L) {
         return 90;
      } else if (var0 == 8L) {
         return 89;
      } else {
         return var0 == 512L ? 85 : 0;
      }
   }

   public int describeContents() {
      return 0;
   }

   public long getActions() {
      return this.mActions;
   }

   public long getActiveQueueItemId() {
      return this.mActiveItemId;
   }

   public long getBufferedPosition() {
      return this.mBufferedPosition;
   }

   public long getCurrentPosition(Long var1) {
      long var5 = this.mPosition;
      float var2 = this.mSpeed;
      long var3;
      if (var1 != null) {
         var3 = var1;
      } else {
         var3 = SystemClock.elapsedRealtime() - this.mUpdateTime;
      }

      return Math.max(0L, var5 + (long)(var2 * (float)var3));
   }

   public List<PlaybackStateCompat.CustomAction> getCustomActions() {
      return this.mCustomActions;
   }

   public int getErrorCode() {
      return this.mErrorCode;
   }

   public CharSequence getErrorMessage() {
      return this.mErrorMessage;
   }

   public Bundle getExtras() {
      return this.mExtras;
   }

   public long getLastPositionUpdateTime() {
      return this.mUpdateTime;
   }

   public float getPlaybackSpeed() {
      return this.mSpeed;
   }

   public Object getPlaybackState() {
      if (this.mStateFwk == null && VERSION.SDK_INT >= 21) {
         android.media.session.PlaybackState.Builder var1 = PlaybackStateCompat.Api21Impl.createBuilder();
         PlaybackStateCompat.Api21Impl.setState(var1, this.mState, this.mPosition, this.mSpeed, this.mUpdateTime);
         PlaybackStateCompat.Api21Impl.setBufferedPosition(var1, this.mBufferedPosition);
         PlaybackStateCompat.Api21Impl.setActions(var1, this.mActions);
         PlaybackStateCompat.Api21Impl.setErrorMessage(var1, this.mErrorMessage);
         Iterator var2 = this.mCustomActions.iterator();

         while (var2.hasNext()) {
            PlaybackStateCompat.Api21Impl.addCustomAction(
               var1, (android.media.session.PlaybackState.CustomAction)((PlaybackStateCompat.CustomAction)var2.next()).getCustomAction()
            );
         }

         PlaybackStateCompat.Api21Impl.setActiveQueueItemId(var1, this.mActiveItemId);
         if (VERSION.SDK_INT >= 22) {
            PlaybackStateCompat.Api22Impl.setExtras(var1, this.mExtras);
         }

         this.mStateFwk = PlaybackStateCompat.Api21Impl.build(var1);
      }

      return this.mStateFwk;
   }

   public long getPosition() {
      return this.mPosition;
   }

   public int getState() {
      return this.mState;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("PlaybackState {");
      var1.append("state=");
      var1.append(this.mState);
      var1.append(", position=");
      var1.append(this.mPosition);
      var1.append(", buffered position=");
      var1.append(this.mBufferedPosition);
      var1.append(", speed=");
      var1.append(this.mSpeed);
      var1.append(", updated=");
      var1.append(this.mUpdateTime);
      var1.append(", actions=");
      var1.append(this.mActions);
      var1.append(", error code=");
      var1.append(this.mErrorCode);
      var1.append(", error message=");
      var1.append(this.mErrorMessage);
      var1.append(", custom actions=");
      var1.append(this.mCustomActions);
      var1.append(", active item id=");
      var1.append(this.mActiveItemId);
      var1.append("}");
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.mState);
      var1.writeLong(this.mPosition);
      var1.writeFloat(this.mSpeed);
      var1.writeLong(this.mUpdateTime);
      var1.writeLong(this.mBufferedPosition);
      var1.writeLong(this.mActions);
      TextUtils.writeToParcel(this.mErrorMessage, var1, var2);
      var1.writeTypedList(this.mCustomActions);
      var1.writeLong(this.mActiveItemId);
      var1.writeBundle(this.mExtras);
      var1.writeInt(this.mErrorCode);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Actions {
   }

   private static class Api21Impl {
      static void addCustomAction(android.media.session.PlaybackState.Builder var0, android.media.session.PlaybackState.CustomAction var1) {
         var0.addCustomAction(var1);
      }

      static android.media.session.PlaybackState.CustomAction build(android.media.session.PlaybackState.CustomAction.Builder var0) {
         return var0.build();
      }

      static PlaybackState build(android.media.session.PlaybackState.Builder var0) {
         return var0.build();
      }

      static android.media.session.PlaybackState.Builder createBuilder() {
         return new android.media.session.PlaybackState.Builder();
      }

      static android.media.session.PlaybackState.CustomAction.Builder createCustomActionBuilder(String var0, CharSequence var1, int var2) {
         return new android.media.session.PlaybackState.CustomAction.Builder(var0, var1, var2);
      }

      static String getAction(android.media.session.PlaybackState.CustomAction var0) {
         return var0.getAction();
      }

      static long getActions(PlaybackState var0) {
         return var0.getActions();
      }

      static long getActiveQueueItemId(PlaybackState var0) {
         return var0.getActiveQueueItemId();
      }

      static long getBufferedPosition(PlaybackState var0) {
         return var0.getBufferedPosition();
      }

      static List<android.media.session.PlaybackState.CustomAction> getCustomActions(PlaybackState var0) {
         return var0.getCustomActions();
      }

      static CharSequence getErrorMessage(PlaybackState var0) {
         return var0.getErrorMessage();
      }

      static Bundle getExtras(android.media.session.PlaybackState.CustomAction var0) {
         return var0.getExtras();
      }

      static int getIcon(android.media.session.PlaybackState.CustomAction var0) {
         return var0.getIcon();
      }

      static long getLastPositionUpdateTime(PlaybackState var0) {
         return var0.getLastPositionUpdateTime();
      }

      static CharSequence getName(android.media.session.PlaybackState.CustomAction var0) {
         return var0.getName();
      }

      static float getPlaybackSpeed(PlaybackState var0) {
         return var0.getPlaybackSpeed();
      }

      static long getPosition(PlaybackState var0) {
         return var0.getPosition();
      }

      static int getState(PlaybackState var0) {
         return var0.getState();
      }

      static void setActions(android.media.session.PlaybackState.Builder var0, long var1) {
         var0.setActions(var1);
      }

      static void setActiveQueueItemId(android.media.session.PlaybackState.Builder var0, long var1) {
         var0.setActiveQueueItemId(var1);
      }

      static void setBufferedPosition(android.media.session.PlaybackState.Builder var0, long var1) {
         var0.setBufferedPosition(var1);
      }

      static void setErrorMessage(android.media.session.PlaybackState.Builder var0, CharSequence var1) {
         var0.setErrorMessage(var1);
      }

      static void setExtras(android.media.session.PlaybackState.CustomAction.Builder var0, Bundle var1) {
         var0.setExtras(var1);
      }

      static void setState(android.media.session.PlaybackState.Builder var0, int var1, long var2, float var4, long var5) {
         var0.setState(var1, var2, var4, var5);
      }
   }

   private static class Api22Impl {
      static Bundle getExtras(PlaybackState var0) {
         return var0.getExtras();
      }

      static void setExtras(android.media.session.PlaybackState.Builder var0, Bundle var1) {
         var0.setExtras(var1);
      }
   }

   public static final class Builder {
      private long mActions;
      private long mActiveItemId;
      private long mBufferedPosition;
      private final List<PlaybackStateCompat.CustomAction> mCustomActions;
      private int mErrorCode;
      private CharSequence mErrorMessage;
      private Bundle mExtras;
      private long mPosition;
      private float mRate;
      private int mState;
      private long mUpdateTime;

      public Builder() {
         this.mCustomActions = new ArrayList<>();
         this.mActiveItemId = -1L;
      }

      public Builder(PlaybackStateCompat var1) {
         ArrayList var2 = new ArrayList();
         this.mCustomActions = var2;
         this.mActiveItemId = -1L;
         this.mState = var1.mState;
         this.mPosition = var1.mPosition;
         this.mRate = var1.mSpeed;
         this.mUpdateTime = var1.mUpdateTime;
         this.mBufferedPosition = var1.mBufferedPosition;
         this.mActions = var1.mActions;
         this.mErrorCode = var1.mErrorCode;
         this.mErrorMessage = var1.mErrorMessage;
         if (var1.mCustomActions != null) {
            var2.addAll(var1.mCustomActions);
         }

         this.mActiveItemId = var1.mActiveItemId;
         this.mExtras = var1.mExtras;
      }

      public PlaybackStateCompat.Builder addCustomAction(PlaybackStateCompat.CustomAction var1) {
         if (var1 != null) {
            this.mCustomActions.add(var1);
            return this;
         } else {
            throw new IllegalArgumentException("You may not add a null CustomAction to PlaybackStateCompat");
         }
      }

      public PlaybackStateCompat.Builder addCustomAction(String var1, String var2, int var3) {
         return this.addCustomAction(new PlaybackStateCompat.CustomAction(var1, var2, var3, null));
      }

      public PlaybackStateCompat build() {
         return new PlaybackStateCompat(
            this.mState,
            this.mPosition,
            this.mBufferedPosition,
            this.mRate,
            this.mActions,
            this.mErrorCode,
            this.mErrorMessage,
            this.mUpdateTime,
            this.mCustomActions,
            this.mActiveItemId,
            this.mExtras
         );
      }

      public PlaybackStateCompat.Builder setActions(long var1) {
         this.mActions = var1;
         return this;
      }

      public PlaybackStateCompat.Builder setActiveQueueItemId(long var1) {
         this.mActiveItemId = var1;
         return this;
      }

      public PlaybackStateCompat.Builder setBufferedPosition(long var1) {
         this.mBufferedPosition = var1;
         return this;
      }

      public PlaybackStateCompat.Builder setErrorMessage(int var1, CharSequence var2) {
         this.mErrorCode = var1;
         this.mErrorMessage = var2;
         return this;
      }

      @Deprecated
      public PlaybackStateCompat.Builder setErrorMessage(CharSequence var1) {
         this.mErrorMessage = var1;
         return this;
      }

      public PlaybackStateCompat.Builder setExtras(Bundle var1) {
         this.mExtras = var1;
         return this;
      }

      public PlaybackStateCompat.Builder setState(int var1, long var2, float var4) {
         return this.setState(var1, var2, var4, SystemClock.elapsedRealtime());
      }

      public PlaybackStateCompat.Builder setState(int var1, long var2, float var4, long var5) {
         this.mState = var1;
         this.mPosition = var2;
         this.mUpdateTime = var5;
         this.mRate = var4;
         return this;
      }
   }

   public static final class CustomAction implements Parcelable {
      public static final Creator<PlaybackStateCompat.CustomAction> CREATOR = new Creator<PlaybackStateCompat.CustomAction>() {
         public PlaybackStateCompat.CustomAction createFromParcel(Parcel var1) {
            return new PlaybackStateCompat.CustomAction(var1);
         }

         public PlaybackStateCompat.CustomAction[] newArray(int var1) {
            return new PlaybackStateCompat.CustomAction[var1];
         }
      };
      private final String mAction;
      private android.media.session.PlaybackState.CustomAction mCustomActionFwk;
      private final Bundle mExtras;
      private final int mIcon;
      private final CharSequence mName;

      CustomAction(Parcel var1) {
         this.mAction = var1.readString();
         this.mName = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
         this.mIcon = var1.readInt();
         this.mExtras = var1.readBundle(MediaSessionCompat.class.getClassLoader());
      }

      CustomAction(String var1, CharSequence var2, int var3, Bundle var4) {
         this.mAction = var1;
         this.mName = var2;
         this.mIcon = var3;
         this.mExtras = var4;
      }

      public static PlaybackStateCompat.CustomAction fromCustomAction(Object var0) {
         if (var0 != null && VERSION.SDK_INT >= 21) {
            var0 = var0;
            Bundle var1 = PlaybackStateCompat.Api21Impl.getExtras(var0);
            MediaSessionCompat.ensureClassLoader(var1);
            PlaybackStateCompat.CustomAction var3 = new PlaybackStateCompat.CustomAction(
               PlaybackStateCompat.Api21Impl.getAction(var0), PlaybackStateCompat.Api21Impl.getName(var0), PlaybackStateCompat.Api21Impl.getIcon(var0), var1
            );
            var3.mCustomActionFwk = var0;
            return var3;
         } else {
            return null;
         }
      }

      public int describeContents() {
         return 0;
      }

      public String getAction() {
         return this.mAction;
      }

      public Object getCustomAction() {
         if (this.mCustomActionFwk == null && VERSION.SDK_INT >= 21) {
            android.media.session.PlaybackState.CustomAction.Builder var1 = PlaybackStateCompat.Api21Impl.createCustomActionBuilder(
               this.mAction, this.mName, this.mIcon
            );
            PlaybackStateCompat.Api21Impl.setExtras(var1, this.mExtras);
            return PlaybackStateCompat.Api21Impl.build(var1);
         } else {
            return this.mCustomActionFwk;
         }
      }

      public Bundle getExtras() {
         return this.mExtras;
      }

      public int getIcon() {
         return this.mIcon;
      }

      public CharSequence getName() {
         return this.mName;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Action:mName='");
         var1.append(this.mName);
         var1.append(", mIcon=");
         var1.append(this.mIcon);
         var1.append(", mExtras=");
         var1.append(this.mExtras);
         return var1.toString();
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeString(this.mAction);
         TextUtils.writeToParcel(this.mName, var1, var2);
         var1.writeInt(this.mIcon);
         var1.writeBundle(this.mExtras);
      }

      public static final class Builder {
         private final String mAction;
         private Bundle mExtras;
         private final int mIcon;
         private final CharSequence mName;

         public Builder(String var1, CharSequence var2, int var3) {
            if (!TextUtils.isEmpty(var1)) {
               if (!TextUtils.isEmpty(var2)) {
                  if (var3 != 0) {
                     this.mAction = var1;
                     this.mName = var2;
                     this.mIcon = var3;
                  } else {
                     throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                  }
               } else {
                  throw new IllegalArgumentException("You must specify a name to build a CustomAction");
               }
            } else {
               throw new IllegalArgumentException("You must specify an action to build a CustomAction");
            }
         }

         public PlaybackStateCompat.CustomAction build() {
            return new PlaybackStateCompat.CustomAction(this.mAction, this.mName, this.mIcon, this.mExtras);
         }

         public PlaybackStateCompat.CustomAction.Builder setExtras(Bundle var1) {
            this.mExtras = var1;
            return this;
         }
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface MediaKeyAction {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface RepeatMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ShuffleMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface State {
   }
}
