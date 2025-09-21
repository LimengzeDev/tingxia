package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;

public final class TextInformationFrame extends Id3Frame {
   public static final Creator<TextInformationFrame> CREATOR = new Creator<TextInformationFrame>() {
      public TextInformationFrame createFromParcel(Parcel var1) {
         return new TextInformationFrame(var1);
      }

      public TextInformationFrame[] newArray(int var1) {
         return new TextInformationFrame[var1];
      }
   };
   public final String description;
   public final String value;

   TextInformationFrame(Parcel var1) {
      super((String)Util.castNonNull(var1.readString()));
      this.description = var1.readString();
      this.value = (String)Util.castNonNull(var1.readString());
   }

   public TextInformationFrame(String var1, String var2, String var3) {
      super(var1);
      this.description = var2;
      this.value = var3;
   }

   private static List<Integer> parseId3v2point4TimestampFrameForDate(String var0) {
      ArrayList var1 = new ArrayList();

      try {
         if (var0.length() >= 10) {
            var1.add(Integer.parseInt(var0.substring(0, 4)));
            var1.add(Integer.parseInt(var0.substring(5, 7)));
            var1.add(Integer.parseInt(var0.substring(8, 10)));
         } else if (var0.length() >= 7) {
            var1.add(Integer.parseInt(var0.substring(0, 4)));
            var1.add(Integer.parseInt(var0.substring(5, 7)));
         } else if (var0.length() >= 4) {
            var1.add(Integer.parseInt(var0.substring(0, 4)));
         }

         return var1;
      } catch (NumberFormatException var2) {
         return new ArrayList<>();
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.id, var1.id) || !Util.areEqual(this.description, var1.description) || !Util.areEqual(this.value, var1.value)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var3 = this.id.hashCode();
      String var4 = this.description;
      int var2 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.value;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return ((527 + var3) * 31 + var1) * 31 + var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      String var4 = this.id;
      var4.hashCode();
      int var3 = var4.hashCode();
      int var2 = -1;
      switch (var3) {
         case 82815:
            if (var4.equals("TAL")) {
               var2 = 0;
            }
            break;
         case 82878:
            if (var4.equals("TCM")) {
               var2 = 1;
            }
            break;
         case 82897:
            if (var4.equals("TDA")) {
               var2 = 2;
            }
            break;
         case 83253:
            if (var4.equals("TP1")) {
               var2 = 3;
            }
            break;
         case 83254:
            if (var4.equals("TP2")) {
               var2 = 4;
            }
            break;
         case 83255:
            if (var4.equals("TP3")) {
               var2 = 5;
            }
            break;
         case 83341:
            if (var4.equals("TRK")) {
               var2 = 6;
            }
            break;
         case 83378:
            if (var4.equals("TT2")) {
               var2 = 7;
            }
            break;
         case 83536:
            if (var4.equals("TXT")) {
               var2 = 8;
            }
            break;
         case 83552:
            if (var4.equals("TYE")) {
               var2 = 9;
            }
            break;
         case 2567331:
            if (var4.equals("TALB")) {
               var2 = 10;
            }
            break;
         case 2569357:
            if (var4.equals("TCOM")) {
               var2 = 11;
            }
            break;
         case 2569891:
            if (var4.equals("TDAT")) {
               var2 = 12;
            }
            break;
         case 2570401:
            if (var4.equals("TDRC")) {
               var2 = 13;
            }
            break;
         case 2570410:
            if (var4.equals("TDRL")) {
               var2 = 14;
            }
            break;
         case 2571565:
            if (var4.equals("TEXT")) {
               var2 = 15;
            }
            break;
         case 2575251:
            if (var4.equals("TIT2")) {
               var2 = 16;
            }
            break;
         case 2581512:
            if (var4.equals("TPE1")) {
               var2 = 17;
            }
            break;
         case 2581513:
            if (var4.equals("TPE2")) {
               var2 = 18;
            }
            break;
         case 2581514:
            if (var4.equals("TPE3")) {
               var2 = 19;
            }
            break;
         case 2583398:
            if (var4.equals("TRCK")) {
               var2 = 20;
            }
            break;
         case 2590194:
            if (var4.equals("TYER")) {
               var2 = 21;
            }
      }

      switch (var2) {
         case 0:
         case 10:
            var1.setAlbumTitle(this.value);
            break;
         case 1:
         case 11:
            var1.setComposer(this.value);
            break;
         case 2:
         case 12:
            try {
               var3 = Integer.parseInt(this.value.substring(2, 4));
               var2 = Integer.parseInt(this.value.substring(0, 2));
               var1.setRecordingMonth(var3).setRecordingDay(var2);
            } catch (StringIndexOutOfBoundsException | NumberFormatException var8) {
               boolean var20 = false;
            }
            break;
         case 3:
         case 17:
            var1.setArtist(this.value);
            break;
         case 4:
         case 18:
            var1.setAlbumArtist(this.value);
            break;
         case 5:
         case 19:
            var1.setConductor(this.value);
            break;
         case 6:
         case 20:
            String[] var16 = Util.split(this.value, "/");

            label167: {
               try {
                  var2 = Integer.parseInt(var16[0]);
                  if (var16.length > 1) {
                     var17 = Integer.parseInt(var16[1]);
                     break label167;
                  }
               } catch (NumberFormatException var7) {
                  boolean var18 = false;
                  break;
               }

               var17 = null;
            }

            try {
               var1.setTrackNumber(var2).setTotalTrackCount(var17);
            } catch (NumberFormatException var6) {
               boolean var19 = false;
            }
            break;
         case 7:
         case 16:
            var1.setTitle(this.value);
            break;
         case 8:
         case 15:
            var1.setWriter(this.value);
            break;
         case 9:
         case 21:
            try {
               var1.setRecordingYear(Integer.parseInt(this.value));
            } catch (NumberFormatException var5) {
               boolean var10001 = false;
            }
            break;
         case 13:
            List var15 = parseId3v2point4TimestampFrameForDate(this.value);
            var2 = var15.size();
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     break;
                  }

                  var1.setRecordingDay((Integer)var15.get(2));
               }

               var1.setRecordingMonth((Integer)var15.get(1));
            }

            var1.setRecordingYear((Integer)var15.get(0));
            break;
         case 14:
            List var14 = parseId3v2point4TimestampFrameForDate(this.value);
            var2 = var14.size();
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     return;
                  }

                  var1.setReleaseDay((Integer)var14.get(2));
               }

               var1.setReleaseMonth((Integer)var14.get(1));
            }

            var1.setReleaseYear((Integer)var14.get(0));
      }
   }

   @Override
   public String toString() {
      String var4 = this.id;
      String var2 = this.description;
      String var1 = this.value;
      StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 22 + String.valueOf(var2).length() + String.valueOf(var1).length());
      var3.append(var4);
      var3.append(": description=");
      var3.append(var2);
      var3.append(": value=");
      var3.append(var1);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeString(this.description);
      var1.writeString(this.value);
   }
}
