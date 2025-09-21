package com.alibaba.fastjson;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.JSONSerializable;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.JavaBeanSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

public abstract class JSON implements JSONStreamAware, JSONAware {
   public static int DEFAULT_GENERATE_FEATURE = 0
      | SerializerFeature.QuoteFieldNames.getMask()
      | SerializerFeature.SkipTransientField.getMask()
      | SerializerFeature.WriteEnumUsingName.getMask()
      | SerializerFeature.SortField.getMask();
   public static int DEFAULT_PARSER_FEATURE = Feature.AutoCloseSource.getMask()
      | 0
      | Feature.InternFieldNames.getMask()
      | Feature.UseBigDecimal.getMask()
      | Feature.AllowUnQuotedFieldNames.getMask()
      | Feature.AllowSingleQuotes.getMask()
      | Feature.AllowArbitraryCommas.getMask()
      | Feature.SortFeidFastMatch.getMask()
      | Feature.IgnoreNotMatch.getMask();
   public static String DEFAULT_TYPE_KEY = "@type";
   public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
   public static final String VERSION = "1.2.76";
   private static final ThreadLocal<byte[]> bytesLocal = new ThreadLocal<>();
   private static final ThreadLocal<char[]> charsLocal = new ThreadLocal<>();
   public static Locale defaultLocale = Locale.getDefault();
   public static TimeZone defaultTimeZone = TimeZone.getDefault();
   static final SerializeFilter[] emptyFilters = new SerializeFilter[0];
   private static final ConcurrentHashMap<Type, Type> mixInsMapper = new ConcurrentHashMap<>(16);

   static {
      config(IOUtils.DEFAULT_PROPERTIES);
   }

   public static void addMixInAnnotations(Type var0, Type var1) {
      if (var0 != null && var1 != null) {
         mixInsMapper.put(var0, var1);
      }
   }

   private static byte[] allocateBytes(int var0) {
      ThreadLocal var3 = bytesLocal;
      byte[] var2 = (byte[])var3.get();
      byte[] var1;
      if (var2 == null) {
         if (var0 <= 65536) {
            var1 = new byte[65536];
            var3.set(var1);
         } else {
            var1 = new byte[var0];
         }
      } else {
         var1 = var2;
         if (var2.length < var0) {
            var1 = new byte[var0];
         }
      }

      return var1;
   }

   private static char[] allocateChars(int var0) {
      ThreadLocal var3 = charsLocal;
      char[] var2 = (char[])var3.get();
      char[] var1;
      if (var2 == null) {
         if (var0 <= 65536) {
            var1 = new char[65536];
            var3.set(var1);
         } else {
            var1 = new char[var0];
         }
      } else {
         var1 = var2;
         if (var2.length < var0) {
            var1 = new char[var0];
         }
      }

      return var1;
   }

   public static void clearMixInAnnotations() {
      mixInsMapper.clear();
   }

   private static void config(Properties var0) {
      String var2 = var0.getProperty("fastjson.serializerFeatures.MapSortField");
      int var1 = SerializerFeature.MapSortField.getMask();
      if ("true".equals(var2)) {
         DEFAULT_GENERATE_FEATURE |= var1;
      } else if ("false".equals(var2)) {
         DEFAULT_GENERATE_FEATURE &= ~var1;
      }

      if ("true".equals(var0.getProperty("parser.features.NonStringKeyAsString"))) {
         DEFAULT_PARSER_FEATURE = DEFAULT_PARSER_FEATURE | Feature.NonStringKeyAsString.getMask();
      }

      if ("true".equals(var0.getProperty("parser.features.ErrorOnEnumNotMatch"))
         || "true".equals(var0.getProperty("fastjson.parser.features.ErrorOnEnumNotMatch"))) {
         DEFAULT_PARSER_FEATURE = DEFAULT_PARSER_FEATURE | Feature.ErrorOnEnumNotMatch.getMask();
      }

      if ("false".equals(var0.getProperty("fastjson.asmEnable"))) {
         ParserConfig.global.setAsmEnable(false);
         SerializeConfig.globalInstance.setAsmEnable(false);
      }
   }

   public static Type getMixInAnnotations(Type var0) {
      return var0 != null ? mixInsMapper.get(var0) : null;
   }

   public static <T> void handleResovleTask(DefaultJSONParser var0, T var1) {
      var0.handleResovleTask(var1);
   }

