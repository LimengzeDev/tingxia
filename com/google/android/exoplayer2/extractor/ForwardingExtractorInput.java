package com.google.android.exoplayer2.extractor;

import java.io.IOException;

public class ForwardingExtractorInput implements ExtractorInput {
   private final ExtractorInput input;

   public ForwardingExtractorInput(ExtractorInput var1) {
      this.input = var1;
   }

   @Override
   public void advancePeekPosition(int var1) throws IOException {
      this.input.advancePeekPosition(var1);
   }

   @Override
   public boolean advancePeekPosition(int var1, boolean var2) throws IOException {
      return this.input.advancePeekPosition(var1, var2);
   }

   @Override
   public long getLength() {
      return this.input.getLength();
   }

   @Override
   public long getPeekPosition() {
      return this.input.getPeekPosition();
   }

   @Override
   public long getPosition() {
      return this.input.getPosition();
   }

   @Override
   public int peek(byte[] var1, int var2, int var3) throws IOException {
      return this.input.peek(var1, var2, var3);
   }

   @Override
   public void peekFully(byte[] var1, int var2, int var3) throws IOException {
      this.input.peekFully(var1, var2, var3);
   }

   @Override
   public boolean peekFully(byte[] var1, int var2, int var3, boolean var4) throws IOException {
      return this.input.peekFully(var1, var2, var3, var4);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      return this.input.read(var1, var2, var3);
   }

   @Override
   public void readFully(byte[] var1, int var2, int var3) throws IOException {
      this.input.readFully(var1, var2, var3);
   }

   @Override
   public boolean readFully(byte[] var1, int var2, int var3, boolean var4) throws IOException {
      return this.input.readFully(var1, var2, var3, var4);
   }

   @Override
   public void resetPeekPosition() {
      this.input.resetPeekPosition();
   }

   @Override
   public <E extends Throwable> void setRetryPosition(long var1, E var3) throws E {
      this.input.setRetryPosition(var1, var3);
   }

   @Override
   public int skip(int var1) throws IOException {
      return this.input.skip(var1);
   }

   @Override
   public void skipFully(int var1) throws IOException {
      this.input.skipFully(var1);
   }

   @Override
   public boolean skipFully(int var1, boolean var2) throws IOException {
      return this.input.skipFully(var1, var2);
   }
}
