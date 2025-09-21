package org.jaudiotagger.tag;

public class InvalidTagException extends TagException {
   public InvalidTagException() {
   }

   public InvalidTagException(String var1) {
      super(var1);
   }

   public InvalidTagException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public InvalidTagException(Throwable var1) {
      super(var1);
   }
}
