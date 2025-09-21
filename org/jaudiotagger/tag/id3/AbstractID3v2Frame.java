package org.jaudiotagger.tag.id3;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.PaddingException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyEncrypted;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUnsupported;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.utils.EqualsUtil;

public abstract class AbstractID3v2Frame extends AbstractTagFrame implements TagTextField {
   protected static final String TYPE_FRAME = "frame";
   protected static final String TYPE_FRAME_SIZE = "frameSize";
   protected static final String UNSUPPORTED_ID = "Unsupported";
   AbstractID3v2Frame.EncodingFlags encodingFlags;
   protected int frameSize;
   protected String identifier = "";
   private String loggingFilename = "";
   AbstractID3v2Frame.StatusFlags statusFlags = null;

   protected AbstractID3v2Frame() {
      this.encodingFlags = null;
   }

   public AbstractID3v2Frame(String var1) {
      this.encodingFlags = null;
      Logger var2 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Creating empty frame of type");
      var3.append(var1);
      var2.config(var3.toString());
      this.identifier = var1;

      try {
         StringBuilder var11 = new StringBuilder();
         var11.append("org.jaudiotagger.tag.id3.framebody.FrameBody");
         var11.append(var1);
         this.frameBody = (AbstractTagFrameBody)Class.forName(var11.toString()).newInstance();
      } catch (ClassNotFoundException var6) {
         logger.severe(var6.getMessage());
         this.frameBody = new FrameBodyUnsupported(var1);
      } catch (InstantiationException var7) {
         Logger var15 = logger;
         Level var10 = Level.SEVERE;
         var3 = new StringBuilder();
         var3.append("InstantiationException:");
         var3.append(var1);
         var15.log(var10, var3.toString(), (Throwable)var7);
         throw new RuntimeException(var7);
      } catch (IllegalAccessException var8) {
         Logger var5 = logger;
         Level var4 = Level.SEVERE;
         StringBuilder var9 = new StringBuilder();
         var9.append("IllegalAccessException:");
         var9.append(var1);
         var5.log(var4, var9.toString(), (Throwable)var8);
         throw new RuntimeException(var8);
      }

      this.frameBody.setHeader(this);
      if (this instanceof ID3v24Frame) {
         this.frameBody.setTextEncoding(TagOptionSingleton.getInstance().getId3v24DefaultTextEncoding());
      } else if (this instanceof ID3v23Frame) {
         this.frameBody.setTextEncoding(TagOptionSingleton.getInstance().getId3v23DefaultTextEncoding());
      }

      var2 = logger;
      var3 = new StringBuilder();
      var3.append("Created empty frame of type");
      var3.append(var1);
      var2.config(var3.toString());
   }

   public AbstractID3v2Frame(AbstractID3v2Frame var1) {
      super(var1);
      this.encodingFlags = null;
   }

   public AbstractID3v2Frame(AbstractID3v2FrameBody var1) {
      this.encodingFlags = null;
      this.frameBody = var1;
      this.frameBody.setHeader(this);
   }

