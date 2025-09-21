package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker {
   Annotations.Companion Companion = Annotations.Companion.$$INSTANCE;

   AnnotationDescriptor findAnnotation(FqName var1);

   boolean hasAnnotation(FqName var1);

   boolean isEmpty();

   public static final class Companion {
      static final Annotations.Companion $$INSTANCE = new Annotations.Companion();
      private static final Annotations EMPTY = new Annotations() {
         public Void findAnnotation(FqName var1) {
            Intrinsics.checkNotNullParameter(var1, "fqName");
            return null;
         }

         @Override
         public boolean hasAnnotation(FqName var1) {
            return Annotations.DefaultImpls.hasAnnotation(this, var1);
         }

         @Override
         public boolean isEmpty() {
            return true;
         }

         @Override
         public Iterator<AnnotationDescriptor> iterator() {
            return CollectionsKt.<AnnotationDescriptor>emptyList().iterator();
         }

         @Override
         public String toString() {
            return "EMPTY";
         }
      };

      private Companion() {
      }

      public final Annotations create(List<? extends AnnotationDescriptor> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotations");
         Annotations var2;
         if (var1.isEmpty()) {
            var2 = EMPTY;
         } else {
            var2 = new AnnotationsImpl(var1);
         }

         return var2;
      }

      public final Annotations getEMPTY() {
         return EMPTY;
      }
   }

   public static final class DefaultImpls {
      public static AnnotationDescriptor findAnnotation(Annotations var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "fqName");
         Iterator var2 = var0.iterator();

         do {
            if (!var2.hasNext()) {
               var3 = null;
               break;
            }

            var3 = var2.next();
         } while (!Intrinsics.areEqual(((AnnotationDescriptor)var3).getFqName(), var1));

         return (AnnotationDescriptor)var3;
      }

      public static boolean hasAnnotation(Annotations var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "fqName");
         boolean var2;
         if (var0.findAnnotation(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
