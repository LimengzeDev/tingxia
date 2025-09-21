package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface EbmlProcessor {
   int ELEMENT_TYPE_BINARY = 4;
   int ELEMENT_TYPE_FLOAT = 5;
   int ELEMENT_TYPE_MASTER = 1;
   int ELEMENT_TYPE_STRING = 3;
   int ELEMENT_TYPE_UNKNOWN = 0;
   int ELEMENT_TYPE_UNSIGNED_INT = 2;

   void binaryElement(int var1, int var2, ExtractorInput var3) throws IOException;

   void endMasterElement(int var1) throws ParserException;

   void floatElement(int var1, double var2) throws ParserException;

   int getElementType(int var1);

   void integerElement(int var1, long var2) throws ParserException;

   boolean isLevel1Element(int var1);

   void startMasterElement(int var1, long var2, long var4) throws ParserException;

   void stringElement(int var1, String var2) throws ParserException;

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({java.lang.annotation.ElementType.TYPE_USE})
   public @interface ElementType {
   }
}
