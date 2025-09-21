package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Logger;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public abstract class AbstractDataType {
   protected static final String TYPE_ELEMENT = "element";
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.datatype");
   protected AbstractTagFrameBody frameBody;
   protected String identifier;
   protected int size;
   protected Object value = null;

   protected AbstractDataType(String var1, AbstractTagFrameBody var2) {
      this.identifier = "";
      this.frameBody = null;
      this.identifier = var1;
      this.frameBody = var2;
   }

   protected AbstractDataType(String var1, AbstractTagFrameBody var2, Object var3) {
      this.identifier = "";
      this.frameBody = null;
      this.identifier = var1;
      this.frameBody = var2;
      this.setValue(var3);
   }

   public AbstractDataType(AbstractDataType var1) {
      this.identifier = "";
      this.frameBody = null;
      this.identifier = var1.identifier;
      StringBuilder var2 = (StringBuilder)var1.value;
      if (var2 == null) {
         this.value = null;
      } else if (var2 instanceof String) {
         this.value = var2;
      } else if (var2 instanceof Boolean) {
         this.value = var2;
      } else if (var2 instanceof Byte) {
         this.value = var2;
      } else if (var2 instanceof Character) {
         this.value = var2;
      } else if (var2 instanceof Double) {
         this.value = var2;
      } else if (var2 instanceof Float) {
         this.value = var2;
      } else if (var2 instanceof Integer) {
         this.value = var2;
      } else if (var2 instanceof Long) {
         this.value = var2;
      } else if (var2 instanceof Short) {
         this.value = var2;
      } else if (var2 instanceof MultipleTextEncodedStringNullTerminated.Values) {
         this.value = var2;
      } else if (var2 instanceof PairedTextEncodedStringNullTerminated.ValuePairs) {
         this.value = var2;
      } else if (var2 instanceof PartOfSet.PartOfSetValue) {
         this.value = var2;
      } else if (var2 instanceof boolean[]) {
         this.value = ((boolean[])var2).clone();
      } else if (var2 instanceof byte[]) {
         this.value = ((byte[])var2).clone();
      } else if (var2 instanceof char[]) {
         this.value = ((char[])var2).clone();
      } else if (var2 instanceof double[]) {
         this.value = ((double[])var2).clone();
      } else if (var2 instanceof float[]) {
         this.value = ((float[])var2).clone();
      } else if (var2 instanceof int[]) {
         this.value = ((int[])var2).clone();
      } else if (var2 instanceof long[]) {
         this.value = ((long[])var2).clone();
      } else if (var2 instanceof short[]) {
         this.value = ((short[])var2).clone();
      } else if (var2 instanceof Object[]) {
         this.value = ((Object[])var2).clone();
      } else if (var2 instanceof ArrayList) {
         this.value = ((ArrayList)var2).clone();
      } else {
         if (!(var2 instanceof LinkedList)) {
            var2 = new StringBuilder();
            var2.append("Unable to create copy of class ");
            var2.append(var1.getClass());
            throw new UnsupportedOperationException(var2.toString());
         }

         this.value = ((LinkedList)var2).clone();
      }
   }

   public void createStructure() {
      MP3File.getStructureFormatter().addElement(this.identifier, this.getValue().toString());
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbstractDataType)) {
         return false;
      } else {
         AbstractDataType var2 = (AbstractDataType)var1;
         if (!this.identifier.equals(var2.identifier)) {
            return false;
         } else {
            var1 = this.value;
            if (var1 == null && var2.value == null) {
               return true;
            } else {
               if (var1 != null) {
                  Object var4 = var2.value;
                  if (var4 != null) {
                     if (var1 instanceof boolean[] && var4 instanceof boolean[]) {
                        if (!Arrays.equals((boolean[])var1, (boolean[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof byte[] && var4 instanceof byte[]) {
                        if (!Arrays.equals((byte[])var1, (byte[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof char[] && var4 instanceof char[]) {
                        if (!Arrays.equals((char[])var1, (char[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof double[] && var4 instanceof double[]) {
                        if (!Arrays.equals((double[])var1, (double[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof float[] && var4 instanceof float[]) {
                        if (!Arrays.equals((float[])var1, (float[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof int[] && var4 instanceof int[]) {
                        if (!Arrays.equals((int[])var1, (int[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof long[] && var4 instanceof long[]) {
                        if (!Arrays.equals((long[])var1, (long[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof Object[] && var4 instanceof Object[]) {
                        if (!Arrays.equals((Object[])var1, (Object[])var4)) {
                           return false;
                        }
                     } else if (var1 instanceof short[] && var4 instanceof short[]) {
                        if (!Arrays.equals((short[])var1, (short[])var4)) {
                           return false;
                        }
                     } else if (!var1.equals(var4)) {
                        return false;
                     }

                     return true;
                  }
               }

               return false;
            }
         }
      }
   }

   public AbstractTagFrameBody getBody() {
      return this.frameBody;
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public abstract int getSize();

   public Object getValue() {
      return this.value;
   }

   public final void readByteArray(byte[] var1) throws InvalidDataTypeException {
      this.readByteArray(var1, 0);
   }

   public abstract void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException;

   public void setBody(AbstractTagFrameBody var1) {
      this.frameBody = var1;
   }

   public void setValue(Object var1) {
      this.value = var1;
   }

   public abstract byte[] writeByteArray();
}
