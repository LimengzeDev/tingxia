package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {
   private boolean initialized;
   private final Function1<KotlinType, Void> reportCycleError;
   private final List<KotlinType> upperBounds;

   private TypeParameterDescriptorImpl(
      DeclarationDescriptor var1,
      Annotations var2,
      boolean var3,
      Variance var4,
      Name var5,
      int var6,
      SourceElement var7,
      Function1<KotlinType, Void> var8,
      SupertypeLoopChecker var9,
      StorageManager var10
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      if (var4 == null) {
         $$$reportNull$$$0(21);
      }

      if (var5 == null) {
         $$$reportNull$$$0(22);
      }

      if (var7 == null) {
         $$$reportNull$$$0(23);
      }

      if (var9 == null) {
         $$$reportNull$$$0(24);
      }

      if (var10 == null) {
         $$$reportNull$$$0(25);
      }

      super(var10, var1, var2, var5, var4, var3, var6, var7, var9);
      this.upperBounds = new ArrayList<>(1);
      this.initialized = false;
      this.reportCycleError = var8;
   }

   private void checkInitialized() {
      if (!this.initialized) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type parameter descriptor is not initialized: ");
         var1.append(this.nameForAssertions());
         throw new IllegalStateException(var1.toString());
      }
   }

   private void checkUninitialized() {
      if (this.initialized) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type parameter descriptor is already initialized: ");
         var1.append(this.nameForAssertions());
         throw new IllegalStateException(var1.toString());
      }
   }

   public static TypeParameterDescriptorImpl createForFurtherModification(
      DeclarationDescriptor var0,
      Annotations var1,
      boolean var2,
      Variance var3,
      Name var4,
      int var5,
      SourceElement var6,
      Function1<KotlinType, Void> var7,
      SupertypeLoopChecker var8,
      StorageManager var9
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var3 == null) {
         $$$reportNull$$$0(14);
      }

      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      if (var6 == null) {
         $$$reportNull$$$0(16);
      }

      if (var8 == null) {
         $$$reportNull$$$0(17);
      }

      if (var9 == null) {
         $$$reportNull$$$0(18);
      }

      return new TypeParameterDescriptorImpl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static TypeParameterDescriptorImpl createForFurtherModification(
      DeclarationDescriptor var0, Annotations var1, boolean var2, Variance var3, Name var4, int var5, SourceElement var6, StorageManager var7
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var7 == null) {
         $$$reportNull$$$0(11);
      }

      return createForFurtherModification(var0, var1, var2, var3, var4, var5, var6, null, SupertypeLoopChecker.EMPTY.INSTANCE, var7);
   }

   public static TypeParameterDescriptor createWithDefaultBound(
      DeclarationDescriptor var0, Annotations var1, boolean var2, Variance var3, Name var4, int var5, StorageManager var6
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      TypeParameterDescriptorImpl var7 = createForFurtherModification(var0, var1, var2, var3, var4, var5, SourceElement.NO_SOURCE, var6);
      var7.addUpperBound(DescriptorUtilsKt.getBuiltIns(var0).getDefaultBound());
      var7.setInitialized();
      if (var7 == null) {
         $$$reportNull$$$0(5);
      }

      return var7;
   }

   private void doAddUpperBound(KotlinType var1) {
      if (!KotlinTypeKt.isError(var1)) {
         this.upperBounds.add(var1);
      }
   }

   private String nameForAssertions() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getName());
      var1.append(" declared in ");
      var1.append(DescriptorUtils.getFqName(this.getContainingDeclaration()));
      return var1.toString();
   }

   public void addUpperBound(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      this.checkUninitialized();
      this.doAddUpperBound(var1);
   }

   @Override
   protected void reportSupertypeLoopError(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      Function1 var2 = this.reportCycleError;
      if (var2 != null) {
         var2.invoke(var1);
      }
   }

   @Override
   protected List<KotlinType> resolveUpperBounds() {
      this.checkInitialized();
      List var1 = this.upperBounds;
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      return var1;
   }

   public void setInitialized() {
      this.checkUninitialized();
      this.initialized = true;
   }
}
