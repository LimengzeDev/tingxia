package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;

public interface IMediaSession extends IInterface {
   void addQueueItem(MediaDescriptionCompat var1) throws RemoteException;

   void addQueueItemAt(MediaDescriptionCompat var1, int var2) throws RemoteException;

   void adjustVolume(int var1, int var2, String var3) throws RemoteException;

   void fastForward() throws RemoteException;

   Bundle getExtras() throws RemoteException;

   long getFlags() throws RemoteException;

   PendingIntent getLaunchPendingIntent() throws RemoteException;

   MediaMetadataCompat getMetadata() throws RemoteException;

   String getPackageName() throws RemoteException;

   PlaybackStateCompat getPlaybackState() throws RemoteException;

   List<MediaSessionCompat.QueueItem> getQueue() throws RemoteException;

   CharSequence getQueueTitle() throws RemoteException;

   int getRatingType() throws RemoteException;

   int getRepeatMode() throws RemoteException;

   Bundle getSessionInfo() throws RemoteException;

   int getShuffleMode() throws RemoteException;

   String getTag() throws RemoteException;

   ParcelableVolumeInfo getVolumeAttributes() throws RemoteException;

   boolean isCaptioningEnabled() throws RemoteException;

   boolean isShuffleModeEnabledRemoved() throws RemoteException;

   boolean isTransportControlEnabled() throws RemoteException;

   void next() throws RemoteException;

   void pause() throws RemoteException;

   void play() throws RemoteException;

   void playFromMediaId(String var1, Bundle var2) throws RemoteException;

   void playFromSearch(String var1, Bundle var2) throws RemoteException;

   void playFromUri(Uri var1, Bundle var2) throws RemoteException;

   void prepare() throws RemoteException;

   void prepareFromMediaId(String var1, Bundle var2) throws RemoteException;

   void prepareFromSearch(String var1, Bundle var2) throws RemoteException;

   void prepareFromUri(Uri var1, Bundle var2) throws RemoteException;

   void previous() throws RemoteException;

   void rate(RatingCompat var1) throws RemoteException;

   void rateWithExtras(RatingCompat var1, Bundle var2) throws RemoteException;

   void registerCallbackListener(IMediaControllerCallback var1) throws RemoteException;

   void removeQueueItem(MediaDescriptionCompat var1) throws RemoteException;

   void removeQueueItemAt(int var1) throws RemoteException;

   void rewind() throws RemoteException;

   void seekTo(long var1) throws RemoteException;

   void sendCommand(String var1, Bundle var2, MediaSessionCompat.ResultReceiverWrapper var3) throws RemoteException;

   void sendCustomAction(String var1, Bundle var2) throws RemoteException;

   boolean sendMediaButton(KeyEvent var1) throws RemoteException;

   void setCaptioningEnabled(boolean var1) throws RemoteException;

   void setPlaybackSpeed(float var1) throws RemoteException;

   void setRepeatMode(int var1) throws RemoteException;

   void setShuffleMode(int var1) throws RemoteException;

   void setShuffleModeEnabledRemoved(boolean var1) throws RemoteException;

   void setVolumeTo(int var1, int var2, String var3) throws RemoteException;

   void skipToQueueItem(long var1) throws RemoteException;

   void stop() throws RemoteException;

   void unregisterCallbackListener(IMediaControllerCallback var1) throws RemoteException;

   public static class Default implements IMediaSession {
      @Override
      public void addQueueItem(MediaDescriptionCompat var1) throws RemoteException {
      }

      @Override
      public void addQueueItemAt(MediaDescriptionCompat var1, int var2) throws RemoteException {
      }

      @Override
      public void adjustVolume(int var1, int var2, String var3) throws RemoteException {
      }

      public IBinder asBinder() {
         return null;
      }

      @Override
      public void fastForward() throws RemoteException {
      }

      @Override
      public Bundle getExtras() throws RemoteException {
         return null;
      }

      @Override
      public long getFlags() throws RemoteException {
         return 0L;
      }

      @Override
      public PendingIntent getLaunchPendingIntent() throws RemoteException {
         return null;
      }

      @Override
      public MediaMetadataCompat getMetadata() throws RemoteException {
         return null;
      }

      @Override
      public String getPackageName() throws RemoteException {
         return null;
      }

      @Override
      public PlaybackStateCompat getPlaybackState() throws RemoteException {
         return null;
      }

      @Override
      public List<MediaSessionCompat.QueueItem> getQueue() throws RemoteException {
         return null;
      }

      @Override
      public CharSequence getQueueTitle() throws RemoteException {
         return null;
      }

      @Override
      public int getRatingType() throws RemoteException {
         return 0;
      }

      @Override
      public int getRepeatMode() throws RemoteException {
         return 0;
      }

      @Override
      public Bundle getSessionInfo() throws RemoteException {
         return null;
      }

      @Override
      public int getShuffleMode() throws RemoteException {
         return 0;
      }

      @Override
      public String getTag() throws RemoteException {
         return null;
      }

      @Override
      public ParcelableVolumeInfo getVolumeAttributes() throws RemoteException {
         return null;
      }

      @Override
      public boolean isCaptioningEnabled() throws RemoteException {
         return false;
      }

