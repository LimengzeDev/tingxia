package com.google.firebase.database.core;

public final class Tag {
   private final long tagNumber;

   public Tag(long var1) {
      this.tagNumber = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return this.tagNumber == var1.tagNumber;
      } else {
         return false;
      }
   }

   public long getTagNumber() {
      return this.tagNumber;
   }

   @Override
   public int hashCode() {
      long var1 = this.tagNumber;
      return (int)(var1 ^ var1 >>> 32);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Tag{tagNumber=");
      var1.append(this.tagNumber);
      var1.append('}');
      return var1.toString();
   }
}
