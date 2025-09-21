package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public interface JavaMethod extends JavaMember, JavaTypeParameterListOwner {
   JavaAnnotationArgument getAnnotationParameterDefaultValue();

   boolean getHasAnnotationParameterDefaultValue();

   JavaType getReturnType();

   List<JavaValueParameter> getValueParameters();

   public static final class DefaultImpls {
      public static boolean getHasAnnotationParameterDefaultValue(JavaMethod var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         boolean var1;
         if (var0.getAnnotationParameterDefaultValue() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
