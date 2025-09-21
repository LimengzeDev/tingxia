package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;

public final class RuntimeSourceElementFactory implements JavaSourceElementFactory {
   public static final RuntimeSourceElementFactory INSTANCE = new RuntimeSourceElementFactory();

   private RuntimeSourceElementFactory() {
   }

   @Override
   public JavaSourceElement source(JavaElement var1) {
      Intrinsics.checkNotNullParameter(var1, "javaElement");
      return new RuntimeSourceElementFactory.RuntimeSourceElement((ReflectJavaElement)var1);
   }

   public static final class RuntimeSourceElement implements JavaSourceElement {
      private final ReflectJavaElement javaElement;

      public RuntimeSourceElement(ReflectJavaElement var1) {
         Intrinsics.checkNotNullParameter(var1, "javaElement");
         super();
         this.javaElement = var1;
      }

      @Override
      public SourceFile getContainingFile() {
         SourceFile var1 = SourceFile.NO_SOURCE_FILE;
         Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE_FILE");
         return var1;
      }

      public ReflectJavaElement getJavaElement() {
         return this.javaElement;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getClass().getName());
         var1.append(": ");
         var1.append(this.getJavaElement());
         return var1.toString();
      }
   }
}
