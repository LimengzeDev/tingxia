package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(TypeAliasConstructorDescriptorImpl.class),
            "withDispatchReceiver",
            "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"
         )
      )
   };
   public static final TypeAliasConstructorDescriptorImpl.Companion Companion = new TypeAliasConstructorDescriptorImpl.Companion(null);
   private final StorageManager storageManager;
   private final TypeAliasDescriptor typeAliasDescriptor;
   private ClassConstructorDescriptor underlyingConstructorDescriptor;
   private final NullableLazyValue withDispatchReceiver$delegate;

   private TypeAliasConstructorDescriptorImpl(
      StorageManager var1,
      TypeAliasDescriptor var2,
      ClassConstructorDescriptor var3,
      TypeAliasConstructorDescriptor var4,
      Annotations var5,
      CallableMemberDescriptor.Kind var6,
      SourceElement var7
   ) {
      super(var2, var4, var5, Name.special("<init>"), var6, var7);
      this.storageManager = var1;
      this.typeAliasDescriptor = var2;
      this.setActual(this.getTypeAliasDescriptor().isActual());
      this.withDispatchReceiver$delegate = var1.createNullableLazyValue(
         (Function0)(
            new Function0<TypeAliasConstructorDescriptorImpl>(this, var3) {
               final ClassConstructorDescriptor $underlyingConstructorDescriptor;
               final TypeAliasConstructorDescriptorImpl this$0;

               {
                  this.this$0 = var1;
                  this.$underlyingConstructorDescriptor = var2;
               }

               public final TypeAliasConstructorDescriptorImpl invoke() {
                  StorageManager var3 = this.this$0.getStorageManager();
                  TypeAliasDescriptor var4 = this.this$0.getTypeAliasDescriptor();
                  ClassConstructorDescriptor var1 = this.$underlyingConstructorDescriptor;
                  TypeAliasConstructorDescriptor var2 = this.this$0;
                  Annotations var5 = var1.getAnnotations();
                  CallableMemberDescriptor.Kind var6 = this.$underlyingConstructorDescriptor.getKind();
                  Intrinsics.checkNotNullExpressionValue(var6, "underlyingConstructorDescriptor.kind");
                  SourceElement var7 = this.this$0.getTypeAliasDescriptor().getSource();
                  Intrinsics.checkNotNullExpressionValue(var7, "typeAliasDescriptor.source");
                  TypeAliasConstructorDescriptorImpl var10 = new TypeAliasConstructorDescriptorImpl(var3, var4, var1, var2, var5, var6, var7, null);
                  TypeAliasConstructorDescriptorImpl var11 = this.this$0;
                  ClassConstructorDescriptor var12 = this.$underlyingConstructorDescriptor;
                  TypeSubstitutor var8 = TypeAliasConstructorDescriptorImpl.Companion.getTypeSubstitutorForUnderlyingClass(var11.getTypeAliasDescriptor());
                  if (var8 == null) {
                     return null;
                  } else {
                     ReceiverParameterDescriptor var13 = var12.getDispatchReceiverParameter();
                     ReceiverParameterDescriptor var9;
                     if (var13 == null) {
                        var9 = null;
                     } else {
                        var9 = var13.substitute(var8);
                     }

                     var10.initialize(
                        null,
                        var9,
                        var11.getTypeAliasDescriptor().getDeclaredTypeParameters(),
                        var11.getValueParameters(),
                        var11.getReturnType(),
                        Modality.FINAL,
                        var11.getTypeAliasDescriptor().getVisibility()
                     );
                     return var10;
                  }
               }
            }
         )
      );
      this.underlyingConstructorDescriptor = var3;
   }

   public TypeAliasConstructorDescriptor copy(
      DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5
   ) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "modality");
      Intrinsics.checkNotNullParameter(var3, "visibility");
      Intrinsics.checkNotNullParameter(var4, "kind");
      FunctionDescriptor var6 = this.newCopyBuilder().setOwner(var1).setModality(var2).setVisibility(var3).setKind(var4).setCopyOverrides(var5).build();
      Objects.requireNonNull(var6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
      return (TypeAliasConstructorDescriptor)var6;
   }

   protected TypeAliasConstructorDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      if (var3 != CallableMemberDescriptor.Kind.DECLARATION) {
         CallableMemberDescriptor.Kind var7 = CallableMemberDescriptor.Kind.SYNTHESIZED;
      }

      return new TypeAliasConstructorDescriptorImpl(
         this.storageManager,
         this.getTypeAliasDescriptor(),
         this.getUnderlyingConstructorDescriptor(),
         this,
         var5,
         CallableMemberDescriptor.Kind.DECLARATION,
         var6
      );
   }

   @Override
   public ClassDescriptor getConstructedClass() {
      ClassDescriptor var1 = this.getUnderlyingConstructorDescriptor().getConstructedClass();
      Intrinsics.checkNotNullExpressionValue(var1, "underlyingConstructorDescriptor.constructedClass");
      return var1;
   }

   public TypeAliasDescriptor getContainingDeclaration() {
      return this.getTypeAliasDescriptor();
   }

   public TypeAliasConstructorDescriptor getOriginal() {
      return (TypeAliasConstructorDescriptor)super.getOriginal();
   }

   @Override
   public KotlinType getReturnType() {
      KotlinType var1 = super.getReturnType();
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public final StorageManager getStorageManager() {
      return this.storageManager;
   }

   public TypeAliasDescriptor getTypeAliasDescriptor() {
      return this.typeAliasDescriptor;
   }

   @Override
   public ClassConstructorDescriptor getUnderlyingConstructorDescriptor() {
      return this.underlyingConstructorDescriptor;
   }

   @Override
   public boolean isPrimary() {
      return this.getUnderlyingConstructorDescriptor().isPrimary();
   }

   public TypeAliasConstructorDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      FunctionDescriptor var3 = super.substitute(var1);
      Objects.requireNonNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
      TypeAliasConstructorDescriptorImpl var4 = (TypeAliasConstructorDescriptorImpl)var3;
      TypeSubstitutor var2 = TypeSubstitutor.create(var4.getReturnType());
      Intrinsics.checkNotNullExpressionValue(var2, "create(substitutedTypeAliasConstructor.returnType)");
      ClassConstructorDescriptor var5 = this.getUnderlyingConstructorDescriptor().getOriginal().substitute(var2);
      if (var5 == null) {
         return null;
      } else {
         var4.underlyingConstructorDescriptor = var5;
         return var4;
      }
   }

   public static final class Companion {
      private Companion() {
      }

      private final TypeSubstitutor getTypeSubstitutorForUnderlyingClass(TypeAliasDescriptor var1) {
         return var1.getClassDescriptor() == null ? null : TypeSubstitutor.create(var1.getExpandedType());
      }

      public final TypeAliasConstructorDescriptor createIfAvailable(StorageManager var1, TypeAliasDescriptor var2, ClassConstructorDescriptor var3) {
         Intrinsics.checkNotNullParameter(var1, "storageManager");
         Intrinsics.checkNotNullParameter(var2, "typeAliasDescriptor");
         Intrinsics.checkNotNullParameter(var3, "constructor");
         TypeSubstitutor var5 = this.getTypeSubstitutorForUnderlyingClass(var2);
         Object var4 = null;
         if (var5 == null) {
            return null;
         } else {
            ClassConstructorDescriptor var8 = var3.substitute(var5);
            if (var8 == null) {
               return null;
            } else {
               Annotations var9 = var3.getAnnotations();
               CallableMemberDescriptor.Kind var6 = var3.getKind();
               Intrinsics.checkNotNullExpressionValue(var6, "constructor.kind");
               SourceElement var7 = var2.getSource();
               Intrinsics.checkNotNullExpressionValue(var7, "typeAliasDescriptor.source");
               TypeAliasConstructorDescriptorImpl var14 = new TypeAliasConstructorDescriptorImpl(var1, var2, var8, null, var9, var6, var7, null);
               List var13 = FunctionDescriptorImpl.getSubstitutedValueParameters(var14, var3.getValueParameters(), var5);
               if (var13 == null) {
                  return null;
               } else {
                  SimpleType var10 = FlexibleTypesKt.lowerIfFlexible(var8.getReturnType().unwrap());
                  SimpleType var15 = var2.getDefaultType();
                  Intrinsics.checkNotNullExpressionValue(var15, "typeAliasDescriptor.defaultType");
                  SimpleType var16 = SpecialTypesKt.withAbbreviation(var10, var15);
                  ReceiverParameterDescriptor var11 = var3.getDispatchReceiverParameter();
                  ReceiverParameterDescriptor var12;
                  if (var11 == null) {
                     var12 = (ReceiverParameterDescriptor)var4;
                  } else {
                     var12 = DescriptorFactory.createExtensionReceiverParameterForCallable(
                        var14, var5.safeSubstitute(var11.getType(), Variance.INVARIANT), Annotations.Companion.getEMPTY()
                     );
                  }

                  var14.initialize(var12, null, var2.getDeclaredTypeParameters(), var13, var16, Modality.FINAL, var2.getVisibility());
                  return var14;
               }
            }
         }
      }
   }
}
