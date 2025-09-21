package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.NumberVariableLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyPOPM extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   private static final int COUNTER_MINIMUM_FIELD_SIZE = 0;
   public static final String MEDIA_MONKEY_NO_EMAIL = "no@email";
   private static final int RATING_FIELD_SIZE = 1;

   public FrameBodyPOPM() {
      this.setObjectValue("Email", "");
      Long var1 = 0L;
      this.setObjectValue("Rating", var1);
      this.setObjectValue("Counter", var1);
   }

   public FrameBodyPOPM(String var1, long var2, long var4) {
      this.setObjectValue("Email", var1);
      this.setObjectValue("Rating", Long.valueOf(var2));
      this.setObjectValue("Counter", Long.valueOf(var4));
   }

   public FrameBodyPOPM(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyPOPM(FrameBodyPOPM var1) {
      super(var1);
   }

   public long getCounter() {
      return ((Number)this.getObjectValue("Counter")).longValue();
   }

   public String getEmailToUser() {
      return (String)this.getObjectValue("Email");
   }

   @Override
   public String getIdentifier() {
      return "POPM";
   }

   public long getRating() {
      return ((Number)this.getObjectValue("Rating")).longValue();
   }

   @Override
   public String getUserFriendlyValue() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getEmailToUser());
      var1.append(":");
      var1.append(this.getRating());
      var1.append(":");
      var1.append(this.getCounter());
      return var1.toString();
   }

   public void parseString(String var1) {
      try {
         this.setRating((long)Integer.parseInt(var1));
         this.setEmailToUser("no@email");
      } catch (NumberFormatException var2) {
      }
   }

   public void setCounter(long var1) {
      this.setObjectValue("Counter", Long.valueOf(var1));
   }

   public void setEmailToUser(String var1) {
      this.setObjectValue("Email", var1);
   }

   public void setRating(long var1) {
      this.setObjectValue("Rating", Long.valueOf(var1));
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Email", this));
      this.objectList.add(new NumberFixedLength("Rating", this, 1));
      this.objectList.add(new NumberVariableLength("Counter", this, 0));
   }
}
