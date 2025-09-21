package com.one.yfoo.host.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

public class ActivityUtils {
   public static Activity scanForActivity(Context var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Activity) {
         return (Activity)var0;
      } else {
         return var0 instanceof ContextWrapper ? scanForActivity(((ContextWrapper)var0).getBaseContext()) : null;
      }
   }
}
