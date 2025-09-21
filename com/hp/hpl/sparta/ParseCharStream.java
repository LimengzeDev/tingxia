package com.hp.hpl.sparta;

import java.io.IOException;
import java.io.Reader;
import java.util.Hashtable;

class ParseCharStream implements ParseSource {
   private static final char[] BEGIN_CDATA;
   private static final char[] BEGIN_ETAG;
   private static final char[] CHARREF_BEGIN;
   private static final char[] COMMENT_BEGIN;
   private static final char[] COMMENT_END;
   private static final boolean DEBUG = true;
   private static final char[] DOCTYPE_BEGIN;
   private static final char[] ENCODING;
   private static final char[] END_CDATA;
   private static final char[] END_EMPTYTAG;
   private static final char[] ENTITY_BEGIN;
   public static final int HISTORY_LENGTH = 100;
   private static final boolean H_DEBUG = false;
   private static final boolean[] IS_NAME_CHAR = new boolean[128];
   private static final char[] MARKUPDECL_BEGIN;
   private static final int MAX_COMMON_CHAR = 128;
   private static final char[] NAME_PUNCT_CHARS = new char[]{'.', '-', '_', ':'};
   private static final char[] NDATA;
   private static final char[] PI_BEGIN;
   private static final char[] PUBLIC;
   private static final char[] QU_END;
   private static final char[] SYSTEM;
   private static final int TMP_BUF_SIZE = 255;
   private static final char[] VERSION;
   private static final char[] VERSIONNUM_PUNC_CHARS;
   private static final char[] XML_BEGIN;
   private final int CBUF_SIZE;
   private final char[] cbuf_;
   private int ch_;
   private int curPos_;
   private String docTypeName_ = null;
   private final String encoding_;
   private int endPos_;
   private final Hashtable entities_;
   private boolean eos_;
   private final ParseHandler handler_;
   private final CharCircBuffer history_;
   private boolean isExternalDtd_;
   private int lineNumber_;
   private final ParseLog log_;
   private final Hashtable pes_;
   private final Reader reader_;
   private String systemId_;
   private final char[] tmpBuf_;

   static {
      for (char var0 = 0; var0 < 128; var0++) {
         IS_NAME_CHAR[var0] = isNameChar(var0);
      }

      COMMENT_BEGIN = "<!--".toCharArray();
      COMMENT_END = "-->".toCharArray();
      PI_BEGIN = "<?".toCharArray();
      QU_END = "?>".toCharArray();
      DOCTYPE_BEGIN = "<!DOCTYPE".toCharArray();
      XML_BEGIN = "<?xml".toCharArray();
      ENCODING = "encoding".toCharArray();
      VERSION = "version".toCharArray();
      VERSIONNUM_PUNC_CHARS = new char[]{'_', '.', ':', '-'};
      MARKUPDECL_BEGIN = "<!".toCharArray();
      CHARREF_BEGIN = "&#".toCharArray();
      ENTITY_BEGIN = "<!ENTITY".toCharArray();
      NDATA = "NDATA".toCharArray();
      SYSTEM = "SYSTEM".toCharArray();
      PUBLIC = "PUBLIC".toCharArray();
      BEGIN_CDATA = "<![CDATA[".toCharArray();
      END_CDATA = "]]>".toCharArray();
      END_EMPTYTAG = "/>".toCharArray();
      BEGIN_ETAG = "</".toCharArray();
   }

   public ParseCharStream(String var1, Reader var2, ParseLog var3, String var4, ParseHandler var5) throws ParseException, EncodingMismatchException, IOException {
      this(var1, var2, null, var3, var4, var5);
   }

