package org.jaudiotagger.tag.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.AbstractMp4Box;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.mp4.field.Mp4FieldType;

public class Mp4DataBox extends AbstractMp4Box {
   public static final int DATA_HEADER_LENGTH = 16;
   public static final String IDENTIFIER = "data";
   public static final int NULL_LENGTH = 4;
   public static final int NUMBER_LENGTH = 2;
   public static final int PRE_DATA_LENGTH = 8;
   public static final int TYPE_LENGTH = 3;
   public static final int TYPE_POS = 1;
   public static final int TYPE_POS_INCLUDING_HEADER = 9;
   public static final int VERSION_LENGTH = 1;
   private byte[] bytedata;
   private String content;
   private List<Short> numbers;
   private int type;

   public Mp4DataBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      if (!var1.getId().equals("data")) {
         StringBuilder var13 = new StringBuilder();
         var13.append("Unable to process data box because identifier is:");
         var13.append(var1.getId());
         throw new RuntimeException(var13.toString());
      } else {
         this.dataBuffer = var2.slice();
         int var4 = Utils.getIntBE(this.dataBuffer, 1, 3);
         this.type = var4;
         if (var4 == Mp4FieldType.TEXT.getFileClassId()) {
            this.content = Utils.getString(this.dataBuffer, 8, var1.getDataLength() - 8, var1.getEncoding());
         } else {
            int var6 = this.type;
            int var7 = Mp4FieldType.IMPLICIT.getFileClassId();
            var4 = 0;
            int var5 = 0;
            if (var6 == var7) {
               this.numbers = new ArrayList<>();

               for (int var16 = var5; var16 < (var1.getDataLength() - 8) / 2; var16++) {
                  var2 = this.dataBuffer;
                  var5 = var16 * 2 + 8;
                  short var3 = Utils.getShortBE(var2, var5, var5 + 1);
                  this.numbers.add(var3);
               }

               StringBuffer var9 = new StringBuffer();
               ListIterator var11 = this.numbers.listIterator();

               while (var11.hasNext()) {
                  var9.append(var11.next());
                  if (var11.hasNext()) {
                     var9.append("/");
                  }
               }

               this.content = var9.toString();
            } else if (this.type == Mp4FieldType.INTEGER.getFileClassId()) {
               StringBuilder var8 = new StringBuilder();
               var8.append(Utils.getIntBE(this.dataBuffer, 8, var1.getDataLength() - 1));
               var8.append("");
               this.content = var8.toString();
               this.bytedata = new byte[var1.getDataLength() - 8];
               var5 = var2.position();
               ((Buffer)var2).position(var5 + 8);
               var2.get(this.bytedata);
               ((Buffer)var2).position(var5);

               for (this.numbers = new ArrayList<>(); var4 < (var1.getDataLength() - 8) / 2; var4++) {
                  var2 = this.dataBuffer;
                  var5 = var4 * 2 + 8;
                  short var14 = Utils.getShortBE(var2, var5, var5 + 1);
                  this.numbers.add(var14);
               }
            } else if (this.type == Mp4FieldType.COVERART_JPEG.getFileClassId()) {
               this.content = Utils.getString(this.dataBuffer, 8, var1.getDataLength() - 8, var1.getEncoding());
            }
         }
      }
   }

   public byte[] getByteData() {
      return this.bytedata;
   }

   public String getContent() {
      return this.content;
   }

   public List<Short> getNumbers() {
      return this.numbers;
   }

   public int getType() {
      return this.type;
   }
}
