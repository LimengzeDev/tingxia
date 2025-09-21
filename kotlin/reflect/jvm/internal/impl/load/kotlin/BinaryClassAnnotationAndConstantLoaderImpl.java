package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.StringsKt;

public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {
   private final AnnotationDeserializer annotationDeserializer;
   private final ModuleDescriptor module;
   private final NotFoundClasses notFoundClasses;

   public BinaryClassAnnotationAndConstantLoaderImpl(ModuleDescriptor var1, NotFoundClasses var2, StorageManager var3, KotlinClassFinder var4) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "storageManager");
      Intrinsics.checkNotNullParameter(var4, "kotlinClassFinder");
      super(var3, var4);
      this.module = var1;
      this.notFoundClasses = var2;
      this.annotationDeserializer = new AnnotationDeserializer(var1, var2);
   }

   private final ClassDescriptor resolveClass(ClassId var1) {
      return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, var1, this.notFoundClasses);
   }

   @Override
   protected KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(ClassId var1, SourceElement var2, List<AnnotationDescriptor> var3) {
      Intrinsics.checkNotNullParameter(var1, "annotationClassId");
      Intrinsics.checkNotNullParameter(var2, "source");
      Intrinsics.checkNotNullParameter(var3, "result");
      return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(this, this.resolveClass(var1), var3, var2) {
         final ClassDescriptor $annotationClass;
         final List<AnnotationDescriptor> $result;
         final SourceElement $source;
         private final HashMap<Name, ConstantValue<?>> arguments;
         final BinaryClassAnnotationAndConstantLoaderImpl this$0;

         {
            this.this$0 = var1;
            this.$annotationClass = var2;
            this.$result = var3;
            this.$source = var4;
            this.arguments = new HashMap<>();
         }

         private final ConstantValue<?> createConstant(Name var1, Object var2) {
            ConstantValue var3 = ConstantValueFactory.INSTANCE.createConstantValue(var2);
            var2 = var3;
            if (var3 == null) {
               var2 = ErrorValue.Companion.create(Intrinsics.stringPlus("Unsupported annotation argument: ", var1));
            }

            return var2;
         }

         @Override
         public void visit(Name var1, Object var2) {
            if (var1 != null) {
               this.arguments.put(var1, this.createConstant(var1, var2));
            }
         }

         @Override
         public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "classId");
            ArrayList var3 = new ArrayList();
            BinaryClassAnnotationAndConstantLoaderImpl var4 = this.this$0;
            SourceElement var5 = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(var5, "NO_SOURCE");
            KotlinJvmBinaryClass.AnnotationArgumentVisitor var6 = var4.loadAnnotation(var2, var5, var3);
            Intrinsics.checkNotNull(var6);
            return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(var6, this, var1, var3) {
               private final KotlinJvmBinaryClass.AnnotationArgumentVisitor $$delegate_0;
               final ArrayList<AnnotationDescriptor> $list;
               final Name $name;
               final KotlinJvmBinaryClass.AnnotationArgumentVisitor $visitor;
               final <unrepresentable> this$0;

               {
                  this.$visitor = var1;
                  this.this$0 = var2;
                  this.$name = var3;
                  this.$list = var4;
                  this.$$delegate_0 = var1;
               }

               @Override
               public void visit(Name var1, Object var2) {
                  this.$$delegate_0.visit(var1, var2);
               }

               @Override
               public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
                  Intrinsics.checkNotNullParameter(var1, "name");
                  Intrinsics.checkNotNullParameter(var2, "classId");
                  return this.$$delegate_0.visitAnnotation(var1, var2);
               }

               @Override
               public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
                  Intrinsics.checkNotNullParameter(var1, "name");
                  return this.$$delegate_0.visitArray(var1);
               }

               @Override
               public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
                  Intrinsics.checkNotNullParameter(var1, "name");
                  Intrinsics.checkNotNullParameter(var2, "value");
                  this.$$delegate_0.visitClassLiteral(var1, var2);
               }

               @Override
               public void visitEnd() {
                  this.$visitor.visitEnd();
                  this.this$0.arguments.put(this.$name, new AnnotationValue(CollectionsKt.single(this.$list)));
               }

               @Override
               public void visitEnum(Name var1, ClassId var2, Name var3) {
                  Intrinsics.checkNotNullParameter(var1, "name");
                  Intrinsics.checkNotNullParameter(var2, "enumClassId");
                  Intrinsics.checkNotNullParameter(var3, "enumEntryName");
                  this.$$delegate_0.visitEnum(var1, var2, var3);
               }
            };
         }

         @Override
         public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            return new KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor(this, var1, this.this$0, this.$annotationClass) {
               final ClassDescriptor $annotationClass;
               final Name $name;
               private final ArrayList<ConstantValue<?>> elements;
               final <unrepresentable> this$0;
               final BinaryClassAnnotationAndConstantLoaderImpl this$1;

               {
                  this.this$0 = var1;
                  this.$name = var2;
                  this.this$1 = var3;
                  this.$annotationClass = var4;
                  this.elements = new ArrayList<>();
               }

               @Override
               public void visit(Object var1) {
                  this.elements.add(this.this$0.createConstant(this.$name, var1));
               }

               @Override
               public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1) {
                  Intrinsics.checkNotNullParameter(var1, "classId");
                  ArrayList var2 = new ArrayList();
                  BinaryClassAnnotationAndConstantLoaderImpl var3 = this.this$1;
                  SourceElement var4 = SourceElement.NO_SOURCE;
                  Intrinsics.checkNotNullExpressionValue(var4, "NO_SOURCE");
                  KotlinJvmBinaryClass.AnnotationArgumentVisitor var5 = var3.loadAnnotation(var1, var4, var2);
                  Intrinsics.checkNotNull(var5);
                  return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(var5, this, var2) {
                     private final KotlinJvmBinaryClass.AnnotationArgumentVisitor $$delegate_0;
                     final ArrayList<AnnotationDescriptor> $list;
                     final KotlinJvmBinaryClass.AnnotationArgumentVisitor $visitor;
                     final <unrepresentable> this$0;

                     {
                        this.$visitor = var1;
                        this.this$0 = var2;
                        this.$list = var3;
                        this.$$delegate_0 = var1;
                     }

                     @Override
                     public void visit(Name var1, Object var2) {
                        this.$$delegate_0.visit(var1, var2);
                     }

                     @Override
                     public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
                        Intrinsics.checkNotNullParameter(var1, "name");
                        Intrinsics.checkNotNullParameter(var2, "classId");
                        return this.$$delegate_0.visitAnnotation(var1, var2);
                     }

                     @Override
                     public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
                        Intrinsics.checkNotNullParameter(var1, "name");
                        return this.$$delegate_0.visitArray(var1);
                     }

                     @Override
                     public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
                        Intrinsics.checkNotNullParameter(var1, "name");
                        Intrinsics.checkNotNullParameter(var2, "value");
                        this.$$delegate_0.visitClassLiteral(var1, var2);
                     }

                     @Override
                     public void visitEnd() {
                        this.$visitor.visitEnd();
                        this.this$0.elements.add(new AnnotationValue(CollectionsKt.single(this.$list)));
                     }

                     @Override
                     public void visitEnum(Name var1, ClassId var2, Name var3) {
                        Intrinsics.checkNotNullParameter(var1, "name");
                        Intrinsics.checkNotNullParameter(var2, "enumClassId");
                        Intrinsics.checkNotNullParameter(var3, "enumEntryName");
                        this.$$delegate_0.visitEnum(var1, var2, var3);
                     }
                  };
               }

               @Override
               public void visitClassLiteral(ClassLiteralValue var1) {
                  Intrinsics.checkNotNullParameter(var1, "value");
                  this.elements.add(new KClassValue(var1));
               }

               @Override
               public void visitEnd() {
                  ValueParameterDescriptor var5 = DescriptorResolverUtils.getAnnotationParameterByName(this.$name, this.$annotationClass);
                  if (var5 != null) {
                     Map var2 = this.this$0.arguments;
                     Name var4 = this.$name;
                     ConstantValueFactory var1 = ConstantValueFactory.INSTANCE;
                     List var3 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(this.elements);
                     KotlinType var6 = var5.getType();
                     Intrinsics.checkNotNullExpressionValue(var6, "parameter.type");
                     var2.put(var4, var1.createArrayValue(var3, var6));
                  }
               }

               @Override
               public void visitEnum(ClassId var1, Name var2) {
                  Intrinsics.checkNotNullParameter(var1, "enumClassId");
                  Intrinsics.checkNotNullParameter(var2, "enumEntryName");
                  this.elements.add(new EnumValue(var1, var2));
               }
            };
         }

         @Override
         public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "value");
            this.arguments.put(var1, new KClassValue(var2));
         }

         @Override
         public void visitEnd() {
            this.$result.add(new AnnotationDescriptorImpl(this.$annotationClass.getDefaultType(), this.arguments, this.$source));
         }

         @Override
         public void visitEnum(Name var1, ClassId var2, Name var3) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "enumClassId");
            Intrinsics.checkNotNullParameter(var3, "enumEntryName");
            this.arguments.put(var1, new EnumValue(var2, var3));
         }
      };
   }

   protected ConstantValue<?> loadConstant(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "desc");
      Intrinsics.checkNotNullParameter(var2, "initializer");
      CharSequence var7 = "ZBCS";
      CharSequence var8 = var1;
      boolean var5 = false;
      Object var6 = var2;
      if (StringsKt.contains$default(var7, var8, false, 2, null)) {
         int var4 = (Integer)var2;
         int var3 = var1.hashCode();
         if (var3 != 66) {
            if (var3 != 67) {
               if (var3 != 83) {
                  if (var3 != 90 || !var1.equals("Z")) {
                     throw new AssertionError(var1);
                  }

                  if (var4 != 0) {
                     var5 = true;
                  }

                  var6 = var5;
               } else {
                  if (!var1.equals("S")) {
                     throw new AssertionError(var1);
                  }

                  var6 = (short)var4;
               }
            } else {
               if (!var1.equals("C")) {
                  throw new AssertionError(var1);
               }

               var6 = (char)var4;
            }
         } else {
            if (!var1.equals("B")) {
               throw new AssertionError(var1);
            }

            var6 = (byte)var4;
         }
      }

      return ConstantValueFactory.INSTANCE.createConstantValue(var6);
   }

   protected AnnotationDescriptor loadTypeAnnotation(ProtoBuf.Annotation var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      return this.annotationDeserializer.deserializeAnnotation(var1, var2);
   }

   protected ConstantValue<?> transformToUnsignedConstant(ConstantValue<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "constant");
      ConstantValue var2;
      if (var1 instanceof ByteValue) {
         var2 = new UByteValue(((ByteValue)var1).getValue().byteValue());
      } else if (var1 instanceof ShortValue) {
         var2 = new UShortValue(((ShortValue)var1).getValue().shortValue());
      } else if (var1 instanceof IntValue) {
         var2 = new UIntValue(((IntValue)var1).getValue().intValue());
      } else {
         var2 = var1;
         if (var1 instanceof LongValue) {
            var2 = new ULongValue(((LongValue)var1).getValue().longValue());
         }
      }

      return var2;
   }
}
