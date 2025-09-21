package kotlin.reflect.jvm.internal.impl.renderer;

import java.lang.reflect.Field;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.StringsKt;

public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions {
   static final KProperty<Object>[] $$delegatedProperties;
   private final ReadWriteProperty actualPropertiesInPrimaryConstructor$delegate;
   private final ReadWriteProperty alwaysRenderModifiers$delegate;
   private final ReadWriteProperty annotationArgumentsRenderingPolicy$delegate;
   private final ReadWriteProperty annotationFilter$delegate;
   private final ReadWriteProperty boldOnlyForNamesInHtml$delegate;
   private final ReadWriteProperty classWithPrimaryConstructor$delegate;
   private final ReadWriteProperty classifierNamePolicy$delegate = this.property(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.INSTANCE);
   private final ReadWriteProperty debugMode$delegate;
   private final ReadWriteProperty defaultParameterValueRenderer$delegate;
   private final ReadWriteProperty eachAnnotationOnNewLine$delegate;
   private final ReadWriteProperty enhancedTypes$delegate;
   private final ReadWriteProperty excludedAnnotationClasses$delegate;
   private final ReadWriteProperty excludedTypeAnnotationClasses$delegate;
   private final ReadWriteProperty includeAdditionalModifiers$delegate;
   private final ReadWriteProperty includePropertyConstant$delegate;
   private final ReadWriteProperty informativeErrorType$delegate;
   private boolean isLocked;
   private final ReadWriteProperty modifiers$delegate;
   private final ReadWriteProperty normalizedVisibilities$delegate;
   private final ReadWriteProperty overrideRenderingPolicy$delegate;
   private final ReadWriteProperty parameterNameRenderingPolicy$delegate;
   private final ReadWriteProperty parameterNamesInFunctionalTypes$delegate;
   private final ReadWriteProperty presentableUnresolvedTypes$delegate;
   private final ReadWriteProperty propertyAccessorRenderingPolicy$delegate;
   private final ReadWriteProperty receiverAfterName$delegate;
   private final ReadWriteProperty renderCompanionObjectName$delegate;
   private final ReadWriteProperty renderConstructorDelegation$delegate;
   private final ReadWriteProperty renderConstructorKeyword$delegate;
   private final ReadWriteProperty renderDefaultAnnotationArguments$delegate;
   private final ReadWriteProperty renderDefaultModality$delegate;
   private final ReadWriteProperty renderDefaultVisibility$delegate;
   private final ReadWriteProperty renderFunctionContracts$delegate;
   private final ReadWriteProperty renderPrimaryConstructorParametersAsProperties$delegate;
   private final ReadWriteProperty renderTypeExpansions$delegate;
   private final ReadWriteProperty renderUnabbreviatedType$delegate;
   private final ReadWriteProperty secondaryConstructorsAsPrimary$delegate;
   private final ReadWriteProperty startFromDeclarationKeyword$delegate;
   private final ReadWriteProperty startFromName$delegate;
   private final ReadWriteProperty textFormat$delegate;
   private final ReadWriteProperty typeNormalizer$delegate;
   private final ReadWriteProperty uninferredTypeParameterAsName$delegate;
   private final ReadWriteProperty unitReturnType$delegate;
   private final ReadWriteProperty valueParametersHandler$delegate;
   private final ReadWriteProperty verbose$delegate;
   private final ReadWriteProperty withDefinedIn$delegate;
   private final ReadWriteProperty withSourceFileForTopLevel$delegate;
   private final ReadWriteProperty withoutReturnType$delegate;
   private final ReadWriteProperty withoutSuperTypes$delegate;
   private final ReadWriteProperty withoutTypeParameters$delegate;

   static {
      Class<DescriptorRendererOptionsImpl> var0 = DescriptorRendererOptionsImpl.class;
      $$delegatedProperties = new KProperty[]{
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;"
            )
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "withDefinedIn", "getWithDefinedIn()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "modifiers", "getModifiers()Ljava/util/Set;")),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "startFromName", "getStartFromName()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "debugMode", "getDebugMode()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "verbose", "getVerbose()Z")),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "unitReturnType", "getUnitReturnType()Z")),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "withoutReturnType", "getWithoutReturnType()Z")),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "enhancedTypes", "getEnhancedTypes()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "normalizedVisibilities", "getNormalizedVisibilities()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderDefaultModality", "getRenderDefaultModality()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "renderPrimaryConstructorParametersAsProperties",
               "getRenderPrimaryConstructorParametersAsProperties()Z"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "includePropertyConstant", "getIncludePropertyConstant()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "withoutTypeParameters", "getWithoutTypeParameters()Z")
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "withoutSuperTypes", "getWithoutSuperTypes()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "overrideRenderingPolicy",
               "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "valueParametersHandler",
               "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "parameterNameRenderingPolicy",
               "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;"
            )
         ),
         Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "receiverAfterName", "getReceiverAfterName()Z")),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "propertyAccessorRenderingPolicy",
               "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "annotationArgumentsRenderingPolicy",
               "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderTypeExpansions", "getRenderTypeExpansions()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z"
            )
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "renderFunctionContracts", "getRenderFunctionContracts()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")
         ),
         Reflection.mutableProperty1(
            new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "informativeErrorType", "getInformativeErrorType()Z")
         )
      };
   }

   public DescriptorRendererOptionsImpl() {
      Boolean var1 = true;
      this.withDefinedIn$delegate = this.property(var1);
      this.withSourceFileForTopLevel$delegate = this.property(var1);
      this.modifiers$delegate = this.property(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
      Boolean var2 = false;
      this.startFromName$delegate = this.property(var2);
      this.startFromDeclarationKeyword$delegate = this.property(var2);
      this.debugMode$delegate = this.property(var2);
      this.classWithPrimaryConstructor$delegate = this.property(var2);
      this.verbose$delegate = this.property(var2);
      this.unitReturnType$delegate = this.property(var1);
      this.withoutReturnType$delegate = this.property(var2);
      this.enhancedTypes$delegate = this.property(var2);
      this.normalizedVisibilities$delegate = this.property(var2);
      this.renderDefaultVisibility$delegate = this.property(var1);
      this.renderDefaultModality$delegate = this.property(var1);
      this.renderConstructorDelegation$delegate = this.property(var2);
      this.renderPrimaryConstructorParametersAsProperties$delegate = this.property(var2);
      this.actualPropertiesInPrimaryConstructor$delegate = this.property(var2);
      this.uninferredTypeParameterAsName$delegate = this.property(var2);
      this.includePropertyConstant$delegate = this.property(var2);
      this.withoutTypeParameters$delegate = this.property(var2);
      this.withoutSuperTypes$delegate = this.property(var2);
      this.typeNormalizer$delegate = this.property(<unrepresentable>.INSTANCE);
      this.defaultParameterValueRenderer$delegate = this.property(<unrepresentable>.INSTANCE);
      this.secondaryConstructorsAsPrimary$delegate = this.property(var1);
      this.overrideRenderingPolicy$delegate = this.property(OverrideRenderingPolicy.RENDER_OPEN);
      this.valueParametersHandler$delegate = this.property(DescriptorRenderer.ValueParametersHandler.DEFAULT.INSTANCE);
      this.textFormat$delegate = this.property(RenderingFormat.PLAIN);
      this.parameterNameRenderingPolicy$delegate = this.property(ParameterNameRenderingPolicy.ALL);
      this.receiverAfterName$delegate = this.property(var2);
      this.renderCompanionObjectName$delegate = this.property(var2);
      this.propertyAccessorRenderingPolicy$delegate = this.property(PropertyAccessorRenderingPolicy.DEBUG);
      this.renderDefaultAnnotationArguments$delegate = this.property(var2);
      this.eachAnnotationOnNewLine$delegate = this.property(var2);
      this.excludedAnnotationClasses$delegate = this.property(SetsKt.emptySet());
      this.excludedTypeAnnotationClasses$delegate = this.property(ExcludedTypeAnnotations.INSTANCE.getInternalAnnotationsForResolve());
      this.annotationFilter$delegate = this.property(null);
      this.annotationArgumentsRenderingPolicy$delegate = this.property(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS);
      this.alwaysRenderModifiers$delegate = this.property(var2);
      this.renderConstructorKeyword$delegate = this.property(var1);
      this.renderUnabbreviatedType$delegate = this.property(var1);
      this.renderTypeExpansions$delegate = this.property(var2);
      this.includeAdditionalModifiers$delegate = this.property(var1);
      this.parameterNamesInFunctionalTypes$delegate = this.property(var1);
      this.renderFunctionContracts$delegate = this.property(var2);
      this.presentableUnresolvedTypes$delegate = this.property(var2);
      this.boldOnlyForNamesInHtml$delegate = this.property(var2);
      this.informativeErrorType$delegate = this.property(var1);
   }

   private final <T> ReadWriteProperty<DescriptorRendererOptionsImpl, T> property(T var1) {
      Delegates var2 = Delegates.INSTANCE;
      return (ReadWriteProperty<DescriptorRendererOptionsImpl, T>)(new ObservableProperty<T>(var1, var1, this) {
         final Object $initialValue;
         final DescriptorRendererOptionsImpl this$0;

         {
            this.$initialValue = var1;
            this.this$0 = var3;
         }

         @Override
         protected boolean beforeChange(KProperty<?> var1, T var2, T var3) {
            Intrinsics.checkNotNullParameter(var1, "property");
            if (!this.this$0.isLocked()) {
               return true;
            } else {
               throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
         }
      });
   }

   public final DescriptorRendererOptionsImpl copy() {
      DescriptorRendererOptionsImpl var6 = new DescriptorRendererOptionsImpl();
      Field[] var5 = this.getClass().getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var5, "this::class.java.declaredFields");
      int var2 = var5.length;
      int var1 = 0;

      while (var1 < var2) {
         Field var4 = var5[var1];
         var1++;
         if ((var4.getModifiers() & 8) == 0) {
            var4.setAccessible(true);
            Object var3 = var4.get(this);
            if (var3 instanceof ObservableProperty) {
               var3 = (ObservableProperty)var3;
            } else {
               var3 = null;
            }

            if (var3 != null) {
               String var7 = var4.getName();
               Intrinsics.checkNotNullExpressionValue(var7, "field.name");
               StringsKt.startsWith$default(var7, "is", false, 2, null);
               KDeclarationContainer var11 = Reflection.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class);
               String var9 = var4.getName();
               String var8 = var4.getName();
               Intrinsics.checkNotNullExpressionValue(var8, "field.name");
               var4.set(
                  var6,
                  var6.property(
                     ((ObservableProperty)var3).getValue(
                        this, new PropertyReference1Impl(var11, var9, Intrinsics.stringPlus("get", StringsKt.capitalize(var8)))
                     )
                  )
               );
            }
         }
      }

      return var6;
   }

   public boolean getActualPropertiesInPrimaryConstructor() {
      return (Boolean)this.actualPropertiesInPrimaryConstructor$delegate.getValue(this, $$delegatedProperties[17]);
   }

   public boolean getAlwaysRenderModifiers() {
      return (Boolean)this.alwaysRenderModifiers$delegate.getValue(this, $$delegatedProperties[38]);
   }

   @Override
   public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
      return (AnnotationArgumentsRenderingPolicy)this.annotationArgumentsRenderingPolicy$delegate.getValue(this, $$delegatedProperties[37]);
   }

   public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
      return (Function1<AnnotationDescriptor, Boolean>)this.annotationFilter$delegate.getValue(this, $$delegatedProperties[36]);
   }

   public boolean getBoldOnlyForNamesInHtml() {
      return (Boolean)this.boldOnlyForNamesInHtml$delegate.getValue(this, $$delegatedProperties[46]);
   }

   public boolean getClassWithPrimaryConstructor() {
      return (Boolean)this.classWithPrimaryConstructor$delegate.getValue(this, $$delegatedProperties[7]);
   }

   public ClassifierNamePolicy getClassifierNamePolicy() {
      return (ClassifierNamePolicy)this.classifierNamePolicy$delegate.getValue(this, $$delegatedProperties[0]);
   }

   @Override
   public boolean getDebugMode() {
      return (Boolean)this.debugMode$delegate.getValue(this, $$delegatedProperties[6]);
   }

   public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
      return (Function1<ValueParameterDescriptor, String>)this.defaultParameterValueRenderer$delegate.getValue(this, $$delegatedProperties[23]);
   }

   public boolean getEachAnnotationOnNewLine() {
      return (Boolean)this.eachAnnotationOnNewLine$delegate.getValue(this, $$delegatedProperties[33]);
   }

   @Override
   public boolean getEnhancedTypes() {
      return (Boolean)this.enhancedTypes$delegate.getValue(this, $$delegatedProperties[11]);
   }

   public Set<FqName> getExcludedAnnotationClasses() {
      return (Set<FqName>)this.excludedAnnotationClasses$delegate.getValue(this, $$delegatedProperties[34]);
   }

   @Override
   public Set<FqName> getExcludedTypeAnnotationClasses() {
      return (Set<FqName>)this.excludedTypeAnnotationClasses$delegate.getValue(this, $$delegatedProperties[35]);
   }

   public boolean getIncludeAdditionalModifiers() {
      return (Boolean)this.includeAdditionalModifiers$delegate.getValue(this, $$delegatedProperties[42]);
   }

   public boolean getIncludeAnnotationArguments() {
      return DescriptorRendererOptions.DefaultImpls.getIncludeAnnotationArguments(this);
   }

   public boolean getIncludeEmptyAnnotationArguments() {
      return DescriptorRendererOptions.DefaultImpls.getIncludeEmptyAnnotationArguments(this);
   }

   public boolean getIncludePropertyConstant() {
      return (Boolean)this.includePropertyConstant$delegate.getValue(this, $$delegatedProperties[19]);
   }

   public boolean getInformativeErrorType() {
      return (Boolean)this.informativeErrorType$delegate.getValue(this, $$delegatedProperties[47]);
   }

   public Set<DescriptorRendererModifier> getModifiers() {
      return (Set<DescriptorRendererModifier>)this.modifiers$delegate.getValue(this, $$delegatedProperties[3]);
   }

   public boolean getNormalizedVisibilities() {
      return (Boolean)this.normalizedVisibilities$delegate.getValue(this, $$delegatedProperties[12]);
   }

   public OverrideRenderingPolicy getOverrideRenderingPolicy() {
      return (OverrideRenderingPolicy)this.overrideRenderingPolicy$delegate.getValue(this, $$delegatedProperties[25]);
   }

   public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
      return (ParameterNameRenderingPolicy)this.parameterNameRenderingPolicy$delegate.getValue(this, $$delegatedProperties[28]);
   }

   public boolean getParameterNamesInFunctionalTypes() {
      return (Boolean)this.parameterNamesInFunctionalTypes$delegate.getValue(this, $$delegatedProperties[43]);
   }

   public boolean getPresentableUnresolvedTypes() {
      return (Boolean)this.presentableUnresolvedTypes$delegate.getValue(this, $$delegatedProperties[45]);
   }

   public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
      return (PropertyAccessorRenderingPolicy)this.propertyAccessorRenderingPolicy$delegate.getValue(this, $$delegatedProperties[31]);
   }

   public boolean getReceiverAfterName() {
      return (Boolean)this.receiverAfterName$delegate.getValue(this, $$delegatedProperties[29]);
   }

   public boolean getRenderCompanionObjectName() {
      return (Boolean)this.renderCompanionObjectName$delegate.getValue(this, $$delegatedProperties[30]);
   }

   public boolean getRenderConstructorDelegation() {
      return (Boolean)this.renderConstructorDelegation$delegate.getValue(this, $$delegatedProperties[15]);
   }

   public boolean getRenderConstructorKeyword() {
      return (Boolean)this.renderConstructorKeyword$delegate.getValue(this, $$delegatedProperties[39]);
   }

   public boolean getRenderDefaultAnnotationArguments() {
      return (Boolean)this.renderDefaultAnnotationArguments$delegate.getValue(this, $$delegatedProperties[32]);
   }

   public boolean getRenderDefaultModality() {
      return (Boolean)this.renderDefaultModality$delegate.getValue(this, $$delegatedProperties[14]);
   }

   public boolean getRenderDefaultVisibility() {
      return (Boolean)this.renderDefaultVisibility$delegate.getValue(this, $$delegatedProperties[13]);
   }

   public boolean getRenderPrimaryConstructorParametersAsProperties() {
      return (Boolean)this.renderPrimaryConstructorParametersAsProperties$delegate.getValue(this, $$delegatedProperties[16]);
   }

   public boolean getRenderTypeExpansions() {
      return (Boolean)this.renderTypeExpansions$delegate.getValue(this, $$delegatedProperties[41]);
   }

   public boolean getRenderUnabbreviatedType() {
      return (Boolean)this.renderUnabbreviatedType$delegate.getValue(this, $$delegatedProperties[40]);
   }

   public boolean getSecondaryConstructorsAsPrimary() {
      return (Boolean)this.secondaryConstructorsAsPrimary$delegate.getValue(this, $$delegatedProperties[24]);
   }

   public boolean getStartFromDeclarationKeyword() {
      return (Boolean)this.startFromDeclarationKeyword$delegate.getValue(this, $$delegatedProperties[5]);
   }

   public boolean getStartFromName() {
      return (Boolean)this.startFromName$delegate.getValue(this, $$delegatedProperties[4]);
   }

   public RenderingFormat getTextFormat() {
      return (RenderingFormat)this.textFormat$delegate.getValue(this, $$delegatedProperties[27]);
   }

   public Function1<KotlinType, KotlinType> getTypeNormalizer() {
      return (Function1<KotlinType, KotlinType>)this.typeNormalizer$delegate.getValue(this, $$delegatedProperties[22]);
   }

   public boolean getUninferredTypeParameterAsName() {
      return (Boolean)this.uninferredTypeParameterAsName$delegate.getValue(this, $$delegatedProperties[18]);
   }

   public boolean getUnitReturnType() {
      return (Boolean)this.unitReturnType$delegate.getValue(this, $$delegatedProperties[9]);
   }

   public DescriptorRenderer.ValueParametersHandler getValueParametersHandler() {
      return (DescriptorRenderer.ValueParametersHandler)this.valueParametersHandler$delegate.getValue(this, $$delegatedProperties[26]);
   }

   public boolean getVerbose() {
      return (Boolean)this.verbose$delegate.getValue(this, $$delegatedProperties[8]);
   }

   public boolean getWithDefinedIn() {
      return (Boolean)this.withDefinedIn$delegate.getValue(this, $$delegatedProperties[1]);
   }

   public boolean getWithSourceFileForTopLevel() {
      return (Boolean)this.withSourceFileForTopLevel$delegate.getValue(this, $$delegatedProperties[2]);
   }

   public boolean getWithoutReturnType() {
      return (Boolean)this.withoutReturnType$delegate.getValue(this, $$delegatedProperties[10]);
   }

   public boolean getWithoutSuperTypes() {
      return (Boolean)this.withoutSuperTypes$delegate.getValue(this, $$delegatedProperties[21]);
   }

   public boolean getWithoutTypeParameters() {
      return (Boolean)this.withoutTypeParameters$delegate.getValue(this, $$delegatedProperties[20]);
   }

   public final boolean isLocked() {
      return this.isLocked;
   }

   public final void lock() {
      this.isLocked = true;
   }

   @Override
   public void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.annotationArgumentsRenderingPolicy$delegate.setValue(this, $$delegatedProperties[37], var1);
   }

   @Override
   public void setClassifierNamePolicy(ClassifierNamePolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.classifierNamePolicy$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   @Override
   public void setDebugMode(boolean var1) {
      this.debugMode$delegate.setValue(this, $$delegatedProperties[6], var1);
   }

   @Override
   public void setExcludedTypeAnnotationClasses(Set<FqName> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.excludedTypeAnnotationClasses$delegate.setValue(this, $$delegatedProperties[35], var1);
   }

   @Override
   public void setModifiers(Set<? extends DescriptorRendererModifier> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.modifiers$delegate.setValue(this, $$delegatedProperties[3], var1);
   }

   @Override
   public void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.parameterNameRenderingPolicy$delegate.setValue(this, $$delegatedProperties[28], var1);
   }

   @Override
   public void setReceiverAfterName(boolean var1) {
      this.receiverAfterName$delegate.setValue(this, $$delegatedProperties[29], var1);
   }

   @Override
   public void setRenderCompanionObjectName(boolean var1) {
      this.renderCompanionObjectName$delegate.setValue(this, $$delegatedProperties[30], var1);
   }

   @Override
   public void setStartFromName(boolean var1) {
      this.startFromName$delegate.setValue(this, $$delegatedProperties[4], var1);
   }

   @Override
   public void setTextFormat(RenderingFormat var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.textFormat$delegate.setValue(this, $$delegatedProperties[27], var1);
   }

   @Override
   public void setVerbose(boolean var1) {
      this.verbose$delegate.setValue(this, $$delegatedProperties[8], var1);
   }

   @Override
   public void setWithDefinedIn(boolean var1) {
      this.withDefinedIn$delegate.setValue(this, $$delegatedProperties[1], var1);
   }

   @Override
   public void setWithoutSuperTypes(boolean var1) {
      this.withoutSuperTypes$delegate.setValue(this, $$delegatedProperties[21], var1);
   }

   @Override
   public void setWithoutTypeParameters(boolean var1) {
      this.withoutTypeParameters$delegate.setValue(this, $$delegatedProperties[20], var1);
   }
}
