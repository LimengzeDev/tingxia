package com.hp.hpl.sparta;

class BuildDocument implements DocumentSource, ParseHandler {
   private Element currentElement_ = null;
   private final Document doc_ = new Document();
   private final ParseLog log_;
   private ParseSource parseSource_ = null;

   public BuildDocument() {
      this(null);
   }

   public BuildDocument(ParseLog var1) {
      ParseLog var2 = var1;
      if (var1 == null) {
         var2 = DEFAULT_LOG;
      }

      this.log_ = var2;
   }

   @Override
   public void characters(char[] var1, int var2, int var3) {
      Element var4 = this.currentElement_;
      if (var4.getLastChild() instanceof Text) {
         ((Text)var4.getLastChild()).appendData(var1, var2, var3);
      } else {
         var4.appendChildNoChecking(new Text(new String(var1, var2, var3)));
      }
   }

   @Override
   public void endDocument() {
   }

   @Override
   public void endElement(Element var1) {
      this.currentElement_ = this.currentElement_.getParentNode();
   }

   @Override
   public Document getDocument() {
      return this.doc_;
   }

   @Override
   public int getLineNumber() {
      ParseSource var1 = this.parseSource_;
      return var1 != null ? var1.getLineNumber() : -1;
   }

   @Override
   public ParseSource getParseSource() {
      return this.parseSource_;
   }

   @Override
   public String getSystemId() {
      ParseSource var1 = this.parseSource_;
      return var1 != null ? var1.getSystemId() : null;
   }

   @Override
   public void setParseSource(ParseSource var1) {
      this.parseSource_ = var1;
      this.doc_.setSystemId(var1.toString());
   }

   @Override
   public void startDocument() {
   }

   @Override
   public void startElement(Element var1) {
      Element var2 = this.currentElement_;
      if (var2 == null) {
         this.doc_.setDocumentElement(var1);
      } else {
         var2.appendChild(var1);
      }

      this.currentElement_ = var1;
   }

   @Override
   public String toString() {
      if (this.parseSource_ != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("BuildDoc: ");
         var1.append(this.parseSource_.toString());
         return var1.toString();
      } else {
         return null;
      }
   }
}
