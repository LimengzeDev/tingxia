package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

public class AudioAttributesImplApi26Parcelizer {
   public static AudioAttributesImplApi26 read(VersionedParcel var0) {
      AudioAttributesImplApi26 var1 = new AudioAttributesImplApi26();
      var1.mAudioAttributes = var0.readParcelable(var1.mAudioAttributes, 1);
      var1.mLegacyStreamType = var0.readInt(var1.mLegacyStreamType, 2);
      return var1;
   }

   public static void write(AudioAttributesImplApi26 var0, VersionedParcel var1) {
      var1.setSerializationFlags(false, false);
      var1.writeParcelable(var0.mAudioAttributes, 1);
      var1.writeInt(var0.mLegacyStreamType, 2);
   }
}
