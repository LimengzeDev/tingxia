package kotlinx.coroutines.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Modifier
import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlinx.coroutines.CopyableThrowable

private final val ctorCache: CtorCache
private final val throwableFields: Int

@JvmSynthetic
fun `access$createConstructor`(var0: Class): Function1 {
   return createConstructor(var0);
}

private fun <E : Throwable> createConstructor(clz: Class<E>): (Throwable) -> Throwable? {
   var var5: Function1 = <unrepresentable>.INSTANCE;
   if (throwableFields != fieldsCountOrDefault(var0, 0)) {
      return var5;
   } else {
      var var4: Array<Constructor> = var0.getConstructors();
      var var6: java.util.Collection = new ArrayList(var4.length);
      var var2: Int = var4.length;
      var var1: Int = 0;

      while (true) {
         var var8: Function1 = null;
         if (var1 >= var2) {
            var var19: java.util.Iterator = (var6 as java.util.List).iterator();
            if (var19.hasNext()) {
               var8 = (Function1)var19.next();
               if (var19.hasNext()) {
                  var1 = ((var8 as Pair).getSecond() as java.lang.Number).intValue();
                  var4 = var8;

                  do {
                     var var17: Any = var19.next();
                     var var14: Int = ((var17 as Pair).getSecond() as java.lang.Number).intValue();
                     var2 = var1;
                     var8 = var4;
                     if (var1 < var14) {
                        var8 = (Function1)var17;
                        var2 = var14;
                     }

                     var1 = var2;
                     var4 = var8;
                  } while (var19.hasNext());
               }
            }

            var var16: Pair = var8 as Pair;
            var8 = var5;
            if (var16 != null) {
               var8 = var16.getFirst() as Function1;
               if (var8 == null) {
                  var8 = var5;
               }
            }

            return var8;
         }

         var var9: Constructor = var4[var1];
         var var7: Array<Class> = var4[var1].getParameterTypes();
         var var3: Int = var7.length;
         var var10: Pair;
         if (var7.length != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  var10 = TuplesKt.to(null, -1);
               } else if (var7[0] == java.lang.String::class.java && var7[1] == java.lang.Throwable::class.java) {
                  var10 = TuplesKt.to(safeCtor((new Function1<java.lang.Throwable, java.lang.Throwable>(var9) {
                     final Constructor<?> $constructor;

                     {
                        super(1);
                        this.$constructor = var1;
                     }

                     public final java.lang.Throwable invoke(java.lang.Throwable var1) {
                        var var2: Any = this.$constructor.newInstance(var1.getMessage(), var1);
                        return var2 as java.lang.Throwable;
                     }
                  }) as Function1<? super java.lang.Throwable, ? extends java.lang.Throwable>), 3);
               } else {
                  var10 = TuplesKt.to(null, -1);
               }
            } else {
               var var18: Class = var7[0];
               if (var7[0] == java.lang.String::class.java) {
                  var10 = TuplesKt.to(safeCtor((new Function1<java.lang.Throwable, java.lang.Throwable>(var9) {
                     final Constructor<?> $constructor;

                     {
                        super(1);
                        this.$constructor = var1;
                     }

                     public final java.lang.Throwable invoke(java.lang.Throwable var1) {
                        var var2: Any = this.$constructor.newInstance(var1.getMessage());
                        var var3: java.lang.Throwable = var2 as java.lang.Throwable;
                        (var2 as java.lang.Throwable).initCause(var1);
                        return var3;
                     }
                  }) as Function1<? super java.lang.Throwable, ? extends java.lang.Throwable>), 2);
               } else if (var18 == java.lang.Throwable::class.java) {
                  var10 = TuplesKt.to(safeCtor((new Function1<java.lang.Throwable, java.lang.Throwable>(var9) {
                     final Constructor<?> $constructor;

                     {
                        super(1);
                        this.$constructor = var1;
                     }

                     public final java.lang.Throwable invoke(java.lang.Throwable var1) {
                        var var2: Any = this.$constructor.newInstance(var1);
                        return var2 as java.lang.Throwable;
                     }
                  }) as Function1<? super java.lang.Throwable, ? extends java.lang.Throwable>), 1);
               } else {
                  var10 = TuplesKt.to(null, -1);
               }
            }
         } else {
            var10 = TuplesKt.to(safeCtor((new Function1<java.lang.Throwable, java.lang.Throwable>(var9) {
               final Constructor<?> $constructor;

               {
                  super(1);
                  this.$constructor = var1;
               }

               public final java.lang.Throwable invoke(java.lang.Throwable var1) {
                  var var2: Any = this.$constructor.newInstance();
                  var var3: java.lang.Throwable = var2 as java.lang.Throwable;
                  (var2 as java.lang.Throwable).initCause(var1);
                  return var3;
               }
            }) as Function1<? super java.lang.Throwable, ? extends java.lang.Throwable>), 0);
         }

         var6.add(var10);
         var1++;
      }
   }
}

