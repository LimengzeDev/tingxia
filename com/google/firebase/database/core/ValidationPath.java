package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ValidationPath {
   public static final int MAX_PATH_DEPTH = 32;
   public static final int MAX_PATH_LENGTH_BYTES = 768;
   private int byteLength;
   private final List<String> parts = new ArrayList<>();

   private ValidationPath(Path var1) throws DatabaseException {
      int var2 = 0;
      this.byteLength = 0;

      for (ChildKey var3 : var1) {
         this.parts.add(var3.asString());
      }

      for (this.byteLength = Math.max(1, this.parts.size()); var2 < this.parts.size(); var2++) {
         this.byteLength = this.byteLength + utf8Bytes(this.parts.get(var2));
      }

      this.checkValid();
   }

   private void checkValid() throws DatabaseException {
      if (this.byteLength <= 768) {
         if (this.parts.size() > 32) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle ");
            var2.append(this.toErrorString());
            throw new DatabaseException(var2.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Data has a key path longer than 768 bytes (");
         var1.append(this.byteLength);
         var1.append(").");
         throw new DatabaseException(var1.toString());
      }
   }

   private static String joinStringList(String var0, List<String> var1) {
      StringBuilder var3 = new StringBuilder();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         if (var2 > 0) {
            var3.append(var0);
         }

         var3.append((String)var1.get(var2));
      }

      return var3.toString();
   }

   private String pop() {
      List var1 = this.parts;
      String var2 = (String)var1.remove(var1.size() - 1);
      this.byteLength = this.byteLength - utf8Bytes(var2);
      if (this.parts.size() > 0) {
         this.byteLength--;
      }

      return var2;
   }

   private void push(String var1) throws DatabaseException {
      if (this.parts.size() > 0) {
         this.byteLength++;
      }

      this.parts.add(var1);
      this.byteLength = this.byteLength + utf8Bytes(var1);
      this.checkValid();
   }

   private String toErrorString() {
      if (this.parts.size() == 0) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("in path '");
         var1.append(joinStringList("/", this.parts));
         var1.append("'");
         return var1.toString();
      }
   }

   private static int utf8Bytes(CharSequence var0) {
      int var4 = var0.length();
      int var3 = 0;

      int var2;
      for (var2 = 0; var3 < var4; var3++) {
         char var1 = var0.charAt(var3);
         if (var1 <= 127) {
            var2++;
         } else if (var1 <= 2047) {
            var2 += 2;
         } else if (Character.isHighSurrogate(var1)) {
            var2 += 4;
            var3++;
         } else {
            var2 += 3;
         }
      }

      return var2;
   }

   public static void validateWithObject(Path var0, Object var1) throws DatabaseException {
      new ValidationPath(var0).withObject(var1);
   }

   private void withObject(Object var1) throws DatabaseException {
      if (var1 instanceof Map) {
         Map var3 = (Map)var1;

         for (String var4 : var3.keySet()) {
            if (!var4.startsWith(".")) {
               this.push(var4);
               this.withObject(var3.get(var4));
               this.pop();
            }
         }
      } else {
         if (var1 instanceof List) {
            var1 = var1;

            for (int var2 = 0; var2 < var1.size(); var2++) {
               this.push(Integer.toString(var2));
               this.withObject(var1.get(var2));
               this.pop();
            }
         }
      }
   }
}
