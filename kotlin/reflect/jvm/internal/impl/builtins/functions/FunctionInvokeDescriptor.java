package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;

public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {
   public static final FunctionInvokeDescriptor.Factory Factory = new FunctionInvokeDescriptor.Factory(null);

   private FunctionInvokeDescriptor(DeclarationDescriptor var1, FunctionInvokeDescriptor var2, CallableMemberDescriptor.Kind var3, boolean var4) {
      super(var1, var2, Annotations.Companion.getEMPTY(), OperatorNameConventions.INVOKE, var3, SourceElement.NO_SOURCE);
      this.setOperator(true);
      this.setSuspend(var4);
      this.setHasStableParameterNames(false);
   }

   private final FunctionDescriptor replaceParameterNames(List<Name> var1) {
      int var4 = this.getValueParameters().size();
      int var3 = var1.size();
      boolean var6 = true;
      List var7 = this.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var7, "valueParameters");
      Iterable var18 = var7;
      Collection var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10));

      for (ValueParameterDescriptor var12 : var18) {
         Name var8 = var12.getName();
         Intrinsics.checkNotNullExpressionValue(var8, "it.name");
         int var5 = var12.getIndex();
         int var2 = var5 - (var4 - var3);
         Name var19 = var8;
         if (var2 >= 0) {
            Name var9 = (Name)var1.get(var2);
            var19 = var8;
            if (var9 != null) {
               var19 = var9;
            }
         }

         var10.add(var12.copy(this, var19, var5));
      }

      List var21;
      label49: {
         var21 = (List)var10;
         var20 = this.newCopyBuilder(TypeSubstitutor.EMPTY);
         Iterable var13 = var1;
         if (!(var13 instanceof Collection) || !((Collection)var13).isEmpty()) {
            Iterator var14 = var13.iterator();

            while (var14.hasNext()) {
               boolean var17;
               if ((Name)var14.next() == null) {
                  var17 = true;
               } else {
                  var17 = false;
               }

               if (var17) {
                  break label49;
               }
            }
         }

         var6 = false;
      }

      FunctionDescriptorImpl.CopyConfiguration var15 = var20.setHasSynthesizedParameterNames(var6).setValueParameters(var21).setOriginal(this.getOriginal());
      Intrinsics.checkNotNullExpressionValue(
         var15,
         "newCopyBuilder(TypeSubstitutor.EMPTY)\n                .setHasSynthesizedParameterNames(parameterNames.any { it == null })\n                .setValueParameters(newValueParameters)\n                .setOriginal(original)"
      );
      FunctionDescriptor var16 = super.doSubstitute(var15);
      Intrinsics.checkNotNull(var16);
      return var16;
   }

   @Override
   protected FunctionDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      return new FunctionInvokeDescriptor(var1, (FunctionInvokeDescriptor)var2, var3, this.isSuspend());
   }

   @Override
   protected FunctionDescriptor doSubstitute(FunctionDescriptorImpl.CopyConfiguration var1) {
      Intrinsics.checkNotNullParameter(var1, "configuration");
      FunctionInvokeDescriptor var8 = (FunctionInvokeDescriptor)super.doSubstitute(var1);
      if (var8 == null) {
         return null;
      } else {
         boolean var9;
         label53: {
            List var5 = var8.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "substituted.valueParameters");
            Iterable var10 = var5;
            boolean var4 = var10 instanceof Collection;
            boolean var3 = false;
            if (!var4 || !((Collection)var10).isEmpty()) {
               Iterator var6 = var10.iterator();

               while (var6.hasNext()) {
                  KotlinType var11 = ((ValueParameterDescriptor)var6.next()).getType();
                  Intrinsics.checkNotNullExpressionValue(var11, "it.type");
                  if (FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var11) != null) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  if (var9) {
                     var9 = var3;
                     break label53;
                  }
               }
            }

            var9 = true;
         }

         if (var9) {
            return var8;
         } else {
            List var12 = var8.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var12, "substituted.valueParameters");
            Iterable var14 = var12;
            Collection var13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));
            Iterator var15 = var14.iterator();

            while (var15.hasNext()) {
               KotlinType var7 = ((ValueParameterDescriptor)var15.next()).getType();
               Intrinsics.checkNotNullExpressionValue(var7, "it.type");
               var13.add(FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var7));
            }

            return var8.replaceParameterNames((List<Name>)var13);
         }
      }
   }

   @Override
   public boolean isExternal() {
      return false;
   }

   @Override
   public boolean isInline() {
      return false;
   }

   @Override
   public boolean isTailrec() {
      return false;
   }

   public static final class Factory {
      private Factory() {
      }

      private final ValueParameterDescriptor createValueParameter(FunctionInvokeDescriptor var1, int var2, TypeParameterDescriptor var3) {
         String var4 = var3.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var4, "typeParameter.name.asString()");
         if (Intrinsics.areEqual(var4, "T")) {
            var4 = "instance";
         } else if (Intrinsics.areEqual(var4, "E")) {
            var4 = "receiver";
         } else {
            var4 = var4.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(var4, "(this as java.lang.String).toLowerCase()");
         }

         CallableDescriptor var5 = var1;
         Annotations var7 = Annotations.Companion.getEMPTY();
         Name var11 = Name.identifier(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "identifier(name)");
         SimpleType var8 = var3.getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var8, "typeParameter.defaultType");
         KotlinType var6 = var8;
         SourceElement var9 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var9, "NO_SOURCE");
         return new ValueParameterDescriptorImpl(var5, null, var2, var7, var11, var6, false, false, false, null, var9);
      }

      public final FunctionInvokeDescriptor create(FunctionClassDescriptor var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "functionClass");
         List var4 = var1.getDeclaredTypeParameters();
         FunctionInvokeDescriptor var5 = new FunctionInvokeDescriptor(var1, null, CallableMemberDescriptor.Kind.DECLARATION, var2, null);
         ReceiverParameterDescriptor var6 = var1.getThisAsReceiverParameter();
         List var10 = CollectionsKt.emptyList();
         Iterable var8 = var4;
         ArrayList var7 = new ArrayList();

         for (var8 : var8) {
            boolean var3;
            if (((TypeParameterDescriptor)var8).getVariance() == Variance.IN_VARIANCE) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               break;
            }

            var7.add(var8);
         }

         var8 = CollectionsKt.withIndex(var7);
         Collection var11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));

         for (IndexedValue var15 : var8) {
            var11.add(FunctionInvokeDescriptor.Factory.createValueParameter(var5, var15.getIndex(), (TypeParameterDescriptor)var15.getValue()));
         }

         var5.initialize(
            null,
            var6,
            var10,
            (List<ValueParameterDescriptor>)var11,
            CollectionsKt.<TypeParameterDescriptor>last(var4).getDefaultType(),
            Modality.ABSTRACT,
            DescriptorVisibilities.PUBLIC
         );
         var5.setHasSynthesizedParameterNames(true);
         return var5;
      }
   }
}
