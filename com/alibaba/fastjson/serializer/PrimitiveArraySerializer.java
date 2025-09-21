package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class PrimitiveArraySerializer implements ObjectSerializer {
   public static PrimitiveArraySerializer instance = new PrimitiveArraySerializer();

   @Override
   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var15 = var1.out;
      if (var2 == null) {
         var15.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         boolean var14 = var2 instanceof int[];
         byte var11 = 0;
         byte var9 = 0;
         byte var10 = 0;
         byte var13 = 0;
         var5 = 0;
         byte var12 = 0;
         if (var14) {
            var2 = var2;
            var15.write(91);

            for (int var27 = var12; var27 < var2.length; var27++) {
               if (var27 != 0) {
                  var15.write(44);
               }

               var15.writeInt(var2[var27]);
            }

            var15.write(93);
         } else if (var2 instanceof short[]) {
            short[] var20 = (short[])var2;
            var15.write(91);

            for (int var26 = var11; var26 < var20.length; var26++) {
               if (var26 != 0) {
                  var15.write(44);
               }

               var15.writeInt(var20[var26]);
            }

            var15.write(93);
         } else if (var2 instanceof long[]) {
            long[] var19 = (long[])var2;
            var15.write(91);

            for (int var25 = var9; var25 < var19.length; var25++) {
               if (var25 != 0) {
                  var15.write(44);
               }

               var15.writeLong(var19[var25]);
            }

            var15.write(93);
         } else if (var2 instanceof boolean[]) {
            boolean[] var18 = (boolean[])var2;
            var15.write(91);

            for (int var24 = var10; var24 < var18.length; var24++) {
               if (var24 != 0) {
                  var15.write(44);
               }

               var15.write(var18[var24]);
            }

            var15.write(93);
         } else if (var2 instanceof float[]) {
            float[] var17 = (float[])var2;
            var15.write(91);

            for (int var23 = var13; var23 < var17.length; var23++) {
               if (var23 != 0) {
                  var15.write(44);
               }

               float var8 = var17[var23];
               if (Float.isNaN(var8)) {
                  var15.writeNull();
               } else {
                  var15.append(Float.toString(var8));
               }
            }

            var15.write(93);
         } else if (var2 instanceof double[]) {
            double[] var16 = (double[])var2;
            var15.write(91);

            for (; var5 < var16.length; var5++) {
               if (var5 != 0) {
                  var15.write(44);
               }

               double var6 = var16[var5];
               if (Double.isNaN(var6)) {
                  var15.writeNull();
               } else {
                  var15.append(Double.toString(var6));
               }
            }

            var15.write(93);
         } else if (var2 instanceof byte[]) {
            var15.writeByteArray((byte[])var2);
         } else {
            var15.writeString((char[])var2);
         }
      }
   }
}
