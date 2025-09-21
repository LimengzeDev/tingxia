package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class ClassicBuiltinSpecialProperties {
   public static final ClassicBuiltinSpecialProperties INSTANCE = new ClassicBuiltinSpecialProperties();

   private ClassicBuiltinSpecialProperties() {
   }

   private final boolean hasBuiltinSpecialPropertyFqNameImpl(CallableMemberDescriptor var1) {
      Iterable var4 = BuiltinSpecialProperties.INSTANCE.getSPECIAL_FQ_NAMES();
      DeclarationDescriptor var5 = var1;
      boolean var3 = CollectionsKt.contains(var4, DescriptorUtilsKt.fqNameOrNull(var5));
      boolean var2 = true;
      if (var3 && var1.getValueParameters().isEmpty()) {
         return true;
      } else if (!KotlinBuiltIns.isBuiltIn(var5)) {
         return false;
      } else {
         Collection var6 = var1.getOverriddenDescriptors();
         Intrinsics.checkNotNullExpressionValue(var6, "overriddenDescriptors");
         Iterable var7 = var6;
         if (!((Collection)var7).isEmpty()) {
            for (CallableMemberDescriptor var9 : var7) {
               ClassicBuiltinSpecialProperties var8 = INSTANCE;
               Intrinsics.checkNotNullExpressionValue(var9, "it");
               if (var8.hasBuiltinSpecialPropertyFqName(var9)) {
                  return var2;
               }
            }
         }

         return false;
      }
   }

   public final String getBuiltinSpecialPropertyGetterName(CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      KotlinBuiltIns.isBuiltIn(var1);
      CallableMemberDescriptor var3 = DescriptorUtilsKt.getPropertyIfAccessor(var1);
      Function1 var2 = <unrepresentable>.INSTANCE;
      String var4 = null;
      CallableMemberDescriptor var5 = DescriptorUtilsKt.firstOverridden$default(var3, false, var2, 1, null);
      if (var5 == null) {
         return null;
      } else {
         Name var6 = BuiltinSpecialProperties.INSTANCE.getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP().get(DescriptorUtilsKt.getFqNameSafe(var5));
         if (var6 != null) {
            var4 = var6.asString();
         }

         return var4;
      }
   }

   public final boolean hasBuiltinSpecialPropertyFqName(CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "callableMemberDescriptor");
      return !BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES().contains(var1.getName()) ? false : this.hasBuiltinSpecialPropertyFqNameImpl(var1);
   }
}
