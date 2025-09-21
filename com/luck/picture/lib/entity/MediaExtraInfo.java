package com.luck.picture.lib.entity;

public class MediaExtraInfo {
   private long duration;
   private int height;
   private String orientation;
   private String videoThumbnail;
   private int width;

   public long getDuration() {
      return this.duration;
   }

   public int getHeight() {
      return this.height;
   }

   public String getOrientation() {
      return this.orientation;
   }

   public String getVideoThumbnail() {
      return this.videoThumbnail;
   }

   public int getWidth() {
      return this.width;
   }

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public void setOrientation(String var1) {
      this.orientation = var1;
   }

   public void setVideoThumbnail(String var1) {
      this.videoThumbnail = var1;
   }

   public void setWidth(int var1) {
      this.width = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MediaExtraInfo{videoThumbnail='");
      var1.append(this.videoThumbnail);
      var1.append('\'');
      var1.append(", width=");
      var1.append(this.width);
      var1.append(", height=");
      var1.append(this.height);
      var1.append(", duration=");
      var1.append(this.duration);
      var1.append(", orientation='");
      var1.append(this.orientation);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
