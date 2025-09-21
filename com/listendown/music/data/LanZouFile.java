package com.listendown.music.data

import com.nmmedit.protect.NativeUtil

data class LanZouFile(name: String, size: String, icon: String, appId: String, time: String) {
   public final val appId: String
   public final val icon: String
   public final val name: String
   public final val size: String
   public final val time: String

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(260);
   }

   init {
      this.name = var1;
      this.size = var2;
      this.icon = var3;
      this.appId = var4;
      this.time = var5;
   }

   public operator fun component1(): String {
   }

   public operator fun component2(): String {
   }

   public operator fun component3(): String {
   }

   public operator fun component4(): String {
   }

   public operator fun component5(): String {
   }

   public fun copy(name: String, size: String, icon: String, appId: String, time: String): LanZouFile {
   }

   public override operator fun equals(other: Any?): Boolean {
   }

   public override fun hashCode(): Int {
   }

   public override fun toString(): String {
   }
}
