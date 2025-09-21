package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpliceScheduleCommand extends SpliceCommand {
   public static final Creator<SpliceScheduleCommand> CREATOR = new Creator<SpliceScheduleCommand>() {
      public SpliceScheduleCommand createFromParcel(Parcel var1) {
         return new SpliceScheduleCommand(var1);
      }

      public SpliceScheduleCommand[] newArray(int var1) {
         return new SpliceScheduleCommand[var1];
      }
   };
   public final List<SpliceScheduleCommand.Event> events;

   private SpliceScheduleCommand(Parcel var1) {
      int var3 = var1.readInt();
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add(SpliceScheduleCommand.Event.createFromParcel(var1));
      }

      this.events = Collections.unmodifiableList(var4);
   }

   private SpliceScheduleCommand(List<SpliceScheduleCommand.Event> var1) {
      this.events = Collections.unmodifiableList(var1);
   }

   static SpliceScheduleCommand parseFromSection(ParsableByteArray var0) {
      int var2 = var0.readUnsignedByte();
      ArrayList var3 = new ArrayList(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(SpliceScheduleCommand.Event.parseFromSection(var0));
      }

      return new SpliceScheduleCommand(var3);
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = this.events.size();
      var1.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         this.events.get(var4).writeToParcel(var1);
      }
   }

   public static final class ComponentSplice {
      public final int componentTag;
      public final long utcSpliceTime;

      private ComponentSplice(int var1, long var2) {
         this.componentTag = var1;
         this.utcSpliceTime = var2;
      }

      private static SpliceScheduleCommand.ComponentSplice createFromParcel(Parcel var0) {
         return new SpliceScheduleCommand.ComponentSplice(var0.readInt(), var0.readLong());
      }

      private void writeToParcel(Parcel var1) {
         var1.writeInt(this.componentTag);
         var1.writeLong(this.utcSpliceTime);
      }
   }

   public static final class Event {
      public final boolean autoReturn;
      public final int availNum;
      public final int availsExpected;
      public final long breakDurationUs;
      public final List<SpliceScheduleCommand.ComponentSplice> componentSpliceList;
      public final boolean outOfNetworkIndicator;
      public final boolean programSpliceFlag;
      public final boolean spliceEventCancelIndicator;
      public final long spliceEventId;
      public final int uniqueProgramId;
      public final long utcSpliceTime;

      private Event(
         long var1,
         boolean var3,
         boolean var4,
         boolean var5,
         List<SpliceScheduleCommand.ComponentSplice> var6,
         long var7,
         boolean var9,
         long var10,
         int var12,
         int var13,
         int var14
      ) {
         this.spliceEventId = var1;
         this.spliceEventCancelIndicator = var3;
         this.outOfNetworkIndicator = var4;
         this.programSpliceFlag = var5;
         this.componentSpliceList = Collections.unmodifiableList(var6);
         this.utcSpliceTime = var7;
         this.autoReturn = var9;
         this.breakDurationUs = var10;
         this.uniqueProgramId = var12;
         this.availNum = var13;
         this.availsExpected = var14;
      }

      private Event(Parcel var1) {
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
         int var3 = var1.readInt();
         ArrayList var6 = new ArrayList(var3);

         for (int var7 = 0; var7 < var3; var7++) {
            var6.add(SpliceScheduleCommand.ComponentSplice.createFromParcel(var1));
         }

         this.componentSpliceList = Collections.unmodifiableList(var6);
         this.utcSpliceTime = var1.readLong();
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

      private static SpliceScheduleCommand.Event createFromParcel(Parcel var0) {
         return new SpliceScheduleCommand.Event(var0);
      }

      private static SpliceScheduleCommand.Event parseFromSection(ParsableByteArray var0) {
         long var8 = var0.readUnsignedInt();
         boolean var13;
         if ((var0.readUnsignedByte() & 128) != 0) {
            var13 = true;
         } else {
            var13 = false;
         }

         ArrayList var14 = new ArrayList();
         long var4;
         boolean var10;
         boolean var11;
         boolean var12;
         int var16;
         int var17;
         int var18;
         long var19;
         if (!var13) {
            var16 = var0.readUnsignedByte();
            if ((var16 & 128) != 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            if ((var16 & 64) != 0) {
               var11 = true;
            } else {
               var11 = false;
            }

            boolean var15;
            if ((var16 & 32) != 0) {
               var15 = true;
            } else {
               var15 = false;
            }

            if (var11) {
               var4 = var0.readUnsignedInt();
            } else {
               var4 = -9223372036854775807L;
            }

            if (!var11) {
               var18 = var0.readUnsignedByte();
               var14 = new ArrayList(var18);

               for (int var2 = 0; var2 < var18; var2++) {
                  var14.add(new SpliceScheduleCommand.ComponentSplice(var0.readUnsignedByte(), var0.readUnsignedInt()));
               }
            }

            if (var15) {
               var19 = (long)var0.readUnsignedByte();
               if ((128L & var19) != 0L) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               var19 = ((var19 & 1L) << 32 | var0.readUnsignedInt()) * 1000L / 90L;
            } else {
               var12 = false;
               var19 = -9223372036854775807L;
            }

            var18 = var0.readUnsignedShort();
            var17 = var0.readUnsignedByte();
            var16 = var0.readUnsignedByte();
         } else {
            var10 = false;
            var4 = -9223372036854775807L;
            var12 = false;
            var19 = -9223372036854775807L;
            var18 = 0;
            var17 = 0;
            var16 = 0;
            var11 = false;
         }

         return new SpliceScheduleCommand.Event(var8, var13, var10, var11, var14, var4, var12, var19, var18, var17, var16);
      }

      private void writeToParcel(Parcel var1) {
         var1.writeLong(this.spliceEventId);
         var1.writeByte((byte)this.spliceEventCancelIndicator);
         var1.writeByte((byte)this.outOfNetworkIndicator);
         var1.writeByte((byte)this.programSpliceFlag);
         int var3 = this.componentSpliceList.size();
         var1.writeInt(var3);

         for (int var2 = 0; var2 < var3; var2++) {
            this.componentSpliceList.get(var2).writeToParcel(var1);
         }

         var1.writeLong(this.utcSpliceTime);
         var1.writeByte((byte)this.autoReturn);
         var1.writeLong(this.breakDurationUs);
         var1.writeInt(this.uniqueProgramId);
         var1.writeInt(this.availNum);
         var1.writeInt(this.availsExpected);
      }
   }
}