   public ParseCharStream(String var1, Reader var2, char[] var3, ParseLog var4, String var5, ParseHandler var6) throws ParseException, EncodingMismatchException, IOException {
      Hashtable var8 = new Hashtable();
      this.entities_ = var8;
      this.pes_ = new Hashtable();
      this.ch_ = -2;
      this.isExternalDtd_ = false;
      this.CBUF_SIZE = 1024;
      this.curPos_ = 0;
      this.endPos_ = 0;
      this.eos_ = false;
      this.tmpBuf_ = new char[255];
      this.lineNumber_ = -1;
      this.lineNumber_ = 1;
      this.history_ = null;
      ParseLog var7 = var4;
      if (var4 == null) {
         var7 = DEFAULT_LOG;
      }

      this.log_ = var7;
      String var13;
      if (var5 == null) {
         var13 = null;
      } else {
         var13 = var5.toLowerCase();
      }

      this.encoding_ = var13;
      var8.put("lt", "<");
      var8.put("gt", ">");
      var8.put("amp", "&");
      var8.put("apos", "'");
      var8.put("quot", "\"");
      if (var3 != null) {
         this.cbuf_ = var3;
         this.curPos_ = 0;
         this.endPos_ = var3.length;
         this.eos_ = true;
         this.reader_ = null;
      } else {
         this.reader_ = var2;
         this.cbuf_ = new char[1024];
         this.fillBuf();
      }

      this.systemId_ = var1;
      this.handler_ = var6;
      var6.setParseSource(this);
      this.readProlog();
      var6.startDocument();
      Element var9 = this.readElement();
      String var11 = this.docTypeName_;
      if (var11 != null && !var11.equals(var9.getTagName())) {
         StringBuilder var12 = new StringBuilder();
         var12.append("DOCTYPE name \"");
         var12.append(this.docTypeName_);
         var12.append("\" not same as tag name, \"");
         var12.append(var9.getTagName());
         var12.append("\" of root element");
         var7.warning(var12.toString(), this.systemId_, this.getLineNumber());
      }

      while (this.isMisc()) {
         this.readMisc();
      }

      Reader var10 = this.reader_;
      if (var10 != null) {
         var10.close();
      }

      this.handler_.endDocument();
   }

   public ParseCharStream(String var1, char[] var2, ParseLog var3, String var4, ParseHandler var5) throws ParseException, EncodingMismatchException, IOException {
      this(var1, null, var2, var3, var4, var5);
   }

   private int fillBuf() throws IOException {
      if (this.eos_) {
         return -1;
      } else {
         int var1 = this.endPos_;
         char[] var2 = this.cbuf_;
         if (var1 == var2.length) {
            this.endPos_ = 0;
            this.curPos_ = 0;
         }

         Reader var3 = this.reader_;
         var1 = this.endPos_;
         var1 = var3.read(var2, var1, var2.length - var1);
         if (var1 <= 0) {
            this.eos_ = true;
            return -1;
         } else {
            this.endPos_ += var1;
            return var1;
         }
      }
   }

   private int fillBuf(int var1) throws IOException {
      if (this.eos_) {
         return -1;
      } else {
         int var4 = this.cbuf_.length;
         int var3 = this.curPos_;
         int var2 = 0;
         if (var4 - var3 < var1) {
            var1 = 0;

            while (true) {
               var2 = this.curPos_;
               var3 = this.endPos_;
               if (var2 + var1 >= var3) {
                  var2 = var3 - var2;
                  this.endPos_ = var2;
                  this.curPos_ = 0;
                  break;
               }

               char[] var5 = this.cbuf_;
               var5[var1] = var5[var2 + var1];
               var1++;
            }
         }

         var1 = this.fillBuf();
         if (var1 == -1) {
            return var2 == 0 ? -1 : var2;
         } else {
            return var2 + var1;
         }
      }
   }

   private boolean isCdSect() throws ParseException, IOException {
      return this.isSymbol(BEGIN_CDATA);
   }

