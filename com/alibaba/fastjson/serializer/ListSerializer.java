package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

public final class ListSerializer implements ObjectSerializer {
   public static final ListSerializer instance = new ListSerializer();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      boolean var6;
      if (!var1.out.isEnabled(SerializerFeature.WriteClassName) && !SerializerFeature.isEnabled(var5, SerializerFeature.WriteClassName)) {
         var6 = 0;
      } else {
         var6 = 1;
      }

      SerializeWriter var12 = var1.out;
      Type var11 = null;
      if (var6) {
         var11 = TypeUtils.getCollectionItemType(var4);
      }

      if (var2 == null) {
         var12.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         List var14 = (List)var2;
         if (var14.size() == 0) {
            var12.append("[]");
         } else {
            SerialContext var570 = var1.context;
            var1.setContext(var570, var2, var3, 0);

            Throwable var10000;
            label2872: {
               Iterator var576;
               label2873: {
                  try {
                     if (var12.isEnabled(SerializerFeature.PrettyFormat)) {
                        var12.append('[');
                        var1.incrementIndent();
                        var576 = var14.iterator();
                        break label2873;
                     }
                  } catch (Throwable var568) {
                     var10000 = var568;
                     boolean var10001 = false;
                     break label2872;
                  }

                  int var8;
                  try {
                     var12.append('[');
                     var8 = var14.size();
                  } catch (Throwable var567) {
                     var10000 = var567;
                     boolean var577 = false;
                     break label2872;
                  }

                  for (int var7 = 0; var7 < var8; var7++) {
                     Object var13;
                     try {
                        var13 = var14.get(var7);
                     } catch (Throwable var562) {
                        var10000 = var562;
                        boolean var578 = false;
                        break label2872;
                     }

                     if (var7 != 0) {
                        try {
                           var12.append(',');
                        } catch (Throwable var561) {
                           var10000 = var561;
                           boolean var579 = false;
                           break label2872;
                        }
                     }

                     if (var13 == null) {
                        try {
                           var12.append("null");
                        } catch (Throwable var560) {
                           var10000 = var560;
                           boolean var580 = false;
                           break label2872;
                        }
                     } else {
                        try {
                           var15 = var13.getClass();
                        } catch (Throwable var559) {
                           var10000 = var559;
                           boolean var581 = false;
                           break label2872;
                        }

                        if (var15 == Integer.class) {
                           try {
                              var12.writeInt((Integer)var13);
                           } catch (Throwable var558) {
                              var10000 = var558;
                              boolean var582 = false;
                              break label2872;
                           }
                        } else if (var15 == Long.class) {
                           long var9;
                           try {
                              var9 = (Long)var13;
                           } catch (Throwable var557) {
                              var10000 = var557;
                              boolean var583 = false;
                              break label2872;
                           }

                           if (var6) {
                              try {
                                 var12.writeLong(var9);
                                 var12.write(76);
                              } catch (Throwable var556) {
                                 var10000 = var556;
                                 boolean var584 = false;
                                 break label2872;
                              }
                           } else {
                              try {
                                 var12.writeLong(var9);
                              } catch (Throwable var555) {
                                 var10000 = var555;
                                 boolean var585 = false;
                                 break label2872;
                              }
                           }
                        } else {
                           try {
                              if ((SerializerFeature.DisableCircularReferenceDetect.mask & var5) != 0) {
                                 var1.getObjectWriter(var13.getClass()).write(var1, var13, var7, var11, var5);
                                 continue;
                              }
                           } catch (Throwable var566) {
                              var10000 = var566;
                              boolean var586 = false;
                              break label2872;
                           }

                           try {
                              if (!var12.disableCircularReferenceDetect) {
                                 SerialContext var574 = new SerialContext(var570, var2, var3, 0, 0);
                                 var1.context = var574;
                              }
                           } catch (Throwable var565) {
                              var10000 = var565;
                              boolean var587 = false;
                              break label2872;
                           }

                           try {
                              if (var1.containsReference(var13)) {
                                 var1.writeReference(var13);
                                 continue;
                              }
                           } catch (Throwable var564) {
                              var10000 = var564;
                              boolean var588 = false;
                              break label2872;
                           }

                           try {
                              var575 = var1.getObjectWriter(var13.getClass());
                              if ((SerializerFeature.WriteClassName.mask & var5) != 0 && var575 instanceof JavaBeanSerializer) {
                                 ((JavaBeanSerializer)var575).writeNoneASM(var1, var13, var7, var11, var5);
                                 continue;
                              }
                           } catch (Throwable var563) {
                              var10000 = var563;
                              boolean var589 = false;
                              break label2872;
                           }

                           try {
                              var575.write(var1, var13, var7, var11, var5);
                           } catch (Throwable var554) {
                              var10000 = var554;
                              boolean var590 = false;
                              break label2872;
                           }
                        }
                     }
                  }

                  try {
                     var12.append(']');
                  } catch (Throwable var553) {
                     var10000 = var553;
                     boolean var591 = false;
                     break label2872;
                  }

                  var1.context = var570;
                  return;
               }

               var6 = 0;

               while (true) {
                  Object var16;
                  try {
                     if (!var576.hasNext()) {
                        break;
                     }

                     var16 = var576.next();
                  } catch (Throwable var551) {
                     var10000 = var551;
                     boolean var592 = false;
                     break label2872;
                  }

                  if (var6 != 0) {
                     try {
                        var12.append(',');
                     } catch (Throwable var550) {
                        var10000 = var550;
                        boolean var593 = false;
                        break label2872;
                     }
                  }

                  try {
                     var1.println();
                  } catch (Throwable var549) {
                     var10000 = var549;
                     boolean var594 = false;
                     break label2872;
                  }

                  label2785:
                  if (var16 != null) {
                     try {
                        if (var1.containsReference(var16)) {
                           var1.writeReference(var16);
                           break label2785;
                        }
                     } catch (Throwable var552) {
                        var10000 = var552;
                        boolean var595 = false;
                        break label2872;
                     }

                     try {
                        ObjectSerializer var572 = var1.getObjectWriter(var16.getClass());
                        SerialContext var573 = new SerialContext(var570, var2, var3, 0, 0);
                        var1.context = var573;
                        var572.write(var1, var16, var6, var11, var5);
                     } catch (Throwable var548) {
                        var10000 = var548;
                        boolean var596 = false;
                        break label2872;
                     }
                  } else {
                     try {
                        var1.out.writeNull();
                     } catch (Throwable var547) {
                        var10000 = var547;
                        boolean var597 = false;
                        break label2872;
                     }
                  }

                  var6++;
               }

               try {
                  var1.decrementIdent();
                  var1.println();
                  var12.append(']');
               } catch (Throwable var546) {
                  var10000 = var546;
                  boolean var598 = false;
                  break label2872;
               }

               var1.context = var570;
               return;
            }

            var2 = var10000;
            var1.context = var570;
            throw var2;
         }
      }
   }
}
