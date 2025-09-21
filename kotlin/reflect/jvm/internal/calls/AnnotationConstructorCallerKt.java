package kotlin.reflect.jvm.internal.calls

import java.lang.annotation.Annotation
import java.lang.reflect.InvocationHandler
import java.lang.reflect.Method
import java.lang.reflect.Proxy
import java.util.ArrayList
import java.util.Arrays
import java.util.Objects
import java.util.Map.Entry
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.reflect.KClass
import kotlin.reflect.KProperty
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError

@JvmSynthetic
fun `access$throwIllegalArgumentType`(var0: Int, var1: java.lang.String, var2: Class): Void {
   return throwIllegalArgumentType(var0, var1, var2);
}

@JvmSynthetic
fun `access$transformKotlinToJvm`(var0: Any, var1: Class): Any {
   return transformKotlinToJvm(var0, var1);
}

internal fun <T : Any> createAnnotationInstance(annotationClass: Class<T>, values: Map<String, Any>, methods: List<Method>): T {
   var var6: Any = Proxy.newProxyInstance(
      var0.getClassLoader(), new Class[]{var0}, new InvocationHandler(var0, LazyKt.lazy((new Function0<java.lang.String>(var0, var1) {
         final Class $annotationClass;
         final java.util.Map $values;

         {
            super(0);
            this.$annotationClass = var1;
            this.$values = var2;
         }

         public final java.lang.String invoke() {
            var var1: StringBuilder = new StringBuilder();
            var1.append('@');
            var1.append(this.$annotationClass.getCanonicalName());
            CollectionsKt.joinTo$default(this.$values.entrySet(), var1, ", ", "(", ")", 0, null, <unrepresentable>.INSTANCE, 48, null);
            var var2: java.lang.String = var1.toString();
            return var2;
         }
      }) as Function0), null, LazyKt.lazy((new Function0<Integer>(var1) {
         final java.util.Map $values;

         {
            super(0);
            this.$values = var1;
         }

         public final int invoke() {
            var var4: java.util.Iterator = this.$values.entrySet().iterator();
            var var2: Int = 0;

            while (var4.hasNext()) {
               var var5: Entry = var4.next() as Entry;
               var var3: java.lang.String = var5.getKey() as java.lang.String;
               var var6: Any = var5.getValue();
               var var1: Int;
               if (var6 is boolean[]) {
                  var1 = Arrays.hashCode(var6 as boolean[]);
               } else if (var6 is char[]) {
                  var1 = Arrays.hashCode(var6 as char[]);
               } else if (var6 is byte[]) {
                  var1 = Arrays.hashCode(var6 as byte[]);
               } else if (var6 is short[]) {
                  var1 = Arrays.hashCode(var6 as short[]);
               } else if (var6 is int[]) {
                  var1 = Arrays.hashCode(var6 as int[]);
               } else if (var6 is float[]) {
                  var1 = Arrays.hashCode(var6 as float[]);
               } else if (var6 is long[]) {
                  var1 = Arrays.hashCode(var6 as long[]);
               } else if (var6 is double[]) {
                  var1 = Arrays.hashCode(var6 as double[]);
               } else if (var6 is Object[]) {
                  var1 = Arrays.hashCode(var6 as Object[]);
               } else {
                  var1 = var6.hashCode();
               }

               var2 += var1 xor var3.hashCode() * 127;
            }

            return var2;
         }
      }) as Function0), null, new Function1<Object, java.lang.Boolean>(var0, var2, var1) {
         final Class $annotationClass;
         final java.util.List $methods;
         final java.util.Map $values;

         {
            super(1);
            this.$annotationClass = var1;
            this.$methods = var2;
            this.$values = var3;
         }

         public final boolean invoke(Object var1) {
            var var5: Any;
            if (var1 !is Annotation) {
               var5 = null;
            } else {
               var5 = var1;
            }

            var var7: Annotation = var5 as Annotation;
            var5 = null;
            if (var7 != null) {
               var var16: KClass = JvmClassMappingKt.getAnnotationClass(var7);
               var5 = null;
               if (var16 != null) {
                  var5 = JvmClassMappingKt.getJavaClass(var16);
               }
            }

            if (var5 == this.$annotationClass) {
               var var2: Boolean;
               label78: {
                  var5 = this.$methods;
                  if (this.$methods !is java.util.Collection || !(this.$methods as java.util.Collection).isEmpty()) {
                     for (Method var14 : var5) {
                        var7 = (Annotation)this.$values.get(var14.getName());
                        var var15: Any = var14.invoke(var1);
                        var var9: Boolean;
                        if (var7 is boolean[]) {
                           var var18: BooleanArray = var7 as boolean[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.BooleanArray");
                           var9 = Arrays.equals(var18, var15 as boolean[]);
                        } else if (var7 is char[]) {
                           var var19: CharArray = var7 as char[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.CharArray");
                           var9 = Arrays.equals(var19, var15 as char[]);
                        } else if (var7 is byte[]) {
                           var var20: ByteArray = var7 as byte[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.ByteArray");
                           var9 = Arrays.equals(var20, var15 as byte[]);
                        } else if (var7 is short[]) {
                           var var21: ShortArray = var7 as short[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.ShortArray");
                           var9 = Arrays.equals(var21, var15 as short[]);
                        } else if (var7 is int[]) {
                           var var22: IntArray = var7 as int[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.IntArray");
                           var9 = Arrays.equals(var22, var15 as int[]);
                        } else if (var7 is float[]) {
                           var var23: FloatArray = var7 as float[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.FloatArray");
                           var9 = Arrays.equals(var23, var15 as float[]);
                        } else if (var7 is long[]) {
                           var var24: LongArray = var7 as long[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.LongArray");
                           var9 = Arrays.equals(var24, var15 as long[]);
                        } else if (var7 is double[]) {
                           var var25: DoubleArray = var7 as double[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.DoubleArray");
                           var9 = Arrays.equals(var25, var15 as double[]);
                        } else if (var7 is Object[]) {
                           var var26: Array<Any> = var7 as Object[];
                           Objects.requireNonNull(var15, "null cannot be cast to non-null type kotlin.Array<*>");
                           var9 = Arrays.equals(var26, var15 as Object[]);
                        } else {
                           var9 = var7 == var15;
                        }

                        if (!var9) {
                           var2 = false;
                           break label78;
                        }
                     }
                  }

                  var2 = true;
               }

               if (var2) {
                  return true;
               }
            }

            return false;
         }
      }, var1) {
         final Class $annotationClass;
         final <unrepresentable> $equals$2;
         final Lazy $hashCode;
         final KProperty $hashCode$metadata;
         final Lazy $toString;
         final KProperty $toString$metadata;
         final java.util.Map $values;

         {
            this.$annotationClass = var1;
            this.$toString = var2;
            this.$toString$metadata = var3;
            this.$hashCode = var4;
            this.$hashCode$metadata = var5;
            this.$equals$2 = var6;
            this.$values = var7;
         }

         @Override
         public final Object invoke(Object var1, Method var2, Object[] var3) {
            var1 = var2.getName();
            if (var1 != null) {
               var var4: Int = var1.hashCode();
               if (var4 != -1776922004) {
                  if (var4 != 147696667) {
                     if (var4 == 1444986633 && var1.equals("annotationType")) {
                        return this.$annotationClass;
                     }
                  } else if (var1.equals("hashCode")) {
                     return this.$hashCode.getValue();
                  }
               } else if (var1.equals("toString")) {
                  return this.$toString.getValue();
               }
            }

            if (var1 == "equals" && var3 != null && var3.length == 1) {
               var1 = this.$equals$2.invoke(ArraysKt.single(var3));
            } else {
               if (!this.$values.containsKey(var1)) {
                  var1 = new StringBuilder();
                  var1.append("Method is not supported: ");
                  var1.append(var2);
                  var1.append(" (args: ");
                  if (var3 == null) {
                     var3 = new Object[0];
                  }

                  var1.append(ArraysKt.toList(var3));
                  var1.append(')');
                  throw (new KotlinReflectionInternalError(var1.toString())) as java.lang.Throwable;
               }

               var1 = this.$values.get(var1);
            }

            return var1;
         }
      }
   );
   Objects.requireNonNull(var6, "null cannot be cast to non-null type T");
   return (T)var6;
}

@JvmSynthetic
fun `createAnnotationInstance$default`(var0: Class, var1: java.util.Map, var2: java.util.List, var3: Int, var4: Any): Any {
   if ((var3 and 4) != 0) {
      var4 = var1.keySet();
      var var5: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
      var var7: java.util.Iterator = var4.iterator();

      while (var7.hasNext()) {
         var5.add(var0.getDeclaredMethod(var7.next() as java.lang.String));
      }

      var2 = var5 as java.util.List;
   }

   return createAnnotationInstance(var0, var1, var2);
}

private fun throwIllegalArgumentType(index: Int, name: String, expectedJvmType: Class<*>): Nothing {
   var var4: KClass;
   if (var2 == Class::class.java) {
      var4 = KClass::class;
   } else if (var2.isArray() && var2.getComponentType() == Class::class.java) {
      var4 = Array<KClass>::class;
   } else {
      var4 = JvmClassMappingKt.getKotlinClass(var2);
   }

   var var6: java.lang.String;
   if (var4.getQualifiedName() == (Array<Any>::class).getQualifiedName()) {
      var var3: StringBuilder = new StringBuilder();
      var3.append(var4.getQualifiedName());
      var3.append('<');
      var2 = JvmClassMappingKt.getJavaClass(var4).getComponentType();
      var3.append(JvmClassMappingKt.getKotlinClass(var2).getQualifiedName());
      var3.append('>');
      var6 = var3.toString();
   } else {
      var6 = var4.getQualifiedName();
   }

   var var7: StringBuilder = new StringBuilder();
   var7.append("Argument #");
   var7.append(var0);
   var7.append(' ');
   var7.append(var1);
   var7.append(" is not of the required type ");
   var7.append(var6);
   throw (new IllegalArgumentException(var7.toString())) as java.lang.Throwable;
}

private fun Any?.transformKotlinToJvm(expectedType: Class<*>): Any? {
   if (var0 is Class<*>) {
      return null;
   } else {
      var var5: Any;
      if (var0 is KClass) {
         var5 = JvmClassMappingKt.getJavaClass(var0 as KClass);
      } else {
         var5 = (java.util.Collection)var0;
         if (var0 is Object[]) {
            var5 = var0 as Object[];
            if (var0 as Object[] is Class[]) {
               return null;
            }

            if (var5 is KClass[]) {
               Objects.requireNonNull(var0, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
               var var7: Array<KClass> = var0 as KClass[];
               var5 = new ArrayList((var0 as KClass[]).length);
               var var3: Int = (var0 as KClass[]).length;

               for (int var2 = 0; var2 < var3; var2++) {
                  var5.add(JvmClassMappingKt.getJavaClass(var7[var2]));
               }

               var5 = (var5 as java.util.List).toArray(new Class[0]);
               Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T>");
            }
         }
      }

      var0 = null;
      if (var1.isInstance(var5)) {
         var0 = var5;
      }

      return var0;
   }
}

