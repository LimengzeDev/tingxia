package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface SampleStream {
   int FLAG_OMIT_SAMPLE_DATA = 4;
   int FLAG_PEEK = 1;
   int FLAG_REQUIRE_FORMAT = 2;

   boolean isReady();

   void maybeThrowError() throws IOException;

   int readData(FormatHolder var1, DecoderInputBuffer var2, int var3);

   int skipData(long var1);

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ReadDataResult {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ReadFlags {
   }
}
