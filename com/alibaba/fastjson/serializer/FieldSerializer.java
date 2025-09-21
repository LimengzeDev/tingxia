package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

public class FieldSerializer implements Comparable<FieldSerializer> {
   protected boolean browserCompatible;
   protected boolean disableCircularReferenceDetect;
   private final String double_quoted_fieldPrefix;
   protected int features;
   protected BeanContext fieldContext;
   public final FieldInfo fieldInfo;
   private String format;
   protected boolean persistenceXToMany;
   private FieldSerializer.RuntimeSerializerInfo runtimeInfo;
   protected boolean serializeUsing;
   private String single_quoted_fieldPrefix;
   private String un_quoted_fieldPrefix;
   protected boolean writeEnumUsingName;
   protected boolean writeEnumUsingToString;
   protected final boolean writeNull;

   public FieldSerializer(Class<?> var1, FieldInfo var2) {
      boolean var6 = false;
      this.writeEnumUsingToString = false;
      this.writeEnumUsingName = false;
      this.disableCircularReferenceDetect = false;
      this.serializeUsing = false;
      this.persistenceXToMany = false;
      this.fieldInfo = var2;
      this.fieldContext = new BeanContext(var1, var2);
      if (var1 != null) {
         JSONType var9 = TypeUtils.getAnnotation(var1, JSONType.class);
         if (var9 != null) {
            for (SerializerFeature var10 : var9.serialzeFeatures()) {
               if (var10 == SerializerFeature.WriteEnumUsingToString) {
                  this.writeEnumUsingToString = true;
               } else if (var10 == SerializerFeature.WriteEnumUsingName) {
                  this.writeEnumUsingName = true;
               } else if (var10 == SerializerFeature.DisableCircularReferenceDetect) {
                  this.disableCircularReferenceDetect = true;
               } else if (var10 == SerializerFeature.BrowserCompatible) {
                  this.features = this.features | SerializerFeature.BrowserCompatible.mask;
                  this.browserCompatible = true;
               } else if (var10 == SerializerFeature.WriteMapNullValue) {
                  this.features = this.features | SerializerFeature.WriteMapNullValue.mask;
               }
            }
         }
      }

      var2.setAccessible();
      StringBuilder var11 = new StringBuilder();
      var11.append('"');
      var11.append(var2.name);
      var11.append("\":");
      this.double_quoted_fieldPrefix = var11.toString();
      JSONField var12 = var2.getAnnotation();
      boolean var5;
      if (var12 != null) {
         SerializerFeature[] var19 = var12.serialzeFeatures();
         int var16 = var19.length;
         int var13 = 0;

         while (true) {
            if (var13 >= var16) {
               var5 = false;
               break;
            }

            if ((var19[var13].getMask() & SerializerFeature.WRITE_MAP_NULL_FEATURES) != 0) {
               var5 = true;
               break;
            }

            var13++;
         }

         String var20 = var12.format();
         this.format = var20;
         if (var20.trim().length() == 0) {
            this.format = null;
         }

         for (SerializerFeature var8 : var12.serialzeFeatures()) {
            if (var8 == SerializerFeature.WriteEnumUsingToString) {
               this.writeEnumUsingToString = true;
            } else if (var8 == SerializerFeature.WriteEnumUsingName) {
               this.writeEnumUsingName = true;
            } else if (var8 == SerializerFeature.DisableCircularReferenceDetect) {
               this.disableCircularReferenceDetect = true;
            } else if (var8 == SerializerFeature.BrowserCompatible) {
               this.browserCompatible = true;
            }
         }

         var13 = this.features;
         this.features = SerializerFeature.of(var12.serialzeFeatures()) | var13;
      } else {
         var5 = false;
      }

      label61: {
         this.writeNull = var5;
         if (!TypeUtils.isAnnotationPresentOneToMany(var2.method)) {
            var5 = var6;
            if (!TypeUtils.isAnnotationPresentManyToMany(var2.method)) {
               break label61;
            }
         }

         var5 = true;
      }

      this.persistenceXToMany = var5;
   }

