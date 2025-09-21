package com.google.firebase.database.connection.util;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StringListReader extends Reader {
   private int charPos;
   private boolean closed;
   private boolean frozen;
   private int markedCharPos;
   private int markedStringListPos;
   private int stringListPos;
   private List<String> strings = null;

   public StringListReader() {
      this.closed = false;
      this.markedCharPos = this.charPos;
      this.markedStringListPos = this.stringListPos;
      this.frozen = false;
      this.strings = new ArrayList<>();
   }

   private long advance(long var1) {
      long var4 = 0L;

      while (this.stringListPos < this.strings.size() && var4 < var1) {
         int var3 = this.currentStringRemainingChars();
         long var6 = var1 - var4;
         long var8 = (long)var3;
         if (var6 < var8) {
            this.charPos = (int)((long)this.charPos + var6);
            var4 += var6;
         } else {
            var4 += var8;
            this.charPos = 0;
            this.stringListPos++;
         }
      }

      return var4;
   }

   private void checkState() throws IOException {
      if (!this.closed) {
         if (!this.frozen) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
         }
      } else {
         throw new IOException("Stream already closed");
      }
   }

   private String currentString() {
      String var1;
      if (this.stringListPos < this.strings.size()) {
         var1 = this.strings.get(this.stringListPos);
      } else {
         var1 = null;
      }

      return var1;
   }

   private int currentStringRemainingChars() {
      String var2 = this.currentString();
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.length() - this.charPos;
      }

      return var1;
   }

   public void addString(String var1) {
      if (!this.frozen) {
         if (var1.length() > 0) {
            this.strings.add(var1);
         }
      } else {
         throw new IllegalStateException("Trying to add string after reading");
      }
   }

   @Override
   public void close() throws IOException {
      this.checkState();
      this.closed = true;
   }

   public void freeze() {
      if (!this.frozen) {
         this.frozen = true;
      } else {
         throw new IllegalStateException("Trying to freeze frozen StringListReader");
      }
   }

   @Override
   public void mark(int var1) throws IOException {
      this.checkState();
      this.markedCharPos = this.charPos;
      this.markedStringListPos = this.stringListPos;
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   @Override
   public int read() throws IOException {
      this.checkState();
      String var2 = this.currentString();
      if (var2 == null) {
         return -1;
      } else {
         char var1 = var2.charAt(this.charPos);
         this.advance(1L);
         return var1;
      }
   }

   @Override
   public int read(CharBuffer var1) throws IOException {
      this.checkState();
      int var3 = var1.remaining();
      String var6 = this.currentString();

      int var2;
      for (var2 = 0; var3 > 0 && var6 != null; var6 = this.currentString()) {
         int var4 = Math.min(var6.length() - this.charPos, var3);
         var6 = this.strings.get(this.stringListPos);
         int var5 = this.charPos;
         var1.put(var6, var5, var5 + var4);
         var3 -= var4;
         var2 += var4;
         this.advance((long)var4);
      }

      return var2 <= 0 && var6 == null ? -1 : var2;
   }

   @Override
   public int read(char[] var1, int var2, int var3) throws IOException {
      this.checkState();
      String var7 = this.currentString();

      int var4;
      for (var4 = 0; var7 != null && var4 < var3; var7 = this.currentString()) {
         int var5 = Math.min(this.currentStringRemainingChars(), var3 - var4);
         int var6 = this.charPos;
         var7.getChars(var6, var6 + var5, var1, var2 + var4);
         var4 += var5;
         this.advance((long)var5);
      }

      return var4 <= 0 && var7 == null ? -1 : var4;
   }

   @Override
   public boolean ready() throws IOException {
      this.checkState();
      return true;
   }

   @Override
   public void reset() throws IOException {
      this.charPos = this.markedCharPos;
      this.stringListPos = this.markedStringListPos;
   }

   @Override
   public long skip(long var1) throws IOException {
      this.checkState();
      return this.advance(var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.strings.iterator();

      while (var2.hasNext()) {
         var1.append((String)var2.next());
      }

      return var1.toString();
   }
}
