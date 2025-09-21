package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.Map.Entry;

public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
   private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(
      new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure}
   );
   public static MapSerializer instance = new MapSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, var2, var3, var4, var5, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5, boolean var6) throws IOException {
      SerializeWriter var14 = var1.out;
      if (var2 == null) {
         var14.writeNull();
      } else {
         Object var12;
         label24384: {
            Map var10;
            label24388: {
               Map var11 = (Map)var2;
               int var7 = SerializerFeature.MapSortField.mask;
               if ((var14.features & var7) == 0) {
                  var10 = var11;
                  if ((var7 & var5) == 0) {
                     break label24388;
                  }
               }

               Map var9 = var11;
               if (var11 instanceof JSONObject) {
                  var9 = ((JSONObject)var11).getInnerMap();
               }

               var10 = var9;
               if (!(var9 instanceof SortedMap)) {
                  var10 = var9;
                  if (!(var9 instanceof LinkedHashMap)) {
                     try {
                        var12 = new TreeMap(var9);
                        break label24384;
                     } catch (Exception var4113) {
                        var10 = var9;
                     }
                  }
               }
            }

            var12 = var10;
         }

         if (var1.containsReference(var2)) {
            var1.writeReference(var2);
         } else {
            SerialContext var15;
            label24371: {
               Throwable var10000;
               label24389: {
                  var15 = var1.context;
                  var1.setContext(var15, var2, var3, 0);
                  if (!var6) {
                     try {
                        var14.write(123);
                     } catch (Throwable var4112) {
                        var10000 = var4112;
                        boolean var10001 = false;
                        break label24389;
                     }
                  }

                  boolean var4118;
                  label24365: {
                     label24390: {
                        Class var4119;
                        try {
                           var1.incrementIndent();
                           if (!var14.isEnabled(SerializerFeature.WriteClassName)) {
                              break label24390;
                           }

                           var3 = var1.config.typeKey;
                           var4119 = var12.getClass();
                        } catch (Throwable var4111) {
                           var10000 = var4111;
                           boolean var4135 = false;
                           break label24389;
                        }

                        label24358: {
                           label24445: {
                              if (var4119 == JSONObject.class || var4119 == HashMap.class || var4119 == LinkedHashMap.class) {
                                 try {
                                    if (var12.containsKey(var3)) {
                                       break label24445;
                                    }
                                 } catch (Throwable var4110) {
                                    var10000 = var4110;
                                    boolean var4136 = false;
                                    break label24389;
                                 }
                              }

                              var4118 = false;
                              break label24358;
                           }

                           var4118 = true;
                        }

                        if (!var4118) {
                           try {
                              var14.writeFieldName(var3);
                              var14.writeString(var2.getClass().getName());
                           } catch (Throwable var4109) {
                              var10000 = var4109;
                              boolean var4137 = false;
                              break label24389;
                           }

                           var4118 = false;
                           break label24365;
                        }
                     }

                     var4118 = true;
                  }

                  Iterator var16;
                  try {
                     var16 = var12.entrySet().iterator();
                  } catch (Throwable var4108) {
                     var10000 = var4108;
                     boolean var4138 = false;
                     break label24389;
                  }

                  Class var4116 = null;
                  ObjectSerializer var4127 = null;

                  while (true) {
                     Object var13;
                     List var4121;
                     Object var4128;
                     try {
                        if (!var16.hasNext()) {
                           break label24371;
                        }

                        Entry var4120 = (Entry)var16.next();
                        var13 = var4120.getValue();
                        var4128 = var4120.getKey();
                        var4121 = var1.propertyPreFilters;
                     } catch (Throwable var4079) {
                        var10000 = var4079;
                        boolean var4139 = false;
                        break;
                     }

                     label24315:
                     if (var4121 != null) {
                        try {
                           if (var4121.size() <= 0) {
                              break label24315;
                           }
                        } catch (Throwable var4105) {
                           var10000 = var4105;
                           boolean var4140 = false;
                           break;
                        }

                        label24325:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24325;
                              }
                           } catch (Throwable var4107) {
                              var10000 = var4107;
                              boolean var4141 = false;
                              break;
                           }

                           try {
                              if (!var4128.getClass().isPrimitive() && !(var4128 instanceof Number)) {
                                 break label24315;
                              }
                           } catch (Throwable var4106) {
                              var10000 = var4106;
                              boolean var4142 = false;
                              break;
                           }

                           try {
                              if (!this.applyName(var1, var2, JSON.toJSONString(var4128))) {
                                 continue;
                              }
                              break label24315;
                           } catch (Throwable var4104) {
                              var10000 = var4104;
                              boolean var4143 = false;
                              break;
                           }
                        }

                        try {
                           if (!this.applyName(var1, var2, (String)var4128)) {
                              continue;
                           }
                        } catch (Throwable var4078) {
                           var10000 = var4078;
                           boolean var4144 = false;
                           break;
                        }
                     }

                     try {
                        var4121 = this.propertyPreFilters;
                     } catch (Throwable var4077) {
                        var10000 = var4077;
                        boolean var4145 = false;
                        break;
                     }

                     label24304:
                     if (var4121 != null) {
                        try {
                           if (var4121.size() <= 0) {
                              break label24304;
                           }
                        } catch (Throwable var4103) {
                           var10000 = var4103;
                           boolean var4146 = false;
                           break;
                        }

                        label24291:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24291;
                              }
                           } catch (Throwable var4102) {
                              var10000 = var4102;
                              boolean var4147 = false;
                              break;
                           }

                           try {
                              if (!var4128.getClass().isPrimitive() && !(var4128 instanceof Number)) {
                                 break label24304;
                              }
                           } catch (Throwable var4101) {
                              var10000 = var4101;
                              boolean var4148 = false;
                              break;
                           }

                           try {
                              if (!this.applyName(var1, var2, JSON.toJSONString(var4128))) {
                                 continue;
                              }
                              break label24304;
                           } catch (Throwable var4076) {
                              var10000 = var4076;
                              boolean var4149 = false;
                              break;
                           }
                        }

                        try {
                           if (!this.applyName(var1, var2, (String)var4128)) {
                              continue;
                           }
                        } catch (Throwable var4075) {
                           var10000 = var4075;
                           boolean var4150 = false;
                           break;
                        }
                     }

                     try {
                        var4121 = var1.propertyFilters;
                     } catch (Throwable var4074) {
                        var10000 = var4074;
                        boolean var4151 = false;
                        break;
                     }

                     label24279:
                     if (var4121 != null) {
                        try {
                           if (var4121.size() <= 0) {
                              break label24279;
                           }
                        } catch (Throwable var4100) {
                           var10000 = var4100;
                           boolean var4152 = false;
                           break;
                        }

                        label24266:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24266;
                              }
                           } catch (Throwable var4099) {
                              var10000 = var4099;
                              boolean var4153 = false;
                              break;
                           }

                           try {
                              if (!var4128.getClass().isPrimitive() && !(var4128 instanceof Number)) {
                                 break label24279;
                              }
                           } catch (Throwable var4098) {
                              var10000 = var4098;
                              boolean var4154 = false;
                              break;
                           }

                           try {
                              if (!this.apply(var1, var2, JSON.toJSONString(var4128), var13)) {
                                 continue;
                              }
                              break label24279;
                           } catch (Throwable var4073) {
                              var10000 = var4073;
                              boolean var4155 = false;
                              break;
                           }
                        }

                        try {
                           if (!this.apply(var1, var2, (String)var4128, var13)) {
                              continue;
                           }
                        } catch (Throwable var4072) {
                           var10000 = var4072;
                           boolean var4156 = false;
                           break;
                        }
                     }

                     try {
                        var4121 = this.propertyFilters;
                     } catch (Throwable var4071) {
                        var10000 = var4071;
                        boolean var4157 = false;
                        break;
                     }

                     label24254:
                     if (var4121 != null) {
                        try {
                           if (var4121.size() <= 0) {
                              break label24254;
                           }
                        } catch (Throwable var4097) {
                           var10000 = var4097;
                           boolean var4158 = false;
                           break;
                        }

                        label24241:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24241;
                              }
                           } catch (Throwable var4096) {
                              var10000 = var4096;
                              boolean var4159 = false;
                              break;
                           }

                           try {
                              if (!var4128.getClass().isPrimitive() && !(var4128 instanceof Number)) {
                                 break label24254;
                              }
                           } catch (Throwable var4095) {
                              var10000 = var4095;
                              boolean var4160 = false;
                              break;
                           }

                           try {
                              if (!this.apply(var1, var2, JSON.toJSONString(var4128), var13)) {
                                 continue;
                              }
                              break label24254;
                           } catch (Throwable var4070) {
                              var10000 = var4070;
                              boolean var4161 = false;
                              break;
                           }
                        }

                        try {
                           if (!this.apply(var1, var2, (String)var4128, var13)) {
                              continue;
                           }
                        } catch (Throwable var4069) {
                           var10000 = var4069;
                           boolean var4162 = false;
                           break;
                        }
                     }

                     List var17;
                     try {
                        var17 = var1.nameFilters;
                     } catch (Throwable var4068) {
                        var10000 = var4068;
                        boolean var4163 = false;
                        break;
                     }

                     var4121 = (List)var4128;
                     label24229:
                     if (var17 != null) {
                        var4121 = (List)var4128;

                        try {
                           if (var17.size() <= 0) {
                              break label24229;
                           }
                        } catch (Throwable var4094) {
                           var10000 = var4094;
                           boolean var4164 = false;
                           break;
                        }

                        label24215:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24215;
                              }
                           } catch (Throwable var4093) {
                              var10000 = var4093;
                              boolean var4165 = false;
                              break;
                           }

                           label24408: {
                              try {
                                 if (var4128.getClass().isPrimitive()) {
                                    break label24408;
                                 }
                              } catch (Throwable var4092) {
                                 var10000 = var4092;
                                 boolean var4166 = false;
                                 break;
                              }

                              var4121 = (List)var4128;

                              try {
                                 if (!(var4128 instanceof Number)) {
                                    break label24229;
                                 }
                              } catch (Throwable var4091) {
                                 var10000 = var4091;
                                 boolean var4167 = false;
                                 break;
                              }
                           }

                           try {
                              var4121 = this.processKey(var1, var2, JSON.toJSONString(var4128), var13);
                              break label24229;
                           } catch (Throwable var4067) {
                              var10000 = var4067;
                              boolean var4168 = false;
                              break;
                           }
                        }

                        try {
                           var4121 = this.processKey(var1, var2, (String)var4128, var13);
                        } catch (Throwable var4066) {
                           var10000 = var4066;
                           boolean var4169 = false;
                           break;
                        }
                     }

                     try {
                        var17 = this.nameFilters;
                     } catch (Throwable var4065) {
                        var10000 = var4065;
                        boolean var4170 = false;
                        break;
                     }

                     var4128 = var4121;
                     label24201:
                     if (var17 != null) {
                        var4128 = var4121;

                        try {
                           if (var17.size() <= 0) {
                              break label24201;
                           }
                        } catch (Throwable var4090) {
                           var10000 = var4090;
                           boolean var4171 = false;
                           break;
                        }

                        label24187:
                        if (var4121 != null) {
                           try {
                              if (var4121 instanceof String) {
                                 break label24187;
                              }
                           } catch (Throwable var4089) {
                              var10000 = var4089;
                              boolean var4172 = false;
                              break;
                           }

                           label24412: {
                              try {
                                 if (var4121.getClass().isPrimitive()) {
                                    break label24412;
                                 }
                              } catch (Throwable var4088) {
                                 var10000 = var4088;
                                 boolean var4173 = false;
                                 break;
                              }

                              var4128 = var4121;

                              try {
                                 if (!(var4121 instanceof Number)) {
                                    break label24201;
                                 }
                              } catch (Throwable var4087) {
                                 var10000 = var4087;
                                 boolean var4174 = false;
                                 break;
                              }
                           }

                           try {
                              var4128 = this.processKey(var1, var2, JSON.toJSONString(var4121), var13);
                              break label24201;
                           } catch (Throwable var4064) {
                              var10000 = var4064;
                              boolean var4175 = false;
                              break;
                           }
                        }

                        try {
                           var4128 = this.processKey(var1, var2, (String)var4121, var13);
                        } catch (Throwable var4063) {
                           var10000 = var4063;
                           boolean var4176 = false;
                           break;
                        }
                     }

                     label24444: {
                        label24166:
                        if (var4128 != null) {
                           try {
                              if (var4128 instanceof String) {
                                 break label24166;
                              }
                           } catch (Throwable var4086) {
                              var10000 = var4086;
                              boolean var4177 = false;
                              break;
                           }

                           boolean var8;
                           label24162: {
                              label24161: {
                                 try {
                                    if (!(var4128 instanceof Map) && !(var4128 instanceof Collection)) {
                                       break label24161;
                                    }
                                 } catch (Throwable var4085) {
                                    var10000 = var4085;
                                    boolean var4178 = false;
                                    break;
                                 }

                                 var8 = true;
                                 break label24162;
                              }

                              var8 = false;
                           }

                           if (!var8) {
                              try {
                                 var4121 = (List)this.processValue(var1, null, var2, JSON.toJSONString(var4128), var13, var5);
                              } catch (Throwable var4062) {
                                 var10000 = var4062;
                                 boolean var4179 = false;
                                 break;
                              }
                           } else {
                              var4121 = (List)var13;
                           }
                           break label24444;
                        }

                        try {
                           var4121 = (List)this.processValue(var1, null, var2, (String)var4128, var13, var5);
                        } catch (Throwable var4061) {
                           var10000 = var4061;
                           boolean var4180 = false;
                           break;
                        }
                     }

                     if (var4121 == null) {
                        try {
                           if (!SerializerFeature.isEnabled(var14.features, var5, SerializerFeature.WriteMapNullValue)) {
                              continue;
                           }
                        } catch (Throwable var4060) {
                           var10000 = var4060;
                           boolean var4181 = false;
                           break;
                        }
                     }

                     label24415: {
                        label24426: {
                           try {
                              if (var4128 instanceof String) {
                                 var13 = (String)var4128;
                                 break label24426;
                              }
                           } catch (Throwable var4084) {
                              var10000 = var4084;
                              boolean var4182 = false;
                              break;
                           }

                           if (!var4118) {
                              try {
                                 var14.write(44);
                              } catch (Throwable var4057) {
                                 var10000 = var4057;
                                 boolean var4183 = false;
                                 break;
                              }
                           }

                           label24140: {
                              label24139: {
                                 try {
                                    if (!var14.isEnabled(NON_STRINGKEY_AS_STRING)
                                       && !SerializerFeature.isEnabled(var5, SerializerFeature.WriteNonStringKeyAsString)) {
                                       break label24139;
                                    }
                                 } catch (Throwable var4083) {
                                    var10000 = var4083;
                                    boolean var4184 = false;
                                    break;
                                 }

                                 try {
                                    if (!(var4128 instanceof Enum)) {
                                       var1.write(JSON.toJSONString(var4128));
                                       break label24140;
                                    }
                                 } catch (Throwable var4082) {
                                    var10000 = var4082;
                                    boolean var4185 = false;
                                    break;
                                 }
                              }

                              try {
                                 var1.write(var4128);
                              } catch (Throwable var4056) {
                                 var10000 = var4056;
                                 boolean var4186 = false;
                                 break;
                              }
                           }

                           try {
                              var14.write(58);
                              break label24415;
                           } catch (Throwable var4055) {
                              var10000 = var4055;
                              boolean var4187 = false;
                              break;
                           }
                        }

                        if (!var4118) {
                           try {
                              var14.write(44);
                           } catch (Throwable var4059) {
                              var10000 = var4059;
                              boolean var4188 = false;
                              break;
                           }
                        }

                        try {
                           if (var14.isEnabled(SerializerFeature.PrettyFormat)) {
                              var1.println();
                           }
                        } catch (Throwable var4081) {
                           var10000 = var4081;
                           boolean var4189 = false;
                           break;
                        }

                        try {
                           var14.writeFieldName((String)var13, true);
                        } catch (Throwable var4058) {
                           var10000 = var4058;
                           boolean var4190 = false;
                           break;
                        }
                     }

                     if (var4121 == null) {
                        try {
                           var14.writeNull();
                        } catch (Throwable var4054) {
                           var10000 = var4054;
                           boolean var4191 = false;
                           break;
                        }
                     } else {
                        label24417: {
                           try {
                              var13 = var4121.getClass();
                           } catch (Throwable var4053) {
                              var10000 = var4053;
                              boolean var4192 = false;
                              break;
                           }

                           if (var13 != var4116) {
                              try {
                                 var4127 = var1.getObjectWriter((Class<?>)var13);
                              } catch (Throwable var4052) {
                                 var10000 = var4052;
                                 boolean var4193 = false;
                                 break;
                              }

                              var4116 = (Class)var13;
                           }

                           label24118: {
                              label24117: {
                                 label24116: {
                                    try {
                                       if (!SerializerFeature.isEnabled(var5, SerializerFeature.WriteClassName) || !(var4127 instanceof JavaBeanSerializer)) {
                                          break label24118;
                                       }

                                       if (var4 instanceof ParameterizedType) {
                                          var13 = ((ParameterizedType)var4).getActualTypeArguments();
                                          if (((Object[])var13).length == 2) {
                                             break label24116;
                                          }
                                       }
                                    } catch (Throwable var4080) {
                                       var10000 = var4080;
                                       boolean var4194 = false;
                                       break;
                                    }

                                    var13 = null;
                                    break label24117;
                                 }

                                 var13 = ((Object[])var13)[1];
                              }

                              try {
                                 ((JavaBeanSerializer)var4127).writeNoneASM(var1, var4121, var4128, (Type)var13, var5);
                                 break label24417;
                              } catch (Throwable var4051) {
                                 var10000 = var4051;
                                 boolean var4195 = false;
                                 break;
                              }
                           }

                           try {
                              var4127.write(var1, var4121, var4128, null, var5);
                           } catch (Throwable var4050) {
                              var10000 = var4050;
                              boolean var4196 = false;
                              break;
                           }
                        }
                     }

                     var4118 = false;
                  }
               }

               var2 = var10000;
               var1.context = var15;
               throw var2;
            }

            var1.context = var15;
            var1.decrementIdent();
            if (var14.isEnabled(SerializerFeature.PrettyFormat) && var12.size() > 0) {
               var1.println();
            }

            if (!var6) {
               var14.write(125);
            }
         }
      }
   }
}
