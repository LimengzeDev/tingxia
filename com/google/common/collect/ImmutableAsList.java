package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class ImmutableAsList<E> extends ImmutableList<E> {
   private void readObject(ObjectInputStream var1) throws InvalidObjectException {
      throw new InvalidObjectException("Use SerializedForm");
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.delegateCollection().contains(var1);
   }

   abstract ImmutableCollection<E> delegateCollection();

   @Override
   public boolean isEmpty() {
      return this.delegateCollection().isEmpty();
   }

   @Override
   boolean isPartialView() {
      return this.delegateCollection().isPartialView();
   }

   @Override
   public int size() {
      return this.delegateCollection().size();
   }

   @Override
   Object writeReplace() {
      return new ImmutableAsList.SerializedForm(this.delegateCollection());
   }

   static class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      final ImmutableCollection<?> collection;

      SerializedForm(ImmutableCollection<?> var1) {
         this.collection = var1;
      }

      Object readResolve() {
         return this.collection.asList();
      }
   }
}
