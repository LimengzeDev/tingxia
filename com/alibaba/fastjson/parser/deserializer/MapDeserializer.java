package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.ParseContext;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MapDeserializer extends ContextObjectDeserializer implements ObjectDeserializer {
   public static MapDeserializer instance = new MapDeserializer();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Object parseMap(DefaultJSONParser var0, Map<Object, Object> var1, Type var2, Type var3, Object var4) {
      JSONLexer var7 = var0.lexer;
      if (var7.token() != 12 && var7.token() != 16) {
         StringBuilder var283 = new StringBuilder();
         var283.append("syntax error, expect {, actual ");
         var283.append(var7.tokenName());
         throw new JSONException(var283.toString());
      } else {
         ObjectDeserializer var8 = var0.getConfig().getDeserializer(var2);
         ObjectDeserializer var9 = var0.getConfig().getDeserializer(var3);
         var7.nextToken(var8.getFastMatchToken());
         ParseContext var6 = var0.getContext();

         label2212: {
            label2211: {
               label2210:
               while (true) {
                  Throwable var10000;
                  label2207:
                  while (true) {
                     try {
                        if (var7.token() == 13) {
                           var7.nextToken(16);
                           break label2212;
                        }
                     } catch (Throwable var275) {
                        var10000 = var275;
                        boolean var10001 = false;
                        break;
                     }

                     int var5;
                     try {
                        var5 = var7.token();
                     } catch (Throwable var274) {
                        var10000 = var274;
                        boolean var298 = false;
                        break;
                     }

                     label2217: {
                        label2229: {
                           var4 = null;
                           label2192:
                           if (var5 == 4) {
                              try {
                                 if (!var7.isRef() || var7.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                    break label2192;
                                 }

                                 var7.nextTokenWithColon(4);
                                 if (var7.token() != 4) {
                                    break label2217;
                                 }

                                 var284 = var7.stringVal();
                                 if ("..".equals(var284)) {
                                    var286 = var6.parent.object;
                                    break label2229;
                                 }
                              } catch (Throwable var282) {
                                 var10000 = var282;
                                 boolean var299 = false;
                                 break;
                              }

                              label2222: {
                                 try {
                                    if (!"$".equals(var284)) {
                                       break label2222;
                                    }
                                 } catch (Throwable var278) {
                                    var10000 = var278;
                                    boolean var300 = false;
                                    break;
                                 }

                                 ParseContext var285 = var6;

                                 while (true) {
                                    try {
                                       if (var285.parent == null) {
                                          break;
                                       }

                                       var285 = var285.parent;
                                    } catch (Throwable var277) {
                                       var10000 = var277;
                                       boolean var301 = false;
                                       break label2207;
                                    }
                                 }

                                 try {
                                    var286 = var285.object;
                                    break label2229;
                                 } catch (Throwable var271) {
                                    var10000 = var271;
                                    boolean var302 = false;
                                    break;
                                 }
                              }

                              try {
                                 DefaultJSONParser.ResolveTask var291 = new DefaultJSONParser.ResolveTask(var6, var284);
                                 var0.addResolveTask(var291);
                                 var0.setResolveStatus(1);
                              } catch (Throwable var270) {
                                 var10000 = var270;
                                 boolean var303 = false;
                                 break;
                              }

                              var286 = var4;
                              break label2229;
                           }

                           label2181: {
                              try {
                                 if (var1.size() != 0
                                    || var7.token() != 4
                                    || !JSON.DEFAULT_TYPE_KEY.equals(var7.stringVal())
                                    || var7.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                    break label2181;
                                 }

                                 var7.nextTokenWithColon(4);
                                 var7.nextToken(16);
                                 if (var7.token() == 13) {
                                    var7.nextToken();
                                    break label2210;
                                 }
                              } catch (Throwable var281) {
                                 var10000 = var281;
                                 boolean var307 = false;
                                 break;
                              }

                              try {
                                 var7.nextToken(var8.getFastMatchToken());
                              } catch (Throwable var273) {
                                 var10000 = var273;
                                 boolean var308 = false;
                                 break;
                              }
                           }

                           label2164: {
                              try {
                                 if (var7.token() == 4 && var8 instanceof JavaBeanDeserializer) {
                                    var4 = var7.stringVal();
                                    var7.nextToken();
                                    DefaultJSONParser var10 = new DefaultJSONParser(var4, var0.getConfig(), var0.getLexer().getFeatures());
                                    var10.setDateFormat(var0.getDateFomartPattern());
                                    var4 = var8.deserialze(var10, var2, null);
                                    break label2164;
                                 }
                              } catch (Throwable var280) {
                                 var10000 = var280;
                                 boolean var309 = false;
                                 break;
                              }

                              try {
                                 var4 = var8.deserialze(var0, var2, null);
                              } catch (Throwable var272) {
                                 var10000 = var272;
                                 boolean var310 = false;
                                 break;
                              }
                           }

                           try {
                              if (var7.token() == 17) {
                                 var7.nextToken(var9.getFastMatchToken());
                                 Object var297 = var9.deserialze(var0, var3, var4);
                                 var0.checkMapResolve(var1, var4);
                                 var1.put(var4, var297);
                                 if (var7.token() == 16) {
                                    var7.nextToken(var8.getFastMatchToken());
                                 }
                                 continue;
                              }
                           } catch (Throwable var279) {
                              var10000 = var279;
                              boolean var311 = false;
                              break;
                           }

                           try {
                              StringBuilder var293 = new StringBuilder();
                              var293.append("syntax error, expect :, actual ");
                              var293.append(var7.token());
                              JSONException var290 = new JSONException(var293.toString());
                              throw var290;
                           } catch (Throwable var269) {
                              var10000 = var269;
                              boolean var312 = false;
                              break;
                           }
                        }

                        try {
                           var7.nextToken(13);
                           if (var7.token() == 13) {
                              var7.nextToken(16);
                              break label2211;
                           }
                        } catch (Throwable var276) {
                           var10000 = var276;
                           boolean var304 = false;
                           break;
                        }

                        try {
                           JSONException var287 = new JSONException("illegal ref");
                           throw var287;
                        } catch (Throwable var267) {
                           var10000 = var267;
                           boolean var305 = false;
                           break;
                        }
                     }

                     try {
                        StringBuilder var288 = new StringBuilder();
                        var288.append("illegal ref, ");
                        var288.append(JSONToken.name(var7.token()));
                        JSONException var292 = new JSONException(var288.toString());
                        throw var292;
                     } catch (Throwable var268) {
                        var10000 = var268;
                        boolean var306 = false;
                        break;
                     }
                  }

                  Throwable var289 = var10000;
                  var0.setContext(var6);
                  throw var289;
               }

               var0.setContext(var6);
               return var1;
            }

            var0.setContext(var6);
            return var286;
         }

         var0.setContext(var6);
         return var1;
      }
   }

   public static Map parseMap(DefaultJSONParser var0, Map<String, Object> var1, Type var2, Object var3) {
      return parseMap(var0, var1, var2, var3, 0);
   }

   public static Map parseMap(DefaultJSONParser param0, Map<String, Object> param1, Type param2, Object param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 004: astore 11
      // 006: aload 11
      // 008: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 00d: istore 6
      // 00f: bipush 0
      // 010: istore 7
      // 012: iload 6
      // 014: bipush 12
      // 016: if_icmpeq 105
      // 019: iload 6
      // 01b: bipush 4
      // 01c: if_icmpne 039
      // 01f: aload 11
      // 021: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 026: astore 1
      // 027: aload 1
      // 028: invokevirtual java/lang/String.length ()I
      // 02b: ifeq 037
      // 02e: aload 1
      // 02f: ldc "null"
      // 031: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 034: ifeq 039
      // 037: aconst_null
      // 038: areturn
      // 039: new java/lang/StringBuilder
      // 03c: dup
      // 03d: invokespecial java/lang/StringBuilder.<init> ()V
      // 040: astore 1
      // 041: aload 1
      // 042: ldc "syntax error, expect {, actual "
      // 044: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 047: pop
      // 048: aload 1
      // 049: aload 11
      // 04b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.tokenName ()Ljava/lang/String; 1
      // 050: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 053: pop
      // 054: aload 1
      // 055: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 058: astore 2
      // 059: aload 2
      // 05a: astore 1
      // 05b: aload 3
      // 05c: instanceof java/lang/String
      // 05f: ifeq 095
      // 062: new java/lang/StringBuilder
      // 065: dup
      // 066: invokespecial java/lang/StringBuilder.<init> ()V
      // 069: astore 1
      // 06a: aload 1
      // 06b: aload 2
      // 06c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 06f: pop
      // 070: aload 1
      // 071: ldc ", fieldName "
      // 073: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 076: pop
      // 077: aload 1
      // 078: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 07b: astore 1
      // 07c: new java/lang/StringBuilder
      // 07f: dup
      // 080: invokespecial java/lang/StringBuilder.<init> ()V
      // 083: astore 2
      // 084: aload 2
      // 085: aload 1
      // 086: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 089: pop
      // 08a: aload 2
      // 08b: aload 3
      // 08c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 08f: pop
      // 090: aload 2
      // 091: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 094: astore 1
      // 095: new java/lang/StringBuilder
      // 098: dup
      // 099: invokespecial java/lang/StringBuilder.<init> ()V
      // 09c: astore 2
      // 09d: aload 2
      // 09e: aload 1
      // 09f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a2: pop
      // 0a3: aload 2
      // 0a4: ldc ", "
      // 0a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a9: pop
      // 0aa: aload 2
      // 0ab: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ae: astore 1
      // 0af: new java/lang/StringBuilder
      // 0b2: dup
      // 0b3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0b6: astore 2
      // 0b7: aload 2
      // 0b8: aload 1
      // 0b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bc: pop
      // 0bd: aload 2
      // 0be: aload 11
      // 0c0: invokeinterface com/alibaba/fastjson/parser/JSONLexer.info ()Ljava/lang/String; 1
      // 0c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c8: pop
      // 0c9: aload 2
      // 0ca: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0cd: astore 1
      // 0ce: iload 6
      // 0d0: bipush 4
      // 0d1: if_icmpeq 0fc
      // 0d4: new com/alibaba/fastjson/JSONArray
      // 0d7: dup
      // 0d8: invokespecial com/alibaba/fastjson/JSONArray.<init> ()V
      // 0db: astore 2
      // 0dc: aload 0
      // 0dd: aload 2
      // 0de: aload 3
      // 0df: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseArray (Ljava/util/Collection;Ljava/lang/Object;)V
      // 0e2: aload 2
      // 0e3: invokevirtual com/alibaba/fastjson/JSONArray.size ()I
      // 0e6: bipush 1
      // 0e7: if_icmpne 0fc
      // 0ea: aload 2
      // 0eb: bipush 0
      // 0ec: invokevirtual com/alibaba/fastjson/JSONArray.get (I)Ljava/lang/Object;
      // 0ef: astore 0
      // 0f0: aload 0
      // 0f1: instanceof com/alibaba/fastjson/JSONObject
      // 0f4: ifeq 0fc
      // 0f7: aload 0
      // 0f8: checkcast com/alibaba/fastjson/JSONObject
      // 0fb: areturn
      // 0fc: new com/alibaba/fastjson/JSONException
      // 0ff: dup
      // 100: aload 1
      // 101: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 104: athrow
      // 105: aload 0
      // 106: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getContext ()Lcom/alibaba/fastjson/parser/ParseContext;
      // 109: astore 12
      // 10b: aload 11
      // 10d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 112: aload 11
      // 114: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 119: istore 6
      // 11b: iload 6
      // 11d: istore 8
      // 11f: aload 11
      // 121: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas Lcom/alibaba/fastjson/parser/Feature;
      // 124: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 129: ifeq 152
      // 12c: iload 6
      // 12e: istore 8
      // 130: iload 6
      // 132: bipush 44
      // 134: if_icmpne 152
      // 137: aload 11
      // 139: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 13e: pop
      // 13f: aload 11
      // 141: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 146: aload 11
      // 148: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 14d: istore 6
      // 14f: goto 12c
      // 152: iload 8
      // 154: bipush 34
      // 156: if_icmpne 1a7
      // 159: aload 11
      // 15b: aload 0
      // 15c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getSymbolTable ()Lcom/alibaba/fastjson/parser/SymbolTable;
      // 15f: bipush 34
      // 161: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 166: astore 9
      // 168: aload 11
      // 16a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 16f: aload 11
      // 171: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 176: bipush 58
      // 178: if_icmpne 17e
      // 17b: goto 26e
      // 17e: new com/alibaba/fastjson/JSONException
      // 181: astore 2
      // 182: new java/lang/StringBuilder
      // 185: astore 1
      // 186: aload 1
      // 187: invokespecial java/lang/StringBuilder.<init> ()V
      // 18a: aload 1
      // 18b: ldc "expect ':' at "
      // 18d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 190: pop
      // 191: aload 1
      // 192: aload 11
      // 194: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 199: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 19c: pop
      // 19d: aload 2
      // 19e: aload 1
      // 19f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1a2: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 1a5: aload 2
      // 1a6: athrow
      // 1a7: iload 8
      // 1a9: bipush 125
      // 1ab: if_icmpne 1ce
      // 1ae: aload 11
      // 1b0: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 1b5: pop
      // 1b6: aload 11
      // 1b8: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 1bd: aload 11
      // 1bf: bipush 16
      // 1c1: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 1c6: aload 0
      // 1c7: aload 12
      // 1c9: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 1cc: aload 1
      // 1cd: areturn
      // 1ce: iload 8
      // 1d0: bipush 39
      // 1d2: if_icmpne 23d
      // 1d5: aload 11
      // 1d7: getstatic com/alibaba/fastjson/parser/Feature.AllowSingleQuotes Lcom/alibaba/fastjson/parser/Feature;
      // 1da: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 1df: ifeq 230
      // 1e2: aload 11
      // 1e4: aload 0
      // 1e5: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getSymbolTable ()Lcom/alibaba/fastjson/parser/SymbolTable;
      // 1e8: bipush 39
      // 1ea: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 1ef: astore 9
      // 1f1: aload 11
      // 1f3: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 1f8: aload 11
      // 1fa: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 1ff: bipush 58
      // 201: if_icmpne 207
      // 204: goto 26e
      // 207: new com/alibaba/fastjson/JSONException
      // 20a: astore 2
      // 20b: new java/lang/StringBuilder
      // 20e: astore 1
      // 20f: aload 1
      // 210: invokespecial java/lang/StringBuilder.<init> ()V
      // 213: aload 1
      // 214: ldc "expect ':' at "
      // 216: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 219: pop
      // 21a: aload 1
      // 21b: aload 11
      // 21d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 222: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 225: pop
      // 226: aload 2
      // 227: aload 1
      // 228: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 22b: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 22e: aload 2
      // 22f: athrow
      // 230: new com/alibaba/fastjson/JSONException
      // 233: astore 1
      // 234: aload 1
      // 235: ldc_w "syntax error"
      // 238: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 23b: aload 1
      // 23c: athrow
      // 23d: aload 11
      // 23f: getstatic com/alibaba/fastjson/parser/Feature.AllowUnQuotedFieldNames Lcom/alibaba/fastjson/parser/Feature;
      // 242: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 247: ifeq 44b
      // 24a: aload 11
      // 24c: aload 0
      // 24d: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getSymbolTable ()Lcom/alibaba/fastjson/parser/SymbolTable;
      // 250: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbolUnQuoted (Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String; 2
      // 255: astore 9
      // 257: aload 11
      // 259: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 25e: aload 11
      // 260: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 265: istore 5
      // 267: iload 5
      // 269: bipush 58
      // 26b: if_icmpne 413
      // 26e: aload 11
      // 270: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 275: pop
      // 276: aload 11
      // 278: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 27d: aload 11
      // 27f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 284: pop
      // 285: aload 11
      // 287: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 28c: aload 9
      // 28e: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY Ljava/lang/String;
      // 291: if_acmpne 37e
      // 294: aload 11
      // 296: getstatic com/alibaba/fastjson/parser/Feature.DisableSpecialKeyDetect Lcom/alibaba/fastjson/parser/Feature;
      // 299: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 29e: ifne 37e
      // 2a1: iload 4
      // 2a3: getstatic com/alibaba/fastjson/parser/Feature.DisableSpecialKeyDetect Lcom/alibaba/fastjson/parser/Feature;
      // 2a6: invokestatic com/alibaba/fastjson/parser/Feature.isEnabled (ILcom/alibaba/fastjson/parser/Feature;)Z
      // 2a9: ifne 37e
      // 2ac: aload 11
      // 2ae: aload 0
      // 2af: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getSymbolTable ()Lcom/alibaba/fastjson/parser/SymbolTable;
      // 2b2: bipush 34
      // 2b4: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 2b9: astore 9
      // 2bb: aload 0
      // 2bc: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getConfig ()Lcom/alibaba/fastjson/parser/ParserConfig;
      // 2bf: astore 10
      // 2c1: aload 9
      // 2c3: ldc_w "java.util.HashMap"
      // 2c6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2c9: ifeq 2d4
      // 2cc: ldc_w java/util/HashMap
      // 2cf: astore 9
      // 2d1: goto 312
      // 2d4: aload 9
      // 2d6: ldc_w "java.util.LinkedHashMap"
      // 2d9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2dc: ifeq 2e7
      // 2df: ldc_w java/util/LinkedHashMap
      // 2e2: astore 9
      // 2e4: goto 312
      // 2e7: aload 10
      // 2e9: invokevirtual com/alibaba/fastjson/parser/ParserConfig.isSafeMode ()Z
      // 2ec: ifeq 2f7
      // 2ef: ldc_w java/util/HashMap
      // 2f2: astore 9
      // 2f4: goto 312
      // 2f7: aload 10
      // 2f9: aload 9
      // 2fb: aconst_null
      // 2fc: aload 11
      // 2fe: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getFeatures ()I 1
      // 303: invokevirtual com/alibaba/fastjson/parser/ParserConfig.checkAutoType (Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class;
      // 306: astore 9
      // 308: goto 312
      // 30b: astore 9
      // 30d: ldc_w java/util/HashMap
      // 310: astore 9
      // 312: ldc java/util/Map
      // 314: aload 9
      // 316: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 319: ifeq 342
      // 31c: aload 11
      // 31e: bipush 16
      // 320: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 325: aload 11
      // 327: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 32c: bipush 13
      // 32e: if_icmpne 405
      // 331: aload 11
      // 333: bipush 16
      // 335: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 33a: aload 0
      // 33b: aload 12
      // 33d: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 340: aload 1
      // 341: areturn
      // 342: aload 10
      // 344: aload 9
      // 346: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 349: astore 1
      // 34a: aload 11
      // 34c: bipush 16
      // 34e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 353: aload 0
      // 354: bipush 2
      // 355: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 358: aload 12
      // 35a: ifnull 368
      // 35d: aload 3
      // 35e: instanceof java/lang/Integer
      // 361: ifne 368
      // 364: aload 0
      // 365: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.popContext ()V
      // 368: aload 1
      // 369: aload 0
      // 36a: aload 9
      // 36c: aload 3
      // 36d: invokeinterface com/alibaba/fastjson/parser/deserializer/ObjectDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object; 4
      // 372: checkcast java/util/Map
      // 375: astore 1
      // 376: aload 0
      // 377: aload 12
      // 379: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 37c: aload 1
      // 37d: areturn
      // 37e: aload 11
      // 380: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 385: iload 7
      // 387: ifeq 390
      // 38a: aload 0
      // 38b: aload 12
      // 38d: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 390: aload 11
      // 392: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 397: bipush 8
      // 399: if_icmpne 3a9
      // 39c: aload 11
      // 39e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 3a3: aconst_null
      // 3a4: astore 10
      // 3a6: goto 3b2
      // 3a9: aload 0
      // 3aa: aload 2
      // 3ab: aload 9
      // 3ad: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseObject (Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
      // 3b0: astore 10
      // 3b2: aload 1
      // 3b3: aload 9
      // 3b5: aload 10
      // 3b7: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 3bc: pop
      // 3bd: aload 0
      // 3be: aload 1
      // 3bf: aload 9
      // 3c1: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.checkMapResolve (Ljava/util/Map;Ljava/lang/Object;)V
      // 3c4: aload 0
      // 3c5: aload 12
      // 3c7: aload 10
      // 3c9: aload 9
      // 3cb: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 3ce: pop
      // 3cf: aload 0
      // 3d0: aload 12
      // 3d2: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 3d5: aload 11
      // 3d7: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 3dc: istore 6
      // 3de: iload 6
      // 3e0: bipush 20
      // 3e2: if_icmpeq 40b
      // 3e5: iload 6
      // 3e7: bipush 15
      // 3e9: if_icmpne 3ef
      // 3ec: goto 40b
      // 3ef: iload 6
      // 3f1: bipush 13
      // 3f3: if_icmpne 405
      // 3f6: aload 11
      // 3f8: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 3fd: aload 0
      // 3fe: aload 12
      // 400: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 403: aload 1
      // 404: areturn
      // 405: iinc 7 1
      // 408: goto 10b
      // 40b: aload 0
      // 40c: aload 12
      // 40e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 411: aload 1
      // 412: areturn
      // 413: new com/alibaba/fastjson/JSONException
      // 416: astore 1
      // 417: new java/lang/StringBuilder
      // 41a: astore 2
      // 41b: aload 2
      // 41c: invokespecial java/lang/StringBuilder.<init> ()V
      // 41f: aload 2
      // 420: ldc "expect ':' at "
      // 422: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 425: pop
      // 426: aload 2
      // 427: aload 11
      // 429: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 42e: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 431: pop
      // 432: aload 2
      // 433: ldc_w ", actual "
      // 436: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 439: pop
      // 43a: aload 2
      // 43b: iload 5
      // 43d: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 440: pop
      // 441: aload 1
      // 442: aload 2
      // 443: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 446: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 449: aload 1
      // 44a: athrow
      // 44b: new com/alibaba/fastjson/JSONException
      // 44e: astore 1
      // 44f: aload 1
      // 450: ldc_w "syntax error"
      // 453: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 456: aload 1
      // 457: athrow
      // 458: astore 1
      // 459: aload 0
      // 45a: aload 12
      // 45c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 45f: aload 1
      // 460: athrow
   }

   public Map<Object, Object> createMap(Type var1) {
      return this.createMap(var1, JSON.DEFAULT_GENERATE_FEATURE);
   }

   public Map<Object, Object> createMap(Type var1, int var2) {
      if (var1 == Properties.class) {
         return new Properties();
      } else if (var1 == Hashtable.class) {
         return new Hashtable<>();
      } else if (var1 == IdentityHashMap.class) {
         return new IdentityHashMap<>();
      } else if (var1 == SortedMap.class || var1 == TreeMap.class) {
         return new TreeMap<>();
      } else if (var1 == ConcurrentMap.class || var1 == ConcurrentHashMap.class) {
         return new ConcurrentHashMap<>();
      } else if (var1 == Map.class) {
         Object var7;
         if ((Feature.OrderedField.mask & var2) != 0) {
            var7 = new LinkedHashMap();
         } else {
            var7 = new HashMap();
         }

         return (Map<Object, Object>)var7;
      } else if (var1 == HashMap.class) {
         return new HashMap<>();
      } else if (var1 == LinkedHashMap.class) {
         return new LinkedHashMap<>();
      } else if (var1 instanceof ParameterizedType) {
         ParameterizedType var9 = (ParameterizedType)var1;
         var1 = var9.getRawType();
         return (Map<Object, Object>)(EnumMap.class.equals(var1) ? new EnumMap<>((Class)var9.getActualTypeArguments()[0]) : this.createMap(var1, var2));
      } else {
         Class var3 = (Class)var1;
         if (var3.isInterface()) {
            StringBuilder var8 = new StringBuilder();
            var8.append("unsupport type ");
            var8.append(var1);
            throw new JSONException(var8.toString());
         } else if ("java.util.Collections$UnmodifiableMap".equals(var3.getName())) {
            return new HashMap<>();
         } else {
            try {
               return (Map<Object, Object>)var3.newInstance();
            } catch (Exception var5) {
               StringBuilder var4 = new StringBuilder();
               var4.append("unsupport type ");
               var4.append(var1);
               throw new JSONException(var4.toString(), var5);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, String var4, int var5) {
      if (var2 == JSONObject.class && var1.getFieldTypeResolver() == null) {
         return (T)var1.parseObject();
      } else {
         JSONLexer var17 = var1.lexer;
         if (var17.token() == 8) {
            var17.nextToken(16);
            return null;
         } else {
            boolean var6;
            if (var2 instanceof Class && "java.util.Collections$UnmodifiableMap".equals(((Class)var2).getName())) {
               var6 = true;
            } else {
               var6 = false;
            }

            Map var18;
            if ((var17.getFeatures() & Feature.OrderedField.mask) != 0) {
               var18 = this.createMap(var2, var17.getFeatures());
            } else {
               var18 = this.createMap(var2);
            }

            ParseContext var7 = var1.getContext();

            label95: {
               Throwable var10000;
               label107: {
                  try {
                     var1.setContext(var7, var18, var3);
                     var3 = this.deserialze(var1, var2, var3, var18, var5);
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var10001 = false;
                     break label107;
                  }

                  var14 = var3;
                  if (!var6) {
                     break label95;
                  }

                  label90:
                  try {
                     var14 = Collections.unmodifiableMap((Map)var3);
                     break label95;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var19 = false;
                     break label90;
                  }
               }

               Throwable var15 = var10000;
               var1.setContext(var7);
               throw var15;
            }

            var1.setContext(var7);
            return (T)var14;
         }
      }
   }

   protected Object deserialze(DefaultJSONParser var1, Type var2, Object var3, Map var4) {
      return this.deserialze(var1, var2, var3, var4, 0);
   }

   protected Object deserialze(DefaultJSONParser var1, Type var2, Object var3, Map var4, int var5) {
      if (var2 instanceof ParameterizedType) {
         ParameterizedType var7 = (ParameterizedType)var2;
         Type var6 = var7.getActualTypeArguments()[0];
         Object var8;
         if (var4.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap")) {
            var8 = List.class;
         } else {
            var8 = var7.getActualTypeArguments()[1];
         }

         return String.class == var6 ? parseMap(var1, var4, (Type)var8, var3, var5) : parseMap(var1, var4, var6, (Type)var8, var3);
      } else {
         return var1.parseObject(var4, var3);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }
}
