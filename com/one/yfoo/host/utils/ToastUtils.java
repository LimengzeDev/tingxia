package com.one.yfoo.host.utils;

import android.content.Context;
import android.widget.Toast;

public class ToastUtils {
   public static void toast(Context var0, String var1) {
      Toast.makeText(var0, var1, 0).show();
   }
}
