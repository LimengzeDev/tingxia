package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;

public abstract class SpliceCommand implements Metadata.Entry {
   public int describeContents() {
      return 0;
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(this.getClass().getSimpleName());
      if (var1.length() != 0) {
         var1 = "SCTE-35 splice command: type=".concat(var1);
      } else {
         var1 = new String("SCTE-35 splice command: type=");
      }

      return var1;
   }
}
