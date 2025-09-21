package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ErrorReporter {
   ErrorReporter DO_NOTHING = new ErrorReporter() {
      @Override
      public void reportCannotInferVisibility(CallableMemberDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }
      }

      @Override
      public void reportIncompleteHierarchy(ClassDescriptor var1, List<String> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }
      }
   };

   void reportCannotInferVisibility(CallableMemberDescriptor var1);

   void reportIncompleteHierarchy(ClassDescriptor var1, List<String> var2);
}
