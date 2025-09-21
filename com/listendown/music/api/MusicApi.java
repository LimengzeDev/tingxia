package com.listendown.music.api

import com.nmmedit.protect.NativeUtil
import kotlin.jvm.functions.Function2

object MusicApi private constructor() {
   @JvmStatic
   public MusicApi INSTANCE = new MusicApi();

   private const val TAG: String = "MusicApi"
   private final var url: String = ""
      private final get() {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(777);
   }


   @JvmStatic
   fun `getData$lambda-1`(var0: MusicApi.MusicApiCallBack, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getData$lambda-1$lambda-0`(var0: java.lang.String, var1: MusicApi.MusicApiCallBack, var2: Int)

   @JvmStatic
   fun `getDataKt$lambda-3`(var0: Function2, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getDataKt$lambda-3$lambda-2`(var0: java.lang.String, var1: Function2, var2: Int)

   @JvmStatic
   fun `getDataKtTest$lambda-4`(var0: Function2, var1: java.lang.String, var2: Int)

   private fun postData(musicType: String, apiParam: String): String {
   }

   public fun getData(musicType: String, apiParam: String, callBack: com.listendown.music.api.MusicApi.MusicApiCallBack) {
   }

   public fun getDataKt(musicType: String, apiParam: String, callBack: (String, Int) -> Unit) {
   }

   public fun getDataKtTest(musicType: String, apiParam: String, callBack: (String, Int) -> Unit) {
   }

   interface MusicApiCallBack {
      public abstract fun onCallBack(body: String, code: Int) {
      }
   }
}
