package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.collection.ImmutableSortedMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class NodeUtilities {
   public static Node NodeFromJSON(Object var0) throws DatabaseException {
      return NodeFromJSON(var0, PriorityUtilities.NullPriority());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Node NodeFromJSON(Object var0, Node var1) throws DatabaseException {
      Map var4 = var0;
      Node var3 = var1;

      ClassCastException var10000;
      label191: {
         label192: {
            Map var5;
            try {
               if (!(var0 instanceof Map)) {
                  break label192;
               }

               var5 = var0;
            } catch (ClassCastException var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label191;
            }

            try {
               if (var5.containsKey(".priority")) {
                  var1 = PriorityUtilities.parsePriority(var5.get(".priority"));
               }
            } catch (ClassCastException var23) {
               var10000 = var23;
               boolean var38 = false;
               break label191;
            }

            var4 = var0;
            var3 = var1;

            try {
               if (!var5.containsKey(".value")) {
                  break label192;
               }

               var4 = (Map)var5.get(".value");
            } catch (ClassCastException var22) {
               var10000 = var22;
               boolean var39 = false;
               break label191;
            }

            var3 = var1;
         }

         if (var4 == null) {
            try {
               return EmptyNode.Empty();
            } catch (ClassCastException var7) {
               var10000 = var7;
               boolean var54 = false;
            }
         } else {
            label200: {
               try {
                  if (var4 instanceof String) {
                     return new StringNode((String)var4, var3);
                  }
               } catch (ClassCastException var14) {
                  var10000 = var14;
                  boolean var40 = false;
                  break label200;
               }

               try {
                  if (var4 instanceof Long) {
                     return new LongNode((Long)var4, var3);
                  }
               } catch (ClassCastException var21) {
                  var10000 = var21;
                  boolean var41 = false;
                  break label200;
               }

               try {
                  if (var4 instanceof Integer) {
                     return new LongNode((long)((Integer)var4).intValue(), var3);
                  }
               } catch (ClassCastException var13) {
                  var10000 = var13;
                  boolean var42 = false;
                  break label200;
               }

               try {
                  if (var4 instanceof Double) {
                     return new DoubleNode((Double)var4, var3);
                  }
               } catch (ClassCastException var20) {
                  var10000 = var20;
                  boolean var43 = false;
                  break label200;
               }

               try {
                  if (var4 instanceof Boolean) {
                     return new BooleanNode((Boolean)var4, var3);
                  }
               } catch (ClassCastException var12) {
                  var10000 = var12;
                  boolean var44 = false;
                  break label200;
               }

               label199: {
                  try {
                     if (!(var4 instanceof Map) && !(var4 instanceof List)) {
                        break label199;
                     }
                  } catch (ClassCastException var19) {
                     var10000 = var19;
                     boolean var45 = false;
                     break label200;
                  }

                  label194: {
                     label195: {
                        try {
                           if (!(var4 instanceof Map)) {
                              break label195;
                           }

                           var4 = var4;
                           if (var4.containsKey(".sv")) {
                              return new DeferredValueNode(var4, var3);
                           }
                        } catch (ClassCastException var18) {
                           var10000 = var18;
                           boolean var46 = false;
                           break label200;
                        }

                        Iterator var36;
                        try {
                           var31 = new HashMap(var4.size());
                           var36 = var4.keySet().iterator();
                        } catch (ClassCastException var11) {
                           var10000 = var11;
                           boolean var47 = false;
                           break label200;
                        }

                        while (true) {
                           var0 = var31;

                           try {
                              if (!var36.hasNext()) {
                                 break label194;
                              }

                              String var6 = (String)var36.next();
                              if (!var6.startsWith(".")) {
                                 Node var26 = NodeFromJSON(var4.get(var6));
                                 if (!var26.isEmpty()) {
                                    var31.put(ChildKey.fromString(var6), var26);
                                 }
                              }
                           } catch (ClassCastException var17) {
                              var10000 = var17;
                              boolean var48 = false;
                              break label200;
                           }
                        }
                     }

                     try {
                        var35 = (List)var4;
                        var32 = new HashMap(var35.size());
                     } catch (ClassCastException var10) {
                        var10000 = var10;
                        boolean var49 = false;
                        break label200;
                     }

                     int var2 = 0;

                     while (true) {
                        var0 = var32;

                        try {
                           if (var2 >= var35.size()) {
                              break;
                           }

                           StringBuilder var27 = new StringBuilder();
                           var27.append("");
                           var27.append(var2);
                           String var28 = var27.toString();
                           Node var37 = NodeFromJSON(var35.get(var2));
                           if (!var37.isEmpty()) {
                              var32.put(ChildKey.fromString(var28), var37);
                           }
                        } catch (ClassCastException var16) {
                           var10000 = var16;
                           boolean var50 = false;
                           break label200;
                        }

                        var2++;
                     }
                  }

                  try {
                     if (var0.isEmpty()) {
                        return EmptyNode.Empty();
                     }
                  } catch (ClassCastException var15) {
                     var10000 = var15;
                     boolean var51 = false;
                     break label200;
                  }

                  try {
                     return new ChildrenNode(ImmutableSortedMap.Builder.fromMap(var0, ChildrenNode.NAME_ONLY_COMPARATOR), var3);
                  } catch (ClassCastException var9) {
                     var10000 = var9;
                     boolean var52 = false;
                     break label200;
                  }
               }

               try {
                  StringBuilder var29 = new StringBuilder();
                  var29.append("Failed to parse node with class ");
                  var29.append(var4.getClass().toString());
                  DatabaseException var33 = new DatabaseException(var29.toString());
                  throw var33;
               } catch (ClassCastException var8) {
                  var10000 = var8;
                  boolean var53 = false;
               }
            }
         }
      }

      ClassCastException var30 = var10000;
      throw new DatabaseException("Failed to parse node", var30);
   }

   public static int nameAndPriorityCompare(ChildKey var0, Node var1, ChildKey var2, Node var3) {
      int var4 = var1.compareTo(var3);
      return var4 != 0 ? var4 : var0.compareTo(var2);
   }
}