   public static boolean isValid(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 2
      // 02: aload 0
      // 03: ifnull a2
      // 06: aload 0
      // 07: invokevirtual java/lang/String.length ()I
      // 0a: ifne 10
      // 0d: goto a2
      // 10: new com/alibaba/fastjson/parser/JSONScanner
      // 13: dup
      // 14: aload 0
      // 15: invokespecial com/alibaba/fastjson/parser/JSONScanner.<init> (Ljava/lang/String;)V
      // 18: astore 0
      // 19: aload 0
      // 1a: invokevirtual com/alibaba/fastjson/parser/JSONScanner.nextToken ()V
      // 1d: aload 0
      // 1e: invokevirtual com/alibaba/fastjson/parser/JSONScanner.token ()I
      // 21: istore 1
      // 22: iload 1
      // 23: bipush 12
      // 25: if_icmpeq 6d
      // 28: iload 1
      // 29: bipush 14
      // 2b: if_icmpeq 65
      // 2e: iload 1
      // 2f: tableswitch 41 2 8 47 47 47 47 47 47 47
      // 58: aload 0
      // 59: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 5c: bipush 0
      // 5d: ireturn
      // 5e: aload 0
      // 5f: invokevirtual com/alibaba/fastjson/parser/JSONScanner.nextToken ()V
      // 62: goto 83
      // 65: aload 0
      // 66: bipush 1
      // 67: invokevirtual com/alibaba/fastjson/parser/JSONScanner.skipArray (Z)V
      // 6a: goto 83
      // 6d: aload 0
      // 6e: invokevirtual com/alibaba/fastjson/parser/JSONScanner.getCurrent ()C
      // 71: istore 1
      // 72: iload 1
      // 73: bipush 26
      // 75: if_icmpne 7e
      // 78: aload 0
      // 79: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 7c: bipush 0
      // 7d: ireturn
      // 7e: aload 0
      // 7f: bipush 1
      // 80: invokevirtual com/alibaba/fastjson/parser/JSONScanner.skipObject (Z)V
      // 83: aload 0
      // 84: invokevirtual com/alibaba/fastjson/parser/JSONScanner.token ()I
      // 87: istore 1
      // 88: iload 1
      // 89: bipush 20
      // 8b: if_icmpne 90
      // 8e: bipush 1
      // 8f: istore 2
      // 90: aload 0
      // 91: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 94: iload 2
      // 95: ireturn
      // 96: astore 3
      // 97: aload 0
      // 98: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 9b: aload 3
      // 9c: athrow
      // 9d: astore 3
      // 9e: aload 0
      // 9f: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // a2: bipush 0
      // a3: ireturn
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isValidArray(String var0) {
      boolean var2 = false;
      if (var0 != null && var0.length() != 0) {
         JSONScanner var9 = new JSONScanner(var0);
         boolean var6 = false /* VF: Semaphore variable */;

         label52: {
            label59: {
               int var1;
               try {
                  var6 = true;
                  var9.nextToken();
                  if (var9.token() != 14) {
                     var6 = false;
                     break label59;
                  }

                  var9.skipArray(true);
                  var1 = var9.token();
                  var6 = false;
               } catch (Exception var7) {
                  var6 = false;
                  break label52;
               } finally {
                  if (var6) {
                     var9.close();
                  }
               }

               if (var1 == 20) {
                  var2 = true;
               }

               var9.close();
               return var2;
            }

            var9.close();
            return false;
         }

         var9.close();
      }

      return false;
   }

   public static boolean isValidObject(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 2
      // 02: aload 0
      // 03: ifnull 61
      // 06: aload 0
      // 07: invokevirtual java/lang/String.length ()I
      // 0a: ifne 10
      // 0d: goto 61
      // 10: new com/alibaba/fastjson/parser/JSONScanner
      // 13: dup
      // 14: aload 0
      // 15: invokespecial com/alibaba/fastjson/parser/JSONScanner.<init> (Ljava/lang/String;)V
      // 18: astore 0
      // 19: aload 0
      // 1a: invokevirtual com/alibaba/fastjson/parser/JSONScanner.nextToken ()V
      // 1d: aload 0
      // 1e: invokevirtual com/alibaba/fastjson/parser/JSONScanner.token ()I
      // 21: bipush 12
      // 23: if_icmpne 4f
      // 26: aload 0
      // 27: invokevirtual com/alibaba/fastjson/parser/JSONScanner.getCurrent ()C
      // 2a: istore 1
      // 2b: iload 1
      // 2c: bipush 26
      // 2e: if_icmpne 37
      // 31: aload 0
      // 32: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 35: bipush 0
      // 36: ireturn
      // 37: aload 0
      // 38: bipush 1
      // 39: invokevirtual com/alibaba/fastjson/parser/JSONScanner.skipObject (Z)V
      // 3c: aload 0
      // 3d: invokevirtual com/alibaba/fastjson/parser/JSONScanner.token ()I
      // 40: istore 1
      // 41: iload 1
      // 42: bipush 20
      // 44: if_icmpne 49
      // 47: bipush 1
      // 48: istore 2
      // 49: aload 0
      // 4a: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 4d: iload 2
      // 4e: ireturn
      // 4f: aload 0
      // 50: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 53: bipush 0
      // 54: ireturn
      // 55: astore 3
      // 56: aload 0
      // 57: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 5a: aload 3
      // 5b: athrow
      // 5c: astore 3
      // 5d: aload 0
      // 5e: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 61: bipush 0
      // 62: ireturn
   }

   public static Object parse(String var0) {
      return parse(var0, DEFAULT_PARSER_FEATURE);
   }

   public static Object parse(String var0, int var1) {
      return parse(var0, ParserConfig.getGlobalInstance(), var1);
   }

   public static Object parse(String var0, ParserConfig var1) {
      return parse(var0, var1, DEFAULT_PARSER_FEATURE);
   }

   public static Object parse(String var0, ParserConfig var1, int var2) {
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var3 = new DefaultJSONParser(var0, var1, var2);
         Object var4 = var3.parse();
         var3.handleResovleTask(var4);
         var3.close();
         return var4;
      }
   }

