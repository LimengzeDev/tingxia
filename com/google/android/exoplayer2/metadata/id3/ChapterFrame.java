package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class ChapterFrame extends Id3Frame {
   public static final Creator<ChapterFrame> CREATOR = new Creator<ChapterFrame>() {
      public ChapterFrame createFromParcel(Parcel var1) {
         return new ChapterFrame(var1);
      }

      public ChapterFrame[] newArray(int var1) {
         return new ChapterFrame[var1];
      }
   };
   public static final String ID = "CHAP";
   public final String chapterId;
   public final long endOffset;
   public final int endTimeMs;
   public final long startOffset;
   public final int startTimeMs;
   private final Id3Frame[] subFrames;

   ChapterFrame(Parcel var1) {
      super("CHAP");
      this.chapterId = (String)Util.castNonNull(var1.readString());
      this.startTimeMs = var1.readInt();
      this.endTimeMs = var1.readInt();
      this.startOffset = var1.readLong();
      this.endOffset = var1.readLong();
      int var3 = var1.readInt();
      this.subFrames = new Id3Frame[var3];

      for (int var2 = 0; var2 < var3; var2++) {
         this.subFrames[var2] = (Id3Frame)var1.readParcelable(Id3Frame.class.getClassLoader());
      }
   }

   public ChapterFrame(String var1, int var2, int var3, long var4, long var6, Id3Frame[] var8) {
      super("CHAP");
      this.chapterId = var1;
      this.startTimeMs = var2;
      this.endTimeMs = var3;
      this.startOffset = var4;
      this.endOffset = var6;
      this.subFrames = var8;
   }

   @Override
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
         if (this.startTimeMs != var1.startTimeMs
            || this.endTimeMs != var1.endTimeMs
            || this.startOffset != var1.startOffset
            || this.endOffset != var1.endOffset
            || !Util.areEqual(this.chapterId, var1.chapterId)
            || !Arrays.equals((Object[])this.subFrames, (Object[])var1.subFrames)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public Id3Frame getSubFrame(int var1) {
      return this.subFrames[var1];
   }

   public int getSubFrameCount() {
      return this.subFrames.length;
   }

   @Override
   public int hashCode() {
      int var3 = this.startTimeMs;
      int var4 = this.endTimeMs;
      int var2 = (int)this.startOffset;
      int var5 = (int)this.endOffset;
      String var6 = this.chapterId;
      int var1;
      if (var6 != null) {
         var1 = var6.hashCode();
      } else {
         var1 = 0;
      }

      return ((((527 + var3) * 31 + var4) * 31 + var2) * 31 + var5) * 31 + var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.chapterId);
      var1.writeInt(this.startTimeMs);
      var1.writeInt(this.endTimeMs);
      var1.writeLong(this.startOffset);
      var1.writeLong(this.endOffset);
      var1.writeInt(this.subFrames.length);
      Id3Frame[] var4 = this.subFrames;
      int var3 = var4.length;

      for (int var5 = 0; var5 < var3; var5++) {
         var1.writeParcelable(var4[var5], 0);
      }
   }
}
