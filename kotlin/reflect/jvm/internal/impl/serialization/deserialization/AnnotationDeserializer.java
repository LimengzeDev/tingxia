package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class AnnotationDeserializer {
   private final ModuleDescriptor module;
   private final NotFoundClasses notFoundClasses;

   public AnnotationDeserializer(ModuleDescriptor var1, NotFoundClasses var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      super();
      this.module = var1;
      this.notFoundClasses = var2;
   }

   private final boolean doesValueConformToExpectedType(ConstantValue<?> var1, KotlinType var2, ProtoBuf.Annotation.Argument.Value var3) {
      ProtoBuf.Annotation.Argument.Value.Type var6 = var3.getType();
      int var4;
      if (var6 == null) {
         var4 = -1;
      } else {
         var4 = AnnotationDeserializer.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
      }

      boolean var5 = false;
      if (var4 != 10) {
         if (var4 != 13) {
            var5 = Intrinsics.areEqual(var1.getType(this.module), var2);
            return var5;
         }

         boolean var13;
         if (var1 instanceof ArrayValue && ((ArrayValue)var1).getValue().size() == var3.getArrayElementList().size()) {
            var13 = 1;
         } else {
            var13 = 0;
         }

         if (!var13) {
            throw (Throwable)(
               new IllegalStateException(
                  Intrinsics.stringPlus("Deserialized ArrayValue should have the same number of elements as the original array value: ", var1).toString()
               )
            );
         }

         var2 = this.getBuiltIns().getArrayElementType(var2);
         Intrinsics.checkNotNullExpressionValue(var2, "builtIns.getArrayElementType(expectedType)");
         ArrayValue var9 = (ArrayValue)var1;
         Iterable var15 = CollectionsKt.getIndices(var9.getValue());
         if (!(var15 instanceof Collection) || !((Collection)var15).isEmpty()) {
            Iterator var16 = var15.iterator();

            while (var16.hasNext()) {
               var13 = ((IntIterator)var16).nextInt();
               ConstantValue var7 = var9.getValue().get(var13);
               ProtoBuf.Annotation.Argument.Value var8 = var3.getArrayElement(var13);
               Intrinsics.checkNotNullExpressionValue(var8, "value.getArrayElement(i)");
               if (!this.doesValueConformToExpectedType(var7, var2, var8)) {
                  return var5;
               }
            }
         }
      } else {
         ClassifierDescriptor var10 = var2.getConstructor().getDeclarationDescriptor();
         ClassDescriptor var11;
         if (var10 instanceof ClassDescriptor) {
            var11 = (ClassDescriptor)var10;
         } else {
            var11 = null;
         }

         if (var11 != null && !KotlinBuiltIns.isKClass(var11)) {
            return var5;
         }
      }

      return true;
   }

   private final KotlinBuiltIns getBuiltIns() {
      return this.module.getBuiltIns();
   }

   private final Pair<Name, ConstantValue<?>> resolveArgument(
      ProtoBuf.Annotation.Argument var1, Map<Name, ? extends ValueParameterDescriptor> var2, NameResolver var3
   ) {
      ValueParameterDescriptor var4 = (ValueParameterDescriptor)var2.get(NameResolverUtilKt.getName(var3, var1.getNameId()));
      if (var4 == null) {
         return null;
      } else {
         Name var6 = NameResolverUtilKt.getName(var3, var1.getNameId());
         KotlinType var7 = var4.getType();
         Intrinsics.checkNotNullExpressionValue(var7, "parameter.type");
         ProtoBuf.Annotation.Argument.Value var5 = var1.getValue();
         Intrinsics.checkNotNullExpressionValue(var5, "proto.value");
         return new Pair<>(var6, this.resolveValueAndCheckExpectedType(var7, var5, var3));
      }
   }

   private final ClassDescriptor resolveClass(ClassId var1) {
      return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, var1, this.notFoundClasses);
   }

   private final ConstantValue<?> resolveValueAndCheckExpectedType(KotlinType var1, ProtoBuf.Annotation.Argument.Value var2, NameResolver var3) {
      ConstantValue var5 = this.resolveValue(var1, var2, var3);
      if (!this.doesValueConformToExpectedType(var5, var1, var2)) {
         var5 = null;
      }

      ConstantValue var4 = var5;
      if (var5 == null) {
         ErrorValue.Companion var6 = ErrorValue.Companion;
         StringBuilder var7 = new StringBuilder();
         var7.append("Unexpected argument value: actual type ");
         var7.append(var2.getType());
         var7.append(" != expected type ");
         var7.append(var1);
         var4 = var6.create(var7.toString());
      }

      return var4;
   }

   public final AnnotationDescriptor deserializeAnnotation(ProtoBuf.Annotation var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      ClassDescriptor var5 = this.resolveClass(NameResolverUtilKt.getClassId(var2, var1.getId()));
      Map var4 = MapsKt.emptyMap();
      Map var3 = var4;
      if (var1.getArgumentCount() != 0) {
         DeclarationDescriptor var6 = var5;
         var3 = var4;
         if (!ErrorUtils.isError(var6)) {
            var3 = var4;
            if (DescriptorUtils.isAnnotationClass(var6)) {
               Collection var9 = var5.getConstructors();
               Intrinsics.checkNotNullExpressionValue(var9, "annotationClass.constructors");
               ClassConstructorDescriptor var16 = CollectionsKt.singleOrNull(var9);
               var3 = var4;
               if (var16 != null) {
                  List var10 = var16.getValueParameters();
                  Intrinsics.checkNotNullExpressionValue(var10, "constructor.valueParameters");
                  Iterable var12 = var10;
                  var3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var12, 10)), 16));

                  for (Object var17 : var12) {
                     var3.put(((ValueParameterDescriptor)var17).getName(), var17);
                  }

                  List var7 = var1.getArgumentList();
                  Intrinsics.checkNotNullExpressionValue(var7, "proto.argumentList");
                  Iterable var14 = var7;
                  Collection var8 = new ArrayList();

                  for (ProtoBuf.Annotation.Argument var18 : var14) {
                     Intrinsics.checkNotNullExpressionValue(var18, "it");
                     Pair var19 = this.resolveArgument(var18, var3, var2);
                     if (var19 != null) {
                        var8.add(var19);
                     }
                  }

                  var3 = MapsKt.toMap((List)var8);
               }
            }
         }
      }

      return new AnnotationDescriptorImpl(var5.getDefaultType(), var3, SourceElement.NO_SOURCE);
   }

   public final ConstantValue<?> resolveValue(KotlinType var1, ProtoBuf.Annotation.Argument.Value var2, NameResolver var3) {
      Intrinsics.checkNotNullParameter(var1, "expectedType");
      Intrinsics.checkNotNullParameter(var2, "value");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Boolean var10 = Flags.IS_UNSIGNED.get(var2.getFlags());
      Intrinsics.checkNotNullExpressionValue(var10, "IS_UNSIGNED.get(value.flags)");
      boolean var7 = var10;
      ProtoBuf.Annotation.Argument.Value.Type var25 = var2.getType();
      int var6;
      if (var25 == null) {
         var6 = -1;
      } else {
         var6 = AnnotationDeserializer.WhenMappings.$EnumSwitchMapping$0[var25.ordinal()];
      }

      ConstantValue var14;
      switch (var6) {
         case 1:
            byte var4 = (byte)((int)var2.getIntValue());
            Object var19;
            if (var7) {
               var19 = new UByteValue(var4);
            } else {
               var19 = new ByteValue(var4);
            }

            var14 = (ConstantValue)var19;
            break;
         case 2:
            var14 = new CharValue((char)((int)var2.getIntValue()));
            break;
         case 3:
            short var5 = (short)((int)var2.getIntValue());
            Object var18;
            if (var7) {
               var18 = new UShortValue(var5);
            } else {
               var18 = new ShortValue(var5);
            }

            var14 = (ConstantValue)var18;
            break;
         case 4:
            var6 = (int)var2.getIntValue();
            Object var17;
            if (var7) {
               var17 = new UIntValue(var6);
            } else {
               var17 = new IntValue(var6);
            }

            var14 = (ConstantValue)var17;
            break;
         case 5:
            long var8 = var2.getIntValue();
            Object var16;
            if (var7) {
               var16 = new ULongValue(var8);
            } else {
               var16 = new LongValue(var8);
            }

            var14 = (ConstantValue)var16;
            break;
         case 6:
            var14 = new FloatValue(var2.getFloatValue());
            break;
         case 7:
            var14 = new DoubleValue(var2.getDoubleValue());
            break;
         case 8:
            if (var2.getIntValue() != 0L) {
               var7 = true;
            } else {
               var7 = false;
            }

            var14 = new BooleanValue(var7);
            break;
         case 9:
            var14 = new StringValue(var3.getString(var2.getStringValue()));
            break;
         case 10:
            var14 = new KClassValue(NameResolverUtilKt.getClassId(var3, var2.getClassId()), var2.getArrayDimensionCount());
            break;
         case 11:
            var14 = new EnumValue(NameResolverUtilKt.getClassId(var3, var2.getClassId()), NameResolverUtilKt.getName(var3, var2.getEnumValueId()));
            break;
         case 12:
            ProtoBuf.Annotation var15 = var2.getAnnotation();
            Intrinsics.checkNotNullExpressionValue(var15, "value.annotation");
            var14 = new AnnotationValue(this.deserializeAnnotation(var15, var3));
            break;
         case 13:
            ConstantValueFactory var26 = ConstantValueFactory.INSTANCE;
            List var20 = var2.getArrayElementList();
            Intrinsics.checkNotNullExpressionValue(var20, "value.arrayElementList");
            Iterable var11 = var20;
            Collection var21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10));

            for (ProtoBuf.Annotation.Argument.Value var12 : var11) {
               SimpleType var13 = this.getBuiltIns().getAnyType();
               Intrinsics.checkNotNullExpressionValue(var13, "builtIns.anyType");
               KotlinType var28 = var13;
               Intrinsics.checkNotNullExpressionValue(var12, "it");
               var21.add(this.resolveValue(var28, var12, var3));
            }

            var14 = var26.createArrayValue((List<? extends ConstantValue<?>>)var21, var1);
            break;
         default:
            StringBuilder var22 = new StringBuilder();
            var22.append("Unsupported annotation argument type: ");
            var22.append(var2.getType());
            var22.append(" (expected ");
            var22.append(var1);
            var22.append(')');
            throw (Throwable)(new IllegalStateException(var22.toString().toString()));
      }

      return var14;
   }
}
