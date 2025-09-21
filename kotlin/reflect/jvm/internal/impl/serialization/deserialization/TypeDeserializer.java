package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt;

public final class TypeDeserializer {
   private final DeserializationContext c;
   private final Function1<Integer, ClassifierDescriptor> classifierDescriptors;
   private final String containerPresentableName;
   private final String debugName;
   private boolean experimentalSuspendFunctionTypeEncountered;
   private final TypeDeserializer parent;
   private final Function1<Integer, ClassifierDescriptor> typeAliasDescriptors;
   private final Map<Integer, TypeParameterDescriptor> typeParameterDescriptors;

   public TypeDeserializer(DeserializationContext var1, TypeDeserializer var2, List<ProtoBuf.TypeParameter> var3, String var4, String var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var3, "typeParameterProtos");
      Intrinsics.checkNotNullParameter(var4, "debugName");
      Intrinsics.checkNotNullParameter(var5, "containerPresentableName");
      super();
      this.c = var1;
      this.parent = var2;
      this.debugName = var4;
      this.containerPresentableName = var5;
      this.experimentalSuspendFunctionTypeEncountered = var6;
      this.classifierDescriptors = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues(
            (Function1<? super Integer, ? extends ClassifierDescriptor>)(new Function1<Integer, ClassifierDescriptor>(this) {
               final TypeDeserializer this$0;

               {
                  this.this$0 = var1;
               }

               public final ClassifierDescriptor invoke(int var1) {
                  return this.this$0.computeClassifierDescriptor(var1);
               }
            })
         );
      this.typeAliasDescriptors = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues(
            (Function1<? super Integer, ? extends ClassifierDescriptor>)(new Function1<Integer, ClassifierDescriptor>(this) {
               final TypeDeserializer this$0;

               {
                  this.this$0 = var1;
               }

               public final ClassifierDescriptor invoke(int var1) {
                  return this.this$0.computeTypeAliasDescriptor(var1);
               }
            })
         );
      Map var8;
      if (var3.isEmpty()) {
         var8 = MapsKt.emptyMap();
      } else {
         LinkedHashMap var9 = new LinkedHashMap();
         Iterator var10 = var3.iterator();

         for (int var7 = 0; var10.hasNext(); var7++) {
            ProtoBuf.TypeParameter var11 = (ProtoBuf.TypeParameter)var10.next();
            var9.put(var11.getId(), new DeserializedTypeParameterDescriptor(this.c, var11, var7));
         }

         var8 = var9;
      }

