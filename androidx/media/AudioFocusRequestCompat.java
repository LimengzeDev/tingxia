package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;

public class AudioFocusRequestCompat {
   static final AudioAttributesCompat FOCUS_DEFAULT_ATTR = new AudioAttributesCompat.Builder().setUsage(1).build();
   private final AudioAttributesCompat mAudioAttributesCompat;
   private final Handler mFocusChangeHandler;
   private final int mFocusGain;
   private final Object mFrameworkAudioFocusRequest;
   private final OnAudioFocusChangeListener mOnAudioFocusChangeListener;
   private final boolean mPauseOnDuck;

   AudioFocusRequestCompat(int var1, OnAudioFocusChangeListener var2, Handler var3, AudioAttributesCompat var4, boolean var5) {
      this.mFocusGain = var1;
      this.mFocusChangeHandler = var3;
      this.mAudioAttributesCompat = var4;
      this.mPauseOnDuck = var5;
      if (VERSION.SDK_INT < 26 && var3.getLooper() != Looper.getMainLooper()) {
         this.mOnAudioFocusChangeListener = new AudioFocusRequestCompat.OnAudioFocusChangeListenerHandlerCompat(var2, var3);
      } else {
         this.mOnAudioFocusChangeListener = var2;
      }

      if (VERSION.SDK_INT >= 26) {
         this.mFrameworkAudioFocusRequest = AudioFocusRequestCompat.Api26Impl.createInstance(
            var1, this.getAudioAttributes(), var5, this.mOnAudioFocusChangeListener, var3
         );
      } else {
         this.mFrameworkAudioFocusRequest = null;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AudioFocusRequestCompat)) {
         return false;
      } else {
         var1 = var1;
         if (this.mFocusGain != var1.mFocusGain
            || this.mPauseOnDuck != var1.mPauseOnDuck
            || !ObjectsCompat.equals(this.mOnAudioFocusChangeListener, var1.mOnAudioFocusChangeListener)
            || !ObjectsCompat.equals(this.mFocusChangeHandler, var1.mFocusChangeHandler)
            || !ObjectsCompat.equals(this.mAudioAttributesCompat, var1.mAudioAttributesCompat)) {
            var2 = false;
         }

         return var2;
      }
   }

   AudioAttributes getAudioAttributes() {
      AudioAttributesCompat var1 = this.mAudioAttributesCompat;
      AudioAttributes var2;
      if (var1 != null) {
         var2 = (AudioAttributes)var1.unwrap();
      } else {
         var2 = null;
      }

      return var2;
   }

   public AudioAttributesCompat getAudioAttributesCompat() {
      return this.mAudioAttributesCompat;
   }

   AudioFocusRequest getAudioFocusRequest() {
      return (AudioFocusRequest)this.mFrameworkAudioFocusRequest;
   }

   public Handler getFocusChangeHandler() {
      return this.mFocusChangeHandler;
   }

   public int getFocusGain() {
      return this.mFocusGain;
   }

   public OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
      return this.mOnAudioFocusChangeListener;
   }

   @Override
   public int hashCode() {
      return ObjectsCompat.hash(this.mFocusGain, this.mOnAudioFocusChangeListener, this.mFocusChangeHandler, this.mAudioAttributesCompat, this.mPauseOnDuck);
   }

   public boolean willPauseWhenDucked() {
      return this.mPauseOnDuck;
   }

   private static class Api26Impl {
      static AudioFocusRequest createInstance(int var0, AudioAttributes var1, boolean var2, OnAudioFocusChangeListener var3, Handler var4) {
         return new android.media.AudioFocusRequest.Builder(var0)
            .setAudioAttributes(var1)
            .setWillPauseWhenDucked(var2)
            .setOnAudioFocusChangeListener(var3, var4)
            .build();
      }
   }

   public static final class Builder {
      private AudioAttributesCompat mAudioAttributesCompat = AudioFocusRequestCompat.FOCUS_DEFAULT_ATTR;
      private Handler mFocusChangeHandler;
      private int mFocusGain;
      private OnAudioFocusChangeListener mOnAudioFocusChangeListener;
      private boolean mPauseOnDuck;

      public Builder(int var1) {
         this.setFocusGain(var1);
      }

      public Builder(AudioFocusRequestCompat var1) {
         if (var1 != null) {
            this.mFocusGain = var1.getFocusGain();
            this.mOnAudioFocusChangeListener = var1.getOnAudioFocusChangeListener();
            this.mFocusChangeHandler = var1.getFocusChangeHandler();
            this.mAudioAttributesCompat = var1.getAudioAttributesCompat();
            this.mPauseOnDuck = var1.willPauseWhenDucked();
         } else {
            throw new IllegalArgumentException("AudioFocusRequestCompat to copy must not be null");
         }
      }

      private static boolean isValidFocusGain(int var0) {
         return var0 == 1 || var0 == 2 || var0 == 3 || var0 == 4;
      }

      public AudioFocusRequestCompat build() {
         if (this.mOnAudioFocusChangeListener != null) {
            return new AudioFocusRequestCompat(
               this.mFocusGain, this.mOnAudioFocusChangeListener, this.mFocusChangeHandler, this.mAudioAttributesCompat, this.mPauseOnDuck
            );
         } else {
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
         }
      }

      public AudioFocusRequestCompat.Builder setAudioAttributes(AudioAttributesCompat var1) {
         Objects.requireNonNull(var1, "Illegal null AudioAttributes");
         this.mAudioAttributesCompat = var1;
         return this;
      }

      public AudioFocusRequestCompat.Builder setFocusGain(int var1) {
         if (isValidFocusGain(var1)) {
            int var2 = var1;
            if (VERSION.SDK_INT < 19) {
               var2 = var1;
               if (var1 == 4) {
                  var2 = 2;
               }
            }

            this.mFocusGain = var2;
            return this;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Illegal audio focus gain type ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public AudioFocusRequestCompat.Builder setOnAudioFocusChangeListener(OnAudioFocusChangeListener var1) {
         return this.setOnAudioFocusChangeListener(var1, new Handler(Looper.getMainLooper()));
      }

      public AudioFocusRequestCompat.Builder setOnAudioFocusChangeListener(OnAudioFocusChangeListener var1, Handler var2) {
         if (var1 != null) {
            if (var2 != null) {
               this.mOnAudioFocusChangeListener = var1;
               this.mFocusChangeHandler = var2;
               return this;
            } else {
               throw new IllegalArgumentException("Handler must not be null");
            }
         } else {
            throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
         }
      }

      public AudioFocusRequestCompat.Builder setWillPauseWhenDucked(boolean var1) {
         this.mPauseOnDuck = var1;
         return this;
      }
   }

   private static class OnAudioFocusChangeListenerHandlerCompat implements Callback, OnAudioFocusChangeListener {
      private static final int FOCUS_CHANGE = 2782386;
      private final Handler mHandler;
      private final OnAudioFocusChangeListener mListener;

      OnAudioFocusChangeListenerHandlerCompat(OnAudioFocusChangeListener var1, Handler var2) {
         this.mListener = var1;
         this.mHandler = new Handler(var2.getLooper(), this);
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 2782386) {
            this.mListener.onAudioFocusChange(var1.arg1);
            return true;
         } else {
            return false;
         }
      }

      public void onAudioFocusChange(int var1) {
         Handler var2 = this.mHandler;
         var2.sendMessage(Message.obtain(var2, 2782386, var1, 0));
      }
   }
}
