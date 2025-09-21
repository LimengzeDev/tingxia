package io.objectbox.converter;

import javax.annotation.Nullable;

public class NullToEmptyStringConverter implements PropertyConverter<String, String> {
   public String convertToDatabaseValue(String var1) {
      return var1;
   }

   public String convertToEntityProperty(@Nullable String var1) {
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      return var2;
   }
}
