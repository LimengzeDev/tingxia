package com.listendown.music.api.data;

import com.nmmedit.protect.NativeUtil;
import java.io.Serializable;

public class DownloadData implements Serializable {
   private String br;
   private String format;
   private String size;
   private String ts;
   private String url;

   static {
      NativeUtil.classes2Init0(728);
   }

   public native String getBr();

   public native String getFormat();

   public native String getSize();

   public native String getTs();

   public native String getUrl();

   public native void setBr(String var1);

   public native void setFormat(String var1);

   public native void setSize(String var1);

   public native void setTs(String var1);

   public native void setUrl(String var1);
}
