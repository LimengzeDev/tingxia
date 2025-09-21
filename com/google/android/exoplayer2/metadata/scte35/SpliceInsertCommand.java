package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpliceInsertCommand extends SpliceCommand {
   public static final Creator<SpliceInsertCommand> CREATOR = new Creator<SpliceInsertCommand>() {
      public SpliceInsertCommand createFromParcel(Parcel var1) {
         return new SpliceInsertCommand(var1);
      }

      public SpliceInsertCommand[] newArray(int var1) {
         return new SpliceInsertCommand[var1];
      }
   };
   public final boolean autoReturn;
   public final int availNum;
   public final int availsExpected;
   public final long breakDurationUs;
   public final List<SpliceInsertCommand.ComponentSplice> componentSpliceList;
   public final boolean outOfNetworkIndicator;
   public final boolean programSpliceFlag;
   public final long programSplicePlaybackPositionUs;
   public final long programSplicePts;
   public final boolean spliceEventCancelIndicator;
   public final long spliceEventId;
   public final boolean spliceImmediateFlag;
   public final int uniqueProgramId;

   private SpliceInsertCommand(
      long var1,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      long var7,
      long var9,
      List<SpliceInsertCommand.ComponentSplice> var11,
      boolean var12,
      long var13,
      int var15,
      int var16,
      int var17
   ) {
      this.spliceEventId = var1;
      this.spliceEventCancelIndicator = var3;
      this.outOfNetworkIndicator = var4;
      this.programSpliceFlag = var5;
      this.spliceImmediateFlag = var6;
      this.programSplicePts = var7;
      this.programSplicePlaybackPositionUs = var9;
      this.componentSpliceList = Collections.unmodifiableList(var11);
      this.autoReturn = var12;
      this.breakDurationUs = var13;
      this.uniqueProgramId = var15;
      this.availNum = var16;
      this.availsExpected = var17;
   }

   private SpliceInsertCommand(Parcel var1) {
      this.spliceEventId = var1.readLong();
      byte var2 = var1.readByte();
      boolean var5 = false;
      boolean var4;
      if (var2 == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.spliceEventCancelIndicator = var4;
      if (var1.readByte() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.outOfNetworkIndicator = var4;
      if (var1.readByte() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.programSpliceFlag = var4;
      if (var1.readByte() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.spliceImmediateFlag = var4;
      this.programSplicePts = var1.readLong();
      this.programSplicePlaybackPositionUs = var1.readLong();
      int var3 = var1.readInt();
      ArrayList var6 = new ArrayList(var3);

      for (int var7 = 0; var7 < var3; var7++) {
         var6.add(SpliceInsertCommand.ComponentSplice.createFromParcel(var1));
      }

      this.componentSpliceList = Collections.unmodifiableList(var6);
      var4 = var5;
      if (var1.readByte() == 1) {
         var4 = true;
      }

      this.autoReturn = var4;
      this.breakDurationUs = var1.readLong();
      this.uniqueProgramId = var1.readInt();
      this.availNum = var1.readInt();
      this.availsExpected = var1.readInt();
   }

   static SpliceInsertCommand parseFromSection(ParsableByteArray var0, long var1, TimestampAdjuster var3) {
      long var12 = var0.readUnsignedInt();
      boolean var18;
      if ((var0.readUnsignedByte() & 128) != 0) {
         var18 = true;
      } else {
         var18 = false;
      }

      Object var20 = Collections.emptyList();
      long var8;
      boolean var15;
      boolean var17;
      int var23;
      int var25;
      int var26;
      boolean var27;
      boolean var28;
      if (!var18) {
         var25 = var0.readUnsignedByte();
         if ((var25 & 128) != 0) {
            var27 = true;
         } else {
            var27 = false;
         }

         if ((var25 & 64) != 0) {
            var15 = true;
         } else {
            var15 = false;
         }

         boolean var4;
         if ((var25 & 32) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         if ((var25 & 16) != 0) {
            var28 = true;
         } else {
            var28 = false;
         }

         if (var15 && !var28) {
            var8 = TimeSignalCommand.parseSpliceTime(var0, var1);
         } else {
            var8 = -9223372036854775807L;
         }

         if (!var15) {
            var26 = var0.readUnsignedByte();
            var20 = new ArrayList(var26);

            for (int var24 = 0; var24 < var26; var24++) {
               int var7 = var0.readUnsignedByte();
               long var10;
               if (!var28) {
                  var10 = TimeSignalCommand.parseSpliceTime(var0, var1);
               } else {
                  var10 = -9223372036854775807L;
               }

               var20.add(new SpliceInsertCommand.ComponentSplice(var7, var10, var3.adjustTsTimestamp(var10)));
            }
         }

         if (var4) {
            var1 = (long)var0.readUnsignedByte();
            if ((128L & var1) != 0L) {
               var17 = true;
            } else {
               var17 = false;
            }

            var1 = ((var1 & 1L) << 32 | var0.readUnsignedInt()) * 1000L / 90L;
         } else {
            var17 = false;
            var1 = -9223372036854775807L;
         }

         var23 = var0.readUnsignedShort();
         var25 = var0.readUnsignedByte();
         var26 = var0.readUnsignedByte();
         var28 = var27;
         var27 = var28;
      } else {
         var28 = false;
         var27 = false;
         var8 = -9223372036854775807L;
         var17 = false;
         var1 = -9223372036854775807L;
         var23 = 0;
         var25 = 0;
         var26 = 0;
         var15 = false;
      }

      return new SpliceInsertCommand(
         var12,
         var18,
         var28,
         var15,
         var27,
         var8,
         var3.adjustTsTimestamp(var8),
         (List<SpliceInsertCommand.ComponentSplice>)var20,
         var17,
         var1,
         var23,
         var25,
         var26
      );
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeLong(this.spliceEventId);
      var1.writeByte((byte)this.spliceEventCancelIndicator);
      var1.writeByte((byte)this.outOfNetworkIndicator);
      var1.writeByte((byte)this.programSpliceFlag);
      var1.writeByte((byte)this.spliceImmediateFlag);
      var1.writeLong(this.programSplicePts);
      var1.writeLong(this.programSplicePlaybackPositionUs);
      int var3 = this.componentSpliceList.size();
      var1.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         this.componentSpliceList.get(var4).writeToParcel(var1);
      }

      var1.writeByte((byte)this.autoReturn);
      var1.writeLong(this.breakDurationUs);
      var1.writeInt(this.uniqueProgramId);
      var1.writeInt(this.availNum);
      var1.writeInt(this.availsExpected);
   }

   public static final class ComponentSplice {
      public final long componentSplicePlaybackPositionUs;
      public final long componentSplicePts;
      public final int componentTag;

      private ComponentSplice(int var1, long var2, long var4) {
         this.componentTag = var1;
         this.componentSplicePts = var2;
         this.componentSplicePlaybackPositionUs = var4;
      }

      public static SpliceInsertCommand.ComponentSplice createFromParcel(Parcel var0) {
         return new SpliceInsertCommand.ComponentSplice(var0.readInt(), var0.readLong(), var0.readLong());
      }

      public void writeToParcel(Parcel var1) {
         var1.writeInt(this.componentTag);
         var1.writeLong(this.componentSplicePts);
         var1.writeLong(this.componentSplicePlaybackPositionUs);
      }
   }
}
