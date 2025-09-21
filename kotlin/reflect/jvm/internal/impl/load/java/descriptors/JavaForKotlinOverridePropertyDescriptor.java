package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor {
   public JavaForKotlinOverridePropertyDescriptor(ClassDescriptor var1, SimpleFunctionDescriptor var2, SimpleFunctionDescriptor var3, PropertyDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "ownerDescriptor");
      Intrinsics.checkNotNullParameter(var2, "getterMethod");
      Intrinsics.checkNotNullParameter(var4, "overriddenProperty");
      DeclarationDescriptor var7 = var1;
      Annotations var9 = Annotations.Companion.getEMPTY();
      Modality var6 = var2.getModality();
      DescriptorVisibility var8 = var2.getVisibility();
      boolean var5;
      if (var3 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      super(var7, var9, var6, var8, var5, var4.getName(), var2.getSource(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
   }
}
