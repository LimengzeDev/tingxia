package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

public class EnumDeserializer implements ObjectDeserializer {
   protected final Class<?> enumClass;
   protected long[] enumNameHashCodes;
   protected final Enum[] enums;
   protected final Enum[] ordinalEnums;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public EnumDeserializer(Class<?> var1) {
      this.enumClass = var1;
      this.ordinalEnums = (Enum[])var1.getEnumConstants();
      HashMap var17 = new HashMap();
      int var2 = 0;

      while (true) {
         Enum[] var12 = this.ordinalEnums;
         if (var2 >= var12.length) {
            this.enumNameHashCodes = new long[var17.size()];
            Iterator var35 = var17.keySet().iterator();

            for (int var25 = 0; var35.hasNext(); var25++) {
               Long var22 = (Long)var35.next();
               this.enumNameHashCodes[var25] = var22;
            }

            Arrays.sort(this.enumNameHashCodes);
            this.enums = new Enum[this.enumNameHashCodes.length];
            var2 = 0;

            while (true) {
               long[] var23 = this.enumNameHashCodes;
               if (var2 >= var23.length) {
                  return;
               }

               Enum var24 = (Enum)var17.get(var23[var2]);
               this.enums[var2] = var24;
               var2++;
            }
         }

         Enum var18 = var12[var2];
         String var15 = var18.name();
         String var13 = null;

         JSONField var14;
         label109: {
            int var3;
            String var16;
            label108: {
               label121: {
                  try {
                     var33 = TypeUtils.getAnnotation(var1.getField(var15), JSONField.class);
                  } catch (Exception var21) {
                     var33 = var13;
                     break label121;
                  }

                  var13 = var15;
                  var14 = var33;
                  if (var33 == null) {
                     break label109;
                  }

                  try {
                     var16 = var33.name();
                  } catch (Exception var20) {
                     boolean var10001 = false;
                     break label121;
                  }

                  var13 = var15;
                  var14 = var33;
                  if (var16 == null) {
                     break label109;
                  }

                  try {
                     var3 = var16.length();
                     break label108;
                  } catch (Exception var19) {
                     boolean var38 = false;
                  }
               }

               var14 = var33;
               var13 = var15;
               break label109;
            }

            var13 = var15;
            var14 = var33;
            if (var3 > 0) {
               var13 = var16;
               var14 = var33;
            }
         }

         int var27 = 0;
         long var8 = -3750763034362895579L;
         long var6 = -3750763034362895579L;

         while (var27 < var13.length()) {
            char var5 = var13.charAt(var27);
            long var10 = (long)var5;
            int var4 = var5;
            if (var5 >= 'A') {
               var4 = var5;
               if (var5 <= 'Z') {
                  var4 = var5 + ' ';
               }
            }

            var6 = ((long)var4 ^ var6) * 1099511628211L;
            var27++;
            var8 = (var10 ^ var8) * 1099511628211L;
         }

         var17.put(var8, var18);
         if (var8 != var6) {
            var17.put(var6, var18);
         }

         int var29 = var2;
         if (var14 != null) {
            String[] var34 = var14.alternateNames();
            int var31 = var34.length;
            var27 = 0;

            while (true) {
               var29 = var2;
               if (var27 >= var31) {
                  break;
               }

               var13 = var34[var27];
               var29 = 0;

               long var32;
               for (var32 = -3750763034362895579L; var29 < var13.length(); var29++) {
                  var32 = (var32 ^ (long)var13.charAt(var29)) * 1099511628211L;
               }

               if (var32 != var8 && var32 != var6) {
                  var17.put(var32, var18);
               }

               var27++;
            }
         }

         var2 = var29 + 1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONException var55;
      label142: {
         label141: {
            int var4;
            JSONLexer var15;
            try {
               var15 = var1.lexer;
               var4 = var15.token();
            } catch (JSONException var38) {
               var55 = var38;
               boolean var56 = false;
               break label142;
            } catch (Exception var39) {
               var55 = var39;
               boolean var10001 = false;
               break label141;
            }

            label138:
            if (var4 == 2) {
               try {
                  var4 = var15.intValue();
                  var15.nextToken(16);
               } catch (JSONException var20) {
                  var55 = var20;
                  boolean var58 = false;
                  break label142;
               } catch (Exception var21) {
                  var55 = var21;
                  boolean var57 = false;
                  break label138;
               }

               if (var4 >= 0) {
                  try {
                     Enum[] var40 = this.ordinalEnums;
                     if (var4 < var40.length) {
                        return (T)var40[var4];
                     }
                  } catch (JSONException var18) {
                     var55 = var18;
                     boolean var60 = false;
                     break label142;
                  } catch (Exception var19) {
                     var55 = var19;
                     boolean var59 = false;
                     break label138;
                  }
               }

               try {
                  StringBuilder var47 = new StringBuilder();
                  var47.append("parse enum ");
                  var47.append(this.enumClass.getName());
                  var47.append(" error, value : ");
                  var47.append(var4);
                  JSONException var41 = new JSONException(var47.toString());
                  throw var41;
               } catch (JSONException var16) {
                  var55 = var16;
                  boolean var62 = false;
                  break label142;
               } catch (Exception var17) {
                  var55 = var17;
                  boolean var61 = false;
               }
            } else {
               label137:
               if (var4 == 4) {
                  try {
                     var3 = var15.stringVal();
                     var15.nextToken(16);
                     if (var3.length() == 0) {
                        return null;
                     }
                  } catch (JSONException var32) {
                     var55 = var32;
                     boolean var64 = false;
                     break label142;
                  } catch (Exception var33) {
                     var55 = var33;
                     boolean var63 = false;
                     break label137;
                  }

                  var4 = 0;
                  long var9 = -3750763034362895579L;
                  long var7 = -3750763034362895579L;

                  while (true) {
                     char var6;
                     try {
                        if (var4 >= var3.length()) {
                           break;
                        }

                        var6 = var3.charAt(var4);
                     } catch (JSONException var30) {
                        var55 = var30;
                        boolean var66 = false;
                        break label142;
                     } catch (Exception var31) {
                        var55 = var31;
                        boolean var65 = false;
                        break label137;
                     }

                     long var13 = (long)var6;
                     int var5 = var6;
                     if (var6 >= 'A') {
                        var5 = var6;
                        if (var6 <= 'Z') {
                           var5 = var6 + ' ';
                        }
                     }

                     long var11 = (long)var5;
                     var9 = (var9 ^ var13) * 1099511628211L;
                     var7 = (var7 ^ var11) * 1099511628211L;
                     var4++;
                  }

                  try {
                     var48 = this.getEnumByHashCode(var9);
                  } catch (JSONException var28) {
                     var55 = var28;
                     boolean var68 = false;
                     break label142;
                  } catch (Exception var29) {
                     var55 = var29;
                     boolean var67 = false;
                     break label137;
                  }

                  Enum var42 = var48;
                  if (var48 == null) {
                     var42 = var48;
                     if (var7 != var9) {
                        try {
                           var42 = this.getEnumByHashCode(var7);
                        } catch (JSONException var26) {
                           var55 = var26;
                           boolean var70 = false;
                           break label142;
                        } catch (Exception var27) {
                           var55 = var27;
                           boolean var69 = false;
                           break label137;
                        }
                     }
                  }

                  if (var42 != null) {
                     return (T)var42;
                  }

                  try {
                     if (!var15.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                        return (T)var42;
                     }
                  } catch (JSONException var24) {
                     var55 = var24;
                     boolean var72 = false;
                     break label142;
                  } catch (Exception var25) {
                     var55 = var25;
                     boolean var71 = false;
                     break label137;
                  }

                  try {
                     StringBuilder var43 = new StringBuilder();
                     var43.append("not match enum value, ");
                     var43.append(this.enumClass.getName());
                     var43.append(" : ");
                     var43.append(var3);
                     JSONException var49 = new JSONException(var43.toString());
                     throw var49;
                  } catch (JSONException var22) {
                     var55 = var22;
                     boolean var74 = false;
                     break label142;
                  } catch (Exception var23) {
                     var55 = var23;
                     boolean var73 = false;
                  }
               } else if (var4 == 8) {
                  try {
                     var15.nextToken(16);
                     return null;
                  } catch (JSONException var34) {
                     var55 = var34;
                     boolean var76 = false;
                     break label142;
                  } catch (Exception var35) {
                     var55 = var35;
                     boolean var75 = false;
                  }
               } else {
                  try {
                     Object var46 = var1.parse();
                     StringBuilder var50 = new StringBuilder();
                     var50.append("parse enum ");
                     var50.append(this.enumClass.getName());
                     var50.append(" error, value : ");
                     var50.append(var46);
                     JSONException var52 = new JSONException(var50.toString());
                     throw var52;
                  } catch (JSONException var36) {
                     var55 = var36;
                     boolean var78 = false;
                     break label142;
                  } catch (Exception var37) {
                     var55 = var37;
                     boolean var77 = false;
                  }
               }
            }
         }

         Exception var44 = var55;
         throw new JSONException(var44.getMessage(), var44);
      }

      JSONException var45 = var55;
      throw var45;
   }

   public Enum getEnumByHashCode(long var1) {
      if (this.enums == null) {
         return null;
      } else {
         int var3 = Arrays.binarySearch(this.enumNameHashCodes, var1);
         return var3 < 0 ? null : this.enums[var3];
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   public Enum<?> valueOf(int var1) {
      return this.ordinalEnums[var1];
   }
}
