package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.JSONPathException;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessable;
import com.alibaba.fastjson.parser.deserializer.ResolveFieldDeserializer;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class DefaultJSONParser implements Closeable {
   public static final int NONE = 0;
   public static final int NeedToResolve = 1;
   public static final int TypeNameRedirect = 2;
   private static final Set<Class<?>> primitiveClasses;
   private String[] autoTypeAccept;
   private boolean autoTypeEnable;
   protected ParserConfig config;
   protected ParseContext context;
   private ParseContext[] contextArray;
   private int contextArrayIndex;
   private DateFormat dateFormat;
   private String dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
   private List<ExtraProcessor> extraProcessors;
   private List<ExtraTypeProvider> extraTypeProviders;
   protected FieldTypeResolver fieldTypeResolver;
   public final Object input;
   protected transient BeanContext lastBeanContext;
   public final JSONLexer lexer;
   private int objectKeyLevel;
   public int resolveStatus;
   private List<DefaultJSONParser.ResolveTask> resolveTaskList;
   public final SymbolTable symbolTable;

   static {
      HashSet var0 = new HashSet();
      primitiveClasses = var0;
      var0.addAll(
         Arrays.asList(
            boolean.class,
            byte.class,
            short.class,
            int.class,
            long.class,
            float.class,
            double.class,
            Boolean.class,
            Byte.class,
            Short.class,
            Integer.class,
            Long.class,
            Float.class,
            Double.class,
            BigInteger.class,
            BigDecimal.class,
            String.class
         )
      );
   }

   public DefaultJSONParser(JSONLexer var1) {
      this(var1, ParserConfig.getGlobalInstance());
   }

   public DefaultJSONParser(JSONLexer var1, ParserConfig var2) {
      this(null, var1, var2);
   }

   public DefaultJSONParser(Object var1, JSONLexer var2, ParserConfig var3) {
      this.contextArrayIndex = 0;
      this.resolveStatus = 0;
      this.extraTypeProviders = null;
      this.extraProcessors = null;
      this.fieldTypeResolver = null;
      this.objectKeyLevel = 0;
      this.autoTypeAccept = null;
      this.lexer = var2;
      this.input = var1;
      this.config = var3;
      this.symbolTable = var3.symbolTable;
      char var4 = var2.getCurrent();
      if (var4 == '{') {
         var2.next();
         ((JSONLexerBase)var2).token = 12;
      } else if (var4 == '[') {
         var2.next();
         ((JSONLexerBase)var2).token = 14;
      } else {
         var2.nextToken();
      }
   }

   public DefaultJSONParser(String var1) {
      this(var1, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
   }

   public DefaultJSONParser(String var1, ParserConfig var2) {
      this(var1, new JSONScanner(var1, JSON.DEFAULT_PARSER_FEATURE), var2);
   }

   public DefaultJSONParser(String var1, ParserConfig var2, int var3) {
      this(var1, new JSONScanner(var1, var3), var2);
   }

   public DefaultJSONParser(char[] var1, int var2, ParserConfig var3, int var4) {
      this(var1, new JSONScanner(var1, var2, var4), var3);
   }

   private void addContext(ParseContext var1) {
      int var2 = this.contextArrayIndex++;
      ParseContext[] var3 = this.contextArray;
      if (var3 == null) {
         this.contextArray = new ParseContext[8];
      } else if (var2 >= var3.length) {
         ParseContext[] var4 = new ParseContext[var3.length * 3 / 2];
         System.arraycopy(var3, 0, var4, 0, var3.length);
         this.contextArray = var4;
      }

      this.contextArray[var2] = var1;
   }

   public final void accept(int var1) {
      JSONLexer var2 = this.lexer;
      if (var2.token() == var1) {
         var2.nextToken();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("syntax error, expect ");
         var3.append(JSONToken.name(var1));
         var3.append(", actual ");
         var3.append(JSONToken.name(var2.token()));
         throw new JSONException(var3.toString());
      }
   }

   public final void accept(int var1, int var2) {
      JSONLexer var3 = this.lexer;
      if (var3.token() == var1) {
         var3.nextToken(var2);
      } else {
         this.throwException(var1);
      }
   }

   public void acceptType(String var1) {
      JSONLexer var2 = this.lexer;
      var2.nextTokenWithColon();
      if (var2.token() == 4) {
         if (var1.equals(var2.stringVal())) {
            var2.nextToken();
            if (var2.token() == 16) {
               var2.nextToken();
            }
         } else {
            throw new JSONException("type not match error");
         }
      } else {
         throw new JSONException("type not match error");
      }
   }

   public void addResolveTask(DefaultJSONParser.ResolveTask var1) {
      if (this.resolveTaskList == null) {
         this.resolveTaskList = new ArrayList<>(2);
      }

      this.resolveTaskList.add(var1);
   }

   public void checkListResolve(Collection var1) {
      if (this.resolveStatus == 1) {
         if (var1 instanceof List) {
            int var2 = var1.size();
            List var3 = (List)var1;
            DefaultJSONParser.ResolveTask var4 = this.getLastResolveTask();
            var4.fieldDeserializer = new ResolveFieldDeserializer(this, var3, var2 - 1);
            var4.ownerContext = this.context;
            this.setResolveStatus(0);
         } else {
            DefaultJSONParser.ResolveTask var5 = this.getLastResolveTask();
            var5.fieldDeserializer = new ResolveFieldDeserializer(var1);
            var5.ownerContext = this.context;
            this.setResolveStatus(0);
         }
      }
   }

   public void checkMapResolve(Map var1, Object var2) {
      if (this.resolveStatus == 1) {
         ResolveFieldDeserializer var3 = new ResolveFieldDeserializer(var1, var2);
         var2 = this.getLastResolveTask();
         var2.fieldDeserializer = var3;
         var2.ownerContext = this.context;
         this.setResolveStatus(0);
      }
   }

   @Override
   public void close() {
      JSONLexer var1 = this.lexer;

      try {
         if (var1.isEnabled(Feature.AutoCloseSource) && var1.token() != 20) {
            StringBuilder var2 = new StringBuilder();
            var2.append("not close json text, token : ");
            var2.append(JSONToken.name(var1.token()));
            JSONException var3 = new JSONException(var2.toString());
            throw var3;
         }
      } finally {
         var1.close();
      }
   }

   public void config(Feature var1, boolean var2) {
      this.lexer.config(var1, var2);
   }

   public ParserConfig getConfig() {
      return this.config;
   }

   public ParseContext getContext() {
      return this.context;
   }

   public String getDateFomartPattern() {
      return this.dateFormatPattern;
   }

   public DateFormat getDateFormat() {
      if (this.dateFormat == null) {
         SimpleDateFormat var1 = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
         this.dateFormat = var1;
         var1.setTimeZone(this.lexer.getTimeZone());
      }

      return this.dateFormat;
   }

   public List<ExtraProcessor> getExtraProcessors() {
      if (this.extraProcessors == null) {
         this.extraProcessors = new ArrayList<>(2);
      }

      return this.extraProcessors;
   }

   public List<ExtraTypeProvider> getExtraTypeProviders() {
      if (this.extraTypeProviders == null) {
         this.extraTypeProviders = new ArrayList<>(2);
      }

      return this.extraTypeProviders;
   }

   public FieldTypeResolver getFieldTypeResolver() {
      return this.fieldTypeResolver;
   }

   public String getInput() {
      Object var1 = this.input;
      return var1 instanceof char[] ? new String((char[])var1) : var1.toString();
   }

   public DefaultJSONParser.ResolveTask getLastResolveTask() {
      List var1 = this.resolveTaskList;
      return (DefaultJSONParser.ResolveTask)var1.get(var1.size() - 1);
   }

   public JSONLexer getLexer() {
      return this.lexer;
   }

   public Object getObject(String var1) {
      for (int var2 = 0; var2 < this.contextArrayIndex; var2++) {
         if (var1.equals(this.contextArray[var2].toString())) {
            return this.contextArray[var2].object;
         }
      }

      return null;
   }

   public ParseContext getOwnerContext() {
      return this.context.parent;
   }

   public int getResolveStatus() {
      return this.resolveStatus;
   }

   public List<DefaultJSONParser.ResolveTask> getResolveTaskList() {
      if (this.resolveTaskList == null) {
         this.resolveTaskList = new ArrayList<>(2);
      }

      return this.resolveTaskList;
   }

   public SymbolTable getSymbolTable() {
      return this.symbolTable;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void handleResovleTask(Object var1) {
      List var4 = this.resolveTaskList;
      if (var4 != null) {
         int var3 = var4.size();

         for (int var2 = 0; var2 < var3; var2++) {
            DefaultJSONParser.ResolveTask var7 = this.resolveTaskList.get(var2);
            String var8 = var7.referenceValue;
            Object var5 = null;
            if (var7.ownerContext != null) {
               var5 = var7.ownerContext.object;
            }

            Object var13;
            if (var8.startsWith("$")) {
               Object var6 = this.getObject(var8);
               var13 = (ParseContext)var6;
               label53:
               if (var6 == null) {
                  label87: {
                     JSONPath var9;
                     try {
                        var9 = new JSONPath(var8, SerializeConfig.getGlobalInstance(), this.config, true);
                     } catch (JSONPathException var12) {
                        boolean var10001 = false;
                        break label87;
                     }

                     var13 = (ParseContext)var6;

                     try {
                        if (var9.isRef()) {
                           var13 = (ParseContext)var9.eval(var1);
                        }
                        break label53;
                     } catch (JSONPathException var11) {
                        boolean var20 = false;
                     }
                  }

                  var13 = (ParseContext)var6;
               }
            } else {
               var13 = (ParseContext)var7.context.object;
            }

            FieldDeserializer var19 = var7.fieldDeserializer;
            if (var19 != null) {
               Object var16 = var13;
               if (var13 != null) {
                  var16 = var13;
                  if (var13.getClass() == JSONObject.class) {
                     var16 = var13;
                     if (var19.fieldInfo != null) {
                        var16 = var13;
                        if (!Map.class.isAssignableFrom(var19.fieldInfo.fieldClass)) {
                           Object var10 = this.contextArray[0].object;
                           JSONPath var18 = JSONPath.compile(var8);
                           var16 = var13;
                           if (var18.isRef()) {
                              var16 = var18.eval(var10);
                           }
                        }
                     }
                  }
               }

               var13 = var5;
               if (var19.getOwnerClass() != null) {
                  var13 = var5;
                  if (!var19.getOwnerClass().isInstance(var5)) {
                     var13 = var5;
                     if (var7.ownerContext.parent != null) {
                        var13 = var7.ownerContext;

                        while (true) {
                           ParseContext var17 = var13.parent;
                           var13 = var5;
                           if (var17 == null) {
                              break;
                           }

                           var13 = var17;
                           if (var19.getOwnerClass().isInstance(var17.object)) {
                              var13 = var17.object;
                              break;
                           }
                        }
                     }
                  }
               }

               var19.setValue(var13, var16);
            }
         }
      }
   }

   public boolean isEnabled(Feature var1) {
      return this.lexer.isEnabled(var1);
   }

   public Object parse() {
      return this.parse(null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Object parse(PropertyProcessable var1, Object var2) {
      int var4 = this.lexer.token();
      int var5 = 0;
      if (var4 != 12) {
         StringBuilder var571 = new StringBuilder();
         var571.append("syntax error, expect {, actual ");
         var571.append(this.lexer.tokenName());
         String var585 = var571.toString();
         String var572 = var585;
         if (var2 instanceof String) {
            StringBuilder var573 = new StringBuilder();
            var573.append(var585);
            var573.append(", fieldName ");
            var585 = var573.toString();
            StringBuilder var574 = new StringBuilder();
            var574.append(var585);
            var574.append(var2);
            var572 = var574.toString();
         }

         StringBuilder var587 = new StringBuilder();
         var587.append(var572);
         var587.append(", ");
         String var575 = var587.toString();
         StringBuilder var588 = new StringBuilder();
         var588.append(var575);
         var588.append(this.lexer.info());
         String var576 = var588.toString();
         JSONArray var589 = new JSONArray();
         this.parseArray(var589, var2);
         if (var589.size() == 1) {
            var2 = var589.get(0);
            if (var2 instanceof JSONObject) {
               return (JSONObject)var2;
            }
         }

         throw new JSONException(var576);
      } else {
         ParseContext var9 = this.context;

         while (true) {
            label3195: {
               Throwable var10000;
               label3203: {
                  try {
                     this.lexer.skipWhitespace();
                     var581 = this.lexer.getCurrent();
                  } catch (Throwable var556) {
                     var10000 = var556;
                     boolean var10001 = false;
                     break label3203;
                  }

                  char var6 = var581;

                  label3192: {
                     try {
                        if (!this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                           break label3192;
                        }
                     } catch (Throwable var562) {
                        var10000 = var562;
                        boolean var591 = false;
                        break label3203;
                     }

                     while (true) {
                        var6 = var581;
                        if (var581 != ',') {
                           break;
                        }

                        try {
                           this.lexer.next();
                           this.lexer.skipWhitespace();
                           var581 = this.lexer.getCurrent();
                        } catch (Throwable var555) {
                           var10000 = var555;
                           boolean var592 = false;
                           break label3203;
                        }
                     }
                  }

                  label3184: {
                     label3183: {
                        label3182: {
                           label3204: {
                              String var7;
                              if (var6 == '"') {
                                 try {
                                    var7 = this.lexer.scanSymbol(this.symbolTable, '"');
                                    this.lexer.skipWhitespace();
                                    if (this.lexer.getCurrent() != ':') {
                                       break label3184;
                                    }
                                 } catch (Throwable var559) {
                                    var10000 = var559;
                                    boolean var593 = false;
                                    break label3203;
                                 }
                              } else {
                                 if (var6 == '}') {
                                    try {
                                       this.lexer.next();
                                       this.lexer.resetStringPosition();
                                       this.lexer.nextToken(16);
                                    } catch (Throwable var541) {
                                       var10000 = var541;
                                       boolean var612 = false;
                                       break label3203;
                                    }

                                    this.setContext(var9);
                                    return var1;
                                 }

                                 if (var6 == '\'') {
                                    try {
                                       if (!this.lexer.isEnabled(Feature.AllowSingleQuotes)) {
                                          break label3182;
                                       }

                                       var7 = this.lexer.scanSymbol(this.symbolTable, '\'');
                                       this.lexer.skipWhitespace();
                                       if (this.lexer.getCurrent() != ':') {
                                          break label3183;
                                       }
                                    } catch (Throwable var560) {
                                       var10000 = var560;
                                       boolean var595 = false;
                                       break label3203;
                                    }
                                 } else {
                                    char var3;
                                    try {
                                       if (!this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                                          break label3204;
                                       }

                                       var7 = this.lexer.scanSymbolUnQuoted(this.symbolTable);
                                       this.lexer.skipWhitespace();
                                       var3 = this.lexer.getCurrent();
                                    } catch (Throwable var561) {
                                       var10000 = var561;
                                       boolean var598 = false;
                                       break label3203;
                                    }

                                    if (var3 != ':') {
                                       try {
                                          StringBuilder var568 = new StringBuilder();
                                          var568.append("expect ':' at ");
                                          var568.append(this.lexer.pos());
                                          var568.append(", actual ");
                                          var568.append(var3);
                                          var2 = new JSONException(var568.toString());
                                          throw var2;
                                       } catch (Throwable var548) {
                                          var10000 = var548;
                                          boolean var610 = false;
                                          break label3203;
                                       }
                                    }
                                 }
                              }

                              String var10;
                              try {
                                 this.lexer.next();
                                 this.lexer.skipWhitespace();
                                 this.lexer.getCurrent();
                                 this.lexer.resetStringPosition();
                                 var10 = JSON.DEFAULT_TYPE_KEY;
                              } catch (Throwable var554) {
                                 var10000 = var554;
                                 boolean var599 = false;
                                 break label3203;
                              }

                              label3206: {
                                 Object var8 = null;
                                 if (var7 == var10) {
                                    try {
                                       if (!this.lexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                          var7 = this.lexer.scanSymbol(this.symbolTable, '"');
                                          var584 = this.config.checkAutoType(var7, null, this.lexer.getFeatures());
                                          if (Map.class.isAssignableFrom(var584)) {
                                             this.lexer.nextToken(16);
                                             if (this.lexer.token() == 13) {
                                                this.lexer.nextToken(16);
                                                break;
                                             }
                                             break label3195;
                                          }
                                          break label3206;
                                       }
                                    } catch (Throwable var558) {
                                       var10000 = var558;
                                       boolean var600 = false;
                                       break label3203;
                                    }
                                 }

                                 try {
                                    this.lexer.nextToken();
                                 } catch (Throwable var553) {
                                    var10000 = var553;
                                    boolean var601 = false;
                                    break label3203;
                                 }

                                 if (var5 != 0) {
                                    try {
                                       this.setContext(var9);
                                    } catch (Throwable var552) {
                                       var10000 = var552;
                                       boolean var602 = false;
                                       break label3203;
                                    }
                                 }

                                 label3146: {
                                    try {
                                       var590 = var1.getType(var7);
                                       if (this.lexer.token() == 8) {
                                          this.lexer.nextToken();
                                          break label3146;
                                       }
                                    } catch (Throwable var557) {
                                       var10000 = var557;
                                       boolean var603 = false;
                                       break label3203;
                                    }

                                    try {
                                       var8 = this.parseObject(var590, var7);
                                    } catch (Throwable var551) {
                                       var10000 = var551;
                                       boolean var604 = false;
                                       break label3203;
                                    }
                                 }

                                 try {
                                    var1.apply(var7, var8);
                                    this.setContext(var9, var8, var7);
                                    this.setContext(var9);
                                    var4 = this.lexer.token();
                                 } catch (Throwable var550) {
                                    var10000 = var550;
                                    boolean var605 = false;
                                    break label3203;
                                 }

                                 if (var4 == 20 || var4 == 15) {
                                    this.setContext(var9);
                                    return var1;
                                 }

                                 if (var4 != 13) {
                                    break label3195;
                                 }

                                 try {
                                    this.lexer.nextToken();
                                 } catch (Throwable var547) {
                                    var10000 = var547;
                                    boolean var606 = false;
                                    break label3203;
                                 }

                                 this.setContext(var9);
                                 return var1;
                              }

                              try {
                                 var566 = this.config.getDeserializer(var584);
                                 this.lexer.nextToken(16);
                                 this.setResolveStatus(2);
                              } catch (Throwable var546) {
                                 var10000 = var546;
                                 boolean var607 = false;
                                 break label3203;
                              }

                              if (var9 != null) {
                                 try {
                                    if (!(var2 instanceof Integer)) {
                                       this.popContext();
                                    }
                                 } catch (Throwable var545) {
                                    var10000 = var545;
                                    boolean var608 = false;
                                    break label3203;
                                 }
                              }

                              try {
                                 var567 = var566.deserialze(this, var584, var2);
                              } catch (Throwable var544) {
                                 var10000 = var544;
                                 boolean var609 = false;
                                 break label3203;
                              }

                              this.setContext(var9);
                              return var567;
                           }

                           try {
                              JSONException var569 = new JSONException("syntax error");
                              throw var569;
                           } catch (Throwable var549) {
                              var10000 = var549;
                              boolean var611 = false;
                              break label3203;
                           }
                        }

                        try {
                           JSONException var565 = new JSONException("syntax error");
                           throw var565;
                        } catch (Throwable var543) {
                           var10000 = var543;
                           boolean var597 = false;
                           break label3203;
                        }
                     }

                     try {
                        StringBuilder var578 = new StringBuilder();
                        var578.append("expect ':' at ");
                        var578.append(this.lexer.pos());
                        JSONException var564 = new JSONException(var578.toString());
                        throw var564;
                     } catch (Throwable var542) {
                        var10000 = var542;
                        boolean var596 = false;
                        break label3203;
                     }
                  }

                  label3090:
                  try {
                     StringBuilder var563 = new StringBuilder();
                     var563.append("expect ':' at ");
                     var563.append(this.lexer.pos());
                     var2 = new JSONException(var563.toString());
                     throw var2;
                  } catch (Throwable var540) {
                     var10000 = var540;
                     boolean var594 = false;
                     break label3090;
                  }
               }

               Throwable var570 = var10000;
               this.setContext(var9);
               throw var570;
            }

            var5++;
         }

         this.setContext(var9);
         return var1;
      }
   }

   public Object parse(Object var1) {
      JSONLexer var6 = this.lexer;
      int var2 = var6.token();
      if (var2 == 2) {
         var1 = var6.integerValue();
         var6.nextToken();
         return var1;
      } else if (var2 != 3) {
         if (var2 != 4) {
            if (var2 != 12) {
               if (var2 != 14) {
                  if (var2 != 18) {
                     if (var2 != 26) {
                        switch (var2) {
                           case 6:
                              var6.nextToken();
                              return Boolean.TRUE;
                           case 7:
                              var6.nextToken();
                              return Boolean.FALSE;
                           case 8:
                              var6.nextToken();
                              return null;
                           case 9:
                              var6.nextToken(18);
                              if (var6.token() == 18) {
                                 var6.nextToken(10);
                                 this.accept(10);
                                 long var3 = var6.integerValue().longValue();
                                 this.accept(2);
                                 this.accept(11);
                                 return new Date(var3);
                              }

                              throw new JSONException("syntax error");
                           default:
                              switch (var2) {
                                 case 20:
                                    if (var6.isBlankInput()) {
                                       return null;
                                    }

                                    StringBuilder var14 = new StringBuilder();
                                    var14.append("unterminated json string, ");
                                    var14.append(var6.info());
                                    throw new JSONException(var14.toString());
                                 case 21:
                                    var6.nextToken();
                                    HashSet var20 = new HashSet();
                                    this.parseArray(var20, var1);
                                    return var20;
                                 case 22:
                                    var6.nextToken();
                                    TreeSet var19 = new TreeSet();
                                    this.parseArray(var19, var1);
                                    return var19;
                                 case 23:
                                    var6.nextToken();
                                    return null;
                                 default:
                                    StringBuilder var13 = new StringBuilder();
                                    var13.append("syntax error, ");
                                    var13.append(var6.info());
                                    throw new JSONException(var13.toString());
                              }
                        }
                     } else {
                        byte[] var12 = var6.bytesValue();
                        var6.nextToken();
                        return var12;
                     }
                  } else if ("NaN".equals(var6.stringVal())) {
                     var6.nextToken();
                     return null;
                  } else {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("syntax error, ");
                     var11.append(var6.info());
                     throw new JSONException(var11.toString());
                  }
               } else {
                  Object var18;
                  if (this.isEnabled(Feature.UseNativeJavaObject)) {
                     var18 = new ArrayList();
                  } else {
                     var18 = new JSONArray();
                  }

                  this.parseArray((Collection)var18, var1);
                  return var6.isEnabled(Feature.UseObjectArray) ? var18.toArray() : var18;
               }
            } else {
               Object var17;
               if (this.isEnabled(Feature.UseNativeJavaObject)) {
                  if (var6.isEnabled(Feature.OrderedField)) {
                     var17 = new HashMap();
                  } else {
                     var17 = new LinkedHashMap();
                  }
               } else {
                  var17 = new JSONObject(var6.isEnabled(Feature.OrderedField));
               }

               return this.parseObject((Map)var17, var1);
            }
         } else {
            String var5 = var6.stringVal();
            var6.nextToken(16);
            if (var6.isEnabled(Feature.AllowISO8601DateFormat)) {
               JSONScanner var10 = new JSONScanner(var5);

               try {
                  if (!var10.scanISO8601DateIfMatch()) {
                     return var5;
                  }

                  var16 = var10.getCalendar().getTime();
               } finally {
                  var10.close();
               }

               return var16;
            } else {
               return var5;
            }
         }
      } else {
         var1 = var6.decimalValue(var6.isEnabled(Feature.UseBigDecimal));
         var6.nextToken();
         return var1;
      }
   }

   public <T> List<T> parseArray(Class<T> var1) {
      ArrayList var2 = new ArrayList();
      this.parseArray(var1, var2);
      return var2;
   }

   public void parseArray(Class<?> var1, Collection var2) {
      this.parseArray(var1, var2);
   }

   public void parseArray(Type var1, Collection var2) {
      this.parseArray(var1, var2, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void parseArray(Type var1, Collection var2, Object var3) {
      int var4;
      label1169: {
         int var5 = this.lexer.token();
         if (var5 != 21) {
            var4 = var5;
            if (var5 != 22) {
               break label1169;
            }
         }

         this.lexer.nextToken();
         var4 = this.lexer.token();
      }

      if (var4 != 14) {
         StringBuilder var193 = new StringBuilder();
         var193.append("field ");
         var193.append(var3);
         var193.append(" expect '[', but ");
         var193.append(JSONToken.name(var4));
         var193.append(", ");
         var193.append(this.lexer.info());
         throw new JSONException(var193.toString());
      } else {
         Object var6;
         if (int.class == var1) {
            var6 = IntegerCodec.instance;
            this.lexer.nextToken(2);
         } else if (String.class == var1) {
            var6 = StringCodec.instance;
            this.lexer.nextToken(4);
         } else {
            var6 = this.config.getDeserializer(var1);
            this.lexer.nextToken(((ObjectDeserializer)var6).getFastMatchToken());
         }

         ParseContext var8 = this.context;
         this.setContext(var2, var3);
         var4 = 0;

         while (true) {
            label1161: {
               Throwable var10000;
               label1172: {
                  label1159: {
                     try {
                        if (!this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                           break label1159;
                        }
                     } catch (Throwable var191) {
                        var10000 = var191;
                        boolean var10001 = false;
                        break label1172;
                     }

                     while (true) {
                        try {
                           if (this.lexer.token() != 16) {
                              break;
                           }

                           this.lexer.nextToken();
                        } catch (Throwable var190) {
                           var10000 = var190;
                           boolean var199 = false;
                           break label1172;
                        }
                     }
                  }

                  int var197;
                  try {
                     var197 = this.lexer.token();
                  } catch (Throwable var189) {
                     var10000 = var189;
                     boolean var200 = false;
                     break label1172;
                  }

                  if (var197 == 15) {
                     this.setContext(var8);
                     this.lexer.nextToken(16);
                     return;
                  }

                  Class var9;
                  try {
                     var9 = int.class;
                  } catch (Throwable var188) {
                     var10000 = var188;
                     boolean var201 = false;
                     break label1172;
                  }

                  Object var7 = null;
                  var3 = null;
                  if (var9 == var1) {
                     try {
                        var2.add(IntegerCodec.instance.deserialze(this, null, null));
                     } catch (Throwable var185) {
                        var10000 = var185;
                        boolean var202 = false;
                        break label1172;
                     }
                  } else if (String.class == var1) {
                     label1174: {
                        try {
                           if (this.lexer.token() == 4) {
                              var3 = this.lexer.stringVal();
                              this.lexer.nextToken(16);
                              break label1174;
                           }
                        } catch (Throwable var186) {
                           var10000 = var186;
                           boolean var203 = false;
                           break label1172;
                        }

                        try {
                           var7 = this.parse();
                        } catch (Throwable var184) {
                           var10000 = var184;
                           boolean var204 = false;
                           break label1172;
                        }

                        if (var7 != null) {
                           try {
                              var3 = var7.toString();
                           } catch (Throwable var183) {
                              var10000 = var183;
                              boolean var205 = false;
                              break label1172;
                           }
                        }
                     }

                     try {
                        var2.add(var3);
                     } catch (Throwable var182) {
                        var10000 = var182;
                        boolean var206 = false;
                        break label1172;
                     }
                  } else {
                     label1138: {
                        label1137: {
                           try {
                              if (this.lexer.token() == 8) {
                                 this.lexer.nextToken();
                                 break label1137;
                              }
                           } catch (Throwable var187) {
                              var10000 = var187;
                              boolean var207 = false;
                              break label1172;
                           }

                           try {
                              var3 = ((ObjectDeserializer)var6).deserialze(this, var1, var4);
                              break label1138;
                           } catch (Throwable var181) {
                              var10000 = var181;
                              boolean var208 = false;
                              break label1172;
                           }
                        }

                        var3 = var7;
                     }

                     try {
                        var2.add(var3);
                        this.checkListResolve(var2);
                     } catch (Throwable var180) {
                        var10000 = var180;
                        boolean var209 = false;
                        break label1172;
                     }
                  }

                  label1110:
                  try {
                     if (this.lexer.token() == 16) {
                        this.lexer.nextToken(((ObjectDeserializer)var6).getFastMatchToken());
                     }
                     break label1161;
                  } catch (Throwable var179) {
                     var10000 = var179;
                     boolean var210 = false;
                     break label1110;
                  }
               }

               Throwable var192 = var10000;
               this.setContext(var8);
               throw var192;
            }

            var4++;
         }
      }
   }

   public final void parseArray(Collection var1) {
      this.parseArray(var1, null);
   }

   public final void parseArray(Collection param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 004: astore 7
      // 006: aload 7
      // 008: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 00d: bipush 21
      // 00f: if_icmpeq 01e
      // 012: aload 7
      // 014: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 019: bipush 22
      // 01b: if_icmpne 025
      // 01e: aload 7
      // 020: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 025: aload 7
      // 027: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 02c: bipush 14
      // 02e: if_icmpne 258
      // 031: aload 7
      // 033: bipush 4
      // 034: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 039: aload 0
      // 03a: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 03d: astore 5
      // 03f: aload 5
      // 041: ifnull 05d
      // 044: aload 5
      // 046: getfield com/alibaba/fastjson/parser/ParseContext.level I
      // 049: sipush 512
      // 04c: if_icmpgt 052
      // 04f: goto 05d
      // 052: new com/alibaba/fastjson/JSONException
      // 055: dup
      // 056: ldc_w "array level > 512"
      // 059: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 05c: athrow
      // 05d: aload 0
      // 05e: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 061: astore 6
      // 063: aload 0
      // 064: aload 1
      // 065: aload 2
      // 066: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 069: pop
      // 06a: bipush 0
      // 06b: istore 3
      // 06c: aload 7
      // 06e: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas Lcom/alibaba/fastjson/parser/Feature;
      // 071: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 076: ifeq 08f
      // 079: aload 7
      // 07b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 080: bipush 16
      // 082: if_icmpne 08f
      // 085: aload 7
      // 087: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 08c: goto 079
      // 08f: aload 7
      // 091: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 096: istore 4
      // 098: aconst_null
      // 099: astore 2
      // 09a: iload 4
      // 09c: bipush 2
      // 09d: if_icmpeq 205
      // 0a0: iload 4
      // 0a2: bipush 3
      // 0a3: if_icmpeq 1d7
      // 0a6: iload 4
      // 0a8: bipush 4
      // 0a9: if_icmpeq 18d
      // 0ac: iload 4
      // 0ae: bipush 6
      // 0b0: if_icmpeq 17d
      // 0b3: iload 4
      // 0b5: bipush 7
      // 0b7: if_icmpeq 16d
      // 0ba: iload 4
      // 0bc: bipush 8
      // 0be: if_icmpeq 162
      // 0c1: iload 4
      // 0c3: bipush 12
      // 0c5: if_icmpeq 143
      // 0c8: iload 4
      // 0ca: bipush 20
      // 0cc: if_icmpeq 136
      // 0cf: iload 4
      // 0d1: bipush 23
      // 0d3: if_icmpeq 12b
      // 0d6: iload 4
      // 0d8: bipush 14
      // 0da: if_icmpeq 0fc
      // 0dd: iload 4
      // 0df: bipush 15
      // 0e1: if_icmpeq 0ec
      // 0e4: aload 0
      // 0e5: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parse ()Ljava/lang/Object;
      // 0e8: astore 2
      // 0e9: goto 216
      // 0ec: aload 7
      // 0ee: bipush 16
      // 0f0: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 0f5: aload 0
      // 0f6: aload 6
      // 0f8: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0fb: return
      // 0fc: new com/alibaba/fastjson/JSONArray
      // 0ff: astore 5
      // 101: aload 5
      // 103: invokespecial com/alibaba/fastjson/JSONArray.<init> ()V
      // 106: aload 0
      // 107: aload 5
      // 109: iload 3
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseArray (Ljava/util/Collection;Ljava/lang/Object;)V
      // 110: aload 5
      // 112: astore 2
      // 113: aload 7
      // 115: getstatic com/alibaba/fastjson/parser/Feature.UseObjectArray Lcom/alibaba/fastjson/parser/Feature;
      // 118: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 11d: ifeq 216
      // 120: aload 5
      // 122: invokeinterface java/util/Collection.toArray ()[Ljava/lang/Object; 1
      // 127: astore 2
      // 128: goto 216
      // 12b: aload 7
      // 12d: bipush 4
      // 12e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 133: goto 216
      // 136: new com/alibaba/fastjson/JSONException
      // 139: astore 1
      // 13a: aload 1
      // 13b: ldc_w "unclosed jsonArray"
      // 13e: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 141: aload 1
      // 142: athrow
      // 143: new com/alibaba/fastjson/JSONObject
      // 146: astore 2
      // 147: aload 2
      // 148: aload 7
      // 14a: getstatic com/alibaba/fastjson/parser/Feature.OrderedField Lcom/alibaba/fastjson/parser/Feature;
      // 14d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 152: invokespecial com/alibaba/fastjson/JSONObject.<init> (Z)V
      // 155: aload 0
      // 156: aload 2
      // 157: iload 3
      // 158: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseObject (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
      // 15e: astore 2
      // 15f: goto 216
      // 162: aload 7
      // 164: bipush 4
      // 165: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 16a: goto 216
      // 16d: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 170: astore 2
      // 171: aload 7
      // 173: bipush 16
      // 175: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 17a: goto 216
      // 17d: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 180: astore 2
      // 181: aload 7
      // 183: bipush 16
      // 185: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 18a: goto 216
      // 18d: aload 7
      // 18f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 194: astore 5
      // 196: aload 7
      // 198: bipush 16
      // 19a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 19f: aload 5
      // 1a1: astore 2
      // 1a2: aload 7
      // 1a4: getstatic com/alibaba/fastjson/parser/Feature.AllowISO8601DateFormat Lcom/alibaba/fastjson/parser/Feature;
      // 1a7: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 1ac: ifeq 216
      // 1af: new com/alibaba/fastjson/parser/JSONScanner
      // 1b2: astore 8
      // 1b4: aload 8
      // 1b6: aload 5
      // 1b8: invokespecial com/alibaba/fastjson/parser/JSONScanner.<init> (Ljava/lang/String;)V
      // 1bb: aload 5
      // 1bd: astore 2
      // 1be: aload 8
      // 1c0: invokevirtual com/alibaba/fastjson/parser/JSONScanner.scanISO8601DateIfMatch ()Z
      // 1c3: ifeq 1cf
      // 1c6: aload 8
      // 1c8: invokevirtual com/alibaba/fastjson/parser/JSONScanner.getCalendar ()Ljava/util/Calendar;
      // 1cb: invokevirtual java/util/Calendar.getTime ()Ljava/util/Date;
      // 1ce: astore 2
      // 1cf: aload 8
      // 1d1: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 1d4: goto 216
      // 1d7: aload 7
      // 1d9: getstatic com/alibaba/fastjson/parser/Feature.UseBigDecimal Lcom/alibaba/fastjson/parser/Feature;
      // 1dc: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 1e1: ifeq 1f0
      // 1e4: aload 7
      // 1e6: bipush 1
      // 1e7: invokeinterface com/alibaba/fastjson/parser/JSONLexer.decimalValue (Z)Ljava/lang/Number; 2
      // 1ec: astore 2
      // 1ed: goto 1f9
      // 1f0: aload 7
      // 1f2: bipush 0
      // 1f3: invokeinterface com/alibaba/fastjson/parser/JSONLexer.decimalValue (Z)Ljava/lang/Number; 2
      // 1f8: astore 2
      // 1f9: aload 7
      // 1fb: bipush 16
      // 1fd: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 202: goto 216
      // 205: aload 7
      // 207: invokeinterface com/alibaba/fastjson/parser/JSONLexer.integerValue ()Ljava/lang/Number; 1
      // 20c: astore 2
      // 20d: aload 7
      // 20f: bipush 16
      // 211: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 216: aload 1
      // 217: aload 2
      // 218: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 21d: pop
      // 21e: aload 0
      // 21f: aload 1
      // 220: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.checkListResolve (Ljava/util/Collection;)V
      // 223: aload 7
      // 225: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 22a: bipush 16
      // 22c: if_icmpne 237
      // 22f: aload 7
      // 231: bipush 4
      // 232: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 237: iinc 3 1
      // 23a: goto 06c
      // 23d: astore 1
      // 23e: goto 250
      // 241: astore 1
      // 242: new com/alibaba/fastjson/JSONException
      // 245: astore 2
      // 246: aload 2
      // 247: ldc_w "unkown error"
      // 24a: aload 1
      // 24b: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 24e: aload 2
      // 24f: athrow
      // 250: aload 0
      // 251: aload 6
      // 253: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 256: aload 1
      // 257: athrow
      // 258: new java/lang/StringBuilder
      // 25b: dup
      // 25c: invokespecial java/lang/StringBuilder.<init> ()V
      // 25f: astore 1
      // 260: aload 1
      // 261: ldc_w "syntax error, expect [, actual "
      // 264: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 267: pop
      // 268: aload 1
      // 269: aload 7
      // 26b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 270: invokestatic com/alibaba/fastjson/parser/JSONToken.name (I)Ljava/lang/String;
      // 273: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 276: pop
      // 277: aload 1
      // 278: ldc_w ", pos "
      // 27b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 27e: pop
      // 27f: aload 1
      // 280: aload 7
      // 282: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 287: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 28a: pop
      // 28b: aload 1
      // 28c: ldc_w ", fieldName "
      // 28f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 292: pop
      // 293: aload 1
      // 294: aload 2
      // 295: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 298: pop
      // 299: new com/alibaba/fastjson/JSONException
      // 29c: dup
      // 29d: aload 1
      // 29e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2a1: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 2a4: athrow
   }

   public Object[] parseArray(Type[] var1) {
      if (this.lexer.token() == 8) {
         this.lexer.nextToken(16);
         return null;
      } else if (this.lexer.token() != 14) {
         StringBuilder var11 = new StringBuilder();
         var11.append("syntax error : ");
         var11.append(this.lexer.tokenName());
         throw new JSONException(var11.toString());
      } else {
         Object[] var6 = new Object[var1.length];
         if (var1.length == 0) {
            this.lexer.nextToken(15);
            if (this.lexer.token() == 15) {
               this.lexer.nextToken(16);
               return new Object[0];
            } else {
               throw new JSONException("syntax error");
            }
         } else {
            this.lexer.nextToken(2);

            for (int var2 = 0; var2 < var1.length; var2++) {
               Object var5;
               if (this.lexer.token() == 8) {
                  this.lexer.nextToken(16);
                  var5 = null;
               } else {
                  Type var7 = var1[var2];
                  if (var7 == int.class || var7 == Integer.class) {
                     if (this.lexer.token() == 2) {
                        var5 = this.lexer.intValue();
                        this.lexer.nextToken(16);
                     } else {
                        var5 = TypeUtils.cast(this.parse(), var7, this.config);
                     }
                  } else if (var7 == String.class) {
                     if (this.lexer.token() == 4) {
                        var5 = this.lexer.stringVal();
                        this.lexer.nextToken(16);
                     } else {
                        var5 = TypeUtils.cast(this.parse(), var7, this.config);
                     }
                  } else {
                     boolean var4;
                     label96: {
                        if (var2 == var1.length - 1 && var7 instanceof Class) {
                           var5 = (Class)var7;
                           if (var5 != byte[].class && var5 != char[].class || this.lexer.token() != 4) {
                              var4 = var5.isArray();
                              var5 = var5.getComponentType();
                              break label96;
                           }
                        }

                        var5 = null;
                        var4 = false;
                     }

                     if (var4 && this.lexer.token() != 14) {
                        ArrayList var8 = new ArrayList();
                        ObjectDeserializer var14 = this.config.getDeserializer((Type)var5);
                        int var3 = var14.getFastMatchToken();
                        if (this.lexer.token() != 15) {
                           while (true) {
                              var8.add(var14.deserialze(this, var7, null));
                              if (this.lexer.token() != 16) {
                                 if (this.lexer.token() != 15) {
                                    StringBuilder var9 = new StringBuilder();
                                    var9.append("syntax error :");
                                    var9.append(JSONToken.name(this.lexer.token()));
                                    throw new JSONException(var9.toString());
                                 }
                                 break;
                              }

                              this.lexer.nextToken(var3);
                           }
                        }

                        var5 = TypeUtils.cast(var8, var7, this.config);
                     } else {
                        var5 = this.config.getDeserializer(var7).deserialze(this, var7, var2);
                     }
                  }
               }

               var6[var2] = var5;
               if (this.lexer.token() == 15) {
                  break;
               }

               if (this.lexer.token() != 16) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("syntax error :");
                  var10.append(JSONToken.name(this.lexer.token()));
                  throw new JSONException(var10.toString());
               }

               if (var2 == var1.length - 1) {
                  this.lexer.nextToken(15);
               } else {
                  this.lexer.nextToken(2);
               }
            }

            if (this.lexer.token() == 15) {
               this.lexer.nextToken(16);
               return var6;
            } else {
               throw new JSONException("syntax error");
            }
         }
      }
   }

   public Object parseArrayWithType(Type var1) {
      if (this.lexer.token() == 8) {
         this.lexer.nextToken();
         return null;
      } else {
         Type[] var2 = ((ParameterizedType)var1).getActualTypeArguments();
         if (var2.length == 1) {
            Type var11 = var2[0];
            if (var11 instanceof Class) {
               ArrayList var9 = new ArrayList();
               this.parseArray((Class<?>)var11, var9);
               return var9;
            } else if (var11 instanceof WildcardType) {
               WildcardType var17 = (WildcardType)var11;
               Type var14 = var17.getUpperBounds()[0];
               if (Object.class.equals(var14)) {
                  if (var17.getLowerBounds().length == 0) {
                     return this.parse();
                  } else {
                     StringBuilder var15 = new StringBuilder();
                     var15.append("not support type : ");
                     var15.append(var1);
                     throw new JSONException(var15.toString());
                  }
               } else {
                  ArrayList var8 = new ArrayList();
                  this.parseArray((Class<?>)var14, var8);
                  return var8;
               }
            } else {
               if (var11 instanceof TypeVariable) {
                  TypeVariable var3 = (TypeVariable)var11;
                  Type[] var4 = var3.getBounds();
                  if (var4.length != 1) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("not support : ");
                     var7.append(var3);
                     throw new JSONException(var7.toString());
                  }

                  Type var16 = var4[0];
                  if (var16 instanceof Class) {
                     ArrayList var6 = new ArrayList();
                     this.parseArray((Class<?>)var16, var6);
                     return var6;
                  }
               }

               if (var11 instanceof ParameterizedType) {
                  ParameterizedType var5 = (ParameterizedType)var11;
                  ArrayList var13 = new ArrayList();
                  this.parseArray(var5, var13);
                  return var13;
               } else {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("TODO : ");
                  var12.append(var1);
                  throw new JSONException(var12.toString());
               }
            }
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("not support type ");
            var10.append(var1);
            throw new JSONException(var10.toString());
         }
      }
   }

   public void parseExtra(Object var1, String var2) {
      this.lexer.nextTokenWithColon();
      List var5 = this.extraTypeProviders;
      Type var3 = null;
      List var4 = null;
      if (var5 != null) {
         Iterator var9 = var5.iterator();
         var3 = var4;

         while (var9.hasNext()) {
            var3 = ((ExtraTypeProvider)var9.next()).getExtraType(var1, var2);
         }
      }

      if (var3 == null) {
         var3 = (Type)this.parse();
      } else {
         var3 = this.parseObject(var3);
      }

      if (var1 instanceof ExtraProcessable) {
         ((ExtraProcessable)var1).processExtra(var2, var3);
      } else {
         var4 = this.extraProcessors;
         if (var4 != null) {
            Iterator var8 = var4.iterator();

            while (var8.hasNext()) {
               ((ExtraProcessor)var8.next()).processExtra(var1, var2, var3);
            }
         }

         if (this.resolveStatus == 1) {
            this.resolveStatus = 0;
         }
      }
   }

   public Object parseKey() {
      if (this.lexer.token() == 18) {
         String var1 = this.lexer.stringVal();
         this.lexer.nextToken(16);
         return var1;
      } else {
         return this.parse(null);
      }
   }

   public JSONObject parseObject() {
      Object var1 = this.parseObject((Map)(new JSONObject(this.lexer.isEnabled(Feature.OrderedField))));
      if (var1 instanceof JSONObject) {
         return (JSONObject)var1;
      } else {
         return var1 == null ? null : new JSONObject((Map<String, Object>)var1);
      }
   }

   public <T> T parseObject(Class<T> var1) {
      return this.parseObject(var1, null);
   }

   public <T> T parseObject(Type var1) {
      return this.parseObject(var1, null);
   }

   public <T> T parseObject(Type param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 04: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 09: istore 3
      // 0a: iload 3
      // 0b: bipush 8
      // 0d: if_icmpne 1e
      // 10: aload 0
      // 11: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 14: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 19: aload 1
      // 1a: invokestatic com/alibaba/fastjson/util/TypeUtils.optionalEmpty (Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 1d: areturn
      // 1e: iload 3
      // 1f: bipush 4
      // 20: if_icmpne 5e
      // 23: aload 1
      // 24: ldc_w [B
      // 27: if_acmpne 3f
      // 2a: aload 0
      // 2b: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 2e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.bytesValue ()[B 1
      // 33: astore 1
      // 34: aload 0
      // 35: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 38: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 3d: aload 1
      // 3e: areturn
      // 3f: aload 1
      // 40: ldc_w [C
      // 43: if_acmpne 5e
      // 46: aload 0
      // 47: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 4a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 4f: astore 1
      // 50: aload 0
      // 51: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 54: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 59: aload 1
      // 5a: invokevirtual java/lang/String.toCharArray ()[C
      // 5d: areturn
      // 5e: aload 0
      // 5f: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 62: aload 1
      // 63: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 66: astore 4
      // 68: aload 4
      // 6a: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 6d: ldc_w com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 70: if_acmpne cb
      // 73: aload 0
      // 74: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 77: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 7c: bipush 12
      // 7e: if_icmpeq be
      // 81: aload 0
      // 82: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 85: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 8a: bipush 14
      // 8c: if_icmpne 92
      // 8f: goto be
      // 92: new com/alibaba/fastjson/JSONException
      // 95: astore 1
      // 96: new java/lang/StringBuilder
      // 99: astore 2
      // 9a: aload 2
      // 9b: invokespecial java/lang/StringBuilder.<init> ()V
      // 9e: aload 2
      // 9f: ldc_w "syntax error,expect start with { or [,but actually start with "
      // a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // a5: pop
      // a6: aload 2
      // a7: aload 0
      // a8: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // ab: invokeinterface com/alibaba/fastjson/parser/JSONLexer.tokenName ()Ljava/lang/String; 1
      // b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b3: pop
      // b4: aload 1
      // b5: aload 2
      // b6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b9: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // bc: aload 1
      // bd: athrow
      // be: aload 4
      // c0: checkcast com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // c3: aload 0
      // c4: aload 1
      // c5: aload 2
      // c6: bipush 0
      // c7: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;
      // ca: areturn
      // cb: aload 4
      // cd: aload 0
      // ce: aload 1
      // cf: aload 2
      // d0: invokeinterface com/alibaba/fastjson/parser/deserializer/ObjectDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object; 4
      // d5: astore 1
      // d6: aload 1
      // d7: areturn
      // d8: astore 1
      // d9: new com/alibaba/fastjson/JSONException
      // dc: dup
      // dd: aload 1
      // de: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // e1: aload 1
      // e2: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // e5: athrow
      // e6: astore 1
      // e7: aload 1
      // e8: athrow
   }

   public Object parseObject(Map var1) {
      return this.parseObject(var1, null);
   }

   public final Object parseObject(Map param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: aload 0
      // 0001: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 0004: astore 16
      // 0006: aload 16
      // 0008: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 000d: bipush 8
      // 000f: if_icmpne 001b
      // 0012: aload 16
      // 0014: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0019: aconst_null
      // 001a: areturn
      // 001b: aload 16
      // 001d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0022: bipush 13
      // 0024: if_icmpne 0030
      // 0027: aload 16
      // 0029: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 002e: aload 1
      // 002f: areturn
      // 0030: aload 16
      // 0032: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0037: bipush 4
      // 0038: if_icmpne 0051
      // 003b: aload 16
      // 003d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 0042: invokevirtual java/lang/String.length ()I
      // 0045: ifne 0051
      // 0048: aload 16
      // 004a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 004f: aload 1
      // 0050: areturn
      // 0051: aload 16
      // 0053: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0058: bipush 12
      // 005a: if_icmpeq 00a8
      // 005d: aload 16
      // 005f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0064: bipush 16
      // 0066: if_icmpne 006c
      // 0069: goto 00a8
      // 006c: new java/lang/StringBuilder
      // 006f: dup
      // 0070: invokespecial java/lang/StringBuilder.<init> ()V
      // 0073: astore 1
      // 0074: aload 1
      // 0075: ldc_w "syntax error, expect {, actual "
      // 0078: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 007b: pop
      // 007c: aload 1
      // 007d: aload 16
      // 007f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.tokenName ()Ljava/lang/String; 1
      // 0084: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0087: pop
      // 0088: aload 1
      // 0089: ldc_w ", "
      // 008c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 008f: pop
      // 0090: aload 1
      // 0091: aload 16
      // 0093: invokeinterface com/alibaba/fastjson/parser/JSONLexer.info ()Ljava/lang/String; 1
      // 0098: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 009b: pop
      // 009c: new com/alibaba/fastjson/JSONException
      // 009f: dup
      // 00a0: aload 1
      // 00a1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 00a4: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 00a7: athrow
      // 00a8: aload 0
      // 00a9: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 00ac: astore 9
      // 00ae: aload 9
      // 00b0: astore 11
      // 00b2: aload 1
      // 00b3: instanceof com/alibaba/fastjson/JSONObject
      // 00b6: istore 8
      // 00b8: iload 8
      // 00ba: ifeq 00cd
      // 00bd: aload 9
      // 00bf: astore 11
      // 00c1: aload 1
      // 00c2: checkcast com/alibaba/fastjson/JSONObject
      // 00c5: invokevirtual com/alibaba/fastjson/JSONObject.getInnerMap ()Ljava/util/Map;
      // 00c8: astore 13
      // 00ca: goto 00d0
      // 00cd: aload 1
      // 00ce: astore 13
      // 00d0: bipush 0
      // 00d1: istore 5
      // 00d3: aload 9
      // 00d5: astore 11
      // 00d7: aload 16
      // 00d9: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 00de: aload 9
      // 00e0: astore 11
      // 00e2: aload 16
      // 00e4: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 00e9: istore 4
      // 00eb: iload 4
      // 00ed: istore 6
      // 00ef: aload 9
      // 00f1: astore 11
      // 00f3: aload 16
      // 00f5: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas Lcom/alibaba/fastjson/parser/Feature;
      // 00f8: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 00fd: ifeq 0132
      // 0100: iload 4
      // 0102: istore 6
      // 0104: iload 4
      // 0106: bipush 44
      // 0108: if_icmpne 0132
      // 010b: aload 9
      // 010d: astore 11
      // 010f: aload 16
      // 0111: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 0116: pop
      // 0117: aload 9
      // 0119: astore 11
      // 011b: aload 16
      // 011d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 0122: aload 9
      // 0124: astore 11
      // 0126: aload 16
      // 0128: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 012d: istore 4
      // 012f: goto 0100
      // 0132: bipush 1
      // 0133: istore 7
      // 0135: iload 6
      // 0137: bipush 34
      // 0139: if_icmpne 01d1
      // 013c: aload 9
      // 013e: astore 11
      // 0140: aload 16
      // 0142: aload 0
      // 0143: getfield com/alibaba/fastjson/parser/DefaultJSONParser.symbolTable Lcom/alibaba/fastjson/parser/SymbolTable;
      // 0146: bipush 34
      // 0148: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 014d: astore 10
      // 014f: aload 9
      // 0151: astore 11
      // 0153: aload 16
      // 0155: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 015a: aload 9
      // 015c: astore 11
      // 015e: aload 16
      // 0160: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 0165: bipush 58
      // 0167: if_icmpne 0174
      // 016a: bipush 0
      // 016b: istore 4
      // 016d: aload 10
      // 016f: astore 12
      // 0171: goto 053b
      // 0174: aload 9
      // 0176: astore 11
      // 0178: new com/alibaba/fastjson/JSONException
      // 017b: astore 2
      // 017c: aload 9
      // 017e: astore 11
      // 0180: new java/lang/StringBuilder
      // 0183: astore 1
      // 0184: aload 9
      // 0186: astore 11
      // 0188: aload 1
      // 0189: invokespecial java/lang/StringBuilder.<init> ()V
      // 018c: aload 9
      // 018e: astore 11
      // 0190: aload 1
      // 0191: ldc_w "expect ':' at "
      // 0194: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0197: pop
      // 0198: aload 9
      // 019a: astore 11
      // 019c: aload 1
      // 019d: aload 16
      // 019f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 01a4: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 01a7: pop
      // 01a8: aload 9
      // 01aa: astore 11
      // 01ac: aload 1
      // 01ad: ldc_w ", name "
      // 01b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01b3: pop
      // 01b4: aload 9
      // 01b6: astore 11
      // 01b8: aload 1
      // 01b9: aload 10
      // 01bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 01be: pop
      // 01bf: aload 9
      // 01c1: astore 11
      // 01c3: aload 2
      // 01c4: aload 1
      // 01c5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 01c8: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 01cb: aload 9
      // 01cd: astore 11
      // 01cf: aload 2
      // 01d0: athrow
      // 01d1: iload 6
      // 01d3: bipush 125
      // 01d5: if_icmpne 025a
      // 01d8: aload 9
      // 01da: astore 11
      // 01dc: aload 16
      // 01de: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 01e3: pop
      // 01e4: aload 9
      // 01e6: astore 11
      // 01e8: aload 16
      // 01ea: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 01ef: aload 9
      // 01f1: astore 11
      // 01f3: aload 16
      // 01f5: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 01fa: aload 9
      // 01fc: astore 10
      // 01fe: iload 5
      // 0200: ifne 0252
      // 0203: aload 9
      // 0205: astore 11
      // 0207: aload 0
      // 0208: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 020b: astore 10
      // 020d: aload 10
      // 020f: ifnull 023b
      // 0212: aload 9
      // 0214: astore 11
      // 0216: aload 2
      // 0217: aload 10
      // 0219: getfield com/alibaba/fastjson/parser/ParseContext.fieldName Ljava/lang/Object;
      // 021c: if_acmpne 023b
      // 021f: aload 9
      // 0221: astore 11
      // 0223: aload 1
      // 0224: aload 0
      // 0225: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0228: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 022b: if_acmpne 023b
      // 022e: aload 9
      // 0230: astore 11
      // 0232: aload 0
      // 0233: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0236: astore 10
      // 0238: goto 0252
      // 023b: aload 9
      // 023d: astore 11
      // 023f: aload 0
      // 0240: aload 1
      // 0241: aload 2
      // 0242: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0245: astore 2
      // 0246: aload 9
      // 0248: astore 10
      // 024a: aload 9
      // 024c: ifnonnull 0252
      // 024f: aload 2
      // 0250: astore 10
      // 0252: aload 0
      // 0253: aload 10
      // 0255: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0258: aload 1
      // 0259: areturn
      // 025a: iload 6
      // 025c: bipush 39
      // 025e: if_icmpne 0302
      // 0261: aload 9
      // 0263: astore 11
      // 0265: aload 16
      // 0267: getstatic com/alibaba/fastjson/parser/Feature.AllowSingleQuotes Lcom/alibaba/fastjson/parser/Feature;
      // 026a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 026f: ifeq 02e9
      // 0272: aload 9
      // 0274: astore 11
      // 0276: aload 16
      // 0278: aload 0
      // 0279: getfield com/alibaba/fastjson/parser/DefaultJSONParser.symbolTable Lcom/alibaba/fastjson/parser/SymbolTable;
      // 027c: bipush 39
      // 027e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 0283: astore 10
      // 0285: aload 9
      // 0287: astore 11
      // 0289: aload 16
      // 028b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 0290: aload 9
      // 0292: astore 11
      // 0294: aload 16
      // 0296: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 029b: bipush 58
      // 029d: if_icmpne 02a3
      // 02a0: goto 016a
      // 02a3: aload 9
      // 02a5: astore 11
      // 02a7: new com/alibaba/fastjson/JSONException
      // 02aa: astore 2
      // 02ab: aload 9
      // 02ad: astore 11
      // 02af: new java/lang/StringBuilder
      // 02b2: astore 1
      // 02b3: aload 9
      // 02b5: astore 11
      // 02b7: aload 1
      // 02b8: invokespecial java/lang/StringBuilder.<init> ()V
      // 02bb: aload 9
      // 02bd: astore 11
      // 02bf: aload 1
      // 02c0: ldc_w "expect ':' at "
      // 02c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02c6: pop
      // 02c7: aload 9
      // 02c9: astore 11
      // 02cb: aload 1
      // 02cc: aload 16
      // 02ce: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 02d3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 02d6: pop
      // 02d7: aload 9
      // 02d9: astore 11
      // 02db: aload 2
      // 02dc: aload 1
      // 02dd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 02e0: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 02e3: aload 9
      // 02e5: astore 11
      // 02e7: aload 2
      // 02e8: athrow
      // 02e9: aload 9
      // 02eb: astore 11
      // 02ed: new com/alibaba/fastjson/JSONException
      // 02f0: astore 1
      // 02f1: aload 9
      // 02f3: astore 11
      // 02f5: aload 1
      // 02f6: ldc_w "syntax error"
      // 02f9: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 02fc: aload 9
      // 02fe: astore 11
      // 0300: aload 1
      // 0301: athrow
      // 0302: iload 6
      // 0304: bipush 26
      // 0306: if_icmpeq 10f4
      // 0309: iload 6
      // 030b: bipush 44
      // 030d: if_icmpeq 10db
      // 0310: iload 6
      // 0312: bipush 48
      // 0314: if_icmplt 031e
      // 0317: iload 6
      // 0319: bipush 57
      // 031b: if_icmple 0325
      // 031e: iload 6
      // 0320: bipush 45
      // 0322: if_icmpne 043e
      // 0325: aload 9
      // 0327: astore 11
      // 0329: aload 16
      // 032b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 0330: aload 9
      // 0332: astore 11
      // 0334: aload 16
      // 0336: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanNumber ()V 1
      // 033b: aload 9
      // 033d: astore 11
      // 033f: aload 16
      // 0341: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0346: bipush 2
      // 0347: if_icmpne 035a
      // 034a: aload 9
      // 034c: astore 11
      // 034e: aload 16
      // 0350: invokeinterface com/alibaba/fastjson/parser/JSONLexer.integerValue ()Ljava/lang/Number; 1
      // 0355: astore 10
      // 0357: goto 0368
      // 035a: aload 9
      // 035c: astore 11
      // 035e: aload 16
      // 0360: bipush 1
      // 0361: invokeinterface com/alibaba/fastjson/parser/JSONLexer.decimalValue (Z)Ljava/lang/Number; 2
      // 0366: astore 10
      // 0368: aload 9
      // 036a: astore 11
      // 036c: aload 16
      // 036e: getstatic com/alibaba/fastjson/parser/Feature.NonStringKeyAsString Lcom/alibaba/fastjson/parser/Feature;
      // 0371: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0376: ifne 038c
      // 0379: aload 10
      // 037b: astore 11
      // 037d: iload 8
      // 037f: ifeq 0385
      // 0382: goto 038c
      // 0385: aload 11
      // 0387: astore 10
      // 0389: goto 039e
      // 038c: aload 9
      // 038e: astore 11
      // 0390: aload 10
      // 0392: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0395: astore 10
      // 0397: aload 10
      // 0399: astore 11
      // 039b: goto 0385
      // 039e: aload 9
      // 03a0: astore 11
      // 03a2: aload 16
      // 03a4: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 03a9: bipush 58
      // 03ab: if_icmpne 03b1
      // 03ae: goto 016a
      // 03b1: aload 9
      // 03b3: astore 11
      // 03b5: new com/alibaba/fastjson/JSONException
      // 03b8: astore 2
      // 03b9: aload 9
      // 03bb: astore 11
      // 03bd: new java/lang/StringBuilder
      // 03c0: astore 1
      // 03c1: aload 9
      // 03c3: astore 11
      // 03c5: aload 1
      // 03c6: invokespecial java/lang/StringBuilder.<init> ()V
      // 03c9: aload 9
      // 03cb: astore 11
      // 03cd: aload 1
      // 03ce: ldc_w "parse number key error"
      // 03d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03d4: pop
      // 03d5: aload 9
      // 03d7: astore 11
      // 03d9: aload 1
      // 03da: aload 16
      // 03dc: invokeinterface com/alibaba/fastjson/parser/JSONLexer.info ()Ljava/lang/String; 1
      // 03e1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03e4: pop
      // 03e5: aload 9
      // 03e7: astore 11
      // 03e9: aload 2
      // 03ea: aload 1
      // 03eb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03ee: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 03f1: aload 9
      // 03f3: astore 11
      // 03f5: aload 2
      // 03f6: athrow
      // 03f7: astore 1
      // 03f8: aload 9
      // 03fa: astore 11
      // 03fc: new com/alibaba/fastjson/JSONException
      // 03ff: astore 1
      // 0400: aload 9
      // 0402: astore 11
      // 0404: new java/lang/StringBuilder
      // 0407: astore 2
      // 0408: aload 9
      // 040a: astore 11
      // 040c: aload 2
      // 040d: invokespecial java/lang/StringBuilder.<init> ()V
      // 0410: aload 9
      // 0412: astore 11
      // 0414: aload 2
      // 0415: ldc_w "parse number key error"
      // 0418: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 041b: pop
      // 041c: aload 9
      // 041e: astore 11
      // 0420: aload 2
      // 0421: aload 16
      // 0423: invokeinterface com/alibaba/fastjson/parser/JSONLexer.info ()Ljava/lang/String; 1
      // 0428: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 042b: pop
      // 042c: aload 9
      // 042e: astore 11
      // 0430: aload 1
      // 0431: aload 2
      // 0432: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0435: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0438: aload 9
      // 043a: astore 11
      // 043c: aload 1
      // 043d: athrow
      // 043e: iload 6
      // 0440: bipush 123
      // 0442: if_icmpeq 0505
      // 0445: iload 6
      // 0447: bipush 91
      // 0449: if_icmpne 044f
      // 044c: goto 0505
      // 044f: aload 9
      // 0451: astore 11
      // 0453: aload 16
      // 0455: getstatic com/alibaba/fastjson/parser/Feature.AllowUnQuotedFieldNames Lcom/alibaba/fastjson/parser/Feature;
      // 0458: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 045d: ifeq 04ec
      // 0460: aload 9
      // 0462: astore 11
      // 0464: aload 16
      // 0466: aload 0
      // 0467: getfield com/alibaba/fastjson/parser/DefaultJSONParser.symbolTable Lcom/alibaba/fastjson/parser/SymbolTable;
      // 046a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbolUnQuoted (Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String; 2
      // 046f: astore 10
      // 0471: aload 9
      // 0473: astore 11
      // 0475: aload 16
      // 0477: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 047c: aload 9
      // 047e: astore 11
      // 0480: aload 16
      // 0482: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 0487: istore 3
      // 0488: iload 3
      // 0489: bipush 58
      // 048b: if_icmpne 0491
      // 048e: goto 016a
      // 0491: aload 9
      // 0493: astore 11
      // 0495: new com/alibaba/fastjson/JSONException
      // 0498: astore 1
      // 0499: aload 9
      // 049b: astore 11
      // 049d: new java/lang/StringBuilder
      // 04a0: astore 2
      // 04a1: aload 9
      // 04a3: astore 11
      // 04a5: aload 2
      // 04a6: invokespecial java/lang/StringBuilder.<init> ()V
      // 04a9: aload 9
      // 04ab: astore 11
      // 04ad: aload 2
      // 04ae: ldc_w "expect ':' at "
      // 04b1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04b4: pop
      // 04b5: aload 9
      // 04b7: astore 11
      // 04b9: aload 2
      // 04ba: aload 16
      // 04bc: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 04c1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 04c4: pop
      // 04c5: aload 9
      // 04c7: astore 11
      // 04c9: aload 2
      // 04ca: ldc ", actual "
      // 04cc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04cf: pop
      // 04d0: aload 9
      // 04d2: astore 11
      // 04d4: aload 2
      // 04d5: iload 3
      // 04d6: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 04d9: pop
      // 04da: aload 9
      // 04dc: astore 11
      // 04de: aload 1
      // 04df: aload 2
      // 04e0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 04e3: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 04e6: aload 9
      // 04e8: astore 11
      // 04ea: aload 1
      // 04eb: athrow
      // 04ec: aload 9
      // 04ee: astore 11
      // 04f0: new com/alibaba/fastjson/JSONException
      // 04f3: astore 1
      // 04f4: aload 9
      // 04f6: astore 11
      // 04f8: aload 1
      // 04f9: ldc_w "syntax error"
      // 04fc: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 04ff: aload 9
      // 0501: astore 11
      // 0503: aload 1
      // 0504: athrow
      // 0505: aload 9
      // 0507: astore 11
      // 0509: aload 0
      // 050a: getfield com/alibaba/fastjson/parser/DefaultJSONParser.objectKeyLevel I
      // 050d: istore 4
      // 050f: aload 9
      // 0511: astore 11
      // 0513: aload 0
      // 0514: iload 4
      // 0516: bipush 1
      // 0517: iadd
      // 0518: putfield com/alibaba/fastjson/parser/DefaultJSONParser.objectKeyLevel I
      // 051b: iload 4
      // 051d: sipush 512
      // 0520: if_icmpgt 10c2
      // 0523: aload 9
      // 0525: astore 11
      // 0527: aload 16
      // 0529: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 052e: aload 9
      // 0530: astore 11
      // 0532: aload 0
      // 0533: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parse ()Ljava/lang/Object;
      // 0536: astore 12
      // 0538: bipush 1
      // 0539: istore 4
      // 053b: iload 4
      // 053d: ifne 0557
      // 0540: aload 9
      // 0542: astore 11
      // 0544: aload 16
      // 0546: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 054b: pop
      // 054c: aload 9
      // 054e: astore 11
      // 0550: aload 16
      // 0552: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 0557: aload 9
      // 0559: astore 11
      // 055b: aload 16
      // 055d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 0562: istore 6
      // 0564: aload 9
      // 0566: astore 11
      // 0568: aload 16
      // 056a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 056f: aload 9
      // 0571: astore 11
      // 0573: aload 12
      // 0575: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY Ljava/lang/String;
      // 0578: if_acmpne 083e
      // 057b: aload 9
      // 057d: astore 11
      // 057f: aload 16
      // 0581: getstatic com/alibaba/fastjson/parser/Feature.DisableSpecialKeyDetect Lcom/alibaba/fastjson/parser/Feature;
      // 0584: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0589: ifne 083e
      // 058c: aload 9
      // 058e: astore 11
      // 0590: aload 16
      // 0592: aload 0
      // 0593: getfield com/alibaba/fastjson/parser/DefaultJSONParser.symbolTable Lcom/alibaba/fastjson/parser/SymbolTable;
      // 0596: bipush 34
      // 0598: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String; 3
      // 059d: astore 12
      // 059f: aload 9
      // 05a1: astore 11
      // 05a3: aload 16
      // 05a5: getstatic com/alibaba/fastjson/parser/Feature.IgnoreAutoType Lcom/alibaba/fastjson/parser/Feature;
      // 05a8: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 05ad: ifeq 05b3
      // 05b0: goto 08c2
      // 05b3: aload 1
      // 05b4: ifnull 05d7
      // 05b7: aload 9
      // 05b9: astore 11
      // 05bb: aload 1
      // 05bc: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 05bf: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 05c2: aload 12
      // 05c4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05c7: ifeq 05d7
      // 05ca: aload 9
      // 05cc: astore 11
      // 05ce: aload 1
      // 05cf: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 05d2: astore 10
      // 05d4: goto 05eb
      // 05d7: aload 9
      // 05d9: astore 11
      // 05db: ldc_w "java.util.HashMap"
      // 05de: aload 12
      // 05e0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05e3: ifeq 05ee
      // 05e6: ldc_w java/util/HashMap
      // 05e9: astore 10
      // 05eb: goto 0663
      // 05ee: aload 9
      // 05f0: astore 11
      // 05f2: ldc_w "java.util.LinkedHashMap"
      // 05f5: aload 12
      // 05f7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05fa: ifeq 0605
      // 05fd: ldc_w java/util/LinkedHashMap
      // 0600: astore 10
      // 0602: goto 05eb
      // 0605: bipush 0
      // 0606: istore 4
      // 0608: iload 7
      // 060a: istore 6
      // 060c: aload 9
      // 060e: astore 11
      // 0610: iload 4
      // 0612: aload 12
      // 0614: invokevirtual java/lang/String.length ()I
      // 0617: if_icmpge 0641
      // 061a: aload 9
      // 061c: astore 11
      // 061e: aload 12
      // 0620: iload 4
      // 0622: invokevirtual java/lang/String.charAt (I)C
      // 0625: istore 6
      // 0627: iload 6
      // 0629: bipush 48
      // 062b: if_icmplt 063e
      // 062e: iload 6
      // 0630: bipush 57
      // 0632: if_icmple 0638
      // 0635: goto 063e
      // 0638: iinc 4 1
      // 063b: goto 0608
      // 063e: bipush 0
      // 063f: istore 6
      // 0641: iload 6
      // 0643: ifne 0660
      // 0646: aload 9
      // 0648: astore 11
      // 064a: aload 0
      // 064b: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 064e: aload 12
      // 0650: aconst_null
      // 0651: aload 16
      // 0653: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getFeatures ()I 1
      // 0658: invokevirtual com/alibaba/fastjson/parser/ParserConfig.checkAutoType (Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class;
      // 065b: astore 10
      // 065d: goto 0663
      // 0660: aconst_null
      // 0661: astore 10
      // 0663: aload 10
      // 0665: ifnonnull 067c
      // 0668: aload 9
      // 066a: astore 11
      // 066c: aload 13
      // 066e: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY Ljava/lang/String;
      // 0671: aload 12
      // 0673: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0678: pop
      // 0679: goto 05b0
      // 067c: aload 9
      // 067e: astore 11
      // 0680: aload 16
      // 0682: bipush 16
      // 0684: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 0689: aload 9
      // 068b: astore 11
      // 068d: aload 16
      // 068f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0694: bipush 13
      // 0696: if_icmpne 075c
      // 0699: aload 9
      // 069b: astore 11
      // 069d: aload 16
      // 069f: bipush 16
      // 06a1: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 06a6: aload 9
      // 06a8: astore 11
      // 06aa: aload 0
      // 06ab: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 06ae: aload 10
      // 06b0: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 06b3: instanceof com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 06b6: ifeq 06cb
      // 06b9: aload 9
      // 06bb: astore 11
      // 06bd: aload 1
      // 06be: aload 10
      // 06c0: aload 0
      // 06c1: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 06c4: invokestatic com/alibaba/fastjson/util/TypeUtils.cast (Ljava/lang/Object;Ljava/lang/Class;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;
      // 06c7: astore 2
      // 06c8: goto 06cd
      // 06cb: aconst_null
      // 06cc: astore 2
      // 06cd: aload 2
      // 06ce: astore 1
      // 06cf: aload 2
      // 06d0: ifnonnull 0739
      // 06d3: aload 10
      // 06d5: ldc_w java/lang/Cloneable
      // 06d8: if_acmpne 06ea
      // 06db: aload 9
      // 06dd: astore 11
      // 06df: new java/util/HashMap
      // 06e2: dup
      // 06e3: invokespecial java/util/HashMap.<init> ()V
      // 06e6: astore 1
      // 06e7: goto 0739
      // 06ea: aload 9
      // 06ec: astore 11
      // 06ee: ldc_w "java.util.Collections$EmptyMap"
      // 06f1: aload 12
      // 06f3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 06f6: ifeq 0704
      // 06f9: aload 9
      // 06fb: astore 11
      // 06fd: invokestatic java/util/Collections.emptyMap ()Ljava/util/Map;
      // 0700: astore 1
      // 0701: goto 0739
      // 0704: aload 9
      // 0706: astore 11
      // 0708: ldc_w "java.util.Collections$UnmodifiableMap"
      // 070b: aload 12
      // 070d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0710: ifeq 072f
      // 0713: aload 9
      // 0715: astore 11
      // 0717: new java/util/HashMap
      // 071a: astore 1
      // 071b: aload 9
      // 071d: astore 11
      // 071f: aload 1
      // 0720: invokespecial java/util/HashMap.<init> ()V
      // 0723: aload 9
      // 0725: astore 11
      // 0727: aload 1
      // 0728: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 072b: astore 1
      // 072c: goto 0739
      // 072f: aload 9
      // 0731: astore 11
      // 0733: aload 10
      // 0735: invokevirtual java/lang/Class.newInstance ()Ljava/lang/Object;
      // 0738: astore 1
      // 0739: aload 0
      // 073a: aload 9
      // 073c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 073f: aload 1
      // 0740: areturn
      // 0741: astore 2
      // 0742: aload 9
      // 0744: astore 11
      // 0746: new com/alibaba/fastjson/JSONException
      // 0749: astore 1
      // 074a: aload 9
      // 074c: astore 11
      // 074e: aload 1
      // 074f: ldc_w "create instance error"
      // 0752: aload 2
      // 0753: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0756: aload 9
      // 0758: astore 11
      // 075a: aload 1
      // 075b: athrow
      // 075c: aload 9
      // 075e: astore 11
      // 0760: aload 0
      // 0761: bipush 2
      // 0762: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 0765: aload 9
      // 0767: astore 11
      // 0769: aload 0
      // 076a: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 076d: astore 12
      // 076f: aload 12
      // 0771: ifnull 079a
      // 0774: aload 2
      // 0775: ifnull 079a
      // 0778: aload 9
      // 077a: astore 11
      // 077c: aload 2
      // 077d: instanceof java/lang/Integer
      // 0780: ifne 079a
      // 0783: aload 9
      // 0785: astore 11
      // 0787: aload 12
      // 0789: getfield com/alibaba/fastjson/parser/ParseContext.fieldName Ljava/lang/Object;
      // 078c: instanceof java/lang/Integer
      // 078f: ifne 079a
      // 0792: aload 9
      // 0794: astore 11
      // 0796: aload 0
      // 0797: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.popContext ()V
      // 079a: aload 9
      // 079c: astore 11
      // 079e: aload 1
      // 079f: invokeinterface java/util/Map.size ()I 1
      // 07a4: ifle 07d0
      // 07a7: aload 9
      // 07a9: astore 11
      // 07ab: aload 1
      // 07ac: aload 10
      // 07ae: aload 0
      // 07af: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 07b2: invokestatic com/alibaba/fastjson/util/TypeUtils.cast (Ljava/lang/Object;Ljava/lang/Class;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;
      // 07b5: astore 1
      // 07b6: aload 9
      // 07b8: astore 11
      // 07ba: aload 0
      // 07bb: bipush 0
      // 07bc: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 07bf: aload 9
      // 07c1: astore 11
      // 07c3: aload 0
      // 07c4: aload 1
      // 07c5: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseObject (Ljava/lang/Object;)V
      // 07c8: aload 0
      // 07c9: aload 9
      // 07cb: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 07ce: aload 1
      // 07cf: areturn
      // 07d0: aload 9
      // 07d2: astore 11
      // 07d4: aload 0
      // 07d5: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 07d8: aload 10
      // 07da: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 07dd: astore 12
      // 07df: aload 9
      // 07e1: astore 11
      // 07e3: aload 12
      // 07e5: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 07e8: astore 1
      // 07e9: aload 9
      // 07eb: astore 11
      // 07ed: ldc_w com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 07f0: aload 1
      // 07f1: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 07f4: ifeq 0811
      // 07f7: aload 1
      // 07f8: ldc_w com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 07fb: if_acmpeq 0811
      // 07fe: aload 1
      // 07ff: ldc_w com/alibaba/fastjson/parser/deserializer/ThrowableDeserializer
      // 0802: if_acmpeq 0811
      // 0805: aload 9
      // 0807: astore 11
      // 0809: aload 0
      // 080a: bipush 0
      // 080b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 080e: goto 0826
      // 0811: aload 9
      // 0813: astore 11
      // 0815: aload 12
      // 0817: instanceof com/alibaba/fastjson/parser/deserializer/MapDeserializer
      // 081a: ifeq 0826
      // 081d: aload 9
      // 081f: astore 11
      // 0821: aload 0
      // 0822: bipush 0
      // 0823: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 0826: aload 9
      // 0828: astore 11
      // 082a: aload 12
      // 082c: aload 0
      // 082d: aload 10
      // 082f: aload 2
      // 0830: invokeinterface com/alibaba/fastjson/parser/deserializer/ObjectDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object; 4
      // 0835: astore 1
      // 0836: aload 0
      // 0837: aload 9
      // 0839: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 083c: aload 1
      // 083d: areturn
      // 083e: aload 12
      // 0840: ldc_w "$ref"
      // 0843: if_acmpne 0ae5
      // 0846: aload 9
      // 0848: ifnull 0ae5
      // 084b: aload 1
      // 084c: ifnull 085c
      // 084f: aload 9
      // 0851: astore 11
      // 0853: aload 1
      // 0854: invokeinterface java/util/Map.size ()I 1
      // 0859: ifne 0ae5
      // 085c: aload 9
      // 085e: astore 11
      // 0860: aload 16
      // 0862: getstatic com/alibaba/fastjson/parser/Feature.DisableSpecialKeyDetect Lcom/alibaba/fastjson/parser/Feature;
      // 0865: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 086a: ifne 0ae5
      // 086d: aload 9
      // 086f: astore 11
      // 0871: aload 16
      // 0873: bipush 4
      // 0874: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 0879: aload 9
      // 087b: astore 11
      // 087d: aload 16
      // 087f: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0884: bipush 4
      // 0885: if_icmpne 0a9c
      // 0888: aload 9
      // 088a: astore 11
      // 088c: aload 16
      // 088e: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 0893: astore 10
      // 0895: aload 9
      // 0897: astore 11
      // 0899: aload 16
      // 089b: bipush 13
      // 089d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 08a2: aload 9
      // 08a4: astore 11
      // 08a6: aload 16
      // 08a8: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 08ad: bipush 16
      // 08af: if_icmpne 08c5
      // 08b2: aload 9
      // 08b4: astore 11
      // 08b6: aload 13
      // 08b8: aload 12
      // 08ba: aload 10
      // 08bc: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 08c1: pop
      // 08c2: goto 00d3
      // 08c5: aload 9
      // 08c7: astore 11
      // 08c9: ldc_w "@"
      // 08cc: aload 10
      // 08ce: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 08d1: ifeq 0920
      // 08d4: aload 9
      // 08d6: astore 11
      // 08d8: aload 0
      // 08d9: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 08dc: astore 2
      // 08dd: aload 2
      // 08de: ifnull 0a0e
      // 08e1: aload 9
      // 08e3: astore 11
      // 08e5: aload 2
      // 08e6: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 08e9: astore 1
      // 08ea: aload 9
      // 08ec: astore 11
      // 08ee: aload 1
      // 08ef: instanceof [Ljava/lang/Object;
      // 08f2: ifne 091d
      // 08f5: aload 9
      // 08f7: astore 11
      // 08f9: aload 1
      // 08fa: instanceof java/util/Collection
      // 08fd: ifeq 0903
      // 0900: goto 091d
      // 0903: aload 9
      // 0905: astore 11
      // 0907: aload 2
      // 0908: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 090b: ifnull 0a0e
      // 090e: aload 9
      // 0910: astore 11
      // 0912: aload 2
      // 0913: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 0916: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0919: astore 1
      // 091a: goto 0a31
      // 091d: goto 0a31
      // 0920: aload 9
      // 0922: astore 11
      // 0924: ldc_w ".."
      // 0927: aload 10
      // 0929: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 092c: ifeq 0971
      // 092f: aload 9
      // 0931: astore 11
      // 0933: aload 9
      // 0935: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0938: ifnull 0948
      // 093b: aload 9
      // 093d: astore 11
      // 093f: aload 9
      // 0941: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0944: astore 1
      // 0945: goto 0a31
      // 0948: aload 9
      // 094a: astore 11
      // 094c: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 094f: astore 1
      // 0950: aload 9
      // 0952: astore 11
      // 0954: aload 1
      // 0955: aload 9
      // 0957: aload 10
      // 0959: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 095c: aload 9
      // 095e: astore 11
      // 0960: aload 0
      // 0961: aload 1
      // 0962: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 0965: aload 9
      // 0967: astore 11
      // 0969: aload 0
      // 096a: bipush 1
      // 096b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 096e: goto 0a0e
      // 0971: aload 9
      // 0973: astore 11
      // 0975: ldc_w "$"
      // 0978: aload 10
      // 097a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 097d: ifeq 09d9
      // 0980: aload 9
      // 0982: astore 1
      // 0983: aload 9
      // 0985: astore 11
      // 0987: aload 1
      // 0988: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 098b: ifnull 099a
      // 098e: aload 9
      // 0990: astore 11
      // 0992: aload 1
      // 0993: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 0996: astore 1
      // 0997: goto 0983
      // 099a: aload 9
      // 099c: astore 11
      // 099e: aload 1
      // 099f: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 09a2: ifnull 09b1
      // 09a5: aload 9
      // 09a7: astore 11
      // 09a9: aload 1
      // 09aa: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 09ad: astore 1
      // 09ae: goto 0a31
      // 09b1: aload 9
      // 09b3: astore 11
      // 09b5: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 09b8: astore 2
      // 09b9: aload 9
      // 09bb: astore 11
      // 09bd: aload 2
      // 09be: aload 1
      // 09bf: aload 10
      // 09c1: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 09c4: aload 9
      // 09c6: astore 11
      // 09c8: aload 0
      // 09c9: aload 2
      // 09ca: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 09cd: aload 9
      // 09cf: astore 11
      // 09d1: aload 0
      // 09d2: bipush 1
      // 09d3: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 09d6: goto 0a0e
      // 09d9: aload 9
      // 09db: astore 11
      // 09dd: aload 10
      // 09df: invokestatic com/alibaba/fastjson/JSONPath.compile (Ljava/lang/String;)Lcom/alibaba/fastjson/JSONPath;
      // 09e2: invokevirtual com/alibaba/fastjson/JSONPath.isRef ()Z
      // 09e5: ifeq 0a13
      // 09e8: aload 9
      // 09ea: astore 11
      // 09ec: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 09ef: astore 1
      // 09f0: aload 9
      // 09f2: astore 11
      // 09f4: aload 1
      // 09f5: aload 9
      // 09f7: aload 10
      // 09f9: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 09fc: aload 9
      // 09fe: astore 11
      // 0a00: aload 0
      // 0a01: aload 1
      // 0a02: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 0a05: aload 9
      // 0a07: astore 11
      // 0a09: aload 0
      // 0a0a: bipush 1
      // 0a0b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setResolveStatus (I)V
      // 0a0e: aconst_null
      // 0a0f: astore 1
      // 0a10: goto 0a31
      // 0a13: aload 9
      // 0a15: astore 11
      // 0a17: new com/alibaba/fastjson/JSONObject
      // 0a1a: astore 1
      // 0a1b: aload 9
      // 0a1d: astore 11
      // 0a1f: aload 1
      // 0a20: invokespecial com/alibaba/fastjson/JSONObject.<init> ()V
      // 0a23: aload 9
      // 0a25: astore 11
      // 0a27: aload 1
      // 0a28: ldc_w "$ref"
      // 0a2b: aload 10
      // 0a2d: invokevirtual com/alibaba/fastjson/JSONObject.fluentPut (Ljava/lang/String;Ljava/lang/Object;)Lcom/alibaba/fastjson/JSONObject;
      // 0a30: astore 1
      // 0a31: aload 9
      // 0a33: astore 11
      // 0a35: aload 16
      // 0a37: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0a3c: bipush 13
      // 0a3e: if_icmpne 0a56
      // 0a41: aload 9
      // 0a43: astore 11
      // 0a45: aload 16
      // 0a47: bipush 16
      // 0a49: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken (I)V 2
      // 0a4e: aload 0
      // 0a4f: aload 9
      // 0a51: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0a54: aload 1
      // 0a55: areturn
      // 0a56: aload 9
      // 0a58: astore 11
      // 0a5a: new com/alibaba/fastjson/JSONException
      // 0a5d: astore 2
      // 0a5e: aload 9
      // 0a60: astore 11
      // 0a62: new java/lang/StringBuilder
      // 0a65: astore 1
      // 0a66: aload 9
      // 0a68: astore 11
      // 0a6a: aload 1
      // 0a6b: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a6e: aload 9
      // 0a70: astore 11
      // 0a72: aload 1
      // 0a73: ldc_w "syntax error, "
      // 0a76: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a79: pop
      // 0a7a: aload 9
      // 0a7c: astore 11
      // 0a7e: aload 1
      // 0a7f: aload 16
      // 0a81: invokeinterface com/alibaba/fastjson/parser/JSONLexer.info ()Ljava/lang/String; 1
      // 0a86: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a89: pop
      // 0a8a: aload 9
      // 0a8c: astore 11
      // 0a8e: aload 2
      // 0a8f: aload 1
      // 0a90: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0a93: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0a96: aload 9
      // 0a98: astore 11
      // 0a9a: aload 2
      // 0a9b: athrow
      // 0a9c: aload 9
      // 0a9e: astore 11
      // 0aa0: new com/alibaba/fastjson/JSONException
      // 0aa3: astore 2
      // 0aa4: aload 9
      // 0aa6: astore 11
      // 0aa8: new java/lang/StringBuilder
      // 0aab: astore 1
      // 0aac: aload 9
      // 0aae: astore 11
      // 0ab0: aload 1
      // 0ab1: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ab4: aload 9
      // 0ab6: astore 11
      // 0ab8: aload 1
      // 0ab9: ldc_w "illegal ref, "
      // 0abc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0abf: pop
      // 0ac0: aload 9
      // 0ac2: astore 11
      // 0ac4: aload 1
      // 0ac5: aload 16
      // 0ac7: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0acc: invokestatic com/alibaba/fastjson/parser/JSONToken.name (I)Ljava/lang/String;
      // 0acf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ad2: pop
      // 0ad3: aload 9
      // 0ad5: astore 11
      // 0ad7: aload 2
      // 0ad8: aload 1
      // 0ad9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0adc: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0adf: aload 9
      // 0ae1: astore 11
      // 0ae3: aload 2
      // 0ae4: athrow
      // 0ae5: aload 9
      // 0ae7: astore 10
      // 0ae9: iload 5
      // 0aeb: istore 4
      // 0aed: iload 5
      // 0aef: ifne 0b4a
      // 0af2: aload 9
      // 0af4: astore 11
      // 0af6: aload 0
      // 0af7: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0afa: astore 10
      // 0afc: aload 10
      // 0afe: ifnull 0b2e
      // 0b01: aload 9
      // 0b03: astore 11
      // 0b05: aload 2
      // 0b06: aload 10
      // 0b08: getfield com/alibaba/fastjson/parser/ParseContext.fieldName Ljava/lang/Object;
      // 0b0b: if_acmpne 0b2e
      // 0b0e: aload 9
      // 0b10: astore 11
      // 0b12: aload 1
      // 0b13: aload 0
      // 0b14: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0b17: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0b1a: if_acmpne 0b2e
      // 0b1d: aload 9
      // 0b1f: astore 11
      // 0b21: aload 0
      // 0b22: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0b25: astore 10
      // 0b27: iload 5
      // 0b29: istore 4
      // 0b2b: goto 0b4a
      // 0b2e: aload 9
      // 0b30: astore 11
      // 0b32: aload 0
      // 0b33: aload 1
      // 0b34: aload 2
      // 0b35: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0b38: astore 14
      // 0b3a: aload 9
      // 0b3c: astore 10
      // 0b3e: aload 9
      // 0b40: ifnonnull 0b47
      // 0b43: aload 14
      // 0b45: astore 10
      // 0b47: bipush 1
      // 0b48: istore 4
      // 0b4a: aload 12
      // 0b4c: astore 14
      // 0b4e: aload 10
      // 0b50: astore 11
      // 0b52: aload 1
      // 0b53: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0b56: ldc_w com/alibaba/fastjson/JSONObject
      // 0b59: if_acmpne 0b6a
      // 0b5c: aload 12
      // 0b5e: astore 14
      // 0b60: aload 12
      // 0b62: ifnonnull 0b6a
      // 0b65: ldc_w "null"
      // 0b68: astore 14
      // 0b6a: iload 6
      // 0b6c: bipush 34
      // 0b6e: if_icmpne 0bec
      // 0b71: aload 10
      // 0b73: astore 11
      // 0b75: aload 16
      // 0b77: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanString ()V 1
      // 0b7c: aload 10
      // 0b7e: astore 11
      // 0b80: aload 16
      // 0b82: invokeinterface com/alibaba/fastjson/parser/JSONLexer.stringVal ()Ljava/lang/String; 1
      // 0b87: astore 12
      // 0b89: aload 12
      // 0b8b: astore 9
      // 0b8d: aload 10
      // 0b8f: astore 11
      // 0b91: aload 16
      // 0b93: getstatic com/alibaba/fastjson/parser/Feature.AllowISO8601DateFormat Lcom/alibaba/fastjson/parser/Feature;
      // 0b96: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0b9b: ifeq 0bd9
      // 0b9e: aload 10
      // 0ba0: astore 11
      // 0ba2: new com/alibaba/fastjson/parser/JSONScanner
      // 0ba5: astore 15
      // 0ba7: aload 10
      // 0ba9: astore 11
      // 0bab: aload 15
      // 0bad: aload 12
      // 0baf: invokespecial com/alibaba/fastjson/parser/JSONScanner.<init> (Ljava/lang/String;)V
      // 0bb2: aload 12
      // 0bb4: astore 9
      // 0bb6: aload 10
      // 0bb8: astore 11
      // 0bba: aload 15
      // 0bbc: invokevirtual com/alibaba/fastjson/parser/JSONScanner.scanISO8601DateIfMatch ()Z
      // 0bbf: ifeq 0bd0
      // 0bc2: aload 10
      // 0bc4: astore 11
      // 0bc6: aload 15
      // 0bc8: invokevirtual com/alibaba/fastjson/parser/JSONScanner.getCalendar ()Ljava/util/Calendar;
      // 0bcb: invokevirtual java/util/Calendar.getTime ()Ljava/util/Date;
      // 0bce: astore 9
      // 0bd0: aload 10
      // 0bd2: astore 11
      // 0bd4: aload 15
      // 0bd6: invokevirtual com/alibaba/fastjson/parser/JSONScanner.close ()V
      // 0bd9: aload 10
      // 0bdb: astore 11
      // 0bdd: aload 13
      // 0bdf: aload 14
      // 0be1: aload 9
      // 0be3: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0be8: pop
      // 0be9: goto 0c52
      // 0bec: iload 6
      // 0bee: bipush 48
      // 0bf0: if_icmplt 0bfa
      // 0bf3: iload 6
      // 0bf5: bipush 57
      // 0bf7: if_icmple 0c01
      // 0bfa: iload 6
      // 0bfc: bipush 45
      // 0bfe: if_icmpne 0d1b
      // 0c01: aload 10
      // 0c03: astore 11
      // 0c05: aload 16
      // 0c07: invokeinterface com/alibaba/fastjson/parser/JSONLexer.scanNumber ()V 1
      // 0c0c: aload 10
      // 0c0e: astore 11
      // 0c10: aload 16
      // 0c12: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0c17: bipush 2
      // 0c18: if_icmpne 0c2b
      // 0c1b: aload 10
      // 0c1d: astore 11
      // 0c1f: aload 16
      // 0c21: invokeinterface com/alibaba/fastjson/parser/JSONLexer.integerValue ()Ljava/lang/Number; 1
      // 0c26: astore 9
      // 0c28: goto 0c42
      // 0c2b: aload 10
      // 0c2d: astore 11
      // 0c2f: aload 16
      // 0c31: aload 16
      // 0c33: getstatic com/alibaba/fastjson/parser/Feature.UseBigDecimal Lcom/alibaba/fastjson/parser/Feature;
      // 0c36: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0c3b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.decimalValue (Z)Ljava/lang/Number; 2
      // 0c40: astore 9
      // 0c42: aload 10
      // 0c44: astore 11
      // 0c46: aload 13
      // 0c48: aload 14
      // 0c4a: aload 9
      // 0c4c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0c51: pop
      // 0c52: aload 10
      // 0c54: astore 11
      // 0c56: aload 16
      // 0c58: invokeinterface com/alibaba/fastjson/parser/JSONLexer.skipWhitespace ()V 1
      // 0c5d: aload 10
      // 0c5f: astore 11
      // 0c61: aload 16
      // 0c63: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getCurrent ()C 1
      // 0c68: istore 5
      // 0c6a: iload 5
      // 0c6c: bipush 44
      // 0c6e: if_icmpne 0c80
      // 0c71: aload 10
      // 0c73: astore 11
      // 0c75: aload 16
      // 0c77: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 0c7c: pop
      // 0c7d: goto 105a
      // 0c80: iload 5
      // 0c82: bipush 125
      // 0c84: if_icmpne 0cbe
      // 0c87: aload 10
      // 0c89: astore 11
      // 0c8b: aload 16
      // 0c8d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.next ()C 1
      // 0c92: pop
      // 0c93: aload 10
      // 0c95: astore 11
      // 0c97: aload 16
      // 0c99: invokeinterface com/alibaba/fastjson/parser/JSONLexer.resetStringPosition ()V 1
      // 0c9e: aload 10
      // 0ca0: astore 11
      // 0ca2: aload 16
      // 0ca4: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0ca9: aload 10
      // 0cab: astore 11
      // 0cad: aload 0
      // 0cae: aload 9
      // 0cb0: aload 14
      // 0cb2: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0cb5: pop
      // 0cb6: aload 0
      // 0cb7: aload 10
      // 0cb9: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0cbc: aload 1
      // 0cbd: areturn
      // 0cbe: aload 10
      // 0cc0: astore 11
      // 0cc2: new com/alibaba/fastjson/JSONException
      // 0cc5: astore 1
      // 0cc6: aload 10
      // 0cc8: astore 11
      // 0cca: new java/lang/StringBuilder
      // 0ccd: astore 2
      // 0cce: aload 10
      // 0cd0: astore 11
      // 0cd2: aload 2
      // 0cd3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0cd6: aload 10
      // 0cd8: astore 11
      // 0cda: aload 2
      // 0cdb: ldc_w "syntax error, position at "
      // 0cde: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ce1: pop
      // 0ce2: aload 10
      // 0ce4: astore 11
      // 0ce6: aload 2
      // 0ce7: aload 16
      // 0ce9: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 0cee: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0cf1: pop
      // 0cf2: aload 10
      // 0cf4: astore 11
      // 0cf6: aload 2
      // 0cf7: ldc_w ", name "
      // 0cfa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cfd: pop
      // 0cfe: aload 10
      // 0d00: astore 11
      // 0d02: aload 2
      // 0d03: aload 14
      // 0d05: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0d08: pop
      // 0d09: aload 10
      // 0d0b: astore 11
      // 0d0d: aload 1
      // 0d0e: aload 2
      // 0d0f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d12: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0d15: aload 10
      // 0d17: astore 11
      // 0d19: aload 1
      // 0d1a: athrow
      // 0d1b: iload 6
      // 0d1d: bipush 91
      // 0d1f: if_icmpne 0de5
      // 0d22: aload 10
      // 0d24: astore 11
      // 0d26: aload 16
      // 0d28: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0d2d: aload 10
      // 0d2f: astore 11
      // 0d31: new com/alibaba/fastjson/JSONArray
      // 0d34: astore 12
      // 0d36: aload 10
      // 0d38: astore 11
      // 0d3a: aload 12
      // 0d3c: invokespecial com/alibaba/fastjson/JSONArray.<init> ()V
      // 0d3f: aload 2
      // 0d40: ifnull 0d4c
      // 0d43: aload 10
      // 0d45: astore 11
      // 0d47: aload 2
      // 0d48: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0d4b: pop
      // 0d4c: aload 2
      // 0d4d: ifnonnull 0d5a
      // 0d50: aload 10
      // 0d52: astore 11
      // 0d54: aload 0
      // 0d55: aload 10
      // 0d57: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0d5a: aload 10
      // 0d5c: astore 11
      // 0d5e: aload 0
      // 0d5f: aload 12
      // 0d61: aload 14
      // 0d63: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseArray (Ljava/util/Collection;Ljava/lang/Object;)V
      // 0d66: aload 12
      // 0d68: astore 9
      // 0d6a: aload 10
      // 0d6c: astore 11
      // 0d6e: aload 16
      // 0d70: getstatic com/alibaba/fastjson/parser/Feature.UseObjectArray Lcom/alibaba/fastjson/parser/Feature;
      // 0d73: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0d78: ifeq 0d86
      // 0d7b: aload 10
      // 0d7d: astore 11
      // 0d7f: aload 12
      // 0d81: invokevirtual com/alibaba/fastjson/JSONArray.toArray ()[Ljava/lang/Object;
      // 0d84: astore 9
      // 0d86: aload 10
      // 0d88: astore 11
      // 0d8a: aload 13
      // 0d8c: aload 14
      // 0d8e: aload 9
      // 0d90: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0d95: pop
      // 0d96: aload 10
      // 0d98: astore 11
      // 0d9a: aload 16
      // 0d9c: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0da1: bipush 13
      // 0da3: if_icmpne 0db9
      // 0da6: aload 10
      // 0da8: astore 11
      // 0daa: aload 16
      // 0dac: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0db1: aload 0
      // 0db2: aload 10
      // 0db4: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0db7: aload 1
      // 0db8: areturn
      // 0db9: aload 10
      // 0dbb: astore 11
      // 0dbd: aload 16
      // 0dbf: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0dc4: bipush 16
      // 0dc6: if_icmpne 0dcc
      // 0dc9: goto 0c7d
      // 0dcc: aload 10
      // 0dce: astore 11
      // 0dd0: new com/alibaba/fastjson/JSONException
      // 0dd3: astore 1
      // 0dd4: aload 10
      // 0dd6: astore 11
      // 0dd8: aload 1
      // 0dd9: ldc_w "syntax error"
      // 0ddc: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0ddf: aload 10
      // 0de1: astore 11
      // 0de3: aload 1
      // 0de4: athrow
      // 0de5: iload 6
      // 0de7: bipush 123
      // 0de9: if_icmpne 100a
      // 0dec: aload 10
      // 0dee: astore 11
      // 0df0: aload 16
      // 0df2: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0df7: aload 2
      // 0df8: ifnull 0e0e
      // 0dfb: aload 10
      // 0dfd: astore 11
      // 0dff: aload 2
      // 0e00: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0e03: ldc java/lang/Integer
      // 0e05: if_acmpne 0e0e
      // 0e08: bipush 1
      // 0e09: istore 5
      // 0e0b: goto 0e11
      // 0e0e: bipush 0
      // 0e0f: istore 5
      // 0e11: aload 10
      // 0e13: astore 11
      // 0e15: aload 16
      // 0e17: getstatic com/alibaba/fastjson/parser/Feature.CustomMapDeserializer Lcom/alibaba/fastjson/parser/Feature;
      // 0e1a: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0e1f: ifeq 0e73
      // 0e22: aload 10
      // 0e24: astore 11
      // 0e26: aload 0
      // 0e27: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 0e2a: ldc_w java/util/Map
      // 0e2d: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 0e30: checkcast com/alibaba/fastjson/parser/deserializer/MapDeserializer
      // 0e33: astore 9
      // 0e35: aload 10
      // 0e37: astore 11
      // 0e39: aload 16
      // 0e3b: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getFeatures ()I 1
      // 0e40: getstatic com/alibaba/fastjson/parser/Feature.OrderedField Lcom/alibaba/fastjson/parser/Feature;
      // 0e43: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 0e46: iand
      // 0e47: ifeq 0e62
      // 0e4a: aload 10
      // 0e4c: astore 11
      // 0e4e: aload 9
      // 0e50: ldc_w java/util/Map
      // 0e53: aload 16
      // 0e55: invokeinterface com/alibaba/fastjson/parser/JSONLexer.getFeatures ()I 1
      // 0e5a: invokevirtual com/alibaba/fastjson/parser/deserializer/MapDeserializer.createMap (Ljava/lang/reflect/Type;I)Ljava/util/Map;
      // 0e5d: astore 9
      // 0e5f: goto 0e8a
      // 0e62: aload 10
      // 0e64: astore 11
      // 0e66: aload 9
      // 0e68: ldc_w java/util/Map
      // 0e6b: invokevirtual com/alibaba/fastjson/parser/deserializer/MapDeserializer.createMap (Ljava/lang/reflect/Type;)Ljava/util/Map;
      // 0e6e: astore 9
      // 0e70: goto 0e8a
      // 0e73: aload 10
      // 0e75: astore 11
      // 0e77: new com/alibaba/fastjson/JSONObject
      // 0e7a: dup
      // 0e7b: aload 16
      // 0e7d: getstatic com/alibaba/fastjson/parser/Feature.OrderedField Lcom/alibaba/fastjson/parser/Feature;
      // 0e80: invokeinterface com/alibaba/fastjson/parser/JSONLexer.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z 2
      // 0e85: invokespecial com/alibaba/fastjson/JSONObject.<init> (Z)V
      // 0e88: astore 9
      // 0e8a: iload 5
      // 0e8c: ifne 0ea4
      // 0e8f: aload 10
      // 0e91: astore 11
      // 0e93: aload 0
      // 0e94: aload 0
      // 0e95: getfield com/alibaba/fastjson/parser/DefaultJSONParser.context Lcom/alibaba/fastjson/parser/ParseContext;
      // 0e98: aload 9
      // 0e9a: aload 14
      // 0e9c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0e9f: astore 12
      // 0ea1: goto 0ea7
      // 0ea4: aconst_null
      // 0ea5: astore 12
      // 0ea7: aload 10
      // 0ea9: astore 11
      // 0eab: aload 0
      // 0eac: getfield com/alibaba/fastjson/parser/DefaultJSONParser.fieldTypeResolver Lcom/alibaba/fastjson/parser/deserializer/FieldTypeResolver;
      // 0eaf: ifnull 0f02
      // 0eb2: aload 14
      // 0eb4: ifnull 0ec5
      // 0eb7: aload 10
      // 0eb9: astore 11
      // 0ebb: aload 14
      // 0ebd: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0ec0: astore 15
      // 0ec2: goto 0ec8
      // 0ec5: aconst_null
      // 0ec6: astore 15
      // 0ec8: aload 10
      // 0eca: astore 11
      // 0ecc: aload 0
      // 0ecd: getfield com/alibaba/fastjson/parser/DefaultJSONParser.fieldTypeResolver Lcom/alibaba/fastjson/parser/deserializer/FieldTypeResolver;
      // 0ed0: aload 1
      // 0ed1: aload 15
      // 0ed3: invokeinterface com/alibaba/fastjson/parser/deserializer/FieldTypeResolver.resolve (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Type; 3
      // 0ed8: astore 15
      // 0eda: aload 15
      // 0edc: ifnull 0f02
      // 0edf: aload 10
      // 0ee1: astore 11
      // 0ee3: aload 0
      // 0ee4: getfield com/alibaba/fastjson/parser/DefaultJSONParser.config Lcom/alibaba/fastjson/parser/ParserConfig;
      // 0ee7: aload 15
      // 0ee9: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 0eec: aload 0
      // 0eed: aload 15
      // 0eef: aload 14
      // 0ef1: invokeinterface com/alibaba/fastjson/parser/deserializer/ObjectDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object; 4
      // 0ef6: astore 15
      // 0ef8: bipush 1
      // 0ef9: istore 6
      // 0efb: aload 15
      // 0efd: astore 11
      // 0eff: goto 0f08
      // 0f02: bipush 0
      // 0f03: istore 6
      // 0f05: aconst_null
      // 0f06: astore 11
      // 0f08: aload 11
      // 0f0a: astore 15
      // 0f0c: iload 6
      // 0f0e: ifne 0f1f
      // 0f11: aload 10
      // 0f13: astore 11
      // 0f15: aload 0
      // 0f16: aload 9
      // 0f18: aload 14
      // 0f1a: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parseObject (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
      // 0f1d: astore 15
      // 0f1f: aload 12
      // 0f21: ifnull 0f35
      // 0f24: aload 9
      // 0f26: aload 15
      // 0f28: if_acmpeq 0f35
      // 0f2b: aload 10
      // 0f2d: astore 11
      // 0f2f: aload 12
      // 0f31: aload 1
      // 0f32: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0f35: aload 14
      // 0f37: ifnull 0f48
      // 0f3a: aload 10
      // 0f3c: astore 11
      // 0f3e: aload 0
      // 0f3f: aload 1
      // 0f40: aload 14
      // 0f42: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0f45: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.checkMapResolve (Ljava/util/Map;Ljava/lang/Object;)V
      // 0f48: aload 10
      // 0f4a: astore 11
      // 0f4c: aload 13
      // 0f4e: aload 14
      // 0f50: aload 15
      // 0f52: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0f57: pop
      // 0f58: iload 5
      // 0f5a: ifeq 0f6a
      // 0f5d: aload 10
      // 0f5f: astore 11
      // 0f61: aload 0
      // 0f62: aload 15
      // 0f64: aload 14
      // 0f66: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0f69: pop
      // 0f6a: aload 10
      // 0f6c: astore 11
      // 0f6e: aload 16
      // 0f70: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0f75: bipush 13
      // 0f77: if_icmpne 0f97
      // 0f7a: aload 10
      // 0f7c: astore 11
      // 0f7e: aload 16
      // 0f80: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 0f85: aload 10
      // 0f87: astore 11
      // 0f89: aload 0
      // 0f8a: aload 10
      // 0f8c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0f8f: aload 0
      // 0f90: aload 10
      // 0f92: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0f95: aload 1
      // 0f96: areturn
      // 0f97: aload 10
      // 0f99: astore 11
      // 0f9b: aload 16
      // 0f9d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 0fa2: bipush 16
      // 0fa4: if_icmpne 0fc4
      // 0fa7: iload 5
      // 0fa9: ifeq 0fb7
      // 0fac: aload 10
      // 0fae: astore 11
      // 0fb0: aload 0
      // 0fb1: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.popContext ()V
      // 0fb4: goto 0c7d
      // 0fb7: aload 10
      // 0fb9: astore 11
      // 0fbb: aload 0
      // 0fbc: aload 10
      // 0fbe: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0fc1: goto 0c7d
      // 0fc4: aload 10
      // 0fc6: astore 11
      // 0fc8: new com/alibaba/fastjson/JSONException
      // 0fcb: astore 1
      // 0fcc: aload 10
      // 0fce: astore 11
      // 0fd0: new java/lang/StringBuilder
      // 0fd3: astore 2
      // 0fd4: aload 10
      // 0fd6: astore 11
      // 0fd8: aload 2
      // 0fd9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0fdc: aload 10
      // 0fde: astore 11
      // 0fe0: aload 2
      // 0fe1: ldc_w "syntax error, "
      // 0fe4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fe7: pop
      // 0fe8: aload 10
      // 0fea: astore 11
      // 0fec: aload 2
      // 0fed: aload 16
      // 0fef: invokeinterface com/alibaba/fastjson/parser/JSONLexer.tokenName ()Ljava/lang/String; 1
      // 0ff4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ff7: pop
      // 0ff8: aload 10
      // 0ffa: astore 11
      // 0ffc: aload 1
      // 0ffd: aload 2
      // 0ffe: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1001: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 1004: aload 10
      // 1006: astore 11
      // 1008: aload 1
      // 1009: athrow
      // 100a: aload 10
      // 100c: astore 11
      // 100e: aload 16
      // 1010: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 1015: aload 10
      // 1017: astore 11
      // 1019: aload 13
      // 101b: aload 14
      // 101d: aload 0
      // 101e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parse ()Ljava/lang/Object;
      // 1021: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1026: pop
      // 1027: aload 10
      // 1029: astore 11
      // 102b: aload 16
      // 102d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 1032: bipush 13
      // 1034: if_icmpne 104a
      // 1037: aload 10
      // 1039: astore 11
      // 103b: aload 16
      // 103d: invokeinterface com/alibaba/fastjson/parser/JSONLexer.nextToken ()V 1
      // 1042: aload 0
      // 1043: aload 10
      // 1045: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 1048: aload 1
      // 1049: areturn
      // 104a: aload 10
      // 104c: astore 11
      // 104e: aload 16
      // 1050: invokeinterface com/alibaba/fastjson/parser/JSONLexer.token ()I 1
      // 1055: bipush 16
      // 1057: if_icmpne 1065
      // 105a: aload 10
      // 105c: astore 9
      // 105e: iload 4
      // 1060: istore 5
      // 1062: goto 00d3
      // 1065: aload 10
      // 1067: astore 11
      // 1069: new com/alibaba/fastjson/JSONException
      // 106c: astore 1
      // 106d: aload 10
      // 106f: astore 11
      // 1071: new java/lang/StringBuilder
      // 1074: astore 2
      // 1075: aload 10
      // 1077: astore 11
      // 1079: aload 2
      // 107a: invokespecial java/lang/StringBuilder.<init> ()V
      // 107d: aload 10
      // 107f: astore 11
      // 1081: aload 2
      // 1082: ldc_w "syntax error, position at "
      // 1085: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1088: pop
      // 1089: aload 10
      // 108b: astore 11
      // 108d: aload 2
      // 108e: aload 16
      // 1090: invokeinterface com/alibaba/fastjson/parser/JSONLexer.pos ()I 1
      // 1095: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1098: pop
      // 1099: aload 10
      // 109b: astore 11
      // 109d: aload 2
      // 109e: ldc_w ", name "
      // 10a1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10a4: pop
      // 10a5: aload 10
      // 10a7: astore 11
      // 10a9: aload 2
      // 10aa: aload 14
      // 10ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 10af: pop
      // 10b0: aload 10
      // 10b2: astore 11
      // 10b4: aload 1
      // 10b5: aload 2
      // 10b6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 10b9: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 10bc: aload 10
      // 10be: astore 11
      // 10c0: aload 1
      // 10c1: athrow
      // 10c2: aload 9
      // 10c4: astore 11
      // 10c6: new com/alibaba/fastjson/JSONException
      // 10c9: astore 1
      // 10ca: aload 9
      // 10cc: astore 11
      // 10ce: aload 1
      // 10cf: ldc_w "object key level > 512"
      // 10d2: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 10d5: aload 9
      // 10d7: astore 11
      // 10d9: aload 1
      // 10da: athrow
      // 10db: aload 9
      // 10dd: astore 11
      // 10df: new com/alibaba/fastjson/JSONException
      // 10e2: astore 1
      // 10e3: aload 9
      // 10e5: astore 11
      // 10e7: aload 1
      // 10e8: ldc_w "syntax error"
      // 10eb: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 10ee: aload 9
      // 10f0: astore 11
      // 10f2: aload 1
      // 10f3: athrow
      // 10f4: aload 9
      // 10f6: astore 11
      // 10f8: new com/alibaba/fastjson/JSONException
      // 10fb: astore 1
      // 10fc: aload 9
      // 10fe: astore 11
      // 1100: aload 1
      // 1101: ldc_w "syntax error"
      // 1104: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 1107: aload 9
      // 1109: astore 11
      // 110b: aload 1
      // 110c: athrow
      // 110d: astore 1
      // 110e: aload 0
      // 110f: aload 11
      // 1111: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 1114: aload 1
      // 1115: athrow
   }

   public void parseObject(Object var1) {
      Class var5 = var1.getClass();
      ObjectDeserializer var2 = this.config.getDeserializer(var5);
      JavaBeanDeserializer var3;
      if (var2 instanceof JavaBeanDeserializer) {
         var3 = (JavaBeanDeserializer)var2;
      } else {
         var3 = null;
      }

      if (this.lexer.token() != 12 && this.lexer.token() != 16) {
         var1 = new StringBuilder();
         var1.append("syntax error, expect {, actual ");
         var1.append(this.lexer.tokenName());
         throw new JSONException(var1.toString());
      } else {
         while (true) {
            do {
               var9 = this.lexer.scanSymbol(this.symbolTable);
               if (var9 != null) {
                  break;
               }

               if (this.lexer.token() == 13) {
                  this.lexer.nextToken(16);
                  return;
               }
            } while (this.lexer.token() == 16 && this.lexer.isEnabled(Feature.AllowArbitraryCommas));

            FieldDeserializer var4;
            if (var3 != null) {
               var4 = var3.getFieldDeserializer(var9);
            } else {
               var4 = null;
            }

            if (var4 == null) {
               if (!this.lexer.isEnabled(Feature.IgnoreNotMatch)) {
                  var1 = new StringBuilder();
                  var1.append("setter not found, class ");
                  var1.append(var5.getName());
                  var1.append(", property ");
                  var1.append(var9);
                  throw new JSONException(var1.toString());
               }

               this.lexer.nextTokenWithColon();
               this.parse();
               if (this.lexer.token() == 13) {
                  this.lexer.nextToken();
                  return;
               }
            } else {
               Class var6 = var4.fieldInfo.fieldClass;
               Type var10 = var4.fieldInfo.fieldType;
               if (var6 == int.class) {
                  this.lexer.nextTokenWithColon(2);
                  var2 = IntegerCodec.instance.deserialze(this, var10, null);
               } else if (var6 == String.class) {
                  this.lexer.nextTokenWithColon(4);
                  var2 = StringCodec.deserialze(this);
               } else if (var6 == long.class) {
                  this.lexer.nextTokenWithColon(2);
                  var2 = LongCodec.instance.deserialze(this, var10, null);
               } else {
                  ObjectDeserializer var12 = this.config.getDeserializer(var6, var10);
                  this.lexer.nextTokenWithColon(var12.getFastMatchToken());
                  var2 = var12.deserialze(this, var10, null);
               }

               var4.setValue(var1, var2);
               if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                  this.lexer.nextToken(16);
                  return;
               }
            }
         }
      }
   }

   public void popContext() {
      if (!this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
         this.context = this.context.parent;
         int var1 = this.contextArrayIndex;
         if (var1 > 0) {
            this.contextArrayIndex = --var1;
            this.contextArray[var1] = null;
         }
      }
   }

   public Object resolveReference(String var1) {
      if (this.contextArray == null) {
         return null;
      } else {
         int var2 = 0;

         while (true) {
            ParseContext[] var3 = this.contextArray;
            if (var2 >= var3.length || var2 >= this.contextArrayIndex) {
               return null;
            }

            ParseContext var4 = var3[var2];
            if (var4.toString().equals(var1)) {
               return var4.object;
            }

            var2++;
         }
      }
   }

   public void setConfig(ParserConfig var1) {
      this.config = var1;
   }

   public ParseContext setContext(ParseContext var1, Object var2, Object var3) {
      if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
         return null;
      } else {
         var1 = new ParseContext(var1, var2, var3);
         this.context = var1;
         this.addContext(var1);
         return this.context;
      }
   }

   public ParseContext setContext(Object var1, Object var2) {
      return this.lexer.isEnabled(Feature.DisableCircularReferenceDetect) ? null : this.setContext(this.context, var1, var2);
   }

   public void setContext(ParseContext var1) {
      if (!this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
         this.context = var1;
      }
   }

   public void setDateFomrat(DateFormat var1) {
      this.setDateFormat(var1);
   }

   public void setDateFormat(String var1) {
      this.dateFormatPattern = var1;
      this.dateFormat = null;
   }

   public void setDateFormat(DateFormat var1) {
      this.dateFormat = var1;
   }

   public void setFieldTypeResolver(FieldTypeResolver var1) {
      this.fieldTypeResolver = var1;
   }

   public void setResolveStatus(int var1) {
      this.resolveStatus = var1;
   }

   public void throwException(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("syntax error, expect ");
      var2.append(JSONToken.name(var1));
      var2.append(", actual ");
      var2.append(JSONToken.name(this.lexer.token()));
      throw new JSONException(var2.toString());
   }

   public static class ResolveTask {
      public final ParseContext context;
      public FieldDeserializer fieldDeserializer;
      public ParseContext ownerContext;
      public final String referenceValue;

      public ResolveTask(ParseContext var1, String var2) {
         this.context = var1;
         this.referenceValue = var2;
      }
   }
}
