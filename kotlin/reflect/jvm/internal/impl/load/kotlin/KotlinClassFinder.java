package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

public interface KotlinClassFinder extends KotlinMetadataFinder {
   KotlinClassFinder.Result findKotlinClassOrContent(JavaClass var1);

   KotlinClassFinder.Result findKotlinClassOrContent(ClassId var1);

   public abstract static class Result {
      private Result() {
      }

      public final KotlinJvmBinaryClass toKotlinJvmBinaryClass() {
         boolean var1 = this instanceof KotlinClassFinder.Result.KotlinClass;
         Object var3 = null;
         KotlinClassFinder.Result.KotlinClass var2;
         if (var1) {
            var2 = (KotlinClassFinder.Result.KotlinClass)this;
         } else {
            var2 = null;
         }

         KotlinJvmBinaryClass var4;
         if (var2 == null) {
            var4 = (KotlinJvmBinaryClass)var3;
         } else {
            var4 = var2.getKotlinJvmBinaryClass();
         }

         return var4;
      }

      public static final class ClassFileContent extends KotlinClassFinder.Result {
         private final byte[] content;

         public final byte[] getContent() {
            return this.content;
         }
      }

      public static final class KotlinClass extends KotlinClassFinder.Result {
         private final byte[] byteContent;
         private final KotlinJvmBinaryClass kotlinJvmBinaryClass;

         public KotlinClass(KotlinJvmBinaryClass var1, byte[] var2) {
            Intrinsics.checkNotNullParameter(var1, "kotlinJvmBinaryClass");
            super(null);
            this.kotlinJvmBinaryClass = var1;
            this.byteContent = var2;
         }

         public final KotlinJvmBinaryClass getKotlinJvmBinaryClass() {
            return this.kotlinJvmBinaryClass;
         }
      }
   }
}
