package com.listendown.music.app

import android.content.Context
import com.nmmedit.protect.NativeUtil
import java.util.HashMap
import org.json.JSONObject

class Config {
   @JvmStatic
   public Config.Companion Companion = new Config.Companion(null);
   @JvmStatic
   public java.lang.String HOST = "8yy.app";
   @JvmStatic
   public java.lang.String MainUrl;
   @JvmStatic
   public java.lang.String QQMusic_HOST = "";
   @JvmStatic
   private java.lang.String QQqun = "758149118";
   @JvmStatic
   public java.lang.String QQqunKey = "9P94Ga9CWueTQ3j5g9tTlij_zZWFyQ3w";
   @JvmStatic
   public java.lang.String adCover = "https://img.alicdn.com/imgextra/i2/1989535901/O1CN01vtC3jx1tShwJyBWht_!!1989535901.png";
   @JvmStatic
   public int adEvent;
   @JvmStatic
   public java.lang.String aiMusicAdDownloadUrl = "https://dmla.lanzoup.com/b05pao8eh";
   @JvmStatic
   public java.lang.String aiMusicAdIcon = "https://yfappupload.oss-cn-hangzhou.aliyuncs.com/image/ic_ai_music_ad.png";
   @JvmStatic
   public int aiMusicCount = 2;
   @JvmStatic
   public java.lang.String aiMusicNoCountMsg = "今日体验次数已用完，下载《边界AiChat》可更多无限制的Ai音乐创作，你也能成为歌手！！";
   @JvmStatic
   public java.lang.String aiMusicPathUrl = "";
   @JvmStatic
   public java.lang.String aiMusicSunoUrl = "";
   @JvmStatic
   private java.lang.String appInfo = "一款多功能磁力下载解析工具，可以帮助用户快速下载自己需要磁力文件。永久免费，可下冷门资源，速度超快。下载地址：https://dmla.lanzout.com/b05ofzcli";
   @JvmStatic
   public Config.Companion.AppPromotion appPromotion;
   @JvmStatic
   private int appUpDateMode;
   @JvmStatic
   public java.lang.String dirName = "听·下";
   @JvmStatic
   public int giveLikeAddCount = 50;
   @JvmStatic
   public java.lang.String imageCacheDir = "";
   @JvmStatic
   public boolean isShowAd;
   @JvmStatic
   public boolean isShowXhsGiveLike;
   @JvmStatic
   private boolean kuWoListenFeeShow;
   @JvmStatic
   public java.lang.String kuWoMusicHost = "";
   @JvmStatic
   public java.lang.String kuWoSearchId = "232c8710-02aa-11ed-b9ee-f97e24299cd3";
   @JvmStatic
   public java.lang.String kuWoSearchUrl = "";
   @JvmStatic
   public java.lang.String kuWoSingerSongListUrl = "";
   @JvmStatic
   public java.lang.String kuWoSingerTopUrl = "";
   @JvmStatic
   public java.lang.String kuWoSongList = "";
   @JvmStatic
   public java.lang.String kuWoSongList2 = "";
   @JvmStatic
   public java.lang.String kuWoSongListDetails = "";
   @JvmStatic
   public java.lang.String kuWoSongTopDetailsUrl = "";
   @JvmStatic
   public java.lang.String kuWoSongTopUrl = "";
   @JvmStatic
   public java.util.Map<java.lang.String, java.lang.String> kuwoMap = new HashMap<>();
   @JvmStatic
   private java.lang.String lyricDir = "";
   @JvmStatic
   public java.lang.String miGuApi = "";
   @JvmStatic
   private java.lang.String miGuSearchUrl = "";
   @JvmStatic
   private java.lang.String qq = "";
   @JvmStatic
   private java.lang.String shareContent = "柠乐,一款炫酷的音乐app：https://dmla.lanzouo.com/b05ph7noh";
   @JvmStatic
   public int toDayDownloadCount = 20;
   @JvmStatic
   public java.lang.String urlAllAudio;
   @JvmStatic
   private java.lang.String versionInfo = "";
   @JvmStatic
   public java.lang.String weChatAppletCode = "http://somagnet.indabai.com/images/ad/ic_xcx.png";
   @JvmStatic
   public java.lang.String weChatId = "PuTian-X567";
   @JvmStatic
   public java.lang.String weChatQrCodeImage = "http://file.1foo.com/2023/03/28/d2b95cef7b71923d225d78113ac978d2.jpg";
   @JvmStatic
   public java.lang.String weChatStoreUrl = "https://s.wsxc.cn/nUlL0V";
   @JvmStatic
   public java.lang.String whiteNoiseUrl;

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(83);
      var var0: StringBuilder = new StringBuilder();
      var0.append("http://lemonMusic.");
      var0.append(HOST);
      MainUrl = var0.toString();
      var0 = new StringBuilder();
      var0.append(MainUrl);
      var0.append("/audio/allAudio.json");
      urlAllAudio = var0.toString();
      var0 = new StringBuilder();
      var0.append(MainUrl);
      var0.append("/audio/audio.json");
      whiteNoiseUrl = var0.toString();
   }


   @JvmStatic
   fun init(var0: Context, var1: java.lang.String): Boolean

   companion object Companion private constructor() {
      public final var HOST: String
         private set
      public final var MainUrl: String
         private set
      public final var QQMusic_HOST: String
         private set
      public final var QQqun: String
         internal set
      public final var QQqunKey: String
         private set
      public final var adCover: String
         private set
      public final var adEvent: Int
         private set
      public final var aiMusicAdDownloadUrl: String
         private set
      public final var aiMusicAdIcon: String
         private set
      public final var aiMusicCount: Int
         private set
      public final var aiMusicNoCountMsg: String
         private set
      public final var aiMusicPathUrl: String
         private set
      public final var aiMusicSunoUrl: String
         private set
      public final var appInfo: String
         internal set
      public final var appPromotion: com.listendown.music.app.Config.Companion.AppPromotion?
         private set
      public final var appUpDateMode: Int
         internal set
      public final var dirName: String
         private set
      public final var giveLikeAddCount: Int
         private set
      public final var imageCacheDir: String
         private set
      public final var isShowAd: Boolean
         private set
      public final var isShowXhsGiveLike: Boolean
         private set
      public final var kuWoListenFeeShow: Boolean
         internal set
      public final var kuWoMusicHost: String
         private set
      public final var kuWoSearchId: String
         private set
      public final var kuWoSearchUrl: String
         private set
      public final var kuWoSingerSongListUrl: String
         private set
      public final var kuWoSingerTopUrl: String
         private set
      public final var kuWoSongList: String
         private set
      public final var kuWoSongList2: String
         private set
      public final var kuWoSongListDetails: String
         private set
      public final var kuWoSongTopDetailsUrl: String
         private set
      public final var kuWoSongTopUrl: String
         private set
      public final var kuwoMap: MutableMap<String, String>
         private set
      public final var lyricDir: String
         internal set
      public final var miGuApi: String
         private set
      public final var miGuSearchUrl: String
         internal set
      public final var qq: String
         internal set
      public final var shareContent: String
         internal set
      public final var toDayDownloadCount: Int
         private set
      public final var urlAllAudio: String
         private set
      public final var versionInfo: String
         internal set
      public final var weChatAppletCode: String
         private set
      public final var weChatId: String
         private set
      public final var weChatQrCodeImage: String
         private set
      public final var weChatStoreUrl: String
         private set
      public final var whiteNoiseUrl: String
         private set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(476);
      }


      private fun setApi(api: JSONObject?) {
      }

      public fun getAppId(): String {
      }

      public fun init(context: Context?, body: String?): Boolean {
      }

      public fun initKuwoMap() {
      }

      public fun initKuwoMap(json: JSONObject) {
      }

      data class AppPromotion(isShow: Boolean,
         promotionTitle: String,
         appName: String,
         appIcon: String,
         appInfo: String,
         appInfo2: String,
         appDownloadUrl: String,
         appContentImage: String
      ) {
         public final var appContentImage: String
            internal set
         public final var appDownloadUrl: String
            internal set
         public final var appIcon: String
            internal set
         public final var appInfo: String
            internal set
         public final var appInfo2: String
            internal set
         public final var appName: String
            internal set
         public final var isShow: Boolean
            internal set
         public final var promotionTitle: String
            internal set

         @JvmStatic
         fun {
            NativeUtil.classes2Init0(404);
         }

         init {
            this.isShow = var1;
            this.promotionTitle = var2;
            this.appName = var3;
            this.appIcon = var4;
            this.appInfo = var5;
            this.appInfo2 = var6;
            this.appDownloadUrl = var7;
            this.appContentImage = var8;
         }

         public operator fun component1(): Boolean {
         }

         public operator fun component2(): String {
         }

         public operator fun component3(): String {
         }

         public operator fun component4(): String {
         }

         public operator fun component5(): String {
         }

         public operator fun component6(): String {
         }

         public operator fun component7(): String {
         }

         public operator fun component8(): String {
         }

         public fun copy(
            isShow: Boolean,
            promotionTitle: String,
            appName: String,
            appIcon: String,
            appInfo: String,
            appInfo2: String,
            appDownloadUrl: String,
            appContentImage: String
         ): com.listendown.music.app.Config.Companion.AppPromotion {
         }

         public override operator fun equals(other: Any?): Boolean {
         }

         public override fun hashCode(): Int {
         }

         public override fun toString(): String {
         }
      }
   }
}
