package com.google.android.exoplayer2.database;

import android.database.SQLException;
import java.io.IOException;

public final class DatabaseIOException extends IOException {
   public DatabaseIOException(SQLException var1) {
      super(var1);
   }

   public DatabaseIOException(SQLException var1, String var2) {
      super(var2, var1);
   }
}
