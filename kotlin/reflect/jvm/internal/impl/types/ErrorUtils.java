package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorSimpleFunctionDescriptorImpl;

public class ErrorUtils {
   private static final ErrorUtils.ErrorClassDescriptor ERROR_CLASS = new ErrorUtils.ErrorClassDescriptor(Name.special("<ERROR CLASS>"));
   private static final ModuleDescriptor ERROR_MODULE = new ModuleDescriptor() {
      @Override
      public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         return null;
      }

      @Override
      public Annotations getAnnotations() {
         Annotations var1 = Annotations.Companion.getEMPTY();
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      @Override
      public KotlinBuiltIns getBuiltIns() {
         DefaultBuiltIns var1 = DefaultBuiltIns.getInstance();
         if (var1 == null) {
            $$$reportNull$$$0(14);
         }

         return var1;
      }

      @Override
      public <T> T getCapability(ModuleCapability<T> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         return null;
      }

      @Override
      public DeclarationDescriptor getContainingDeclaration() {
         return null;
      }

      @Override
      public List<ModuleDescriptor> getExpectedByModules() {
         List var1 = CollectionsKt.emptyList();
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         return var1;
      }

      @Override
      public Name getName() {
         Name var1 = Name.special("<ERROR MODULE>");
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      @Override
      public DeclarationDescriptor getOriginal() {
         return this;
      }

      @Override
      public PackageViewDescriptor getPackage(FqName var1) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         throw new IllegalStateException("Should not be called!");
      }

      @Override
      public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         List var3 = CollectionsKt.emptyList();
         if (var3 == null) {
            $$$reportNull$$$0(4);
         }

         return var3;
      }

