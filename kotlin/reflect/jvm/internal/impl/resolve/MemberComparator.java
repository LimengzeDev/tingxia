package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class MemberComparator implements Comparator<DeclarationDescriptor> {
   static final boolean $assertionsDisabled = false;
   public static final MemberComparator INSTANCE = new MemberComparator();
   private static final DescriptorRenderer RENDERER = DescriptorRenderer.Companion.withOptions(new Function1<DescriptorRendererOptions, Unit>() {
      public Unit invoke(DescriptorRendererOptions var1) {
         var1.setWithDefinedIn(false);
         var1.setVerbose(true);
         var1.setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
         var1.setModifiers(DescriptorRendererModifier.ALL);
         return Unit.INSTANCE;
      }
   });

   private MemberComparator() {
   }

   public int compare(DeclarationDescriptor var1, DeclarationDescriptor var2) {
      Integer var7 = MemberComparator.NameAndTypeMemberComparator.compareInternal(var1, var2);
      if (var7 != null) {
         return var7;
      } else {
         if (var1 instanceof TypeAliasDescriptor && var2 instanceof TypeAliasDescriptor) {
            TypeAliasDescriptor var34 = (TypeAliasDescriptor)var1;
            TypeAliasDescriptor var27 = (TypeAliasDescriptor)var2;
            DescriptorRenderer var31 = RENDERER;
            int var20 = var31.renderType(var34.getUnderlyingType()).compareTo(var31.renderType(var27.getUnderlyingType()));
            if (var20 != 0) {
               return var20;
            }
         } else if (var1 instanceof CallableDescriptor && var2 instanceof CallableDescriptor) {
            CallableDescriptor var29 = (CallableDescriptor)var1;
            CallableDescriptor var25 = (CallableDescriptor)var2;
            ReceiverParameterDescriptor var11 = var29.getExtensionReceiverParameter();
            ReceiverParameterDescriptor var10 = var25.getExtensionReceiverParameter();
            if (var11 != null) {
               DescriptorRenderer var9 = RENDERER;
               int var14 = var9.renderType(var11.getType()).compareTo(var9.renderType(var10.getType()));
               if (var14 != 0) {
                  return var14;
               }
            }

            List var37 = var29.getValueParameters();
            List var35 = var25.getValueParameters();

            for (int var15 = 0; var15 < Math.min(var37.size(), var35.size()); var15++) {
               DescriptorRenderer var32 = RENDERER;
               int var4 = var32.renderType(((ValueParameterDescriptor)var37.get(var15)).getType())
                  .compareTo(var32.renderType(((ValueParameterDescriptor)var35.get(var15)).getType()));
               if (var4 != 0) {
                  return var4;
               }
            }

            int var16 = var37.size() - var35.size();
            if (var16 != 0) {
               return var16;
            }

            List var13 = var29.getTypeParameters();
            List var12 = var25.getTypeParameters();

            for (int var17 = 0; var17 < Math.min(var13.size(), var12.size()); var17++) {
               List var36 = ((TypeParameterDescriptor)var13.get(var17)).getUpperBounds();
               List var38 = ((TypeParameterDescriptor)var12.get(var17)).getUpperBounds();
               int var22 = var36.size() - var38.size();
               if (var22 != 0) {
                  return var22;
               }

               for (int var23 = 0; var23 < var36.size(); var23++) {
                  DescriptorRenderer var33 = RENDERER;
                  int var5 = var33.renderType((KotlinType)var36.get(var23)).compareTo(var33.renderType((KotlinType)var38.get(var23)));
                  if (var5 != 0) {
                     return var5;
                  }
               }
            }

            var16 = var13.size() - var12.size();
            if (var16 != 0) {
               return var16;
            }

            if (var29 instanceof CallableMemberDescriptor && var25 instanceof CallableMemberDescriptor) {
               CallableMemberDescriptor.Kind var30 = ((CallableMemberDescriptor)var29).getKind();
               CallableMemberDescriptor.Kind var26 = ((CallableMemberDescriptor)var25).getKind();
               var16 = var30.ordinal() - var26.ordinal();
               if (var16 != 0) {
                  return var16;
               }
            }
         } else {
            boolean var6 = var1 instanceof ClassDescriptor;
            byte var3 = 1;
            if (!var6 || !(var2 instanceof ClassDescriptor)) {
               throw new AssertionError(
                  String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", var1, var1.getClass(), var2, var2.getClass())
               );
            }

            ClassDescriptor var24 = (ClassDescriptor)var1;
            ClassDescriptor var8 = (ClassDescriptor)var2;
            if (var24.getKind().ordinal() != var8.getKind().ordinal()) {
               return var24.getKind().ordinal() - var8.getKind().ordinal();
            }

            if (var24.isCompanionObject() != var8.isCompanionObject()) {
               if (!var24.isCompanionObject()) {
                  var3 = -1;
               }

               return var3;
            }
         }

         DescriptorRenderer var28 = RENDERER;
         int var21 = var28.render(var1).compareTo(var28.render(var2));
         return var21 != 0 ? var21 : DescriptorUtils.getContainingModule(var1).getName().compareTo(DescriptorUtils.getContainingModule(var2).getName());
      }
   }

   public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {
      public static final MemberComparator.NameAndTypeMemberComparator INSTANCE = new MemberComparator.NameAndTypeMemberComparator();

      private NameAndTypeMemberComparator() {
      }

      private static Integer compareInternal(DeclarationDescriptor var0, DeclarationDescriptor var1) {
         int var2 = getDeclarationPriority(var1) - getDeclarationPriority(var0);
         if (var2 != 0) {
            return var2;
         } else if (DescriptorUtils.isEnumEntry(var0) && DescriptorUtils.isEnumEntry(var1)) {
            return 0;
         } else {
            var2 = var0.getName().compareTo(var1.getName());
            return var2 != 0 ? var2 : null;
         }
      }

      private static int getDeclarationPriority(DeclarationDescriptor var0) {
         if (DescriptorUtils.isEnumEntry(var0)) {
            return 8;
         } else if (var0 instanceof ConstructorDescriptor) {
            return 7;
         } else if (var0 instanceof PropertyDescriptor) {
            return ((PropertyDescriptor)var0).getExtensionReceiverParameter() == null ? 6 : 5;
         } else if (var0 instanceof FunctionDescriptor) {
            return ((FunctionDescriptor)var0).getExtensionReceiverParameter() == null ? 4 : 3;
         } else if (var0 instanceof ClassDescriptor) {
            return 2;
         } else {
            return var0 instanceof TypeAliasDescriptor ? 1 : 0;
         }
      }

      public int compare(DeclarationDescriptor var1, DeclarationDescriptor var2) {
         Integer var4 = compareInternal(var1, var2);
         int var3;
         if (var4 != null) {
            var3 = var4;
         } else {
            var3 = 0;
         }

         return var3;
      }
   }
}
