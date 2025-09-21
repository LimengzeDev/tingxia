package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Enumeration;

public class EnumerationSerializer implements ObjectSerializer {
   public static EnumerationSerializer instance = new EnumerationSerializer();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var10 = var1.out;
      if (var2 == null) {
         var10.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         Enumeration var9 = null;
         boolean var7 = var10.isEnabled(SerializerFeature.WriteClassName);
         var5 = 0;
         Type var8 = var9;
         if (var7) {
            var8 = var9;
            if (var4 instanceof ParameterizedType) {
               var8 = ((ParameterizedType)var4).getActualTypeArguments()[0];
            }
         }

         var9 = (Enumeration)var2;
         SerialContext var55 = var1.context;
         var1.setContext(var55, var2, var3, 0);

         label269: {
            Throwable var10000;
            label276: {
               try {
                  var10.append('[');
               } catch (Throwable var51) {
                  var10000 = var51;
                  boolean var10001 = false;
                  break label276;
               }

               while (true) {
                  try {
                     if (!var9.hasMoreElements()) {
                        break;
                     }

                     var2 = var9.nextElement();
                  } catch (Throwable var52) {
                     var10000 = var52;
                     boolean var58 = false;
                     break label276;
                  }

                  int var6 = var5 + 1;
                  if (var5 != 0) {
                     try {
                        var10.append(',');
                     } catch (Throwable var50) {
                        var10000 = var50;
                        boolean var59 = false;
                        break label276;
                     }
                  }

                  if (var2 == null) {
                     try {
                        var10.writeNull();
                     } catch (Throwable var49) {
                        var10000 = var49;
                        boolean var60 = false;
                        break label276;
                     }
                  } else {
                     try {
                        var1.getObjectWriter(var2.getClass()).write(var1, var2, var6 - 1, var8, 0);
                     } catch (Throwable var48) {
                        var10000 = var48;
                        boolean var61 = false;
                        break label276;
                     }
                  }

                  var5 = var6;
               }

               label250:
               try {
                  var10.append(']');
                  break label269;
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var62 = false;
                  break label250;
               }
            }

            var2 = var10000;
            var1.context = var55;
            throw var2;
         }

         var1.context = var55;
      }
   }
}
