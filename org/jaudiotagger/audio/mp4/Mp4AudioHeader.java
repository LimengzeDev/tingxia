package org.jaudiotagger.audio.mp4;

import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4EsdsBox;

public class Mp4AudioHeader extends GenericAudioHeader {
   public static final String FIELD_BRAND = "BRAND";
   public static final String FIELD_KIND = "KIND";
   public static final String FIELD_PROFILE = "PROFILE";

   public String getBrand() {
      return (String)this.content.get("BRAND");
   }

   public Mp4EsdsBox.Kind getKind() {
      return (Mp4EsdsBox.Kind)this.content.get("KIND");
   }

   public Mp4EsdsBox.AudioProfile getProfile() {
      return (Mp4EsdsBox.AudioProfile)this.content.get("PROFILE");
   }

   public void setBrand(String var1) {
      this.content.put("BRAND", var1);
   }

   public void setKind(Mp4EsdsBox.Kind var1) {
      this.content.put("KIND", var1);
   }

   public void setProfile(Mp4EsdsBox.AudioProfile var1) {
      this.content.put("PROFILE", var1);
   }
}
