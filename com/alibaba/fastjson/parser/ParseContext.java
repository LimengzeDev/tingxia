package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

public class ParseContext {
   public final Object fieldName;
   public final int level;
   public Object object;
   public final ParseContext parent;
   private transient String path;
   public Type type;

   public ParseContext(ParseContext var1, Object var2, Object var3) {
      this.parent = var1;
      this.object = var2;
      this.fieldName = var3;
      int var4;
      if (var1 == null) {
         var4 = 0;
      } else {
         var4 = var1.level + 1;
      }

      this.level = var4;
   }

   @Override
   public String toString() {
      if (this.path == null) {
         if (this.parent == null) {
            this.path = "$";
         } else if (this.fieldName instanceof Integer) {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.parent.toString());
            var1.append("[");
            var1.append(this.fieldName);
            var1.append("]");
            this.path = var1.toString();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.parent.toString());
            var2.append(".");
            var2.append(this.fieldName);
            this.path = var2.toString();
         }
      }

      return this.path;
   }
}
