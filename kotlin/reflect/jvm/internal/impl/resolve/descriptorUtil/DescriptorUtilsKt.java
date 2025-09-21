package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.Collection;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public final class DescriptorUtilsKt {
   private static final Name RETENTION_PARAMETER_NAME;

   static {
      Name var0 = Name.identifier("value");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"value\")");
      RETENTION_PARAMETER_NAME = var0;
   }

   public static final boolean declaresOrInheritsDefaultValue(ValueParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Boolean var1 = DFS.ifAny(CollectionsKt.listOf(var0), <unrepresentable>.INSTANCE, <unrepresentable>.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(
         var1,
         "ifAny(\n        listOf(this),\n        { current -> current.overriddenDescriptors.map(ValueParameterDescriptor::getOriginal) },\n        ValueParameterDescriptor::declaresDefaultValue\n    )"
      );
      return var1;
   }

   public static final ConstantValue<?> firstArgument(AnnotationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return CollectionsKt.firstOrNull(var0.getAllValueArguments().values());
   }

   public static final CallableMemberDescriptor firstOverridden(
      CallableMemberDescriptor var0, boolean var1, Function1<? super CallableMemberDescriptor, Boolean> var2
   ) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "predicate");
      Ref.ObjectRef var3 = new Ref.ObjectRef();
      return DFS.dfs(CollectionsKt.listOf(var0), new DFS.Neighbors<CallableMemberDescriptor>(var1) {
         final boolean $useOriginal;

         {
            this.$useOriginal = var1;
         }

         public final Iterable<CallableMemberDescriptor> getNeighbors(CallableMemberDescriptor var1) {
            boolean var2 = this.$useOriginal;
            Object var4 = null;
            CallableMemberDescriptor var3 = var1;
            if (var2) {
               if (var1 == null) {
                  var3 = null;
               } else {
                  var3 = var1.getOriginal();
               }
            }

            Collection var5;
            if (var3 == null) {
               var5 = (Collection)var4;
            } else {
               var5 = var3.getOverriddenDescriptors();
            }

            Iterable var6;
            if (var5 == null) {
               var6 = CollectionsKt.emptyList();
            } else {
               var6 = var5;
            }

            return var6;
         }
      }, new DFS.AbstractNodeHandler<CallableMemberDescriptor, CallableMemberDescriptor>(var3, var2) {
         final Function1<CallableMemberDescriptor, Boolean> $predicate;
         final Ref.ObjectRef<CallableMemberDescriptor> $result;

         {
            this.$result = var1;
            this.$predicate = var2;
         }

         public void afterChildren(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            if (this.$result.element == null && this.$predicate.invoke(var1)) {
               this.$result.element = var1;
            }
         }

         public boolean beforeChildren(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            boolean var2;
            if (this.$result.element == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public CallableMemberDescriptor result() {
            return this.$result.element;
         }
      });
   }

   public static final FqName fqNameOrNull(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqNameUnsafe var3 = getFqNameUnsafe(var0);
      boolean var1 = var3.isSafe();
      Object var2 = null;
      if (!var1) {
         var3 = null;
      }

      FqName var4;
      if (var3 == null) {
         var4 = (FqName)var2;
      } else {
         var4 = var3.toSafe();
      }

      return var4;
   }

   public static final ClassDescriptor getAnnotationClass(AnnotationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var1 = var0.getType().getConstructor().getDeclarationDescriptor();
      ClassDescriptor var2;
      if (var1 instanceof ClassDescriptor) {
         var2 = (ClassDescriptor)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final KotlinBuiltIns getBuiltIns(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return getModule(var0).getBuiltIns();
   }

   public static final ClassId getClassId(ClassifierDescriptor var0) {
      Object var2 = null;
      ClassId var1;
      if (var0 == null) {
         var1 = (ClassId)var2;
      } else {
         DeclarationDescriptor var3 = var0.getContainingDeclaration();
         if (var3 == null) {
            var1 = (ClassId)var2;
         } else if (var3 instanceof PackageFragmentDescriptor) {
            var1 = new ClassId(((PackageFragmentDescriptor)var3).getFqName(), var0.getName());
         } else {
            var1 = (ClassId)var2;
            if (var3 instanceof ClassifierDescriptorWithTypeParameters) {
               var1 = getClassId((ClassifierDescriptor)var3);
               if (var1 == null) {
                  var1 = (ClassId)var2;
               } else {
                  var1 = var1.createNestedClassId(var0.getName());
               }
            }
         }
      }

      return var1;
   }

   public static final FqName getFqNameSafe(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqName var1 = DescriptorUtils.getFqNameSafe(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getFqNameSafe(this)");
      return var1;
   }

   public static final FqNameUnsafe getFqNameUnsafe(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqNameUnsafe var1 = DescriptorUtils.getFqName(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getFqName(this)");
      return var1;
   }

   public static final KotlinTypeRefiner getKotlinTypeRefiner(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      kotlin.reflect.jvm.internal.impl.types.checker.Ref var2 = var0.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
      KotlinTypeRefiner var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = (KotlinTypeRefiner)var2.getValue();
      }

      KotlinTypeRefiner var1 = var3;
      if (var3 == null) {
         var1 = KotlinTypeRefiner.Default.INSTANCE;
      }

      return var1;
   }

   public static final ModuleDescriptor getModule(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ModuleDescriptor var1 = DescriptorUtils.getContainingModule(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getContainingModule(this)");
      return var1;
   }

   public static final Sequence<DeclarationDescriptor> getParents(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.drop(getParentsWithSelf(var0), 1);
   }

   public static final Sequence<DeclarationDescriptor> getParentsWithSelf(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.generateSequence(var0, <unrepresentable>.INSTANCE);
   }

   public static final CallableMemberDescriptor getPropertyIfAccessor(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CallableMemberDescriptor var1 = var0;
      if (var0 instanceof PropertyAccessorDescriptor) {
         PropertyDescriptor var2 = ((PropertyAccessorDescriptor)var0).getCorrespondingProperty();
         Intrinsics.checkNotNullExpressionValue(var2, "correspondingProperty");
         var1 = var2;
      }

      return var1;
   }

   public static final ClassDescriptor getSuperClassNotAny(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      for (KotlinType var1 : var0.getDefaultType().getConstructor().getSupertypes()) {
         if (!KotlinBuiltIns.isAnyOrNullableAny(var1)) {
            ClassifierDescriptor var3 = var1.getConstructor().getDeclarationDescriptor();
            if (DescriptorUtils.isClassOrEnumClass(var3)) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               return (ClassDescriptor)var3;
            }
         }
      }

      return null;
   }

   public static final boolean isTypeRefinementEnabled(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      kotlin.reflect.jvm.internal.impl.types.checker.Ref var2 = var0.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
      KotlinTypeRefiner var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = (KotlinTypeRefiner)var2.getValue();
      }

      boolean var1;
      if (var3 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final ClassDescriptor resolveTopLevelClass(ModuleDescriptor var0, FqName var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "topLevelClassFqName");
      Intrinsics.checkNotNullParameter(var2, "location");
      var1.isRoot();
      FqName var3 = var1.parent();
      Intrinsics.checkNotNullExpressionValue(var3, "topLevelClassFqName.parent()");
      MemberScope var4 = var0.getPackage(var3).getMemberScope();
      Name var7 = var1.shortName();
      Intrinsics.checkNotNullExpressionValue(var7, "topLevelClassFqName.shortName()");
      ClassifierDescriptor var5 = var4.getContributedClassifier(var7, var2);
      ClassDescriptor var6;
      if (var5 instanceof ClassDescriptor) {
         var6 = (ClassDescriptor)var5;
      } else {
         var6 = null;
      }

      return var6;
   }
}
