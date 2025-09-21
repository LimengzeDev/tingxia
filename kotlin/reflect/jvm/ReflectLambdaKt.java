package kotlin.reflect.jvm

import kotlin.reflect.KFunction
import kotlin.reflect.jvm.internal.EmptyContainerForLocal
import kotlin.reflect.jvm.internal.KFunctionImpl
import kotlin.reflect.jvm.internal.UtilKt
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite

public fun <R> (() -> R).reflect(): KFunction<R>? {
   var var4: Metadata = var0.getClass().getAnnotation(Metadata.class);
   if (var4 != null) {
      var var3: Array<java.lang.String> = var4.d1();
      var var1: Int = var3.length;
      var var2: Boolean = true;
      var var9: Boolean;
      if (var1 == 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var9) {
         var3 = null;
      }

      if (var3 != null) {
         var var5: Pair = JvmProtoBufUtil.readFunctionDataFrom(var3, var4.d2());
         var var10: JvmNameResolver = var5.component1() as JvmNameResolver;
         var var13: ProtoBuf.Function = var5.component2() as ProtoBuf.Function;
         var var6: IntArray = var4.mv();
         if ((var4.xi() and 8) == 0) {
            var2 = false;
         }

         var var12: JvmMetadataVersion = new JvmMetadataVersion(var6, var2);
         var var7: Class = var0.getClass();
         var var15: MessageLite = var13;
         var var11: NameResolver = var10;
         var var14: ProtoBuf.TypeTable = var13.getTypeTable();
         var var8: SimpleFunctionDescriptor = UtilKt.deserializeToDescriptor(var7, var15, var11, new TypeTable(var14), var12, <unrepresentable>.INSTANCE);
         if (var8 != null) {
            return new KFunctionImpl(EmptyContainerForLocal.INSTANCE, var8);
         }
      }
   }

   return null;
}

