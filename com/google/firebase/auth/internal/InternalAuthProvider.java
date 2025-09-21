package com.google.firebase.auth.internal;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.internal.InternalTokenProvider;

public interface InternalAuthProvider extends InternalTokenProvider {
   void addIdTokenListener(IdTokenListener var1);

   @Override
   Task<GetTokenResult> getAccessToken(boolean var1);

   @Override
   String getUid();

   void removeIdTokenListener(IdTokenListener var1);
}
