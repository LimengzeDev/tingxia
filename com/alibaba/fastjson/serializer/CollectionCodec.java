package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

public class CollectionCodec implements ObjectSerializer, ObjectDeserializer {
   public static final CollectionCodec instance = new CollectionCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var1.lexer.token() == 8) {
         var1.lexer.nextToken(16);
         return null;
      } else if (var2 == JSONArray.class) {
         JSONArray var5 = new JSONArray();
         var1.parseArray(var5);
         return (T)var5;
      } else {
         Object var4;
         if (var1.lexer.token() == 21) {
            var1.lexer.nextToken();
            var4 = TypeUtils.createSet(var2);
         } else {
            var4 = TypeUtils.createCollection(var2);
         }

         var1.parseArray(TypeUtils.getCollectionItemType(var2), (Collection)var4, var3);
         return (T)var4;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 14;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var9 = var1.out;
      if (var2 == null) {
         var9.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         Type var8 = null;
         if (var9.isEnabled(SerializerFeature.WriteClassName) || SerializerFeature.isEnabled(var5, SerializerFeature.WriteClassName)) {
            var8 = TypeUtils.getCollectionItemType(var4);
         }

         Collection var10 = (Collection)var2;
         SerialContext var124 = var1.context;
         int var6 = 0;
         var1.setContext(var124, var2, var3, 0);
         if (var9.isEnabled(SerializerFeature.WriteClassName)) {
            if (HashSet.class.isAssignableFrom(var10.getClass())) {
               var9.append("Set");
            } else if (TreeSet.class == var10.getClass()) {
               var9.append("TreeSet");
            }
         }

         label638: {
            Throwable var10000;
            label649: {
               try {
                  var9.append('[');
                  var3 = var10.iterator();
               } catch (Throwable var118) {
                  var10000 = var118;
                  boolean var10001 = false;
                  break label649;
               }

               while (true) {
                  try {
                     if (!var3.hasNext()) {
                        break;
                     }

                     var2 = var3.next();
                  } catch (Throwable var120) {
                     var10000 = var120;
                     boolean var127 = false;
                     break label649;
                  }

                  int var7 = var6 + 1;
                  if (var6 != 0) {
                     try {
                        var9.append(',');
                     } catch (Throwable var117) {
                        var10000 = var117;
                        boolean var128 = false;
                        break label649;
                     }
                  }

                  if (var2 == null) {
                     try {
                        var9.writeNull();
                     } catch (Throwable var116) {
                        var10000 = var116;
                        boolean var129 = false;
                        break label649;
                     }
                  } else {
                     try {
                        var125 = var2.getClass();
                     } catch (Throwable var115) {
                        var10000 = var115;
                        boolean var130 = false;
                        break label649;
                     }

                     if (var125 == Integer.class) {
                        try {
                           var9.writeInt((Integer)var2);
                        } catch (Throwable var114) {
                           var10000 = var114;
                           boolean var131 = false;
                           break label649;
                        }
                     } else if (var125 == Long.class) {
                        try {
                           var9.writeLong((Long)var2);
                           if (var9.isEnabled(SerializerFeature.WriteClassName)) {
                              var9.write(76);
                           }
                        } catch (Throwable var112) {
                           var10000 = var112;
                           boolean var132 = false;
                           break label649;
                        }
                     } else {
                        label623: {
                           try {
                              var126 = var1.getObjectWriter(var125);
                              if (SerializerFeature.isEnabled(var5, SerializerFeature.WriteClassName) && var126 instanceof JavaBeanSerializer) {
                                 ((JavaBeanSerializer)var126).writeNoneASM(var1, var2, var7 - 1, var8, var5);
                                 break label623;
                              }
                           } catch (Throwable var119) {
                              var10000 = var119;
                              boolean var133 = false;
                              break label649;
                           }

                           try {
                              var126.write(var1, var2, var7 - 1, var8, var5);
                           } catch (Throwable var113) {
                              var10000 = var113;
                              boolean var134 = false;
                              break label649;
                           }
                        }
                     }
                  }

                  var6 = var7;
               }

               label606:
               try {
                  var9.append(']');
                  break label638;
               } catch (Throwable var111) {
                  var10000 = var111;
                  boolean var135 = false;
                  break label606;
               }
            }

            var2 = var10000;
            var1.context = var124;
            throw var2;
         }

         var1.context = var124;
      }
   }
}
