package kotlin.reflect.full

import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

@JvmSynthetic
// $VF: Class flags could not be determined
internal class `KClasses$isSubclassOf$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = new KClasses$isSubclassOf$1();

   override fun get(var1: Any): Any {
      return KClasses.getSuperclasses(var1 as KClass<?>);
   }

   override fun getName(): java.lang.String {
      return "superclasses";
   }

   override fun getOwner(): KDeclarationContainer {
      return Reflection.getOrCreateKotlinPackage(KClasses.class, "kotlin-reflection");
   }

   override fun getSignature(): java.lang.String {
      return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
   }
}