private tailrec fun Class<*>.fieldsCount(accumulator: Int): Int {
   var var7: Int;
   var var8: Class;
   do {
      var var6: Array<Field> = var0.getDeclaredFields();
      var var5: Int = var6.length;
      var7 = 0;
      var var4: Int = 0;

      while (var7 < var5) {
         var var3: Int = var4;
         if (Modifier.isStatic(var6[var7].getModifiers()) xor true) {
            var3 = var4 + 1;
         }

         var7++;
         var4 = var3;
      }

      var7 = var1 + var4;
      var8 = var0.getSuperclass();
      var0 = var8;
      var1 = var7;
   } while (var8 != null);

   return var7;
}

@JvmSynthetic
fun `fieldsCount$default`(var0: Class, var1: Int, var2: Int, var3: Any): Int {
   if ((var2 and 1) != 0) {
      var1 = 0;
   }

   return fieldsCount(var0, var1);
}

private fun Class<*>.fieldsCountOrDefault(defaultValue: Int): Int {
   JvmClassMappingKt.getKotlinClass(var0);

   label16:
   try {
      var var2: Result.Companion = Result.Companion;
      var6 = Result.constructor-impl(fieldsCount$default(var0, 0, 1, null));
   } catch (java.lang.Throwable var3) {
      var var5: Result.Companion = Result.Companion;
      var6 = Result.constructor-impl(ResultKt.createFailure(var3));
      break label16;
   }

   var var7: Any = var6;
   if (Result.isFailure-impl(var6)) {
      var7 = var1;
   }

   return (var7 as java.lang.Number).intValue();
}

private fun safeCtor(block: (Throwable) -> Throwable): (Throwable) -> Throwable? {
   return (
      new Function1<java.lang.Throwable, java.lang.Throwable>(var0) {
         final Function1<java.lang.Throwable, java.lang.Throwable> $block;

         {
            super(1);
            this.$block = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public final java.lang.Throwable invoke(java.lang.Throwable var1) {
            var var2: Function1 = this.$block;

            label46: {
               var var10000: java.lang.Throwable;
               label50: {
                  var var29: java.lang.Throwable;
                  try {
                     var var4: Result.Companion = Result.Companion;
                     var29 = var2.invoke(var1) as java.lang.Throwable;
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label50;
                  }

                  var var27: java.lang.Throwable = var29;

                  label51: {
                     try {
                        if (var1.getMessage() == var29.getMessage()) {
                           break label51;
                        }
                     } catch (java.lang.Throwable var7) {
                        var10000 = var7;
                        break label50;
                     }

                     var27 = var29;

                     try {
                        if (var29.getMessage() == var1.toString()) {
                           break label51;
                        }
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label50;
                     }

                     var27 = null;
                  }

                  label30:
                  try {
                     var26 = Result.constructor-impl(var27);
                     break label46;
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label30;
                  }
               }

               var var28: Result.Companion = Result.Companion;
               var26 = Result.constructor-impl(ResultKt.createFailure(var10000));
            }

            if (Result.isFailure-impl(var26)) {
               var26 = null;
            }

            return var26 as java.lang.Throwable;
         }
      }
   ) as Function1<java.lang.Throwable, java.lang.Throwable>;
}

internal fun <E : Throwable> tryCopyException(exception: E): E? {
   if (var0 is CopyableThrowable) {
      label17:
      try {
         var var5: Result.Companion = Result.Companion;
         var4 = Result.constructor-impl((var0 as CopyableThrowable).createCopy());
      } catch (java.lang.Throwable var2) {
         var var1: Result.Companion = Result.Companion;
         var4 = Result.constructor-impl(ResultKt.createFailure(var2));
         break label17;
      }

      var var6: Any = var4;
      if (Result.isFailure-impl(var4)) {
         var6 = null;
      }

      return (E)(var6 as java.lang.Throwable);
   } else {
      return (E)(ctorCache.get((Class<? extends java.lang.Throwable>)var0.getClass()).invoke(var0) as java.lang.Throwable);
   }
}

