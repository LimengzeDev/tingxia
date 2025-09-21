package com.alibaba.fastjson;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONScanner;

public class JSONPatch {
   public static Object apply(Object var0, String var1) {
      boolean var5 = isObject(var1);
      boolean var4 = false;
      JSONPatch.Operation[] var12;
      if (var5) {
         JSONPatch.Operation[] var6 = new JSONPatch.Operation[]{JSON.parseObject(var1, JSONPatch.Operation.class)};
         var12 = var6;
      } else {
         var12 = JSON.parseObject(var1, JSONPatch.Operation[].class);
      }

      for (JSONPatch.Operation var13 : var12) {
         JSONPath var9 = JSONPath.compile(var13.path);
         switch (<unrepresentable>.$SwitchMap$com$alibaba$fastjson$JSONPatch$OperationType[var13.type.ordinal()]) {
            case 1:
               var9.patchAdd(var0, var13.value, false);
               break;
            case 2:
               var9.patchAdd(var0, var13.value, true);
               break;
            case 3:
               var9.remove(var0);
               break;
            case 4:
            case 5:
               JSONPath var8 = JSONPath.compile(var13.from);
               Object var7 = var8.eval(var0);
               if (var13.type == JSONPatch.OperationType.move && !var8.remove(var0)) {
                  var0 = new StringBuilder();
                  var0.append("json patch move error : ");
                  var0.append(var13.from);
                  var0.append(" -> ");
                  var0.append(var13.path);
                  throw new JSONException(var0.toString());
               }

               var9.set(var0, var7);
               break;
            case 6:
               var0 = var9.eval(var0);
               if (var0 == null) {
                  if (var13.value == null) {
                     var4 = true;
                  }

                  return var4;
               }

               return var0.equals(var13.value);
         }
      }

      return var0;
   }

   public static String apply(String var0, String var1) {
      return JSON.toJSONString(apply(JSON.parse(var0, Feature.OrderedField), var1));
   }

   private static boolean isObject(String var0) {
      boolean var4 = false;
      if (var0 == null) {
         return false;
      } else {
         int var2 = 0;

         boolean var3;
         while (true) {
            var3 = var4;
            if (var2 >= var0.length()) {
               break;
            }

            char var1 = var0.charAt(var2);
            if (!JSONScanner.isWhitespace(var1)) {
               var3 = var4;
               if (var1 == '{') {
                  var3 = true;
               }
               break;
            }

            var2++;
         }

         return var3;
      }
   }

   @JSONType(
      orders = {"op", "from", "path", "value"}
   )
   public static class Operation {
      public String from;
      public String path;
      @JSONField(
         name = "op"
      )
      public JSONPatch.OperationType type;
      public Object value;
   }

   public static enum OperationType {
      add,
      copy,
      move,
      remove,
      replace,
      test;
      private static final JSONPatch.OperationType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         JSONPatch.OperationType var4 = new JSONPatch.OperationType();
         add = var4;
         JSONPatch.OperationType var2 = new JSONPatch.OperationType();
         remove = var2;
         JSONPatch.OperationType var5 = new JSONPatch.OperationType();
         replace = var5;
         JSONPatch.OperationType var0 = new JSONPatch.OperationType();
         move = var0;
         JSONPatch.OperationType var3 = new JSONPatch.OperationType();
         copy = var3;
         JSONPatch.OperationType var1 = new JSONPatch.OperationType();
         test = var1;
         $VALUES = new JSONPatch.OperationType[]{var4, var2, var5, var0, var3, var1};
      }
   }
}
