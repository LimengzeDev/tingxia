package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {
   static final boolean $assertionsDisabled = false;
   protected NullableLazyValue<ConstantValue<?>> compileTimeInitializer;
   private final boolean isVar;

   public VariableDescriptorWithInitializerImpl(DeclarationDescriptor var1, Annotations var2, Name var3, KotlinType var4, boolean var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, var4, var6);
      this.isVar = var5;
   }

   @Override
   public ConstantValue<?> getCompileTimeInitializer() {
      NullableLazyValue var1 = this.compileTimeInitializer;
      return var1 != null ? (ConstantValue)var1.invoke() : null;
   }

   @Override
   public boolean isVar() {
      return this.isVar;
   }

   public void setCompileTimeInitializer(NullableLazyValue<ConstantValue<?>> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      this.compileTimeInitializer = var1;
   }
}
