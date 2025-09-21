package com.listendown.music.api;

import android.content.Context;
import com.google.gson.JsonArray;
import com.listendown.music.entity.music.Music;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.HashMap;

public class DownloadAipManage {
   private static final String TAG = "DownloadAipManage";
   private static final HashMap<String, JsonArray> kuGouDownloadData = new HashMap<>();
   private static final HashMap<String, JsonArray> kuWoDownloadData = new HashMap<>();
   private static final HashMap<String, JsonArray> netEaseDownloadData = new HashMap<>();
   private static final HashMap<String, JsonArray> qqDownloadData = new HashMap<>();

   static {
      NativeUtil.classes2Init0(1005);
   }

   private static native void deductCount(Context var0);

   public static native void download(Context var0, Music var1);

   public static native void downloadMv(Context var0, String var1, String var2);

   private static native boolean isCanDownload(Context var0);

   private static native void kuGouDownloadV2(Context var0, Music var1);

   private static native void kuWoDownloadV2(Context var0, Music var1);

   public static native void maoErDownload(Context var0, Music var1);

   public static native void netEaseDownloadV2(Context var0, Music var1);

   public static native void putKuGouDownloadData(String var0, JsonArray var1);

   public static native void putKuWoDownloadData(String var0, JsonArray var1);

   public static native void putNetEaseDownloadData(String var0, JsonArray var1);

   public static native void putQQDownloadData(String var0, JsonArray var1);

   private static native void qqDownload(Context var0, Music var1);

   public static native LoadingPopupView showLoadingDialog(Context var0, String var1);

   public static native void showMiGuDownloadDialog(Context var0, Music var1);

   public static native void showNetEaseDownloadDialog(Context var0, Music var1);

   private static native void startDownload(Context var0, Music var1);

   private static native void startDownloadMv(Context var0, String var1, String var2);

   public static class KuWoMusicDownloadInfo {
      public String FileName;
      public String title = "";
      public String url;

      public KuWoMusicDownloadInfo() {
         this.FileName = "";
         this.url = "";
      }
   }
}
