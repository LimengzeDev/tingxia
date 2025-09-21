package com.hjq.gson.factory.constructor

import com.google.gson.Gson
import com.google.gson.internal.ObjectConstructor
import com.google.gson.reflect.TypeToken
import java.util.ArrayList
import java.util.Arrays
import java.util.LinkedHashSet
import java.util.Objects
import java.util.AbstractMap.SimpleEntry
import java.util.Map.Entry
import kotlin.collections.MutableMap.MutableEntry
import kotlin.reflect.KCallable
import kotlin.reflect.KClassifier
import kotlin.reflect.KFunction
import kotlin.reflect.KParameter
import kotlin.reflect.KType
import kotlin.reflect.full.KClasses
import kotlin.reflect.jvm.KCallablesJvm
import kotlin.reflect.jvm.ReflectJvmMapping

class KotlinDataClassDefaultValueConstructor<T>(mainConstructor: MainConstructor, gson: Gson, rawType: Class<*>) : ObjectConstructor<T> {
   @JvmStatic
   private Object ABSENT_VALUE = new Object();
   @JvmStatic
   public KotlinDataClassDefaultValueConstructor.Companion Companion = new KotlinDataClassDefaultValueConstructor.Companion(null);

   private final val gson: Gson
   private final val mainConstructor: MainConstructor
   private final val rawType: Class<*>

   init {
      this.mainConstructor = var1;
      this.gson = var2;
      this.rawType = var3;
   }

   private fun getTypeDefaultValue(type: KType): Any? {
      var var2: KClassifier = var1.getClassifier();
      if (var2 == java.lang.String::class) {
         return "";
      } else if (var2 == java.lang.Boolean::class) {
         return false;
      } else if (var2 == Int::class) {
         return 0;
      } else if (var2 == java.lang.Long::class) {
         return 0L;
      } else if (var2 == java.lang.Float::class) {
         return 0.0F;
      } else if (var2 == java.lang.Double::class) {
         return 0.0;
      } else if (var2 == java.lang.Short::class) {
         return (short)0;
      } else if (var2 == java.lang.Byte::class) {
         return (byte)0;
      } else if (var2 == Character::class) {
         return '\u0000';
      } else {
         var var3: TypeToken = TypeToken.get(ReflectJvmMapping.getJavaType(var1));
         if (var3 == null) {
            return null;
         } else {
            var var4: ObjectConstructor = this.mainConstructor.get(this.gson, var3);
            return if (var4 == null) null else var4.construct();
         }
      }
   }

   public override fun construct(): Any? {
      var var5: KFunction = KClasses.getPrimaryConstructor(JvmClassMappingKt.getKotlinClass(this.rawType));
      if (var5 == null) {
         return null;
      } else {
         KCallablesJvm.setAccessible(var5 as KCallable, true);
         var var4: Int = var5.getParameters().size();
         var var12: Array<Any> = new Object[var4];

         for (int var1 = 0; var1 < var4; var1++) {
            var12[var1] = ABSENT_VALUE;
         }

         var var8: Boolean = true;
         if (var4 > 0) {
            var var9: Int = 0;
            var8 = true;

            while (true) {
               var var10: Int = var9 + 1;
               if (var12[var9] === ABSENT_VALUE) {
                  var var7: KParameter = var5.getParameters().get(var9) as KParameter;
                  if (var7.isOptional()) {
                     var8 = false;
                  } else if (var7.getType().isMarkedNullable()) {
                     var12[var9] = null;
                  } else {
                     var12[var9] = this.getTypeDefaultValue(var7.getType());
                  }
               }

               if (var10 >= var4) {
                  break;
               }

               var9 = var10;
            }
         }

         var var11: Any;
         if (var8) {
            var11 = var5.call(Arrays.copyOf(var12, var4));
         } else {
            var11 = var5.callBy((new KotlinDataClassDefaultValueConstructor.IndexedParameterMap(var5.getParameters(), var12)) as java.util.Map);
         }

         Objects.requireNonNull(var11, "null cannot be cast to non-null type T of com.hjq.gson.factory.constructor.KotlinDataClassDefaultValueConstructor");
         return (T)var11;
      }
   }

   companion object Companion private constructor() {
      private final val ABSENT_VALUE: Any

   }

   class IndexedParameterMap(parameterKeys: List<KParameter>, vararg parameterValues: Any) : AbstractMutableMap<KParameter, Object> {
      private Object[] parameterValues;

      public open val entries: MutableSet<MutableEntry<KParameter, Any?>>
         public open get() {
            var var3: java.lang.Iterable = this.parameterKeys;
            var var2: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.parameterKeys, 10));
            var var4: java.util.Iterator = var3.iterator();

            for (int var1 = 0; var4.hasNext(); var1++) {
               var var7: Any = var4.next();
               if (var1 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var2.add(new SimpleEntry<>(var7 as KParameter, this.parameterValues[var1]));
            }

            var3 = var2 as java.util.List;
            var2 = new LinkedHashSet();

            for (Object var10 : var3) {
               var var5: Boolean;
               if ((var10 as SimpleEntry).getValue() != KotlinDataClassDefaultValueConstructor.access$getABSENT_VALUE$cp()) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5) {
                  var2.add(var10);
               }
            }

            return var2 as java.util.Set<Entry<KParameter, Object>>;
         }

      private final val parameterKeys: List<KParameter>
      private final val parameterValues: Array<Any?>

      init {
         this.parameterKeys = var1;
         this.parameterValues = var2;
      }

      public open fun containsKey(key: KParameter): Boolean {
         var var2: Boolean;
         if (this.parameterValues[var1.getIndex()] != KotlinDataClassDefaultValueConstructor.access$getABSENT_VALUE$cp()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public open operator fun get(key: KParameter): Any? {
         var var2: Any = this.parameterValues[var1.getIndex()];
         if (var2 === KotlinDataClassDefaultValueConstructor.access$getABSENT_VALUE$cp()) {
            var2 = null;
         }

         return var2;
      }

      public open fun put(key: KParameter, value: Any?): Any? {
         return null;
      }
   }
}
