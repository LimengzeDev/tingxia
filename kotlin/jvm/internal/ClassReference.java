package kotlin.jvm.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.util.ArrayList
import java.util.HashMap
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function10
import kotlin.jvm.functions.Function11
import kotlin.jvm.functions.Function12
import kotlin.jvm.functions.Function13
import kotlin.jvm.functions.Function14
import kotlin.jvm.functions.Function15
import kotlin.jvm.functions.Function16
import kotlin.jvm.functions.Function17
import kotlin.jvm.functions.Function18
import kotlin.jvm.functions.Function19
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function20
import kotlin.jvm.functions.Function21
import kotlin.jvm.functions.Function22
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.functions.Function5
import kotlin.jvm.functions.Function6
import kotlin.jvm.functions.Function7
import kotlin.jvm.functions.Function8
import kotlin.jvm.functions.Function9
import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KFunction
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.KVisibility

class ClassReference(jClass: Class<*>) : KClass<Object>, ClassBasedDeclarationContainer {
   @JvmStatic
   public ClassReference.Companion Companion = new ClassReference.Companion(null);
   @JvmStatic
   private java.util.Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
   @JvmStatic
   private HashMap<java.lang.String, java.lang.String> classFqNames;
   @JvmStatic
   private HashMap<java.lang.String, java.lang.String> primitiveFqNames;
   @JvmStatic
   private HashMap<java.lang.String, java.lang.String> primitiveWrapperFqNames;
   @JvmStatic
   private java.util.Map<java.lang.String, java.lang.String> simpleNames;

   public open val annotations: List<Annotation>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val constructors: Collection<KFunction<Any>>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isAbstract: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isCompanion: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isData: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isFinal: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isFun: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isInner: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isOpen: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isSealed: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val isValue: Boolean
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val jClass: Class<*>
   public open val members: Collection<KCallable<*>>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val nestedClasses: Collection<KClass<*>>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val objectInstance: Any?
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val qualifiedName: String?
      public open get() {
         return Companion.getClassQualifiedName(this.getJClass());
      }

   public open val sealedSubclasses: List<KClass<out Any>>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val simpleName: String?
      public open get() {
         return Companion.getClassSimpleName(this.getJClass());
      }

