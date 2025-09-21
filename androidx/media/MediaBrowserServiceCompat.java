package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser.MediaItem;
import android.media.session.MediaSession.Token;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Build.VERSION;
import android.os.IBinder.DeathRecipient;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class MediaBrowserServiceCompat extends Service {
   static final boolean DEBUG = Log.isLoggable("MBServiceCompat", 3);
   private static final float EPSILON = 1.0E-5F;
   public static final String KEY_MEDIA_ITEM = "media_item";
   public static final String KEY_SEARCH_RESULTS = "search_results";
   public static final int RESULT_ERROR = -1;
   static final int RESULT_FLAG_ON_LOAD_ITEM_NOT_IMPLEMENTED = 2;
   static final int RESULT_FLAG_ON_SEARCH_NOT_IMPLEMENTED = 4;
   static final int RESULT_FLAG_OPTION_NOT_HANDLED = 1;
   public static final int RESULT_OK = 0;
   public static final int RESULT_PROGRESS_UPDATE = 1;
   public static final String SERVICE_INTERFACE = "android.media.browse.MediaBrowserService";
   static final String TAG = "MBServiceCompat";
   final MediaBrowserServiceCompat.ConnectionRecord mConnectionFromFwk = new MediaBrowserServiceCompat.ConnectionRecord(
      this, "android.media.session.MediaController", -1, -1, null, null
   );
   final ArrayMap<IBinder, MediaBrowserServiceCompat.ConnectionRecord> mConnections;
   MediaBrowserServiceCompat.ConnectionRecord mCurConnection;
   final MediaBrowserServiceCompat.ServiceHandler mHandler;
   private MediaBrowserServiceCompat.MediaBrowserServiceImpl mImpl;
   final ArrayList<MediaBrowserServiceCompat.ConnectionRecord> mPendingConnections = new ArrayList<>();
   MediaSessionCompat.Token mSession;

   public MediaBrowserServiceCompat() {
      this.mConnections = new ArrayMap<>();
      this.mHandler = new MediaBrowserServiceCompat.ServiceHandler(this);
   }

   void addSubscription(String var1, MediaBrowserServiceCompat.ConnectionRecord var2, IBinder var3, Bundle var4) {
      List var6 = var2.subscriptions.get(var1);
      Object var5 = var6;
      if (var6 == null) {
         var5 = new ArrayList();
      }

      for (Pair var7 : var5) {
         if (var3 == var7.first && MediaBrowserCompatUtils.areSameOptions(var4, (Bundle)var7.second)) {
            return;
         }
      }

      var5.add(new Pair<>(var3, var4));
      var2.subscriptions.put(var1, (List<Pair<IBinder, Bundle>>)var5);
      this.performLoadChildren(var1, var2, var4, null);
      this.mCurConnection = var2;
      this.onSubscribe(var1, var4);
      this.mCurConnection = null;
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

   public void attachToBaseContext(Context var1) {
      this.attachBaseContext(var1);
   }

   public void dump(FileDescriptor var1, PrintWriter var2, String[] var3) {
   }

   public final Bundle getBrowserRootHints() {
      return this.mImpl.getBrowserRootHints();
   }

   public final MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
      return this.mImpl.getCurrentBrowserInfo();
   }

   public MediaSessionCompat.Token getSessionToken() {
      return this.mSession;
   }

   boolean isValidPackage(String var1, int var2) {
      if (var1 == null) {
         return false;
      } else {
         String[] var4 = this.getPackageManager().getPackagesForUid(var2);
         int var3 = var4.length;

         for (int var5 = 0; var5 < var3; var5++) {
            if (var4[var5].equals(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo var1, String var2, Bundle var3) {
      if (var1 != null) {
         if (var2 != null) {
            if (var3 != null) {
               this.mImpl.notifyChildrenChanged(var1, var2, var3);
            } else {
               throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
            }
         } else {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
         }
      } else {
         throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
      }
   }

   public void notifyChildrenChanged(String var1) {
      if (var1 != null) {
         this.mImpl.notifyChildrenChanged(var1, null);
      } else {
         throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
      }
   }

   public void notifyChildrenChanged(String var1, Bundle var2) {
      if (var1 != null) {
         if (var2 != null) {
            this.mImpl.notifyChildrenChanged(var1, var2);
         } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
         }
      } else {
         throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
      }
   }

   public IBinder onBind(Intent var1) {
      return this.mImpl.onBind(var1);
   }

   public void onCreate() {
      super.onCreate();
      if (VERSION.SDK_INT >= 28) {
         this.mImpl = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi28(this);
      } else if (VERSION.SDK_INT >= 26) {
         this.mImpl = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi26(this);
      } else if (VERSION.SDK_INT >= 23) {
         this.mImpl = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi23(this);
      } else if (VERSION.SDK_INT >= 21) {
         this.mImpl = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi21(this);
      } else {
         this.mImpl = new MediaBrowserServiceCompat.MediaBrowserServiceImplBase(this);
      }

      this.mImpl.onCreate();
   }

   public void onCustomAction(String var1, Bundle var2, MediaBrowserServiceCompat.Result<Bundle> var3) {
      var3.sendError(null);
   }

   public abstract MediaBrowserServiceCompat.BrowserRoot onGetRoot(String var1, int var2, Bundle var3);

   public abstract void onLoadChildren(String var1, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> var2);

   public void onLoadChildren(String var1, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> var2, Bundle var3) {
      var2.setFlags(1);
      this.onLoadChildren(var1, var2);
   }

   public void onLoadItem(String var1, MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> var2) {
      var2.setFlags(2);
      var2.sendResult(null);
   }

   public void onSearch(String var1, Bundle var2, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> var3) {
      var3.setFlags(4);
      var3.sendResult(null);
   }

   public void onSubscribe(String var1, Bundle var2) {
   }

   public void onUnsubscribe(String var1) {
   }

   void performCustomAction(String var1, Bundle var2, MediaBrowserServiceCompat.ConnectionRecord var3, ResultReceiver var4) {
      MediaBrowserServiceCompat.Result var6 = new MediaBrowserServiceCompat.Result<Bundle>(this, var1, var4) {
         final MediaBrowserServiceCompat this$0;
         final ResultReceiver val$receiver;

         {
            this.this$0 = var1;
            this.val$receiver = var3;
         }

         @Override
         void onErrorSent(Bundle var1) {
            this.val$receiver.send(-1, var1);
         }

         @Override
         void onProgressUpdateSent(Bundle var1) {
            this.val$receiver.send(1, var1);
         }

         void onResultSent(Bundle var1) {
            this.val$receiver.send(0, var1);
         }
      };
      this.mCurConnection = var3;
      this.onCustomAction(var1, var2, var6);
      this.mCurConnection = null;
      if (!var6.isDone()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("onCustomAction must call detach() or sendResult() or sendError() before returning for action=");
         var5.append(var1);
         var5.append(" extras=");
         var5.append(var2);
         throw new IllegalStateException(var5.toString());
      }
   }

   void performLoadChildren(String var1, MediaBrowserServiceCompat.ConnectionRecord var2, Bundle var3, Bundle var4) {
      MediaBrowserServiceCompat.Result var6 = new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(this, var1, var2, var1, var3, var4) {
         final MediaBrowserServiceCompat this$0;
         final MediaBrowserServiceCompat.ConnectionRecord val$connection;
         final Bundle val$notifyChildrenChangedOptions;
         final String val$parentId;
         final Bundle val$subscribeOptions;

         {
            this.this$0 = var1;
            this.val$connection = var3;
            this.val$parentId = var4;
            this.val$subscribeOptions = var5;
            this.val$notifyChildrenChangedOptions = var6;
         }

         void onResultSent(List<MediaBrowserCompat.MediaItem> var1) {
            if (this.this$0.mConnections.get(this.val$connection.callbacks.asBinder()) != this.val$connection) {
               if (MediaBrowserServiceCompat.DEBUG) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Not sending onLoadChildren result for connection that has been disconnected. pkg=");
                  var5.append(this.val$connection.pkg);
                  var5.append(" id=");
                  var5.append(this.val$parentId);
                  Log.d("MBServiceCompat", var5.toString());
               }
            } else {
               List var2 = var1;
               if ((this.getFlags() & 1) != 0) {
                  var2 = this.this$0.applyOptions(var1, this.val$subscribeOptions);
               }

               try {
                  this.val$connection.callbacks.onLoadChildren(this.val$parentId, var2, this.val$subscribeOptions, this.val$notifyChildrenChangedOptions);
               } catch (RemoteException var3) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Calling onLoadChildren() failed for id=");
                  var4.append(this.val$parentId);
                  var4.append(" package=");
                  var4.append(this.val$connection.pkg);
                  Log.w("MBServiceCompat", var4.toString());
               }
            }
         }
      };
      this.mCurConnection = var2;
      if (var3 == null) {
         this.onLoadChildren(var1, var6);
      } else {
         this.onLoadChildren(var1, var6, var3);
      }

      this.mCurConnection = null;
      if (!var6.isDone()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("onLoadChildren must call detach() or sendResult() before returning for package=");
         var5.append(var2.pkg);
         var5.append(" id=");
         var5.append(var1);
         throw new IllegalStateException(var5.toString());
      }
   }

   void performLoadItem(String var1, MediaBrowserServiceCompat.ConnectionRecord var2, ResultReceiver var3) {
      MediaBrowserServiceCompat.Result var5 = new MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem>(this, var1, var3) {
         final MediaBrowserServiceCompat this$0;
         final ResultReceiver val$receiver;

         {
            this.this$0 = var1;
            this.val$receiver = var3;
         }

         void onResultSent(MediaBrowserCompat.MediaItem var1) {
            if ((this.getFlags() & 2) != 0) {
               this.val$receiver.send(-1, null);
            } else {
               Bundle var2 = new Bundle();
               var2.putParcelable("media_item", var1);
               this.val$receiver.send(0, var2);
            }
         }
      };
      this.mCurConnection = var2;
      this.onLoadItem(var1, var5);
      this.mCurConnection = null;
      if (!var5.isDone()) {
         StringBuilder var4 = new StringBuilder();
         var4.append("onLoadItem must call detach() or sendResult() before returning for id=");
         var4.append(var1);
         throw new IllegalStateException(var4.toString());
      }
   }

   void performSearch(String var1, Bundle var2, MediaBrowserServiceCompat.ConnectionRecord var3, ResultReceiver var4) {
      MediaBrowserServiceCompat.Result var6 = new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(this, var1, var4) {
         final MediaBrowserServiceCompat this$0;
         final ResultReceiver val$receiver;

         {
            this.this$0 = var1;
            this.val$receiver = var3;
         }

         void onResultSent(List<MediaBrowserCompat.MediaItem> var1) {
            if ((this.getFlags() & 4) == 0 && var1 != null) {
               Bundle var2 = new Bundle();
               var2.putParcelableArray("search_results", var1.toArray(new MediaBrowserCompat.MediaItem[0]));
               this.val$receiver.send(0, var2);
            } else {
               this.val$receiver.send(-1, null);
            }
         }
      };
      this.mCurConnection = var3;
      this.onSearch(var1, var2, var6);
      this.mCurConnection = null;
      if (!var6.isDone()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("onSearch must call detach() or sendResult() before returning for query=");
         var5.append(var1);
         throw new IllegalStateException(var5.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean removeSubscription(String var1, MediaBrowserServiceCompat.ConnectionRecord var2, IBinder var3) {
      Throwable var10000;
      boolean var5 = true;
      boolean var6 = false;
      boolean var4 = false;
      label254:
      if (var3 == null) {
         try {
            var39 = var2.subscriptions.remove(var1);
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var10001 = false;
            break label254;
         }

         if (var39 != null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         this.mCurConnection = var2;
         this.onUnsubscribe(var1);
         this.mCurConnection = null;
         return var4;
      } else {
         label257: {
            List var8;
            try {
               var8 = var2.subscriptions.get(var1);
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var43 = false;
               break label257;
            }

            var5 = var6;
            label249:
            if (var8 != null) {
               Iterator var7;
               try {
                  var7 = var8.iterator();
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var44 = false;
                  break label257;
               }

               label246:
               while (true) {
                  try {
                     while (true) {
                        if (!var7.hasNext()) {
                           break label246;
                        }

                        if (var3 == ((Pair)var7.next()).first) {
                           var7.remove();
                           break;
                        }
                     }
                  } catch (Throwable var37) {
                     var10000 = var37;
                     boolean var45 = false;
                     break label257;
                  }

                  var4 = true;
               }

               var5 = var4;

               try {
                  if (var8.size() != 0) {
                     break label249;
                  }

                  var2.subscriptions.remove(var1);
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var46 = false;
                  break label257;
               }

               var5 = var4;
            }

            this.mCurConnection = var2;
            this.onUnsubscribe(var1);
            this.mCurConnection = null;
            return var5;
         }
      }

      Throwable var40 = var10000;
      this.mCurConnection = var2;
      this.onUnsubscribe(var1);
      this.mCurConnection = null;
      throw var40;
   }

   public void setSessionToken(MediaSessionCompat.Token var1) {
      if (var1 != null) {
         if (this.mSession == null) {
            this.mSession = var1;
            this.mImpl.setSessionToken(var1);
         } else {
            throw new IllegalStateException("The session token has already been set");
         }
      } else {
         throw new IllegalArgumentException("Session token may not be null");
      }
   }

   public static final class BrowserRoot {
      public static final String EXTRA_OFFLINE = "android.service.media.extra.OFFLINE";
      public static final String EXTRA_RECENT = "android.service.media.extra.RECENT";
      public static final String EXTRA_SUGGESTED = "android.service.media.extra.SUGGESTED";
      @Deprecated
      public static final String EXTRA_SUGGESTION_KEYWORDS = "android.service.media.extra.SUGGESTION_KEYWORDS";
      private final Bundle mExtras;
      private final String mRootId;

      public BrowserRoot(String var1, Bundle var2) {
         if (var1 != null) {
            this.mRootId = var1;
            this.mExtras = var2;
         } else {
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
         }
      }

      public Bundle getExtras() {
         return this.mExtras;
      }

      public String getRootId() {
         return this.mRootId;
      }
   }

   private class ConnectionRecord implements DeathRecipient {
      public final MediaSessionManager.RemoteUserInfo browserInfo;
      public final MediaBrowserServiceCompat.ServiceCallbacks callbacks;
      public final int pid;
      public final String pkg;
      public MediaBrowserServiceCompat.BrowserRoot root;
      public final Bundle rootHints;
      public final HashMap<String, List<Pair<IBinder, Bundle>>> subscriptions;
      final MediaBrowserServiceCompat this$0;
      public final int uid;

      ConnectionRecord(MediaBrowserServiceCompat var1, String var2, int var3, int var4, Bundle var5, MediaBrowserServiceCompat.ServiceCallbacks var6) {
         this.this$0 = var1;
         this.subscriptions = new HashMap<>();
         this.pkg = var2;
         this.pid = var3;
         this.uid = var4;
         this.browserInfo = new MediaSessionManager.RemoteUserInfo(var2, var3, var4);
         this.rootHints = var5;
         this.callbacks = var6;
      }

      public void binderDied() {
         this.this$0.mHandler.post(new Runnable(this) {
            final MediaBrowserServiceCompat.ConnectionRecord this$1;

            {
               this.this$1 = var1;
            }

            @Override
            public void run() {
               this.this$1.this$0.mConnections.remove(this.this$1.callbacks.asBinder());
            }
         });
      }
   }

   interface MediaBrowserServiceImpl {
      Bundle getBrowserRootHints();

      MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo();

      void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo var1, String var2, Bundle var3);

      void notifyChildrenChanged(String var1, Bundle var2);

      IBinder onBind(Intent var1);

      void onCreate();

      void setSessionToken(MediaSessionCompat.Token var1);
   }

   class MediaBrowserServiceImplApi21 implements MediaBrowserServiceCompat.MediaBrowserServiceImpl {
      Messenger mMessenger;
      final List<Bundle> mRootExtrasList;
      MediaBrowserService mServiceFwk;
      final MediaBrowserServiceCompat this$0;

      MediaBrowserServiceImplApi21(MediaBrowserServiceCompat var1) {
         this.this$0 = var1;
         this.mRootExtrasList = new ArrayList<>();
      }

      @Override
      public Bundle getBrowserRootHints() {
         Messenger var2 = this.mMessenger;
         Bundle var1 = null;
         if (var2 == null) {
            return null;
         } else if (this.this$0.mCurConnection != null) {
            if (this.this$0.mCurConnection.rootHints != null) {
               var1 = new Bundle(this.this$0.mCurConnection.rootHints);
            }

            return var1;
         } else {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }

      @Override
      public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
         if (this.this$0.mCurConnection != null) {
            return this.this$0.mCurConnection.browserInfo;
         } else {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }

      @Override
      public void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo var1, String var2, Bundle var3) {
         this.notifyChildrenChangedForCompat(var1, var2, var3);
      }

      @Override
      public void notifyChildrenChanged(String var1, Bundle var2) {
         this.notifyChildrenChangedForFramework(var1, var2);
         this.notifyChildrenChangedForCompat(var1, var2);
      }

      void notifyChildrenChangedForCompat(MediaSessionManager.RemoteUserInfo var1, String var2, Bundle var3) {
         this.this$0.mHandler.post(new Runnable(this, var1, var2, var3) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 this$1;
            final Bundle val$options;
            final String val$parentId;
            final MediaSessionManager.RemoteUserInfo val$remoteUserInfo;

            {
               this.this$1 = var1;
               this.val$remoteUserInfo = var2;
               this.val$parentId = var3;
               this.val$options = var4;
            }

            @Override
            public void run() {
               for (int var1 = 0; var1 < this.this$1.this$0.mConnections.size(); var1++) {
                  MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.valueAt(var1);
                  if (var2.browserInfo.equals(this.val$remoteUserInfo)) {
                     this.this$1.notifyChildrenChangedForCompatOnHandler(var2, this.val$parentId, this.val$options);
                  }
               }
            }
         });
      }

      void notifyChildrenChangedForCompat(String var1, Bundle var2) {
         this.this$0.mHandler.post(new Runnable(this, var1, var2) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 this$1;
            final Bundle val$options;
            final String val$parentId;

            {
               this.this$1 = var1;
               this.val$parentId = var2;
               this.val$options = var3;
            }

            @Override
            public void run() {
               for (IBinder var2 : this.this$1.this$0.mConnections.keySet()) {
                  MediaBrowserServiceCompat.ConnectionRecord var3 = this.this$1.this$0.mConnections.get(var2);
                  this.this$1.notifyChildrenChangedForCompatOnHandler(var3, this.val$parentId, this.val$options);
               }
            }
         });
      }

      void notifyChildrenChangedForCompatOnHandler(MediaBrowserServiceCompat.ConnectionRecord var1, String var2, Bundle var3) {
         List var4 = var1.subscriptions.get(var2);
         if (var4 != null) {
            for (Pair var6 : var4) {
               if (MediaBrowserCompatUtils.hasDuplicatedItems(var3, (Bundle)var6.second)) {
                  this.this$0.performLoadChildren(var2, var1, (Bundle)var6.second, var3);
               }
            }
         }
      }

      void notifyChildrenChangedForFramework(String var1, Bundle var2) {
         this.mServiceFwk.notifyChildrenChanged(var1);
      }

      @Override
      public IBinder onBind(Intent var1) {
         return this.mServiceFwk.onBind(var1);
      }

      @Override
      public void onCreate() {
         MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21 var1 = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21(
            this, this.this$0
         );
         this.mServiceFwk = var1;
         var1.onCreate();
      }

      public MediaBrowserServiceCompat.BrowserRoot onGetRoot(String var1, int var2, Bundle var3) {
         int var4;
         Bundle var5;
         if (var3 != null && var3.getInt("extra_client_version", 0) != 0) {
            var3.remove("extra_client_version");
            this.mMessenger = new Messenger(this.this$0.mHandler);
            Bundle var6 = new Bundle();
            var6.putInt("extra_service_version", 2);
            BundleCompat.putBinder(var6, "extra_messenger", this.mMessenger.getBinder());
            if (this.this$0.mSession != null) {
               IMediaSession var9 = this.this$0.mSession.getExtraBinder();
               IBinder var10;
               if (var9 == null) {
                  var10 = null;
               } else {
                  var10 = var9.asBinder();
               }

               BundleCompat.putBinder(var6, "extra_session_binder", var10);
            } else {
               this.mRootExtrasList.add(var6);
            }

            var4 = var3.getInt("extra_calling_pid", -1);
            var3.remove("extra_calling_pid");
            var5 = var6;
         } else {
            var5 = null;
            var4 = -1;
         }

         MediaBrowserServiceCompat.ConnectionRecord var11 = this.this$0.new ConnectionRecord(this.this$0, var1, var4, var2, var3, null);
         this.this$0.mCurConnection = var11;
         MediaBrowserServiceCompat.BrowserRoot var8 = this.this$0.onGetRoot(var1, var2, var3);
         this.this$0.mCurConnection = null;
         if (var8 == null) {
            return null;
         } else {
            if (this.mMessenger != null) {
               this.this$0.mPendingConnections.add(var11);
            }

            Bundle var7;
            if (var5 == null) {
               var7 = var8.getExtras();
            } else {
               var7 = var5;
               if (var8.getExtras() != null) {
                  var5.putAll(var8.getExtras());
                  var7 = var5;
               }
            }

            return new MediaBrowserServiceCompat.BrowserRoot(var8.getRootId(), var7);
         }
      }

      public void onLoadChildren(String var1, MediaBrowserServiceCompat.ResultWrapper<List<Parcel>> var2) {
         MediaBrowserServiceCompat.Result var3 = new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(this, var1, var2) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 this$1;
            final MediaBrowserServiceCompat.ResultWrapper val$resultWrapper;

            {
               this.this$1 = var1;
               this.val$resultWrapper = var3;
            }

            @Override
            public void detach() {
               this.val$resultWrapper.detach();
            }

            void onResultSent(List<MediaBrowserCompat.MediaItem> var1) {
               ArrayList var5;
               if (var1 != null) {
                  ArrayList var2 = new ArrayList();
                  Iterator var3 = var1.iterator();

                  while (true) {
                     var5 = var2;
                     if (!var3.hasNext()) {
                        break;
                     }

                     MediaBrowserCompat.MediaItem var4 = (MediaBrowserCompat.MediaItem)var3.next();
                     Parcel var6 = Parcel.obtain();
                     var4.writeToParcel(var6, 0);
                     var2.add(var6);
                  }
               } else {
                  var5 = null;
               }

               this.val$resultWrapper.sendResult(var5);
            }
         };
         MediaBrowserServiceCompat var4 = this.this$0;
         var4.mCurConnection = var4.mConnectionFromFwk;
         this.this$0.onLoadChildren(var1, var3);
         this.this$0.mCurConnection = null;
      }

      @Override
      public void setSessionToken(MediaSessionCompat.Token var1) {
         this.this$0.mHandler.postOrRun(new Runnable(this, var1) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 this$1;
            final MediaSessionCompat.Token val$token;

            {
               this.this$1 = var1;
               this.val$token = var2;
            }

            @Override
            public void run() {
               this.this$1.setSessionTokenOnHandler(this.val$token);
            }
         });
      }

      void setSessionTokenOnHandler(MediaSessionCompat.Token var1) {
         if (!this.mRootExtrasList.isEmpty()) {
            IMediaSession var2 = var1.getExtraBinder();
            if (var2 != null) {
               Iterator var3 = this.mRootExtrasList.iterator();

               while (var3.hasNext()) {
                  BundleCompat.putBinder((Bundle)var3.next(), "extra_session_binder", var2.asBinder());
               }
            }

            this.mRootExtrasList.clear();
         }

         this.mServiceFwk.setSessionToken((Token)var1.getToken());
      }

      class MediaBrowserServiceApi21 extends MediaBrowserService {
         final MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 this$1;

         MediaBrowserServiceApi21(MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 var1, Context var2) {
            this.this$1 = var1;
            this.attachBaseContext(var2);
         }

         public android.service.media.MediaBrowserService.BrowserRoot onGetRoot(String var1, int var2, Bundle var3) {
            MediaSessionCompat.ensureClassLoader(var3);
            MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 var5 = this.this$1;
            Object var4 = null;
            if (var3 == null) {
               var3 = null;
            } else {
               var3 = new Bundle(var3);
            }

            MediaBrowserServiceCompat.BrowserRoot var6 = var5.onGetRoot(var1, var2, var3);
            android.service.media.MediaBrowserService.BrowserRoot var7;
            if (var6 == null) {
               var7 = (android.service.media.MediaBrowserService.BrowserRoot)var4;
            } else {
               var7 = new android.service.media.MediaBrowserService.BrowserRoot(var6.mRootId, var6.mExtras);
            }

            return var7;
         }

         public void onLoadChildren(String var1, android.service.media.MediaBrowserService.Result<List<MediaItem>> var2) {
            this.this$1.onLoadChildren(var1, new MediaBrowserServiceCompat.ResultWrapper<>(var2));
         }
      }
   }

   class MediaBrowserServiceImplApi23 extends MediaBrowserServiceCompat.MediaBrowserServiceImplApi21 {
      final MediaBrowserServiceCompat this$0;

      MediaBrowserServiceImplApi23(MediaBrowserServiceCompat var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public void onCreate() {
         this.mServiceFwk = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.MediaBrowserServiceApi23(this, this.this$0);
         this.mServiceFwk.onCreate();
      }

      public void onLoadItem(String var1, MediaBrowserServiceCompat.ResultWrapper<Parcel> var2) {
         MediaBrowserServiceCompat.Result var3 = new MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem>(this, var1, var2) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi23 this$1;
            final MediaBrowserServiceCompat.ResultWrapper val$resultWrapper;

            {
               this.this$1 = var1;
               this.val$resultWrapper = var3;
            }

            @Override
            public void detach() {
               this.val$resultWrapper.detach();
            }

            void onResultSent(MediaBrowserCompat.MediaItem var1) {
               if (var1 == null) {
                  this.val$resultWrapper.sendResult(null);
               } else {
                  Parcel var2 = Parcel.obtain();
                  var1.writeToParcel(var2, 0);
                  this.val$resultWrapper.sendResult(var2);
               }
            }
         };
         MediaBrowserServiceCompat var4 = this.this$0;
         var4.mCurConnection = var4.mConnectionFromFwk;
         this.this$0.onLoadItem(var1, var3);
         this.this$0.mCurConnection = null;
      }

      class MediaBrowserServiceApi23 extends MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21 {
         final MediaBrowserServiceCompat.MediaBrowserServiceImplApi23 this$1;

         MediaBrowserServiceApi23(MediaBrowserServiceCompat.MediaBrowserServiceImplApi23 var1, Context var2) {
            super(var1, var2);
            this.this$1 = var1;
         }

         public void onLoadItem(String var1, android.service.media.MediaBrowserService.Result<MediaItem> var2) {
            this.this$1.onLoadItem(var1, new MediaBrowserServiceCompat.ResultWrapper<>(var2));
         }
      }
   }

   class MediaBrowserServiceImplApi26 extends MediaBrowserServiceCompat.MediaBrowserServiceImplApi23 {
      final MediaBrowserServiceCompat this$0;

      MediaBrowserServiceImplApi26(MediaBrowserServiceCompat var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public Bundle getBrowserRootHints() {
         if (this.this$0.mCurConnection != null) {
            if (this.this$0.mCurConnection == this.this$0.mConnectionFromFwk) {
               return this.mServiceFwk.getBrowserRootHints();
            } else {
               Bundle var1;
               if (this.this$0.mCurConnection.rootHints == null) {
                  var1 = null;
               } else {
                  var1 = new Bundle(this.this$0.mCurConnection.rootHints);
               }

               return var1;
            }
         } else {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }

      @Override
      void notifyChildrenChangedForFramework(String var1, Bundle var2) {
         if (var2 != null) {
            this.mServiceFwk.notifyChildrenChanged(var1, var2);
         } else {
            super.notifyChildrenChangedForFramework(var1, var2);
         }
      }

      @Override
      public void onCreate() {
         this.mServiceFwk = new MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.MediaBrowserServiceApi26(this, this.this$0);
         this.mServiceFwk.onCreate();
      }

      public void onLoadChildren(String var1, MediaBrowserServiceCompat.ResultWrapper<List<Parcel>> var2, Bundle var3) {
         MediaBrowserServiceCompat.Result var5 = new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(this, var1, var2, var3) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplApi26 this$1;
            final Bundle val$options;
            final MediaBrowserServiceCompat.ResultWrapper val$resultWrapper;

            {
               this.this$1 = var1;
               this.val$resultWrapper = var3;
               this.val$options = var4;
            }

            @Override
            public void detach() {
               this.val$resultWrapper.detach();
            }

            void onResultSent(List<MediaBrowserCompat.MediaItem> var1) {
               if (var1 == null) {
                  this.val$resultWrapper.sendResult(null);
               } else {
                  List var2 = var1;
                  if ((this.getFlags() & 1) != 0) {
                     var2 = this.this$1.this$0.applyOptions(var1, this.val$options);
                  }

                  ArrayList var5 = new ArrayList();

                  for (MediaBrowserCompat.MediaItem var4 : var2) {
                     Parcel var6 = Parcel.obtain();
                     var4.writeToParcel(var6, 0);
                     var5.add(var6);
                  }

                  this.val$resultWrapper.sendResult(var5);
               }
            }
         };
         MediaBrowserServiceCompat var4 = this.this$0;
         var4.mCurConnection = var4.mConnectionFromFwk;
         this.this$0.onLoadChildren(var1, var5, var3);
         this.this$0.mCurConnection = null;
      }

      class MediaBrowserServiceApi26 extends MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.MediaBrowserServiceApi23 {
         final MediaBrowserServiceCompat.MediaBrowserServiceImplApi26 this$1;

         MediaBrowserServiceApi26(MediaBrowserServiceCompat.MediaBrowserServiceImplApi26 var1, Context var2) {
            super(var1, var2);
            this.this$1 = var1;
         }

         public void onLoadChildren(String var1, android.service.media.MediaBrowserService.Result<List<MediaItem>> var2, Bundle var3) {
            MediaSessionCompat.ensureClassLoader(var3);
            this.this$1.this$0.mCurConnection = this.this$1.this$0.mConnectionFromFwk;
            this.this$1.onLoadChildren(var1, new MediaBrowserServiceCompat.ResultWrapper<>(var2), var3);
            this.this$1.this$0.mCurConnection = null;
         }
      }
   }

   class MediaBrowserServiceImplApi28 extends MediaBrowserServiceCompat.MediaBrowserServiceImplApi26 {
      final MediaBrowserServiceCompat this$0;

      MediaBrowserServiceImplApi28(MediaBrowserServiceCompat var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
         if (this.this$0.mCurConnection != null) {
            return this.this$0.mCurConnection == this.this$0.mConnectionFromFwk
               ? new MediaSessionManager.RemoteUserInfo(this.mServiceFwk.getCurrentBrowserInfo())
               : this.this$0.mCurConnection.browserInfo;
         } else {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }
   }

   class MediaBrowserServiceImplBase implements MediaBrowserServiceCompat.MediaBrowserServiceImpl {
      private Messenger mMessenger;
      final MediaBrowserServiceCompat this$0;

      MediaBrowserServiceImplBase(MediaBrowserServiceCompat var1) {
         this.this$0 = var1;
      }

      @Override
      public Bundle getBrowserRootHints() {
         if (this.this$0.mCurConnection != null) {
            Bundle var1;
            if (this.this$0.mCurConnection.rootHints == null) {
               var1 = null;
            } else {
               var1 = new Bundle(this.this$0.mCurConnection.rootHints);
            }

            return var1;
         } else {
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }

      @Override
      public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
         if (this.this$0.mCurConnection != null) {
            return this.this$0.mCurConnection.browserInfo;
         } else {
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
         }
      }

      @Override
      public void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo var1, String var2, Bundle var3) {
         this.this$0.mHandler.post(new Runnable(this, var1, var2, var3) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplBase this$1;
            final Bundle val$options;
            final String val$parentId;
            final MediaSessionManager.RemoteUserInfo val$remoteUserInfo;

            {
               this.this$1 = var1;
               this.val$remoteUserInfo = var2;
               this.val$parentId = var3;
               this.val$options = var4;
            }

            @Override
            public void run() {
               for (int var1 = 0; var1 < this.this$1.this$0.mConnections.size(); var1++) {
                  MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.valueAt(var1);
                  if (var2.browserInfo.equals(this.val$remoteUserInfo)) {
                     this.this$1.notifyChildrenChangedOnHandler(var2, this.val$parentId, this.val$options);
                     break;
                  }
               }
            }
         });
      }

      @Override
      public void notifyChildrenChanged(String var1, Bundle var2) {
         this.this$0.mHandler.post(new Runnable(this, var1, var2) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplBase this$1;
            final Bundle val$options;
            final String val$parentId;

            {
               this.this$1 = var1;
               this.val$parentId = var2;
               this.val$options = var3;
            }

            @Override
            public void run() {
               for (IBinder var2 : this.this$1.this$0.mConnections.keySet()) {
                  MediaBrowserServiceCompat.ConnectionRecord var3 = this.this$1.this$0.mConnections.get(var2);
                  this.this$1.notifyChildrenChangedOnHandler(var3, this.val$parentId, this.val$options);
               }
            }
         });
      }

      void notifyChildrenChangedOnHandler(MediaBrowserServiceCompat.ConnectionRecord var1, String var2, Bundle var3) {
         List var4 = var1.subscriptions.get(var2);
         if (var4 != null) {
            for (Pair var6 : var4) {
               if (MediaBrowserCompatUtils.hasDuplicatedItems(var3, (Bundle)var6.second)) {
                  this.this$0.performLoadChildren(var2, var1, (Bundle)var6.second, var3);
               }
            }
         }
      }

      @Override
      public IBinder onBind(Intent var1) {
         return "android.media.browse.MediaBrowserService".equals(var1.getAction()) ? this.mMessenger.getBinder() : null;
      }

      @Override
      public void onCreate() {
         this.mMessenger = new Messenger(this.this$0.mHandler);
      }

      @Override
      public void setSessionToken(MediaSessionCompat.Token var1) {
         this.this$0.mHandler.post(new Runnable(this, var1) {
            final MediaBrowserServiceCompat.MediaBrowserServiceImplBase this$1;
            final MediaSessionCompat.Token val$token;

            {
               this.this$1 = var1;
               this.val$token = var2;
            }

            @Override
            public void run() {
               Iterator var1 = this.this$1.this$0.mConnections.values().iterator();

               while (var1.hasNext()) {
                  MediaBrowserServiceCompat.ConnectionRecord var2 = (MediaBrowserServiceCompat.ConnectionRecord)var1.next();

                  try {
                     var2.callbacks.onConnect(var2.root.getRootId(), this.val$token, var2.root.getExtras());
                  } catch (RemoteException var4) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Connection for ");
                     var3.append(var2.pkg);
                     var3.append(" is no longer valid.");
                     Log.w("MBServiceCompat", var3.toString());
                     var1.remove();
                  }
               }
            }
         });
      }
   }

   public static class Result<T> {
      private final Object mDebug;
      private boolean mDetachCalled;
      private int mFlags;
      private boolean mSendErrorCalled;
      private boolean mSendResultCalled;

      Result(Object var1) {
         this.mDebug = var1;
      }

      private void checkExtraFields(Bundle var1) {
         if (var1 != null) {
            if (var1.containsKey("android.media.browse.extra.DOWNLOAD_PROGRESS")) {
               float var2 = var1.getFloat("android.media.browse.extra.DOWNLOAD_PROGRESS");
               if (var2 < -1.0E-5F || var2 > 1.00001F) {
                  throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0]");
               }
            }
         }
      }

      public void detach() {
         if (!this.mDetachCalled) {
            if (!this.mSendResultCalled) {
               if (!this.mSendErrorCalled) {
                  this.mDetachCalled = true;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("detach() called when sendError() had already been called for: ");
                  var3.append(this.mDebug);
                  throw new IllegalStateException(var3.toString());
               }
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("detach() called when sendResult() had already been called for: ");
               var2.append(this.mDebug);
               throw new IllegalStateException(var2.toString());
            }
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("detach() called when detach() had already been called for: ");
            var1.append(this.mDebug);
            throw new IllegalStateException(var1.toString());
         }
      }

      int getFlags() {
         return this.mFlags;
      }

      boolean isDone() {
         boolean var1;
         if (!this.mDetachCalled && !this.mSendResultCalled && !this.mSendErrorCalled) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      void onErrorSent(Bundle var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("It is not supported to send an error for ");
         var2.append(this.mDebug);
         throw new UnsupportedOperationException(var2.toString());
      }

      void onProgressUpdateSent(Bundle var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("It is not supported to send an interim update for ");
         var2.append(this.mDebug);
         throw new UnsupportedOperationException(var2.toString());
      }

      void onResultSent(T var1) {
      }

      public void sendError(Bundle var1) {
         if (!this.mSendResultCalled && !this.mSendErrorCalled) {
            this.mSendErrorCalled = true;
            this.onErrorSent(var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("sendError() called when either sendResult() or sendError() had already been called for: ");
            var2.append(this.mDebug);
            throw new IllegalStateException(var2.toString());
         }
      }

      public void sendProgressUpdate(Bundle var1) {
         if (!this.mSendResultCalled && !this.mSendErrorCalled) {
            this.checkExtraFields(var1);
            this.onProgressUpdateSent(var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: ");
            var2.append(this.mDebug);
            throw new IllegalStateException(var2.toString());
         }
      }

      public void sendResult(T var1) {
         if (!this.mSendResultCalled && !this.mSendErrorCalled) {
            this.mSendResultCalled = true;
            this.onResultSent((T)var1);
         } else {
            var1 = new StringBuilder();
            var1.append("sendResult() called when either sendResult() or sendError() had already been called for: ");
            var1.append(this.mDebug);
            throw new IllegalStateException(var1.toString());
         }
      }

      void setFlags(int var1) {
         this.mFlags = var1;
      }
   }

   static class ResultWrapper<T> {
      android.service.media.MediaBrowserService.Result mResultFwk;

      ResultWrapper(android.service.media.MediaBrowserService.Result var1) {
         this.mResultFwk = var1;
      }

      public void detach() {
         this.mResultFwk.detach();
      }

      List<MediaItem> parcelListToItemList(List<Parcel> var1) {
         if (var1 == null) {
            return null;
         } else {
            ArrayList var2 = new ArrayList();

            for (Parcel var3 : var1) {
               var3.setDataPosition(0);
               var2.add((MediaItem)MediaItem.CREATOR.createFromParcel(var3));
               var3.recycle();
            }

            return var2;
         }
      }

      public void sendResult(T var1) {
         if (var1 instanceof List) {
            this.mResultFwk.sendResult(this.parcelListToItemList((List<Parcel>)var1));
         } else if (var1 instanceof Parcel) {
            var1 = var1;
            var1.setDataPosition(0);
            this.mResultFwk.sendResult(MediaItem.CREATOR.createFromParcel(var1));
            var1.recycle();
         } else {
            this.mResultFwk.sendResult(null);
         }
      }
   }

   private class ServiceBinderImpl {
      final MediaBrowserServiceCompat this$0;

      ServiceBinderImpl(MediaBrowserServiceCompat var1) {
         this.this$0 = var1;
      }

      public void addSubscription(String var1, IBinder var2, Bundle var3, MediaBrowserServiceCompat.ServiceCallbacks var4) {
         this.this$0.mHandler.postOrRun(new Runnable(this, var4, var1, var2, var3) {
            final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
            final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
            final String val$id;
            final Bundle val$options;
            final IBinder val$token;

            {
               this.this$1 = var1;
               this.val$callbacks = var2;
               this.val$id = var3;
               this.val$token = var4;
               this.val$options = var5;
            }

            @Override
            public void run() {
               IBinder var1 = this.val$callbacks.asBinder();
               MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.get(var1);
               if (var2 == null) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("addSubscription for callback that isn't registered id=");
                  var3.append(this.val$id);
                  Log.w("MBServiceCompat", var3.toString());
               } else {
                  this.this$1.this$0.addSubscription(this.val$id, var2, this.val$token, this.val$options);
               }
            }
         });
      }

      public void connect(String var1, int var2, int var3, Bundle var4, MediaBrowserServiceCompat.ServiceCallbacks var5) {
         if (this.this$0.isValidPackage(var1, var3)) {
            this.this$0
               .mHandler
               .postOrRun(
                  new Runnable(this, var5, var1, var2, var3, var4) {
                     final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
                     final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
                     final int val$pid;
                     final String val$pkg;
                     final Bundle val$rootHints;
                     final int val$uid;

                     {
                        this.this$1 = var1;
                        this.val$callbacks = var2;
                        this.val$pkg = var3;
                        this.val$pid = var4;
                        this.val$uid = var5;
                        this.val$rootHints = var6;
                     }

                     @Override
                     public void run() {
                        IBinder var1 = this.val$callbacks.asBinder();
                        this.this$1.this$0.mConnections.remove(var1);
                        MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.new ConnectionRecord(
                           this.this$1.this$0, this.val$pkg, this.val$pid, this.val$uid, this.val$rootHints, this.val$callbacks
                        );
                        this.this$1.this$0.mCurConnection = var2;
                        var2.root = this.this$1.this$0.onGetRoot(this.val$pkg, this.val$uid, this.val$rootHints);
                        this.this$1.this$0.mCurConnection = null;
                        if (var2.root == null) {
                           StringBuilder var5 = new StringBuilder();
                           var5.append("No root for client ");
                           var5.append(this.val$pkg);
                           var5.append(" from service ");
                           var5.append(this.getClass().getName());
                           Log.i("MBServiceCompat", var5.toString());

                           try {
                              this.val$callbacks.onConnectFailed();
                           } catch (RemoteException var4) {
                              StringBuilder var6 = new StringBuilder();
                              var6.append("Calling onConnectFailed() failed. Ignoring. pkg=");
                              var6.append(this.val$pkg);
                              Log.w("MBServiceCompat", var6.toString());
                           }
                        } else {
                           try {
                              this.this$1.this$0.mConnections.put(var1, var2);
                              var1.linkToDeath(var2, 0);
                              if (this.this$1.this$0.mSession != null) {
                                 this.val$callbacks.onConnect(var2.root.getRootId(), this.this$1.this$0.mSession, var2.root.getExtras());
                              }
                           } catch (RemoteException var3) {
                              StringBuilder var7 = new StringBuilder();
                              var7.append("Calling onConnect() failed. Dropping client. pkg=");
                              var7.append(this.val$pkg);
                              Log.w("MBServiceCompat", var7.toString());
                              this.this$1.this$0.mConnections.remove(var1);
                           }
                        }
                     }
                  }
               );
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Package/uid mismatch: uid=");
            var6.append(var3);
            var6.append(" package=");
            var6.append(var1);
            throw new IllegalArgumentException(var6.toString());
         }
      }

      public void disconnect(MediaBrowserServiceCompat.ServiceCallbacks var1) {
         this.this$0.mHandler.postOrRun(new Runnable(this, var1) {
            final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
            final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;

            {
               this.this$1 = var1;
               this.val$callbacks = var2;
            }

            @Override
            public void run() {
               IBinder var1 = this.val$callbacks.asBinder();
               MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.remove(var1);
               if (var2 != null) {
                  var2.callbacks.asBinder().unlinkToDeath(var2, 0);
               }
            }
         });
      }

      public void getMediaItem(String var1, ResultReceiver var2, MediaBrowserServiceCompat.ServiceCallbacks var3) {
         if (!TextUtils.isEmpty(var1) && var2 != null) {
            this.this$0.mHandler.postOrRun(new Runnable(this, var3, var1, var2) {
               final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
               final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
               final String val$mediaId;
               final ResultReceiver val$receiver;

               {
                  this.this$1 = var1;
                  this.val$callbacks = var2;
                  this.val$mediaId = var3;
                  this.val$receiver = var4;
               }

               @Override
               public void run() {
                  IBinder var1 = this.val$callbacks.asBinder();
                  MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.get(var1);
                  if (var2 == null) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("getMediaItem for callback that isn't registered id=");
                     var3.append(this.val$mediaId);
                     Log.w("MBServiceCompat", var3.toString());
                  } else {
                     this.this$1.this$0.performLoadItem(this.val$mediaId, var2, this.val$receiver);
                  }
               }
            });
         }
      }

      public void registerCallbacks(MediaBrowserServiceCompat.ServiceCallbacks var1, String var2, int var3, int var4, Bundle var5) {
         this.this$0
            .mHandler
            .postOrRun(
               new Runnable(this, var1, var4, var2, var3, var5) {
                  final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
                  final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
                  final int val$pid;
                  final String val$pkg;
                  final Bundle val$rootHints;
                  final int val$uid;

                  {
                     this.this$1 = var1;
                     this.val$callbacks = var2;
                     this.val$uid = var3;
                     this.val$pkg = var4;
                     this.val$pid = var5;
                     this.val$rootHints = var6;
                  }

                  @Override
                  public void run() {
                     IBinder var4 = this.val$callbacks.asBinder();
                     this.this$1.this$0.mConnections.remove(var4);
                     Iterator var5 = this.this$1.this$0.mPendingConnections.iterator();

                     MediaBrowserServiceCompat.ConnectionRecord var2;
                     while (true) {
                        boolean var1 = var5.hasNext();
                        var2 = null;
                        Object var3 = null;
                        if (!var1) {
                           break;
                        }

                        MediaBrowserServiceCompat.ConnectionRecord var6 = (MediaBrowserServiceCompat.ConnectionRecord)var5.next();
                        if (var6.uid == this.val$uid) {
                           label28: {
                              if (!TextUtils.isEmpty(this.val$pkg)) {
                                 var2 = (MediaBrowserServiceCompat.ConnectionRecord)var3;
                                 if (this.val$pid > 0) {
                                    break label28;
                                 }
                              }

                              var2 = this.this$1.this$0.new ConnectionRecord(
                                 this.this$1.this$0, var6.pkg, var6.pid, var6.uid, this.val$rootHints, this.val$callbacks
                              );
                           }

                           var5.remove();
                           break;
                        }
                     }

                     MediaBrowserServiceCompat.ConnectionRecord var8 = var2;
                     if (var2 == null) {
                        var8 = this.this$1.this$0.new ConnectionRecord(
                           this.this$1.this$0, this.val$pkg, this.val$pid, this.val$uid, this.val$rootHints, this.val$callbacks
                        );
                     }

                     this.this$1.this$0.mConnections.put(var4, var8);

                     try {
                        var4.linkToDeath(var8, 0);
                     } catch (RemoteException var7) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                     }
                  }
               }
            );
      }

      public void removeSubscription(String var1, IBinder var2, MediaBrowserServiceCompat.ServiceCallbacks var3) {
         this.this$0.mHandler.postOrRun(new Runnable(this, var3, var1, var2) {
            final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
            final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
            final String val$id;
            final IBinder val$token;

            {
               this.this$1 = var1;
               this.val$callbacks = var2;
               this.val$id = var3;
               this.val$token = var4;
            }

            @Override
            public void run() {
               IBinder var1 = this.val$callbacks.asBinder();
               MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.get(var1);
               if (var2 == null) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("removeSubscription for callback that isn't registered id=");
                  var4.append(this.val$id);
                  Log.w("MBServiceCompat", var4.toString());
               } else {
                  if (!this.this$1.this$0.removeSubscription(this.val$id, var2, this.val$token)) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("removeSubscription called for ");
                     var3.append(this.val$id);
                     var3.append(" which is not subscribed");
                     Log.w("MBServiceCompat", var3.toString());
                  }
               }
            }
         });
      }

      public void search(String var1, Bundle var2, ResultReceiver var3, MediaBrowserServiceCompat.ServiceCallbacks var4) {
         if (!TextUtils.isEmpty(var1) && var3 != null) {
            this.this$0.mHandler.postOrRun(new Runnable(this, var4, var1, var2, var3) {
               final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
               final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
               final Bundle val$extras;
               final String val$query;
               final ResultReceiver val$receiver;

               {
                  this.this$1 = var1;
                  this.val$callbacks = var2;
                  this.val$query = var3;
                  this.val$extras = var4;
                  this.val$receiver = var5;
               }

               @Override
               public void run() {
                  IBinder var1 = this.val$callbacks.asBinder();
                  MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.get(var1);
                  if (var2 == null) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("search for callback that isn't registered query=");
                     var3.append(this.val$query);
                     Log.w("MBServiceCompat", var3.toString());
                  } else {
                     this.this$1.this$0.performSearch(this.val$query, this.val$extras, var2, this.val$receiver);
                  }
               }
            });
         }
      }

      public void sendCustomAction(String var1, Bundle var2, ResultReceiver var3, MediaBrowserServiceCompat.ServiceCallbacks var4) {
         if (!TextUtils.isEmpty(var1) && var3 != null) {
            this.this$0.mHandler.postOrRun(new Runnable(this, var4, var1, var2, var3) {
               final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
               final String val$action;
               final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;
               final Bundle val$extras;
               final ResultReceiver val$receiver;

               {
                  this.this$1 = var1;
                  this.val$callbacks = var2;
                  this.val$action = var3;
                  this.val$extras = var4;
                  this.val$receiver = var5;
               }

               @Override
               public void run() {
                  IBinder var1 = this.val$callbacks.asBinder();
                  MediaBrowserServiceCompat.ConnectionRecord var2 = this.this$1.this$0.mConnections.get(var1);
                  if (var2 == null) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("sendCustomAction for callback that isn't registered action=");
                     var3.append(this.val$action);
                     var3.append(", extras=");
                     var3.append(this.val$extras);
                     Log.w("MBServiceCompat", var3.toString());
                  } else {
                     this.this$1.this$0.performCustomAction(this.val$action, this.val$extras, var2, this.val$receiver);
                  }
               }
            });
         }
      }

      public void unregisterCallbacks(MediaBrowserServiceCompat.ServiceCallbacks var1) {
         this.this$0.mHandler.postOrRun(new Runnable(this, var1) {
            final MediaBrowserServiceCompat.ServiceBinderImpl this$1;
            final MediaBrowserServiceCompat.ServiceCallbacks val$callbacks;

            {
               this.this$1 = var1;
               this.val$callbacks = var2;
            }

            @Override
            public void run() {
               IBinder var2 = this.val$callbacks.asBinder();
               MediaBrowserServiceCompat.ConnectionRecord var1 = this.this$1.this$0.mConnections.remove(var2);
               if (var1 != null) {
                  var2.unlinkToDeath(var1, 0);
               }
            }
         });
      }
   }

   private interface ServiceCallbacks {
      IBinder asBinder();

      void onConnect(String var1, MediaSessionCompat.Token var2, Bundle var3) throws RemoteException;

      void onConnectFailed() throws RemoteException;

      void onLoadChildren(String var1, List<MediaBrowserCompat.MediaItem> var2, Bundle var3, Bundle var4) throws RemoteException;
   }

   private static class ServiceCallbacksCompat implements MediaBrowserServiceCompat.ServiceCallbacks {
      final Messenger mCallbacks;

      ServiceCallbacksCompat(Messenger var1) {
         this.mCallbacks = var1;
      }

      private void sendRequest(int var1, Bundle var2) throws RemoteException {
         Message var3 = Message.obtain();
         var3.what = var1;
         var3.arg1 = 2;
         var3.setData(var2);
         this.mCallbacks.send(var3);
      }

      @Override
      public IBinder asBinder() {
         return this.mCallbacks.getBinder();
      }

      @Override
      public void onConnect(String var1, MediaSessionCompat.Token var2, Bundle var3) throws RemoteException {
         Bundle var4 = var3;
         if (var3 == null) {
            var4 = new Bundle();
         }

         var4.putInt("extra_service_version", 2);
         var3 = new Bundle();
         var3.putString("data_media_item_id", var1);
         var3.putParcelable("data_media_session_token", var2);
         var3.putBundle("data_root_hints", var4);
         this.sendRequest(1, var3);
      }

      @Override
      public void onConnectFailed() throws RemoteException {
         this.sendRequest(2, null);
      }

      @Override
      public void onLoadChildren(String var1, List<MediaBrowserCompat.MediaItem> var2, Bundle var3, Bundle var4) throws RemoteException {
         Bundle var5 = new Bundle();
         var5.putString("data_media_item_id", var1);
         var5.putBundle("data_options", var3);
         var5.putBundle("data_notify_children_changed_options", var4);
         if (var2 != null) {
            ArrayList var6;
            if (var2 instanceof ArrayList) {
               var6 = (ArrayList)var2;
            } else {
               var6 = new ArrayList(var2);
            }

            var5.putParcelableArrayList("data_media_item_list", var6);
         }

         this.sendRequest(3, var5);
      }
   }

   private final class ServiceHandler extends Handler {
      private final MediaBrowserServiceCompat.ServiceBinderImpl mServiceBinderImpl;
      final MediaBrowserServiceCompat this$0;

      ServiceHandler(MediaBrowserServiceCompat var1) {
         this.this$0 = var1;
         this.mServiceBinderImpl = var1.new ServiceBinderImpl(var1);
      }

      public void handleMessage(Message var1) {
         Bundle var2 = var1.getData();
         switch (var1.what) {
            case 1:
               Bundle var8 = var2.getBundle("data_root_hints");
               MediaSessionCompat.ensureClassLoader(var8);
               this.mServiceBinderImpl
                  .connect(
                     var2.getString("data_package_name"),
                     var2.getInt("data_calling_pid"),
                     var2.getInt("data_calling_uid"),
                     var8,
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            case 2:
               this.mServiceBinderImpl.disconnect(new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo));
               break;
            case 3:
               Bundle var7 = var2.getBundle("data_options");
               MediaSessionCompat.ensureClassLoader(var7);
               this.mServiceBinderImpl
                  .addSubscription(
                     var2.getString("data_media_item_id"),
                     BundleCompat.getBinder(var2, "data_callback_token"),
                     var7,
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            case 4:
               this.mServiceBinderImpl
                  .removeSubscription(
                     var2.getString("data_media_item_id"),
                     BundleCompat.getBinder(var2, "data_callback_token"),
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            case 5:
               this.mServiceBinderImpl
                  .getMediaItem(
                     var2.getString("data_media_item_id"),
                     (ResultReceiver)var2.getParcelable("data_result_receiver"),
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            case 6:
               Bundle var6 = var2.getBundle("data_root_hints");
               MediaSessionCompat.ensureClassLoader(var6);
               this.mServiceBinderImpl
                  .registerCallbacks(
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo),
                     var2.getString("data_package_name"),
                     var2.getInt("data_calling_pid"),
                     var2.getInt("data_calling_uid"),
                     var6
                  );
               break;
            case 7:
               this.mServiceBinderImpl.unregisterCallbacks(new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo));
               break;
            case 8:
               Bundle var5 = var2.getBundle("data_search_extras");
               MediaSessionCompat.ensureClassLoader(var5);
               this.mServiceBinderImpl
                  .search(
                     var2.getString("data_search_query"),
                     var5,
                     (ResultReceiver)var2.getParcelable("data_result_receiver"),
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            case 9:
               Bundle var3 = var2.getBundle("data_custom_action_extras");
               MediaSessionCompat.ensureClassLoader(var3);
               this.mServiceBinderImpl
                  .sendCustomAction(
                     var2.getString("data_custom_action"),
                     var3,
                     (ResultReceiver)var2.getParcelable("data_result_receiver"),
                     new MediaBrowserServiceCompat.ServiceCallbacksCompat(var1.replyTo)
                  );
               break;
            default:
               StringBuilder var4 = new StringBuilder();
               var4.append("Unhandled message: ");
               var4.append(var1);
               var4.append("\n  Service version: ");
               var4.append(2);
               var4.append("\n  Client version: ");
               var4.append(var1.arg1);
               Log.w("MBServiceCompat", var4.toString());
         }
      }

      public void postOrRun(Runnable var1) {
         if (Thread.currentThread() == this.getLooper().getThread()) {
            var1.run();
         } else {
            this.post(var1);
         }
      }

      public boolean sendMessageAtTime(Message var1, long var2) {
         Bundle var5 = var1.getData();
         var5.setClassLoader(MediaBrowserCompat.class.getClassLoader());
         var5.putInt("data_calling_uid", Binder.getCallingUid());
         int var4 = Binder.getCallingPid();
         if (var4 > 0) {
            var5.putInt("data_calling_pid", var4);
         } else if (!var5.containsKey("data_calling_pid")) {
            var5.putInt("data_calling_pid", -1);
         }

         return super.sendMessageAtTime(var1, var2);
      }
   }
}
