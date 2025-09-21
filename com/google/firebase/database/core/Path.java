package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class Path implements Iterable<ChildKey>, Comparable<Path> {
   private static final Path EMPTY_PATH = new Path("");
   private final int end;
   private final ChildKey[] pieces;
   private final int start;

   public Path(String var1) {
      String[] var6 = var1.split("/", -1);
      int var5 = var6.length;
      int var3 = 0;
      int var2 = 0;

      while (var3 < var5) {
         int var4 = var2;
         if (var6[var3].length() > 0) {
            var4 = var2 + 1;
         }

         var3++;
         var2 = var4;
      }

      this.pieces = new ChildKey[var2];
      var5 = var6.length;
      int var10 = 0;
      var3 = 0;

      while (var10 < var5) {
         var1 = var6[var10];
         var2 = var3;
         if (var1.length() > 0) {
            this.pieces[var3] = ChildKey.fromString(var1);
            var2 = var3 + 1;
         }

         var10++;
         var3 = var2;
      }

      this.start = 0;
      this.end = this.pieces.length;
   }

   public Path(List<String> var1) {
      this.pieces = new ChildKey[var1.size()];
      Iterator var4 = var1.iterator();

      for (int var2 = 0; var4.hasNext(); var2++) {
         String var3 = (String)var4.next();
         this.pieces[var2] = ChildKey.fromString(var3);
      }

      this.start = 0;
      this.end = var1.size();
   }

   public Path(ChildKey... var1) {
      this.pieces = Arrays.copyOf(var1, var1.length);
      this.start = 0;
      this.end = var1.length;
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         boolean var4;
         if (var1[var2] != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "Can't construct a path with a null value!");
      }
   }

   private Path(ChildKey[] var1, int var2, int var3) {
      this.pieces = var1;
      this.start = var2;
      this.end = var3;
   }

   public static Path getEmptyPath() {
      return EMPTY_PATH;
   }

   public static Path getRelative(Path var0, Path var1) {
      ChildKey var2 = var0.getFront();
      ChildKey var3 = var1.getFront();
      if (var2 == null) {
         return var1;
      } else if (var2.equals(var3)) {
         return getRelative(var0.popFront(), var1.popFront());
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("INTERNAL ERROR: ");
         var4.append(var1);
         var4.append(" is not contained in ");
         var4.append(var0);
         throw new DatabaseException(var4.toString());
      }
   }

   public List<String> asList() {
      ArrayList var1 = new ArrayList(this.size());
      Iterator var2 = this.iterator();

      while (var2.hasNext()) {
         var1.add(((ChildKey)var2.next()).asString());
      }

      return var1;
   }

   public Path child(Path var1) {
      int var2 = this.size() + var1.size();
      ChildKey[] var3 = new ChildKey[var2];
      System.arraycopy(this.pieces, this.start, var3, 0, this.size());
      System.arraycopy(var1.pieces, var1.start, var3, this.size(), var1.size());
      return new Path(var3, 0, var2);
   }

   public Path child(ChildKey var1) {
      int var3 = this.size();
      int var2 = var3 + 1;
      ChildKey[] var4 = new ChildKey[var2];
      System.arraycopy(this.pieces, this.start, var4, 0, var3);
      var4[var3] = var1;
      return new Path(var4, 0, var2);
   }

   public int compareTo(Path var1) {
      int var3 = this.start;
      int var2 = var1.start;

      while (true) {
         int var4 = this.end;
         if (var3 >= var4 || var2 >= var1.end) {
            if (var3 == var4 && var2 == var1.end) {
               return 0;
            } else {
               return var3 == var4 ? -1 : 1;
            }
         }

         var4 = this.pieces[var3].compareTo(var1.pieces[var2]);
         if (var4 != 0) {
            return var4;
         }

         var3++;
         var2++;
      }
   }

   public boolean contains(Path var1) {
      if (this.size() > var1.size()) {
         return false;
      } else {
         int var3 = this.start;

         for (int var2 = var1.start; var3 < this.end; var2++) {
            if (!this.pieces[var3].equals(var1.pieces[var2])) {
               return false;
            }

            var3++;
         }

         return true;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Path)) {
         return false;
      } else if (this == var1) {
         return true;
      } else {
         var1 = var1;
         if (this.size() != var1.size()) {
            return false;
         } else {
            int var3 = this.start;

            for (int var2 = var1.start; var3 < this.end && var2 < var1.end; var2++) {
               if (!this.pieces[var3].equals(var1.pieces[var2])) {
                  return false;
               }

               var3++;
            }

            return true;
         }
      }
   }

   public ChildKey getBack() {
      return !this.isEmpty() ? this.pieces[this.end - 1] : null;
   }

   public ChildKey getFront() {
      return this.isEmpty() ? null : this.pieces[this.start];
   }

   public Path getParent() {
      return this.isEmpty() ? null : new Path(this.pieces, this.start, this.end - 1);
   }

   @Override
   public int hashCode() {
      int var1 = this.start;

      int var2;
      for (var2 = 0; var1 < this.end; var1++) {
         var2 = var2 * 37 + this.pieces[var1].hashCode();
      }

      return var2;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.start >= this.end) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<ChildKey> iterator() {
      return new Iterator<ChildKey>(this) {
         int offset;
         final Path this$0;

         {
            this.this$0 = var1;
            this.offset = var1.start;
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.offset < this.this$0.end) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public ChildKey next() {
            if (this.hasNext()) {
               ChildKey[] var2 = this.this$0.pieces;
               int var1 = this.offset;
               ChildKey var3 = var2[var1];
               this.offset = var1 + 1;
               return var3;
            } else {
               throw new NoSuchElementException("No more elements.");
            }
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException("Can't remove component from immutable Path!");
         }
      };
   }

   public Path popFront() {
      int var2 = this.start;
      int var1 = var2;
      if (!this.isEmpty()) {
         var1 = var2 + 1;
      }

      return new Path(this.pieces, var1, this.end);
   }

   public int size() {
      return this.end - this.start;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "/";
      } else {
         StringBuilder var2 = new StringBuilder();

         for (int var1 = this.start; var1 < this.end; var1++) {
            var2.append("/");
            var2.append(this.pieces[var1].asString());
         }

         return var2.toString();
      }
   }

   public String wireFormat() {
      if (this.isEmpty()) {
         return "/";
      } else {
         StringBuilder var2 = new StringBuilder();

         for (int var1 = this.start; var1 < this.end; var1++) {
            if (var1 > this.start) {
               var2.append("/");
            }

            var2.append(this.pieces[var1].asString());
         }

         return var2.toString();
      }
   }
}
