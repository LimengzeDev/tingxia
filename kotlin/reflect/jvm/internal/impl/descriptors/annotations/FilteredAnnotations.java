package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class FilteredAnnotations implements Annotations {
   private final Annotations delegate;
   private final Function1<FqName, Boolean> fqNameFilter;
   private final boolean isDefinitelyNewInference;

   public FilteredAnnotations(Annotations var1, Function1<? super FqName, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "fqNameFilter");
      this(var1, false, var2);
   }

   public FilteredAnnotations(Annotations var1, boolean var2, Function1<? super FqName, Boolean> var3) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var3, "fqNameFilter");
      super();
      this.delegate = var1;
      this.isDefinitelyNewInference = var2;
      this.fqNameFilter = var3;
   }

   private final boolean shouldBeReturned(AnnotationDescriptor var1) {
      FqName var3 = var1.getFqName();
      boolean var2;
      if (var3 != null && this.fqNameFilter.invoke(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public AnnotationDescriptor findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      AnnotationDescriptor var2;
      if (this.fqNameFilter.invoke(var1)) {
         var2 = this.delegate.findAnnotation(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public boolean hasAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      boolean var2;
      if (this.fqNameFilter.invoke(var1)) {
         var2 = this.delegate.hasAnnotation(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean isEmpty() {
      boolean var2;
      boolean var4;
      label35: {
         Iterable var3 = this.delegate;
         var4 = var3 instanceof Collection;
         var2 = true;
         if (!var4 || !((Collection)var3).isEmpty()) {
            Iterator var5 = var3.iterator();

            while (var5.hasNext()) {
               if (this.shouldBeReturned((AnnotationDescriptor)var5.next())) {
                  var4 = true;
                  break label35;
               }
            }
         }

         var4 = false;
      }

      if (this.isDefinitelyNewInference) {
         if (!var4) {
            var4 = var2;
         } else {
            var4 = false;
         }
      }

      return var4;
   }

   @Override
   public Iterator<AnnotationDescriptor> iterator() {
      Iterable var2 = this.delegate;
      Collection var1 = new ArrayList();

      for (Object var3 : var2) {
         if (this.shouldBeReturned((AnnotationDescriptor)var3)) {
            var1.add(var3);
         }
      }

      return ((List)var1).iterator();
   }
}
