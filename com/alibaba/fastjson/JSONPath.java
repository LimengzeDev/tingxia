package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.JavaBeanSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

public class JSONPath implements JSONAware {
   static final long LENGTH = -1580386065683472715L;
   static final long SIZE = 5614464919154503228L;
   private static ConcurrentMap<String, JSONPath> pathCache = new ConcurrentHashMap<>(128, 0.75F, 1);
   private boolean hasRefSegment;
   private boolean ignoreNullValue;
   private ParserConfig parserConfig;
   private final String path;
   private JSONPath.Segment[] segments;
   private SerializeConfig serializeConfig;

   public JSONPath(String var1) {
      this(var1, SerializeConfig.getGlobalInstance(), ParserConfig.getGlobalInstance(), true);
   }

   public JSONPath(String var1, SerializeConfig var2, ParserConfig var3, boolean var4) {
      if (var1 != null && var1.length() != 0) {
         this.path = var1;
         this.serializeConfig = var2;
         this.parserConfig = var3;
         this.ignoreNullValue = var4;
      } else {
         throw new JSONPathException("json-path can not be null or empty");
      }
   }

   public JSONPath(String var1, boolean var2) {
      this(var1, SerializeConfig.getGlobalInstance(), ParserConfig.getGlobalInstance(), var2);
   }

   public static void arrayAdd(Object var0, String var1, Object... var2) {
      compile(var1).arrayAdd(var0, var2);
   }

   static int compare(Object var0, Object var1) {
      if (var0.getClass() == var1.getClass()) {
         return ((Comparable)var0).compareTo(var1);
      } else {
         Class var4 = var0.getClass();
         Class var5 = var1.getClass();
         if (var4 == BigDecimal.class) {
            if (var5 == Integer.class) {
               var1 = new BigDecimal((Integer)var1);
            } else if (var5 == Long.class) {
               var1 = new BigDecimal((Long)var1);
            } else if (var5 == Float.class) {
               var1 = new BigDecimal((double)((Float)var1).floatValue());
            } else {
               if (var5 != Double.class) {
                  return ((Comparable)var0).compareTo(var1);
               }

               var1 = new BigDecimal((Double)var1);
            }
         } else {
            if (var4 == Long.class) {
               if (var5 == Integer.class) {
                  Long var7 = new Long((long)((Integer)var1).intValue());
                  return ((Comparable)var0).compareTo(var7);
               }

               if (var5 == BigDecimal.class) {
                  var0 = new BigDecimal((Long)var0);
               } else if (var5 == Float.class) {
                  var0 = new Float((float)((Long)var0).longValue());
               } else {
                  if (var5 != Double.class) {
                     return ((Comparable)var0).compareTo(var1);
                  }

                  var0 = new Double((double)((Long)var0).longValue());
               }
            } else if (var4 == Integer.class) {
               if (var5 == Long.class) {
                  var0 = new Long((long)((Integer)var0).intValue());
               } else if (var5 == BigDecimal.class) {
                  var0 = new BigDecimal((Integer)var0);
               } else if (var5 == Float.class) {
                  var0 = new Float((float)((Integer)var0).intValue());
               } else {
                  if (var5 != Double.class) {
                     return ((Comparable)var0).compareTo(var1);
                  }

                  var0 = new Double((double)((Integer)var0).intValue());
               }
            } else {
               if (var4 == Double.class) {
                  if (var5 == Integer.class) {
                     Double var10 = new Double((double)((Integer)var1).intValue());
                     return ((Comparable)var0).compareTo(var10);
                  } else {
                     Double var11;
                     if (var5 == Long.class) {
                        var11 = new Double((double)((Long)var1).longValue());
                     } else {
                        if (var5 != Float.class) {
                           return ((Comparable)var0).compareTo(var1);
                        }

                        var11 = new Double((double)((Float)var1).floatValue());
                     }

                     return ((Comparable)var0).compareTo(var11);
                  }
               }

               if (var4 != Float.class) {
                  return ((Comparable)var0).compareTo(var1);
               }

               if (var5 == Integer.class) {
                  Float var9 = new Float((float)((Integer)var1).intValue());
                  return ((Comparable)var0).compareTo(var9);
               }

               if (var5 == Long.class) {
                  Float var8 = new Float((float)((Long)var1).longValue());
                  return ((Comparable)var0).compareTo(var8);
               }

               if (var5 != Double.class) {
                  return ((Comparable)var0).compareTo(var1);
               }

               var0 = new Double((double)((Float)var0).floatValue());
            }

            return ((Comparable)var0).compareTo(var1);
         }

         return ((Comparable)var0).compareTo(var1);
      }
   }

   public static JSONPath compile(String var0) {
      if (var0 != null) {
         JSONPath var2 = pathCache.get(var0);
         JSONPath var1 = var2;
         if (var2 == null) {
            var2 = new JSONPath(var0);
            var1 = var2;
            if (pathCache.size() < 1024) {
               pathCache.putIfAbsent(var0, var2);
               var1 = pathCache.get(var0);
            }
         }

         return var1;
      } else {
         throw new JSONPathException("jsonpath can not be null");
      }
   }

   public static JSONPath compile(String var0, boolean var1) {
      if (var0 != null) {
         JSONPath var3 = pathCache.get(var0);
         JSONPath var2 = var3;
         if (var3 == null) {
            var3 = new JSONPath(var0, var1);
            var2 = var3;
            if (pathCache.size() < 1024) {
               pathCache.putIfAbsent(var0, var3);
               var2 = pathCache.get(var0);
            }
         }

         return var2;
      } else {
         throw new JSONPathException("jsonpath can not be null");
      }
   }

   public static boolean contains(Object var0, String var1) {
      return var0 == null ? false : compile(var1).contains(var0);
   }

   public static boolean containsValue(Object var0, String var1, Object var2) {
      return compile(var1).containsValue(var0, var2);
   }

