package com.hp.hpl.sparta;

public class DefaultParseHandler implements ParseHandler {
   private ParseSource parseSource_ = null;

   @Override
   public void characters(char[] var1, int var2, int var3) throws ParseException {
   }

   @Override
   public void endDocument() throws ParseException {
   }

   @Override
   public void endElement(Element var1) throws ParseException {
   }

   @Override
   public ParseSource getParseSource() {
      return this.parseSource_;
   }

   @Override
   public void setParseSource(ParseSource var1) {
      this.parseSource_ = var1;
   }

   @Override
   public void startDocument() throws ParseException {
   }

   @Override
   public void startElement(Element var1) throws ParseException {
   }
}
