package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

public class ChildKey implements Comparable<ChildKey> {
   private static final ChildKey INFO_CHILD_KEY = new ChildKey(".info");
   private static final ChildKey MAX_KEY = new ChildKey("[MAX_KEY]");
   public static final String MAX_KEY_NAME = "[MAX_KEY]";
   private static final ChildKey MIN_KEY = new ChildKey("[MIN_NAME]");
   public static final String MIN_KEY_NAME = "[MIN_NAME]";
   private static final ChildKey PRIORITY_CHILD_KEY = new ChildKey(".priority");
   private final String key;

   private ChildKey(String var1) {
      this.key = var1;
   }

   public static ChildKey fromString(String var0) {
      Integer var1 = Utilities.tryParseInt(var0);
      if (var1 != null) {
         return new ChildKey.IntegerChildKey(var0, var1);
      } else if (var0.equals(".priority")) {
         return PRIORITY_CHILD_KEY;
      } else {
         Utilities.hardAssert(var0.contains("/") ^ true);
         return new ChildKey(var0);
      }
   }

   public static ChildKey getInfoKey() {
      return INFO_CHILD_KEY;
   }

   public static ChildKey getMaxName() {
      return MAX_KEY;
   }

   public static ChildKey getMinName() {
      return MIN_KEY;
   }

   public static ChildKey getPriorityKey() {
      return PRIORITY_CHILD_KEY;
   }

   public String asString() {
      return this.key;
   }

   public int compareTo(ChildKey var1) {
      if (this == var1) {
         return 0;
      } else if (this.key.equals("[MIN_NAME]") || var1.key.equals("[MAX_KEY]")) {
         return -1;
      } else if (var1.key.equals("[MIN_NAME]") || this.key.equals("[MAX_KEY]")) {
         return 1;
      } else if (this.isInt()) {
         if (var1.isInt()) {
            int var3 = Utilities.compareInts(this.intValue(), var1.intValue());
            int var2 = var3;
            if (var3 == 0) {
               var2 = Utilities.compareInts(this.key.length(), var1.key.length());
            }

            return var2;
         } else {
            return -1;
         }
      } else {
         return var1.isInt() ? 1 : this.key.compareTo(var1.key);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ChildKey)) {
         return false;
      } else if (this == var1) {
         return true;
      } else {
         var1 = var1;
         return this.key.equals(var1.key);
      }
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   protected int intValue() {
      return 0;
   }

   protected boolean isInt() {
      return false;
   }

   public boolean isPriorityChildName() {
      return this.equals(PRIORITY_CHILD_KEY);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ChildKey(\"");
      var1.append(this.key);
      var1.append("\")");
      return var1.toString();
   }

   private static class IntegerChildKey extends ChildKey {
      private final int intValue;

      IntegerChildKey(String var1, int var2) {
         super(var1);
         this.intValue = var2;
      }

      @Override
      protected int intValue() {
         return this.intValue;
      }

      @Override
      protected boolean isInt() {
         return true;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("IntegerChildName(\"");
         var1.append(super.key);
         var1.append("\")");
         return var1.toString();
      }
   }
}
