package com.listendown.music.api

import com.google.gson.JsonArray
import com.nmmedit.protect.NativeUtil
import java.util.HashMap

object NetEaseCloudApi private constructor() {
   @JvmStatic
   public NetEaseCloudApi INSTANCE = new NetEaseCloudApi();

   public final var HOST: String = ""
      internal set
   public final var HOST2: String = ""
      private set
   public final var commentMusic: String
      private set
   public final var cookie: String =
      "NMTID=00OsbAZ-3wW-4ZqcUygiSA4Ch6aLIgAAAGHbydEOQ; _ntes_nuid=0eca4bc77233132d45036640f662d828; WM_TID=bI1qIwFUeERAAAFUEBZrL9q7yuI%2BZvuW; OUTFOX_SEARCH_USER_ID_NCOO=839233668.3258647; vinfo_n_f_l_n3=b2dc325e82e2bc51.1.0.1624434557156.0.1624434565661; _ntes_nnid=0eca4bc77233132d45036640f662d828,1646376335556; P_INFO=13126090669|1647066710|0|study|00&99|gud&1645077947&music#gud&440100#10#0#0|&0||13126090669; __snaker__id=Iip1JQDg3AMBqr2N; _9755xjdesxxd_=32; ntes_kaola_ad=1; gdxidpyhxdE=j%2FbTTVeHpMq%2Bqd1p%2BbiVbPyKAsrACc%2FpXfk6Q6DkXH%2B9bqDx9%2FG2JX6kn5ifN3DWNVAG7Vd2krPzNj2%2Ff9S%5CXHQ62lh9RLN%2BQh%5CUnvyfTW8dGUwbqvlxyWoW6SuhHxocwA1KPQSn8xP07Ube%5CeZQShbpLhkv3h92CId%2FmJI9rs0zPSn2%3A1653877916452; __csrf=023997bdaabe4c7e8081664be3f4b0bd; __remember_me=true; MUSIC_U=5d5843ce6bfe31ce7e8657ca39441fbe99f997601ba68c44d62e3734d5f5ccec519e07624a9f005374ebfa3006384e39dcfdf1652d53fd3f9dd917fbc052e791cf92cf76d152e608d4dbf082a8813684; _iuqxldmzr_=32; JSESSIONID-WYYY=PKFyaJRGwp5UldhaD9EJg6%5C903gm0J17Nua5bzlM5FdpOjxalHA2UOO2rNRVSRNOTrY0cf%2FGYVdWMtTIH7ojO%2BFJUp9OyVPaCkusHD%2Fgeut%2BUWKPH2pxgTjutntpRHiN%5CqpuFcb%2BxEpF%5CtU6Xutdm1ll2d0nqY57w8p1m%2B2E%5CWjyoF71%3A1654917639868; WM_NI=E9%2BnLrtGa7OD661D5litiZL4w%2F4O%2F5JtR4zHKWGXLZabiSu%2FUocjtY3ZjMhwREBiuj0crfZOzaGUXRa9CaSI%2BTB%2F3VCKIa6A4i127AIbaKfTSaD4Edm%2FKVcozUPbq%2BXjSXk%3D; WM_NIKE=9ca17ae2e6ffcda170e2e6eed7ea67f7a7feb7e939e9eb8fa6c45b978e9a83c44af2968bd3cd7fa79fb789cf2af0fea7c3b92a87e7e58fcf7ab899afd8ce50f6eaffa5b868abaca7bbcf40b5f1fcb0ae3f8aac9ed5f944898989b9cf52a3bea7b4f82597b1ad8bf753f186a6aeeb7d929b8e8af862f4bdbe87d945babf89b6db5aa3e78d82d243e98c8ed0b25e81958782b54bf8b7ffd3b64b8bbeaface56091bf8cd5c870aff185b7e265ba8ba083f4219cb69db9ea37e2a3"
         internal set
   public final var cookie2: String =
      "unisdk_udid=b0c3e1dc75aa0c900eaf8249bb8ee96b; P_INFO=\"qq963883929@163.com|1676045085|0|unireg|00&99|null&null&null#gud&442000#10#0#0|&0||qq963883929@163.com\"; WEVNSM=1.0.0; WNMCID=aryqmq.1676045094287.01.0; _ntes_nnid=0eca4bc77233132d45036640f662d828,1678331052368; NMTID=00OXa3ocMSkdU_690OVoZF9PiZyChsAAAGGxFN_lA; FPTOKEN=8s863QDi+2b8Iyusqvh1QmrjLyfNnvWJobVguRt2REm7P0D0WD17cbYthlyZCxAMbBVqehW3mMTUFPzaV+UcWD7CES+Aukjg88ReJrE6X65y2UvAj/e/5/mCrhqLU6Qk+vttLxU30OdZC8LcmMA6qTJW7+jreObRIR8qa9N5BoACXUVuYp3+fL0kK5zd+Hz7Z5Q5KB2wGiE0InZEzMeZ+e/OcTU/nlAGfi0X57JMIjemCj+zg1k0+4Y4+sjSJ1ysbfbslfhD8ZGnev/4YVX6/aHJUmz4KCoWuKR264EtRCMjHsx98JxxrDTzpCyTZKx/pCr59xVoNliKNQLRWhP49xrmkf4MDZQ8LaJMyC7s0vFJkiuogr4rzuUhTPuhPLweIxsrWks3y/GfENUPJDVL1A==|lIcjiDQWFaj4Ym5pYgXrR89twqPZvbqoFF7PUbcImgU=|10|e52836babcedc81310858a1a0cb960f0; JSESSIONID-WYYY=%2Bj0Z7ctxSaZ8q4fwiJt9YUmC0Q0%5CHVsUoZ%5CjTjP1FjWvkhaxF9et32o4m8ffkv61DnQ50%2Bwi%2F1pzpfaDKnK5eIRk9EhMACUm6DDOc6womQEtgti5GBygf0HgzP4%2BEy1mlT%2BDGRGx9WF38U4IJEFDEAfxPDtzSI%2BSrVrc5g0TtYl3FMza%3A1681199709600; _iuqxldmzr_=33; __snaker__id=r9qkiFVakAP2TaFb; WM_NI=7nd7HadXm95CJBlu%2Ff9apMptJ%2B926mGlqfBfelwoI%2Bl6Fl9UY7mslcgJXWYOqvaETRQ8PlM9L4kwCwEJhEbJ5318j3FwVLaUpNmhitDIadF8SNITduWCNGCD8Pr6gOP2NEQ%3D; WM_NIKE=9ca17ae2e6ffcda170e2e6ee99c7448daaf982d659aceb8eb6d54b928f9fadc85caba7bbb5f04bbcb3a3b9aa2af0fea7c3b92af5b2acd8cb6ba888a3dab8498a9ea496ae6efbbfc0aef3808af5f7d3b56785b4bf87c16ea7b4b990cc21b0ea8a8dbc5f9be9a394ef69a59698b8dc45b3aaafa6d75a93e8a08dd03390eca598c27d8796a8a6e142f7edffd9e93986a99aade45fb492a389ec808897af85c534919287b5e77f959d82a8c250fc90bed7e64594ee82a6d437e2a3; WM_TID=A6b9MTrDFmBBVUUQFBfFOz3rSzVlnzG7; gdxidpyhxdE=ujR0cYS7TzQ8jz%2FNQ4XAQ1N2IVgmJz0mKWH4XhWezXY4ugNwmD78B1NsRxN02fCXCeCmUxhBxgp9jygSZOU3%2FH%5Ce6p3Za7i2WyJklgIND5t1aU4Bco4B4G8dDyZDIkU%2BoY9g2y42azUBv2%2FOuvJ0I9044C%2BKXvgzmmAQuLcPwtLl9r%2BL%3A1681198811366; YD00000558929251%3AWM_NI=swg4gwgxM4QEqm1SanL20%2BBvncjZ%2FYFYJq5IL19n3Fdpy4RfxdZ6AjCDN%2FsekXqPXqoIYsHfivRe9%2B%2BNkoDbGx1%2FAKAk0uke5qYrECBDLhlMSwVwMa3fWEsQx6gD%2BtApTXI%3D; YD00000558929251%3AWM_NIKE=9ca17ae2e6ffcda170e2e6eea2d443bb9bbed7e67281a88ab2d85b838b9ab0c541bbeebab4e95eacb0bad7f72af0fea7c3b92ab1a9a9d5e67da5a883d5d44fb3b3ffb4e46690ee00ccc17eaebda6bbae5386878692b84390eff78fb24ea8b0b7d5d16ebcbc96d7c462819c82d0f26fa988bfb1db7bad979794cb6eabaa9e86bc21e992a590c76a85a8ffd0c44183b50096ea6ff7af9793c849829c8489ef4791a99a98d06bf1ba99a6f25bbceaa9a5aa8083b09cb9cc37e2a3; YD00000558929251%3AWM_TID=12PE5Bh0cRZEUUERAAaReinrDzBh8%2Bu8; MUSIC_U=5d5843ce6bfe31ce7e8657ca39441fbef440a5162a8ec54af6b8cb6572f74156519e07624a9f0053ff3aca865bf496afaa71c76edb12835f9dd917fbc052e791cf92cf76d152e608d4dbf082a8813684; __csrf=f0e124bdf7f1d5d82898d4b168458825; ntes_kaola_ad=1; playerid=62313522"
         internal set
   public final var map: MutableMap<String, String> = (new HashMap()) as java.util.Map
      private set
   public final var netEaseSearchUrl: String = "http://music.fy6b.com/"
      private set
   public final var topList: String
      private set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(136);
      var var0: StringBuilder = new StringBuilder();
      var0.append(HOST2);
      var0.append("/toplist");
      topList = var0.toString();
      var0 = new StringBuilder();
      var0.append(HOST2);
      var0.append("/comment/music?id=");
      commentMusic = var0.toString();
   }


   public fun getMusicUrlHighSoundQuality(id: String, succeed: (JsonArray) -> Unit, fail: () -> Unit) {
   }

   public fun init() {
   }
}
