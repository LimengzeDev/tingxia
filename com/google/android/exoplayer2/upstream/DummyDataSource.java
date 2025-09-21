package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;

public final class DummyDataSource implements DataSource {
   public static final DataSource$Factory FACTORY = DummyDataSource$$ExternalSyntheticLambda0.INSTANCE;
   public static final DummyDataSource INSTANCE = new DummyDataSource();

   private DummyDataSource() {
   }

   public void addTransferListener(TransferListener var1) {
   }

   public void close() {
   }

   public Uri getUri() {
      return null;
   }

   public long open(DataSpec var1) throws IOException {
      throw new IOException("DummyDataSource cannot be opened");
   }

   public int read(byte[] var1, int var2, int var3) {
      throw new UnsupportedOperationException();
   }
}
