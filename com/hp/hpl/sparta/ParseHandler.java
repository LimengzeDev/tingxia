package com.hp.hpl.sparta;

public interface ParseHandler {
   void characters(char[] var1, int var2, int var3) throws ParseException;

   void endDocument() throws ParseException;

   void endElement(Element var1) throws ParseException;

   ParseSource getParseSource();

   void setParseSource(ParseSource var1);

   void startDocument() throws ParseException;

   void startElement(Element var1) throws ParseException;
}
