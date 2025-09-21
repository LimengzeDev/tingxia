package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public abstract class DescriptorRenderer {
   public static final DescriptorRenderer COMPACT;
   public static final DescriptorRenderer COMPACT_WITHOUT_SUPERTYPES;
   public static final DescriptorRenderer COMPACT_WITH_MODIFIERS;
   public static final DescriptorRenderer COMPACT_WITH_SHORT_TYPES;
   public static final DescriptorRenderer.Companion Companion;
   public static final DescriptorRenderer DEBUG_TEXT;
   public static final DescriptorRenderer FQ_NAMES_IN_TYPES;
   public static final DescriptorRenderer FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS;
   public static final DescriptorRenderer HTML;
   public static final DescriptorRenderer ONLY_NAMES_WITH_SHORT_TYPES;
   public static final DescriptorRenderer SHORT_NAMES_IN_TYPES;

   static {
      DescriptorRenderer.Companion var0 = new DescriptorRenderer.Companion(null);
      Companion = var0;
      COMPACT_WITH_MODIFIERS = var0.withOptions(<unrepresentable>.INSTANCE);
      COMPACT = var0.withOptions(<unrepresentable>.INSTANCE);
      COMPACT_WITHOUT_SUPERTYPES = var0.withOptions(<unrepresentable>.INSTANCE);
      COMPACT_WITH_SHORT_TYPES = var0.withOptions(<unrepresentable>.INSTANCE);
      ONLY_NAMES_WITH_SHORT_TYPES = var0.withOptions(<unrepresentable>.INSTANCE);
      FQ_NAMES_IN_TYPES = var0.withOptions(<unrepresentable>.INSTANCE);
      FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS = var0.withOptions(<unrepresentable>.INSTANCE);
      SHORT_NAMES_IN_TYPES = var0.withOptions(<unrepresentable>.INSTANCE);
      DEBUG_TEXT = var0.withOptions(<unrepresentable>.INSTANCE);
      HTML = var0.withOptions(<unrepresentable>.INSTANCE);
   }

   public abstract String render(DeclarationDescriptor var1);

   public abstract String renderAnnotation(AnnotationDescriptor var1, AnnotationUseSiteTarget var2);

   public abstract String renderFlexibleType(String var1, String var2, KotlinBuiltIns var3);

   public abstract String renderFqName(FqNameUnsafe var1);

   public abstract String renderName(Name var1, boolean var2);

   public abstract String renderType(KotlinType var1);

   public abstract String renderTypeProjection(TypeProjection var1);

   public final DescriptorRenderer withOptions(Function1<? super DescriptorRendererOptions, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "changeOptions");
      DescriptorRendererOptionsImpl var2 = ((DescriptorRendererImpl)this).getOptions().copy();
      var1.invoke(var2);
      var2.lock();
      return new DescriptorRendererImpl(var2);
   }

   public static final class Companion {
      private Companion() {
      }

      public final String getClassifierKindPrefix(ClassifierDescriptorWithTypeParameters var1) {
         Intrinsics.checkNotNullParameter(var1, "classifier");
         String var2;
         if (var1 instanceof TypeAliasDescriptor) {
            var2 = "typealias";
         } else {
            if (!(var1 instanceof ClassDescriptor)) {
               throw new AssertionError(Intrinsics.stringPlus("Unexpected classifier: ", var1));
            }

            ClassDescriptor var3 = (ClassDescriptor)var1;
            if (var3.isCompanionObject()) {
               var2 = "companion object";
            } else {
               ClassKind var4 = var3.getKind();
               switch (DescriptorRenderer.Companion.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()]) {
                  case 1:
                     var2 = "class";
                     break;
                  case 2:
                     var2 = "interface";
                     break;
                  case 3:
                     var2 = "enum class";
                     break;
                  case 4:
                     var2 = "object";
                     break;
                  case 5:
                     var2 = "annotation class";
                     break;
                  case 6:
                     var2 = "enum entry";
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }
            }
         }

         return var2;
      }

      public final DescriptorRenderer withOptions(Function1<? super DescriptorRendererOptions, Unit> var1) {
         Intrinsics.checkNotNullParameter(var1, "changeOptions");
         DescriptorRendererOptionsImpl var2 = new DescriptorRendererOptionsImpl();
         var1.invoke(var2);
         var2.lock();
         return new DescriptorRendererImpl(var2);
      }
   }

   public interface ValueParametersHandler {
      void appendAfterValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4);

      void appendAfterValueParameters(int var1, StringBuilder var2);

      void appendBeforeValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4);

      void appendBeforeValueParameters(int var1, StringBuilder var2);

      public static final class DEFAULT implements DescriptorRenderer.ValueParametersHandler {
         public static final DescriptorRenderer.ValueParametersHandler.DEFAULT INSTANCE = new DescriptorRenderer.ValueParametersHandler.DEFAULT();

         private DEFAULT() {
         }

         @Override
         public void appendAfterValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4) {
            Intrinsics.checkNotNullParameter(var1, "parameter");
            Intrinsics.checkNotNullParameter(var4, "builder");
            if (var2 != var3 - 1) {
               var4.append(", ");
            }
         }

         @Override
         public void appendAfterValueParameters(int var1, StringBuilder var2) {
            Intrinsics.checkNotNullParameter(var2, "builder");
            var2.append(")");
         }

         @Override
         public void appendBeforeValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4) {
            Intrinsics.checkNotNullParameter(var1, "parameter");
            Intrinsics.checkNotNullParameter(var4, "builder");
         }

         @Override
         public void appendBeforeValueParameters(int var1, StringBuilder var2) {
            Intrinsics.checkNotNullParameter(var2, "builder");
            var2.append("(");
         }
      }
   }
}
