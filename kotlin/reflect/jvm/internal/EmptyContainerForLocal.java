package kotlin.reflect.jvm.internal

import kotlin.reflect.KCallable
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.name.Name

internal object EmptyContainerForLocal private constructor() : KDeclarationContainerImpl {
   @JvmStatic
   public EmptyContainerForLocal INSTANCE = new EmptyContainerForLocal();

   public open val constructorDescriptors: Collection<ConstructorDescriptor>
      public open get() {
         this.fail();
         throw null;
      }

   public open val jClass: Class<*>
      public open get() {
         this.fail();
         throw null;
      }

   public open val members: Collection<KCallable<*>>
      public open get() {
         this.fail();
         throw null;
      }



   private fun fail(): Nothing {
      throw (
         new KotlinReflectionInternalError(
            "Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection"
         )
      ) as java.lang.Throwable;
   }

   public override fun getFunctions(name: Name): Collection<FunctionDescriptor> {
      this.fail();
      throw null;
   }

   public override fun getLocalProperty(index: Int): PropertyDescriptor? {
      return null;
   }

   public override fun getProperties(name: Name): Collection<PropertyDescriptor> {
      this.fail();
      throw null;
   }
}
