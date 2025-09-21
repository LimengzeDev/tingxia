package io.objectbox.exception;

class DbExceptionListenerJni {
   static native void nativeCancelCurrentException();

   static native void nativeThrowException(long var0, int var2);
}
