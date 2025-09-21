package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class MdtaMetadataEntry implements Metadata.Entry {
   public static final Creator<MdtaMetadataEntry> CREATOR = new Creator<MdtaMetadataEntry>() {
      public MdtaMetadataEntry createFromParcel(Parcel var1) {
         return new MdtaMetadataEntry(var1);
      }

      public MdtaMetadataEntry[] newArray(int var1) {
         return new MdtaMetadataEntry[var1];
      }
   };
   public static final String KEY_ANDROID_CAPTURE_FPS = "com.android.capture.fps";
   public final String key;
   public final int localeIndicator;
   public final int typeIndicator;
   public final byte[] value;

   private MdtaMetadataEntry(Parcel var1) {
      this.key = (String)Util.castNonNull(var1.readString());
      this.value = (byte[])Util.castNonNull(var1.createByteArray());
      this.localeIndicator = var1.readInt();
      this.typeIndicator = var1.readInt();
   }

   public MdtaMetadataEntry(String var1, byte[] var2, int var3, int var4) {
      this.key = var1;
      this.value = var2;
      this.localeIndicator = var3;
      this.typeIndicator = var4;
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
         if (!this.key.equals(var1.key)
            || !Arrays.equals(this.value, var1.value)
            || this.localeIndicator != var1.localeIndicator
            || this.typeIndicator != var1.typeIndicator) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (((527 + this.key.hashCode()) * 31 + Arrays.hashCode(this.value)) * 31 + this.localeIndicator) * 31 + this.typeIndicator;
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(this.key);
      if (var1.length() != 0) {
         var1 = "mdta: key=".concat(var1);
      } else {
         var1 = new String("mdta: key=");
      }

      return var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.key);
      var1.writeByteArray(this.value);
      var1.writeInt(this.localeIndicator);
      var1.writeInt(this.typeIndicator);
   }
}
