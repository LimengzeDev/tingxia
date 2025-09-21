package androidx.media;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;

public final class MediaSessionManager {
   static final boolean DEBUG = Log.isLoggable("MediaSessionManager", 3);
   static final String TAG = "MediaSessionManager";
   private static final Object sLock = new Object();
   private static volatile MediaSessionManager sSessionManager;
   MediaSessionManager.MediaSessionManagerImpl mImpl;

   private MediaSessionManager(Context var1) {
      if (VERSION.SDK_INT >= 28) {
         this.mImpl = new MediaSessionManagerImplApi28(var1);
      } else if (VERSION.SDK_INT >= 21) {
         this.mImpl = new MediaSessionManagerImplApi21(var1);
      } else {
         this.mImpl = new MediaSessionManagerImplBase(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static MediaSessionManager getSessionManager(Context var0) {
      if (var0 != null) {
         Object var1 = sLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            try {
               if (sSessionManager == null) {
                  MediaSessionManager var2 = new MediaSessionManager(var0.getApplicationContext());
                  sSessionManager = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label104;
            }

            label101:
            try {
               MediaSessionManager var16 = sSessionManager;
               // $VF: monitorexit
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label101;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      } else {
         throw new IllegalArgumentException("context cannot be null");
      }
   }

   Context getContext() {
      return this.mImpl.getContext();
   }

   public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfo var1) {
      if (var1 != null) {
         return this.mImpl.isTrustedForMediaControl(var1.mImpl);
      } else {
         throw new IllegalArgumentException("userInfo should not be null");
      }
   }

   interface MediaSessionManagerImpl {
      Context getContext();

      boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl var1);
   }

   public static final class RemoteUserInfo {
      public static final String LEGACY_CONTROLLER = "android.media.session.MediaController";
      public static final int UNKNOWN_PID = -1;
      public static final int UNKNOWN_UID = -1;
      MediaSessionManager.RemoteUserInfoImpl mImpl;

      public RemoteUserInfo(android.media.session.MediaSessionManager.RemoteUserInfo var1) {
         String var2 = MediaSessionManagerImplApi28.RemoteUserInfoImplApi28.getPackageName(var1);
         Objects.requireNonNull(var2, "package shouldn't be null");
         if (!TextUtils.isEmpty(var2)) {
            this.mImpl = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(var1);
         } else {
            throw new IllegalArgumentException("packageName should be nonempty");
         }
      }

      public RemoteUserInfo(String var1, int var2, int var3) {
         Objects.requireNonNull(var1, "package shouldn't be null");
         if (!TextUtils.isEmpty(var1)) {
            if (VERSION.SDK_INT >= 28) {
               this.mImpl = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(var1, var2, var3);
            } else {
               this.mImpl = new MediaSessionManagerImplBase.RemoteUserInfoImplBase(var1, var2, var3);
            }
         } else {
            throw new IllegalArgumentException("packageName should be nonempty");
         }
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return !(var1 instanceof MediaSessionManager.RemoteUserInfo) ? false : this.mImpl.equals(((MediaSessionManager.RemoteUserInfo)var1).mImpl);
         }
      }

      public String getPackageName() {
         return this.mImpl.getPackageName();
      }

      public int getPid() {
         return this.mImpl.getPid();
      }

      public int getUid() {
         return this.mImpl.getUid();
      }

      @Override
      public int hashCode() {
         return this.mImpl.hashCode();
      }
   }

   interface RemoteUserInfoImpl {
      String getPackageName();

      int getPid();

      int getUid();
   }
}
