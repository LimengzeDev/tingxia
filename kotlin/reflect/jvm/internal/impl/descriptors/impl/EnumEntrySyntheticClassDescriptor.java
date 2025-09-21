package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private final Annotations annotations;
   private final NotNullLazyValue<Set<Name>> enumMemberNames;
   private final MemberScope scope;
   private final TypeConstructor typeConstructor;

   private EnumEntrySyntheticClassDescriptor(
      StorageManager var1, ClassDescriptor var2, KotlinType var3, Name var4, NotNullLazyValue<Set<Name>> var5, Annotations var6, SourceElement var7
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      if (var5 == null) {
         $$$reportNull$$$0(10);
      }

      if (var6 == null) {
         $$$reportNull$$$0(11);
      }

      if (var7 == null) {
         $$$reportNull$$$0(12);
      }

      super(var1, var2, var4, var7, false);
      this.annotations = var6;
      this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), Collections.singleton(var3), var1);
      this.scope = new EnumEntrySyntheticClassDescriptor.EnumEntryScope(this, var1);
      this.enumMemberNames = var5;
   }

   public static EnumEntrySyntheticClassDescriptor create(
      StorageManager var0, ClassDescriptor var1, Name var2, NotNullLazyValue<Set<Name>> var3, Annotations var4, SourceElement var5
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      if (var4 == null) {
         $$$reportNull$$$0(4);
      }

      if (var5 == null) {
         $$$reportNull$$$0(5);
      }

      return new EnumEntrySyntheticClassDescriptor(var0, var1, var1.getDefaultType(), var2, var3, var4, var5);
   }

   @Override
   public Annotations getAnnotations() {
      Annotations var1 = this.annotations;
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   @Override
   public Collection<ClassConstructorDescriptor> getConstructors() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1;
   }

   @Override
   public ClassKind getKind() {
      ClassKind var1 = ClassKind.ENUM_ENTRY;
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = Modality.FINAL;
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public Collection<ClassDescriptor> getSealedSubclasses() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   @Override
   public MemberScope getStaticScope() {
      MemberScope.Empty var1 = MemberScope.Empty.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      MemberScope var2 = this.scope;
      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      return var2;
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   @Override
   public boolean isActual() {
      return false;
   }

   @Override
   public boolean isCompanionObject() {
      return false;
   }

   @Override
   public boolean isData() {
      return false;
   }

   @Override
   public boolean isExpect() {
      return false;
   }

   @Override
   public boolean isFun() {
      return false;
   }

   @Override
   public boolean isInline() {
      return false;
   }

   @Override
   public boolean isInner() {
      return false;
   }

   @Override
   public boolean isValue() {
      return false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("enum entry ");
      var1.append(this.getName());
      return var1.toString();
   }

   private class EnumEntryScope extends MemberScopeImpl {
      static final boolean $assertionsDisabled = false;
      private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
      private final MemoizedFunctionToNotNull<Name, Collection<? extends SimpleFunctionDescriptor>> functions;
      private final MemoizedFunctionToNotNull<Name, Collection<? extends PropertyDescriptor>> properties;
      final EnumEntrySyntheticClassDescriptor this$0;

      public EnumEntryScope(EnumEntrySyntheticClassDescriptor var1, StorageManager var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         this.this$0 = var1;
         super();
         this.functions = var2.createMemoizedFunction(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this, var1) {
            final EnumEntrySyntheticClassDescriptor.EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<? extends SimpleFunctionDescriptor> invoke(Name var1) {
               return this.this$1.computeFunctions(var1);
            }
         });
         this.properties = var2.createMemoizedFunction(new Function1<Name, Collection<? extends PropertyDescriptor>>(this, var1) {
            final EnumEntrySyntheticClassDescriptor.EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<? extends PropertyDescriptor> invoke(Name var1) {
               return this.this$1.computeProperties(var1);
            }
         });
         this.allDescriptors = var2.createLazyValue(new Function0<Collection<DeclarationDescriptor>>(this, var1) {
            final EnumEntrySyntheticClassDescriptor.EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<DeclarationDescriptor> invoke() {
               return this.this$1.computeAllDeclarations();
            }
         });
      }

      private Collection<DeclarationDescriptor> computeAllDeclarations() {
         HashSet var1 = new HashSet();

         for (Name var2 : this.this$0.enumMemberNames.invoke()) {
            var1.addAll(this.getContributedFunctions(var2, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            var1.addAll(this.getContributedVariables(var2, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
         }

         return var1;
      }

      private Collection<? extends SimpleFunctionDescriptor> computeFunctions(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         return this.resolveFakeOverrides(var1, this.getSupertypeScope().getContributedFunctions(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
      }

      private Collection<? extends PropertyDescriptor> computeProperties(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return this.resolveFakeOverrides(var1, this.getSupertypeScope().getContributedVariables(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
      }

      private MemberScope getSupertypeScope() {
         MemberScope var1 = this.this$0.getTypeConstructor().getSupertypes().iterator().next().getMemberScope();
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         return var1;
      }

      private <D extends CallableMemberDescriptor> Collection<? extends D> resolveFakeOverrides(Name var1, Collection<? extends D> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         if (var2 == null) {
            $$$reportNull$$$0(11);
         }

         LinkedHashSet var3 = new LinkedHashSet();
         OverridingUtil.DEFAULT
            .generateOverridesInFunctionGroup(var1, var2, Collections.emptySet(), this.this$0, new NonReportingOverrideStrategy(this, var3) {
               final EnumEntrySyntheticClassDescriptor.EnumEntryScope this$1;
               final Set val$result;

               {
                  this.this$1 = var1;
                  this.val$result = var2;
               }

               @Override
               public void addFakeOverride(CallableMemberDescriptor var1) {
                  if (var1 == null) {
                     $$$reportNull$$$0(0);
                  }

                  OverridingUtil.resolveUnknownVisibilityForMember(var1, null);
                  this.val$result.add(var1);
               }

               @Override
               protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
                  if (var1 == null) {
                     $$$reportNull$$$0(1);
                  }

                  if (var2 == null) {
                     $$$reportNull$$$0(2);
                  }
               }
            });
         return var3;
      }

      @Override
      public Set<Name> getClassifierNames() {
         Set var1 = Collections.emptySet();
         if (var1 == null) {
            $$$reportNull$$$0(18);
         }

         return var1;
      }

      @Override
      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(13);
         }

         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         Collection var3 = this.allDescriptors.invoke();
         if (var3 == null) {
            $$$reportNull$$$0(15);
         }

         return var3;
      }

      @Override
      public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         Collection var3 = this.functions.invoke(var1);
         if (var3 == null) {
            $$$reportNull$$$0(7);
         }

         return var3;
      }

      @Override
      public Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         Collection var3 = this.properties.invoke(var1);
         if (var3 == null) {
            $$$reportNull$$$0(3);
         }

         return var3;
      }

      @Override
      public Set<Name> getFunctionNames() {
         Set var1 = this.this$0.enumMemberNames.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(17);
         }

         return var1;
      }

      @Override
      public Set<Name> getVariableNames() {
         Set var1 = this.this$0.enumMemberNames.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(19);
         }

         return var1;
      }
   }
}
