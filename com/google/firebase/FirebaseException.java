package com.google.firebase;

import com.google.android.gms.common.internal.Preconditions;

public class FirebaseException extends Exception {
   @Deprecated
   protected FirebaseException() {
   }

   public FirebaseException(String var1) {
      Preconditions.checkNotEmpty(var1, "Detail message must not be empty");
      super(var1);
   }

   public FirebaseException(String var1, Throwable var2) {
      Preconditions.checkNotEmpty(var1, "Detail message must not be empty");
      super(var1, var2);
   }
}
