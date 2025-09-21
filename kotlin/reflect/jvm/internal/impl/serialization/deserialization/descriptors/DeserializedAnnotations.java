package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public class DeserializedAnnotations implements Annotations {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedAnnotations.class), "annotations", "getAnnotations()Ljava/util/List;")
      )
   };
   private final NotNullLazyValue annotations$delegate;

   public DeserializedAnnotations(StorageManager var1, Function0<? extends List<? extends AnnotationDescriptor>> var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "compute");
      super();
      this.annotations$delegate = var1.createLazyValue(var2);
   }

   private final List<AnnotationDescriptor> getAnnotations() {
      return StorageKt.getValue(this.annotations$delegate, this, $$delegatedProperties[0]);
   }

   @Override
   public AnnotationDescriptor findAnnotation(FqName var1) {
      return Annotations.DefaultImpls.findAnnotation(this, var1);
   }

   @Override
   public boolean hasAnnotation(FqName var1) {
      return Annotations.DefaultImpls.hasAnnotation(this, var1);
   }

   @Override
   public boolean isEmpty() {
      return this.getAnnotations().isEmpty();
   }

   @Override
   public Iterator<AnnotationDescriptor> iterator() {
      return this.getAnnotations().iterator();
   }
}
