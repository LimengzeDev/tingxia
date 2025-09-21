package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

final class ReflectClassStructure {
   public static final ReflectClassStructure INSTANCE = new ReflectClassStructure();

   private ReflectClassStructure() {
   }

   private final ClassLiteralValue classLiteralValue(Class<?> var1) {
      int var2 = 0;

      while (var1.isArray()) {
         var2++;
         var1 = var1.getComponentType();
         Intrinsics.checkNotNullExpressionValue(var1, "currentClass.componentType");
      }

      if (var1.isPrimitive()) {
         if (Intrinsics.areEqual(var1, void.class)) {
            ClassId var9 = ClassId.topLevel(StandardNames.FqNames.unit.toSafe());
            Intrinsics.checkNotNullExpressionValue(var9, "topLevel(StandardNames.FqNames.unit.toSafe())");
            return new ClassLiteralValue(var9, var2);
         } else {
            PrimitiveType var6 = JvmPrimitiveType.get(var1.getName()).getPrimitiveType();
            Intrinsics.checkNotNullExpressionValue(var6, "get(currentClass.name).primitiveType");
            if (var2 > 0) {
               ClassId var8 = ClassId.topLevel(var6.getArrayTypeFqName());
               Intrinsics.checkNotNullExpressionValue(var8, "topLevel(primitiveType.arrayTypeFqName)");
               return new ClassLiteralValue(var8, var2 - 1);
            } else {
               ClassId var7 = ClassId.topLevel(var6.getTypeFqName());
               Intrinsics.checkNotNullExpressionValue(var7, "topLevel(primitiveType.typeFqName)");
               return new ClassLiteralValue(var7, var2);
            }
         }
      } else {
         ClassId var5 = ReflectClassUtilKt.getClassId(var1);
         JavaToKotlinClassMap var3 = JavaToKotlinClassMap.INSTANCE;
         FqName var4 = var5.asSingleFqName();
         Intrinsics.checkNotNullExpressionValue(var4, "javaClassId.asSingleFqName()");
         ClassId var10 = var3.mapJavaToKotlin(var4);
         if (var10 != null) {
            var5 = var10;
         }

         return new ClassLiteralValue(var5, var2);
      }
   }

   private final void loadConstructorAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Constructor[] var17 = var1.getDeclaredConstructors();
      Intrinsics.checkNotNullExpressionValue(var17, "klass.declaredConstructors");
      int var3 = var17.length;
      int var4 = 0;

      while (var4 < var3) {
         Constructor var14 = var17[var4];
         var4++;
         Name var12 = Name.special("<init>");
         Intrinsics.checkNotNullExpressionValue(var12, "special(\"<init>\")");
         SignatureSerializer var11 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var14, "constructor");
         KotlinJvmBinaryClass.MethodAnnotationVisitor var31 = var2.visitMethod(var12, var11.constructorDesc(var14));
         if (var31 == null) {
            var4 = var3;
            var3 = var4;
         } else {
            Annotation[] var15 = var14.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var15, "constructor.declaredAnnotations");
            int var6 = var15.length;
            int var5 = 0;

            while (var5 < var6) {
               Annotation var13 = var15[var5];
               var5++;
               KotlinJvmBinaryClass.AnnotationVisitor var28 = var31;
               Intrinsics.checkNotNullExpressionValue(var13, "annotation");
               this.processAnnotation(var28, var13);
            }

            Annotation[][] var32 = var14.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(var32, "parameterAnnotations");
            Object[] var34 = (Object[])var32;
            boolean var7;
            if (var34.length == 0) {
               var7 = 1;
            } else {
               var7 = 0;
            }

            Constructor[] var29 = var17;
            var6 = var3;
            var5 = var4;
            if (var7 ^ true) {
               int var8 = var14.getParameterTypes().length - var34.length;
               int var9 = var34.length;
               var7 = 0;

               while (true) {
                  var29 = var17;
                  var6 = var3;
                  var5 = var4;
                  if (var7 >= var9) {
                     break;
                  }

                  Annotation[] var30 = var32[var7];
                  Intrinsics.checkNotNullExpressionValue(var30, "annotations");
                  int var10 = var30.length;
                  var6 = 0;
                  var5 = var8;

                  while (var6 < var10) {
                     Annotation var35 = var30[var6];
                     var6++;
                     Class var33 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var35));
                     ClassId var16 = ReflectClassUtilKt.getClassId(var33);
                     Intrinsics.checkNotNullExpressionValue(var35, "annotation");
                     KotlinJvmBinaryClass.AnnotationArgumentVisitor var36 = var31.visitParameterAnnotation(
                        var7 + var5, var16, new ReflectAnnotationSource(var35)
                     );
                     if (var36 != null) {
                        INSTANCE.processAnnotationArguments(var36, var35, var33);
                     }
                  }