   public open val supertypes: List<KType>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val typeParameters: List<KTypeParameter>
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }

   public open val visibility: KVisibility?
      public open get() {
         this.error();
         throw new KotlinNothingValueException();
      }


   @JvmStatic
   fun {
      var var0: Int = 0;
      var var2: java.lang.Iterable = CollectionsKt.listOf(
         new Class[]{
            Function0.class,
            Function1.class,
            Function2.class,
            Function3.class,
            Function4.class,
            Function5.class,
            Function6.class,
            Function7.class,
            Function8.class,
            Function9.class,
            Function10.class,
            Function11.class,
            Function12.class,
            Function13.class,
            Function14.class,
            Function15.class,
            Function16.class,
            Function17.class,
            Function18.class,
            Function19.class,
            Function20.class,
            Function21.class,
            Function22.class
         }
      );
      var var1: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

      for (Object var3 : var2) {
         if (var0 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var1.add(TuplesKt.to(var3 as Class<*>, var0));
         var0++;
      }

      FUNCTION_CLASSES = MapsKt.toMap(var1);
      var var11: HashMap = new HashMap();
      var11.put("boolean", "kotlin.Boolean");
      var11.put("char", "kotlin.Char");
      var11.put("byte", "kotlin.Byte");
      var11.put("short", "kotlin.Short");
      var11.put("int", "kotlin.Int");
      var11.put("float", "kotlin.Float");
      var11.put("long", "kotlin.Long");
      var11.put("double", "kotlin.Double");
      primitiveFqNames = var11;
      var var18: HashMap = new HashMap();
      var18.put("java.lang.Boolean", "kotlin.Boolean");
      var18.put("java.lang.Character", "kotlin.Char");
      var18.put("java.lang.Byte", "kotlin.Byte");
      var18.put("java.lang.Short", "kotlin.Short");
      var18.put("java.lang.Integer", "kotlin.Int");
      var18.put("java.lang.Float", "kotlin.Float");
      var18.put("java.lang.Long", "kotlin.Long");
      var18.put("java.lang.Double", "kotlin.Double");
      primitiveWrapperFqNames = var18;
      var var8: HashMap = new HashMap();
      var8.put("java.lang.Object", "kotlin.Any");
      var8.put("java.lang.String", "kotlin.String");
      var8.put("java.lang.CharSequence", "kotlin.CharSequence");
      var8.put("java.lang.Throwable", "kotlin.Throwable");
      var8.put("java.lang.Cloneable", "kotlin.Cloneable");
      var8.put("java.lang.Number", "kotlin.Number");
      var8.put("java.lang.Comparable", "kotlin.Comparable");
      var8.put("java.lang.Enum", "kotlin.Enum");
      var8.put("java.lang.annotation.Annotation", "kotlin.Annotation");
      var8.put("java.lang.Iterable", "kotlin.collections.Iterable");
      var8.put("java.util.Iterator", "kotlin.collections.Iterator");
      var8.put("java.util.Collection", "kotlin.collections.Collection");
      var8.put("java.util.List", "kotlin.collections.List");
      var8.put("java.util.Set", "kotlin.collections.Set");
      var8.put("java.util.ListIterator", "kotlin.collections.ListIterator");
      var8.put("java.util.Map", "kotlin.collections.Map");
      var8.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
      var8.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
      var8.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
      var8.putAll(var11);
      var8.putAll(var18);
      var var12: java.util.Collection = var11.values();

      for (Object var4 : var12) {
         var var13: java.util.Map = var8;
         var4 = var4 as java.lang.String;
         var var5: StringBuilder = new StringBuilder();
         var5.append("kotlin.jvm.internal.");
         var5.append(StringsKt.substringAfterLast$default((java.lang.String)var4, '.', null, 2, null));
         var5.append("CompanionObject");
         var var6: java.lang.String = var5.toString();
         var5 = new StringBuilder();
         var5.append((java.lang.String)var4);
         var5.append(".Companion");
         var4 = TuplesKt.to(var6, var5.toString());
         var13.put(((Pair)var4).getFirst(), ((Pair)var4).getSecond());
      }

      var var14: java.util.Map = var8;

      for (Entry var20 : FUNCTION_CLASSES.entrySet()) {
         var var25: Class = var20.getKey() as Class<*>;
         var0 = (var20.getValue() as java.lang.Number).intValue();
         var var26: java.lang.String = var25.getName();
         var var21: StringBuilder = new StringBuilder();
         var21.append("kotlin.Function");
         var21.append(var0);
         var8.put(var26, var21.toString());
      }

      classFqNames = var8;
      var var16: java.util.Map = var8;
      var var9: java.util.Map = new LinkedHashMap(MapsKt.mapCapacity(var8.size()));

      for (Entry var17 : var16.entrySet()) {
         var9.put(var17.getKey(), StringsKt.substringAfterLast$default(var17.getValue() as java.lang.String, '.', null, 2, null));
      }

      simpleNames = var9;
   }

   init {
      this.jClass = var1;
   }

   private fun error(): Nothing {
      throw new KotlinReflectionNotSupportedError();
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is ClassReference && JvmClassMappingKt.<Object>getJavaObjectType(this as KClass<Object>) == JvmClassMappingKt.getJavaObjectType(var1 as KClass)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override fun hashCode(): Int {
      return JvmClassMappingKt.getJavaObjectType(this as KClass<Object>).hashCode();
   }

   public override fun isInstance(value: Any?): Boolean {
      return Companion.isInstance(var1, this.getJClass());
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getJClass().toString());
      var1.append(" (Kotlin reflection is not available)");
      return var1.toString();
   }

   companion object Companion private constructor() {
      private final val FUNCTION_CLASSES: Map<Class<out () -> *>, Int>
      private final val classFqNames: HashMap<String, String>
      private final val primitiveFqNames: HashMap<String, String>
      private final val primitiveWrapperFqNames: HashMap<String, String>
      private final val simpleNames: Map<String, String>


      public fun getClassQualifiedName(jClass: Class<*>): String? {
         var var7: java.lang.String;
         if (var1.isAnonymousClass()) {
            var7 = null;
         } else if (var1.isLocalClass()) {
            var7 = null;
         } else if (var1.isArray()) {
            var var8: Class = var1.getComponentType();
            var var5: java.lang.String = null;
            if (var8.isPrimitive()) {
               var var9: java.lang.String = ClassReference.access$getClassFqNames$cp().get(var8.getName()) as java.lang.String;
               var5 = null;
               if (var9 != null) {
                  var var6: StringBuilder = new StringBuilder();
                  var6.append(var9);
                  var6.append("Array");
                  var5 = var6.toString();
               }
            }

            var7 = var5;
            if (var5 == null) {
               var7 = "kotlin.Array";
            }
         } else {
            var var10: java.lang.String = ClassReference.access$getClassFqNames$cp().get(var1.getName()) as java.lang.String;
            var7 = var10;
            if (var10 == null) {
               var7 = var1.getCanonicalName();
            }
         }

         return var7;
      }

      public fun getClassSimpleName(jClass: Class<*>): String? {
         var var9: java.lang.String;
         if (var1.isAnonymousClass()) {
            var9 = null;
         } else if (var1.isLocalClass()) {
            var var15: java.lang.String = var1.getSimpleName();
            var var12: Method = var1.getEnclosingMethod();
            if (var12 != null) {
               var var10: StringBuilder = new StringBuilder();
               var10.append(var12.getName());
               var10.append('$');
               var var13: java.lang.String = StringsKt.substringAfter$default(var15, var10.toString(), null, 2, null);
               if (var13 != null) {
                  return var13;
               }
            }

            var var11: Constructor = var1.getEnclosingConstructor();
            if (var11 != null) {
               var var6: StringBuilder = new StringBuilder();
               var6.append(var11.getName());
               var6.append('$');
               var9 = StringsKt.substringAfter$default(var15, var6.toString(), null, 2, null);
            } else {
               var9 = StringsKt.substringAfter$default(var15, '$', null, 2, null);
            }
         } else if (var1.isArray()) {
            var var16: Class = var1.getComponentType();
            var var7: java.lang.String = null;
            if (var16.isPrimitive()) {
               var var17: java.lang.String = ClassReference.access$getSimpleNames$cp().get(var16.getName()) as java.lang.String;
               var7 = null;
               if (var17 != null) {
                  var var8: StringBuilder = new StringBuilder();
                  var8.append(var17);
                  var8.append("Array");
                  var7 = var8.toString();
               }
            }

            var9 = var7;
            if (var7 == null) {
               var9 = "Array";
            }
         } else {
            var var14: java.lang.String = ClassReference.access$getSimpleNames$cp().get(var1.getName()) as java.lang.String;
            var9 = var14;
            if (var14 == null) {
               var9 = var1.getSimpleName();
            }
         }

         return var9;
      }

      public fun isInstance(value: Any?, jClass: Class<*>): Boolean {
         var var3: java.util.Map = ClassReference.access$getFUNCTION_CLASSES$cp();
         var var4: Int = var3.get(var2) as Integer;
         if (var4 != null) {
            return TypeIntrinsics.isFunctionOfArity(var1, var4.intValue());
         } else {
            var var5: Class = var2;
            if (var2.isPrimitive()) {
               var5 = JvmClassMappingKt.getJavaObjectType(JvmClassMappingKt.getKotlinClass(var2));
            }

            return var5.isInstance(var1);
         }
      }
   }
}
