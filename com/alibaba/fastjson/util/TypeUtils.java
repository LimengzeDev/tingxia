package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.EnumDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.CalendarCodec;
import com.alibaba.fastjson.serializer.SerializeBeanInfo;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.sql.Clob;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Currency;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TypeUtils {
   private static final Pattern NUMBER_WITH_TRAILING_ZEROS_PATTERN = Pattern.compile("\\.0*$");
   private static Object OPTIONAL_EMPTY;
   private static boolean OPTIONAL_ERROR;
   private static Function<Map<String, Class<?>>, Void> addBaseClassMappingsFunction;
   private static BiFunction<Object, Class, Object> castFunction;
   private static Function<Object, Object> castToSqlDateFunction;
   private static Function<Object, Object> castToSqlTimeFunction;
   public static Function<Object, Object> castToTimestampFunction;
   private static volatile boolean classXmlAccessorType_error = false;
   private static Class<? extends Annotation> class_JacksonCreator = null;
   private static boolean class_JacksonCreator_error = false;
   private static Class<? extends Annotation> class_ManyToMany = null;
   private static boolean class_ManyToMany_error = false;
   private static Class<? extends Annotation> class_OneToMany = null;
   private static boolean class_OneToMany_error = false;
   private static volatile Class class_XmlAccessType = null;
   private static volatile Class class_XmlAccessorType = null;
   private static Class class_deque = null;
   public static boolean compatibleWithFieldName = false;
   public static boolean compatibleWithJavaBean = false;
   private static volatile Field field_XmlAccessType_FIELD = null;
   private static volatile Object field_XmlAccessType_FIELD_VALUE = null;
   public static final long fnv1a_64_magic_hashcode = -3750763034362895579L;
   public static final long fnv1a_64_magic_prime = 1099511628211L;
   private static Function<Class, Boolean> isClobFunction;
   private static final Set<String> isProxyClassNames;
   private static volatile Map<Class, String[]> kotlinIgnores;
   private static volatile boolean kotlinIgnores_error;
   private static volatile boolean kotlin_class_klass_error;
   private static volatile boolean kotlin_error;
   private static volatile Constructor kotlin_kclass_constructor;
   private static volatile Method kotlin_kclass_getConstructors;
   private static volatile Method kotlin_kfunction_getParameters;
   private static volatile Method kotlin_kparameter_getName;
   private static volatile Class kotlin_metadata;
   private static volatile boolean kotlin_metadata_error;
   private static ConcurrentMap<String, Class<?>> mappings = new ConcurrentHashMap<>(256, 0.75F, 1);
   private static Method method_HibernateIsInitialized = null;
   private static boolean method_HibernateIsInitialized_error = false;
   private static volatile Method method_XmlAccessorType_value = null;
   private static Class<?> optionalClass;
   private static boolean optionalClassInited = false;
   private static Method oracleDateMethod;
   private static boolean oracleDateMethodInited = false;
   private static Method oracleTimestampMethod;
   private static boolean oracleTimestampMethodInited = false;
   private static Class<?> pathClass;
   private static boolean pathClass_error = false;
   private static final Map primitiveTypeMap;
   private static boolean setAccessibleEnable = true;
   private static Class<? extends Annotation> transientClass;
   private static boolean transientClassInited = false;

   static {
      label39:
      try {
         compatibleWithJavaBean = "true".equals(IOUtils.getStringProperty("fastjson.compatibleWithJavaBean"));
         compatibleWithFieldName = "true".equals(IOUtils.getStringProperty("fastjson.compatibleWithFieldName"));
      } finally {
         break label39;
      }

      label36:
      try {
         class_deque = Class.forName("java.util.Deque");
      } finally {
         break label36;
      }

      isClobFunction = new Function<Class, Boolean>() {
         public Boolean apply(Class var1) {
            return Clob.class.isAssignableFrom(var1);
         }
      };
      castToSqlDateFunction = new Function<Object, Object>() {
         @Override
         public Object apply(Object var1) {
            if (var1 == null) {
               return null;
            } else if (var1 instanceof Date) {
               return (Date)var1;
            } else if (var1 instanceof java.util.Date) {
               return new Date(((java.util.Date)var1).getTime());
            } else if (var1 instanceof Calendar) {
               return new Date(((Calendar)var1).getTimeInMillis());
            } else {
               long var2;
               if (var1 instanceof BigDecimal) {
                  var2 = TypeUtils.longValue((BigDecimal)var1);
               } else if (var1 instanceof Number) {
                  var2 = ((Number)var1).longValue();
               } else {
                  var2 = 0L;
               }

               if (var1 instanceof String) {
                  String var4 = (String)var1;
                  if (var4.length() == 0 || "null".equals(var4) || "NULL".equals(var4)) {
                     return null;
                  }

                  if (TypeUtils.isNumber(var4)) {
                     var2 = Long.parseLong(var4);
                  } else {
                     JSONScanner var5 = new JSONScanner(var4);
                     if (!var5.scanISO8601DateIfMatch(false)) {
                        var1 = new StringBuilder();
                        var1.append("can not cast to Timestamp, value : ");
                        var1.append(var4);
                        throw new JSONException(var1.toString());
                     }

                     var2 = var5.getCalendar().getTime().getTime();
                  }
               }

               if (var2 > 0L) {
                  return new Date(var2);
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("can not cast to Date, value : ");
                  var7.append((Object)var1);
                  throw new JSONException(var7.toString());
               }
            }
         }
      };
      castToSqlTimeFunction = new Function<Object, Object>() {
         @Override
         public Object apply(Object var1) {
            if (var1 == null) {
               return null;
            } else if (var1 instanceof Time) {
               return (Time)var1;
            } else if (var1 instanceof java.util.Date) {
               return new Time(((java.util.Date)var1).getTime());
            } else if (var1 instanceof Calendar) {
               return new Time(((Calendar)var1).getTimeInMillis());
            } else {
               long var2;
               if (var1 instanceof BigDecimal) {
                  var2 = TypeUtils.longValue((BigDecimal)var1);
               } else if (var1 instanceof Number) {
                  var2 = ((Number)var1).longValue();
               } else {
                  var2 = 0L;
               }

               if (var1 instanceof String) {
                  String var4 = (String)var1;
                  if (var4.length() == 0 || "null".equalsIgnoreCase(var4)) {
                     return null;
                  }

                  if (TypeUtils.isNumber(var4)) {
                     var2 = Long.parseLong(var4);
                  } else {
                     if (var4.length() == 8 && var4.charAt(2) == ':' && var4.charAt(5) == ':') {
                        return Time.valueOf(var4);
                     }

                     JSONScanner var5 = new JSONScanner(var4);
                     if (!var5.scanISO8601DateIfMatch(false)) {
                        var1 = new StringBuilder();
                        var1.append("can not cast to Timestamp, value : ");
                        var1.append(var4);
                        throw new JSONException(var1.toString());
                     }

                     var2 = var5.getCalendar().getTime().getTime();
                  }
               }

               if (var2 > 0L) {
                  return new Time(var2);
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("can not cast to Date, value : ");
                  var7.append((Object)var1);
                  throw new JSONException(var7.toString());
               }
            }
         }
      };
      castToTimestampFunction = new Function<Object, Object>() {
         @Override
         public Object apply(Object var1) {
            if (var1 == null) {
               return null;
            } else if (var1 instanceof Calendar) {
               return new Timestamp(((Calendar)var1).getTimeInMillis());
            } else if (var1 instanceof Timestamp) {
               return (Timestamp)var1;
            } else if (var1 instanceof java.util.Date) {
               return new Timestamp(((java.util.Date)var1).getTime());
            } else {
               long var2 = 0L;
               if (var1 instanceof BigDecimal) {
                  var2 = TypeUtils.longValue((BigDecimal)var1);
               } else if (var1 instanceof Number) {
                  var2 = ((Number)var1).longValue();
               }

               if (var1 instanceof String) {
                  String var4 = var1;
                  if (var4.length() == 0 || "null".equals(var4) || "NULL".equals(var4)) {
                     return null;
                  }

                  if (var4.endsWith(".000000000")) {
                     var1 = var4.substring(0, var4.length() - 10);
                  } else {
                     var1 = var4;
                     if (var4.endsWith(".000000")) {
                        var1 = var4.substring(0, var4.length() - 7);
                     }
                  }

                  if (var1.length() == 29
                     && var1.charAt(4) == '-'
                     && var1.charAt(7) == '-'
                     && var1.charAt(10) == ' '
                     && var1.charAt(13) == ':'
                     && var1.charAt(16) == ':'
                     && var1.charAt(19) == '.') {
                     return new Timestamp(
                        TypeUtils.num(var1.charAt(0), var1.charAt(1), var1.charAt(2), var1.charAt(3)) - 1900,
                        TypeUtils.num(var1.charAt(5), var1.charAt(6)) - 1,
                        TypeUtils.num(var1.charAt(8), var1.charAt(9)),
                        TypeUtils.num(var1.charAt(11), var1.charAt(12)),
                        TypeUtils.num(var1.charAt(14), var1.charAt(15)),
                        TypeUtils.num(var1.charAt(17), var1.charAt(18)),
                        TypeUtils.num(
                           var1.charAt(20),
                           var1.charAt(21),
                           var1.charAt(22),
                           var1.charAt(23),
                           var1.charAt(24),
                           var1.charAt(25),
                           var1.charAt(26),
                           var1.charAt(27),
                           var1.charAt(28)
                        )
                     );
                  }

                  if (TypeUtils.isNumber(var1)) {
                     var2 = Long.parseLong(var1);
                  } else {
                     JSONScanner var6 = new JSONScanner(var1);
                     if (!var6.scanISO8601DateIfMatch(false)) {
                        StringBuilder var7 = new StringBuilder();
                        var7.append("can not cast to Timestamp, value : ");
                        var7.append(var1);
                        throw new JSONException(var7.toString());
                     }

                     var2 = var6.getCalendar().getTime().getTime();
                  }
               }

               return new Timestamp(var2);
            }
         }
      };
      castFunction = new BiFunction<Object, Class, Object>() {
         public Object apply(Object var1, Class var2) {
            if (var2 == Date.class) {
               return TypeUtils.castToSqlDate(var1);
            } else if (var2 == Time.class) {
               return TypeUtils.castToSqlTime(var1);
            } else {
               return var2 == Timestamp.class ? TypeUtils.castToTimestamp(var1) : null;
            }
         }
      };
      addBaseClassMappingsFunction = new Function<Map<String, Class<?>>, Void>() {
         public Void apply(Map<String, Class<?>> var1) {
            for (int var2 = 0; var2 < 3; var2++) {
               Class var3 = new Class[]{Time.class, Date.class, Timestamp.class}[var2];
               if (var3 != null) {
                  var1.put(var3.getName(), var3);
               }
            }

            return null;
         }
      };
      addBaseClassMappings();
      primitiveTypeMap = new HashMap<Class, String>(8) {
         {
            this.put(boolean.class, "Z");
            this.put(char.class, "C");
            this.put(byte.class, "B");
            this.put(short.class, "S");
            this.put(int.class, "I");
            this.put(long.class, "J");
            this.put(float.class, "F");
            this.put(double.class, "D");
         }
      };
      isProxyClassNames = new HashSet<String>(6) {
         {
            this.add("net.sf.cglib.proxy.Factory");
            this.add("org.springframework.cglib.proxy.Factory");
            this.add("javassist.util.proxy.ProxyObject");
            this.add("org.apache.ibatis.javassist.util.proxy.ProxyObject");
            this.add("org.hibernate.proxy.HibernateProxy");
            this.add("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration");
         }
      };
      OPTIONAL_ERROR = false;
   }

   private static void addBaseClassMappings() {
      Class var2 = char[].class;
      Class<boolean[]> var8 = boolean[].class;
      Class var1 = double[].class;
      Class<float[]> var5 = float[].class;
      Class<long[]> var3 = long[].class;
      Class<int[]> var6 = int[].class;
      Class<short[]> var7 = short[].class;
      Class<byte[]> var4 = byte[].class;
      mappings.put("byte", byte.class);
      mappings.put("short", short.class);
      mappings.put("int", int.class);
      mappings.put("long", long.class);
      mappings.put("float", float.class);
      mappings.put("double", double.class);
      mappings.put("boolean", boolean.class);
      mappings.put("char", char.class);
      mappings.put("[byte", var4);
      mappings.put("[short", var7);
      mappings.put("[int", var6);
      mappings.put("[long", var3);
      mappings.put("[float", var5);
      mappings.put("[double", var1);
      mappings.put("[boolean", var8);
      mappings.put("[char", var2);
      mappings.put("[B", var4);
      mappings.put("[S", var7);
      mappings.put("[I", var6);
      mappings.put("[J", var3);
      mappings.put("[F", var5);
      mappings.put("[D", var1);
      mappings.put("[C", var2);
      mappings.put("[Z", var8);
      int var0 = 0;
      var2 = loadClass("java.lang.AutoCloseable");

      for (Class var11 = Collections.EMPTY_MAP.getClass(); var0 < 69; var0++) {
         var1 = new Class[]{
            Object.class,
            Cloneable.class,
            var2,
            Exception.class,
            RuntimeException.class,
            IllegalAccessError.class,
            IllegalAccessException.class,
            IllegalArgumentException.class,
            IllegalMonitorStateException.class,
            IllegalStateException.class,
            IllegalThreadStateException.class,
            IndexOutOfBoundsException.class,
            InstantiationError.class,
            InstantiationException.class,
            InternalError.class,
            InterruptedException.class,
            LinkageError.class,
            NegativeArraySizeException.class,
            NoClassDefFoundError.class,
            NoSuchFieldError.class,
            NoSuchFieldException.class,
            NoSuchMethodError.class,
            NoSuchMethodException.class,
            NullPointerException.class,
            NumberFormatException.class,
            OutOfMemoryError.class,
            SecurityException.class,
            StackOverflowError.class,
            StringIndexOutOfBoundsException.class,
            TypeNotPresentException.class,
            VerifyError.class,
            StackTraceElement.class,
            HashMap.class,
            LinkedHashMap.class,
            Hashtable.class,
            TreeMap.class,
            java.util.IdentityHashMap.class,
            WeakHashMap.class,
            LinkedHashMap.class,
            HashSet.class,
            LinkedHashSet.class,
            TreeSet.class,
            ArrayList.class,
            TimeUnit.class,
            ConcurrentHashMap.class,
            AtomicInteger.class,
            AtomicLong.class,
            var11,
            Boolean.class,
            Character.class,
            Byte.class,
            Short.class,
            Integer.class,
            Long.class,
            Float.class,
            Double.class,
            Number.class,
            String.class,
            BigDecimal.class,
            BigInteger.class,
            BitSet.class,
            Calendar.class,
            java.util.Date.class,
            Locale.class,
            UUID.class,
            SimpleDateFormat.class,
            JSONObject.class,
            JSONPObject.class,
            JSONArray.class
         }[var0];
         if (var1 != null) {
            mappings.put(var1.getName(), var1);
         }
      }

      ModuleUtil.callWhenHasJavaSql(addBaseClassMappingsFunction, mappings);
   }

   public static void addMapping(String var0, Class<?> var1) {
      mappings.put(var0, var1);
   }

   public static SerializeBeanInfo buildBeanInfo(Class<?> var0, Map<String, String> var1, PropertyNamingStrategy var2) {
      return buildBeanInfo(var0, var1, var2, false);
   }

   public static SerializeBeanInfo buildBeanInfo(Class<?> var0, Map<String, String> var1, PropertyNamingStrategy var2, boolean var3) {
      JSONType var13 = getAnnotation(var0, JSONType.class);
      Object var12 = null;
      String var16;
      int var17;
      String var18;
      String[] var23;
      PropertyNamingStrategy var29;
      if (var13 != null) {
         String[] var11 = var13.orders();
         String var8 = var13.typeName();
         var18 = var8;
         if (var8.length() == 0) {
            var18 = null;
         }

         PropertyNamingStrategy var19 = var13.naming();
         if (var19 != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
            var2 = var19;
         }

         int var5 = SerializerFeature.of(var13.serialzeFeatures());
         Class var10 = var0.getSuperclass();
         String var20 = null;

         while (true) {
            var9 = var20;
            if (var10 == null) {
               break;
            }

            var9 = var20;
            if (var10 == Object.class) {
               break;
            }

            JSONType var25 = getAnnotation(var10, JSONType.class);
            if (var25 == null) {
               var9 = var20;
               break;
            }

            var20 = var25.typeKey();
            if (var20.length() != 0) {
               var9 = var20;
               break;
            }

            var10 = var10.getSuperclass();
         }

         Class[] var30 = var0.getInterfaces();
         int var6 = var30.length;
         var17 = 0;
         String var21 = var9;

         while (true) {
            var26 = var21;
            if (var17 >= var6) {
               break;
            }

            JSONType var27 = getAnnotation(var30[var17], JSONType.class);
            if (var27 != null) {
               var26 = var27.typeKey();
               var21 = var26;
               if (var26.length() != 0) {
                  break;
               }
            }

            var17++;
         }

         String var22;
         if (var26 != null && var26.length() == 0) {
            var22 = (String)var12;
         } else {
            var22 = var26;
         }

         var23 = var11;
         var17 = var5;
         var16 = var18;
         var18 = var22;
         var29 = var2;
      } else {
         var29 = var2;
         var23 = null;
         var16 = null;
         var18 = var16;
         var17 = 0;
      }

      var12 = new HashMap();
      ParserConfig.parserAllFieldToCache(var0, (Map<String, Field>)var12);
      List var32;
      if (var3) {
         var32 = computeGettersWithFieldBase(var0, var1, false, var29);
      } else {
         var32 = computeGetters(var0, var13, var1, (Map<String, Field>)var12, false, var29);
      }

      FieldInfo[] var33 = new FieldInfo[var32.size()];
      var32.toArray(var33);
      Object var14;
      if (var23 == null || var23.length == 0) {
         var14 = new ArrayList(var32);
         Collections.sort((List)var14);
      } else if (var3) {
         var14 = computeGettersWithFieldBase(var0, var1, true, var29);
      } else {
         var14 = computeGetters(var0, var13, var1, (Map<String, Field>)var12, true, var29);
      }

      FieldInfo[] var24 = new FieldInfo[var14.size()];
      var14.toArray(var24);
      FieldInfo[] var15;
      if (Arrays.equals((Object[])var24, (Object[])var33)) {
         var15 = var33;
      } else {
         var15 = var24;
      }

      return new SerializeBeanInfo(var0, var13, var16, var18, var17, var33, var15);
   }

   public static byte byteValue(BigDecimal var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1 = var0.scale();
         return var1 >= -100 && var1 <= 100 ? var0.byteValue() : var0.byteValueExact();
      }
   }

   public static <T> T cast(Object var0, Class<T> var1, ParserConfig var2) {
      int var3 = 0;
      if (var0 == null) {
         if (var1 == int.class) {
            return (T)0;
         } else if (var1 == long.class) {
            return (T)0L;
         } else if (var1 == short.class) {
            return (T)(short)0;
         } else if (var1 == byte.class) {
            return (T)(byte)0;
         } else if (var1 == float.class) {
            return (T)0.0F;
         } else if (var1 == double.class) {
            return (T)0.0;
         } else {
            return (T)(var1 == boolean.class ? Boolean.FALSE : null);
         }
      } else if (var1 == null) {
         throw new IllegalArgumentException("clazz is null");
      } else if (var1 == var0.getClass()) {
         return (T)var0;
      } else if (var0 instanceof Map) {
         if (var1 == Map.class) {
            return (T)var0;
         } else {
            Map var17 = (Map)var0;
            return (T)(var1 == Object.class && !var17.containsKey(JSON.DEFAULT_TYPE_KEY) ? var0 : castToJavaBean(var17, var1, var2));
         }
      } else {
         if (var1.isArray()) {
            if (var0 instanceof Collection) {
               Collection var15 = (Collection)var0;
               var0 = Array.newInstance(var1.getComponentType(), var15.size());

               for (Iterator var16 = var15.iterator(); var16.hasNext(); var3++) {
                  Array.set(var0, var3, cast(var16.next(), var1.getComponentType(), var2));
               }

               return (T)var0;
            }

            if (var1 == byte[].class) {
               return (T)castToBytes(var0);
            }
         }

         if (var1.isAssignableFrom(var0.getClass())) {
            return (T)var0;
         } else if (var1 == boolean.class || var1 == Boolean.class) {
            return (T)castToBoolean(var0);
         } else if (var1 == byte.class || var1 == Byte.class) {
            return (T)castToByte(var0);
         } else if (var1 == char.class || var1 == Character.class) {
            return (T)castToChar(var0);
         } else if (var1 == short.class || var1 == Short.class) {
            return (T)castToShort(var0);
         } else if (var1 == int.class || var1 == Integer.class) {
            return (T)castToInt(var0);
         } else if (var1 == long.class || var1 == Long.class) {
            return (T)castToLong(var0);
         } else if (var1 == float.class || var1 == Float.class) {
            return (T)castToFloat(var0);
         } else if (var1 == double.class || var1 == Double.class) {
            return (T)castToDouble(var0);
         } else if (var1 == String.class) {
            return (T)castToString(var0);
         } else if (var1 == BigDecimal.class) {
            return (T)castToBigDecimal(var0);
         } else if (var1 == BigInteger.class) {
            return (T)castToBigInteger(var0);
         } else if (var1 == java.util.Date.class) {
            return (T)castToDate(var0);
         } else {
            Object var4 = ModuleUtil.callWhenHasJavaSql(castFunction, var0, var1);
            if (var4 != null) {
               return (T)var4;
            } else if (var1.isEnum()) {
               return castToEnum(var0, var1, var2);
            } else if (Calendar.class.isAssignableFrom(var1)) {
               java.util.Date var12 = castToDate(var0);
               if (var1 == Calendar.class) {
                  var0 = Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
               } else {
                  try {
                     var0 = (Calendar)var1.newInstance();
                  } catch (Exception var6) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("can not cast to : ");
                     var13.append(var1.getName());
                     throw new JSONException(var13.toString(), var6);
                  }
               }

               var0.setTime(var12);
               return (T)var0;
            } else {
               var4 = var1.getName();
               if (var4.equals("javax.xml.datatype.XMLGregorianCalendar")) {
                  java.util.Date var11 = castToDate(var0);
                  var0 = Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                  var0.setTime(var11);
                  return (T)CalendarCodec.instance.createXMLGregorianCalendar(var0);
               } else {
                  if (var0 instanceof String) {
                     String var5 = (String)var0;
                     if (var5.length() == 0 || "null".equals(var5) || "NULL".equals(var5)) {
                        return null;
                     }

                     if (var1 == Currency.class) {
                        return (T)Currency.getInstance(var5);
                     }

                     if (var1 == Locale.class) {
                        return (T)toLocale(var5);
                     }

                     if (var4.startsWith("java.time.")) {
                        return JSON.parseObject(JSON.toJSONString(var5), var1);
                     }
                  }

                  if (var2.get(var1) != null) {
                     return JSON.parseObject(JSON.toJSONString(var0), var1);
                  } else {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("can not cast to : ");
                     var7.append(var1.getName());
                     throw new JSONException(var7.toString());
                  }
               }
            }
         }
      }
   }

   public static <T> T cast(Object var0, ParameterizedType var1, ParserConfig var2) {
      Type var4 = var1.getRawType();
      if (var4 == List.class || var4 == ArrayList.class) {
         Type var3 = var1.getActualTypeArguments()[0];
         if (var0 instanceof List) {
            var0 = (List)var0;
            ArrayList var17 = new ArrayList(var0.size());

            for (var0 : var0) {
               if (var3 instanceof Class) {
                  if (var0 != null && var0.getClass() == JSONObject.class) {
                     var0 = ((JSONObject)var0).toJavaObject((Class<T>)var3, var2, 0);
                  } else {
                     var0 = cast(var0, (Class<T>)var3, var2);
                  }
               } else {
                  var0 = cast(var0, var3, var2);
               }

               var17.add(var0);
            }

            return (T)var17;
         }
      }

      if (var4 == Set.class || var4 == HashSet.class || var4 == TreeSet.class || var4 == Collection.class || var4 == List.class || var4 == ArrayList.class) {
         Type var19 = var1.getActualTypeArguments()[0];
         if (var0 instanceof Iterable) {
            Object var16;
            if (var4 == Set.class || var4 == HashSet.class) {
               var16 = new HashSet();
            } else if (var4 == TreeSet.class) {
               var16 = new TreeSet();
            } else {
               var16 = new ArrayList();
            }

            for (var0 : (Iterable)var0) {
               if (var19 instanceof Class) {
                  if (var0 != null && var0.getClass() == JSONObject.class) {
                     var0 = ((JSONObject)var0).toJavaObject((Class<T>)var19, var2, 0);
                  } else {
                     var0 = cast(var0, (Class<T>)var19, var2);
                  }
               } else {
                  var0 = cast(var0, var19, var2);
               }

               var16.add(var0);
            }

            return (T)var16;
         }
      }

      if (var4 == Map.class || var4 == HashMap.class) {
         Type var5 = var1.getActualTypeArguments()[0];
         Type var20 = var1.getActualTypeArguments()[1];
         if (var0 instanceof Map) {
            HashMap var15 = new HashMap();

            for (Entry var23 : ((Map)var0).entrySet()) {
               var15.put(cast(var23.getKey(), var5, var2), cast(var23.getValue(), var20, var2));
            }

            return (T)var15;
         }
      }

      if (var0 instanceof String && ((String)var0).length() == 0) {
         return null;
      } else {
         Type[] var21 = var1.getActualTypeArguments();
         if (var21.length == 1 && var1.getActualTypeArguments()[0] instanceof WildcardType) {
            return cast(var0, var4, var2);
         } else {
            if (var4 == Entry.class && var0 instanceof Map) {
               Map var26 = (Map)var0;
               if (var26.size() == 1) {
                  Entry var14 = (Entry)var26.entrySet().iterator().next();
                  var0 = var14.getValue();
                  if (var21.length == 2 && var0 instanceof Map) {
                     var14.setValue(cast(var0, var21[1], var2));
                  }

                  return (T)var14;
               }
            }

            if (var4 instanceof Class) {
               ParserConfig var22 = var2;
               if (var2 == null) {
                  var22 = ParserConfig.global;
               }

               ObjectDeserializer var18 = var22.getDeserializer(var4);
               if (var18 != null) {
                  return var18.deserialze(new DefaultJSONParser(JSON.toJSONString(var0), var22), var1, null);
               }
            }

            var0 = new StringBuilder();
            var0.append("can not cast to : ");
            var0.append(var1);
            throw new JSONException(var0.toString());
         }
      }
   }

   public static <T> T cast(Object var0, Type var1, ParserConfig var2) {
      if (var0 == null) {
         return null;
      } else if (var1 instanceof Class) {
         return cast(var0, (Class<T>)var1, var2);
      } else if (var1 instanceof ParameterizedType) {
         return cast(var0, (ParameterizedType)var1, var2);
      } else {
         if (var0 instanceof String) {
            String var4 = (String)var0;
            if (var4.length() == 0 || "null".equals(var4) || "NULL".equals(var4)) {
               return null;
            }
         }

         if (var1 instanceof TypeVariable) {
            return (T)var0;
         } else {
            var0 = new StringBuilder();
            var0.append("can not cast to : ");
            var0.append(var1);
            throw new JSONException(var0.toString());
         }
      }
   }

   public static BigDecimal castToBigDecimal(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         if (var0 instanceof Float) {
            Float var1 = (Float)var0;
            if (Float.isNaN(var1) || Float.isInfinite(var1)) {
               return null;
            }
         } else if (var0 instanceof Double) {
            Double var3 = (Double)var0;
            if (Double.isNaN(var3) || Double.isInfinite(var3)) {
               return null;
            }
         } else {
            if (var0 instanceof BigDecimal) {
               return (BigDecimal)var0;
            }

            if (var0 instanceof BigInteger) {
               return new BigDecimal((BigInteger)var0);
            }

            if (var0 instanceof Map && ((Map)var0).size() == 0) {
               return null;
            }
         }

         var0 = var0.toString();
         if (var0.length() == 0 || var0.equalsIgnoreCase("null")) {
            return null;
         } else if (var0.length() <= 65535) {
            return new BigDecimal(var0);
         } else {
            throw new JSONException("decimal overflow");
         }
      }
   }

   public static BigInteger castToBigInteger(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Float) {
         var0 = var0;
         return !Float.isNaN(var0) && !Float.isInfinite(var0) ? BigInteger.valueOf(var0.longValue()) : null;
      } else if (var0 instanceof Double) {
         Double var4 = (Double)var0;
         return !Double.isNaN(var4) && !Double.isInfinite(var4) ? BigInteger.valueOf(var4.longValue()) : null;
      } else if (var0 instanceof BigInteger) {
         return (BigInteger)var0;
      } else {
         if (var0 instanceof BigDecimal) {
            BigDecimal var2 = (BigDecimal)var0;
            int var1 = var2.scale();
            if (var1 > -1000 && var1 < 1000) {
               return var2.toBigInteger();
            }
         }

         String var3 = var0.toString();
         if (var3.length() != 0 && !var3.equalsIgnoreCase("null")) {
            if (var3.length() <= 65535) {
               return new BigInteger(var3);
            } else {
               throw new JSONException("decimal overflow");
            }
         } else {
            return null;
         }
      }
   }

   public static Boolean castToBoolean(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Boolean) {
         return (Boolean)var0;
      } else {
         boolean var3 = var0 instanceof BigDecimal;
         boolean var1 = false;
         boolean var2 = false;
         if (var3) {
            var1 = var2;
            if (intValue((BigDecimal)var0) == 1) {
               var1 = true;
            }

            return var1;
         } else if (var0 instanceof Number) {
            if (((Number)var0).intValue() == 1) {
               var1 = true;
            }

            return var1;
         } else {
            if (var0 instanceof String) {
               String var4 = (String)var0;
               if (var4.length() == 0 || "null".equals(var4) || "NULL".equals(var4)) {
                  return null;
               }

               if ("true".equalsIgnoreCase(var4) || "1".equals(var4)) {
                  return Boolean.TRUE;
               }

               if ("false".equalsIgnoreCase(var4) || "0".equals(var4)) {
                  return Boolean.FALSE;
               }

               if ("Y".equalsIgnoreCase(var4) || "T".equals(var4)) {
                  return Boolean.TRUE;
               }

               if ("F".equalsIgnoreCase(var4) || "N".equals(var4)) {
                  return Boolean.FALSE;
               }
            }

            StringBuilder var6 = new StringBuilder();
            var6.append("can not cast to boolean, value : ");
            var6.append(var0);
            throw new JSONException(var6.toString());
         }
      }
   }

   public static Byte castToByte(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof BigDecimal) {
         return byteValue((BigDecimal)var0);
      } else if (var0 instanceof Number) {
         return ((Number)var0).byteValue();
      } else if (var0 instanceof String) {
         var0 = var0;
         return var0.length() != 0 && !"null".equals(var0) && !"NULL".equals(var0) ? Byte.parseByte(var0) : null;
      } else if (var0 instanceof Boolean) {
         return Byte.valueOf((Boolean)var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to byte, value : ");
         var1.append((Object)var0);
         throw new JSONException(var1.toString());
      }
   }

   public static byte[] castToBytes(Object var0) {
      if (var0 instanceof byte[]) {
         return (byte[])var0;
      } else if (var0 instanceof String) {
         return IOUtils.decodeBase64((String)var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to byte[], value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static Character castToChar(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Character) {
         return (Character)var0;
      } else if (var0 instanceof String) {
         String var2 = (String)var0;
         if (var2.length() == 0) {
            return null;
         } else if (var2.length() == 1) {
            return var2.charAt(0);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("can not cast to char, value : ");
            var3.append(var0);
            throw new JSONException(var3.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to char, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static java.util.Date castToDate(Object var0) {
      return castToDate(var0, null);
   }

   public static java.util.Date castToDate(Object var0, String var1) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof java.util.Date) {
         return (java.util.Date)var0;
      } else if (var0 instanceof Calendar) {
         return ((Calendar)var0).getTime();
      } else if (var0 instanceof BigDecimal) {
         return new java.util.Date(longValue((BigDecimal)var0));
      } else if (var0 instanceof Number) {
         long var5 = ((Number)var0).longValue();
         long var49 = var5;
         if ("unixtime".equals(var1)) {
            var49 = var5 * 1000L;
         }

         return new java.util.Date(var49);
      } else {
         long var3;
         if (var0 instanceof String) {
            String var8 = (String)var0;
            JSONScanner var7 = new JSONScanner(var8);

            try {
               if (var7.scanISO8601DateIfMatch(false)) {
                  return var7.getCalendar().getTime();
               }
            } finally {
               var7.close();
            }

            String var50 = var8;
            if (var8.startsWith("/Date(")) {
               var50 = var8;
               if (var8.endsWith(")/")) {
                  var50 = var8.substring(6, var8.length() - 2);
               }
            }

            if (var50.indexOf(45) > 0 || var50.indexOf(43) > 0 || var1 != null) {
               var0 = var1;
               if (var1 == null) {
                  int var2 = var50.length();
                  if (var2 != JSON.DEFFAULT_DATE_FORMAT.length() && (var2 != 22 || !JSON.DEFFAULT_DATE_FORMAT.equals("yyyyMMddHHmmssSSSZ"))) {
                     if (var2 == 10) {
                        var0 = "yyyy-MM-dd";
                     } else if (var2 == 19) {
                        var0 = "yyyy-MM-dd HH:mm:ss";
                     } else if (var2 == 29 && var50.charAt(26) == ':' && var50.charAt(28) == '0') {
                        var0 = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
                     } else if (var2 == 23 && var50.charAt(19) == ',') {
                        var0 = "yyyy-MM-dd HH:mm:ss,SSS";
                     } else {
                        var0 = "yyyy-MM-dd HH:mm:ss.SSS";
                     }
                  } else {
                     var0 = JSON.DEFFAULT_DATE_FORMAT;
                  }
               }

               var0 = new SimpleDateFormat(var0, JSON.defaultLocale);
               var0.setTimeZone(JSON.defaultTimeZone);

               try {
                  return var0.parse(var50);
               } catch (ParseException var33) {
                  var0 = new StringBuilder();
                  var0.append("can not cast to Date, value : ");
                  var0.append(var50);
                  throw new JSONException(var0.toString());
               }
            }

            if (var50.length() == 0) {
               return null;
            }

            var3 = Long.parseLong(var50);
         } else {
            var3 = -1L;
         }

         if (var3 == -1L) {
            Class var47 = var0.getClass();
            if ("oracle.sql.TIMESTAMP".equals(var47.getName())) {
               if (oracleTimestampMethod == null && !oracleTimestampMethodInited) {
                  try {
                     oracleTimestampMethod = var47.getMethod("toJdbc");
                  } catch (NoSuchMethodException var35) {
                  } finally {
                     oracleTimestampMethodInited = true;
                  }
               }

               try {
                  var0 = oracleTimestampMethod.invoke(var0);
               } catch (Exception var34) {
                  throw new JSONException("can not cast oracle.sql.TIMESTAMP to Date", var34);
               }

               return (java.util.Date)var0;
            } else if (!"oracle.sql.DATE".equals(var47.getName())) {
               StringBuilder var48 = new StringBuilder();
               var48.append("can not cast to Date, value : ");
               var48.append((Object)var0);
               throw new JSONException(var48.toString());
            } else {
               if (oracleDateMethod == null && !oracleDateMethodInited) {
                  try {
                     oracleDateMethod = var47.getMethod("toJdbc");
                  } catch (NoSuchMethodException var38) {
                  } finally {
                     oracleDateMethodInited = true;
                  }
               }

               try {
                  var0 = oracleDateMethod.invoke(var0);
               } catch (Exception var37) {
                  throw new JSONException("can not cast oracle.sql.DATE to Date", var37);
               }

               return (java.util.Date)var0;
            }
         } else {
            return new java.util.Date(var3);
         }
      }
   }

   public static Double castToDouble(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).doubleValue();
      } else if (var0 instanceof String) {
         String var5 = var0.toString();
         if (var5.length() != 0 && !"null".equals(var5) && !"NULL".equals(var5)) {
            var0 = var5;
            if (var5.indexOf(44) != -1) {
               var0 = var5.replaceAll(",", "");
            }

            return Double.parseDouble(var0);
         } else {
            return null;
         }
      } else if (var0 instanceof Boolean) {
         double var1;
         if ((Boolean)var0) {
            var1 = 1.0;
         } else {
            var1 = 0.0;
         }

         return var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("can not cast to double, value : ");
         var3.append((Object)var0);
         throw new JSONException(var3.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <T> T castToEnum(Object var0, Class<T> var1, ParserConfig var2) {
      Exception var10000;
      label71: {
         String var4;
         label76: {
            try {
               if (var0 instanceof String) {
                  var4 = (String)var0;
                  if (var4.length() == 0) {
                     return null;
                  }
                  break label76;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label71;
            }

            try {
               if (var0 instanceof BigDecimal) {
                  int var3 = intValue((BigDecimal)var0);
                  Object[] var16 = var1.getEnumConstants();
                  if (var3 < var16.length) {
                     return (T)var16[var3];
                  }
               }
            } catch (Exception var9) {
               var10000 = var9;
               boolean var19 = false;
               break label71;
            }

            try {
               if (var0 instanceof Number) {
                  int var18 = ((Number)var0).intValue();
                  var0 = var1.getEnumConstants();
                  if (var18 < var0.length) {
                     return (T)var0[var18];
                  }
               }
            } catch (Exception var6) {
               var10000 = var6;
               boolean var20 = false;
               break label71;
            }

            StringBuilder var12 = new StringBuilder();
            var12.append("can not cast to : ");
            var12.append(var1.getName());
            throw new JSONException(var12.toString());
         }

         ParserConfig var13 = var2;
         if (var2 == null) {
            try {
               var13 = ParserConfig.getGlobalInstance();
            } catch (Exception var7) {
               var10000 = var7;
               boolean var21 = false;
               break label71;
            }
         }

         try {
            ObjectDeserializer var14 = var13.getDeserializer(var1);
            if (var14 instanceof EnumDeserializer) {
               return (T)((EnumDeserializer)var14).getEnumByHashCode(fnv1a_64(var4));
            }
         } catch (Exception var8) {
            var10000 = var8;
            boolean var22 = false;
            break label71;
         }

         try {
            return Enum.valueOf(var1, var4);
         } catch (Exception var5) {
            var10000 = var5;
            boolean var23 = false;
         }
      }

      Exception var15 = var10000;
      StringBuilder var17 = new StringBuilder();
      var17.append("can not cast to : ");
      var17.append(var1.getName());
      throw new JSONException(var17.toString(), var15);
   }

   public static Float castToFloat(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).floatValue();
      } else if (var0 instanceof String) {
         String var4 = var0.toString();
         if (var4.length() != 0 && !"null".equals(var4) && !"NULL".equals(var4)) {
            var0 = var4;
            if (var4.indexOf(44) != -1) {
               var0 = var4.replaceAll(",", "");
            }

            return Float.parseFloat(var0);
         } else {
            return null;
         }
      } else if (var0 instanceof Boolean) {
         float var1;
         if ((Boolean)var0) {
            var1 = 1.0F;
         } else {
            var1 = 0.0F;
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("can not cast to float, value : ");
         var2.append((Object)var0);
         throw new JSONException(var2.toString());
      }
   }

   public static Integer castToInt(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Integer) {
         return (Integer)var0;
      } else if (var0 instanceof BigDecimal) {
         return intValue((BigDecimal)var0);
      } else if (var0 instanceof Number) {
         return ((Number)var0).intValue();
      } else if (var0 instanceof String) {
         String var5 = var0;
         if (var5.length() != 0 && !"null".equals(var5) && !"NULL".equals(var5)) {
            var0 = var5;
            if (var5.indexOf(44) != -1) {
               var0 = var5.replaceAll(",", "");
            }

            Matcher var6 = NUMBER_WITH_TRAILING_ZEROS_PATTERN.matcher(var0);
            if (var6.find()) {
               var0 = var6.replaceAll("");
            }

            return Integer.parseInt(var0);
         } else {
            return null;
         }
      } else if (var0 instanceof Boolean) {
         return Integer.valueOf((Boolean)var0);
      } else {
         if (var0 instanceof Map) {
            Map var1 = (Map)var0;
            if (var1.size() == 2 && var1.containsKey("andIncrement") && var1.containsKey("andDecrement")) {
               Iterator var2 = var1.values().iterator();
               var2.next();
               return castToInt(var2.next());
            }
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("can not cast to int, value : ");
         var4.append((Object)var0);
         throw new JSONException(var4.toString());
      }
   }

   public static <T> T castToJavaBean(Object var0, Class<T> var1) {
      return cast(var0, var1, ParserConfig.getGlobalInstance());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <T> T castToJavaBean(Map<String, Object> var0, Class<T> var1, ParserConfig var2) {
      Exception var10000;
      int var3 = 0;
      label231:
      if (var1 == StackTraceElement.class) {
         String var51;
         try {
            var41 = (String)var0.get("className");
            var48 = (String)var0.get("methodName");
            var51 = (String)var0.get("fileName");
            var38 = (Number)var0.get("lineNumber");
         } catch (Exception var11) {
            var10000 = var11;
            boolean var78 = false;
            break label231;
         }

         label139:
         if (var38 != null) {
            try {
               if (var38 instanceof BigDecimal) {
                  var3 = ((BigDecimal)var38).intValueExact();
                  break label139;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var79 = false;
               break label231;
            }

            try {
               var3 = var38.intValue();
            } catch (Exception var9) {
               var10000 = var9;
               boolean var80 = false;
               break label231;
            }
         }

         try {
            return (T)(new StackTraceElement(var41, var48, var51, var3));
         } catch (Exception var8) {
            var10000 = var8;
            boolean var81 = false;
         }
      } else {
         label240: {
            boolean var4;
            Object var6;
            try {
               var6 = (ParserConfig)var0.get(JSON.DEFAULT_TYPE_KEY);
               var4 = var6 instanceof String;
            } catch (Exception var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label240;
            }

            Object var7 = null;
            ParserConfig var5 = var2;
            if (var4) {
               try {
                  var49 = (String)var6;
               } catch (Exception var31) {
                  var10000 = var31;
                  boolean var56 = false;
                  break label240;
               }

               var6 = var2;
               if (var2 == null) {
                  try {
                     var6 = ParserConfig.global;
                  } catch (Exception var30) {
                     var10000 = var30;
                     boolean var57 = false;
                     break label240;
                  }
               }

               try {
                  var42 = var6.checkAutoType(var49, null);
               } catch (Exception var29) {
                  var10000 = var29;
                  boolean var58 = false;
                  break label240;
               }

               if (var42 == null) {
                  try {
                     StringBuilder var40 = new StringBuilder();
                     var40.append(var49);
                     var40.append(" not found");
                     ClassNotFoundException var37 = new ClassNotFoundException(var40.toString());
                     throw var37;
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var77 = false;
                     break label240;
                  }
               }

               var5 = var6;

               try {
                  if (!var42.equals(var1)) {
                     return castToJavaBean(var0, var42, var6);
                  }
               } catch (Exception var28) {
                  var10000 = var28;
                  boolean var59 = false;
                  break label240;
               }
            }

            label237: {
               label227: {
                  try {
                     if (!var1.isInterface()) {
                        break label237;
                     }

                     if (var0 instanceof JSONObject) {
                        var0 = var0;
                        break label227;
                     }
                  } catch (Exception var34) {
                     var10000 = var34;
                     boolean var60 = false;
                     break label240;
                  }

                  try {
                     var0 = new JSONObject(var0);
                  } catch (Exception var27) {
                     var10000 = var27;
                     boolean var61 = false;
                     break label240;
                  }
               }

               var2 = var5;
               if (var5 == null) {
                  try {
                     var2 = ParserConfig.getGlobalInstance();
                  } catch (Exception var26) {
                     var10000 = var26;
                     boolean var62 = false;
                     break label240;
                  }
               }

               try {
                  if (var2.get(var1) != null) {
                     return JSON.parseObject(JSON.toJSONString(var0), var1);
                  }
               } catch (Exception var33) {
                  var10000 = var33;
                  boolean var63 = false;
                  break label240;
               }

               try {
                  return (T)Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{var1}, var0);
               } catch (Exception var13) {
                  var10000 = var13;
                  boolean var64 = false;
                  break label240;
               }
            }

            label191:
            if (var1 == Locale.class) {
               try {
                  var6 = (ParserConfig)var0.get("language");
                  var44 = var0.get("country");
                  if (!(var6 instanceof String)) {
                     break label191;
                  }

                  var54 = (String)var6;
                  if (var44 instanceof String) {
                     return (T)(new Locale(var54, (String)var44));
                  }
               } catch (Exception var25) {
                  var10000 = var25;
                  boolean var65 = false;
                  break label240;
               }

               if (var44 == null) {
                  try {
                     return (T)(new Locale(var54));
                  } catch (Exception var14) {
                     var10000 = var14;
                     boolean var66 = false;
                     break label240;
                  }
               }
            }

            if (var1 == String.class) {
               try {
                  if (var0 instanceof JSONObject) {
                     return (T)var0.toString();
                  }
               } catch (Exception var24) {
                  var10000 = var24;
                  boolean var67 = false;
                  break label240;
               }
            }

            if (var1 == JSON.class) {
               try {
                  if (var0 instanceof JSONObject) {
                     return (T)var0;
                  }
               } catch (Exception var23) {
                  var10000 = var23;
                  boolean var68 = false;
                  break label240;
               }
            }

            if (var1 == LinkedHashMap.class) {
               try {
                  if (var0 instanceof JSONObject) {
                     Map var45 = var0.getInnerMap();
                     if (var45 instanceof LinkedHashMap) {
                        return (T)var45;
                     }
                  }
               } catch (Exception var22) {
                  var10000 = var22;
                  boolean var69 = false;
                  break label240;
               }
            }

            try {
               if (var1.isInstance(var0)) {
                  return (T)var0;
               }
            } catch (Exception var21) {
               var10000 = var21;
               boolean var70 = false;
               break label240;
            }

            if (var1 == JSONObject.class) {
               try {
                  return (T)(new JSONObject(var0));
               } catch (Exception var15) {
                  var10000 = var15;
                  boolean var71 = false;
               }
            } else {
               label239: {
                  var2 = var5;
                  if (var5 == null) {
                     try {
                        var2 = ParserConfig.getGlobalInstance();
                     } catch (Exception var20) {
                        var10000 = var20;
                        boolean var72 = false;
                        break label239;
                     }
                  }

                  try {
                     var55 = var2.getDeserializer(var1);
                  } catch (Exception var19) {
                     var10000 = var19;
                     boolean var73 = false;
                     break label239;
                  }

                  JavaBeanDeserializer var50 = (JavaBeanDeserializer)var7;

                  try {
                     if (var55 instanceof JavaBeanDeserializer) {
                        var50 = (JavaBeanDeserializer)var55;
                     }
                  } catch (Exception var18) {
                     var10000 = var18;
                     boolean var74 = false;
                     break label239;
                  }

                  if (var50 != null) {
                     try {
                        return (T)var50.createInstance(var0, var2);
                     } catch (Exception var16) {
                        var10000 = var16;
                        boolean var75 = false;
                     }
                  } else {
                     try {
                        StringBuilder var36 = new StringBuilder();
                        var36.append("can not get javaBeanDeserializer. ");
                        var36.append(var1.getName());
                        JSONException var47 = new JSONException(var36.toString());
                        throw var47;
                     } catch (Exception var17) {
                        var10000 = var17;
                        boolean var76 = false;
                     }
                  }
               }
            }
         }
      }

      Exception var39 = var10000;
      throw new JSONException(var39.getMessage(), var39);
   }

   public static Long castToLong(Object var0) {
      Object var4 = null;
      if (var0 == null) {
         return null;
      } else if (var0 instanceof BigDecimal) {
         return longValue((BigDecimal)var0);
      } else if (var0 instanceof Number) {
         return ((Number)var0).longValue();
      } else {
         label68:
         if (var0 instanceof String) {
            String var5 = (String)var0;
            if (var5.length() == 0 || "null".equals(var5) || "NULL".equals(var5)) {
               return null;
            }

            String var3 = var5;
            if (var5.indexOf(44) != -1) {
               var3 = var5.replaceAll(",", "");
            }

            long var8;
            try {
               var8 = Long.parseLong(var3);
            } catch (NumberFormatException var6) {
               JSONScanner var12 = new JSONScanner(var3);
               Calendar var9 = (Calendar)var4;
               if (var12.scanISO8601DateIfMatch(false)) {
                  var9 = var12.getCalendar();
               }

               var12.close();
               if (var9 != null) {
                  return var9.getTimeInMillis();
               }
               break label68;
            }

            return var8;
         }

         if (var0 instanceof Map) {
            Map var10 = (Map)var0;
            if (var10.size() == 2 && var10.containsKey("andIncrement") && var10.containsKey("andDecrement")) {
               var0 = var10.values().iterator();
               var0.next();
               return castToLong(var0.next());
            }
         }

         if (var0 instanceof Boolean) {
            long var1;
            if ((Boolean)var0) {
               var1 = 1L;
            } else {
               var1 = 0L;
            }

            return var1;
         } else {
            StringBuilder var11 = new StringBuilder();
            var11.append("can not cast to long, value : ");
            var11.append(var0);
            throw new JSONException(var11.toString());
         }
      }
   }

   public static Short castToShort(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof BigDecimal) {
         return shortValue((BigDecimal)var0);
      } else if (var0 instanceof Number) {
         return ((Number)var0).shortValue();
      } else if (var0 instanceof String) {
         var0 = var0;
         return var0.length() != 0 && !"null".equals(var0) && !"NULL".equals(var0) ? Short.parseShort(var0) : null;
      } else if (var0 instanceof Boolean) {
         return Short.valueOf((Boolean)var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to short, value : ");
         var1.append((Object)var0);
         throw new JSONException(var1.toString());
      }
   }

   public static Object castToSqlDate(Object var0) {
      return ModuleUtil.callWhenHasJavaSql(castToSqlDateFunction, var0);
   }

   public static Object castToSqlTime(Object var0) {
      return ModuleUtil.callWhenHasJavaSql(castToSqlTimeFunction, var0);
   }

   public static String castToString(Object var0) {
      return var0 == null ? null : var0.toString();
   }

   public static Object castToTimestamp(Object var0) {
      return ModuleUtil.callWhenHasJavaSql(castToTimestampFunction, var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Type checkPrimitiveArray(GenericArrayType var0) {
      Type var3 = var0.getGenericComponentType();
      String var1 = "[";

      while (var3 instanceof GenericArrayType) {
         var3 = ((GenericArrayType)var3).getGenericComponentType();
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(var1);
         var1 = var2.toString();
      }

      GenericArrayType var6 = var0;
      if (var3 instanceof Class) {
         Class var8 = (Class)var3;
         var6 = var0;
         if (var8.isPrimitive()) {
            label38: {
               try {
                  var9 = (String)primitiveTypeMap.get(var8);
               } catch (ClassNotFoundException var5) {
                  boolean var10001 = false;
                  break label38;
               }

               if (var9 == null) {
                  return var0;
               }

               try {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var1);
                  var7.append(var9);
                  Class var11 = Class.forName(var7.toString());
                  return var11;
               } catch (ClassNotFoundException var4) {
                  boolean var10 = false;
               }
            }

            var6 = var0;
         }
      }

      return var6;
   }

   public static void clearClassMapping() {
      mappings.clear();
      addBaseClassMappings();
   }

   private static void computeFields(Class<?> var0, Map<String, String> var1, PropertyNamingStrategy var2, Map<String, FieldInfo> var3, Field[] var4) {
      for (Field var14 : var4) {
         if (!Modifier.isStatic(var14.getModifiers())) {
            JSONField var13 = getAnnotation(var14, JSONField.class);
            String var10 = var14.getName();
            String var11 = null;
            int var6;
            int var7;
            int var8;
            String var12;
            if (var13 != null) {
               if (!var13.serialize()) {
                  continue;
               }

               var6 = var13.ordinal();
               var8 = SerializerFeature.of(var13.serialzeFeatures());
               var7 = Feature.of(var13.parseFeatures());
               if (var13.name().length() != 0) {
                  var10 = var13.name();
               }

               if (var13.label().length() != 0) {
                  var11 = var13.label();
               }

               var12 = var11;
               var11 = var10;
            } else {
               var12 = null;
               var6 = 0;
               var8 = 0;
               var7 = 0;
               var11 = var10;
            }

            var10 = var11;
            if (var1 != null) {
               var11 = (String)var1.get(var11);
               var10 = var11;
               if (var11 == null) {
                  continue;
               }
            }

            var11 = var10;
            if (var2 != null) {
               var11 = var2.translate(var10);
            }

            if (!var3.containsKey(var11)) {
               var3.put(var11, new FieldInfo(var11, null, var14, var0, null, var6, var8, var7, null, var13, var12));
            }
         }
      }
   }

   public static List<FieldInfo> computeGetters(
      Class<?> var0, JSONType var1, Map<String, String> var2, Map<String, Field> var3, boolean var4, PropertyNamingStrategy var5
   ) {
      Map var17 = var2;
      PropertyNamingStrategy var25 = var5;
      LinkedHashMap var37 = new LinkedHashMap();
      boolean var16 = isKotlin(var0);
      Annotation[][] var18 = (Annotation[][])null;
      Method[] var27 = var0.getMethods();

      label651:
      try {
         TypeUtils.MethodInheritanceComparator var19 = new TypeUtils.MethodInheritanceComparator();
         Arrays.sort(var27, var19);
      } finally {
         break label651;
      }

      int var11 = var27.length;
      Constructor[] var21 = null;
      String[] var20 = null;
      String var72 = var20;
      int var12 = 0;

      while (var12 < var11) {
         Constructor[] var23;
         Object var91;
         label684: {
            Method var32 = var27[var12];
            String var33 = var32.getName();
            JSONField var30 = null;
            if (!Modifier.isStatic(var32.getModifiers())) {
               Class var34 = var32.getReturnType();
               if (!var34.equals(void.class)
                  && var32.getParameterTypes().length == 0
                  && var34 != ClassLoader.class
                  && var34 != InputStream.class
                  && var34 != Reader.class
                  && (!var33.equals("getMetaClass") || !var34.getName().equals("groovy.lang.MetaClass"))
                  && (!var33.equals("getSuppressed") || var32.getDeclaringClass() != Throwable.class)
                  && (!var16 || !isKotlinIgnore(var0, var33))) {
                  Boolean var29 = false;
                  var91 = getAnnotation(var32, JSONField.class);
                  JSONField var67 = (JSONField)var91;
                  if (var91 == null) {
                     var67 = getSuperMethodAnnotation(var0, var32);
                  }

                  Constructor[] var24;
                  JSONField var28;
                  Annotation[][] var89;
                  String[] var95;
                  if (var67 == null && var16) {
                     label614: {
                        if (var21 == null) {
                           var21 = var0.getDeclaredConstructors();
                           Constructor var96 = getKotlinConstructor(var21);
                           if (var96 != null) {
                              Annotation[][] var97 = getParameterAnnotations(var96);
                              var20 = getKoltinConstructorParameters(var0);
                              if (var20 != null) {
                                 var91 = new String[var20.length];
                                 int var8 = var20.length;
                                 Object var6 = 0;
                                 System.arraycopy(var20, 0, var91, 0, var8);
                                 Arrays.sort((Object[])var91);

                                 for (var72 = new short[var20.length]; var6 < var20.length; var6 = (short)(var6 + 1)) {
                                    ((Object[])var72)[Arrays.binarySearch((Object[])var91, var20[var6])] = (String)var6;
                                 }

                                 var20 = (String[])var91;
                              }

                              var91 = var21;
                              var89 = var97;
                              break label614;
                           }

                           var21 = var21;
                        }

                        var91 = var21;
                        var89 = var18;
                     }

                     if (var20 != null && var72 != null && var33.startsWith("get")) {
                        String var116 = decapitalize(var33.substring(3));
                        int var10 = Arrays.binarySearch(var20, var116);
                        int var9 = var10;
                        if (var10 < 0) {
                           int var41 = 0;

                           while (true) {
                              var9 = var10;
                              if (var41 >= var20.length) {
                                 break;
                              }

                              if (var116.equalsIgnoreCase(var20[var41])) {
                                 var9 = var41;
                                 break;
                              }

                              var41++;
                           }
                        }

                        if (var9 >= 0) {
                           label588: {
                              Annotation[] var101 = var89[((Object[])var72)[var9]];
                              if (var101 != null) {
                                 var9 = var101.length;
                                 int var42 = 0;

                                 while (true) {
                                    var23 = var72;
                                    if (var42 >= var9) {
                                       break;
                                    }

                                    Annotation var99 = var101[var42];
                                    if (var99 instanceof JSONField) {
                                       var67 = (JSONField)var99;
                                       break label588;
                                    }

                                    var42++;
                                 }
                              } else {
                                 var23 = var72;
                              }

                              var72 = var23;
                           }

                           JSONField var100 = var67;
                           if (var67 == null) {
                              Field var102 = ParserConfig.getFieldFromCache(var116, var3);
                              var100 = var67;
                              if (var102 != null) {
                                 var100 = getAnnotation(var102, JSONField.class);
                              }
                           }

                           var67 = var100;
                        }
                     }

                     var24 = (Constructor[])var91;
                     var95 = var20;
                     var91 = var72;
                     var28 = var67;
                  } else {
                     var28 = var67;
                     var91 = var72;
                     var95 = var20;
                     var24 = var21;
                     var89 = var18;
                  }

                  label570: {
                     label692: {
                        label662: {
                           int var43;
                           int var47;
                           int var50;
                           String var68;
                           if (var28 != null) {
                              if (!var28.serialize()) {
                                 break label692;
                              }

                              int var13 = var28.ordinal();
                              int var14 = SerializerFeature.of(var28.serialzeFeatures());
                              int var15 = Feature.of(var28.parseFeatures());
                              if (var28.name().length() != 0) {
                                 var72 = var28.name();
                                 String var69 = (String)var72;
                                 if (var17 != null) {
                                    var72 = (String)var17.get(var72);
                                    var69 = (String)var72;
                                    if (var72 == null) {
                                       break label692;
                                    }
                                 }

                                 var37.put(var69, new FieldInfo(var69, var32, null, var0, null, var13, var14, var15, var28, null, null));
                                 break label662;
                              }

                              var47 = var13;
                              var50 = var14;
                              var68 = var30;
                              var43 = var15;
                              if (var28.label().length() != 0) {
                                 var68 = var28.label();
                                 var47 = var13;
                                 var50 = var14;
                                 var43 = var15;
                              }
                           } else {
                              var47 = 0;
                              var50 = 0;
                              var43 = 0;
                              var68 = var30;
                           }

                           if (var33.startsWith("get")) {
                              if (var33.length() < 4 || var33.equals("getClass") || var33.equals("getDeclaringClass") && var0.isEnum()) {
                                 break label662;
                              }

                              label693: {
                                 char var7 = var33.charAt(3);
                                 if (!Character.isUpperCase(var7) && var7 <= 512) {
                                    if (var7 == '_') {
                                       String var105 = var33.substring(3);
                                       var30 = (Field)var3.get(var105);
                                       var84 = (Field)var30;
                                       var72 = var105;
                                       if (var30 == null) {
                                          var72 = var33.substring(4);
                                          var84 = ParserConfig.getFieldFromCache(var72, var3);
                                          if (var84 == null) {
                                             var72 = var105;
                                          }
                                       }
                                       break label693;
                                    }

                                    if (var7 == 'f') {
                                       var72 = var33.substring(3);
                                    } else {
                                       if (var33.length() < 5 || !Character.isUpperCase(var33.charAt(4))) {
                                          var72 = var33.substring(3);
                                          Field var104 = ParserConfig.getFieldFromCache(var72, var3);
                                          var84 = var104;
                                          if (var104 == null) {
                                             break label662;
                                          }
                                          break label693;
                                       }

                                       var72 = decapitalize(var33.substring(3));
                                    }
                                 } else {
                                    if (compatibleWithJavaBean) {
                                       var72 = decapitalize(var33.substring(3));
                                    } else {
                                       var72 = getPropertyNameByMethodName(var33);
                                    }

                                    var72 = getPropertyNameByCompatibleFieldName(var3, var33, var72, 3);
                                 }

                                 var84 = null;
                              }

                              if (isJSONTypeIgnore(var0, var72)) {
                                 break label662;
                              }

                              Field var106 = var84;
                              if (var84 == null) {
                                 var106 = ParserConfig.getFieldFromCache(var72, var3);
                              }

                              if (var106 == null && var72.length() > 1) {
                                 char var53 = var72.charAt(1);
                                 if (var53 >= 'A' && var53 <= 'Z') {
                                    var106 = ParserConfig.getFieldFromCache(decapitalize(var33.substring(3)), var3);
                                 }
                              }

                              label544: {
                                 JSONField var85;
                                 if (var106 != null) {
                                    var30 = getAnnotation(var106, JSONField.class);
                                    if (var30 != null) {
                                       if (!var30.serialize()) {
                                          break label662;
                                       }

                                       var50 = var30.ordinal();
                                       var47 = SerializerFeature.of(var30.serialzeFeatures());
                                       var43 = Feature.of(var30.parseFeatures());
                                       Boolean var86;
                                       if (var30.name().length() != 0) {
                                          var29 = true;
                                          String var31 = var30.name();
                                          var86 = var29;
                                          var72 = var31;
                                          if (var17 != null) {
                                             var31 = (String)var17.get(var31);
                                             var86 = var29;
                                             var72 = var31;
                                             if (var31 == null) {
                                                break label662;
                                             }
                                          }
                                       } else {
                                          var86 = var29;
                                       }

                                       if (var30.label().length() != 0) {
                                          var68 = var30.label();
                                       }

                                       var120 = var30;
                                       var30 = var86;
                                       break label544;
                                    }

                                    var85 = var30;
                                 } else {
                                    var85 = null;
                                 }

                                 var50 = var47;
                                 var30 = var29;
                                 var47 = var50;
                                 var120 = var85;
                              }

                              String var87 = var72;
                              if (var17 != null) {
                                 var72 = (String)var17.get(var72);
                                 var87 = var72;
                                 if (var72 == null) {
                                    break label662;
                                 }
                              }

                              String var59 = var87;
                              if (var5 != null) {
                                 var59 = var87;
                                 if (!var30) {
                                    var59 = var5.translate(var87);
                                 }
                              }

                              var37.put(var59, new FieldInfo(var59, var32, var106, var0, null, var50, var47, var43, var28, var120, var68));
                              var47 = var50;
                              var50 = var47;
                           }

                           label686: {
                              label488:
                              if (var33.startsWith("is") && var33.length() >= 3 && (var34 == boolean.class || var34 == Boolean.class)) {
                                 label513: {
                                    label512: {
                                       char var40 = var33.charAt(2);
                                       if (Character.isUpperCase(var40)) {
                                          String var60;
                                          if (compatibleWithJavaBean) {
                                             var60 = decapitalize(var33.substring(2));
                                          } else {
                                             StringBuilder var61 = new StringBuilder();
                                             var61.append(Character.toLowerCase(var33.charAt(2)));
                                             var61.append(var33.substring(3));
                                             var60 = var61.toString();
                                          }

                                          var62 = getPropertyNameByCompatibleFieldName(var3, var33, var60, 2);
                                       } else {
                                          if (var40 == '_') {
                                             String var117 = var33.substring(3);
                                             Field var80 = (Field)var3.get(var117);
                                             var63 = var80;
                                             if (var80 == null) {
                                                var72 = var33.substring(2);
                                                Field var109 = ParserConfig.getFieldFromCache(var72, var3);
                                                var63 = var109;
                                                if (var109 != null) {
                                                   break label512;
                                                }

                                                var63 = var109;
                                             }

                                             var72 = var117;
                                             break label512;
                                          }

                                          if (var40 != 'f') {
                                             var72 = var33.substring(2);
                                             Field var108 = ParserConfig.getFieldFromCache(var72, var3);
                                             var63 = var108;
                                             if (var108 == null) {
                                                break label488;
                                             }
                                             break label512;
                                          }

                                          var62 = var33.substring(2);
                                       }

                                       var107 = null;
                                       break label513;
                                    }

                                    var107 = var63;
                                    var62 = var72;
                                 }

                                 label482:
                                 if (!isJSONTypeIgnore(var0, var62)) {
                                    Field var81 = var107;
                                    if (var107 == null) {
                                       var81 = ParserConfig.getFieldFromCache(var62, var3);
                                    }

                                    Field var118;
                                    if (var81 == null) {
                                       var118 = ParserConfig.getFieldFromCache(var33, var3);
                                    } else {
                                       var118 = var81;
                                    }

                                    label494: {
                                       JSONField var110;
                                       if (var118 != null) {
                                          JSONField var82 = getAnnotation(var118, JSONField.class);
                                          if (var82 != null) {
                                             if (!var82.serialize()) {
                                                break label482;
                                             }

                                             int var56 = var82.ordinal();
                                             var47 = SerializerFeature.of(var82.serialzeFeatures());
                                             var43 = Feature.of(var82.parseFeatures());
                                             if (var82.name().length() != 0) {
                                                String var111 = var82.name();
                                                var62 = var111;
                                                if (var2 != null) {
                                                   String var112 = (String)var2.get(var111);
                                                   var62 = var112;
                                                   if (var112 == null) {
                                                      break label686;
                                                   }
                                                }
                                             }

                                             if (var82.label().length() != 0) {
                                                String var113 = var82.label();
                                                var18 = var82;
                                                var50 = var43;
                                                var72 = var113;
                                                var43 = var56;
                                             } else {
                                                var50 = var43;
                                                var72 = var68;
                                                var43 = var56;
                                                var18 = var82;
                                             }
                                             break label494;
                                          }

                                          var110 = var82;
                                       } else {
                                          var110 = null;
                                       }

                                       var72 = var68;
                                       var18 = var110;
                                       var50 = var43;
                                       var47 = var50;
                                       var43 = var47;
                                    }

                                    String var115 = var62;
                                    if (var2 != null) {
                                       String var64 = (String)var2.get(var62);
                                       var115 = var64;
                                       if (var64 == null) {
                                          break label686;
                                       }
                                    }

                                    String var39 = var115;
                                    if (var5 != null) {
                                       var39 = var5.translate(var115);
                                    }

                                    if (var37.containsKey(var39)) {
                                       var37 = var37;
                                       var17 = var2;
                                       var70 = var5;
                                    } else {
                                       FieldInfo var65 = new FieldInfo(var39, var32, var118, var0, null, var43, var47, var50, var28, var18, var72);
                                       var37.put(var39, var65);
                                       var37 = var37;
                                       var17 = var2;
                                       var70 = var5;
                                    }
                                    break label570;
                                 }
                              }

                              var17 = var2;
                              break label662;
                           }

                           var17 = var2;
                        }

                        var70 = var5;
                        break label570;
                     }

                     var70 = var25;
                  }

                  var20 = var95;
                  var72 = var37;
                  var23 = var24;
                  var25 = var70;
                  var38 = var89;
                  break label684;
               }
            }

            var38 = var18;
            var91 = var72;
            var23 = var21;
            var72 = var37;
         }

         var12++;
         var18 = var38;
         var21 = var23;
         var72 = (String)var91;
         var37 = (LinkedHashMap)var72;
      }

      computeFields(var0, var17, var25, var37, var0.getFields());
      return getFieldInfos(var0, var4, var37);
   }

   public static List<FieldInfo> computeGetters(Class<?> var0, Map<String, String> var1) {
      return computeGetters(var0, var1, true);
   }

   public static List<FieldInfo> computeGetters(Class<?> var0, Map<String, String> var1, boolean var2) {
      JSONType var3 = getAnnotation(var0, JSONType.class);
      HashMap var4 = new HashMap();
      ParserConfig.parserAllFieldToCache(var0, var4);
      return computeGetters(var0, var3, var1, var4, var2, PropertyNamingStrategy.CamelCase);
   }

   public static List<FieldInfo> computeGettersWithFieldBase(Class<?> var0, Map<String, String> var1, boolean var2, PropertyNamingStrategy var3) {
      LinkedHashMap var5 = new LinkedHashMap();

      for (Class var4 = var0; var4 != null; var4 = var4.getSuperclass()) {
         computeFields(var4, var1, var3, var5, var4.getDeclaredFields());
      }

      return getFieldInfos(var0, var2, var5);
   }

   private static Map<TypeVariable, Type> createActualTypeMap(TypeVariable[] var0, Type[] var1) {
      int var3 = var0.length;
      HashMap var4 = new HashMap(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.put(var0[var2], var1[var2]);
      }

      return var4;
   }

   public static Collection createCollection(Type var0) {
      Class var1 = getRawClass(var0);
      Object var3;
      if (var1 == AbstractCollection.class || var1 == Collection.class) {
         var3 = new ArrayList();
      } else if (var1.isAssignableFrom(HashSet.class)) {
         var3 = new HashSet();
      } else if (var1.isAssignableFrom(LinkedHashSet.class)) {
         var3 = new LinkedHashSet();
      } else if (var1.isAssignableFrom(TreeSet.class)) {
         var3 = new TreeSet();
      } else if (var1.isAssignableFrom(ArrayList.class)) {
         var3 = new ArrayList();
      } else if (var1.isAssignableFrom(EnumSet.class)) {
         if (var0 instanceof ParameterizedType) {
            var3 = ((ParameterizedType)var0).getActualTypeArguments()[0];
         } else {
            var3 = Object.class;
         }

         var3 = EnumSet.noneOf((Class)var3);
      } else {
         if (!var1.isAssignableFrom(Queue.class)) {
            Class var5 = class_deque;
            if (var5 == null || !var1.isAssignableFrom(var5)) {
               try {
                  Collection var7 = (Collection)var1.newInstance();
                  return var7;
               } catch (Exception var2) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("create instance error, class ");
                  var6.append(var1.getName());
                  throw new JSONException(var6.toString());
               }
            }
         }

         var3 = new LinkedList();
      }

      return (Collection)var3;
   }

   public static Set createSet(Type var0) {
      Class var1 = getRawClass(var0);
      Object var3;
      if (var1 == AbstractCollection.class || var1 == Collection.class) {
         var3 = new HashSet();
      } else if (var1.isAssignableFrom(HashSet.class)) {
         var3 = new HashSet();
      } else if (var1.isAssignableFrom(LinkedHashSet.class)) {
         var3 = new LinkedHashSet();
      } else if (var1.isAssignableFrom(TreeSet.class)) {
         var3 = new TreeSet();
      } else if (var1.isAssignableFrom(EnumSet.class)) {
         if (var0 instanceof ParameterizedType) {
            var3 = ((ParameterizedType)var0).getActualTypeArguments()[0];
         } else {
            var3 = Object.class;
         }

         var3 = EnumSet.noneOf((Class)var3);
      } else {
         try {
            var3 = (Set)var1.newInstance();
         } catch (Exception var2) {
            StringBuilder var5 = new StringBuilder();
            var5.append("create instance error, class ");
            var5.append(var1.getName());
            throw new JSONException(var5.toString());
         }
      }

      return (Set)var3;
   }

   public static String decapitalize(String var0) {
      if (var0 != null && var0.length() != 0) {
         if (var0.length() > 1 && Character.isUpperCase(var0.charAt(1)) && Character.isUpperCase(var0.charAt(0))) {
            return var0;
         } else {
            char[] var1 = var0.toCharArray();
            var1[0] = Character.toLowerCase(var1[0]);
            return new String(var1);
         }
      } else {
         return var0;
      }
   }

   public static long fnv1a_64(String var0) {
      long var2 = -3750763034362895579L;

      for (int var1 = 0; var1 < var0.length(); var1++) {
         var2 = (var2 ^ (long)var0.charAt(var1)) * 1099511628211L;
      }

      return var2;
   }

   public static long fnv1a_64_extract(String var0) {
      long var4 = -3750763034362895579L;
      int var1 = 0;

      while (var1 < var0.length()) {
         char var3 = var0.charAt(var1);
         long var6 = var4;
         if (var3 != '_') {
            if (var3 == '-') {
               var6 = var4;
            } else {
               char var2 = var3;
               if (var3 >= 'A') {
                  var2 = var3;
                  if (var3 <= 'Z') {
                     var2 = (char)(var3 + ' ');
                  }
               }

               var6 = (var4 ^ (long)var2) * 1099511628211L;
            }
         }

         var1++;
         var4 = var6;
      }

      return var4;
   }

   public static long fnv1a_64_lower(String var0) {
      long var4 = -3750763034362895579L;

      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var3 = var0.charAt(var1);
         char var2 = var3;
         if (var3 >= 'A') {
            var2 = var3;
            if (var3 <= 'Z') {
               var2 = (char)(var3 + ' ');
            }
         }

         var4 = (var4 ^ (long)var2) * 1099511628211L;
      }

      return var4;
   }

   private static Type getActualType(Type var0, Map<TypeVariable, Type> var1) {
      if (var0 instanceof TypeVariable) {
         return (Type)var1.get(var0);
      } else if (var0 instanceof ParameterizedType) {
         return makeParameterizedType(getRawClass(var0), ((ParameterizedType)var0).getActualTypeArguments(), var1);
      } else {
         return (Type)(var0 instanceof GenericArrayType
            ? new GenericArrayTypeImpl(getActualType(((GenericArrayType)var0).getGenericComponentType(), var1))
            : var0);
      }
   }

   public static <A extends Annotation> A getAnnotation(Class<?> var0, Class<A> var1) {
      Annotation var6 = var0.getAnnotation(var1);
      Type var5 = JSON.getMixInAnnotations(var0);
      Class var12;
      if (var5 instanceof Class) {
         var12 = (Class)var5;
      } else {
         var12 = null;
      }

      byte var3 = 0;
      if (var12 != null) {
         Annotation var7 = var12.getAnnotation(var1);
         Annotation[] var8 = var12.getAnnotations();
         Annotation var13 = var7;
         if (var7 == null) {
            var13 = var7;
            if (var8.length > 0) {
               int var4 = var8.length;
               int var2 = 0;

               for (var13 = var7; var2 < var4; var2++) {
                  var13 = var8[var2].annotationType().getAnnotation(var1);
                  if (var13 != null) {
                     break;
                  }
               }
            }
         }

         if (var13 != null) {
            return (A)var13;
         }
      }

      Annotation[] var14 = var0.getAnnotations();
      Annotation var9 = var6;
      if (var6 == null) {
         var9 = var6;
         if (var14.length > 0) {
            int var11 = var14.length;
            int var10 = var3;

            for (var9 = var6; var10 < var11; var10++) {
               var9 = var14[var10].annotationType().getAnnotation(var1);
               if (var9 != null) {
                  break;
               }
            }
         }
      }

      return (A)var9;
   }

   public static <A extends Annotation> A getAnnotation(Field var0, Class<A> var1) {
      Annotation var5 = var0.getAnnotation(var1);
      Type var3 = JSON.getMixInAnnotations(var0.getDeclaringClass());
      boolean var2 = var3 instanceof Class;
      Object var4 = null;
      Class var10;
      if (var2) {
         var10 = (Class)var3;
      } else {
         var10 = null;
      }

      if (var10 != null) {
         String var6 = var0.getName();

         while (true) {
            var0 = (Field)var4;
            if (var10 == null) {
               break;
            }

            var0 = (Field)var4;
            if (var10 == Object.class) {
               break;
            }

            try {
               var0 = var10.getDeclaredField(var6);
               break;
            } catch (NoSuchFieldException var7) {
               var10 = var10.getSuperclass();
            }
         }

         if (var0 == null) {
            return (A)var5;
         }

         Annotation var9 = var0.getAnnotation(var1);
         if (var9 != null) {
            return (A)var9;
         }
      }

      return (A)var5;
   }

   public static <A extends Annotation> A getAnnotation(Method var0, Class<A> var1) {
      Annotation var5 = var0.getAnnotation(var1);
      Type var3 = JSON.getMixInAnnotations(var0.getDeclaringClass());
      boolean var2 = var3 instanceof Class;
      Object var4 = null;
      Class var11;
      if (var2) {
         var11 = (Class)var3;
      } else {
         var11 = null;
      }

      if (var11 != null) {
         String var6 = var0.getName();
         Class[] var7 = var0.getParameterTypes();

         while (true) {
            var0 = (Method)var4;
            if (var11 == null) {
               break;
            }

            var0 = (Method)var4;
            if (var11 == Object.class) {
               break;
            }

            try {
               var0 = var11.getDeclaredMethod(var6, var7);
               break;
            } catch (NoSuchMethodException var8) {
               var11 = var11.getSuperclass();
            }
         }

         if (var0 == null) {
            return (A)var5;
         }

         Annotation var10 = var0.getAnnotation(var1);
         if (var10 != null) {
            return (A)var10;
         }
      }

      return (A)var5;
   }

   public static Class<?> getClass(Type var0) {
      if (var0.getClass() == Class.class) {
         return (Class<?>)var0;
      } else if (var0 instanceof ParameterizedType) {
         return getClass(((ParameterizedType)var0).getRawType());
      } else if (var0 instanceof TypeVariable) {
         var0 = ((TypeVariable)var0).getBounds()[0];
         return var0 instanceof Class ? (Class)var0 : getClass(var0);
      } else {
         if (var0 instanceof WildcardType) {
            Type[] var1 = ((WildcardType)var0).getUpperBounds();
            if (var1.length == 1) {
               return getClass(var1[0]);
            }
         }

         return Object.class;
      }
   }

   public static Class<?> getClassFromMapping(String var0) {
      return mappings.get(var0);
   }

   public static Class<?> getCollectionItemClass(Type var0) {
      if (var0 instanceof ParameterizedType) {
         Type var1 = ((ParameterizedType)var0).getActualTypeArguments()[0];
         var0 = var1;
         if (var1 instanceof WildcardType) {
            Type[] var2 = ((WildcardType)var1).getUpperBounds();
            var0 = var1;
            if (var2.length == 1) {
               var0 = var2[0];
            }
         }

         if (var0 instanceof Class) {
            Class var4 = (Class)var0;
            if (Modifier.isPublic(var4.getModifiers())) {
               return var4;
            } else {
               throw new JSONException("can not create ASMParser");
            }
         } else {
            throw new JSONException("can not create ASMParser");
         }
      } else {
         return Object.class;
      }
   }

   private static Type getCollectionItemType(Class<?> var0) {
      Object var1;
      if (var0.getName().startsWith("java.")) {
         var1 = Object.class;
      } else {
         var1 = getCollectionItemType(getCollectionSuperType(var0));
      }

      return (Type)var1;
   }

   private static Type getCollectionItemType(ParameterizedType var0) {
      Type var1 = var0.getRawType();
      Type[] var3 = var0.getActualTypeArguments();
      if (var1 == Collection.class) {
         return getWildcardTypeUpperBounds(var3[0]);
      } else {
         Class var6 = (Class)var1;
         Map var4 = createActualTypeMap(var6.getTypeParameters(), var3);
         Type var2 = getCollectionSuperType(var6);
         if (var2 instanceof ParameterizedType) {
            Class var7 = getRawClass(var2);
            Type[] var8 = ((ParameterizedType)var2).getActualTypeArguments();
            Type var5;
            if (var8.length > 0) {
               var5 = getCollectionItemType(makeParameterizedType(var7, var8, var4));
            } else {
               var5 = getCollectionItemType(var7);
            }

            return var5;
         } else {
            return getCollectionItemType((Class<?>)var2);
         }
      }
   }

   public static Type getCollectionItemType(Type var0) {
      if (var0 instanceof ParameterizedType) {
         return getCollectionItemType((ParameterizedType)var0);
      } else {
         return (Type)(var0 instanceof Class ? getCollectionItemType((Class<?>)var0) : Object.class);
      }
   }

   private static Type getCollectionSuperType(Class<?> var0) {
      Type[] var5 = var0.getGenericInterfaces();
      int var2 = var5.length;
      Type var3 = null;

      for (int var1 = 0; var1 < var2; var1++) {
         Type var4 = var5[var1];
         Class var6 = getRawClass(var4);
         if (var6 == Collection.class) {
            return var4;
         }

         if (Collection.class.isAssignableFrom(var6)) {
            var3 = var4;
         }
      }

      Type var7 = var3;
      if (var3 == null) {
         var7 = var0.getGenericSuperclass();
      }

      return var7;
   }

   public static Field getField(Class<?> var0, String var1, Field[] var2) {
      for (Field var6 : var2) {
         String var7 = var6.getName();
         if (var1.equals(var7)) {
            return var6;
         }

         if (var1.length() > 2) {
            char var5 = var1.charAt(0);
            if (var5 >= 'a' && var5 <= 'z') {
               var5 = var1.charAt(1);
               if (var5 >= 'A' && var5 <= 'Z' && var1.equalsIgnoreCase(var7)) {
                  return var6;
               }
            }
         }
      }

      var0 = var0.getSuperclass();
      return var0 != null && var0 != Object.class ? getField(var0, var1, var0.getDeclaredFields()) : null;
   }

   private static List<FieldInfo> getFieldInfos(Class<?> var0, boolean var1, Map<String, FieldInfo> var2) {
      ArrayList var5 = new ArrayList();
      JSONType var8 = getAnnotation(var0, JSONType.class);
      String[] var9;
      if (var8 != null) {
         var9 = var8.orders();
      } else {
         var9 = null;
      }

      if (var9 != null && var9.length > 0) {
         LinkedHashMap var6 = new LinkedHashMap(var2.size());

         for (FieldInfo var7 : var2.values()) {
            var6.put(var7.name, var7);
         }

         for (String var11 : var9) {
            FieldInfo var12 = (FieldInfo)var6.get(var11);
            if (var12 != null) {
               var5.add(var12);
               var6.remove(var11);
            }
         }

         var5.addAll(var6.values());
      } else {
         var5.addAll(var2.values());
         if (var1) {
            Collections.sort(var5);
         }
      }

      return var5;
   }

   public static Type getGenericParamType(Type var0) {
      if (var0 instanceof ParameterizedType) {
         return var0;
      } else {
         Type var1 = var0;
         if (var0 instanceof Class) {
            var1 = getGenericParamType(((Class)var0).getGenericSuperclass());
         }

         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] getKoltinConstructorParameters(Class var0) {
      if (kotlin_kclass_constructor == null && !kotlin_class_klass_error) {
         try {
            kotlin_kclass_constructor = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
         } finally {
            ;
         }
      }

      if (kotlin_kclass_constructor == null) {
         return null;
      } else {
         if (kotlin_kclass_getConstructors == null && !kotlin_class_klass_error) {
            try {
               kotlin_kclass_getConstructors = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors");
            } finally {
               ;
            }
         }

         if (kotlin_kfunction_getParameters == null && !kotlin_class_klass_error) {
            try {
               kotlin_kfunction_getParameters = Class.forName("kotlin.reflect.KFunction").getMethod("getParameters");
            } finally {
               ;
            }
         }

         if (kotlin_kparameter_getName == null && !kotlin_class_klass_error) {
            try {
               kotlin_kparameter_getName = Class.forName("kotlin.reflect.KParameter").getMethod("getName");
            } finally {
               ;
            }
         }

         if (kotlin_error) {
            return null;
         } else {
            Throwable var10000;
            label785: {
               Iterator var3;
               try {
                  Object var115 = kotlin_kclass_constructor.newInstance(var0);
                  var3 = ((Iterable)kotlin_kclass_getConstructors.invoke(var115)).iterator();
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var10001 = false;
                  break label785;
               }

               Object var116 = null;

               while (true) {
                  Object var2;
                  List var4;
                  try {
                     if (!var3.hasNext()) {
                        break;
                     }

                     var2 = var3.next();
                     var4 = (List)kotlin_kfunction_getParameters.invoke(var2);
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var121 = false;
                     break label785;
                  }

                  label765: {
                     if (var116 != null) {
                        try {
                           if (var4.size() == 0) {
                              break label765;
                           }
                        } catch (Throwable var113) {
                           var10000 = var113;
                           boolean var122 = false;
                           break label785;
                        }
                     }

                     var116 = var2;
                  }

                  try {
                     var3.hasNext();
                  } catch (Throwable var111) {
                     var10000 = var111;
                     boolean var123 = false;
                     break label785;
                  }
               }

               if (var116 == null) {
                  return null;
               }

               String[] var119;
               try {
                  var120 = (List)kotlin_kfunction_getParameters.invoke(var116);
                  var119 = new String[var120.size()];
               } catch (Throwable var110) {
                  var10000 = var110;
                  boolean var124 = false;
                  break label785;
               }

               int var1 = 0;

               while (true) {
                  try {
                     if (var1 >= var120.size()) {
                        return var119;
                     }

                     var116 = var120.get(var1);
                     var119[var1] = (String)kotlin_kparameter_getName.invoke(var116);
                  } catch (Throwable var109) {
                     var10000 = var109;
                     boolean var125 = false;
                     break;
                  }

                  var1++;
               }
            }

            Throwable var117 = var10000;
            var117.printStackTrace();
            kotlin_error = true;
            return null;
         }
      }
   }

   public static Constructor getKotlinConstructor(Constructor[] var0) {
      return getKotlinConstructor(var0, null);
   }

   public static Constructor getKotlinConstructor(Constructor[] var0, String[] var1) {
      int var3 = var0.length;
      Constructor var4 = null;

      for (int var2 = 0; var2 < var3; var2++) {
         Constructor var5 = var0[var2];
         Class[] var6 = var5.getParameterTypes();
         if ((var1 == null || var6.length == var1.length)
            && (var6.length <= 0 || !var6[var6.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker"))
            && (var4 == null || var4.getParameterTypes().length < var6.length)) {
            var4 = var5;
         }
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Annotation[][] getParameterAnnotations(Constructor var0) {
      Annotation[][] var8 = var0.getParameterAnnotations();
      Type var5 = JSON.getMixInAnnotations(var0.getDeclaringClass());
      boolean var4 = var5 instanceof Class;
      Object var7 = null;
      Class var19;
      if (var4) {
         var19 = (Class)var5;
      } else {
         var19 = null;
      }

      if (var19 != null) {
         Class[] var10 = var0.getParameterTypes();
         ArrayList var9 = new ArrayList(2);

         for (Class var15 = var19.getEnclosingClass(); var15 != null; var15 = var15.getEnclosingClass()) {
            var9.add(var15);
         }

         int var1 = var9.size();
         Class var16 = var19;

         Constructor var6;
         while (true) {
            var6 = (Constructor)var7;
            if (var16 == null) {
               break;
            }

            var6 = (Constructor)var7;
            if (var16 == Object.class) {
               break;
            }

            label70: {
               label69:
               if (var1 != 0) {
                  try {
                     var20 = new Class[var10.length + var1];
                     System.arraycopy(var10, 0, var20, var1, var10.length);
                  } catch (NoSuchMethodException var13) {
                     boolean var10001 = false;
                     break label69;
                  }

                  for (int var2 = var1; var2 > 0; var2--) {
                     int var3 = var2 - 1;

                     try {
                        var20[var3] = (Class)var9.get(var3);
                     } catch (NoSuchMethodException var12) {
                        boolean var23 = false;
                        break label69;
                     }
                  }

                  try {
                     var6 = var19.getDeclaredConstructor(var20);
                  } catch (NoSuchMethodException var11) {
                     boolean var24 = false;
                     break label69;
                  }

                  var0 = var6;
                  break label70;
               } else {
                  label68: {
                     try {
                        var6 = var19.getDeclaredConstructor(var10);
                     } catch (NoSuchMethodException var14) {
                        boolean var25 = false;
                        break label68;
                     }

                     var0 = var6;
                     break label70;
                  }
               }

               var1--;
               var16 = var16.getSuperclass();
               continue;
            }

            var6 = var0;
            break;
         }

         if (var6 == null) {
            return var8;
         }

         Annotation[][] var18 = var6.getParameterAnnotations();
         if (var18 != null) {
            return var18;
         }
      }

      return var8;
   }

   public static Annotation[][] getParameterAnnotations(Method var0) {
      Annotation[][] var4 = var0.getParameterAnnotations();
      Type var2 = JSON.getMixInAnnotations(var0.getDeclaringClass());
      boolean var1 = var2 instanceof Class;
      Object var3 = null;
      Class var10;
      if (var1) {
         var10 = (Class)var2;
      } else {
         var10 = null;
      }

      if (var10 != null) {
         String var5 = var0.getName();
         Class[] var6 = var0.getParameterTypes();

         while (true) {
            var0 = (Method)var3;
            if (var10 == null) {
               break;
            }

            var0 = (Method)var3;
            if (var10 == Object.class) {
               break;
            }

            try {
               var0 = var10.getDeclaredMethod(var5, var6);
               break;
            } catch (NoSuchMethodException var7) {
               var10 = var10.getSuperclass();
            }
         }

         if (var0 == null) {
            return var4;
         }

         Annotation[][] var9 = var0.getParameterAnnotations();
         if (var9 != null) {
            return var9;
         }
      }

      return var4;
   }

   public static int getParserFeatures(Class<?> var0) {
      JSONType var1 = getAnnotation(var0, JSONType.class);
      return var1 == null ? 0 : Feature.of(var1.parseFeatures());
   }

   private static String getPropertyNameByCompatibleFieldName(Map<String, Field> var0, String var1, String var2, int var3) {
      String var4 = var2;
      if (compatibleWithFieldName) {
         var4 = var2;
         if (!var0.containsKey(var2)) {
            var1 = var1.substring(var3);
            var4 = var2;
            if (var0.containsKey(var1)) {
               var4 = var1;
            }
         }
      }

      return var4;
   }

   public static String getPropertyNameByMethodName(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(Character.toLowerCase(var0.charAt(3)));
      var1.append(var0.substring(4));
      return var1.toString();
   }

   public static Class<?> getRawClass(Type var0) {
      if (var0 instanceof Class) {
         return (Class<?>)var0;
      } else if (var0 instanceof ParameterizedType) {
         return getRawClass(((ParameterizedType)var0).getRawType());
      } else if (var0 instanceof WildcardType) {
         Type[] var1 = ((WildcardType)var0).getUpperBounds();
         if (var1.length == 1) {
            return getRawClass(var1[0]);
         } else {
            throw new JSONException("TODO");
         }
      } else {
         throw new JSONException("TODO");
      }
   }

   public static int getSerializeFeatures(Class<?> var0) {
      JSONType var1 = getAnnotation(var0, JSONType.class);
      return var1 == null ? 0 : SerializerFeature.of(var1.serialzeFeatures());
   }

   public static JSONField getSuperMethodAnnotation(Class<?> var0, Method var1) {
      Class[] var8 = var0.getInterfaces();
      if (var8.length > 0) {
         Class[] var7 = var1.getParameterTypes();
         int var5 = var8.length;

         for (int var2 = 0; var2 < var5; var2++) {
            for (Method var11 : var8[var2].getMethods()) {
               Class[] var10 = var11.getParameterTypes();
               if (var10.length == var7.length && var11.getName().equals(var1.getName())) {
                  int var4 = 0;

                  while (true) {
                     if (var4 >= var7.length) {
                        var16 = true;
                        break;
                     }

                     if (!var10[var4].equals(var7[var4])) {
                        var16 = false;
                        break;
                     }

                     var4++;
                  }

                  if (var16) {
                     JSONField var23 = getAnnotation(var11, JSONField.class);
                     if (var23 != null) {
                        return var23;
                     }
                  }
               }
            }
         }
      }

      Class var18 = var0.getSuperclass();
      if (var18 == null) {
         return null;
      } else {
         if (Modifier.isAbstract(var18.getModifiers())) {
            Class[] var12 = var1.getParameterTypes();

            for (Method var20 : var18.getMethods()) {
               Class[] var22 = var20.getParameterTypes();
               if (var22.length == var12.length && var20.getName().equals(var1.getName())) {
                  int var14 = 0;

                  while (true) {
                     if (var14 >= var12.length) {
                        var15 = true;
                        break;
                     }

                     if (!var22[var14].equals(var12[var14])) {
                        var15 = false;
                        break;
                     }

                     var14++;
                  }

                  if (var15) {
                     JSONField var21 = getAnnotation(var20, JSONField.class);
                     if (var21 != null) {
                        return var21;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private static Type getWildcardTypeUpperBounds(Type var0) {
      Object var1 = var0;
      if (var0 instanceof WildcardType) {
         Type[] var2 = ((WildcardType)var0).getUpperBounds();
         if (var2.length > 0) {
            var1 = var2[0];
         } else {
            var1 = Object.class;
         }
      }

      return (Type)var1;
   }

   public static Annotation getXmlAccessorType(Class var0) {
      if (class_XmlAccessorType == null && !classXmlAccessorType_error) {
         try {
            class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
         } finally {
            ;
         }
      }

      return class_XmlAccessorType == null ? null : getAnnotation(var0, class_XmlAccessorType);
   }

   public static int intValue(BigDecimal var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1 = var0.scale();
         return var1 >= -100 && var1 <= 100 ? var0.intValue() : var0.intValueExact();
      }
   }

   public static boolean isAnnotationPresentManyToMany(Method var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         if (class_ManyToMany == null && !class_ManyToMany_error) {
            try {
               class_ManyToMany = (Class<? extends Annotation>)Class.forName("javax.persistence.ManyToMany");
            } finally {
               ;
            }
         }

         boolean var1 = var2;
         if (class_ManyToMany != null) {
            if (!var0.isAnnotationPresent(class_OneToMany) && !var0.isAnnotationPresent(class_ManyToMany)) {
               return var2;
            }

            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isAnnotationPresentOneToMany(Method var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         if (class_OneToMany == null && !class_OneToMany_error) {
            try {
               class_OneToMany = (Class<? extends Annotation>)Class.forName("javax.persistence.OneToMany");
            } finally {
               ;
            }
         }

         Class var3 = class_OneToMany;
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var0.isAnnotationPresent(var3)) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public static boolean isClob(Class var0) {
      Boolean var2 = ModuleUtil.callWhenHasJavaSql(isClobFunction, var0);
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isGenericParamType(Type var0) {
      boolean var2 = var0 instanceof ParameterizedType;
      boolean var1 = true;
      if (var2) {
         return true;
      } else if (!(var0 instanceof Class)) {
         return false;
      } else {
         var0 = ((Class)var0).getGenericSuperclass();
         if (var0 == Object.class || !isGenericParamType(var0)) {
            var1 = false;
         }

         return var1;
      }
   }

   public static boolean isHibernateInitialized(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         if (method_HibernateIsInitialized == null && !method_HibernateIsInitialized_error) {
            try {
               method_HibernateIsInitialized = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", Object.class);
            } finally {
               ;
            }
         }

         Method var2 = method_HibernateIsInitialized;
         if (var2 != null) {
            try {
               return (Boolean)var2.invoke(null, var0);
            } finally {
               return true;
            }
         } else {
            return true;
         }
      }
   }

   private static boolean isJSONTypeIgnore(Class<?> var0, String var1) {
      JSONType var4 = getAnnotation(var0, JSONType.class);
      if (var4 != null) {
         String[] var5 = var4.includes();
         if (var5.length > 0) {
            int var7 = var5.length;

            for (int var6 = 0; var6 < var7; var6++) {
               if (var1.equals(var5[var6])) {
                  return false;
               }
            }

            return true;
         }

         String[] var8 = var4.ignores();
         int var3 = var8.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var1.equals(var8[var2])) {
               return true;
            }
         }
      }

      return var0.getSuperclass() != Object.class && var0.getSuperclass() != null ? isJSONTypeIgnore(var0.getSuperclass(), var1) : false;
   }

   public static boolean isJacksonCreator(Method var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         if (class_JacksonCreator == null && !class_JacksonCreator_error) {
            try {
               class_JacksonCreator = (Class<? extends Annotation>)Class.forName("com.fasterxml.jackson.annotation.JsonCreator");
            } finally {
               ;
            }
         }

         Class var3 = class_JacksonCreator;
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var0.isAnnotationPresent(var3)) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public static boolean isKotlin(Class var0) {
      Class var2 = kotlin_metadata;
      boolean var1 = true;
      if (var2 == null && !kotlin_metadata_error) {
         try {
            kotlin_metadata = Class.forName("kotlin.Metadata");
         } finally {
            ;
         }
      }

      if (kotlin_metadata == null || !var0.isAnnotationPresent(kotlin_metadata)) {
         var1 = false;
      }

      return var1;
   }

   private static boolean isKotlinIgnore(Class var0, String var1) {
      Map var3 = kotlinIgnores;
      boolean var2 = true;
      if (var3 == null && !kotlinIgnores_error) {
         try {
            HashMap var7 = new HashMap();
            var7.put(Class.forName("kotlin.ranges.CharRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.IntRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.LongRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.ClosedFloatRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.ClosedDoubleRange"), new String[]{"getEndInclusive", "isEmpty"});
            kotlinIgnores = var7;
         } finally {
            ;
         }
      }

      if (kotlinIgnores == null) {
         return false;
      } else {
         String[] var6 = kotlinIgnores.get(var0);
         if (var6 == null || Arrays.binarySearch(var6, var1) < 0) {
            var2 = false;
         }

         return var2;
      }
   }

   public static boolean isNumber(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if (var2 != '+' && var2 != '-') {
            if (var2 < '0' || var2 > '9') {
               return false;
            }
         } else if (var1 != 0) {
            return false;
         }
      }

      return true;
   }

   public static boolean isPath(Class<?> var0) {
      if (pathClass == null && !pathClass_error) {
         try {
            pathClass = Class.forName("java.nio.file.Path");
         } finally {
            ;
         }
      }

      Class var1 = pathClass;
      return var1 != null ? var1.isAssignableFrom(var0) : false;
   }

   public static boolean isProxy(Class<?> var0) {
      Class[] var3 = var0.getInterfaces();
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         String var4 = var3[var1].getName();
         if (isProxyClassNames.contains(var4)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isTransient(Method var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         if (!transientClassInited) {
            try {
               transientClass = (Class<? extends Annotation>)Class.forName("java.beans.Transient");
            } catch (Exception var6) {
            } finally {
               transientClassInited = true;
            }
         }

         Class var3 = transientClass;
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (getAnnotation(var0, var3) != null) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public static boolean isXmlField(Class var0) {
      Class var2 = class_XmlAccessorType;
      boolean var1 = true;
      if (var2 == null && !classXmlAccessorType_error) {
         try {
            class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
         } finally {
            ;
         }
      }

      if (class_XmlAccessorType == null) {
         return false;
      } else {
         Annotation var24 = getAnnotation(var0, class_XmlAccessorType);
         if (var24 == null) {
            return false;
         } else {
            if (method_XmlAccessorType_value == null && !classXmlAccessorType_error) {
               try {
                  method_XmlAccessorType_value = class_XmlAccessorType.getMethod("value");
               } finally {
                  ;
               }
            }

            if (method_XmlAccessorType_value == null) {
               return false;
            } else {
               Object var23;
               if (!classXmlAccessorType_error) {
                  try {
                     var23 = method_XmlAccessorType_value.invoke(var24);
                  } finally {
                     ;
                  }
               } else {
                  var23 = null;
               }

               if (var23 == null) {
                  return false;
               } else {
                  if (class_XmlAccessType == null && !classXmlAccessorType_error) {
                     try {
                        class_XmlAccessType = Class.forName("javax.xml.bind.annotation.XmlAccessType");
                        field_XmlAccessType_FIELD = class_XmlAccessType.getField("FIELD");
                        field_XmlAccessType_FIELD_VALUE = field_XmlAccessType_FIELD.get(null);
                     } finally {
                        ;
                     }
                  }

                  if (var23 != field_XmlAccessType_FIELD_VALUE) {
                     var1 = false;
                  }

                  return var1;
               }
            }
         }
      }
   }

   public static Class<?> loadClass(String var0) {
      return loadClass(var0, null);
   }

   public static Class<?> loadClass(String var0, ClassLoader var1) {
      return loadClass(var0, var1, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Class<?> loadClass(String var0, ClassLoader var1, boolean var2) {
      if (var0 != null && var0.length() != 0) {
         if (var0.length() <= 198) {
            Class var4 = mappings.get(var0);
            if (var4 != null) {
               return var4;
            } else if (var0.charAt(0) == '[') {
               return Array.newInstance(loadClass(var0.substring(1), var1), 0).getClass();
            } else if (var0.startsWith("L") && var0.endsWith(";")) {
               return loadClass(var0.substring(1, var0.length() - 1), var1);
            } else {
               Class var3 = var4;
               if (var1 != null) {
                  var3 = var4;

                  Throwable var10000;
                  label577: {
                     try {
                        var4 = var1.loadClass(var0);
                     } catch (Throwable var61) {
                        var10000 = var61;
                        boolean var10001 = false;
                        break label577;
                     }

                     if (var2) {
                        var3 = var4;

                        try {
                           mappings.put(var0, var4);
                        } catch (Throwable var60) {
                           var10000 = var60;
                           boolean var67 = false;
                           break label577;
                        }
                     }

                     return var4;
                  }

                  Throwable var65 = var10000;
                  var65.printStackTrace();
               }

               label578: {
                  label550: {
                     label579: {
                        ClassLoader var5;
                        try {
                           var5 = Thread.currentThread().getContextClassLoader();
                        } catch (Throwable var59) {
                           boolean var68 = false;
                           break label579;
                        }

                        var4 = var3;
                        if (var5 == null) {
                           break label578;
                        }

                        var4 = var3;
                        if (var5 == var1) {
                           break label578;
                        }

                        label545:
                        try {
                           var4 = var5.loadClass(var0);
                           break label550;
                        } catch (Throwable var58) {
                           boolean var69 = false;
                           break label545;
                        }
                     }

                     var4 = var3;
                     break label578;
                  }

                  if (var2) {
                     try {
                        mappings.put(var0, var4);
                     } finally {
                        break label578;
                     }
                  }

                  return var4;
               }

               try {
                  var63 = Class.forName(var0);
               } catch (Throwable var56) {
                  boolean var70 = false;
                  return var4;
               }

               var4 = var63;
               if (var2) {
                  try {
                     mappings.put(var0, var63);
                  } catch (Throwable var55) {
                     boolean var71 = false;
                     return var63;
                  }

                  var4 = var63;
               }

               return var4;
            }
         } else {
            StringBuilder var62 = new StringBuilder();
            var62.append("illegal className : ");
            var62.append(var0);
            throw new JSONException(var62.toString());
         }
      } else {
         return null;
      }
   }

   public static long longExtractValue(Number var0) {
      return var0 instanceof BigDecimal ? ((BigDecimal)var0).longValueExact() : var0.longValue();
   }

   public static long longValue(BigDecimal var0) {
      if (var0 == null) {
         return 0L;
      } else {
         int var1 = var0.scale();
         return var1 >= -100 && var1 <= 100 ? var0.longValue() : var0.longValueExact();
      }
   }

   private static ParameterizedType makeParameterizedType(Class<?> var0, Type[] var1, Map<TypeVariable, Type> var2) {
      int var4 = var1.length;
      Type[] var5 = new Type[var4];

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3] = getActualType(var1[var3], var2);
      }

      return new ParameterizedTypeImpl(var5, null, var0);
   }

   static int num(char var0, char var1) {
      return var0 >= 48 && var0 <= 57 && var1 >= 48 && var1 <= 57 ? (var0 - 48) * 10 + (var1 - 48) : -1;
   }

   static int num(char var0, char var1, char var2, char var3) {
      return var0 >= 48 && var0 <= 57 && var1 >= 48 && var1 <= 57 && var2 >= 48 && var2 <= 57 && var3 >= 48 && var3 <= 57
         ? (var0 - 48) * 1000 + (var1 - 48) * 100 + (var2 - 48) * 10 + (var3 - 48)
         : -1;
   }

   static int num(char var0, char var1, char var2, char var3, char var4, char var5, char var6, char var7, char var8) {
      return var0 >= 48
            && var0 <= 57
            && var1 >= 48
            && var1 <= 57
            && var2 >= 48
            && var2 <= 57
            && var3 >= 48
            && var3 <= 57
            && var4 >= 48
            && var4 <= 57
            && var5 >= 48
            && var5 <= 57
            && var6 >= 48
            && var6 <= 57
            && var7 >= 48
            && var7 <= 57
            && var8 >= 48
            && var8 <= 57
         ? (var0 - 48) * 100000000
            + (var1 - 48) * 10000000
            + (var2 - 48) * 1000000
            + (var3 - 48) * 100000
            + (var4 - 48) * 10000
            + (var5 - 48) * 1000
            + (var6 - 48) * 100
            + (var7 - 48) * 10
            + (var8 - 48)
         : -1;
   }

   public static Object optionalEmpty(Type var0) {
      if (OPTIONAL_ERROR) {
         return null;
      } else {
         Class var3 = getClass(var0);
         if (var3 == null) {
            return null;
         } else {
            String var4 = var3.getName();
            if ("java.util.Optional".equals(var4)) {
               if (OPTIONAL_EMPTY == null) {
                  try {
                     OPTIONAL_EMPTY = Class.forName(var4).getMethod("empty").invoke(null);
                  } finally {
                     ;
                  }
               }

               return OPTIONAL_EMPTY;
            } else {
               return null;
            }
         }
      }
   }

   public static double parseDouble(String var0) {
      int var8 = var0.length();
      if (var8 > 10) {
         return Double.parseDouble(var0);
      } else {
         long var10 = 0L;
         int var6 = 0;
         boolean var7 = false;

         int var5;
         for (var5 = 0; var6 < var8; var6++) {
            char var9 = var0.charAt(var6);
            if (var9 == '-' && var6 == 0) {
               var7 = true;
            } else if (var9 == '.') {
               if (var5 != 0) {
                  return Double.parseDouble(var0);
               }

               var5 = var8 - var6 - 1;
            } else {
               if (var9 < '0' || var9 > '9') {
                  return Double.parseDouble(var0);
               }

               var10 = var10 * 10L + (long)(var9 - '0');
            }
         }

         long var12 = var10;
         if (var7) {
            var12 = -var10;
         }

         double var1;
         double var3;
         switch (var5) {
            case 0:
               return (double)var12;
            case 1:
               var1 = (double)var12;
               var3 = 10.0;
               break;
            case 2:
               var1 = (double)var12;
               var3 = 100.0;
               break;
            case 3:
               var1 = (double)var12;
               var3 = 1000.0;
               break;
            case 4:
               var1 = (double)var12;
               var3 = 10000.0;
               break;
            case 5:
               var1 = (double)var12;
               var3 = 100000.0;
               break;
            case 6:
               var1 = (double)var12;
               var3 = 1000000.0;
               break;
            case 7:
               var1 = (double)var12;
               var3 = 1.0E7;
               break;
            case 8:
               var1 = (double)var12;
               var3 = 1.0E8;
               break;
            case 9:
               var1 = (double)var12;
               var3 = 1.0E9;
               break;
            default:
               return Double.parseDouble(var0);
         }

         return var1 / var3;
      }
   }

   public static float parseFloat(String var0) {
      int var6 = var0.length();
      if (var6 >= 10) {
         return Float.parseFloat(var0);
      } else {
         long var8 = 0L;
         int var4 = 0;
         boolean var5 = false;

         int var3;
         for (var3 = 0; var4 < var6; var4++) {
            char var7 = var0.charAt(var4);
            if (var7 == '-' && var4 == 0) {
               var5 = true;
            } else if (var7 == '.') {
               if (var3 != 0) {
                  return Float.parseFloat(var0);
               }

               var3 = var6 - var4 - 1;
            } else {
               if (var7 < '0' || var7 > '9') {
                  return Float.parseFloat(var0);
               }

               var8 = var8 * 10L + (long)(var7 - '0');
            }
         }

         long var10 = var8;
         if (var5) {
            var10 = -var8;
         }

         float var1;
         float var2;
         switch (var3) {
            case 0:
               return (float)var10;
            case 1:
               var2 = (float)var10;
               var1 = 10.0F;
               break;
            case 2:
               var2 = (float)var10;
               var1 = 100.0F;
               break;
            case 3:
               var2 = (float)var10;
               var1 = 1000.0F;
               break;
            case 4:
               var2 = (float)var10;
               var1 = 10000.0F;
               break;
            case 5:
               var2 = (float)var10;
               var1 = 100000.0F;
               break;
            case 6:
               var2 = (float)var10;
               var1 = 1000000.0F;
               break;
            case 7:
               var2 = (float)var10;
               var1 = 1.0E7F;
               break;
            case 8:
               var2 = (float)var10;
               var1 = 1.0E8F;
               break;
            case 9:
               var2 = (float)var10;
               var1 = 1.0E9F;
               break;
            default:
               return Float.parseFloat(var0);
         }

         return var2 / var1;
      }
   }

   static void setAccessible(AccessibleObject var0) {
      if (setAccessibleEnable) {
         if (!var0.isAccessible()) {
            try {
               var0.setAccessible(true);
            } catch (AccessControlException var1) {
               setAccessibleEnable = false;
            }
         }
      }
   }

   public static short shortValue(BigDecimal var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1 = var0.scale();
         return var1 >= -100 && var1 <= 100 ? var0.shortValue() : var0.shortValueExact();
      }
   }

   public static Locale toLocale(String var0) {
      String[] var1 = var0.split("_");
      if (var1.length == 1) {
         return new Locale(var1[0]);
      } else {
         return var1.length == 2 ? new Locale(var1[0], var1[1]) : new Locale(var1[0], var1[1], var1[2]);
      }
   }

   public static Type unwrapOptional(Type var0) {
      if (!optionalClassInited) {
         try {
            optionalClass = Class.forName("java.util.Optional");
         } catch (Exception var5) {
         } finally {
            optionalClassInited = true;
         }
      }

      Type var1 = var0;
      if (var0 instanceof ParameterizedType) {
         ParameterizedType var2 = (ParameterizedType)var0;
         var1 = var0;
         if (var2.getRawType() == optionalClass) {
            var1 = var2.getActualTypeArguments()[0];
         }
      }

      return var1;
   }

   public static class MethodInheritanceComparator implements Comparator<Method> {
      public int compare(Method var1, Method var2) {
         int var3 = var1.getName().compareTo(var2.getName());
         if (var3 != 0) {
            return var3;
         } else {
            Class var4 = var1.getReturnType();
            Class var5 = var2.getReturnType();
            if (var4.equals(var5)) {
               return 0;
            } else if (var4.isAssignableFrom(var5)) {
               return -1;
            } else {
               return var5.isAssignableFrom(var4) ? 1 : 0;
            }
         }
      }
   }
}
