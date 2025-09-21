package org.slf4j;

import java.io.Serializable;
import java.util.Iterator;

public interface Marker extends Serializable {
   String ANY_MARKER = "*";
   String ANY_NON_NULL_MARKER = "+";

   void add(Marker var1);

   boolean contains(String var1);

   boolean contains(Marker var1);

   @Override
   boolean equals(Object var1);

   String getName();

   boolean hasChildren();

   boolean hasReferences();

   @Override
   int hashCode();

   Iterator<Marker> iterator();

   boolean remove(Marker var1);
}
