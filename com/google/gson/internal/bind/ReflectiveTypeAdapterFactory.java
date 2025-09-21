package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
   private final ConstructorConstructor constructorConstructor;
   private final Excluder excluder;
   private final FieldNamingStrategy fieldNamingPolicy;
   private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
   private final List<ReflectionAccessFilter> reflectionFilters;

   public ReflectiveTypeAdapterFactory(
      ConstructorConstructor var1, FieldNamingStrategy var2, Excluder var3, JsonAdapterAnnotationTypeAdapterFactory var4, List<ReflectionAccessFilter> var5
   ) {
      this.constructorConstructor = var1;
      this.fieldNamingPolicy = var2;
      this.excluder = var3;
      this.jsonAdapterFactory = var4;
      this.reflectionFilters = var5;
   }

   private static <M extends AccessibleObject & Member> void checkAccessible(Object var0, M var1) {
      if (Modifier.isStatic(((Member)var1).getModifiers())) {
         var0 = null;
      }

      if (!ReflectionAccessFilterHelper.canAccess(var1, var0)) {
         String var3 = ReflectionHelper.getAccessibleObjectDescription(var1, true);
         var0 = new StringBuilder();
         var0.append(var3);
         var0.append(
            " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."
         );
         throw new JsonIOException(var0.toString());
      }
   }

   private ReflectiveTypeAdapterFactory.BoundField createBoundField(
      Gson var1, Field var2, Method var3, String var4, TypeToken<?> var5, boolean var6, boolean var7, boolean var8
   ) {
      boolean var12 = Primitives.isPrimitive(var5.getRawType());
      int var9 = var2.getModifiers();
      boolean var10;
      if (Modifier.isStatic(var9) && Modifier.isFinal(var9)) {
         var10 = true;
      } else {
         var10 = false;
      }

      JsonAdapter var14 = var2.getAnnotation(JsonAdapter.class);
      TypeAdapter var13 = null;
      if (var14 != null) {
         var13 = this.jsonAdapterFactory.getTypeAdapter(this.constructorConstructor, var1, var5, var14);
      }

      boolean var11;
      if (var13 != null) {
         var11 = true;
      } else {
         var11 = false;
      }

      if (var13 == null) {
         var13 = var1.getAdapter(var5);
      }

      return new ReflectiveTypeAdapterFactory.BoundField(this, var4, var2, var6, var7, var8, var3, var11, var13, var1, var5, var12, var10) {
         final ReflectiveTypeAdapterFactory this$0;
         final Method val$accessor;
         final boolean val$blockInaccessible;
         final Gson val$context;
         final TypeToken val$fieldType;
         final boolean val$isPrimitive;
         final boolean val$isStaticFinalField;
         final boolean val$jsonAdapterPresent;
         final TypeAdapter val$typeAdapter;

         {
            this.this$0 = var1;
            this.val$blockInaccessible = var6;
            this.val$accessor = var7;
            this.val$jsonAdapterPresent = var8;
            this.val$typeAdapter = var9;
            this.val$context = var10;
            this.val$fieldType = var11;
            this.val$isPrimitive = var12;
            this.val$isStaticFinalField = var13;
         }

         @Override
         void readIntoArray(JsonReader var1, int var2, Object[] var3) throws IOException, JsonParseException {
            Object var4 = this.val$typeAdapter.read(var1);
            if (var4 == null && this.val$isPrimitive) {
               StringBuilder var5 = new StringBuilder();
               var5.append("null is not allowed as value for record component '");
               var5.append(this.fieldName);
               var5.append("' of primitive type; at path ");
               var5.append(var1.getPath());
               throw new JsonParseException(var5.toString());
            } else {
               var3[var2] = var4;
            }
         }

         @Override
         void readIntoField(JsonReader var1, Object var2) throws IOException, IllegalAccessException {
            Object var3 = this.val$typeAdapter.read(var1);
            if (var3 != null || !this.val$isPrimitive) {
               if (this.val$blockInaccessible) {
                  ReflectiveTypeAdapterFactory.checkAccessible(var2, this.field);
               } else if (this.val$isStaticFinalField) {
                  var3 = ReflectionHelper.getAccessibleObjectDescription(this.field, false);
                  var2 = new StringBuilder();
                  var2.append("Cannot set value of 'static final' ");
                  var2.append((String)var3);
                  throw new JsonIOException(var2.toString());
               }

               this.field.set(var2, var3);
            }
         }

         @Override
         void write(JsonWriter var1, Object var2) throws IOException, IllegalAccessException {
            if (this.serialized) {
               if (this.val$blockInaccessible) {
                  Method var3 = this.val$accessor;
                  if (var3 == null) {
                     ReflectiveTypeAdapterFactory.checkAccessible(var2, this.field);
                  } else {
                     ReflectiveTypeAdapterFactory.checkAccessible(var2, var3);
                  }
               }

               Method var7 = this.val$accessor;
               Object var9;
               if (var7 != null) {
                  try {
                     var9 = var7.invoke(var2);
                  } catch (InvocationTargetException var4) {
                     var9 = ReflectionHelper.getAccessibleObjectDescription(this.val$accessor, false);
                     var2 = new StringBuilder();
                     var2.append("Accessor ");
                     var2.append((String)var9);
                     var2.append(" threw exception");
                     throw new JsonIOException(var2.toString(), var4.getCause());
                  }
               } else {
                  var9 = this.field.get(var2);
               }

               if (var9 != var2) {
                  var1.name(this.name);
                  if (this.val$jsonAdapterPresent) {
                     var2 = this.val$typeAdapter;
                  } else {
                     var2 = new TypeAdapterRuntimeTypeWrapper(this.val$context, this.val$typeAdapter, this.val$fieldType.getType());
                  }

                  var2.write(var1, var9);
               }
            }
         }
      };
   }

   private Map<String, ReflectiveTypeAdapterFactory.BoundField> getBoundFields(Gson var1, TypeToken<?> var2, Class<?> var3, boolean var4, boolean var5) {
      LinkedHashMap var18 = new LinkedHashMap();
      if (var3.isInterface()) {
         return var18;
      } else {
         Class var13 = var3;
         TypeToken var14 = var2;
         boolean var10 = var4;

         while (var13 != Object.class) {
            Field[] var19 = var13.getDeclaredFields();
            var4 = var10;
            if (var13 != var3) {
               var4 = var10;
               if (var19.length > 0) {
                  ReflectionAccessFilter.FilterResult var24 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, var13);
                  if (var24 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                     StringBuilder var23 = new StringBuilder();
                     var23.append("ReflectionAccessFilter does not permit using reflection for ");
                     var23.append(var13);
                     var23.append(" (supertype of ");
                     var23.append(var3);
                     var23.append("). Register a TypeAdapter for this type or adjust the access filter.");
                     throw new JsonIOException(var23.toString());
                  }

                  if (var24 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }
               }
            }

            for (Field var15 : var19) {
               boolean var11 = this.includeField(var15, true);
               var10 = this.includeField(var15, false);
               if (var11 || var10) {
                  ReflectiveTypeAdapterFactory.BoundField var12 = null;
                  Method var25;
                  if (var5) {
                     if (Modifier.isStatic(var15.getModifiers())) {
                        var25 = null;
                        var10 = false;
                     } else {
                        var25 = ReflectionHelper.getAccessor(var13, var15);
                        if (!var4) {
                           ReflectionHelper.makeAccessible(var25);
                        }

                        if (var25.getAnnotation(SerializedName.class) != null && var15.getAnnotation(SerializedName.class) == null) {
                           String var26 = ReflectionHelper.getAccessibleObjectDescription(var25, false);
                           StringBuilder var21 = new StringBuilder();
                           var21.append("@SerializedName on ");
                           var21.append(var26);
                           var21.append(" is not supported");
                           throw new JsonIOException(var21.toString());
                        }
                     }
                  } else {
                     var25 = null;
                  }

                  if (!var4 && var25 == null) {
                     ReflectionHelper.makeAccessible(var15);
                  }

                  Type var20 = $Gson$Types.resolve(var14.getType(), var13, var15.getGenericType());
                  List var16 = this.getFieldNames(var15);
                  int var8 = var16.size();

                  for (int var9 = 0; var9 < var8; var9++) {
                     String var17 = (String)var16.get(var9);
                     if (var9 != 0) {
                        var11 = false;
                     }

                     ReflectiveTypeAdapterFactory.BoundField var29 = var18.put(
                        var17, this.createBoundField(var1, var15, var25, var17, TypeToken.get(var20), var11, var10, var4)
                     );
                     if (var12 == null) {
                        var12 = var29;
                     }
                  }

                  if (var12 != null) {
                     StringBuilder var22 = new StringBuilder();
                     var22.append("Class ");
                     var22.append(var3.getName());
                     var22.append(" declares multiple JSON fields named '");
                     var22.append(var12.name);
                     var22.append("'; conflict is caused by fields ");
                     var22.append(ReflectionHelper.fieldToString(var12.field));
                     var22.append(" and ");
                     var22.append(ReflectionHelper.fieldToString(var15));
                     throw new IllegalArgumentException(var22.toString());
                  }
               }
            }

            var14 = TypeToken.get($Gson$Types.resolve(var14.getType(), var13, var13.getGenericSuperclass()));
            var13 = var14.getRawType();
            var10 = var4;
         }

         return var18;
      }
   }

   private List<String> getFieldNames(Field var1) {
      SerializedName var2 = var1.getAnnotation(SerializedName.class);
      if (var2 == null) {
         return Collections.singletonList(this.fieldNamingPolicy.translateName(var1));
      } else {
         String var4 = var2.value();
         String[] var3 = var2.alternate();
         if (var3.length == 0) {
            return Collections.singletonList(var4);
         } else {
            ArrayList var5 = new ArrayList(var3.length + 1);
            var5.add(var4);
            Collections.addAll(var5, var3);
            return var5;
         }
      }
   }

   private boolean includeField(Field var1, boolean var2) {
      if (!this.excluder.excludeClass(var1.getType(), var2) && !this.excluder.excludeField(var1, var2)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Class var4 = var2.getRawType();
      if (!Object.class.isAssignableFrom(var4)) {
         return null;
      } else {
         ReflectionAccessFilter.FilterResult var5 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, var4);
         if (var5 != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            boolean var3;
            if (var5 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) {
               var3 = true;
            } else {
               var3 = false;
            }

            return (TypeAdapter<T>)(ReflectionHelper.isRecord(var4)
               ? new ReflectiveTypeAdapterFactory.RecordAdapter<>(var4, this.getBoundFields(var1, var2, var4, var3, true), var3)
               : new ReflectiveTypeAdapterFactory.FieldReflectionAdapter<>(
                  this.constructorConstructor.get(var2), this.getBoundFields(var1, var2, var4, var3, false)
               ));
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("ReflectionAccessFilter does not permit using reflection for ");
            var6.append(var4);
            var6.append(". Register a TypeAdapter for this type or adjust the access filter.");
            throw new JsonIOException(var6.toString());
         }
      }
   }

   public abstract static class Adapter<T, A> extends TypeAdapter<T> {
      final Map<String, ReflectiveTypeAdapterFactory.BoundField> boundFields;

      Adapter(Map<String, ReflectiveTypeAdapterFactory.BoundField> var1) {
         this.boundFields = var1;
      }

      abstract A createAccumulator();

      abstract T finalize(A var1);

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public T read(JsonReader var1) throws IOException {
         if (var1.peek() == JsonToken.NULL) {
            var1.nextNull();
            return null;
         } else {
            Object var2 = this.createAccumulator();

            label65: {
               IllegalStateException var17;
               label64: {
                  label63: {
                     try {
                        var1.beginObject();
                     } catch (IllegalStateException var12) {
                        var17 = var12;
                        boolean var18 = false;
                        break label64;
                     } catch (IllegalAccessException var13) {
                        var10000 = var13;
                        boolean var10001 = false;
                        break label63;
                     }

                     while (true) {
                        ReflectiveTypeAdapterFactory.BoundField var16;
                        try {
                           if (!var1.hasNext()) {
                              break label65;
                           }

                           String var3 = var1.nextName();
                           var16 = this.boundFields.get(var3);
                        } catch (IllegalStateException var8) {
                           var17 = var8;
                           boolean var20 = false;
                           break label64;
                        } catch (IllegalAccessException var9) {
                           var10000 = var9;
                           boolean var19 = false;
                           break;
                        }

                        label72: {
                           if (var16 != null) {
                              try {
                                 if (var16.deserialized) {
                                    break label72;
                                 }
                              } catch (IllegalStateException var10) {
                                 var17 = var10;
                                 boolean var22 = false;
                                 break label64;
                              } catch (IllegalAccessException var11) {
                                 var10000 = var11;
                                 boolean var21 = false;
                                 break;
                              }
                           }

                           try {
                              var1.skipValue();
                              continue;
                           } catch (IllegalStateException var6) {
                              var17 = var6;
                              boolean var24 = false;
                              break label64;
                           } catch (IllegalAccessException var7) {
                              var10000 = var7;
                              boolean var23 = false;
                              break;
                           }
                        }

                        try {
                           this.readField((A)var2, var1, var16);
                        } catch (IllegalStateException var4) {
                           var17 = var4;
                           boolean var26 = false;
                           break label64;
                        } catch (IllegalAccessException var5) {
                           var10000 = var5;
                           boolean var25 = false;
                           break;
                        }
                     }
                  }

                  IllegalAccessException var14 = var10000;
                  throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(var14);
               }

               IllegalStateException var15 = var17;
               throw new JsonSyntaxException(var15);
            }

            var1.endObject();
            return this.finalize((A)var2);
         }
      }

      abstract void readField(A var1, JsonReader var2, ReflectiveTypeAdapterFactory.BoundField var3) throws IllegalAccessException, IOException;

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void write(JsonWriter var1, T var2) throws IOException {
         if (var2 == null) {
            var1.nullValue();
         } else {
            var1.beginObject();

            label28: {
               IllegalAccessException var10000;
               label27: {
                  Iterator var3;
                  try {
                     var3 = this.boundFields.values().iterator();
                  } catch (IllegalAccessException var5) {
                     var10000 = var5;
                     boolean var10001 = false;
                     break label27;
                  }

                  while (true) {
                     try {
                        if (!var3.hasNext()) {
                           break label28;
                        }

                        ((ReflectiveTypeAdapterFactory.BoundField)var3.next()).write(var1, var2);
                     } catch (IllegalAccessException var4) {
                        var10000 = var4;
                        boolean var7 = false;
                        break;
                     }
                  }
               }

               IllegalAccessException var6 = var10000;
               throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(var6);
            }

            var1.endObject();
         }
      }
   }

   abstract static class BoundField {
      final boolean deserialized;
      final Field field;
      final String fieldName;
      final String name;
      final boolean serialized;

      protected BoundField(String var1, Field var2, boolean var3, boolean var4) {
         this.name = var1;
         this.field = var2;
         this.fieldName = var2.getName();
         this.serialized = var3;
         this.deserialized = var4;
      }

      abstract void readIntoArray(JsonReader var1, int var2, Object[] var3) throws IOException, JsonParseException;

      abstract void readIntoField(JsonReader var1, Object var2) throws IOException, IllegalAccessException;

      abstract void write(JsonWriter var1, Object var2) throws IOException, IllegalAccessException;
   }

   private static final class FieldReflectionAdapter<T> extends ReflectiveTypeAdapterFactory.Adapter<T, T> {
      private final ObjectConstructor<T> constructor;

      FieldReflectionAdapter(ObjectConstructor<T> var1, Map<String, ReflectiveTypeAdapterFactory.BoundField> var2) {
         super(var2);
         this.constructor = var1;
      }

      @Override
      T createAccumulator() {
         return this.constructor.construct();
      }

      @Override
      T finalize(T var1) {
         return (T)var1;
      }

      @Override
      void readField(T var1, JsonReader var2, ReflectiveTypeAdapterFactory.BoundField var3) throws IllegalAccessException, IOException {
         var3.readIntoField(var2, var1);
      }
   }

   private static final class RecordAdapter<T> extends ReflectiveTypeAdapterFactory.Adapter<T, Object[]> {
      static final Map<Class<?>, Object> PRIMITIVE_DEFAULTS = primitiveDefaults();
      private final Map<String, Integer> componentIndices = new HashMap<>();
      private final Constructor<T> constructor;
      private final Object[] constructorArgsDefaults;

      RecordAdapter(Class<T> var1, Map<String, ReflectiveTypeAdapterFactory.BoundField> var2, boolean var3) {
         super(var2);
         Constructor var8 = ReflectionHelper.getCanonicalRecordConstructor(var1);
         this.constructor = var8;
         if (var3) {
            ReflectiveTypeAdapterFactory.checkAccessible(null, var8);
         } else {
            ReflectionHelper.makeAccessible(var8);
         }

         String[] var6 = ReflectionHelper.getRecordComponentNames(var1);
         byte var5 = 0;

         for (int var4 = 0; var4 < var6.length; var4++) {
            this.componentIndices.put(var6[var4], var4);
         }

         Class[] var7 = this.constructor.getParameterTypes();
         this.constructorArgsDefaults = new Object[var7.length];

         for (int var9 = var5; var9 < var7.length; var9++) {
            this.constructorArgsDefaults[var9] = PRIMITIVE_DEFAULTS.get(var7[var9]);
         }
      }

      private static Map<Class<?>, Object> primitiveDefaults() {
         HashMap var0 = new HashMap();
         var0.put(byte.class, (byte)0);
         var0.put(short.class, (short)0);
         var0.put(int.class, 0);
         var0.put(long.class, 0L);
         var0.put(float.class, 0.0F);
         var0.put(double.class, 0.0);
         var0.put(char.class, '\u0000');
         var0.put(boolean.class, false);
         return var0;
      }

      Object[] createAccumulator() {
         return (Object[])this.constructorArgsDefaults.clone();
      }

      T finalize(Object[] var1) {
         Object var2;
         try {
            return this.constructor.newInstance(var1);
         } catch (IllegalAccessException var4) {
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(var4);
         } catch (InstantiationException var5) {
            var2 = var5;
         } catch (IllegalArgumentException var6) {
            var2 = var6;
         } catch (InvocationTargetException var7) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Failed to invoke constructor '");
            var3.append(ReflectionHelper.constructorToString(this.constructor));
            var3.append("' with args ");
            var3.append(Arrays.toString(var1));
            throw new RuntimeException(var3.toString(), var7.getCause());
         }

         StringBuilder var8 = new StringBuilder();
         var8.append("Failed to invoke constructor '");
         var8.append(ReflectionHelper.constructorToString(this.constructor));
         var8.append("' with args ");
         var8.append(Arrays.toString(var1));
         throw new RuntimeException(var8.toString(), (Throwable)var2);
      }

      void readField(Object[] var1, JsonReader var2, ReflectiveTypeAdapterFactory.BoundField var3) throws IOException {
         Integer var4 = this.componentIndices.get(var3.fieldName);
         if (var4 != null) {
            var3.readIntoArray(var2, var4, var1);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Could not find the index in the constructor '");
            var5.append(ReflectionHelper.constructorToString(this.constructor));
            var5.append("' for field with name '");
            var5.append(var3.fieldName);
            var5.append(
               "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters."
            );
            throw new IllegalStateException(var5.toString());
         }
      }
   }
}
