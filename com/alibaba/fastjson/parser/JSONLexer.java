package com.alibaba.fastjson.parser;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Locale;
import java.util.TimeZone;

public interface JSONLexer {
   int ARRAY = 2;
   int END = 4;
   char EOI = '\u001a';
   int NOT_MATCH = -1;
   int NOT_MATCH_NAME = -2;
   int OBJECT = 1;
   int UNKNOWN = 0;
   int VALUE = 3;
   int VALUE_NULL = 5;

   byte[] bytesValue();

   void close();

   void config(Feature var1, boolean var2);

   Number decimalValue(boolean var1);

   BigDecimal decimalValue();

   float floatValue();

   char getCurrent();

   int getFeatures();

   Locale getLocale();

   TimeZone getTimeZone();

   String info();

   int intValue();

   Number integerValue();

   boolean isBlankInput();

   boolean isEnabled(int var1);

   boolean isEnabled(Feature var1);

   boolean isRef();

   long longValue();

   char next();

   void nextToken();

   void nextToken(int var1);

   void nextTokenWithColon();

   void nextTokenWithColon(int var1);

   String numberString();

   int pos();

   void resetStringPosition();

   boolean scanBoolean(char var1);

   BigDecimal scanDecimal(char var1);

   double scanDouble(char var1);

   Enum<?> scanEnum(Class<?> var1, SymbolTable var2, char var3);

   float scanFloat(char var1);

   int scanInt(char var1);

   long scanLong(char var1);

   void scanNumber();

   String scanString(char var1);

   void scanString();

   void scanStringArray(Collection<String> var1, char var2);

   String scanSymbol(SymbolTable var1);

   String scanSymbol(SymbolTable var1, char var2);

   String scanSymbolUnQuoted(SymbolTable var1);

   String scanSymbolWithSeperator(SymbolTable var1, char var2);

   String scanTypeName(SymbolTable var1);

   void setFeatures(int var1);

   void setLocale(Locale var1);

   void setTimeZone(TimeZone var1);

   void skipWhitespace();

   String stringVal();

   int token();

   String tokenName();
}
