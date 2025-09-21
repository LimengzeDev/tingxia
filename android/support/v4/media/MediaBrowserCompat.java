package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public final class MediaBrowserCompat {
   public static final String CUSTOM_ACTION_DOWNLOAD = "android.support.v4.media.action.DOWNLOAD";
   public static final String CUSTOM_ACTION_REMOVE_DOWNLOADED_FILE = "android.support.v4.media.action.REMOVE_DOWNLOADED_FILE";
   static final boolean DEBUG = Log.isLoggable("MediaBrowserCompat", 3);
   public static final String EXTRA_DOWNLOAD_PROGRESS = "android.media.browse.extra.DOWNLOAD_PROGRESS";
   public static final String EXTRA_MEDIA_ID = "android.media.browse.extra.MEDIA_ID";
   public static final String EXTRA_PAGE = "android.media.browse.extra.PAGE";
   public static final String EXTRA_PAGE_SIZE = "android.media.browse.extra.PAGE_SIZE";
   static final String TAG = "MediaBrowserCompat";
   private final MediaBrowserCompat.MediaBrowserImpl mImpl;

   public MediaBrowserCompat(Context var1, ComponentName var2, MediaBrowserCompat.ConnectionCallback var3, Bundle var4) {
      if (VERSION.SDK_INT >= 26) {
         this.mImpl = new MediaBrowserCompat.MediaBrowserImplApi26(var1, var2, var3, var4);
      } else if (VERSION.SDK_INT >= 23) {
         this.mImpl = new MediaBrowserCompat.MediaBrowserImplApi23(var1, var2, var3, var4);
      } else if (VERSION.SDK_INT >= 21) {
         this.mImpl = new MediaBrowserCompat.MediaBrowserImplApi21(var1, var2, var3, var4);
      } else {
         this.mImpl = new MediaBrowserCompat.MediaBrowserImplBase(var1, var2, var3, var4);
      }
   }

   public void connect() {
      Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
      this.mImpl.connect();
   }

   public void disconnect() {
      this.mImpl.disconnect();
   }

   public Bundle getExtras() {
      return this.mImpl.getExtras();
   }

   public void getItem(String var1, MediaBrowserCompat.ItemCallback var2) {
      this.mImpl.getItem(var1, var2);
   }

   public Bundle getNotifyChildrenChangedOptions() {
      return this.mImpl.getNotifyChildrenChangedOptions();
   }

   public String getRoot() {
      return this.mImpl.getRoot();
   }

   public ComponentName getServiceComponent() {
      return this.mImpl.getServiceComponent();
   }

   public MediaSessionCompat.Token getSessionToken() {
      return this.mImpl.getSessionToken();
   }

   public boolean isConnected() {
      return this.mImpl.isConnected();
   }

   public void search(String var1, Bundle var2, MediaBrowserCompat.SearchCallback var3) {
      if (!TextUtils.isEmpty(var1)) {
         if (var3 != null) {
            this.mImpl.search(var1, var2, var3);
         } else {
            throw new IllegalArgumentException("callback cannot be null");
         }
      } else {
         throw new IllegalArgumentException("query cannot be empty");
      }
   }

   public void sendCustomAction(String var1, Bundle var2, MediaBrowserCompat.CustomActionCallback var3) {
      if (!TextUtils.isEmpty(var1)) {
         this.mImpl.sendCustomAction(var1, var2, var3);
      } else {
         throw new IllegalArgumentException("action cannot be empty");
      }
   }

   public void subscribe(String var1, Bundle var2, MediaBrowserCompat.SubscriptionCallback var3) {
      if (!TextUtils.isEmpty(var1)) {
         if (var3 != null) {
            if (var2 != null) {
               this.mImpl.subscribe(var1, var2, var3);
            } else {
               throw new IllegalArgumentException("options are null");
            }
         } else {
            throw new IllegalArgumentException("callback is null");
         }
      } else {
         throw new IllegalArgumentException("parentId is empty");
      }
   }

   public void subscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2) {
      if (!TextUtils.isEmpty(var1)) {
         if (var2 != null) {
            this.mImpl.subscribe(var1, null, var2);
         } else {
            throw new IllegalArgumentException("callback is null");
         }
      } else {
         throw new IllegalArgumentException("parentId is empty");
      }
   }

   public void unsubscribe(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.mImpl.unsubscribe(var1, null);
      } else {
         throw new IllegalArgumentException("parentId is empty");
      }
   }

   public void unsubscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2) {
      if (!TextUtils.isEmpty(var1)) {
         if (var2 != null) {
            this.mImpl.unsubscribe(var1, var2);
         } else {
            throw new IllegalArgumentException("callback is null");
         }
      } else {
         throw new IllegalArgumentException("parentId is empty");
      }
   }

   private static class Api21Impl {
      static MediaDescription getDescription(android.media.browse.MediaBrowser.MediaItem var0) {
         return var0.getDescription();
      }

      static int getFlags(android.media.browse.MediaBrowser.MediaItem var0) {
         return var0.getFlags();
      }
   }

   private static class CallbackHandler extends Handler {
      private final WeakReference<MediaBrowserCompat.MediaBrowserServiceCallbackImpl> mCallbackImplRef;
      private WeakReference<Messenger> mCallbacksMessengerRef;

      CallbackHandler(MediaBrowserCompat.MediaBrowserServiceCallbackImpl var1) {
         this.mCallbackImplRef = new WeakReference<>(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void handleMessage(Message var1) {
         WeakReference var3 = this.mCallbacksMessengerRef;
         if (var3 != null && var3.get() != null && this.mCallbackImplRef.get() != null) {
            Bundle var5 = var1.getData();
            MediaSessionCompat.ensureClassLoader(var5);
            MediaBrowserCompat.MediaBrowserServiceCallbackImpl var4 = this.mCallbackImplRef.get();
            Messenger var13 = this.mCallbacksMessengerRef.get();

            label50: {
               int var2;
               try {
                  var2 = var1.what;
               } catch (BadParcelableException var12) {
                  boolean var10001 = false;
                  break label50;
               }

               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        try {
                           StringBuilder var14 = new StringBuilder();
                           var14.append("Unhandled message: ");
                           var14.append(var1);
                           var14.append("\n  Client version: ");
                           var14.append(1);
                           var14.append("\n  Service version: ");
                           var14.append(var1.arg1);
                           Log.w("MediaBrowserCompat", var14.toString());
                           return;
                        } catch (BadParcelableException var8) {
                           boolean var16 = false;
                        }
                     } else {
                        try {
                           Bundle var6 = var5.getBundle("data_options");
                           MediaSessionCompat.ensureClassLoader(var6);
                           Bundle var7 = var5.getBundle("data_notify_children_changed_options");
                           MediaSessionCompat.ensureClassLoader(var7);
                           var4.onLoadChildren(var13, var5.getString("data_media_item_id"), var5.getParcelableArrayList("data_media_item_list"), var6, var7);
                           return;
                        } catch (BadParcelableException var9) {
                           boolean var17 = false;
                        }
                     }
                  } else {
                     try {
                        var4.onConnectionFailed(var13);
                        return;
                     } catch (BadParcelableException var10) {
                        boolean var18 = false;
                     }
                  }
               } else {
                  try {
                     Bundle var15 = var5.getBundle("data_root_hints");
                     MediaSessionCompat.ensureClassLoader(var15);
                     var4.onServiceConnected(
                        var13, var5.getString("data_media_item_id"), (MediaSessionCompat.Token)var5.getParcelable("data_media_session_token"), var15
                     );
                     return;
                  } catch (BadParcelableException var11) {
                     boolean var19 = false;
                  }
               }
            }

            Log.e("MediaBrowserCompat", "Could not unparcel the data.");
            if (var1.what == 1) {
               var4.onConnectionFailed(var13);
            }
         }
      }

      void setCallbacksMessenger(Messenger var1) {
         this.mCallbacksMessengerRef = new WeakReference<>(var1);
      }
   }

   public static class ConnectionCallback {
      final android.media.browse.MediaBrowser.ConnectionCallback mConnectionCallbackFwk;
      MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal mConnectionCallbackInternal;

      public ConnectionCallback() {
         if (VERSION.SDK_INT >= 21) {
            this.mConnectionCallbackFwk = new MediaBrowserCompat.ConnectionCallback.ConnectionCallbackApi21(this);
         } else {
            this.mConnectionCallbackFwk = null;
         }
      }

      public void onConnected() {
      }

      public void onConnectionFailed() {
      }

      public void onConnectionSuspended() {
      }

      void setInternalConnectionCallback(MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal var1) {
         this.mConnectionCallbackInternal = var1;
      }

      private class ConnectionCallbackApi21 extends android.media.browse.MediaBrowser.ConnectionCallback {
         final MediaBrowserCompat.ConnectionCallback this$0;

         ConnectionCallbackApi21(MediaBrowserCompat.ConnectionCallback var1) {
            this.this$0 = var1;
         }

         public void onConnected() {
            if (this.this$0.mConnectionCallbackInternal != null) {
               this.this$0.mConnectionCallbackInternal.onConnected();
            }

            this.this$0.onConnected();
         }

         public void onConnectionFailed() {
            if (this.this$0.mConnectionCallbackInternal != null) {
               this.this$0.mConnectionCallbackInternal.onConnectionFailed();
            }

            this.this$0.onConnectionFailed();
         }

         public void onConnectionSuspended() {
            if (this.this$0.mConnectionCallbackInternal != null) {
               this.this$0.mConnectionCallbackInternal.onConnectionSuspended();
            }

            this.this$0.onConnectionSuspended();
         }
      }

      interface ConnectionCallbackInternal {
         void onConnected();

         void onConnectionFailed();

         void onConnectionSuspended();
      }
   }

   public abstract static class CustomActionCallback {
      public void onError(String var1, Bundle var2, Bundle var3) {
      }

      public void onProgressUpdate(String var1, Bundle var2, Bundle var3) {
      }

      public void onResult(String var1, Bundle var2, Bundle var3) {
      }
   }

   private static class CustomActionResultReceiver extends ResultReceiver {
      private final String mAction;
      private final MediaBrowserCompat.CustomActionCallback mCallback;
      private final Bundle mExtras;

      CustomActionResultReceiver(String var1, Bundle var2, MediaBrowserCompat.CustomActionCallback var3, Handler var4) {
         super(var4);
         this.mAction = var1;
         this.mExtras = var2;
         this.mCallback = var3;
      }

      @Override
      protected void onReceiveResult(int var1, Bundle var2) {
         if (this.mCallback != null) {
            MediaSessionCompat.ensureClassLoader(var2);
            if (var1 != -1) {
               if (var1 != 0) {
                  if (var1 != 1) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Unknown result code: ");
                     var3.append(var1);
                     var3.append(" (extras=");
                     var3.append(this.mExtras);
                     var3.append(", resultData=");
                     var3.append(var2);
                     var3.append(")");
                     Log.w("MediaBrowserCompat", var3.toString());
                  } else {
                     this.mCallback.onProgressUpdate(this.mAction, this.mExtras, var2);
                  }
               } else {
                  this.mCallback.onResult(this.mAction, this.mExtras, var2);
               }
            } else {
               this.mCallback.onError(this.mAction, this.mExtras, var2);
            }
         }
      }
   }

   public abstract static class ItemCallback {
      final android.media.browse.MediaBrowser.ItemCallback mItemCallbackFwk;

      public ItemCallback() {
         if (VERSION.SDK_INT >= 23) {
            this.mItemCallbackFwk = new MediaBrowserCompat.ItemCallback.ItemCallbackApi23(this);
         } else {
            this.mItemCallbackFwk = null;
         }
      }

      public void onError(String var1) {
      }

      public void onItemLoaded(MediaBrowserCompat.MediaItem var1) {
      }

      private class ItemCallbackApi23 extends android.media.browse.MediaBrowser.ItemCallback {
         final MediaBrowserCompat.ItemCallback this$0;

         ItemCallbackApi23(MediaBrowserCompat.ItemCallback var1) {
            this.this$0 = var1;
         }

         public void onError(String var1) {
            this.this$0.onError(var1);
         }

         public void onItemLoaded(android.media.browse.MediaBrowser.MediaItem var1) {
            this.this$0.onItemLoaded(MediaBrowserCompat.MediaItem.fromMediaItem(var1));
         }
      }
   }

   private static class ItemReceiver extends ResultReceiver {
      private final MediaBrowserCompat.ItemCallback mCallback;
      private final String mMediaId;

      ItemReceiver(String var1, MediaBrowserCompat.ItemCallback var2, Handler var3) {
         super(var3);
         this.mMediaId = var1;
         this.mCallback = var2;
      }

      @Override
      protected void onReceiveResult(int var1, Bundle var2) {
         Bundle var3 = var2;
         if (var2 != null) {
            var3 = MediaSessionCompat.unparcelWithClassLoader(var2);
         }

         if (var1 == 0 && var3 != null && var3.containsKey("media_item")) {
            Parcelable var4 = var3.getParcelable("media_item");
            if (var4 != null && !(var4 instanceof MediaBrowserCompat.MediaItem)) {
               this.mCallback.onError(this.mMediaId);
            } else {
               this.mCallback.onItemLoaded((MediaBrowserCompat.MediaItem)var4);
            }
         } else {
            this.mCallback.onError(this.mMediaId);
         }
      }
   }

   interface MediaBrowserImpl {
      void connect();

      void disconnect();

      Bundle getExtras();

      void getItem(String var1, MediaBrowserCompat.ItemCallback var2);

      Bundle getNotifyChildrenChangedOptions();

      String getRoot();

      ComponentName getServiceComponent();

      MediaSessionCompat.Token getSessionToken();

      boolean isConnected();

      void search(String var1, Bundle var2, MediaBrowserCompat.SearchCallback var3);

      void sendCustomAction(String var1, Bundle var2, MediaBrowserCompat.CustomActionCallback var3);

      void subscribe(String var1, Bundle var2, MediaBrowserCompat.SubscriptionCallback var3);

      void unsubscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2);
   }

   static class MediaBrowserImplApi21
      implements MediaBrowserCompat.MediaBrowserImpl,
      MediaBrowserCompat.MediaBrowserServiceCallbackImpl,
      MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal {
      protected final MediaBrowser mBrowserFwk;
      protected Messenger mCallbacksMessenger;
      final Context mContext;
      protected final MediaBrowserCompat.CallbackHandler mHandler = new MediaBrowserCompat.CallbackHandler(this);
      private MediaSessionCompat.Token mMediaSessionToken;
      private Bundle mNotifyChildrenChangedOptions;
      protected final Bundle mRootHints;
      protected MediaBrowserCompat.ServiceBinderWrapper mServiceBinderWrapper;
      protected int mServiceVersion;
      private final ArrayMap<String, MediaBrowserCompat.Subscription> mSubscriptions = new ArrayMap<>();

      MediaBrowserImplApi21(Context var1, ComponentName var2, MediaBrowserCompat.ConnectionCallback var3, Bundle var4) {
         this.mContext = var1;
         Bundle var5 = new Bundle;
         if (var4 != null) {
            var5./* $VF: Unable to resugar constructor */<init>(var4);
         } else {
            var5./* $VF: Unable to resugar constructor */<init>();
         }

         this.mRootHints = var5;
         var5.putInt("extra_client_version", 1);
         var5.putInt("extra_calling_pid", Process.myPid());
         var3.setInternalConnectionCallback(this);
         this.mBrowserFwk = new MediaBrowser(var1, var2, var3.mConnectionCallbackFwk, var5);
      }

      @Override
      public void connect() {
         this.mBrowserFwk.connect();
      }

      @Override
      public void disconnect() {
         MediaBrowserCompat.ServiceBinderWrapper var1 = this.mServiceBinderWrapper;
         if (var1 != null) {
            Messenger var2 = this.mCallbacksMessenger;
            if (var2 != null) {
               try {
                  var1.unregisterCallbackMessenger(var2);
               } catch (RemoteException var3) {
                  Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
               }
            }
         }

         this.mBrowserFwk.disconnect();
      }

      @Override
      public Bundle getExtras() {
         return this.mBrowserFwk.getExtras();
      }

      @Override
      public void getItem(String var1, MediaBrowserCompat.ItemCallback var2) {
         if (!TextUtils.isEmpty(var1)) {
            if (var2 != null) {
               if (!this.mBrowserFwk.isConnected()) {
                  Log.i("MediaBrowserCompat", "Not connected, unable to retrieve the MediaItem.");
                  this.mHandler.post(new Runnable(this, var2, var1) {
                     final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                     final MediaBrowserCompat.ItemCallback val$cb;
                     final String val$mediaId;

                     {
                        this.this$0 = var1;
                        this.val$cb = var2;
                        this.val$mediaId = var3;
                     }

                     @Override
                     public void run() {
                        this.val$cb.onError(this.val$mediaId);
                     }
                  });
               } else if (this.mServiceBinderWrapper == null) {
                  this.mHandler.post(new Runnable(this, var2, var1) {
                     final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                     final MediaBrowserCompat.ItemCallback val$cb;
                     final String val$mediaId;

                     {
                        this.this$0 = var1;
                        this.val$cb = var2;
                        this.val$mediaId = var3;
                     }

                     @Override
                     public void run() {
                        this.val$cb.onError(this.val$mediaId);
                     }
                  });
               } else {
                  MediaBrowserCompat.ItemReceiver var3 = new MediaBrowserCompat.ItemReceiver(var1, var2, this.mHandler);

                  try {
                     this.mServiceBinderWrapper.getMediaItem(var1, var3, this.mCallbacksMessenger);
                  } catch (RemoteException var4) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Remote error getting media item: ");
                     var5.append(var1);
                     Log.i("MediaBrowserCompat", var5.toString());
                     this.mHandler.post(new Runnable(this, var2, var1) {
                        final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                        final MediaBrowserCompat.ItemCallback val$cb;
                        final String val$mediaId;

                        {
                           this.this$0 = var1;
                           this.val$cb = var2;
                           this.val$mediaId = var3;
                        }

                        @Override
                        public void run() {
                           this.val$cb.onError(this.val$mediaId);
                        }
                     });
                  }
               }
            } else {
               throw new IllegalArgumentException("cb is null");
            }
         } else {
            throw new IllegalArgumentException("mediaId is empty");
         }
      }

      @Override
      public Bundle getNotifyChildrenChangedOptions() {
         return this.mNotifyChildrenChangedOptions;
      }

      @Override
      public String getRoot() {
         return this.mBrowserFwk.getRoot();
      }

      @Override
      public ComponentName getServiceComponent() {
         return this.mBrowserFwk.getServiceComponent();
      }

      @Override
      public MediaSessionCompat.Token getSessionToken() {
         if (this.mMediaSessionToken == null) {
            this.mMediaSessionToken = MediaSessionCompat.Token.fromToken(this.mBrowserFwk.getSessionToken());
         }

         return this.mMediaSessionToken;
      }

      @Override
      public boolean isConnected() {
         return this.mBrowserFwk.isConnected();
      }

      @Override
      public void onConnected() {
         Bundle var1;
         try {
            var1 = this.mBrowserFwk.getExtras();
         } catch (IllegalStateException var4) {
            Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", var4);
            return;
         }

         if (var1 != null) {
            this.mServiceVersion = var1.getInt("extra_service_version", 0);
            IBinder var2 = BundleCompat.getBinder(var1, "extra_messenger");
            if (var2 != null) {
               this.mServiceBinderWrapper = new MediaBrowserCompat.ServiceBinderWrapper(var2, this.mRootHints);
               Messenger var6 = new Messenger(this.mHandler);
               this.mCallbacksMessenger = var6;
               this.mHandler.setCallbacksMessenger(var6);

               try {
                  this.mServiceBinderWrapper.registerCallbackMessenger(this.mContext, this.mCallbacksMessenger);
               } catch (RemoteException var3) {
                  Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
               }
            }

            IMediaSession var5 = IMediaSession.Stub.asInterface(BundleCompat.getBinder(var1, "extra_session_binder"));
            if (var5 != null) {
               this.mMediaSessionToken = MediaSessionCompat.Token.fromToken(this.mBrowserFwk.getSessionToken(), var5);
            }
         }
      }

      @Override
      public void onConnectionFailed() {
      }

      @Override
      public void onConnectionFailed(Messenger var1) {
      }

      @Override
      public void onConnectionSuspended() {
         this.mServiceBinderWrapper = null;
         this.mCallbacksMessenger = null;
         this.mMediaSessionToken = null;
         this.mHandler.setCallbacksMessenger(null);
      }

      @Override
      public void onLoadChildren(Messenger var1, String var2, List<MediaBrowserCompat.MediaItem> var3, Bundle var4, Bundle var5) {
         if (this.mCallbacksMessenger == var1) {
            MediaBrowserCompat.Subscription var6 = this.mSubscriptions.get(var2);
            if (var6 == null) {
               if (MediaBrowserCompat.DEBUG) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("onLoadChildren for id that isn't subscribed id=");
                  var8.append(var2);
                  Log.d("MediaBrowserCompat", var8.toString());
               }
            } else {
               MediaBrowserCompat.SubscriptionCallback var7 = var6.getCallback(var4);
               if (var7 != null) {
                  if (var4 == null) {
                     if (var3 == null) {
                        var7.onError(var2);
                     } else {
                        this.mNotifyChildrenChangedOptions = var5;
                        var7.onChildrenLoaded(var2, var3);
                        this.mNotifyChildrenChangedOptions = null;
                     }
                  } else if (var3 == null) {
                     var7.onError(var2, var4);
                  } else {
                     this.mNotifyChildrenChangedOptions = var5;
                     var7.onChildrenLoaded(var2, var3, var4);
                     this.mNotifyChildrenChangedOptions = null;
                  }
               }
            }
         }
      }

      @Override
      public void onServiceConnected(Messenger var1, String var2, MediaSessionCompat.Token var3, Bundle var4) {
      }

      @Override
      public void search(String var1, Bundle var2, MediaBrowserCompat.SearchCallback var3) {
         if (this.isConnected()) {
            if (this.mServiceBinderWrapper == null) {
               Log.i("MediaBrowserCompat", "The connected service doesn't support search.");
               this.mHandler.post(new Runnable(this, var3, var1, var2) {
                  final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                  final MediaBrowserCompat.SearchCallback val$callback;
                  final Bundle val$extras;
                  final String val$query;

                  {
                     this.this$0 = var1;
                     this.val$callback = var2;
                     this.val$query = var3;
                     this.val$extras = var4;
                  }

                  @Override
                  public void run() {
                     this.val$callback.onError(this.val$query, this.val$extras);
                  }
               });
            } else {
               MediaBrowserCompat.SearchResultReceiver var4 = new MediaBrowserCompat.SearchResultReceiver(var1, var2, var3, this.mHandler);

               try {
                  this.mServiceBinderWrapper.search(var1, var2, var4, this.mCallbacksMessenger);
               } catch (RemoteException var6) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Remote error searching items with query: ");
                  var5.append(var1);
                  Log.i("MediaBrowserCompat", var5.toString(), var6);
                  this.mHandler.post(new Runnable(this, var3, var1, var2) {
                     final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                     final MediaBrowserCompat.SearchCallback val$callback;
                     final Bundle val$extras;
                     final String val$query;

                     {
                        this.this$0 = var1;
                        this.val$callback = var2;
                        this.val$query = var3;
                        this.val$extras = var4;
                     }

                     @Override
                     public void run() {
                        this.val$callback.onError(this.val$query, this.val$extras);
                     }
                  });
               }
            }
         } else {
            throw new IllegalStateException("search() called while not connected");
         }
      }

      @Override
      public void sendCustomAction(String var1, Bundle var2, MediaBrowserCompat.CustomActionCallback var3) {
         if (!this.isConnected()) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Cannot send a custom action (");
            var7.append(var1);
            var7.append(") with extras ");
            var7.append(var2);
            var7.append(" because the browser is not connected to the service.");
            throw new IllegalStateException(var7.toString());
         } else {
            if (this.mServiceBinderWrapper == null) {
               Log.i("MediaBrowserCompat", "The connected service doesn't support sendCustomAction.");
               if (var3 != null) {
                  this.mHandler.post(new Runnable(this, var3, var1, var2) {
                     final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                     final String val$action;
                     final MediaBrowserCompat.CustomActionCallback val$callback;
                     final Bundle val$extras;

                     {
                        this.this$0 = var1;
                        this.val$callback = var2;
                        this.val$action = var3;
                        this.val$extras = var4;
                     }

                     @Override
                     public void run() {
                        this.val$callback.onError(this.val$action, this.val$extras, null);
                     }
                  });
               }
            }

            MediaBrowserCompat.CustomActionResultReceiver var4 = new MediaBrowserCompat.CustomActionResultReceiver(var1, var2, var3, this.mHandler);

            try {
               this.mServiceBinderWrapper.sendCustomAction(var1, var2, var4, this.mCallbacksMessenger);
            } catch (RemoteException var6) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Remote error sending a custom action: action=");
               var5.append(var1);
               var5.append(", extras=");
               var5.append(var2);
               Log.i("MediaBrowserCompat", var5.toString(), var6);
               if (var3 != null) {
                  this.mHandler.post(new Runnable(this, var3, var1, var2) {
                     final MediaBrowserCompat.MediaBrowserImplApi21 this$0;
                     final String val$action;
                     final MediaBrowserCompat.CustomActionCallback val$callback;
                     final Bundle val$extras;

                     {
                        this.this$0 = var1;
                        this.val$callback = var2;
                        this.val$action = var3;
                        this.val$extras = var4;
                     }

                     @Override
                     public void run() {
                        this.val$callback.onError(this.val$action, this.val$extras, null);
                     }
                  });
               }
            }
         }
      }

      @Override
      public void subscribe(String var1, Bundle var2, MediaBrowserCompat.SubscriptionCallback var3) {
         MediaBrowserCompat.Subscription var5 = this.mSubscriptions.get(var1);
         MediaBrowserCompat.Subscription var4 = var5;
         if (var5 == null) {
            var4 = new MediaBrowserCompat.Subscription();
            this.mSubscriptions.put(var1, var4);
         }

         var3.setSubscription(var4);
         if (var2 == null) {
            var2 = null;
         } else {
            var2 = new Bundle(var2);
         }

         var4.putCallback(var2, var3);
         MediaBrowserCompat.ServiceBinderWrapper var9 = this.mServiceBinderWrapper;
         if (var9 == null) {
            this.mBrowserFwk.subscribe(var1, var3.mSubscriptionCallbackFwk);
         } else {
            try {
               var9.addSubscription(var1, var3.mToken, var2, this.mCallbacksMessenger);
            } catch (RemoteException var6) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Remote error subscribing media item: ");
               var8.append(var1);
               Log.i("MediaBrowserCompat", var8.toString());
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void unsubscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2) {
         MediaBrowserCompat.Subscription var4 = this.mSubscriptions.get(var1);
         if (var4 != null) {
            MediaBrowserCompat.ServiceBinderWrapper var5 = this.mServiceBinderWrapper;
            if (var5 == null) {
               if (var2 == null) {
                  this.mBrowserFwk.unsubscribe(var1);
               } else {
                  List var6 = var4.getCallbacks();
                  List var11 = var4.getOptionsList();

                  for (int var3 = var6.size() - 1; var3 >= 0; var3--) {
                     if (var6.get(var3) == var2) {
                        var6.remove(var3);
                        var11.remove(var3);
                     }
                  }

                  if (var6.size() == 0) {
                     this.mBrowserFwk.unsubscribe(var1);
                  }
               }
            } else {
               label68: {
                  if (var2 == null) {
                     try {
                        var5.removeSubscription(var1, null, this.mCallbacksMessenger);
                        break label68;
                     } catch (RemoteException var7) {
                        boolean var10001 = false;
                     }
                  } else {
                     label66: {
                        int var10;
                        List var14;
                        try {
                           var14 = var4.getCallbacks();
                           var12 = var4.getOptionsList();
                           var10 = var14.size() - 1;
                        } catch (RemoteException var9) {
                           boolean var15 = false;
                           break label66;
                        }

                        while (true) {
                           if (var10 < 0) {
                              break label68;
                           }

                           try {
                              if (var14.get(var10) == var2) {
                                 this.mServiceBinderWrapper.removeSubscription(var1, var2.mToken, this.mCallbacksMessenger);
                                 var14.remove(var10);
                                 var12.remove(var10);
                              }
                           } catch (RemoteException var8) {
                              boolean var16 = false;
                              break;
                           }

                           var10--;
                        }
                     }
                  }

                  StringBuilder var13 = new StringBuilder();
                  var13.append("removeSubscription failed with RemoteException parentId=");
                  var13.append(var1);
                  Log.d("MediaBrowserCompat", var13.toString());
               }
            }

            if (var4.isEmpty() || var2 == null) {
               this.mSubscriptions.remove(var1);
            }
         }
      }
   }

   static class MediaBrowserImplApi23 extends MediaBrowserCompat.MediaBrowserImplApi21 {
      MediaBrowserImplApi23(Context var1, ComponentName var2, MediaBrowserCompat.ConnectionCallback var3, Bundle var4) {
         super(var1, var2, var3, var4);
      }

      @Override
      public void getItem(String var1, MediaBrowserCompat.ItemCallback var2) {
         if (this.mServiceBinderWrapper == null) {
            this.mBrowserFwk.getItem(var1, var2.mItemCallbackFwk);
         } else {
            super.getItem(var1, var2);
         }
      }
   }

   static class MediaBrowserImplApi26 extends MediaBrowserCompat.MediaBrowserImplApi23 {
      MediaBrowserImplApi26(Context var1, ComponentName var2, MediaBrowserCompat.ConnectionCallback var3, Bundle var4) {
         super(var1, var2, var3, var4);
      }

      @Override
      public void subscribe(String var1, Bundle var2, MediaBrowserCompat.SubscriptionCallback var3) {
         if (this.mServiceBinderWrapper != null && this.mServiceVersion >= 2) {
            super.subscribe(var1, var2, var3);
         } else if (var2 == null) {
            this.mBrowserFwk.subscribe(var1, var3.mSubscriptionCallbackFwk);
         } else {
            this.mBrowserFwk.subscribe(var1, var2, var3.mSubscriptionCallbackFwk);
         }
      }

      @Override
      public void unsubscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2) {
         if (this.mServiceBinderWrapper != null && this.mServiceVersion >= 2) {
            super.unsubscribe(var1, var2);
         } else if (var2 == null) {
            this.mBrowserFwk.unsubscribe(var1);
         } else {
            this.mBrowserFwk.unsubscribe(var1, var2.mSubscriptionCallbackFwk);
         }
      }
   }

   static class MediaBrowserImplBase implements MediaBrowserCompat.MediaBrowserImpl, MediaBrowserCompat.MediaBrowserServiceCallbackImpl {
      static final int CONNECT_STATE_CONNECTED = 3;
      static final int CONNECT_STATE_CONNECTING = 2;
      static final int CONNECT_STATE_DISCONNECTED = 1;
      static final int CONNECT_STATE_DISCONNECTING = 0;
      static final int CONNECT_STATE_SUSPENDED = 4;
      final MediaBrowserCompat.ConnectionCallback mCallback;
      Messenger mCallbacksMessenger;
      final Context mContext;
      private Bundle mExtras;
      final MediaBrowserCompat.CallbackHandler mHandler = new MediaBrowserCompat.CallbackHandler(this);
      private MediaSessionCompat.Token mMediaSessionToken;
      private Bundle mNotifyChildrenChangedOptions;
      final Bundle mRootHints;
      private String mRootId;
      MediaBrowserCompat.ServiceBinderWrapper mServiceBinderWrapper;
      final ComponentName mServiceComponent;
      MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection mServiceConnection;
      int mState;
      private final ArrayMap<String, MediaBrowserCompat.Subscription> mSubscriptions = new ArrayMap<>();

      public MediaBrowserImplBase(Context var1, ComponentName var2, MediaBrowserCompat.ConnectionCallback var3, Bundle var4) {
         this.mState = 1;
         if (var1 != null) {
            if (var2 != null) {
               if (var3 != null) {
                  this.mContext = var1;
                  this.mServiceComponent = var2;
                  this.mCallback = var3;
                  Bundle var5;
                  if (var4 == null) {
                     var5 = null;
                  } else {
                     var5 = new Bundle(var4);
                  }

                  this.mRootHints = var5;
               } else {
                  throw new IllegalArgumentException("connection callback must not be null");
               }
            } else {
               throw new IllegalArgumentException("service component must not be null");
            }
         } else {
            throw new IllegalArgumentException("context must not be null");
         }
      }

      private static String getStateLabel(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("UNKNOWN/");
                        var1.append(var0);
                        return var1.toString();
                     } else {
                        return "CONNECT_STATE_SUSPENDED";
                     }
                  } else {
                     return "CONNECT_STATE_CONNECTED";
                  }
               } else {
                  return "CONNECT_STATE_CONNECTING";
               }
            } else {
               return "CONNECT_STATE_DISCONNECTED";
            }
         } else {
            return "CONNECT_STATE_DISCONNECTING";
         }
      }

      private boolean isCurrent(Messenger var1, String var2) {
         if (this.mCallbacksMessenger == var1) {
            int var3 = this.mState;
            if (var3 != 0 && var3 != 1) {
               return true;
            }
         }

         int var5 = this.mState;
         if (var5 != 0 && var5 != 1) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var2);
            var4.append(" for ");
            var4.append(this.mServiceComponent);
            var4.append(" with mCallbacksMessenger=");
            var4.append(this.mCallbacksMessenger);
            var4.append(" this=");
            var4.append(this);
            Log.i("MediaBrowserCompat", var4.toString());
         }

         return false;
      }

      @Override
      public void connect() {
         int var1 = this.mState;
         if (var1 != 0 && var1 != 1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("connect() called while neigther disconnecting nor disconnected (state=");
            var2.append(getStateLabel(this.mState));
            var2.append(")");
            throw new IllegalStateException(var2.toString());
         } else {
            this.mState = 2;
            this.mHandler.post(new Runnable(this) {
               final MediaBrowserCompat.MediaBrowserImplBase this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  if (this.this$0.mState != 0) {
                     this.this$0.mState = 2;
                     if (MediaBrowserCompat.DEBUG && this.this$0.mServiceConnection != null) {
                        StringBuilder var9 = new StringBuilder();
                        var9.append("mServiceConnection should be null. Instead it is ");
                        var9.append(this.this$0.mServiceConnection);
                        throw new RuntimeException(var9.toString());
                     } else if (this.this$0.mServiceBinderWrapper == null) {
                        if (this.this$0.mCallbacksMessenger == null) {
                           Intent var4 = new Intent("android.media.browse.MediaBrowserService");
                           var4.setComponent(this.this$0.mServiceComponent);
                           MediaBrowserCompat.MediaBrowserImplBase var7 = this.this$0;
                           var7.mServiceConnection = var7.new MediaServiceConnection(var7);
                           boolean var2 = false;

                           boolean var1;
                           try {
                              var1 = this.this$0.mContext.bindService(var4, this.this$0.mServiceConnection, 1);
                           } catch (Exception var5) {
                              StringBuilder var8 = new StringBuilder();
                              var8.append("Failed binding to service ");
                              var8.append(this.this$0.mServiceComponent);
                              Log.e("MediaBrowserCompat", var8.toString());
                              var1 = var2;
                           }

                           if (!var1) {
                              this.this$0.forceCloseConnection();
                              this.this$0.mCallback.onConnectionFailed();
                           }

                           if (MediaBrowserCompat.DEBUG) {
                              Log.d("MediaBrowserCompat", "connect...");
                              this.this$0.dump();
                           }
                        } else {
                           StringBuilder var6 = new StringBuilder();
                           var6.append("mCallbacksMessenger should be null. Instead it is ");
                           var6.append(this.this$0.mCallbacksMessenger);
                           throw new RuntimeException(var6.toString());
                        }
                     } else {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("mServiceBinderWrapper should be null. Instead it is ");
                        var3.append(this.this$0.mServiceBinderWrapper);
                        throw new RuntimeException(var3.toString());
                     }
                  }
               }
            });
         }
      }

      @Override
      public void disconnect() {
         this.mState = 0;
         this.mHandler.post(new Runnable(this) {
            final MediaBrowserCompat.MediaBrowserImplBase this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               if (this.this$0.mCallbacksMessenger != null) {
                  try {
                     this.this$0.mServiceBinderWrapper.disconnect(this.this$0.mCallbacksMessenger);
                  } catch (RemoteException var3) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("RemoteException during connect for ");
                     var2.append(this.this$0.mServiceComponent);
                     Log.w("MediaBrowserCompat", var2.toString());
                  }
               }

               int var1 = this.this$0.mState;
               this.this$0.forceCloseConnection();
               if (var1 != 0) {
                  this.this$0.mState = var1;
               }

               if (MediaBrowserCompat.DEBUG) {
                  Log.d("MediaBrowserCompat", "disconnect...");
                  this.this$0.dump();
               }
            }
         });
      }

      void dump() {
         Log.d("MediaBrowserCompat", "MediaBrowserCompat...");
         StringBuilder var1 = new StringBuilder();
         var1.append("  mServiceComponent=");
         var1.append(this.mServiceComponent);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mCallback=");
         var1.append(this.mCallback);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mRootHints=");
         var1.append(this.mRootHints);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mState=");
         var1.append(getStateLabel(this.mState));
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mServiceConnection=");
         var1.append(this.mServiceConnection);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mServiceBinderWrapper=");
         var1.append(this.mServiceBinderWrapper);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mCallbacksMessenger=");
         var1.append(this.mCallbacksMessenger);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mRootId=");
         var1.append(this.mRootId);
         Log.d("MediaBrowserCompat", var1.toString());
         var1 = new StringBuilder();
         var1.append("  mMediaSessionToken=");
         var1.append(this.mMediaSessionToken);
         Log.d("MediaBrowserCompat", var1.toString());
      }

      void forceCloseConnection() {
         MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection var1 = this.mServiceConnection;
         if (var1 != null) {
            this.mContext.unbindService(var1);
         }

         this.mState = 1;
         this.mServiceConnection = null;
         this.mServiceBinderWrapper = null;
         this.mCallbacksMessenger = null;
         this.mHandler.setCallbacksMessenger(null);
         this.mRootId = null;
         this.mMediaSessionToken = null;
      }

      @Override
      public Bundle getExtras() {
         if (this.isConnected()) {
            return this.mExtras;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("getExtras() called while not connected (state=");
            var1.append(getStateLabel(this.mState));
            var1.append(")");
            throw new IllegalStateException(var1.toString());
         }
      }

      @Override
      public void getItem(String var1, MediaBrowserCompat.ItemCallback var2) {
         if (!TextUtils.isEmpty(var1)) {
            if (var2 != null) {
               if (!this.isConnected()) {
                  Log.i("MediaBrowserCompat", "Not connected, unable to retrieve the MediaItem.");
                  this.mHandler.post(new Runnable(this, var2, var1) {
                     final MediaBrowserCompat.MediaBrowserImplBase this$0;
                     final MediaBrowserCompat.ItemCallback val$cb;
                     final String val$mediaId;

                     {
                        this.this$0 = var1;
                        this.val$cb = var2;
                        this.val$mediaId = var3;
                     }

                     @Override
                     public void run() {
                        this.val$cb.onError(this.val$mediaId);
                     }
                  });
               } else {
                  MediaBrowserCompat.ItemReceiver var3 = new MediaBrowserCompat.ItemReceiver(var1, var2, this.mHandler);

                  try {
                     this.mServiceBinderWrapper.getMediaItem(var1, var3, this.mCallbacksMessenger);
                  } catch (RemoteException var4) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Remote error getting media item: ");
                     var5.append(var1);
                     Log.i("MediaBrowserCompat", var5.toString());
                     this.mHandler.post(new Runnable(this, var2, var1) {
                        final MediaBrowserCompat.MediaBrowserImplBase this$0;
                        final MediaBrowserCompat.ItemCallback val$cb;
                        final String val$mediaId;

                        {
                           this.this$0 = var1;
                           this.val$cb = var2;
                           this.val$mediaId = var3;
                        }

                        @Override
                        public void run() {
                           this.val$cb.onError(this.val$mediaId);
                        }
                     });
                  }
               }
            } else {
               throw new IllegalArgumentException("cb is null");
            }
         } else {
            throw new IllegalArgumentException("mediaId is empty");
         }
      }

      @Override
      public Bundle getNotifyChildrenChangedOptions() {
         return this.mNotifyChildrenChangedOptions;
      }

      @Override
      public String getRoot() {
         if (this.isConnected()) {
            return this.mRootId;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("getRoot() called while not connected(state=");
            var1.append(getStateLabel(this.mState));
            var1.append(")");
            throw new IllegalStateException(var1.toString());
         }
      }

      @Override
      public ComponentName getServiceComponent() {
         if (this.isConnected()) {
            return this.mServiceComponent;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("getServiceComponent() called while not connected (state=");
            var1.append(this.mState);
            var1.append(")");
            throw new IllegalStateException(var1.toString());
         }
      }

      @Override
      public MediaSessionCompat.Token getSessionToken() {
         if (this.isConnected()) {
            return this.mMediaSessionToken;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("getSessionToken() called while not connected(state=");
            var1.append(this.mState);
            var1.append(")");
            throw new IllegalStateException(var1.toString());
         }
      }

      @Override
      public boolean isConnected() {
         boolean var1;
         if (this.mState == 3) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public void onConnectionFailed(Messenger var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("onConnectFailed for ");
         var2.append(this.mServiceComponent);
         Log.e("MediaBrowserCompat", var2.toString());
         if (this.isCurrent(var1, "onConnectFailed")) {
            if (this.mState != 2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("onConnect from service while mState=");
               var3.append(getStateLabel(this.mState));
               var3.append("... ignoring");
               Log.w("MediaBrowserCompat", var3.toString());
            } else {
               this.forceCloseConnection();
               this.mCallback.onConnectionFailed();
            }
         }
      }

      @Override
      public void onLoadChildren(Messenger var1, String var2, List<MediaBrowserCompat.MediaItem> var3, Bundle var4, Bundle var5) {
         if (this.isCurrent(var1, "onLoadChildren")) {
            if (MediaBrowserCompat.DEBUG) {
               StringBuilder var6 = new StringBuilder();
               var6.append("onLoadChildren for ");
               var6.append(this.mServiceComponent);
               var6.append(" id=");
               var6.append(var2);
               Log.d("MediaBrowserCompat", var6.toString());
            }

            MediaBrowserCompat.Subscription var7 = this.mSubscriptions.get(var2);
            if (var7 == null) {
               if (MediaBrowserCompat.DEBUG) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("onLoadChildren for id that isn't subscribed id=");
                  var9.append(var2);
                  Log.d("MediaBrowserCompat", var9.toString());
               }
            } else {
               MediaBrowserCompat.SubscriptionCallback var8 = var7.getCallback(var4);
               if (var8 != null) {
                  if (var4 == null) {
                     if (var3 == null) {
                        var8.onError(var2);
                     } else {
                        this.mNotifyChildrenChangedOptions = var5;
                        var8.onChildrenLoaded(var2, var3);
                        this.mNotifyChildrenChangedOptions = null;
                     }
                  } else if (var3 == null) {
                     var8.onError(var2, var4);
                  } else {
                     this.mNotifyChildrenChangedOptions = var5;
                     var8.onChildrenLoaded(var2, var3, var4);
                     this.mNotifyChildrenChangedOptions = null;
                  }
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void onServiceConnected(Messenger var1, String var2, MediaSessionCompat.Token var3, Bundle var4) {
         if (this.isCurrent(var1, "onConnect")) {
            if (this.mState != 2) {
               StringBuilder var10 = new StringBuilder();
               var10.append("onConnect from service while mState=");
               var10.append(getStateLabel(this.mState));
               var10.append("... ignoring");
               Log.w("MediaBrowserCompat", var10.toString());
            } else {
               this.mRootId = var2;
               this.mMediaSessionToken = var3;
               this.mExtras = var4;
               this.mState = 3;
               if (MediaBrowserCompat.DEBUG) {
                  Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                  this.dump();
               }

               this.mCallback.onConnected();

               label43: {
                  try {
                     var9 = this.mSubscriptions.entrySet().iterator();
                  } catch (RemoteException var8) {
                     boolean var10001 = false;
                     break label43;
                  }

                  label40:
                  while (true) {
                     try {
                        if (!var9.hasNext()) {
                           return;
                        }

                        Entry var12 = (Entry)var9.next();
                        var2 = (String)var12.getKey();
                        MediaBrowserCompat.Subscription var14 = (MediaBrowserCompat.Subscription)var12.getValue();
                        var13 = var14.getCallbacks();
                        var15 = var14.getOptionsList();
                     } catch (RemoteException var7) {
                        boolean var16 = false;
                        break;
                     }

                     int var5 = 0;

                     while (true) {
                        try {
                           if (var5 >= var13.size()) {
                              break;
                           }

                           this.mServiceBinderWrapper
                              .addSubscription(
                                 var2, ((MediaBrowserCompat.SubscriptionCallback)var13.get(var5)).mToken, (Bundle)var15.get(var5), this.mCallbacksMessenger
                              );
                        } catch (RemoteException var6) {
                           boolean var17 = false;
                           break label40;
                        }

                        var5++;
                     }
                  }
               }

               Log.d("MediaBrowserCompat", "addSubscription failed with RemoteException.");
            }
         }
      }

      @Override
      public void search(String var1, Bundle var2, MediaBrowserCompat.SearchCallback var3) {
         if (this.isConnected()) {
            MediaBrowserCompat.SearchResultReceiver var4 = new MediaBrowserCompat.SearchResultReceiver(var1, var2, var3, this.mHandler);

            try {
               this.mServiceBinderWrapper.search(var1, var2, var4, this.mCallbacksMessenger);
            } catch (RemoteException var6) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Remote error searching items with query: ");
               var5.append(var1);
               Log.i("MediaBrowserCompat", var5.toString(), var6);
               this.mHandler.post(new Runnable(this, var3, var1, var2) {
                  final MediaBrowserCompat.MediaBrowserImplBase this$0;
                  final MediaBrowserCompat.SearchCallback val$callback;
                  final Bundle val$extras;
                  final String val$query;

                  {
                     this.this$0 = var1;
                     this.val$callback = var2;
                     this.val$query = var3;
                     this.val$extras = var4;
                  }

                  @Override
                  public void run() {
                     this.val$callback.onError(this.val$query, this.val$extras);
                  }
               });
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("search() called while not connected (state=");
            var7.append(getStateLabel(this.mState));
            var7.append(")");
            throw new IllegalStateException(var7.toString());
         }
      }

      @Override
      public void sendCustomAction(String var1, Bundle var2, MediaBrowserCompat.CustomActionCallback var3) {
         if (this.isConnected()) {
            MediaBrowserCompat.CustomActionResultReceiver var4 = new MediaBrowserCompat.CustomActionResultReceiver(var1, var2, var3, this.mHandler);

            try {
               this.mServiceBinderWrapper.sendCustomAction(var1, var2, var4, this.mCallbacksMessenger);
            } catch (RemoteException var6) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Remote error sending a custom action: action=");
               var8.append(var1);
               var8.append(", extras=");
               var8.append(var2);
               Log.i("MediaBrowserCompat", var8.toString(), var6);
               if (var3 != null) {
                  this.mHandler.post(new Runnable(this, var3, var1, var2) {
                     final MediaBrowserCompat.MediaBrowserImplBase this$0;
                     final String val$action;
                     final MediaBrowserCompat.CustomActionCallback val$callback;
                     final Bundle val$extras;

                     {
                        this.this$0 = var1;
                        this.val$callback = var2;
                        this.val$action = var3;
                        this.val$extras = var4;
                     }

                     @Override
                     public void run() {
                        this.val$callback.onError(this.val$action, this.val$extras, null);
                     }
                  });
               }
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Cannot send a custom action (");
            var7.append(var1);
            var7.append(") with extras ");
            var7.append(var2);
            var7.append(" because the browser is not connected to the service.");
            throw new IllegalStateException(var7.toString());
         }
      }

      @Override
      public void subscribe(String var1, Bundle var2, MediaBrowserCompat.SubscriptionCallback var3) {
         MediaBrowserCompat.Subscription var5 = this.mSubscriptions.get(var1);
         MediaBrowserCompat.Subscription var4 = var5;
         if (var5 == null) {
            var4 = new MediaBrowserCompat.Subscription();
            this.mSubscriptions.put(var1, var4);
         }

         if (var2 == null) {
            var2 = null;
         } else {
            var2 = new Bundle(var2);
         }

         var4.putCallback(var2, var3);
         if (this.isConnected()) {
            try {
               this.mServiceBinderWrapper.addSubscription(var1, var3.mToken, var2, this.mCallbacksMessenger);
            } catch (RemoteException var6) {
               StringBuilder var8 = new StringBuilder();
               var8.append("addSubscription failed with RemoteException parentId=");
               var8.append(var1);
               Log.d("MediaBrowserCompat", var8.toString());
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void unsubscribe(String var1, MediaBrowserCompat.SubscriptionCallback var2) {
         MediaBrowserCompat.Subscription var4 = this.mSubscriptions.get(var1);
         if (var4 != null) {
            label59: {
               if (var2 == null) {
                  try {
                     if (this.isConnected()) {
                        this.mServiceBinderWrapper.removeSubscription(var1, null, this.mCallbacksMessenger);
                     }
                     break label59;
                  } catch (RemoteException var7) {
                     boolean var10001 = false;
                  }
               } else {
                  label57: {
                     int var3;
                     List var5;
                     List var6;
                     try {
                        var6 = var4.getCallbacks();
                        var5 = var4.getOptionsList();
                        var3 = var6.size() - 1;
                     } catch (RemoteException var10) {
                        boolean var12 = false;
                        break label57;
                     }

                     while (true) {
                        if (var3 < 0) {
                           break label59;
                        }

                        label51: {
                           try {
                              if (var6.get(var3) != var2) {
                                 break label51;
                              }

                              if (this.isConnected()) {
                                 this.mServiceBinderWrapper.removeSubscription(var1, var2.mToken, this.mCallbacksMessenger);
                              }
                           } catch (RemoteException var9) {
                              boolean var13 = false;
                              break;
                           }

                           try {
                              var6.remove(var3);
                              var5.remove(var3);
                           } catch (RemoteException var8) {
                              boolean var14 = false;
                              break;
                           }
                        }

                        var3--;
                     }
                  }
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("removeSubscription failed with RemoteException parentId=");
               var11.append(var1);
               Log.d("MediaBrowserCompat", var11.toString());
            }

            if (var4.isEmpty() || var2 == null) {
               this.mSubscriptions.remove(var1);
            }
         }
      }

      private class MediaServiceConnection implements ServiceConnection {
         final MediaBrowserCompat.MediaBrowserImplBase this$0;

         MediaServiceConnection(MediaBrowserCompat.MediaBrowserImplBase var1) {
            this.this$0 = var1;
         }

         private void postOrRun(Runnable var1) {
            if (Thread.currentThread() == this.this$0.mHandler.getLooper().getThread()) {
               var1.run();
            } else {
               this.this$0.mHandler.post(var1);
            }
         }

         boolean isCurrent(String var1) {
            if (this.this$0.mServiceConnection == this && this.this$0.mState != 0 && this.this$0.mState != 1) {
               return true;
            } else {
               if (this.this$0.mState != 0 && this.this$0.mState != 1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append(" for ");
                  var2.append(this.this$0.mServiceComponent);
                  var2.append(" with mServiceConnection=");
                  var2.append(this.this$0.mServiceConnection);
                  var2.append(" this=");
                  var2.append(this);
                  Log.i("MediaBrowserCompat", var2.toString());
               }

               return false;
            }
         }

         public void onServiceConnected(ComponentName var1, IBinder var2) {
            this.postOrRun(new Runnable(this, var1, var2) {
               final MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection this$1;
               final IBinder val$binder;
               final ComponentName val$name;

               {
                  this.this$1 = var1;
                  this.val$name = var2;
                  this.val$binder = var3;
               }

               @Override
               public void run() {
                  if (MediaBrowserCompat.DEBUG) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("MediaServiceConnection.onServiceConnected name=");
                     var1.append(this.val$name);
                     var1.append(" binder=");
                     var1.append(this.val$binder);
                     Log.d("MediaBrowserCompat", var1.toString());
                     this.this$1.this$0.dump();
                  }

                  if (this.this$1.isCurrent("onServiceConnected")) {
                     this.this$1.this$0.mServiceBinderWrapper = new MediaBrowserCompat.ServiceBinderWrapper(this.val$binder, this.this$1.this$0.mRootHints);
                     this.this$1.this$0.mCallbacksMessenger = new Messenger(this.this$1.this$0.mHandler);
                     this.this$1.this$0.mHandler.setCallbacksMessenger(this.this$1.this$0.mCallbacksMessenger);
                     this.this$1.this$0.mState = 2;

                     try {
                        if (MediaBrowserCompat.DEBUG) {
                           Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                           this.this$1.this$0.dump();
                        }

                        this.this$1.this$0.mServiceBinderWrapper.connect(this.this$1.this$0.mContext, this.this$1.this$0.mCallbacksMessenger);
                     } catch (RemoteException var2) {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("RemoteException during connect for ");
                        var3.append(this.this$1.this$0.mServiceComponent);
                        Log.w("MediaBrowserCompat", var3.toString());
                        if (MediaBrowserCompat.DEBUG) {
                           Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                           this.this$1.this$0.dump();
                        }
                     }
                  }
               }
            });
         }

         public void onServiceDisconnected(ComponentName var1) {
            this.postOrRun(new Runnable(this, var1) {
               final MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection this$1;
               final ComponentName val$name;

               {
                  this.this$1 = var1;
                  this.val$name = var2;
               }

               @Override
               public void run() {
                  if (MediaBrowserCompat.DEBUG) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("MediaServiceConnection.onServiceDisconnected name=");
                     var1.append(this.val$name);
                     var1.append(" this=");
                     var1.append(this);
                     var1.append(" mServiceConnection=");
                     var1.append(this.this$1.this$0.mServiceConnection);
                     Log.d("MediaBrowserCompat", var1.toString());
                     this.this$1.this$0.dump();
                  }

                  if (this.this$1.isCurrent("onServiceDisconnected")) {
                     this.this$1.this$0.mServiceBinderWrapper = null;
                     this.this$1.this$0.mCallbacksMessenger = null;
                     this.this$1.this$0.mHandler.setCallbacksMessenger(null);
                     this.this$1.this$0.mState = 4;
                     this.this$1.this$0.mCallback.onConnectionSuspended();
                  }
               }
            });
         }
      }
   }

   interface MediaBrowserServiceCallbackImpl {
      void onConnectionFailed(Messenger var1);

      void onLoadChildren(Messenger var1, String var2, List<MediaBrowserCompat.MediaItem> var3, Bundle var4, Bundle var5);

      void onServiceConnected(Messenger var1, String var2, MediaSessionCompat.Token var3, Bundle var4);
   }

   public static class MediaItem implements Parcelable {
      public static final Creator<MediaBrowserCompat.MediaItem> CREATOR = new Creator<MediaBrowserCompat.MediaItem>() {
         public MediaBrowserCompat.MediaItem createFromParcel(Parcel var1) {
            return new MediaBrowserCompat.MediaItem(var1);
         }

         public MediaBrowserCompat.MediaItem[] newArray(int var1) {
            return new MediaBrowserCompat.MediaItem[var1];
         }
      };
      public static final int FLAG_BROWSABLE = 1;
      public static final int FLAG_PLAYABLE = 2;
      private final MediaDescriptionCompat mDescription;
      private final int mFlags;

      MediaItem(Parcel var1) {
         this.mFlags = var1.readInt();
         this.mDescription = (MediaDescriptionCompat)MediaDescriptionCompat.CREATOR.createFromParcel(var1);
      }

      public MediaItem(MediaDescriptionCompat var1, int var2) {
         if (var1 != null) {
            if (!TextUtils.isEmpty(var1.getMediaId())) {
               this.mFlags = var2;
               this.mDescription = var1;
            } else {
               throw new IllegalArgumentException("description must have a non-empty media id");
            }
         } else {
            throw new IllegalArgumentException("description cannot be null");
         }
      }

      public static MediaBrowserCompat.MediaItem fromMediaItem(Object var0) {
         if (var0 != null && VERSION.SDK_INT >= 21) {
            var0 = var0;
            int var1 = MediaBrowserCompat.Api21Impl.getFlags(var0);
            return new MediaBrowserCompat.MediaItem(MediaDescriptionCompat.fromMediaDescription(MediaBrowserCompat.Api21Impl.getDescription(var0)), var1);
         } else {
            return null;
         }
      }

      public static List<MediaBrowserCompat.MediaItem> fromMediaItemList(List<?> var0) {
         if (var0 != null && VERSION.SDK_INT >= 21) {
            ArrayList var1 = new ArrayList(var0.size());
            Iterator var2 = var0.iterator();

            while (var2.hasNext()) {
               var1.add(fromMediaItem(var2.next()));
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

      public int getFlags() {
         return this.mFlags;
      }

      public String getMediaId() {
         return this.mDescription.getMediaId();
      }

      public boolean isBrowsable() {
         int var1 = this.mFlags;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      public boolean isPlayable() {
         boolean var1;
         if ((this.mFlags & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("MediaItem{");
         var1.append("mFlags=");
         var1.append(this.mFlags);
         var1.append(", mDescription=");
         var1.append(this.mDescription);
         var1.append('}');
         return var1.toString();
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeInt(this.mFlags);
         this.mDescription.writeToParcel(var1, var2);
      }
   }

   public abstract static class SearchCallback {
      public void onError(String var1, Bundle var2) {
      }

      public void onSearchResult(String var1, Bundle var2, List<MediaBrowserCompat.MediaItem> var3) {
      }
   }

   private static class SearchResultReceiver extends ResultReceiver {
      private final MediaBrowserCompat.SearchCallback mCallback;
      private final Bundle mExtras;
      private final String mQuery;

      SearchResultReceiver(String var1, Bundle var2, MediaBrowserCompat.SearchCallback var3, Handler var4) {
         super(var4);
         this.mQuery = var1;
         this.mExtras = var2;
         this.mCallback = var3;
      }

      @Override
      protected void onReceiveResult(int var1, Bundle var2) {
         Bundle var4 = var2;
         if (var2 != null) {
            var4 = MediaSessionCompat.unparcelWithClassLoader(var2);
         }

         if (var1 == 0 && var4 != null && var4.containsKey("search_results")) {
            Parcelable[] var7 = var4.getParcelableArray("search_results");
            if (var7 != null) {
               ArrayList var6 = new ArrayList();
               int var3 = var7.length;

               for (int var5 = 0; var5 < var3; var5++) {
                  var6.add((MediaBrowserCompat.MediaItem)var7[var5]);
               }

               this.mCallback.onSearchResult(this.mQuery, this.mExtras, var6);
            } else {
               this.mCallback.onError(this.mQuery, this.mExtras);
            }
         } else {
            this.mCallback.onError(this.mQuery, this.mExtras);
         }
      }
   }

   private static class ServiceBinderWrapper {
      private Messenger mMessenger;
      private Bundle mRootHints;

      public ServiceBinderWrapper(IBinder var1, Bundle var2) {
         this.mMessenger = new Messenger(var1);
         this.mRootHints = var2;
      }

      private void sendRequest(int var1, Bundle var2, Messenger var3) throws RemoteException {
         Message var4 = Message.obtain();
         var4.what = var1;
         var4.arg1 = 1;
         var4.setData(var2);
         var4.replyTo = var3;
         this.mMessenger.send(var4);
      }

      void addSubscription(String var1, IBinder var2, Bundle var3, Messenger var4) throws RemoteException {
         Bundle var5 = new Bundle();
         var5.putString("data_media_item_id", var1);
         BundleCompat.putBinder(var5, "data_callback_token", var2);
         var5.putBundle("data_options", var3);
         this.sendRequest(3, var5, var4);
      }

      void connect(Context var1, Messenger var2) throws RemoteException {
         Bundle var3 = new Bundle();
         var3.putString("data_package_name", var1.getPackageName());
         var3.putInt("data_calling_pid", Process.myPid());
         var3.putBundle("data_root_hints", this.mRootHints);
         this.sendRequest(1, var3, var2);
      }

      void disconnect(Messenger var1) throws RemoteException {
         this.sendRequest(2, null, var1);
      }

      void getMediaItem(String var1, ResultReceiver var2, Messenger var3) throws RemoteException {
         Bundle var4 = new Bundle();
         var4.putString("data_media_item_id", var1);
         var4.putParcelable("data_result_receiver", var2);
         this.sendRequest(5, var4, var3);
      }

      void registerCallbackMessenger(Context var1, Messenger var2) throws RemoteException {
         Bundle var3 = new Bundle();
         var3.putString("data_package_name", var1.getPackageName());
         var3.putInt("data_calling_pid", Process.myPid());
         var3.putBundle("data_root_hints", this.mRootHints);
         this.sendRequest(6, var3, var2);
      }

      void removeSubscription(String var1, IBinder var2, Messenger var3) throws RemoteException {
         Bundle var4 = new Bundle();
         var4.putString("data_media_item_id", var1);
         BundleCompat.putBinder(var4, "data_callback_token", var2);
         this.sendRequest(4, var4, var3);
      }

      void search(String var1, Bundle var2, ResultReceiver var3, Messenger var4) throws RemoteException {
         Bundle var5 = new Bundle();
         var5.putString("data_search_query", var1);
         var5.putBundle("data_search_extras", var2);
         var5.putParcelable("data_result_receiver", var3);
         this.sendRequest(8, var5, var4);
      }

      void sendCustomAction(String var1, Bundle var2, ResultReceiver var3, Messenger var4) throws RemoteException {
         Bundle var5 = new Bundle();
         var5.putString("data_custom_action", var1);
         var5.putBundle("data_custom_action_extras", var2);
         var5.putParcelable("data_result_receiver", var3);
         this.sendRequest(9, var5, var4);
      }

      void unregisterCallbackMessenger(Messenger var1) throws RemoteException {
         this.sendRequest(7, null, var1);
      }
   }

   private static class Subscription {
      private final List<MediaBrowserCompat.SubscriptionCallback> mCallbacks = new ArrayList<>();
      private final List<Bundle> mOptionsList = new ArrayList<>();

      public Subscription() {
      }

      public MediaBrowserCompat.SubscriptionCallback getCallback(Bundle var1) {
         for (int var2 = 0; var2 < this.mOptionsList.size(); var2++) {
            if (MediaBrowserCompatUtils.areSameOptions(this.mOptionsList.get(var2), var1)) {
               return this.mCallbacks.get(var2);
            }
         }

         return null;
      }

      public List<MediaBrowserCompat.SubscriptionCallback> getCallbacks() {
         return this.mCallbacks;
      }

      public List<Bundle> getOptionsList() {
         return this.mOptionsList;
      }

      public boolean isEmpty() {
         return this.mCallbacks.isEmpty();
      }

      public void putCallback(Bundle var1, MediaBrowserCompat.SubscriptionCallback var2) {
         for (int var3 = 0; var3 < this.mOptionsList.size(); var3++) {
            if (MediaBrowserCompatUtils.areSameOptions(this.mOptionsList.get(var3), var1)) {
               this.mCallbacks.set(var3, var2);
               return;
            }
         }

         this.mCallbacks.add(var2);
         this.mOptionsList.add(var1);
      }
   }

   public abstract static class SubscriptionCallback {
      final android.media.browse.MediaBrowser.SubscriptionCallback mSubscriptionCallbackFwk;
      WeakReference<MediaBrowserCompat.Subscription> mSubscriptionRef;
      final IBinder mToken = new Binder();

      public SubscriptionCallback() {
         if (VERSION.SDK_INT >= 26) {
            this.mSubscriptionCallbackFwk = new MediaBrowserCompat.SubscriptionCallback.SubscriptionCallbackApi26(this);
         } else if (VERSION.SDK_INT >= 21) {
            this.mSubscriptionCallbackFwk = new MediaBrowserCompat.SubscriptionCallback.SubscriptionCallbackApi21(this);
         } else {
            this.mSubscriptionCallbackFwk = null;
         }
      }

      public void onChildrenLoaded(String var1, List<MediaBrowserCompat.MediaItem> var2) {
      }

      public void onChildrenLoaded(String var1, List<MediaBrowserCompat.MediaItem> var2, Bundle var3) {
      }

      public void onError(String var1) {
      }

      public void onError(String var1, Bundle var2) {
      }

      void setSubscription(MediaBrowserCompat.Subscription var1) {
         this.mSubscriptionRef = new WeakReference<>(var1);
      }

      private class SubscriptionCallbackApi21 extends android.media.browse.MediaBrowser.SubscriptionCallback {
         final MediaBrowserCompat.SubscriptionCallback this$0;

         SubscriptionCallbackApi21(MediaBrowserCompat.SubscriptionCallback var1) {
            this.this$0 = var1;
         }

         List<MediaBrowserCompat.MediaItem> applyOptions(List<MediaBrowserCompat.MediaItem> var1, Bundle var2) {
            if (var1 == null) {
               return null;
            } else {
               int var3 = var2.getInt("android.media.browse.extra.PAGE", -1);
               int var6 = var2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
               if (var3 == -1 && var6 == -1) {
                  return var1;
               } else {
                  int var5 = var6 * var3;
                  int var4 = var5 + var6;
                  if (var3 >= 0 && var6 >= 1 && var5 < var1.size()) {
                     var3 = var4;
                     if (var4 > var1.size()) {
                        var3 = var1.size();
                     }

                     return var1.subList(var5, var3);
                  } else {
                     return Collections.emptyList();
                  }
               }
            }
         }

         public void onChildrenLoaded(String var1, List<android.media.browse.MediaBrowser.MediaItem> var2) {
            MediaBrowserCompat.Subscription var4;
            if (this.this$0.mSubscriptionRef == null) {
               var4 = null;
            } else {
               var4 = this.this$0.mSubscriptionRef.get();
            }

            if (var4 == null) {
               this.this$0.onChildrenLoaded(var1, MediaBrowserCompat.MediaItem.fromMediaItemList(var2));
            } else {
               List var5 = MediaBrowserCompat.MediaItem.fromMediaItemList(var2);
               var2 = var4.getCallbacks();
               List var6 = var4.getOptionsList();

               for (int var3 = 0; var3 < var2.size(); var3++) {
                  Bundle var8 = (Bundle)var6.get(var3);
                  if (var8 == null) {
                     this.this$0.onChildrenLoaded(var1, var5);
                  } else {
                     this.this$0.onChildrenLoaded(var1, this.applyOptions(var5, var8), var8);
                  }
               }
            }
         }

         public void onError(String var1) {
            this.this$0.onError(var1);
         }
      }

      private class SubscriptionCallbackApi26 extends MediaBrowserCompat.SubscriptionCallback.SubscriptionCallbackApi21 {
         final MediaBrowserCompat.SubscriptionCallback this$0;

         SubscriptionCallbackApi26(MediaBrowserCompat.SubscriptionCallback var1) {
            super(var1);
            this.this$0 = var1;
         }

         public void onChildrenLoaded(String var1, List<android.media.browse.MediaBrowser.MediaItem> var2, Bundle var3) {
            MediaSessionCompat.ensureClassLoader(var3);
            this.this$0.onChildrenLoaded(var1, MediaBrowserCompat.MediaItem.fromMediaItemList(var2), var3);
         }

         public void onError(String var1, Bundle var2) {
            MediaSessionCompat.ensureClassLoader(var2);
            this.this$0.onError(var1, var2);
         }
      }
   }
}
