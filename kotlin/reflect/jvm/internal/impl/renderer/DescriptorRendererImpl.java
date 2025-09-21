package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnresolvedType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {
   private final Lazy functionTypeAnnotationsRenderer$delegate;
   private final DescriptorRendererOptionsImpl options;

   public DescriptorRendererImpl(DescriptorRendererOptionsImpl var1) {
      Intrinsics.checkNotNullParameter(var1, "options");
      super();
      this.options = var1;
      var1.isLocked();
      this.functionTypeAnnotationsRenderer$delegate = LazyKt.lazy((Function0)(new Function0<DescriptorRendererImpl>(this) {
         final DescriptorRendererImpl this$0;

         {
            this.this$0 = var1;
         }

         public final DescriptorRendererImpl invoke() {
            return (DescriptorRendererImpl)this.this$0.withOptions(<unrepresentable>.INSTANCE);
         }
      }));
   }

   private final void appendDefinedIn(StringBuilder var1, DeclarationDescriptor var2) {
      if (!(var2 instanceof PackageFragmentDescriptor) && !(var2 instanceof PackageViewDescriptor)) {
         if (var2 instanceof ModuleDescriptor) {
            var1.append(" is a module");
            return;
         }

         DeclarationDescriptor var4 = var2.getContainingDeclaration();
         if (var4 != null && !(var4 instanceof ModuleDescriptor)) {
            var1.append(" ");
            var1.append(this.renderMessage("defined in"));
            var1.append(" ");
            FqNameUnsafe var3 = DescriptorUtils.getFqName(var4);
            Intrinsics.checkNotNullExpressionValue(var3, "getFqName(containingDeclaration)");
            String var6;
            if (var3.isRoot()) {
               var6 = "root package";
            } else {
               var6 = this.renderFqName(var3);
            }

            var1.append(var6);
            if (this.getWithSourceFileForTopLevel() && var4 instanceof PackageFragmentDescriptor && var2 instanceof DeclarationDescriptorWithSource) {
               String var5 = ((DeclarationDescriptorWithSource)var2).getSource().getContainingFile().getName();
               if (var5 != null) {
                  var1.append(" ");
                  var1.append(this.renderMessage("in file"));
                  var1.append(" ");
                  var1.append(var5);
               }
            }
         }
      }
   }

   private final void appendTypeProjections(StringBuilder var1, List<? extends TypeProjection> var2) {
      CollectionsKt.joinTo$default(var2, var1, ", ", null, null, 0, null, (Function1)(new Function1<TypeProjection, CharSequence>(this) {
         final DescriptorRendererImpl this$0;

         {
            this.this$0 = var1;
         }

         public final CharSequence invoke(TypeProjection var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            CharSequence var4;
            if (var1.isStarProjection()) {
               var4 = "*";
            } else {
               DescriptorRendererImpl var2 = this.this$0;
               KotlinType var3 = var1.getType();
               Intrinsics.checkNotNullExpressionValue(var3, "it.type");
               String var6 = var2.renderType(var3);
               String var5;
               if (var1.getProjectionKind() == Variance.INVARIANT) {
                  var5 = var6;
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var1.getProjectionKind());
                  var7.append(' ');
                  var7.append(var6);
                  var5 = var7.toString();
               }

               var4 = var5;
            }

            return var4;
         }
      }), 60, null);
   }

   private final String arrow() {
      RenderingFormat var2 = this.getTextFormat();
      int var1 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      String var3;
      if (var1 != 1) {
         if (var1 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         var3 = "&rarr;";
      } else {
         var3 = this.escape("->");
      }

      return var3;
   }

   private final boolean differsOnlyInNullability(String var1, String var2) {
      boolean var4 = Intrinsics.areEqual(var1, StringsKt.replace$default(var2, "?", "", false, 4, null));
      boolean var3 = false;
      if (!var4 && (!StringsKt.endsWith$default(var2, "?", false, 2, null) || !Intrinsics.areEqual(Intrinsics.stringPlus(var1, "?"), var2))) {
         StringBuilder var5 = new StringBuilder();
         var5.append('(');
         var5.append(var1);
         var5.append(")?");
         if (!Intrinsics.areEqual(var5.toString(), var2)) {
            return var3;
         }
      }

      return true;
   }

   private final String escape(String var1) {
      return this.getTextFormat().escape(var1);
   }

   private final DescriptorRendererImpl getFunctionTypeAnnotationsRenderer() {
      return (DescriptorRendererImpl)this.functionTypeAnnotationsRenderer$delegate.getValue();
   }

   private final String gt() {
      return this.escape(">");
   }

   private final boolean hasModifiersOrAnnotations(KotlinType var1) {
      boolean var2;
      if (!FunctionTypesKt.isSuspendFunctionType(var1) && var1.getAnnotations().isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final Modality implicitModalityWithoutExtensions(MemberDescriptor var1) {
      if (var1 instanceof ClassDescriptor) {
         Modality var6;
         if (((ClassDescriptor)var1).getKind() == ClassKind.INTERFACE) {
            var6 = Modality.ABSTRACT;
         } else {
            var6 = Modality.FINAL;
         }

         return var6;
      } else {
         DeclarationDescriptor var2 = var1.getContainingDeclaration();
         ClassDescriptor var7;
         if (var2 instanceof ClassDescriptor) {
            var7 = (ClassDescriptor)var2;
         } else {
            var7 = null;
         }

         if (var7 == null) {
            return Modality.FINAL;
         } else if (!(var1 instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
         } else {
            CallableMemberDescriptor var4 = (CallableMemberDescriptor)var1;
            Collection var3 = var4.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(var3, "this.overriddenDescriptors");
            if (var3.isEmpty() ^ true && var7.getModality() != Modality.FINAL) {
               return Modality.OPEN;
            } else {
               Modality var5;
               if (var7.getKind() != ClassKind.INTERFACE || Intrinsics.areEqual(var4.getVisibility(), DescriptorVisibilities.PRIVATE)) {
                  var5 = Modality.FINAL;
               } else if (var4.getModality() == Modality.ABSTRACT) {
                  var5 = Modality.ABSTRACT;
               } else {
                  var5 = Modality.OPEN;
               }

               return var5;
            }
         }
      }
   }

   private final boolean isParameterName(AnnotationDescriptor var1) {
      return Intrinsics.areEqual(var1.getFqName(), StandardNames.FqNames.parameterName);
   }

   private final String lt() {
      return this.escape("<");
   }

   private final boolean overridesSomething(CallableMemberDescriptor var1) {
      return var1.getOverriddenDescriptors().isEmpty() ^ true;
   }

   private final void renderAbbreviatedTypeExpansion(StringBuilder var1, AbbreviatedType var2) {
      if (this.getTextFormat() == RenderingFormat.HTML) {
         var1.append("<font color=\"808080\"><i>");
      }

      var1.append(" /* = ");
      this.renderNormalizedTypeAsIs(var1, var2.getExpandedType());
      var1.append(" */");
      if (this.getTextFormat() == RenderingFormat.HTML) {
         var1.append("</i></font>");
      }
   }

   private final void renderAccessorModifiers(PropertyAccessorDescriptor var1, StringBuilder var2) {
      this.renderMemberModifiers(var1, var2);
   }

   private final void renderAdditionalModifiers(FunctionDescriptor var1, StringBuilder var2) {
      boolean var6;
      boolean var9;
      label68: {
         var9 = var1.isOperator();
         var6 = false;
         if (var9) {
            boolean var3;
            label58: {
               Collection var7 = var1.getOverriddenDescriptors();
               Intrinsics.checkNotNullExpressionValue(var7, "functionDescriptor.overriddenDescriptors");
               Iterable var10 = var7;
               if (!((Collection)var10).isEmpty()) {
                  Iterator var11 = var10.iterator();

                  while (var11.hasNext()) {
                     if (((FunctionDescriptor)var11.next()).isOperator()) {
                        var3 = false;
                        break label58;
                     }
                  }
               }

               var3 = true;
            }

            if (var3 || this.getAlwaysRenderModifiers()) {
               var9 = true;
               break label68;
            }
         }

         var9 = false;
      }

      boolean var5;
      var5 = var6;
      label40:
      if (var1.isInfix()) {
         boolean var8;
         label38: {
            Collection var12 = var1.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(var12, "functionDescriptor.overriddenDescriptors");
            Iterable var13 = var12;
            if (!((Collection)var13).isEmpty()) {
               Iterator var14 = var13.iterator();

               while (var14.hasNext()) {
                  if (((FunctionDescriptor)var14.next()).isInfix()) {
                     var8 = false;
                     break label38;
                  }
               }
            }

            var8 = true;
         }

         if (!var8) {
            var5 = var6;
            if (!this.getAlwaysRenderModifiers()) {
               break label40;
            }
         }

         var5 = true;
      }

      this.renderModifier(var2, var1.isTailrec(), "tailrec");
      this.renderSuspendModifier(var1, var2);
      this.renderModifier(var2, var1.isInline(), "inline");
      this.renderModifier(var2, var5, "infix");
      this.renderModifier(var2, var9, "operator");
   }

   private final List<String> renderAndSortAnnotationArguments(AnnotationDescriptor var1) {
      Map var4 = var1.getAllValueArguments();
      boolean var2 = this.getRenderDefaultAnnotationArguments();
      Iterable var3 = null;
      ClassDescriptor var9;
      if (var2) {
         var9 = DescriptorUtilsKt.getAnnotationClass(var1);
      } else {
         var9 = null;
      }

      label79: {
         if (var9 != null) {
            ClassConstructorDescriptor var10 = var9.getUnsubstitutedPrimaryConstructor();
            if (var10 != null) {
               var11 = var10.getValueParameters();
               break label79;
            }
         }

         var11 = null;
      }

      List var12;
      if (var11 == null) {
         var12 = var3;
      } else {
         var3 = var11;
         Collection var13 = new ArrayList();

         for (Object var5 : var3) {
            if (((ValueParameterDescriptor)var5).declaresDefaultValue()) {
               var13.add(var5);
            }
         }

         var3 = (List)var13;
         Collection var14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
         Iterator var19 = var3.iterator();

         while (var19.hasNext()) {
            var14.add(((ValueParameterDescriptor)var19.next()).getName());
         }

         var12 = (List)var14;
      }

      if (var12 == null) {
         var12 = CollectionsKt.emptyList();
      }

      Iterable var26 = var12;
      Collection var20 = new ArrayList();

      for (Object var6 : var26) {
         Name var7 = (Name)var6;
         Intrinsics.checkNotNullExpressionValue(var7, "it");
         if (var4.containsKey(var7) ^ true) {
            var20.add(var6);
         }
      }

      var26 = (List)var20;
      Collection var21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));
      Iterator var29 = var26.iterator();

      while (var29.hasNext()) {
         var21.add(Intrinsics.stringPlus(((Name)var29.next()).asString(), " = ..."));
      }

      List var30 = (List)var21;
      var3 = var4.entrySet();
      Collection var25 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

      for (Entry var32 : var3) {
         Name var23 = (Name)var32.getKey();
         ConstantValue var8 = (ConstantValue)var32.getValue();
         StringBuilder var33 = new StringBuilder();
         var33.append(var23.asString());
         var33.append(" = ");
         String var24;
         if (!var12.contains(var23)) {
            var24 = this.renderConstant(var8);
         } else {
            var24 = "...";
         }

         var33.append(var24);
         var25.add(var33.toString());
      }

      List var15 = (List)var25;
      return CollectionsKt.sorted(CollectionsKt.plus(var30, var15));
   }

   private final void renderAnnotations(StringBuilder var1, Annotated var2, AnnotationUseSiteTarget var3) {
      if (this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
         Set var4;
         if (var2 instanceof KotlinType) {
            var4 = this.getExcludedTypeAnnotationClasses();
         } else {
            var4 = this.getExcludedAnnotationClasses();
         }

         Function1 var5 = this.getAnnotationFilter();

         for (AnnotationDescriptor var7 : var2.getAnnotations()) {
            if (!CollectionsKt.contains(var4, var7.getFqName()) && !this.isParameterName(var7) && (var5 == null || (Boolean)var5.invoke(var7))) {
               var1.append(this.renderAnnotation(var7, var3));
               if (this.getEachAnnotationOnNewLine()) {
                  var1.append('\n');
                  Intrinsics.checkNotNullExpressionValue(var1, "append('\\n')");
               } else {
                  var1.append(" ");
               }
            }
         }
      }
   }

   private final void renderCapturedTypeParametersIfRequired(ClassifierDescriptorWithTypeParameters var1, StringBuilder var2) {
      List var3 = var1.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "classifier.declaredTypeParameters");
      List var4 = var1.getTypeConstructor().getParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "classifier.typeConstructor.parameters");
      if (this.getVerbose() && var1.isInner() && var4.size() > var3.size()) {
         var2.append(" /*captured type parameters: ");
         this.renderTypeParameterList(var2, var4.subList(var3.size(), var4.size()));
         var2.append("*/");
      }
   }

   private final void renderClass(ClassDescriptor var1, StringBuilder var2) {
      boolean var3;
      if (var1.getKind() == ClassKind.ENUM_ENTRY) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!this.getStartFromName()) {
         renderAnnotations$default(this, var2, var1, null, 2, null);
         if (!var3) {
            DescriptorVisibility var5 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var5, "klass.visibility");
            this.renderVisibility(var5, var2);
         }

         if ((var1.getKind() != ClassKind.INTERFACE || var1.getModality() != Modality.ABSTRACT)
            && (!var1.getKind().isSingleton() || var1.getModality() != Modality.FINAL)) {
            Modality var12 = var1.getModality();
            Intrinsics.checkNotNullExpressionValue(var12, "klass.modality");
            this.renderModality(var12, var2, this.implicitModalityWithoutExtensions(var1));
         }

         this.renderMemberModifiers(var1, var2);
         boolean var4;
         if (this.getModifiers().contains(DescriptorRendererModifier.INNER) && var1.isInner()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "inner");
         if (this.getModifiers().contains(DescriptorRendererModifier.DATA) && var1.isData()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "data");
         if (this.getModifiers().contains(DescriptorRendererModifier.INLINE) && var1.isInline()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "inline");
         if (this.getModifiers().contains(DescriptorRendererModifier.VALUE) && var1.isValue()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "value");
         if (this.getModifiers().contains(DescriptorRendererModifier.FUN) && var1.isFun()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "fun");
         this.renderClassKindPrefix(var1, var2);
      }

      DeclarationDescriptor var13 = var1;
      if (!DescriptorUtils.isCompanionObject(var13)) {
         if (!this.getStartFromName()) {
            this.renderSpaceIfNeeded(var2);
         }

         this.renderName(var13, var2, true);
      } else {
         this.renderCompanionObjectName(var13, var2);
      }

      if (!var3) {
         List var14 = var1.getDeclaredTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var14, "klass.declaredTypeParameters");
         this.renderTypeParameters(var14, var2, false);
         this.renderCapturedTypeParametersIfRequired(var1, var2);
         if (!var1.getKind().isSingleton() && this.getClassWithPrimaryConstructor()) {
            ClassConstructorDescriptor var6 = var1.getUnsubstitutedPrimaryConstructor();
            if (var6 != null) {
               var2.append(" ");
               renderAnnotations$default(this, var2, var6, null, 2, null);
               DescriptorVisibility var7 = var6.getVisibility();
               Intrinsics.checkNotNullExpressionValue(var7, "primaryConstructor.visibility");
               this.renderVisibility(var7, var2);
               var2.append(this.renderKeyword("constructor"));
               List var15 = var6.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var15, "primaryConstructor.valueParameters");
               this.renderValueParameters(var15, var6.hasSynthesizedParameterNames(), var2);
            }
         }

         this.renderSuperTypes(var1, var2);
         this.renderWhereSuffix(var14, var2);
      }
   }

   private final void renderClassKindPrefix(ClassDescriptor var1, StringBuilder var2) {
      var2.append(this.renderKeyword(DescriptorRenderer.Companion.getClassifierKindPrefix(var1)));
   }

   private final void renderCompanionObjectName(DeclarationDescriptor var1, StringBuilder var2) {
      if (this.getRenderCompanionObjectName()) {
         if (this.getStartFromName()) {
            var2.append("companion object");
         }

         this.renderSpaceIfNeeded(var2);
         DeclarationDescriptor var3 = var1.getContainingDeclaration();
         if (var3 != null) {
            var2.append("of ");
            Name var5 = var3.getName();
            Intrinsics.checkNotNullExpressionValue(var5, "containingDeclaration.name");
            var2.append(this.renderName(var5, false));
         }
      }

      if (this.getVerbose() || !Intrinsics.areEqual(var1.getName(), SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT)) {
         if (!this.getStartFromName()) {
            this.renderSpaceIfNeeded(var2);
         }

         Name var4 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
         var2.append(this.renderName(var4, true));
      }
   }

   private final String renderConstant(ConstantValue<?> var1) {
      String var5;
      if (var1 instanceof ArrayValue) {
         var5 = CollectionsKt.joinToString$default(
            ((ArrayValue)var1).getValue(), ", ", "{", "}", 0, null, (Function1)(new Function1<ConstantValue<?>, CharSequence>(this) {
               final DescriptorRendererImpl this$0;

               {
                  this.this$0 = var1;
               }

               public final CharSequence invoke(ConstantValue<?> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  return this.this$0.renderConstant(var1);
               }
            }), 24, null
         );
      } else if (var1 instanceof AnnotationValue) {
         var5 = StringsKt.removePrefix(DescriptorRenderer.renderAnnotation$default(this, ((AnnotationValue)var1).getValue(), null, 2, null), "@");
      } else if (var1 instanceof KClassValue) {
         KClassValue.Value var6 = ((KClassValue)var1).getValue();
         if (var6 instanceof KClassValue.Value.LocalClass) {
            StringBuilder var4 = new StringBuilder();
            var4.append(((KClassValue.Value.LocalClass)var6).getType());
            var4.append("::class");
            var5 = var4.toString();
         } else {
            if (!(var6 instanceof KClassValue.Value.NormalClass)) {
               throw new NoWhenBranchMatchedException();
            }

            KClassValue.Value.NormalClass var8 = (KClassValue.Value.NormalClass)var6;
            String var7 = var8.getClassId().asSingleFqName().asString();
            Intrinsics.checkNotNullExpressionValue(var7, "classValue.classId.asSingleFqName().asString()");
            int var3 = var8.getArrayDimensions();

            for (int var2 = 0; var2 < var3; var2++) {
               StringBuilder var9 = new StringBuilder();
               var9.append("kotlin.Array<");
               var9.append(var7);
               var9.append('>');
               var7 = var9.toString();
            }

            var5 = Intrinsics.stringPlus(var7, "::class");
         }
      } else {
         var5 = var1.toString();
      }

      return var5;
   }

   private final void renderConstructor(ConstructorDescriptor var1, StringBuilder var2) {
      boolean var3;
      label84: {
         renderAnnotations$default(this, var2, var1, null, 2, null);
         if (this.options.getRenderDefaultVisibility() || var1.getConstructedClass().getModality() != Modality.SEALED) {
            DescriptorVisibility var4 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var4, "constructor.visibility");
            if (this.renderVisibility(var4, var2)) {
               var3 = true;
               break label84;
            }
         }

         var3 = false;
      }

      this.renderMemberKind(var1, var2);
      if (!this.getRenderConstructorKeyword() && var1.isPrimary() && !var3) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var3) {
         var2.append(this.renderKeyword("constructor"));
      }

      ClassifierDescriptorWithTypeParameters var11 = var1.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var11, "constructor.containingDeclaration");
      if (this.getSecondaryConstructorsAsPrimary()) {
         if (var3) {
            var2.append(" ");
         }

         this.renderName(var11, var2, true);
         List var5 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "constructor.typeParameters");
         this.renderTypeParameters(var5, var2, false);
      }

      List var16 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var16, "constructor.valueParameters");
      this.renderValueParameters(var16, var1.hasSynthesizedParameterNames(), var2);
      if (this.getRenderConstructorDelegation() && !var1.isPrimary() && var11 instanceof ClassDescriptor) {
         ClassConstructorDescriptor var12 = ((ClassDescriptor)var11).getUnsubstitutedPrimaryConstructor();
         if (var12 != null) {
            List var13 = var12.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var13, "primaryConstructor.valueParameters");
            Iterable var17 = var13;
            Collection var14 = new ArrayList();

            for (Object var18 : var17) {
               ValueParameterDescriptor var6 = (ValueParameterDescriptor)var18;
               if (!var6.declaresDefaultValue() && var6.getVarargElementType() == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var14.add(var18);
               }
            }

            List var15 = (List)var14;
            if (var15.isEmpty() ^ true) {
               var2.append(" : ");
               var2.append(this.renderKeyword("this"));
               var2.append(CollectionsKt.joinToString$default(var15, ", ", "(", ")", 0, null, <unrepresentable>.INSTANCE, 24, null));
            }
         }
      }

      if (this.getSecondaryConstructorsAsPrimary()) {
         List var8 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var8, "constructor.typeParameters");
         this.renderWhereSuffix(var8, var2);
      }
   }

   private final void renderDefaultType(StringBuilder var1, KotlinType var2) {
      renderAnnotations$default(this, var1, var2, null, 2, null);
      if (KotlinTypeKt.isError(var2)) {
         if (var2 instanceof UnresolvedType && this.getPresentableUnresolvedTypes()) {
            var1.append(((UnresolvedType)var2).getPresentableName());
         } else if (var2 instanceof ErrorType && !this.getInformativeErrorType()) {
            var1.append(((ErrorType)var2).getPresentableName());
         } else {
            var1.append(var2.getConstructor().toString());
         }

         var1.append(this.renderTypeArguments(var2.getArguments()));
      } else {
         renderTypeConstructorAndArguments$default(this, var1, var2, null, 2, null);
      }

      if (var2.isMarkedNullable()) {
         var1.append("?");
      }

      if (SpecialTypesKt.isDefinitelyNotNullType(var2)) {
         var1.append("!!");
      }
   }

   private final String renderError(String var1) {
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("<font color=red><b>");
         var5.append(var1);
         var5.append("</b></font>");
         var4 = var5.toString();
      }

      return var4;
   }

   private final String renderFqName(List<Name> var1) {
      return this.escape(RenderingUtilsKt.renderFqName(var1));
   }

   private final void renderFunction(FunctionDescriptor var1, StringBuilder var2) {
      if (!this.getStartFromName()) {
         if (!this.getStartFromDeclarationKeyword()) {
            renderAnnotations$default(this, var2, var1, null, 2, null);
            DescriptorVisibility var3 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var3, "function.visibility");
            this.renderVisibility(var3, var2);
            CallableMemberDescriptor var5 = var1;
            this.renderModalityForCallable(var5, var2);
            if (this.getIncludeAdditionalModifiers()) {
               this.renderMemberModifiers(var1, var2);
            }

            this.renderOverride(var5, var2);
            if (this.getIncludeAdditionalModifiers()) {
               this.renderAdditionalModifiers(var1, var2);
            } else {
               this.renderSuspendModifier(var1, var2);
            }

            this.renderMemberKind(var5, var2);
            if (this.getVerbose()) {
               if (var1.isHiddenToOvercomeSignatureClash()) {
                  var2.append("/*isHiddenToOvercomeSignatureClash*/ ");
               }

               if (var1.isHiddenForResolutionEverywhereBesideSupercalls()) {
                  var2.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
               }
            }
         }

         var2.append(this.renderKeyword("fun"));
         var2.append(" ");
         List var6 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var6, "function.typeParameters");
         this.renderTypeParameters(var6, var2, true);
         this.renderReceiver(var1, var2);
      }

      this.renderName(var1, var2, true);
      List var7 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var7, "function.valueParameters");
      this.renderValueParameters(var7, var1.hasSynthesizedParameterNames(), var2);
      this.renderReceiverAfterName(var1, var2);
      KotlinType var8 = var1.getReturnType();
      if (!this.getWithoutReturnType() && (this.getUnitReturnType() || var8 == null || !KotlinBuiltIns.isUnit(var8))) {
         var2.append(": ");
         String var9;
         if (var8 == null) {
            var9 = "[NULL]";
         } else {
            var9 = this.renderType(var8);
         }

         var2.append(var9);
      }

      List var4 = var1.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "function.typeParameters");
      this.renderWhereSuffix(var4, var2);
   }

   private final void renderFunctionType(StringBuilder var1, KotlinType var2) {
      int var6 = var1.length();
      renderAnnotations$default(this.getFunctionTypeAnnotationsRenderer(), var1, var2, null, 2, null);
      int var3 = var1.length();
      boolean var5 = true;
      boolean var4;
      if (var3 != var6) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var7 = FunctionTypesKt.isSuspendFunctionType(var2);
      boolean var8 = var2.isMarkedNullable();
      KotlinType var9 = FunctionTypesKt.getReceiverTypeFromFunctionType(var2);
      boolean var12;
      if (var8 || var4 && var9 != null) {
         var12 = true;
      } else {
         var12 = false;
      }

      if (var12) {
         if (var7) {
            var1.insert(var6, '(');
         } else {
            if (var4) {
               CharSequence var10 = var1;
               CharsKt.isWhitespace(StringsKt.last(var10));
               if (var1.charAt(StringsKt.getLastIndex(var10) - 1) != ')') {
                  var1.insert(StringsKt.getLastIndex(var10), "()");
               }
            }

            var1.append("(");
         }
      }

      this.renderModifier(var1, var7, "suspend");
      if (var9 != null) {
         label74: {
            if (this.shouldRenderAsPrettyFunctionType(var9)) {
               var4 = var5;
               if (!var9.isMarkedNullable()) {
                  break label74;
               }
            }

            if (this.hasModifiersOrAnnotations(var9)) {
               var4 = var5;
            } else {
               var4 = false;
            }
         }

         if (var4) {
            var1.append("(");
         }

         this.renderNormalizedType(var1, var9);
         if (var4) {
            var1.append(")");
         }

         var1.append(".");
      }

      var1.append("(");
      Iterator var11 = FunctionTypesKt.getValueParameterTypesFromFunctionType(var2).iterator();

      for (int var14 = 0; var11.hasNext(); var14++) {
         TypeProjection var17 = (TypeProjection)var11.next();
         if (var14 > 0) {
            var1.append(", ");
         }

         Name var16;
         if (this.getParameterNamesInFunctionalTypes()) {
            var9 = var17.getType();
            Intrinsics.checkNotNullExpressionValue(var9, "typeProjection.type");
            var16 = FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var9);
         } else {
            var16 = null;
         }

         if (var16 != null) {
            var1.append(this.renderName(var16, false));
            var1.append(": ");
         }

         var1.append(this.renderTypeProjection(var17));
      }

      var1.append(") ");
      var1.append(this.arrow());
      var1.append(" ");
      this.renderNormalizedType(var1, FunctionTypesKt.getReturnTypeFromFunctionType(var2));
      if (var12) {
         var1.append(")");
      }

      if (var8) {
         var1.append("?");
      }
   }

   private final void renderInitializer(VariableDescriptor var1, StringBuilder var2) {
      if (this.getIncludePropertyConstant()) {
         ConstantValue var3 = var1.getCompileTimeInitializer();
         if (var3 != null) {
            var2.append(" = ");
            var2.append(this.escape(this.renderConstant(var3)));
         }
      }
   }

   private final String renderKeyword(String var1) {
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         if (this.getBoldOnlyForNamesInHtml()) {
            var4 = var1;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("<b>");
            var5.append(var1);
            var5.append("</b>");
            var4 = var5.toString();
         }
      }

      return var4;
   }

   private final void renderMemberKind(CallableMemberDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND)) {
         if (this.getVerbose() && var1.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            var2.append("/*");
            var2.append(CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(var1.getKind().name()));
            var2.append("*/ ");
         }
      }
   }

   private final void renderMemberModifiers(MemberDescriptor var1, StringBuilder var2) {
      this.renderModifier(var2, var1.isExternal(), "external");
      boolean var3 = this.getModifiers().contains(DescriptorRendererModifier.EXPECT);
      boolean var4 = true;
      if (var3 && var1.isExpect()) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.renderModifier(var2, var3, "expect");
      if (this.getModifiers().contains(DescriptorRendererModifier.ACTUAL) && var1.isActual()) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.renderModifier(var2, var3, "actual");
   }

   private final void renderModality(Modality var1, StringBuilder var2, Modality var3) {
      if (this.getRenderDefaultModality() || var1 != var3) {
         this.renderModifier(
            var2, this.getModifiers().contains(DescriptorRendererModifier.MODALITY), CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(var1.name())
         );
      }
   }

   private final void renderModalityForCallable(CallableMemberDescriptor var1, StringBuilder var2) {
      if (!DescriptorUtils.isTopLevelDeclaration(var1) || var1.getModality() != Modality.FINAL) {
         if (this.getOverrideRenderingPolicy() == OverrideRenderingPolicy.RENDER_OVERRIDE
            && var1.getModality() == Modality.OPEN
            && this.overridesSomething(var1)) {
            return;
         }

         Modality var3 = var1.getModality();
         Intrinsics.checkNotNullExpressionValue(var3, "callable.modality");
         this.renderModality(var3, var2, this.implicitModalityWithoutExtensions(var1));
      }
   }

   private final void renderModifier(StringBuilder var1, boolean var2, String var3) {
      if (var2) {
         var1.append(this.renderKeyword(var3));
         var1.append(" ");
      }
   }

   private final void renderName(DeclarationDescriptor var1, StringBuilder var2, boolean var3) {
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
      var2.append(this.renderName(var4, var3));
   }

   private final void renderNormalizedType(StringBuilder var1, KotlinType var2) {
      UnwrappedType var3 = var2.unwrap();
      AbbreviatedType var4;
      if (var3 instanceof AbbreviatedType) {
         var4 = (AbbreviatedType)var3;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         if (this.getRenderTypeExpansions()) {
            this.renderNormalizedTypeAsIs(var1, var4.getExpandedType());
         } else {
            this.renderNormalizedTypeAsIs(var1, var4.getAbbreviation());
            if (this.getRenderUnabbreviatedType()) {
               this.renderAbbreviatedTypeExpansion(var1, var4);
            }
         }
      } else {
         this.renderNormalizedTypeAsIs(var1, var2);
      }
   }

   private final void renderNormalizedTypeAsIs(StringBuilder var1, KotlinType var2) {
      if (var2 instanceof WrappedType && this.getDebugMode() && !((WrappedType)var2).isComputed()) {
         var1.append("<Not computed yet>");
      } else {
         UnwrappedType var3 = var2.unwrap();
         if (var3 instanceof FlexibleType) {
            var1.append(((FlexibleType)var3).render(this, this));
         } else if (var3 instanceof SimpleType) {
            this.renderSimpleType(var1, (SimpleType)var3);
         }
      }
   }

   private final void renderOverride(CallableMemberDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.OVERRIDE)) {
         if (this.overridesSomething(var1) && this.getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            this.renderModifier(var2, true, "override");
            if (this.getVerbose()) {
               var2.append("/*");
               var2.append(var1.getOverriddenDescriptors().size());
               var2.append("*/ ");
            }
         }
      }
   }

   private final void renderPackageFragment(PackageFragmentDescriptor var1, StringBuilder var2) {
      this.renderPackageHeader(var1.getFqName(), "package-fragment", var2);
      if (this.getDebugMode()) {
         var2.append(" in ");
         this.renderName(var1.getContainingDeclaration(), var2, false);
      }
   }

   private final void renderPackageHeader(FqName var1, String var2, StringBuilder var3) {
      var3.append(this.renderKeyword(var2));
      FqNameUnsafe var5 = var1.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var5, "fqName.toUnsafe()");
      String var6 = this.renderFqName(var5);
      boolean var4;
      if (var6.length() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var3.append(" ");
         var3.append(var6);
      }
   }

   private final void renderPackageView(PackageViewDescriptor var1, StringBuilder var2) {
      this.renderPackageHeader(var1.getFqName(), "package", var2);
      if (this.getDebugMode()) {
         var2.append(" in context of ");
         this.renderName(var1.getModule(), var2, false);
      }
   }

   private final void renderPossiblyInnerType(StringBuilder var1, PossiblyInnerType var2) {
      PossiblyInnerType var3 = var2.getOuterType();
      StringBuilder var4;
      if (var3 == null) {
         var4 = null;
      } else {
         this.renderPossiblyInnerType(var1, var3);
         var1.append('.');
         Name var5 = var2.getClassifierDescriptor().getName();
         Intrinsics.checkNotNullExpressionValue(var5, "possiblyInnerType.classifierDescriptor.name");
         var1.append(this.renderName(var5, false));
         var4 = var1;
      }

      if (var4 == null) {
         TypeConstructor var6 = var2.getClassifierDescriptor().getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var6, "possiblyInnerType.classifierDescriptor.typeConstructor");
         var1.append(this.renderTypeConstructor(var6));
      }

      var1.append(this.renderTypeArguments(var2.getArguments()));
   }

   private final void renderProperty(PropertyDescriptor var1, StringBuilder var2) {
      if (!this.getStartFromName()) {
         if (!this.getStartFromDeclarationKeyword()) {
            this.renderPropertyAnnotations(var1, var2);
            DescriptorVisibility var5 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var5, "property.visibility");
            this.renderVisibility(var5, var2);
            boolean var3 = this.getModifiers().contains(DescriptorRendererModifier.CONST);
            boolean var4 = false;
            if (var3 && var1.isConst()) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.renderModifier(var2, var3, "const");
            this.renderMemberModifiers(var1, var2);
            CallableMemberDescriptor var9 = var1;
            this.renderModalityForCallable(var9, var2);
            this.renderOverride(var9, var2);
            var3 = var4;
            if (this.getModifiers().contains(DescriptorRendererModifier.LATEINIT)) {
               var3 = var4;
               if (var1.isLateInit()) {
                  var3 = true;
               }
            }

            this.renderModifier(var2, var3, "lateinit");
            this.renderMemberKind(var9, var2);
         }

         renderValVarPrefix$default(this, var1, var2, false, 4, null);
         List var10 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var10, "property.typeParameters");
         this.renderTypeParameters(var10, var2, true);
         this.renderReceiver(var1, var2);
      }

      this.renderName(var1, var2, true);
      var2.append(": ");
      KotlinType var11 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var11, "property.type");
      var2.append(this.renderType(var11));
      this.renderReceiverAfterName(var1, var2);
      this.renderInitializer(var1, var2);
      List var6 = var1.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var6, "property.typeParameters");
      this.renderWhereSuffix(var6, var2);
   }

   private final void renderPropertyAnnotations(PropertyDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
         renderAnnotations$default(this, var2, var1, null, 2, null);
         FieldDescriptor var3 = var1.getBackingField();
         if (var3 != null) {
            this.renderAnnotations(var2, var3, AnnotationUseSiteTarget.FIELD);
         }

         var3 = var1.getDelegateField();
         if (var3 != null) {
            this.renderAnnotations(var2, var3, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
         }

         if (this.getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
            PropertyGetterDescriptor var8 = var1.getGetter();
            if (var8 != null) {
               this.renderAnnotations(var2, var8, AnnotationUseSiteTarget.PROPERTY_GETTER);
            }

            PropertySetterDescriptor var4 = var1.getSetter();
            if (var4 != null) {
               this.renderAnnotations(var2, var4, AnnotationUseSiteTarget.PROPERTY_SETTER);
               List var5 = var4.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var5, "setter.valueParameters");
               ValueParameterDescriptor var6 = CollectionsKt.single(var5);
               Intrinsics.checkNotNullExpressionValue(var6, "it");
               this.renderAnnotations(var2, var6, AnnotationUseSiteTarget.SETTER_PARAMETER);
            }
         }
      }
   }

   private final void renderReceiver(CallableDescriptor var1, StringBuilder var2) {
      ReceiverParameterDescriptor var5 = var1.getExtensionReceiverParameter();
      if (var5 != null) {
         this.renderAnnotations(var2, var5, AnnotationUseSiteTarget.RECEIVER);
         KotlinType var4 = var5.getType();
         Intrinsics.checkNotNullExpressionValue(var4, "receiver.type");
         String var3 = this.renderType(var4);
         String var6 = var3;
         if (this.shouldRenderAsPrettyFunctionType(var4)) {
            var6 = var3;
            if (!TypeUtils.isNullableType(var4)) {
               StringBuilder var7 = new StringBuilder();
               var7.append('(');
               var7.append(var3);
               var7.append(')');
               var6 = var7.toString();
            }
         }

         var2.append(var6);
         var2.append(".");
      }
   }

   private final void renderReceiverAfterName(CallableDescriptor var1, StringBuilder var2) {
      if (this.getReceiverAfterName()) {
         ReceiverParameterDescriptor var3 = var1.getExtensionReceiverParameter();
         if (var3 != null) {
            var2.append(" on ");
            KotlinType var4 = var3.getType();
            Intrinsics.checkNotNullExpressionValue(var4, "receiver.type");
            var2.append(this.renderType(var4));
         }
      }
   }

   private final void renderSimpleType(StringBuilder var1, SimpleType var2) {
      if (!Intrinsics.areEqual(var2, TypeUtils.CANT_INFER_FUNCTION_PARAM_TYPE)) {
         KotlinType var3 = var2;
         if (!TypeUtils.isDontCarePlaceholder(var3)) {
            if (ErrorUtils.isUninferredParameter(var3)) {
               if (this.getUninferredTypeParameterAsName()) {
                  String var4 = ((ErrorUtils.UninferredParameterTypeConstructor)var2.getConstructor()).getTypeParameterDescriptor().getName().toString();
                  Intrinsics.checkNotNullExpressionValue(
                     var4, "type.constructor as UninferredParameterTypeConstructor).typeParameterDescriptor.name.toString()"
                  );
                  var1.append(this.renderError(var4));
               } else {
                  var1.append("???");
               }

               return;
            }

            if (KotlinTypeKt.isError(var3)) {
               this.renderDefaultType(var1, var3);
               return;
            }

            if (this.shouldRenderAsPrettyFunctionType(var3)) {
               this.renderFunctionType(var1, var3);
            } else {
               this.renderDefaultType(var1, var3);
            }

            return;
         }
      }

      var1.append("???");
   }

   private final void renderSpaceIfNeeded(StringBuilder var1) {
      int var2 = var1.length();
      if (var2 == 0 || var1.charAt(var2 - 1) != ' ') {
         var1.append(' ');
      }
   }

   private final void renderSuperTypes(ClassDescriptor var1, StringBuilder var2) {
      if (!this.getWithoutSuperTypes()) {
         if (!KotlinBuiltIns.isNothing(var1.getDefaultType())) {
            Collection var3 = var1.getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var3, "klass.typeConstructor.supertypes");
            if (!var3.isEmpty() && (var3.size() != 1 || !KotlinBuiltIns.isAnyOrNullableAny((KotlinType)var3.iterator().next()))) {
               this.renderSpaceIfNeeded(var2);
               var2.append(": ");
               CollectionsKt.joinTo$default(var3, var2, ", ", null, null, 0, null, (Function1)(new Function1<KotlinType, CharSequence>(this) {
                  final DescriptorRendererImpl this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final CharSequence invoke(KotlinType var1) {
                     DescriptorRendererImpl var2 = this.this$0;
                     Intrinsics.checkNotNullExpressionValue(var1, "it");
                     return var2.renderType(var1);
                  }
               }), 60, null);
            }
         }
      }
   }

   private final void renderSuspendModifier(FunctionDescriptor var1, StringBuilder var2) {
      this.renderModifier(var2, var1.isSuspend(), "suspend");
   }

   private final void renderTypeAlias(TypeAliasDescriptor var1, StringBuilder var2) {
      renderAnnotations$default(this, var2, var1, null, 2, null);
      DescriptorVisibility var3 = var1.getVisibility();
      Intrinsics.checkNotNullExpressionValue(var3, "typeAlias.visibility");
      this.renderVisibility(var3, var2);
      this.renderMemberModifiers(var1, var2);
      var2.append(this.renderKeyword("typealias"));
      var2.append(" ");
      this.renderName(var1, var2, true);
      List var4 = var1.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "typeAlias.declaredTypeParameters");
      this.renderTypeParameters(var4, var2, false);
      this.renderCapturedTypeParametersIfRequired(var1, var2);
      var2.append(" = ");
      var2.append(this.renderType(var1.getUnderlyingType()));
   }

   private final void renderTypeConstructorAndArguments(StringBuilder var1, KotlinType var2, TypeConstructor var3) {
      PossiblyInnerType var4 = TypeParameterUtilsKt.buildPossiblyInnerType(var2);
      if (var4 == null) {
         var1.append(this.renderTypeConstructor(var3));
         var1.append(this.renderTypeArguments(var2.getArguments()));
      } else {
         this.renderPossiblyInnerType(var1, var4);
      }
   }

   private final void renderTypeParameter(TypeParameterDescriptor var1, StringBuilder var2, boolean var3) {
      if (var3) {
         var2.append(this.lt());
      }

      if (this.getVerbose()) {
         var2.append("/*");
         var2.append(var1.getIndex());
         var2.append("*/ ");
      }

      this.renderModifier(var2, var1.isReified(), "reified");
      String var7 = var1.getVariance().getLabel();
      int var5 = var7.length();
      boolean var4 = true;
      boolean var6;
      if (var5 > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.renderModifier(var2, var6, var7);
      renderAnnotations$default(this, var2, var1, null, 2, null);
      this.renderName(var1, var2, var3);
      var5 = var1.getUpperBounds().size();
      if ((var5 <= 1 || var3) && var5 != 1) {
         if (var3) {
            for (KotlinType var11 : var1.getUpperBounds()) {
               if (!KotlinBuiltIns.isDefaultBound(var11)) {
                  if (var4) {
                     var2.append(" : ");
                  } else {
                     var2.append(" & ");
                  }

                  Intrinsics.checkNotNullExpressionValue(var11, "upperBound");
                  var2.append(this.renderType(var11));
                  var4 = false;
               }
            }
         }
      } else {
         KotlinType var8 = var1.getUpperBounds().iterator().next();
         if (!KotlinBuiltIns.isDefaultBound(var8)) {
            var2.append(" : ");
            Intrinsics.checkNotNullExpressionValue(var8, "upperBound");
            var2.append(this.renderType(var8));
         }
      }

      if (var3) {
         var2.append(this.gt());
      }
   }

   private final void renderTypeParameterList(StringBuilder var1, List<? extends TypeParameterDescriptor> var2) {
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         this.renderTypeParameter((TypeParameterDescriptor)var3.next(), var1, false);
         if (var3.hasNext()) {
            var1.append(", ");
         }
      }
   }

   private final void renderTypeParameters(List<? extends TypeParameterDescriptor> var1, StringBuilder var2, boolean var3) {
      if (!this.getWithoutTypeParameters()) {
         if (var1.isEmpty() ^ true) {
            var2.append(this.lt());
            this.renderTypeParameterList(var2, var1);
            var2.append(this.gt());
            if (var3) {
               var2.append(" ");
            }
         }
      }
   }

   private final void renderValVarPrefix(VariableDescriptor var1, StringBuilder var2, boolean var3) {
      if (var3 || !(var1 instanceof ValueParameterDescriptor)) {
         String var4;
         if (var1.isVar()) {
            var4 = "var";
         } else {
            var4 = "val";
         }

         var2.append(this.renderKeyword(var4));
         var2.append(" ");
      }
   }

   private final void renderValueParameter(ValueParameterDescriptor var1, boolean var2, StringBuilder var3, boolean var4) {
      if (var4) {
         var3.append(this.renderKeyword("value-parameter"));
         var3.append(" ");
      }

      if (this.getVerbose()) {
         var3.append("/*");
         var3.append(var1.getIndex());
         var3.append("*/ ");
      }

      boolean var6;
      boolean var12;
      label46: {
         renderAnnotations$default(this, var3, var1, null, 2, null);
         this.renderModifier(var3, var1.isCrossinline(), "crossinline");
         this.renderModifier(var3, var1.isNoinline(), "noinline");
         var12 = this.getRenderPrimaryConstructorParametersAsProperties();
         var6 = false;
         if (var12) {
            CallableDescriptor var8 = var1.getContainingDeclaration();
            var12 = var8 instanceof ClassConstructorDescriptor;
            Object var9 = null;
            ClassConstructorDescriptor var13;
            if (var12) {
               var13 = (ClassConstructorDescriptor)var8;
            } else {
               var13 = null;
            }

            Boolean var14;
            if (var13 == null) {
               var14 = (Boolean)var9;
            } else {
               var14 = var13.isPrimary();
            }

            if (Intrinsics.areEqual(var14, true)) {
               var12 = true;
               break label46;
            }
         }

         var12 = false;
      }

      if (var12) {
         this.renderModifier(var3, this.getActualPropertiesInPrimaryConstructor(), "actual");
      }

      this.renderVariable(var1, var2, var3, var4, var12);
      boolean var5 = var6;
      if (this.getDefaultParameterValueRenderer() != null) {
         if (this.getDebugMode()) {
            var2 = var1.declaresDefaultValue();
         } else {
            var2 = DescriptorUtilsKt.declaresOrInheritsDefaultValue(var1);
         }

         var5 = var6;
         if (var2) {
            var5 = true;
         }
      }

      if (var5) {
         Function1 var15 = this.getDefaultParameterValueRenderer();
         Intrinsics.checkNotNull(var15);
         var3.append(Intrinsics.stringPlus(" = ", var15.invoke(var1)));
      }
   }

   private final void renderValueParameters(Collection<? extends ValueParameterDescriptor> var1, boolean var2, StringBuilder var3) {
      var2 = this.shouldRenderParameterNames(var2);
      int var5 = var1.size();
      this.getValueParametersHandler().appendBeforeValueParameters(var5, var3);
      Iterator var7 = var1.iterator();

      for (int var4 = 0; var7.hasNext(); var4++) {
         ValueParameterDescriptor var6 = (ValueParameterDescriptor)var7.next();
         this.getValueParametersHandler().appendBeforeValueParameter(var6, var4, var5, var3);
         this.renderValueParameter(var6, var2, var3, false);
         this.getValueParametersHandler().appendAfterValueParameter(var6, var4, var5, var3);
      }

      this.getValueParametersHandler().appendAfterValueParameters(var5, var3);
   }

   private final void renderVariable(VariableDescriptor var1, boolean var2, StringBuilder var3, boolean var4, boolean var5) {
      KotlinType var9 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var9, "variable.type");
      boolean var6 = var1 instanceof ValueParameterDescriptor;
      Object var8 = null;
      ValueParameterDescriptor var7;
      if (var6) {
         var7 = (ValueParameterDescriptor)var1;
      } else {
         var7 = null;
      }

      KotlinType var11;
      if (var7 == null) {
         var11 = (KotlinType)var8;
      } else {
         var11 = var7.getVarargElementType();
      }

      if (var11 == null) {
         var8 = var9;
      } else {
         var8 = var11;
      }

      if (var11 != null) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.renderModifier(var3, var6, "vararg");
      if (var5 || var4 && !this.getStartFromName()) {
         this.renderValVarPrefix(var1, var3, var5);
      }

      if (var2) {
         this.renderName(var1, var3, var4);
         var3.append(": ");
      }

      var3.append(this.renderType((KotlinType)var8));
      this.renderInitializer(var1, var3);
      if (this.getVerbose() && var11 != null) {
         var3.append(" /*");
         var3.append(this.renderType(var9));
         var3.append("*/");
      }
   }

   private final boolean renderVisibility(DescriptorVisibility var1, StringBuilder var2) {
      if (!this.getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
         return false;
      } else {
         DescriptorVisibility var3 = var1;
         if (this.getNormalizedVisibilities()) {
            var3 = var1.normalize();
         }

         if (!this.getRenderDefaultVisibility() && Intrinsics.areEqual(var3, DescriptorVisibilities.DEFAULT_VISIBILITY)) {
            return false;
         } else {
            var2.append(this.renderKeyword(var3.getInternalDisplayName()));
            var2.append(" ");
            return true;
         }
      }
   }

   private final void renderWhereSuffix(List<? extends TypeParameterDescriptor> var1, StringBuilder var2) {
      if (!this.getWithoutTypeParameters()) {
         ArrayList var3 = new ArrayList(0);

         for (TypeParameterDescriptor var4 : var1) {
            List var5 = var4.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(var5, "typeParameter.upperBounds");

            for (StringBuilder var7 : CollectionsKt.drop(var5, 1)) {
               Collection var12 = var3;
               KotlinType var9 = (KotlinType)var7;
               var7 = new StringBuilder();
               Name var8 = var4.getName();
               Intrinsics.checkNotNullExpressionValue(var8, "typeParameter.name");
               var7.append(this.renderName(var8, false));
               var7.append(" : ");
               Intrinsics.checkNotNullExpressionValue(var9, "it");
               var7.append(this.renderType(var9));
               var12.add(var7.toString());
            }

            Collection var11 = var3;
         }

         if (var3.isEmpty() ^ true) {
            var2.append(" ");
            var2.append(this.renderKeyword("where"));
            var2.append(" ");
            CollectionsKt.joinTo$default(var3, var2, ", ", null, null, 0, null, null, 124, null);
         }
      }
   }

   private final String replacePrefixes(String var1, String var2, String var3, String var4, String var5) {
      if (StringsKt.startsWith$default(var1, var2, false, 2, null) && StringsKt.startsWith$default(var3, var4, false, 2, null)) {
         int var6 = var2.length();
         Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
         var1 = var1.substring(var6);
         Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.String).substring(startIndex)");
         var6 = var4.length();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type java.lang.String");
         var2 = var3.substring(var6);
         Intrinsics.checkNotNullExpressionValue(var2, "(this as java.lang.String).substring(startIndex)");
         var3 = Intrinsics.stringPlus(var5, var1);
         if (Intrinsics.areEqual(var1, var2)) {
            return var3;
         }

         if (this.differsOnlyInNullability(var1, var2)) {
            return Intrinsics.stringPlus(var3, "!");
         }
      }

      return null;
   }

   private final boolean shouldRenderAsPrettyFunctionType(KotlinType var1) {
      boolean var5 = FunctionTypesKt.isBuiltinFunctionalType(var1);
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         boolean var2;
         label33: {
            Iterable var6 = var1.getArguments();
            if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
               Iterator var7 = var6.iterator();

               while (var7.hasNext()) {
                  if (((TypeProjection)var7.next()).isStarProjection()) {
                     var2 = false;
                     break label33;
                  }
               }
            }

            var2 = true;
         }

         var3 = var4;
         if (var2) {
            var3 = true;
         }
      }

      return var3;
   }

   private final boolean shouldRenderParameterNames(boolean var1) {
      ParameterNameRenderingPolicy var4 = this.getParameterNameRenderingPolicy();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$1[var4.ordinal()];
      boolean var3 = false;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            return var3;
         }

         if (var1) {
            return var3;
         }
      }

      return true;
   }

   public boolean getActualPropertiesInPrimaryConstructor() {
      return this.options.getActualPropertiesInPrimaryConstructor();
   }

   public boolean getAlwaysRenderModifiers() {
      return this.options.getAlwaysRenderModifiers();
   }

   @Override
   public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
      return this.options.getAnnotationArgumentsRenderingPolicy();
   }

   public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
      return this.options.getAnnotationFilter();
   }

   public boolean getBoldOnlyForNamesInHtml() {
      return this.options.getBoldOnlyForNamesInHtml();
   }

   public boolean getClassWithPrimaryConstructor() {
      return this.options.getClassWithPrimaryConstructor();
   }

   public ClassifierNamePolicy getClassifierNamePolicy() {
      return this.options.getClassifierNamePolicy();
   }

   @Override
   public boolean getDebugMode() {
      return this.options.getDebugMode();
   }

   public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
      return this.options.getDefaultParameterValueRenderer();
   }

   public boolean getEachAnnotationOnNewLine() {
      return this.options.getEachAnnotationOnNewLine();
   }

   @Override
   public boolean getEnhancedTypes() {
      return this.options.getEnhancedTypes();
   }

   public Set<FqName> getExcludedAnnotationClasses() {
      return this.options.getExcludedAnnotationClasses();
   }

   @Override
   public Set<FqName> getExcludedTypeAnnotationClasses() {
      return this.options.getExcludedTypeAnnotationClasses();
   }

   public boolean getIncludeAdditionalModifiers() {
      return this.options.getIncludeAdditionalModifiers();
   }

   public boolean getIncludeAnnotationArguments() {
      return this.options.getIncludeAnnotationArguments();
   }

   public boolean getIncludeEmptyAnnotationArguments() {
      return this.options.getIncludeEmptyAnnotationArguments();
   }

   public boolean getIncludePropertyConstant() {
      return this.options.getIncludePropertyConstant();
   }

   public boolean getInformativeErrorType() {
      return this.options.getInformativeErrorType();
   }

   public Set<DescriptorRendererModifier> getModifiers() {
      return this.options.getModifiers();
   }

   public boolean getNormalizedVisibilities() {
      return this.options.getNormalizedVisibilities();
   }

   public final DescriptorRendererOptionsImpl getOptions() {
      return this.options;
   }

   public OverrideRenderingPolicy getOverrideRenderingPolicy() {
      return this.options.getOverrideRenderingPolicy();
   }

   public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
      return this.options.getParameterNameRenderingPolicy();
   }

   public boolean getParameterNamesInFunctionalTypes() {
      return this.options.getParameterNamesInFunctionalTypes();
   }

   public boolean getPresentableUnresolvedTypes() {
      return this.options.getPresentableUnresolvedTypes();
   }

   public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
      return this.options.getPropertyAccessorRenderingPolicy();
   }

   public boolean getReceiverAfterName() {
      return this.options.getReceiverAfterName();
   }

   public boolean getRenderCompanionObjectName() {
      return this.options.getRenderCompanionObjectName();
   }

   public boolean getRenderConstructorDelegation() {
      return this.options.getRenderConstructorDelegation();
   }

   public boolean getRenderConstructorKeyword() {
      return this.options.getRenderConstructorKeyword();
   }

   public boolean getRenderDefaultAnnotationArguments() {
      return this.options.getRenderDefaultAnnotationArguments();
   }

   public boolean getRenderDefaultModality() {
      return this.options.getRenderDefaultModality();
   }

   public boolean getRenderDefaultVisibility() {
      return this.options.getRenderDefaultVisibility();
   }

   public boolean getRenderPrimaryConstructorParametersAsProperties() {
      return this.options.getRenderPrimaryConstructorParametersAsProperties();
   }

   public boolean getRenderTypeExpansions() {
      return this.options.getRenderTypeExpansions();
   }

   public boolean getRenderUnabbreviatedType() {
      return this.options.getRenderUnabbreviatedType();
   }

   public boolean getSecondaryConstructorsAsPrimary() {
      return this.options.getSecondaryConstructorsAsPrimary();
   }

   public boolean getStartFromDeclarationKeyword() {
      return this.options.getStartFromDeclarationKeyword();
   }

   public boolean getStartFromName() {
      return this.options.getStartFromName();
   }

   public RenderingFormat getTextFormat() {
      return this.options.getTextFormat();
   }

   public Function1<KotlinType, KotlinType> getTypeNormalizer() {
      return this.options.getTypeNormalizer();
   }

   public boolean getUninferredTypeParameterAsName() {
      return this.options.getUninferredTypeParameterAsName();
   }

   public boolean getUnitReturnType() {
      return this.options.getUnitReturnType();
   }

   public DescriptorRenderer.ValueParametersHandler getValueParametersHandler() {
      return this.options.getValueParametersHandler();
   }

   public boolean getVerbose() {
      return this.options.getVerbose();
   }

   public boolean getWithDefinedIn() {
      return this.options.getWithDefinedIn();
   }

   public boolean getWithSourceFileForTopLevel() {
      return this.options.getWithSourceFileForTopLevel();
   }

   public boolean getWithoutReturnType() {
      return this.options.getWithoutReturnType();
   }

   public boolean getWithoutSuperTypes() {
      return this.options.getWithoutSuperTypes();
   }

   public boolean getWithoutTypeParameters() {
      return this.options.getWithoutTypeParameters();
   }

   @Override
   public String render(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "declarationDescriptor");
      StringBuilder var2 = new StringBuilder();
      var1.accept(new DescriptorRendererImpl.RenderDeclarationDescriptorVisitor(this), var2);
      if (this.getWithDefinedIn()) {
         this.appendDefinedIn(var2, var1);
      }

      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   @Override
   public String renderAnnotation(AnnotationDescriptor var1, AnnotationUseSiteTarget var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      StringBuilder var3 = new StringBuilder();
      var3.append('@');
      if (var2 != null) {
         var3.append(Intrinsics.stringPlus(var2.getRenderName(), ":"));
      }

      KotlinType var6 = var1.getType();
      var3.append(this.renderType(var6));
      if (this.getIncludeAnnotationArguments()) {
         List var4 = this.renderAndSortAnnotationArguments(var1);
         if (this.getIncludeEmptyAnnotationArguments() || var4.isEmpty() ^ true) {
            CollectionsKt.joinTo$default(var4, var3, ", ", "(", ")", 0, null, null, 112, null);
         }
      }

      if (this.getVerbose() && (KotlinTypeKt.isError(var6) || var6.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor)) {
         var3.append(" /* annotation class not found */");
      }

      String var5 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var5, "StringBuilder().apply(builderAction).toString()");
      return var5;
   }

   public String renderClassifierName(ClassifierDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      String var2;
      if (ErrorUtils.isError(var1)) {
         var2 = var1.getTypeConstructor().toString();
      } else {
         var2 = this.getClassifierNamePolicy().renderClassifier(var1, this);
      }

      return var2;
   }

   @Override
   public String renderFlexibleType(String var1, String var2, KotlinBuiltIns var3) {
      Intrinsics.checkNotNullParameter(var1, "lowerRendered");
      Intrinsics.checkNotNullParameter(var2, "upperRendered");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      if (this.differsOnlyInNullability(var1, var2)) {
         if (StringsKt.startsWith$default(var2, "(", false, 2, null)) {
            StringBuilder var8 = new StringBuilder();
            var8.append('(');
            var8.append(var1);
            var8.append(")!");
            return var8.toString();
         } else {
            return Intrinsics.stringPlus(var1, "!");
         }
      } else {
         ClassifierNamePolicy var5 = this.getClassifierNamePolicy();
         ClassDescriptor var4 = var3.getCollection();
         Intrinsics.checkNotNullExpressionValue(var4, "builtIns.collection");
         ClassifierDescriptor var6 = var4;
         DescriptorRenderer var13 = this;
         String var14 = StringsKt.substringBefore$default(var5.renderClassifier(var6, var13), "Collection", null, 2, null);
         String var7 = Intrinsics.stringPlus(var14, "Mutable");
         StringBuilder var17 = new StringBuilder();
         var17.append(var14);
         var17.append('(');
         var17.append("Mutable");
         var17.append(')');
         String var18 = this.replacePrefixes(var1, var7, var2, var14, var17.toString());
         if (var18 != null) {
            return var18;
         } else {
            String var15 = this.replacePrefixes(
               var1,
               Intrinsics.stringPlus(var14, "MutableMap.MutableEntry"),
               var2,
               Intrinsics.stringPlus(var14, "Map.Entry"),
               Intrinsics.stringPlus(var14, "(Mutable)Map.(Mutable)Entry")
            );
            if (var15 != null) {
               return var15;
            } else {
               var5 = this.getClassifierNamePolicy();
               ClassDescriptor var9 = var3.getArray();
               Intrinsics.checkNotNullExpressionValue(var9, "builtIns.array");
               String var10 = StringsKt.substringBefore$default(var5.renderClassifier(var9, var13), "Array", null, 2, null);
               String var11 = this.replacePrefixes(
                  var1,
                  Intrinsics.stringPlus(var10, this.escape("Array<")),
                  var2,
                  Intrinsics.stringPlus(var10, this.escape("Array<out ")),
                  Intrinsics.stringPlus(var10, this.escape("Array<(out) "))
               );
               if (var11 != null) {
                  return var11;
               } else {
                  StringBuilder var12 = new StringBuilder();
                  var12.append('(');
                  var12.append(var1);
                  var12.append("..");
                  var12.append(var2);
                  var12.append(')');
                  return var12.toString();
               }
            }
         }
      }
   }

   @Override
   public String renderFqName(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      List var2 = var1.pathSegments();
      Intrinsics.checkNotNullExpressionValue(var2, "fqName.pathSegments()");
      return this.renderFqName(var2);
   }

   public String renderMessage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("<i>");
         var5.append(var1);
         var5.append("</i>");
         var4 = var5.toString();
      }

      return var4;
   }

   @Override
   public String renderName(Name var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      String var3 = this.escape(RenderingUtilsKt.render(var1));
      String var4 = var3;
      if (this.getBoldOnlyForNamesInHtml()) {
         var4 = var3;
         if (this.getTextFormat() == RenderingFormat.HTML) {
            var4 = var3;
            if (var2) {
               StringBuilder var5 = new StringBuilder();
               var5.append("<b>");
               var5.append(var3);
               var5.append("</b>");
               var4 = var5.toString();
            }
         }
      }

      return var4;
   }

   @Override
   public String renderType(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      StringBuilder var2 = new StringBuilder();
      this.renderNormalizedType(var2, this.getTypeNormalizer().invoke(var1));
      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   public String renderTypeArguments(List<? extends TypeProjection> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeArguments");
      String var3;
      if (var1.isEmpty()) {
         var3 = "";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.lt());
         this.appendTypeProjections(var2, var1);
         var2.append(this.gt());
         var3 = var2.toString();
         Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      }

      return var3;
   }

   public String renderTypeConstructor(TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var1, "typeConstructor");
      ClassifierDescriptor var4 = var1.getDeclarationDescriptor();
      boolean var2 = var4 instanceof TypeParameterDescriptor;
      boolean var3 = true;
      if (var2) {
         var2 = true;
      } else {
         var2 = var4 instanceof ClassDescriptor;
      }

      if (var2) {
         var2 = var3;
      } else {
         var2 = var4 instanceof TypeAliasDescriptor;
      }

      String var5;
      if (var2) {
         var5 = this.renderClassifierName(var4);
      } else {
         if (var4 != null) {
            throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("Unexpected classifier: ", var4.getClass()).toString()));
         }

         var5 = var1.toString();
      }

      return var5;
   }

   @Override
   public String renderTypeProjection(TypeProjection var1) {
      Intrinsics.checkNotNullParameter(var1, "typeProjection");
      StringBuilder var2 = new StringBuilder();
      this.appendTypeProjections(var2, CollectionsKt.listOf(var1));
      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   @Override
   public void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setAnnotationArgumentsRenderingPolicy(var1);
   }

   @Override
   public void setClassifierNamePolicy(ClassifierNamePolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setClassifierNamePolicy(var1);
   }

   @Override
   public void setDebugMode(boolean var1) {
      this.options.setDebugMode(var1);
   }

   @Override
   public void setExcludedTypeAnnotationClasses(Set<FqName> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setExcludedTypeAnnotationClasses(var1);
   }

   @Override
   public void setModifiers(Set<? extends DescriptorRendererModifier> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setModifiers(var1);
   }

   @Override
   public void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setParameterNameRenderingPolicy(var1);
   }

   @Override
   public void setReceiverAfterName(boolean var1) {
      this.options.setReceiverAfterName(var1);
   }

   @Override
   public void setRenderCompanionObjectName(boolean var1) {
      this.options.setRenderCompanionObjectName(var1);
   }

   @Override
   public void setStartFromName(boolean var1) {
      this.options.setStartFromName(var1);
   }

   @Override
   public void setTextFormat(RenderingFormat var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setTextFormat(var1);
   }

   @Override
   public void setVerbose(boolean var1) {
      this.options.setVerbose(var1);
   }

   @Override
   public void setWithDefinedIn(boolean var1) {
      this.options.setWithDefinedIn(var1);
   }

   @Override
   public void setWithoutSuperTypes(boolean var1) {
      this.options.setWithoutSuperTypes(var1);
   }

   @Override
   public void setWithoutTypeParameters(boolean var1) {
      this.options.setWithoutTypeParameters(var1);
   }

   private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder> {
      final DescriptorRendererImpl this$0;

      public RenderDeclarationDescriptorVisitor(DescriptorRendererImpl var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
      }

      private final void visitPropertyAccessorDescriptor(PropertyAccessorDescriptor var1, StringBuilder var2, String var3) {
         PropertyAccessorRenderingPolicy var5 = this.this$0.getPropertyAccessorRenderingPolicy();
         int var4 = DescriptorRendererImpl.RenderDeclarationDescriptorVisitor.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
         if (var4 != 1) {
            if (var4 == 2) {
               this.visitFunctionDescriptor(var1, var2);
            }
         } else {
            this.this$0.renderAccessorModifiers(var1, var2);
            var2.append(Intrinsics.stringPlus(var3, " for "));
            DescriptorRendererImpl var7 = this.this$0;
            PropertyDescriptor var6 = var1.getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(var6, "descriptor.correspondingProperty");
            var7.renderProperty(var6, var2);
         }
      }

      public void visitClassDescriptor(ClassDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderClass(var1, var2);
      }

      public void visitConstructorDescriptor(ConstructorDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "constructorDescriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderConstructor(var1, var2);
      }

      public void visitFunctionDescriptor(FunctionDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderFunction(var1, var2);
      }

      public void visitModuleDeclaration(ModuleDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderName(var1, var2, true);
      }

      public void visitPackageFragmentDescriptor(PackageFragmentDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderPackageFragment(var1, var2);
      }

      public void visitPackageViewDescriptor(PackageViewDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderPackageView(var1, var2);
      }

      public void visitPropertyDescriptor(PropertyDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderProperty(var1, var2);
      }

      public void visitPropertyGetterDescriptor(PropertyGetterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.visitPropertyAccessorDescriptor(var1, var2, "getter");
      }

      public void visitPropertySetterDescriptor(PropertySetterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.visitPropertyAccessorDescriptor(var1, var2, "setter");
      }

      public void visitReceiverParameterDescriptor(ReceiverParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         var2.append(var1.getName());
      }

      public void visitTypeAliasDescriptor(TypeAliasDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderTypeAlias(var1, var2);
      }

      public void visitTypeParameterDescriptor(TypeParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderTypeParameter(var1, var2, true);
      }

      public void visitValueParameterDescriptor(ValueParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderValueParameter(var1, true, var2, true);
      }
   }
}
