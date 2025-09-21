package com.listendown.music.data

import com.nmmedit.protect.NativeUtil

data class LanZouDir(name: String, appId: String) {
   public final val appId: String
   public final val name: String

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(470);
   }

   init {
      this.name = var1;
      this.appId = var2;
   }

   public operator fun component1(): String {
   }

   public operator fun component2(): String {
   }

   public fun copy(name: String, appId: String): LanZouDir {
   }

   public override operator fun equals(other: Any?): Boolean {
   }

   public override fun hashCode(): Int {
   }

   public override fun toString(): String {
   }
}
