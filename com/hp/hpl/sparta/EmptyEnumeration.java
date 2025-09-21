package com.hp.hpl.sparta;

import java.util.Enumeration;
import java.util.NoSuchElementException;

class EmptyEnumeration implements Enumeration {
   @Override
   public boolean hasMoreElements() {
      return false;
   }

   @Override
   public Object nextElement() {
      throw new NoSuchElementException();
   }
}
