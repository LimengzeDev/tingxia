package com.google.android.exoplayer2.source.mediaparser;

import android.media.MediaParser.SeekableInputReader;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class InputReaderAdapterV30 implements SeekableInputReader {
   private long currentPosition;
   private DataReader dataReader;
   private long lastSeekPosition;
   private long resourceLength;

   public long getAndResetSeekPosition() {
      long var1 = this.lastSeekPosition;
      this.lastSeekPosition = -1L;
      return var1;
   }

   public long getLength() {
      return this.resourceLength;
   }

   public long getPosition() {
      return this.currentPosition;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      var2 = ((DataReader)Util.castNonNull(this.dataReader)).read(var1, var2, var3);
      this.currentPosition += (long)var2;
      return var2;
   }

   public void seekToPosition(long var1) {
      this.lastSeekPosition = var1;
   }

   public void setCurrentPosition(long var1) {
      this.currentPosition = var1;
   }

   public void setDataReader(DataReader var1, long var2) {
      this.dataReader = var1;
      this.resourceLength = var2;
      this.lastSeekPosition = -1L;
   }
}
