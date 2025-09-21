package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

public class Mp4TrackField extends Mp4TagTextNumberField {
   private static final int NONE_END_VALUE_INDEX = 3;
   private static final int NONE_VALUE_INDEX = 0;
   private static final int TRACK_NO_INDEX = 1;
   private static final int TRACK_TOTAL_INDEX = 2;

   public Mp4TrackField(int var1) {
      super(Mp4FieldKey.TRACK.getFieldName(), String.valueOf(var1));
      this.numbers = new ArrayList<>();
      this.numbers.add(new Short("0"));
      this.numbers.add((short)var1);
      this.numbers.add(new Short("0"));
      this.numbers.add(new Short("0"));
   }

   public Mp4TrackField(int var1, int var2) {
      super(Mp4FieldKey.TRACK.getFieldName(), String.valueOf(var1));
      this.numbers = new ArrayList<>();
      this.numbers.add(new Short("0"));
      this.numbers.add((short)var1);
      this.numbers.add((short)var2);
      this.numbers.add(new Short("0"));
   }

   public Mp4TrackField(String var1) throws FieldDataInvalidException {
      super(Mp4FieldKey.TRACK.getFieldName(), var1);
      this.numbers = new ArrayList<>();
      this.numbers.add(new Short("0"));
      String[] var7 = var1.split("/");
      int var2 = var7.length;
      if (var2 != 1) {
         if (var2 != 2) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Value is invalid for field:");
            var8.append(this.id);
            throw new FieldDataInvalidException(var8.toString());
         }

         try {
            this.numbers.add(Short.parseShort(var7[0]));
         } catch (NumberFormatException var6) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Value of:");
            var3.append(var7[0]);
            var3.append(" is invalid for field:");
            var3.append(this.id);
            throw new FieldDataInvalidException(var3.toString());
         }

         try {
            this.numbers.add(Short.parseShort(var7[1]));
         } catch (NumberFormatException var5) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Value of:");
            var9.append(var7[1]);
            var9.append(" is invalid for field:");
            var9.append(this.id);
            throw new FieldDataInvalidException(var9.toString());
         }

         this.numbers.add(new Short("0"));
      } else {
         try {
            this.numbers.add(Short.parseShort(var7[0]));
         } catch (NumberFormatException var4) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Value of:");
            var10.append(var7[0]);
            var10.append(" is invalid for field:");
            var10.append(this.id);
            throw new FieldDataInvalidException(var10.toString());
         }

         this.numbers.add(new Short("0"));
         this.numbers.add(new Short("0"));
      }
   }

   public Mp4TrackField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var2 = new Mp4BoxHeader(var1);
      Mp4DataBox var3 = new Mp4DataBox(var2, var1);
      this.dataSize = var2.getDataLength();
      this.numbers = var3.getNumbers();
      StringBuffer var4 = new StringBuffer();
      if (this.numbers != null) {
         if (this.numbers.size() > 1 && this.numbers.get(1) > 0) {
            var4.append(this.numbers.get(1));
         }

         if (this.numbers.size() > 2 && this.numbers.get(2) > 0) {
            var4.append("/");
            var4.append(this.numbers.get(2));
         }
      }

      this.content = var4.toString();
   }

   public Short getTrackNo() {
      return this.numbers.get(1);
   }

   public Short getTrackTotal() {
      return this.numbers.size() <= 2 ? (short)0 : this.numbers.get(2);
   }

   public void setTrackNo(int var1) {
      this.numbers.set(1, (short)var1);
   }

   public void setTrackTotal(int var1) {
      this.numbers.set(2, (short)var1);
   }
}
