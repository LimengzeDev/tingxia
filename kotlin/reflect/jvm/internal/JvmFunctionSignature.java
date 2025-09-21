package kotlin.reflect.jvm.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.util.Comparator
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature

internal sealed class JvmFunctionSignature protected constructor() {
   public abstract fun asString(): String {
   }

   class FakeJavaAnnotationConstructor(jClass: Class<*>) : JvmFunctionSignature() {
      public final val jClass: Class<*>
      public final val methods: List<Method>

      init {
         this.jClass = var1;
         var var2: Array<Method> = var1.getDeclaredMethods();
         this.methods = ArraysKt.sortedWith(var2, new Comparator<T>() {
            @Override
            public final int compare(T var1, T var2) {
               var var3: Method = var1 as Method;
               var1 = var3.getName();
               var var5: Method = var2 as Method;
               return ComparisonsKt.compareValues(var1, var5.getName());
            }
         });
      }

      public override fun asString(): String {
         return CollectionsKt.joinToString$default(this.methods, "", "<init>(", ")V", 0, null, <unrepresentable>.INSTANCE, 24, null);
      }
   }

   class JavaConstructor(constructor: Constructor<*>) : JvmFunctionSignature() {
      public final val constructor: Constructor<*>

      init {
         this.constructor = var1;
      }

      public override fun asString(): String {
         var var1: Array<Class> = this.constructor.getParameterTypes();
         return ArraysKt.joinToString$default(var1, "", "<init>(", ")V", 0, null, <unrepresentable>.INSTANCE, 24, null);
      }
   }

   class JavaMethod(method: Method) : JvmFunctionSignature() {
      public final val method: Method

      init {
         this.method = var1;
      }

      public override fun asString(): String {
         return RuntimeTypeMapperKt.access$getSignature$p(this.method);
      }
   }

   class KotlinConstructor : JvmFunctionSignature {
      private final val _signature: String
      public final val constructorDesc: String
         public final get() {
            return this.signature.getDesc();
         }

      public final val signature: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature.Method

      fun KotlinConstructor(var1: JvmMemberSignature.Method) {
         super(null);
         this.signature = var1;
         this._signature = var1.asString();
      }

      public override fun asString(): String {
         return this._signature;
      }
   }

   class KotlinFunction : JvmFunctionSignature {
      private final val _signature: String
      public final val methodDesc: String
         public final get() {
            return this.signature.getDesc();
         }

      public final val methodName: String
         public final get() {
            return this.signature.getName();
         }

      public final val signature: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature.Method

      fun KotlinFunction(var1: JvmMemberSignature.Method) {
         super(null);
         this.signature = var1;
         this._signature = var1.asString();
      }

      public override fun asString(): String {
         return this._signature;
      }
   }
}
