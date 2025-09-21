package com.google.firebase.database.collection;

import java.util.Comparator;

public class StandardComparator<A extends Comparable<A>> implements Comparator<A> {
   private static StandardComparator INSTANCE = new StandardComparator();

   private StandardComparator() {
   }

   public static <T extends Comparable<T>> StandardComparator<T> getComparator(Class<T> var0) {
      return INSTANCE;
   }

   public int compare(A var1, A var2) {
      return var1.compareTo(var2);
   }
}
