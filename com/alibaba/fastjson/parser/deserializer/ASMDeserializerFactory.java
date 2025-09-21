package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.asm.Type;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.SymbolTable;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ASMDeserializerFactory implements Opcodes {
   static final String DefaultJSONParser = ASMUtils.type(DefaultJSONParser.class);
   static final String JSONLexerBase = ASMUtils.type(JSONLexerBase.class);
   public final ASMClassLoader classLoader;
   protected final AtomicLong seed = new AtomicLong();

   public ASMDeserializerFactory(ClassLoader var1) {
      ASMClassLoader var2;
      if (var1 instanceof ASMClassLoader) {
         var2 = (ASMClassLoader)var1;
      } else {
         var2 = new ASMClassLoader(var1);
      }

      this.classLoader = var2;
   }

   private void _batchSet(ASMDeserializerFactory.Context var1, MethodVisitor var2) {
      this._batchSet(var1, var2, true);
   }

   private void _batchSet(ASMDeserializerFactory.Context var1, MethodVisitor var2, boolean var3) {
      int var5 = var1.fieldInfoList.length;

      for (int var4 = 0; var4 < var5; var4++) {
         Label var6 = new Label();
         if (var3) {
            this._isFlag(var2, var1, var4, var6);
         }

         this._loadAndSet(var1, var2, var1.fieldInfoList[var4]);
         if (var3) {
            var2.visitLabel(var6);
         }
      }
   }

   private void _createInstance(ClassWriter var1, ASMDeserializerFactory.Context var2) {
      if (Modifier.isPublic(var2.beanInfo.defaultConstructor.getModifiers())) {
         StringBuilder var3 = new StringBuilder();
         var3.append("(L");
         var3.append(DefaultJSONParser);
         var3.append(";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
         MethodWriter var4 = new MethodWriter(var1, 1, "createInstance", var3.toString(), null, null);
         var4.visitTypeInsn(187, ASMUtils.type(var2.getInstClass()));
         var4.visitInsn(89);
         var4.visitMethodInsn(183, ASMUtils.type(var2.getInstClass()), "<init>", "()V");
         var4.visitInsn(176);
         var4.visitMaxs(3, 3);
         var4.visitEnd();
      }
   }

   private void _createInstance(ASMDeserializerFactory.Context var1, MethodVisitor var2) {
      Constructor var3 = var1.beanInfo.defaultConstructor;
      if (Modifier.isPublic(var3.getModifiers())) {
         var2.visitTypeInsn(187, ASMUtils.type(var1.getInstClass()));
         var2.visitInsn(89);
         var2.visitMethodInsn(183, ASMUtils.type(var3.getDeclaringClass()), "<init>", "()V");
      } else {
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 0);
         var2.visitFieldInsn(180, ASMUtils.type(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
         String var5 = ASMUtils.type(JavaBeanDeserializer.class);
         StringBuilder var4 = new StringBuilder();
         var4.append("(L");
         var4.append(DefaultJSONParser);
         var4.append(";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
         var2.visitMethodInsn(183, var5, "createInstance", var4.toString());
         var2.visitTypeInsn(192, ASMUtils.type(var1.getInstClass()));
      }

      var2.visitVarInsn(58, var1.var("instance"));
   }

   private void _deserObject(ASMDeserializerFactory.Context var1, MethodVisitor var2, FieldInfo var3, Class<?> var4, int var5) {
      this._getFieldDeser(var1, var2, var3);
      Label var7 = new Label();
      Label var6 = new Label();
      if ((var3.parserFeatures & Feature.SupportArrayToBean.mask) != 0) {
         var2.visitInsn(89);
         var2.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
         var2.visitJumpInsn(153, var7);
         var2.visitTypeInsn(192, ASMUtils.type(JavaBeanDeserializer.class));
         var2.visitVarInsn(25, 1);
         if (var3.fieldType instanceof Class) {
            var2.visitLdcInsn(Type.getType(ASMUtils.desc(var3.fieldClass)));
         } else {
            var2.visitVarInsn(25, 0);
            var2.visitLdcInsn(var5);
            var2.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
         }

         var2.visitLdcInsn(var3.name);
         var2.visitLdcInsn(var3.parserFeatures);
         String var9 = ASMUtils.type(JavaBeanDeserializer.class);
         StringBuilder var8 = new StringBuilder();
         var8.append("(L");
         var8.append(DefaultJSONParser);
         var8.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
         var2.visitMethodInsn(182, var9, "deserialze", var8.toString());
         var2.visitTypeInsn(192, ASMUtils.type(var4));
         var2.visitVarInsn(58, var1.var_asm(var3));
         var2.visitJumpInsn(167, var6);
         var2.visitLabel(var7);
      }

      var2.visitVarInsn(25, 1);
      if (var3.fieldType instanceof Class) {
         var2.visitLdcInsn(Type.getType(ASMUtils.desc(var3.fieldClass)));
      } else {
         var2.visitVarInsn(25, 0);
         var2.visitLdcInsn(var5);
         var2.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
      }

      var2.visitLdcInsn(var3.name);
      String var11 = ASMUtils.type(ObjectDeserializer.class);
      StringBuilder var10 = new StringBuilder();
      var10.append("(L");
      var10.append(DefaultJSONParser);
      var10.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
      var2.visitMethodInsn(185, var11, "deserialze", var10.toString());
      var2.visitTypeInsn(192, ASMUtils.type(var4));
      var2.visitVarInsn(58, var1.var_asm(var3));
      var2.visitLabel(var6);
   }

   private void _deserialize_endCheck(ASMDeserializerFactory.Context var1, MethodVisitor var2, Label var3) {
      var2.visitIntInsn(21, var1.var("matchedCount"));
      var2.visitJumpInsn(158, var3);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, JSONLexerBase, "token", "()I");
      var2.visitLdcInsn(13);
      var2.visitJumpInsn(160, var3);
      this._quickNextTokenComma(var1, var2);
   }

   private void _deserialze(ClassWriter var1, ASMDeserializerFactory.Context var2) {
      if (var2.fieldInfoList.length != 0) {
         for (FieldInfo var35 : var2.fieldInfoList) {
            Class var33 = var35.fieldClass;
            java.lang.reflect.Type var36 = var35.fieldType;
            if (var33 == char.class) {
               return;
            }

            if (Collection.class.isAssignableFrom(var33)
               && (!(var36 instanceof ParameterizedType) || !(((ParameterizedType)var36).getActualTypeArguments()[0] instanceof Class))) {
               return;
            }
         }

         JavaBeanInfo var12 = var2.beanInfo;
         var2.fieldInfoList = var12.sortedFields;
         StringBuilder var27 = new StringBuilder();
         String var7 = "(L";
         var27.append("(L");
         String var10 = DefaultJSONParser;
         var27.append(var10);
         var27.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
         MethodWriter var11 = new MethodWriter(var1, 1, "deserialze", var27.toString(), null, null);
         Label var28 = new Label();
         Label var8 = new Label();
         Label var9 = new Label();
         Label var18 = new Label();
         this.defineVarLexer(var2, var11);
         Label var13 = new Label();
         var11.visitVarInsn(25, var2.var("lexer"));
         String var14 = JSONLexerBase;
         var11.visitMethodInsn(182, var14, "token", "()I");
         var11.visitLdcInsn(14);
         var11.visitJumpInsn(160, var13);
         if ((var12.parserFeatures & Feature.SupportArrayToBean.mask) == 0) {
            var11.visitVarInsn(25, var2.var("lexer"));
            var11.visitVarInsn(21, 4);
            var11.visitLdcInsn(Feature.SupportArrayToBean.mask);
            var11.visitMethodInsn(182, var14, "isEnabled", "(II)Z");
            var11.visitJumpInsn(153, var13);
         }

         var11.visitVarInsn(25, 0);
         var11.visitVarInsn(25, 1);
         var11.visitVarInsn(25, 2);
         var11.visitVarInsn(25, 3);
         var11.visitInsn(1);
         String var15 = var2.className;
         StringBuilder var48 = new StringBuilder();
         var48.append("(L");
         var48.append(var10);
         var48.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
         var11.visitMethodInsn(183, var15, "deserialzeArrayMapping", var48.toString());
         var11.visitInsn(176);
         var11.visitLabel(var13);
         var11.visitVarInsn(25, var2.var("lexer"));
         var11.visitLdcInsn(Feature.SortFeidFastMatch.mask);
         var11.visitMethodInsn(182, var14, "isEnabled", "(I)Z");
         Label var49 = new Label();
         var11.visitJumpInsn(154, var49);
         var11.visitJumpInsn(200, var8);
         var11.visitLabel(var49);
         var11.visitVarInsn(25, var2.var("lexer"));
         var11.visitLdcInsn(var2.clazz.getName());
         var11.visitMethodInsn(182, var14, "scanType", "(Ljava/lang/String;)I");
         var11.visitLdcInsn(-1);
         Label var50 = new Label();
         var11.visitJumpInsn(160, var50);
         var11.visitJumpInsn(200, var8);
         var11.visitLabel(var50);
         var11.visitVarInsn(25, 1);
         StringBuilder var51 = new StringBuilder();
         var51.append("()");
         var51.append(ASMUtils.desc(ParseContext.class));
         var11.visitMethodInsn(182, var10, "getContext", var51.toString());
         var11.visitVarInsn(58, var2.var("mark_context"));
         var11.visitInsn(3);
         var11.visitVarInsn(54, var2.var("matchedCount"));
         this._createInstance(var2, var11);
         var11.visitVarInsn(25, 1);
         StringBuilder var52 = new StringBuilder();
         var52.append("()");
         var52.append(ASMUtils.desc(ParseContext.class));
         var11.visitMethodInsn(182, var10, "getContext", var52.toString());
         var11.visitVarInsn(58, var2.var("context"));
         var11.visitVarInsn(25, 1);
         var11.visitVarInsn(25, var2.var("context"));
         var11.visitVarInsn(25, var2.var("instance"));
         var11.visitVarInsn(25, 3);
         StringBuilder var53 = new StringBuilder();
         var53.append("(");
         var53.append(ASMUtils.desc(ParseContext.class));
         var53.append("Ljava/lang/Object;Ljava/lang/Object;)");
         var53.append(ASMUtils.desc(ParseContext.class));
         var11.visitMethodInsn(182, var10, "setContext", var53.toString());
         var11.visitVarInsn(58, var2.var("childContext"));
         var11.visitVarInsn(25, var2.var("lexer"));
         String var56 = "matchStat";
         String var54 = "I";
         var11.visitFieldInsn(180, var14, "matchStat", "I");
         var11.visitLdcInsn(4);
         Label var40 = new Label();
         var11.visitJumpInsn(160, var40);
         var11.visitJumpInsn(200, var9);
         var11.visitLabel(var40);
         var11.visitInsn(3);
         var11.visitIntInsn(54, var2.var("matchStat"));
         int var5 = var2.fieldInfoList.length;

         for (byte var20 = 0; var20 < var5; var20 += 32) {
            var11.visitInsn(3);
            StringBuilder var41 = new StringBuilder();
            var41.append("_asm_flag_");
            var41.append(var20 / 32);
            var11.visitVarInsn(54, var2.var(var41.toString()));
         }

         var11.visitVarInsn(25, var2.var("lexer"));
         var11.visitLdcInsn(Feature.InitStringFieldAsEmpty.mask);
         var11.visitMethodInsn(182, JSONLexerBase, "isEnabled", "(I)Z");
         var11.visitIntInsn(54, var2.var("initStringFieldAsEmpty"));

         for (int var21 = 0; var21 < var5; var21++) {
            FieldInfo var61 = var2.fieldInfoList[var21];
            Class var58 = var61.fieldClass;
            if (var58 == boolean.class || var58 == byte.class || var58 == short.class || var58 == int.class) {
               var11.visitInsn(3);
               var11.visitVarInsn(54, var2.var_asm(var61));
            } else if (var58 == long.class) {
               var11.visitInsn(9);
               var11.visitVarInsn(55, var2.var_asm(var61, 2));
            } else if (var58 == float.class) {
               var11.visitInsn(11);
               var11.visitVarInsn(56, var2.var_asm(var61));
            } else if (var58 == double.class) {
               var11.visitInsn(14);
               var11.visitVarInsn(57, var2.var_asm(var61, 2));
            } else {
               if (var58 == String.class) {
                  Label var42 = new Label();
                  Label var16 = new Label();
                  var11.visitVarInsn(21, var2.var("initStringFieldAsEmpty"));
                  var11.visitJumpInsn(153, var16);
                  this._setFlag(var11, var2, var21);
                  var11.visitVarInsn(25, var2.var("lexer"));
                  var11.visitMethodInsn(182, JSONLexerBase, "stringDefaultValue", "()Ljava/lang/String;");
                  var11.visitJumpInsn(167, var42);
                  var11.visitLabel(var16);
                  var11.visitInsn(1);
                  var11.visitLabel(var42);
               } else {
                  var11.visitInsn(1);
               }

               var11.visitTypeInsn(192, ASMUtils.type(var58));
               var11.visitVarInsn(58, var2.var_asm(var61));
            }
         }

         Label var43 = var18;
         int var24 = 0;
         String var19 = var7;
         Label var30 = var28;
         MethodWriter var29 = var11;
         int var22 = var5;

         for (String var46 = var56; var24 < var22; var24++) {
            FieldInfo var59 = var2.fieldInfoList[var24];
            Class var62 = var59.fieldClass;
            java.lang.reflect.Type var71 = var59.fieldType;
            var13 = new Label();
            if (var62 == boolean.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldBoolean", "([C)Z");
               var29.visitVarInsn(54, var2.var_asm(var59));
            } else if (var62 == byte.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
               var29.visitVarInsn(54, var2.var_asm(var59));
            } else if (var62 == Byte.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var15 = JSONLexerBase;
               var29.visitMethodInsn(182, var15, "scanFieldInt", "([C)I");
               var29.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var72 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var15, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var72);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var72);
            } else if (var62 == short.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
               var29.visitVarInsn(54, var2.var_asm(var59));
            } else if (var62 == Short.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var15 = JSONLexerBase;
               var29.visitMethodInsn(182, var15, "scanFieldInt", "([C)I");
               var29.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var73 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var15, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var73);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var73);
            } else if (var62 == int.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
               var29.visitVarInsn(54, var2.var_asm(var59));
            } else if (var62 == Integer.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               String var74 = JSONLexerBase;
               var29.visitMethodInsn(182, var74, "scanFieldInt", "([C)I");
               var29.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var65 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var74, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var65);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var65);
            } else if (var62 == long.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldLong", "([C)J");
               var29.visitVarInsn(55, var2.var_asm(var59, 2));
            } else if (var62 == Long.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               String var75 = JSONLexerBase;
               var29.visitMethodInsn(182, var75, "scanFieldLong", "([C)J");
               var29.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var66 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var75, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var66);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var66);
            } else if (var62 == float.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldFloat", "([C)F");
               var29.visitVarInsn(56, var2.var_asm(var59));
            } else if (var62 == Float.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               String var76 = JSONLexerBase;
               var29.visitMethodInsn(182, var76, "scanFieldFloat", "([C)F");
               var29.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var67 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var76, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var67);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var67);
            } else if (var62 == double.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldDouble", "([C)D");
               var29.visitVarInsn(57, var2.var_asm(var59, 2));
            } else if (var62 == Double.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var15 = JSONLexerBase;
               var29.visitMethodInsn(182, var15, "scanFieldDouble", "([C)D");
               var29.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
               var29.visitVarInsn(58, var2.var_asm(var59));
               Label var77 = new Label();
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var15, var46, var54);
               var29.visitLdcInsn(5);
               var29.visitJumpInsn(160, var77);
               var29.visitInsn(1);
               var29.visitVarInsn(58, var2.var_asm(var59));
               var29.visitLabel(var77);
            } else if (var62 == String.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldString", "([C)Ljava/lang/String;");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == Date.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldDate", "([C)Ljava/util/Date;");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == UUID.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldUUID", "([C)Ljava/util/UUID;");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == BigDecimal.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == BigInteger.class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == int[].class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldIntArray", "([C)[I");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == float[].class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray", "([C)[F");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62 == float[][].class) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               var29.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray2", "([C)[[F");
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else if (var62.isEnum()) {
               var29.visitVarInsn(25, 0);
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               this._getFieldDeser(var2, var29, var59);
               String var78 = ASMUtils.type(JavaBeanDeserializer.class);
               StringBuilder var17 = new StringBuilder();
               var17.append(var19);
               var17.append(JSONLexerBase);
               var17.append(";[C");
               var17.append(ASMUtils.desc(ObjectDeserializer.class));
               var17.append(")Ljava/lang/Enum;");
               var29.visitMethodInsn(182, var78, "scanEnum", var17.toString());
               var29.visitTypeInsn(192, ASMUtils.type(var62));
               var29.visitVarInsn(58, var2.var_asm(var59));
            } else {
               if (!Collection.class.isAssignableFrom(var62)) {
                  this._deserialze_obj(var2, var29, var30, var59, var62, var24);
                  if (var24 == var22 - 1) {
                     this._deserialize_endCheck(var2, var29, var30);
                  }
                  continue;
               }

               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitVarInsn(25, 0);
               var29.visitFieldInsn(180, var2.className, var2.fieldName(var59), "[C");
               Class var79 = TypeUtils.getCollectionItemClass(var71);
               if (var79 != String.class) {
                  this._deserialze_list_obj(var2, var29, var30, var59, var62, var79, var24);
                  if (var24 == var22 - 1) {
                     this._deserialize_endCheck(var2, var29, var30);
                  }
                  continue;
               }

               var29.visitLdcInsn(Type.getType(ASMUtils.desc(var62)));
               var15 = JSONLexerBase;
               StringBuilder var80 = new StringBuilder();
               var80.append("([CLjava/lang/Class;)");
               var80.append(ASMUtils.desc(Collection.class));
               var29.visitMethodInsn(182, var15, "scanFieldStringArray", var80.toString());
               var29.visitVarInsn(58, var2.var_asm(var59));
            }

            var29.visitVarInsn(25, var2.var("lexer"));
            var15 = JSONLexerBase;
            var29.visitFieldInsn(180, var15, var46, var54);
            Label var60 = new Label();
            var29.visitJumpInsn(158, var60);
            this._setFlag(var29, var2, var24);
            var29.visitLabel(var60);
            var29.visitVarInsn(25, var2.var("lexer"));
            var29.visitFieldInsn(180, var15, var46, var54);
            var29.visitInsn(89);
            var29.visitVarInsn(54, var2.var(var46));
            var29.visitLdcInsn(-1);
            var29.visitJumpInsn(159, var30);
            var29.visitVarInsn(25, var2.var("lexer"));
            var29.visitFieldInsn(180, var15, var46, var54);
            var29.visitJumpInsn(158, var13);
            var29.visitVarInsn(21, var2.var("matchedCount"));
            var29.visitInsn(4);
            var29.visitInsn(96);
            var29.visitVarInsn(54, var2.var("matchedCount"));
            var29.visitVarInsn(25, var2.var("lexer"));
            var29.visitFieldInsn(180, var15, var46, var54);
            var29.visitLdcInsn(4);
            var29.visitJumpInsn(159, var43);
            var29.visitLabel(var13);
            if (var24 == var22 - 1) {
               var29.visitVarInsn(25, var2.var("lexer"));
               var29.visitFieldInsn(180, var15, var46, var54);
               var29.visitLdcInsn(4);
               var29.visitJumpInsn(160, var30);
            }
         }

         var29.visitLabel(var43);
         if (!var2.clazz.isInterface() && !Modifier.isAbstract(var2.clazz.getModifiers())) {
            this._batchSet(var2, var29);
         }

         var29.visitLabel(var9);
         this._setContext(var2, var29);
         var29.visitVarInsn(25, var2.var("instance"));
         Method var37 = var2.beanInfo.buildMethod;
         if (var37 != null) {
            var10 = ASMUtils.type(var2.getInstClass());
            String var47 = var37.getName();
            StringBuilder var55 = new StringBuilder();
            var55.append("()");
            var55.append(ASMUtils.desc(var37.getReturnType()));
            var29.visitMethodInsn(182, var10, var47, var55.toString());
         }

         var29.visitInsn(176);
         var29.visitLabel(var30);
         this._batchSet(var2, var29);
         var29.visitVarInsn(25, 0);
         var29.visitVarInsn(25, 1);
         var29.visitVarInsn(25, 2);
         var29.visitVarInsn(25, 3);
         var29.visitVarInsn(25, var2.var("instance"));
         var29.visitVarInsn(21, 4);
         var5 = var22 / 32;
         var24 = var5;
         if (var22 != 0) {
            var24 = var5;
            if (var22 % 32 != 0) {
               var24 = var5 + 1;
            }
         }

         if (var24 == 1) {
            var29.visitInsn(4);
         } else {
            var29.visitIntInsn(16, var24);
         }

         var29.visitIntInsn(188, 10);

         for (int var23 = 0; var23 < var24; var23++) {
            var29.visitInsn(89);
            if (var23 == 0) {
               var29.visitInsn(3);
            } else if (var23 == 1) {
               var29.visitInsn(4);
            } else {
               var29.visitIntInsn(16, var23);
            }

            StringBuilder var31 = new StringBuilder();
            var31.append("_asm_flag_");
            var31.append(var23);
            var29.visitVarInsn(21, var2.var(var31.toString()));
            var29.visitInsn(79);
         }

         var10 = ASMUtils.type(JavaBeanDeserializer.class);
         StringBuilder var38 = new StringBuilder();
         var38.append(var19);
         var7 = DefaultJSONParser;
         var38.append(var7);
         var38.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;");
         var29.visitMethodInsn(182, var10, "parseRest", var38.toString());
         var29.visitTypeInsn(192, ASMUtils.type(var2.clazz));
         var29.visitInsn(176);
         var29.visitLabel(var8);
         var29.visitVarInsn(25, 0);
         var29.visitVarInsn(25, 1);
         var29.visitVarInsn(25, 2);
         var29.visitVarInsn(25, 3);
         var29.visitVarInsn(21, 4);
         String var39 = ASMUtils.type(JavaBeanDeserializer.class);
         StringBuilder var34 = new StringBuilder();
         var34.append(var19);
         var34.append(var7);
         var34.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
         var29.visitMethodInsn(183, var39, "deserialze", var34.toString());
         var29.visitInsn(176);
         var29.visitMaxs(10, var2.variantIndex);
         var29.visitEnd();
         return;
      }
   }

   private void _deserialzeArrayMapping(ClassWriter var1, ASMDeserializerFactory.Context var2) {
      StringBuilder var7 = new StringBuilder();
      var7.append("(L");
      String var8 = DefaultJSONParser;
      var7.append(var8);
      var7.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
      MethodWriter var22 = new MethodWriter(var1, 1, "deserialzeArrayMapping", var7.toString(), null, null);
      this.defineVarLexer(var2, var22);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitVarInsn(25, 1);
      StringBuilder var16 = new StringBuilder();
      var16.append("()");
      var16.append(ASMUtils.desc(SymbolTable.class));
      var22.visitMethodInsn(182, var8, "getSymbolTable", var16.toString());
      String var17 = JSONLexerBase;
      StringBuilder var9 = new StringBuilder();
      var9.append("(");
      var9.append(ASMUtils.desc(SymbolTable.class));
      var9.append(")Ljava/lang/String;");
      var22.visitMethodInsn(182, var17, "scanTypeName", var9.toString());
      var22.visitVarInsn(58, var2.var("typeName"));
      Label var18 = new Label();
      var22.visitVarInsn(25, var2.var("typeName"));
      var22.visitJumpInsn(198, var18);
      var22.visitVarInsn(25, 1);
      var9 = new StringBuilder();
      var9.append("()");
      var9.append(ASMUtils.desc(ParserConfig.class));
      var22.visitMethodInsn(182, var8, "getConfig", var9.toString());
      var22.visitVarInsn(25, 0);
      var22.visitFieldInsn(180, ASMUtils.type(JavaBeanDeserializer.class), "beanInfo", ASMUtils.desc(JavaBeanInfo.class));
      var22.visitVarInsn(25, var2.var("typeName"));
      String var28 = ASMUtils.type(JavaBeanDeserializer.class);
      StringBuilder var10 = new StringBuilder();
      var10.append("(");
      var10.append(ASMUtils.desc(ParserConfig.class));
      var10.append(ASMUtils.desc(JavaBeanInfo.class));
      var10.append("Ljava/lang/String;)");
      var10.append(ASMUtils.desc(JavaBeanDeserializer.class));
      var22.visitMethodInsn(184, var28, "getSeeAlso", var10.toString());
      var22.visitVarInsn(58, var2.var("userTypeDeser"));
      var22.visitVarInsn(25, var2.var("userTypeDeser"));
      var22.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
      var22.visitJumpInsn(153, var18);
      var22.visitVarInsn(25, var2.var("userTypeDeser"));
      var22.visitVarInsn(25, 1);
      var22.visitVarInsn(25, 2);
      var22.visitVarInsn(25, 3);
      var22.visitVarInsn(25, 4);
      String var41 = ASMUtils.type(JavaBeanDeserializer.class);
      var9 = new StringBuilder();
      var9.append("(L");
      var9.append(var8);
      var9.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
      var22.visitMethodInsn(182, var41, "deserialzeArrayMapping", var9.toString());
      var22.visitInsn(176);
      var22.visitLabel(var18);
      this._createInstance(var2, var22);
      FieldInfo[] var19 = var2.beanInfo.sortedFields;
      int var4 = var19.length;

      for (int var3 = 0; var3 < var4; var3++) {
         boolean var5;
         if (var3 == var4 - 1) {
            var5 = 1;
         } else {
            var5 = 0;
         }

         byte var6;
         if (var5) {
            var6 = 93;
         } else {
            var6 = 44;
         }

         FieldInfo var23 = var19[var3];
         Class var30 = var23.fieldClass;
         java.lang.reflect.Type var42 = var23.fieldType;
         if (var30 != byte.class && var30 != short.class && var30 != int.class) {
            if (var30 == Byte.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var31 = JSONLexerBase;
               var22.visitMethodInsn(182, var31, "scanInt", "(C)I");
               var22.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var43 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var31, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var43);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var43);
            } else if (var30 == Short.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var32 = JSONLexerBase;
               var22.visitMethodInsn(182, var32, "scanInt", "(C)I");
               var22.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var44 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var32, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var44);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var44);
            } else if (var30 == Integer.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var45 = JSONLexerBase;
               var22.visitMethodInsn(182, var45, "scanInt", "(C)I");
               var22.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var33 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var45, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var33);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var33);
            } else if (var30 == long.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanLong", "(C)J");
               var22.visitVarInsn(55, var2.var_asm(var23, 2));
            } else if (var30 == Long.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var46 = JSONLexerBase;
               var22.visitMethodInsn(182, var46, "scanLong", "(C)J");
               var22.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var34 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var46, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var34);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var34);
            } else if (var30 == boolean.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanBoolean", "(C)Z");
               var22.visitVarInsn(54, var2.var_asm(var23));
            } else if (var30 == float.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanFloat", "(C)F");
               var22.visitVarInsn(56, var2.var_asm(var23));
            } else if (var30 == Float.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var35 = JSONLexerBase;
               var22.visitMethodInsn(182, var35, "scanFloat", "(C)F");
               var22.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var47 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var35, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var47);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var47);
            } else if (var30 == double.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanDouble", "(C)D");
               var22.visitVarInsn(57, var2.var_asm(var23, 2));
            } else if (var30 == Double.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var48 = JSONLexerBase;
               var22.visitMethodInsn(182, var48, "scanDouble", "(C)D");
               var22.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
               var22.visitVarInsn(58, var2.var_asm(var23));
               Label var36 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitFieldInsn(180, var48, "matchStat", "I");
               var22.visitLdcInsn(5);
               var22.visitJumpInsn(160, var36);
               var22.visitInsn(1);
               var22.visitVarInsn(58, var2.var_asm(var23));
               var22.visitLabel(var36);
            } else if (var30 == char.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
               var22.visitInsn(3);
               var22.visitMethodInsn(182, "java/lang/String", "charAt", "(I)C");
               var22.visitVarInsn(54, var2.var_asm(var23));
            } else if (var30 == String.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else if (var30 == BigDecimal.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanDecimal", "(C)Ljava/math/BigDecimal;");
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else if (var30 == Date.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanDate", "(C)Ljava/util/Date;");
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else if (var30 == UUID.class) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, JSONLexerBase, "scanUUID", "(C)Ljava/util/UUID;");
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else if (var30.isEnum()) {
               Label var61 = new Label();
               Label var58 = new Label();
               Label var52 = new Label();
               Label var63 = new Label();
               var22.visitVarInsn(25, var2.var("lexer"));
               String var55 = JSONLexerBase;
               var22.visitMethodInsn(182, var55, "getCurrent", "()C");
               var22.visitInsn(89);
               var22.visitVarInsn(54, var2.var("ch"));
               var22.visitLdcInsn(110);
               var22.visitJumpInsn(159, var63);
               var22.visitVarInsn(21, var2.var("ch"));
               var22.visitLdcInsn(34);
               var22.visitJumpInsn(160, var61);
               var22.visitLabel(var63);
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitLdcInsn(Type.getType(ASMUtils.desc(var30)));
               var22.visitVarInsn(25, 1);
               String var15 = DefaultJSONParser;
               StringBuilder var64 = new StringBuilder();
               var64.append("()");
               var64.append(ASMUtils.desc(SymbolTable.class));
               var22.visitMethodInsn(182, var15, "getSymbolTable", var64.toString());
               var22.visitVarInsn(16, var6);
               StringBuilder var65 = new StringBuilder();
               var65.append("(Ljava/lang/Class;");
               var65.append(ASMUtils.desc(SymbolTable.class));
               var65.append("C)Ljava/lang/Enum;");
               var22.visitMethodInsn(182, var55, "scanEnum", var65.toString());
               var22.visitJumpInsn(167, var52);
               var22.visitLabel(var61);
               var22.visitVarInsn(21, var2.var("ch"));
               var22.visitLdcInsn(48);
               var22.visitJumpInsn(161, var58);
               var22.visitVarInsn(21, var2.var("ch"));
               var22.visitLdcInsn(57);
               var22.visitJumpInsn(163, var58);
               this._getFieldDeser(var2, var22, var23);
               var22.visitTypeInsn(192, ASMUtils.type(EnumDeserializer.class));
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               var22.visitMethodInsn(182, var55, "scanInt", "(C)I");
               var22.visitMethodInsn(182, ASMUtils.type(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
               var22.visitJumpInsn(167, var52);
               var22.visitLabel(var58);
               var22.visitVarInsn(25, 0);
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitVarInsn(16, var6);
               String var62 = ASMUtils.type(JavaBeanDeserializer.class);
               StringBuilder var59 = new StringBuilder();
               var59.append("(L");
               var59.append(var55);
               var59.append(";C)Ljava/lang/Enum;");
               var22.visitMethodInsn(182, var62, "scanEnum", var59.toString());
               var22.visitLabel(var52);
               var22.visitTypeInsn(192, ASMUtils.type(var30));
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else if (Collection.class.isAssignableFrom(var30)) {
               Class var54 = TypeUtils.getCollectionItemClass(var42);
               if (var54 != String.class) {
                  Label var13 = new Label();
                  var22.visitVarInsn(25, var2.var("lexer"));
                  String var57 = JSONLexerBase;
                  var22.visitMethodInsn(182, var57, "token", "()I");
                  var22.visitVarInsn(54, var2.var("token"));
                  var22.visitVarInsn(21, var2.var("token"));
                  if (var3 == 0) {
                     var5 = 14;
                  } else {
                     var5 = 16;
                  }

                  var22.visitLdcInsn(Integer.valueOf(var5));
                  var22.visitJumpInsn(159, var13);
                  var22.visitVarInsn(25, 1);
                  var22.visitLdcInsn(Integer.valueOf(var5));
                  String var51 = DefaultJSONParser;
                  var22.visitMethodInsn(182, var51, "throwException", "(I)V");
                  var22.visitLabel(var13);
                  var13 = new Label();
                  Label var14 = new Label();
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitMethodInsn(182, var57, "getCurrent", "()C");
                  var22.visitVarInsn(16, 91);
                  var22.visitJumpInsn(160, var13);
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitMethodInsn(182, var57, "next", "()C");
                  var22.visitInsn(87);
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitLdcInsn(14);
                  var22.visitMethodInsn(182, var57, "setToken", "(I)V");
                  var22.visitJumpInsn(167, var14);
                  var22.visitLabel(var13);
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitLdcInsn(14);
                  var22.visitMethodInsn(182, var57, "nextToken", "(I)V");
                  var22.visitLabel(var14);
                  this._newCollection(var22, var30, var3, false);
                  var22.visitInsn(89);
                  var22.visitVarInsn(58, var2.var_asm(var23));
                  this._getCollectionFieldItemDeser(var2, var22, var23, var54);
                  var22.visitVarInsn(25, 1);
                  var22.visitLdcInsn(Type.getType(ASMUtils.desc(var54)));
                  var22.visitVarInsn(25, 3);
                  String var39 = ASMUtils.type(JavaBeanDeserializer.class);
                  StringBuilder var25 = new StringBuilder();
                  var25.append("(Ljava/util/Collection;");
                  var25.append(ASMUtils.desc(ObjectDeserializer.class));
                  var25.append("L");
                  var25.append(var51);
                  var25.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                  var22.visitMethodInsn(184, var39, "parseArray", var25.toString());
               } else {
                  if (var30 != List.class && var30 != Collections.class && var30 != ArrayList.class) {
                     var22.visitLdcInsn(Type.getType(ASMUtils.desc(var30)));
                     var22.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                  } else {
                     var22.visitTypeInsn(187, ASMUtils.type(ArrayList.class));
                     var22.visitInsn(89);
                     var22.visitMethodInsn(183, ASMUtils.type(ArrayList.class), "<init>", "()V");
                  }

                  var22.visitVarInsn(58, var2.var_asm(var23));
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitVarInsn(25, var2.var_asm(var23));
                  var22.visitVarInsn(16, var6);
                  String var38 = JSONLexerBase;
                  var22.visitMethodInsn(182, var38, "scanStringArray", "(Ljava/util/Collection;C)V");
                  Label var50 = new Label();
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitFieldInsn(180, var38, "matchStat", "I");
                  var22.visitLdcInsn(5);
                  var22.visitJumpInsn(160, var50);
                  var22.visitInsn(1);
                  var22.visitVarInsn(58, var2.var_asm(var23));
                  var22.visitLabel(var50);
               }
            } else if (var30.isArray()) {
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitLdcInsn(14);
               var22.visitMethodInsn(182, JSONLexerBase, "nextToken", "(I)V");
               var22.visitVarInsn(25, 1);
               var22.visitVarInsn(25, 0);
               var22.visitLdcInsn(var3);
               var22.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
               var22.visitMethodInsn(182, DefaultJSONParser, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
               var22.visitTypeInsn(192, ASMUtils.type(var30));
               var22.visitVarInsn(58, var2.var_asm(var23));
            } else {
               Label var11 = new Label();
               Label var49 = new Label();
               if (var30 == Date.class) {
                  var22.visitVarInsn(25, var2.var("lexer"));
                  String var12 = JSONLexerBase;
                  var22.visitMethodInsn(182, var12, "getCurrent", "()C");
                  var22.visitLdcInsn(49);
                  var22.visitJumpInsn(160, var11);
                  var22.visitTypeInsn(187, ASMUtils.type(Date.class));
                  var22.visitInsn(89);
                  var22.visitVarInsn(25, var2.var("lexer"));
                  var22.visitVarInsn(16, var6);
                  var22.visitMethodInsn(182, var12, "scanLong", "(C)J");
                  var22.visitMethodInsn(183, ASMUtils.type(Date.class), "<init>", "(J)V");
                  var22.visitVarInsn(58, var2.var_asm(var23));
                  var22.visitJumpInsn(167, var49);
               }

               var22.visitLabel(var11);
               this._quickNextToken(var2, var22, 14);
               this._deserObject(var2, var22, var23, var30, var3);
               var22.visitVarInsn(25, var2.var("lexer"));
               var22.visitMethodInsn(182, JSONLexerBase, "token", "()I");
               var22.visitLdcInsn(15);
               var22.visitJumpInsn(159, var49);
               var22.visitVarInsn(25, 0);
               var22.visitVarInsn(25, var2.var("lexer"));
               if (!var5) {
                  var22.visitLdcInsn(16);
               } else {
                  var22.visitLdcInsn(15);
               }

               var8 = ASMUtils.type(JavaBeanDeserializer.class);
               var9 = new StringBuilder();
               var9.append("(");
               var9.append(ASMUtils.desc(JSONLexer.class));
               var9.append("I)V");
               var22.visitMethodInsn(183, var8, "check", var9.toString());
               var22.visitLabel(var49);
            }
         } else {
            var22.visitVarInsn(25, var2.var("lexer"));
            var22.visitVarInsn(16, var6);
            var22.visitMethodInsn(182, JSONLexerBase, "scanInt", "(C)I");
            var22.visitVarInsn(54, var2.var_asm(var23));
         }
      }

      this._batchSet(var2, var22, false);
      Label var56 = new Label();
      Label var40 = new Label();
      Label var53 = new Label();
      Label var20 = new Label();
      var22.visitVarInsn(25, var2.var("lexer"));
      var8 = JSONLexerBase;
      var22.visitMethodInsn(182, var8, "getCurrent", "()C");
      var22.visitInsn(89);
      var22.visitVarInsn(54, var2.var("ch"));
      var22.visitVarInsn(16, 44);
      var22.visitJumpInsn(160, var40);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitMethodInsn(182, var8, "next", "()C");
      var22.visitInsn(87);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitLdcInsn(16);
      var22.visitMethodInsn(182, var8, "setToken", "(I)V");
      var22.visitJumpInsn(167, var20);
      var22.visitLabel(var40);
      var22.visitVarInsn(21, var2.var("ch"));
      var22.visitVarInsn(16, 93);
      var22.visitJumpInsn(160, var53);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitMethodInsn(182, var8, "next", "()C");
      var22.visitInsn(87);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitLdcInsn(15);
      var22.visitMethodInsn(182, var8, "setToken", "(I)V");
      var22.visitJumpInsn(167, var20);
      var22.visitLabel(var53);
      var22.visitVarInsn(21, var2.var("ch"));
      var22.visitVarInsn(16, 26);
      var22.visitJumpInsn(160, var56);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitMethodInsn(182, var8, "next", "()C");
      var22.visitInsn(87);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitLdcInsn(20);
      var22.visitMethodInsn(182, var8, "setToken", "(I)V");
      var22.visitJumpInsn(167, var20);
      var22.visitLabel(var56);
      var22.visitVarInsn(25, var2.var("lexer"));
      var22.visitLdcInsn(16);
      var22.visitMethodInsn(182, var8, "nextToken", "(I)V");
      var22.visitLabel(var20);
      var22.visitVarInsn(25, var2.var("instance"));
      var22.visitInsn(176);
      var22.visitMaxs(5, var2.variantIndex);
      var22.visitEnd();
   }

   private void _deserialze_list_obj(
      ASMDeserializerFactory.Context var1, MethodVisitor var2, Label var3, FieldInfo var4, Class<?> var5, Class<?> var6, int var7
   ) {
      Label var10 = new Label();
      String var9 = JSONLexerBase;
      var2.visitMethodInsn(182, var9, "matchField", "([C)Z");
      var2.visitJumpInsn(153, var10);
      this._setFlag(var2, var1, var7);
      Label var11 = new Label();
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(8);
      var2.visitJumpInsn(160, var11);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(16);
      var2.visitMethodInsn(182, var9, "nextToken", "(I)V");
      var2.visitJumpInsn(167, var10);
      var2.visitLabel(var11);
      Label var12 = new Label();
      var11 = new Label();
      Label var13 = new Label();
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(21);
      var2.visitJumpInsn(160, var11);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(14);
      var2.visitMethodInsn(182, var9, "nextToken", "(I)V");
      this._newCollection(var2, var5, var7, true);
      var2.visitJumpInsn(167, var12);
      var2.visitLabel(var11);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(14);
      var2.visitJumpInsn(159, var13);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      Integer var16 = 12;
      var2.visitLdcInsn(var16);
      var2.visitJumpInsn(160, var3);
      this._newCollection(var2, var5, var7, false);
      var2.visitVarInsn(58, var1.var_asm(var4));
      this._getCollectionFieldItemDeser(var1, var2, var4, var6);
      var2.visitVarInsn(25, 1);
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var6)));
      var2.visitInsn(3);
      var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
      String var14 = ASMUtils.type(ObjectDeserializer.class);
      StringBuilder var15 = new StringBuilder();
      var15.append("(L");
      String var20 = DefaultJSONParser;
      var15.append(var20);
      var15.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
      var2.visitMethodInsn(185, var14, "deserialze", var15.toString());
      var2.visitVarInsn(58, var1.var("list_item_value"));
      var2.visitVarInsn(25, var1.var_asm(var4));
      var2.visitVarInsn(25, var1.var("list_item_value"));
      if (var5.isInterface()) {
         var2.visitMethodInsn(185, ASMUtils.type(var5), "add", "(Ljava/lang/Object;)Z");
      } else {
         var2.visitMethodInsn(182, ASMUtils.type(var5), "add", "(Ljava/lang/Object;)Z");
      }

      var2.visitInsn(87);
      var2.visitJumpInsn(167, var10);
      var2.visitLabel(var13);
      this._newCollection(var2, var5, var7, false);
      var2.visitLabel(var12);
      var2.visitVarInsn(58, var1.var_asm(var4));
      boolean var8 = ParserConfig.isPrimitive2(var4.fieldClass);
      this._getCollectionFieldItemDeser(var1, var2, var4, var6);
      if (var8) {
         var2.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "getFastMatchToken", "()I");
         var2.visitVarInsn(54, var1.var("fastMatchToken"));
         var2.visitVarInsn(25, var1.var("lexer"));
         var2.visitVarInsn(21, var1.var("fastMatchToken"));
         var2.visitMethodInsn(182, var9, "nextToken", "(I)V");
      } else {
         var2.visitInsn(87);
         var2.visitLdcInsn(var16);
         var2.visitVarInsn(54, var1.var("fastMatchToken"));
         this._quickNextToken(var1, var2, 12);
      }

      var2.visitVarInsn(25, 1);
      StringBuilder var21 = new StringBuilder();
      var21.append("()");
      var21.append(ASMUtils.desc(ParseContext.class));
      var2.visitMethodInsn(182, var20, "getContext", var21.toString());
      var2.visitVarInsn(58, var1.var("listContext"));
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, var1.var_asm(var4));
      var2.visitLdcInsn(var4.name);
      StringBuilder var22 = new StringBuilder();
      var22.append("(Ljava/lang/Object;Ljava/lang/Object;)");
      var22.append(ASMUtils.desc(ParseContext.class));
      var2.visitMethodInsn(182, var20, "setContext", var22.toString());
      var2.visitInsn(87);
      var13 = new Label();
      var12 = new Label();
      var2.visitInsn(3);
      var2.visitVarInsn(54, var1.var("i"));
      var2.visitLabel(var13);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(15);
      var2.visitJumpInsn(159, var12);
      var2.visitVarInsn(25, 0);
      String var27 = var1.className;
      StringBuilder var25 = new StringBuilder();
      var25.append(var4.name);
      var25.append("_asm_list_item_deser__");
      var2.visitFieldInsn(180, var27, var25.toString(), ASMUtils.desc(ObjectDeserializer.class));
      var2.visitVarInsn(25, 1);
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var6)));
      var2.visitVarInsn(21, var1.var("i"));
      var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
      String var18 = ASMUtils.type(ObjectDeserializer.class);
      StringBuilder var26 = new StringBuilder();
      var26.append("(L");
      var26.append(var20);
      var26.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
      var2.visitMethodInsn(185, var18, "deserialze", var26.toString());
      var2.visitVarInsn(58, var1.var("list_item_value"));
      var2.visitIincInsn(var1.var("i"), 1);
      var2.visitVarInsn(25, var1.var_asm(var4));
      var2.visitVarInsn(25, var1.var("list_item_value"));
      if (var5.isInterface()) {
         var2.visitMethodInsn(185, ASMUtils.type(var5), "add", "(Ljava/lang/Object;)Z");
      } else {
         var2.visitMethodInsn(182, ASMUtils.type(var5), "add", "(Ljava/lang/Object;)Z");
      }

      var2.visitInsn(87);
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, var1.var_asm(var4));
      var2.visitMethodInsn(182, var20, "checkListResolve", "(Ljava/util/Collection;)V");
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(16);
      var2.visitJumpInsn(160, var13);
      if (var8) {
         var2.visitVarInsn(25, var1.var("lexer"));
         var2.visitVarInsn(21, var1.var("fastMatchToken"));
         var2.visitMethodInsn(182, var9, "nextToken", "(I)V");
      } else {
         this._quickNextToken(var1, var2, 12);
      }

      var2.visitJumpInsn(167, var13);
      var2.visitLabel(var12);
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, var1.var("listContext"));
      StringBuilder var17 = new StringBuilder();
      var17.append("(");
      var17.append(ASMUtils.desc(ParseContext.class));
      var17.append(")V");
      var2.visitMethodInsn(182, var20, "setContext", var17.toString());
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var9, "token", "()I");
      var2.visitLdcInsn(15);
      var2.visitJumpInsn(160, var3);
      this._quickNextTokenComma(var1, var2);
      var2.visitLabel(var10);
   }

   private void _deserialze_obj(ASMDeserializerFactory.Context var1, MethodVisitor var2, Label var3, FieldInfo var4, Class<?> var5, int var6) {
      Label var7 = new Label();
      var3 = new Label();
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitVarInsn(25, 0);
      var2.visitFieldInsn(180, var1.className, var1.fieldName(var4), "[C");
      var2.visitMethodInsn(182, JSONLexerBase, "matchField", "([C)Z");
      var2.visitJumpInsn(154, var7);
      var2.visitInsn(1);
      var2.visitVarInsn(58, var1.var_asm(var4));
      var2.visitJumpInsn(167, var3);
      var2.visitLabel(var7);
      this._setFlag(var2, var1, var6);
      var2.visitVarInsn(21, var1.var("matchedCount"));
      var2.visitInsn(4);
      var2.visitInsn(96);
      var2.visitVarInsn(54, var1.var("matchedCount"));
      this._deserObject(var1, var2, var4, var5, var6);
      var2.visitVarInsn(25, 1);
      String var11 = DefaultJSONParser;
      var2.visitMethodInsn(182, var11, "getResolveStatus", "()I");
      var2.visitLdcInsn(1);
      var2.visitJumpInsn(160, var3);
      var2.visitVarInsn(25, 1);
      StringBuilder var12 = new StringBuilder();
      var12.append("()");
      var12.append(ASMUtils.desc(DefaultJSONParser.ResolveTask.class));
      var2.visitMethodInsn(182, var11, "getLastResolveTask", var12.toString());
      var2.visitVarInsn(58, var1.var("resolveTask"));
      var2.visitVarInsn(25, var1.var("resolveTask"));
      var2.visitVarInsn(25, 1);
      StringBuilder var13 = new StringBuilder();
      var13.append("()");
      var13.append(ASMUtils.desc(ParseContext.class));
      var2.visitMethodInsn(182, var11, "getContext", var13.toString());
      var2.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "ownerContext", ASMUtils.desc(ParseContext.class));
      var2.visitVarInsn(25, var1.var("resolveTask"));
      var2.visitVarInsn(25, 0);
      var2.visitLdcInsn(var4.name);
      String var10 = ASMUtils.type(JavaBeanDeserializer.class);
      StringBuilder var8 = new StringBuilder();
      var8.append("(Ljava/lang/String;)");
      var8.append(ASMUtils.desc(FieldDeserializer.class));
      var2.visitMethodInsn(182, var10, "getFieldDeserializer", var8.toString());
      var2.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "fieldDeserializer", ASMUtils.desc(FieldDeserializer.class));
      var2.visitVarInsn(25, 1);
      var2.visitLdcInsn(0);
      var2.visitMethodInsn(182, var11, "setResolveStatus", "(I)V");
      var2.visitLabel(var3);
   }

   private void _getCollectionFieldItemDeser(ASMDeserializerFactory.Context var1, MethodVisitor var2, FieldInfo var3, Class<?> var4) {
      Label var5 = new Label();
      var2.visitVarInsn(25, 0);
      String var7 = var1.className;
      StringBuilder var6 = new StringBuilder();
      var6.append(var3.name);
      var6.append("_asm_list_item_deser__");
      var2.visitFieldInsn(180, var7, var6.toString(), ASMUtils.desc(ObjectDeserializer.class));
      var2.visitJumpInsn(199, var5);
      var2.visitVarInsn(25, 0);
      var2.visitVarInsn(25, 1);
      var7 = DefaultJSONParser;
      var6 = new StringBuilder();
      var6.append("()");
      var6.append(ASMUtils.desc(ParserConfig.class));
      var2.visitMethodInsn(182, var7, "getConfig", var6.toString());
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var4)));
      String var9 = ASMUtils.type(ParserConfig.class);
      var6 = new StringBuilder();
      var6.append("(Ljava/lang/reflect/Type;)");
      var6.append(ASMUtils.desc(ObjectDeserializer.class));
      var2.visitMethodInsn(182, var9, "getDeserializer", var6.toString());
      String var10 = var1.className;
      var6 = new StringBuilder();
      var6.append(var3.name);
      var6.append("_asm_list_item_deser__");
      var2.visitFieldInsn(181, var10, var6.toString(), ASMUtils.desc(ObjectDeserializer.class));
      var2.visitLabel(var5);
      var2.visitVarInsn(25, 0);
      String var11 = var1.className;
      StringBuilder var8 = new StringBuilder();
      var8.append(var3.name);
      var8.append("_asm_list_item_deser__");
      var2.visitFieldInsn(180, var11, var8.toString(), ASMUtils.desc(ObjectDeserializer.class));
   }

   private void _getFieldDeser(ASMDeserializerFactory.Context var1, MethodVisitor var2, FieldInfo var3) {
      Label var4 = new Label();
      var2.visitVarInsn(25, 0);
      var2.visitFieldInsn(180, var1.className, var1.fieldDeserName(var3), ASMUtils.desc(ObjectDeserializer.class));
      var2.visitJumpInsn(199, var4);
      var2.visitVarInsn(25, 0);
      var2.visitVarInsn(25, 1);
      String var6 = DefaultJSONParser;
      StringBuilder var5 = new StringBuilder();
      var5.append("()");
      var5.append(ASMUtils.desc(ParserConfig.class));
      var2.visitMethodInsn(182, var6, "getConfig", var5.toString());
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var3.fieldClass)));
      String var7 = ASMUtils.type(ParserConfig.class);
      StringBuilder var8 = new StringBuilder();
      var8.append("(Ljava/lang/reflect/Type;)");
      var8.append(ASMUtils.desc(ObjectDeserializer.class));
      var2.visitMethodInsn(182, var7, "getDeserializer", var8.toString());
      var2.visitFieldInsn(181, var1.className, var1.fieldDeserName(var3), ASMUtils.desc(ObjectDeserializer.class));
      var2.visitLabel(var4);
      var2.visitVarInsn(25, 0);
      var2.visitFieldInsn(180, var1.className, var1.fieldDeserName(var3), ASMUtils.desc(ObjectDeserializer.class));
   }

   private void _init(ClassWriter var1, ASMDeserializerFactory.Context var2) {
      int var4 = var2.fieldInfoList.length;

      for (int var3 = 0; var3 < var4; var3++) {
         new FieldWriter(var1, 1, var2.fieldName(var2.fieldInfoList[var3]), "[C").visitEnd();
      }

      var4 = var2.fieldInfoList.length;

      for (int var8 = 0; var8 < var4; var8++) {
         FieldInfo var5 = var2.fieldInfoList[var8];
         Class var6 = var5.fieldClass;
         if (!var6.isPrimitive()) {
            if (Collection.class.isAssignableFrom(var6)) {
               StringBuilder var15 = new StringBuilder();
               var15.append(var5.name);
               var15.append("_asm_list_item_deser__");
               new FieldWriter(var1, 1, var15.toString(), ASMUtils.desc(ObjectDeserializer.class)).visitEnd();
            } else {
               new FieldWriter(var1, 1, var2.fieldDeserName(var5), ASMUtils.desc(ObjectDeserializer.class)).visitEnd();
            }
         }
      }

      StringBuilder var12 = new StringBuilder();
      var12.append("(");
      var12.append(ASMUtils.desc(ParserConfig.class));
      var12.append(ASMUtils.desc(JavaBeanInfo.class));
      var12.append(")V");
      MethodWriter var7 = new MethodWriter(var1, 1, "<init>", var12.toString(), null, null);
      var7.visitVarInsn(25, 0);
      var7.visitVarInsn(25, 1);
      var7.visitVarInsn(25, 2);
      String var16 = ASMUtils.type(JavaBeanDeserializer.class);
      var12 = new StringBuilder();
      var12.append("(");
      var12.append(ASMUtils.desc(ParserConfig.class));
      var12.append(ASMUtils.desc(JavaBeanInfo.class));
      var12.append(")V");
      var7.visitMethodInsn(183, var16, "<init>", var12.toString());
      var4 = var2.fieldInfoList.length;

      for (int var9 = 0; var9 < var4; var9++) {
         FieldInfo var17 = var2.fieldInfoList[var9];
         var7.visitVarInsn(25, 0);
         var12 = new StringBuilder();
         var12.append("\"");
         var12.append(var17.name);
         var12.append("\":");
         var7.visitLdcInsn(var12.toString());
         var7.visitMethodInsn(182, "java/lang/String", "toCharArray", "()[C");
         var7.visitFieldInsn(181, var2.className, var2.fieldName(var17), "[C");
      }

      var7.visitInsn(177);
      var7.visitMaxs(4, 4);
      var7.visitEnd();
   }

   private void _isFlag(MethodVisitor var1, ASMDeserializerFactory.Context var2, int var3, Label var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("_asm_flag_");
      var5.append(var3 / 32);
      var1.visitVarInsn(21, var2.var(var5.toString()));
      var1.visitLdcInsn(1 << var3);
      var1.visitInsn(126);
      var1.visitJumpInsn(153, var4);
   }

   private void _loadAndSet(ASMDeserializerFactory.Context var1, MethodVisitor var2, FieldInfo var3) {
      Class var5 = var3.fieldClass;
      java.lang.reflect.Type var4 = var3.fieldType;
      if (var5 == boolean.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(21, var1.var_asm(var3));
         this._set(var1, var2, var3);
      } else if (var5 == byte.class || var5 == short.class || var5 == int.class || var5 == char.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(21, var1.var_asm(var3));
         this._set(var1, var2, var3);
      } else if (var5 == long.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(22, var1.var_asm(var3, 2));
         if (var3.method != null) {
            var2.visitMethodInsn(182, ASMUtils.type(var1.getInstClass()), var3.method.getName(), ASMUtils.desc(var3.method));
            if (!var3.method.getReturnType().equals(void.class)) {
               var2.visitInsn(87);
            }
         } else {
            var2.visitFieldInsn(181, ASMUtils.type(var3.declaringClass), var3.field.getName(), ASMUtils.desc(var3.fieldClass));
         }
      } else if (var5 == float.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(23, var1.var_asm(var3));
         this._set(var1, var2, var3);
      } else if (var5 == double.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(24, var1.var_asm(var3, 2));
         this._set(var1, var2, var3);
      } else if (var5 == String.class) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(25, var1.var_asm(var3));
         this._set(var1, var2, var3);
      } else if (var5.isEnum()) {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(25, var1.var_asm(var3));
         this._set(var1, var2, var3);
      } else if (Collection.class.isAssignableFrom(var5)) {
         var2.visitVarInsn(25, var1.var("instance"));
         if (TypeUtils.getCollectionItemClass(var4) == String.class) {
            var2.visitVarInsn(25, var1.var_asm(var3));
            var2.visitTypeInsn(192, ASMUtils.type(var5));
         } else {
            var2.visitVarInsn(25, var1.var_asm(var3));
         }

         this._set(var1, var2, var3);
      } else {
         var2.visitVarInsn(25, var1.var("instance"));
         var2.visitVarInsn(25, var1.var_asm(var3));
         this._set(var1, var2, var3);
      }
   }

   private void _newCollection(MethodVisitor var1, Class<?> var2, int var3, boolean var4) {
      if (var2.isAssignableFrom(ArrayList.class) && !var4) {
         var1.visitTypeInsn(187, "java/util/ArrayList");
         var1.visitInsn(89);
         var1.visitMethodInsn(183, "java/util/ArrayList", "<init>", "()V");
      } else if (var2.isAssignableFrom(LinkedList.class) && !var4) {
         var1.visitTypeInsn(187, ASMUtils.type(LinkedList.class));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, ASMUtils.type(LinkedList.class), "<init>", "()V");
      } else if (var2.isAssignableFrom(HashSet.class)) {
         var1.visitTypeInsn(187, ASMUtils.type(HashSet.class));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
      } else if (var2.isAssignableFrom(TreeSet.class)) {
         var1.visitTypeInsn(187, ASMUtils.type(TreeSet.class));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, ASMUtils.type(TreeSet.class), "<init>", "()V");
      } else if (var2.isAssignableFrom(LinkedHashSet.class)) {
         var1.visitTypeInsn(187, ASMUtils.type(LinkedHashSet.class));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, ASMUtils.type(LinkedHashSet.class), "<init>", "()V");
      } else if (var4) {
         var1.visitTypeInsn(187, ASMUtils.type(HashSet.class));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
      } else {
         var1.visitVarInsn(25, 0);
         var1.visitLdcInsn(var3);
         var1.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
         var1.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
      }

      var1.visitTypeInsn(192, ASMUtils.type(var2));
   }

   private void _quickNextToken(ASMDeserializerFactory.Context var1, MethodVisitor var2, int var3) {
      Label var5 = new Label();
      Label var6 = new Label();
      var2.visitVarInsn(25, var1.var("lexer"));
      String var4 = JSONLexerBase;
      var2.visitMethodInsn(182, var4, "getCurrent", "()C");
      if (var3 == 12) {
         var2.visitVarInsn(16, 123);
      } else {
         if (var3 != 14) {
            throw new IllegalStateException();
         }

         var2.visitVarInsn(16, 91);
      }

      var2.visitJumpInsn(160, var5);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var4, "next", "()C");
      var2.visitInsn(87);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(var3);
      var2.visitMethodInsn(182, var4, "setToken", "(I)V");
      var2.visitJumpInsn(167, var6);
      var2.visitLabel(var5);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(var3);
      var2.visitMethodInsn(182, var4, "nextToken", "(I)V");
      var2.visitLabel(var6);
   }

   private void _quickNextTokenComma(ASMDeserializerFactory.Context var1, MethodVisitor var2) {
      Label var3 = new Label();
      Label var6 = new Label();
      Label var4 = new Label();
      Label var8 = new Label();
      Label var7 = new Label();
      var2.visitVarInsn(25, var1.var("lexer"));
      String var5 = JSONLexerBase;
      var2.visitMethodInsn(182, var5, "getCurrent", "()C");
      var2.visitInsn(89);
      var2.visitVarInsn(54, var1.var("ch"));
      var2.visitVarInsn(16, 44);
      var2.visitJumpInsn(160, var6);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var5, "next", "()C");
      var2.visitInsn(87);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(16);
      var2.visitMethodInsn(182, var5, "setToken", "(I)V");
      var2.visitJumpInsn(167, var7);
      var2.visitLabel(var6);
      var2.visitVarInsn(21, var1.var("ch"));
      var2.visitVarInsn(16, 125);
      var2.visitJumpInsn(160, var4);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var5, "next", "()C");
      var2.visitInsn(87);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(13);
      var2.visitMethodInsn(182, var5, "setToken", "(I)V");
      var2.visitJumpInsn(167, var7);
      var2.visitLabel(var4);
      var2.visitVarInsn(21, var1.var("ch"));
      var2.visitVarInsn(16, 93);
      var2.visitJumpInsn(160, var8);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var5, "next", "()C");
      var2.visitInsn(87);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(15);
      var2.visitMethodInsn(182, var5, "setToken", "(I)V");
      var2.visitJumpInsn(167, var7);
      var2.visitLabel(var8);
      var2.visitVarInsn(21, var1.var("ch"));
      var2.visitVarInsn(16, 26);
      var2.visitJumpInsn(160, var3);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitLdcInsn(20);
      var2.visitMethodInsn(182, var5, "setToken", "(I)V");
      var2.visitJumpInsn(167, var7);
      var2.visitLabel(var3);
      var2.visitVarInsn(25, var1.var("lexer"));
      var2.visitMethodInsn(182, var5, "nextToken", "()V");
      var2.visitLabel(var7);
   }

   private void _set(ASMDeserializerFactory.Context var1, MethodVisitor var2, FieldInfo var3) {
      Method var5 = var3.method;
      if (var5 != null) {
         short var4;
         if (var5.getDeclaringClass().isInterface()) {
            var4 = 185;
         } else {
            var4 = 182;
         }

         var2.visitMethodInsn(var4, ASMUtils.type(var3.declaringClass), var5.getName(), ASMUtils.desc(var5));
         if (!var3.method.getReturnType().equals(void.class)) {
            var2.visitInsn(87);
         }
      } else {
         var2.visitFieldInsn(181, ASMUtils.type(var3.declaringClass), var3.field.getName(), ASMUtils.desc(var3.fieldClass));
      }
   }

   private void _setContext(ASMDeserializerFactory.Context var1, MethodVisitor var2) {
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, var1.var("context"));
      String var3 = DefaultJSONParser;
      StringBuilder var4 = new StringBuilder();
      var4.append("(");
      var4.append(ASMUtils.desc(ParseContext.class));
      var4.append(")V");
      var2.visitMethodInsn(182, var3, "setContext", var4.toString());
      Label var5 = new Label();
      var2.visitVarInsn(25, var1.var("childContext"));
      var2.visitJumpInsn(198, var5);
      var2.visitVarInsn(25, var1.var("childContext"));
      var2.visitVarInsn(25, var1.var("instance"));
      var2.visitFieldInsn(181, ASMUtils.type(ParseContext.class), "object", "Ljava/lang/Object;");
      var2.visitLabel(var5);
   }

   private void _setFlag(MethodVisitor var1, ASMDeserializerFactory.Context var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("_asm_flag_");
      var4.append(var3 / 32);
      String var5 = var4.toString();
      var1.visitVarInsn(21, var2.var(var5));
      var1.visitLdcInsn(1 << var3);
      var1.visitInsn(128);
      var1.visitVarInsn(54, var2.var(var5));
   }

   private void defineVarLexer(ASMDeserializerFactory.Context var1, MethodVisitor var2) {
      var2.visitVarInsn(25, 1);
      var2.visitFieldInsn(180, DefaultJSONParser, "lexer", ASMUtils.desc(JSONLexer.class));
      var2.visitTypeInsn(192, JSONLexerBase);
      var2.visitVarInsn(58, var1.var("lexer"));
   }

   public ObjectDeserializer createJavaBeanDeserializer(ParserConfig var1, JavaBeanInfo var2) throws Exception {
      Class var3 = var2.clazz;
      if (!var3.isPrimitive()) {
         StringBuilder var4 = new StringBuilder();
         var4.append("FastjsonASMDeserializer_");
         var4.append(this.seed.incrementAndGet());
         var4.append("_");
         var4.append(var3.getSimpleName());
         String var8 = var4.toString();
         Package var10 = ASMDeserializerFactory.class.getPackage();
         String var13;
         if (var10 != null) {
            String var5 = var10.getName();
            var4 = new StringBuilder();
            var4.append(var5.replace('.', '/'));
            var4.append("/");
            var4.append(var8);
            String var12 = var4.toString();
            StringBuilder var6 = new StringBuilder();
            var6.append(var5);
            var6.append(".");
            var6.append(var8);
            var5 = var6.toString();
            var8 = var12;
            var13 = var5;
         } else {
            var13 = var8;
         }

         ClassWriter var15 = new ClassWriter();
         var15.visit(49, 33, var8, ASMUtils.type(JavaBeanDeserializer.class), null);
         this._init(var15, new ASMDeserializerFactory.Context(var8, var1, var2, 3));
         this._createInstance(var15, new ASMDeserializerFactory.Context(var8, var1, var2, 3));
         this._deserialze(var15, new ASMDeserializerFactory.Context(var8, var1, var2, 5));
         this._deserialzeArrayMapping(var15, new ASMDeserializerFactory.Context(var8, var1, var2, 4));
         byte[] var9 = var15.toByteArray();
         return (ObjectDeserializer)this.classLoader
            .defineClassPublic(var13, var9, 0, var9.length)
            .getConstructor(ParserConfig.class, JavaBeanInfo.class)
            .newInstance(var1, var2);
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("not support type :");
         var7.append(var3.getName());
         throw new IllegalArgumentException(var7.toString());
      }
   }

   static class Context {
      static final int fieldName = 3;
      static final int parser = 1;
      static final int type = 2;
      private final JavaBeanInfo beanInfo;
      private final String className;
      private final Class<?> clazz;
      private FieldInfo[] fieldInfoList;
      private int variantIndex = -1;
      private final Map<String, Integer> variants = new HashMap<>();

      public Context(String var1, ParserConfig var2, JavaBeanInfo var3, int var4) {
         this.className = var1;
         this.clazz = var3.clazz;
         this.variantIndex = var4;
         this.beanInfo = var3;
         this.fieldInfoList = var3.fields;
      }

      public String fieldDeserName(FieldInfo var1) {
         String var3;
         if (this.validIdent(var1.name)) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1.name);
            var2.append("_asm_deser__");
            var3 = var2.toString();
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("_asm_deser__");
            var4.append(TypeUtils.fnv1a_64_extract(var1.name));
            var3 = var4.toString();
         }

         return var3;
      }

      public String fieldName(FieldInfo var1) {
         String var3;
         if (this.validIdent(var1.name)) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1.name);
            var2.append("_asm_prefix__");
            var3 = var2.toString();
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("asm_field_");
            var4.append(TypeUtils.fnv1a_64_extract(var1.name));
            var3 = var4.toString();
         }

         return var3;
      }

      public Class<?> getInstClass() {
         Class var2 = this.beanInfo.builderClass;
         Class var1 = var2;
         if (var2 == null) {
            var1 = this.clazz;
         }

         return var1;
      }

      boolean validIdent(String var1) {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var2 = var1.charAt(var3);
            if (var2 == 0) {
               if (!IOUtils.firstIdentifier(var2)) {
                  return false;
               }
            } else if (!IOUtils.isIdent(var2)) {
               return false;
            }
         }

         return true;
      }

      public int var(String var1) {
         if (this.variants.get(var1) == null) {
            Map var3 = this.variants;
            int var2 = this.variantIndex++;
            var3.put(var1, var2);
         }

         return this.variants.get(var1);
      }

      public int var(String var1, int var2) {
         if (this.variants.get(var1) == null) {
            this.variants.put(var1, this.variantIndex);
            this.variantIndex += var2;
         }

         return this.variants.get(var1);
      }

      public int var_asm(FieldInfo var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.name);
         var2.append("_asm");
         return this.var(var2.toString());
      }

      public int var_asm(FieldInfo var1, int var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.name);
         var3.append("_asm");
         return this.var(var3.toString(), var2);
      }
   }
}
