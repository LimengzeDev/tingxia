package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.deserializer.Jdk8DateCodec;
import com.alibaba.fastjson.parser.deserializer.OptionalCodec;
import com.alibaba.fastjson.spi.Module;
import com.alibaba.fastjson.support.moneta.MonetaCodec;
import com.alibaba.fastjson.support.springfox.SwaggerJsonSerializer;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.IdentityHashMap;
import com.alibaba.fastjson.util.ServiceLoader;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;
import org.w3c.dom.Node;

public class SerializeConfig {
   private static boolean awtError = false;
   public static final SerializeConfig globalInstance = new SerializeConfig();
   private static boolean guavaError = false;
   private static boolean jdk8Error = false;
   private static boolean jodaError = false;
   private static boolean oracleJdbcError = false;
   private static boolean springfoxError = false;
   private boolean asm = ASMUtils.IS_ANDROID ^ true;
   private ASMSerializerFactory asmFactory;
   private long[] denyClasses;
   private final boolean fieldBased;
   private final IdentityHashMap<Type, IdentityHashMap<Type, ObjectSerializer>> mixInSerializers;
   private List<Module> modules;
   public PropertyNamingStrategy propertyNamingStrategy;
   private final IdentityHashMap<Type, ObjectSerializer> serializers;
   protected String typeKey = JSON.DEFAULT_TYPE_KEY;

   public SerializeConfig() {
      this(8192);
   }