                  var7++;
                  var8 = var5;
               }
            }

            var17 = var29;
            var4 = var6;
            var3 = var5;
            var31.visitEnd();
         }

         var3 = var4;
         var4 = var3;
      }
   }

   private final void loadFieldAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Field[] var10 = var1.getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var10, "klass.declaredFields");
      int var5 = var10.length;
      int var3 = 0;

      while (var3 < var5) {
         Field var8 = var10[var3];
         int var4 = var3 + 1;
         Name var9 = Name.identifier(var8.getName());
         Intrinsics.checkNotNullExpressionValue(var9, "identifier(field.name)");
         SignatureSerializer var7 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var8, "field");
         KotlinJvmBinaryClass.AnnotationVisitor var12 = var2.visitField(var9, var7.fieldDesc(var8), null);
         if (var12 == null) {
            var3 = var4;
         } else {
            Annotation[] var14 = var8.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var14, "field.declaredAnnotations");
            int var6 = var14.length;
            var3 = 0;

            while (var3 < var6) {
               Annotation var13 = var14[var3];
               var3++;
               Intrinsics.checkNotNullExpressionValue(var13, "annotation");
               this.processAnnotation(var12, var13);
            }

            var12.visitEnd();
            var3 = var4;
         }
      }
   }

   private final void loadMethodAnnotations(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Method[] var15 = var1.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var15, "klass.declaredMethods");
      int var3 = var15.length;
      int var4 = 0;

      while (var4 < var3) {
         Method var10 = var15[var4];
         int var6 = var4 + 1;
         Name var11 = Name.identifier(var10.getName());
         Intrinsics.checkNotNullExpressionValue(var11, "identifier(method.name)");
         SignatureSerializer var9 = SignatureSerializer.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var10, "method");
         KotlinJvmBinaryClass.MethodAnnotationVisitor var19 = var2.visitMethod(var11, var9.methodDesc(var10));
         if (var19 != null) {
            Annotation[] var22 = var10.getDeclaredAnnotations();
            Intrinsics.checkNotNullExpressionValue(var22, "method.declaredAnnotations");
            int var5 = var22.length;
            var4 = 0;

            while (var4 < var5) {
               Annotation var13 = var22[var4];
               var4++;
               KotlinJvmBinaryClass.AnnotationVisitor var12 = var19;
               Intrinsics.checkNotNullExpressionValue(var13, "annotation");
               this.processAnnotation(var12, var13);
            }

            Annotation[][] var20 = var10.getParameterAnnotations();
            Intrinsics.checkNotNullExpressionValue(var20, "method.parameterAnnotations");
            Annotation[][] var21 = var20;
            int var7 = ((Object[])var21).length;

            for (int var17 = 0; var17 < var7; var17++) {
               Annotation[] var23 = var21[var17];
               Intrinsics.checkNotNullExpressionValue(var23, "annotations");
               int var8 = var23.length;
               var5 = 0;

               while (var5 < var8) {
                  Annotation var24 = var23[var5];
                  var5++;
                  Class var25 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var24));
                  ClassId var14 = ReflectClassUtilKt.getClassId(var25);
                  Intrinsics.checkNotNullExpressionValue(var24, "annotation");
                  KotlinJvmBinaryClass.AnnotationArgumentVisitor var26 = var19.visitParameterAnnotation(var17, var14, new ReflectAnnotationSource(var24));
                  if (var26 != null) {
                     INSTANCE.processAnnotationArguments(var26, var24, var25);
                  }
               }
            }

            var19.visitEnd();
         }

         var4 = var6;
      }
   }

   private final void processAnnotation(KotlinJvmBinaryClass.AnnotationVisitor var1, Annotation var2) {
      Class var3 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var2));
      KotlinJvmBinaryClass.AnnotationArgumentVisitor var4 = var1.visitAnnotation(ReflectClassUtilKt.getClassId(var3), new ReflectAnnotationSource(var2));
      if (var4 != null) {
         INSTANCE.processAnnotationArguments(var4, var2, var3);
      }
   }

   private final void processAnnotationArgumentValue(KotlinJvmBinaryClass.AnnotationArgumentVisitor var1, Name var2, Object var3) {
      Class var9 = var3.getClass();
      if (Intrinsics.areEqual(var9, Class.class)) {
         var1.visitClassLiteral(var2, this.classLiteralValue((Class<?>)var3));
      } else if (ReflectKotlinClassKt.access$getTYPES_ELIGIBLE_FOR_SIMPLE_VISIT$p().contains(var9)) {
         var1.visit(var2, var3);
      } else if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(var9)) {
         if (!var9.isEnum()) {
            var9 = var9.getEnclosingClass();
         }

         Intrinsics.checkNotNullExpressionValue(var9, "if (clazz.isEnum) clazz else clazz.enclosingClass");
         ClassId var30 = ReflectClassUtilKt.getClassId(var9);
         var3 = Name.identifier(((Enum)var3).name());
         Intrinsics.checkNotNullExpressionValue(var3, "identifier((value as Enum<*>).name)");
         var1.visitEnum(var2, var30, var3);
      } else if (Annotation.class.isAssignableFrom(var9)) {
         Class[] var31 = var9.getInterfaces();
         Intrinsics.checkNotNullExpressionValue(var31, "clazz.interfaces");
         var9 = ArraysKt.single(var31);
         Intrinsics.checkNotNullExpressionValue(var9, "annotationClass");
         var1 = var1.visitAnnotation(var2, ReflectClassUtilKt.getClassId(var9));
         if (var1 == null) {
            return;
         }

         this.processAnnotationArguments(var1, (Annotation)var3, var9);
      } else {
         if (!var9.isArray()) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Unsupported annotation argument value (");
            var13.append(var9);
            var13.append("): ");
            var13.append(var3);
            throw new UnsupportedOperationException(var13.toString());
         }

         KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor var12 = var1.visitArray(var2);
         if (var12 == null) {
            return;
         }

         Class var14 = var9.getComponentType();
         boolean var8 = var14.isEnum();
         byte var7 = 0;
         int var5 = 0;
         int var4 = 0;
         int var6 = 0;
         if (var8) {
            Intrinsics.checkNotNullExpressionValue(var14, "componentType");
            ClassId var17 = ReflectClassUtilKt.getClassId(var14);
            var3 = var3;
            var5 = var3.length;
            var4 = var6;

            while (var4 < var5) {
               Object var34 = var3[var4];
               var4++;
               Objects.requireNonNull(var34, "null cannot be cast to non-null type kotlin.Enum<*>");
               var34 = Name.identifier(((Enum)var34).name());
               Intrinsics.checkNotNullExpressionValue(var34, "identifier((element as Enum<*>).name)");
               var12.visitEnum(var17, (Name)var34);
            }
         } else if (Intrinsics.areEqual(var14, Class.class)) {
            var3 = var3;
            var5 = var3.length;
            var4 = var7;

            while (var4 < var5) {
               Object var16 = var3[var4];
               var4++;
               Objects.requireNonNull(var16, "null cannot be cast to non-null type java.lang.Class<*>");
               var12.visitClassLiteral(this.classLiteralValue((Class<?>)var16));
            }
         } else if (Annotation.class.isAssignableFrom(var14)) {
            Object[] var10 = var3;
            var6 = var10.length;
            var4 = var5;

            while (var4 < var6) {
               Object var33 = var10[var4];
               var4++;
               Intrinsics.checkNotNullExpressionValue(var14, "componentType");
               KotlinJvmBinaryClass.AnnotationArgumentVisitor var20 = var12.visitAnnotation(ReflectClassUtilKt.getClassId(var14));
               if (var20 != null) {
                  Objects.requireNonNull(var33, "null cannot be cast to non-null type kotlin.Annotation");
                  this.processAnnotationArguments(var20, (Annotation)var33, var14);
               }
            }
         } else {
            Object[] var15 = var3;
            var5 = var15.length;

            while (var4 < var5) {
               var3 = var15[var4];
               var4++;
               var12.visit(var3);
            }
         }

         var12.visitEnd();
      }
   }

   private final void processAnnotationArguments(KotlinJvmBinaryClass.AnnotationArgumentVisitor var1, Annotation var2, Class<?> var3) {
      Method[] var9 = var3.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var9, "annotationType.declaredMethods");
      int var5 = var9.length;
      int var4 = 0;

      while (var4 < var5) {
         Method var7 = var9[var4];
         var4++;

         Object var6;
         try {
            var6 = var7.invoke(var2);
            Intrinsics.checkNotNull(var6);
         } catch (IllegalAccessException var8) {
            continue;
         }

         Name var10 = Name.identifier(var7.getName());
         Intrinsics.checkNotNullExpressionValue(var10, "identifier(method.name)");
         this.processAnnotationArgumentValue(var1, var10, var6);
      }

      var1.visitEnd();
   }

   public final void loadClassAnnotations(Class<?> var1, KotlinJvmBinaryClass.AnnotationVisitor var2) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Intrinsics.checkNotNullParameter(var2, "visitor");
      Annotation[] var6 = var1.getDeclaredAnnotations();
      Intrinsics.checkNotNullExpressionValue(var6, "klass.declaredAnnotations");
      int var4 = var6.length;
      int var3 = 0;

      while (var3 < var4) {
         Annotation var5 = var6[var3];
         var3++;
         Intrinsics.checkNotNullExpressionValue(var5, "annotation");
         this.processAnnotation(var2, var5);
      }

      var2.visitEnd();
   }

   public final void visitMembers(Class<?> var1, KotlinJvmBinaryClass.MemberVisitor var2) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Intrinsics.checkNotNullParameter(var2, "memberVisitor");
      this.loadMethodAnnotations(var1, var2);
      this.loadConstructorAnnotations(var1, var2);
      this.loadFieldAnnotations(var1, var2);
   }
}
