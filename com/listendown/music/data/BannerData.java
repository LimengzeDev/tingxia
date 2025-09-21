package com.listendown.music.data

import com.nmmedit.protect.NativeUtil

data class BannerData(coverUrl: String, url: String, name: String, icon: String, isAd: Boolean, actionName: String) {
   public final var actionName: String
      internal set
   public final val coverUrl: String
   public final val icon: String
   public final var isAd: Boolean
      internal set
   public final val name: String
   public final val url: String

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(664);
   }

   fun BannerData() {
      this(null, null, null, null, false, null, 63, null);
   }

   init {
      this.coverUrl = var1;
      this.url = var2;
      this.name = var3;
      this.icon = var4;
      this.isAd = var5;
      this.actionName = var6;
   }

   public operator fun component1(): String {
   }

   public operator fun component2(): String {
   }

   public operator fun component3(): String {
   }

   public operator fun component4(): String {
   }

   public operator fun component5(): Boolean {
   }

   public operator fun component6(): String {
   }

   public fun copy(coverUrl: String, url: String, name: String, icon: String, isAd: Boolean, actionName: String): BannerData {
   }

   public override operator fun equals(other: Any?): Boolean {
   }

   public override fun hashCode(): Int {
   }

   public override fun toString(): String {
   }
}