      this.typeParameterDescriptors = var8;
   }

   private final ClassifierDescriptor computeClassifierDescriptor(int var1) {
      ClassId var2 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1);
      return var2.isLocal()
         ? this.c.getComponents().deserializeClass(var2)
         : FindClassInModuleKt.findClassifierAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), var2);
   }

   private final SimpleType computeLocalClassifierReplacementType(int var1) {
      return NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1).isLocal()
         ? this.c.getComponents().getLocalClassifierTypeSettings().getReplacementTypeForLocalClassifiers()
         : null;
   }

   private final ClassifierDescriptor computeTypeAliasDescriptor(int var1) {
      ClassId var2 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1);
      return var2.isLocal() ? null : FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), var2);
   }

   private final SimpleType createSimpleSuspendFunctionType(KotlinType var1, KotlinType var2) {
      KotlinBuiltIns var5 = TypeUtilsKt.getBuiltIns(var1);
      Annotations var4 = var1.getAnnotations();
      KotlinType var6 = FunctionTypesKt.getReceiverTypeFromFunctionType(var1);
      Iterable var7 = CollectionsKt.dropLast(FunctionTypesKt.getValueParameterTypesFromFunctionType(var1), 1);
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
      Iterator var8 = var7.iterator();

      while (var8.hasNext()) {
         var3.add(((TypeProjection)var8.next()).getType());
      }

      return FunctionTypesKt.createFunctionType(var5, var4, var6, (List<? extends KotlinType>)var3, null, var2, true)
         .makeNullableAsSpecified(var1.isMarkedNullable());
   }

   private final SimpleType createSuspendFunctionType(Annotations var1, TypeConstructor var2, List<? extends TypeProjection> var3, boolean var4) {
      int var5 = var2.getParameters().size() - var3.size();
      SimpleType var6 = null;
      SimpleType var7;
      if (var5 != 0) {
         if (var5 != 1) {
            var7 = var6;
         } else {
            var5 = var3.size() - 1;
            if (var5 >= 0) {
               var6 = KotlinTypeFactory.INSTANCE;
               var6 = var2.getBuiltIns().getSuspendFunction(var5).getTypeConstructor();
               Intrinsics.checkNotNullExpressionValue(var6, "functionTypeConstructor.builtIns.getSuspendFunction(arity).typeConstructor");
               var7 = KotlinTypeFactory.simpleType$default(var1, (TypeConstructor)var6, var3, var4, null, 16, null);
            } else {
               var7 = (SimpleType)null;
            }
         }
      } else {
         var7 = this.createSuspendFunctionTypeForBasicCase(var1, var2, var3, var4);
      }

      var6 = var7;
      if (var7 == null) {
         var6 = ErrorUtils.createErrorTypeWithArguments(Intrinsics.stringPlus("Bad suspend function in metadata with constructor: ", var2), var3);
         Intrinsics.checkNotNullExpressionValue(
            var6,
            "createErrorTypeWithArguments(\n            \"Bad suspend function in metadata with constructor: $functionTypeConstructor\",\n            arguments\n        )"
         );
      }

      return var6;
   }

   private final SimpleType createSuspendFunctionTypeForBasicCase(Annotations var1, TypeConstructor var2, List<? extends TypeProjection> var3, boolean var4) {
      KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
      KotlinType var6 = KotlinTypeFactory.simpleType$default(var1, var2, var3, var4, null, 16, null);
      SimpleType var7;
      if (!FunctionTypesKt.isFunctionType(var6)) {
         var7 = null;
      } else {
         var7 = this.transformRuntimeFunctionTypeToSuspendFunction(var6);
      }

      return var7;
   }

   private static final List<ProtoBuf.Type.Argument> simpleType$collectAllArguments(ProtoBuf.Type var0, TypeDeserializer var1) {
      List var2 = var0.getArgumentList();
      Intrinsics.checkNotNullExpressionValue(var2, "argumentList");
      Collection var5 = var2;
      var0 = ProtoTypeTableUtilKt.outerType(var0, var1.c.getTypeTable());
      List var4;
      if (var0 == null) {
         var4 = null;
      } else {
         var4 = simpleType$collectAllArguments(var0, var1);
      }

      if (var4 == null) {
         var4 = CollectionsKt.emptyList();
      }

      return CollectionsKt.plus(var5, var4);
   }

   private final SimpleType transformRuntimeFunctionTypeToSuspendFunction(KotlinType var1) {
      boolean var5 = this.c.getComponents().getConfiguration().getReleaseCoroutines();
      TypeProjection var6 = CollectionsKt.lastOrNull(FunctionTypesKt.getValueParameterTypesFromFunctionType(var1));
      Object var8 = null;
      KotlinType var7;
      if (var6 == null) {
         var7 = null;
      } else {
         var7 = var6.getType();
      }

      if (var7 == null) {
         return null;
      } else {
         ClassifierDescriptor var11 = var7.getConstructor().getDeclarationDescriptor();
         FqName var12;
         if (var11 == null) {
            var12 = null;
         } else {
            var12 = DescriptorUtilsKt.getFqNameSafe(var11);
         }

         int var2 = var7.getArguments().size();
         boolean var4 = true;
         if (var2 == 1 && (SuspendFunctionTypesKt.isContinuation(var12, true) || SuspendFunctionTypesKt.isContinuation(var12, false))) {
            KotlinType var10 = CollectionsKt.single(var7.getArguments()).getType();
            Intrinsics.checkNotNullExpressionValue(var10, "continuationArgumentType.arguments.single().type");
            DeclarationDescriptor var9 = this.c.getContainingDeclaration();
            DeclarationDescriptor var13 = var9;
            if (!(var9 instanceof CallableDescriptor)) {
               var13 = null;
            }

            CallableDescriptor var14 = (CallableDescriptor)var13;
            FqName var15;
            if (var14 == null) {
               var15 = (FqName)var8;
            } else {
               var15 = DescriptorUtilsKt.fqNameOrNull(var14);
            }

            if (Intrinsics.areEqual(var15, SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
               return this.createSimpleSuspendFunctionType(var1, var10);
            } else {
               boolean var3 = var4;
               if (!this.experimentalSuspendFunctionTypeEncountered) {
                  if (var5 && SuspendFunctionTypesKt.isContinuation(var12, var5 ^ true)) {
                     var3 = var4;
                  } else {
                     var3 = false;
                  }
               }

               this.experimentalSuspendFunctionTypeEncountered = var3;
               return this.createSimpleSuspendFunctionType(var1, var10);
            }
         } else {
            return (SimpleType)var1;
         }
      }
   }

   private final TypeProjection typeArgument(TypeParameterDescriptor var1, ProtoBuf.Type.Argument var2) {
      if (var2.getProjection() == ProtoBuf.Type.Argument.Projection.STAR) {
         TypeProjection var6;
         if (var1 == null) {
            var6 = new StarProjectionForAbsentTypeParameter(this.c.getComponents().getModuleDescriptor().getBuiltIns());
         } else {
            var6 = new StarProjectionImpl(var1);
         }

         return var6;
      } else {
         ProtoEnumFlags var3 = ProtoEnumFlags.INSTANCE;
         ProtoBuf.Type.Argument.Projection var4 = var2.getProjection();
         Intrinsics.checkNotNullExpressionValue(var4, "typeArgumentProto.projection");
         Variance var5 = var3.variance(var4);
         ProtoBuf.Type var7 = ProtoTypeTableUtilKt.type(var2, this.c.getTypeTable());
         return var7 == null ? new TypeProjectionImpl(ErrorUtils.createErrorType("No type recorded")) : new TypeProjectionImpl(var5, this.type(var7));
      }
   }

   private final TypeConstructor typeConstructor(ProtoBuf.Type var1) {
      TypeConstructor var7;
      if (var1.hasClassName()) {
         ClassifierDescriptor var4 = this.classifierDescriptors.invoke(var1.getClassName());
         ClassifierDescriptor var3 = var4;
         if (var4 == null) {
            var3 = typeConstructor$notFoundClass(this, var1, var1.getClassName());
         }

         var7 = var3.getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var7, "classifierDescriptors(proto.className) ?: notFoundClass(proto.className)).typeConstructor");
      } else if (var1.hasTypeParameter()) {
         TypeConstructor var11 = this.typeParameterTypeConstructor(var1.getTypeParameter());
         if (var11 == null) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Unknown type parameter ");
            var12.append(var1.getTypeParameter());
            var12.append(". Please try recompiling module containing \"");
            var12.append(this.containerPresentableName);
            var12.append('"');
            var7 = ErrorUtils.createErrorTypeConstructor(var12.toString());
            Intrinsics.checkNotNullExpressionValue(
               var7,
               "createErrorTypeConstructor(\n                        \"Unknown type parameter ${proto.typeParameter}. Please try recompiling module containing \\\"$containerPresentableName\\\"\"\n                    )"
            );
         } else {
            var7 = var11;
         }
      } else if (var1.hasTypeParameterName()) {
         DeclarationDescriptor var15 = this.c.getContainingDeclaration();
         String var5 = this.c.getNameResolver().getString(var1.getTypeParameterName());
         Iterator var6 = this.getOwnTypeParameters().iterator();

         Object var13;
         do {
            boolean var2 = var6.hasNext();
            var13 = null;
            if (!var2) {
               var8 = null;
               break;
            }

            var8 = var6.next();
         } while (!Intrinsics.areEqual(((TypeParameterDescriptor)var8).getName().asString(), var5));

         TypeParameterDescriptor var9 = (TypeParameterDescriptor)var8;
         if (var9 == null) {
            var7 = (TypeConstructor)var13;
         } else {
            var7 = var9.getTypeConstructor();
         }

         if (var7 == null) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Deserialized type parameter ");
            var10.append(var5);
            var10.append(" in ");
            var10.append(var15);
            var7 = ErrorUtils.createErrorTypeConstructor(var10.toString());
         }

         Intrinsics.checkNotNullExpressionValue(
            var7,
            "{\n                val container = c.containingDeclaration\n                val name = c.nameResolver.getString(proto.typeParameterName)\n                val parameter = ownTypeParameters.find { it.name.asString() == name }\n                parameter?.typeConstructor ?: ErrorUtils.createErrorTypeConstructor(\"Deserialized type parameter $name in $container\")\n            }"
         );
      } else if (var1.hasTypeAliasName()) {
         ClassifierDescriptor var16 = this.typeAliasDescriptors.invoke(var1.getTypeAliasName());
         ClassifierDescriptor var14 = var16;
         if (var16 == null) {
            var14 = typeConstructor$notFoundClass(this, var1, var1.getTypeAliasName());
         }

         var7 = var14.getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var7, "typeAliasDescriptors(proto.typeAliasName) ?: notFoundClass(proto.typeAliasName)).typeConstructor");
      } else {
         var7 = ErrorUtils.createErrorTypeConstructor("Unknown type");
         Intrinsics.checkNotNullExpressionValue(var7, "createErrorTypeConstructor(\"Unknown type\")");
      }

      return var7;
   }

   private static final ClassDescriptor typeConstructor$notFoundClass(TypeDeserializer var0, ProtoBuf.Type var1, int var2) {
      ClassId var3 = NameResolverUtilKt.getClassId(var0.c.getNameResolver(), var2);
      List var4 = SequencesKt.toMutableList(
         SequencesKt.map(
            SequencesKt.generateSequence(var1, (Function1<? super ProtoBuf.Type, ? extends ProtoBuf.Type>)(new Function1<ProtoBuf.Type, ProtoBuf.Type>(var0) {
               final TypeDeserializer this$0;

               {
                  this.this$0 = var1;
               }

               public final ProtoBuf.Type invoke(ProtoBuf.Type var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  return ProtoTypeTableUtilKt.outerType(var1, this.this$0.c.getTypeTable());
               }
            })), <unrepresentable>.INSTANCE
         )
      );
      var2 = SequencesKt.count(SequencesKt.generateSequence(var3, <unrepresentable>.INSTANCE));

      while (var4.size() < var2) {
         var4.add(0);
      }

      return var0.c.getComponents().getNotFoundClasses().getClass(var3, var4);
   }

   private final TypeConstructor typeParameterTypeConstructor(int var1) {
      TypeParameterDescriptor var2 = this.typeParameterDescriptors.get(var1);
      Object var3 = null;
      TypeConstructor var4;
      if (var2 == null) {
         var4 = null;
      } else {
         var4 = var2.getTypeConstructor();
      }

      if (var4 == null) {
         TypeDeserializer var5 = this.parent;
         if (var5 == null) {
            var4 = (TypeConstructor)var3;
         } else {
            var4 = var5.typeParameterTypeConstructor(var1);
         }
      }

      return var4;
   }

   public final boolean getExperimentalSuspendFunctionTypeEncountered() {
      return this.experimentalSuspendFunctionTypeEncountered;
   }

   public final List<TypeParameterDescriptor> getOwnTypeParameters() {
      return CollectionsKt.toList(this.typeParameterDescriptors.values());
   }

   public final SimpleType simpleType(ProtoBuf.Type var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      SimpleType var4;
      if (var1.hasClassName()) {
         var4 = this.computeLocalClassifierReplacementType(var1.getClassName());
      } else if (var1.hasTypeAliasName()) {
         var4 = this.computeLocalClassifierReplacementType(var1.getTypeAliasName());
      } else {
         var4 = null;
      }

      if (var4 != null) {
         return var4;
      } else {
         TypeConstructor var5 = this.typeConstructor(var1);
         if (ErrorUtils.isError(var5.getDeclarationDescriptor())) {
            SimpleType var11 = ErrorUtils.createErrorTypeWithCustomConstructor(var5.toString(), var5);
            Intrinsics.checkNotNullExpressionValue(var11, "createErrorTypeWithCustomConstructor(constructor.toString(), constructor)");
            return var11;
         } else {
            DeserializedAnnotations var13 = new DeserializedAnnotations(
               this.c.getStorageManager(),
               (Function0<? extends List<? extends AnnotationDescriptor>>)(new Function0<List<? extends AnnotationDescriptor>>(this, var1) {
                  final ProtoBuf.Type $proto;
                  final TypeDeserializer this$0;

                  {
                     this.this$0 = var1;
                     this.$proto = var2;
                  }

                  public final List<AnnotationDescriptor> invoke() {
                     return this.this$0.c.getComponents().getAnnotationAndConstantLoader().loadTypeAnnotations(this.$proto, this.this$0.c.getNameResolver());
                  }
               })
            );
            Iterable var7 = simpleType$collectAllArguments(var1, this);
            Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
            Iterator var20 = var7.iterator();

            for (int var3 = 0; var20.hasNext(); var3++) {
               Object var8 = var20.next();
               if (var3 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var8 = (ProtoBuf.Type.Argument)var8;
               List var9 = var5.getParameters();
               Intrinsics.checkNotNullExpressionValue(var9, "constructor.parameters");
               var6.add(this.typeArgument(CollectionsKt.getOrNull(var9, var3), (ProtoBuf.Type.Argument)var8));
            }

            List var19 = CollectionsKt.toList((List)var6);
            ClassifierDescriptor var21 = var5.getDeclarationDescriptor();
            if (var2 && var21 instanceof TypeAliasDescriptor) {
               KotlinTypeFactory var15 = KotlinTypeFactory.INSTANCE;
               SimpleType var16 = KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor)var21, var19);
               if (!KotlinTypeKt.isNullable(var16) && !var1.getNullable()) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               var4 = var16.makeNullableAsSpecified(var2).replaceAnnotations(Annotations.Companion.create(CollectionsKt.plus(var13, var16.getAnnotations())));
            } else {
               Boolean var22 = Flags.SUSPEND_TYPE.get(var1.getFlags());
               Intrinsics.checkNotNullExpressionValue(var22, "SUSPEND_TYPE.get(proto.flags)");
               if (var22) {
                  var4 = this.createSuspendFunctionType(var13, var5, var19, var1.getNullable());
               } else {
                  KotlinTypeFactory var23 = KotlinTypeFactory.INSTANCE;
                  var4 = KotlinTypeFactory.simpleType$default(var13, var5, var19, var1.getNullable(), null, 16, null);
               }
            }

            ProtoBuf.Type var17 = ProtoTypeTableUtilKt.abbreviatedType(var1, this.c.getTypeTable());
            if (var17 != null) {
               SimpleType var18 = SpecialTypesKt.withAbbreviation(var4, this.simpleType(var17, false));
               if (var18 != null) {
                  var4 = var18;
               }
            }

            if (var1.hasClassName()) {
               ClassId var10 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1.getClassName());
               return this.c.getComponents().getPlatformDependentTypeTransformer().transformPlatformType(var10, var4);
            } else {
               return var4;
            }
         }
      }
   }

   @Override
   public String toString() {
      String var2 = this.debugName;
      TypeDeserializer var1 = this.parent;
      String var3;
      if (var1 == null) {
         var3 = "";
      } else {
         var3 = Intrinsics.stringPlus(". Child of ", var1.debugName);
      }

      return Intrinsics.stringPlus(var2, var3);
   }

   public final KotlinType type(ProtoBuf.Type var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      if (var1.hasFlexibleTypeCapabilitiesId()) {
         String var2 = this.c.getNameResolver().getString(var1.getFlexibleTypeCapabilitiesId());
         SimpleType var3 = simpleType$default(this, var1, false, 2, null);
         ProtoBuf.Type var4 = ProtoTypeTableUtilKt.flexibleUpperBound(var1, this.c.getTypeTable());
         Intrinsics.checkNotNull(var4);
         SimpleType var5 = simpleType$default(this, var4, false, 2, null);
         return this.c.getComponents().getFlexibleTypeDeserializer().create(var1, var2, var3, var5);
      } else {
         return this.simpleType(var1, true);
      }
   }
}
