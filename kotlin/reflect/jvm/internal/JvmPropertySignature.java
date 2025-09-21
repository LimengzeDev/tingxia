package kotlin.reflect.jvm.internal

import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.Objects
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.name.NameUtils
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor

internal sealed class JvmPropertySignature protected constructor() {
   public abstract fun asString(): String {
   }

   class JavaField(field: Field) : JvmPropertySignature() {
      public final val field: Field

      init {
         this.field = var1;
      }

      public override fun asString(): String {
         var var1: StringBuilder = new StringBuilder();
         var var2: java.lang.String = this.field.getName();
         var1.append(JvmAbi.getterName(var2));
         var1.append("()");
         var var3: Class = this.field.getType();
         var1.append(ReflectClassUtilKt.getDesc(var3));
         return var1.toString();
      }
   }

   class JavaMethodProperty(getterMethod: Method, setterMethod: Method?) : JvmPropertySignature() {
      public final val getterMethod: Method
      public final val setterMethod: Method?

      init {
         this.getterMethod = var1;
         this.setterMethod = var2;
      }

      public override fun asString(): String {
         return RuntimeTypeMapperKt.access$getSignature$p(this.getterMethod);
      }
   }

   class KotlinProperty : JvmPropertySignature {
      public final val descriptor: PropertyDescriptor
      public final val nameResolver: NameResolver
      public final val proto: Property
      public final val signature: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature
      private final val string: String
      public final val typeTable: TypeTable

      fun KotlinProperty(var1: PropertyDescriptor, var2: ProtoBuf.Property, var3: JvmProtoBuf.JvmPropertySignature, var4: NameResolver, var5: TypeTable) {
         super(null);
         this.descriptor = var1;
         this.proto = var2;
         this.signature = var3;
         this.nameResolver = var4;
         this.typeTable = var5;
         var var7: java.lang.String;
         if (var3.hasGetter()) {
            var var6: StringBuilder = new StringBuilder();
            var var9: JvmProtoBuf.JvmMethodSignature = var3.getGetter();
            var6.append(var4.getString(var9.getName()));
            var var10: JvmProtoBuf.JvmMethodSignature = var3.getGetter();
            var6.append(var4.getString(var10.getDesc()));
            var7 = var6.toString();
         } else {
            var var11: JvmMemberSignature.Field = JvmProtoBufUtil.getJvmFieldSignature$default(JvmProtoBufUtil.INSTANCE, var2, var4, var5, false, 8, null);
            if (var11 == null) {
               var var13: StringBuilder = new StringBuilder();
               var13.append("No field signature for property: ");
               var13.append(var1);
               throw (new KotlinReflectionInternalError(var13.toString())) as java.lang.Throwable;
            }

            var var8: java.lang.String = var11.component1();
            var var12: java.lang.String = var11.component2();
            var var14: StringBuilder = new StringBuilder();
            var14.append(JvmAbi.getterName(var8));
            var14.append(this.getManglingSuffix());
            var14.append("()");
            var14.append(var12);
            var7 = var14.toString();
         }

         this.string = var7;
      }

      private fun getManglingSuffix(): String {
         var var1: DeclarationDescriptor = this.descriptor.getContainingDeclaration();
         if (this.descriptor.getVisibility() == DescriptorVisibilities.INTERNAL && var1 is DeserializedClassDescriptor) {
            label25: {
               var var9: GeneratedMessageLite.ExtendableMessage = (var1 as DeserializedClassDescriptor).getClassProto();
               var var6: GeneratedMessageLite.GeneratedExtension = JvmProtoBuf.classModuleName;
               var var7: Int = ProtoBufUtilKt.getExtensionOrNull(var9, var6);
               if (var7 != null) {
                  var8 = this.nameResolver.getString(var7.intValue());
                  if (var8 != null) {
                     break label25;
                  }
               }

               var8 = "main";
            }

            var var10: StringBuilder = new StringBuilder();
            var10.append("$");
            var10.append(NameUtils.sanitizeAsJavaIdentifier(var8));
            return var10.toString();
         } else {
            if (this.descriptor.getVisibility() == DescriptorVisibilities.PRIVATE && var1 is PackageFragmentDescriptor) {
               var var3: PropertyDescriptor = this.descriptor;
               Objects.requireNonNull(
                  this.descriptor,
                  "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor"
               );
               var var4: DeserializedContainerSource = (var3 as DeserializedPropertyDescriptor).getContainerSource();
               if (var4 is JvmPackagePartSource) {
                  var var2: JvmPackagePartSource = var4 as JvmPackagePartSource;
                  if ((var4 as JvmPackagePartSource).getFacadeClassName() != null) {
                     var var5: StringBuilder = new StringBuilder();
                     var5.append("$");
                     var5.append(var2.getSimpleName().asString());
                     return var5.toString();
                  }
               }
            }

            return "";
         }
      }

      public override fun asString(): String {
         return this.string;
      }

      fun getDescriptor(): PropertyDescriptor {
         return this.descriptor;
      }

      fun getNameResolver(): NameResolver {
         return this.nameResolver;
      }

      fun getProto(): ProtoBuf.Property {
         return this.proto;
      }

      fun getSignature(): JvmProtoBuf.JvmPropertySignature {
         return this.signature;
      }

      fun getTypeTable(): TypeTable {
         return this.typeTable;
      }
   }

   class MappedKotlinProperty(getterSignature: KotlinFunction, setterSignature: KotlinFunction?) : JvmPropertySignature() {
      public final val getterSignature: KotlinFunction
      public final val setterSignature: KotlinFunction?

      init {
         this.getterSignature = var1;
         this.setterSignature = var2;
      }

      public override fun asString(): String {
         return this.getterSignature.asString();
      }
   }
}
