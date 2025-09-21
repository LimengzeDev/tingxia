package org.jaudiotagger.tag.id3;

import java.util.logging.Logger;

public abstract class AbstractID3Tag extends AbstractTag {
   protected static final String TAG_RELEASE = "ID3v";
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");
   private String loggingFilename = "";

   public AbstractID3Tag() {
   }

   public AbstractID3Tag(AbstractID3Tag var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ID3v");
      var1.append(this.getRelease());
      var1.append(".");
      var1.append(this.getMajorVersion());
      var1.append(".");
      var1.append(this.getRevision());
      return var1.toString();
   }

   protected String getLoggingFilename() {
      return this.loggingFilename;
   }

   public abstract byte getMajorVersion();

   public abstract byte getRelease();

   public abstract byte getRevision();

   protected void setLoggingFilename(String var1) {
      this.loggingFilename = var1;
   }
}
