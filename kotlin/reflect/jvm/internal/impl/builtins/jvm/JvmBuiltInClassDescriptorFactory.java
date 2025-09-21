package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(JvmBuiltInClassDescriptorFactory.class),
            "cloneable",
            "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"
         )
      )
   };
   private static final ClassId CLONEABLE_CLASS_ID;
   private static final Name CLONEABLE_NAME;
   public static final JvmBuiltInClassDescriptorFactory.Companion Companion = new JvmBuiltInClassDescriptorFactory.Companion(null);
   private static final FqName KOTLIN_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
   private final NotNullLazyValue cloneable$delegate;
   private final Function1<ModuleDescriptor, DeclarationDescriptor> computeContainingDeclaration;
   private final ModuleDescriptor moduleDescriptor;

   static {
      Name var0 = StandardNames.FqNames.cloneable.shortName();
      Intrinsics.checkNotNullExpressionValue(var0, "cloneable.shortName()");
      CLONEABLE_NAME = var0;
      ClassId var1 = ClassId.topLevel(StandardNames.FqNames.cloneable.toSafe());
      Intrinsics.checkNotNullExpressionValue(var1, "topLevel(StandardNames.FqNames.cloneable.toSafe())");
      CLONEABLE_CLASS_ID = var1;
   }

   public JvmBuiltInClassDescriptorFactory(
      StorageManager var1, ModuleDescriptor var2, Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> var3
   ) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var3, "computeContainingDeclaration");
      super();
      this.moduleDescriptor = var2;
      this.computeContainingDeclaration = var3;
      this.cloneable$delegate = var1.createLazyValue(
         (Function0)(
            new Function0<ClassDescriptorImpl>(this, var1) {
               final StorageManager $storageManager;
               final JvmBuiltInClassDescriptorFactory this$0;

               {
                  this.this$0 = var1;
                  this.$storageManager = var2;
               }

               public final ClassDescriptorImpl invoke() {
                  ClassDescriptorImpl var1 = new ClassDescriptorImpl(
                     this.this$0.computeContainingDeclaration.invoke(this.this$0.moduleDescriptor),
                     JvmBuiltInClassDescriptorFactory.CLONEABLE_NAME,
                     Modality.ABSTRACT,
                     ClassKind.INTERFACE,
                     CollectionsKt.listOf(this.this$0.moduleDescriptor.getBuiltIns().getAnyType()),
                     SourceElement.NO_SOURCE,
                     false,
                     this.$storageManager
                  );
                  var1.initialize(new CloneableClassScope(this.$storageManager, var1), SetsKt.emptySet(), null);
                  return var1;
               }
            }
         )
      );
   }

   private final ClassDescriptorImpl getCloneable() {
      return StorageKt.getValue(this.cloneable$delegate, this, $$delegatedProperties[0]);
   }

   @Override
   public ClassDescriptor createClass(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassDescriptor var2;
      if (Intrinsics.areEqual(var1, CLONEABLE_CLASS_ID)) {
         var2 = this.getCloneable();
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public Collection<ClassDescriptor> getAllContributedClassesIfPossible(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      Collection var2;
      if (Intrinsics.areEqual(var1, KOTLIN_FQ_NAME)) {
         var2 = SetsKt.setOf(this.getCloneable());
      } else {
         var2 = SetsKt.emptySet();
      }

      return var2;
   }

   @Override
   public boolean shouldCreateClass(FqName var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      Intrinsics.checkNotNullParameter(var2, "name");
      boolean var3;
      if (Intrinsics.areEqual(var2, CLONEABLE_NAME) && Intrinsics.areEqual(var1, KOTLIN_FQ_NAME)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static final class Companion {
      private Companion() {
      }

      public final ClassId getCLONEABLE_CLASS_ID() {
         return JvmBuiltInClassDescriptorFactory.CLONEABLE_CLASS_ID;
      }
   }
}