   public int compareTo(FieldSerializer var1) {
      return this.fieldInfo.compareTo(var1.fieldInfo);
   }

   public Object getPropertyValue(Object var1) throws InvocationTargetException, IllegalAccessException {
      Object var2 = this.fieldInfo.get(var1);
      var1 = var2;
      if (this.format != null) {
         var1 = var2;
         if (var2 != null) {
            if (this.fieldInfo.fieldClass != Date.class && this.fieldInfo.fieldClass != java.sql.Date.class) {
               return var2;
            }

            var1 = new SimpleDateFormat(this.format, JSON.defaultLocale);
            var1.setTimeZone(JSON.defaultTimeZone);
            var1 = var1.format(var2);
         }
      }

      return var1;
   }

   public Object getPropertyValueDirect(Object var1) throws InvocationTargetException, IllegalAccessException {
      Object var2 = this.fieldInfo.get(var1);
      var1 = var2;
      if (this.persistenceXToMany) {
         var1 = var2;
         if (!TypeUtils.isHibernateInitialized(var2)) {
            var1 = null;
         }
      }

      return var1;
   }

   public void writePrefix(JSONSerializer var1) throws IOException {
      SerializeWriter var3 = var1.out;
      if (var3.quoteFieldNames) {
         if (SerializerFeature.isEnabled(var3.features, this.fieldInfo.serialzeFeatures, SerializerFeature.UseSingleQuotes)) {
            if (this.single_quoted_fieldPrefix == null) {
               StringBuilder var2 = new StringBuilder();
               var2.append('\'');
               var2.append(this.fieldInfo.name);
               var2.append("':");
               this.single_quoted_fieldPrefix = var2.toString();
            }

            var3.write(this.single_quoted_fieldPrefix);
         } else {
            var3.write(this.double_quoted_fieldPrefix);
         }
      } else {
         if (this.un_quoted_fieldPrefix == null) {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.fieldInfo.name);
            var4.append(":");
            this.un_quoted_fieldPrefix = var4.toString();
         }

         var3.write(this.un_quoted_fieldPrefix);
      }
   }

   public void writeValue(JSONSerializer var1, Object var2) throws Exception {
      if (this.runtimeInfo == null) {
         Class var6;
         if (var2 == null) {
            Class var7 = this.fieldInfo.fieldClass;
            if (var7 == byte.class) {
               var6 = Byte.class;
            } else if (var7 == short.class) {
               var6 = Short.class;
            } else if (var7 == int.class) {
               var6 = Integer.class;
            } else if (var7 == long.class) {
               var6 = Long.class;
            } else if (var7 == float.class) {
               var6 = Float.class;
            } else if (var7 == double.class) {
               var6 = Double.class;
            } else {
               var6 = var7;
               if (var7 == boolean.class) {
                  var6 = Boolean.class;
               }
            }
         } else {
            var6 = var2.getClass();
         }

         Object var8 = null;
         JSONField var14 = this.fieldInfo.getAnnotation();
         if (var14 != null && var14.serializeUsing() != Void.class) {
            var8 = (ObjectSerializer)var14.serializeUsing().newInstance();
            this.serializeUsing = true;
         } else {
            var14 = (JSONField)var8;
            if (this.format != null) {
               label164:
               if (var6 != double.class && var6 != Double.class) {
                  if (var6 != float.class) {
                     var14 = (JSONField)var8;
                     if (var6 != Float.class) {
                        break label164;
                     }
                  }

                  var14 = new FloatCodec(this.format);
               } else {
                  var14 = new DoubleSerializer(this.format);
               }
            }

            var8 = var14;
            if (var14 == null) {
               var8 = var1.getObjectWriter(var6);
            }
         }

         this.runtimeInfo = new FieldSerializer.RuntimeSerializerInfo((ObjectSerializer)var8, var6);
      }

      FieldSerializer.RuntimeSerializerInfo var11 = this.runtimeInfo;
      int var3;
      if (this.disableCircularReferenceDetect) {
         var3 = this.fieldInfo.serialzeFeatures | SerializerFeature.DisableCircularReferenceDetect.mask;
      } else {
         var3 = this.fieldInfo.serialzeFeatures;
      }

      var3 |= this.features;
      if (var2 == null) {
         var2 = var1.out;
         if (this.fieldInfo.fieldClass == Object.class && var2.isEnabled(SerializerFeature.WRITE_MAP_NULL_FEATURES)) {
            var2.writeNull();
         } else {
            Class var17 = var11.runtimeFieldClass;
            if (Number.class.isAssignableFrom(var17)) {
               var2.writeNull(this.features, SerializerFeature.WriteNullNumberAsZero.mask);
            } else if (String.class == var17) {
               var2.writeNull(this.features, SerializerFeature.WriteNullStringAsEmpty.mask);
            } else if (Boolean.class == var17) {
               var2.writeNull(this.features, SerializerFeature.WriteNullBooleanAsFalse.mask);
            } else if (!Collection.class.isAssignableFrom(var17) && !var17.isArray()) {
               ObjectSerializer var13 = var11.fieldSerializer;
               if (var2.isEnabled(SerializerFeature.WRITE_MAP_NULL_FEATURES) && var13 instanceof JavaBeanSerializer) {
                  var2.writeNull();
               } else {
                  var13.write(var1, null, this.fieldInfo.name, this.fieldInfo.fieldType, var3);
               }
            } else {
               var2.writeNull(this.features, SerializerFeature.WriteNullListAsEmpty.mask);
            }
         }
      } else {
         if (this.fieldInfo.isEnum) {
            if (this.writeEnumUsingName) {
               var1.out.writeString(((Enum)var2).name());
               return;
            }

            if (this.writeEnumUsingToString) {
               var1.out.writeString(((Enum)var2).toString());
               return;
            }
         }

         Class var16 = var2.getClass();
         ObjectSerializer var12;
         if (var16 != var11.runtimeFieldClass && !this.serializeUsing) {
            var12 = var1.getObjectWriter(var16);
         } else {
            var12 = var11.fieldSerializer;
         }

         String var19 = this.format;
         if (var19 != null && !(var12 instanceof DoubleSerializer) && !(var12 instanceof FloatCodec)) {
            if (var12 instanceof ContextObjectSerializer) {
               ((ContextObjectSerializer)var12).write(var1, var2, this.fieldContext);
            } else {
               var1.writeWithFormat(var2, var19);
            }
         } else {
            if (this.fieldInfo.unwrapped) {
               if (var12 instanceof JavaBeanSerializer) {
                  ((JavaBeanSerializer)var12).write(var1, var2, this.fieldInfo.name, this.fieldInfo.fieldType, var3, true);
                  return;
               }

               if (var12 instanceof MapSerializer) {
                  ((MapSerializer)var12).write(var1, var2, this.fieldInfo.name, this.fieldInfo.fieldType, var3, true);
                  return;
               }
            }

            if ((this.features & SerializerFeature.WriteClassName.mask) != 0 && var16 != this.fieldInfo.fieldClass && var12 instanceof JavaBeanSerializer) {
               ((JavaBeanSerializer)var12).write(var1, var2, this.fieldInfo.name, this.fieldInfo.fieldType, var3, false);
            } else {
               if (this.browserCompatible && (this.fieldInfo.fieldClass == long.class || this.fieldInfo.fieldClass == Long.class)) {
                  long var4 = (Long)var2;
                  if (var4 > 9007199254740991L || var4 < -9007199254740991L) {
                     var1.getWriter().writeString(Long.toString(var4));
                     return;
                  }
               }

               var12.write(var1, var2, this.fieldInfo.name, this.fieldInfo.fieldType, var3);
            }
         }
      }
   }

   static class RuntimeSerializerInfo {
      final ObjectSerializer fieldSerializer;
      final Class<?> runtimeFieldClass;

      public RuntimeSerializerInfo(ObjectSerializer var1, Class<?> var2) {
         this.fieldSerializer = var1;
         this.runtimeFieldClass = var2;
      }
   }
}
