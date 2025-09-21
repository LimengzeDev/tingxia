package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;

public final class ReflectKotlinClass implements KotlinJvmBinaryClass {
   public static final ReflectKotlinClass.Factory Factory = new ReflectKotlinClass.Factory(null);
   private final KotlinClassHeader classHeader;
   private final Class<?> klass;

   private ReflectKotlinClass(Class<?> var1, KotlinClassHeader var2) {
      this.klass = var1;
      this.classHeader = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectKotlinClass && Intrinsics.areEqual(this.klass, ((ReflectKotlinClass)var1).klass)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public KotlinClassHeader getClassHeader() {
      return this.classHeader;
   }

   @Override
   public ClassId getClassId() {
      return ReflectClassUtilKt.getClassId(this.klass);
   }

   public final Class<?> getKlass() {
      return this.klass;
   }

   @Override
   public String getLocation() {
      String var1 = this.klass.getName();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.name");
      return Intrinsics.stringPlus(StringsKt.replace$default(var1, '.', '/', false, 4, null), ".class");
   }

   @Override
   public int hashCode() {
      return this.klass.hashCode();
   }

   @Override
   public void loadClassAnnotations(KotlinJvmBinaryClass.AnnotationVisitor var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      ReflectClassStructure.INSTANCE.loadClassAnnotations(this.klass, var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.klass);
      return var1.toString();
   }

   @Override
   public void visitMembers(KotlinJvmBinaryClass.MemberVisitor var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      ReflectClassStructure.INSTANCE.visitMembers(this.klass, var1);
   }

   public static final class Factory {
      private Factory() {
      }

      public final ReflectKotlinClass create(Class<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "klass");
         ReadKotlinClassHeaderAnnotationVisitor var2 = new ReadKotlinClassHeaderAnnotationVisitor();
         ReflectClassStructure.INSTANCE.loadClassAnnotations(var1, var2);
         KotlinClassHeader var3 = var2.createHeader();
         return var3 == null ? null : new ReflectKotlinClass(var1, var3, null);
      }
   }
}
