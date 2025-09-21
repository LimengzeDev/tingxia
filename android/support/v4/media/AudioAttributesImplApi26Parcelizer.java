package android.support.v4.media;

import androidx.media.AudioAttributesImplApi26;
import androidx.versionedparcelable.VersionedParcel;

public final class AudioAttributesImplApi26Parcelizer extends androidx.media.AudioAttributesImplApi26Parcelizer {
   public static AudioAttributesImplApi26 read(VersionedParcel var0) {
      return androidx.media.AudioAttributesImplApi26Parcelizer.read(var0);
   }

   public static void write(AudioAttributesImplApi26 var0, VersionedParcel var1) {
      androidx.media.AudioAttributesImplApi26Parcelizer.write(var0, var1);
   }
}
