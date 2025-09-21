package org.jaudiotagger.tag;

public class InvalidDataTypeException extends InvalidTagException {
   public InvalidDataTypeException() {
   }

   public InvalidDataTypeException(String var1) {
      super(var1);
   }

   public InvalidDataTypeException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public InvalidDataTypeException(Throwable var1) {
      super(var1);
   }
}
