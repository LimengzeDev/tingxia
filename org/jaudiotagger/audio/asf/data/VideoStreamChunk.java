package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

public class VideoStreamChunk extends StreamChunk {
   private byte[] codecId = new byte[0];
   private long pictureHeight;
   private long pictureWidth;

   public VideoStreamChunk(BigInteger var1) {
      super(GUID.GUID_VIDEOSTREAM, var1);
   }

   public byte[] getCodecId() {
      return (byte[])this.codecId.clone();
   }

   public String getCodecIdAsString() {
      String var1;
      if (this.codecId == null) {
         var1 = "Unknown";
      } else {
         var1 = new String(this.getCodecId());
      }

      return var1;
   }

   public long getPictureHeight() {
      return this.pictureHeight;
   }

   public long getPictureWidth() {
      return this.pictureWidth;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var3 = new StringBuilder(super.prettyPrint(var1));
      StringBuilder var2 = new StringBuilder();
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("|->VideoStream");
      var3.insert(0, var2.toString());
      var3.append(var1);
      var3.append("Video info:");
      var3.append(Utils.LINE_SEPARATOR);
      var3.append(var1);
      var3.append("      |->Width  : ");
      var3.append(this.getPictureWidth());
      var3.append(Utils.LINE_SEPARATOR);
      var3.append(var1);
      var3.append("      |->Heigth : ");
      var3.append(this.getPictureHeight());
      var3.append(Utils.LINE_SEPARATOR);
      var3.append(var1);
      var3.append("      |->Codec  : ");
      var3.append(this.getCodecIdAsString());
      var3.append(Utils.LINE_SEPARATOR);
      return var3.toString();
   }

   public void setCodecId(byte[] var1) {
      this.codecId = (byte[])var1.clone();
   }

   public void setPictureHeight(long var1) {
      this.pictureHeight = var1;
   }

   public void setPictureWidth(long var1) {
      this.pictureWidth = var1;
   }
}
