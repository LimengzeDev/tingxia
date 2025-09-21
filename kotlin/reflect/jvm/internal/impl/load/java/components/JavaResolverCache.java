package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaResolverCache {
   JavaResolverCache EMPTY = new JavaResolverCache() {
      @Override
      public ClassDescriptor getClassResolvedFromSource(FqName var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         return null;
      }

      @Override
      public void recordClass(JavaClass var1, ClassDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         if (var2 == null) {
            $$$reportNull$$$0(8);
         }
      }

      @Override
      public void recordConstructor(JavaElement var1, ConstructorDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }
      }

      @Override
      public void recordField(JavaField var1, PropertyDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }
      }

      @Override
      public void recordMethod(JavaMember var1, SimpleFunctionDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }
      }
   };

   ClassDescriptor getClassResolvedFromSource(FqName var1);

   void recordClass(JavaClass var1, ClassDescriptor var2);

   void recordConstructor(JavaElement var1, ConstructorDescriptor var2);

   void recordField(JavaField var1, PropertyDescriptor var2);

   void recordMethod(JavaMember var1, SimpleFunctionDescriptor var2);
}
