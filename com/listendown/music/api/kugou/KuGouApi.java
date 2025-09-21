package com.listendown.music.api.kugou

import com.google.gson.JsonArray
import com.listendown.music.api.callback.LyricCallback
import com.listendown.music.api.callback.MusicArrayListCallback
import com.listendown.music.api.callback.PlayUrlCallback
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList
import java.util.HashMap

object KuGouApi private constructor() {
   @JvmStatic
   public KuGouApi INSTANCE = new KuGouApi();

   public final var HOST: String = ""
      internal set
   public final var TAG: String = "KuGouApi"
      internal set
   public final var map: HashMap<String, String>
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(573);
      var var0: HashMap = new HashMap();
      map = var0;
      var0.put("Cache-Control", "no-cache");
      map.put("Pragma", "no-cache");
      map.put("Referer", "https://www.kugou.com/");
      map.put(
         "Cookie",
         "kg_mid=54b185247d6c41a0d01c9bba24d866fc; kg_dfid=1JcEzS0Z8M8w2t3lix1JmQel; kg_dfid_collect=d41d8cd98f00b204e9800998ecf8427e; Hm_lvt_aedee6983d4cfc62f509129360d6bb3d=1690182947; OUTFOX_SEARCH_USER_ID_NCOO=1375747640.799145; kg_mid_temp=54b185247d6c41a0d01c9bba24d866fc; KuGoo=KugooID=56949678&KugooPwd=61C2FEA377F7C47614129FACB48AF695&NickName=%u0045%u0074%u0068%u0061%u006e&Pic=http://imge.kugou.com/kugouicon/165/20221122/20221122194554930891.jpg&RegState=1&RegFrom=&t=238439b36d9cae0bb27f107d109a8804798d7896c6ec992f73714bcc27731762&a_id=1014&ct=1690249176&UserName=%u0071%u0071%u0039%u0036%u0033%u0038%u0038%u0033%u0039%u0032%u0039&t1=; KugooID=56949678; t=238439b36d9cae0bb27f107d109a8804798d7896c6ec992f73714bcc27731762; a_id=1014; UserName=qq963883929; mid=54b185247d6c41a0d01c9bba24d866fc; dfid=1JcEzS0Z8M8w2t3lix1JmQel; Hm_lpvt_aedee6983d4cfc62f509129360d6bb3d=1690249284"
      );
   }


   private fun getLyric(id: String, accesskey: String, callback: LyricCallback) {
   }

   @JvmStatic
   fun `search$lambda-0`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   public fun getLyric(music: Music, callback: LyricCallback) {
   }

   public fun getMusicUrl(music: Music, succeed: (String) -> Unit, fail: () -> Unit) {
   }

   public fun getMusicUrl2(hash: String, callback: PlayUrlCallback) {
   }

   public fun getMusicUrlHighSoundQuality(hash: String, succeed: (JsonArray) -> Unit, fail: () -> Unit) {
   }

   public fun search(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }
}
