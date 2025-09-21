package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public class ArrayListTypeFieldDeserializer extends FieldDeserializer {
   private ObjectDeserializer deserializer;
   private int itemFastMatchToken;
   private final Type itemType;

   public ArrayListTypeFieldDeserializer(ParserConfig var1, Class<?> var2, FieldInfo var3) {
      super(var2, var3);
      if (var3.fieldType instanceof ParameterizedType) {
         Type var5 = ((ParameterizedType)var3.fieldType).getActualTypeArguments()[0];
         Type var4 = var5;
         if (var5 instanceof WildcardType) {
            Type[] var6 = ((WildcardType)var5).getUpperBounds();
            var4 = var5;
            if (var6.length == 1) {
               var4 = var6[0];
            }
         }

         this.itemType = var4;
      } else {
         this.itemType = Object.class;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 14;
   }

   public final void parseArray(DefaultJSONParser var1, Type var2, Collection var3) {
      byte var5;
      ObjectDeserializer var31;
      Type var34;
      Type var11 = this.itemType;
      ObjectDeserializer var10 = this.deserializer;
      boolean var7 = var2 instanceof ParameterizedType;
      var5 = 0;
      label135:
      if (var7) {
         var7 = var11 instanceof TypeVariable;
         ParameterizedType var12 = null;
         var31 = null;
         if (var7) {
            TypeVariable var9 = (TypeVariable)var11;
            var12 = (ParameterizedType)var2;
            Class var17 = var31;
            if (var12.getRawType() instanceof Class) {
               var17 = (Class)var12.getRawType();
            }

            int var4;
            label130: {
               if (var17 != null) {
                  int var6 = var17.getTypeParameters().length;

                  for (var4 = 0; var4 < var6; var4++) {
                     if (var17.getTypeParameters()[var4].getName().equals(var9.getName())) {
                        break label130;
                     }
                  }
               }

               var4 = -1;
            }

            var34 = var11;
            var31 = var10;
            if (var4 == -1) {
               break label135;
            }

            var34 = var12.getActualTypeArguments()[var4];
            var31 = var10;
            var2 = var34;
            if (!var34.equals(this.itemType)) {
               var31 = var1.getConfig().getDeserializer(var34);
               var2 = var34;
            }
         } else {
            var34 = var11;
            var31 = var10;
            if (!(var11 instanceof ParameterizedType)) {
               break label135;
            }

            ParameterizedType var13 = (ParameterizedType)var11;
            Type[] var14 = var13.getActualTypeArguments();
            var34 = var11;
            var31 = var10;
            if (var14.length != 1) {
               break label135;
            }

            var34 = var11;
            var31 = var10;
            if (!(var14[0] instanceof TypeVariable)) {
               break label135;
            }

            TypeVariable var32 = (TypeVariable)var14[0];
            ParameterizedType var15 = (ParameterizedType)var2;
            Class var19 = var12;
            if (var15.getRawType() instanceof Class) {
               var19 = (Class)var15.getRawType();
            }

            int var24;
            label118: {
               if (var19 != null) {
                  int var28 = var19.getTypeParameters().length;

                  for (var24 = 0; var24 < var28; var24++) {
                     if (var19.getTypeParameters()[var24].getName().equals(var32.getName())) {
                        break label118;
                     }
                  }
               }

               var24 = -1;
            }

            var34 = var11;
            var31 = var10;
            if (var24 == -1) {
               break label135;
            }

            var14[0] = var15.getActualTypeArguments()[var24];
            var2 = TypeReference.intern(new ParameterizedTypeImpl(var14, var13.getOwnerType(), var13.getRawType()));
            var31 = var10;
         }

         var34 = var2;
      } else {
         var34 = var11;
         var31 = var10;
         if (var11 instanceof TypeVariable) {
            var34 = var11;
            var31 = var10;
            if (var2 instanceof Class) {
               Class var20 = (Class)var2;
               TypeVariable var38 = (TypeVariable)var11;
               var20.getTypeParameters();
               int var29 = var20.getTypeParameters().length;
               int var25 = 0;

               while (true) {
                  var34 = var11;
                  var31 = var10;
                  if (var25 >= var29) {
                     break;
                  }

                  TypeVariable var33 = var20.getTypeParameters()[var25];
                  if (var33.getName().equals(var38.getName())) {
                     Type[] var21 = var33.getBounds();
                     var34 = var11;
                     var31 = var10;
                     if (var21.length == 1) {
                        var34 = var21[0];
                        var31 = var10;
                     }
                     break;
                  }

                  var25++;
               }
            }
         }
      }

      JSONLexer var36 = var1.lexer;
      int var26 = var36.token();
      if (var26 == 14) {
         ObjectDeserializer var22 = var31;
         if (var31 == null) {
            var22 = var1.getConfig().getDeserializer(var34);
            this.deserializer = var22;
            this.itemFastMatchToken = var22.getFastMatchToken();
         }

         var36.nextToken(this.itemFastMatchToken);
         var26 = var5;

         while (true) {
            if (var36.isEnabled(Feature.AllowArbitraryCommas)) {
               while (var36.token() == 16) {
                  var36.nextToken();
               }
            }

            if (var36.token() == 15) {
               var36.nextToken(16);
               break;
            }

            var3.add(var22.deserialze(var1, var34, var26));
            var1.checkListResolve(var3);
            if (var36.token() == 16) {
               var36.nextToken(this.itemFastMatchToken);
            }

            var26++;
         }
      } else if (var26 == 4 && this.fieldInfo.unwrapped) {
         String var16 = var36.stringVal();
         var36.nextToken();
         new DefaultJSONParser(var16).parseArray(var3);
      } else {
         ObjectDeserializer var23 = var31;
         if (var31 == null) {
            var23 = var1.getConfig().getDeserializer(var34);
            this.deserializer = var23;
         }

         var3.add(var23.deserialze(var1, var34, 0));
         var1.checkListResolve(var3);
      }
   }

   @Override
   public void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4) {
      JSONLexer var6 = var1.lexer;
      int var5 = var6.token();
      if (var5 == 8 || var5 == 4 && var6.stringVal().length() == 0) {
         if (var2 == null) {
            var4.put(this.fieldInfo.name, null);
         } else {
            this.setValue(var2, null);
         }
      } else {
         ArrayList var8 = new ArrayList();
         ParseContext var7 = var1.getContext();
         var1.setContext(var7, var2, this.fieldInfo.name);
         this.parseArray(var1, var3, var8);
         var1.setContext(var7);
         if (var2 == null) {
            var4.put(this.fieldInfo.name, var8);
         } else {
            this.setValue(var2, var8);
         }
      }
   }
}
