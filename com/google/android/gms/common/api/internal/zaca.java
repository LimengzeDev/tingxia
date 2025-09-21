package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public interface zaca {
   ConnectionResult zab();

   ConnectionResult zac(long var1, TimeUnit var3);

   ConnectionResult zad(Api<?> var1);

   <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zae(T var1);

   <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zaf(T var1);

   void zaq();

   void zar();

   void zas(String var1, FileDescriptor var2, PrintWriter var3, String[] var4);

   void zat();

   void zau();

   boolean zaw();

   boolean zax();

   boolean zay(SignInConnectionListener var1);
}
