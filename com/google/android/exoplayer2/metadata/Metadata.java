package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.List;

public final class Metadata implements Parcelable {
   public static final Creator<Metadata> CREATOR = new Creator<Metadata>() {
      public Metadata createFromParcel(Parcel var1) {
         return new Metadata(var1);
      }

      public Metadata[] newArray(int var1) {
         return new Metadata[var1];
      }
   };
   private final Metadata.Entry[] entries;

   Metadata(Parcel var1) {
      this.entries = new Metadata.Entry[var1.readInt()];
      int var2 = 0;

      while (true) {
         Metadata.Entry[] var3 = this.entries;
         if (var2 >= var3.length) {
            return;
         }

         var3[var2] = (Metadata.Entry)var1.readParcelable(Metadata.Entry.class.getClassLoader());
         var2++;
      }
   }

   public Metadata(List<? extends Metadata.Entry> var1) {
      this.entries = var1.toArray(new Metadata.Entry[0]);
   }

   public Metadata(Metadata.Entry... var1) {
      this.entries = var1;
   }

   public Metadata copyWithAppendedEntries(Metadata.Entry... var1) {
      return var1.length == 0 ? this : new Metadata((Metadata.Entry[])Util.nullSafeArrayConcatenation(this.entries, var1));
   }

   public Metadata copyWithAppendedEntriesFrom(Metadata var1) {
      return var1 == null ? this : this.copyWithAppendedEntries(var1.entries);
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return Arrays.equals((Object[])this.entries, (Object[])var1.entries);
      } else {
         return false;
      }
   }

   public Metadata.Entry get(int var1) {
      return this.entries[var1];
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode((Object[])this.entries);
   }

   public int length() {
      return this.entries.length;
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(Arrays.toString((Object[])this.entries));
      if (var1.length() != 0) {
         var1 = "entries=".concat(var1);
      } else {
         var1 = new String("entries=");
      }

      return var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.entries.length);
      Metadata.Entry[] var4 = this.entries;
      int var3 = var4.length;

      for (int var5 = 0; var5 < var3; var5++) {
         var1.writeParcelable(var4[var5], 0);
      }
   }

   public interface Entry extends Parcelable {
      byte[] getWrappedMetadataBytes();

      Format getWrappedMetadataFormat();

      void populateMediaMetadata(MediaMetadata.Builder var1);
   }
}
