package com.google.android.exoplayer2.metadata.vorbis;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class VorbisComment extends com.google.android.exoplayer2.metadata.flac.VorbisComment {
   public static final Creator<VorbisComment> CREATOR = new Creator<VorbisComment>() {
      public VorbisComment createFromParcel(Parcel var1) {
         return new VorbisComment(var1);
      }

      public VorbisComment[] newArray(int var1) {
         return new VorbisComment[var1];
      }
   };

   VorbisComment(Parcel var1) {
      super(var1);
   }

   public VorbisComment(String var1, String var2) {
      super(var1, var2);
   }
}
