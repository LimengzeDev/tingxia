package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.asm.Type;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class ASMSerializerFactory implements Opcodes {
   static final String JSONSerializer = ASMUtils.type(JSONSerializer.class);
   static final String JavaBeanSerializer = ASMUtils.type(JavaBeanSerializer.class);
   static final String JavaBeanSerializer_desc;
   static final String ObjectSerializer;
   static final String ObjectSerializer_desc;
   static final String SerialContext_desc = ASMUtils.desc(SerialContext.class);
   static final String SerializeFilterable_desc = ASMUtils.desc(SerializeFilterable.class);
   static final String SerializeWriter;
   static final String SerializeWriter_desc;
   protected final ASMClassLoader classLoader = new ASMClassLoader();
   private final AtomicLong seed = new AtomicLong();

   static {
      String var0 = ASMUtils.type(ObjectSerializer.class);
      ObjectSerializer = var0;
      StringBuilder var1 = new StringBuilder();
      var1.append("L");
      var1.append(var0);
      var1.append(";");
      ObjectSerializer_desc = var1.toString();
      var0 = ASMUtils.type(SerializeWriter.class);
      SerializeWriter = var0;
      var1 = new StringBuilder();
      var1.append("L");
      var1.append(var0);
      var1.append(";");
      SerializeWriter_desc = var1.toString();
      StringBuilder var3 = new StringBuilder();
      var3.append("L");
      var3.append(ASMUtils.type(JavaBeanSerializer.class));
      var3.append(";");
      JavaBeanSerializer_desc = var3.toString();
   }

   private void _after(MethodVisitor var1, ASMSerializerFactory.Context var2) {
      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitVarInsn(25, 2);
      var1.visitVarInsn(21, var2.var("seperator"));
      String var3 = JavaBeanSerializer;
      StringBuilder var4 = new StringBuilder();
      var4.append("(L");
      var4.append(JSONSerializer);
      var4.append(";Ljava/lang/Object;C)C");
      var1.visitMethodInsn(182, var3, "writeAfter", var4.toString());
      var1.visitVarInsn(54, var2.var("seperator"));
   }

   private void _apply(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3) {
      Class var4 = var2.fieldClass;
      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitVarInsn(25, 2);
      var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      if (var4 == byte.class) {
         var1.visitVarInsn(21, var3.var("byte"));
         var1.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
      } else if (var4 == short.class) {
         var1.visitVarInsn(21, var3.var("short"));
         var1.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
      } else if (var4 == int.class) {
         var1.visitVarInsn(21, var3.var("int"));
         var1.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
      } else if (var4 == char.class) {
         var1.visitVarInsn(21, var3.var("char"));
         var1.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
      } else if (var4 == long.class) {
         var1.visitVarInsn(22, var3.var("long", 2));
         var1.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
      } else if (var4 == float.class) {
         var1.visitVarInsn(23, var3.var("float"));
         var1.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
      } else if (var4 == double.class) {
         var1.visitVarInsn(24, var3.var("double", 2));
         var1.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
      } else if (var4 == boolean.class) {
         var1.visitVarInsn(21, var3.var("boolean"));
         var1.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
      } else if (var4 == BigDecimal.class) {
         var1.visitVarInsn(25, var3.var("decimal"));
      } else if (var4 == String.class) {
         var1.visitVarInsn(25, var3.var("string"));
      } else if (var4.isEnum()) {
         var1.visitVarInsn(25, var3.var("enum"));
      } else if (List.class.isAssignableFrom(var4)) {
         var1.visitVarInsn(25, var3.var("list"));
      } else {
         var1.visitVarInsn(25, var3.var("object"));
      }

      String var6 = JavaBeanSerializer;
      StringBuilder var5 = new StringBuilder();
      var5.append("(L");
      var5.append(JSONSerializer);
      var5.append(";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
      var1.visitMethodInsn(182, var6, "apply", var5.toString());
   }

   private void _before(MethodVisitor var1, ASMSerializerFactory.Context var2) {
      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitVarInsn(25, 2);
      var1.visitVarInsn(21, var2.var("seperator"));
      String var3 = JavaBeanSerializer;
      StringBuilder var4 = new StringBuilder();
      var4.append("(L");
      var4.append(JSONSerializer);
      var4.append(";Ljava/lang/Object;C)C");
      var1.visitMethodInsn(182, var3, "writeBefore", var4.toString());
      var1.visitVarInsn(54, var2.var("seperator"));
   }

   private void _decimal(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var5 = new Label();
      this._nameApply(var2, var3, var4, var5);
      this._get(var2, var4, var3);
      var2.visitVarInsn(58, var4.var("decimal"));
      this._filters(var2, var3, var4, var5);
      Label var8 = new Label();
      Label var7 = new Label();
      Label var6 = new Label();
      var2.visitLabel(var8);
      var2.visitVarInsn(25, var4.var("decimal"));
      var2.visitJumpInsn(199, var7);
      this._if_write_null(var2, var3, var4);
      var2.visitJumpInsn(167, var6);
      var2.visitLabel(var7);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      var2.visitVarInsn(25, var4.var("decimal"));
      var2.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
      this._seperator(var2, var4);
      var2.visitJumpInsn(167, var6);
      var2.visitLabel(var6);
      var2.visitLabel(var5);
   }

   private void _double(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var5 = new Label();
      this._nameApply(var2, var3, var4, var5);
      this._get(var2, var4, var3);
      var2.visitVarInsn(57, var4.var("double", 2));
      this._filters(var2, var3, var4, var5);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      var2.visitVarInsn(24, var4.var("double", 2));
      var2.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;D)V");
      this._seperator(var2, var4);
      var2.visitLabel(var5);
   }

   private void _enum(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var6 = new Label();
      Label var5 = new Label();
      Label var7 = new Label();
      this._nameApply(var2, var3, var4, var7);
      this._get(var2, var4, var3);
      var2.visitTypeInsn(192, "java/lang/Enum");
      var2.visitVarInsn(58, var4.var("enum"));
      this._filters(var2, var3, var4, var7);
      var2.visitVarInsn(25, var4.var("enum"));
      var2.visitJumpInsn(199, var6);
      this._if_write_null(var2, var3, var4);
      var2.visitJumpInsn(167, var5);
      var2.visitLabel(var6);
      if (var4.writeDirect) {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(21, var4.var("seperator"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitVarInsn(25, var4.var("enum"));
         var2.visitMethodInsn(182, "java/lang/Enum", "name", "()Ljava/lang/String;");
         var2.visitMethodInsn(182, SerializeWriter, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
      } else {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(21, var4.var("seperator"));
         String var8 = SerializeWriter;
         var2.visitMethodInsn(182, var8, "write", "(I)V");
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitInsn(3);
         var2.visitMethodInsn(182, var8, "writeFieldName", "(Ljava/lang/String;Z)V");
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, var4.var("enum"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitLdcInsn(Type.getType(ASMUtils.desc(var3.fieldClass)));
         var2.visitLdcInsn(var3.serialzeFeatures);
         var2.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
      }

      this._seperator(var2, var4);
      var2.visitLabel(var5);
      var2.visitLabel(var7);
   }

   private void _filters(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      if (var2.fieldTransient) {
         var1.visitVarInsn(25, var3.var("out"));
         var1.visitLdcInsn(SerializerFeature.SkipTransientField.mask);
         var1.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
         var1.visitJumpInsn(154, var4);
      }

      this._notWriteDefault(var1, var2, var3, var4);
      if (!var3.writeDirect) {
         this._apply(var1, var2, var3);
         var1.visitJumpInsn(153, var4);
         this._processKey(var1, var2, var3);
         this._processValue(var1, var2, var3, var4);
      }
   }

   private void _float(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var5 = new Label();
      this._nameApply(var2, var3, var4, var5);
      this._get(var2, var4, var3);
      var2.visitVarInsn(56, var4.var("float"));
      this._filters(var2, var3, var4, var5);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      var2.visitVarInsn(23, var4.var("float"));
      var2.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;F)V");
      this._seperator(var2, var4);
      var2.visitLabel(var5);
   }

   private void _get(MethodVisitor var1, ASMSerializerFactory.Context var2, FieldInfo var3) {
      Method var5 = var3.method;
      if (var5 != null) {
         var1.visitVarInsn(25, var2.var("entity"));
         Class var6 = var5.getDeclaringClass();
         short var4;
         if (var6.isInterface()) {
            var4 = 185;
         } else {
            var4 = 182;
         }

         var1.visitMethodInsn(var4, ASMUtils.type(var6), var5.getName(), ASMUtils.desc(var5));
         if (!var5.getReturnType().equals(var3.fieldClass)) {
            var1.visitTypeInsn(192, ASMUtils.type(var3.fieldClass));
         }
      } else {
         var1.visitVarInsn(25, var2.var("entity"));
         Field var7 = var3.field;
         var1.visitFieldInsn(180, ASMUtils.type(var3.declaringClass), var7.getName(), ASMUtils.desc(var7.getType()));
         if (!var7.getType().equals(var3.fieldClass)) {
            var1.visitTypeInsn(192, ASMUtils.type(var3.fieldClass));
         }
      }
   }

   private void _getFieldSer(ASMSerializerFactory.Context var1, MethodVisitor var2, FieldInfo var3) {
      Label var5 = new Label();
      var2.visitVarInsn(25, 0);
      String var6 = var1.className;
      StringBuilder var4 = new StringBuilder();
      var4.append(var3.name);
      var4.append("_asm_ser_");
      String var7 = var4.toString();
      String var9 = ObjectSerializer_desc;
      var2.visitFieldInsn(180, var6, var7, var9);
      var2.visitJumpInsn(199, var5);
      var2.visitVarInsn(25, 0);
      var2.visitVarInsn(25, 1);
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var3.fieldClass)));
      var6 = JSONSerializer;
      StringBuilder var13 = new StringBuilder();
      var13.append("(Ljava/lang/Class;)");
      var13.append(var9);
      var2.visitMethodInsn(182, var6, "getObjectWriter", var13.toString());
      var6 = var1.className;
      StringBuilder var14 = new StringBuilder();
      var14.append(var3.name);
      var14.append("_asm_ser_");
      var2.visitFieldInsn(181, var6, var14.toString(), var9);
      var2.visitLabel(var5);
      var2.visitVarInsn(25, 0);
      String var8 = var1.className;
      StringBuilder var10 = new StringBuilder();
      var10.append(var3.name);
      var10.append("_asm_ser_");
      var2.visitFieldInsn(180, var8, var10.toString(), var9);
   }

   private void _getListFieldItemSer(ASMSerializerFactory.Context var1, MethodVisitor var2, FieldInfo var3, Class<?> var4) {
      Label var6 = new Label();
      var2.visitVarInsn(25, 0);
      String var7 = var1.className;
      StringBuilder var5 = new StringBuilder();
      var5.append(var3.name);
      var5.append("_asm_list_item_ser_");
      String var8 = var5.toString();
      String var13 = ObjectSerializer_desc;
      var2.visitFieldInsn(180, var7, var8, var13);
      var2.visitJumpInsn(199, var6);
      var2.visitVarInsn(25, 0);
      var2.visitVarInsn(25, 1);
      var2.visitLdcInsn(Type.getType(ASMUtils.desc(var4)));
      var7 = JSONSerializer;
      StringBuilder var10 = new StringBuilder();
      var10.append("(Ljava/lang/Class;)");
      var10.append(var13);
      var2.visitMethodInsn(182, var7, "getObjectWriter", var10.toString());
      var7 = var1.className;
      StringBuilder var11 = new StringBuilder();
      var11.append(var3.name);
      var11.append("_asm_list_item_ser_");
      var2.visitFieldInsn(181, var7, var11.toString(), var13);
      var2.visitLabel(var6);
      var2.visitVarInsn(25, 0);
      String var9 = var1.className;
      StringBuilder var12 = new StringBuilder();
      var12.append(var3.name);
      var12.append("_asm_list_item_ser_");
      var2.visitFieldInsn(180, var9, var12.toString(), var13);
   }

   private void _if_write_null(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3) {
      Class var8 = var2.fieldClass;
      Label var11 = new Label();
      Label var7 = new Label();
      Label var10 = new Label();
      Label var9 = new Label();
      var1.visitLabel(var11);
      JSONField var12 = var2.getAnnotation();
      int var4;
      if (var12 != null) {
         var4 = SerializerFeature.of(var12.serialzeFeatures());
      } else {
         var4 = 0;
      }

      JSONType var13 = var3.beanInfo.jsonType;
      int var6 = var4;
      if (var13 != null) {
         var6 = var4 | SerializerFeature.of(var13.serialzeFeatures());
      }

      label57: {
         int var5;
         if (var8 == String.class) {
            var4 = SerializerFeature.WriteMapNullValue.getMask();
            var5 = SerializerFeature.WriteNullStringAsEmpty.getMask();
         } else if (Number.class.isAssignableFrom(var8)) {
            var4 = SerializerFeature.WriteMapNullValue.getMask();
            var5 = SerializerFeature.WriteNullNumberAsZero.getMask();
         } else if (Collection.class.isAssignableFrom(var8)) {
            var4 = SerializerFeature.WriteMapNullValue.getMask();
            var5 = SerializerFeature.WriteNullListAsEmpty.getMask();
         } else {
            if (Boolean.class != var8) {
               var4 = SerializerFeature.WRITE_MAP_NULL_FEATURES;
               break label57;
            }

            var4 = SerializerFeature.WriteMapNullValue.getMask();
            var5 = SerializerFeature.WriteNullBooleanAsFalse.getMask();
         }

         var4 |= var5;
      }

      if ((var6 & var4) == 0) {
         var1.visitVarInsn(25, var3.var("out"));
         var1.visitLdcInsn(var4);
         var1.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
         var1.visitJumpInsn(153, var7);
      }

      var1.visitLabel(var10);
      var1.visitVarInsn(25, var3.var("out"));
      var1.visitVarInsn(21, var3.var("seperator"));
      String var14 = SerializeWriter;
      var1.visitMethodInsn(182, var14, "write", "(I)V");
      this._writeFieldName(var1, var3);
      var1.visitVarInsn(25, var3.var("out"));
      var1.visitLdcInsn(var6);
      if (var8 == String.class || var8 == Character.class) {
         var1.visitLdcInsn(SerializerFeature.WriteNullStringAsEmpty.mask);
      } else if (Number.class.isAssignableFrom(var8)) {
         var1.visitLdcInsn(SerializerFeature.WriteNullNumberAsZero.mask);
      } else if (var8 == Boolean.class) {
         var1.visitLdcInsn(SerializerFeature.WriteNullBooleanAsFalse.mask);
      } else if (!Collection.class.isAssignableFrom(var8) && !var8.isArray()) {
         var1.visitLdcInsn(0);
      } else {
         var1.visitLdcInsn(SerializerFeature.WriteNullListAsEmpty.mask);
      }

      var1.visitMethodInsn(182, var14, "writeNull", "(II)V");
      this._seperator(var1, var3);
      var1.visitJumpInsn(167, var9);
      var1.visitLabel(var7);
      var1.visitLabel(var9);
   }

   private void _int(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4, int var5, char var6) {
      Label var8 = new Label();
      this._nameApply(var2, var3, var4, var8);
      this._get(var2, var4, var3);
      var2.visitVarInsn(54, var5);
      this._filters(var2, var3, var4, var8);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      var2.visitVarInsn(21, var5);
      String var7 = SerializeWriter;
      StringBuilder var9 = new StringBuilder();
      var9.append("(CLjava/lang/String;");
      var9.append(var6);
      var9.append(")V");
      var2.visitMethodInsn(182, var7, "writeFieldValue", var9.toString());
      this._seperator(var2, var4);
      var2.visitLabel(var8);
   }

   private void _labelApply(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitLdcInsn(var2.label);
      String var5 = JavaBeanSerializer;
      StringBuilder var6 = new StringBuilder();
      var6.append("(L");
      var6.append(JSONSerializer);
      var6.append(";Ljava/lang/String;)Z");
      var1.visitMethodInsn(182, var5, "applyLabel", var6.toString());
      var1.visitJumpInsn(153, var4);
   }

   private void _list(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      java.lang.reflect.Type var8 = TypeUtils.getCollectionItemType(var3.fieldType);
      boolean var5 = var8 instanceof Class;
      Object var7 = null;
      if (var5) {
         var1 = (Class)var8;
      } else {
         var1 = null;
      }

      Class var6 = (Class)var7;
      if (var1 != Object.class) {
         if (var1 == Serializable.class) {
            var6 = (Class)var7;
         } else {
            var6 = var1;
         }
      }

      Label var9 = new Label();
      Label var22 = new Label();
      Label var10 = new Label();
      this._nameApply(var2, var3, var4, var9);
      this._get(var2, var4, var3);
      var2.visitTypeInsn(192, "java/util/List");
      var2.visitVarInsn(58, var4.var("list"));
      this._filters(var2, var3, var4, var9);
      var2.visitVarInsn(25, var4.var("list"));
      var2.visitJumpInsn(199, var22);
      this._if_write_null(var2, var3, var4);
      var2.visitJumpInsn(167, var10);
      var2.visitLabel(var22);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      String var11 = SerializeWriter;
      var2.visitMethodInsn(182, var11, "write", "(I)V");
      this._writeFieldName(var2, var4);
      var2.visitVarInsn(25, var4.var("list"));
      var2.visitMethodInsn(185, "java/util/List", "size", "()I");
      var2.visitVarInsn(54, var4.var("size"));
      Label var23 = new Label();
      Label var12 = new Label();
      var2.visitVarInsn(21, var4.var("size"));
      var2.visitInsn(3);
      var2.visitJumpInsn(160, var23);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitLdcInsn("[]");
      var2.visitMethodInsn(182, var11, "write", "(Ljava/lang/String;)V");
      var2.visitJumpInsn(167, var12);
      var2.visitLabel(var23);
      if (!var4.nonContext) {
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, var4.var("list"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitMethodInsn(182, JSONSerializer, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
      }

      if (var8 == String.class && var4.writeDirect) {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(25, var4.var("list"));
         var2.visitMethodInsn(182, var11, "write", "(Ljava/util/List;)V");
      } else {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(16, 91);
         var2.visitMethodInsn(182, var11, "write", "(I)V");
         Label var14 = new Label();
         Label var24 = new Label();
         Label var13 = new Label();
         var2.visitInsn(3);
         var2.visitVarInsn(54, var4.var("i"));
         var2.visitLabel(var14);
         var2.visitVarInsn(21, var4.var("i"));
         var2.visitVarInsn(21, var4.var("size"));
         var2.visitJumpInsn(162, var13);
         var2.visitVarInsn(21, var4.var("i"));
         var2.visitJumpInsn(153, var24);
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(16, 44);
         var2.visitMethodInsn(182, var11, "write", "(I)V");
         var2.visitLabel(var24);
         var2.visitVarInsn(25, var4.var("list"));
         var2.visitVarInsn(21, var4.var("i"));
         var2.visitMethodInsn(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
         var2.visitVarInsn(58, var4.var("list_item"));
         Label var15 = new Label();
         Label var25 = new Label();
         var2.visitVarInsn(25, var4.var("list_item"));
         var2.visitJumpInsn(199, var25);
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitMethodInsn(182, var11, "writeNull", "()V");
         var2.visitJumpInsn(167, var15);
         var2.visitLabel(var25);
         Label var26 = new Label();
         Label var16 = new Label();
         if (var6 != null && Modifier.isPublic(var6.getModifiers())) {
            var2.visitVarInsn(25, var4.var("list_item"));
            var2.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            var2.visitLdcInsn(Type.getType(ASMUtils.desc(var6)));
            var2.visitJumpInsn(166, var16);
            this._getListFieldItemSer(var4, var2, var3, var6);
            var2.visitVarInsn(58, var4.var("list_item_desc"));
            Label var18 = new Label();
            Label var17 = new Label();
            if (var4.writeDirect) {
               if (var4.nonContext && var4.writeDirect) {
                  var7 = "writeDirectNonContext";
               } else {
                  var7 = "write";
               }

               var2.visitVarInsn(25, var4.var("list_item_desc"));
               String var19 = JavaBeanSerializer;
               var2.visitTypeInsn(193, var19);
               var2.visitJumpInsn(153, var18);
               var2.visitVarInsn(25, var4.var("list_item_desc"));
               var2.visitTypeInsn(192, var19);
               var2.visitVarInsn(25, 1);
               var2.visitVarInsn(25, var4.var("list_item"));
               if (var4.nonContext) {
                  var2.visitInsn(1);
               } else {
                  var2.visitVarInsn(21, var4.var("i"));
                  var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
               }

               var2.visitLdcInsn(Type.getType(ASMUtils.desc(var6)));
               var2.visitLdcInsn(var3.serialzeFeatures);
               StringBuilder var20 = new StringBuilder();
               var20.append("(L");
               var20.append(JSONSerializer);
               var20.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
               var2.visitMethodInsn(182, var19, (String)var7, var20.toString());
               var2.visitJumpInsn(167, var17);
               var2.visitLabel(var18);
            }

            var2.visitVarInsn(25, var4.var("list_item_desc"));
            var2.visitVarInsn(25, 1);
            var2.visitVarInsn(25, var4.var("list_item"));
            if (var4.nonContext) {
               var2.visitInsn(1);
            } else {
               var2.visitVarInsn(21, var4.var("i"));
               var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            }

            var2.visitLdcInsn(Type.getType(ASMUtils.desc(var6)));
            var2.visitLdcInsn(var3.serialzeFeatures);
            var7 = ObjectSerializer;
            StringBuilder var29 = new StringBuilder();
            var29.append("(L");
            var29.append(JSONSerializer);
            var29.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            String var30 = var29.toString();
            var2.visitMethodInsn(185, (String)var7, "write", var30);
            var2.visitLabel(var17);
            var2.visitJumpInsn(167, var26);
         }

         var2.visitLabel(var16);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, var4.var("list_item"));
         if (var4.nonContext) {
            var2.visitInsn(1);
         } else {
            var2.visitVarInsn(21, var4.var("i"));
            var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
         }

         if (var6 != null && Modifier.isPublic(var6.getModifiers())) {
            var2.visitLdcInsn(Type.getType(ASMUtils.desc((Class<?>)var8)));
            var2.visitLdcInsn(var3.serialzeFeatures);
            var2.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         } else {
            var2.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
         }

         var2.visitLabel(var26);
         var2.visitLabel(var15);
         var2.visitIincInsn(var4.var("i"), 1);
         var2.visitJumpInsn(167, var14);
         var2.visitLabel(var13);
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(16, 93);
         var2.visitMethodInsn(182, var11, "write", "(I)V");
      }

      var2.visitVarInsn(25, 1);
      var2.visitMethodInsn(182, JSONSerializer, "popContext", "()V");
      var2.visitLabel(var12);
      this._seperator(var2, var4);
      var2.visitLabel(var10);
      var2.visitLabel(var9);
   }

   private void _long(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var5 = new Label();
      this._nameApply(var2, var3, var4, var5);
      this._get(var2, var4, var3);
      var2.visitVarInsn(55, var4.var("long", 2));
      this._filters(var2, var3, var4, var5);
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      var2.visitVarInsn(22, var4.var("long", 2));
      var2.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;J)V");
      this._seperator(var2, var4);
      var2.visitLabel(var5);
   }

   private void _nameApply(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      if (!var3.writeDirect) {
         var1.visitVarInsn(25, 0);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(25, 2);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         String var5 = JavaBeanSerializer;
         StringBuilder var6 = new StringBuilder();
         var6.append("(L");
         var6.append(JSONSerializer);
         var6.append(";Ljava/lang/Object;Ljava/lang/String;)Z");
         var1.visitMethodInsn(182, var5, "applyName", var6.toString());
         var1.visitJumpInsn(153, var4);
         this._labelApply(var1, var2, var3, var4);
      }

      if (var2.field == null) {
         var1.visitVarInsn(25, var3.var("out"));
         var1.visitLdcInsn(SerializerFeature.IgnoreNonFieldGetter.mask);
         var1.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
         var1.visitJumpInsn(154, var4);
      }
   }

   private void _notWriteDefault(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      if (!var3.writeDirect) {
         Label var5 = new Label();
         var1.visitVarInsn(21, var3.var("notWriteDefaultValue"));
         var1.visitJumpInsn(153, var5);
         Class var6 = var2.fieldClass;
         if (var6 == boolean.class) {
            var1.visitVarInsn(21, var3.var("boolean"));
            var1.visitJumpInsn(153, var4);
         } else if (var6 == byte.class) {
            var1.visitVarInsn(21, var3.var("byte"));
            var1.visitJumpInsn(153, var4);
         } else if (var6 == short.class) {
            var1.visitVarInsn(21, var3.var("short"));
            var1.visitJumpInsn(153, var4);
         } else if (var6 == int.class) {
            var1.visitVarInsn(21, var3.var("int"));
            var1.visitJumpInsn(153, var4);
         } else if (var6 == long.class) {
            var1.visitVarInsn(22, var3.var("long"));
            var1.visitInsn(9);
            var1.visitInsn(148);
            var1.visitJumpInsn(153, var4);
         } else if (var6 == float.class) {
            var1.visitVarInsn(23, var3.var("float"));
            var1.visitInsn(11);
            var1.visitInsn(149);
            var1.visitJumpInsn(153, var4);
         } else if (var6 == double.class) {
            var1.visitVarInsn(24, var3.var("double"));
            var1.visitInsn(14);
            var1.visitInsn(151);
            var1.visitJumpInsn(153, var4);
         }

         var1.visitLabel(var5);
      }
   }

   private void _object(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var5 = new Label();
      this._nameApply(var2, var3, var4, var5);
      this._get(var2, var4, var3);
      var2.visitVarInsn(58, var4.var("object"));
      this._filters(var2, var3, var4, var5);
      this._writeObject(var2, var3, var4, var5);
      var2.visitLabel(var5);
   }

   private void _processKey(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3) {
      Label var4 = new Label();
      var1.visitVarInsn(21, var3.var("hasNameFilters"));
      var1.visitJumpInsn(153, var4);
      Class var5 = var2.fieldClass;
      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitVarInsn(25, 2);
      var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      if (var5 == byte.class) {
         var1.visitVarInsn(21, var3.var("byte"));
         var1.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
      } else if (var5 == short.class) {
         var1.visitVarInsn(21, var3.var("short"));
         var1.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
      } else if (var5 == int.class) {
         var1.visitVarInsn(21, var3.var("int"));
         var1.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
      } else if (var5 == char.class) {
         var1.visitVarInsn(21, var3.var("char"));
         var1.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
      } else if (var5 == long.class) {
         var1.visitVarInsn(22, var3.var("long", 2));
         var1.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
      } else if (var5 == float.class) {
         var1.visitVarInsn(23, var3.var("float"));
         var1.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
      } else if (var5 == double.class) {
         var1.visitVarInsn(24, var3.var("double", 2));
         var1.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
      } else if (var5 == boolean.class) {
         var1.visitVarInsn(21, var3.var("boolean"));
         var1.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
      } else if (var5 == BigDecimal.class) {
         var1.visitVarInsn(25, var3.var("decimal"));
      } else if (var5 == String.class) {
         var1.visitVarInsn(25, var3.var("string"));
      } else if (var5.isEnum()) {
         var1.visitVarInsn(25, var3.var("enum"));
      } else if (List.class.isAssignableFrom(var5)) {
         var1.visitVarInsn(25, var3.var("list"));
      } else {
         var1.visitVarInsn(25, var3.var("object"));
      }

      String var7 = JavaBeanSerializer;
      StringBuilder var6 = new StringBuilder();
      var6.append("(L");
      var6.append(JSONSerializer);
      var6.append(";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
      var1.visitMethodInsn(182, var7, "processKey", var6.toString());
      var1.visitVarInsn(58, ASMSerializerFactory.Context.fieldName);
      var1.visitLabel(var4);
   }

   private void _processValue(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      Label var5 = new Label();
      Class var6 = var2.fieldClass;
      if (var6.isPrimitive()) {
         Label var7 = new Label();
         var1.visitVarInsn(21, var3.var("checkValue"));
         var1.visitJumpInsn(154, var7);
         var1.visitInsn(1);
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.processValue);
         var1.visitJumpInsn(167, var5);
         var1.visitLabel(var7);
      }

      var1.visitVarInsn(25, 0);
      var1.visitVarInsn(25, 1);
      var1.visitVarInsn(25, 0);
      var1.visitLdcInsn(var3.getFieldOrinal(var2.name));
      String var10 = JavaBeanSerializer;
      StringBuilder var8 = new StringBuilder();
      var8.append("(I)");
      var8.append(ASMUtils.desc(BeanContext.class));
      var1.visitMethodInsn(182, var10, "getBeanContext", var8.toString());
      var1.visitVarInsn(25, 2);
      var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
      if (var6 == byte.class) {
         var1.visitVarInsn(21, var3.var("byte"));
         var1.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == short.class) {
         var1.visitVarInsn(21, var3.var("short"));
         var1.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == int.class) {
         var1.visitVarInsn(21, var3.var("int"));
         var1.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == char.class) {
         var1.visitVarInsn(21, var3.var("char"));
         var1.visitMethodInsn(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == long.class) {
         var1.visitVarInsn(22, var3.var("long", 2));
         var1.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == float.class) {
         var1.visitVarInsn(23, var3.var("float"));
         var1.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == double.class) {
         var1.visitVarInsn(24, var3.var("double", 2));
         var1.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == boolean.class) {
         var1.visitVarInsn(21, var3.var("boolean"));
         var1.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
         var1.visitInsn(89);
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
      } else if (var6 == BigDecimal.class) {
         var1.visitVarInsn(25, var3.var("decimal"));
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      } else if (var6 == String.class) {
         var1.visitVarInsn(25, var3.var("string"));
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      } else if (var6.isEnum()) {
         var1.visitVarInsn(25, var3.var("enum"));
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      } else if (List.class.isAssignableFrom(var6)) {
         var1.visitVarInsn(25, var3.var("list"));
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      } else {
         var1.visitVarInsn(25, var3.var("object"));
         var1.visitVarInsn(58, ASMSerializerFactory.Context.original);
         var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      }

      StringBuilder var9 = new StringBuilder();
      var9.append("(L");
      var9.append(JSONSerializer);
      var9.append(";");
      var9.append(ASMUtils.desc(BeanContext.class));
      var9.append("Ljava/lang/Object;Ljava/lang/String;");
      var9.append("Ljava/lang/Object;");
      var9.append(")Ljava/lang/Object;");
      var1.visitMethodInsn(182, var10, "processValue", var9.toString());
      var1.visitVarInsn(58, ASMSerializerFactory.Context.processValue);
      var1.visitVarInsn(25, ASMSerializerFactory.Context.original);
      var1.visitVarInsn(25, ASMSerializerFactory.Context.processValue);
      var1.visitJumpInsn(165, var5);
      this._writeObject(var1, var2, var3, var4);
      var1.visitJumpInsn(167, var4);
      var1.visitLabel(var5);
   }

   private void _seperator(MethodVisitor var1, ASMSerializerFactory.Context var2) {
      var1.visitVarInsn(16, 44);
      var1.visitVarInsn(54, var2.var("seperator"));
   }

   private void _string(Class<?> var1, MethodVisitor var2, FieldInfo var3, ASMSerializerFactory.Context var4) {
      Label var6 = new Label();
      if (var3.name.equals(var4.beanInfo.typeKey)) {
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 4);
         var2.visitVarInsn(25, 2);
         var2.visitMethodInsn(182, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
         var2.visitJumpInsn(154, var6);
      }

      this._nameApply(var2, var3, var4, var6);
      this._get(var2, var4, var3);
      var2.visitVarInsn(58, var4.var("string"));
      this._filters(var2, var3, var4, var6);
      Label var7 = new Label();
      Label var5 = new Label();
      var2.visitVarInsn(25, var4.var("string"));
      var2.visitJumpInsn(199, var7);
      this._if_write_null(var2, var3, var4);
      var2.visitJumpInsn(167, var5);
      var2.visitLabel(var7);
      if ("trim".equals(var3.format)) {
         var2.visitVarInsn(25, var4.var("string"));
         var2.visitMethodInsn(182, "java/lang/String", "trim", "()Ljava/lang/String;");
         var2.visitVarInsn(58, var4.var("string"));
      }

      if (var4.writeDirect) {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(21, var4.var("seperator"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitVarInsn(25, var4.var("string"));
         var2.visitMethodInsn(182, SerializeWriter, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
      } else {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(21, var4.var("seperator"));
         var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var2.visitVarInsn(25, var4.var("string"));
         var2.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
      }

      this._seperator(var2, var4);
      var2.visitLabel(var5);
      var2.visitLabel(var6);
   }

   private void _writeFieldName(MethodVisitor var1, ASMSerializerFactory.Context var2) {
      if (var2.writeDirect) {
         var1.visitVarInsn(25, var2.var("out"));
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var1.visitMethodInsn(182, SerializeWriter, "writeFieldNameDirect", "(Ljava/lang/String;)V");
      } else {
         var1.visitVarInsn(25, var2.var("out"));
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var1.visitInsn(3);
         var1.visitMethodInsn(182, SerializeWriter, "writeFieldName", "(Ljava/lang/String;Z)V");
      }
   }

   private void _writeObject(MethodVisitor var1, FieldInfo var2, ASMSerializerFactory.Context var3, Label var4) {
      String var8 = var2.getFormat();
      Class var10 = var2.fieldClass;
      Label var7 = new Label();
      if (var3.writeDirect) {
         var1.visitVarInsn(25, var3.var("object"));
      } else {
         var1.visitVarInsn(25, ASMSerializerFactory.Context.processValue);
      }

      var1.visitInsn(89);
      var1.visitVarInsn(58, var3.var("object"));
      var1.visitJumpInsn(199, var7);
      this._if_write_null(var1, var2, var3);
      var1.visitJumpInsn(167, var4);
      var1.visitLabel(var7);
      var1.visitVarInsn(25, var3.var("out"));
      var1.visitVarInsn(21, var3.var("seperator"));
      var1.visitMethodInsn(182, SerializeWriter, "write", "(I)V");
      this._writeFieldName(var1, var3);
      var7 = new Label();
      Label var9 = new Label();
      if (Modifier.isPublic(var10.getModifiers()) && !ParserConfig.isPrimitive2(var10)) {
         var1.visitVarInsn(25, var3.var("object"));
         var1.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
         var1.visitLdcInsn(Type.getType(ASMUtils.desc(var10)));
         var1.visitJumpInsn(166, var9);
         this._getFieldSer(var3, var1, var2);
         var1.visitVarInsn(58, var3.var("fied_ser"));
         Label var12 = new Label();
         Label var23 = new Label();
         var1.visitVarInsn(25, var3.var("fied_ser"));
         String var11 = JavaBeanSerializer;
         var1.visitTypeInsn(193, var11);
         var1.visitJumpInsn(153, var12);
         int var5 = var2.serialzeFeatures;
         boolean var19;
         if ((SerializerFeature.DisableCircularReferenceDetect.mask & var5) != 0) {
            var19 = true;
         } else {
            var19 = false;
         }

         int var6 = var2.serialzeFeatures;
         boolean var20;
         if ((SerializerFeature.BeanToArray.mask & var6) != 0) {
            var20 = true;
         } else {
            var20 = false;
         }

         String var15;
         if (!var19 && (!var3.nonContext || !var3.writeDirect)) {
            if (var20) {
               var15 = "writeAsArray";
            } else {
               var15 = "write";
            }
         } else if (var20) {
            var15 = "writeAsArrayNonContext";
         } else {
            var15 = "writeDirectNonContext";
         }

         var1.visitVarInsn(25, var3.var("fied_ser"));
         var1.visitTypeInsn(192, var11);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(25, var3.var("object"));
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var1.visitVarInsn(25, 0);
         String var13 = var3.className;
         StringBuilder var14 = new StringBuilder();
         var14.append(var2.name);
         var14.append("_asm_fieldType");
         var1.visitFieldInsn(180, var13, var14.toString(), "Ljava/lang/reflect/Type;");
         var1.visitLdcInsn(var2.serialzeFeatures);
         var14 = new StringBuilder();
         var14.append("(L");
         var13 = JSONSerializer;
         var14.append(var13);
         var14.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         var1.visitMethodInsn(182, var11, var15, var14.toString());
         var1.visitJumpInsn(167, var23);
         var1.visitLabel(var12);
         var1.visitVarInsn(25, var3.var("fied_ser"));
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(25, var3.var("object"));
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         var1.visitVarInsn(25, 0);
         String var16 = var3.className;
         StringBuilder var24 = new StringBuilder();
         var24.append(var2.name);
         var24.append("_asm_fieldType");
         var1.visitFieldInsn(180, var16, var24.toString(), "Ljava/lang/reflect/Type;");
         var1.visitLdcInsn(var2.serialzeFeatures);
         String var17 = ObjectSerializer;
         StringBuilder var25 = new StringBuilder();
         var25.append("(L");
         var25.append(var13);
         var25.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         var1.visitMethodInsn(185, var17, "write", var25.toString());
         var1.visitLabel(var23);
         var1.visitJumpInsn(167, var7);
      }

      var1.visitLabel(var9);
      var1.visitVarInsn(25, 1);
      if (var3.writeDirect) {
         var1.visitVarInsn(25, var3.var("object"));
      } else {
         var1.visitVarInsn(25, ASMSerializerFactory.Context.processValue);
      }

      if (var8 != null) {
         var1.visitLdcInsn(var8);
         var1.visitMethodInsn(182, JSONSerializer, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
      } else {
         var1.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
         if (var2.fieldType instanceof Class && ((Class)var2.fieldType).isPrimitive()) {
            var1.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
         } else {
            if (var2.fieldClass == String.class) {
               var1.visitLdcInsn(Type.getType(ASMUtils.desc(String.class)));
            } else {
               var1.visitVarInsn(25, 0);
               var8 = var3.className;
               StringBuilder var18 = new StringBuilder();
               var18.append(var2.name);
               var18.append("_asm_fieldType");
               var1.visitFieldInsn(180, var8, var18.toString(), "Ljava/lang/reflect/Type;");
            }

            var1.visitLdcInsn(var2.serialzeFeatures);
            var1.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         }
      }

      var1.visitLabel(var7);
      this._seperator(var1, var3);
   }

   private void generateWriteAsArray(Class<?> var1, MethodVisitor var2, FieldInfo[] var3, ASMSerializerFactory.Context var4) throws Exception {
      ASMSerializerFactory var9 = this;
      Label var25 = new Label();
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, 0);
      String var8 = JSONSerializer;
      StringBuilder var10 = new StringBuilder();
      var10.append("(");
      var10.append(SerializeFilterable_desc);
      var10.append(")Z");
      var2.visitMethodInsn(182, var8, "hasPropertyFilters", var10.toString());
      var2.visitJumpInsn(154, var25);
      var2.visitVarInsn(25, 0);
      var2.visitVarInsn(25, 1);
      var2.visitVarInsn(25, 2);
      var2.visitVarInsn(25, 3);
      var2.visitVarInsn(25, 4);
      var2.visitVarInsn(21, 5);
      String var30 = JavaBeanSerializer;
      StringBuilder var12 = new StringBuilder();
      String var11 = "(L";
      var12.append("(L");
      var12.append(var8);
      var8 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
      var12.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
      var2.visitMethodInsn(183, var30, "writeNoneASM", var12.toString());
      var2.visitInsn(177);
      var2.visitLabel(var25);
      String var45 = "out";
      var2.visitVarInsn(25, var4.var("out"));
      var2.visitVarInsn(16, 91);
      String var31 = SerializeWriter;
      String var26 = "(I)V";
      var2.visitMethodInsn(182, var31, "write", "(I)V");
      int var6 = var3.length;
      if (var6 == 0) {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(16, 93);
         var2.visitMethodInsn(182, var31, "write", "(I)V");
      } else {
         for (int var5 = 0; var5 < var6; var5++) {
            byte var7;
            if (var5 == var6 - 1) {
               var7 = 93;
            } else {
               var7 = 44;
            }

            FieldInfo var15 = var3[var5];
            Class var16 = var15.fieldClass;
            var2.visitLdcInsn(var15.name);
            var2.visitVarInsn(58, ASMSerializerFactory.Context.fieldName);
            if (var16 != byte.class && var16 != short.class && var16 != int.class) {
               if (var16 == long.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var2.visitInsn(89);
                  var9._get(var2, var4, var15);
                  String var32 = SerializeWriter;
                  var2.visitMethodInsn(182, var32, "writeLong", "(J)V");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, var32, "write", var26);
               } else if (var16 == float.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var2.visitInsn(89);
                  var9._get(var2, var4, var15);
                  var2.visitInsn(4);
                  String var33 = SerializeWriter;
                  var2.visitMethodInsn(182, var33, "writeFloat", "(FZ)V");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, var33, "write", var26);
               } else if (var16 == double.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var2.visitInsn(89);
                  var9._get(var2, var4, var15);
                  var2.visitInsn(4);
                  String var34 = SerializeWriter;
                  var2.visitMethodInsn(182, var34, "writeDouble", "(DZ)V");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, var34, "write", var26);
               } else if (var16 == boolean.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var2.visitInsn(89);
                  var9._get(var2, var4, var15);
                  String var35 = SerializeWriter;
                  var2.visitMethodInsn(182, var35, "write", "(Z)V");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, var35, "write", var26);
               } else if (var16 == char.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var9._get(var2, var4, var15);
                  var2.visitMethodInsn(184, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
               } else if (var16 == String.class) {
                  var2.visitVarInsn(25, var4.var(var45));
                  var9._get(var2, var4, var15);
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
               } else if (!var16.isEnum()) {
                  if (List.class.isAssignableFrom(var16)) {
                     java.lang.reflect.Type var39 = var15.fieldType;
                     Object var48;
                     if (var39 instanceof Class) {
                        var48 = Object.class;
                     } else {
                        var48 = ((ParameterizedType)var39).getActualTypeArguments()[0];
                     }

                     Class var51;
                     label113: {
                        if (var48 instanceof Class) {
                           Class var40 = (Class)var48;
                           var51 = var40;
                           if (var40 != Object.class) {
                              break label113;
                           }
                        }

                        var51 = null;
                     }

                     var9._get(var2, var4, var15);
                     var2.visitTypeInsn(192, "java/util/List");
                     var2.visitVarInsn(58, var4.var("list"));
                     if (var51 == String.class && var4.writeDirect) {
                        var2.visitVarInsn(25, var4.var(var45));
                        var2.visitVarInsn(25, var4.var("list"));
                        var2.visitMethodInsn(182, SerializeWriter, "write", "(Ljava/util/List;)V");
                     } else {
                        Label var53 = new Label();
                        Label var41 = new Label();
                        var2.visitVarInsn(25, var4.var("list"));
                        var2.visitJumpInsn(199, var41);
                        var2.visitVarInsn(25, var4.var(var45));
                        String var57 = SerializeWriter;
                        var2.visitMethodInsn(182, var57, "writeNull", "()V");
                        var2.visitJumpInsn(167, var53);
                        var2.visitLabel(var41);
                        var2.visitVarInsn(25, var4.var("list"));
                        var2.visitMethodInsn(185, "java/util/List", "size", "()I");
                        var2.visitVarInsn(54, var4.var("size"));
                        var2.visitVarInsn(25, var4.var(var45));
                        var2.visitVarInsn(16, 91);
                        var2.visitMethodInsn(182, var57, "write", var26);
                        Label var60 = new Label();
                        Label var42 = new Label();
                        Label var62 = new Label();
                        var2.visitInsn(3);
                        var2.visitVarInsn(54, var4.var("i"));
                        var2.visitLabel(var60);
                        var2.visitVarInsn(21, var4.var("i"));
                        var2.visitVarInsn(21, var4.var("size"));
                        var2.visitJumpInsn(162, var62);
                        var2.visitVarInsn(21, var4.var("i"));
                        var2.visitJumpInsn(153, var42);
                        var2.visitVarInsn(25, var4.var(var45));
                        var2.visitVarInsn(16, 44);
                        var2.visitMethodInsn(182, var57, "write", var26);
                        var2.visitLabel(var42);
                        var2.visitVarInsn(25, var4.var("list"));
                        var2.visitVarInsn(21, var4.var("i"));
                        var2.visitMethodInsn(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                        var2.visitVarInsn(58, var4.var("list_item"));
                        Label var64 = new Label();
                        Label var43 = new Label();
                        var2.visitVarInsn(25, var4.var("list_item"));
                        var2.visitJumpInsn(199, var43);
                        var2.visitVarInsn(25, var4.var(var45));
                        var2.visitMethodInsn(182, var57, "writeNull", "()V");
                        var2.visitJumpInsn(167, var64);
                        var2.visitLabel(var43);
                        Label var21 = new Label();
                        Label var44 = new Label();
                        if (var51 != null && Modifier.isPublic(var51.getModifiers())) {
                           var2.visitVarInsn(25, var4.var("list_item"));
                           var2.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                           var2.visitLdcInsn(Type.getType(ASMUtils.desc(var51)));
                           var2.visitJumpInsn(166, var44);
                           var9._getListFieldItemSer(var4, var2, var15, var51);
                           var2.visitVarInsn(58, var4.var("list_item_desc"));
                           Label var22 = new Label();
                           Label var29 = new Label();
                           if (var4.writeDirect) {
                              var2.visitVarInsn(25, var4.var("list_item_desc"));
                              String var23 = JavaBeanSerializer;
                              var2.visitTypeInsn(193, var23);
                              var2.visitJumpInsn(153, var22);
                              var2.visitVarInsn(25, var4.var("list_item_desc"));
                              var2.visitTypeInsn(192, var23);
                              var2.visitVarInsn(25, 1);
                              var2.visitVarInsn(25, var4.var("list_item"));
                              if (var4.nonContext) {
                                 var2.visitInsn(1);
                              } else {
                                 var2.visitVarInsn(21, var4.var("i"));
                                 var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                              }

                              var2.visitLdcInsn(Type.getType(ASMUtils.desc(var51)));
                              var2.visitLdcInsn(var15.serialzeFeatures);
                              StringBuilder var24 = new StringBuilder();
                              var24.append(var11);
                              var24.append(JSONSerializer);
                              var24.append(var8);
                              var2.visitMethodInsn(182, var23, "writeAsArrayNonContext", var24.toString());
                              var2.visitJumpInsn(167, var29);
                              var2.visitLabel(var22);
                           }

                           var2.visitVarInsn(25, var4.var("list_item_desc"));
                           var2.visitVarInsn(25, 1);
                           var2.visitVarInsn(25, var4.var("list_item"));
                           if (var4.nonContext) {
                              var2.visitInsn(1);
                           } else {
                              var2.visitVarInsn(21, var4.var("i"));
                              var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                           }

                           var2.visitLdcInsn(Type.getType(ASMUtils.desc(var51)));
                           var2.visitLdcInsn(var15.serialzeFeatures);
                           String var66 = ObjectSerializer;
                           StringBuilder var65 = new StringBuilder();
                           var65.append(var11);
                           var65.append(JSONSerializer);
                           var65.append(var8);
                           var2.visitMethodInsn(185, var66, "write", var65.toString());
                           var2.visitLabel(var29);
                           var2.visitJumpInsn(167, var21);
                        }

                        var2.visitLabel(var44);
                        var2.visitVarInsn(25, 1);
                        var2.visitVarInsn(25, var4.var("list_item"));
                        if (var4.nonContext) {
                           var2.visitInsn(1);
                        } else {
                           var2.visitVarInsn(21, var4.var("i"));
                           var2.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                        }

                        if (var51 != null && Modifier.isPublic(var51.getModifiers())) {
                           var2.visitLdcInsn(Type.getType(ASMUtils.desc((Class<?>)var48)));
                           var2.visitLdcInsn(var15.serialzeFeatures);
                           var2.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                        } else {
                           var2.visitMethodInsn(182, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                        }

                        var2.visitLabel(var21);
                        var2.visitLabel(var64);
                        var2.visitIincInsn(var4.var("i"), 1);
                        var2.visitJumpInsn(167, var60);
                        var2.visitLabel(var62);
                        var2.visitVarInsn(25, var4.var(var45));
                        var2.visitVarInsn(16, 93);
                        var2.visitMethodInsn(182, var57, "write", var26);
                        var2.visitLabel(var53);
                     }

                     var2.visitVarInsn(25, var4.var(var45));
                     var2.visitVarInsn(16, var7);
                     var2.visitMethodInsn(182, SerializeWriter, "write", var26);
                  } else {
                     Label var28 = new Label();
                     Label var46 = new Label();
                     this._get(var2, var4, var15);
                     var2.visitInsn(89);
                     var10 = new StringBuilder();
                     var10.append("field_");
                     var10.append(var15.fieldClass.getName());
                     var2.visitVarInsn(58, var4.var(var10.toString()));
                     var2.visitJumpInsn(199, var46);
                     var2.visitVarInsn(25, var4.var(var45));
                     String var38 = SerializeWriter;
                     var2.visitMethodInsn(182, var38, "writeNull", "()V");
                     var2.visitJumpInsn(167, var28);
                     var2.visitLabel(var46);
                     var46 = new Label();
                     Label var14 = new Label();
                     StringBuilder var17 = new StringBuilder();
                     var17.append("field_");
                     var17.append(var15.fieldClass.getName());
                     var2.visitVarInsn(25, var4.var(var17.toString()));
                     var2.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                     var2.visitLdcInsn(Type.getType(ASMUtils.desc(var16)));
                     var2.visitJumpInsn(166, var14);
                     this._getFieldSer(var4, var2, var15);
                     var2.visitVarInsn(58, var4.var("fied_ser"));
                     Label var19 = new Label();
                     Label var54 = new Label();
                     if (var4.writeDirect && Modifier.isPublic(var16.getModifiers())) {
                        var2.visitVarInsn(25, var4.var("fied_ser"));
                        String var18 = JavaBeanSerializer;
                        var2.visitTypeInsn(193, var18);
                        var2.visitJumpInsn(153, var19);
                        var2.visitVarInsn(25, var4.var("fied_ser"));
                        var2.visitTypeInsn(192, var18);
                        var2.visitVarInsn(25, 1);
                        StringBuilder var20 = new StringBuilder();
                        var20.append("field_");
                        var20.append(var15.fieldClass.getName());
                        var2.visitVarInsn(25, var4.var(var20.toString()));
                        var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
                        var2.visitLdcInsn(Type.getType(ASMUtils.desc(var16)));
                        var2.visitLdcInsn(var15.serialzeFeatures);
                        var20 = new StringBuilder();
                        var20.append(var11);
                        var20.append(JSONSerializer);
                        var20.append(var8);
                        var2.visitMethodInsn(182, var18, "writeAsArrayNonContext", var20.toString());
                        var2.visitJumpInsn(167, var54);
                        var2.visitLabel(var19);
                     }

                     var2.visitVarInsn(25, var4.var("fied_ser"));
                     var2.visitVarInsn(25, 1);
                     StringBuilder var58 = new StringBuilder();
                     var58.append("field_");
                     var58.append(var15.fieldClass.getName());
                     var2.visitVarInsn(25, var4.var(var58.toString()));
                     var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
                     var2.visitLdcInsn(Type.getType(ASMUtils.desc(var16)));
                     var2.visitLdcInsn(var15.serialzeFeatures);
                     String var59 = ObjectSerializer;
                     StringBuilder var61 = new StringBuilder();
                     var61.append(var11);
                     String var52 = JSONSerializer;
                     var61.append(var52);
                     var61.append(var8);
                     var2.visitMethodInsn(185, var59, "write", var61.toString());
                     var2.visitLabel(var54);
                     var2.visitJumpInsn(167, var46);
                     var2.visitLabel(var14);
                     String var55 = var15.getFormat();
                     var2.visitVarInsn(25, 1);
                     StringBuilder var49 = new StringBuilder();
                     var49.append("field_");
                     var49.append(var15.fieldClass.getName());
                     var2.visitVarInsn(25, var4.var(var49.toString()));
                     if (var55 != null) {
                        var2.visitLdcInsn(var55);
                        var2.visitMethodInsn(182, var52, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                     } else {
                        var2.visitVarInsn(25, ASMSerializerFactory.Context.fieldName);
                        if (var15.fieldType instanceof Class && ((Class)var15.fieldType).isPrimitive()) {
                           var2.visitMethodInsn(182, var52, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                        } else {
                           var2.visitVarInsn(25, 0);
                           String var50 = var4.className;
                           var17 = new StringBuilder();
                           var17.append(var15.name);
                           var17.append("_asm_fieldType");
                           var2.visitFieldInsn(180, var50, var17.toString(), "Ljava/lang/reflect/Type;");
                           var2.visitLdcInsn(var15.serialzeFeatures);
                           var2.visitMethodInsn(182, var52, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                        }
                     }

                     var2.visitLabel(var46);
                     var2.visitLabel(var28);
                     var2.visitVarInsn(25, var4.var(var45));
                     var2.visitVarInsn(16, var7);
                     var2.visitMethodInsn(182, var38, "write", var26);
                  }

                  var9 = this;
               } else {
                  var2.visitVarInsn(25, var4.var(var45));
                  var2.visitInsn(89);
                  var9._get(var2, var4, var15);
                  String var36 = SerializeWriter;
                  var2.visitMethodInsn(182, var36, "writeEnum", "(Ljava/lang/Enum;)V");
                  var2.visitVarInsn(16, var7);
                  var2.visitMethodInsn(182, var36, "write", var26);
               }
            } else {
               var2.visitVarInsn(25, var4.var(var45));
               var2.visitInsn(89);
               var9 = this;
               this._get(var2, var4, var15);
               String var13 = SerializeWriter;
               var2.visitMethodInsn(182, var13, "writeInt", var26);
               var2.visitVarInsn(16, var7);
               var2.visitMethodInsn(182, var13, "write", var26);
            }
         }
      }
   }

   private void generateWriteMethod(Class<?> var1, MethodVisitor var2, FieldInfo[] var3, ASMSerializerFactory.Context var4) throws Exception {
      Label var11 = new Label();
      int var7 = var3.length;
      boolean var8 = var4.writeDirect;
      String var10 = "out";
      if (!var8) {
         Label var9 = new Label();
         Label var12 = new Label();
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitLdcInsn(SerializerFeature.PrettyFormat.mask);
         var2.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
         var2.visitJumpInsn(154, var12);
         int var6 = var3.length;
         int var5 = 0;

         while (true) {
            if (var5 >= var6) {
               var19 = false;
               break;
            }

            if (var3[var5].method != null) {
               var19 = true;
               break;
            }

            var5++;
         }

         if (var19) {
            var2.visitVarInsn(25, var4.var("out"));
            var2.visitLdcInsn(SerializerFeature.IgnoreErrorGetter.mask);
            var2.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
            var2.visitJumpInsn(153, var9);
         } else {
            var2.visitJumpInsn(167, var9);
         }

         var2.visitLabel(var12);
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 2);
         var2.visitVarInsn(25, 3);
         var2.visitVarInsn(25, 4);
         var2.visitVarInsn(21, 5);
         String var30 = JavaBeanSerializer;
         StringBuilder var13 = new StringBuilder();
         var13.append("(L");
         var13.append(JSONSerializer);
         var13.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         var2.visitMethodInsn(183, var30, "write", var13.toString());
         var2.visitInsn(177);
         var2.visitLabel(var9);
      }

      if (!var4.nonContext) {
         Label var22 = new Label();
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 2);
         var2.visitVarInsn(21, 5);
         String var31 = JavaBeanSerializer;
         StringBuilder var38 = new StringBuilder();
         var38.append("(L");
         var38.append(JSONSerializer);
         var38.append(";Ljava/lang/Object;I)Z");
         var2.visitMethodInsn(182, var31, "writeReference", var38.toString());
         var2.visitJumpInsn(153, var22);
         var2.visitInsn(177);
         var2.visitLabel(var22);
      }

      String var23;
      if (var4.writeDirect) {
         if (var4.nonContext) {
            var23 = "writeAsArrayNonContext";
         } else {
            var23 = "writeAsArray";
         }
      } else {
         var23 = "writeAsArrayNormal";
      }

      if ((var4.beanInfo.features & SerializerFeature.BeanToArray.mask) == 0) {
         Label var32 = new Label();
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitLdcInsn(SerializerFeature.BeanToArray.mask);
         var2.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
         var2.visitJumpInsn(153, var32);
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 2);
         var2.visitVarInsn(25, 3);
         var2.visitVarInsn(25, 4);
         var2.visitVarInsn(21, 5);
         String var14 = var4.className;
         StringBuilder var39 = new StringBuilder();
         var39.append("(L");
         var39.append(JSONSerializer);
         var39.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         var2.visitMethodInsn(182, var14, var23, var39.toString());
         var2.visitInsn(177);
         var2.visitLabel(var32);
      } else {
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 2);
         var2.visitVarInsn(25, 3);
         var2.visitVarInsn(25, 4);
         var2.visitVarInsn(21, 5);
         String var40 = var4.className;
         StringBuilder var33 = new StringBuilder();
         var33.append("(L");
         var33.append(JSONSerializer);
         var33.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
         var2.visitMethodInsn(182, var40, var23, var33.toString());
         var2.visitInsn(177);
      }

      if (!var4.nonContext) {
         var2.visitVarInsn(25, 1);
         String var34 = JSONSerializer;
         StringBuilder var41 = new StringBuilder();
         var41.append("()");
         var23 = SerialContext_desc;
         var41.append(var23);
         var2.visitMethodInsn(182, var34, "getContext", var41.toString());
         var2.visitVarInsn(58, var4.var("parent"));
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, var4.var("parent"));
         var2.visitVarInsn(25, 2);
         var2.visitVarInsn(25, 3);
         var2.visitLdcInsn(var4.beanInfo.features);
         var41 = new StringBuilder();
         var41.append("(");
         var41.append(var23);
         var41.append("Ljava/lang/Object;Ljava/lang/Object;I)V");
         var2.visitMethodInsn(182, var34, "setContext", var41.toString());
      }

      boolean var20;
      if ((var4.beanInfo.features & SerializerFeature.WriteClassName.mask) != 0) {
         var20 = true;
      } else {
         var20 = false;
      }

      if (!var20 && var4.writeDirect) {
         var2.visitVarInsn(16, 123);
      } else {
         Label var35 = new Label();
         Label var25 = new Label();
         Label var43 = new Label();
         if (!var20) {
            var2.visitVarInsn(25, 1);
            var2.visitVarInsn(25, 4);
            var2.visitVarInsn(25, 2);
            var2.visitMethodInsn(182, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
            var2.visitJumpInsn(153, var25);
         }

         var2.visitVarInsn(25, 4);
         var2.visitVarInsn(25, 2);
         var2.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
         var2.visitJumpInsn(165, var25);
         var2.visitLabel(var43);
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitVarInsn(16, 123);
         var2.visitMethodInsn(182, SerializeWriter, "write", "(I)V");
         var2.visitVarInsn(25, 0);
         var2.visitVarInsn(25, 1);
         if (var4.beanInfo.typeKey != null) {
            var2.visitLdcInsn(var4.beanInfo.typeKey);
         } else {
            var2.visitInsn(1);
         }

         var2.visitVarInsn(25, 2);
         String var47 = JavaBeanSerializer;
         StringBuilder var44 = new StringBuilder();
         var44.append("(L");
         var44.append(JSONSerializer);
         var44.append(";Ljava/lang/String;Ljava/lang/Object;)V");
         var2.visitMethodInsn(182, var47, "writeClassName", var44.toString());
         var2.visitVarInsn(16, 44);
         var2.visitJumpInsn(167, var35);
         var2.visitLabel(var25);
         var2.visitVarInsn(16, 123);
         var2.visitLabel(var35);
      }

      var2.visitVarInsn(54, var4.var("seperator"));
      if (!var4.writeDirect) {
         this._before(var2, var4);
      }

      if (!var4.writeDirect) {
         var2.visitVarInsn(25, var4.var("out"));
         var2.visitMethodInsn(182, SerializeWriter, "isNotWriteDefaultValue", "()Z");
         var2.visitVarInsn(54, var4.var("notWriteDefaultValue"));
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 0);
         var23 = JSONSerializer;
         StringBuilder var45 = new StringBuilder();
         var45.append("(");
         String var36 = SerializeFilterable_desc;
         var45.append(var36);
         var45.append(")Z");
         var2.visitMethodInsn(182, var23, "checkValue", var45.toString());
         var2.visitVarInsn(54, var4.var("checkValue"));
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, 0);
         var45 = new StringBuilder();
         var45.append("(");
         var45.append(var36);
         var45.append(")Z");
         var2.visitMethodInsn(182, var23, "hasNameFilters", var45.toString());
         var2.visitVarInsn(54, var4.var("hasNameFilters"));
      }

      for (int var21 = 0; var21 < var7; var21++) {
         FieldInfo var28 = var3[var21];
         Class var37 = var28.fieldClass;
         var2.visitLdcInsn(var28.name);
         var2.visitVarInsn(58, ASMSerializerFactory.Context.fieldName);
         if (var37 == byte.class || var37 == short.class || var37 == int.class) {
            this._int(var1, var2, var28, var4, var4.var(var37.getName()), 'I');
         } else if (var37 == long.class) {
            this._long(var1, var2, var28, var4);
         } else if (var37 == float.class) {
            this._float(var1, var2, var28, var4);
         } else if (var37 == double.class) {
            this._double(var1, var2, var28, var4);
         } else if (var37 == boolean.class) {
            this._int(var1, var2, var28, var4, var4.var("boolean"), 'Z');
         } else if (var37 == char.class) {
            this._int(var1, var2, var28, var4, var4.var("char"), 'C');
         } else if (var37 == String.class) {
            this._string(var1, var2, var28, var4);
         } else if (var37 == BigDecimal.class) {
            this._decimal(var1, var2, var28, var4);
         } else if (List.class.isAssignableFrom(var37)) {
            this._list(var1, var2, var28, var4);
         } else if (var37.isEnum()) {
            this._enum(var1, var2, var28, var4);
         } else {
            this._object(var1, var2, var28, var4);
         }
      }

      if (!var4.writeDirect) {
         this._after(var2, var4);
      }

      Label var17 = new Label();
      Label var15 = new Label();
      var2.visitVarInsn(21, var4.var("seperator"));
      var2.visitIntInsn(16, 123);
      var2.visitJumpInsn(160, var17);
      var2.visitVarInsn(25, var4.var(var10));
      var2.visitVarInsn(16, 123);
      String var29 = SerializeWriter;
      var2.visitMethodInsn(182, var29, "write", "(I)V");
      var2.visitLabel(var17);
      var2.visitVarInsn(25, var4.var(var10));
      var2.visitVarInsn(16, 125);
      var2.visitMethodInsn(182, var29, "write", "(I)V");
      var2.visitLabel(var15);
      var2.visitLabel(var11);
      if (!var4.nonContext) {
         var2.visitVarInsn(25, 1);
         var2.visitVarInsn(25, var4.var("parent"));
         String var16 = JSONSerializer;
         StringBuilder var18 = new StringBuilder();
         var18.append("(");
         var18.append(SerialContext_desc);
         var18.append(")V");
         var2.visitMethodInsn(182, var16, "setContext", var18.toString());
      }
   }

   public JavaBeanSerializer createJavaBeanSerializer(SerializeBeanInfo var1) throws Exception {
      Class var14 = var1.beanType;
      if (var14.isPrimitive()) {
         StringBuilder var22 = new StringBuilder();
         var22.append("unsupportd class ");
         var22.append(var14.getName());
         throw new JSONException(var22.toString());
      } else {
         JSONType var13 = TypeUtils.getAnnotation(var14, JSONType.class);

         for (FieldInfo var8 : var1.fields) {
            if (var8.field == null && var8.method != null && var8.method.getDeclaringClass().isInterface()) {
               return new JavaBeanSerializer(var1);
            }
         }

         FieldInfo[] var15 = var1.sortedFields;
         boolean var23;
         if (var1.sortedFields == var1.fields) {
            var23 = true;
         } else {
            var23 = false;
         }

         if (var15.length > 256) {
            return new JavaBeanSerializer(var1);
         } else {
            int var4 = var15.length;

            for (int var25 = 0; var25 < var4; var25++) {
               if (!ASMUtils.checkName(var15[var25].getMember().getName())) {
                  return new JavaBeanSerializer(var1);
               }
            }

            StringBuilder var34 = new StringBuilder();
            var34.append("ASMSerializer_");
            var34.append(this.seed.incrementAndGet());
            var34.append("_");
            var34.append(var14.getSimpleName());
            String var35 = var34.toString();
            Package var9 = ASMSerializerFactory.class.getPackage();
            String var43;
            if (var9 != null) {
               String var10 = var9.getName();
               StringBuilder var42 = new StringBuilder();
               var42.append(var10.replace('.', '/'));
               var42.append("/");
               var42.append(var35);
               var43 = var42.toString();
               StringBuilder var11 = new StringBuilder();
               var11.append(var10);
               var11.append(".");
               var11.append(var35);
               var35 = var11.toString();
            } else {
               var43 = var35;
            }

            ClassWriter var45 = new ClassWriter();
            var45.visit(49, 33, var43, JavaBeanSerializer, new String[]{ObjectSerializer});

            for (FieldInfo var46 : var15) {
               if (!var46.fieldClass.isPrimitive() && var46.fieldClass != String.class) {
                  StringBuilder var16 = new StringBuilder();
                  var16.append(var46.name);
                  var16.append("_asm_fieldType");
                  new FieldWriter(var45, 1, var16.toString(), "Ljava/lang/reflect/Type;").visitEnd();
                  if (List.class.isAssignableFrom(var46.fieldClass)) {
                     var16 = new StringBuilder();
                     var16.append(var46.name);
                     var16.append("_asm_list_item_ser_");
                     new FieldWriter(var45, 1, var16.toString(), ObjectSerializer_desc).visitEnd();
                  }

                  var16 = new StringBuilder();
                  var16.append(var46.name);
                  var16.append("_asm_ser_");
                  new FieldWriter(var45, 1, var16.toString(), ObjectSerializer_desc).visitEnd();
               }
            }

            StringBuilder var47 = new StringBuilder();
            var47.append("(");
            var47.append(ASMUtils.desc(SerializeBeanInfo.class));
            var47.append(")V");
            MethodWriter var48 = new MethodWriter(var45, 1, "<init>", var47.toString(), null, null);
            var48.visitVarInsn(25, 0);
            var48.visitVarInsn(25, 1);
            String var56 = JavaBeanSerializer;
            StringBuilder var17 = new StringBuilder();
            var17.append("(");
            var17.append(ASMUtils.desc(SerializeBeanInfo.class));
            var17.append(")V");
            var48.visitMethodInsn(183, var56, "<init>", var17.toString());

            for (int var27 = 0; var27 < var15.length; var27++) {
               FieldInfo var62 = var15[var27];
               if (!var62.fieldClass.isPrimitive() && var62.fieldClass != String.class) {
                  var48.visitVarInsn(25, 0);
                  if (var62.method != null) {
                     var48.visitLdcInsn(Type.getType(ASMUtils.desc(var62.declaringClass)));
                     var48.visitLdcInsn(var62.method.getName());
                     var48.visitMethodInsn(184, ASMUtils.type(ASMUtils.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                  } else {
                     var48.visitVarInsn(25, 0);
                     var48.visitLdcInsn(var27);
                     var48.visitMethodInsn(183, JavaBeanSerializer, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                  }

                  StringBuilder var57 = new StringBuilder();
                  var57.append(var62.name);
                  var57.append("_asm_fieldType");
                  var48.visitFieldInsn(181, var43, var57.toString(), "Ljava/lang/reflect/Type;");
               }
            }

            boolean var5;
            label139: {
               var48.visitInsn(177);
               var48.visitMaxs(4, 4);
               var48.visitEnd();
               if (var13 != null) {
                  SerializerFeature[] var49 = var13.serialzeFeatures();
                  var4 = var49.length;

                  for (int var28 = 0; var28 < var4; var28++) {
                     if (var49[var28] == SerializerFeature.DisableCircularReferenceDetect) {
                        var5 = true;
                        break label139;
                     }
                  }
               }

               var5 = false;
            }

            int var29 = 0;

            for (var50 = var43; var29 < 3; var29++) {
               boolean var6;
               boolean var7;
               String var36;
               if (var29 == 0) {
                  var36 = "write";
                  var7 = var5;
                  var6 = true;
               } else if (var29 == 1) {
                  var36 = "writeNormal";
                  var7 = var5;
                  var6 = false;
               } else {
                  var36 = "writeDirectNonContext";
                  var6 = true;
                  var7 = true;
               }

               ASMSerializerFactory.Context var58 = new ASMSerializerFactory.Context(var15, var1, var50, var6, var7);
               StringBuilder var18 = new StringBuilder();
               var18.append("(L");
               String var63 = JSONSerializer;
               var18.append(var63);
               var18.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
               MethodWriter var37 = new MethodWriter(var45, 1, var36, var18.toString(), null, new String[]{"java/io/IOException"});
               Label var65 = new Label();
               var37.visitVarInsn(25, 2);
               var37.visitJumpInsn(199, var65);
               var37.visitVarInsn(25, 1);
               var37.visitMethodInsn(182, var63, "writeNull", "()V");
               var37.visitInsn(177);
               var37.visitLabel(var65);
               var37.visitVarInsn(25, 1);
               var37.visitFieldInsn(180, var63, "out", SerializeWriter_desc);
               var37.visitVarInsn(58, var58.var("out"));
               if (!var23 && !var58.writeDirect && (var13 == null || var13.alphabetic())) {
                  Label var19 = new Label();
                  var37.visitVarInsn(25, var58.var("out"));
                  var37.visitMethodInsn(182, SerializeWriter, "isSortField", "()Z");
                  var37.visitJumpInsn(154, var19);
                  var37.visitVarInsn(25, 0);
                  var37.visitVarInsn(25, 1);
                  var37.visitVarInsn(25, 2);
                  var37.visitVarInsn(25, 3);
                  var37.visitVarInsn(25, 4);
                  var37.visitVarInsn(21, 5);
                  var18 = new StringBuilder();
                  var18.append("(L");
                  var18.append(var63);
                  var18.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                  var37.visitMethodInsn(182, var50, "writeUnsorted", var18.toString());
                  var37.visitInsn(177);
                  var37.visitLabel(var19);
               }

               if (var58.writeDirect && !var7) {
                  Label var67 = new Label();
                  Label var68 = new Label();
                  var37.visitVarInsn(25, 0);
                  var37.visitVarInsn(25, 1);
                  String var21 = JavaBeanSerializer;
                  StringBuilder var20 = new StringBuilder();
                  var20.append("(L");
                  var20.append(var63);
                  var20.append(";)Z");
                  var37.visitMethodInsn(182, var21, "writeDirect", var20.toString());
                  var37.visitJumpInsn(154, var68);
                  var37.visitVarInsn(25, 0);
                  var37.visitVarInsn(25, 1);
                  var37.visitVarInsn(25, 2);
                  var37.visitVarInsn(25, 3);
                  var37.visitVarInsn(25, 4);
                  var37.visitVarInsn(21, 5);
                  var20 = new StringBuilder();
                  var20.append("(L");
                  var20.append(var63);
                  var20.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                  var37.visitMethodInsn(182, var50, "writeNormal", var20.toString());
                  var37.visitInsn(177);
                  var37.visitLabel(var68);
                  var37.visitVarInsn(25, var58.var("out"));
                  var37.visitLdcInsn(SerializerFeature.DisableCircularReferenceDetect.mask);
                  var37.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
                  var37.visitJumpInsn(153, var67);
                  var37.visitVarInsn(25, 0);
                  var37.visitVarInsn(25, 1);
                  var37.visitVarInsn(25, 2);
                  var37.visitVarInsn(25, 3);
                  var37.visitVarInsn(25, 4);
                  var37.visitVarInsn(21, 5);
                  StringBuilder var69 = new StringBuilder();
                  var69.append("(L");
                  var69.append(var63);
                  var69.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                  var37.visitMethodInsn(182, var50, "writeDirectNonContext", var69.toString());
                  var37.visitInsn(177);
                  var37.visitLabel(var67);
               }

               var37.visitVarInsn(25, 2);
               var37.visitTypeInsn(192, ASMUtils.type(var14));
               var37.visitVarInsn(58, var58.var("entity"));
               this.generateWriteMethod(var14, var37, var15, var58);
               var37.visitInsn(177);
               var37.visitMaxs(7, var58.variantIndex + 2);
               var37.visitEnd();
            }

            if (!var23) {
               ASMSerializerFactory.Context var38 = new ASMSerializerFactory.Context(var15, var1, var50, false, var5);
               StringBuilder var59 = new StringBuilder();
               var59.append("(L");
               String var52 = JSONSerializer;
               var59.append(var52);
               var59.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
               MethodWriter var60 = new MethodWriter(var45, 1, "writeUnsorted", var59.toString(), null, new String[]{"java/io/IOException"});
               var60.visitVarInsn(25, 1);
               var60.visitFieldInsn(180, var52, "out", SerializeWriter_desc);
               var60.visitVarInsn(58, var38.var("out"));
               var60.visitVarInsn(25, 2);
               var60.visitTypeInsn(192, ASMUtils.type(var14));
               var60.visitVarInsn(58, var38.var("entity"));
               Object var12;
               this.generateWriteMethod(var14, var60, (FieldInfo[])var12, var38);
               var60.visitInsn(177);
               var60.visitMaxs(7, var38.variantIndex + 2);
               var60.visitEnd();
            }

            String var51 = "entity";

            for (int var24 = 0; var24 < 3; var24++) {
               boolean var32;
               boolean var33;
               String var39;
               if (var24 == 0) {
                  var39 = "writeAsArray";
                  var33 = var5;
                  var32 = true;
               } else if (var24 == 1) {
                  var39 = "writeAsArrayNormal";
                  var33 = var5;
                  var32 = false;
               } else {
                  var39 = "writeAsArrayNonContext";
                  var32 = true;
                  var33 = true;
               }

               ASMSerializerFactory.Context var53 = new ASMSerializerFactory.Context(var15, var1, var50, var32, var33);
               var17 = new StringBuilder();
               var17.append("(L");
               var56 = JSONSerializer;
               var17.append(var56);
               var17.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
               MethodWriter var40 = new MethodWriter(var45, 1, var39, var17.toString(), null, new String[]{"java/io/IOException"});
               var40.visitVarInsn(25, 1);
               var40.visitFieldInsn(180, var56, "out", SerializeWriter_desc);
               var40.visitVarInsn(58, var53.var("out"));
               var40.visitVarInsn(25, 2);
               var40.visitTypeInsn(192, ASMUtils.type(var14));
               var40.visitVarInsn(58, var53.var(var51));
               this.generateWriteAsArray(var14, var40, var15, var53);
               var40.visitInsn(177);
               var40.visitMaxs(7, var53.variantIndex + 2);
               var40.visitEnd();
            }

            byte[] var41 = var45.toByteArray();
            return (JavaBeanSerializer)this.classLoader
               .defineClassPublic(var35, var41, 0, var41.length)
               .getConstructor(SerializeBeanInfo.class)
               .newInstance(var1);
         }
      }
   }

   static class Context {
      static final int features = 5;
      static int fieldName;
      static final int obj = 2;
      static int original;
      static final int paramFieldName = 3;
      static final int paramFieldType = 4;
      static int processValue;
      static final int serializer = 1;
      private final SerializeBeanInfo beanInfo;
      private final String className;
      private final FieldInfo[] getters;
      private final boolean nonContext;
      private int variantIndex;
      private Map<String, Integer> variants = new HashMap<>();
      private final boolean writeDirect;

      public Context(FieldInfo[] var1, SerializeBeanInfo var2, String var3, boolean var4, boolean var5) {
         this.variantIndex = 9;
         this.getters = var1;
         this.className = var3;
         this.beanInfo = var2;
         this.writeDirect = var4;
         if (!var5 && !var2.beanType.isEnum()) {
            var4 = false;
         } else {
            var4 = true;
         }

         this.nonContext = var4;
      }

      public int getFieldOrinal(String var1) {
         int var3 = this.getters.length;
         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               var2 = -1;
               break;
            }

            if (this.getters[var2].name.equals(var1)) {
               break;
            }

            var2++;
         }

         return var2;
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
   }
}
