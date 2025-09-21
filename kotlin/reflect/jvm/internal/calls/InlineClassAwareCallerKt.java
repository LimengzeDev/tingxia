package kotlin.reflect.jvm.internal.calls

import java.lang.reflect.Member
import java.lang.reflect.Method
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.UtilKt
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt
import kotlin.reflect.jvm.internal.impl.types.KotlinType
import kotlin.reflect.jvm.internal.impl.types.SimpleType

private final val expectedReceiverType: KotlinType?
internal fun Any?.coerceToExpectedReceiverType(descriptor: CallableMemberDescriptor): Any? {
   if (var1 is PropertyDescriptor && InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass(var1 as VariableDescriptor)) {
      return var0;
   } else {
      var var3: KotlinType = getExpectedReceiverType(var1);
      var var2: Any = var0;
      if (var3 != null) {
         var var5: Class = toInlineClass(var3);
         var2 = var0;
         if (var5 != null) {
            var var4: Method = getUnboxMethod(var5, var1);
            var2 = var0;
            if (var4 != null) {
               var2 = var4.invoke(var0);
            }
         }
      }

      return var2;
   }
}

internal fun <M : Member?> Caller<M>.createInlineClassAwareCallerIfNeeded(descriptor: CallableMemberDescriptor, isDefault: Boolean): Caller<M> {
   var var8: Boolean;
   label46: {
      if (!InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass(var1)) {
         label52: {
            var var6: java.util.List = var1.getValueParameters();
            var var9: java.lang.Iterable = var6;
            if (var6 !is java.util.Collection || !(var6 as java.util.Collection).isEmpty()) {
               for (ValueParameterDescriptor var7 : var9) {
                  var var13: KotlinType = var7.getType();
                  if (InlineClassesUtilsKt.isInlineClassType(var13)) {
                     var8 = true;
                     break label52;
                  }
               }
            }

            var8 = false;
         }

         if (!var8) {
            var var11: KotlinType = var1.getReturnType();
            if (var11 == null || !InlineClassesUtilsKt.isInlineClassType(var11)) {
               var8 = false;
               if (var0 is BoundCaller) {
                  break label46;
               }

               var8 = false;
               if (!hasInlineClassReceiver(var1)) {
                  break label46;
               }
            }
         }
      }

      var8 = true;
   }

   var var12: Caller = var0;
   if (var8) {
      var12 = new InlineClassAwareCaller(var1, var0, var2);
   }

   return var12;
}

@JvmSynthetic
fun `createInlineClassAwareCallerIfNeeded$default`(var0: Caller, var1: CallableMemberDescriptor, var2: Boolean, var3: Int, var4: Any): Caller {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   return createInlineClassAwareCallerIfNeeded(var0, var1, var2);
}

internal fun Class<*>.getBoxMethod(descriptor: CallableMemberDescriptor): Method {
   try {
      var var4: Method = var0.getDeclaredMethod("box-impl", getUnboxMethod(var0, var1).getReturnType());
      return var4;
   } catch (NoSuchMethodException var3) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("No box method found in inline class: ");
      var2.append(var0);
      var2.append(" (calling ");
      var2.append(var1);
      var2.append(')');
      throw (new KotlinReflectionInternalError(var2.toString())) as java.lang.Throwable;
   }
}

fun getExpectedReceiverType(var0: CallableMemberDescriptor): KotlinType {
   var var3: ReceiverParameterDescriptor = var0.getExtensionReceiverParameter();
   var var4: ReceiverParameterDescriptor = var0.getDispatchReceiverParameter();
   var var5: KotlinType;
   if (var3 != null) {
      var5 = var3.getType();
   } else if (var4 == null) {
      var5 = null;
   } else if (var0 is ConstructorDescriptor) {
      var5 = var4.getType();
   } else {
      var var8: DeclarationDescriptor = var0.getContainingDeclaration();
      var var6: DeclarationDescriptor = var8;
      if (var8 !is ClassDescriptor) {
         var6 = null;
      }

      var var9: ClassDescriptor = var6 as ClassDescriptor;
      var var7: SimpleType = null;
      if (var9 != null) {
         var7 = var9.getDefaultType();
      }

      var5 = var7;
   }

   return var5;
}

internal fun Class<*>.getUnboxMethod(descriptor: CallableMemberDescriptor): Method {
   try {
      var var4: Method = var0.getDeclaredMethod("unbox-impl");
      return var4;
   } catch (NoSuchMethodException var3) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("No unbox method found in inline class: ");
      var2.append(var0);
      var2.append(" (calling ");
      var2.append(var1);
      var2.append(')');
      throw (new KotlinReflectionInternalError(var2.toString())) as java.lang.Throwable;
   }
}

private fun CallableMemberDescriptor.hasInlineClassReceiver(): Boolean {
   var var2: KotlinType = getExpectedReceiverType(var0);
   var var1: Boolean = true;
   if (var2 == null || !InlineClassesUtilsKt.isInlineClassType(var2)) {
      var1 = false;
   }

   return var1;
}

internal fun DeclarationDescriptor?.toInlineClass(): Class<*>? {
   var var3: Class;
   if (var0 is ClassDescriptor && InlineClassesUtilsKt.isInlineClass(var0)) {
      var var2: ClassDescriptor = var0 as ClassDescriptor;
      var var1: Class = UtilKt.toJavaClass(var0 as ClassDescriptor);
      if (var1 == null) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Class object for the class ");
         var4.append(var2.getName());
         var4.append(" cannot be found (classId=");
         var4.append(DescriptorUtilsKt.getClassId(var0 as ClassifierDescriptor));
         var4.append(')');
         throw (new KotlinReflectionInternalError(var4.toString())) as java.lang.Throwable;
      }

      var3 = var1;
   } else {
      var3 = null;
   }

   return var3;
}

internal fun KotlinType.toInlineClass(): Class<*>? {
   return toInlineClass(var0.getConstructor().getDeclarationDescriptor());
}

