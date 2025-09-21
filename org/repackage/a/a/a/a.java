package org.repackage.a.a.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public interface a extends IInterface {
   public abstract static class a extends Binder implements org.repackage.a.a.a.a {
      public static org.repackage.a.a.a.a a(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.heytap.openid.IOpenID");
            return (org.repackage.a.a.a.a)(var1 != null && var1 instanceof org.repackage.a.a.a.a
               ? (org.repackage.a.a.a.a)var1
               : new org.repackage.a.a.a.a.a.a(var0));
         }
      }

      private static class a implements org.repackage.a.a.a.a {
         public IBinder a;

         public a(IBinder var1) {
            this.a = var1;
         }

         public String a(String var1, String var2, String var3) {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("com.heytap.openid.IOpenID");
               var4.writeString(var1);
               var4.writeString(var2);
               var4.writeString(var3);
               this.a.transact(1, var4, var5, 0);
               var5.readException();
               var1 = var5.readString();
            } finally {
               var5.recycle();
               var4.recycle();
            }

            return var1;
         }

         public IBinder asBinder() {
            return this.a;
         }
      }
   }
}
