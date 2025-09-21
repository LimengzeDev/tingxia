package org.litepal.parser;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class LitePalContentHandler extends DefaultHandler {
   private LitePalAttr litePalAttr;

   @Override
   public void characters(char[] var1, int var2, int var3) throws SAXException {
   }

   @Override
   public void endDocument() throws SAXException {
   }

   @Override
   public void endElement(String var1, String var2, String var3) throws SAXException {
   }

   @Override
   public void startDocument() throws SAXException {
      LitePalAttr var1 = LitePalAttr.getInstance();
      this.litePalAttr = var1;
      var1.getClassNames().clear();
   }

   @Override
   public void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
      boolean var10 = "dbname".equalsIgnoreCase(var2);
      byte var6 = 0;
      int var5 = 0;
      byte var7 = 0;
      byte var9 = 0;
      byte var8 = 0;
      if (var10) {
         for (int var11 = var8; var11 < var4.getLength(); var11++) {
            if ("value".equalsIgnoreCase(var4.getLocalName(var11))) {
               this.litePalAttr.setDbName(var4.getValue(var11).trim());
            }
         }
      } else if ("version".equalsIgnoreCase(var2)) {
         for (int var12 = var6; var12 < var4.getLength(); var12++) {
            if ("value".equalsIgnoreCase(var4.getLocalName(var12))) {
               this.litePalAttr.setVersion(Integer.parseInt(var4.getValue(var12).trim()));
            }
         }
      } else if ("mapping".equalsIgnoreCase(var2)) {
         for (; var5 < var4.getLength(); var5++) {
            if ("class".equalsIgnoreCase(var4.getLocalName(var5))) {
               this.litePalAttr.addClassName(var4.getValue(var5).trim());
            }
         }
      } else if ("cases".equalsIgnoreCase(var2)) {
         for (int var13 = var7; var13 < var4.getLength(); var13++) {
            if ("value".equalsIgnoreCase(var4.getLocalName(var13))) {
               this.litePalAttr.setCases(var4.getValue(var13).trim());
            }
         }
      } else if ("storage".equalsIgnoreCase(var2)) {
         for (int var14 = var9; var14 < var4.getLength(); var14++) {
            if ("value".equalsIgnoreCase(var4.getLocalName(var14))) {
               this.litePalAttr.setStorage(var4.getValue(var14).trim());
            }
         }
      }
   }
}
