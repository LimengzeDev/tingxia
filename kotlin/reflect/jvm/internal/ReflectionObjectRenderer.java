package kotlin.reflect.jvm.internal

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor
import kotlin.reflect.jvm.internal.impl.name.Name
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
import kotlin.reflect.jvm.internal.impl.types.KotlinType

internal object ReflectionObjectRenderer private constructor() {
   @JvmStatic
   public ReflectionObjectRenderer INSTANCE = new ReflectionObjectRenderer();

   private final val renderer: DescriptorRenderer = DescriptorRenderer.FQ_NAMES_IN_TYPES


   private fun StringBuilder.appendReceiverType(receiver: ReceiverParameterDescriptor?) {
      if (var2 != null) {
         var var3: KotlinType = var2.getType();
         var1.append(this.renderType(var3));
         var1.append(".");
      }
   }

   private fun StringBuilder.appendReceivers(callable: CallableDescriptor) {
      var var4: ReceiverParameterDescriptor = UtilKt.getInstanceReceiverParameter(var2);
      var var5: ReceiverParameterDescriptor = var2.getExtensionReceiverParameter();
      this.appendReceiverType(var1, var4);
      var var3: Boolean;
      if (var4 != null && var5 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var1.append("(");
      }

      this.appendReceiverType(var1, var5);
      if (var3) {
         var1.append(")");
      }
   }

   private fun renderCallable(descriptor: CallableDescriptor): String {
      var var3: java.lang.String;
      if (var1 is PropertyDescriptor) {
         var3 = this.renderProperty(var1 as PropertyDescriptor);
      } else {
         if (var1 !is FunctionDescriptor) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("Illegal callable: ");
            var2.append(var1);
            throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
         }

         var3 = this.renderFunction(var1 as FunctionDescriptor);
      }

      return var3;
   }

   public fun renderFunction(descriptor: FunctionDescriptor): String {
      var var3: StringBuilder = new StringBuilder();
      var3.append("fun ");
      var var2: ReflectionObjectRenderer = INSTANCE;
      INSTANCE.appendReceivers(var3, var1);
      var var4: DescriptorRenderer = renderer;
      var var5: Name = var1.getName();
      var3.append(var4.renderName(var5, true));
      var var8: java.util.List = var1.getValueParameters();
      CollectionsKt.joinTo$default(var8, var3, ", ", "(", ")", 0, null, <unrepresentable>.INSTANCE, 48, null);
      var3.append(": ");
      var var6: KotlinType = var1.getReturnType();
      var3.append(var2.renderType(var6));
      var var7: java.lang.String = var3.toString();
      return var7;
   }

   public fun renderLambda(invoke: FunctionDescriptor): String {
      var var3: StringBuilder = new StringBuilder();
      var var2: ReflectionObjectRenderer = INSTANCE;
      INSTANCE.appendReceivers(var3, var1);
      var var4: java.util.List = var1.getValueParameters();
      CollectionsKt.joinTo$default(var4, var3, ", ", "(", ")", 0, null, <unrepresentable>.INSTANCE, 48, null);
      var3.append(" -> ");
      var var5: KotlinType = var1.getReturnType();
      var3.append(var2.renderType(var5));
      var var6: java.lang.String = var3.toString();
      return var6;
   }

   public fun renderParameter(parameter: KParameterImpl): String {
      var var3: StringBuilder = new StringBuilder();
      var var2: Int = ReflectionObjectRenderer$WhenMappings.$EnumSwitchMapping$0[var1.getKind().ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var var6: StringBuilder = new StringBuilder();
               var6.append("parameter #");
               var6.append(var1.getIndex());
               var6.append(' ');
               var6.append(var1.getName());
               var3.append(var6.toString());
            }
         } else {
            var3.append("instance parameter");
         }
      } else {
         var3.append("extension receiver parameter");
      }

      var3.append(" of ");
      var3.append(INSTANCE.renderCallable(var1.getCallable().getDescriptor()));
      var var5: java.lang.String = var3.toString();
      return var5;
   }

   public fun renderProperty(descriptor: PropertyDescriptor): String {
      var var3: StringBuilder = new StringBuilder();
      var var2: java.lang.String;
      if (var1.isVar()) {
         var2 = "var ";
      } else {
         var2 = "val ";
      }

      var3.append(var2);
      var var8: ReflectionObjectRenderer = INSTANCE;
      INSTANCE.appendReceivers(var3, var1);
      var var4: DescriptorRenderer = renderer;
      var var5: Name = var1.getName();
      var3.append(var4.renderName(var5, true));
      var3.append(": ");
      var var6: KotlinType = var1.getType();
      var3.append(var8.renderType(var6));
      var var7: java.lang.String = var3.toString();
      return var7;
   }

   public fun renderType(type: KotlinType): String {
      return renderer.renderType(var1);
   }
}
