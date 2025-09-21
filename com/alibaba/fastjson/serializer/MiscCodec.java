package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

public class MiscCodec implements ObjectSerializer, ObjectDeserializer {
   private static boolean FILE_RELATIVE_PATH_SUPPORT = "true".equals(IOUtils.getStringProperty("fastjson.deserializer.fileRelativePathSupport"));
   public static final MiscCodec instance = new MiscCodec();
   private static Method method_paths_get;
   private static boolean method_paths_get_error = false;

   private static String toString(Node var0) {
      try {
         Transformer var2 = TransformerFactory.newInstance().newTransformer();
         DOMSource var1 = new DOMSource(var0);
         StringWriter var5 = new StringWriter();
         StreamResult var3 = new StreamResult(var5);
         var2.transform(var1, var3);
         return var5.toString();
      } catch (TransformerException var4) {
         throw new JSONException("xml node to string error", var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;
      var3 = null;
      int var4 = 0;
      if (var2 == InetSocketAddress.class) {
         if (var5.token() == 8) {
            var5.nextToken();
            return null;
         } else {
            var1.accept(12);
            InetAddress var29 = (InetAddress)var3;

            while (true) {
               var3 = var5.stringVal();
               var5.nextToken(17);
               if (var3.equals("address")) {
                  var1.accept(17);
                  var29 = var1.parseObject(InetAddress.class);
               } else if (var3.equals("port")) {
                  var1.accept(17);
                  if (var5.token() != 2) {
                     throw new JSONException("port is not int");
                  }

                  var4 = var5.intValue();
                  var5.nextToken();
               } else {
                  var1.accept(17);
                  var1.parse();
               }

               if (var5.token() != 16) {
                  var1.accept(13);
                  return (T)(new InetSocketAddress(var29, var4));
               }

               var5.nextToken();
            }
         }
      } else {
         if (var1.resolveStatus == 2) {
            var1.resolveStatus = 0;
            var1.accept(16);
            if (var5.token() != 4) {
               throw new JSONException("syntax error");
            }

            if (!"val".equals(var5.stringVal())) {
               throw new JSONException("syntax error");
            }

            var5.nextToken();
            var1.accept(17);
            var3 = var1.parse();
            var1.accept(13);
         } else {
            var3 = var1.parse();
         }

         if (var3 == null) {
            var3 = null;
         } else {
            if (!(var3 instanceof String)) {
               if (var3 instanceof JSONObject) {
                  JSONObject var25 = (JSONObject)var3;
                  if (var2 == Currency.class) {
                     var3 = var25.getString("currency");
                     if (var3 != null) {
                        return (T)Currency.getInstance(var3);
                     }

                     var3 = var25.getString("currencyCode");
                     if (var3 != null) {
                        return (T)Currency.getInstance(var3);
                     }
                  }

                  if (var2 == Entry.class) {
                     return (T)var25.entrySet().iterator().next();
                  }

                  return var25.toJavaObject(var2);
               }

               throw new JSONException("expect string");
            }

            var3 = (String)var3;
         }

         if (var3 == null || var3.length() == 0) {
            return null;
         } else if (var2 == UUID.class) {
            return (T)UUID.fromString(var3);
         } else if (var2 == URI.class) {
            return (T)URI.create(var3);
         } else if (var2 == URL.class) {
            try {
               return (T)(new URL(var3));
            } catch (MalformedURLException var6) {
               throw new JSONException("create url error", var6);
            }
         } else if (var2 == Pattern.class) {
            return (T)Pattern.compile(var3);
         } else if (var2 == Locale.class) {
            return (T)TypeUtils.toLocale(var3);
         } else if (var2 == SimpleDateFormat.class) {
            SimpleDateFormat var24 = new SimpleDateFormat(var3, var5.getLocale());
            var24.setTimeZone(var5.getTimeZone());
            return (T)var24;
         } else if (var2 == InetAddress.class || var2 == Inet4Address.class || var2 == Inet6Address.class) {
            try {
               return (T)InetAddress.getByName(var3);
            } catch (UnknownHostException var7) {
               throw new JSONException("deserialize inet adress error", var7);
            }
         } else if (var2 == File.class) {
            if (var3.indexOf("..") >= 0 && !FILE_RELATIVE_PATH_SUPPORT) {
               throw new JSONException("file relative path not support.");
            } else {
               return (T)(new File(var3));
            }
         } else if (var2 == TimeZone.class) {
            return (T)TimeZone.getTimeZone(var3);
         } else {
            Type var36 = var2;
            if (var2 instanceof ParameterizedType) {
               var36 = ((ParameterizedType)var2).getRawType();
            }

            if (var36 == Class.class) {
               return (T)TypeUtils.loadClass(var3, var1.getConfig().getDefaultClassLoader(), false);
            } else if (var36 == Charset.class) {
               return (T)Charset.forName(var3);
            } else if (var36 == Currency.class) {
               return (T)Currency.getInstance(var3);
            } else if (var36 == JSONPath.class) {
               return (T)(new JSONPath(var3));
            } else if (!(var36 instanceof Class)) {
               StringBuilder var23 = new StringBuilder();
               var23.append("MiscCodec not support ");
               var23.append(var36.toString());
               throw new JSONException(var23.toString());
            } else {
               String var20 = ((Class)var36).getName();
               if (var20.equals("java.nio.file.Path")) {
                  label184: {
                     IllegalAccessException var37;
                     label183: {
                        label226: {
                           try {
                              if (method_paths_get == null && !method_paths_get_error) {
                                 method_paths_get = TypeUtils.loadClass("java.nio.file.Paths").getMethod("get", String.class, String[].class);
                              }
                           } catch (NoSuchMethodException var17) {
                              boolean var39 = false;
                              break label184;
                           } catch (IllegalAccessException var18) {
                              var37 = var18;
                              boolean var38 = false;
                              break label183;
                           } catch (InvocationTargetException var19) {
                              var10000 = var19;
                              boolean var10001 = false;
                              break label226;
                           }

                           try {
                              var26 = method_paths_get;
                           } catch (NoSuchMethodException var14) {
                              boolean var42 = false;
                              break label184;
                           } catch (IllegalAccessException var15) {
                              var37 = var15;
                              boolean var41 = false;
                              break label183;
                           } catch (InvocationTargetException var16) {
                              var10000 = var16;
                              boolean var40 = false;
                              break label226;
                           }

                           if (var26 != null) {
                              try {
                                 return (T)var26.invoke(null, var3, new String[0]);
                              } catch (NoSuchMethodException var8) {
                                 boolean var45 = false;
                                 break label184;
                              } catch (IllegalAccessException var9) {
                                 var37 = var9;
                                 boolean var44 = false;
                                 break label183;
                              } catch (InvocationTargetException var10) {
                                 var10000 = var10;
                                 boolean var43 = false;
                              }
                           } else {
                              try {
                                 JSONException var28 = new JSONException("Path deserialize erorr");
                                 throw var28;
                              } catch (NoSuchMethodException var11) {
                                 boolean var48 = false;
                                 break label184;
                              } catch (IllegalAccessException var12) {
                                 var37 = var12;
                                 boolean var47 = false;
                                 break label183;
                              } catch (InvocationTargetException var13) {
                                 var10000 = var13;
                                 boolean var46 = false;
                              }
                           }
                        }

                        InvocationTargetException var21 = var10000;
                        throw new JSONException("Path deserialize erorr", var21);
                     }

                     IllegalAccessException var22 = var37;
                     throw new JSONException("Path deserialize erorr", var22);
                  }

                  method_paths_get_error = true;
               }

               StringBuilder var27 = new StringBuilder();
               var27.append("MiscCodec not support ");
               var27.append(var20);
               throw new JSONException(var27.toString());
            }
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 4;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var7 = var1.out;
      if (var2 == null) {
         var7.writeNull();
      } else {
         var3 = var2.getClass();
         if (var3 == SimpleDateFormat.class) {
            String var6 = ((SimpleDateFormat)var2).toPattern();
            var3 = var6;
            if (var7.isEnabled(SerializerFeature.WriteClassName)) {
               var3 = var6;
               if (var2.getClass() != var4) {
                  var7.write(123);
                  var7.writeFieldName(JSON.DEFAULT_TYPE_KEY);
                  var1.write(var2.getClass().getName());
                  var7.writeFieldValue(',', "val", var6);
                  var7.write(125);
                  return;
               }
            }
         } else if (var3 == Class.class) {
            var3 = ((Class)var2).getName();
         } else {
            if (var3 == InetSocketAddress.class) {
               var2 = (InetSocketAddress)var2;
               InetAddress var16 = var2.getAddress();
               var7.write(123);
               if (var16 != null) {
                  var7.writeFieldName("address");
                  var1.write(var16);
                  var7.write(44);
               }

               var7.writeFieldName("port");
               var7.writeInt(var2.getPort());
               var7.write(125);
               return;
            }

            if (var2 instanceof File) {
               var3 = ((File)var2).getPath();
            } else if (var2 instanceof InetAddress) {
               var3 = ((InetAddress)var2).getHostAddress();
            } else if (var2 instanceof TimeZone) {
               var3 = ((TimeZone)var2).getID();
            } else if (var2 instanceof Currency) {
               var3 = ((Currency)var2).getCurrencyCode();
            } else {
               if (var2 instanceof JSONStreamAware) {
                  ((JSONStreamAware)var2).writeJSONString(var7);
                  return;
               }

               if (var2 instanceof Iterator) {
                  this.writeIterator(var1, var7, (Iterator<?>)var2);
                  return;
               }

               if (var2 instanceof Iterable) {
                  this.writeIterator(var1, var7, ((Iterable)var2).iterator());
                  return;
               }

               if (var2 instanceof Entry) {
                  var2 = var2;
                  var3 = var2.getKey();
                  var2 = var2.getValue();
                  if (var3 instanceof String) {
                     var3 = (String)var3;
                     if (var2 instanceof String) {
                        var7.writeFieldValueStringWithDoubleQuoteCheck('{', var3, (String)var2);
                     } else {
                        var7.write(123);
                        var7.writeFieldName(var3);
                        var1.write(var2);
                     }
                  } else {
                     var7.write(123);
                     var1.write(var3);
                     var7.write(58);
                     var1.write(var2);
                  }

                  var7.write(125);
                  return;
               }

               if (var2.getClass().getName().equals("net.sf.json.JSONNull")) {
                  var7.writeNull();
                  return;
               }

               if (!(var2 instanceof Node)) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("not support class : ");
                  var8.append(var3);
                  throw new JSONException(var8.toString());
               }

               var3 = toString((Node)var2);
            }
         }

         var7.writeString(var3);
      }
   }

   protected void writeIterator(JSONSerializer var1, SerializeWriter var2, Iterator<?> var3) {
      var2.write(91);

      for (int var4 = 0; var3.hasNext(); var4++) {
         if (var4 != 0) {
            var2.write(44);
         }

         var1.write(var3.next());
      }

      var2.write(93);
   }
}
