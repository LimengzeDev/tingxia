package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class ChapterTocFrame extends Id3Frame {
   public static final Creator<ChapterTocFrame> CREATOR = new Creator<ChapterTocFrame>() {
      public ChapterTocFrame createFromParcel(Parcel var1) {
         return new ChapterTocFrame(var1);
      }

      public ChapterTocFrame[] newArray(int var1) {
         return new ChapterTocFrame[var1];
      }
   };
   public static final String ID = "CTOC";
   public final String[] children;
   public final String elementId;
   public final boolean isOrdered;
   public final boolean isRoot;
   private final Id3Frame[] subFrames;

   ChapterTocFrame(Parcel var1) {
      super("CTOC");
      this.elementId = (String)Util.castNonNull(var1.readString());
      int var3 = var1.readByte();
      boolean var5 = true;
      int var2 = 0;
      boolean var4;
      if (var3 != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isRoot = var4;
      if (var1.readByte() != 0) {
         var4 = var5;
      } else {
         var4 = false;
      }

      this.isOrdered = var4;
      this.children = (String[])Util.castNonNull(var1.createStringArray());
      var3 = var1.readInt();

      for (this.subFrames = new Id3Frame[var3]; var2 < var3; var2++) {
         this.subFrames[var2] = (Id3Frame)var1.readParcelable(Id3Frame.class.getClassLoader());
      }
   }

   public ChapterTocFrame(String var1, boolean var2, boolean var3, String[] var4, Id3Frame[] var5) {
      super("CTOC");
      this.elementId = var1;
      this.isRoot = var2;
      this.isOrdered = var3;
      this.children = var4;
      this.subFrames = var5;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.isRoot != var1.isRoot
            || this.isOrdered != var1.isOrdered
            || !Util.areEqual(this.elementId, var1.elementId)
            || !Arrays.equals((Object[])this.children, (Object[])var1.children)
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
      byte var2 = this.isRoot;
      byte var3 = this.isOrdered;
      String var4 = this.elementId;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      return ((527 + var2) * 31 + var3) * 31 + var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.elementId);
      var1.writeByte((byte)this.isRoot);
      var1.writeByte((byte)this.isOrdered);
      var1.writeStringArray(this.children);
      var1.writeInt(this.subFrames.length);
      Id3Frame[] var4 = this.subFrames;
      int var3 = var4.length;

      for (int var5 = 0; var5 < var3; var5++) {
         var1.writeParcelable(var4[var5], 0);
      }
   }
}
