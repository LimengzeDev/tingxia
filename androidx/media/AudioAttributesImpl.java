package androidx.media;

import androidx.versionedparcelable.VersionedParcelable;

public interface AudioAttributesImpl extends VersionedParcelable {
   Object getAudioAttributes();

   int getContentType();

   int getFlags();

   int getLegacyStreamType();

   int getRawLegacyStreamType();

   int getUsage();

   int getVolumeControlStream();

   public interface Builder {
      AudioAttributesImpl build();

      AudioAttributesImpl.Builder setContentType(int var1);

      AudioAttributesImpl.Builder setFlags(int var1);

      AudioAttributesImpl.Builder setLegacyStreamType(int var1);

      AudioAttributesImpl.Builder setUsage(int var1);
   }
}