   public static Object parse(String var0, ParserConfig var1, Feature... var2) {
      int var4 = DEFAULT_PARSER_FEATURE;
      int var5 = var2.length;

      for (int var3 = 0; var3 < var5; var3++) {
         var4 = Feature.config(var4, var2[var3], true);
      }

      return parse(var0, var1, var4);
   }

   public static Object parse(String var0, Feature... var1) {
      int var3 = DEFAULT_PARSER_FEATURE;
      int var4 = var1.length;

      for (int var2 = 0; var2 < var4; var2++) {
         var3 = Feature.config(var3, var1[var2], true);
      }

      return parse(var0, var3);
   }

   public static Object parse(byte[] var0, int var1, int var2, CharsetDecoder var3, int var4) {
      var3.reset();
      char[] var5 = allocateChars((int)((double)var2 * (double)var3.maxCharsPerByte()));
      ByteBuffer var7 = ByteBuffer.wrap(var0, var1, var2);
      CharBuffer var6 = CharBuffer.wrap(var5);
      IOUtils.decode(var3, var7, var6);
      DefaultJSONParser var9 = new DefaultJSONParser(var5, var6.position(), ParserConfig.getGlobalInstance(), var4);
      Object var8 = var9.parse();
      var9.handleResovleTask(var8);
      var9.close();
      return var8;
   }

   public static Object parse(byte[] var0, int var1, int var2, CharsetDecoder var3, Feature... var4) {
      if (var0 != null && var0.length != 0) {
         int var6 = DEFAULT_PARSER_FEATURE;
         int var7 = var4.length;

         for (int var5 = 0; var5 < var7; var5++) {
            var6 = Feature.config(var6, var4[var5], true);
         }

         return parse(var0, var1, var2, var3, var6);
      } else {
         return null;
      }
   }

   public static Object parse(byte[] var0, Feature... var1) {
      char[] var3 = allocateChars(var0.length);
      int var2 = IOUtils.decodeUTF8(var0, 0, var0.length, var3);
      return var2 < 0 ? null : parse(new String(var3, 0, var2), var1);
   }

   public static JSONArray parseArray(String var0) {
      return parseArray(var0, ParserConfig.global);
   }

   public static JSONArray parseArray(String var0, ParserConfig var1) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var5 = new DefaultJSONParser(var0, var1);
         JSONLexer var3 = var5.lexer;
         JSONArray var4;
         if (var3.token() == 8) {
            var3.nextToken();
            var4 = (JSONArray)var2;
         } else if (var3.token() == 20 && var3.isBlankInput()) {
            var4 = (JSONArray)var2;
         } else {
            var4 = new JSONArray();
            var5.parseArray(var4);
            var5.handleResovleTask(var4);
         }