   public SerializeConfig(int var1) {
      this(var1, false);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public SerializeConfig(int var1, boolean var2) {
      this.denyClasses = new long[]{4165360493669296979L, 4446674157046724083L};
      this.modules = new ArrayList<>();
      this.fieldBased = var2;
      this.serializers = new IdentityHashMap<>(var1);
      this.mixInSerializers = new IdentityHashMap<>(16);
      boolean var5 = false /* VF: Semaphore variable */;

      label23:
      try {
         var5 = true;
         if (this.asm) {
            ASMSerializerFactory var3 = new ASMSerializerFactory();
            this.asmFactory = var3;
            var5 = false;
         } else {
            var5 = false;
         }
      } finally {
         if (var5) {
            this.asm = false;
            break label23;
         }
      }

      this.initSerializers();
   }

   public SerializeConfig(boolean var1) {
      this(8192, var1);
   }

   private final JavaBeanSerializer createASMSerializer(SerializeBeanInfo var1) throws Exception {
      JavaBeanSerializer var4 = this.asmFactory.createJavaBeanSerializer(var1);

      for (int var2 = 0; var2 < var4.sortedGetters.length; var2++) {
         Class var3 = var4.sortedGetters[var2].fieldInfo.fieldClass;
         if (var3.isEnum() && !(this.getObjectWriter(var3) instanceof EnumSerializer)) {
            var4.writeDirect = false;
         }
      }

      return var4;
   }

   private static Member getEnumValueField(Class var0) {
      Method[] var7 = var0.getMethods();
      int var3 = var7.length;
      byte var2 = 0;
      Object var4 = null;
      int var1 = 0;

      while (var1 < var3) {
         Method var6 = var7[var1];
         Object var5;
         if (var6.getReturnType() == Void.class) {
            var5 = var4;
         } else {
            var5 = var4;
            if (var6.getAnnotation(JSONField.class) != null) {
               if (var4 != null) {
                  return null;
               }

               var5 = var6;
            }
         }

         var1++;
         var4 = var5;
      }

      Field[] var12 = var0.getFields();
      var3 = var12.length;
      var1 = var2;

      while (var1 < var3) {
         Field var11 = var12[var1];
         Object var8 = var4;
         if (var11.getAnnotation(JSONField.class) != null) {
            if (var4 != null) {
               return null;
            }

            var8 = var11;
         }

         var1++;
         var4 = var8;
      }

      return (Member)var4;
   }

   public static SerializeConfig getGlobalInstance() {
      return globalInstance;
   }

   private void initSerializers() {
      this.put((Type)Boolean.class, (ObjectSerializer)BooleanCodec.instance);
      this.put((Type)Character.class, (ObjectSerializer)CharacterCodec.instance);
      this.put((Type)Byte.class, (ObjectSerializer)IntegerCodec.instance);
      this.put((Type)Short.class, (ObjectSerializer)IntegerCodec.instance);
      this.put((Type)Integer.class, (ObjectSerializer)IntegerCodec.instance);
      this.put((Type)Long.class, (ObjectSerializer)LongCodec.instance);
      this.put((Type)Float.class, (ObjectSerializer)FloatCodec.instance);
      this.put((Type)Double.class, (ObjectSerializer)DoubleSerializer.instance);
      this.put((Type)BigDecimal.class, (ObjectSerializer)BigDecimalCodec.instance);
      this.put((Type)BigInteger.class, (ObjectSerializer)BigIntegerCodec.instance);
      this.put((Type)String.class, (ObjectSerializer)StringCodec.instance);
      this.put((Type)byte[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)short[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)int[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)long[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)float[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)double[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)boolean[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)char[].class, (ObjectSerializer)PrimitiveArraySerializer.instance);
      this.put((Type)Object[].class, (ObjectSerializer)ObjectArrayCodec.instance);
      this.put((Type)Class.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)SimpleDateFormat.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)Currency.class, (ObjectSerializer)(new MiscCodec()));
      this.put((Type)TimeZone.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)InetAddress.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)Inet4Address.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)Inet6Address.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)InetSocketAddress.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)File.class, (ObjectSerializer)MiscCodec.instance);
      this.put((Type)Appendable.class, (ObjectSerializer)AppendableSerializer.instance);
      this.put((Type)StringBuffer.class, (ObjectSerializer)AppendableSerializer.instance);
      this.put((Type)StringBuilder.class, (ObjectSerializer)AppendableSerializer.instance);
      this.put((Type)Charset.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)Pattern.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)Locale.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)URI.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)URL.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)UUID.class, (ObjectSerializer)ToStringSerializer.instance);
      this.put((Type)AtomicBoolean.class, (ObjectSerializer)AtomicCodec.instance);
      this.put((Type)AtomicInteger.class, (ObjectSerializer)AtomicCodec.instance);
      this.put((Type)AtomicLong.class, (ObjectSerializer)AtomicCodec.instance);
      this.put((Type)AtomicReference.class, (ObjectSerializer)ReferenceCodec.instance);
      this.put((Type)AtomicIntegerArray.class, (ObjectSerializer)AtomicCodec.instance);
      this.put((Type)AtomicLongArray.class, (ObjectSerializer)AtomicCodec.instance);
      this.put((Type)WeakReference.class, (ObjectSerializer)ReferenceCodec.instance);
      this.put((Type)SoftReference.class, (ObjectSerializer)ReferenceCodec.instance);
      this.put((Type)LinkedList.class, (ObjectSerializer)CollectionCodec.instance);
   }

   public void addFilter(Class<?> var1, SerializeFilter var2) {
      ObjectSerializer var3 = this.getObjectWriter(var1);
      if (var3 instanceof SerializeFilterable) {
         SerializeFilterable var4 = (SerializeFilterable)var3;
         if (this != globalInstance && var4 == MapSerializer.instance) {
            MapSerializer var5 = new MapSerializer();
            this.put((Type)var1, (ObjectSerializer)var5);
            var5.addFilter(var2);
            return;
         }

         var4.addFilter(var2);
      }
   }

   public void clearSerializers() {
      this.serializers.clear();
      this.initSerializers();
   }

   public void config(Class<?> var1, SerializerFeature var2, boolean var3) {
      ObjectSerializer var6 = this.getObjectWriter(var1, false);
      if (var6 == null) {
         SerializeBeanInfo var11 = TypeUtils.buildBeanInfo(var1, null, this.propertyNamingStrategy);
         if (var3) {
            int var8 = var11.features;
            var11.features = var2.mask | var8;
         } else {
            int var9 = var11.features;
            var11.features = ~var2.mask & var9;
         }

         this.put(var1, this.createJavaBeanSerializer(var11));
      } else {
         if (var6 instanceof JavaBeanSerializer) {
            SerializeBeanInfo var7 = ((JavaBeanSerializer)var6).beanInfo;
            int var4 = var7.features;
            if (var3) {
               int var5 = var7.features;
               var7.features = var2.mask | var5;
            } else {
               int var10 = var7.features;
               var7.features = ~var2.mask & var10;
            }

            if (var4 == var7.features) {
               return;
            }

            if (var6.getClass() != JavaBeanSerializer.class) {
               this.put(var1, this.createJavaBeanSerializer(var7));
            }
         }
      }
   }

   public void configEnumAsJavaBean(Class<? extends Enum>... var1) {
      for (Class var4 : var1) {
         this.put(var4, this.createJavaBeanSerializer(var4));
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ObjectSerializer createJavaBeanSerializer(SerializeBeanInfo var1) {
      JSONType var10 = var1.jsonType;
      boolean var9 = this.asm;
      boolean var6 = false;
      boolean var3;
      if (var9 && !this.fieldBased) {
         var3 = true;
      } else {
         var3 = false;
      }

      int var2 = var3;
      if (var10 != null) {
         Class var11 = var10.serializer();
         if (var11 != Void.class) {
            label459:
            try {
               Object var38 = var11.newInstance();
               if (var38 instanceof ObjectSerializer) {
                  return (ObjectSerializer)var38;
               }
            } finally {
               break label459;
            }
         }

         if (!var10.asm()) {
            var3 = false;
         }

         boolean var4 = var3;
         if (var3) {
            SerializerFeature[] var39 = var10.serialzeFeatures();
            int var5 = var39.length;
            var2 = 0;

            while (true) {
               var4 = var3;
               if (var2 >= var5) {
                  break;
               }

               SerializerFeature var12 = var39[var2];
               if (SerializerFeature.WriteNonStringValueAsString == var12
                  || SerializerFeature.WriteEnumUsingToString == var12
                  || SerializerFeature.NotWriteDefaultValue == var12
                  || SerializerFeature.BrowserCompatible == var12) {
                  var4 = false;
                  break;
               }

               var2++;
            }
         }

         var2 = var4;
         if (var4) {
            var2 = var4;
            if (var10.serialzeFilters().length != 0) {
               var2 = 0;
            }
         }
      }

      Object var37 = var1.beanType;
      if (!Modifier.isPublic(var1.beanType.getModifiers())) {
         return new JavaBeanSerializer(var1);
      } else {
         if (var2 && this.asmFactory.classLoader.isExternalClass((Class<?>)var37) || var37 == Serializable.class || var37 == Object.class) {
            var2 = 0;
         }

         var3 = (boolean)var2;
         if (var2) {
            var3 = (boolean)var2;
            if (!ASMUtils.checkName(var37.getSimpleName())) {
               var3 = false;
            }
         }

         boolean var30 = var3;
         if (var3) {
            var30 = var3;
            if (var1.beanType.isInterface()) {
               var30 = false;
            }
         }

         int var35;
         label424: {
            var3 = var30;
            if (var30) {
               FieldInfo[] var40 = var1.fields;
               int var7 = var40.length;
               int var34 = 0;

               while (true) {
                  var3 = var30;
                  if (var34 >= var7) {
                     break;
                  }

                  FieldInfo var14 = var40[var34];
                  Field var42 = var14.field;
                  if (var42 != null && !var42.getType().equals(var14.fieldClass)) {
                     var35 = var6;
                     break label424;
                  }

                  Method var13 = var14.method;
                  if (var13 != null && !var13.getReturnType().equals(var14.fieldClass)) {
                     var35 = var6;
                     break label424;
                  }

                  if (var14.fieldClass.isEnum() && this.get(var14.fieldClass) != EnumSerializer.instance) {
                     var35 = var6;
                     break label424;
                  }

                  JSONField var43 = var14.getAnnotation();
                  if (var43 != null) {
                     String var15 = var43.format();
                     if (var15.length() != 0) {
                        var35 = var6;
                        if (var14.fieldClass != String.class) {
                           break label424;
                        }

                        var35 = var6;
                        if (!"trim".equals(var15)) {
                           break label424;
                        }
                     }

                     var35 = var6;
                     if (!ASMUtils.checkName(var43.name())) {
                        break label424;
                     }

                     var35 = var6;
                     if (var43.jsonDirect()) {
                        break label424;
                     }

                     var35 = var6;
                     if (var43.serializeUsing() != Void.class) {
                        break label424;
                     }

                     if (var43.unwrapped()) {
                        var35 = var6;
                        break label424;
                     }

                     SerializerFeature[] var44 = var43.serialzeFeatures();
                     int var8 = var44.length;
                     var35 = 0;

                     while (true) {
                        var3 = var30;
                        if (var35 >= var8) {
                           break;
                        }

                        SerializerFeature var45 = var44[var35];
                        if (SerializerFeature.WriteNonStringValueAsString == var45
                           || SerializerFeature.WriteEnumUsingToString == var45
                           || SerializerFeature.NotWriteDefaultValue == var45
                           || SerializerFeature.BrowserCompatible == var45
                           || SerializerFeature.WriteClassName == var45) {
                           var3 = false;
                           break;
                        }

                        var35++;
                     }

                     var35 = var6;
                     if (TypeUtils.isAnnotationPresentOneToMany(var13)) {
                        break label424;
                     }

                     if (TypeUtils.isAnnotationPresentManyToMany(var13)) {
                        var35 = var6;
                        break label424;
                     }

                     var30 = var3;
                     if (var43.defaultValue() != null) {
                        var30 = var3;
                        if (!"".equals(var43.defaultValue())) {
                           var35 = var6;
                           break label424;
                        }
                     }
                  }

                  var34++;
               }
            }

            var35 = var3;
         }

         if (var35) {
            JavaBeanSerializer var41;
            label489: {
               try {
                  try {
                     var41 = this.createASMSerializer(var1);
                     break label489;
                  } catch (ClassFormatError | ClassCastException | ClassNotFoundException var24) {
                     var37 = var24;
                     return new JavaBeanSerializer(var1);
                  } catch (OutOfMemoryError var25) {
                     var37 = var25;
                  }
               } catch (Throwable var26) {
                  StringBuilder var28 = new StringBuilder();
                  var28.append("create asm serializer error, verson 1.2.76, class ");
                  var28.append(var37);
                  throw new JSONException(var28.toString(), var26);
               }

               if (var37.getMessage().indexOf("Metaspace") != -1) {
                  throw var37;
               }

               return new JavaBeanSerializer(var1);
            }

            if (var41 != null) {
               return var41;
            }
         }

         return new JavaBeanSerializer(var1);
      }
   }

   public final ObjectSerializer createJavaBeanSerializer(Class<?> var1) {
      String var4 = var1.getName();
      long var2 = TypeUtils.fnv1a_64(var4);
      if (Arrays.binarySearch(this.denyClasses, var2) < 0) {
         SerializeBeanInfo var6 = TypeUtils.buildBeanInfo(var1, null, this.propertyNamingStrategy, this.fieldBased);
         return (ObjectSerializer)(var6.fields.length == 0 && Iterable.class.isAssignableFrom(var1) ? MiscCodec.instance : this.createJavaBeanSerializer(var6));
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("not support class : ");
         var5.append(var4);
         throw new JSONException(var5.toString());
      }
   }

   public final ObjectSerializer get(Type var1) {
      Type var2 = JSON.getMixInAnnotations(var1);
      if (var2 == null) {
         return this.serializers.get(var1);
      } else {
         IdentityHashMap var3 = this.mixInSerializers.get(var1);
         return var3 == null ? null : (ObjectSerializer)var3.get(var2);
      }
   }

   protected ObjectSerializer getEnumSerializer() {
      return EnumSerializer.instance;
   }

   public ObjectSerializer getObjectWriter(Class<?> var1) {
      return this.getObjectWriter(var1, true);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ObjectSerializer getObjectWriter(Class<?> var1, boolean var2) {
      ObjectSerializer var7 = this.get(var1);
      if (var7 != null) {
         return var7;
      } else {
         label11129: {
            try {
               var1242 = ServiceLoader.load(AutowiredObjectSerializer.class, Thread.currentThread().getContextClassLoader()).iterator();
            } catch (ClassCastException var1233) {
               boolean var10001 = false;
               break label11129;
            }

            label11126:
            while (true) {
               Object var8;
               try {
                  if (!var1242.hasNext()) {
                     break;
                  }

                  var8 = var1242.next();
                  if (!(var8 instanceof AutowiredObjectSerializer)) {
                     continue;
                  }
               } catch (ClassCastException var1232) {
                  boolean var1303 = false;
                  break;
               }

               Iterator var9;
               try {
                  var8 = (AutowiredObjectSerializer)var8;
                  var9 = ((AutowiredObjectSerializer)var8).getAutowiredFor().iterator();
               } catch (ClassCastException var1231) {
                  boolean var1304 = false;
                  break;
               }

               while (true) {
                  try {
                     if (!var9.hasNext()) {
                        break;
                     }

                     this.put((Type)var9.next(), (ObjectSerializer)var8);
                  } catch (ClassCastException var1230) {
                     boolean var1305 = false;
                     break label11126;
                  }
               }
            }
         }

         ObjectSerializer var1265 = this.get(var1);
         var7 = var1265;
         if (var1265 == null) {
            ClassLoader var1281 = JSON.class.getClassLoader();
            var7 = var1265;
            if (var1281 != Thread.currentThread().getContextClassLoader()) {
               label11103: {
                  try {
                     var1244 = ServiceLoader.load(AutowiredObjectSerializer.class, var1281).iterator();
                  } catch (ClassCastException var1229) {
                     boolean var1306 = false;
                     break label11103;
                  }

                  label11100:
                  while (true) {
                     try {
                        if (!var1244.hasNext()) {
                           break;
                        }

                        var1265 = (ObjectSerializer)var1244.next();
                        if (!(var1265 instanceof AutowiredObjectSerializer)) {
                           continue;
                        }
                     } catch (ClassCastException var1228) {
                        boolean var1307 = false;
                        break;
                     }

                     try {
                        var1265 = (AutowiredObjectSerializer)var1265;
                        var1282 = var1265.getAutowiredFor().iterator();
                     } catch (ClassCastException var1227) {
                        boolean var1308 = false;
                        break;
                     }

                     while (true) {
                        try {
                           if (!var1282.hasNext()) {
                              break;
                           }

                           this.put((Type)var1282.next(), var1265);
                        } catch (ClassCastException var1226) {
                           boolean var1309 = false;
                           break label11100;
                        }
                     }
                  }
               }

               var7 = this.get(var1);
            }
         }

         Iterator var1283 = this.modules.iterator();

         while (var1283.hasNext()) {
            var1265 = ((Module)var1283.next()).createSerializer(this, var1);
            var7 = var1265;
            if (var1265 != null) {
               this.put(var1, var1265);
               return var1265;
            }
         }

         var1265 = var7;
         if (var7 == null) {
            String var10 = var1.getName();
            Object var1250;
            if (Map.class.isAssignableFrom(var1)) {
               var1250 = MapSerializer.instance;
               this.put(var1, var1250);
            } else if (List.class.isAssignableFrom(var1)) {
               var1250 = ListSerializer.instance;
               this.put(var1, var1250);
            } else if (Collection.class.isAssignableFrom(var1)) {
               var1250 = CollectionCodec.instance;
               this.put(var1, var1250);
            } else if (Date.class.isAssignableFrom(var1)) {
               var1250 = DateCodec.instance;
               this.put(var1, var1250);
            } else if (JSONAware.class.isAssignableFrom(var1)) {
               var1250 = JSONAwareSerializer.instance;
               this.put(var1, var1250);
            } else if (JSONSerializable.class.isAssignableFrom(var1)) {
               var1250 = JSONSerializableSerializer.instance;
               this.put(var1, var1250);
            } else if (JSONStreamAware.class.isAssignableFrom(var1)) {
               var1250 = MiscCodec.instance;
               this.put(var1, var1250);
            } else {
               boolean var6 = var1.isEnum();
               var1283 = null;
               var1265 = null;
               if (var6) {
                  Class var1285 = (Class)JSON.getMixInAnnotations(var1);
                  if (var1285 != null) {
                     var1250 = TypeUtils.getAnnotation(var1285, JSONType.class);
                  } else {
                     var1250 = TypeUtils.getAnnotation(var1, JSONType.class);
                  }

                  if (var1250 != null && ((JSONType)var1250).serializeEnumAsJavaBean()) {
                     var1250 = this.createJavaBeanSerializer(var1);
                     this.put(var1, var1250);
                  } else {
                     if (var1285 != null) {
                        Member var1286 = getEnumValueField(var1285);
                        var1250 = var1265;
                        if (var1286 != null) {
                           var1250 = var1265;

                           try {
                              if (var1286 instanceof Method) {
                                 var1250 = (Method)var1286;
                                 var1250 = var1.getMethod(var1250.getName(), var1250.getParameterTypes());
                              }
                           } catch (Exception var1187) {
                              var1250 = var1265;
                           }
                        }
                     } else {
                        var1250 = getEnumValueField(var1);
                     }

                     if (var1250 != null) {
                        var1250 = new EnumSerializer((Member)var1250);
                        this.put(var1, var1250);
                     } else {
                        var1250 = this.getEnumSerializer();
                        this.put(var1, var1250);
                     }
                  }
               } else {
                  Class var1271 = var1.getSuperclass();
                  if (var1271 != null && var1271.isEnum()) {
                     var1250 = TypeUtils.getAnnotation(var1271, JSONType.class);
                     if (var1250 != null && ((JSONType)var1250).serializeEnumAsJavaBean()) {
                        var1250 = this.createJavaBeanSerializer(var1);
                        this.put(var1, var1250);
                     } else {
                        var1250 = this.getEnumSerializer();
                        this.put(var1, var1250);
                     }
                  } else if (var1.isArray()) {
                     Class var1259 = var1.getComponentType();
                     var1250 = new ArraySerializer(var1259, this.getObjectWriter(var1259));
                     this.put(var1, var1250);
                  } else if (Throwable.class.isAssignableFrom(var1)) {
                     SerializeBeanInfo var1258 = TypeUtils.buildBeanInfo(var1, null, this.propertyNamingStrategy);
                     var1258.features = var1258.features | SerializerFeature.WriteClassName.mask;
                     var1250 = new JavaBeanSerializer(var1258);
                     this.put(var1, var1250);
                  } else if (TimeZone.class.isAssignableFrom(var1) || Entry.class.isAssignableFrom(var1)) {
                     var1250 = MiscCodec.instance;
                     this.put(var1, var1250);
                  } else if (Appendable.class.isAssignableFrom(var1)) {
                     var1250 = AppendableSerializer.instance;
                     this.put(var1, var1250);
                  } else if (Charset.class.isAssignableFrom(var1)) {
                     var1250 = ToStringSerializer.instance;
                     this.put(var1, var1250);
                  } else if (Enumeration.class.isAssignableFrom(var1)) {
                     var1250 = EnumerationSerializer.instance;
                     this.put(var1, var1250);
                  } else if (Calendar.class.isAssignableFrom(var1) || XMLGregorianCalendar.class.isAssignableFrom(var1)) {
                     var1250 = CalendarCodec.instance;
                     this.put(var1, var1250);
                  } else if (TypeUtils.isClob(var1)) {
                     var1250 = ClobSerializer.instance;
                     this.put(var1, var1250);
                  } else if (TypeUtils.isPath(var1)) {
                     var1250 = ToStringSerializer.instance;
                     this.put(var1, var1250);
                  } else if (Iterator.class.isAssignableFrom(var1)) {
                     var1250 = MiscCodec.instance;
                     this.put(var1, var1250);
                  } else if (Node.class.isAssignableFrom(var1)) {
                     var1250 = MiscCodec.instance;
                     this.put(var1, var1250);
                  } else {
                     var6 = var10.startsWith("java.awt.");
                     byte var4 = 0;
                     var1265 = var7;
                     if (var6) {
                        var1265 = var7;
                        if (AwtCodec.support(var1)) {
                           var1265 = var7;
                           label11036:
                           if (!awtError) {
                              int var3 = 0;

                              while (true) {
                                 var1265 = var7;
                                 if (var3 >= 4) {
                                    break label11036;
                                 }

                                 var1265 = var7;

                                 String var11;
                                 try {
                                    var11 = new String[]{"java.awt.Color", "java.awt.Font", "java.awt.Point", "java.awt.Rectangle"}[var3];
                                 } catch (Throwable var1224) {
                                    boolean var1310 = false;
                                    break;
                                 }

                                 var1265 = var7;

                                 label11143: {
                                    try {
                                       if (!var11.equals(var10)) {
                                          break label11143;
                                       }
                                    } catch (Throwable var1225) {
                                       boolean var1311 = false;
                                       break;
                                    }

                                    var1265 = var7;

                                    try {
                                       var1288 = Class.forName(var11);
                                    } catch (Throwable var1223) {
                                       boolean var1312 = false;
                                       break;
                                    }

                                    var1265 = var7;

                                    try {
                                       var1250 = AwtCodec.instance;
                                    } catch (Throwable var1222) {
                                       boolean var1313 = false;
                                       break;
                                    }

                                    var1265 = var1250;

                                    try {
                                       this.put(var1288, var1250);
                                       return var1250;
                                    } catch (Throwable var1195) {
                                       boolean var1314 = false;
                                       break;
                                    }
                                 }

                                 var3++;
                              }

                              awtError = true;
                           }
                        }
                     }

                     var1250 = var1265;
                     label11009:
                     if (!jdk8Error) {
                        if (!var10.startsWith("java.time.")
                           && !var10.startsWith("java.util.Optional")
                           && !var10.equals("java.util.concurrent.atomic.LongAdder")) {
                           var1250 = var1265;
                           if (!var10.equals("java.util.concurrent.atomic.DoubleAdder")) {
                              break label11009;
                           }
                        }

                        int var1234 = 0;

                        label11000:
                        while (true) {
                           if (var1234 >= 11) {
                              for (int var1235 = 0; var1235 < 4; var1235++) {
                                 var1250 = var1265;

                                 String var1291;
                                 try {
                                    var1291 = new String[]{"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"}[var1235];
                                 } catch (Throwable var1217) {
                                    boolean var1320 = false;
                                    break label11000;
                                 }

                                 var1250 = var1265;

                                 try {
                                    if (!var1291.equals(var10)) {
                                       continue;
                                    }
                                 } catch (Throwable var1218) {
                                    boolean var1321 = false;
                                    break label11000;
                                 }

                                 var1250 = var1265;

                                 try {
                                    var1292 = Class.forName(var1291);
                                 } catch (Throwable var1216) {
                                    boolean var1322 = false;
                                    break label11000;
                                 }

                                 var1250 = var1265;

                                 try {
                                    var1265 = OptionalCodec.instance;
                                 } catch (Throwable var1215) {
                                    boolean var1323 = false;
                                    break label11000;
                                 }

                                 var1250 = var1265;

                                 try {
                                    this.put(var1292, var1265);
                                    return var1265;
                                 } catch (Throwable var1193) {
                                    boolean var1324 = false;
                                    break label11000;
                                 }
                              }

                              var1234 = 0;

                              String var1293;
                              while (true) {
                                 var1250 = var1265;
                                 if (var1234 >= 2) {
                                    break label11009;
                                 }

                                 var1250 = var1265;

                                 try {
                                    var1293 = new String[]{"java.util.concurrent.atomic.LongAdder", "java.util.concurrent.atomic.DoubleAdder"}[var1234];
                                 } catch (Throwable var1213) {
                                    boolean var1325 = false;
                                    break label11000;
                                 }

                                 var1250 = var1265;

                                 try {
                                    if (var1293.equals(var10)) {
                                       break;
                                    }
                                 } catch (Throwable var1214) {
                                    boolean var1326 = false;
                                    break label11000;
                                 }

                                 var1234++;
                              }

                              var1250 = var1265;

                              try {
                                 var1294 = Class.forName(var1293);
                              } catch (Throwable var1211) {
                                 boolean var1327 = false;
                                 break;
                              }

                              var1250 = var1265;

                              try {
                                 var1265 = AdderSerializer.instance;
                              } catch (Throwable var1210) {
                                 boolean var1328 = false;
                                 break;
                              }

                              var1250 = var1265;

                              try {
                                 this.put(var1294, var1265);
                                 return var1265;
                              } catch (Throwable var1192) {
                                 boolean var1329 = false;
                                 break;
                              }
                           }

                           var1250 = var1265;

                           String var1289;
                           try {
                              var1289 = new String[]{
                                 "java.time.LocalDateTime",
                                 "java.time.LocalDate",
                                 "java.time.LocalTime",
                                 "java.time.ZonedDateTime",
                                 "java.time.OffsetDateTime",
                                 "java.time.OffsetTime",
                                 "java.time.ZoneOffset",
                                 "java.time.ZoneRegion",
                                 "java.time.Period",
                                 "java.time.Duration",
                                 "java.time.Instant"
                              }[var1234];
                           } catch (Throwable var1220) {
                              boolean var1315 = false;
                              break;
                           }

                           var1250 = var1265;

                           label11147: {
                              try {
                                 if (!var1289.equals(var10)) {
                                    break label11147;
                                 }
                              } catch (Throwable var1221) {
                                 boolean var1316 = false;
                                 break;
                              }

                              var1250 = var1265;

                              try {
                                 var1290 = Class.forName(var1289);
                              } catch (Throwable var1219) {
                                 boolean var1317 = false;
                                 break;
                              }

                              var1250 = var1265;

                              try {
                                 var1265 = Jdk8DateCodec.instance;
                              } catch (Throwable var1212) {
                                 boolean var1318 = false;
                                 break;
                              }

                              var1250 = var1265;

                              try {
                                 this.put(var1290, var1265);
                                 return var1265;
                              } catch (Throwable var1194) {
                                 boolean var1319 = false;
                                 break;
                              }
                           }

                           var1234++;
                        }

                        jdk8Error = true;
                     }

                     var1265 = var1250;
                     if (!oracleJdbcError) {
                        var1265 = var1250;
                        label10929:
                        if (var10.startsWith("oracle.sql.")) {
                           int var1237 = 0;

                           while (true) {
                              var1265 = var1250;
                              if (var1237 >= 2) {
                                 break label10929;
                              }

                              var1265 = var1250;

                              String var1295;
                              try {
                                 var1295 = new String[]{"oracle.sql.DATE", "oracle.sql.TIMESTAMP"}[var1237];
                              } catch (Throwable var1208) {
                                 boolean var1330 = false;
                                 break;
                              }

                              var1265 = var1250;

                              label11154: {
                                 try {
                                    if (!var1295.equals(var10)) {
                                       break label11154;
                                    }
                                 } catch (Throwable var1209) {
                                    boolean var1331 = false;
                                    break;
                                 }

                                 var1265 = var1250;

                                 try {
                                    var1296 = Class.forName(var1295);
                                 } catch (Throwable var1207) {
                                    boolean var1332 = false;
                                    break;
                                 }

                                 var1265 = var1250;

                                 try {
                                    var1250 = DateCodec.instance;
                                 } catch (Throwable var1206) {
                                    boolean var1333 = false;
                                    break;
                                 }

                                 var1265 = var1250;

                                 try {
                                    this.put(var1296, var1250);
                                    return var1250;
                                 } catch (Throwable var1191) {
                                    boolean var1334 = false;
                                    break;
                                 }
                              }

                              var1237++;
                           }

                           oracleJdbcError = true;
                        }
                     }

                     var1250 = var1265;
                     if (!springfoxError) {
                        var1250 = var1265;
                        if (var10.equals("springfox.documentation.spring.web.json.Json")) {
                           var1250 = var1265;

                           label11156: {
                              Class var1297;
                              try {
                                 var1297 = Class.forName("springfox.documentation.spring.web.json.Json");
                              } catch (ClassNotFoundException var1205) {
                                 boolean var1335 = false;
                                 break label11156;
                              }

                              var1250 = var1265;

                              try {
                                 var1265 = SwaggerJsonSerializer.instance;
                              } catch (ClassNotFoundException var1204) {
                                 boolean var1336 = false;
                                 break label11156;
                              }

                              var1250 = var1265;

                              try {
                                 this.put(var1297, var1265);
                                 return var1265;
                              } catch (ClassNotFoundException var1190) {
                                 boolean var1337 = false;
                              }
                           }

                           springfoxError = true;
                        }
                     }

                     var1265 = var1250;
                     if (!guavaError) {
                        var1265 = var1250;
                        if (var10.startsWith("com.google.common.collect.")) {
                           int var1238 = 0;

                           while (true) {
                              var1265 = var1250;
                              if (var1238 >= 5) {
                                 break;
                              }

                              var1265 = var1250;

                              label10815: {
                                 label11158: {
                                    String var1298;
                                    try {
                                       var1298 = new String[]{
                                          "com.google.common.collect.HashMultimap",
                                          "com.google.common.collect.LinkedListMultimap",
                                          "com.google.common.collect.LinkedHashMultimap",
                                          "com.google.common.collect.ArrayListMultimap",
                                          "com.google.common.collect.TreeMultimap"
                                       }[var1238];
                                    } catch (ClassNotFoundException var1199) {
                                       boolean var1338 = false;
                                       break label11158;
                                    }

                                    var1265 = var1250;

                                    try {
                                       if (!var1298.equals(var10)) {
                                          break label10815;
                                       }
                                    } catch (ClassNotFoundException var1198) {
                                       boolean var1339 = false;
                                       break label11158;
                                    }

                                    var1265 = var1250;

                                    try {
                                       var1299 = Class.forName(var1298);
                                    } catch (ClassNotFoundException var1197) {
                                       boolean var1340 = false;
                                       break label11158;
                                    }

                                    var1265 = var1250;

                                    try {
                                       var1250 = GuavaCodec.instance;
                                    } catch (ClassNotFoundException var1196) {
                                       boolean var1341 = false;
                                       break label11158;
                                    }

                                    var1265 = var1250;

                                    try {
                                       this.put(var1299, var1250);
                                       return var1250;
                                    } catch (ClassNotFoundException var1189) {
                                       boolean var1342 = false;
                                    }
                                 }

                                 guavaError = true;
                                 break;
                              }

                              var1238++;
                           }
                        }
                     }

                     if (var10.equals("net.sf.json.JSONNull")) {
                        MiscCodec var1257 = MiscCodec.instance;
                        this.put((Type)var1, (ObjectSerializer)var1257);
                        return var1257;
                     }

                     if (var10.equals("org.json.JSONObject")) {
                        JSONObjectCodec var1256 = JSONObjectCodec.instance;
                        this.put((Type)var1, (ObjectSerializer)var1256);
                        return var1256;
                     }

                     var1250 = var1265;
                     if (!jodaError) {
                        var1250 = var1265;
                        if (var10.startsWith("org.joda.")) {
                           int var1239 = 0;

                           while (true) {
                              var1250 = var1265;
                              if (var1239 >= 11) {
                                 break;
                              }

                              var1250 = var1265;

                              label10845: {
                                 label11160: {
                                    String var1300;
                                    try {
                                       var1300 = new String[]{
                                          "org.joda.time.LocalDate",
                                          "org.joda.time.LocalDateTime",
                                          "org.joda.time.LocalTime",
                                          "org.joda.time.Instant",
                                          "org.joda.time.DateTime",
                                          "org.joda.time.Period",
                                          "org.joda.time.Duration",
                                          "org.joda.time.DateTimeZone",
                                          "org.joda.time.UTCDateTimeZone",
                                          "org.joda.time.tz.CachedDateTimeZone",
                                          "org.joda.time.tz.FixedDateTimeZone"
                                       }[var1239];
                                    } catch (ClassNotFoundException var1203) {
                                       boolean var1343 = false;
                                       break label11160;
                                    }

                                    var1250 = var1265;

                                    try {
                                       if (!var1300.equals(var10)) {
                                          break label10845;
                                       }
                                    } catch (ClassNotFoundException var1202) {
                                       boolean var1344 = false;
                                       break label11160;
                                    }

                                    var1250 = var1265;

                                    try {
                                       var1301 = Class.forName(var1300);
                                    } catch (ClassNotFoundException var1201) {
                                       boolean var1345 = false;
                                       break label11160;
                                    }

                                    var1250 = var1265;

                                    try {
                                       var1265 = JodaCodec.instance;
                                    } catch (ClassNotFoundException var1200) {
                                       boolean var1346 = false;
                                       break label11160;
                                    }

                                    var1250 = var1265;

                                    try {
                                       this.put(var1301, var1265);
                                       return var1265;
                                    } catch (ClassNotFoundException var1188) {
                                       boolean var1347 = false;
                                    }
                                 }

                                 jodaError = true;
                                 break;
                              }

                              var1239++;
                           }
                        }
                     }

                     if ("java.nio.HeapByteBuffer".equals(var10)) {
                        ByteBufferCodec var1255 = ByteBufferCodec.instance;
                        this.put((Type)var1, (ObjectSerializer)var1255);
                        return var1255;
                     }

                     if ("org.javamoney.moneta.Money".equals(var10)) {
                        MonetaCodec var1254 = MonetaCodec.instance;
                        this.put((Type)var1, (ObjectSerializer)var1254);
                        return var1254;
                     }

                     if ("com.google.protobuf.Descriptors$FieldDescriptor".equals(var10)) {
                        ToStringSerializer var1253 = ToStringSerializer.instance;
                        this.put((Type)var1, (ObjectSerializer)var1253);
                        return var1253;
                     }

                     Class[] var1302 = var1.getInterfaces();
                     if (var1302.length == 1 && var1302[0].isAnnotation()) {
                        this.put((Type)var1, (ObjectSerializer)AnnotationSerializer.instance);
                        return AnnotationSerializer.instance;
                     }

                     if (TypeUtils.isProxy(var1)) {
                        var1250 = this.getObjectWriter(var1.getSuperclass());
                        this.put(var1, var1250);
                        return var1250;
                     }

                     if (Proxy.isProxyClass(var1)) {
                        Class var1280;
                        if (var1302.length == 2) {
                           var1280 = var1302[1];
                        } else {
                           int var5 = var1302.length;
                           var1280 = null;

                           for (int var1240 = var4; var1240 < var5; var1240++) {
                              Class var1287 = var1302[var1240];
                              if (!var1287.getName().startsWith("org.springframework.aop.")) {
                                 if (var1280 != null) {
                                    var1280 = var1283;
                                    break;
                                 }

                                 var1280 = var1287;
                              }
                           }
                        }

                        if (var1280 != null) {
                           var1250 = this.getObjectWriter(var1280);
                           this.put(var1, var1250);
                           return var1250;
                        }
                     }

                     if (var2) {
                        var1250 = this.createJavaBeanSerializer(var1);
                        this.put(var1, var1250);
                     }
                  }
               }
            }

            var1265 = var1250;
            if (var1250 == null) {
               var1265 = this.get(var1);
            }
         }

         return var1265;
      }
   }

   public String getTypeKey() {
      return this.typeKey;
   }

   public boolean isAsmEnable() {
      return this.asm;
   }

   public boolean put(Object var1, Object var2) {
      return this.put((Type)var1, (ObjectSerializer)var2);
   }

   public boolean put(Type var1, ObjectSerializer var2) {
      Type var5 = JSON.getMixInAnnotations(var1);
      if (var5 != null) {
         IdentityHashMap var4 = this.mixInSerializers.get(var1);
         IdentityHashMap var3 = var4;
         if (var4 == null) {
            var3 = new IdentityHashMap(4);
            this.mixInSerializers.put(var1, var3);
         }

         return var3.put(var5, var2);
      } else {
         return this.serializers.put(var1, var2);
      }
   }

   public void register(Module var1) {
      this.modules.add(var1);
   }

   public void setAsmEnable(boolean var1) {
      if (!ASMUtils.IS_ANDROID) {
         this.asm = var1;
      }
   }

   public void setPropertyNamingStrategy(PropertyNamingStrategy var1) {
      this.propertyNamingStrategy = var1;
   }

   public void setTypeKey(String var1) {
      this.typeKey = var1;
   }
}