      @Override
      public boolean isShuffleModeEnabledRemoved() throws RemoteException {
         return false;
      }

      @Override
      public boolean isTransportControlEnabled() throws RemoteException {
         return false;
      }

      @Override
      public void next() throws RemoteException {
      }

      @Override
      public void pause() throws RemoteException {
      }

      @Override
      public void play() throws RemoteException {
      }

      @Override
      public void playFromMediaId(String var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void playFromSearch(String var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void playFromUri(Uri var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void prepare() throws RemoteException {
      }

      @Override
      public void prepareFromMediaId(String var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void prepareFromSearch(String var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void prepareFromUri(Uri var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void previous() throws RemoteException {
      }

      @Override
      public void rate(RatingCompat var1) throws RemoteException {
      }

      @Override
      public void rateWithExtras(RatingCompat var1, Bundle var2) throws RemoteException {
      }

      @Override
      public void registerCallbackListener(IMediaControllerCallback var1) throws RemoteException {
      }

      @Override
      public void removeQueueItem(MediaDescriptionCompat var1) throws RemoteException {
      }

      @Override
      public void removeQueueItemAt(int var1) throws RemoteException {
      }

      @Override
      public void rewind() throws RemoteException {
      }

      @Override
      public void seekTo(long var1) throws RemoteException {
      }

      @Override
      public void sendCommand(String var1, Bundle var2, MediaSessionCompat.ResultReceiverWrapper var3) throws RemoteException {
      }

      @Override
      public void sendCustomAction(String var1, Bundle var2) throws RemoteException {
      }

      @Override
      public boolean sendMediaButton(KeyEvent var1) throws RemoteException {
         return false;
      }

      @Override
      public void setCaptioningEnabled(boolean var1) throws RemoteException {
      }

      @Override
      public void setPlaybackSpeed(float var1) throws RemoteException {
      }

      @Override
      public void setRepeatMode(int var1) throws RemoteException {
      }

      @Override
      public void setShuffleMode(int var1) throws RemoteException {
      }

      @Override
      public void setShuffleModeEnabledRemoved(boolean var1) throws RemoteException {
      }

      @Override
      public void setVolumeTo(int var1, int var2, String var3) throws RemoteException {
      }

      @Override
      public void skipToQueueItem(long var1) throws RemoteException {
      }

      @Override
      public void stop() throws RemoteException {
      }

      @Override
      public void unregisterCallbackListener(IMediaControllerCallback var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IMediaSession {
      private static final String DESCRIPTOR = "android.support.v4.media.session.IMediaSession";
      static final int TRANSACTION_addQueueItem = 41;
      static final int TRANSACTION_addQueueItemAt = 42;
      static final int TRANSACTION_adjustVolume = 11;
      static final int TRANSACTION_fastForward = 22;
      static final int TRANSACTION_getExtras = 31;
      static final int TRANSACTION_getFlags = 9;
      static final int TRANSACTION_getLaunchPendingIntent = 8;
      static final int TRANSACTION_getMetadata = 27;
      static final int TRANSACTION_getPackageName = 6;
      static final int TRANSACTION_getPlaybackState = 28;
      static final int TRANSACTION_getQueue = 29;
      static final int TRANSACTION_getQueueTitle = 30;
      static final int TRANSACTION_getRatingType = 32;
      static final int TRANSACTION_getRepeatMode = 37;
      static final int TRANSACTION_getSessionInfo = 50;
      static final int TRANSACTION_getShuffleMode = 47;
      static final int TRANSACTION_getTag = 7;
      static final int TRANSACTION_getVolumeAttributes = 10;
      static final int TRANSACTION_isCaptioningEnabled = 45;
      static final int TRANSACTION_isShuffleModeEnabledRemoved = 38;
      static final int TRANSACTION_isTransportControlEnabled = 5;
      static final int TRANSACTION_next = 20;
      static final int TRANSACTION_pause = 18;
      static final int TRANSACTION_play = 13;
      static final int TRANSACTION_playFromMediaId = 14;
      static final int TRANSACTION_playFromSearch = 15;
      static final int TRANSACTION_playFromUri = 16;
      static final int TRANSACTION_prepare = 33;
      static final int TRANSACTION_prepareFromMediaId = 34;
      static final int TRANSACTION_prepareFromSearch = 35;
      static final int TRANSACTION_prepareFromUri = 36;
      static final int TRANSACTION_previous = 21;
      static final int TRANSACTION_rate = 25;
      static final int TRANSACTION_rateWithExtras = 51;
      static final int TRANSACTION_registerCallbackListener = 3;
      static final int TRANSACTION_removeQueueItem = 43;
      static final int TRANSACTION_removeQueueItemAt = 44;
      static final int TRANSACTION_rewind = 23;
      static final int TRANSACTION_seekTo = 24;
      static final int TRANSACTION_sendCommand = 1;
      static final int TRANSACTION_sendCustomAction = 26;
      static final int TRANSACTION_sendMediaButton = 2;
      static final int TRANSACTION_setCaptioningEnabled = 46;
      static final int TRANSACTION_setPlaybackSpeed = 49;
      static final int TRANSACTION_setRepeatMode = 39;
      static final int TRANSACTION_setShuffleMode = 48;
      static final int TRANSACTION_setShuffleModeEnabledRemoved = 40;
      static final int TRANSACTION_setVolumeTo = 12;
      static final int TRANSACTION_skipToQueueItem = 17;
      static final int TRANSACTION_stop = 19;
      static final int TRANSACTION_unregisterCallbackListener = 4;

      public Stub() {
         this.attachInterface(this, "android.support.v4.media.session.IMediaSession");
      }

      public static IMediaSession asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (IMediaSession)(var1 != null && var1 instanceof IMediaSession ? (IMediaSession)var1 : new IMediaSession.Stub.Proxy(var0));
         }
      }

      public static IMediaSession getDefaultImpl() {
         return IMediaSession.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IMediaSession var0) {
         if (IMediaSession.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IMediaSession.Stub.Proxy.sDefaultImpl = var0;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("setDefaultImpl() called twice");
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1598968902) {
            boolean var6 = false;
            boolean var5 = false;
            Object var22 = null;
            Object var18 = null;
            Object var21 = null;
            Object var11 = null;
            Object var16 = null;
            Object var17 = null;
            Bundle var9 = null;
            Object var19 = null;
            Object var12 = null;
            Object var15 = null;
            Object var14 = null;
            Object var20 = null;
            MediaSessionCompat.ResultReceiverWrapper var10 = null;
            Object var13 = null;
            switch (var1) {
               case 1:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  var11 = var2.readString();
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  } else {
                     var9 = null;
                  }

                  if (var2.readInt() != 0) {
                     var10 = (MediaSessionCompat.ResultReceiverWrapper)MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(var2);
                  }

                  this.sendCommand((String)var11, var9, var10);
                  var3.writeNoException();
                  return true;
               case 2:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  KeyEvent var52 = (KeyEvent)var20;
                  if (var2.readInt() != 0) {
                     var52 = (KeyEvent)KeyEvent.CREATOR.createFromParcel(var2);
                  }

                  byte var29 = this.sendMediaButton(var52);
                  var3.writeNoException();
                  var3.writeInt(var29);
                  return true;
               case 3:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.registerCallbackListener(IMediaControllerCallback.Stub.asInterface(var2.readStrongBinder()));
                  var3.writeNoException();
                  return true;
               case 4:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.unregisterCallbackListener(IMediaControllerCallback.Stub.asInterface(var2.readStrongBinder()));
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  byte var28 = this.isTransportControlEnabled();
                  var3.writeNoException();
                  var3.writeInt(var28);
                  return true;
               case 6:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var39 = this.getPackageName();
                  var3.writeNoException();
                  var3.writeString(var39);
                  return true;
               case 7:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var38 = this.getTag();
                  var3.writeNoException();
                  var3.writeString(var38);
                  return true;
               case 8:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  PendingIntent var37 = this.getLaunchPendingIntent();
                  var3.writeNoException();
                  if (var37 != null) {
                     var3.writeInt(1);
                     var37.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 9:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  long var7 = this.getFlags();
                  var3.writeNoException();
                  var3.writeLong(var7);
                  return true;
               case 10:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  ParcelableVolumeInfo var36 = this.getVolumeAttributes();
                  var3.writeNoException();
                  if (var36 != null) {
                     var3.writeInt(1);
                     var36.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 11:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.adjustVolume(var2.readInt(), var2.readInt(), var2.readString());
                  var3.writeNoException();
                  return true;
               case 12:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.setVolumeTo(var2.readInt(), var2.readInt(), var2.readString());
                  var3.writeNoException();
                  return true;
               case 13:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.play();
                  var3.writeNoException();
                  return true;
               case 14:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var61 = var2.readString();
                  var9 = (Bundle)var14;
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.playFromMediaId(var61, var9);
                  var3.writeNoException();
                  return true;
               case 15:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var60 = var2.readString();
                  var9 = (Bundle)var15;
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.playFromSearch(var60, var9);
                  var3.writeNoException();
                  return true;
               case 16:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  Uri var49;
                  if (var2.readInt() != 0) {
                     var49 = (Uri)Uri.CREATOR.createFromParcel(var2);
                  } else {
                     var49 = null;
                  }

                  Bundle var59 = (Bundle)var12;
                  if (var2.readInt() != 0) {
                     var59 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.playFromUri(var49, var59);
                  var3.writeNoException();
                  return true;
               case 17:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.skipToQueueItem(var2.readLong());
                  var3.writeNoException();
                  return true;
               case 18:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.pause();
                  var3.writeNoException();
                  return true;
               case 19:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.stop();
                  var3.writeNoException();
                  return true;
               case 20:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.next();
                  var3.writeNoException();
                  return true;
               case 21:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.previous();
                  var3.writeNoException();
                  return true;
               case 22:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.fastForward();
                  var3.writeNoException();
                  return true;
               case 23:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.rewind();
                  var3.writeNoException();
                  return true;
               case 24:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.seekTo(var2.readLong());
                  var3.writeNoException();
                  return true;
               case 25:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  RatingCompat var48 = (RatingCompat)var19;
                  if (var2.readInt() != 0) {
                     var48 = (RatingCompat)RatingCompat.CREATOR.createFromParcel(var2);
                  }

                  this.rate(var48);
                  var3.writeNoException();
                  return true;
               case 26:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var58 = var2.readString();
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.sendCustomAction(var58, var9);
                  var3.writeNoException();
                  return true;
               case 27:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  MediaMetadataCompat var35 = this.getMetadata();
                  var3.writeNoException();
                  if (var35 != null) {
                     var3.writeInt(1);
                     var35.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 28:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  PlaybackStateCompat var34 = this.getPlaybackState();
                  var3.writeNoException();
                  if (var34 != null) {
                     var3.writeInt(1);
                     var34.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 29:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  List var33 = this.getQueue();
                  var3.writeNoException();
                  var3.writeTypedList(var33);
                  return true;
               case 30:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  CharSequence var32 = this.getQueueTitle();
                  var3.writeNoException();
                  if (var32 != null) {
                     var3.writeInt(1);
                     TextUtils.writeToParcel(var32, var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 31:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  Bundle var31 = this.getExtras();
                  var3.writeNoException();
                  if (var31 != null) {
                     var3.writeInt(1);
                     var31.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 32:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  var1 = this.getRatingType();
                  var3.writeNoException();
                  var3.writeInt(var1);
                  return true;
               case 33:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.prepare();
                  var3.writeNoException();
                  return true;
               case 34:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var57 = var2.readString();
                  var9 = (Bundle)var17;
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.prepareFromMediaId(var57, var9);
                  var3.writeNoException();
                  return true;
               case 35:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  String var56 = var2.readString();
                  var9 = (Bundle)var16;
                  if (var2.readInt() != 0) {
                     var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.prepareFromSearch(var56, var9);
                  var3.writeNoException();
                  return true;
               case 36:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  Uri var45;
                  if (var2.readInt() != 0) {
                     var45 = (Uri)Uri.CREATOR.createFromParcel(var2);
                  } else {
                     var45 = null;
                  }

                  Bundle var55 = (Bundle)var11;
                  if (var2.readInt() != 0) {
                     var55 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.prepareFromUri(var45, var55);
                  var3.writeNoException();
                  return true;
               case 37:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  var1 = this.getRepeatMode();
                  var3.writeNoException();
                  var3.writeInt(var1);
                  return true;
               case 38:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  byte var25 = this.isShuffleModeEnabledRemoved();
                  var3.writeNoException();
                  var3.writeInt(var25);
                  return true;
               case 39:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.setRepeatMode(var2.readInt());
                  var3.writeNoException();
                  return true;
               case 40:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  var5 = var6;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setShuffleModeEnabledRemoved(var5);
                  var3.writeNoException();
                  return true;
               case 41:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  MediaDescriptionCompat var44 = (MediaDescriptionCompat)var21;
                  if (var2.readInt() != 0) {
                     var44 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(var2);
                  }

                  this.addQueueItem(var44);
                  var3.writeNoException();
                  return true;
               case 42:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  MediaDescriptionCompat var43 = (MediaDescriptionCompat)var18;
                  if (var2.readInt() != 0) {
                     var43 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(var2);
                  }

                  this.addQueueItemAt(var43, var2.readInt());
                  var3.writeNoException();
                  return true;
               case 43:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  MediaDescriptionCompat var42 = (MediaDescriptionCompat)var22;
                  if (var2.readInt() != 0) {
                     var42 = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(var2);
                  }

                  this.removeQueueItem(var42);
                  var3.writeNoException();
                  return true;
               case 44:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.removeQueueItemAt(var2.readInt());
                  var3.writeNoException();
                  return true;
               case 45:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  byte var24 = this.isCaptioningEnabled();
                  var3.writeNoException();
                  var3.writeInt(var24);
                  return true;
               case 46:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setCaptioningEnabled(var5);
                  var3.writeNoException();
                  return true;
               case 47:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  var1 = this.getShuffleMode();
                  var3.writeNoException();
                  var3.writeInt(var1);
                  return true;
               case 48:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.setShuffleMode(var2.readInt());
                  var3.writeNoException();
                  return true;
               case 49:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  this.setPlaybackSpeed(var2.readFloat());
                  var3.writeNoException();
                  return true;
               case 50:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  Bundle var30 = this.getSessionInfo();
                  var3.writeNoException();
                  if (var30 != null) {
                     var3.writeInt(1);
                     var30.writeToParcel(var3, 1);
                  } else {
                     var3.writeInt(0);
                  }

                  return true;
               case 51:
                  var2.enforceInterface("android.support.v4.media.session.IMediaSession");
                  RatingCompat var41;
                  if (var2.readInt() != 0) {
                     var41 = (RatingCompat)RatingCompat.CREATOR.createFromParcel(var2);
                  } else {
                     var41 = null;
                  }

                  Bundle var54 = (Bundle)var13;
                  if (var2.readInt() != 0) {
                     var54 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                  }

                  this.rateWithExtras(var41, var54);
                  var3.writeNoException();
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("android.support.v4.media.session.IMediaSession");
            return true;
         }
      }

      private static class Proxy implements IMediaSession {
         public static IMediaSession sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void addQueueItem(MediaDescriptionCompat var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var1 != null) {
                     try {
                        var3.writeInt(1);
                        var1.writeToParcel(var3, 0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var35 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var36 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(41, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().addQueueItem(var1);
                        break label188;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var37 = false;
                     break label192;
                  }

                  try {
                     var2.readException();
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var38 = false;
                     break label192;
                  }

                  var2.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var34 = var10000;
               var2.recycle();
               var3.recycle();
               throw var34;
            }

            var2.recycle();
            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void addQueueItemAt(MediaDescriptionCompat var1, int var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var1 != null) {
                     try {
                        var3.writeInt(1);
                        var1.writeToParcel(var3, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     var3.writeInt(var2);
                     if (!this.mRemote.transact(42, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().addQueueItemAt(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var4.recycle();
               var3.recycle();
               throw var35;
            }

            var4.recycle();
            var3.recycle();
         }

         @Override
         public void adjustVolume(int var1, int var2, String var3) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            try {
               var5.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var5.writeInt(var1);
               var5.writeInt(var2);
               var5.writeString(var3);
               if (this.mRemote.transact(11, var5, var4, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().adjustVolume(var1, var2, var3);
            } finally {
               var4.recycle();
               var5.recycle();
            }
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         @Override
         public void fastForward() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(22, var1, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().fastForward();
            } finally {
               var2.recycle();
               var1.recycle();
            }
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public Bundle getExtras() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            Bundle var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(31, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getExtras();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         @Override
         public long getFlags() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            long var1;
            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(9, var3, var4, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return var4.readLong();
               }

               var1 = IMediaSession.Stub.getDefaultImpl().getFlags();
            } finally {
               var4.recycle();
               var3.recycle();
            }

            return var1;
         }

         public String getInterfaceDescriptor() {
            return "android.support.v4.media.session.IMediaSession";
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public PendingIntent getLaunchPendingIntent() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            PendingIntent var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(8, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getLaunchPendingIntent();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (PendingIntent)PendingIntent.CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public MediaMetadataCompat getMetadata() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            MediaMetadataCompat var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(27, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getMetadata();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (MediaMetadataCompat)MediaMetadataCompat.CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         @Override
         public String getPackageName() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(6, var2, var1, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  return var1.readString();
               }

               var3 = IMediaSession.Stub.getDefaultImpl().getPackageName();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public PlaybackStateCompat getPlaybackState() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            PlaybackStateCompat var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(28, var2, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getPlaybackState();
                        var5 = false;
                        break label48;
                     }

                     var3.readException();
                     if (var3.readInt() != 0) {
                        var7 = (PlaybackStateCompat)PlaybackStateCompat.CREATOR.createFromParcel(var3);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var3.recycle();
                        var2.recycle();
                     }
                  }

                  var7 = null;
               }

               var3.recycle();
               var2.recycle();
               return var7;
            }

            var3.recycle();
            var2.recycle();
            return var7;
         }

         @Override
         public List<MediaSessionCompat.QueueItem> getQueue() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            List var3;
            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(29, var2, var1, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  return var1.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR);
               }

               var3 = IMediaSession.Stub.getDefaultImpl().getQueue();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public CharSequence getQueueTitle() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            CharSequence var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(30, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getQueueTitle();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         @Override
         public int getRatingType() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            int var1;
            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(32, var3, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return var2.readInt();
               }

               var1 = IMediaSession.Stub.getDefaultImpl().getRatingType();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }

         @Override
         public int getRepeatMode() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            int var1;
            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(37, var3, var4, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return var4.readInt();
               }

               var1 = IMediaSession.Stub.getDefaultImpl().getRepeatMode();
            } finally {
               var4.recycle();
               var3.recycle();
            }

            return var1;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public Bundle getSessionInfo() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            Bundle var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(50, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getSessionInfo();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         @Override
         public int getShuffleMode() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            int var1;
            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(47, var3, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return var2.readInt();
               }

               var1 = IMediaSession.Stub.getDefaultImpl().getShuffleMode();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }

         @Override
         public String getTag() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(7, var2, var1, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  return var1.readString();
               }

               var3 = IMediaSession.Stub.getDefaultImpl().getTag();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public ParcelableVolumeInfo getVolumeAttributes() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();
            boolean var5 = false /* VF: Semaphore variable */;

            ParcelableVolumeInfo var7;
            label48: {
               label47: {
                  try {
                     var5 = true;
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     if (!this.mRemote.transact(10, var3, var2, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var7 = IMediaSession.Stub.getDefaultImpl().getVolumeAttributes();
                        var5 = false;
                        break label48;
                     }

                     var2.readException();
                     if (var2.readInt() != 0) {
                        var7 = (ParcelableVolumeInfo)ParcelableVolumeInfo.CREATOR.createFromParcel(var2);
                        var5 = false;
                        break label47;
                     }

                     var5 = false;
                  } finally {
                     if (var5) {
                        var2.recycle();
                        var3.recycle();
                     }
                  }

                  var7 = null;
               }

               var2.recycle();
               var3.recycle();
               return var7;
            }

            var2.recycle();
            var3.recycle();
            return var7;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean isCaptioningEnabled() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            boolean var18;
            label119: {
               Throwable var10000;
               label123: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var5 = this.mRemote;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label123;
                  }

                  var18 = false;

                  try {
                     if (!var5.transact(45, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var18 = IMediaSession.Stub.getDefaultImpl().isCaptioningEnabled();
                        break label119;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var20 = false;
                     break label123;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var21 = false;
                     break label123;
                  }

                  if (var1 != 0) {
                     var18 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var18;
               }

               Throwable var19 = var10000;
               var4.recycle();
               var3.recycle();
               throw var19;
            }

            var4.recycle();
            var3.recycle();
            return var18;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean isShuffleModeEnabledRemoved() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            boolean var18;
            label119: {
               Throwable var10000;
               label123: {
                  IBinder var5;
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var5 = this.mRemote;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label123;
                  }

                  var18 = false;

                  try {
                     if (!var5.transact(38, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var18 = IMediaSession.Stub.getDefaultImpl().isShuffleModeEnabledRemoved();
                        break label119;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var20 = false;
                     break label123;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var21 = false;
                     break label123;
                  }

                  if (var1 != 0) {
                     var18 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var18;
               }

               Throwable var19 = var10000;
               var3.recycle();
               var4.recycle();
               throw var19;
            }

            var3.recycle();
            var4.recycle();
            return var18;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean isTransportControlEnabled() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            boolean var18;
            label119: {
               Throwable var10000;
               label123: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var5 = this.mRemote;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label123;
                  }

                  var18 = false;

                  try {
                     if (!var5.transact(5, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var18 = IMediaSession.Stub.getDefaultImpl().isTransportControlEnabled();
                        break label119;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var20 = false;
                     break label123;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var21 = false;
                     break label123;
                  }

                  if (var1 != 0) {
                     var18 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var18;
               }

               Throwable var19 = var10000;
               var4.recycle();
               var3.recycle();
               throw var19;
            }

            var4.recycle();
            var3.recycle();
            return var18;
         }

         @Override
         public void next() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(20, var3, var1, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().next();
            } finally {
               var1.recycle();
               var3.recycle();
            }
         }

         @Override
         public void pause() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(18, var2, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().pause();
            } finally {
               var3.recycle();
               var2.recycle();
            }
         }

         @Override
         public void play() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(13, var1, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().play();
            } finally {
               var2.recycle();
               var1.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void playFromMediaId(String var1, Bundle var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var4.writeString(var1);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var2 != null) {
                     try {
                        var4.writeInt(1);
                        var2.writeToParcel(var4, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(14, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().playFromMediaId(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var3.recycle();
               var4.recycle();
               throw var35;
            }

            var3.recycle();
            var4.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void playFromSearch(String var1, Bundle var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var3.writeString(var1);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var2 != null) {
                     try {
                        var3.writeInt(1);
                        var2.writeToParcel(var3, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(15, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().playFromSearch(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var4.recycle();
               var3.recycle();
               throw var35;
            }

            var4.recycle();
            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void playFromUri(Uri var1, Bundle var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label284: {
               Throwable var10000;
               label288: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var10001 = false;
                     break label288;
                  }

                  if (var1 != null) {
                     try {
                        var4.writeInt(1);
                        var1.writeToParcel(var4, 0);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var62 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var63 = false;
                        break label288;
                     }
                  }

                  if (var2 != null) {
                     try {
                        var4.writeInt(1);
                        var2.writeToParcel(var4, 0);
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var64 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var55) {
                        var10000 = var55;
                        boolean var65 = false;
                        break label288;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(16, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().playFromUri(var1, var2);
                        break label284;
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var66 = false;
                     break label288;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var67 = false;
                     break label288;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var61 = var10000;
               var3.recycle();
               var4.recycle();
               throw var61;
            }

            var3.recycle();
            var4.recycle();
         }

         @Override
         public void prepare() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(33, var1, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().prepare();
            } finally {
               var2.recycle();
               var1.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void prepareFromMediaId(String var1, Bundle var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var4.writeString(var1);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var2 != null) {
                     try {
                        var4.writeInt(1);
                        var2.writeToParcel(var4, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(34, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().prepareFromMediaId(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var3.recycle();
               var4.recycle();
               throw var35;
            }

            var3.recycle();
            var4.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void prepareFromSearch(String var1, Bundle var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var4.writeString(var1);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var2 != null) {
                     try {
                        var4.writeInt(1);
                        var2.writeToParcel(var4, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(35, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().prepareFromSearch(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var3.recycle();
               var4.recycle();
               throw var35;
            }

            var3.recycle();
            var4.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void prepareFromUri(Uri var1, Bundle var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label284: {
               Throwable var10000;
               label288: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var10001 = false;
                     break label288;
                  }

                  if (var1 != null) {
                     try {
                        var4.writeInt(1);
                        var1.writeToParcel(var4, 0);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var62 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var63 = false;
                        break label288;
                     }
                  }

                  if (var2 != null) {
                     try {
                        var4.writeInt(1);
                        var2.writeToParcel(var4, 0);
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var64 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var55) {
                        var10000 = var55;
                        boolean var65 = false;
                        break label288;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(36, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().prepareFromUri(var1, var2);
                        break label284;
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var66 = false;
                     break label288;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var67 = false;
                     break label288;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var61 = var10000;
               var3.recycle();
               var4.recycle();
               throw var61;
            }

            var3.recycle();
            var4.recycle();
         }

         @Override
         public void previous() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(21, var3, var1, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().previous();
            } finally {
               var1.recycle();
               var3.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void rate(RatingCompat var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var1 != null) {
                     try {
                        var2.writeInt(1);
                        var1.writeToParcel(var2, 0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var35 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var2.writeInt(0);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var36 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(25, var2, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().rate(var1);
                        break label188;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var37 = false;
                     break label192;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var38 = false;
                     break label192;
                  }

                  var3.recycle();
                  var2.recycle();
                  return;
               }

               Throwable var34 = var10000;
               var3.recycle();
               var2.recycle();
               throw var34;
            }

            var3.recycle();
            var2.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void rateWithExtras(RatingCompat var1, Bundle var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label284: {
               Throwable var10000;
               label288: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var10001 = false;
                     break label288;
                  }

                  if (var1 != null) {
                     try {
                        var3.writeInt(1);
                        var1.writeToParcel(var3, 0);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var62 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var63 = false;
                        break label288;
                     }
                  }

                  if (var2 != null) {
                     try {
                        var3.writeInt(1);
                        var2.writeToParcel(var3, 0);
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var64 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var55) {
                        var10000 = var55;
                        boolean var65 = false;
                        break label288;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(51, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().rateWithExtras(var1, var2);
                        break label284;
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var66 = false;
                     break label288;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var67 = false;
                     break label288;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var61 = var10000;
               var4.recycle();
               var3.recycle();
               throw var61;
            }

            var4.recycle();
            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void registerCallbackListener(IMediaControllerCallback var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label153: {
               Throwable var10000;
               label157: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label157;
                  }

                  IBinder var2;
                  if (var1 != null) {
                     try {
                        var2 = var1.asBinder();
                     } catch (Throwable var22) {
                        var10000 = var22;
                        boolean var26 = false;
                        break label157;
                     }
                  } else {
                     var2 = null;
                  }

                  try {
                     var3.writeStrongBinder(var2);
                     if (!this.mRemote.transact(3, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().registerCallbackListener(var1);
                        break label153;
                     }
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var27 = false;
                     break label157;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var28 = false;
                     break label157;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var25 = var10000;
               var4.recycle();
               var3.recycle();
               throw var25;
            }

            var4.recycle();
            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void removeQueueItem(MediaDescriptionCompat var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var1 != null) {
                     try {
                        var2.writeInt(1);
                        var1.writeToParcel(var2, 0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var35 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var2.writeInt(0);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var36 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(43, var2, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().removeQueueItem(var1);
                        break label188;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var37 = false;
                     break label192;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var29) {
                     var10000 = var29;
                     boolean var38 = false;
                     break label192;
                  }

                  var3.recycle();
                  var2.recycle();
                  return;
               }

               Throwable var34 = var10000;
               var3.recycle();
               var2.recycle();
               throw var34;
            }

            var3.recycle();
            var2.recycle();
         }

         @Override
         public void removeQueueItemAt(int var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var2.writeInt(var1);
               if (this.mRemote.transact(44, var2, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().removeQueueItemAt(var1);
            } finally {
               var3.recycle();
               var2.recycle();
            }
         }

         @Override
         public void rewind() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(23, var1, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().rewind();
            } finally {
               var3.recycle();
               var1.recycle();
            }
         }

         @Override
         public void seekTo(long var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var4.writeLong(var1);
               if (this.mRemote.transact(24, var4, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().seekTo(var1);
            } finally {
               var3.recycle();
               var4.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void sendCommand(String var1, Bundle var2, MediaSessionCompat.ResultReceiverWrapper var3) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label284: {
               Throwable var10000;
               label288: {
                  try {
                     var5.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var5.writeString(var1);
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var10001 = false;
                     break label288;
                  }

                  if (var2 != null) {
                     try {
                        var5.writeInt(1);
                        var2.writeToParcel(var5, 0);
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var63 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var5.writeInt(0);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var64 = false;
                        break label288;
                     }
                  }

                  if (var3 != null) {
                     try {
                        var5.writeInt(1);
                        var3.writeToParcel(var5, 0);
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var65 = false;
                        break label288;
                     }
                  } else {
                     try {
                        var5.writeInt(0);
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var66 = false;
                        break label288;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(1, var5, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().sendCommand(var1, var2, var3);
                        break label284;
                     }
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var67 = false;
                     break label288;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var68 = false;
                     break label288;
                  }

                  var4.recycle();
                  var5.recycle();
                  return;
               }

               Throwable var62 = var10000;
               var4.recycle();
               var5.recycle();
               throw var62;
            }

            var4.recycle();
            var5.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void sendCustomAction(String var1, Bundle var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            label188: {
               Throwable var10000;
               label192: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                     var3.writeString(var1);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var10001 = false;
                     break label192;
                  }

                  if (var2 != null) {
                     try {
                        var3.writeInt(1);
                        var2.writeToParcel(var3, 0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var36 = false;
                        break label192;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var37 = false;
                        break label192;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(26, var3, var4, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().sendCustomAction(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var38 = false;
                     break label192;
                  }

                  try {
                     var4.readException();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break label192;
                  }

                  var4.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var35 = var10000;
               var4.recycle();
               var3.recycle();
               throw var35;
            }

            var4.recycle();
            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean sendMediaButton(KeyEvent var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            boolean var37;
            label203: {
               Throwable var10000;
               label207: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var10001 = false;
                     break label207;
                  }

                  var37 = true;
                  if (var1 != null) {
                     try {
                        var4.writeInt(1);
                        var1.writeToParcel(var4, 0);
                     } catch (Throwable var33) {
                        var10000 = var33;
                        boolean var38 = false;
                        break label207;
                     }
                  } else {
                     try {
                        var4.writeInt(0);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var39 = false;
                        break label207;
                     }
                  }

                  try {
                     if (!this.mRemote.transact(2, var4, var5, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        var37 = IMediaSession.Stub.getDefaultImpl().sendMediaButton(var1);
                        break label203;
                     }
                  } catch (Throwable var35) {
                     var10000 = var35;
                     boolean var40 = false;
                     break label207;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var41 = false;
                     break label207;
                  }

                  if (var2 == 0) {
                     var37 = false;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var37;
               }

               Throwable var36 = var10000;
               var5.recycle();
               var4.recycle();
               throw var36;
            }

            var5.recycle();
            var4.recycle();
            return var37;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void setCaptioningEnabled(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            label115: {
               Throwable var10000;
               label119: {
                  try {
                     var3.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label119;
                  }

                  byte var2;
                  if (var1) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  try {
                     var3.writeInt(var2);
                     if (!this.mRemote.transact(46, var3, var5, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().setCaptioningEnabled(var1);
                        break label115;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var18 = false;
                     break label119;
                  }

                  try {
                     var5.readException();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var19 = false;
                     break label119;
                  }

                  var5.recycle();
                  var3.recycle();
                  return;
               }

               Throwable var4 = var10000;
               var5.recycle();
               var3.recycle();
               throw var4;
            }

            var5.recycle();
            var3.recycle();
         }

         @Override
         public void setPlaybackSpeed(float var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var2.writeFloat(var1);
               if (this.mRemote.transact(49, var2, var4, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().setPlaybackSpeed(var1);
            } finally {
               var4.recycle();
               var2.recycle();
            }
         }

         @Override
         public void setRepeatMode(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var4.writeInt(var1);
               if (this.mRemote.transact(39, var4, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().setRepeatMode(var1);
            } finally {
               var3.recycle();
               var4.recycle();
            }
         }

         @Override
         public void setShuffleMode(int var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var2.writeInt(var1);
               if (this.mRemote.transact(48, var2, var4, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().setShuffleMode(var1);
            } finally {
               var4.recycle();
               var2.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void setShuffleModeEnabledRemoved(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label115: {
               Throwable var10000;
               label119: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label119;
                  }

                  byte var2;
                  if (var1) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  try {
                     var4.writeInt(var2);
                     if (!this.mRemote.transact(40, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().setShuffleModeEnabledRemoved(var1);
                        break label115;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var18 = false;
                     break label119;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var19 = false;
                     break label119;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var5 = var10000;
               var3.recycle();
               var4.recycle();
               throw var5;
            }

            var3.recycle();
            var4.recycle();
         }

         @Override
         public void setVolumeTo(int var1, int var2, String var3) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var4.writeInt(var1);
               var4.writeInt(var2);
               var4.writeString(var3);
               if (this.mRemote.transact(12, var4, var5, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var5.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().setVolumeTo(var1, var2, var3);
            } finally {
               var5.recycle();
               var4.recycle();
            }
         }

         @Override
         public void skipToQueueItem(long var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               var4.writeLong(var1);
               if (this.mRemote.transact(17, var4, var3, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().skipToQueueItem(var1);
            } finally {
               var3.recycle();
               var4.recycle();
            }
         }

         @Override
         public void stop() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var1.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
               if (this.mRemote.transact(19, var1, var2, 0) || IMediaSession.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               IMediaSession.Stub.getDefaultImpl().stop();
            } finally {
               var2.recycle();
               var1.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void unregisterCallbackListener(IMediaControllerCallback var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            label153: {
               Throwable var10000;
               label157: {
                  try {
                     var4.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label157;
                  }

                  IBinder var2;
                  if (var1 != null) {
                     try {
                        var2 = var1.asBinder();
                     } catch (Throwable var22) {
                        var10000 = var22;
                        boolean var26 = false;
                        break label157;
                     }
                  } else {
                     var2 = null;
                  }

                  try {
                     var4.writeStrongBinder(var2);
                     if (!this.mRemote.transact(4, var4, var3, 0) && IMediaSession.Stub.getDefaultImpl() != null) {
                        IMediaSession.Stub.getDefaultImpl().unregisterCallbackListener(var1);
                        break label153;
                     }
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var27 = false;
                     break label157;
                  }

                  try {
                     var3.readException();
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var28 = false;
                     break label157;
                  }

                  var3.recycle();
                  var4.recycle();
                  return;
               }

               Throwable var25 = var10000;
               var3.recycle();
               var4.recycle();
               throw var25;
            }

            var3.recycle();
            var4.recycle();
         }
      }
   }
}
