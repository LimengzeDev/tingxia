package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {
   public static final ValueParameterDescriptorImpl.Companion Companion = new ValueParameterDescriptorImpl.Companion(null);
   private final boolean declaresDefaultValue;
   private final int index;
   private final boolean isCrossinline;
   private final boolean isNoinline;
   private final ValueParameterDescriptor original;
   private final KotlinType varargElementType;

   public ValueParameterDescriptorImpl(
      CallableDescriptor var1,
      ValueParameterDescriptor var2,
      int var3,
      Annotations var4,
      Name var5,
      KotlinType var6,
      boolean var7,
      boolean var8,
      boolean var9,
      KotlinType var10,
      SourceElement var11
   ) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var4, "annotations");
      Intrinsics.checkNotNullParameter(var5, "name");
      Intrinsics.checkNotNullParameter(var6, "outType");
      Intrinsics.checkNotNullParameter(var11, "source");
      super(var1, var4, var5, var6, var11);
      this.index = var3;
      this.declaresDefaultValue = var7;
      this.isCrossinline = var8;
      this.isNoinline = var9;
      this.varargElementType = var10;
      ValueParameterDescriptor var12;
      if (var2 == null) {
         var12 = this;
      } else {
         var12 = var2;
      }

      this.original = var12;
   }

   @JvmStatic
   public static final ValueParameterDescriptorImpl createWithDestructuringDeclarations(
      CallableDescriptor var0,
      ValueParameterDescriptor var1,
      int var2,
      Annotations var3,
      Name var4,
      KotlinType var5,
      boolean var6,
      boolean var7,
      boolean var8,
      KotlinType var9,
      SourceElement var10,
      Function0<? extends List<? extends VariableDescriptor>> var11
   ) {
      return Companion.createWithDestructuringDeclarations(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return (R)var1.visitValueParameterDescriptor(this, var2);
   }

   @Override
   public ValueParameterDescriptor copy(CallableDescriptor var1, Name var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "newName");
      Annotations var9 = this.getAnnotations();
      Intrinsics.checkNotNullExpressionValue(var9, "annotations");
      KotlinType var7 = this.getType();
      Intrinsics.checkNotNullExpressionValue(var7, "type");
      boolean var4 = this.declaresDefaultValue();
      boolean var6 = this.isCrossinline();
      boolean var5 = this.isNoinline();
      KotlinType var10 = this.getVarargElementType();
      SourceElement var8 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var8, "NO_SOURCE");
      return new ValueParameterDescriptorImpl(var1, null, var3, var9, var2, var7, var4, var6, var5, var10, var8);
   }

   @Override
   public boolean declaresDefaultValue() {
      boolean var1;
      if (this.declaresDefaultValue && ((CallableMemberDescriptor)this.getContainingDeclaration()).getKind().isReal()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Void getCompileTimeInitializer() {
      return null;
   }

   @Override
   public CallableDescriptor getContainingDeclaration() {
      return (CallableDescriptor)super.getContainingDeclaration();
   }

   @Override
   public int getIndex() {
      return this.index;
   }

   @Override
   public ValueParameterDescriptor getOriginal() {
      ValueParameterDescriptor var1 = this.original;
      if (var1 == this) {
         var1 = this;
      } else {
         var1 = var1.getOriginal();
      }

      return var1;
   }

   @Override
   public Collection<ValueParameterDescriptor> getOverriddenDescriptors() {
      Collection var1 = this.getContainingDeclaration().getOverriddenDescriptors();
      Intrinsics.checkNotNullExpressionValue(var1, "containingDeclaration.overriddenDescriptors");
      Iterable var2 = var1;
      var1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var1.add(((CallableDescriptor)var4.next()).getValueParameters().get(this.getIndex()));
      }

      return var1;
   }

   @Override
   public KotlinType getVarargElementType() {
      return this.varargElementType;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.LOCAL;
      Intrinsics.checkNotNullExpressionValue(var1, "LOCAL");
      return var1;
   }

   @Override
   public boolean isCrossinline() {
      return this.isCrossinline;
   }

   @Override
   public boolean isLateInit() {
      return ValueParameterDescriptor.DefaultImpls.isLateInit(this);
   }

   @Override
   public boolean isNoinline() {
      return this.isNoinline;
   }

   @Override
   public boolean isVar() {
      return false;
   }

   public ValueParameterDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      if (var1.isEmpty()) {
         return this;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final ValueParameterDescriptorImpl createWithDestructuringDeclarations(
         CallableDescriptor var1,
         ValueParameterDescriptor var2,
         int var3,
         Annotations var4,
         Name var5,
         KotlinType var6,
         boolean var7,
         boolean var8,
         boolean var9,
         KotlinType var10,
         SourceElement var11,
         Function0<? extends List<? extends VariableDescriptor>> var12
      ) {
         Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
         Intrinsics.checkNotNullParameter(var4, "annotations");
         Intrinsics.checkNotNullParameter(var5, "name");
         Intrinsics.checkNotNullParameter(var6, "outType");
         Intrinsics.checkNotNullParameter(var11, "source");
         ValueParameterDescriptorImpl var13;
         if (var12 == null) {
            var13 = new ValueParameterDescriptorImpl(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         } else {
            var13 = new ValueParameterDescriptorImpl.WithDestructuringDeclaration(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
         }

         return var13;
      }
   }

   public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl {
      private final Lazy destructuringVariables$delegate;

      public WithDestructuringDeclaration(
         CallableDescriptor var1,
         ValueParameterDescriptor var2,
         int var3,
         Annotations var4,
         Name var5,
         KotlinType var6,
         boolean var7,
         boolean var8,
         boolean var9,
         KotlinType var10,
         SourceElement var11,
         Function0<? extends List<? extends VariableDescriptor>> var12
      ) {
         Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
         Intrinsics.checkNotNullParameter(var4, "annotations");
         Intrinsics.checkNotNullParameter(var5, "name");
         Intrinsics.checkNotNullParameter(var6, "outType");
         Intrinsics.checkNotNullParameter(var11, "source");
         Intrinsics.checkNotNullParameter(var12, "destructuringVariables");
         super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         this.destructuringVariables$delegate = LazyKt.lazy(var12);
      }

      @Override
      public ValueParameterDescriptor copy(CallableDescriptor var1, Name var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "newOwner");
         Intrinsics.checkNotNullParameter(var2, "newName");
         Annotations var10 = this.getAnnotations();
         Intrinsics.checkNotNullExpressionValue(var10, "annotations");
         KotlinType var8 = this.getType();
         Intrinsics.checkNotNullExpressionValue(var8, "type");
         boolean var5 = this.declaresDefaultValue();
         boolean var4 = this.isCrossinline();
         boolean var6 = this.isNoinline();
         KotlinType var9 = this.getVarargElementType();
         SourceElement var7 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var7, "NO_SOURCE");
         return new ValueParameterDescriptorImpl.WithDestructuringDeclaration(
            var1,
            null,
            var3,
            var10,
            var2,
            var8,
            var5,
            var4,
            var6,
            var9,
            var7,
            (Function0<? extends List<? extends VariableDescriptor>>)(new Function0<List<? extends VariableDescriptor>>(this) {
               final ValueParameterDescriptorImpl.WithDestructuringDeclaration this$0;

               {
                  this.this$0 = var1;
               }

               public final List<VariableDescriptor> invoke() {
                  return this.this$0.getDestructuringVariables();
               }
            })
         );
      }

      public final List<VariableDescriptor> getDestructuringVariables() {
         return (List<VariableDescriptor>)this.destructuringVariables$delegate.getValue();
      }
   }
}
