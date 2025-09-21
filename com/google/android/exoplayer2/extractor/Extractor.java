package com.google.android.exoplayer2.extractor;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface Extractor {
   int RESULT_CONTINUE = 0;
   int RESULT_END_OF_INPUT = -1;
   int RESULT_SEEK = 1;

   void init(ExtractorOutput var1);

   int read(ExtractorInput var1, PositionHolder var2) throws IOException;

   void release();

   void seek(long var1, long var3);

   boolean sniff(ExtractorInput var1) throws IOException;

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ReadResult {
   }
}
