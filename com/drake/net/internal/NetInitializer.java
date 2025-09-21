package com.drake.net.internal

import android.content.Context
import androidx.startup.Initializer
import com.drake.net.NetConfig
import java.util.ArrayList

internal class NetInitializer : Initializer<Unit> {
   public open fun create(context: Context) {
      NetConfig.INSTANCE.setApp(var1);
   }

   public override fun dependencies(): MutableList<Class<out Initializer<*>>> {
      return new ArrayList<>();
   }
}
