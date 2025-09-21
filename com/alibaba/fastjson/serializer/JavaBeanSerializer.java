package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
   protected final SerializeBeanInfo beanInfo;
   protected final FieldSerializer[] getters;
   private transient volatile long[] hashArray;
   private transient volatile short[] hashArrayMapping;
   protected final FieldSerializer[] sortedGetters;

   public JavaBeanSerializer(SerializeBeanInfo var1) {
      this.beanInfo = var1;
      this.sortedGetters = new FieldSerializer[var1.sortedFields.length];
      int var2 = 0;

      while (true) {
         FieldSerializer[] var4 = this.sortedGetters;
         if (var2 >= var4.length) {
            if (var1.fields == var1.sortedFields) {
               this.getters = this.sortedGetters;
            } else {
               this.getters = new FieldSerializer[var1.fields.length];
               var2 = 0;

               while (true) {
                  if (var2 >= this.getters.length) {
                     var8 = false;
                     break;
                  }

                  FieldSerializer var10 = this.getFieldSerializer(var1.fields[var2].name);
                  if (var10 == null) {
                     var8 = true;
                     break;
                  }

                  this.getters[var2] = var10;
                  var2++;
               }

               if (var8) {
                  var4 = this.sortedGetters;
                  System.arraycopy(var4, 0, this.getters, 0, var4.length);
               }
            }

            if (var1.jsonType != null) {
               for (Class var12 : var1.jsonType.serialzeFilters()) {
                  try {
                     this.addFilter((SerializeFilter)var12.getConstructor().newInstance());
                  } catch (Exception var5) {
                  }
               }
            }

            return;
         }

         var4[var2] = new FieldSerializer(var1.beanType, var1.sortedFields[var2]);
         var2++;
      }
   }

   public JavaBeanSerializer(Class<?> var1) {
      this(var1, (Map<String, String>)null);
   }

   public JavaBeanSerializer(Class<?> var1, Map<String, String> var2) {
      this(TypeUtils.buildBeanInfo(var1, var2, null));
   }

   public JavaBeanSerializer(Class<?> var1, String... var2) {
      this(var1, createAliasMap(var2));
   }

   static Map<String, String> createAliasMap(String... var0) {
      HashMap var3 = new HashMap();

      for (String var4 : var0) {
         var3.put(var4, var4);
      }

      return var3;
   }

   protected boolean applyLabel(JSONSerializer var1, String var2) {
      if (var1.labelFilters != null) {
         Iterator var3 = var1.labelFilters.iterator();

         while (var3.hasNext()) {
            if (!((LabelFilter)var3.next()).apply(var2)) {
               return false;
            }
         }
      }

      if (this.labelFilters != null) {
         Iterator var4 = this.labelFilters.iterator();

         while (var4.hasNext()) {
            if (!((LabelFilter)var4.next()).apply(var2)) {
               return false;
            }
         }
      }

      return true;
   }

   protected BeanContext getBeanContext(int var1) {
      return this.sortedGetters[var1].fieldContext;
   }

   public Set<String> getFieldNames(Object var1) throws Exception {
      HashSet var4 = new HashSet();

      for (FieldSerializer var5 : this.sortedGetters) {
         if (var5.getPropertyValueDirect(var1) != null) {
            var4.add(var5.fieldInfo.name);
         }
      }

      return var4;
   }

   public FieldSerializer getFieldSerializer(long var1) {
      PropertyNamingStrategy[] var7;
      if (this.hashArray == null) {
         var7 = PropertyNamingStrategy.values();
         long[] var8 = new long[this.sortedGetters.length * var7.length];
         int var4 = 0;
         int var3 = 0;

         while (true) {
            FieldSerializer[] var9 = this.sortedGetters;
            if (var4 >= var9.length) {
               Arrays.sort(var8, 0, var3);
               this.hashArray = new long[var3];
               System.arraycopy(var8, 0, this.hashArray, 0, var3);
               break;
            }

            String var18 = var9[var4].fieldInfo.name;
            var8[var3] = TypeUtils.fnv1a_64(var18);
            var3++;

            for (int var5 = 0; var5 < var7.length; var5++) {
               String var10 = var7[var5].translate(var18);
               if (!var18.equals(var10)) {
                  var8[var3] = TypeUtils.fnv1a_64(var10);
                  var3++;
               }
            }

            var4++;
         }
      } else {
         var7 = null;
      }

      int var15 = Arrays.binarySearch(this.hashArray, var1);
      if (var15 < 0) {
         return null;
      } else {
         if (this.hashArrayMapping == null) {
            PropertyNamingStrategy[] var17 = var7;
            if (var7 == null) {
               var17 = PropertyNamingStrategy.values();
            }

            short[] var16 = new short[this.hashArray.length];
            Arrays.fill(var16, (short)-1);
            int var11 = 0;

            while (true) {
               FieldSerializer[] var19 = this.sortedGetters;
               if (var11 >= var19.length) {
                  this.hashArrayMapping = var16;
                  break;
               }

               String var20 = var19[var11].fieldInfo.name;
               int var13 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(var20));
               if (var13 >= 0) {
                  var16[var13] = (short)var11;
               }

               for (int var14 = 0; var14 < var17.length; var14++) {
                  String var21 = var17[var14].translate(var20);
                  if (!var20.equals(var21)) {
                     int var6 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(var21));
                     if (var6 >= 0) {
                        var16[var6] = (short)var11;
                     }
                  }
               }

               var11++;
            }
         }

         short var12 = this.hashArrayMapping[var15];
         return var12 != -1 ? this.sortedGetters[var12] : null;
      }
   }

   public FieldSerializer getFieldSerializer(String var1) {
      if (var1 == null) {
         return null;
      } else {
         int var3 = 0;
         int var2 = this.sortedGetters.length - 1;

         while (var3 <= var2) {
            int var5 = var3 + var2 >>> 1;
            int var4 = this.sortedGetters[var5].fieldInfo.name.compareTo(var1);
            if (var4 < 0) {
               var3 = var5 + 1;
            } else {
               if (var4 <= 0) {
                  return this.sortedGetters[var5];
               }

               var2 = var5 - 1;
            }
         }

         return null;
      }
   }

   protected Type getFieldType(int var1) {
      return this.sortedGetters[var1].fieldInfo.fieldType;
   }

   public Object getFieldValue(Object var1, String var2) {
      FieldSerializer var3 = this.getFieldSerializer(var2);
      if (var3 != null) {
         try {
            return var3.getPropertyValue(var1);
         } catch (InvocationTargetException var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("getFieldValue error.");
            var8.append(var2);
            throw new JSONException(var8.toString(), var4);
         } catch (IllegalAccessException var5) {
            StringBuilder var7 = new StringBuilder();
            var7.append("getFieldValue error.");
            var7.append(var2);
            throw new JSONException(var7.toString(), var5);
         }
      } else {
         var1 = new StringBuilder();
         var1.append("field not found. ");
         var1.append(var2);
         throw new JSONException(var1.toString());
      }
   }

   public Object getFieldValue(Object var1, String var2, long var3, boolean var5) {
      FieldSerializer var6 = this.getFieldSerializer(var3);
      if (var6 == null) {
         if (!var5) {
            return null;
         } else {
            var1 = new StringBuilder();
            var1.append("field not found. ");
            var1.append(var2);
            throw new JSONException(var1.toString());
         }
      } else {
         try {
            return var6.getPropertyValue(var1);
         } catch (InvocationTargetException var7) {
            StringBuilder var11 = new StringBuilder();
            var11.append("getFieldValue error.");
            var11.append(var2);
            throw new JSONException(var11.toString(), var7);
         } catch (IllegalAccessException var8) {
            var1 = new StringBuilder();
            var1.append("getFieldValue error.");
            var1.append(var2);
            throw new JSONException(var1.toString(), var8);
         }
      }
   }

   public List<Object> getFieldValues(Object var1) throws Exception {
      ArrayList var5 = new ArrayList(this.sortedGetters.length);
      FieldSerializer[] var4 = this.sortedGetters;
      int var3 = var4.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var5.add(var4[var2].getPropertyValue(var1));
      }

      return var5;
   }

   public Map<String, Object> getFieldValuesMap(Object var1) throws Exception {
      LinkedHashMap var5 = new LinkedHashMap(this.sortedGetters.length);

      for (FieldSerializer var7 : this.sortedGetters) {
         boolean var4 = SerializerFeature.isEnabled(var7.features, SerializerFeature.SkipTransientField);
         FieldInfo var8 = var7.fieldInfo;
         if (!var4 || var8 == null || !var8.fieldTransient) {
            if (var7.fieldInfo.unwrapped) {
               var8 = (FieldInfo)JSON.toJSON(var7.getPropertyValue(var1));
               if (var8 instanceof Map) {
                  var5.putAll((Map)var8);
               } else {
                  var5.put(var7.fieldInfo.name, var7.getPropertyValue(var1));
               }
            } else {
               var5.put(var7.fieldInfo.name, var7.getPropertyValue(var1));
            }
         }
      }

      return var5;
   }

   public JSONType getJSONType() {
      return this.beanInfo.jsonType;
   }

   public List<Object> getObjectFieldValues(Object var1) throws Exception {
      ArrayList var5 = new ArrayList(this.sortedGetters.length);

      for (FieldSerializer var4 : this.sortedGetters) {
         Class var6 = var4.fieldInfo.fieldClass;
         if (!var6.isPrimitive() && !var6.getName().startsWith("java.lang.")) {
            var5.add(var4.getPropertyValue(var1));
         }
      }

      return var5;
   }

   public int getSize(Object var1) throws Exception {
      FieldSerializer[] var6 = this.sortedGetters;
      int var5 = var6.length;
      int var2 = 0;
      int var3 = 0;

      while (var2 < var5) {
         int var4 = var3;
         if (var6[var2].getPropertyValueDirect(var1) != null) {
            var4 = var3 + 1;
         }

         var2++;
         var3 = var4;
      }

      return var3;
   }

   public Class<?> getType() {
      return this.beanInfo.beanType;
   }

   protected boolean isWriteAsArray(JSONSerializer var1) {
      return this.isWriteAsArray(var1, 0);
   }

   protected boolean isWriteAsArray(JSONSerializer var1, int var2) {
      int var3 = SerializerFeature.BeanToArray.mask;
      boolean var4;
      if ((this.beanInfo.features & var3) == 0 && !var1.out.beanToArray && (var2 & var3) == 0) {
         var4 = false;
      } else {
         var4 = true;
      }

      return var4;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5, false);
   }

   protected void write(JSONSerializer param1, Object param2, Object param3, Type param4, int param5, boolean param6) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 004: astore 30
      // 006: aload 2
      // 007: ifnonnull 010
      // 00a: aload 30
      // 00c: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeNull ()V
      // 00f: return
      // 010: aload 0
      // 011: aload 1
      // 012: aload 2
      // 013: iload 5
      // 015: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.writeReference (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;I)Z
      // 018: ifeq 01c
      // 01b: return
      // 01c: aload 30
      // 01e: getfield com/alibaba/fastjson/serializer/SerializeWriter.sortField Z
      // 021: ifeq 02d
      // 024: aload 0
      // 025: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.sortedGetters [Lcom/alibaba/fastjson/serializer/FieldSerializer;
      // 028: astore 21
      // 02a: goto 033
      // 02d: aload 0
      // 02e: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.getters [Lcom/alibaba/fastjson/serializer/FieldSerializer;
      // 031: astore 21
      // 033: aload 21
      // 035: astore 27
      // 037: aload 1
      // 038: getfield com/alibaba/fastjson/serializer/JSONSerializer.context Lcom/alibaba/fastjson/serializer/SerialContext;
      // 03b: astore 21
      // 03d: aload 0
      // 03e: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 041: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.beanType Ljava/lang/Class;
      // 044: invokevirtual java/lang/Class.isEnum ()Z
      // 047: ifne 05b
      // 04a: aload 1
      // 04b: aload 21
      // 04d: aload 2
      // 04e: aload 3
      // 04f: aload 0
      // 050: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 053: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.features I
      // 056: iload 5
      // 058: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.setContext (Lcom/alibaba/fastjson/serializer/SerialContext;Ljava/lang/Object;Ljava/lang/Object;II)V
      // 05b: aload 0
      // 05c: aload 1
      // 05d: iload 5
      // 05f: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.isWriteAsArray (Lcom/alibaba/fastjson/serializer/JSONSerializer;I)Z
      // 062: istore 15
      // 064: iload 15
      // 066: ifeq 070
      // 069: bipush 91
      // 06b: istore 8
      // 06d: goto 074
      // 070: bipush 123
      // 072: istore 8
      // 074: iload 15
      // 076: ifeq 080
      // 079: bipush 93
      // 07b: istore 7
      // 07d: goto 084
      // 080: bipush 125
      // 082: istore 7
      // 084: aconst_null
      // 085: astore 29
      // 087: iload 6
      // 089: ifne 0a8
      // 08c: aload 21
      // 08e: astore 23
      // 090: aload 30
      // 092: iload 8
      // 094: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.append (C)Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 097: pop
      // 098: goto 0a8
      // 09b: astore 2
      // 09c: aload 23
      // 09e: astore 4
      // 0a0: goto bbe
      // 0a3: astore 4
      // 0a5: goto a77
      // 0a8: aload 21
      // 0aa: astore 23
      // 0ac: aload 27
      // 0ae: arraylength
      // 0af: istore 9
      // 0b1: iload 9
      // 0b3: ifle 0d5
      // 0b6: aload 21
      // 0b8: astore 23
      // 0ba: aload 30
      // 0bc: getstatic com/alibaba/fastjson/serializer/SerializerFeature.PrettyFormat Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 0bf: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 0c2: ifeq 0d5
      // 0c5: aload 21
      // 0c7: astore 23
      // 0c9: aload 1
      // 0ca: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.incrementIndent ()V
      // 0cd: aload 21
      // 0cf: astore 23
      // 0d1: aload 1
      // 0d2: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.println ()V
      // 0d5: aload 21
      // 0d7: astore 23
      // 0d9: aload 0
      // 0da: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 0dd: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.features I
      // 0e0: istore 9
      // 0e2: aload 21
      // 0e4: astore 23
      // 0e6: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteClassName Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 0e9: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 0ec: istore 10
      // 0ee: iload 9
      // 0f0: iload 10
      // 0f2: iand
      // 0f3: ifne 118
      // 0f6: aload 21
      // 0f8: astore 23
      // 0fa: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteClassName Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 0fd: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 100: iload 5
      // 102: iand
      // 103: ifne 118
      // 106: aload 21
      // 108: astore 23
      // 10a: aload 1
      // 10b: aload 4
      // 10d: aload 2
      // 10e: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.isWriteClassName (Ljava/lang/reflect/Type;Ljava/lang/Object;)Z
      // 111: istore 16
      // 113: iload 16
      // 115: ifeq 165
      // 118: aload 21
      // 11a: astore 23
      // 11c: aload 2
      // 11d: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 120: astore 24
      // 122: aload 24
      // 124: aload 4
      // 126: if_acmpeq 143
      // 129: aload 21
      // 12b: astore 23
      // 12d: aload 4
      // 12f: instanceof java/lang/reflect/WildcardType
      // 132: ifeq 143
      // 135: aload 21
      // 137: astore 23
      // 139: aload 4
      // 13b: invokestatic com/alibaba/fastjson/util/TypeUtils.getClass (Ljava/lang/reflect/Type;)Ljava/lang/Class;
      // 13e: astore 22
      // 140: goto 147
      // 143: aload 4
      // 145: astore 22
      // 147: aload 24
      // 149: aload 22
      // 14b: if_acmpeq 165
      // 14e: aload 21
      // 150: astore 23
      // 152: aload 0
      // 153: aload 1
      // 154: aload 0
      // 155: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 158: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.typeKey Ljava/lang/String;
      // 15b: aload 2
      // 15c: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.writeClassName (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/String;Ljava/lang/Object;)V
      // 15f: bipush 1
      // 160: istore 9
      // 162: goto 168
      // 165: bipush 0
      // 166: istore 9
      // 168: iload 9
      // 16a: ifeq 174
      // 16d: bipush 44
      // 16f: istore 8
      // 171: goto 177
      // 174: bipush 0
      // 175: istore 8
      // 177: aload 21
      // 179: astore 23
      // 17b: aload 30
      // 17d: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteClassName Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 180: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 183: istore 17
      // 185: aload 21
      // 187: astore 23
      // 189: aload 0
      // 18a: aload 1
      // 18b: aload 2
      // 18c: iload 8
      // 18e: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.writeBefore (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;C)C
      // 191: bipush 44
      // 193: if_icmpne 19c
      // 196: bipush 1
      // 197: istore 9
      // 199: goto 19f
      // 19c: bipush 0
      // 19d: istore 9
      // 19f: aload 21
      // 1a1: astore 23
      // 1a3: aload 30
      // 1a5: getstatic com/alibaba/fastjson/serializer/SerializerFeature.SkipTransientField Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 1a8: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 1ab: istore 18
      // 1ad: aload 21
      // 1af: astore 23
      // 1b1: aload 30
      // 1b3: getstatic com/alibaba/fastjson/serializer/SerializerFeature.IgnoreNonFieldGetter Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 1b6: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 1b9: istore 16
      // 1bb: aconst_null
      // 1bc: astore 22
      // 1be: bipush 0
      // 1bf: istore 10
      // 1c1: aload 21
      // 1c3: astore 23
      // 1c5: aload 27
      // 1c7: arraylength
      // 1c8: istore 11
      // 1ca: iload 10
      // 1cc: iload 11
      // 1ce: if_icmpge 9be
      // 1d1: aload 27
      // 1d3: iload 10
      // 1d5: aaload
      // 1d6: astore 24
      // 1d8: aload 21
      // 1da: astore 23
      // 1dc: aload 24
      // 1de: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 1e1: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 1e4: astore 26
      // 1e6: aload 21
      // 1e8: astore 23
      // 1ea: aload 24
      // 1ec: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 1ef: astore 31
      // 1f1: aload 21
      // 1f3: astore 23
      // 1f5: aload 31
      // 1f7: getfield com/alibaba/fastjson/util/FieldInfo.name Ljava/lang/String;
      // 1fa: astore 33
      // 1fc: aload 21
      // 1fe: astore 23
      // 200: aload 31
      // 202: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 205: astore 32
      // 207: aload 21
      // 209: astore 23
      // 20b: aload 30
      // 20d: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 210: istore 11
      // 212: aload 21
      // 214: astore 23
      // 216: aload 22
      // 218: astore 25
      // 21a: iload 11
      // 21c: aload 31
      // 21e: getfield com/alibaba/fastjson/util/FieldInfo.serialzeFeatures I
      // 221: getstatic com/alibaba/fastjson/serializer/SerializerFeature.UseSingleQuotes Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 224: invokestatic com/alibaba/fastjson/serializer/SerializerFeature.isEnabled (IILcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 227: istore 19
      // 229: aload 21
      // 22b: astore 23
      // 22d: aload 22
      // 22f: astore 25
      // 231: aload 30
      // 233: getfield com/alibaba/fastjson/serializer/SerializeWriter.quoteFieldNames Z
      // 236: istore 20
      // 238: iload 20
      // 23a: ifeq 248
      // 23d: iload 19
      // 23f: ifne 248
      // 242: bipush 1
      // 243: istore 11
      // 245: goto 24b
      // 248: bipush 0
      // 249: istore 11
      // 24b: iload 18
      // 24d: ifeq 277
      // 250: aload 21
      // 252: astore 23
      // 254: aload 22
      // 256: astore 25
      // 258: aload 31
      // 25a: getfield com/alibaba/fastjson/util/FieldInfo.fieldTransient Z
      // 25d: istore 20
      // 25f: iload 20
      // 261: ifeq 277
      // 264: aload 22
      // 266: astore 23
      // 268: goto 285
      // 26b: astore 22
      // 26d: aload 2
      // 26e: astore 4
      // 270: aload 25
      // 272: astore 4
      // 274: goto a57
      // 277: iload 16
      // 279: ifeq 288
      // 27c: aload 26
      // 27e: ifnonnull 288
      // 281: aload 22
      // 283: astore 23
      // 285: goto 99b
      // 288: aload 21
      // 28a: astore 23
      // 28c: aload 22
      // 28e: astore 25
      // 290: aload 0
      // 291: aload 1
      // 292: aload 2
      // 293: aload 33
      // 295: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.applyName (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;)Z
      // 298: istore 20
      // 29a: iload 20
      // 29c: ifeq 2c1
      // 29f: aload 21
      // 2a1: astore 23
      // 2a3: aload 22
      // 2a5: astore 25
      // 2a7: aload 0
      // 2a8: aload 1
      // 2a9: aload 31
      // 2ab: getfield com/alibaba/fastjson/util/FieldInfo.label Ljava/lang/String;
      // 2ae: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.applyLabel (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/String;)Z
      // 2b1: istore 20
      // 2b3: iload 20
      // 2b5: ifne 2bb
      // 2b8: goto 2c1
      // 2bb: bipush 0
      // 2bc: istore 12
      // 2be: goto 2cd
      // 2c1: aload 22
      // 2c3: astore 23
      // 2c5: iload 15
      // 2c7: ifeq 285
      // 2ca: bipush 1
      // 2cb: istore 12
      // 2cd: aload 21
      // 2cf: astore 23
      // 2d1: aload 22
      // 2d3: astore 25
      // 2d5: aload 33
      // 2d7: aload 0
      // 2d8: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 2db: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.typeKey Ljava/lang/String;
      // 2de: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2e1: istore 20
      // 2e3: iload 20
      // 2e5: ifeq 305
      // 2e8: aload 21
      // 2ea: astore 23
      // 2ec: aload 22
      // 2ee: astore 25
      // 2f0: aload 1
      // 2f1: aload 4
      // 2f3: aload 2
      // 2f4: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.isWriteClassName (Ljava/lang/reflect/Type;Ljava/lang/Object;)Z
      // 2f7: istore 20
      // 2f9: iload 20
      // 2fb: ifeq 305
      // 2fe: aload 22
      // 300: astore 23
      // 302: goto 285
      // 305: iload 12
      // 307: ifeq 310
      // 30a: aconst_null
      // 30b: astore 26
      // 30d: goto 33f
      // 310: aload 21
      // 312: astore 23
      // 314: aload 22
      // 316: astore 25
      // 318: aload 24
      // 31a: aload 2
      // 31b: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.getPropertyValueDirect (Ljava/lang/Object;)Ljava/lang/Object;
      // 31e: astore 26
      // 320: goto 33f
      // 323: astore 25
      // 325: aload 21
      // 327: astore 23
      // 329: aload 30
      // 32b: getstatic com/alibaba/fastjson/serializer/SerializerFeature.IgnoreErrorGetter Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 32e: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 331: istore 20
      // 333: iload 20
      // 335: ifeq 97b
      // 338: aload 24
      // 33a: astore 22
      // 33c: goto 30a
      // 33f: aload 21
      // 341: astore 23
      // 343: aload 22
      // 345: astore 25
      // 347: aload 0
      // 348: aload 1
      // 349: aload 2
      // 34a: aload 33
      // 34c: aload 26
      // 34e: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.apply (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z
      // 351: ifne 35b
      // 354: aload 22
      // 356: astore 23
      // 358: goto 285
      // 35b: aload 26
      // 35d: astore 28
      // 35f: aload 32
      // 361: ldc java/lang/String
      // 363: if_acmpne 39b
      // 366: aload 21
      // 368: astore 23
      // 36a: aload 22
      // 36c: astore 25
      // 36e: aload 26
      // 370: astore 28
      // 372: ldc_w "trim"
      // 375: aload 31
      // 377: getfield com/alibaba/fastjson/util/FieldInfo.format Ljava/lang/String;
      // 37a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 37d: ifeq 39b
      // 380: aload 26
      // 382: astore 28
      // 384: aload 26
      // 386: ifnull 39b
      // 389: aload 21
      // 38b: astore 23
      // 38d: aload 22
      // 38f: astore 25
      // 391: aload 26
      // 393: checkcast java/lang/String
      // 396: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 399: astore 28
      // 39b: aload 21
      // 39d: astore 23
      // 39f: aload 22
      // 3a1: astore 25
      // 3a3: aload 0
      // 3a4: aload 1
      // 3a5: aload 2
      // 3a6: aload 33
      // 3a8: aload 28
      // 3aa: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.processKey (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
      // 3ad: astore 26
      // 3af: aload 21
      // 3b1: astore 23
      // 3b3: aload 22
      // 3b5: astore 25
      // 3b7: aload 24
      // 3b9: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldContext Lcom/alibaba/fastjson/serializer/BeanContext;
      // 3bc: astore 34
      // 3be: aload 0
      // 3bf: aload 1
      // 3c0: aload 34
      // 3c2: aload 2
      // 3c3: aload 33
      // 3c5: aload 28
      // 3c7: iload 5
      // 3c9: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.processValue (Lcom/alibaba/fastjson/serializer/JSONSerializer;Lcom/alibaba/fastjson/serializer/BeanContext;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)Ljava/lang/Object;
      // 3cc: astore 25
      // 3ce: aload 25
      // 3d0: astore 23
      // 3d2: aload 25
      // 3d4: ifnonnull 61a
      // 3d7: aload 31
      // 3d9: getfield com/alibaba/fastjson/util/FieldInfo.serialzeFeatures I
      // 3dc: istore 13
      // 3de: aload 31
      // 3e0: invokevirtual com/alibaba/fastjson/util/FieldInfo.getAnnotation ()Lcom/alibaba/fastjson/annotation/JSONField;
      // 3e3: astore 23
      // 3e5: iload 13
      // 3e7: istore 12
      // 3e9: aload 0
      // 3ea: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 3ed: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 3f0: ifnull 407
      // 3f3: iload 13
      // 3f5: aload 0
      // 3f6: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 3f9: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 3fc: invokeinterface com/alibaba/fastjson/annotation/JSONType.serialzeFeatures ()[Lcom/alibaba/fastjson/serializer/SerializerFeature; 1
      // 401: invokestatic com/alibaba/fastjson/serializer/SerializerFeature.of ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
      // 404: ior
      // 405: istore 12
      // 407: aload 23
      // 409: ifnull 428
      // 40c: ldc_w ""
      // 40f: aload 23
      // 411: invokeinterface com/alibaba/fastjson/annotation/JSONField.defaultValue ()Ljava/lang/String; 1
      // 416: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 419: ifne 428
      // 41c: aload 23
      // 41e: invokeinterface com/alibaba/fastjson/annotation/JSONField.defaultValue ()Ljava/lang/String; 1
      // 423: astore 23
      // 425: goto 61a
      // 428: aload 32
      // 42a: ldc_w java/lang/Boolean
      // 42d: if_acmpne 497
      // 430: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullBooleanAsFalse Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 433: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 436: istore 14
      // 438: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 43b: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 43e: iload 14
      // 440: ior
      // 441: istore 13
      // 443: iload 15
      // 445: ifne 45e
      // 448: iload 12
      // 44a: iload 13
      // 44c: iand
      // 44d: ifne 45e
      // 450: iload 13
      // 452: aload 30
      // 454: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 457: iand
      // 458: ifne 45e
      // 45b: goto 748
      // 45e: iload 12
      // 460: iload 14
      // 462: iand
      // 463: ifeq 46f
      // 466: bipush 0
      // 467: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 46a: astore 23
      // 46c: goto 61a
      // 46f: aload 25
      // 471: astore 23
      // 473: iload 14
      // 475: aload 30
      // 477: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 47a: iand
      // 47b: ifeq 61a
      // 47e: aload 25
      // 480: astore 23
      // 482: iload 12
      // 484: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 487: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 48a: iand
      // 48b: ifne 61a
      // 48e: bipush 0
      // 48f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 492: astore 23
      // 494: goto 61a
      // 497: aload 32
      // 499: ldc java/lang/String
      // 49b: if_acmpne 4fe
      // 49e: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullStringAsEmpty Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 4a1: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 4a4: istore 14
      // 4a6: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 4a9: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 4ac: iload 14
      // 4ae: ior
      // 4af: istore 13
      // 4b1: iload 15
      // 4b3: ifne 4cc
      // 4b6: iload 12
      // 4b8: iload 13
      // 4ba: iand
      // 4bb: ifne 4cc
      // 4be: iload 13
      // 4c0: aload 30
      // 4c2: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 4c5: iand
      // 4c6: ifne 4cc
      // 4c9: goto 748
      // 4cc: iload 12
      // 4ce: iload 14
      // 4d0: iand
      // 4d1: ifeq 4dc
      // 4d4: ldc_w ""
      // 4d7: astore 23
      // 4d9: goto 61a
      // 4dc: aload 25
      // 4de: astore 23
      // 4e0: iload 14
      // 4e2: aload 30
      // 4e4: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 4e7: iand
      // 4e8: ifeq 61a
      // 4eb: aload 25
      // 4ed: astore 23
      // 4ef: iload 12
      // 4f1: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 4f4: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 4f7: iand
      // 4f8: ifne 61a
      // 4fb: goto 4d4
      // 4fe: ldc_w java/lang/Number
      // 501: aload 32
      // 503: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 506: ifeq 570
      // 509: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullNumberAsZero Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 50c: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 50f: istore 14
      // 511: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 514: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 517: iload 14
      // 519: ior
      // 51a: istore 13
      // 51c: iload 15
      // 51e: ifne 537
      // 521: iload 12
      // 523: iload 13
      // 525: iand
      // 526: ifne 537
      // 529: iload 13
      // 52b: aload 30
      // 52d: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 530: iand
      // 531: ifne 537
      // 534: goto 748
      // 537: iload 12
      // 539: iload 14
      // 53b: iand
      // 53c: ifeq 548
      // 53f: bipush 0
      // 540: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 543: astore 23
      // 545: goto 61a
      // 548: aload 25
      // 54a: astore 23
      // 54c: iload 14
      // 54e: aload 30
      // 550: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 553: iand
      // 554: ifeq 61a
      // 557: aload 25
      // 559: astore 23
      // 55b: iload 12
      // 55d: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 560: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 563: iand
      // 564: ifne 61a
      // 567: bipush 0
      // 568: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 56b: astore 23
      // 56d: goto 61a
      // 570: ldc_w java/util/Collection
      // 573: aload 32
      // 575: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 578: ifeq 5e0
      // 57b: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullListAsEmpty Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 57e: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 581: istore 13
      // 583: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 586: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 589: iload 13
      // 58b: ior
      // 58c: istore 14
      // 58e: iload 15
      // 590: ifne 5a9
      // 593: iload 12
      // 595: iload 14
      // 597: iand
      // 598: ifne 5a9
      // 59b: iload 14
      // 59d: aload 30
      // 59f: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 5a2: iand
      // 5a3: ifne 5a9
      // 5a6: goto 748
      // 5a9: iload 12
      // 5ab: iload 13
      // 5ad: iand
      // 5ae: ifeq 5b9
      // 5b1: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 5b4: astore 23
      // 5b6: goto 61a
      // 5b9: aload 25
      // 5bb: astore 23
      // 5bd: iload 13
      // 5bf: aload 30
      // 5c1: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 5c4: iand
      // 5c5: ifeq 61a
      // 5c8: aload 25
      // 5ca: astore 23
      // 5cc: iload 12
      // 5ce: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 5d1: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 5d4: iand
      // 5d5: ifne 61a
      // 5d8: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 5db: astore 23
      // 5dd: goto 61a
      // 5e0: aload 25
      // 5e2: astore 23
      // 5e4: iload 15
      // 5e6: ifne 61a
      // 5e9: aload 25
      // 5eb: astore 23
      // 5ed: aload 24
      // 5ef: getfield com/alibaba/fastjson/serializer/FieldSerializer.writeNull Z
      // 5f2: ifne 61a
      // 5f5: aload 25
      // 5f7: astore 23
      // 5f9: aload 30
      // 5fb: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 5fe: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 601: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (I)Z
      // 604: ifne 61a
      // 607: aload 25
      // 609: astore 23
      // 60b: iload 12
      // 60d: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 610: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 613: iand
      // 614: ifne 61a
      // 617: goto 748
      // 61a: aload 23
      // 61c: ifnull 726
      // 61f: aload 30
      // 621: getfield com/alibaba/fastjson/serializer/SerializeWriter.notWriteDefaultValue Z
      // 624: ifne 647
      // 627: aload 31
      // 629: getfield com/alibaba/fastjson/util/FieldInfo.serialzeFeatures I
      // 62c: getstatic com/alibaba/fastjson/serializer/SerializerFeature.NotWriteDefaultValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 62f: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 632: iand
      // 633: ifne 647
      // 636: aload 0
      // 637: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 63a: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.features I
      // 63d: getstatic com/alibaba/fastjson/serializer/SerializerFeature.NotWriteDefaultValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 640: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 643: iand
      // 644: ifeq 726
      // 647: aload 31
      // 649: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 64c: astore 25
      // 64e: aload 25
      // 650: getstatic java/lang/Byte.TYPE Ljava/lang/Class;
      // 653: if_acmpne 66c
      // 656: aload 23
      // 658: instanceof java/lang/Byte
      // 65b: ifeq 66c
      // 65e: aload 23
      // 660: checkcast java/lang/Byte
      // 663: invokevirtual java/lang/Byte.byteValue ()B
      // 666: ifne 66c
      // 669: goto 748
      // 66c: aload 25
      // 66e: getstatic java/lang/Short.TYPE Ljava/lang/Class;
      // 671: if_acmpne 68a
      // 674: aload 23
      // 676: instanceof java/lang/Short
      // 679: ifeq 68a
      // 67c: aload 23
      // 67e: checkcast java/lang/Short
      // 681: invokevirtual java/lang/Short.shortValue ()S
      // 684: ifne 68a
      // 687: goto 748
      // 68a: aload 25
      // 68c: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 68f: if_acmpne 6a8
      // 692: aload 23
      // 694: instanceof java/lang/Integer
      // 697: ifeq 6a8
      // 69a: aload 23
      // 69c: checkcast java/lang/Integer
      // 69f: invokevirtual java/lang/Integer.intValue ()I
      // 6a2: ifne 6a8
      // 6a5: goto 748
      // 6a8: aload 25
      // 6aa: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 6ad: if_acmpne 6c8
      // 6b0: aload 23
      // 6b2: instanceof java/lang/Long
      // 6b5: ifeq 6c8
      // 6b8: aload 23
      // 6ba: checkcast java/lang/Long
      // 6bd: invokevirtual java/lang/Long.longValue ()J
      // 6c0: lconst_0
      // 6c1: lcmp
      // 6c2: ifne 6c8
      // 6c5: goto 748
      // 6c8: aload 25
      // 6ca: getstatic java/lang/Float.TYPE Ljava/lang/Class;
      // 6cd: if_acmpne 6e8
      // 6d0: aload 23
      // 6d2: instanceof java/lang/Float
      // 6d5: ifeq 6e8
      // 6d8: aload 23
      // 6da: checkcast java/lang/Float
      // 6dd: invokevirtual java/lang/Float.floatValue ()F
      // 6e0: fconst_0
      // 6e1: fcmpl
      // 6e2: ifne 6e8
      // 6e5: goto 748
      // 6e8: aload 25
      // 6ea: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 6ed: if_acmpne 708
      // 6f0: aload 23
      // 6f2: instanceof java/lang/Double
      // 6f5: ifeq 708
      // 6f8: aload 23
      // 6fa: checkcast java/lang/Double
      // 6fd: invokevirtual java/lang/Double.doubleValue ()D
      // 700: dconst_0
      // 701: dcmpl
      // 702: ifne 708
      // 705: goto 748
      // 708: aload 25
      // 70a: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 70d: if_acmpne 726
      // 710: aload 23
      // 712: instanceof java/lang/Boolean
      // 715: ifeq 726
      // 718: aload 23
      // 71a: checkcast java/lang/Boolean
      // 71d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 720: ifne 726
      // 723: goto 748
      // 726: iload 9
      // 728: ifeq 765
      // 72b: aload 31
      // 72d: getfield com/alibaba/fastjson/util/FieldInfo.unwrapped Z
      // 730: ifeq 74f
      // 733: aload 23
      // 735: instanceof java/util/Map
      // 738: ifeq 74f
      // 73b: aload 23
      // 73d: checkcast java/util/Map
      // 740: invokeinterface java/util/Map.size ()I 1
      // 745: ifne 74f
      // 748: aload 22
      // 74a: astore 23
      // 74c: goto 99b
      // 74f: aload 30
      // 751: bipush 44
      // 753: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.write (I)V
      // 756: aload 30
      // 758: getstatic com/alibaba/fastjson/serializer/SerializerFeature.PrettyFormat Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 75b: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 75e: ifeq 765
      // 761: aload 1
      // 762: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.println ()V
      // 765: aload 26
      // 767: aload 33
      // 769: if_acmpeq 785
      // 76c: iload 15
      // 76e: ifne 77c
      // 771: aload 30
      // 773: aload 26
      // 775: bipush 1
      // 776: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeFieldName (Ljava/lang/String;Z)V
      // 779: goto 77c
      // 77c: aload 1
      // 77d: aload 23
      // 77f: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.write (Ljava/lang/Object;)V
      // 782: goto 8fc
      // 785: aload 28
      // 787: aload 23
      // 789: if_acmpeq 7a0
      // 78c: iload 15
      // 78e: ifne 797
      // 791: aload 24
      // 793: aload 1
      // 794: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.writePrefix (Lcom/alibaba/fastjson/serializer/JSONSerializer;)V
      // 797: aload 1
      // 798: aload 23
      // 79a: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.write (Ljava/lang/Object;)V
      // 79d: goto 782
      // 7a0: iload 15
      // 7a2: ifne 80d
      // 7a5: ldc java/util/Map
      // 7a7: aload 32
      // 7a9: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 7ac: istore 20
      // 7ae: aload 32
      // 7b0: invokevirtual java/lang/Class.isPrimitive ()Z
      // 7b3: ifne 7c4
      // 7b6: aload 32
      // 7b8: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 7bb: ldc_w "java."
      // 7be: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 7c1: ifeq 7cb
      // 7c4: aload 32
      // 7c6: ldc java/lang/Object
      // 7c8: if_acmpne 7d1
      // 7cb: bipush 1
      // 7cc: istore 12
      // 7ce: goto 7d4
      // 7d1: bipush 0
      // 7d2: istore 12
      // 7d4: iload 17
      // 7d6: ifne 7eb
      // 7d9: aload 31
      // 7db: getfield com/alibaba/fastjson/util/FieldInfo.unwrapped Z
      // 7de: ifeq 7eb
      // 7e1: iload 20
      // 7e3: ifne 80d
      // 7e6: iload 12
      // 7e8: ifne 80d
      // 7eb: iload 11
      // 7ed: ifeq 804
      // 7f0: aload 30
      // 7f2: aload 31
      // 7f4: getfield com/alibaba/fastjson/util/FieldInfo.name_chars [C
      // 7f7: bipush 0
      // 7f8: aload 31
      // 7fa: getfield com/alibaba/fastjson/util/FieldInfo.name_chars [C
      // 7fd: arraylength
      // 7fe: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.write ([CII)V
      // 801: goto 80d
      // 804: aload 24
      // 806: aload 1
      // 807: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.writePrefix (Lcom/alibaba/fastjson/serializer/JSONSerializer;)V
      // 80a: goto 80d
      // 80d: iload 15
      // 80f: ifne 8f4
      // 812: aload 31
      // 814: invokevirtual com/alibaba/fastjson/util/FieldInfo.getAnnotation ()Lcom/alibaba/fastjson/annotation/JSONField;
      // 817: astore 25
      // 819: aload 32
      // 81b: ldc java/lang/String
      // 81d: if_acmpne 8c6
      // 820: aload 25
      // 822: ifnull 832
      // 825: aload 25
      // 827: invokeinterface com/alibaba/fastjson/annotation/JSONField.serializeUsing ()Ljava/lang/Class; 1
      // 82c: ldc_w java/lang/Void
      // 82f: if_acmpne 8c6
      // 832: aload 23
      // 834: ifnonnull 8a5
      // 837: aload 24
      // 839: getfield com/alibaba/fastjson/serializer/FieldSerializer.features I
      // 83c: istore 12
      // 83e: iload 12
      // 840: istore 11
      // 842: aload 0
      // 843: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 846: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 849: ifnull 860
      // 84c: iload 12
      // 84e: aload 0
      // 84f: getfield com/alibaba/fastjson/serializer/JavaBeanSerializer.beanInfo Lcom/alibaba/fastjson/serializer/SerializeBeanInfo;
      // 852: getfield com/alibaba/fastjson/serializer/SerializeBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 855: invokeinterface com/alibaba/fastjson/annotation/JSONType.serialzeFeatures ()[Lcom/alibaba/fastjson/serializer/SerializerFeature; 1
      // 85a: invokestatic com/alibaba/fastjson/serializer/SerializerFeature.of ([Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
      // 85d: ior
      // 85e: istore 11
      // 860: aload 30
      // 862: getfield com/alibaba/fastjson/serializer/SerializeWriter.features I
      // 865: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullStringAsEmpty Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 868: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 86b: iand
      // 86c: ifeq 886
      // 86f: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 872: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 875: iload 11
      // 877: iand
      // 878: ifne 886
      // 87b: aload 30
      // 87d: ldc_w ""
      // 880: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeString (Ljava/lang/String;)V
      // 883: goto 8fc
      // 886: iload 11
      // 888: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteNullStringAsEmpty Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 88b: getfield com/alibaba/fastjson/serializer/SerializerFeature.mask I
      // 88e: iand
      // 88f: ifeq 89d
      // 892: aload 30
      // 894: ldc_w ""
      // 897: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeString (Ljava/lang/String;)V
      // 89a: goto 8fc
      // 89d: aload 30
      // 89f: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeNull ()V
      // 8a2: goto 8fc
      // 8a5: aload 23
      // 8a7: checkcast java/lang/String
      // 8aa: astore 24
      // 8ac: iload 19
      // 8ae: ifeq 8bb
      // 8b1: aload 30
      // 8b3: aload 24
      // 8b5: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeStringWithSingleQuote (Ljava/lang/String;)V
      // 8b8: goto 8fc
      // 8bb: aload 30
      // 8bd: aload 24
      // 8bf: bipush 0
      // 8c0: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeStringWithDoubleQuote (Ljava/lang/String;C)V
      // 8c3: goto 8fc
      // 8c6: aload 31
      // 8c8: getfield com/alibaba/fastjson/util/FieldInfo.unwrapped Z
      // 8cb: ifeq 8e9
      // 8ce: aload 23
      // 8d0: instanceof java/util/Map
      // 8d3: ifeq 8e9
      // 8d6: aload 23
      // 8d8: checkcast java/util/Map
      // 8db: invokeinterface java/util/Map.size ()I 1
      // 8e0: ifne 8e9
      // 8e3: bipush 0
      // 8e4: istore 9
      // 8e6: goto 99f
      // 8e9: aload 24
      // 8eb: aload 1
      // 8ec: aload 23
      // 8ee: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.writeValue (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;)V
      // 8f1: goto 8fc
      // 8f4: aload 24
      // 8f6: aload 1
      // 8f7: aload 23
      // 8f9: invokevirtual com/alibaba/fastjson/serializer/FieldSerializer.writeValue (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;)V
      // 8fc: aload 31
      // 8fe: getfield com/alibaba/fastjson/util/FieldInfo.unwrapped Z
      // 901: ifeq 964
      // 904: aload 23
      // 906: instanceof java/util/Map
      // 909: ifeq 964
      // 90c: aload 23
      // 90e: checkcast java/util/Map
      // 911: astore 23
      // 913: aload 23
      // 915: invokeinterface java/util/Map.size ()I 1
      // 91a: ifne 923
      // 91d: bipush 1
      // 91e: istore 11
      // 920: goto 967
      // 923: aload 1
      // 924: getstatic com/alibaba/fastjson/serializer/SerializerFeature.WriteMapNullValue Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 927: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 92a: ifne 964
      // 92d: aload 23
      // 92f: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 934: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 939: astore 23
      // 93b: aload 23
      // 93d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 942: ifeq 959
      // 945: aload 23
      // 947: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 94c: astore 24
      // 94e: aload 24
      // 950: ifnull 93b
      // 953: bipush 1
      // 954: istore 11
      // 956: goto 95c
      // 959: bipush 0
      // 95a: istore 11
      // 95c: iload 11
      // 95e: ifne 964
      // 961: goto 91d
      // 964: bipush 0
      // 965: istore 11
      // 967: aload 22
      // 969: astore 23
      // 96b: iload 11
      // 96d: ifne 99b
      // 970: bipush 1
      // 971: istore 9
      // 973: goto 99f
      // 976: astore 4
      // 978: goto a10
      // 97b: aload 24
      // 97d: astore 22
      // 97f: aload 25
      // 981: athrow
      // 982: astore 23
      // 984: goto a14
      // 987: astore 23
      // 989: aload 24
      // 98b: astore 22
      // 98d: aload 2
      // 98e: astore 4
      // 990: aload 21
      // 992: astore 4
      // 994: aload 23
      // 996: astore 21
      // 998: goto a89
      // 99b: aload 23
      // 99d: astore 22
      // 99f: iinc 10 1
      // 9a2: goto 1c1
      // 9a5: astore 22
      // 9a7: aload 25
      // 9a9: astore 4
      // 9ab: goto 9b8
      // 9ae: astore 23
      // 9b0: aload 22
      // 9b2: astore 4
      // 9b4: aload 23
      // 9b6: astore 22
      // 9b8: aload 2
      // 9b9: astore 23
      // 9bb: goto a57
      // 9be: aload 22
      // 9c0: astore 4
      // 9c2: aload 2
      // 9c3: astore 23
      // 9c5: iload 9
      // 9c7: ifeq 9d1
      // 9ca: bipush 44
      // 9cc: istore 8
      // 9ce: goto 9d4
      // 9d1: bipush 0
      // 9d2: istore 8
      // 9d4: aload 0
      // 9d5: aload 1
      // 9d6: aload 23
      // 9d8: iload 8
      // 9da: invokevirtual com/alibaba/fastjson/serializer/JavaBeanSerializer.writeAfter (Lcom/alibaba/fastjson/serializer/JSONSerializer;Ljava/lang/Object;C)C
      // 9dd: pop
      // 9de: aload 27
      // 9e0: arraylength
      // 9e1: istore 5
      // 9e3: iload 5
      // 9e5: ifle a22
      // 9e8: aload 30
      // 9ea: getstatic com/alibaba/fastjson/serializer/SerializerFeature.PrettyFormat Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 9ed: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.isEnabled (Lcom/alibaba/fastjson/serializer/SerializerFeature;)Z
      // 9f0: ifeq a22
      // 9f3: aload 1
      // 9f4: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.decrementIdent ()V
      // 9f7: aload 1
      // 9f8: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.println ()V
      // 9fb: goto a22
      // 9fe: astore 2
      // 9ff: aload 21
      // a01: astore 4
      // a03: goto bbe
      // a06: astore 23
      // a08: aload 4
      // a0a: astore 22
      // a0c: aload 23
      // a0e: astore 4
      // a10: aload 4
      // a12: astore 23
      // a14: aload 2
      // a15: astore 4
      // a17: aload 21
      // a19: astore 4
      // a1b: aload 23
      // a1d: astore 21
      // a1f: goto a89
      // a22: iload 6
      // a24: ifne a2f
      // a27: aload 30
      // a29: iload 7
      // a2b: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.append (C)Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // a2e: pop
      // a2f: aload 1
      // a30: aload 21
      // a32: putfield com/alibaba/fastjson/serializer/JSONSerializer.context Lcom/alibaba/fastjson/serializer/SerialContext;
      // a35: return
      // a36: astore 2
      // a37: aload 21
      // a39: astore 4
      // a3b: goto a72
      // a3e: astore 4
      // a40: goto a48
      // a43: astore 4
      // a45: aload 2
      // a46: astore 23
      // a48: aload 2
      // a49: astore 23
      // a4b: aload 4
      // a4d: astore 23
      // a4f: aload 22
      // a51: astore 4
      // a53: aload 23
      // a55: astore 22
      // a57: aload 2
      // a58: astore 23
      // a5a: aload 4
      // a5c: astore 23
      // a5e: aload 21
      // a60: astore 4
      // a62: aload 22
      // a64: astore 21
      // a66: aload 23
      // a68: astore 22
      // a6a: goto a89
      // a6d: astore 2
      // a6e: aload 23
      // a70: astore 4
      // a72: goto bbe
      // a75: astore 4
      // a77: aload 21
      // a79: astore 23
      // a7b: aload 2
      // a7c: astore 21
      // a7e: aconst_null
      // a7f: astore 22
      // a81: aload 4
      // a83: astore 21
      // a85: aload 23
      // a87: astore 4
      // a89: aload 2
      // a8a: astore 24
      // a8c: ldc_w "write javaBean error, fastjson version 1.2.76"
      // a8f: astore 23
      // a91: aload 24
      // a93: ifnull ac6
      // a96: new java/lang/StringBuilder
      // a99: astore 23
      // a9b: aload 23
      // a9d: invokespecial java/lang/StringBuilder.<init> ()V
      // aa0: aload 23
      // aa2: ldc_w "write javaBean error, fastjson version 1.2.76"
      // aa5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // aa8: pop
      // aa9: aload 23
      // aab: ldc_w ", class "
      // aae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ab1: pop
      // ab2: aload 23
      // ab4: aload 2
      // ab5: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // ab8: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // abb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // abe: pop
      // abf: aload 23
      // ac1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ac4: astore 23
      // ac6: aload 3
      // ac7: ifnull aef
      // aca: new java/lang/StringBuilder
      // acd: astore 2
      // ace: aload 2
      // acf: invokespecial java/lang/StringBuilder.<init> ()V
      // ad2: aload 2
      // ad3: aload 23
      // ad5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ad8: pop
      // ad9: aload 2
      // ada: ldc_w ", fieldName : "
      // add: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ae0: pop
      // ae1: aload 2
      // ae2: aload 3
      // ae3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // ae6: pop
      // ae7: aload 2
      // ae8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // aeb: astore 2
      // aec: goto b63
      // aef: aload 23
      // af1: astore 2
      // af2: aload 22
      // af4: ifnull b63
      // af7: aload 23
      // af9: astore 2
      // afa: aload 22
      // afc: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // aff: ifnull b63
      // b02: aload 22
      // b04: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // b07: astore 2
      // b08: aload 2
      // b09: getfield com/alibaba/fastjson/util/FieldInfo.method Ljava/lang/reflect/Method;
      // b0c: ifnull b3a
      // b0f: new java/lang/StringBuilder
      // b12: astore 3
      // b13: aload 3
      // b14: invokespecial java/lang/StringBuilder.<init> ()V
      // b17: aload 3
      // b18: aload 23
      // b1a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b1d: pop
      // b1e: aload 3
      // b1f: ldc_w ", method : "
      // b22: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b25: pop
      // b26: aload 3
      // b27: aload 2
      // b28: getfield com/alibaba/fastjson/util/FieldInfo.method Ljava/lang/reflect/Method;
      // b2b: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
      // b2e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b31: pop
      // b32: aload 3
      // b33: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b36: astore 2
      // b37: goto b63
      // b3a: new java/lang/StringBuilder
      // b3d: astore 2
      // b3e: aload 2
      // b3f: invokespecial java/lang/StringBuilder.<init> ()V
      // b42: aload 2
      // b43: aload 23
      // b45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b48: pop
      // b49: aload 2
      // b4a: ldc_w ", fieldName : "
      // b4d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b50: pop
      // b51: aload 2
      // b52: aload 22
      // b54: getfield com/alibaba/fastjson/serializer/FieldSerializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // b57: getfield com/alibaba/fastjson/util/FieldInfo.name Ljava/lang/String;
      // b5a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b5d: pop
      // b5e: aload 2
      // b5f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b62: astore 2
      // b63: aload 2
      // b64: astore 3
      // b65: aload 21
      // b67: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // b6a: ifnull b92
      // b6d: new java/lang/StringBuilder
      // b70: astore 3
      // b71: aload 3
      // b72: invokespecial java/lang/StringBuilder.<init> ()V
      // b75: aload 3
      // b76: aload 2
      // b77: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b7a: pop
      // b7b: aload 3
      // b7c: ldc_w ", "
      // b7f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b82: pop
      // b83: aload 3
      // b84: aload 21
      // b86: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // b89: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b8c: pop
      // b8d: aload 3
      // b8e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b91: astore 3
      // b92: aload 29
      // b94: astore 2
      // b95: aload 21
      // b97: instanceof java/lang/reflect/InvocationTargetException
      // b9a: ifeq ba3
      // b9d: aload 21
      // b9f: invokevirtual java/lang/Exception.getCause ()Ljava/lang/Throwable;
      // ba2: astore 2
      // ba3: aload 2
      // ba4: ifnonnull baa
      // ba7: goto bad
      // baa: aload 2
      // bab: astore 21
      // bad: new com/alibaba/fastjson/JSONException
      // bb0: astore 2
      // bb1: aload 2
      // bb2: aload 3
      // bb3: aload 21
      // bb5: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // bb8: aload 2
      // bb9: athrow
      // bba: astore 2
      // bbb: goto a72
      // bbe: aload 1
      // bbf: aload 4
      // bc1: putfield com/alibaba/fastjson/serializer/JSONSerializer.context Lcom/alibaba/fastjson/serializer/SerialContext;
      // bc4: aload 2
      // bc5: athrow
   }

   protected char writeAfter(JSONSerializer var1, Object var2, char var3) {
      char var4 = var3;
      if (var1.afterFilters != null) {
         Iterator var5 = var1.afterFilters.iterator();

         while (true) {
            var4 = var3;
            if (!var5.hasNext()) {
               break;
            }

            var3 = ((AfterFilter)var5.next()).writeAfter(var1, var2, var3);
         }
      }

      var3 = var4;
      if (this.afterFilters != null) {
         Iterator var7 = this.afterFilters.iterator();

         while (true) {
            var3 = var4;
            if (!var7.hasNext()) {
               break;
            }

            var4 = ((AfterFilter)var7.next()).writeAfter(var1, var2, var4);
         }
      }

      return var3;
   }

   public void writeAsArray(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5);
   }

   public void writeAsArrayNonContext(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5);
   }

   protected char writeBefore(JSONSerializer var1, Object var2, char var3) {
      char var4 = var3;
      if (var1.beforeFilters != null) {
         Iterator var5 = var1.beforeFilters.iterator();

         while (true) {
            var4 = var3;
            if (!var5.hasNext()) {
               break;
            }

            var3 = ((BeforeFilter)var5.next()).writeBefore(var1, var2, var3);
         }
      }

      var3 = var4;
      if (this.beforeFilters != null) {
         Iterator var7 = this.beforeFilters.iterator();

         while (true) {
            var3 = var4;
            if (!var7.hasNext()) {
               break;
            }

            var4 = ((BeforeFilter)var7.next()).writeBefore(var1, var2, var4);
         }
      }

      return var3;
   }

   protected void writeClassName(JSONSerializer var1, String var2, Object var3) {
      String var4 = var2;
      if (var2 == null) {
         var4 = var1.config.typeKey;
      }

      var1.out.writeFieldName(var4, false);
      var4 = this.beanInfo.typeName;
      var2 = var4;
      if (var4 == null) {
         var3 = var3.getClass();
         Class var6 = var3;
         if (TypeUtils.isProxy(var3)) {
            var6 = var3.getSuperclass();
         }

         var2 = var6.getName();
      }

      var1.write(var2);
   }

   public void writeDirectNonContext(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5);
   }

   public void writeNoneASM(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5, false);
   }

   public boolean writeReference(JSONSerializer var1, Object var2, int var3) {
      SerialContext var5 = var1.context;
      int var4 = SerializerFeature.DisableCircularReferenceDetect.mask;
      if (var5 != null && (var5.features & var4) == 0 && (var3 & var4) == 0 && var1.references != null && var1.references.containsKey(var2)) {
         var1.writeReference(var2);
         return true;
      } else {
         return false;
      }
   }
}
