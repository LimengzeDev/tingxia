package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager.RemoteUserInfo;

class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {
   android.media.session.MediaSessionManager mObject;

   MediaSessionManagerImplApi28(Context var1) {
      super(var1);
      this.mObject = (android.media.session.MediaSessionManager)var1.getSystemService("media_session");
   }

   @Override
   public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl var1) {
      return super.isTrustedForMediaControl(var1);
   }

   static final class RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase.RemoteUserInfoImplBase {
      final RemoteUserInfo mObject;

      RemoteUserInfoImplApi28(RemoteUserInfo var1) {
         super(var1.getPackageName(), var1.getPid(), var1.getUid());
         this.mObject = var1;
      }

      RemoteUserInfoImplApi28(String var1, int var2, int var3) {
         super(var1, var2, var3);
         this.mObject = new RemoteUserInfo(var1, var2, var3);
      }

      static String getPackageName(RemoteUserInfo var0) {
         return var0.getPackageName();
      }
   }
}