   private final boolean isChar(char var1) throws ParseException, IOException {
      if (this.curPos_ >= this.endPos_ && this.fillBuf() == -1) {
         throw new ParseException(this, "unexpected end of expression.");
      } else {
         boolean var2;
         if (this.cbuf_[this.curPos_] == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private final boolean isChar(char var1, char var2) throws ParseException, IOException {
      int var4 = this.curPos_;
      int var3 = this.endPos_;
      boolean var5 = false;
      if (var4 >= var3 && this.fillBuf() == -1) {
         return false;
      } else {
         char var6 = this.cbuf_[this.curPos_];
         if (var6 == var1 || var6 == var2) {
            var5 = true;
         }

         return var5;
      }
   }

   private final boolean isChar(char var1, char var2, char var3, char var4) throws ParseException, IOException {
      int var5 = this.curPos_;
      int var6 = this.endPos_;
      boolean var7 = false;
      if (var5 >= var6 && this.fillBuf() == -1) {
         return false;
      } else {
         char var8 = this.cbuf_[this.curPos_];
         if (var8 == var1 || var8 == var2 || var8 == var3 || var8 == var4) {
            var7 = true;
         }

         return var7;
      }
   }

   private final boolean isComment() throws ParseException, IOException {
      return this.isSymbol(COMMENT_BEGIN);
   }

   private boolean isDeclSep() throws ParseException, IOException {
      boolean var1;
      if (!this.isPeReference() && !this.isS()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isDocTypeDecl() throws ParseException, IOException {
      return this.isSymbol(DOCTYPE_BEGIN);
   }

   private boolean isETag() throws ParseException, IOException {
      return this.isSymbol(BEGIN_ETAG);
   }

   private boolean isEncodingDecl() throws ParseException, IOException {
      return this.isSymbol(ENCODING);
   }

   private boolean isEntityDecl() throws ParseException, IOException {
      return this.isSymbol(ENTITY_BEGIN);
   }

   private final boolean isEntityValue() throws ParseException, IOException {
      return this.isChar('\'', '"');
   }

   private static boolean isExtender(char var0) {
      if (var0 != 183
         && var0 != 903
         && var0 != 1600
         && var0 != 3654
         && var0 != 3782
         && var0 != 12293
         && var0 != 720
         && var0 != 721
         && var0 != 12445
         && var0 != 12446) {
         switch (var0) {
            case '〱':
            case '〲':
            case '〳':
            case '〴':
            case '〵':
               break;
            default:
               switch (var0) {
                  case 'ー':
                  case 'ヽ':
                  case 'ヾ':
                     break;
                  default:
                     return false;
               }
         }
      }

      return true;
   }

   private boolean isExternalId() throws ParseException, IOException {
      boolean var1;
      if (!this.isSymbol(SYSTEM) && !this.isSymbol(PUBLIC)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static final boolean isIn(char var0, char[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var0 == var1[var2]) {
            return true;
         }
      }

      return false;
   }

   private static boolean isLetter(char var0) {
      boolean var1;
      if ("abcdefghijklmnopqrstuvwxyz".indexOf(Character.toLowerCase(var0)) != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isMisc() throws ParseException, IOException {
      boolean var1;
      if (!this.isComment() && !this.isPi() && !this.isS()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isNameChar() throws ParseException, IOException {
      char var1 = this.peekChar();
      boolean var2;
      if (var1 < 128) {
         var2 = IS_NAME_CHAR[var1];
      } else {
         var2 = isNameChar(var1);
      }

      return var2;
   }

   private static boolean isNameChar(char var0) {
      boolean var1;
      if (!Character.isDigit(var0) && !isLetter(var0) && !isIn(var0, NAME_PUNCT_CHARS) && !isExtender(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isPeReference() throws ParseException, IOException {
      return this.isChar('%');
   }

   private final boolean isPi() throws ParseException, IOException {
      return this.isSymbol(PI_BEGIN);
   }

   private final boolean isReference() throws ParseException, IOException {
      return this.isChar('&');
   }

   private final boolean isS() throws ParseException, IOException {
      return this.isChar(' ', '\t', '\r', '\n');
   }

   private final boolean isSymbol(char[] var1) throws ParseException, IOException {
      int var3 = var1.length;
      if (this.endPos_ - this.curPos_ < var3 && this.fillBuf(var3) <= 0) {
         this.ch_ = -1;
         return false;
      } else {
         char[] var4 = this.cbuf_;
         int var2 = this.endPos_;
         this.ch_ = var4[var2 - 1];
         if (var2 - this.curPos_ < var3) {
            return false;
         } else {
            for (int var5 = 0; var5 < var3; var5++) {
               if (this.cbuf_[this.curPos_ + var5] != var1[var5]) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private boolean isVersionNumChar() throws ParseException, IOException {
      char var1 = this.peekChar();
      boolean var2;
      if (!Character.isDigit(var1) && ('a' > var1 || var1 > 'z') && ('Z' > var1 || var1 > 'Z') && !isIn(var1, VERSIONNUM_PUNC_CHARS)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isXmlDecl() throws ParseException, IOException {
      return this.isSymbol(XML_BEGIN);
   }

   private final char peekChar() throws ParseException, IOException {
      if (this.curPos_ >= this.endPos_ && this.fillBuf() == -1) {
         throw new ParseException(this, "unexpected end of expression.");
      } else {
         return this.cbuf_[this.curPos_];
      }
   }

   private String readAttValue() throws ParseException, IOException {
      char var1 = this.readChar('\'', '"');
      StringBuffer var2 = new StringBuffer();

      while (!this.isChar(var1)) {
         if (this.isReference()) {
            var2.append(this.readReference());
         } else {
            var2.append(this.readChar());
         }
      }

      this.readChar(var1);
      return var2.toString();
   }

   private void readAttribute(Element var1) throws ParseException, IOException {
      String var4 = this.readName();
      this.readEq();
      String var5 = this.readAttValue();
      if (var1.getAttribute(var4) != null) {
         ParseLog var3 = this.log_;
         StringBuilder var2 = new StringBuilder();
         var2.append("Element ");
         var2.append(this);
         var2.append(" contains attribute ");
         var2.append(var4);
         var2.append("more than once");
         var3.warning(var2.toString(), this.systemId_, this.getLineNumber());
      }

      var1.setAttribute(var4, var5);
   }

   private void readCdSect() throws ParseException, IOException {
      this.readSymbol(BEGIN_CDATA);
      StringBuffer var3 = null;
      int var1 = 0;

      while (true) {
         char[] var4 = END_CDATA;
         if (this.isSymbol(var4)) {
            this.readSymbol(var4);
            if (var3 != null) {
               var3.append(this.tmpBuf_, 0, var1);
               char[] var5 = var3.toString().toCharArray();
               this.handler_.characters(var5, 0, var5.length);
            } else {
               this.handler_.characters(this.tmpBuf_, 0, var1);
            }

            return;
         }

         StringBuffer var6 = var3;
         int var2 = var1;
         if (var1 >= 255) {
            if (var3 == null) {
               var3 = new StringBuffer(var1);
               var3.append(this.tmpBuf_, 0, var1);
            } else {
               var3.append(this.tmpBuf_, 0, var1);
            }

            var2 = 0;
            var6 = var3;
         }

         this.tmpBuf_[var2] = this.readChar();
         var1 = var2 + 1;
         var3 = var6;
      }
   }

   private final char readChar() throws ParseException, IOException {
      if (this.curPos_ >= this.endPos_ && this.fillBuf() == -1) {
         throw new ParseException(this, "unexpected end of expression.");
      } else {
         char[] var2 = this.cbuf_;
         int var1 = this.curPos_;
         if (var2[var1] == '\n') {
            this.lineNumber_++;
         }

         this.curPos_ = var1 + 1;
         return var2[var1];
      }
   }

   private final char readChar(char var1, char var2) throws ParseException, IOException {
      char var3 = this.readChar();
      if (var3 != var1 && var3 != var2) {
         throw new ParseException(this, var3, new char[]{var1, var2});
      } else {
         return var3;
      }
   }

   private final char readChar(char var1, char var2, char var3, char var4) throws ParseException, IOException {
      char var5 = this.readChar();
      if (var5 != var1 && var5 != var2 && var5 != var3 && var5 != var4) {
         throw new ParseException(this, var5, new char[]{var1, var2, var3, var4});
      } else {
         return var5;
      }
   }

   private final void readChar(char var1) throws ParseException, IOException {
      char var2 = this.readChar();
      if (var2 != var1) {
         throw new ParseException(this, var2, var1);
      }
   }

   private char readCharRef() throws ParseException, IOException {
      this.readSymbol(CHARREF_BEGIN);
      byte var1;
      if (this.isChar('x')) {
         this.readChar();
         var1 = 16;
      } else {
         var1 = 10;
      }

      int var2 = 0;

      while (!this.isChar(';')) {
         char[] var4 = this.tmpBuf_;
         int var3 = var2 + 1;
         var4[var2] = this.readChar();
         if (var3 >= 255) {
            this.log_.warning("Tmp buffer overflow on readCharRef", this.systemId_, this.getLineNumber());
            return ' ';
         }

         var2 = var3;
      }

      this.readChar(';');
      String var9 = new String(this.tmpBuf_, 0, var2);

      try {
         var2 = Integer.parseInt(var9, var1);
      } catch (NumberFormatException var7) {
         ParseLog var6 = this.log_;
         StringBuilder var5 = new StringBuilder();
         var5.append("\"");
         var5.append(var9);
         var5.append("\" is not a valid ");
         if (var1 == 16) {
            var9 = "hexadecimal";
         } else {
            var9 = "decimal";
         }

         var5.append(var9);
         var5.append(" number");
         var6.warning(var5.toString(), this.systemId_, this.getLineNumber());
         return ' ';
      }

      return (char)var2;
   }

   private final void readComment() throws ParseException, IOException {
      this.readSymbol(COMMENT_BEGIN);

      while (true) {
         char[] var1 = COMMENT_END;
         if (this.isSymbol(var1)) {
            this.readSymbol(var1);
            return;
         }

         this.readChar();
      }
   }

   private void readContent() throws ParseException, IOException {
      this.readPossibleCharData();

      for (boolean var1 = true; var1; this.readPossibleCharData()) {
         if (!this.isETag()) {
            if (this.isReference()) {
               char[] var2 = this.readReference();
               this.handler_.characters(var2, 0, var2.length);
               continue;
            }

            if (this.isCdSect()) {
               this.readCdSect();
               continue;
            }

            if (this.isPi()) {
               this.readPi();
               continue;
            }

            if (this.isComment()) {
               this.readComment();
               continue;
            }

            if (this.isChar('<')) {
               this.readElement();
               continue;
            }
         }

         var1 = false;
      }
   }

   private void readDeclSep() throws ParseException, IOException {
      if (this.isPeReference()) {
         this.readPeReference();
      } else {
         this.readS();
      }
   }

   private void readDocTypeDecl() throws ParseException, IOException {
      this.readSymbol(DOCTYPE_BEGIN);
      this.readS();
      this.docTypeName_ = this.readName();
      if (this.isS()) {
         this.readS();
         if (!this.isChar('>') && !this.isChar('[')) {
            this.isExternalDtd_ = true;
            this.readExternalId();
            if (this.isS()) {
               this.readS();
            }
         }
      }

      if (this.isChar('[')) {
         this.readChar();

         while (!this.isChar(']')) {
            if (this.isDeclSep()) {
               this.readDeclSep();
            } else {
               this.readMarkupDecl();
            }
         }

         this.readChar(']');
         if (this.isS()) {
            this.readS();
         }
      }

      this.readChar('>');
   }

   private void readETag(Element var1) throws ParseException, IOException {
      this.readSymbol(BEGIN_ETAG);
      String var2 = this.readName();
      if (!var2.equals(var1.getTagName())) {
         ParseLog var3 = this.log_;
         StringBuilder var4 = new StringBuilder();
         var4.append("end tag (");
         var4.append(var2);
         var4.append(") does not match begin tag (");
         var4.append(var1.getTagName());
         var4.append(")");
         var3.warning(var4.toString(), this.systemId_, this.getLineNumber());
      }

      if (this.isS()) {
         this.readS();
      }

      this.readChar('>');
   }

   private final Element readElement() throws ParseException, IOException {
      Element var2 = new Element();
      boolean var1 = this.readEmptyElementTagOrSTag(var2);
      this.handler_.startElement(var2);
      if (var1) {
         this.readContent();
         this.readETag(var2);
      }

      this.handler_.endElement(var2);
      return var2;
   }

   private boolean readEmptyElementTagOrSTag(Element var1) throws ParseException, IOException {
      this.readChar('<');
      var1.setTagName(this.readName());

      while (this.isS()) {
         this.readS();
         if (!this.isChar('/', '>')) {
            this.readAttribute(var1);
         }
      }

      if (this.isS()) {
         this.readS();
      }

      boolean var2 = this.isChar('>');
      if (var2) {
         this.readChar('>');
      } else {
         this.readSymbol(END_EMPTYTAG);
      }

      return var2;
   }

   private String readEncodingDecl() throws ParseException, IOException {
      this.readSymbol(ENCODING);
      this.readEq();
      char var1 = this.readChar('\'', '"');
      StringBuffer var2 = new StringBuffer();

      while (!this.isChar(var1)) {
         var2.append(this.readChar());
      }

      this.readChar(var1);
      return var2.toString();
   }

   private void readEntityDecl() throws ParseException, IOException {
      this.readSymbol(ENTITY_BEGIN);
      this.readS();
      if (this.isChar('%')) {
         this.readChar('%');
         this.readS();
         String var2 = this.readName();
         this.readS();
         String var1;
         if (this.isEntityValue()) {
            var1 = this.readEntityValue();
         } else {
            var1 = this.readExternalId();
         }

         this.pes_.put(var2, var1);
      } else {
         String var3 = this.readName();
         this.readS();
         String var5;
         if (this.isEntityValue()) {
            var5 = this.readEntityValue();
         } else {
            if (!this.isExternalId()) {
               throw new ParseException(this, "expecting double-quote, \"PUBLIC\" or \"SYSTEM\" while reading entity declaration");
            }

            String var6 = this.readExternalId();
            if (this.isS()) {
               this.readS();
            }

            char[] var4 = NDATA;
            var5 = var6;
            if (this.isSymbol(var4)) {
               this.readSymbol(var4);
               this.readS();
               this.readName();
               var5 = var6;
            }
         }

         this.entities_.put(var3, var5);
      }

      if (this.isS()) {
         this.readS();
      }

      this.readChar('>');
   }

   private String readEntityRef() throws ParseException, IOException {
      this.readChar('&');
      String var3 = this.readName();
      String var2 = (String)this.entities_.get(var3);
      String var1 = var2;
      if (var2 == null) {
         if (this.isExternalDtd_) {
            ParseLog var6 = this.log_;
            StringBuilder var4 = new StringBuilder();
            var4.append("&");
            var4.append(var3);
            var4.append("; not found -- possibly defined in external DTD)");
            var6.warning(var4.toString(), this.systemId_, this.getLineNumber());
         } else {
            ParseLog var5 = this.log_;
            StringBuilder var7 = new StringBuilder();
            var7.append("No declaration of &");
            var7.append(var3);
            var7.append(";");
            var5.warning(var7.toString(), this.systemId_, this.getLineNumber());
         }

         var1 = "";
      }

      this.readChar(';');
      return var1;
   }

   private final String readEntityValue() throws ParseException, IOException {
      char var1 = this.readChar('\'', '"');
      StringBuffer var2 = new StringBuffer();

      while (!this.isChar(var1)) {
         if (this.isPeReference()) {
            var2.append(this.readPeReference());
         } else if (this.isReference()) {
            var2.append(this.readReference());
         } else {
            var2.append(this.readChar());
         }
      }

      this.readChar(var1);
      return var2.toString();
   }

   private final void readEq() throws ParseException, IOException {
      if (this.isS()) {
         this.readS();
      }

      this.readChar('=');
      if (this.isS()) {
         this.readS();
      }
   }

   private String readExternalId() throws ParseException, IOException {
      char[] var1 = SYSTEM;
      if (this.isSymbol(var1)) {
         this.readSymbol(var1);
      } else {
         var1 = PUBLIC;
         if (!this.isSymbol(var1)) {
            throw new ParseException(this, "expecting \"SYSTEM\" or \"PUBLIC\" while reading external ID");
         }

         this.readSymbol(var1);
         this.readS();
         this.readPubidLiteral();
      }

      this.readS();
      this.readSystemLiteral();
      return "(WARNING: external ID not read)";
   }

   private void readMarkupDecl() throws ParseException, IOException {
      if (this.isPi()) {
         this.readPi();
      } else if (this.isComment()) {
         this.readComment();
      } else if (this.isEntityDecl()) {
         this.readEntityDecl();
      } else {
         if (!this.isSymbol(MARKUPDECL_BEGIN)) {
            throw new ParseException(this, "expecting processing instruction, comment, or \"<!\"");
         }

         while (!this.isChar('>')) {
            if (this.isChar('\'', '"')) {
               char var1 = this.readChar();

               while (!this.isChar(var1)) {
                  this.readChar();
               }

               this.readChar(var1);
            } else {
               this.readChar();
            }
         }

         this.readChar('>');
      }
   }

   private void readMisc() throws ParseException, IOException {
      if (this.isComment()) {
         this.readComment();
      } else if (this.isPi()) {
         this.readPi();
      } else {
         if (!this.isS()) {
            throw new ParseException(this, "expecting comment or processing instruction or space");
         }

         this.readS();
      }
   }

   private final String readName() throws ParseException, IOException {
      this.tmpBuf_[0] = this.readNameStartChar();
      int var1 = 1;
      StringBuffer var3 = null;

      while (this.isNameChar()) {
         int var2 = var1;
         StringBuffer var4 = var3;
         if (var1 >= 255) {
            if (var3 == null) {
               var3 = new StringBuffer(var1);
               var3.append(this.tmpBuf_, 0, var1);
            } else {
               var3.append(this.tmpBuf_, 0, var1);
            }

            var2 = 0;
            var4 = var3;
         }

         this.tmpBuf_[var2] = this.readChar();
         var1 = var2 + 1;
         var3 = var4;
      }

      if (var3 == null) {
         return Sparta.intern(new String(this.tmpBuf_, 0, var1));
      } else {
         var3.append(this.tmpBuf_, 0, var1);
         return var3.toString();
      }
   }

   private char readNameStartChar() throws ParseException, IOException {
      char var1 = this.readChar();
      if (!isLetter(var1) && var1 != '_' && var1 != ':') {
         throw new ParseException(this, var1, "letter, underscore, colon");
      } else {
         return var1;
      }
   }

   private String readPeReference() throws ParseException, IOException {
      this.readChar('%');
      String var3 = this.readName();
      String var2 = (String)this.pes_.get(var3);
      String var1 = var2;
      if (var2 == null) {
         ParseLog var4 = this.log_;
         StringBuilder var5 = new StringBuilder();
         var5.append("No declaration of %");
         var5.append(var3);
         var5.append(";");
         var4.warning(var5.toString(), this.systemId_, this.getLineNumber());
         var1 = "";
      }

      this.readChar(';');
      return var1;
   }

   private final void readPi() throws ParseException, IOException {
      this.readSymbol(PI_BEGIN);

      while (true) {
         char[] var1 = QU_END;
         if (this.isSymbol(var1)) {
            this.readSymbol(var1);
            return;
         }

         this.readChar();
      }
   }

   private void readPossibleCharData() throws ParseException, IOException {
      label32:
      while (true) {
         int var1 = 0;

         while (!this.isChar('<') && !this.isChar('&') && !this.isSymbol(END_CDATA)) {
            this.tmpBuf_[var1] = this.readChar();
            if (this.tmpBuf_[var1] == '\r' && this.peekChar() == '\n') {
               this.tmpBuf_[var1] = this.readChar();
            }

            int var2 = var1 + 1;
            var1 = var2;
            if (var2 == 255) {
               this.handler_.characters(this.tmpBuf_, 0, 255);
               continue label32;
            }
         }

         if (var1 > 0) {
            this.handler_.characters(this.tmpBuf_, 0, var1);
         }

         return;
      }
   }

   private void readProlog() throws ParseException, EncodingMismatchException, IOException {
      if (this.isXmlDecl()) {
         this.readXmlDecl();
      }

      while (this.isMisc()) {
         this.readMisc();
      }

      if (this.isDocTypeDecl()) {
         this.readDocTypeDecl();

         while (this.isMisc()) {
            this.readMisc();
         }
      }
   }

   private final void readPubidLiteral() throws ParseException, IOException {
      this.readSystemLiteral();
   }

   private final char[] readReference() throws ParseException, IOException {
      return this.isSymbol(CHARREF_BEGIN) ? new char[]{this.readCharRef()} : this.readEntityRef().toCharArray();
   }

   private final void readS() throws ParseException, IOException {
      this.readChar(' ', '\t', '\r', '\n');

      while (this.isChar(' ', '\t', '\r', '\n')) {
         this.readChar();
      }
   }

   private final void readSymbol(char[] var1) throws ParseException, IOException {
      int var3 = var1.length;
      if (this.endPos_ - this.curPos_ < var3 && this.fillBuf(var3) <= 0) {
         this.ch_ = -1;
         throw new ParseException(this, "end of XML file", var1);
      } else {
         char[] var4 = this.cbuf_;
         int var2 = this.endPos_;
         this.ch_ = var4[var2 - 1];
         if (var2 - this.curPos_ >= var3) {
            for (int var5 = 0; var5 < var3; var5++) {
               if (this.cbuf_[this.curPos_ + var5] != var1[var5]) {
                  throw new ParseException(this, new String(this.cbuf_, this.curPos_, var3), var1);
               }
            }

            this.curPos_ += var3;
         } else {
            throw new ParseException(this, "end of XML file", var1);
         }
      }
   }

   private final void readSystemLiteral() throws ParseException, IOException {
      char var1 = this.readChar();

      while (this.peekChar() != var1) {
         this.readChar();
      }

      this.readChar(var1);
   }

   private void readVersionInfo() throws ParseException, IOException {
      this.readS();
      this.readSymbol(VERSION);
      this.readEq();
      char var1 = this.readChar('\'', '"');
      this.readVersionNum();
      this.readChar(var1);
   }

   private void readVersionNum() throws ParseException, IOException {
      this.readChar();

      while (this.isVersionNumChar()) {
         this.readChar();
      }
   }

   private void readXmlDecl() throws ParseException, EncodingMismatchException, IOException {
      this.readSymbol(XML_BEGIN);
      this.readVersionInfo();
      if (this.isS()) {
         this.readS();
      }

      if (this.isEncodingDecl()) {
         String var1 = this.readEncodingDecl();
         if (this.encoding_ != null && !var1.toLowerCase().equals(this.encoding_)) {
            throw new EncodingMismatchException(this.systemId_, var1, this.encoding_);
         }
      }

      while (true) {
         char[] var2 = QU_END;
         if (this.isSymbol(var2)) {
            this.readSymbol(var2);
            return;
         }

         this.readChar();
      }
   }

   final String getHistory() {
      return "";
   }

   int getLastCharRead() {
      return this.ch_;
   }

   @Override
   public int getLineNumber() {
      return this.lineNumber_;
   }

   ParseLog getLog() {
      return this.log_;
   }

   @Override
   public String getSystemId() {
      return this.systemId_;
   }

   @Override
   public String toString() {
      return this.systemId_;
   }
}
