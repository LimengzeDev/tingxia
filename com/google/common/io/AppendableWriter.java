package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class AppendableWriter extends Writer {
   private boolean closed;
   private final Appendable target;

   AppendableWriter(Appendable var1) {
      this.target = Preconditions.checkNotNull(var1);
   }

   private void checkNotClosed() throws IOException {
      if (this.closed) {
         throw new IOException("Cannot write to a closed writer.");
      }
   }

   @Override
   public Writer append(char var1) throws IOException {
      this.checkNotClosed();
      this.target.append(var1);
      return this;
   }

   @Override
   public Writer append(@CheckForNull CharSequence var1) throws IOException {
      this.checkNotClosed();
      this.target.append(var1);
      return this;
   }

   @Override
   public Writer append(@CheckForNull CharSequence var1, int var2, int var3) throws IOException {
      this.checkNotClosed();
      this.target.append(var1, var2, var3);
      return this;
   }

   @Override
   public void close() throws IOException {
      this.closed = true;
      Appendable var1 = this.target;
      if (var1 instanceof Closeable) {
         ((Closeable)var1).close();
      }
   }

   @Override
   public void flush() throws IOException {
      this.checkNotClosed();
      Appendable var1 = this.target;
      if (var1 instanceof Flushable) {
         ((Flushable)var1).flush();
      }
   }

   @Override
   public void write(int var1) throws IOException {
      this.checkNotClosed();
      this.target.append((char)var1);
   }

   @Override
   public void write(String var1) throws IOException {
      Preconditions.checkNotNull(var1);
      this.checkNotClosed();
      this.target.append(var1);
   }

   @Override
   public void write(String var1, int var2, int var3) throws IOException {
      Preconditions.checkNotNull(var1);
      this.checkNotClosed();
      this.target.append(var1, var2, var3 + var2);
   }

   @Override
   public void write(char[] var1, int var2, int var3) throws IOException {
      this.checkNotClosed();
      this.target.append(new String(var1, var2, var3));
   }
}