   @Override
   public void copyContent(TagField var1) {
   }

   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("frame", this.getIdentifier());
      MP3File.getStructureFormatter().closeHeadingElement("frame");
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof AbstractID3v2Frame) ? false : super.equals((AbstractID3v2Frame)var1);
      }
   }

   @Override
   public String getContent() {
      return this.getBody().getUserFriendlyValue();
   }

   @Override
   public String getEncoding() {
      return TextEncoding.getInstanceOf().getValueForId(this.getBody().getTextEncoding());
   }

   public AbstractID3v2Frame.EncodingFlags getEncodingFlags() {
      return this.encodingFlags;
   }

   protected abstract int getFrameHeaderSize();

   protected abstract int getFrameIdSize();

   protected abstract int getFrameSizeSize();

   @Override
   public String getId() {
      return this.getIdentifier();
   }

   @Override
   public String getIdentifier() {
      return this.identifier;
   }

   protected String getLoggingFilename() {
      return this.loggingFilename;
   }

   @Override
   public byte[] getRawContent() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      this.write(var1);
      return var1.toByteArray();
   }

   public AbstractID3v2Frame.StatusFlags getStatusFlags() {
      return this.statusFlags;
   }

   @Override
   public void isBinary(boolean var1) {
   }

   @Override
   public boolean isEmpty() {
      return this.getBody() == null;
   }

   protected boolean isPadding(byte[] var1) {
      return var1[0] == 0 && var1[1] == 0 && var1[2] == 0 && var1[3] == 0;
   }

   protected AbstractID3v2FrameBody readBody(String var1, ByteBuffer var2, int var3) throws InvalidFrameException, InvalidDataTypeException {
      logger.finest("Creating framebody:start");

      label45: {
         AbstractID3v2FrameBody var25;
         try {
            StringBuilder var24 = new StringBuilder();
            var24.append("org.jaudiotagger.tag.id3.framebody.FrameBody");
            var24.append(var1);
            var25 = (AbstractID3v2FrameBody)Class.forName(var24.toString())
               .getConstructor(Class.forName("java.nio.ByteBuffer"), int.class)
               .newInstance(var2, var3);
         } catch (ClassNotFoundException var8) {
            Logger var23 = logger;
            StringBuilder var28 = new StringBuilder();
            var28.append(this.getLoggingFilename());
            var28.append(":");
            var28.append("Identifier not recognised:");
            var28.append(var1);
            var28.append(" using FrameBodyUnsupported");
            var23.config(var28.toString());

            try {
               var16 = new FrameBodyUnsupported(var2, var3);
               break label45;
            } catch (InvalidFrameException var6) {
               throw var6;
            } catch (InvalidTagException var7) {
               throw new InvalidFrameException(var7.getMessage());
            }
         } catch (InvocationTargetException var9) {
            Logger var18 = logger;
            StringBuilder var22 = new StringBuilder();
            var22.append(this.getLoggingFilename());
            var22.append(":");
            var22.append("An error occurred within abstractID3v2FrameBody for identifier:");
            var22.append(var1);
            var22.append(":");
            var22.append(var9.getCause().getMessage());
            var18.severe(var22.toString());
            if (!(var9.getCause() instanceof Error)) {
               if (!(var9.getCause() instanceof RuntimeException)) {
                  if (!(var9.getCause() instanceof InvalidFrameException)) {
                     if (var9.getCause() instanceof InvalidDataTypeException) {
                        throw (InvalidDataTypeException)var9.getCause();
                     }

                     throw new InvalidFrameException(var9.getCause().getMessage());
                  }

                  throw (InvalidFrameException)var9.getCause();
               }

               throw (RuntimeException)var9.getCause();
            }

            throw (Error)var9.getCause();
         } catch (NoSuchMethodException var10) {
            Logger var21 = logger;
            Level var15 = Level.SEVERE;
            StringBuilder var27 = new StringBuilder();
            var27.append(this.getLoggingFilename());
            var27.append(":");
            var27.append("No such method:");
            var27.append(var10.getMessage());
            var21.log(var15, var27.toString(), (Throwable)var10);
            throw new RuntimeException(var10.getMessage());
         } catch (InstantiationException var11) {
            Logger var14 = logger;
            Level var17 = Level.SEVERE;
            StringBuilder var20 = new StringBuilder();
            var20.append(this.getLoggingFilename());
            var20.append(":");
            var20.append("Instantiation exception:");
            var20.append(var11.getMessage());
            var14.log(var17, var20.toString(), (Throwable)var11);
            throw new RuntimeException(var11.getMessage());
         } catch (IllegalAccessException var12) {
            Logger var5 = logger;
            Level var13 = Level.SEVERE;
            StringBuilder var4 = new StringBuilder();
            var4.append(this.getLoggingFilename());
            var4.append(":");
            var4.append("Illegal access exception :");
            var4.append(var12.getMessage());
            var5.log(var13, var4.toString(), (Throwable)var12);
            throw new RuntimeException(var12.getMessage());
         }

         var16 = var25;
      }

      Logger var19 = logger;
      StringBuilder var26 = new StringBuilder();
      var26.append(this.getLoggingFilename());
      var26.append(":");
      var26.append("Created framebody:end");
      var26.append(((AbstractID3v2FrameBody)var16).getIdentifier());
      var19.finest(var26.toString());
      ((AbstractID3v2FrameBody)var16).setHeader(this);
      return (AbstractID3v2FrameBody)var16;
   }

   protected AbstractID3v2FrameBody readBody(String var1, AbstractID3v2FrameBody var2) throws InvalidFrameException {
      AbstractID3v2FrameBody var25;
      try {
         StringBuilder var24 = new StringBuilder();
         var24.append("org.jaudiotagger.tag.id3.framebody.FrameBody");
         var24.append(var1);
         var25 = (AbstractID3v2FrameBody)Class.forName(var24.toString()).getConstructor(var2.getClass()).newInstance(var2);
      } catch (ClassNotFoundException var7) {
         Logger var17 = logger;
         StringBuilder var23 = new StringBuilder();
         var23.append("Identifier not recognised:");
         var23.append(var1);
         var23.append(" unable to create framebody");
         var17.config(var23.toString());
         StringBuilder var18 = new StringBuilder();
         var18.append("FrameBody");
         var18.append(var1);
         var18.append(" does not exist");
         throw new InvalidFrameException(var18.toString());
      } catch (NoSuchMethodException var8) {
         Logger var28 = logger;
         Level var21 = Level.SEVERE;
         StringBuilder var5 = new StringBuilder();
         var5.append("No such method:");
         var5.append(var8.getMessage());
         var28.log(var21, var5.toString(), (Throwable)var8);
         StringBuilder var22 = new StringBuilder();
         var22.append("FrameBody");
         var22.append(var1);
         var22.append(" does not have a constructor that takes:");
         var22.append(var2.getClass().getName());
         throw new InvalidFrameException(var22.toString());
      } catch (InvocationTargetException var9) {
         logger.severe("An error occurred within abstractID3v2FrameBody");
         Logger var27 = logger;
         Level var20 = Level.SEVERE;
         StringBuilder var16 = new StringBuilder();
         var16.append("Invocation target exception:");
         var16.append(var9.getCause().getMessage());
         var27.log(var20, var16.toString(), var9.getCause());
         if (!(var9.getCause() instanceof Error)) {
            if (var9.getCause() instanceof RuntimeException) {
               throw (RuntimeException)var9.getCause();
            }

            throw new InvalidFrameException(var9.getCause().getMessage());
         }

         throw (Error)var9.getCause();
      } catch (InstantiationException var10) {
         Logger var26 = logger;
         Level var3 = Level.SEVERE;
         StringBuilder var13 = new StringBuilder();
         var13.append("Instantiation exception:");
         var13.append(var10.getMessage());
         var26.log(var3, var13.toString(), (Throwable)var10);
         throw new RuntimeException(var10.getMessage());
      } catch (IllegalAccessException var11) {
         Logger var15 = logger;
         Level var12 = Level.SEVERE;
         StringBuilder var4 = new StringBuilder();
         var4.append("Illegal access exception :");
         var4.append(var11.getMessage());
         var15.log(var12, var4.toString(), (Throwable)var11);
         throw new RuntimeException(var11.getMessage());
      }

      Logger var14 = logger;
      StringBuilder var19 = new StringBuilder();
      var19.append("frame Body created");
      var19.append(var25.getIdentifier());
      var14.finer(var19.toString());
      var25.setHeader(this);
      return var25;
   }

   protected AbstractID3v2FrameBody readEncryptedBody(String var1, ByteBuffer var2, int var3) throws InvalidFrameException, InvalidDataTypeException {
      try {
         FrameBodyEncrypted var4 = new FrameBodyEncrypted(var1, var2, var3);
         var4.setHeader(this);
         return var4;
      } catch (InvalidTagException var5) {
         throw new InvalidDataTypeException(var5);
      }
   }

   protected String readIdentifier(ByteBuffer var1) throws PaddingException, InvalidFrameException {
      byte[] var2 = new byte[this.getFrameIdSize()];
      if (var1.position() + this.getFrameHeaderSize() < var1.limit()) {
         var1.get(var2, 0, this.getFrameIdSize());
         if (!this.isPadding(var2)) {
            this.identifier = new String(var2);
            Logger var6 = logger;
            StringBuilder var8 = new StringBuilder();
            var8.append(this.getLoggingFilename());
            var8.append(":");
            var8.append("Identifier is");
            var8.append(this.identifier);
            var6.fine(var8.toString());
            return this.identifier;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getLoggingFilename());
            var5.append(":only padding found");
            throw new PaddingException(var5.toString());
         }
      } else {
         Logger var7 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getLoggingFilename());
         var3.append(":");
         var3.append("No space to find another frame:");
         var7.warning(var3.toString());
         StringBuilder var4 = new StringBuilder();
         var4.append(this.getLoggingFilename());
         var4.append(":");
         var4.append("No space to find another frame");
         throw new InvalidFrameException(var4.toString());
      }
   }

   @Override
   public void setContent(String var1) {
      throw new UnsupportedOperationException("Not implemented please use the generic tag methods for setting content");
   }

   protected void setLoggingFilename(String var1) {
      this.loggingFilename = var1;
   }

   public abstract void write(ByteArrayOutputStream var1);

   class EncodingFlags {
      protected static final String TYPE_FLAGS = "encodingFlags";
      protected byte flags;
      final AbstractID3v2Frame this$0;

      protected EncodingFlags(AbstractID3v2Frame var1) {
         this.this$0 = var1;
         this.resetFlags();
      }

      protected EncodingFlags(AbstractID3v2Frame var1, byte var2) {
         this.this$0 = var1;
         this.setFlags(var2);
      }

      public void createStructure() {
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AbstractID3v2Frame.EncodingFlags)) {
            return false;
         } else {
            var1 = var1;
            return EqualsUtil.areEqual((long)this.getFlags(), (long)var1.getFlags());
         }
      }

      public byte getFlags() {
         return this.flags;
      }

      public void resetFlags() {
         this.setFlags((byte)0);
      }

      public void setFlags(byte var1) {
         this.flags = var1;
      }
   }

   public class StatusFlags {
      protected static final String TYPE_FLAGS = "statusFlags";
      protected byte originalFlags;
      final AbstractID3v2Frame this$0;
      protected byte writeFlags;

      protected StatusFlags(AbstractID3v2Frame var1) {
         this.this$0 = var1;
      }

      public void createStructure() {
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AbstractID3v2Frame.StatusFlags)) {
            return false;
         } else {
            var1 = var1;
            if (!EqualsUtil.areEqual((long)this.getOriginalFlags(), (long)var1.getOriginalFlags())
               || !EqualsUtil.areEqual((long)this.getWriteFlags(), (long)var1.getWriteFlags())) {
               var2 = false;
            }

            return var2;
         }
      }

      public byte getOriginalFlags() {
         return this.originalFlags;
      }

      public byte getWriteFlags() {
         return this.writeFlags;
      }
   }
}
