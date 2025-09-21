package com.google.firebase.appcheck.interop;

import com.google.android.gms.tasks.Task;
import com.google.firebase.appcheck.AppCheckTokenResult;

public interface InternalAppCheckTokenProvider {
   void addAppCheckTokenListener(AppCheckTokenListener var1);

   Task<AppCheckTokenResult> getToken(boolean var1);

   void removeAppCheckTokenListener(AppCheckTokenListener var1);
}
