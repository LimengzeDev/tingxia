package org.litepal.parser;

import android.content.res.AssetManager;
import android.content.res.Resources.NotFoundException;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.litepal.LitePalApplication;
import org.litepal.exceptions.ParseConfigurationFileException;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class LitePalParser {
   static final String ATTR_CLASS = "class";
   static final String ATTR_VALUE = "value";
   static final String NODE_CASES = "cases";
   static final String NODE_DB_NAME = "dbname";
   static final String NODE_LIST = "list";
   static final String NODE_MAPPING = "mapping";
   static final String NODE_STORAGE = "storage";
   static final String NODE_VERSION = "version";
   private static LitePalParser parser;

   private InputStream getConfigInputStream() throws IOException {
      AssetManager var3 = LitePalApplication.getContext().getAssets();
      String[] var4 = var3.list("");
      if (var4 != null && var4.length > 0) {
         for (String var5 : var4) {
            if ("litepal.xml".equalsIgnoreCase(var5)) {
               return var3.open(var5, 3);
            }
         }
      }

      throw new ParseConfigurationFileException("litepal.xml file is missing. Please ensure it under assets folder.");
   }

   public static LitePalConfig parseLitePalConfiguration() {
      if (parser == null) {
         parser = new LitePalParser();
      }

      return parser.usePullParse();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private LitePalConfig usePullParse() {
      int var1;
      XmlPullParser var3;
      LitePalConfig var5;
      try {
         var5 = new LitePalConfig();
         var3 = XmlPullParserFactory.newInstance().newPullParser();
         var3.setInput(this.getConfigInputStream(), "UTF-8");
         var1 = var3.getEventType();
      } catch (XmlPullParserException var22) {
         boolean var24 = false;
         throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
      } catch (IOException var23) {
         boolean var10001 = false;
         throw new ParseConfigurationFileException("IO exception happened");
      }

      while (true) {
         if (var1 == 1) {
            return var5;
         }

         String var4;
         try {
            var4 = var3.getName();
         } catch (XmlPullParserException var14) {
            boolean var26 = false;
            throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
         } catch (IOException var15) {
            boolean var25 = false;
            break;
         }

         if (var1 == 2) {
            boolean var2;
            try {
               var2 = "dbname".equals(var4);
            } catch (XmlPullParserException var12) {
               boolean var28 = false;
               throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
            } catch (IOException var13) {
               boolean var27 = false;
               break;
            }

            if (var2) {
               try {
                  var5.setDbName(var3.getAttributeValue("", "value"));
               } catch (XmlPullParserException var10) {
                  boolean var30 = false;
                  throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
               } catch (IOException var11) {
                  boolean var29 = false;
                  break;
               }
            } else {
               label117: {
                  try {
                     if ("version".equals(var4)) {
                        var5.setVersion(Integer.parseInt(var3.getAttributeValue("", "value")));
                        break label117;
                     }
                  } catch (XmlPullParserException var20) {
                     boolean var32 = false;
                     throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
                  } catch (IOException var21) {
                     boolean var31 = false;
                     break;
                  }

                  try {
                     if ("mapping".equals(var4)) {
                        var5.addClassName(var3.getAttributeValue("", "class"));
                        break label117;
                     }
                  } catch (XmlPullParserException var18) {
                     boolean var34 = false;
                     throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
                  } catch (IOException var19) {
                     boolean var33 = false;
                     break;
                  }

                  try {
                     if ("cases".equals(var4)) {
                        var5.setCases(var3.getAttributeValue("", "value"));
                        break label117;
                     }
                  } catch (XmlPullParserException var16) {
                     boolean var36 = false;
                     throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
                  } catch (IOException var17) {
                     boolean var35 = false;
                     break;
                  }

                  try {
                     if ("storage".equals(var4)) {
                        var5.setStorage(var3.getAttributeValue("", "value"));
                     }
                  } catch (XmlPullParserException var8) {
                     boolean var38 = false;
                     throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
                  } catch (IOException var9) {
                     boolean var37 = false;
                     break;
                  }
               }
            }
         }

         try {
            var1 = var3.next();
         } catch (XmlPullParserException var6) {
            boolean var40 = false;
            throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
         } catch (IOException var7) {
            boolean var39 = false;
            break;
         }
      }

      throw new ParseConfigurationFileException("IO exception happened");
   }

   private void useSAXParser() {
      try {
         XMLReader var1 = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
         LitePalContentHandler var2 = new LitePalContentHandler();
         var1.setContentHandler(var2);
         InputSource var7 = new InputSource(this.getConfigInputStream());
         var1.parse(var7);
      } catch (NotFoundException var3) {
         throw new ParseConfigurationFileException("litepal.xml file is missing. Please ensure it under assets folder.");
      } catch (SAXException var4) {
         throw new ParseConfigurationFileException("can not parse the litepal.xml, check if it's in correct format");
      } catch (ParserConfigurationException var5) {
         throw new ParseConfigurationFileException("parse configuration is failed");
      } catch (IOException var6) {
         throw new ParseConfigurationFileException("IO exception happened");
      }
   }
}
