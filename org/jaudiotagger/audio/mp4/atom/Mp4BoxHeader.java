package org.jaudiotagger.audio.mp4.atom;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.InvalidBoxHeaderException;
import org.jaudiotagger.audio.exceptions.NullBoxIdException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;

public class Mp4BoxHeader {
   public static final String CHARSET_UTF_8 = "UTF-8";
   public static final int HEADER_LENGTH = 8;
   public static final int IDENTIFIER_LENGTH = 4;
   public static final int IDENTIFIER_POS = 4;
   public static final int OFFSET_LENGTH = 4;
   public static final int OFFSET_POS = 0;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.mp4.atom");
   protected ByteBuffer dataBuffer;
   private long filePos;
   private String id;
   protected int length;

   public Mp4BoxHeader() {
   }

   public Mp4BoxHeader(String var1) {
      if (var1.length() == 4) {
         ByteBuffer var2 = ByteBuffer.allocate(8);
         this.dataBuffer = var2;

         try {
            this.id = var1;
            var2.put(4, var1.getBytes("ISO-8859-1")[0]);
            this.dataBuffer.put(5, var1.getBytes("ISO-8859-1")[1]);
            this.dataBuffer.put(6, var1.getBytes("ISO-8859-1")[2]);
            this.dataBuffer.put(7, var1.getBytes("ISO-8859-1")[3]);
         } catch (UnsupportedEncodingException var3) {
            throw new RuntimeException(var3);
         }
      } else {
         throw new RuntimeException("Invalid length:atom idenifier should always be 4 characters long");
      }
   }

   public Mp4BoxHeader(ByteBuffer var1) {
      this.update(var1);
   }

   public static Mp4BoxHeader seekWithinLevel(RandomAccessFile var0, String var1) throws IOException {
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Started searching for:");
      var4.append(var1);
      var4.append(" in file at:");
      var4.append(var0.getChannel().position());
      var3.finer(var4.toString());
      Mp4BoxHeader var9 = new Mp4BoxHeader();
      ByteBuffer var8 = ByteBuffer.allocate(8);
      if (var0.getChannel().read(var8) != 8) {
         return null;
      } else {
         ((Buffer)var8).rewind();
         var9.update(var8);

         while (!var9.getId().equals(var1)) {
            Logger var6 = logger;
            StringBuilder var5 = new StringBuilder();
            var5.append("Found:");
            var5.append(var9.getId());
            var5.append(" Still searching for:");
            var5.append(var1);
            var5.append(" in file at:");
            var5.append(var0.getChannel().position());
            var6.finer(var5.toString());
            if (var9.getLength() < 8) {
               return null;
            }

            int var2 = var0.skipBytes(var9.getDataLength());
            Logger var10 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append("Skipped:");
            var12.append(var2);
            var10.finer(var12.toString());
            if (var2 < var9.getDataLength()) {
               return null;
            }

            ((Buffer)var8).rewind();
            var2 = var0.getChannel().read(var8);
            Logger var11 = logger;
            StringBuilder var13 = new StringBuilder();
            var13.append("Header Bytes Read:");
            var13.append(var2);
            var11.finer(var13.toString());
            ((Buffer)var8).rewind();
            if (var2 != 8) {
               return null;
            }

            var9.update(var8);
         }

         return var9;
      }
   }

   public static Mp4BoxHeader seekWithinLevel(ByteBuffer var0, String var1) throws IOException {
      Logger var2 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Started searching for:");
      var3.append(var1);
      var3.append(" in bytebuffer at");
      var3.append(var0.position());
      var2.finer(var3.toString());
      Mp4BoxHeader var5 = new Mp4BoxHeader();
      if (var0.remaining() >= 8) {
         var5.update(var0);

         while (!var5.getId().equals(var1)) {
            Logger var6 = logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("Found:");
            var4.append(var5.getId());
            var4.append(" Still searching for:");
            var4.append(var1);
            var4.append(" in bytebuffer at");
            var4.append(var0.position());
            var6.finer(var4.toString());
            if (var5.getLength() < 8) {
               return null;
            }

            if (var0.remaining() < var5.getLength() - 8) {
               return null;
            }

            ((Buffer)var0).position(var0.position() + (var5.getLength() - 8));
            if (var0.remaining() < 8) {
               return null;
            }

            var5.update(var0);
         }

         Logger var8 = logger;
         var3 = new StringBuilder();
         var3.append("Found:");
         var3.append(var1);
         var3.append(" in bytebuffer at");
         var3.append(var0.position());
         var8.finer(var3.toString());
         return var5;
      } else {
         return null;
      }
   }

   public int getDataLength() {
      return this.length - 8;
   }

   public String getEncoding() {
      return "UTF-8";
   }

   public long getFilePos() {
      return this.filePos;
   }

   public ByteBuffer getHeaderData() {
      ((Buffer)this.dataBuffer).rewind();
      return this.dataBuffer;
   }

   public String getId() {
      return this.id;
   }

   public int getLength() {
      return this.length;
   }

   public void setFilePos(long var1) {
      this.filePos = var1;
   }

   public void setId(int var1) {
      byte[] var2 = Utils.getSizeBEInt32(var1);
      this.dataBuffer.put(5, var2[0]);
      this.dataBuffer.put(6, var2[1]);
      this.dataBuffer.put(7, var2[2]);
      this.dataBuffer.put(8, var2[3]);
      this.length = var1;
   }

   public void setLength(int var1) {
      byte[] var2 = Utils.getSizeBEInt32(var1);
      this.dataBuffer.put(0, var2[0]);
      this.dataBuffer.put(1, var2[1]);
      this.dataBuffer.put(2, var2[2]);
      this.dataBuffer.put(3, var2[3]);
      this.length = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Box ");
      var1.append(this.id);
      var1.append(":length");
      var1.append(this.length);
      var1.append(":filepos:");
      var1.append(this.filePos);
      return var1.toString();
   }

   public void update(ByteBuffer var1) {
      byte[] var2 = new byte[8];
      var1.get(var2);
      this.dataBuffer = ByteBuffer.wrap(var2);
      this.length = Utils.getIntBE(var2, 0, 3);
      this.id = Utils.getString(var2, 4, 4, "ISO-8859-1");
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Mp4BoxHeader id:");
      var4.append(this.id);
      var4.append(":length:");
      var4.append(this.length);
      var3.finest(var4.toString());
      if (!this.id.equals("\u0000\u0000\u0000\u0000")) {
         if (this.length < 8) {
            throw new InvalidBoxHeaderException(ErrorMessage.MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID.getMsg(this.id, this.length));
         }
      } else {
         throw new NullBoxIdException(ErrorMessage.MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID.getMsg(this.id));
      }
   }
}
