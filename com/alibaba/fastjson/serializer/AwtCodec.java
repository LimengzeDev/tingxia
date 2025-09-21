package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;
import java.lang.reflect.Type;

public class AwtCodec implements ObjectSerializer, ObjectDeserializer {
   public static final AwtCodec instance = new AwtCodec();

   private Object parseRef(DefaultJSONParser var1, Object var2) {
      JSONLexer var3 = var1.getLexer();
      var3.nextTokenWithColon(4);
      String var4 = var3.stringVal();
      var1.setContext(var1.getContext(), var2);
      var1.addResolveTask(new DefaultJSONParser.ResolveTask(var1.getContext(), var4));
      var1.popContext();
      var1.setResolveStatus(1);
      var3.nextToken(13);
      var1.accept(13);
      return null;
   }

   public static boolean support(Class<?> var0) {
      boolean var1;
      if (var0 != Point.class && var0 != Rectangle.class && var0 != Font.class && var0 != Color.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var4 = var1.lexer;
      if (var4.token() == 8) {
         var4.nextToken(16);
         return null;
      } else if (var4.token() != 12 && var4.token() != 16) {
         throw new JSONException("syntax error");
      } else {
         var4.nextToken();
         Object var6;
         if (var2 == Point.class) {
            var6 = this.parsePoint(var1, var3);
         } else if (var2 == Rectangle.class) {
            var6 = this.parseRectangle(var1);
         } else if (var2 == Color.class) {
            var6 = this.parseColor(var1);
         } else {
            if (var2 != Font.class) {
               StringBuilder var5 = new StringBuilder();
               var5.append("not support awt class : ");
               var5.append(var2);
               throw new JSONException(var5.toString());
            }

            var6 = this.parseFont(var1);
         }

         ParseContext var7 = var1.getContext();
         var1.setContext(var6, var3);
         var1.setContext(var7);
         return (T)var6;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }

   protected Color parseColor(DefaultJSONParser var1) {
      JSONLexer var10 = var1.lexer;
      int var6 = 0;
      int var5 = 0;
      int var4 = 0;
      int var3 = 0;

      while (var10.token() != 13) {
         if (var10.token() != 4) {
            throw new JSONException("syntax error");
         }

         String var11 = var10.stringVal();
         var10.nextTokenWithColon(2);
         if (var10.token() != 2) {
            throw new JSONException("syntax error");
         }

         int var2 = var10.intValue();
         var10.nextToken();
         int var7;
         int var8;
         int var9;
         if (var11.equalsIgnoreCase("r")) {
            var7 = var5;
            var8 = var4;
            var9 = var3;
         } else if (var11.equalsIgnoreCase("g")) {
            var7 = var2;
            var2 = var6;
            var8 = var4;
            var9 = var3;
         } else if (var11.equalsIgnoreCase("b")) {
            var8 = var2;
            var2 = var6;
            var7 = var5;
            var9 = var3;
         } else {
            if (!var11.equalsIgnoreCase("alpha")) {
               StringBuilder var12 = new StringBuilder();
               var12.append("syntax error, ");
               var12.append(var11);
               throw new JSONException(var12.toString());
            }

            var9 = var2;
            var8 = var4;
            var7 = var5;
            var2 = var6;
         }

         var6 = var2;
         var5 = var7;
         var4 = var8;
         var3 = var9;
         if (var10.token() == 16) {
            var10.nextToken(4);
            var6 = var2;
            var5 = var7;
            var4 = var8;
            var3 = var9;
         }
      }

      var10.nextToken();
      return new Color(var6, var5, var4, var3);
   }

   protected Font parseFont(DefaultJSONParser var1) {
      JSONLexer var7 = var1.lexer;
      int var3 = 0;
      String var8 = null;
      int var2 = 0;

      while (var7.token() != 13) {
         if (var7.token() != 4) {
            throw new JSONException("syntax error");
         }

         String var6 = var7.stringVal();
         var7.nextTokenWithColon(2);
         int var4;
         int var5;
         if (var6.equalsIgnoreCase("name")) {
            if (var7.token() != 4) {
               throw new JSONException("syntax error");
            }

            var6 = var7.stringVal();
            var7.nextToken();
            var4 = var3;
            var5 = var2;
         } else if (var6.equalsIgnoreCase("style")) {
            if (var7.token() != 2) {
               throw new JSONException("syntax error");
            }

            var4 = var7.intValue();
            var7.nextToken();
            var5 = var2;
            var6 = var8;
         } else {
            if (!var6.equalsIgnoreCase("size")) {
               StringBuilder var9 = new StringBuilder();
               var9.append("syntax error, ");
               var9.append(var6);
               throw new JSONException(var9.toString());
            }

            if (var7.token() != 2) {
               throw new JSONException("syntax error");
            }

            var5 = var7.intValue();
            var7.nextToken();
            var6 = var8;
            var4 = var3;
         }

         var3 = var4;
         var2 = var5;
         var8 = var6;
         if (var7.token() == 16) {
            var7.nextToken(4);
            var3 = var4;
            var2 = var5;
            var8 = var6;
         }
      }

      var7.nextToken();
      return new Font(var8, var3, var2);
   }

   protected Point parsePoint(DefaultJSONParser var1, Object var2) {
      JSONLexer var8 = var1.lexer;
      int var5 = 0;
      int var4 = 0;

      while (var8.token() != 13) {
         if (var8.token() != 4) {
            throw new JSONException("syntax error");
         }

         String var7 = var8.stringVal();
         if (JSON.DEFAULT_TYPE_KEY.equals(var7)) {
            var1.acceptType("java.awt.Point");
         } else {
            if ("$ref".equals(var7)) {
               return (Point)this.parseRef(var1, var2);
            }

            var8.nextTokenWithColon(2);
            int var3 = var8.token();
            if (var3 == 2) {
               var3 = var8.intValue();
               var8.nextToken();
            } else {
               if (var3 != 3) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("syntax error : ");
                  var10.append(var8.tokenName());
                  throw new JSONException(var10.toString());
               }

               var3 = (int)var8.floatValue();
               var8.nextToken();
            }

            int var6;
            if (var7.equalsIgnoreCase("x")) {
               var6 = var3;
               var3 = var4;
            } else {
               if (!var7.equalsIgnoreCase("y")) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("syntax error, ");
                  var9.append(var7);
                  throw new JSONException(var9.toString());
               }

               var6 = var5;
            }

            var5 = var6;
            var4 = var3;
            if (var8.token() == 16) {
               var8.nextToken(4);
               var5 = var6;
               var4 = var3;
            }
         }
      }

      var8.nextToken();
      return new Point(var5, var4);
   }

