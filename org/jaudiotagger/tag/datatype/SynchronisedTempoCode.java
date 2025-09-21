package org.jaudiotagger.tag.datatype;

import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTypes;

public class SynchronisedTempoCode extends AbstractDataType implements Cloneable {
   private TempoCode tempo = new TempoCode("SynchronisedTempoData", null, 1);
   private NumberFixedLength timestamp = new NumberFixedLength("DateTime", null, 4);

   public SynchronisedTempoCode(String var1, AbstractTagFrameBody var2) {
      this(var1, var2, 0, 0L);
   }

   public SynchronisedTempoCode(String var1, AbstractTagFrameBody var2, int var3, long var4) {
      super(var1, var2);
      this.setBody(var2);
      this.tempo.setValue(Integer.valueOf(var3));
      this.timestamp.setValue(var4);
   }

   public SynchronisedTempoCode(SynchronisedTempoCode var1) {
      super(var1);
      this.tempo.setValue(var1.tempo.getValue());
      this.timestamp.setValue(var1.timestamp.getValue());
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return new SynchronisedTempoCode(this);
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
            if (this.getTempo() == var1.getTempo() && this.getTimestamp() == var1.getTimestamp()) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public int getSize() {
      return this.tempo.getSize() + this.timestamp.getSize();
   }

   public int getTempo() {
      return ((Number)this.tempo.getValue()).intValue();
   }

   public long getTimestamp() {
      return ((Number)this.timestamp.getValue()).longValue();
   }

   @Override
   public int hashCode() {
      TempoCode var3 = this.tempo;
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
         this.tempo.readByteArray(var1, var2);
         var3 = this.tempo.getSize();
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
      this.tempo.setBody(var1);
      this.timestamp.setBody(var1);
   }

   public void setTempo(int var1) {
      if (var1 >= 0 && var1 <= 510) {
         this.tempo.setValue(Integer.valueOf(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Tempo must be a positive value less than 511: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setTimestamp(long var1) {
      this.timestamp.setValue(var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("");
      var1.append(this.getTempo());
      var1.append(" (\"");
      var1.append(EventTimingTypes.getInstanceOf().getValueForId(this.getTempo()));
      var1.append("\"), ");
      var1.append(this.getTimestamp());
      return var1.toString();
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var1 = this.tempo.writeByteArray();
      byte[] var2 = this.timestamp.writeByteArray();
      if (var1 != null && var2 != null) {
         byte[] var3 = new byte[var1.length + var2.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);
         System.arraycopy(var2, 0, var3, var1.length, var2.length);
         return var3;
      } else {
         return null;
      }
   }
}
