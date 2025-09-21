package com.hjq.gson.factory;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TypeAdapters;
import com.hjq.gson.factory.constructor.MainConstructor;
import com.hjq.gson.factory.data.BigDecimalTypeAdapter;
import com.hjq.gson.factory.data.BooleanTypeAdapter;
import com.hjq.gson.factory.data.DoubleTypeAdapter;
import com.hjq.gson.factory.data.FloatTypeAdapter;
import com.hjq.gson.factory.data.IntegerTypeAdapter;
import com.hjq.gson.factory.data.JSONArrayTypeAdapter;
import com.hjq.gson.factory.data.JSONObjectTypeAdapter;
import com.hjq.gson.factory.data.LongTypeAdapter;
import com.hjq.gson.factory.data.StringTypeAdapter;
import com.hjq.gson.factory.element.CollectionTypeAdapterFactory;
import com.hjq.gson.factory.element.MapTypeAdapterFactory;
import com.hjq.gson.factory.element.ReflectiveTypeAdapterFactory;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class GsonFactory {
   private static final HashMap<Type, InstanceCreator<?>> INSTANCE_CREATORS = new HashMap<>(0);
   private static final List<ReflectionAccessFilter> REFLECTION_ACCESS_FILTERS = new ArrayList<>();
   private static final List<TypeAdapterFactory> TYPE_ADAPTER_FACTORIES = new ArrayList<>();
   private static volatile Gson sGson;
   private static ParseExceptionCallback sParseExceptionCallback;

   private GsonFactory() {
   }

   public static ParseExceptionCallback getParseExceptionCallback() {
      return sParseExceptionCallback;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Gson getSingletonGson() {
      if (sGson == null) {
         Class<GsonFactory> var0 = GsonFactory.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (sGson == null) {
                  sGson = newGsonBuilder().create();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return sGson;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var14 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var15 = false;
               continue;
            }
         }
      } else {
         return sGson;
      }
   }

   public static GsonBuilder newGsonBuilder() {
      GsonBuilder var0 = new GsonBuilder();
      MainConstructor var1 = new MainConstructor(INSTANCE_CREATORS, true, REFLECTION_ACCESS_FILTERS);
      var0.registerTypeAdapterFactory(TypeAdapters.newFactory(String.class, new StringTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(boolean.class, Boolean.class, new BooleanTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(int.class, Integer.class, new IntegerTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(long.class, Long.class, new LongTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(float.class, Float.class, new FloatTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(double.class, Double.class, new DoubleTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(BigDecimal.class, new BigDecimalTypeAdapter()))
         .registerTypeAdapterFactory(new CollectionTypeAdapterFactory(var1))
         .registerTypeAdapterFactory(new ReflectiveTypeAdapterFactory(var1, FieldNamingPolicy.IDENTITY, Excluder.DEFAULT))
         .registerTypeAdapterFactory(new MapTypeAdapterFactory(var1, false))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(JSONObject.class, new JSONObjectTypeAdapter()))
         .registerTypeAdapterFactory(TypeAdapters.newFactory(JSONArray.class, new JSONArrayTypeAdapter()));
      Iterator var2 = TYPE_ADAPTER_FACTORIES.iterator();

      while (var2.hasNext()) {
         var0.registerTypeAdapterFactory((TypeAdapterFactory)var2.next());
      }

      return var0;
   }

   public static void registerInstanceCreator(Type var0, InstanceCreator<?> var1) {
      INSTANCE_CREATORS.put(var0, var1);
   }

   public static void registerTypeAdapterFactory(TypeAdapterFactory var0) {
      TYPE_ADAPTER_FACTORIES.add(var0);
   }

   public static void setParseExceptionCallback(ParseExceptionCallback var0) {
      sParseExceptionCallback = var0;
   }

   public static void setSingletonGson(Gson var0) {
      sGson = var0;
   }

   public void addReflectionAccessFilter(ReflectionAccessFilter var1) {
      if (var1 != null) {
         REFLECTION_ACCESS_FILTERS.add(0, var1);
      }
   }
}
