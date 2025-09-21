package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class JvmBuiltIns extends KotlinBuiltIns {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"
         )
      )
   };
   private final NotNullLazyValue customizer$delegate;
   private final JvmBuiltIns.Kind kind;
   private Function0<JvmBuiltIns.Settings> settingsComputation;

   public JvmBuiltIns(StorageManager var1, JvmBuiltIns.Kind var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "kind");
      super(var1);
      this.kind = var2;
      this.customizer$delegate = var1.createLazyValue((Function0)(new Function0<JvmBuiltInsCustomizer>(this, var1) {
         final StorageManager $storageManager;
         final JvmBuiltIns this$0;

         {
            this.this$0 = var1;
            this.$storageManager = var2;
         }

         public final JvmBuiltInsCustomizer invoke() {
            ModuleDescriptorImpl var1 = this.this$0.getBuiltInsModule();
            Intrinsics.checkNotNullExpressionValue(var1, "builtInsModule");
            return new JvmBuiltInsCustomizer(var1, this.$storageManager, (Function0<JvmBuiltIns.Settings>)(new Function0<JvmBuiltIns.Settings>(this.this$0) {
               final JvmBuiltIns this$0;

               {
                  this.this$0 = var1;
               }

               public final JvmBuiltIns.Settings invoke() {
                  Function0 var1 = this.this$0.settingsComputation;
                  if (var1 != null) {
                     JvmBuiltIns.Settings var2 = (JvmBuiltIns.Settings)var1.invoke();
                     JvmBuiltIns var3 = this.this$0;
                     var2 = var2;
                     var3.settingsComputation = null;
                     return var2;
                  } else {
                     throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                  }
               }
            }));
         }
      }));
      int var3 = JvmBuiltIns.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      if (var3 != 2) {
         if (var3 == 3) {
            this.createBuiltInsModule(true);
         }
      } else {
         this.createBuiltInsModule(false);
      }
   }

   @Override
   protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
      return this.getCustomizer();
   }

   protected List<ClassDescriptorFactory> getClassDescriptorFactories() {
      Iterable var3 = super.getClassDescriptorFactories();
      Intrinsics.checkNotNullExpressionValue(var3, "super.getClassDescriptorFactories()");
      StorageManager var2 = this.getStorageManager();
      Intrinsics.checkNotNullExpressionValue(var2, "storageManager");
      ModuleDescriptorImpl var1 = this.getBuiltInsModule();
      Intrinsics.checkNotNullExpressionValue(var1, "builtInsModule");
      return CollectionsKt.plus(var3, new JvmBuiltInClassDescriptorFactory(var2, var1, null, 4, null));
   }

   public final JvmBuiltInsCustomizer getCustomizer() {
      return StorageKt.getValue(this.customizer$delegate, this, $$delegatedProperties[0]);
   }

   @Override
   protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
      return this.getCustomizer();
   }

   public final void initialize(ModuleDescriptor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
      this.setPostponedSettingsComputation((Function0<JvmBuiltIns.Settings>)(new Function0<JvmBuiltIns.Settings>(var1, var2) {
         final boolean $isAdditionalBuiltInsFeatureSupported;
         final ModuleDescriptor $moduleDescriptor;

         {
            this.$moduleDescriptor = var1;
            this.$isAdditionalBuiltInsFeatureSupported = var2;
         }

         public final JvmBuiltIns.Settings invoke() {
            return new JvmBuiltIns.Settings(this.$moduleDescriptor, this.$isAdditionalBuiltInsFeatureSupported);
         }
      }));
   }

   public final void setPostponedSettingsComputation(Function0<JvmBuiltIns.Settings> var1) {
      Intrinsics.checkNotNullParameter(var1, "computation");
      this.settingsComputation = var1;
   }

   public static enum Kind {
      FALLBACK,
      FROM_CLASS_LOADER,
      FROM_DEPENDENCIES;
      private static final JvmBuiltIns.Kind[] $VALUES = $values();
   }

   public static final class Settings {
      private final boolean isAdditionalBuiltInsFeatureSupported;
      private final ModuleDescriptor ownerModuleDescriptor;

      public Settings(ModuleDescriptor var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "ownerModuleDescriptor");
         super();
         this.ownerModuleDescriptor = var1;
         this.isAdditionalBuiltInsFeatureSupported = var2;
      }

      public final ModuleDescriptor getOwnerModuleDescriptor() {
         return this.ownerModuleDescriptor;
      }

      public final boolean isAdditionalBuiltInsFeatureSupported() {
         return this.isAdditionalBuiltInsFeatureSupported;
      }
   }
}
