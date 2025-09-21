package com.xieqing.yfoo.nativesecurity;

import android.app.Activity;
import android.content.Context;
import com.nmmedit.protect.NativeUtil;
import java.util.HashMap;

public class SecurityJNI {
   static {
      NativeUtil.classes2Init0(477);
      System.loadLibrary("native-security");
   }

   private static native void nativeCall(int var0);

   public static native void nativeCallBack(long var0);

   public static native String nativeDecrypt(String var0);

   public static native String nativeEncrypt(String var0);

   public static native String nativeGET(String var0, boolean var1);

   public static native String nativeGETWithHeader(String var0, HashMap<String, String> var1, boolean var2);

   public static native void nativeInit(Context var0);

   public static native String nativePOST(String var0, String var1, boolean var2);

   public static native String nativePOSTWithHeader(String var0, String var1, HashMap<String, String> var2, boolean var3);

   public static native boolean nativePing(String var0);

   public static native void oOO0000OOooO0(Context var0, String var1);

   public static native String oOO0000OoOoO0(Context var0);

   public static native int oOO0000OoooO0(Context var0);

   public static native Object oOO000OOoooO0();

   public static native String oOO00O0O0OoO0(Context var0);

   public static native Class oOO00o0OoooO0(String var0);

   public static native String oOo00o0O0OoO0(String var0);

   public static native void onActivityResume(Activity var0);
}