   protected Rectangle parseRectangle(DefaultJSONParser var1) {
      JSONLexer var10 = var1.lexer;
      int var6 = 0;
      int var5 = 0;
      int var4 = 0;
      int var3 = 0;

      while (var10.token() != 13) {
         if (var10.token() != 4) {
            throw new JSONException("syntax error");
         }

         String var11 = var10.stringVal();
         var10.nextTokenWithColon(2);
         int var2 = var10.token();
         if (var2 == 2) {
            var2 = var10.intValue();
            var10.nextToken();
         } else {
            if (var2 != 3) {
               throw new JSONException("syntax error");
            }

            var2 = (int)var10.floatValue();
            var10.nextToken();
         }

         int var7;
         int var8;
         int var9;
         if (var11.equalsIgnoreCase("x")) {
            var7 = var5;
            var8 = var4;
            var9 = var3;
         } else if (var11.equalsIgnoreCase("y")) {
            var7 = var2;
            var2 = var6;
            var8 = var4;
            var9 = var3;
         } else if (var11.equalsIgnoreCase("width")) {
            var8 = var2;
            var2 = var6;
            var7 = var5;
            var9 = var3;
         } else {
            if (!var11.equalsIgnoreCase("height")) {
               StringBuilder var13 = new StringBuilder();
               var13.append("syntax error, ");
               var13.append(var11);
               throw new JSONException(var13.toString());
            }

            var9 = var2;
            var8 = var4;
            var7 = var5;
            var2 = var6;
         }

         var6 = var2;
         var5 = var7;
         var4 = var8;
         var3 = var9;
         if (var10.token() == 16) {
            var10.nextToken(4);
            var6 = var2;
            var5 = var7;
            var4 = var8;
            var3 = var9;
         }
      }

      var10.nextToken();
      return new Rectangle(var6, var5, var4, var3);
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      if (var2 == null) {
         var6.writeNull();
      } else {
         if (var2 instanceof Point) {
            var2 = var2;
            var6.writeFieldValue(this.writeClassName(var6, Point.class, '{'), "x", var2.x);
            var6.writeFieldValue(',', "y", var2.y);
         } else if (var2 instanceof Font) {
            Font var9 = (Font)var2;
            var6.writeFieldValue(this.writeClassName(var6, Font.class, '{'), "name", var9.getName());
            var6.writeFieldValue(',', "style", var9.getStyle());
            var6.writeFieldValue(',', "size", var9.getSize());
         } else if (var2 instanceof Rectangle) {
            Rectangle var10 = (Rectangle)var2;
            var6.writeFieldValue(this.writeClassName(var6, Rectangle.class, '{'), "x", var10.x);
            var6.writeFieldValue(',', "y", var10.y);
            var6.writeFieldValue(',', "width", var10.width);
            var6.writeFieldValue(',', "height", var10.height);
         } else {
            if (!(var2 instanceof Color)) {
               StringBuilder var7 = new StringBuilder();
               var7.append("not support awt class : ");
               var7.append(var2.getClass().getName());
               throw new JSONException(var7.toString());
            }

            Color var11 = (Color)var2;
            var6.writeFieldValue(this.writeClassName(var6, Color.class, '{'), "r", var11.getRed());
            var6.writeFieldValue(',', "g", var11.getGreen());
            var6.writeFieldValue(',', "b", var11.getBlue());
            if (var11.getAlpha() > 0) {
               var6.writeFieldValue(',', "alpha", var11.getAlpha());
            }
         }

         var6.write(125);
      }
   }

   protected char writeClassName(SerializeWriter var1, Class<?> var2, char var3) {
      if (var1.isEnabled(SerializerFeature.WriteClassName)) {
         var1.write(123);
         var1.writeFieldName(JSON.DEFAULT_TYPE_KEY);
         var1.writeString(var2.getName());
         var3 = ',';
      }

      return var3;
   }
}
