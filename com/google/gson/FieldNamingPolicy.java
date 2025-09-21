package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

public enum FieldNamingPolicy implements FieldNamingStrategy {
   IDENTITY,
   LOWER_CASE_WITH_DASHES,
   LOWER_CASE_WITH_DOTS,
   LOWER_CASE_WITH_UNDERSCORES,
   UPPER_CAMEL_CASE,
   UPPER_CAMEL_CASE_WITH_SPACES,
   UPPER_CASE_WITH_UNDERSCORES;
   private static final FieldNamingPolicy[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      FieldNamingPolicy var4 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return var1.getName();
         }
      };
      IDENTITY = var4;
      FieldNamingPolicy var5 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return upperCaseFirstLetter(var1.getName());
         }
      };
      UPPER_CAMEL_CASE = var5;
      FieldNamingPolicy var3 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return upperCaseFirstLetter(separateCamelCase(var1.getName(), ' '));
         }
      };
      UPPER_CAMEL_CASE_WITH_SPACES = var3;
      FieldNamingPolicy var2 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return separateCamelCase(var1.getName(), '_').toUpperCase(Locale.ENGLISH);
         }
      };
      UPPER_CASE_WITH_UNDERSCORES = var2;
      FieldNamingPolicy var1 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return separateCamelCase(var1.getName(), '_').toLowerCase(Locale.ENGLISH);
         }
      };
      LOWER_CASE_WITH_UNDERSCORES = var1;
      FieldNamingPolicy var0 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return separateCamelCase(var1.getName(), '-').toLowerCase(Locale.ENGLISH);
         }
      };
      LOWER_CASE_WITH_DASHES = var0;
      FieldNamingPolicy var6 = new FieldNamingPolicy() {
         @Override
         public String translateName(Field var1) {
            return separateCamelCase(var1.getName(), '.').toLowerCase(Locale.ENGLISH);
         }
      };
      LOWER_CASE_WITH_DOTS = var6;
      $VALUES = new FieldNamingPolicy[]{var4, var5, var3, var2, var1, var0, var6};
   }

   private FieldNamingPolicy() {
   }

   static String separateCamelCase(String var0, char var1) {
      StringBuilder var5 = new StringBuilder();
      int var4 = var0.length();

      for (int var3 = 0; var3 < var4; var3++) {
         char var2 = var0.charAt(var3);
         if (Character.isUpperCase(var2) && var5.length() != 0) {
            var5.append(var1);
         }

         var5.append(var2);
      }

      return var5.toString();
   }

   static String upperCaseFirstLetter(String var0) {
      int var3 = var0.length();

      for (int var2 = 0; var2 < var3; var2++) {
         char var1 = var0.charAt(var2);
         if (Character.isLetter(var1)) {
            if (Character.isUpperCase(var1)) {
               return var0;
            }

            var1 = Character.toUpperCase(var1);
            if (var2 == 0) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var1);
               var6.append(var0.substring(1));
               return var6.toString();
            }

            StringBuilder var4 = new StringBuilder();
            var4.append(var0.substring(0, var2));
            var4.append(var1);
            var4.append(var0.substring(var2 + 1));
            return var4.toString();
         }
      }

      return var0;
   }
}
