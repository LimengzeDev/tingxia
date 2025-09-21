package io.objectbox.converter;

public class IntegerFlexMapConverter extends FlexObjectConverter {
   @Override
   protected void checkMapKeyType(Object var1) {
      if (!(var1 instanceof Integer)) {
         throw new IllegalArgumentException("Map keys must be Integer");
      }
   }

   Integer convertToKey(String var1) {
      return Integer.valueOf(var1);
   }
}
