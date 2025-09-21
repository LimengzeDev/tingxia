package kotlin.reflect.jvm.internal.calls

import java.lang.reflect.Member
import java.lang.reflect.Method
import java.lang.reflect.Type
import java.util.ArrayList
import java.util.Arrays
import java.util.Objects
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.UtilKt
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt
import kotlin.reflect.jvm.internal.impl.types.KotlinType

internal class InlineClassAwareCaller<M extends Member> : Caller<M> {
   private final val caller: Caller<Any>
   private final val data: kotlin.reflect.jvm.internal.calls.InlineClassAwareCaller.BoxUnboxData
   private final val isDefault: Boolean
   public open val member: Any
      public open get() {
         return this.caller.getMember();
      }

   public open val parameterTypes: List<Type>
      public open get() {
         return this.caller.getParameterTypes();
      }

   public open val returnType: Type
      public open get() {
         return this.caller.getReturnType();
      }


   fun InlineClassAwareCaller(var1: CallableMemberDescriptor, var2: Caller<? extends M>, var3: Boolean) {
      this.caller = var2;
      this.isDefault = var3;
      var var9: InlineClassAwareCaller = this;
      var var13: KotlinType = var1.getReturnType();
      var var14: Class = InlineClassAwareCallerKt.toInlineClass(var13);
      var var15: Method;
      if (var14 != null) {
         var15 = InlineClassAwareCallerKt.getBoxMethod(var14, var1);
      } else {
         var15 = null;
      }

      var var12: InlineClassAwareCaller.BoxUnboxData;
      if (InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass(var1)) {
         var12 = new InlineClassAwareCaller.BoxUnboxData(IntRange.Companion.getEMPTY(), new Method[0], var15);
      } else {
         var var4: Byte;
         var var6: Byte;
         var3 = var9.caller is CallerImpl.Method.BoundStatic;
         var4 = -1;
         var6 = 1;
         label95:
         if (!var3) {
            if (var1 is ConstructorDescriptor) {
               if (var9.caller is BoundCaller) {
                  break label95;
               }
            } else if (var1.getDispatchReceiverParameter() != null && var9.caller !is BoundCaller) {
               var var21: DeclarationDescriptor = var1.getContainingDeclaration();
               if (!InlineClassesUtilsKt.isInlineClass(var21)) {
                  var4 = 1;
                  break label95;
               }
            }

            var4 = 0;
         }

         var var5: Byte;
         if (var9.isDefault) {
            var5 = 2;
         } else {
            var5 = 0;
         }

         if (var1 !is FunctionDescriptor || !(var1 as FunctionDescriptor).isSuspend()) {
            var6 = 0;
         }

         var var10: ArrayList = new ArrayList();
         var var22: ReceiverParameterDescriptor = var1.getExtensionReceiverParameter();
         var var23: KotlinType;
         if (var22 != null) {
            var23 = var22.getType();
         } else {
            var23 = null;
         }

         if (var23 != null) {
            var10.add(var23);
         } else if (var1 is ConstructorDescriptor) {
            var var24: ClassDescriptor = (var1 as ConstructorDescriptor).getConstructedClass();
            if (var24.isInner()) {
               var var25: DeclarationDescriptor = var24.getContainingDeclaration();
               Objects.requireNonNull(var25, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               var10.add((var25 as ClassDescriptor).getDefaultType());
            }
         } else {
            var var26: DeclarationDescriptor = var1.getContainingDeclaration();
            if (var26 is ClassDescriptor && InlineClassesUtilsKt.isInlineClass(var26)) {
               var10.add((var26 as ClassDescriptor).getDefaultType());
            }
         }

         var var27: java.util.List = var1.getValueParameters();

         for (Object var28 : var27) {
            var10.add((var28 as ValueParameterDescriptor).getType());
         }

         var var29: java.util.Collection = var10;
         var var34: java.util.List = var10;
         var6 = var10.size() + var4 + var5 + var6;
         var var30: Caller = var9;
         if (CallerKt.getArity(var9) != var6) {
            var var16: StringBuilder = new StringBuilder();
            var16.append("Inconsistent number of parameters in the descriptor and Java reflection object: ");
            var16.append(CallerKt.getArity(var30));
            var16.append(" != ");
            var16.append(var6);
            var16.append('\n');
            var16.append("Calling: ");
            var16.append(var1);
            var16.append('\n');
            var16.append("Parameter types: ");
            var16.append(var9.getParameterTypes());
            var16.append(")\n");
            var16.append("Default: ");
            var16.append(var9.isDefault);
            throw (new KotlinReflectionInternalError(var16.toString())) as java.lang.Throwable;
         }

         var var35: IntRange = RangesKt.until(Math.max(var4, 0), var34.size() + var4);
         var var33: Array<Method> = new Method[var6];

         for (int var19 = 0; var19 < var6; var19++) {
            label70: {
               if (var35.contains(var19)) {
                  var var31: Class = InlineClassAwareCallerKt.toInlineClass(var34.get(var19 - var4) as KotlinType);
                  if (var31 != null) {
                     var32 = InlineClassAwareCallerKt.getUnboxMethod(var31, var1);
                     break label70;
                  }
               }

               var32 = null;
            }

            var33[var19] = var32;
         }

         var12 = new InlineClassAwareCaller.BoxUnboxData(var35, var33, var15);
      }

      this.data = var12;
   }

   public override fun call(args: Array<*>): Any? {
      var var5: InlineClassAwareCaller.BoxUnboxData = this.data;
      var var4: IntRange = this.data.component1();
      var var7: Array<Method> = var5.component2();
      var var6: Method = var5.component3();
      var var8: Array<Any> = Arrays.copyOf((Object[])var1, ((Object[])var1).length);
      Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
      var var2: Int = var4.getFirst();
      var var3: Int = var4.getLast();
      if (var2 <= var3) {
         while (true) {
            var var9: Method = var7[var2];
            var var14: Any = ((Object[])var1)[var2];
            var var11: Any = ((Object[])var1)[var2];
            if (var9 != null) {
               if (var14 != null) {
                  var11 = var9.invoke(var14);
               } else {
                  var11 = var9.getReturnType();
                  var11 = UtilKt.defaultPrimitiveValue(var11 as Type);
               }
            }

            var8[var2] = var11;
            if (var2 == var3) {
               break;
            }

            var2++;
         }
      }

      var var13: Any = this.caller.call(var8);
      var1 = var13;
      if (var6 != null) {
         var var15: Any = var6.invoke(null, var13);
         var1 = var13;
         if (var15 != null) {
            var1 = var15;
         }
      }

      return var1;
   }

   private class BoxUnboxData(argumentRange: IntRange, vararg unbox: Any, box: Method?) {
      private Method[] unbox;

      public final val argumentRange: IntRange
      public final val box: Method?
      public final val unbox: Array<Method?>

      init {
         this.argumentRange = var1;
         this.unbox = var2;
         this.box = var3;
      }

      public operator fun component1(): IntRange {
         return this.argumentRange;
      }

      public operator fun component2(): Array<Method?> {
         return this.unbox;
      }

      public operator fun component3(): Method? {
         return this.box;
      }
   }
}
