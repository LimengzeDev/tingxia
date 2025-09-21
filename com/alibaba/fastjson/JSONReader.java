package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONReaderScanner;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

public class JSONReader implements Closeable {
   private JSONStreamContext context;
   private transient JSONStreamContext lastContext;
   private final DefaultJSONParser parser;

   public JSONReader(DefaultJSONParser var1) {
      this.parser = var1;
   }

   public JSONReader(JSONLexer var1) {
      this(new DefaultJSONParser(var1));
   }

   public JSONReader(Reader var1) {
      this(var1);
   }

   public JSONReader(Reader var1, Feature... var2) {
      this(new JSONReaderScanner(var1));
      int var4 = var2.length;

      for (int var3 = 0; var3 < var4; var3++) {
         this.config(var2[var3], true);
      }
   }

   private void endStructure() {
      JSONStreamContext var2 = this.context;
      this.lastContext = var2;
      var2 = var2.parent;
      this.context = var2;
      if (var2 != null) {
         short var1;
         switch (var2.state) {
            case 1001:
            case 1003:
               var1 = 1002;
               break;
            case 1002:
               var1 = 1003;
               break;
            case 1004:
               var1 = 1005;
               break;
            default:
               var1 = -1;
         }

         if (var1 != -1) {
            this.context.state = var1;
         }
      }
   }

   private void readAfter() {
      int var2 = this.context.state;
      short var1 = 1002;
      switch (var2) {
         case 1001:
         case 1003:
            break;
         case 1002:
            var1 = 1003;
            break;
         case 1004:
            var1 = 1005;
            break;
         case 1005:
            var1 = -1;
            break;
         default:
            StringBuilder var3 = new StringBuilder();
            var3.append("illegal state : ");
            var3.append(var2);
            throw new JSONException(var3.toString());
      }

      if (var1 != -1) {
         this.context.state = var1;
      }
   }

   private void readBefore() {
      int var1 = this.context.state;
      switch (var1) {
         case 1001:
         case 1004:
            break;
         case 1002:
            this.parser.accept(17);
            break;
         case 1003:
            this.parser.accept(16, 18);
            break;
         case 1005:
            this.parser.accept(16);
            break;
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append("illegal state : ");
            var2.append(var1);
            throw new JSONException(var2.toString());
      }
   }

   private void startStructure() {
      switch (this.context.state) {
         case 1001:
         case 1004:
            break;
         case 1002:
            this.parser.accept(17);
            break;
         case 1003:
         case 1005:
            this.parser.accept(16);
            break;
         default:
            StringBuilder var1 = new StringBuilder();
            var1.append("illegal state : ");
            var1.append(this.context.state);
            throw new JSONException(var1.toString());
      }
   }

   @Override
   public void close() {
      this.parser.close();
   }

   public void config(Feature var1, boolean var2) {
      this.parser.config(var1, var2);
   }

   public void endArray() {
      this.parser.accept(15);
      this.endStructure();
   }

   public void endObject() {
      this.parser.accept(13);
      this.endStructure();
   }

   public Locale getLocal() {
      return this.parser.lexer.getLocale();
   }

   public TimeZone getTimzeZone() {
      return this.parser.lexer.getTimeZone();
   }

   public boolean hasNext() {
      if (this.context != null) {
         int var1 = this.parser.lexer.token();
         int var2 = this.context.state;
         boolean var3 = true;
         boolean var4 = true;
         switch (var2) {
            case 1001:
            case 1003:
               if (var1 == 13) {
                  var3 = false;
               }

               return var3;
            case 1002:
            default:
               StringBuilder var5 = new StringBuilder();
               var5.append("illegal state : ");
               var5.append(var2);
               throw new JSONException(var5.toString());
            case 1004:
            case 1005:
               if (var1 != 15) {
                  var3 = var4;
               } else {
                  var3 = false;
               }

               return var3;
         }
      } else {
         throw new JSONException("context is null");
      }
   }

   public int peek() {
      return this.parser.lexer.token();
   }

   public Integer readInteger() {
      Object var1;
      if (this.context == null) {
         var1 = this.parser.parse();
      } else {
         this.readBefore();
         var1 = this.parser.parse();
         this.readAfter();
      }

      return TypeUtils.castToInt(var1);
   }

   public Long readLong() {
      Object var1;
      if (this.context == null) {
         var1 = this.parser.parse();
      } else {
         this.readBefore();
         var1 = this.parser.parse();
         this.readAfter();
      }

      return TypeUtils.castToLong(var1);
   }

   public Object readObject() {
      if (this.context == null) {
         return this.parser.parse();
      } else {
         this.readBefore();
         int var1 = this.context.state;
         Object var2;
         if (var1 != 1001 && var1 != 1003) {
            var2 = this.parser.parse();
         } else {
            var2 = this.parser.parseKey();
         }

         this.readAfter();
         return var2;
      }
   }

   public <T> T readObject(TypeReference<T> var1) {
      return this.readObject(var1.getType());
   }

   public <T> T readObject(Class<T> var1) {
      if (this.context == null) {
         return this.parser.parseObject(var1);
      } else {
         this.readBefore();
         Object var2 = this.parser.parseObject(var1);
         this.parser.handleResovleTask(var2);
         this.readAfter();
         return (T)var2;
      }
   }

   public <T> T readObject(Type var1) {
      if (this.context == null) {
         return this.parser.parseObject(var1);
      } else {
         this.readBefore();
         Object var2 = this.parser.parseObject(var1);
         this.readAfter();
         return (T)var2;
      }
   }

   public Object readObject(Map var1) {
      if (this.context == null) {
         return this.parser.parseObject(var1);
      } else {
         this.readBefore();
         Object var2 = this.parser.parseObject(var1);
         this.readAfter();
         return var2;
      }
   }

   public void readObject(Object var1) {
      if (this.context == null) {
         this.parser.parseObject(var1);
      } else {
         this.readBefore();
         this.parser.parseObject(var1);
         this.readAfter();
      }
   }

   public String readString() {
      Object var1;
      if (this.context == null) {
         var1 = this.parser.parse();
      } else {
         this.readBefore();
         JSONLexer var2 = this.parser.lexer;
         if (this.context.state == 1001 && var2.token() == 18) {
            var1 = var2.stringVal();
            var2.nextToken();
         } else {
            var1 = this.parser.parse();
         }

         this.readAfter();
      }

      return TypeUtils.castToString(var1);
   }

   public void setLocale(Locale var1) {
      this.parser.lexer.setLocale(var1);
   }

   public void setTimzeZone(TimeZone var1) {
      this.parser.lexer.setTimeZone(var1);
   }

   public void startArray() {
      if (this.context == null) {
         this.context = new JSONStreamContext(null, 1004);
      } else {
         this.startStructure();
         this.context = new JSONStreamContext(this.context, 1004);
      }

      this.parser.accept(14);
   }

   public void startObject() {
      if (this.context == null) {
         this.context = new JSONStreamContext(null, 1001);
      } else {
         this.startStructure();
         JSONStreamContext var1 = this.lastContext;
         if (var1 != null && var1.parent == this.context) {
            var1 = this.lastContext;
            this.context = var1;
            if (var1.state != 1001) {
               this.context.state = 1001;
            }
         } else {
            this.context = new JSONStreamContext(this.context, 1001);
         }
      }

      this.parser.accept(12, 18);
   }
}
