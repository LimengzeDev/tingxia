package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class MemberDeserializer {
   private final AnnotationDeserializer annotationDeserializer;
   private final DeserializationContext c;

   public MemberDeserializer(DeserializationContext var1) {
      Intrinsics.checkNotNullParameter(var1, "c");
      super();
      this.c = var1;
      this.annotationDeserializer = new AnnotationDeserializer(var1.getComponents().getModuleDescriptor(), var1.getComponents().getNotFoundClasses());
   }

   private final ProtoContainer asProtoContainer(DeclarationDescriptor var1) {
      ProtoContainer var2;
      if (var1 instanceof PackageFragmentDescriptor) {
         var2 = new ProtoContainer.Package(
            ((PackageFragmentDescriptor)var1).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource()
         );
      } else if (var1 instanceof DeserializedClassDescriptor) {
         var2 = ((DeserializedClassDescriptor)var1).getThisAsProtoContainer$deserialization();
      } else {
         var2 = null;
      }

      return var2;
   }

   private final DeserializedMemberDescriptor.CoroutinesCompatibilityMode checkExperimentalCoroutine(DeserializedMemberDescriptor var1, TypeDeserializer var2) {
      if (!this.versionAndReleaseCoroutinesMismatch(var1)) {
         return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
      } else {
         this.forceUpperBoundsComputation(var2);
         DeserializedMemberDescriptor.CoroutinesCompatibilityMode var3;
         if (var2.getExperimentalSuspendFunctionTypeEncountered()) {
            var3 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
         } else {
            var3 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
         }

         return var3;
      }
   }

   private final DeserializedMemberDescriptor.CoroutinesCompatibilityMode computeExperimentalityModeForFunctions(
      DeserializedCallableMemberDescriptor var1,
      ReceiverParameterDescriptor var2,
      Collection<? extends ValueParameterDescriptor> var3,
      Collection<? extends TypeParameterDescriptor> var4,
      KotlinType var5,
      boolean var6
   ) {
      if (!this.versionAndReleaseCoroutinesMismatch(var1)) {
         return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
      } else if (Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(var1), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
         return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
      } else {
         Iterable var24 = var3;
         Collection var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));
         Iterator var25 = var24.iterator();

         while (var25.hasNext()) {
            var9.add(((ValueParameterDescriptor)var25.next()).getType());
         }

         Collection var8 = (List)var9;
         Object var26 = null;
         KotlinType var10;
         if (var2 == null) {
            var10 = null;
         } else {
            var10 = var2.getType();
         }

         List var20 = CollectionsKt.plus(var8, CollectionsKt.listOfNotNull(var10));
         Boolean var11;
         if (var5 == null) {
            var11 = (Boolean)var26;
         } else {
            var11 = this.containsSuspendFunctionType(var5);
         }

         if (Intrinsics.areEqual(var11, true)) {
            return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
         } else {
            boolean var33;
            label145: {
               Iterable var12 = var4;
               if (!(var12 instanceof Collection) || !((Collection)var12).isEmpty()) {
                  Iterator var13 = var12.iterator();

                  while (var13.hasNext()) {
                     label146: {
                        var26 = ((TypeParameterDescriptor)var13.next()).getUpperBounds();
                        Intrinsics.checkNotNullExpressionValue(var26, "typeParameter.upperBounds");
                        var26 = (Iterable)var26;
                        if (!(var26 instanceof Collection) || !((Collection)var26).isEmpty()) {
                           for (KotlinType var31 : var26) {
                              Intrinsics.checkNotNullExpressionValue(var31, "it");
                              if (this.containsSuspendFunctionType(var31)) {
                                 var33 = true;
                                 break label146;
                              }
                           }
                        }

                        var33 = false;
                     }

                     if (var33) {
                        var33 = true;
                        break label145;
                     }
                  }
               }

               var33 = false;
            }

            if (var33) {
               return DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
            } else {
               Iterable var14 = var20;
               Collection var21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));

               for (KotlinType var15 : var14) {
                  Intrinsics.checkNotNullExpressionValue(var15, "type");
                  DeserializedMemberDescriptor.CoroutinesCompatibilityMode var16;
                  if (FunctionTypesKt.isSuspendFunctionType(var15) && var15.getArguments().size() <= 3) {
                     label147: {
                        Iterable var17 = var15.getArguments();
                        if (!(var17 instanceof Collection) || !((Collection)var17).isEmpty()) {
                           Iterator var32 = var17.iterator();

                           while (var32.hasNext()) {
                              KotlinType var18 = ((TypeProjection)var32.next()).getType();
                              Intrinsics.checkNotNullExpressionValue(var18, "it.type");
                              if (this.containsSuspendFunctionType(var18)) {
                                 var33 = true;
                                 break label147;
                              }
                           }
                        }

                        var33 = false;
                     }

                     if (var33) {
                        var16 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
                     } else {
                        var16 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.NEEDS_WRAPPER;
                     }
                  } else if (this.containsSuspendFunctionType(var15)) {
                     var16 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
                  } else {
                     var16 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
                  }

                  var21.add(var16);
               }

               DeserializedMemberDescriptor.CoroutinesCompatibilityMode var22 = CollectionsKt.maxOrNull(var21);
               DeserializedMemberDescriptor.CoroutinesCompatibilityMode var19 = var22;
               if (var22 == null) {
                  var19 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
               }

               DeserializedMemberDescriptor.CoroutinesCompatibilityMode var23;
               if (var6) {
                  var23 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.NEEDS_WRAPPER;
               } else {
                  var23 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
               }

               return ComparisonsKt.maxOf(var23, var19);
            }
         }
      }
   }

   private final boolean containsSuspendFunctionType(KotlinType var1) {
      return TypeUtilsKt.contains(var1, <unrepresentable>.INSTANCE);
   }

   private final void forceUpperBoundsComputation(TypeDeserializer var1) {
      Iterator var2 = var1.getOwnTypeParameters().iterator();

      while (var2.hasNext()) {
         ((TypeParameterDescriptor)var2.next()).getUpperBounds();
      }
   }

   private final Annotations getAnnotations(MessageLite var1, int var2, AnnotatedCallableKind var3) {
      return !Flags.HAS_ANNOTATIONS.get(var2)
         ? Annotations.Companion.getEMPTY()
         : new NonEmptyDeserializedAnnotations(
            this.c.getStorageManager(),
            (Function0<? extends List<? extends AnnotationDescriptor>>)(new Function0<List<? extends AnnotationDescriptor>>(this, var1, var3) {
               final AnnotatedCallableKind $kind;
               final MessageLite $proto;
               final MemberDeserializer this$0;

               {
                  this.this$0 = var1;
                  this.$proto = var2;
                  this.$kind = var3;
               }

               public final List<AnnotationDescriptor> invoke() {
                  MemberDeserializer var1 = this.this$0;
                  ProtoContainer var3 = var1.asProtoContainer(var1.c.getContainingDeclaration());
                  List var5;
                  if (var3 == null) {
                     var5 = null;
                  } else {
                     var1 = this.this$0;
                     MessageLite var2 = this.$proto;
                     AnnotatedCallableKind var4 = this.$kind;
                     var5 = CollectionsKt.toList(var1.c.getComponents().getAnnotationAndConstantLoader().loadCallableAnnotations(var3, var2, var4));
                  }

                  if (var5 == null) {
                     var5 = CollectionsKt.emptyList();
                  }

                  return var5;
               }
            })
         );
   }

   private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
      DeclarationDescriptor var2 = this.c.getContainingDeclaration();
      boolean var1 = var2 instanceof ClassDescriptor;
      Object var3 = null;
      ClassDescriptor var4;
      if (var1) {
         var4 = (ClassDescriptor)var2;
      } else {
         var4 = null;
      }

      ReceiverParameterDescriptor var5;
      if (var4 == null) {
         var5 = (ReceiverParameterDescriptor)var3;
      } else {
         var5 = var4.getThisAsReceiverParameter();
      }

      return var5;
   }

   private final Annotations getPropertyFieldAnnotations(ProtoBuf.Property var1, boolean var2) {
      return !Flags.HAS_ANNOTATIONS.get(var1.getFlags())
         ? Annotations.Companion.getEMPTY()
         : new NonEmptyDeserializedAnnotations(
            this.c.getStorageManager(),
            (Function0<? extends List<? extends AnnotationDescriptor>>)(new Function0<List<? extends AnnotationDescriptor>>(this, var2, var1) {
               final boolean $isDelegate;
               final ProtoBuf.Property $proto;
               final MemberDeserializer this$0;

               {
                  this.this$0 = var1;
                  this.$isDelegate = var2;
                  this.$proto = var3;
               }

               public final List<AnnotationDescriptor> invoke() {
                  MemberDeserializer var2 = this.this$0;
                  ProtoContainer var3 = var2.asProtoContainer(var2.c.getContainingDeclaration());
                  List var5;
                  if (var3 == null) {
                     var5 = null;
                  } else {
                     boolean var1 = this.$isDelegate;
                     var2 = this.this$0;
                     ProtoBuf.Property var4 = this.$proto;
                     if (var1) {
                        var5 = CollectionsKt.toList(var2.c.getComponents().getAnnotationAndConstantLoader().loadPropertyDelegateFieldAnnotations(var3, var4));
                     } else {
                        var5 = CollectionsKt.toList(var2.c.getComponents().getAnnotationAndConstantLoader().loadPropertyBackingFieldAnnotations(var3, var4));
                     }
                  }

                  if (var5 == null) {
                     var5 = CollectionsKt.emptyList();
                  }

                  return var5;
               }
            })
         );
   }

   private final Annotations getReceiverParameterAnnotations(MessageLite var1, AnnotatedCallableKind var2) {
      return new DeserializedAnnotations(
         this.c.getStorageManager(),
         (Function0<? extends List<? extends AnnotationDescriptor>>)(new Function0<List<? extends AnnotationDescriptor>>(this, var1, var2) {
            final AnnotatedCallableKind $kind;
            final MessageLite $proto;
            final MemberDeserializer this$0;

            {
               this.this$0 = var1;
               this.$proto = var2;
               this.$kind = var3;
            }

            public final List<AnnotationDescriptor> invoke() {
               MemberDeserializer var1 = this.this$0;
               ProtoContainer var5 = var1.asProtoContainer(var1.c.getContainingDeclaration());
               List var6;
               if (var5 == null) {
                  var6 = null;
               } else {
                  MemberDeserializer var2 = this.this$0;
                  MessageLite var3 = this.$proto;
                  AnnotatedCallableKind var4 = this.$kind;
                  var6 = var2.c.getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(var5, var3, var4);
               }

               if (var6 == null) {
                  var6 = CollectionsKt.emptyList();
               }

               return var6;
            }
         })
      );
   }

   private final void initializeWithCoroutinesExperimentalityStatus(
      DeserializedSimpleFunctionDescriptor var1,
      ReceiverParameterDescriptor var2,
      ReceiverParameterDescriptor var3,
      List<? extends TypeParameterDescriptor> var4,
      List<? extends ValueParameterDescriptor> var5,
      KotlinType var6,
      Modality var7,
      DescriptorVisibility var8,
      Map<? extends CallableDescriptor.UserDataKey<?>, ?> var9,
      boolean var10
   ) {
      var1.initialize(var2, var3, var4, var5, var6, var7, var8, var9, this.computeExperimentalityModeForFunctions(var1, var2, var5, var4, var6, var10));
   }

   private final int loadOldFlags(int var1) {
      return (var1 & 63) + (var1 >> 8 << 6);
   }

   private final List<ValueParameterDescriptor> valueParameters(List<ProtoBuf.ValueParameter> var1, MessageLite var2, AnnotatedCallableKind var3) {
      CallableDescriptor var11 = (CallableDescriptor)this.c.getContainingDeclaration();
      DeclarationDescriptor var9 = var11.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var9, "callableDescriptor.containingDeclaration");
      ProtoContainer var12 = this.asProtoContainer(var9);
      Iterable var18 = var1;
      Collection var17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10));
      Iterator var13 = var18.iterator();

      for (int var4 = 0; var13.hasNext(); var4++) {
         var9 = (DeclarationDescriptor)var13.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         ProtoBuf.ValueParameter var10 = (ProtoBuf.ValueParameter)var9;
         int var5;
         if (var10.hasFlags()) {
            var5 = var10.getFlags();
         } else {
            var5 = 0;
         }

         label31: {
            if (var12 != null) {
               Boolean var20 = Flags.HAS_ANNOTATIONS.get(var5);
               Intrinsics.checkNotNullExpressionValue(var20, "HAS_ANNOTATIONS.get(flags)");
               if (var20) {
                  var21 = new NonEmptyDeserializedAnnotations(
                     this.c.getStorageManager(),
                     (Function0<? extends List<? extends AnnotationDescriptor>>)(
                        new Function0<List<? extends AnnotationDescriptor>>(this, var12, var2, var3, var4, var10) {
                           final MessageLite $callable;
                           final ProtoContainer $containerOfCallable;
                           final int $i;
                           final AnnotatedCallableKind $kind;
                           final ProtoBuf.ValueParameter $proto;
                           final MemberDeserializer this$0;

                           {
                              this.this$0 = var1;
                              this.$containerOfCallable = var2;
                              this.$callable = var3;
                              this.$kind = var4;
                              this.$i = var5;
                              this.$proto = var6;
                           }

                           public final List<AnnotationDescriptor> invoke() {
                              return CollectionsKt.toList(
                                 this.this$0
                                    .c
                                    .getComponents()
                                    .getAnnotationAndConstantLoader()
                                    .loadValueParameterAnnotations(this.$containerOfCallable, this.$callable, this.$kind, this.$i, this.$proto)
                              );
                           }
                        }
                     )
                  );
                  break label31;
               }
            }

            var21 = Annotations.Companion.getEMPTY();
         }

         Name var15 = NameResolverUtilKt.getName(this.c.getNameResolver(), var10.getName());
         KotlinType var14 = this.c.getTypeDeserializer().type(ProtoTypeTableUtilKt.type(var10, this.c.getTypeTable()));
         Boolean var16 = Flags.DECLARES_DEFAULT_VALUE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "DECLARES_DEFAULT_VALUE.get(flags)");
         boolean var7 = var16;
         var16 = Flags.IS_CROSSINLINE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "IS_CROSSINLINE.get(flags)");
         boolean var6 = var16;
         var16 = Flags.IS_NOINLINE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "IS_NOINLINE.get(flags)");
         boolean var8 = var16;
         ProtoBuf.Type var22 = ProtoTypeTableUtilKt.varargElementType(var10, this.c.getTypeTable());
         KotlinType var23;
         if (var22 == null) {
            var23 = null;
         } else {
            var23 = this.c.getTypeDeserializer().type(var22);
         }

         SourceElement var26 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var26, "NO_SOURCE");
         var17.add(new ValueParameterDescriptorImpl(var11, null, var4, var21, var15, var14, var7, var6, var8, var23, var26));
      }

      return CollectionsKt.toList(var17);
   }

   private final boolean versionAndReleaseCoroutinesMismatch(DeserializedMemberDescriptor var1) {
      boolean var5 = this.c.getComponents().getConfiguration().getReleaseCoroutines();
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         boolean var9;
         label44: {
            Iterable var7 = var1.getVersionRequirements();
            if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
               for (VersionRequirement var6 : var7) {
                  if (Intrinsics.areEqual(var6.getVersion(), new VersionRequirement.Version(1, 3, 0, 4, null))
                     && var6.getKind() == ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  if (var9) {
                     var9 = false;
                     break label44;
                  }
               }
            }

            var9 = true;
         }

         var3 = var4;
         if (var9) {
            var3 = true;
         }
      }

      return var3;
   }

   public final ClassConstructorDescriptor loadConstructor(ProtoBuf.Constructor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      ClassDescriptor var8 = (ClassDescriptor)this.c.getContainingDeclaration();
      MessageLite var4 = var1;
      DeserializedClassConstructorDescriptor var5 = new DeserializedClassConstructorDescriptor(
         var8,
         null,
         this.getAnnotations(var4, var1.getFlags(), AnnotatedCallableKind.FUNCTION),
         var2,
         CallableMemberDescriptor.Kind.DECLARATION,
         var1,
         this.c.getNameResolver(),
         this.c.getTypeTable(),
         this.c.getVersionRequirementTable(),
         this.c.getContainerSource(),
         null,
         1024,
         null
      );
      MemberDeserializer var6 = DeserializationContext.childContext$default(this.c, var5, CollectionsKt.emptyList(), null, null, null, null, 60, null)
         .getMemberDeserializer();
      List var7 = var1.getValueParameterList();
      Intrinsics.checkNotNullExpressionValue(var7, "proto.valueParameterList");
      var5.initialize(
         var6.valueParameters(var7, var4, AnnotatedCallableKind.FUNCTION),
         ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var1.getFlags()))
      );
      var5.setReturnType(var8.getDefaultType());
      var2 = Flags.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES.get(var1.getFlags());
      boolean var3 = true;
      var5.setHasStableParameterNames(var2 ^ true);
      DeclarationDescriptor var9 = this.c.getContainingDeclaration();
      var2 = var9 instanceof DeserializedClassDescriptor;
      var4 = null;
      DeserializedClassDescriptor var10;
      if (var2) {
         var10 = (DeserializedClassDescriptor)var9;
      } else {
         var10 = null;
      }

      DeserializationContext var11;
      if (var10 == null) {
         var11 = null;
      } else {
         var11 = var10.getC();
      }

      Boolean var12;
      if (var11 == null) {
         var12 = var4;
      } else {
         TypeDeserializer var13 = var11.getTypeDeserializer();
         if (var13 == null) {
            var12 = var4;
         } else {
            var12 = var13.getExperimentalSuspendFunctionTypeEncountered();
         }
      }

      if (!Intrinsics.areEqual(var12, true) || !this.versionAndReleaseCoroutinesMismatch(var5)) {
         var3 = false;
      }

      DeserializedMemberDescriptor.CoroutinesCompatibilityMode var14;
      if (var3) {
         var14 = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.INCOMPATIBLE;
      } else {
         DeserializedCallableMemberDescriptor var15 = var5;
         List var19 = var5.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var19, "descriptor.valueParameters");
         Collection var21 = var19;
         List var20 = var5.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var20, "descriptor.typeParameters");
         var14 = this.computeExperimentalityModeForFunctions(var15, null, var21, var20, var5.getReturnType(), false);
      }

      var5.setCoroutinesExperimentalCompatibilityMode$deserialization(var14);
      return var5;
   }

   public final SimpleFunctionDescriptor loadFunction(ProtoBuf.Function var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      int var2;
      if (var1.hasFlags()) {
         var2 = var1.getFlags();
      } else {
         var2 = this.loadOldFlags(var1.getOldFlags());
      }

      MessageLite var6 = var1;
      Annotations var5 = this.getAnnotations(var6, var2, AnnotatedCallableKind.FUNCTION);
      Annotations var3;
      if (ProtoTypeTableUtilKt.hasReceiver(var1)) {
         var3 = this.getReceiverParameterAnnotations(var6, AnnotatedCallableKind.FUNCTION);
      } else {
         var3 = Annotations.Companion.getEMPTY();
      }

      VersionRequirementTable var4;
      if (Intrinsics.areEqual(
         DescriptorUtilsKt.getFqNameSafe(this.c.getContainingDeclaration()).child(NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName())),
         SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME
      )) {
         var4 = VersionRequirementTable.Companion.getEMPTY();
      } else {
         var4 = this.c.getVersionRequirementTable();
      }

      label31: {
         var23 = new DeserializedSimpleFunctionDescriptor(
            this.c.getContainingDeclaration(),
            null,
            var5,
            NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName()),
            ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, Flags.MEMBER_KIND.get(var2)),
            var1,
            this.c.getNameResolver(),
            this.c.getTypeTable(),
            var4,
            this.c.getContainerSource(),
            null,
            1024,
            null
         );
         DeserializationContext var8 = this.c;
         DeclarationDescriptor var7 = var23;
         List var24 = var1.getTypeParameterList();
         Intrinsics.checkNotNullExpressionValue(var24, "proto.typeParameterList");
         var25 = DeserializationContext.childContext$default(var8, var7, var24, null, null, null, null, 60, null);
         ProtoBuf.Type var27 = ProtoTypeTableUtilKt.receiverType(var1, this.c.getTypeTable());
         if (var27 != null) {
            KotlinType var28 = var25.getTypeDeserializer().type(var27);
            if (var28 != null) {
               var15 = DescriptorFactory.createExtensionReceiverParameterForCallable(var23, var28, var3);
               break label31;
            }
         }

         var15 = null;
      }

      ReceiverParameterDescriptor var30 = this.getDispatchReceiverParameter();
      List var29 = var25.getTypeDeserializer().getOwnTypeParameters();
      MemberDeserializer var9 = var25.getMemberDeserializer();
      List var10 = var1.getValueParameterList();
      Intrinsics.checkNotNullExpressionValue(var10, "proto.valueParameterList");
      List var13 = var9.valueParameters(var10, var6, AnnotatedCallableKind.FUNCTION);
      KotlinType var32 = var25.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(var1, this.c.getTypeTable()));
      Modality var11 = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(var2));
      DescriptorVisibility var26 = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var2));
      Map var12 = MapsKt.emptyMap();
      Boolean var31 = Flags.IS_SUSPEND.get(var2);
      Intrinsics.checkNotNullExpressionValue(var31, "IS_SUSPEND.get(flags)");
      this.initializeWithCoroutinesExperimentalityStatus(var23, var15, var30, var29, var13, var32, var11, var26, var12, var31);
      Boolean var16 = Flags.IS_OPERATOR.get(var2);
      Intrinsics.checkNotNullExpressionValue(var16, "IS_OPERATOR.get(flags)");
      var23.setOperator(var16);
      Boolean var17 = Flags.IS_INFIX.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_INFIX.get(flags)");
      var23.setInfix(var17);
      Boolean var18 = Flags.IS_EXTERNAL_FUNCTION.get(var2);
      Intrinsics.checkNotNullExpressionValue(var18, "IS_EXTERNAL_FUNCTION.get(flags)");
      var23.setExternal(var18);
      Boolean var19 = Flags.IS_INLINE.get(var2);
      Intrinsics.checkNotNullExpressionValue(var19, "IS_INLINE.get(flags)");
      var23.setInline(var19);
      Boolean var20 = Flags.IS_TAILREC.get(var2);
      Intrinsics.checkNotNullExpressionValue(var20, "IS_TAILREC.get(flags)");
      var23.setTailrec(var20);
      Boolean var21 = Flags.IS_SUSPEND.get(var2);
      Intrinsics.checkNotNullExpressionValue(var21, "IS_SUSPEND.get(flags)");
      var23.setSuspend(var21);
      Boolean var22 = Flags.IS_EXPECT_FUNCTION.get(var2);
      Intrinsics.checkNotNullExpressionValue(var22, "IS_EXPECT_FUNCTION.get(flags)");
      var23.setExpect(var22);
      var23.setHasStableParameterNames(Flags.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES.get(var2) ^ true);
      Pair var14 = this.c
         .getComponents()
         .getContractDeserializer()
         .deserializeContractFromFunction(var1, var23, this.c.getTypeTable(), var25.getTypeDeserializer());
      if (var14 != null) {
         var23.putInUserDataMap((CallableDescriptor.UserDataKey)var14.getFirst(), var14.getSecond());
      }

      return var23;
   }

   public final PropertyDescriptor loadProperty(ProtoBuf.Property var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      int var2;
      if (var1.hasFlags()) {
         var2 = var1.getFlags();
      } else {
         var2 = this.loadOldFlags(var1.getOldFlags());
      }

      DeclarationDescriptor var10 = this.c.getContainingDeclaration();
      MessageLite var12 = var1;
      Annotations var14 = this.getAnnotations(var12, var2, AnnotatedCallableKind.PROPERTY);
      Modality var11 = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(var2));
      DescriptorVisibility var13 = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var2));
      Boolean var15 = Flags.IS_VAR.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_VAR.get(flags)");
      boolean var5 = var15;
      Name var50 = NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName());
      CallableMemberDescriptor.Kind var16 = ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, Flags.MEMBER_KIND.get(var2));
      Boolean var17 = Flags.IS_LATEINIT.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_LATEINIT.get(flags)");
      boolean var6 = var17;
      var17 = Flags.IS_CONST.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_CONST.get(flags)");
      boolean var9 = var17;
      var17 = Flags.IS_EXTERNAL_PROPERTY.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_EXTERNAL_PROPERTY.get(flags)");
      boolean var8 = var17;
      var17 = Flags.IS_DELEGATED.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_DELEGATED.get(flags)");
      boolean var7 = var17;
      var17 = Flags.IS_EXPECT_PROPERTY.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_EXPECT_PROPERTY.get(flags)");
      DeserializedPropertyDescriptor var47 = new DeserializedPropertyDescriptor(
         var10,
         null,
         var14,
         var11,
         var13,
         var5,
         var50,
         var16,
         var6,
         var9,
         var8,
         var7,
         var17,
         var1,
         this.c.getNameResolver(),
         this.c.getTypeTable(),
         this.c.getVersionRequirementTable(),
         this.c.getContainerSource()
      );
      DeserializationContext var42 = this.c;
      DeclarationDescriptor var48 = var47;
      List var25 = var1.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var25, "proto.typeParameterList");
      DeserializationContext var49 = DeserializationContext.childContext$default(var42, var48, var25, null, null, null, null, 60, null);
      Boolean var26 = Flags.HAS_GETTER.get(var2);
      Intrinsics.checkNotNullExpressionValue(var26, "HAS_GETTER.get(flags)");
      var5 = var26;
      Annotations var27;
      if (var5 && ProtoTypeTableUtilKt.hasReceiver(var1)) {
         var27 = this.getReceiverParameterAnnotations(var12, AnnotatedCallableKind.PROPERTY_GETTER);
      } else {
         var27 = Annotations.Companion.getEMPTY();
      }

      label52: {
         var51 = var49.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(var1, this.c.getTypeTable()));
         var53 = var49.getTypeDeserializer().getOwnTypeParameters();
         var43 = this.getDispatchReceiverParameter();
         ProtoBuf.Type var58 = ProtoTypeTableUtilKt.receiverType(var1, this.c.getTypeTable());
         if (var58 != null) {
            KotlinType var59 = var49.getTypeDeserializer().type(var58);
            if (var59 != null) {
               var10 = DescriptorFactory.createExtensionReceiverParameterForCallable(var47, var59, var27);
               break label52;
            }
         }

         var10 = null;
      }

      var47.setType(var51, var53, var43, var10);
      Boolean var29 = Flags.HAS_ANNOTATIONS.get(var2);
      Intrinsics.checkNotNullExpressionValue(var29, "HAS_ANNOTATIONS.get(flags)");
      int var3 = Flags.getAccessorFlags(var29, Flags.VISIBILITY.get(var2), Flags.MODALITY.get(var2), false, false, false);
      PropertyGetterDescriptorImpl var44;
      if (var5) {
         int var4;
         if (var1.hasGetterFlags()) {
            var4 = var1.getGetterFlags();
         } else {
            var4 = var3;
         }

         Boolean var30 = Flags.IS_NOT_DEFAULT.get(var4);
         Intrinsics.checkNotNullExpressionValue(var30, "IS_NOT_DEFAULT.get(getterFlags)");
         var7 = var30;
         Boolean var31 = Flags.IS_EXTERNAL_ACCESSOR.get(var4);
         Intrinsics.checkNotNullExpressionValue(var31, "IS_EXTERNAL_ACCESSOR.get(getterFlags)");
         var5 = var31;
         Boolean var32 = Flags.IS_INLINE_ACCESSOR.get(var4);
         Intrinsics.checkNotNullExpressionValue(var32, "IS_INLINE_ACCESSOR.get(getterFlags)");
         var6 = var32;
         Annotations var33 = this.getAnnotations(var12, var4, AnnotatedCallableKind.PROPERTY_GETTER);
         PropertyGetterDescriptorImpl var34;
         if (var7) {
            var34 = new PropertyGetterDescriptorImpl(
               var47,
               var33,
               ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(var4)),
               ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var4)),
               var7 ^ true,
               var5,
               var6,
               var47.getKind(),
               null,
               SourceElement.NO_SOURCE
            );
         } else {
            var34 = DescriptorFactory.createDefaultGetter(var47, var33);
            Intrinsics.checkNotNullExpressionValue(var34, "{\n                DescriptorFactory.createDefaultGetter(property, annotations)\n            }");
         }

         var34.initialize(var47.getReturnType());
         var44 = var34;
      } else {
         var44 = (PropertyGetterDescriptorImpl)null;
      }

      Boolean var35 = Flags.HAS_SETTER.get(var2);
      Intrinsics.checkNotNullExpressionValue(var35, "HAS_SETTER.get(flags)");
      PropertySetterDescriptorImpl var40;
      if (var35) {
         if (var1.hasSetterFlags()) {
            var3 = var1.getSetterFlags();
         }

         Boolean var36 = Flags.IS_NOT_DEFAULT.get(var3);
         Intrinsics.checkNotNullExpressionValue(var36, "IS_NOT_DEFAULT.get(setterFlags)");
         var6 = var36;
         Boolean var37 = Flags.IS_EXTERNAL_ACCESSOR.get(var3);
         Intrinsics.checkNotNullExpressionValue(var37, "IS_EXTERNAL_ACCESSOR.get(setterFlags)");
         var7 = var37;
         Boolean var38 = Flags.IS_INLINE_ACCESSOR.get(var3);
         Intrinsics.checkNotNullExpressionValue(var38, "IS_INLINE_ACCESSOR.get(setterFlags)");
         var5 = var38;
         Annotations var39 = this.getAnnotations(var12, var3, AnnotatedCallableKind.PROPERTY_SETTER);
         if (var6) {
            var40 = new PropertySetterDescriptorImpl(
               var47,
               var39,
               ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(var3)),
               ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var3)),
               var6 ^ true,
               var7,
               var5,
               var47.getKind(),
               null,
               SourceElement.NO_SOURCE
            );
            var40.initialize(
               CollectionsKt.single(
                  DeserializationContext.childContext$default(var49, var40, CollectionsKt.emptyList(), null, null, null, null, 60, null)
                     .getMemberDeserializer()
                     .valueParameters(CollectionsKt.listOf(var1.getSetterValueParameter()), var12, AnnotatedCallableKind.PROPERTY_SETTER)
               )
            );
         } else {
            var40 = DescriptorFactory.createDefaultSetter(var47, var39, Annotations.Companion.getEMPTY());
            Intrinsics.checkNotNullExpressionValue(
               var40,
               "{\n                DescriptorFactory.createDefaultSetter(\n                    property, annotations,\n                    Annotations.EMPTY /* Otherwise the setter is not default, see DescriptorResolver.resolvePropertySetterDescriptor */\n                )\n            }"
            );
         }
      } else {
         var40 = (PropertySetterDescriptorImpl)null;
      }

      Boolean var45 = Flags.HAS_CONSTANT.get(var2);
      Intrinsics.checkNotNullExpressionValue(var45, "HAS_CONSTANT.get(flags)");
      if (var45) {
         var47.setCompileTimeInitializer(
            this.c.getStorageManager().createNullableLazyValue((Function0<? extends ConstantValue<?>>)(new Function0<ConstantValue<?>>(this, var1, var47) {
               final DeserializedPropertyDescriptor $property;
               final ProtoBuf.Property $proto;
               final MemberDeserializer this$0;

               {
                  this.this$0 = var1;
                  this.$proto = var2;
                  this.$property = var3;
               }

               public final ConstantValue<?> invoke() {
                  MemberDeserializer var1 = this.this$0;
                  ProtoContainer var5 = var1.asProtoContainer(var1.c.getContainingDeclaration());
                  Intrinsics.checkNotNull(var5);
                  AnnotationAndConstantLoader var2 = this.this$0.c.getComponents().getAnnotationAndConstantLoader();
                  ProtoBuf.Property var3 = this.$proto;
                  KotlinType var4 = this.$property.getReturnType();
                  Intrinsics.checkNotNullExpressionValue(var4, "property.returnType");
                  return (ConstantValue<?>)var2.loadPropertyConstant(var5, var3, var4);
               }
            }))
         );
      }

      PropertySetterDescriptor var46 = var40;
      Annotations var52 = this.getPropertyFieldAnnotations(var1, false);
      PropertyDescriptor var41 = var47;
      var47.initialize(
         var44,
         var46,
         new FieldDescriptorImpl(var52, var41),
         new FieldDescriptorImpl(this.getPropertyFieldAnnotations(var1, true), var41),
         this.checkExperimentalCoroutine(var47, var49.getTypeDeserializer())
      );
      return var41;
   }

   public final TypeAliasDescriptor loadTypeAlias(ProtoBuf.TypeAlias var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Annotations.Companion var2 = Annotations.Companion;
      List var3 = var1.getAnnotationList();
      Intrinsics.checkNotNullExpressionValue(var3, "proto.annotationList");
      Iterable var4 = var3;
      Collection var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));

      for (ProtoBuf.Annotation var13 : var4) {
         AnnotationDeserializer var6 = this.annotationDeserializer;
         Intrinsics.checkNotNullExpressionValue(var13, "it");
         var9.add(var6.deserializeAnnotation(var13, this.c.getNameResolver()));
      }

      Annotations var10 = var2.create((List<? extends AnnotationDescriptor>)var9);
      DescriptorVisibility var7 = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var1.getFlags()));
      DeserializedTypeAliasDescriptor var8 = new DeserializedTypeAliasDescriptor(
         this.c.getStorageManager(),
         this.c.getContainingDeclaration(),
         var10,
         NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName()),
         var7,
         var1,
         this.c.getNameResolver(),
         this.c.getTypeTable(),
         this.c.getVersionRequirementTable(),
         this.c.getContainerSource()
      );
      DeserializationContext var11 = this.c;
      DeclarationDescriptor var14 = var8;
      List var15 = var1.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var15, "proto.typeParameterList");
      DeserializationContext var12 = DeserializationContext.childContext$default(var11, var14, var15, null, null, null, null, 60, null);
      var8.initialize(
         var12.getTypeDeserializer().getOwnTypeParameters(),
         var12.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.underlyingType(var1, this.c.getTypeTable()), false),
         var12.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.expandedType(var1, this.c.getTypeTable()), false),
         this.checkExperimentalCoroutine(var8, var12.getTypeDeserializer())
      );
      return var8;
   }
}
