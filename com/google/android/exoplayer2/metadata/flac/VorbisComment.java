package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;

@Deprecated
public class VorbisComment implements Metadata.Entry {
   public static final Creator<VorbisComment> CREATOR = new Creator<VorbisComment>() {
      public VorbisComment createFromParcel(Parcel var1) {
         return new VorbisComment(var1);
      }

      public VorbisComment[] newArray(int var1) {
         return new VorbisComment[var1];
      }
   };
   public final String key;
   public final String value;

   protected VorbisComment(Parcel var1) {
      this.key = (String)Util.castNonNull(var1.readString());
      this.value = (String)Util.castNonNull(var1.readString());
   }

   public VorbisComment(String var1, String var2) {
      this.key = var1;
      this.value = var2;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.key.equals(var1.key) || !this.value.equals(var1.value)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (527 + this.key.hashCode()) * 31 + this.value.hashCode();
   }

   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      String var4 = this.key;
      var4.hashCode();
      int var3 = var4.hashCode();
      byte var2 = -1;
      switch (var3) {
         case 62359119:
            if (var4.equals("ALBUM")) {
               var2 = 0;
            }
            break;
         case 79833656:
            if (var4.equals("TITLE")) {
               var2 = 1;
            }
            break;
         case 428414940:
            if (var4.equals("DESCRIPTION")) {
               var2 = 2;
            }
            break;
         case 1746739798:
            if (var4.equals("ALBUMARTIST")) {
               var2 = 3;
            }
            break;
         case 1939198791:
            if (var4.equals("ARTIST")) {
               var2 = 4;
            }
      }

      switch (var2) {
         case 0:
            var1.setAlbumTitle(this.value);
            break;
         case 1:
            var1.setTitle(this.value);
            break;
         case 2:
            var1.setDescription(this.value);
            break;
         case 3:
            var1.setAlbumArtist(this.value);
            break;
         case 4:
            var1.setArtist(this.value);
      }
   }

   @Override
   public String toString() {
      String var3 = this.key;
      String var1 = this.value;
      StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 5 + String.valueOf(var1).length());
      var2.append("VC: ");
      var2.append(var3);
      var2.append("=");
      var2.append(var1);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.key);
      var1.writeString(this.value);
   }
}
