package org.jaudiotagger.logging;

import java.text.StringCharacterIterator;

public class XMLTagDisplayFormatter extends AbstractTagDisplayFormatter {
   private static XMLTagDisplayFormatter formatter;
   protected static final String xmlCDataTagClose = "]]>";
   protected static final String xmlCDataTagOpen = "<![CDATA[";
   protected static final String xmlCloseEnd = ">";
   protected static final String xmlCloseStart = "</";
   protected static final String xmlOpenEnd = ">";
   protected static final String xmlOpenStart = "<";
   protected static final String xmlSingleTagClose = " />";
   StringBuffer sb = new StringBuffer();

   public static String replaceXMLCharacters(String var0) {
      StringBuffer var2 = new StringBuffer();
      StringCharacterIterator var3 = new StringCharacterIterator(var0);

      for (char var1 = var3.first(); var1 != '\uffff'; var1 = var3.next()) {
         if (var1 != '"') {
            if (var1 != '<') {
               if (var1 != '>') {
                  if (var1 != '&') {
                     if (var1 != '\'') {
                        var2.append(var1);
                     } else {
                        var2.append("&apos;");
                     }
                  } else {
                     var2.append("&amp;");
                  }
               } else {
                  var2.append("&gt;");
               }
            } else {
               var2.append("&lt;");
            }
         } else {
            var2.append("&quot;");
         }
      }

      return var2.toString();
   }

   public static String xmlCData(String var0) {
      StringBuffer var3 = new StringBuffer();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var1 = var0.charAt(var2);
         if (!Character.isLetterOrDigit(var1) && !Character.isSpaceChar(var1)) {
            var3.append("#x");
            var3.append(Character.digit(var1, 16));
         } else {
            var3.append(var1);
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("<![CDATA[");
      var4.append((Object)var3);
      var4.append("]]>");
      return var4.toString();
   }

   public static String xmlClose(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("</");
      var1.append(var0);
      var1.append(">");
      return var1.toString();
   }

   public static String xmlFullTag(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(xmlOpen(var0));
      var2.append(xmlCData(var1));
      var2.append(xmlClose(var0));
      return var2.toString();
   }

   public static String xmlOpen(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("<");
      var1.append(var0);
      var1.append(">");
      return var1.toString();
   }

   public static String xmlOpenHeading(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append(" id=\"");
      var2.append(var1);
      var2.append("\"");
      return xmlOpen(var2.toString());
   }

   public static String xmlSingleTag(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("<");
      var1.append(var0);
      var1.append(" />");
      return var1.toString();
   }

   @Override
   public void addElement(String var1, int var2) {
      this.addElement(var1, String.valueOf(var2));
   }

   @Override
   public void addElement(String var1, String var2) {
      this.sb.append(xmlFullTag(var1, replaceXMLCharacters(var2)));
   }

   @Override
   public void addElement(String var1, boolean var2) {
      this.addElement(var1, String.valueOf(var2));
   }

   @Override
   public void closeHeadingElement(String var1) {
      this.sb.append(xmlClose(var1));
   }

   @Override
   public void openHeadingElement(String var1, int var2) {
      this.openHeadingElement(var1, String.valueOf(var2));
   }

   @Override
   public void openHeadingElement(String var1, String var2) {
      if (var2.length() == 0) {
         this.sb.append(xmlOpen(var1));
      } else {
         this.sb.append(xmlOpenHeading(var1, replaceXMLCharacters(var2)));
      }
   }

   @Override
   public void openHeadingElement(String var1, boolean var2) {
      this.openHeadingElement(var1, String.valueOf(var2));
   }

   @Override
   public String toString() {
      return this.sb.toString();
   }
}
