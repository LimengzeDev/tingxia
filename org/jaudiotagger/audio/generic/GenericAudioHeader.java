package org.jaudiotagger.audio.generic;

import java.util.HashMap;
import org.jaudiotagger.audio.AudioHeader;

public class GenericAudioHeader implements AudioHeader {
   public static final String FIELD_BITRATE = "BITRATE";
   public static final String FIELD_BITSPERSAMPLE = "BITSPERSAMPLE";
   public static final String FIELD_CHANNEL = "CHANNB";
   public static final String FIELD_INFOS = "INFOS";
   public static final String FIELD_LENGTH = "LENGTH";
   public static final String FIELD_SAMPLERATE = "SAMPLING";
   public static final String FIELD_TYPE = "TYPE";
   public static final String FIELD_VBR = "VBR";
   protected HashMap<String, Object> content;
   private boolean isLossless = false;

   public GenericAudioHeader() {
      HashMap var1 = new HashMap(6);
      this.content = var1;
      Integer var2 = -1;
      var1.put("BITRATE", var2);
      this.content.put("CHANNB", var2);
      this.content.put("TYPE", "");
      this.content.put("INFOS", "");
      this.content.put("SAMPLING", var2);
      this.content.put("BITSPERSAMPLE", var2);
      this.content.put("LENGTH", -1.0F);
      this.content.put("VBR", true);
   }

   @Override
   public String getBitRate() {
      return this.content.get("BITRATE").toString();
   }

   @Override
   public long getBitRateAsNumber() {
      return ((Integer)this.content.get("BITRATE")).longValue();
   }

   @Override
   public int getBitsPerSample() {
      return (Integer)this.content.get("BITSPERSAMPLE");
   }

   public int getChannelNumber() {
      return (Integer)this.content.get("CHANNB");
   }

   @Override
   public String getChannels() {
      return String.valueOf(this.getChannelNumber());
   }

   @Override
   public String getEncodingType() {
      return (String)this.content.get("TYPE");
   }

   public String getExtraEncodingInfos() {
      return (String)this.content.get("INFOS");
   }

   @Override
   public String getFormat() {
      return (String)this.content.get("TYPE");
   }

   public float getPreciseLength() {
      return (Float)this.content.get("LENGTH");
   }

   @Override
   public String getSampleRate() {
      return this.content.get("SAMPLING").toString();
   }

   @Override
   public int getSampleRateAsNumber() {
      return (Integer)this.content.get("SAMPLING");
   }

   @Override
   public int getTrackLength() {
      return (int)this.getPreciseLength();
   }

   @Override
   public boolean isLossless() {
      return this.isLossless;
   }

   @Override
   public boolean isVariableBitRate() {
      return (Boolean)this.content.get("VBR");
   }

   public void setBitrate(int var1) {
      this.content.put("BITRATE", var1);
   }

   public void setBitsPerSample(int var1) {
      this.content.put("BITSPERSAMPLE", var1);
   }

   public void setChannelNumber(int var1) {
      this.content.put("CHANNB", var1);
   }

   public void setEncodingType(String var1) {
      this.content.put("TYPE", var1);
   }

   public void setExtra(String var1, Object var2) {
      this.content.put(var1, var2);
   }

   public void setExtraEncodingInfos(String var1) {
      this.content.put("INFOS", var1);
   }

   public void setLength(int var1) {
      this.content.put("LENGTH", (float)var1);
   }

   public void setLossless(boolean var1) {
      this.isLossless = var1;
   }

   public void setPreciseLength(float var1) {
      this.content.put("LENGTH", var1);
   }

   public void setSamplingRate(int var1) {
      this.content.put("SAMPLING", var1);
   }

   public void setVariableBitRate(boolean var1) {
      this.content.put("VBR", var1);
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer(50);
      var1.append("Encoding infos content:\n");

      for (String var4 : this.content.keySet()) {
         Object var3 = this.content.get(var4);
         var1.append("\t");
         var1.append(var4);
         var1.append(" : ");
         var1.append(var3);
         var1.append("\n");
      }

      return var1.toString().substring(0, var1.length() - 1);
   }
}
