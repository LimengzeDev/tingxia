package org.jaudiotagger.tag.datatype;

import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTypes;

public class EventTimingCode extends AbstractDataType implements Cloneable {
   private static final int SIZE = 5;
   private NumberFixedLength timestamp;
   private NumberHashMap type = new NumberHashMap("TypeOfEvent", null, 1);

   public EventTimingCode(String var1, AbstractTagFrameBody var2) {
      this(var1, var2, 0, 0L);
   }

   public EventTimingCode(String var1, AbstractTagFrameBody var2, int var3, long var4) {
      super(var1, var2);
      this.timestamp = new NumberFixedLength("DateTime", null, 4);
      this.setBody(var2);
      this.type.setValue(var3);
      this.timestamp.setValue(var4);
   }

   public EventTimingCode(EventTimingCode var1) {
      super(var1);
      this.timestamp = new NumberFixedLength("DateTime", null, 4);
      this.type.setValue(var1.type.getValue());
      this.timestamp.setValue(var1.timestamp.getValue());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return new EventTimingCode(this);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         if (var1 != null && this.getClass() == var1.getClass()) {
            if (!super.equals(var1)) {
               return false;
            }

            var1 = var1;
            if (this.getType() == var1.getType() && this.getTimestamp() == var1.getTimestamp()) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public int getSize() {
      return 5;
   }

   public long getTimestamp() {
      return ((Number)this.timestamp.getValue()).longValue();
   }

   public int getType() {
      return ((Number)this.type.getValue()).intValue();
   }

   @Override
   public int hashCode() {
      NumberHashMap var3 = this.type;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      NumberFixedLength var4 = this.timestamp;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      int var3 = this.getSize();
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("offset:");
      var4.append(var2);
      var5.finest(var4.toString());
      if (var2 <= var1.length - var3) {
         this.type.readByteArray(var1, var2);
         var3 = this.type.getSize();
         this.timestamp.readByteArray(var1, var2 + var3);
         this.timestamp.getSize();
      } else {
         logger.warning("Invalid size for FrameBody");
         throw new InvalidDataTypeException("Invalid size for FrameBody");
      }
   }

   @Override
   public void setBody(AbstractTagFrameBody var1) {
      super.setBody(var1);
      this.type.setBody(var1);
      this.timestamp.setBody(var1);
   }

   public void setTimestamp(long var1) {
      this.timestamp.setValue(var1);
   }

   public void setType(int var1) {
      this.type.setValue(var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("");
      var1.append(this.getType());
      var1.append(" (\"");
      var1.append(EventTimingTypes.getInstanceOf().getValueForId(this.getType()));
      var1.append("\"), ");
      var1.append(this.getTimestamp());
      return var1.toString();
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var3 = this.type.writeByteArray();
      byte[] var1 = this.timestamp.writeByteArray();
      if (var3 != null && var1 != null) {
         byte[] var2 = new byte[var3.length + var1.length];
         System.arraycopy(var3, 0, var2, 0, var3.length);
         System.arraycopy(var1, 0, var2, var3.length, var1.length);
         return var2;
      } else {
         return null;
      }
   }
}
