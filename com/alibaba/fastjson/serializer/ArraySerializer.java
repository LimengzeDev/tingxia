package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class ArraySerializer implements ObjectSerializer {
   private final ObjectSerializer compObjectSerializer;
   private final Class<?> componentType;

   public ArraySerializer(Class<?> var1, ObjectSerializer var2) {
      this.componentType = var1;
      this.compObjectSerializer = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var8 = var1.out;
      if (var2 == null) {
         var8.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         Object[] var7 = (Object[])var2;
         int var6 = var7.length;
         SerialContext var67 = var1.context;
         var5 = 0;
         var1.setContext(var67, var2, var3, 0);

         label351: {
            Throwable var10000;
            label350: {
               try {
                  var8.append('[');
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var10001 = false;
                  break label350;
               }

               while (true) {
                  if (var5 >= var6) {
                     try {
                        var8.append(']');
                        break label351;
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var74 = false;
                        break;
                     }
                  }

                  if (var5 != 0) {
                     try {
                        var8.append(',');
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var69 = false;
                        break;
                     }
                  }

                  var3 = var7[var5];
                  label346:
                  if (var3 == null) {
                     try {
                        if (var8.isEnabled(SerializerFeature.WriteNullStringAsEmpty) && var2 instanceof String[]) {
                           var8.writeString("");
                           break label346;
                        }
                     } catch (Throwable var64) {
                        var10000 = var64;
                        boolean var70 = false;
                        break;
                     }

                     try {
                        var8.append("null");
                     } catch (Throwable var61) {
                        var10000 = var61;
                        boolean var71 = false;
                        break;
                     }
                  } else {
                     label338: {
                        try {
                           if (var3.getClass() == this.componentType) {
                              this.compObjectSerializer.write(var1, var3, var5, null, 0);
                              break label338;
                           }
                        } catch (Throwable var63) {
                           var10000 = var63;
                           boolean var72 = false;
                           break;
                        }

                        try {
                           var1.getObjectWriter(var3.getClass()).write(var1, var3, var5, null, 0);
                        } catch (Throwable var60) {
                           var10000 = var60;
                           boolean var73 = false;
                           break;
                        }
                     }
                  }

                  var5++;
               }
            }

            var2 = var10000;
            var1.context = var67;
            throw var2;
         }

         var1.context = var67;
      }
   }
}
