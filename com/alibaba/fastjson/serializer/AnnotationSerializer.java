package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Map.Entry;

public class AnnotationSerializer implements ObjectSerializer {
   public static AnnotationSerializer instance = new AnnotationSerializer();
   private static volatile Class sun_AnnotationType;
   private static volatile boolean sun_AnnotationType_error;
   private static volatile Method sun_AnnotationType_getInstance;
   private static volatile Method sun_AnnotationType_members;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = var2.getClass().getInterfaces();
      if (var3.length == 1 && var3[0].isAnnotation()) {
         Class var6 = var3[0];
         if (sun_AnnotationType == null && !sun_AnnotationType_error) {
            try {
               sun_AnnotationType = Class.forName("sun.reflect.annotation.AnnotationType");
            } catch (Throwable var54) {
               sun_AnnotationType_error = true;
               throw new JSONException("not support Type Annotation.", var54);
            }
         }

         if (sun_AnnotationType == null) {
            throw new JSONException("not support Type Annotation.");
         } else {
            if (sun_AnnotationType_getInstance == null && !sun_AnnotationType_error) {
               try {
                  sun_AnnotationType_getInstance = sun_AnnotationType.getMethod("getInstance", Class.class);
               } catch (Throwable var53) {
                  sun_AnnotationType_error = true;
                  throw new JSONException("not support Type Annotation.", var53);
               }
            }

            if (sun_AnnotationType_members == null && !sun_AnnotationType_error) {
               try {
                  sun_AnnotationType_members = sun_AnnotationType.getMethod("members");
               } catch (Throwable var52) {
                  sun_AnnotationType_error = true;
                  throw new JSONException("not support Type Annotation.", var52);
               }
            }

            if (sun_AnnotationType_getInstance != null && !sun_AnnotationType_error) {
               label373: {
                  Throwable var10000;
                  label389: {
                     try {
                        var61 = sun_AnnotationType_getInstance;
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var10001 = false;
                        break label389;
                     }

                     var3 = null;

                     label368:
                     try {
                        var62 = var61.invoke(null, var6);
                        break label373;
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var66 = false;
                        break label368;
                     }
                  }

                  Throwable var58 = var10000;
                  sun_AnnotationType_error = true;
                  throw new JSONException("not support Type Annotation.", var58);
               }

               try {
                  var63 = (Map)sun_AnnotationType_members.invoke(var62);
               } catch (Throwable var51) {
                  sun_AnnotationType_error = true;
                  throw new JSONException("not support Type Annotation.", var51);
               }

               JSONObject var65 = new JSONObject(var63.size());

               for (Entry var8 : var63.entrySet()) {
                  label360: {
                     try {
                        var64 = ((Method)var8.getValue()).invoke(var2);
                     } catch (InvocationTargetException | IllegalAccessException var55) {
                        break label360;
                     }

                     var3 = var64;
                  }

                  var65.put((String)var8.getKey(), JSON.toJSON(var3));
               }

               var1.write(var65);
            } else {
               throw new JSONException("not support Type Annotation.");
            }
         }
      }
   }
}