         var5.close();
         return var4;
      }
   }

   public static <T> List<T> parseArray(String var0, Class<T> var1) {
      return parseArray(var0, var1, ParserConfig.global);
   }

   public static <T> List<T> parseArray(String var0, Class<T> var1, ParserConfig var2) {
      Object var4 = null;
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var7 = new DefaultJSONParser(var0, var2);
         JSONLexer var5 = var7.lexer;
         int var3 = var5.token();
         ArrayList var6;
         if (var3 == 8) {
            var5.nextToken();
            var6 = (ArrayList)var4;
         } else if (var3 == 20 && var5.isBlankInput()) {
            var6 = (ArrayList)var4;
         } else {
            var6 = new ArrayList();
            var7.parseArray(var1, var6);
            var7.handleResovleTask(var6);
         }

         var7.close();
         return var6;
      }
   }

   public static List<Object> parseArray(String var0, Type[] var1) {
      return parseArray(var0, var1, ParserConfig.global);
   }

   public static List<Object> parseArray(String var0, Type[] var1, ParserConfig var2) {
      Object var3 = null;
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var6 = new DefaultJSONParser(var0, var2);
         Object[] var4 = var6.parseArray(var1);
         List var5;
         if (var4 == null) {
            var5 = (List)var3;
         } else {
            var5 = Arrays.asList(var4);
         }

         var6.handleResovleTask(var5);
         var6.close();
         return var5;
      }
   }

   public static JSONObject parseObject(String var0) {
      Object var2 = parse(var0);
      if (var2 instanceof JSONObject) {
         return (JSONObject)var2;
      } else {
         try {
            return (JSONObject)toJSON(var2);
         } catch (RuntimeException var1) {
            throw new JSONException("can not cast to JSONObject.", var1);
         }
      }
   }

   public static JSONObject parseObject(String var0, Feature... var1) {
      return (JSONObject)parse(var0, var1);
   }

   public static <T> T parseObject(InputStream var0, Type var1, Feature... var2) throws IOException {
      return parseObject(var0, IOUtils.UTF8, var1, var2);
   }

   public static <T> T parseObject(InputStream var0, Charset var1, Type var2, ParserConfig var3, ParseProcess var4, int var5, Feature... var6) throws IOException {
      Charset var9 = var1;
      if (var1 == null) {
         var9 = IOUtils.UTF8;
      }

      byte[] var11 = allocateBytes(65536);
      int var7 = 0;

      while (true) {
         int var8 = var0.read(var11, var7, var11.length - var7);
         if (var8 == -1) {
            return parseObject(var11, 0, var7, var9, var2, var3, var4, var5, var6);
         }

         var8 = var7 + var8;
         var7 = var8;
         if (var8 == var11.length) {
            byte[] var10 = new byte[var11.length * 3 / 2];
            System.arraycopy(var11, 0, var10, 0, var11.length);
            var11 = var10;
            var7 = var8;
         }
      }
   }

   public static <T> T parseObject(InputStream var0, Charset var1, Type var2, ParserConfig var3, Feature... var4) throws IOException {
      return parseObject(var0, var1, var2, var3, null, DEFAULT_PARSER_FEATURE, var4);
   }

   public static <T> T parseObject(InputStream var0, Charset var1, Type var2, Feature... var3) throws IOException {
      return parseObject(var0, var1, var2, ParserConfig.global, var3);
   }

   public static <T> T parseObject(String var0, TypeReference<T> var1, Feature... var2) {
      return parseObject(var0, var1.type, ParserConfig.global, DEFAULT_PARSER_FEATURE, var2);
   }

   public static <T> T parseObject(String var0, Class<T> var1) {
      return parseObject(var0, var1);
   }

   public static <T> T parseObject(String var0, Class<T> var1, ParseProcess var2, Feature... var3) {
      return parseObject(var0, var1, ParserConfig.global, var2, DEFAULT_PARSER_FEATURE, var3);
   }

   public static <T> T parseObject(String var0, Class<T> var1, Feature... var2) {
      return parseObject(var0, var1, ParserConfig.global, null, DEFAULT_PARSER_FEATURE, var2);
   }

   public static <T> T parseObject(String var0, Type var1, int var2, Feature... var3) {
      if (var0 == null) {
         return null;
      } else {
         int var6 = var3.length;
         byte var5 = 0;
         int var4 = var2;

         for (int var9 = var5; var9 < var6; var9++) {
            var4 = Feature.config(var4, var3[var9], true);
         }

         DefaultJSONParser var7 = new DefaultJSONParser(var0, ParserConfig.getGlobalInstance(), var4);
         Object var8 = var7.parseObject(var1);
         var7.handleResovleTask(var8);
         var7.close();
         return (T)var8;
      }
   }

   public static <T> T parseObject(String var0, Type var1, ParserConfig var2, int var3, Feature... var4) {
      return parseObject(var0, var1, var2, null, var3, var4);
   }

   public static <T> T parseObject(String var0, Type var1, ParserConfig var2, ParseProcess var3, int var4, Feature... var5) {
      if (var0 != null && var0.length() != 0) {
         int var6 = var4;
         if (var5 != null) {
            int var8 = var5.length;
            int var7 = 0;

            while (true) {
               var6 = var4;
               if (var7 >= var8) {
                  break;
               }

               var4 |= var5[var7].mask;
               var7++;
            }
         }

         DefaultJSONParser var9 = new DefaultJSONParser(var0, var2, var6);
         if (var3 != null) {
            if (var3 instanceof ExtraTypeProvider) {
               var9.getExtraTypeProviders().add((ExtraTypeProvider)var3);
            }

            if (var3 instanceof ExtraProcessor) {
               var9.getExtraProcessors().add((ExtraProcessor)var3);
            }

            if (var3 instanceof FieldTypeResolver) {
               var9.setFieldTypeResolver((FieldTypeResolver)var3);
            }
         }

         Object var10 = var9.parseObject(var1, null);
         var9.handleResovleTask(var10);
         var9.close();
         return (T)var10;
      } else {
         return null;
      }
   }

   public static <T> T parseObject(String var0, Type var1, ParserConfig var2, Feature... var3) {
      return parseObject(var0, var1, var2, null, DEFAULT_PARSER_FEATURE, var3);
   }

   public static <T> T parseObject(String var0, Type var1, ParseProcess var2, Feature... var3) {
      return parseObject(var0, var1, ParserConfig.global, var2, DEFAULT_PARSER_FEATURE, var3);
   }

   public static <T> T parseObject(String var0, Type var1, Feature... var2) {
      return parseObject(var0, var1, ParserConfig.global, DEFAULT_PARSER_FEATURE, var2);
   }

   public static <T> T parseObject(byte[] var0, int var1, int var2, Charset var3, Type var4, ParserConfig var5, ParseProcess var6, int var7, Feature... var8) {
      Charset var10 = var3;
      if (var3 == null) {
         var10 = IOUtils.UTF8;
      }

      var3 = IOUtils.UTF8;
      Object var11 = null;
      if (var10 != var3) {
         if (var2 < 0) {
            return null;
         }

         var0 = new String((byte[])var0, var1, var2, var10);
      } else {
         char[] var30 = allocateChars(((Object[])var0).length);
         int var9 = IOUtils.decodeUTF8((byte[])var0, var1, var2, var30);
         if (var9 < 0) {
            label131: {
               label130: {
                  label129: {
                     try {
                        ByteArrayInputStream var13 = new ByteArrayInputStream((byte[])var0, var1, var2);
                        GZIPInputStream var12 = new GZIPInputStream(var13);
                        var28 = new InputStreamReader(var12, "UTF-8");
                        break label129;
                     } catch (Exception var24) {
                     } finally {
                        ;
                     }

                     var28 = null;
                     break label130;
                  }

                  try {
                     var0 = IOUtils.readAll(var28);
                     break label131;
                  } catch (Exception var22) {
                     var0 = var22;
                  } finally {
                     IOUtils.close(var28);
                     throw var0;
                  }
               }

               IOUtils.close(var28);
               return null;
            }

            IOUtils.close(var28);
         } else {
            var0 = null;
         }

         if (var0 == null && var9 < 0) {
            return null;
         }

         Object var29 = var0;
         if (var0 == null) {
            var29 = new String(var30, 0, var9);
         }

         var0 = var29;
      }

      return parseObject((String)var0, var4, var5, var6, var7, var8);
   }

   public static <T> T parseObject(byte[] var0, int var1, int var2, Charset var3, Type var4, Feature... var5) {
      return parseObject(var0, var1, var2, var3, var4, ParserConfig.global, null, DEFAULT_PARSER_FEATURE, var5);
   }

   public static <T> T parseObject(byte[] var0, int var1, int var2, CharsetDecoder var3, Type var4, Feature... var5) {
      var3.reset();
      char[] var6 = allocateChars((int)((double)var2 * (double)var3.maxCharsPerByte()));
      ByteBuffer var7 = ByteBuffer.wrap(var0, var1, var2);
      CharBuffer var8 = CharBuffer.wrap(var6);
      IOUtils.decode(var3, var7, var8);
      return parseObject(var6, var8.position(), var4, var5);
   }

   public static <T> T parseObject(byte[] var0, Type var1, Feature... var2) {
      return parseObject(var0, 0, var0.length, IOUtils.UTF8, var1, var2);
   }

   public static <T> T parseObject(byte[] var0, Charset var1, Type var2, ParserConfig var3, ParseProcess var4, int var5, Feature... var6) {
      return parseObject(var0, 0, var0.length, var1, var2, var3, var4, var5, var6);
   }

   public static <T> T parseObject(char[] var0, int var1, Type var2, Feature... var3) {
      if (var0 != null && var0.length != 0) {
         int var5 = DEFAULT_PARSER_FEATURE;
         int var6 = var3.length;

         for (int var4 = 0; var4 < var6; var4++) {
            var5 = Feature.config(var5, var3[var4], true);
         }

         DefaultJSONParser var7 = new DefaultJSONParser(var0, var1, ParserConfig.getGlobalInstance(), var5);
         Object var8 = var7.parseObject(var2);
         var7.handleResovleTask(var8);
         var7.close();
         return (T)var8;
      } else {
         return null;
      }
   }

   public static void removeMixInAnnotations(Type var0) {
      if (var0 != null) {
         mixInsMapper.remove(var0);
      }
   }

   public static void setDefaultTypeKey(String var0) {
      DEFAULT_TYPE_KEY = var0;
      ParserConfig.global.symbolTable.addSymbol(var0, 0, var0.length(), var0.hashCode(), true);
   }

   public static Object toJSON(Object var0) {
      return toJSON(var0, SerializeConfig.globalInstance);
   }

   public static Object toJSON(Object var0, ParserConfig var1) {
      return toJSON(var0, SerializeConfig.globalInstance);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Object toJSON(Object var0, SerializeConfig var1) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof JSON) {
         return var0;
      } else if (var0 instanceof Map) {
         Map var26 = (Map)var0;
         int var19 = var26.size();
         if (var26 instanceof LinkedHashMap) {
            var0 = new LinkedHashMap(var19);
         } else if (var26 instanceof TreeMap) {
            var0 = new TreeMap();
         } else {
            var0 = new HashMap(var19);
         }

         var0 = new JSONObject((Map<String, Object>)var0);

         for (Entry var30 : var26.entrySet()) {
            var0.put(TypeUtils.castToString(var30.getKey()), toJSON(var30.getValue(), var1));
         }

         return var0;
      } else if (var0 instanceof Collection) {
         Collection var24 = (Collection)var0;
         JSONArray var14 = new JSONArray(var24.size());
         Iterator var25 = var24.iterator();

         while (var25.hasNext()) {
            var14.add(toJSON(var25.next(), var1));
         }

         return var14;
      } else if (var0 instanceof JSONSerializable) {
         return parse(toJSONString(var0));
      } else {
         Class var7 = var0.getClass();
         if (var7.isEnum()) {
            return ((Enum)var0).name();
         } else {
            boolean var6 = var7.isArray();
            int var3 = 0;
            boolean var5 = false;
            int var2 = 0;
            if (var6) {
               var3 = Array.getLength(var0);

               for (var17 = new JSONArray(var3); var2 < var3; var2++) {
                  var17.add(toJSON(Array.get(var0, var2)));
               }

               return var17;
            } else if (ParserConfig.isPrimitive2(var7)) {
               return var0;
            } else {
               ObjectSerializer var21 = var1.getObjectWriter(var7);
               if (!(var21 instanceof JavaBeanSerializer)) {
                  return parse(toJSONString(var0, var1));
               } else {
                  JavaBeanSerializer var22 = (JavaBeanSerializer)var21;
                  JSONType var8 = var22.getJSONType();
                  if (var8 != null) {
                     SerializerFeature[] var9 = var8.serialzeFeatures();
                     int var4 = var9.length;
                     var5 = false;

                     for (int var18 = var3; var18 < var4; var18++) {
                        SerializerFeature var28 = var9[var18];
                        if (var28 == SerializerFeature.SortField || var28 == SerializerFeature.MapSortField) {
                           var5 = true;
                        }
                     }
                  }

                  JSONObject var29 = new JSONObject(var5);

                  Exception var10000;
                  label96: {
                     try {
                        var0 = var22.getFieldValuesMap(var0).entrySet().iterator();
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var10001 = false;
                        break label96;
                     }

                     while (true) {
                        try {
                           if (!var0.hasNext()) {
                              return var29;
                           }

                           Entry var23 = (Entry)var0.next();
                           var29.put((String)var23.getKey(), toJSON(var23.getValue(), var1));
                        } catch (Exception var10) {
                           var10000 = var10;
                           boolean var31 = false;
                           break;
                        }
                     }
                  }

                  Exception var13 = var10000;
                  throw new JSONException("toJSON error", var13);
               }
            }
         }
      }
   }

   public static byte[] toJSONBytes(Object var0, int var1, SerializerFeature... var2) {
      return toJSONBytes(var0, SerializeConfig.globalInstance, var1, var2);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, int var2, SerializerFeature... var3) {
      return toJSONBytes(var0, var1, emptyFilters, var2, var3);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializeFilter var2, SerializerFeature... var3) {
      int var4 = DEFAULT_GENERATE_FEATURE;
      return toJSONBytes(var0, var1, new SerializeFilter[]{var2}, var4, var3);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializeFilter[] var2, int var3, SerializerFeature... var4) {
      return toJSONBytes(var0, var1, var2, null, var3, var4);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializeFilter[] var2, String var3, int var4, SerializerFeature... var5) {
      return toJSONBytes(IOUtils.UTF8, var0, var1, var2, var3, var4, var5);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      return toJSONBytes(var0, var1, emptyFilters, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static byte[] toJSONBytes(Object var0, SerializeFilter var1, SerializerFeature... var2) {
      SerializeConfig var4 = SerializeConfig.globalInstance;
      int var3 = DEFAULT_GENERATE_FEATURE;
      return toJSONBytes(var0, var4, new SerializeFilter[]{var1}, var3, var2);
   }

   public static byte[] toJSONBytes(Object var0, SerializeFilter[] var1, SerializerFeature... var2) {
      return toJSONBytes(var0, SerializeConfig.globalInstance, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static byte[] toJSONBytes(Object var0, SerializerFeature... var1) {
      return toJSONBytes(var0, DEFAULT_GENERATE_FEATURE, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] toJSONBytes(Charset var0, Object var1, SerializeConfig var2, SerializeFilter[] var3, String var4, int var5, SerializerFeature... var6) {
      SerializeWriter var42 = new SerializeWriter(null, var5, var6);

      label217: {
         Throwable var10000;
         label221: {
            JSONSerializer var8;
            try {
               var8 = new JSONSerializer(var42, var2);
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label221;
            }

            if (var4 != null) {
               try {
                  if (var4.length() != 0) {
                     var8.setDateFormat(var4);
                     var8.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var43 = false;
                  break label221;
               }
            }

            if (var3 != null) {
               int var7;
               try {
                  var7 = var3.length;
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var44 = false;
                  break label221;
               }

               for (int var41 = 0; var41 < var7; var41++) {
                  try {
                     var8.addFilter(var3[var41]);
                  } catch (Throwable var35) {
                     var10000 = var35;
                     boolean var45 = false;
                     break label221;
                  }
               }
            }

            label197:
            try {
               var8.write(var1);
               var40 = var42.toBytes(var0);
               break label217;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var46 = false;
               break label197;
            }
         }

         Throwable var39 = var10000;
         var42.close();
         throw var39;
      }

      var42.close();
      return var40;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] toJSONBytesWithFastJsonConfig(
      Charset var0, Object var1, SerializeConfig var2, SerializeFilter[] var3, String var4, int var5, SerializerFeature... var6
   ) {
      SerializeWriter var42 = new SerializeWriter(null, var5, var6);

      label217: {
         Throwable var10000;
         label221: {
            JSONSerializer var8;
            try {
               var8 = new JSONSerializer(var42, var2);
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label221;
            }

            if (var4 != null) {
               try {
                  if (var4.length() != 0) {
                     var8.setFastJsonConfigDateFormatPattern(var4);
                     var8.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var43 = false;
                  break label221;
               }
            }

            if (var3 != null) {
               int var7;
               try {
                  var7 = var3.length;
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var44 = false;
                  break label221;
               }

               for (int var41 = 0; var41 < var7; var41++) {
                  try {
                     var8.addFilter(var3[var41]);
                  } catch (Throwable var35) {
                     var10000 = var35;
                     boolean var45 = false;
                     break label221;
                  }
               }
            }

            label197:
            try {
               var8.write(var1);
               var40 = var42.toBytes(var0);
               break label217;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var46 = false;
               break label197;
            }
         }

         Throwable var39 = var10000;
         var42.close();
         throw var39;
      }

      var42.close();
      return var40;
   }

   public static String toJSONString(Object var0) {
      return toJSONString(var0, emptyFilters);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String toJSONString(Object var0, int var1, SerializerFeature... var2) {
      SerializeWriter var14 = new SerializeWriter((Writer)null, var1, var2);

      Throwable var10000;
      label79: {
         String var15;
         try {
            JSONSerializer var3 = new JSONSerializer(var14);
            var3.write((Object)var0);
            var15 = var14.toString();
            var1 = var15.length();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label79;
         }

         label71: {
            if (var1 > 0) {
               var1--;

               try {
                  if (var15.charAt(var1) == '.' && var0 instanceof Number && !var14.isEnabled(SerializerFeature.WriteClassName)) {
                     var0 = var15.substring(0, var1);
                     break label71;
                  }
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var16 = false;
                  break label79;
               }
            }

            var14.close();
            return var15;
         }

         var14.close();
         return var0;
      }

      Throwable var10 = var10000;
      var14.close();
      throw var10;
   }

   public static String toJSONString(Object var0, SerializeConfig var1, SerializeFilter var2, SerializerFeature... var3) {
      int var4 = DEFAULT_GENERATE_FEATURE;
      return toJSONString(var0, var1, new SerializeFilter[]{var2}, null, var4, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String toJSONString(Object var0, SerializeConfig var1, SerializeFilter[] var2, String var3, int var4, SerializerFeature... var5) {
      SerializeWriter var41 = new SerializeWriter(null, var4, var5);

      label217: {
         Throwable var10000;
         label221: {
            JSONSerializer var7;
            try {
               var7 = new JSONSerializer(var41, var1);
            } catch (Throwable var37) {
               var10000 = var37;
               boolean var10001 = false;
               break label221;
            }

            if (var3 != null) {
               try {
                  if (var3.length() != 0) {
                     var7.setDateFormat(var3);
                     var7.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var42 = false;
                  break label221;
               }
            }

            if (var2 != null) {
               int var6;
               try {
                  var6 = var2.length;
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var43 = false;
                  break label221;
               }

               for (int var40 = 0; var40 < var6; var40++) {
                  try {
                     var7.addFilter(var2[var40]);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var44 = false;
                     break label221;
                  }
               }
            }

            label197:
            try {
               var7.write((Object)var0);
               var0 = var41.toString();
               break label217;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var45 = false;
               break label197;
            }
         }

         Throwable var38 = var10000;
         var41.close();
         throw var38;
      }

      var41.close();
      return var0;
   }

   public static String toJSONString(Object var0, SerializeConfig var1, SerializeFilter[] var2, SerializerFeature... var3) {
      return toJSONString(var0, var1, var2, null, DEFAULT_GENERATE_FEATURE, var3);
   }

   public static String toJSONString(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      return toJSONString(var0, var1, (SerializeFilter)null, var2);
   }

   public static String toJSONString(Object var0, SerializeFilter var1, SerializerFeature... var2) {
      SerializeConfig var4 = SerializeConfig.globalInstance;
      int var3 = DEFAULT_GENERATE_FEATURE;
      return toJSONString(var0, var4, new SerializeFilter[]{var1}, null, var3, var2);
   }

   public static String toJSONString(Object var0, boolean var1) {
      return !var1 ? toJSONString(var0) : toJSONString(var0, SerializerFeature.PrettyFormat);
   }

   public static String toJSONString(Object var0, SerializeFilter[] var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, var1, null, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static String toJSONString(Object var0, SerializerFeature... var1) {
      return toJSONString(var0, DEFAULT_GENERATE_FEATURE, var1);
   }

   public static String toJSONStringWithDateFormat(Object var0, String var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, null, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static String toJSONStringZ(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      return toJSONString(var0, var1, emptyFilters, null, 0, var2);
   }

   public static <T> T toJavaObject(JSON var0, Class<T> var1) {
      return TypeUtils.cast(var0, var1, ParserConfig.getGlobalInstance());
   }

   public static final int writeJSONString(OutputStream var0, Object var1, int var2, SerializerFeature... var3) throws IOException {
      return writeJSONString(var0, IOUtils.UTF8, var1, SerializeConfig.globalInstance, null, null, var2, var3);
   }

   public static final int writeJSONString(OutputStream var0, Object var1, SerializerFeature... var2) throws IOException {
      return writeJSONString(var0, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static final int writeJSONString(
      OutputStream var0, Charset var1, Object var2, SerializeConfig var3, SerializeFilter[] var4, String var5, int var6, SerializerFeature... var7
   ) throws IOException {
      SerializeWriter var43 = new SerializeWriter(null, var6, var7);

      label217: {
         Throwable var10000;
         label221: {
            JSONSerializer var9;
            try {
               var9 = new JSONSerializer(var43, var3);
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var10001 = false;
               break label221;
            }

            if (var5 != null) {
               try {
                  if (var5.length() != 0) {
                     var9.setDateFormat(var5);
                     var9.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var38) {
                  var10000 = var38;
                  boolean var44 = false;
                  break label221;
               }
            }

            if (var4 != null) {
               int var8;
               try {
                  var8 = var4.length;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var45 = false;
                  break label221;
               }

               for (int var41 = 0; var41 < var8; var41++) {
                  try {
                     var9.addFilter(var4[var41]);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var46 = false;
                     break label221;
                  }
               }
            }

            label197:
            try {
               var9.write(var2);
               var6 = var43.writeToEx(var0, var1);
               break label217;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var47 = false;
               break label197;
            }
         }

         Throwable var40 = var10000;
         var43.close();
         throw var40;
      }

      var43.close();
      return var6;
   }

   public static final int writeJSONString(OutputStream var0, Charset var1, Object var2, SerializerFeature... var3) throws IOException {
      return writeJSONString(var0, var1, var2, SerializeConfig.globalInstance, null, null, DEFAULT_GENERATE_FEATURE, var3);
   }

   public static void writeJSONString(Writer var0, Object var1, int var2, SerializerFeature... var3) {
      SerializeWriter var6 = new SerializeWriter(var0, var2, var3);

      try {
         JSONSerializer var7 = new JSONSerializer(var6);
         var7.write(var1);
      } finally {
         var6.close();
      }
   }

   public static void writeJSONString(Writer var0, Object var1, SerializerFeature... var2) {
      writeJSONString(var0, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static void writeJSONStringTo(Object var0, Writer var1, SerializerFeature... var2) {
      writeJSONString(var1, var0, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static final int writeJSONStringWithFastJsonConfig(
      OutputStream var0, Charset var1, Object var2, SerializeConfig var3, SerializeFilter[] var4, String var5, int var6, SerializerFeature... var7
   ) throws IOException {
      SerializeWriter var43 = new SerializeWriter(null, var6, var7);

      label217: {
         Throwable var10000;
         label221: {
            JSONSerializer var9;
            try {
               var9 = new JSONSerializer(var43, var3);
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var10001 = false;
               break label221;
            }

            if (var5 != null) {
               try {
                  if (var5.length() != 0) {
                     var9.setFastJsonConfigDateFormatPattern(var5);
                     var9.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var38) {
                  var10000 = var38;
                  boolean var44 = false;
                  break label221;
               }
            }

            if (var4 != null) {
               int var8;
               try {
                  var8 = var4.length;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var45 = false;
                  break label221;
               }

               for (int var41 = 0; var41 < var8; var41++) {
                  try {
                     var9.addFilter(var4[var41]);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var46 = false;
                     break label221;
                  }
               }
            }

            label197:
            try {
               var9.write(var2);
               var6 = var43.writeToEx(var0, var1);
               break label217;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var47 = false;
               break label197;
            }
         }

         Throwable var40 = var10000;
         var43.close();
         throw var40;
      }

      var43.close();
      return var6;
   }

   @Override
   public String toJSONString() {
      SerializeWriter var1 = new SerializeWriter();

      String var5;
      try {
         JSONSerializer var2 = new JSONSerializer(var1);
         var2.write(this);
         var5 = var1.toString();
      } finally {
         var1.close();
      }

      return var5;
   }

   public <T> T toJavaObject(TypeReference var1) {
      Type var2;
      if (var1 != null) {
         var2 = var1.getType();
      } else {
         var2 = null;
      }

      return TypeUtils.cast(this, var2, ParserConfig.getGlobalInstance());
   }

   public <T> T toJavaObject(Class<T> var1) {
      return (T)(var1 != JSONArray.class && var1 != JSON.class && var1 != Collection.class && var1 != List.class
         ? TypeUtils.cast(this, var1, ParserConfig.getGlobalInstance())
         : this);
   }

   public <T> T toJavaObject(Type var1) {
      return TypeUtils.cast(this, var1, ParserConfig.getGlobalInstance());
   }

   @Override
   public String toString() {
      return this.toJSONString();
   }

   public String toString(SerializerFeature... var1) {
      SerializeWriter var5 = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, var1);

      String var6;
      try {
         JSONSerializer var2 = new JSONSerializer(var5);
         var2.write(this);
         var6 = var5.toString();
      } finally {
         var5.close();
      }

      return var6;
   }

   @Override
   public void writeJSONString(Appendable var1) {
      SerializeWriter var2 = new SerializeWriter();

      try {
         JSONSerializer var3 = new JSONSerializer(var2);
         var3.write(this);
         var1.append(var2.toString());
      } catch (IOException var6) {
         JSONException var8 = new JSONException(var6.getMessage(), var6);
         throw var8;
      } finally {
         var2.close();
      }
   }
}