      @Override
      public boolean shouldSeeInternalsOf(ModuleDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         return false;
      }
   };
   private static final PropertyDescriptor ERROR_PROPERTY;
   private static final Set<PropertyDescriptor> ERROR_PROPERTY_GROUP;
   private static final KotlinType ERROR_PROPERTY_TYPE = createErrorType("<ERROR PROPERTY TYPE>");
   public static final SimpleType ERROR_TYPE_FOR_LOOP_IN_SUPERTYPES = createErrorType("<LOOP IN SUPERTYPES>");

   static {
      PropertyDescriptorImpl var0 = createErrorProperty();
      ERROR_PROPERTY = var0;
      ERROR_PROPERTY_GROUP = Collections.singleton(var0);
   }

   public static ClassDescriptor createErrorClass(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      StringBuilder var1 = new StringBuilder();
      var1.append("<ERROR CLASS: ");
      var1.append(var0);
      var1.append(">");
      return new ErrorUtils.ErrorClassDescriptor(Name.special(var1.toString()));
   }

   private static SimpleFunctionDescriptor createErrorFunction(ErrorUtils.ErrorScope var0) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      ErrorSimpleFunctionDescriptorImpl var1 = new ErrorSimpleFunctionDescriptorImpl(ERROR_CLASS, var0);
      var1.initialize(
         null,
         null,
         Collections.emptyList(),
         Collections.emptyList(),
         createErrorType("<ERROR FUNCTION RETURN TYPE>"),
         Modality.OPEN,
         DescriptorVisibilities.PUBLIC
      );
      return var1;
   }

   private static PropertyDescriptorImpl createErrorProperty() {
      PropertyDescriptorImpl var0 = PropertyDescriptorImpl.create(
         ERROR_CLASS,
         Annotations.Companion.getEMPTY(),
         Modality.OPEN,
         DescriptorVisibilities.PUBLIC,
         true,
         Name.special("<ERROR PROPERTY>"),
         CallableMemberDescriptor.Kind.DECLARATION,
         SourceElement.NO_SOURCE,
         false,
         false,
         false,
         false,
         false,
         false
      );
      var0.setType(ERROR_PROPERTY_TYPE, Collections.emptyList(), null, null);
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      return var0;
   }

   public static MemberScope createErrorScope(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return createErrorScope(var0, false);
   }

   public static MemberScope createErrorScope(String var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      return (MemberScope)(var1 ? new ErrorUtils.ThrowingScope(var0) : new ErrorUtils.ErrorScope(var0));
   }

   public static SimpleType createErrorType(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      return createErrorTypeWithArguments(var0, Collections.emptyList());
   }

   public static TypeConstructor createErrorTypeConstructor(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      StringBuilder var1 = new StringBuilder();
      var1.append("[ERROR : ");
      var1.append(var0);
      var1.append("]");
      return createErrorTypeConstructorWithCustomDebugName(var1.toString(), ERROR_CLASS);
   }

   public static TypeConstructor createErrorTypeConstructorWithCustomDebugName(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(16);
      }

      return createErrorTypeConstructorWithCustomDebugName(var0, ERROR_CLASS);
   }

   private static TypeConstructor createErrorTypeConstructorWithCustomDebugName(String var0, ErrorUtils.ErrorClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return new TypeConstructor(var1, var0) {
         final String val$debugName;
         final ErrorUtils.ErrorClassDescriptor val$errorClass;

         {
            this.val$errorClass = var1;
            this.val$debugName = var2;
         }

         @Override
         public KotlinBuiltIns getBuiltIns() {
            DefaultBuiltIns var1 = DefaultBuiltIns.getInstance();
            if (var1 == null) {
               $$$reportNull$$$0(2);
            }

            return var1;
         }

         @Override
         public ClassifierDescriptor getDeclarationDescriptor() {
            return this.val$errorClass;
         }

         @Override
         public List<TypeParameterDescriptor> getParameters() {
            List var1 = CollectionsKt.emptyList();
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            return var1;
         }

         @Override
         public Collection<KotlinType> getSupertypes() {
            List var1 = CollectionsKt.emptyList();
            if (var1 == null) {
               $$$reportNull$$$0(1);
            }

            return var1;
         }

         @Override
         public boolean isDenotable() {
            return false;
         }

         @Override
         public TypeConstructor refine(KotlinTypeRefiner var1) {
            if (var1 == null) {
               $$$reportNull$$$0(3);
            }

            return this;
         }

         @Override
         public String toString() {
            return this.val$debugName;
         }
      };
   }

   public static SimpleType createErrorTypeWithArguments(String var0, List<TypeProjection> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return new ErrorType(createErrorTypeConstructor(var0), createErrorScope(var0), var1, false);
   }

   public static SimpleType createErrorTypeWithCustomConstructor(String var0, TypeConstructor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return new ErrorType(var1, createErrorScope(var0));
   }

   public static SimpleType createErrorTypeWithCustomDebugName(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(8);
      }

      return createErrorTypeWithCustomConstructor(var0, createErrorTypeConstructorWithCustomDebugName(var0));
   }

   public static ModuleDescriptor getErrorModule() {
      ModuleDescriptor var0 = ERROR_MODULE;
      if (var0 == null) {
         $$$reportNull$$$0(19);
      }

      return var0;
   }

   public static boolean isError(DeclarationDescriptor var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         if (isErrorClass(var0) || isErrorClass(var0.getContainingDeclaration()) || var0 == ERROR_MODULE) {
            var1 = true;
         }

         return var1;
      }
   }

   private static boolean isErrorClass(DeclarationDescriptor var0) {
      return var0 instanceof ErrorUtils.ErrorClassDescriptor;
   }

   public static boolean isUninferredParameter(KotlinType var0) {
      boolean var1;
      if (var0 != null && var0.getConstructor() instanceof ErrorUtils.UninferredParameterTypeConstructor) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static class ErrorClassDescriptor extends ClassDescriptorImpl {
      public ErrorClassDescriptor(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super(
            ErrorUtils.getErrorModule(),
            var1,
            Modality.OPEN,
            ClassKind.CLASS,
            Collections.emptyList(),
            SourceElement.NO_SOURCE,
            false,
            LockBasedStorageManager.NO_LOCKS
         );
         ClassConstructorDescriptorImpl var2 = ClassConstructorDescriptorImpl.create(this, Annotations.Companion.getEMPTY(), true, SourceElement.NO_SOURCE);
         var2.initialize(Collections.emptyList(), DescriptorVisibilities.INTERNAL);
         MemberScope var3 = ErrorUtils.createErrorScope(this.getName().asString());
         var2.setReturnType(new ErrorType(ErrorUtils.createErrorTypeConstructorWithCustomDebugName("<ERROR>", this), var3));
         this.initialize(var3, Collections.singleton(var2), var2);
      }

      @Override
      public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         if (var2 == null) {
            $$$reportNull$$$0(7);
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("Error scope for class ");
         var4.append(this.getName());
         var4.append(" with arguments: ");
         var4.append(var1);
         MemberScope var3 = ErrorUtils.createErrorScope(var4.toString());
         if (var3 == null) {
            $$$reportNull$$$0(8);
         }

         return var3;
      }

      @Override
      public ClassDescriptor substitute(TypeSubstitutor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return this;
      }

      @Override
      public String toString() {
         return this.getName().asString();
      }
   }

   public static class ErrorScope implements MemberScope {
      private final String debugMessage;

      private ErrorScope(String var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.debugMessage = var1;
      }

      @Override
      public Set<Name> getClassifierNames() {
         Set var1 = Collections.emptySet();
         if (var1 == null) {
            $$$reportNull$$$0(13);
         }

         return var1;
      }

      @Override
      public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return ErrorUtils.createErrorClass(var1.asString());
      }

      @Override
      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(16);
         }

         if (var2 == null) {
            $$$reportNull$$$0(17);
         }

         List var3 = Collections.emptyList();
         if (var3 == null) {
            $$$reportNull$$$0(18);
         }

         return var3;
      }

      public Set<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         if (var2 == null) {
            $$$reportNull$$$0(9);
         }

         Set var3 = Collections.singleton(ErrorUtils.createErrorFunction(this));
         if (var3 == null) {
            $$$reportNull$$$0(10);
         }

         return var3;
      }

      public Set<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         Set var3 = ErrorUtils.ERROR_PROPERTY_GROUP;
         if (var3 == null) {
            $$$reportNull$$$0(7);
         }

         return var3;
      }

      @Override
      public Set<Name> getFunctionNames() {
         Set var1 = Collections.emptySet();
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         return var1;
      }

      @Override
      public Set<Name> getVariableNames() {
         Set var1 = Collections.emptySet();
         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         return var1;
      }

      @Override
      public void recordLookup(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(14);
         }

         if (var2 == null) {
            $$$reportNull$$$0(15);
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ErrorScope{");
         var1.append(this.debugMessage);
         var1.append('}');
         return var1.toString();
      }
   }

   private static class ThrowingScope implements MemberScope {
      private final String debugMessage;

      private ThrowingScope(String var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.debugMessage = var1;
      }

      @Override
      public Set<Name> getClassifierNames() {
         throw new IllegalStateException();
      }

      @Override
      public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         StringBuilder var3 = new StringBuilder();
         var3.append(this.debugMessage);
         var3.append(", required name: ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString());
      }

      @Override
      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         if (var2 == null) {
            $$$reportNull$$$0(10);
         }

         throw new IllegalStateException(this.debugMessage);
      }

      @Override
      public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         if (var2 == null) {
            $$$reportNull$$$0(8);
         }

         StringBuilder var3 = new StringBuilder();
         var3.append(this.debugMessage);
         var3.append(", required name: ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString());
      }

      @Override
      public Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         StringBuilder var3 = new StringBuilder();
         var3.append(this.debugMessage);
         var3.append(", required name: ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString());
      }

      @Override
      public Set<Name> getFunctionNames() {
         throw new IllegalStateException();
      }

      @Override
      public Set<Name> getVariableNames() {
         throw new IllegalStateException();
      }

      @Override
      public void recordLookup(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         if (var2 == null) {
            $$$reportNull$$$0(12);
         }

         throw new IllegalStateException();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ThrowingScope{");
         var1.append(this.debugMessage);
         var1.append('}');
         return var1.toString();
      }
   }

   public static class UninferredParameterTypeConstructor implements TypeConstructor {
      private final TypeConstructor errorTypeConstructor;
      private final TypeParameterDescriptor typeParameterDescriptor;

      @Override
      public KotlinBuiltIns getBuiltIns() {
         KotlinBuiltIns var1 = DescriptorUtilsKt.getBuiltIns(this.typeParameterDescriptor);
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      @Override
      public ClassifierDescriptor getDeclarationDescriptor() {
         return this.errorTypeConstructor.getDeclarationDescriptor();
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         List var1 = this.errorTypeConstructor.getParameters();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      }

      @Override
      public Collection<KotlinType> getSupertypes() {
         Collection var1 = this.errorTypeConstructor.getSupertypes();
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }

      public TypeParameterDescriptor getTypeParameterDescriptor() {
         TypeParameterDescriptor var1 = this.typeParameterDescriptor;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      @Override
      public boolean isDenotable() {
         return this.errorTypeConstructor.isDenotable();
      }

      @Override
      public TypeConstructor refine(KotlinTypeRefiner var1) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return this;
      }
   }
}
