package com.just.agentweb;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class JsCallJava {
   private static final String[] IGNORE_UNSAFE_METHODS = new String[]{"getClass", "hashCode", "notify", "notifyAll", "equals", "toString", "wait"};
   private static final String KEY_ARGS = "args";
   private static final String KEY_METHOD = "method";
   private static final String KEY_OBJ = "obj";
   private static final String KEY_TYPES = "types";
   private static final String MSG_PROMPT_HEADER = "AgentWeb:";
   private static final String RETURN_RESULT_FORMAT = "{\"CODE\": %d, \"result\": %s}";
   private static final String TAG = "JsCallJava";
   private Object mInterfaceObj;
   private String mInterfacedName;
   private HashMap<String, Method> mMethodsMap;
   private String mPreloadInterfaceJs;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public JsCallJava(Object var1, String var2) {
      Exception var10000;
      label58: {
         label63: {
            int var4;
            try {
               if (TextUtils.isEmpty(var2)) {
                  break label63;
               }

               this.mInterfaceObj = var1;
               this.mInterfacedName = var2;
               HashMap var12 = new HashMap();
               this.mMethodsMap = var12;
               var16 = this.mInterfaceObj.getClass().getMethods();
               var1 = new StringBuilder("javascript:(function(b){console.log(\"");
               var1.append(this.mInterfacedName);
               var1.append(
                  " init begin\");var a={queue:[],callback:function(){var d=Array.prototype.slice.call(arguments,0);var c=d.shift();var e=d.shift();this.queue[c].apply(this,d);if(!e){delete this.queue[c]}}};"
               );
               var4 = var16.length;
            } catch (Exception var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label58;
            }

            for (int var3 = 0; var3 < var4; var3++) {
               Method var5 = var16[var3];

               String var19;
               try {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("method:");
                  var6.append(var5);
                  Log.i("Info", var6.toString());
                  var19 = this.genJavaMethodSign(var5);
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var20 = false;
                  break label58;
               }

               if (var19 != null) {
                  try {
                     this.mMethodsMap.put(var19, var5);
                     var1.append(String.format("a.%s=", var5.getName()));
                  } catch (Exception var9) {
                     var10000 = var9;
                     boolean var21 = false;
                     break label58;
                  }
               }
            }

            try {
               var1.append("function(){var f=Array.prototype.slice.call(arguments,0);if(f.length<1){throw\"");
               var1.append(this.mInterfacedName);
               var1.append(
                  " call result, message:miss method name\"}var e=[];for(var h=1;h<f.length;h++){var c=f[h];var j=typeof c;e[e.length]=j;if(j==\"function\"){var d=a.queue.length;a.queue[d]=c;f[h]=d}}var k = new Date().getTime();var l = f.shift();var m=prompt('"
               );
               var1.append("AgentWeb:");
               var1.append("'+JSON.stringify(");
               StringBuilder var17 = new StringBuilder();
               var17.append("'");
               var17.append(this.mInterfacedName);
               var17.append("'");
               var1.append(promptMsgFormat(var17.toString(), "l", "e", "f"));
               var1.append("));console.log(\"invoke \"+l+\", time: \"+(new Date().getTime()-k));var g=JSON.parse(m);if(g.CODE!=200){throw\"");
               var1.append(this.mInterfacedName);
               var1.append(
                  " call result, CODE:\"+g.CODE+\", message:\"+g.result}return g.result};Object.getOwnPropertyNames(a).forEach(function(d){var c=a[d];if(typeof c===\"function\"&&d!==\"callback\"){a[d]=function(){return c.apply(a,[d].concat(Array.prototype.slice.call(arguments,0)))}}});b."
               );
               var1.append(this.mInterfacedName);
               var1.append("=a;console.log(\"");
               var1.append(this.mInterfacedName);
               var1.append(" init end\")})(window)");
               this.mPreloadInterfaceJs = var1.toString();
               var1.setLength(0);
               return;
            } catch (Exception var8) {
               var10000 = var8;
               boolean var22 = false;
               break label58;
            }
         }

         try {
            Exception var15 = new Exception("injected name can not be null");
            throw var15;
         } catch (Exception var7) {
            var10000 = var7;
            boolean var23 = false;
         }
      }

      Exception var14 = var10000;
      if (LogUtils.isDebug()) {
         StringBuilder var18 = new StringBuilder();
         var18.append("init js result:");
         var18.append(var14.getMessage());
         Log.e("JsCallJava", var18.toString());
      }
   }

   private String genJavaMethodSign(Method var1) {
      String var5 = var1.getName();
      Class[] var6 = var1.getParameterTypes();
      String[] var7 = IGNORE_UNSAFE_METHODS;
      int var4 = var7.length;
      byte var3 = 0;

      for (int var2 = 0; var2 < var4; var2++) {
         if (var7[var2].equals(var5)) {
            if (LogUtils.isDebug()) {
               StringBuilder var8 = new StringBuilder();
               var8.append("method(");
               var8.append(var5);
               var8.append(") is unsafe, will be pass");
               Log.w("JsCallJava", var8.toString());
            }

            return null;
         }
      }

      var4 = var6.length;
      int var11 = var3;

      for (var9 = var5; var11 < var4; var11++) {
         Class var13 = var6[var11];
         String var10;
         StringBuilder var14;
         if (var13 == String.class) {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_S";
         } else if (var13 == int.class || var13 == long.class || var13 == float.class || var13 == double.class) {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_N";
         } else if (var13 == boolean.class) {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_B";
         } else if (var13 == JSONObject.class) {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_O";
         } else if (var13 == JsCallback.class) {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_F";
         } else {
            var14 = new StringBuilder();
            var14.append(var9);
            var10 = "_P";
         }

         var14.append(var10);
         var9 = var14.toString();
      }

      return var9;
   }

   static String getInterfacedName(JSONObject var0) {
      return var0.optString("obj");
   }

   static JSONObject getMsgJSONObject(String var0) {
      String var1 = var0.substring(9);

      try {
         var3 = new JSONObject(var1);
      } catch (JSONException var2) {
         var2.printStackTrace();
         var3 = new JSONObject();
      }

      return var3;
   }

   private String getReturn(JSONObject var1, int var2, Object var3, long var4) {
      if (var3 == null) {
         var3 = "null";
      } else if (var3 instanceof String) {
         var3 = "\"".concat(String.valueOf(var3.replace("\"", "\\\""))).concat("\"");
      } else {
         var3 = String.valueOf(var3);
      }

      String var6 = String.format("{\"CODE\": %d, \"result\": %s}", var2, var3);
      if (LogUtils.isDebug()) {
         StringBuilder var8 = new StringBuilder();
         var8.append("call time: ");
         var8.append(SystemClock.uptimeMillis() - var4);
         var8.append(", request: ");
         var8.append(var1);
         var8.append(", result:");
         var8.append(var6);
         Log.d("JsCallJava", var8.toString());
      }

      return var6;
   }

   static boolean isSafeWebViewCallMsg(String var0) {
      return var0.startsWith("AgentWeb:");
   }

   private static String promptMsgFormat(String var0, String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("{");
      var4.append("obj");
      var4.append(":");
      var4.append(var0);
      var4.append(",");
      var4.append("method");
      var4.append(":");
      var4.append(var1);
      var4.append(",");
      var4.append("types");
      var4.append(":");
      var4.append(var2);
      var4.append(",");
      var4.append("args");
      var4.append(":");
      var4.append(var3);
      var4.append("}");
      return var4.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public String call(WebView var1, JSONObject var2) {
      long var6;
      if (LogUtils.isDebug()) {
         var6 = SystemClock.uptimeMillis();
      } else {
         var6 = 0L;
      }

      String var39;
      if (var2 != null) {
         Exception var10000;
         label204: {
            int var5;
            String var9;
            Object[] var12;
            JSONArray var13;
            JSONArray var14;
            try {
               var9 = var2.getString("method");
               var14 = var2.getJSONArray("types");
               var13 = var2.getJSONArray("args");
               var5 = var14.length();
               var12 = new Object[var5];
            } catch (Exception var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label204;
            }

            int var4 = 0;

            int var3;
            for (var3 = 0; var4 < var5; var4++) {
               boolean var8;
               String var15;
               try {
                  var15 = var14.optString(var4);
                  var8 = "string".equals(var15);
               } catch (Exception var28) {
                  var10000 = var28;
                  boolean var54 = false;
                  break label204;
               }

               StringBuilder var10 = null;
               StringBuilder var11 = null;
               if (var8) {
                  label187: {
                     label186: {
                        try {
                           var10 = new StringBuilder();
                           var10.append(var9);
                           var10.append("_S");
                           var10 = var10.toString();
                           if (var13.isNull(var4)) {
                              break label186;
                           }
                        } catch (Exception var33) {
                           var10000 = var33;
                           boolean var55 = false;
                           break label204;
                        }

                        try {
                           var9 = var13.getString(var4);
                           break label187;
                        } catch (Exception var27) {
                           var10000 = var27;
                           boolean var56 = false;
                           break label204;
                        }
                     }

                     var9 = var11;
                  }

                  var12[var4] = var9;
                  var9 = (String)var10;
               } else {
                  label206: {
                     try {
                        if ("number".equals(var15)) {
                           var10 = new StringBuilder();
                           var10.append(var9);
                           var10.append("_N");
                           var9 = var10.toString();
                           break label206;
                        }
                     } catch (Exception var32) {
                        var10000 = var32;
                        boolean var57 = false;
                        break label204;
                     }

                     try {
                        if ("boolean".equals(var15)) {
                           var10 = new StringBuilder();
                           var10.append(var9);
                           var10.append("_B");
                           var9 = var10.toString();
                           var12[var4] = var13.getBoolean(var4);
                           continue;
                        }
                     } catch (Exception var31) {
                        var10000 = var31;
                        boolean var58 = false;
                        break label204;
                     }

                     label207: {
                        label165: {
                           label164: {
                              try {
                                 if (!"object".equals(var15)) {
                                    break label165;
                                 }

                                 var11 = new StringBuilder();
                                 var11.append(var9);
                                 var11.append("_O");
                                 var11 = var11.toString();
                                 if (var13.isNull(var4)) {
                                    break label164;
                                 }
                              } catch (Exception var30) {
                                 var10000 = var30;
                                 boolean var59 = false;
                                 break label204;
                              }

                              try {
                                 var42 = var13.getJSONObject(var4);
                                 break label207;
                              } catch (Exception var26) {
                                 var10000 = var26;
                                 boolean var60 = false;
                                 break label204;
                              }
                           }

                           var42 = var10;
                           break label207;
                        }

                        try {
                           if ("function".equals(var15)) {
                              var10 = new StringBuilder();
                              var10.append(var9);
                              var10.append("_F");
                              var9 = var10.toString();
                              var12[var4] = new JsCallback(var1, this.mInterfacedName, var13.getInt(var4));
                              continue;
                           }
                        } catch (Exception var29) {
                           var10000 = var29;
                           boolean var61 = false;
                           break label204;
                        }

                        try {
                           var10 = new StringBuilder();
                           var10.append(var9);
                           var10.append("_P");
                           var9 = var10.toString();
                           continue;
                        } catch (Exception var25) {
                           var10000 = var25;
                           boolean var62 = false;
                           break label204;
                        }
                     }

                     var12[var4] = var42;
                     var9 = (String)var11;
                     continue;
                  }

                  var3 = var3 * 10 + var4 + 1;
               }
            }

            try {
               var35 = this.mMethodsMap.get(var9);
            } catch (Exception var24) {
               var10000 = var24;
               boolean var63 = false;
               break label204;
            }

            if (var35 == null) {
               try {
                  StringBuilder var36 = new StringBuilder();
                  var36.append("not found method(");
                  var36.append(var9);
                  var36.append(") with valid parameters");
                  return this.getReturn(var2, 500, var36.toString(), var6);
               } catch (Exception var17) {
                  var10000 = var17;
                  boolean var64 = false;
               }
            } else {
               label137: {
                  if (var3 > 0) {
                     Class[] var51;
                     try {
                        var51 = var35.getParameterTypes();
                     } catch (Exception var21) {
                        var10000 = var21;
                        boolean var65 = false;
                        break label137;
                     }

                     while (var3 > 0) {
                        try {
                           var4 = var3 - var3 / 10 * 10 - 1;
                        } catch (Exception var20) {
                           var10000 = var20;
                           boolean var66 = false;
                           break label137;
                        }

                        Class var43 = var51[var4];

                        label211: {
                           try {
                              if (var43 == int.class) {
                                 var12[var4] = var13.getInt(var4);
                                 break label211;
                              }
                           } catch (Exception var23) {
                              var10000 = var23;
                              boolean var67 = false;
                              break label137;
                           }

                           try {
                              if (var43 == long.class) {
                                 var12[var4] = Long.parseLong(var13.getString(var4));
                                 break label211;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              boolean var68 = false;
                              break label137;
                           }

                           try {
                              var12[var4] = var13.getDouble(var4);
                           } catch (Exception var19) {
                              var10000 = var19;
                              boolean var69 = false;
                              break label137;
                           }
                        }

                        try {
                           var3 /= 10;
                        } catch (Exception var18) {
                           var10000 = var18;
                           boolean var70 = false;
                           break label137;
                        }
                     }
                  }

                  try {
                     return this.getReturn(var2, 200, var35.invoke(this.mInterfaceObj, var12), var6);
                  } catch (Exception var16) {
                     var10000 = var16;
                     boolean var71 = false;
                  }
               }
            }
         }

         Exception var37 = var10000;
         LogUtils.safeCheckCrash("JsCallJava", "call", var37);
         String var38;
         StringBuilder var44;
         if (var37.getCause() != null) {
            var44 = new StringBuilder();
            var44.append("method execute result:");
            var38 = var37.getCause().getMessage();
         } else {
            var44 = new StringBuilder();
            var44.append("method execute result:");
            var38 = var37.getMessage();
         }

         var44.append(var38);
         var39 = var44.toString();
      } else {
         var39 = "call data empty";
      }

      return this.getReturn(var2, 500, var39, var6);
   }

   public String getPreloadInterfaceJs() {
      return this.mPreloadInterfaceJs;
   }
}
