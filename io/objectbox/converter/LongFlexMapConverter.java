package io.objectbox.converter;

public class LongFlexMapConverter extends FlexObjectConverter {
   @Override
   protected void checkMapKeyType(Object var1) {
      if (!(var1 instanceof Long)) {
         throw new IllegalArgumentException("Map keys must be Long");
      }
   }

   @Override
   Object convertToKey(String var1) {
      return Long.valueOf(var1);
   }
}
