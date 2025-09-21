package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaArrayAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaArrayAnnotationArgument {
   private final Object[] values;

   public ReflectJavaArrayAnnotationArgument(Name var1, Object[] var2) {
      Intrinsics.checkNotNullParameter(var2, "values");
      super(var1);
      this.values = var2;
   }

   @Override
   public List<ReflectJavaAnnotationArgument> getElements() {
      Object[] var3 = this.values;
      Collection var4 = new ArrayList(var3.length);

      for (Object var6 : var3) {
         ReflectJavaAnnotationArgument.Factory var5 = ReflectJavaAnnotationArgument.Factory;
         Intrinsics.checkNotNull(var6);
         var4.add(var5.create(var6, null));
      }

      return (List<ReflectJavaAnnotationArgument>)var4;
   }
}
