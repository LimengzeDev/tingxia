package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.logging.Logger;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public abstract class AbstractID3v2FrameBody extends AbstractTagFrameBody {
   protected static final String TYPE_BODY = "body";
   private int size;

   protected AbstractID3v2FrameBody() {
   }

   protected AbstractID3v2FrameBody(ByteBuffer var1, int var2) throws InvalidTagException {
      this.setSize(var2);
      this.read(var1);
   }

   protected AbstractID3v2FrameBody(AbstractID3v2FrameBody var1) {
      super(var1);
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("body", "");
      Iterator var1 = this.objectList.iterator();

      while (var1.hasNext()) {
         ((AbstractDataType)var1.next()).createStructure();
      }

      MP3File.getStructureFormatter().closeHeadingElement("body");
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof AbstractID3v2FrameBody && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public abstract String getIdentifier();

   @Override
   public int getSize() {
      return this.size;
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      int var3 = this.getSize();
      Logger var4 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append("Reading body for");
      var5.append(this.getIdentifier());
      var5.append(":");
      var5.append(var3);
      var4.config(var5.toString());
      byte[] var11 = new byte[var3];
      var1.get(var11);
      Iterator var6 = this.objectList.iterator();
      int var2 = 0;

      while (var6.hasNext()) {
         AbstractDataType var13 = (AbstractDataType)var6.next();
         Logger var7 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("offset:");
         var9.append(var2);
         var7.finest(var9.toString());
         if (var2 > var3) {
            logger.warning("Invalid Size for FrameBody");
            throw new InvalidFrameException("Invalid size for Frame Body");
         }

         try {
            var13.readByteArray(var11, var2);
         } catch (InvalidDataTypeException var8) {
            Logger var10 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append("Problem reading datatype within Frame Body:");
            var12.append(var8.getMessage());
            var10.warning(var12.toString());
            throw var8;
         }

         var2 += var13.getSize();
      }
   }

   public void setSize() {
      this.size = 0;

      for (AbstractDataType var1 : this.objectList) {
         this.size = this.size + var1.getSize();
      }
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   public void write(ByteArrayOutputStream var1) {
      Logger var2 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Writing frame body for");
      var3.append(this.getIdentifier());
      var3.append(":Est Size:");
      var3.append(this.size);
      var2.config(var3.toString());
      Iterator var8 = this.objectList.iterator();

      while (var8.hasNext()) {
         byte[] var6 = ((AbstractDataType)var8.next()).writeByteArray();
         if (var6 != null) {
            try {
               var1.write(var6);
            } catch (IOException var4) {
               throw new RuntimeException(var4);
            }
         }
      }

      this.setSize();
      Logger var5 = logger;
      StringBuilder var7 = new StringBuilder();
      var7.append("Written frame body for");
      var7.append(this.getIdentifier());
      var7.append(":Real Size:");
      var7.append(this.size);
      var5.config(var7.toString());
   }
}