   static boolean eq(Object var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var0 != null && var1 != null) {
         if (var0.getClass() == var1.getClass()) {
            return var0.equals(var1);
         } else if (!(var0 instanceof Number)) {
            return var0.equals(var1);
         } else {
            return var1 instanceof Number ? eqNotNull((Number)var0, (Number)var1) : false;
         }
      } else {
         return false;
      }
   }

   static boolean eqNotNull(Number var0, Number var1) {
      Class var9 = var0.getClass();
      boolean var4 = isInt(var9);
      Class var8 = var1.getClass();
      boolean var5 = isInt(var8);
      if (var0 instanceof BigDecimal) {
         BigDecimal var7 = (BigDecimal)var0;
         if (var5) {
            return var7.equals(BigDecimal.valueOf(TypeUtils.longExtractValue(var1)));
         }
      }

      boolean var2 = true;
      boolean var3 = true;
      if (var4) {
         if (var5) {
            if (var0.longValue() == var1.longValue()) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         }

         if (var1 instanceof BigInteger) {
            BigInteger var10 = (BigInteger)var0;
            return BigInteger.valueOf(var0.longValue()).equals(var10);
         }
      }

      if (var5 && var0 instanceof BigInteger) {
         return ((BigInteger)var0).equals(BigInteger.valueOf(TypeUtils.longExtractValue(var1)));
      } else {
         boolean var6 = isDouble(var9);
         var3 = isDouble(var8);
         if (var6 && var3 || var6 && var5 || var3 && var4) {
            if (var0.doubleValue() != var1.doubleValue()) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }
   }

   public static Object eval(Object var0, String var1) {
      return compile(var1).eval(var0);
   }

   public static Object eval(Object var0, String var1, boolean var2) {
      return compile(var1, var2).eval(var0);
   }

   public static Object extract(String var0, String var1) {
      return extract(var0, var1, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE);
   }

   public static Object extract(String var0, String var1, ParserConfig var2, int var3, Feature... var4) {
      DefaultJSONParser var5 = new DefaultJSONParser(var0, var2, var3 | Feature.OrderedField.mask);
      Object var6 = compile(var1).extract(var5);
      var5.lexer.close();
      return var6;
   }

   protected static boolean isDouble(Class<?> var0) {
      boolean var1;
      if (var0 != Float.class && var0 != Double.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected static boolean isInt(Class<?> var0) {
      boolean var1;
      if (var0 != Byte.class && var0 != Short.class && var0 != Integer.class && var0 != Long.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Set<?> keySet(Object var0, String var1) {
      JSONPath var2 = compile(var1);
      return var2.evalKeySet(var2.eval(var0));
   }

   public static Map<String, Object> paths(Object var0) {
      return paths(var0, SerializeConfig.globalInstance);
   }

   public static Map<String, Object> paths(Object var0, SerializeConfig var1) {
      IdentityHashMap var2 = new IdentityHashMap();
      HashMap var3 = new HashMap();
      paths(var2, var3, "/", var0, var1);
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void paths(Map<Object, String> var0, Map<String, Object> var1, String var2, Object var3, SerializeConfig var4) {
      if (var3 != null) {
         String var8 = var0.put(var3, var2);
         byte var6 = 0;
         int var7 = 0;
         if (var8 != null) {
            Class var24 = var3.getClass();
            boolean var5;
            if (var24 != String.class
               && var24 != Boolean.class
               && var24 != Character.class
               && var24 != UUID.class
               && !var24.isEnum()
               && !(var3 instanceof Number)
               && !(var3 instanceof Date)) {
               var5 = false;
            } else {
               var5 = true;
            }

            if (!var5) {
               return;
            }
         }

         var1.put(var2, var3);
         if (var3 instanceof Map) {
            for (Entry var34 : ((Map)var3).entrySet()) {
               var8 = (String)var34.getKey();
               if (var8 instanceof String) {
                  if (var2.equals("/")) {
                     var3 = new StringBuilder();
                  } else {
                     var3 = new StringBuilder();
                     var3.append(var2);
                  }

                  var3.append("/");
                  var3.append((Object)var8);
                  paths(var0, var1, var3.toString(), var34.getValue(), var4);
               }
            }
         } else if (var3 instanceof Collection) {
            Iterator var30 = ((Collection)var3).iterator();

            for (int var22 = var7; var30.hasNext(); var22++) {
               Object var33 = var30.next();
               if (var2.equals("/")) {
                  var3 = new StringBuilder();
               } else {
                  var3 = new StringBuilder();
                  var3.append(var2);
               }

               var3.append("/");
               var3.append(var22);
               paths(var0, var1, var3.toString(), var33, var4);
            }
         } else {
            Class var25 = var3.getClass();
            if (var25.isArray()) {
               var7 = Array.getLength(var3);

               for (int var21 = var6; var21 < var7; var21++) {
                  Object var32 = Array.get(var3, var21);
                  StringBuilder var29;
                  if (var2.equals("/")) {
                     var29 = new StringBuilder();
                  } else {
                     var29 = new StringBuilder();
                     var29.append(var2);
                  }

                  var29.append("/");
                  var29.append(var21);
                  paths(var0, var1, var29.toString(), var32, var4);
               }
            } else {
               if (!ParserConfig.isPrimitive2(var25) && !var25.isEnum()) {
                  ObjectSerializer var26 = var4.getObjectWriter(var25);
                  if (var26 instanceof JavaBeanSerializer) {
                     JavaBeanSerializer var27 = (JavaBeanSerializer)var26;

                     Exception var10000;
                     label122: {
                        try {
                           var28 = var27.getFieldValuesMap(var3).entrySet().iterator();
                        } catch (Exception var15) {
                           var10000 = var15;
                           boolean var10001 = false;
                           break label122;
                        }

                        while (true) {
                           Entry var9;
                           label151: {
                              String var10;
                              try {
                                 while (true) {
                                    if (!var28.hasNext()) {
                                       return;
                                    }

                                    var9 = (Entry)var28.next();
                                    var10 = (String)var9.getKey();
                                    if (var10 instanceof String) {
                                       if (var2.equals("/")) {
                                          var3 = new StringBuilder();
                                          var3.append("/");
                                          var3.append(var10);
                                          break label151;
                                       }
                                       break;
                                    }
                                 }
                              } catch (Exception var14) {
                                 var10000 = var14;
                                 boolean var36 = false;
                                 break;
                              }

                              try {
                                 var3 = new StringBuilder();
                                 var3.append(var2);
                                 var3.append("/");
                                 var3.append(var10);
                              } catch (Exception var13) {
                                 var10000 = var13;
                                 boolean var37 = false;
                                 break;
                              }
                           }

                           try {
                              var3 = var3.toString();
                           } catch (Exception var12) {
                              var10000 = var12;
                              boolean var38 = false;
                              break;
                           }

                           try {
                              paths(var0, var1, var3, var9.getValue(), var4);
                           } catch (Exception var11) {
                              var10000 = var11;
                              boolean var39 = false;
                              break;
                           }
                        }
                     }

                     Exception var16 = var10000;
                     throw new JSONException("toJSON error", var16);
                  }
               }
            }
         }
      }
   }

   public static Object read(String var0, String var1) {
      return compile(var1).eval(JSON.parse(var0));
   }

   public static <T> T read(String var0, String var1, Type var2) {
      return read(var0, var1, var2, null);
   }

   public static <T> T read(String var0, String var1, Type var2, ParserConfig var3) {
      return compile(var1).eval(JSON.parse(var0), var2, var3);
   }

   public static boolean remove(Object var0, String var1) {
      return compile(var1).remove(var0);
   }

   public static Object reserveToArray(Object var0, String... var1) {
      JSONArray var4 = new JSONArray();
      if (var1 != null && var1.length != 0) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            JSONPath var5 = compile(var1[var2]);
            var5.init();
            var4.add(var5.eval(var0));
         }
      }

      return var4;
   }

   public static Object reserveToObject(Object var0, String... var1) {
      if (var1 != null && var1.length != 0) {
         JSONObject var5 = new JSONObject(true);
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            JSONPath var4 = compile(var1[var2]);
            var4.init();
            JSONPath.Segment[] var6 = var4.segments;
            if (var6[var6.length - 1] instanceof JSONPath.PropertySegment) {
               var6 = (JSONPath.Segment[])var4.eval(var0);
               if (var6 != null) {
                  var4.set(var5, var6);
               }
            }
         }

         return var5;
      } else {
         return var0;
      }
   }

   public static boolean set(Object var0, String var1, Object var2) {
      return compile(var1).set(var0, var2);
   }

   public static int size(Object var0, String var1) {
      JSONPath var2 = compile(var1);
      return var2.evalSize(var2.eval(var0));
   }

   public void arrayAdd(Object var1, Object... var2) {
      if (var2 != null && var2.length != 0) {
         if (var1 != null) {
            this.init();
            Object var7 = null;
            int var5 = 0;
            int var4 = 0;
            Object var6 = var1;
            int var3 = 0;

            while (true) {
               JSONPath.Segment[] var8 = this.segments;
               if (var3 >= var8.length) {
                  if (var6 == null) {
                     var1 = new StringBuilder();
                     var1.append("value not found in path ");
                     var1.append(this.path);
                     throw new JSONPathException(var1.toString());
                  } else if (var6 instanceof Collection) {
                     var1 = (Collection)var6;
                     var5 = var2.length;

                     for (int var17 = var4; var17 < var5; var17++) {
                        var1.add(var2[var17]);
                     }

                     return;
                  } else {
                     Class var9 = var6.getClass();
                     if (!var9.isArray()) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append("unsupported array put operation. ");
                        var15.append(var9);
                        throw new JSONException(var15.toString());
                     } else {
                        var4 = Array.getLength(var6);
                        var1 = Array.newInstance(var9.getComponentType(), var2.length + var4);
                        System.arraycopy(var6, 0, var1, 0, var4);

                        for (int var16 = var5; var16 < var2.length; var16++) {
                           Array.set(var1, var4 + var16, var2[var16]);
                        }

                        JSONPath.Segment[] var13 = this.segments;
                        JSONPath.Segment var14 = var13[var13.length - 1];
                        if (var14 instanceof JSONPath.PropertySegment) {
                           ((JSONPath.PropertySegment)var14).setValue(this, var7, var1);
                           return;
                        } else if (var14 instanceof JSONPath.ArrayAccessSegment) {
                           ((JSONPath.ArrayAccessSegment)var14).setValue(this, var7, var1);
                           return;
                        } else {
                           throw new UnsupportedOperationException();
                        }
                     }
                  }
               }

               if (var3 == var8.length - 1) {
                  var7 = var6;
               }

               var6 = var8[var3].eval(this, var1, var6);
               var3++;
            }
         }
      }
   }

   public boolean contains(Object var1) {
      if (var1 == null) {
         return false;
      } else {
         this.init();
         Object var3 = var1;
         int var2 = 0;

         while (true) {
            JSONPath.Segment[] var4 = this.segments;
            if (var2 >= var4.length) {
               return true;
            }

            var4 = (JSONPath.Segment[])var4[var2].eval(this, var1, var3);
            if (var4 == null) {
               return false;
            }

            if (var4 == Collections.EMPTY_LIST && var3 instanceof List) {
               return ((List)var3).contains(var4);
            }

            var2++;
            var3 = var4;
         }
      }
   }

   public boolean containsValue(Object var1, Object var2) {
      var1 = this.eval(var1);
      if (var1 == var2) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (var1 instanceof Iterable) {
         var1 = ((Iterable)var1).iterator();

         while (var1.hasNext()) {
            if (eq(var1.next(), var2)) {
               return true;
            }
         }

         return false;
      } else {
         return eq(var1, var2);
      }
   }

   protected void deepGetObjects(Object var1, List<Object> var2) {
      Class var4 = var1.getClass();
      JavaBeanSerializer var3 = this.getJavaBeanSerializer(var4);
      if (var3 != null) {
         try {
            var9 = var3.getFieldValues(var1);
            var2.add(var1);
         } catch (Exception var5) {
            StringBuilder var8 = new StringBuilder();
            var8.append("jsonpath error, path ");
            var8.append(this.path);
            throw new JSONPathException(var8.toString(), var5);
         }

         var1 = var9;
      } else if (var1 instanceof Map) {
         var2.add(var1);
         var1 = ((Map)var1).values();
      } else if (var1 instanceof Collection) {
         var1 = (Collection)var1;
      } else {
         var1 = null;
      }

      if (var1 != null) {
         for (Object var10 : var1) {
            if (var10 != null && !ParserConfig.isPrimitive2(var10.getClass())) {
               this.deepGetObjects(var10, var2);
            }
         }
      } else {
         throw new UnsupportedOperationException(var4.getName());
      }
   }

   protected void deepGetPropertyValues(Object var1, List<Object> var2) {
      Class var3 = var1.getClass();
      JavaBeanSerializer var4 = this.getJavaBeanSerializer(var3);
      if (var4 != null) {
         try {
            var1 = var4.getFieldValues(var1);
         } catch (Exception var5) {
            var1 = new StringBuilder();
            var1.append("jsonpath error, path ");
            var1.append(this.path);
            throw new JSONPathException(var1.toString(), var5);
         }
      } else if (var1 instanceof Map) {
         var1 = ((Map)var1).values();
      } else if (var1 instanceof Collection) {
         var1 = (Collection)var1;
      } else {
         var1 = null;
      }

      if (var1 == null) {
         throw new UnsupportedOperationException(var3.getName());
      } else {
         for (Object var9 : var1) {
            if (var9 != null && !ParserConfig.isPrimitive2(var9.getClass())) {
               this.deepGetPropertyValues(var9, var2);
            } else {
               var2.add(var9);
            }
         }
      }
   }

   protected void deepScan(Object param1, String param2, List<Object> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnonnull 005
      // 004: return
      // 005: aload 1
      // 006: instanceof java/util/Map
      // 009: ifeq 088
      // 00c: aload 1
      // 00d: checkcast java/util/Map
      // 010: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 015: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 01a: astore 6
      // 01c: aload 6
      // 01e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 023: ifeq 087
      // 026: aload 6
      // 028: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 02d: checkcast java/util/Map$Entry
      // 030: astore 1
      // 031: aload 1
      // 032: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 037: astore 5
      // 039: aload 2
      // 03a: aload 1
      // 03b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 040: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 043: ifeq 069
      // 046: aload 5
      // 048: instanceof java/util/Collection
      // 04b: ifeq 05d
      // 04e: aload 3
      // 04f: aload 5
      // 051: checkcast java/util/Collection
      // 054: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 059: pop
      // 05a: goto 01c
      // 05d: aload 3
      // 05e: aload 5
      // 060: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 065: pop
      // 066: goto 01c
      // 069: aload 5
      // 06b: ifnull 01c
      // 06e: aload 5
      // 070: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 073: invokestatic com/alibaba/fastjson/parser/ParserConfig.isPrimitive2 (Ljava/lang/Class;)Z
      // 076: ifeq 07c
      // 079: goto 01c
      // 07c: aload 0
      // 07d: aload 5
      // 07f: aload 2
      // 080: aload 3
      // 081: invokevirtual com/alibaba/fastjson/JSONPath.deepScan (Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;)V
      // 084: goto 01c
      // 087: return
      // 088: aload 1
      // 089: instanceof java/util/Collection
      // 08c: ifeq 0c4
      // 08f: aload 1
      // 090: checkcast java/util/Collection
      // 093: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 098: astore 1
      // 099: aload 1
      // 09a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 09f: ifeq 0c3
      // 0a2: aload 1
      // 0a3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a8: astore 5
      // 0aa: aload 5
      // 0ac: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0af: invokestatic com/alibaba/fastjson/parser/ParserConfig.isPrimitive2 (Ljava/lang/Class;)Z
      // 0b2: ifeq 0b8
      // 0b5: goto 099
      // 0b8: aload 0
      // 0b9: aload 5
      // 0bb: aload 2
      // 0bc: aload 3
      // 0bd: invokevirtual com/alibaba/fastjson/JSONPath.deepScan (Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;)V
      // 0c0: goto 099
      // 0c3: return
      // 0c4: aload 0
      // 0c5: aload 1
      // 0c6: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0c9: invokevirtual com/alibaba/fastjson/JSONPath.getJavaBeanSerializer (Ljava/lang/Class;)Lcom/alibaba/fastjson/serializer/JavaBeanSerializer;
      // 0cc: astore 5
      // 0ce: aload 5
      // 0d0: ifnull 19c
      // 0d3: aload 5
      // 0d5: aload 2
      // 0d6: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.getFieldSerializer (Ljava/lang/String;)Lcom/alibaba/fastjson/serializer/FieldSerializer;
      // 0d9: astore 6
      // 0db: aload 6
      // 0dd: ifnull 142
      // 0e0: aload 3
      // 0e1: aload 6
      // 0e3: aload 1
      // 0e4: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.getPropertyValueDirect (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0ec: pop
      // 0ed: return
      // 0ee: astore 3
      // 0ef: new com/alibaba/fastjson/JSONException
      // 0f2: astore 5
      // 0f4: new java/lang/StringBuilder
      // 0f7: astore 1
      // 0f8: aload 1
      // 0f9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0fc: aload 1
      // 0fd: ldc_w "getFieldValue error."
      // 100: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 103: pop
      // 104: aload 1
      // 105: aload 2
      // 106: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 109: pop
      // 10a: aload 5
      // 10c: aload 1
      // 10d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 110: aload 3
      // 111: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 114: aload 5
      // 116: athrow
      // 117: astore 3
      // 118: new com/alibaba/fastjson/JSONException
      // 11b: astore 1
      // 11c: new java/lang/StringBuilder
      // 11f: astore 5
      // 121: aload 5
      // 123: invokespecial java/lang/StringBuilder.<init> ()V
      // 126: aload 5
      // 128: ldc_w "getFieldValue error."
      // 12b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12e: pop
      // 12f: aload 5
      // 131: aload 2
      // 132: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 135: pop
      // 136: aload 1
      // 137: aload 5
      // 139: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 13c: aload 3
      // 13d: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 140: aload 1
      // 141: athrow
      // 142: aload 5
      // 144: aload 1
      // 145: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.getFieldValues (Ljava/lang/Object;)Ljava/util/List;
      // 148: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14d: astore 1
      // 14e: aload 1
      // 14f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 154: ifeq 166
      // 157: aload 0
      // 158: aload 1
      // 159: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15e: aload 2
      // 15f: aload 3
      // 160: invokevirtual com/alibaba/fastjson/JSONPath.deepScan (Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;)V
      // 163: goto 14e
      // 166: return
      // 167: astore 1
      // 168: new java/lang/StringBuilder
      // 16b: dup
      // 16c: invokespecial java/lang/StringBuilder.<init> ()V
      // 16f: astore 3
      // 170: aload 3
      // 171: ldc_w "jsonpath error, path "
      // 174: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 177: pop
      // 178: aload 3
      // 179: aload 0
      // 17a: getfield com/alibaba/fastjson/JSONPath.path Ljava/lang/String;
      // 17d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 180: pop
      // 181: aload 3
      // 182: ldc_w ", segement "
      // 185: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 188: pop
      // 189: aload 3
      // 18a: aload 2
      // 18b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 18e: pop
      // 18f: new com/alibaba/fastjson/JSONPathException
      // 192: dup
      // 193: aload 3
      // 194: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 197: aload 1
      // 198: invokespecial com/alibaba/fastjson/JSONPathException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 19b: athrow
      // 19c: aload 1
      // 19d: instanceof java/util/List
      // 1a0: ifeq 1ca
      // 1a3: aload 1
      // 1a4: checkcast java/util/List
      // 1a7: astore 1
      // 1a8: bipush 0
      // 1a9: istore 4
      // 1ab: iload 4
      // 1ad: aload 1
      // 1ae: invokeinterface java/util/List.size ()I 1
      // 1b3: if_icmpge 1ca
      // 1b6: aload 0
      // 1b7: aload 1
      // 1b8: iload 4
      // 1ba: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1bf: aload 2
      // 1c0: aload 3
      // 1c1: invokevirtual com/alibaba/fastjson/JSONPath.deepScan (Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;)V
      // 1c4: iinc 4 1
      // 1c7: goto 1ab
      // 1ca: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void deepSet(Object var1, String var2, long var3, Object var5) {
      if (var1 != null) {
         if (var1 instanceof Map) {
            var1 = (Map)var1;
            if (var1.containsKey(var2)) {
               var1.get(var2);
               var1.put(var2, var5);
            } else {
               var1 = var1.values().iterator();

               while (var1.hasNext()) {
                  this.deepSet(var1.next(), var2, var3, var5);
               }
            }
         } else {
            Class var7 = var1.getClass();
            JavaBeanDeserializer var8 = this.getJavaBeanDeserializer(var7);
            if (var8 != null) {
               Exception var10000;
               label66: {
                  try {
                     var19 = var8.getFieldDeserializer(var2);
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                     break label66;
                  }

                  if (var19 != null) {
                     try {
                        var19.setValue(var1, var5);
                        return;
                     } catch (Exception var9) {
                        var10000 = var9;
                        boolean var20 = false;
                     }
                  } else {
                     label62: {
                        try {
                           var1 = this.getJavaBeanSerializer(var7).getObjectFieldValues(var1).iterator();
                        } catch (Exception var11) {
                           var10000 = var11;
                           boolean var21 = false;
                           break label62;
                        }

                        while (true) {
                           try {
                              if (!var1.hasNext()) {
                                 return;
                              }

                              this.deepSet(var1.next(), var2, var3, var5);
                           } catch (Exception var10) {
                              var10000 = var10;
                              boolean var22 = false;
                              break;
                           }
                        }
                     }
                  }
               }

               var5 = var10000;
               StringBuilder var15 = new StringBuilder();
               var15.append("jsonpath error, path ");
               var15.append(this.path);
               var15.append(", segement ");
               var15.append(var2);
               throw new JSONPathException(var15.toString(), var5);
            } else {
               if (var1 instanceof List) {
                  List var13 = (List)var1;

                  for (int var6 = 0; var6 < var13.size(); var6++) {
                     this.deepSet(var13.get(var6), var2, var3, var5);
                  }
               }
            }
         }
      }
   }

   public Object eval(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         this.init();
         int var2 = 0;
         Object var3 = var1;

         while (true) {
            JSONPath.Segment[] var4 = this.segments;
            if (var2 >= var4.length) {
               return var3;
            }

            var3 = var4[var2].eval(this, var1, var3);
            var2++;
         }
      }
   }

   public <T> T eval(Object var1, Type var2) {
      return this.eval(var1, var2, ParserConfig.getGlobalInstance());
   }

   public <T> T eval(Object var1, Type var2, ParserConfig var3) {
      return TypeUtils.cast(this.eval(var1), var2, var3);
   }

   Set<?> evalKeySet(Object var1) {
      if (var1 == null) {
         return null;
      } else if (var1 instanceof Map) {
         return ((Map)var1).keySet();
      } else if (!(var1 instanceof Collection) && !(var1 instanceof Object[]) && !var1.getClass().isArray()) {
         JavaBeanSerializer var2 = this.getJavaBeanSerializer(var1.getClass());
         if (var2 == null) {
            return null;
         } else {
            try {
               return var2.getFieldNames(var1);
            } catch (Exception var3) {
               StringBuilder var4 = new StringBuilder();
               var4.append("evalKeySet error : ");
               var4.append(this.path);
               throw new JSONPathException(var4.toString(), var3);
            }
         }
      } else {
         return null;
      }
   }

   int evalSize(Object var1) {
      if (var1 == null) {
         return -1;
      } else if (var1 instanceof Collection) {
         return ((Collection)var1).size();
      } else if (var1 instanceof Object[]) {
         return ((Object[])var1).length;
      } else if (var1.getClass().isArray()) {
         return Array.getLength(var1);
      } else if (var1 instanceof Map) {
         int var2 = 0;
         var1 = ((Map)var1).values().iterator();

         while (var1.hasNext()) {
            if (var1.next() != null) {
               var2++;
            }
         }

         return var2;
      } else {
         JavaBeanSerializer var3 = this.getJavaBeanSerializer(var1.getClass());
         if (var3 == null) {
            return -1;
         } else {
            try {
               return var3.getSize(var1);
            } catch (Exception var4) {
               StringBuilder var6 = new StringBuilder();
               var6.append("evalSize error : ");
               var6.append(this.path);
               throw new JSONPathException(var6.toString(), var4);
            }
         }
      }
   }

   public Object extract(DefaultJSONParser var1) {
      if (var1 == null) {
         return null;
      } else {
         this.init();
         if (this.hasRefSegment) {
            return this.eval(var1.parse());
         } else {
            JSONPath.Segment[] var5 = this.segments;
            if (var5.length == 0) {
               return var1.parse();
            } else {
               JSONPath.Segment var8 = var5[var5.length - 1];
               if (!(var8 instanceof JSONPath.TypeSegment) && !(var8 instanceof JSONPath.FloorSegment) && !(var8 instanceof JSONPath.MultiIndexSegment)) {
                  JSONPath.Context var9 = null;
                  int var2 = 0;

                  while (true) {
                     JSONPath.Segment[] var7 = this.segments;
                     if (var2 >= var7.length) {
                        return var9.object;
                     }

                     JSONPath.Segment var6 = var7[var2];
                     boolean var3;
                     if (var2 == var7.length - 1) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var9 != null && var9.object != null) {
                        var9.object = var6.eval(this, null, var9.object);
                     } else {
                        boolean var4;
                        label77: {
                           if (!var3) {
                              JSONPath.Segment var10 = this.segments[var2 + 1];
                              if ((
                                    !(var6 instanceof JSONPath.PropertySegment)
                                       || !((JSONPath.PropertySegment)var6).deep
                                       || !(var10 instanceof JSONPath.ArrayAccessSegment)
                                          && !(var10 instanceof JSONPath.MultiIndexSegment)
                                          && !(var10 instanceof JSONPath.MultiPropertySegment)
                                          && !(var10 instanceof JSONPath.SizeSegment)
                                          && !(var10 instanceof JSONPath.PropertySegment)
                                          && !(var10 instanceof JSONPath.FilterSegment)
                                 )
                                 && (!(var10 instanceof JSONPath.ArrayAccessSegment) || ((JSONPath.ArrayAccessSegment)var10).index >= 0)
                                 && !(var10 instanceof JSONPath.FilterSegment)
                                 && !(var6 instanceof JSONPath.WildCardSegment)
                                 && !(var6 instanceof JSONPath.MultiIndexSegment)) {
                                 var4 = false;
                                 break label77;
                              }
                           }

                           var4 = true;
                        }

                        var9 = new JSONPath.Context(var9, var4);
                        var6.extract(this, var1, var9);
                     }

                     var2++;
                  }
               } else {
                  return this.eval(var1.parse());
               }
            }
         }
      }
   }

   protected Object getArrayItem(Object var1, int var2) {
      if (var1 == null) {
         return null;
      } else if (var1 instanceof List) {
         var1 = (List)var1;
         if (var2 >= 0) {
            return var2 < var1.size() ? var1.get(var2) : null;
         } else {
            return Math.abs(var2) <= var1.size() ? var1.get(var1.size() + var2) : null;
         }
      } else if (var1.getClass().isArray()) {
         int var10 = Array.getLength(var1);
         if (var2 >= 0) {
            return var2 < var10 ? Array.get(var1, var2) : null;
         } else {
            return Math.abs(var2) <= var10 ? Array.get(var1, var10 + var2) : null;
         }
      } else if (var1 instanceof Map) {
         Map var5 = (Map)var1;
         Object var11 = var5.get(var2);
         var1 = var11;
         if (var11 == null) {
            var1 = var5.get(Integer.toString(var2));
         }

         return var1;
      } else if (var1 instanceof Collection) {
         var1 = (Collection)var1;
         int var3 = 0;

         for (var1 : var1) {
            if (var3 == var2) {
               return var1;
            }

            var3++;
         }

         return null;
      } else if (var2 == 0) {
         return var1;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   protected JavaBeanDeserializer getJavaBeanDeserializer(Class<?> var1) {
      ObjectDeserializer var2 = this.parserConfig.getDeserializer(var1);
      JavaBeanDeserializer var3;
      if (var2 instanceof JavaBeanDeserializer) {
         var3 = (JavaBeanDeserializer)var2;
      } else {
         var3 = null;
      }

      return var3;
   }

   protected JavaBeanSerializer getJavaBeanSerializer(Class<?> var1) {
      ObjectSerializer var2 = this.serializeConfig.getObjectWriter(var1);
      JavaBeanSerializer var3;
      if (var2 instanceof JavaBeanSerializer) {
         var3 = (JavaBeanSerializer)var2;
      } else {
         var3 = null;
      }

      return var3;
   }

   public String getPath() {
      return this.path;
   }

   protected Object getPropertyValue(Object var1, String var2, long var3) {
      Map var8 = null;
      if (var1 == null) {
         return null;
      } else {
         label155:
         if (var1 instanceof String) {
            JSONObject var9;
            try {
               var9 = (JSONObject)JSON.parse((String)var1, this.parserConfig);
            } catch (Exception var12) {
               break label155;
            }

            var1 = var9;
         }

         if (var1 instanceof Map) {
            var8 = (Map)var1;
            Object var20 = var8.get(var2);
            var1 = var20;
            if (var20 == null) {
               if (5614464919154503228L != var3 && -1580386065683472715L != var3) {
                  return var20;
               }

               var1 = var8.size();
            }

            return var1;
         } else {
            JavaBeanSerializer var25 = this.getJavaBeanSerializer(var1.getClass());
            if (var25 != null) {
               try {
                  return var25.getFieldValue(var1, var2, var3, false);
               } catch (Exception var11) {
                  var1 = new StringBuilder();
                  var1.append("jsonpath error, path ");
                  var1.append(this.path);
                  var1.append(", segement ");
                  var1.append(var2);
                  throw new JSONPathException(var1.toString(), var11);
               }
            } else {
               boolean var7 = var1 instanceof List;
               int var5 = 0;
               byte var6 = 0;
               if (var7) {
                  List var28 = (List)var1;
                  if (5614464919154503228L != var3) {
                     JSONArray var15 = var8;
                     var5 = var6;
                     if (-1580386065683472715L != var3) {
                        while (var5 < var28.size()) {
                           Object var10 = var28.get(var5);
                           JSONArray var23;
                           if (var10 == var28) {
                              var23 = var15;
                              if (var15 == null) {
                                 var23 = new JSONArray(var28.size());
                              }

                              var23.add(var10);
                           } else {
                              var10 = this.getPropertyValue(var10, var2, var3);
                              if (var10 instanceof Collection) {
                                 var10 = (Collection)var10;
                                 var23 = var15;
                                 if (var15 == null) {
                                    var23 = new JSONArray(var28.size());
                                 }

                                 var23.addAll((Collection)var10);
                              } else {
                                 label160: {
                                    if (var10 == null) {
                                       var23 = var15;
                                       if (this.ignoreNullValue) {
                                          break label160;
                                       }
                                    }

                                    var23 = var15;
                                    if (var15 == null) {
                                       var23 = new JSONArray(var28.size());
                                    }

                                    var23.add(var10);
                                 }
                              }
                           }

                           var5++;
                           var15 = var23;
                        }

                        Object var19 = var15;
                        if (var15 == null) {
                           var19 = Collections.emptyList();
                        }

                        return var19;
                     }
                  }

                  return var28.size();
               } else if (!(var1 instanceof Object[])) {
                  if (var1 instanceof Enum) {
                     Enum var18 = (Enum)var1;
                     if (-4270347329889690746L == var3) {
                        return var18.name();
                     }

                     if (-1014497654951707614L == var3) {
                        return var18.ordinal();
                     }
                  }

                  if (var1 instanceof Calendar) {
                     Calendar var14 = (Calendar)var1;
                     if (8963398325558730460L == var3) {
                        return var14.get(1);
                     }

                     if (-811277319855450459L == var3) {
                        return var14.get(2);
                     }

                     if (-3851359326990528739L == var3) {
                        return var14.get(5);
                     }

                     if (4647432019745535567L == var3) {
                        return var14.get(11);
                     }

                     if (6607618197526598121L == var3) {
                        return var14.get(12);
                     }

                     if (-6586085717218287427L == var3) {
                        return var14.get(13);
                     }
                  }

                  return null;
               } else {
                  Object[] var13 = (Object[])var1;
                  if (5614464919154503228L != var3 && -1580386065683472715L != var3) {
                     for (var22 = new JSONArray(var13.length); var5 < var13.length; var5++) {
                        var25 = (JavaBeanSerializer)var13[var5];
                        if (var25 == var13) {
                           var22.add(var25);
                        } else {
                           var25 = (JavaBeanSerializer)this.getPropertyValue(var25, var2, var3);
                           if (var25 instanceof Collection) {
                              var22.addAll((Collection)var25);
                           } else if (var25 != null || !this.ignoreNullValue) {
                              var22.add(var25);
                           }
                        }
                     }

                     return var22;
                  } else {
                     return var13.length;
                  }
               }
            }
         }
      }
   }

   protected Collection<Object> getPropertyValues(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         JavaBeanSerializer var2 = this.getJavaBeanSerializer(var1.getClass());
         if (var2 != null) {
            try {
               return var2.getFieldValues(var1);
            } catch (Exception var3) {
               StringBuilder var4 = new StringBuilder();
               var4.append("jsonpath error, path ");
               var4.append(this.path);
               throw new JSONPathException(var4.toString(), var3);
            }
         } else if (var1 instanceof Map) {
            return ((Map)var1).values();
         } else if (var1 instanceof Collection) {
            return (Collection<Object>)var1;
         } else {
            throw new UnsupportedOperationException();
         }
      }
   }

   protected void init() {
      if (this.segments == null) {
         if ("*".equals(this.path)) {
            this.segments = new JSONPath.Segment[]{JSONPath.WildCardSegment.instance};
         } else {
            JSONPath.JSONPathParser var1 = new JSONPath.JSONPathParser(this.path);
            this.segments = var1.explain();
            this.hasRefSegment = var1.hasRefSegment;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean isRef() {
      boolean var2 = false;

      try {
         this.init();
      } catch (JSONPathException var5) {
         boolean var10001 = false;
         return var2;
      }

      int var1 = 0;

      while (true) {
         Class var6;
         try {
            JSONPath.Segment[] var3 = this.segments;
            if (var1 >= var3.length) {
               return true;
            }

            var6 = var3[var1].getClass();
         } catch (JSONPathException var4) {
            boolean var7 = false;
            return var2;
         }

         if (var6 != JSONPath.ArrayAccessSegment.class && var6 != JSONPath.PropertySegment.class) {
            return false;
         }

         var1++;
      }
   }

   public Set<?> keySet(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         this.init();
         int var2 = 0;
         Object var3 = var1;

         while (true) {
            JSONPath.Segment[] var4 = this.segments;
            if (var2 >= var4.length) {
               return this.evalKeySet(var3);
            }

            var3 = var4[var2].eval(this, var1, var3);
            var2++;
         }
      }
   }

   public void patchAdd(Object var1, Object var2, boolean var3) {
      if (var1 != null) {
         this.init();
         Object var6 = null;
         int var4 = 0;
         Object var5 = var1;

         while (true) {
            JSONPath.Segment[] var7 = this.segments;
            if (var4 >= var7.length) {
               if (!var3 && var5 instanceof Collection) {
                  ((Collection)var5).add(var2);
                  return;
               }

               var1 = var2;
               if (var5 != null) {
                  var1 = var2;
                  if (!var3) {
                     var1 = var5.getClass();
                     if (var1.isArray()) {
                        var4 = Array.getLength(var5);
                        var1 = Array.newInstance(var1.getComponentType(), var4 + 1);
                        System.arraycopy(var5, 0, var1, 0, var4);
                        Array.set(var1, var4, var2);
                     } else {
                        if (!Map.class.isAssignableFrom(var1)) {
                           var2 = new StringBuilder();
                           var2.append("unsupported array put operation. ");
                           var2.append(var1);
                           throw new JSONException(var2.toString());
                        }

                        var1 = var2;
                     }
                  }
               }

               JSONPath.Segment[] var11 = this.segments;
               JSONPath.Segment var12 = var11[var11.length - 1];
               if (var12 instanceof JSONPath.PropertySegment) {
                  ((JSONPath.PropertySegment)var12).setValue(this, var6, var1);
                  return;
               }

               if (var12 instanceof JSONPath.ArrayAccessSegment) {
                  ((JSONPath.ArrayAccessSegment)var12).setValue(this, var6, var1);
                  return;
               }

               throw new UnsupportedOperationException();
            }

            JSONPath.Segment var8 = var7[var4];
            var7 = (JSONPath.Segment[])var8.eval(this, var1, var5);
            var6 = var7;
            if (var7 == null) {
               var6 = var7;
               if (var4 != this.segments.length - 1) {
                  var6 = var7;
                  if (var8 instanceof JSONPath.PropertySegment) {
                     var6 = new JSONObject();
                     ((JSONPath.PropertySegment)var8).setValue(this, var5, var6);
                  }
               }
            }

            var4++;
            var7 = (JSONPath.Segment[])var5;
            var5 = var6;
            var6 = var7;
         }
      }
   }

   public boolean remove(Object var1) {
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else {
         this.init();
         JSONPath.PropertySegment var6 = null;
         JSONPath.Segment[] var4 = this.segments;
         JSONPath.Segment var7 = var4[var4.length - 1];
         var4 = var1;
         int var2 = 0;

         JSONPath.FilterSegment var5;
         while (true) {
            JSONPath.Segment[] var9 = this.segments;
            var5 = var6;
            if (var2 >= var9.length) {
               break;
            }

            if (var2 == var9.length - 1) {
               var5 = var4;
               break;
            }

            JSONPath.Segment var8 = var9[var2];
            if (var2 == var9.length - 2 && var7 instanceof JSONPath.FilterSegment && var8 instanceof JSONPath.PropertySegment) {
               var5 = (JSONPath.FilterSegment)var7;
               if (var4 instanceof List) {
                  var6 = (JSONPath.PropertySegment)var8;
                  Iterator var18 = ((List)var4).iterator();

                  while (var18.hasNext()) {
                     Object var19 = var6.eval(this, var1, var18.next());
                     if (var19 instanceof Iterable) {
                        var5.remove(this, var1, var19);
                     } else if (var19 instanceof Map && var5.filter.apply(this, var1, var4, var19)) {
                        var18.remove();
                     }
                  }

                  return true;
               }

               if (var4 instanceof Map) {
                  JSONPath.PropertySegment var20 = (JSONPath.PropertySegment)var8;
                  Object var10 = var20.eval(this, var1, var4);
                  if (var10 == null) {
                     return false;
                  }

                  if (var10 instanceof Map && var5.filter.apply(this, var1, var4, var10)) {
                     var20.remove(this, var4);
                     return true;
                  }
               }
            }

            var4 = (JSONPath.Segment[])var8.eval(this, var1, var4);
            if (var4 == null) {
               var5 = var6;
               break;
            }

            var2++;
         }

         if (var5 == null) {
            return false;
         } else if (!(var7 instanceof JSONPath.PropertySegment)) {
            if (var7 instanceof JSONPath.ArrayAccessSegment) {
               return ((JSONPath.ArrayAccessSegment)var7).remove(this, var5);
            } else if (var7 instanceof JSONPath.FilterSegment) {
               return ((JSONPath.FilterSegment)var7).remove(this, var1, var5);
            } else {
               throw new UnsupportedOperationException();
            }
         } else {
            var1 = (JSONPath.PropertySegment)var7;
            if (var5 instanceof Collection) {
               var4 = this.segments;
               if (var4.length > 1) {
                  JSONPath.Segment var14 = var4[var4.length - 2];
                  if (var14 instanceof JSONPath.RangeSegment || var14 instanceof JSONPath.MultiIndexSegment) {
                     Iterator var15 = ((Collection)var5).iterator();

                     while (var15.hasNext()) {
                        if (var1.remove(this, var15.next())) {
                           var3 = true;
                        }
                     }

                     return var3;
                  }
               }
            }

            return var1.remove(this, var5);
         }
      }
   }

   public boolean removeArrayItem(JSONPath var1, Object var2, int var3) {
      if (var2 instanceof List) {
         List var5 = (List)var2;
         if (var3 >= 0) {
            if (var3 >= var5.size()) {
               return false;
            }

            var5.remove(var3);
         } else {
            var3 = var5.size() + var3;
            if (var3 < 0) {
               return false;
            }

            var5.remove(var3);
         }

         return true;
      } else {
         Class var4 = var2.getClass();
         var2 = new StringBuilder();
         var2.append("unsupported set operation.");
         var2.append(var4);
         throw new JSONPathException(var2.toString());
      }
   }

   protected boolean removePropertyValue(Object var1, String var2, boolean var3) {
      boolean var6 = var1 instanceof Map;
      boolean var4 = true;
      boolean var5 = true;
      if (var6) {
         var1 = var1;
         if (var1.remove(var2) != null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         if (var3) {
            Iterator var10 = var1.values().iterator();

            while (var10.hasNext()) {
               this.removePropertyValue(var10.next(), var2, var3);
            }
         }

         return var4;
      } else {
         ObjectDeserializer var7 = this.parserConfig.getDeserializer(var1.getClass());
         JavaBeanDeserializer var12;
         if (var7 instanceof JavaBeanDeserializer) {
            var12 = (JavaBeanDeserializer)var7;
         } else {
            var12 = null;
         }

         if (var12 != null) {
            FieldDeserializer var13 = var12.getFieldDeserializer(var2);
            if (var13 != null) {
               var13.setValue(var1, null);
            } else {
               var4 = false;
            }

            if (var3) {
               for (Object var14 : this.getPropertyValues(var1)) {
                  if (var14 != null) {
                     this.removePropertyValue(var14, var2, var3);
                  }
               }
            }

            return var4;
         } else if (var3) {
            return false;
         } else {
            throw new UnsupportedOperationException();
         }
      }
   }

   public boolean set(Object var1, Object var2) {
      return this.set(var1, var2, true);
   }

   public boolean set(Object var1, Object var2, boolean var3) {
      if (var1 == null) {
         return false;
      } else {
         this.init();
         Object var6 = var1;
         Object var5 = null;
         int var4 = 0;

         JavaBeanDeserializer var19;
         while (true) {
            var19 = this.segments;
            if (var4 >= ((Object[])var19).length) {
               var19 = (JavaBeanDeserializer)var5;
               break;
            }

            JSONPath.Segment var8 = (JSONPath.Segment)((Object[])var19)[var4];
            var19 = var8.eval(this, var1, var6);
            var5 = var19;
            if (var19 == null) {
               var5 = this.segments;
               if (var4 < ((Object[])var5).length - 1) {
                  var5 = ((Object[])var5)[var4 + 1];
               } else {
                  var5 = null;
               }

               if (!(var5 instanceof JSONPath.PropertySegment)) {
                  if (var5 instanceof JSONPath.ArrayAccessSegment) {
                     var5 = new JSONArray();
                  } else {
                     var5 = null;
                  }
               } else {
                  label64: {
                     if (var8 instanceof JSONPath.PropertySegment) {
                        String var17 = ((JSONPath.PropertySegment)var8).propertyName;
                        var5 = this.getJavaBeanDeserializer(var6.getClass());
                        if (var5 != null) {
                           var5 = ((JavaBeanDeserializer)var5).getFieldDeserializer(var17).fieldInfo.fieldClass;
                           var19 = this.getJavaBeanDeserializer((Class<?>)var5);
                           break label64;
                        }
                     }

                     var5 = null;
                     var19 = null;
                  }

                  if (var19 != null) {
                     if (var19.beanInfo.defaultConstructor == null) {
                        return false;
                     }

                     var5 = var19.createInstance(null, (Type)var5);
                  } else {
                     var5 = new JSONObject();
                  }
               }

               var19 = (JavaBeanDeserializer)var6;
               if (var5 == null) {
                  break;
               }

               if (var8 instanceof JSONPath.PropertySegment) {
                  ((JSONPath.PropertySegment)var8).setValue(this, var6, var5);
               } else {
                  var19 = (JavaBeanDeserializer)var6;
                  if (!(var8 instanceof JSONPath.ArrayAccessSegment)) {
                     break;
                  }

                  ((JSONPath.ArrayAccessSegment)var8).setValue(this, var6, var5);
               }
            }

            var4++;
            var19 = (JavaBeanDeserializer)var6;
            var6 = var5;
            var5 = var19;
         }

         if (var19 == null) {
            return false;
         } else {
            var1 = this.segments;
            JSONPath.Segment var10 = var1[var1.length - 1];
            if (var10 instanceof JSONPath.PropertySegment) {
               ((JSONPath.PropertySegment)var10).setValue(this, var19, var2);
               return true;
            } else if (var10 instanceof JSONPath.ArrayAccessSegment) {
               return ((JSONPath.ArrayAccessSegment)var10).setValue(this, var19, var2);
            } else {
               throw new UnsupportedOperationException();
            }
         }
      }
   }

   public boolean setArrayItem(JSONPath var1, Object var2, int var3, Object var4) {
      if (var2 instanceof List) {
         List var7 = (List)var2;
         if (var3 >= 0) {
            var7.set(var3, var4);
         } else {
            var7.set(var7.size() + var3, var4);
         }

         return true;
      } else {
         Class var6 = var2.getClass();
         if (var6.isArray()) {
            int var5 = Array.getLength(var2);
            if (var3 >= 0) {
               if (var3 < var5) {
                  Array.set(var2, var3, var4);
               }
            } else if (Math.abs(var3) <= var5) {
               Array.set(var2, var5 + var3, var4);
            }

            return true;
         } else {
            var2 = new StringBuilder();
            var2.append("unsupported set operation.");
            var2.append(var6);
            throw new JSONPathException(var2.toString());
         }
      }
   }

   protected boolean setPropertyValue(Object var1, String var2, long var3, Object var5) {
      if (var1 instanceof Map) {
         ((Map)var1).put(var2, var5);
         return true;
      } else if (var1 instanceof List) {
         for (var1 : (List)var1) {
            if (var1 != null) {
               this.setPropertyValue(var1, var2, var3, var5);
            }
         }

         return true;
      } else {
         ObjectDeserializer var6 = this.parserConfig.getDeserializer(var1.getClass());
         JavaBeanDeserializer var8 = null;
         if (var6 instanceof JavaBeanDeserializer) {
            var8 = (JavaBeanDeserializer)var6;
         }

         if (var8 != null) {
            FieldDeserializer var10 = var8.getFieldDeserializer(var3);
            if (var10 == null) {
               return false;
            } else {
               Object var9 = var5;
               if (var5 != null) {
                  var9 = var5;
                  if (var5.getClass() != var10.fieldInfo.fieldClass) {
                     var9 = TypeUtils.cast(var5, var10.fieldInfo.fieldType, this.parserConfig);
                  }
               }

               var10.setValue(var1, var9);
               return true;
            }
         } else {
            throw new UnsupportedOperationException();
         }
      }
   }

   public int size(Object var1) {
      if (var1 == null) {
         return -1;
      } else {
         this.init();
         int var2 = 0;
         Object var3 = var1;

         while (true) {
            JSONPath.Segment[] var4 = this.segments;
            if (var2 >= var4.length) {
               return this.evalSize(var3);
            }

            var3 = var4[var2].eval(this, var1, var3);
            var2++;
         }
      }
   }

   @Override
   public String toJSONString() {
      return JSON.toJSONString(this.path);
   }

   static class ArrayAccessSegment implements JSONPath.Segment {
      private final int index;

      public ArrayAccessSegment(int var1) {
         this.index = var1;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         return var1.getArrayItem(var3, this.index);
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         if (((JSONLexerBase)var2.lexer).seekArrayToItem(this.index) && var3.eval) {
            var3.object = var2.parse();
         }
      }

      public boolean remove(JSONPath var1, Object var2) {
         return var1.removeArrayItem(var1, var2, this.index);
      }

      public boolean setValue(JSONPath var1, Object var2, Object var3) {
         return var1.setArrayItem(var1, var2, this.index, var3);
      }
   }

   private static class Context {
      final boolean eval;
      Object object;
      final JSONPath.Context parent;

      public Context(JSONPath.Context var1, boolean var2) {
         this.parent = var1;
         this.eval = var2;
      }
   }

   static class DoubleOpSegement extends JSONPath.PropertyFilter {
      private final JSONPath.Operator op;
      private final double value;

      public DoubleOpSegement(String var1, boolean var2, double var3, JSONPath.Operator var5) {
         super(var1, var2);
         this.value = var3;
         this.op = var5;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var13 = this.get(var1, var2, var4);
         boolean var9 = false;
         boolean var11 = false;
         boolean var10 = false;
         boolean var7 = false;
         boolean var12 = false;
         boolean var8 = false;
         if (var13 == null) {
            return false;
         } else if (!(var13 instanceof Number)) {
            return false;
         } else {
            double var5 = ((Number)var13).doubleValue();
            switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
               case 1:
                  var7 = var12;
                  if (var5 == this.value) {
                     var7 = true;
                  }

                  return var7;
               case 2:
                  if (var5 != this.value) {
                     var7 = true;
                  }

                  return var7;
               case 3:
                  var7 = var10;
                  if (var5 >= this.value) {
                     var7 = true;
                  }

                  return var7;
               case 4:
                  var7 = var11;
                  if (var5 > this.value) {
                     var7 = true;
                  }

                  return var7;
               case 5:
                  var7 = var9;
                  if (var5 <= this.value) {
                     var7 = true;
                  }

                  return var7;
               case 6:
                  var7 = var8;
                  if (var5 < this.value) {
                     var7 = true;
                  }

                  return var7;
               default:
                  return false;
            }
         }
      }
   }

   interface Filter {
      boolean apply(JSONPath var1, Object var2, Object var3, Object var4);
   }

   static class FilterGroup implements JSONPath.Filter {
      private boolean and;
      private List<JSONPath.Filter> fitlers;

      public FilterGroup(JSONPath.Filter var1, JSONPath.Filter var2, boolean var3) {
         ArrayList var4 = new ArrayList(2);
         this.fitlers = var4;
         var4.add(var1);
         this.fitlers.add(var2);
         this.and = var3;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         if (this.and) {
            Iterator var6 = this.fitlers.iterator();

            while (var6.hasNext()) {
               if (!((JSONPath.Filter)var6.next()).apply(var1, var2, var3, var4)) {
                  return false;
               }
            }

            return true;
         } else {
            Iterator var5 = this.fitlers.iterator();

            while (var5.hasNext()) {
               if (((JSONPath.Filter)var5.next()).apply(var1, var2, var3, var4)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static class FilterSegment implements JSONPath.Segment {
      private final JSONPath.Filter filter;

      public FilterSegment(JSONPath.Filter var1) {
         this.filter = var1;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (var3 == null) {
            return null;
         } else {
            JSONArray var5 = new JSONArray();
            if (var3 instanceof Iterable) {
               for (Object var4 : (Iterable)var3) {
                  if (this.filter.apply(var1, var2, var3, var4)) {
                     var5.add(var4);
                  }
               }

               return var5;
            } else {
               return this.filter.apply(var1, var2, var3, var3) ? var3 : null;
            }
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         Object var4 = var2.parse();
         var3.object = this.eval(var1, var4, var4);
      }

      public boolean remove(JSONPath var1, Object var2, Object var3) {
         if (var3 == null) {
            return false;
         } else if (var3 instanceof Iterable) {
            Iterator var4 = ((Iterable)var3).iterator();

            while (var4.hasNext()) {
               Object var5 = var4.next();
               if (this.filter.apply(var1, var2, var3, var5)) {
                  var4.remove();
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   static class FloorSegment implements JSONPath.Segment {
      public static final JSONPath.FloorSegment instance = new JSONPath.FloorSegment();

      private static Object floor(Object var0) {
         if (var0 == null) {
            return null;
         } else if (var0 instanceof Float) {
            return Math.floor((double)((Float)var0).floatValue());
         } else if (var0 instanceof Double) {
            return Math.floor((Double)var0);
         } else if (var0 instanceof BigDecimal) {
            return ((BigDecimal)var0).setScale(0, RoundingMode.FLOOR);
         } else if (!(var0 instanceof Byte)
            && !(var0 instanceof Short)
            && !(var0 instanceof Integer)
            && !(var0 instanceof Long)
            && !(var0 instanceof BigInteger)) {
            throw new UnsupportedOperationException();
         } else {
            return var0;
         }
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (var3 instanceof JSONArray) {
            var2 = (JSONArray)((JSONArray)var3).clone();

            for (int var4 = 0; var4 < var2.size(); var4++) {
               Object var5 = var2.get(var4);
               var3 = floor(var5);
               if (var3 != var5) {
                  var2.set(var4, var3);
               }
            }

            return var2;
         } else {
            return floor(var3);
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class IntBetweenSegement extends JSONPath.PropertyFilter {
      private final long endValue;
      private final boolean not;
      private final long startValue;

      public IntBetweenSegement(String var1, boolean var2, long var3, long var5, boolean var7) {
         super(var1, var2);
         this.startValue = var3;
         this.endValue = var5;
         this.not = var7;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var7 = this.get(var1, var2, var4);
         if (var7 == null) {
            return false;
         } else {
            if (var7 instanceof Number) {
               long var5 = TypeUtils.longExtractValue((Number)var7);
               if (var5 >= this.startValue && var5 <= this.endValue) {
                  return this.not ^ true;
               }
            }

            return this.not;
         }
      }
   }

   static class IntInSegement extends JSONPath.PropertyFilter {
      private final boolean not;
      private final long[] values;

      public IntInSegement(String var1, boolean var2, long[] var3, boolean var4) {
         super(var1, var2);
         this.values = var3;
         this.not = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var9 = this.get(var1, var2, var4);
         int var5 = 0;
         if (var9 == null) {
            return false;
         } else {
            if (var9 instanceof Number) {
               long var7 = TypeUtils.longExtractValue((Number)var9);
               var9 = this.values;

               for (int var6 = ((Object[])var9).length; var5 < var6; var5++) {
                  if (((Object[])var9)[var5] == var7) {
                     return this.not ^ true;
                  }
               }
            }

            return this.not;
         }
      }
   }

   static class IntObjInSegement extends JSONPath.PropertyFilter {
      private final boolean not;
      private final Long[] values;

      public IntObjInSegement(String var1, boolean var2, Long[] var3, boolean var4) {
         super(var1, var2);
         this.values = var3;
         this.not = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var10 = this.get(var1, var2, var4);
         int var5 = 0;
         byte var6 = 0;
         if (var10 == null) {
            var10 = this.values;
            int var7 = ((Object[])var10).length;

            for (int var14 = var6; var14 < var7; var14++) {
               if (((Object[])var10)[var14] == null) {
                  return this.not ^ true;
               }
            }

            return this.not;
         } else {
            if (var10 instanceof Number) {
               long var8 = TypeUtils.longExtractValue((Number)var10);
               var10 = this.values;

               for (int var15 = ((Object[])var10).length; var5 < var15; var5++) {
                  var2 = (Long)((Object[])var10)[var5];
                  if (var2 != null && var2 == var8) {
                     return this.not ^ true;
                  }
               }
            }

            return this.not;
         }
      }
   }

   static class IntOpSegement extends JSONPath.PropertyFilter {
      private final JSONPath.Operator op;
      private final long value;
      private BigDecimal valueDecimal;
      private Double valueDouble;
      private Float valueFloat;

      public IntOpSegement(String var1, boolean var2, long var3, JSONPath.Operator var5) {
         super(var1, var2);
         this.value = var3;
         this.op = var5;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var32 = this.get(var1, var2, var4);
         boolean var21 = false;
         boolean var26 = false;
         boolean var10 = false;
         boolean var23 = false;
         boolean var18 = false;
         boolean var29 = false;
         boolean var22 = false;
         boolean var11 = false;
         boolean var7 = false;
         boolean var20 = false;
         boolean var8 = false;
         boolean var12 = false;
         boolean var27 = false;
         boolean var15 = false;
         boolean var17 = false;
         boolean var6 = false;
         boolean var19 = false;
         boolean var25 = false;
         boolean var14 = false;
         boolean var28 = false;
         boolean var9 = false;
         boolean var24 = false;
         boolean var13 = false;
         boolean var16 = false;
         if (var32 == null) {
            return false;
         } else if (!(var32 instanceof Number)) {
            return false;
         } else if (var32 instanceof BigDecimal) {
            if (this.valueDecimal == null) {
               this.valueDecimal = BigDecimal.valueOf(this.value);
            }

            int var34 = this.valueDecimal.compareTo((BigDecimal)var32);
            switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
               case 1:
                  var6 = var18;
                  if (var34 == 0) {
                     var6 = true;
                  }

                  return var6;
               case 2:
                  var6 = var23;
                  if (var34 != 0) {
                     var6 = true;
                  }

                  return var6;
               case 3:
                  var6 = var10;
                  if (var34 <= 0) {
                     var6 = true;
                  }

                  return var6;
               case 4:
                  var6 = var26;
                  if (var34 < 0) {
                     var6 = true;
                  }

                  return var6;
               case 5:
                  var6 = var21;
                  if (var34 >= 0) {
                     var6 = true;
                  }

                  return var6;
               case 6:
                  var6 = var16;
                  if (var34 > 0) {
                     var6 = true;
                  }

                  return var6;
               default:
                  return false;
            }
         } else if (var32 instanceof Float) {
            if (this.valueFloat == null) {
               this.valueFloat = (float)this.value;
            }

            int var33 = this.valueFloat.compareTo((Float)var32);
            switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
               case 1:
                  var6 = var8;
                  if (var33 == 0) {
                     var6 = true;
                  }

                  return var6;
               case 2:
                  var6 = var20;
                  if (var33 != 0) {
                     var6 = true;
                  }

                  return var6;
               case 3:
                  var6 = var7;
                  if (var33 <= 0) {
                     var6 = true;
                  }

                  return var6;
               case 4:
                  var6 = var11;
                  if (var33 < 0) {
                     var6 = true;
                  }

                  return var6;
               case 5:
                  var6 = var22;
                  if (var33 >= 0) {
                     var6 = true;
                  }

                  return var6;
               case 6:
                  var6 = var29;
                  if (var33 > 0) {
                     var6 = true;
                  }

                  return var6;
               default:
                  return false;
            }
         } else if (var32 instanceof Double) {
            if (this.valueDouble == null) {
               this.valueDouble = (double)this.value;
            }

            int var5 = this.valueDouble.compareTo((Double)var32);
            switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
               case 1:
                  var6 = var19;
                  if (var5 == 0) {
                     var6 = true;
                  }

                  return var6;
               case 2:
                  if (var5 != 0) {
                     var6 = true;
                  }

                  return var6;
               case 3:
                  var6 = var17;
                  if (var5 <= 0) {
                     var6 = true;
                  }

                  return var6;
               case 4:
                  var6 = var15;
                  if (var5 < 0) {
                     var6 = true;
                  }

                  return var6;
               case 5:
                  var6 = var27;
                  if (var5 >= 0) {
                     var6 = true;
                  }

                  return var6;
               case 6:
                  var6 = var12;
                  if (var5 > 0) {
                     var6 = true;
                  }

                  return var6;
               default:
                  return false;
            }
         } else {
            long var30 = TypeUtils.longExtractValue((Number)var32);
            switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
               case 1:
                  var6 = var13;
                  if (var30 == this.value) {
                     var6 = true;
                  }

                  return var6;
               case 2:
                  var6 = var24;
                  if (var30 != this.value) {
                     var6 = true;
                  }

                  return var6;
               case 3:
                  var6 = var9;
                  if (var30 >= this.value) {
                     var6 = true;
                  }

                  return var6;
               case 4:
                  var6 = var28;
                  if (var30 > this.value) {
                     var6 = true;
                  }

                  return var6;
               case 5:
                  var6 = var14;
                  if (var30 <= this.value) {
                     var6 = true;
                  }

                  return var6;
               case 6:
                  var6 = var25;
                  if (var30 < this.value) {
                     var6 = true;
                  }

                  return var6;
               default:
                  return false;
            }
         }
      }
   }

   static class JSONPathParser {
      private static final Pattern strArrayPatternx = Pattern.compile("'\\s*,\\s*'");
      private static final String strArrayRegex = "'\\s*,\\s*'";
      private char ch;
      private boolean hasRefSegment;
      private int level;
      private final String path;
      private int pos;

      public JSONPathParser(String var1) {
         this.path = var1;
         this.next();
      }

      static boolean isDigitFirst(char var0) {
         boolean var1;
         if (var0 == '-' || var0 == '+' || var0 >= '0' && var0 <= '9') {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void accept(char var1) {
         if (this.ch == ' ') {
            this.next();
         }

         if (this.ch == var1) {
            if (!this.isEOF()) {
               this.next();
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("expect '");
            var2.append(var1);
            var2.append(", but '");
            var2.append(this.ch);
            var2.append("'");
            throw new JSONPathException(var2.toString());
         }
      }

      JSONPath.Segment buildArraySegement(String var1) {
         int var4 = var1.length();
         int var2 = 0;
         int var5 = var1.charAt(0);
         int var3 = 1;
         int var9 = var4 - 1;
         char var8 = var1.charAt(var9);
         int var6 = var1.indexOf(44);
         int var7 = var1.length();
         byte var19 = -1;
         if (var7 > 2 && var5 == 39 && var8 == '\'') {
            String var25 = var1.substring(1, var9);
            return (JSONPath.Segment)(var6 != -1 && strArrayPatternx.matcher(var1).find()
               ? new JSONPath.MultiPropertySegment(var25.split("'\\s*,\\s*'"))
               : new JSONPath.PropertySegment(var25, false));
         } else {
            var5 = var1.indexOf(58);
            if (var6 == -1 && var5 == -1) {
               if (TypeUtils.isNumber(var1)) {
                  try {
                     return new JSONPath.ArrayAccessSegment(Integer.parseInt(var1));
                  } catch (NumberFormatException var12) {
                     return new JSONPath.PropertySegment(var1, false);
                  }
               } else {
                  String var24 = var1;
                  if (var1.charAt(0) == '"') {
                     var24 = var1;
                     if (var1.charAt(var1.length() - 1) == '"') {
                        var24 = var1.substring(1, var1.length() - 1);
                     }
                  }

                  return new JSONPath.PropertySegment(var24, false);
               }
            } else if (var6 == -1) {
               if (var5 != -1) {
                  String[] var23 = var1.split(":");
                  var5 = var23.length;
                  int[] var14 = new int[var5];

                  for (int var17 = 0; var17 < var23.length; var17++) {
                     String var11 = var23[var17];
                     if (var11.length() == 0) {
                        if (var17 != 0) {
                           throw new UnsupportedOperationException();
                        }

                        var14[var17] = 0;
                     } else {
                        var14[var17] = Integer.parseInt(var11);
                     }
                  }

                  var6 = var14[0];
                  var2 = var19;
                  if (var5 > 1) {
                     var2 = var14[1];
                  }

                  if (var5 == 3) {
                     var3 = var14[2];
                  }

                  if (var2 >= 0 && var2 < var6) {
                     StringBuilder var16 = new StringBuilder();
                     var16.append("end must greater than or equals start. start ");
                     var16.append(var6);
                     var16.append(",  end ");
                     var16.append(var2);
                     throw new UnsupportedOperationException(var16.toString());
                  } else if (var3 > 0) {
                     return new JSONPath.RangeSegment(var6, var2, var3);
                  } else {
                     StringBuilder var15 = new StringBuilder();
                     var15.append("step must greater than zero : ");
                     var15.append(var3);
                     throw new UnsupportedOperationException(var15.toString());
                  }
               } else {
                  throw new UnsupportedOperationException();
               }
            } else {
               String[] var13 = var1.split(",");

               int[] var10;
               for (var10 = new int[var13.length]; var2 < var13.length; var2++) {
                  var10[var2] = Integer.parseInt(var13[var2]);
               }

               return new JSONPath.MultiIndexSegment(var10);
            }
         }
      }

      public JSONPath.Segment[] explain() {
         String var2 = this.path;
         if (var2 != null && var2.length() != 0) {
            JSONPath.Segment[] var7 = new JSONPath.Segment[8];

            while (true) {
               JSONPath.Segment var4 = this.readSegement();
               if (var4 == null) {
                  int var6 = this.level;
                  if (var6 == var7.length) {
                     return var7;
                  }

                  JSONPath.Segment[] var9 = new JSONPath.Segment[var6];
                  System.arraycopy(var7, 0, var9, 0, var6);
                  return var9;
               }

               if (var4 instanceof JSONPath.PropertySegment) {
                  JSONPath.PropertySegment var3 = (JSONPath.PropertySegment)var4;
                  if (!var3.deep && var3.propertyName.equals("*")) {
                     continue;
                  }
               }

               int var1 = this.level;
               JSONPath.Segment[] var8 = var7;
               if (var1 == var7.length) {
                  var8 = new JSONPath.Segment[var1 * 3 / 2];
                  System.arraycopy(var7, 0, var8, 0, var1);
               }

               var1 = this.level++;
               var8[var1] = var4;
               var7 = var8;
            }
         } else {
            throw new IllegalArgumentException();
         }
      }

      JSONPath.Filter filterRest(JSONPath.Filter var1) {
         char var3 = this.ch;
         boolean var2 = true;
         boolean var4;
         if (var3 == '&') {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var3 != '&' || this.getNextChar() != '&') {
            if (this.ch != '|') {
               return var1;
            }

            if (this.getNextChar() != '|') {
               return var1;
            }
         }

         this.next();
         this.next();
         if (this.ch == '(') {
            this.next();
         } else {
            var2 = false;
         }

         while (this.ch == ' ') {
            this.next();
         }

         JSONPath.FilterGroup var5 = new JSONPath.FilterGroup(var1, (JSONPath.Filter)this.parseArrayAccessFilter(false), var4);
         if (var2 && this.ch == ')') {
            this.next();
         }

         return var5;
      }

      char getNextChar() {
         return this.path.charAt(this.pos);
      }

      boolean isEOF() {
         boolean var1;
         if (this.pos >= this.path.length()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void next() {
         String var2 = this.path;
         int var1 = this.pos++;
         this.ch = var2.charAt(var1);
      }

      JSONPath.Segment parseArrayAccess(boolean var1) {
         Object var2 = this.parseArrayAccessFilter(var1);
         return (JSONPath.Segment)(var2 instanceof JSONPath.Segment ? (JSONPath.Segment)var2 : new JSONPath.FilterSegment((JSONPath.Filter)var2));
      }

      Object parseArrayAccessFilter(boolean var1) {
         if (var1) {
            this.accept('[');
         }

         int var6;
         boolean var7;
         if (this.ch == '?') {
            this.next();
            this.accept('(');

            for (var6 = 1; this.ch == '('; var6++) {
               this.next();
            }

            var7 = true;
         } else {
            var6 = 0;
            var7 = false;
         }

         this.skipWhitespace();
         if (!var7 && !IOUtils.firstIdentifier(this.ch) && !Character.isJavaIdentifierStart(this.ch)) {
            char var9 = this.ch;
            if (var9 != '\\' && var9 != '@') {
               int var55 = this.pos;

               while (true) {
                  char var46 = this.ch;
                  if (var46 == ']' || var46 == '/' || this.isEOF()) {
                     break;
                  }

                  var46 = this.ch;
                  if (var46 == '.' && !var7 && !var7 && var9 != '\'') {
                     break;
                  }

                  if (var46 == '\\') {
                     this.next();
                  }

                  this.next();
               }

               label533: {
                  if (var1) {
                     var6 = this.pos;
                  } else {
                     char var49 = this.ch;
                     if (var49 != '/' && var49 != '.') {
                        var6 = this.pos;
                        break label533;
                     }

                     var6 = this.pos;
                  }

                  var6--;
               }

               String var108 = this.path.substring(var55 - 1, var6);
               String var83 = var108;
               if (var108.indexOf(92) != 0) {
                  StringBuilder var84 = new StringBuilder(var108.length());

                  for (int var51 = 0; var51 < var108.length(); var51++) {
                     char var23 = var108.charAt(var51);
                     if (var23 == '\\' && var51 < var108.length() - 1) {
                        var55 = var51 + 1;
                        char var3 = var108.charAt(var55);
                        if (var3 == '@' || var23 == '\\' || var23 == '"') {
                           var84.append(var3);
                           var51 = var55;
                           continue;
                        }
                     }

                     var84.append(var23);
                  }

                  var83 = var84.toString();
               }

               if (var83.indexOf("\\.") == -1) {
                  JSONPath.Segment var86 = this.buildArraySegement(var83);
                  if (var1 && !this.isEOF()) {
                     this.accept(']');
                  }

                  return var86;
               }

               if (var9 == '\'' && var83.length() > 2 && var83.charAt(var83.length() - 1) == var9) {
                  var83 = var83.substring(1, var83.length() - 1);
               } else {
                  var108 = var83.replaceAll("\\\\\\.", "\\.");
                  var83 = var108;
                  if (var108.indexOf("\\-") != -1) {
                     var83 = var108.replaceAll("\\\\-", "-");
                  }
               }

               if (var7) {
                  this.accept(')');
               }

               return new JSONPath.PropertySegment(var83, false);
            }
         }

         if (this.ch == '@') {
            this.next();
            this.accept('.');
         }

         String var20 = this.readName();
         this.skipWhitespace();
         if (var7 && this.ch == ')') {
            this.next();
            JSONPath.NotNullSegement var107 = new JSONPath.NotNullSegement(var20, false);

            while (true) {
               char var45 = this.ch;
               if (var45 != ' ') {
                  Object var82;
                  label557: {
                     if (var45 != '&') {
                        var82 = var107;
                        if (var45 != '|') {
                           break label557;
                        }
                     }

                     var82 = this.filterRest(var107);
                  }

                  if (var1) {
                     this.accept(']');
                  }

                  return var82;
               }

               this.next();
            }
         } else if (!var1 || this.ch != ']') {
            this.skipWhitespace();
            boolean var12;
            if (this.ch == '(') {
               this.next();
               this.accept(')');
               this.skipWhitespace();
               var12 = true;
            } else {
               var12 = false;
            }

            JSONPath.Operator var18 = this.readOp();
            this.skipWhitespace();
            if (var18 != JSONPath.Operator.BETWEEN && var18 != JSONPath.Operator.NOT_BETWEEN) {
               if (var18 != JSONPath.Operator.IN && var18 != JSONPath.Operator.NOT_IN) {
                  char var2 = this.ch;
                  if (var2 == '\'' || var2 == '"') {
                     String var103 = this.readString();
                     Object var77;
                     if (var18 == JSONPath.Operator.RLIKE) {
                        var77 = new JSONPath.RlikeSegement(var20, var12, var103, false);
                     } else if (var18 == JSONPath.Operator.NOT_RLIKE) {
                        var77 = new JSONPath.RlikeSegement(var20, var12, var103, true);
                     } else {
                        label837: {
                           var77 = var103;
                           if (var18 != JSONPath.Operator.LIKE) {
                              if (var18 != JSONPath.Operator.NOT_LIKE) {
                                 var77 = new JSONPath.StringOpSegement(var20, var12, var103, var18);
                                 break label837;
                              }

                              var77 = var103;
                           }

                           while (var77.indexOf("%%") != -1) {
                              var77 = var77.replaceAll("%%", "%");
                           }

                           boolean var58;
                           if (var18 == JSONPath.Operator.NOT_LIKE) {
                              var58 = true;
                           } else {
                              var58 = false;
                           }

                           var6 = var77.indexOf(37);
                           if (var6 == -1) {
                              JSONPath.Operator var104;
                              if (var18 == JSONPath.Operator.LIKE) {
                                 var104 = JSONPath.Operator.EQ;
                              } else {
                                 var104 = JSONPath.Operator.NE;
                              }

                              var77 = new JSONPath.StringOpSegement(var20, var12, var77, var104);
                           } else {
                              label852: {
                                 var113 = var77.split("%");
                                 if (var6 == 0) {
                                    if (var77.charAt(var77.length() - 1) != '%') {
                                       var103 = var113[var113.length - 1];
                                       if (var113.length > 2) {
                                          var6 = var113.length - 2;
                                          String[] var81 = new String[var6];
                                          System.arraycopy(var113, 1, var81, 0, var6);
                                          var113 = var81;
                                          var77 = null;
                                       } else {
                                          var77 = null;
                                          var113 = null;
                                       }
                                       break label852;
                                    }

                                    var6 = var113.length - 1;
                                    String[] var80 = new String[var6];
                                    System.arraycopy(var113, 1, var80, 0, var6);
                                    var113 = var80;
                                 } else {
                                    label848: {
                                       if (var77.charAt(var77.length() - 1) == '%') {
                                          if (var113.length != 1) {
                                             break label848;
                                          }

                                          var77 = var113[0];
                                       } else {
                                          if (var113.length != 1) {
                                             if (var113.length == 2) {
                                                var77 = var113[0];
                                                var103 = var113[1];
                                                var113 = null;
                                             } else {
                                                var77 = var113[0];
                                                var103 = var113[var113.length - 1];
                                                var6 = var113.length - 2;
                                                String[] var19 = new String[var6];
                                                System.arraycopy(var113, 1, var19, 0, var6);
                                                var113 = var19;
                                             }
                                             break label852;
                                          }

                                          var77 = var113[0];
                                       }

                                       var103 = null;
                                       var113 = null;
                                       break label852;
                                    }
                                 }

                                 var77 = null;
                                 var103 = null;
                              }

                              var77 = new JSONPath.MatchSegement(var20, var12, var77, var103, var113, var58);
                           }
                        }
                     }

                     while (true) {
                        char var44 = this.ch;
                        if (var44 != ' ') {
                           label657: {
                              if (var44 != '&') {
                                 var103 = var77;
                                 if (var44 != '|') {
                                    break label657;
                                 }
                              }

                              var103 = this.filterRest(var77);
                           }

                           if (var7) {
                              this.accept(')');
                           }

                           if (var1) {
                              this.accept(']');
                           }

                           return var103;
                        }

                        this.next();
                     }
                  } else if (isDigitFirst(var2)) {
                     long var59 = this.readLongValue();
                     double var4;
                     if (this.ch == '.') {
                        var4 = this.readDoubleValue(var59);
                     } else {
                        var4 = 0.0;
                     }

                     Object var76;
                     if (var4 == 0.0) {
                        var76 = new JSONPath.IntOpSegement(var20, var12, var59, var18);
                     } else {
                        var76 = new JSONPath.DoubleOpSegement(var20, var12, var4, var18);
                     }

                     while (true) {
                        char var54 = this.ch;
                        if (var54 != ' ') {
                           if (var6 > 1 && var54 == ')') {
                              this.next();
                           }

                           Object var102;
                           label583: {
                              char var39 = this.ch;
                              if (var39 != '&') {
                                 var102 = var76;
                                 if (var39 != '|') {
                                    break label583;
                                 }
                              }

                              var102 = this.filterRest((JSONPath.Filter)var76);
                           }

                           if (var7) {
                              this.accept(')');
                           }

                           if (var1) {
                              this.accept(']');
                           }

                           return var102;
                        }

                        this.next();
                     }
                  } else {
                     char var34 = this.ch;
                     if (var34 == '$') {
                        JSONPath.RefOpSegement var75 = new JSONPath.RefOpSegement(var20, var12, this.readSegement(), var18);
                        this.hasRefSegment = true;

                        while (this.ch == ' ') {
                           this.next();
                        }

                        if (var7) {
                           this.accept(')');
                        }

                        if (var1) {
                           this.accept(']');
                        }

                        return var75;
                     } else if (var34 == '/') {
                        StringBuilder var73 = new StringBuilder();

                        while (true) {
                           this.next();
                           var2 = this.ch;
                           if (var2 == '/') {
                              this.next();
                              byte var38;
                              if (this.ch == 'i') {
                                 this.next();
                                 var38 = 2;
                              } else {
                                 var38 = 0;
                              }

                              JSONPath.RegMatchSegement var74 = new JSONPath.RegMatchSegement(var20, var12, Pattern.compile(var73.toString(), var38), var18);
                              if (var7) {
                                 this.accept(')');
                              }

                              if (var1) {
                                 this.accept(']');
                              }

                              return var74;
                           }

                           if (var2 == '\\') {
                              this.next();
                              var73.append(this.ch);
                           } else {
                              var73.append(var2);
                           }
                        }
                     } else {
                        if (var34 == 'n') {
                           if ("null".equals(this.readName())) {
                              Object var70;
                              if (var18 == JSONPath.Operator.EQ) {
                                 var70 = new JSONPath.NullSegement(var20, var12);
                              } else if (var18 == JSONPath.Operator.NE) {
                                 var70 = new JSONPath.NotNullSegement(var20, var12);
                              } else {
                                 var70 = null;
                              }

                              Object var99 = var70;
                              if (var70 != null) {
                                 while (true) {
                                    var34 = this.ch;
                                    if (var34 != ' ') {
                                       if (var34 != '&') {
                                          var99 = var70;
                                          if (var34 != '|') {
                                             break;
                                          }
                                       }

                                       var99 = this.filterRest((JSONPath.Filter)var70);
                                       break;
                                    }

                                    this.next();
                                 }
                              }

                              if (var7) {
                                 this.accept(')');
                              }

                              this.accept(']');
                              if (var99 != null) {
                                 return var99;
                              }

                              throw new UnsupportedOperationException();
                           }
                        } else if (var34 == 't') {
                           if ("true".equals(this.readName())) {
                              JSONPath.ValueSegment var71;
                              if (var18 == JSONPath.Operator.EQ) {
                                 var71 = new JSONPath.ValueSegment(var20, var12, Boolean.TRUE, true);
                              } else if (var18 == JSONPath.Operator.NE) {
                                 var71 = new JSONPath.ValueSegment(var20, var12, Boolean.TRUE, false);
                              } else {
                                 var71 = null;
                              }

                              Object var100 = var71;
                              if (var71 != null) {
                                 while (true) {
                                    var34 = this.ch;
                                    if (var34 != ' ') {
                                       if (var34 != '&') {
                                          var100 = var71;
                                          if (var34 != '|') {
                                             break;
                                          }
                                       }

                                       var100 = this.filterRest(var71);
                                       break;
                                    }

                                    this.next();
                                 }
                              }

                              if (var7) {
                                 this.accept(')');
                              }

                              this.accept(']');
                              if (var100 != null) {
                                 return var100;
                              }

                              throw new UnsupportedOperationException();
                           }
                        } else if (var34 == 'f' && "false".equals(this.readName())) {
                           JSONPath.ValueSegment var72;
                           if (var18 == JSONPath.Operator.EQ) {
                              var72 = new JSONPath.ValueSegment(var20, var12, Boolean.FALSE, true);
                           } else if (var18 == JSONPath.Operator.NE) {
                              var72 = new JSONPath.ValueSegment(var20, var12, Boolean.FALSE, false);
                           } else {
                              var72 = null;
                           }

                           Object var101 = var72;
                           if (var72 != null) {
                              while (true) {
                                 var34 = this.ch;
                                 if (var34 != ' ') {
                                    if (var34 != '&') {
                                       var101 = var72;
                                       if (var34 != '|') {
                                          break;
                                       }
                                    }

                                    var101 = this.filterRest(var72);
                                    break;
                                 }

                                 this.next();
                              }
                           }

                           if (var7) {
                              this.accept(')');
                           }

                           this.accept(']');
                           if (var101 != null) {
                              return var101;
                           }

                           throw new UnsupportedOperationException();
                        }

                        throw new UnsupportedOperationException();
                     }
                  }
               } else {
                  boolean var13;
                  if (var18 == JSONPath.Operator.NOT_IN) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  this.accept('(');
                  JSONArray var61 = new JSONArray();
                  var61.add(this.readValue());

                  while (true) {
                     this.skipWhitespace();
                     if (this.ch != ',') {
                        Iterator var88 = var61.iterator();
                        int var25 = 1;
                        int var8 = 1;
                        boolean var57 = true;

                        while (var88.hasNext()) {
                           var18 = (JSONPath.Operator)var88.next();
                           if (var18 == null) {
                              if (var25) {
                                 var25 = 0;
                              }
                           } else {
                              Class var111 = var18.getClass();
                              boolean var11 = (boolean)var25;
                              boolean var10 = var57;
                              if (var25) {
                                 var11 = (boolean)var25;
                                 var10 = var57;
                                 if (var111 != Byte.class) {
                                    var11 = (boolean)var25;
                                    var10 = var57;
                                    if (var111 != Short.class) {
                                       var11 = (boolean)var25;
                                       var10 = var57;
                                       if (var111 != Integer.class) {
                                          var11 = (boolean)var25;
                                          var10 = var57;
                                          if (var111 != Long.class) {
                                             var11 = false;
                                             var10 = false;
                                          }
                                       }
                                    }
                                 }
                              }

                              var25 = var11;
                              var57 = var10;
                              if (var8) {
                                 var25 = var11;
                                 var57 = var10;
                                 if (var111 != String.class) {
                                    var8 = 0;
                                    var25 = var11;
                                    var57 = var10;
                                 }
                              }
                           }
                        }

                        if (var61.size() == 1 && var61.get(0) == null) {
                           Object var69;
                           if (var13) {
                              var69 = new JSONPath.NotNullSegement(var20, var12);
                           } else {
                              var69 = new JSONPath.NullSegement(var20, var12);
                           }

                           while (true) {
                              var25 = this.ch;
                              if (var25 != ' ') {
                                 label700: {
                                    if (var25 != '&') {
                                       var98 = var69;
                                       if (var25 != '|') {
                                          break label700;
                                       }
                                    }

                                    var98 = this.filterRest((JSONPath.Filter)var69);
                                 }

                                 this.accept(')');
                                 if (var7) {
                                    this.accept(')');
                                 }

                                 if (var1) {
                                    this.accept(']');
                                 }

                                 return var98;
                              }

                              this.next();
                           }
                        } else if (var25) {
                           if (var61.size() == 1) {
                              long var14 = TypeUtils.longExtractValue((Number)var61.get(0));
                              JSONPath.Operator var67;
                              if (var13) {
                                 var67 = JSONPath.Operator.NE;
                              } else {
                                 var67 = JSONPath.Operator.EQ;
                              }

                              JSONPath.IntOpSegement var97 = new JSONPath.IntOpSegement(var20, var12, var14, var67);

                              while (true) {
                                 var25 = this.ch;
                                 if (var25 != ' ') {
                                    label713: {
                                       if (var25 != '&') {
                                          var68 = var97;
                                          if (var25 != '|') {
                                             break label713;
                                          }
                                       }

                                       var68 = this.filterRest(var97);
                                    }

                                    this.accept(')');
                                    if (var7) {
                                       this.accept(')');
                                    }

                                    if (var1) {
                                       this.accept(']');
                                    }

                                    return var68;
                                 }

                                 this.next();
                              }
                           } else {
                              var8 = var61.size();
                              long[] var95 = new long[var8];

                              for (int var30 = 0; var30 < var8; var30++) {
                                 var95[var30] = TypeUtils.longExtractValue((Number)var61.get(var30));
                              }

                              JSONPath.IntInSegement var96 = new JSONPath.IntInSegement(var20, var12, var95, var13);

                              while (true) {
                                 var25 = this.ch;
                                 if (var25 != ' ') {
                                    label726: {
                                       if (var25 != '&') {
                                          var66 = var96;
                                          if (var25 != '|') {
                                             break label726;
                                          }
                                       }

                                       var66 = this.filterRest(var96);
                                    }

                                    this.accept(')');
                                    if (var7) {
                                       this.accept(')');
                                    }

                                    if (var1) {
                                       this.accept(']');
                                    }

                                    return var66;
                                 }

                                 this.next();
                              }
                           }
                        } else if (var8) {
                           if (var61.size() == 1) {
                              String var93 = (String)var61.get(0);
                              JSONPath.Operator var64;
                              if (var13) {
                                 var64 = JSONPath.Operator.NE;
                              } else {
                                 var64 = JSONPath.Operator.EQ;
                              }

                              JSONPath.StringOpSegement var94 = new JSONPath.StringOpSegement(var20, var12, var93, var64);

                              while (true) {
                                 var25 = this.ch;
                                 if (var25 != ' ') {
                                    label745: {
                                       if (var25 != '&') {
                                          var65 = var94;
                                          if (var25 != '|') {
                                             break label745;
                                          }
                                       }

                                       var65 = this.filterRest(var94);
                                    }

                                    this.accept(')');
                                    if (var7) {
                                       this.accept(')');
                                    }

                                    if (var1) {
                                       this.accept(']');
                                    }

                                    return var65;
                                 }

                                 this.next();
                              }
                           } else {
                              String[] var91 = new String[var61.size()];
                              var61.toArray(var91);
                              JSONPath.StringInSegement var92 = new JSONPath.StringInSegement(var20, var12, var91, var13);

                              while (true) {
                                 var25 = this.ch;
                                 if (var25 != ' ') {
                                    label758: {
                                       if (var25 != '&') {
                                          var63 = var92;
                                          if (var25 != '|') {
                                             break label758;
                                          }
                                       }

                                       var63 = this.filterRest(var92);
                                    }

                                    this.accept(')');
                                    if (var7) {
                                       this.accept(')');
                                    }

                                    if (var1) {
                                       this.accept(']');
                                    }

                                    return var63;
                                 }

                                 this.next();
                              }
                           }
                        } else {
                           var25 = 0;
                           if (!var57) {
                              throw new UnsupportedOperationException();
                           } else {
                              var8 = var61.size();

                              for (var112 = new Long[var8]; var25 < var8; var25++) {
                                 Number var89 = (Number)var61.get(var25);
                                 if (var89 != null) {
                                    var112[var25] = TypeUtils.longExtractValue(var89);
                                 }
                              }

                              JSONPath.IntObjInSegement var90 = new JSONPath.IntObjInSegement(var20, var12, var112, var13);

                              while (true) {
                                 char var27 = this.ch;
                                 if (var27 != ' ') {
                                    label772: {
                                       if (var27 != '&') {
                                          var62 = var90;
                                          if (var27 != '|') {
                                             break label772;
                                          }
                                       }

                                       var62 = this.filterRest(var90);
                                    }

                                    this.accept(')');
                                    if (var7) {
                                       this.accept(')');
                                    }

                                    if (var1) {
                                       this.accept(']');
                                    }

                                    return var62;
                                 }

                                 this.next();
                              }
                           }
                        }
                     }

                     this.next();
                     var61.add(this.readValue());
                  }
               }
            } else {
               if (var18 == JSONPath.Operator.NOT_BETWEEN) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               Object var87 = this.readValue();
               if ("and".equalsIgnoreCase(this.readName())) {
                  Object var60 = this.readValue();
                  if (var87 == null || var60 == null) {
                     throw new JSONPathException(this.path);
                  } else if (JSONPath.isInt(var87.getClass()) && JSONPath.isInt(var60.getClass())) {
                     return new JSONPath.IntBetweenSegement(
                        var20, var12, TypeUtils.longExtractValue((Number)var87), TypeUtils.longExtractValue((Number)var60), var1
                     );
                  } else {
                     throw new JSONPathException(this.path);
                  }
               } else {
                  throw new JSONPathException(this.path);
               }
            }
         } else if (this.isEOF() && var20.equals("last")) {
            return new JSONPath.MultiIndexSegment(new int[]{-1});
         } else {
            this.next();
            JSONPath.NotNullSegement var17 = new JSONPath.NotNullSegement(var20, false);

            while (true) {
               char var24 = this.ch;
               if (var24 != ' ') {
                  Object var16;
                  label571: {
                     if (var24 != '&') {
                        var16 = var17;
                        if (var24 != '|') {
                           break label571;
                        }
                     }

                     var16 = this.filterRest(var17);
                  }

                  this.accept(')');
                  if (var7) {
                     this.accept(')');
                  }

                  if (var1) {
                     this.accept(']');
                  }

                  return var16;
               }

               this.next();
            }
         }
      }

      protected double readDoubleValue(long var1) {
         int var3 = this.pos;
         this.next();

         while (true) {
            int var4 = this.ch;
            if (var4 < 48 || var4 > 57) {
               var4 = this.pos;
               return Double.parseDouble(this.path.substring(var3 - 1, var4 - 1)) + (double)var1;
            }

            this.next();
         }
      }

      protected long readLongValue() {
         int var1 = this.pos;
         int var2 = this.ch;
         if (var2 == 43 || var2 == 45) {
            this.next();
         }

         while (true) {
            var2 = this.ch;
            if (var2 < '0' || var2 > '9') {
               var2 = this.pos;
               return Long.parseLong(this.path.substring(var1 - 1, var2 - 1));
            }

            this.next();
         }
      }

      String readName() {
         this.skipWhitespace();
         char var1 = this.ch;
         if (var1 != '\\' && !Character.isJavaIdentifierStart(var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("illeal jsonpath syntax. ");
            var4.append(this.path);
            throw new JSONPathException(var4.toString());
         } else {
            StringBuilder var2 = new StringBuilder();

            while (!this.isEOF()) {
               var1 = this.ch;
               if (var1 == '\\') {
                  this.next();
                  var2.append(this.ch);
                  if (this.isEOF()) {
                     return var2.toString();
                  }

                  this.next();
               } else {
                  if (!Character.isJavaIdentifierPart(var1)) {
                     break;
                  }

                  var2.append(this.ch);
                  this.next();
               }
            }

            if (this.isEOF() && Character.isJavaIdentifierPart(this.ch)) {
               var2.append(this.ch);
            }

            return var2.toString();
         }
      }

      protected JSONPath.Operator readOp() {
         char var1 = this.ch;
         JSONPath.Operator var3;
         if (var1 == '=') {
            this.next();
            var1 = this.ch;
            if (var1 == '~') {
               this.next();
               var3 = JSONPath.Operator.REG_MATCH;
            } else if (var1 == '=') {
               this.next();
               var3 = JSONPath.Operator.EQ;
            } else {
               var3 = JSONPath.Operator.EQ;
            }
         } else if (var1 == '!') {
            this.next();
            this.accept('=');
            var3 = JSONPath.Operator.NE;
         } else if (var1 == '<') {
            this.next();
            if (this.ch == '=') {
               this.next();
               var3 = JSONPath.Operator.LE;
            } else {
               var3 = JSONPath.Operator.LT;
            }
         } else if (var1 == '>') {
            this.next();
            if (this.ch == '=') {
               this.next();
               var3 = JSONPath.Operator.GE;
            } else {
               var3 = JSONPath.Operator.GT;
            }
         } else {
            var3 = null;
         }

         JSONPath.Operator var2 = var3;
         if (var3 == null) {
            String var5 = this.readName();
            if ("not".equalsIgnoreCase(var5)) {
               this.skipWhitespace();
               String var6 = this.readName();
               if ("like".equalsIgnoreCase(var6)) {
                  var2 = JSONPath.Operator.NOT_LIKE;
               } else if ("rlike".equalsIgnoreCase(var6)) {
                  var2 = JSONPath.Operator.NOT_RLIKE;
               } else if ("in".equalsIgnoreCase(var6)) {
                  var2 = JSONPath.Operator.NOT_IN;
               } else {
                  if (!"between".equalsIgnoreCase(var6)) {
                     throw new UnsupportedOperationException();
                  }

                  var2 = JSONPath.Operator.NOT_BETWEEN;
               }
            } else if ("nin".equalsIgnoreCase(var5)) {
               var2 = JSONPath.Operator.NOT_IN;
            } else if ("like".equalsIgnoreCase(var5)) {
               var2 = JSONPath.Operator.LIKE;
            } else if ("rlike".equalsIgnoreCase(var5)) {
               var2 = JSONPath.Operator.RLIKE;
            } else if ("in".equalsIgnoreCase(var5)) {
               var2 = JSONPath.Operator.IN;
            } else {
               if (!"between".equalsIgnoreCase(var5)) {
                  throw new UnsupportedOperationException();
               }

               var2 = JSONPath.Operator.BETWEEN;
            }
         }

         return var2;
      }

      JSONPath.Segment readSegement() {
         int var3 = this.level;
         boolean var2 = true;
         if (var3 == 0 && this.path.length() == 1) {
            if (isDigitFirst(this.ch)) {
               return new JSONPath.ArrayAccessSegment(this.ch - '0');
            }

            char var1 = this.ch;
            if (var1 >= 'a' && var1 <= 'z' || var1 >= 'A' && var1 <= 'Z') {
               return new JSONPath.PropertySegment(Character.toString(var1), false);
            }
         }

         while (!this.isEOF()) {
            this.skipWhitespace();
            int var8 = this.ch;
            if (var8 != 36) {
               if (var8 != 46 && var8 != 47) {
                  if (var8 == 91) {
                     return this.parseArrayAccess(true);
                  }

                  if (this.level == 0) {
                     return new JSONPath.PropertySegment(this.readName(), false);
                  }

                  if (var8 == 63) {
                     return new JSONPath.FilterSegment((JSONPath.Filter)this.parseArrayAccessFilter(false));
                  }

                  StringBuilder var12 = new StringBuilder();
                  var12.append("not support jsonpath : ");
                  var12.append(this.path);
                  throw new JSONPathException(var12.toString());
               }

               this.next();
               boolean var5;
               if (var8 == 46 && this.ch == '.') {
                  this.next();
                  var8 = this.path.length();
                  int var4 = this.pos;
                  if (var8 > var4 + 3
                     && this.ch == '['
                     && this.path.charAt(var4) == '*'
                     && this.path.charAt(this.pos + 1) == ']'
                     && this.path.charAt(this.pos + 2) == '.') {
                     this.next();
                     this.next();
                     this.next();
                     this.next();
                  }

                  var5 = true;
               } else {
                  var5 = false;
               }

               char var7 = this.ch;
               if (var7 == '*' || var5 && var7 == '[') {
                  if (var7 != '[') {
                     var2 = false;
                  }

                  if (!this.isEOF()) {
                     this.next();
                  }

                  if (var5) {
                     if (var2) {
                        return JSONPath.WildCardSegment.instance_deep_objectOnly;
                     }

                     return JSONPath.WildCardSegment.instance_deep;
                  }

                  return JSONPath.WildCardSegment.instance;
               }

               if (isDigitFirst(var7)) {
                  return this.parseArrayAccess(false);
               }

               String var6 = this.readName();
               if (this.ch == '(') {
                  this.next();
                  if (this.ch == ')') {
                     if (!this.isEOF()) {
                        this.next();
                     }

                     if (!"size".equals(var6) && !"length".equals(var6)) {
                        if ("max".equals(var6)) {
                           return JSONPath.MaxSegment.instance;
                        }

                        if ("min".equals(var6)) {
                           return JSONPath.MinSegment.instance;
                        }

                        if ("keySet".equals(var6)) {
                           return JSONPath.KeySetSegment.instance;
                        }

                        if ("type".equals(var6)) {
                           return JSONPath.TypeSegment.instance;
                        }

                        if ("floor".equals(var6)) {
                           return JSONPath.FloorSegment.instance;
                        }

                        StringBuilder var11 = new StringBuilder();
                        var11.append("not support jsonpath : ");
                        var11.append(this.path);
                        throw new JSONPathException(var11.toString());
                     }

                     return JSONPath.SizeSegment.instance;
                  }

                  StringBuilder var10 = new StringBuilder();
                  var10.append("not support jsonpath : ");
                  var10.append(this.path);
                  throw new JSONPathException(var10.toString());
               }

               return new JSONPath.PropertySegment(var6, var5);
            }

            this.next();
            this.skipWhitespace();
            if (this.ch == '?') {
               return new JSONPath.FilterSegment((JSONPath.Filter)this.parseArrayAccessFilter(false));
            }
         }

         return null;
      }

      String readString() {
         char var1 = this.ch;
         this.next();
         int var3 = this.pos;

         while (this.ch != var1 && !this.isEOF()) {
            this.next();
         }

         String var4 = this.path;
         int var2;
         if (this.isEOF()) {
            var2 = this.pos;
         } else {
            var2 = this.pos - 1;
         }

         var4 = var4.substring(var3 - 1, var2);
         this.accept(var1);
         return var4;
      }

      protected Object readValue() {
         this.skipWhitespace();
         if (isDigitFirst(this.ch)) {
            return this.readLongValue();
         } else {
            char var1 = this.ch;
            if (var1 == '"' || var1 == '\'') {
               return this.readString();
            } else if (var1 != 'n') {
               throw new UnsupportedOperationException();
            } else if ("null".equals(this.readName())) {
               return null;
            } else {
               throw new JSONPathException(this.path);
            }
         }
      }

      public final void skipWhitespace() {
         while (true) {
            char var1 = this.ch;
            if (var1 > ' ' || var1 != ' ' && var1 != '\r' && var1 != '\n' && var1 != '\t' && var1 != '\f' && var1 != '\b') {
               return;
            }

            this.next();
         }
      }
   }

   static class KeySetSegment implements JSONPath.Segment {
      public static final JSONPath.KeySetSegment instance = new JSONPath.KeySetSegment();

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         return var1.evalKeySet(var3);
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class MatchSegement extends JSONPath.PropertyFilter {
      private final String[] containsValues;
      private final String endsWithValue;
      private final int minLength;
      private final boolean not;
      private final String startsWithValue;

      public MatchSegement(String var1, boolean var2, String var3, String var4, String[] var5, boolean var6) {
         super(var1, var2);
         this.startsWithValue = var3;
         this.endsWithValue = var4;
         this.containsValues = var5;
         this.not = var6;
         int var9 = 0;
         int var8;
         if (var3 != null) {
            var8 = var3.length() + 0;
         } else {
            var8 = 0;
         }

         int var7 = var8;
         if (var4 != null) {
            var7 = var8 + var4.length();
         }

         var8 = var7;
         if (var5 != null) {
            int var10 = var5.length;

            while (true) {
               var8 = var7;
               if (var9 >= var10) {
                  break;
               }

               var7 += var5[var9].length();
               var9++;
            }
         }

         this.minLength = var8;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         String var9 = (String)this.get(var1, var2, var4);
         byte var7 = 0;
         if (var9 == null) {
            return false;
         } else {
            var9 = var9.toString();
            if (var9.length() < this.minLength) {
               return this.not;
            } else {
               var2 = this.startsWithValue;
               int var5;
               if (var2 != null) {
                  if (!var9.startsWith(var2)) {
                     return this.not;
                  }

                  var5 = this.startsWithValue.length() + 0;
               } else {
                  var5 = 0;
               }

               var3 = this.containsValues;
               if (var3 != null) {
                  int var8 = var3.length;
                  int var6 = var5;

                  for (int var15 = var7; var15 < var8; var15++) {
                     var2 = var3[var15];
                     var6 = var9.indexOf(var2, var6);
                     if (var6 == -1) {
                        return this.not;
                     }

                     var6 += var2.length();
                  }
               }

               var2 = this.endsWithValue;
               return var2 != null && !var9.endsWith(var2) ? this.not : this.not ^ true;
            }
         }
      }
   }

   static class MaxSegment implements JSONPath.Segment {
      public static final JSONPath.MaxSegment instance = new JSONPath.MaxSegment();

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (!(var3 instanceof Collection)) {
            throw new UnsupportedOperationException();
         } else {
            var3 = ((Collection)var3).iterator();
            Object var4 = null;

            while (var3.hasNext()) {
               var2 = var3.next();
               if (var2 != null && (var4 == null || JSONPath.compare(var4, var2) < 0)) {
                  var4 = var2;
               }
            }

            return var4;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class MinSegment implements JSONPath.Segment {
      public static final JSONPath.MinSegment instance = new JSONPath.MinSegment();

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (!(var3 instanceof Collection)) {
            throw new UnsupportedOperationException();
         } else {
            var3 = ((Collection)var3).iterator();
            Object var4 = null;

            while (var3.hasNext()) {
               var2 = var3.next();
               if (var2 != null && (var4 == null || JSONPath.compare(var4, var2) > 0)) {
                  var4 = var2;
               }
            }

            return var4;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class MultiIndexSegment implements JSONPath.Segment {
      private final int[] indexes;

      public MultiIndexSegment(int[] var1) {
         this.indexes = var1;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         JSONArray var5 = new JSONArray(this.indexes.length);
         int var4 = 0;

         while (true) {
            var2 = this.indexes;
            if (var4 >= var2.length) {
               return var5;
            }

            var5.add(var1.getArrayItem(var3, var2[var4]));
            var4++;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         if (var3.eval) {
            List var8 = (List)var2.parse();
            if (var8 instanceof List) {
               int[] var6 = this.indexes;
               int var5 = var6.length;
               int[] var7 = new int[var5];
               boolean var4 = false;
               System.arraycopy(var6, 0, var7, 0, var5);
               if (var7[0] >= 0) {
                  var4 = true;
               }

               var8 = var8;
               if (var4) {
                  for (int var10 = var8.size() - 1; var10 >= 0; var10--) {
                     if (Arrays.binarySearch(var7, var10) < 0) {
                        var8.remove(var10);
                     }
                  }

                  var3.object = var8;
                  return;
               }
            }
         }

         throw new UnsupportedOperationException();
      }
   }

   static class MultiPropertySegment implements JSONPath.Segment {
      private final String[] propertyNames;
      private final long[] propertyNamesHash;

      public MultiPropertySegment(String[] var1) {
         this.propertyNames = var1;
         this.propertyNamesHash = new long[var1.length];
         int var2 = 0;

         while (true) {
            long[] var3 = this.propertyNamesHash;
            if (var2 >= var3.length) {
               return;
            }

            var3[var2] = TypeUtils.fnv1a_64(var1[var2]);
            var2++;
         }
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         var2 = new ArrayList(this.propertyNames.length);
         int var4 = 0;

         while (true) {
            String[] var5 = this.propertyNames;
            if (var4 >= var5.length) {
               return var2;
            }

            var2.add(var1.getPropertyValue(var3, var5[var4], this.propertyNamesHash[var4]));
            var4++;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         JSONLexerBase var6 = (JSONLexerBase)var2.lexer;
         JSONArray var9;
         if (var3.object == null) {
            JSONArray var7 = new JSONArray();
            var3.object = var7;
            var9 = var7;
         } else {
            var9 = (JSONArray)var3.object;
         }

         for (int var4 = var9.size(); var4 < this.propertyNamesHash.length; var4++) {
            var9.add(null);
         }

         do {
            int var5 = var6.seekObjectToField(this.propertyNamesHash);
            if (var6.matchStat != 3) {
               break;
            }

            int var10 = var6.token();
            Object var8;
            if (var10 != 2) {
               if (var10 != 3) {
                  if (var10 != 4) {
                     var8 = var2.parse();
                  } else {
                     var8 = var6.stringVal();
                     var6.nextToken(16);
                  }
               } else {
                  var8 = var6.decimalValue();
                  var6.nextToken(16);
               }
            } else {
               var8 = var6.integerValue();
               var6.nextToken(16);
            }

            var9.set(var5, var8);
         } while (var6.token() == 16);
      }
   }

   static class NotNullSegement extends JSONPath.PropertyFilter {
      public NotNullSegement(String var1, boolean var2) {
         super(var1, var2);
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         boolean var5;
         if (var1.getPropertyValue(var4, this.propertyName, this.propertyNameHash) != null) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }
   }

   static class NullSegement extends JSONPath.PropertyFilter {
      public NullSegement(String var1, boolean var2) {
         super(var1, var2);
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         boolean var5;
         if (this.get(var1, var2, var4) == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }
   }

   static enum Operator {
      And,
      BETWEEN,
      EQ,
      GE,
      GT,
      IN,
      LE,
      LIKE,
      LT,
      NE,
      NOT_BETWEEN,
      NOT_IN,
      NOT_LIKE,
      NOT_RLIKE,
      Or,
      REG_MATCH,
      RLIKE;
      private static final JSONPath.Operator[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         JSONPath.Operator var0 = new JSONPath.Operator();
         EQ = var0;
         JSONPath.Operator var15 = new JSONPath.Operator();
         NE = var15;
         JSONPath.Operator var4 = new JSONPath.Operator();
         GT = var4;
         JSONPath.Operator var8 = new JSONPath.Operator();
         GE = var8;
         JSONPath.Operator var5 = new JSONPath.Operator();
         LT = var5;
         JSONPath.Operator var1 = new JSONPath.Operator();
         LE = var1;
         JSONPath.Operator var9 = new JSONPath.Operator();
         LIKE = var9;
         JSONPath.Operator var6 = new JSONPath.Operator();
         NOT_LIKE = var6;
         JSONPath.Operator var10 = new JSONPath.Operator();
         RLIKE = var10;
         JSONPath.Operator var13 = new JSONPath.Operator();
         NOT_RLIKE = var13;
         JSONPath.Operator var2 = new JSONPath.Operator();
         IN = var2;
         JSONPath.Operator var7 = new JSONPath.Operator();
         NOT_IN = var7;
         JSONPath.Operator var11 = new JSONPath.Operator();
         BETWEEN = var11;
         JSONPath.Operator var16 = new JSONPath.Operator();
         NOT_BETWEEN = var16;
         JSONPath.Operator var3 = new JSONPath.Operator();
         And = var3;
         JSONPath.Operator var12 = new JSONPath.Operator();
         Or = var12;
         JSONPath.Operator var14 = new JSONPath.Operator();
         REG_MATCH = var14;
         $VALUES = new JSONPath.Operator[]{var0, var15, var4, var8, var5, var1, var9, var6, var10, var13, var2, var7, var11, var16, var3, var12, var14};
      }
   }

   abstract static class PropertyFilter implements JSONPath.Filter {
      static long TYPE = TypeUtils.fnv1a_64("type");
      protected final boolean function;
      protected JSONPath.Segment functionExpr;
      protected final String propertyName;
      protected final long propertyNameHash;

      protected PropertyFilter(String var1, boolean var2) {
         this.propertyName = var1;
         long var3 = TypeUtils.fnv1a_64(var1);
         this.propertyNameHash = var3;
         this.function = var2;
         if (var2) {
            if (var3 == TYPE) {
               this.functionExpr = JSONPath.TypeSegment.instance;
            } else {
               if (var3 != 5614464919154503228L) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("unsupported funciton : ");
                  var5.append(var1);
                  throw new JSONPathException(var5.toString());
               }

               this.functionExpr = JSONPath.SizeSegment.instance;
            }
         }
      }

      protected Object get(JSONPath var1, Object var2, Object var3) {
         JSONPath.Segment var4 = this.functionExpr;
         return var4 != null ? var4.eval(var1, var2, var3) : var1.getPropertyValue(var3, this.propertyName, this.propertyNameHash);
      }
   }

   static class PropertySegment implements JSONPath.Segment {
      private final boolean deep;
      private final String propertyName;
      private final long propertyNameHash;

      public PropertySegment(String var1, boolean var2) {
         this.propertyName = var1;
         this.propertyNameHash = TypeUtils.fnv1a_64(var1);
         this.deep = var2;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (this.deep) {
            var2 = new ArrayList();
            var1.deepScan(var3, this.propertyName, var2);
            return var2;
         } else {
            return var1.getPropertyValue(var3, this.propertyName, this.propertyNameHash);
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         JSONLexerBase var8 = (JSONLexerBase)var2.lexer;
         if (this.deep && var3.object == null) {
            var3.object = new JSONArray();
         }

         if (var8.token() == 14) {
            if (!"*".equals(this.propertyName)) {
               var8.nextToken();
               JSONArray var18;
               if (this.deep) {
                  var18 = (JSONArray)var3.object;
               } else {
                  var18 = new JSONArray();
               }

               while (true) {
                  int var13 = var8.token();
                  if (var13 != 12) {
                     if (var13 != 14) {
                        switch (var13) {
                           case 2:
                           case 3:
                           case 4:
                           case 5:
                           case 6:
                           case 7:
                           case 8:
                              var8.nextToken();
                        }
                     } else if (this.deep) {
                        this.extract(var1, var2, var3);
                     } else {
                        var8.skipObject(false);
                     }
                  } else {
                     boolean var16 = this.deep;
                     if (var16) {
                        this.extract(var1, var2, var3);
                     } else {
                        var13 = var8.seekObjectToField(this.propertyNameHash, var16);
                        if (var13 == 3) {
                           var13 = var8.token();
                           Object var17;
                           if (var13 != 2) {
                              if (var13 != 4) {
                                 var17 = var2.parse();
                              } else {
                                 var17 = var8.stringVal();
                                 var8.nextToken();
                              }
                           } else {
                              var17 = var8.integerValue();
                              var8.nextToken();
                           }

                           var18.add(var17);
                           if (var8.token() == 13) {
                              var8.nextToken();
                              continue;
                           }

                           var8.skipObject(false);
                        } else {
                           if (var13 == -1) {
                              continue;
                           }

                           if (this.deep) {
                              throw new UnsupportedOperationException(var8.info());
                           }

                           var8.skipObject(false);
                        }
                     }
                  }

                  if (var8.token() == 15) {
                     var8.nextToken();
                     if (!this.deep && var18.size() > 0) {
                        var3.object = var18;
                     }

                     return;
                  }

                  if (var8.token() != 16) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("illegal json : ");
                     var10.append(var8.info());
                     throw new JSONException(var10.toString());
                  }

                  var8.nextToken();
               }
            }
         } else {
            boolean var5 = this.deep;
            if (!var5) {
               if (var8.seekObjectToField(this.propertyNameHash, var5) == 3 && var3.eval) {
                  int var12 = var8.token();
                  Object var9;
                  if (var12 != 2) {
                     if (var12 != 3) {
                        if (var12 != 4) {
                           var9 = var2.parse();
                        } else {
                           var9 = var8.stringVal();
                           var8.nextToken(16);
                        }
                     } else {
                        var9 = var8.decimalValue();
                        var8.nextToken(16);
                     }
                  } else {
                     var9 = var8.integerValue();
                     var8.nextToken(16);
                  }

                  if (var3.eval) {
                     var3.object = var9;
                  }
               }
            } else {
               while (true) {
                  int var4 = var8.seekObjectToField(this.propertyNameHash, this.deep);
                  if (var4 == -1) {
                     return;
                  }

                  if (var4 == 3) {
                     if (var3.eval) {
                        var4 = var8.token();
                        Object var6;
                        if (var4 != 2) {
                           if (var4 != 3) {
                              if (var4 != 4) {
                                 var6 = var2.parse();
                              } else {
                                 var6 = var8.stringVal();
                                 var8.nextToken(16);
                              }
                           } else {
                              var6 = var8.decimalValue();
                              var8.nextToken(16);
                           }
                        } else {
                           var6 = var8.integerValue();
                           var8.nextToken(16);
                        }

                        if (var3.eval) {
                           if (var3.object instanceof List) {
                              List var7 = (List)var3.object;
                              if (var7.size() == 0 && var6 instanceof List) {
                                 var3.object = var6;
                              } else {
                                 var7.add(var6);
                              }
                           } else {
                              var3.object = var6;
                           }
                        }
                     }
                  } else if (var4 == 1 || var4 == 2) {
                     this.extract(var1, var2, var3);
                  }
               }
            }
         }
      }

      public boolean remove(JSONPath var1, Object var2) {
         return var1.removePropertyValue(var2, this.propertyName, this.deep);
      }

      public void setValue(JSONPath var1, Object var2, Object var3) {
         if (this.deep) {
            var1.deepSet(var2, this.propertyName, this.propertyNameHash, var3);
         } else {
            var1.setPropertyValue(var2, this.propertyName, this.propertyNameHash, var3);
         }
      }
   }

   static class RangeSegment implements JSONPath.Segment {
      private final int end;
      private final int start;
      private final int step;

      public RangeSegment(int var1, int var2, int var3) {
         this.start = var1;
         this.end = var2;
         this.step = var3;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         int var6 = JSONPath.SizeSegment.instance.eval(var1, var2, var3);
         int var4 = this.start;
         if (var4 < 0) {
            var4 += var6;
         }

         int var5 = this.end;
         if (var5 < 0) {
            var5 += var6;
         }

         int var7 = (var5 - var4) / this.step + 1;
         if (var7 == -1) {
            return null;
         } else {
            for (var2 = new ArrayList(var7); var4 <= var5 && var4 < var6; var4 += this.step) {
               var2.add(var1.getArrayItem(var3, var4));
            }

            return var2;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class RefOpSegement extends JSONPath.PropertyFilter {
      private final JSONPath.Operator op;
      private final JSONPath.Segment refSgement;

      public RefOpSegement(String var1, boolean var2, JSONPath.Segment var3, JSONPath.Operator var4) {
         super(var1, var2);
         this.refSgement = var3;
         this.op = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         var3 = this.get(var1, var2, var4);
         boolean var10 = false;
         boolean var6 = false;
         boolean var14 = false;
         boolean var7 = false;
         boolean var12 = false;
         boolean var17 = false;
         boolean var9 = false;
         boolean var16 = false;
         boolean var8 = false;
         boolean var15 = false;
         boolean var13 = false;
         boolean var11 = false;
         if (var3 == null) {
            return false;
         } else if (!(var3 instanceof Number)) {
            return false;
         } else {
            Object var22 = this.refSgement.eval(var1, var2, var2);
            if (var22 instanceof Integer || var22 instanceof Long || var22 instanceof Short || var22 instanceof Byte) {
               long var20 = TypeUtils.longExtractValue((Number)var22);
               if (!(var3 instanceof Integer) && !(var3 instanceof Long) && !(var3 instanceof Short) && !(var3 instanceof Byte)) {
                  if (var3 instanceof BigDecimal) {
                     int var5 = BigDecimal.valueOf(var20).compareTo((BigDecimal)var3);
                     switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                        case 1:
                           var6 = var12;
                           if (var5 == 0) {
                              var6 = true;
                           }

                           return var6;
                        case 2:
                           var6 = var7;
                           if (var5 != 0) {
                              var6 = true;
                           }

                           return var6;
                        case 3:
                           var6 = var14;
                           if (var5 <= 0) {
                              var6 = true;
                           }

                           return var6;
                        case 4:
                           if (var5 < 0) {
                              var6 = true;
                           }

                           return var6;
                        case 5:
                           var6 = var10;
                           if (var5 >= 0) {
                              var6 = true;
                           }

                           return var6;
                        case 6:
                           var6 = var11;
                           if (var5 > 0) {
                              var6 = true;
                           }

                           return var6;
                        default:
                           return false;
                     }
                  }
               } else {
                  long var18 = TypeUtils.longExtractValue((Number)var3);
                  switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                     case 1:
                        var6 = var13;
                        if (var18 == var20) {
                           var6 = true;
                        }

                        return var6;
                     case 2:
                        var6 = var15;
                        if (var18 != var20) {
                           var6 = true;
                        }

                        return var6;
                     case 3:
                        var6 = var8;
                        if (var18 >= var20) {
                           var6 = true;
                        }

                        return var6;
                     case 4:
                        var6 = var16;
                        if (var18 > var20) {
                           var6 = true;
                        }

                        return var6;
                     case 5:
                        var6 = var9;
                        if (var18 <= var20) {
                           var6 = true;
                        }

                        return var6;
                     case 6:
                        var6 = var17;
                        if (var18 < var20) {
                           var6 = true;
                        }

                        return var6;
                  }
               }
            }

            throw new UnsupportedOperationException();
         }
      }
   }

   static class RegMatchSegement extends JSONPath.PropertyFilter {
      private final JSONPath.Operator op;
      private final Pattern pattern;

      public RegMatchSegement(String var1, boolean var2, Pattern var3, JSONPath.Operator var4) {
         super(var1, var2);
         this.pattern = var3;
         this.op = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var5 = this.get(var1, var2, var4);
         if (var5 == null) {
            return false;
         } else {
            var5 = var5.toString();
            return this.pattern.matcher((CharSequence)var5).matches();
         }
      }
   }

   static class RlikeSegement extends JSONPath.PropertyFilter {
      private final boolean not;
      private final Pattern pattern;

      public RlikeSegement(String var1, boolean var2, String var3, boolean var4) {
         super(var1, var2);
         this.pattern = Pattern.compile(var3);
         this.not = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var7 = this.get(var1, var2, var4);
         if (var7 == null) {
            return false;
         } else {
            var7 = var7.toString();
            boolean var6 = this.pattern.matcher((CharSequence)var7).matches();
            boolean var5 = var6;
            if (this.not) {
               var5 = var6 ^ true;
            }

            return var5;
         }
      }
   }

   interface Segment {
      Object eval(JSONPath var1, Object var2, Object var3);

      void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3);
   }

   static class SizeSegment implements JSONPath.Segment {
      public static final JSONPath.SizeSegment instance = new JSONPath.SizeSegment();

      public Integer eval(JSONPath var1, Object var2, Object var3) {
         return var1.evalSize(var3);
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         var3.object = var1.evalSize(var2.parse());
      }
   }

   static class StringInSegement extends JSONPath.PropertyFilter {
      private final boolean not;
      private final String[] values;

      public StringInSegement(String var1, boolean var2, String[] var3, boolean var4) {
         super(var1, var2);
         this.values = var3;
         this.not = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var7 = this.get(var1, var2, var4);

         for (String var8 : this.values) {
            if (var8 == var7) {
               return this.not ^ true;
            }

            if (var8 != null && var8.equals(var7)) {
               return this.not ^ true;
            }
         }

         return this.not;
      }
   }

   static class StringOpSegement extends JSONPath.PropertyFilter {
      private final JSONPath.Operator op;
      private final String value;

      public StringOpSegement(String var1, boolean var2, String var3, JSONPath.Operator var4) {
         super(var1, var2);
         this.value = var3;
         this.op = var4;
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         var3 = this.get(var1, var2, var4);
         if (this.op == JSONPath.Operator.EQ) {
            return this.value.equals(var3);
         } else {
            var2 = this.op;
            JSONPath.Operator var10 = JSONPath.Operator.NE;
            boolean var9 = true;
            boolean var8 = true;
            boolean var7 = true;
            boolean var6 = true;
            if (var2 == var10) {
               return this.value.equals(var3) ^ true;
            } else if (var3 == null) {
               return false;
            } else {
               int var5 = this.value.compareTo(var3.toString());
               if (this.op == JSONPath.Operator.GE) {
                  if (var5 > 0) {
                     var6 = false;
                  }

                  return var6;
               } else if (this.op == JSONPath.Operator.GT) {
                  if (var5 < 0) {
                     var6 = var9;
                  } else {
                     var6 = false;
                  }

                  return var6;
               } else if (this.op == JSONPath.Operator.LE) {
                  if (var5 >= 0) {
                     var6 = var8;
                  } else {
                     var6 = false;
                  }

                  return var6;
               } else if (this.op == JSONPath.Operator.LT) {
                  if (var5 > 0) {
                     var6 = var7;
                  } else {
                     var6 = false;
                  }

                  return var6;
               } else {
                  return false;
               }
            }
         }
      }
   }

   static class TypeSegment implements JSONPath.Segment {
      public static final JSONPath.TypeSegment instance = new JSONPath.TypeSegment();

      public String eval(JSONPath var1, Object var2, Object var3) {
         if (var3 == null) {
            return "null";
         } else if (var3 instanceof Collection) {
            return "array";
         } else if (var3 instanceof Number) {
            return "number";
         } else if (var3 instanceof Boolean) {
            return "boolean";
         } else {
            return !(var3 instanceof String) && !(var3 instanceof UUID) && !(var3 instanceof Enum) ? "object" : "string";
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         throw new UnsupportedOperationException();
      }
   }

   static class ValueSegment extends JSONPath.PropertyFilter {
      private boolean eq = true;
      private final Object value;

      public ValueSegment(String var1, boolean var2, Object var3, boolean var4) {
         super(var1, var2);
         if (var3 != null) {
            this.value = var3;
            this.eq = var4;
         } else {
            throw new IllegalArgumentException("value is null");
         }
      }

      @Override
      public boolean apply(JSONPath var1, Object var2, Object var3, Object var4) {
         Object var7 = this.get(var1, var2, var4);
         boolean var6 = this.value.equals(var7);
         boolean var5 = var6;
         if (!this.eq) {
            var5 = var6 ^ true;
         }

         return var5;
      }
   }

   static class WildCardSegment implements JSONPath.Segment {
      public static final JSONPath.WildCardSegment instance = new JSONPath.WildCardSegment(false, false);
      public static final JSONPath.WildCardSegment instance_deep = new JSONPath.WildCardSegment(true, false);
      public static final JSONPath.WildCardSegment instance_deep_objectOnly = new JSONPath.WildCardSegment(true, true);
      private boolean deep;
      private boolean objectOnly;

      private WildCardSegment(boolean var1, boolean var2) {
         this.deep = var1;
         this.objectOnly = var2;
      }

      @Override
      public Object eval(JSONPath var1, Object var2, Object var3) {
         if (!this.deep) {
            return var1.getPropertyValues(var3);
         } else {
            var2 = new ArrayList();
            var1.deepGetPropertyValues(var3, var2);
            return var2;
         }
      }

      @Override
      public void extract(JSONPath var1, DefaultJSONParser var2, JSONPath.Context var3) {
         if (var3.eval) {
            JSONArray var6 = (JSONArray)var2.parse();
            if (this.deep) {
               ArrayList var4 = new ArrayList();
               if (this.objectOnly) {
                  var1.deepGetObjects(var6, var4);
               } else {
                  var1.deepGetPropertyValues(var6, var4);
               }

               var3.object = var4;
               return;
            }

            if (var6 instanceof JSONObject) {
               Collection var5 = ((JSONObject)var6).values();
               var6 = new JSONArray(var5.size());
               var6.addAll(var5);
               var3.object = var6;
               return;
            }

            if (var6 instanceof JSONArray) {
               var3.object = var6;
               return;
            }
         }

         throw new JSONException("TODO");
      }
   }
}
