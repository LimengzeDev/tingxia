package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;

public interface ExtractorInput extends DataReader {
   void advancePeekPosition(int var1) throws IOException;

   boolean advancePeekPosition(int var1, boolean var2) throws IOException;

   long getLength();

   long getPeekPosition();

   long getPosition();

   int peek(byte[] var1, int var2, int var3) throws IOException;

   void peekFully(byte[] var1, int var2, int var3) throws IOException;

   boolean peekFully(byte[] var1, int var2, int var3, boolean var4) throws IOException;

   @Override
   int read(byte[] var1, int var2, int var3) throws IOException;

   void readFully(byte[] var1, int var2, int var3) throws IOException;

   boolean readFully(byte[] var1, int var2, int var3, boolean var4) throws IOException;

   void resetPeekPosition();

   <E extends Throwable> void setRetryPosition(long var1, E var3) throws E;

   int skip(int var1) throws IOException;

   void skipFully(int var1) throws IOException;

   boolean skipFully(int var1, boolean var2) throws IOException;
}
