package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {
   private static final long serialVersionUID = 0L;
   private transient Map<K, V> delegate;
   @CheckForNull
   private transient Set<Entry<K, V>> entrySet;
   transient AbstractBiMap<V, K> inverse;
   @CheckForNull
   private transient Set<K> keySet;
   @CheckForNull
   private transient Set<V> valueSet;

   private AbstractBiMap(Map<K, V> var1, AbstractBiMap<V, K> var2) {
      this.delegate = var1;
      this.inverse = var2;
   }

   AbstractBiMap(Map<K, V> var1, Map<V, K> var2) {
      this.setDelegates(var1, var2);
   }

   @CheckForNull
   private V putInBothMaps(@ParametricNullness K var1, @ParametricNullness V var2, boolean var3) {
      this.checkKey((K)var1);
      this.checkValue((V)var2);
      boolean var4 = this.containsKey(var1);
      if (var4 && Objects.equal(var2, this.get(var1))) {
         return (V)var2;
      } else {
         if (var3) {
            this.inverse().remove(var2);
         } else {
            Preconditions.checkArgument(this.containsValue(var2) ^ true, "value already present: %s", var2);
         }

         Object var5 = this.delegate.put((K)var1, (V)var2);
         this.updateInverseMap((K)var1, var4, (V)var5, (V)var2);
         return (V)var5;
      }
   }

   @ParametricNullness
   private V removeFromBothMaps(@CheckForNull Object var1) {
      var1 = NullnessCasts.uncheckedCastNullableTToT(this.delegate.remove(var1));
      this.removeFromInverseMap((V)var1);
      return (V)var1;
   }

   private void removeFromInverseMap(@ParametricNullness V var1) {
      this.inverse.delegate.remove(var1);
   }

   private void updateInverseMap(@ParametricNullness K var1, boolean var2, @CheckForNull V var3, @ParametricNullness V var4) {
      if (var2) {
         this.removeFromInverseMap(NullnessCasts.uncheckedCastNullableTToT((V)var3));
      }

      this.inverse.delegate.put((V)var4, (K)var1);
   }

   @ParametricNullness
   K checkKey(@ParametricNullness K var1) {
      return (K)var1;
   }

   @ParametricNullness
   V checkValue(@ParametricNullness V var1) {
      return (V)var1;
   }

   @Override
   public void clear() {
      this.delegate.clear();
      this.inverse.delegate.clear();
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      return this.inverse.containsKey(var1);
   }

   @Override
   protected Map<K, V> delegate() {
      return this.delegate;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Set var2 = this.entrySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new AbstractBiMap.EntrySet(this);
         this.entrySet = (Set<Entry<K, V>>)var1;
      }

      return (Set<Entry<K, V>>)var1;
   }

   Iterator<Entry<K, V>> entrySetIterator() {
      return new Iterator<Entry<K, V>>(this, this.delegate.entrySet().iterator()) {
         @CheckForNull
         Entry<K, V> entry;
         final AbstractBiMap this$0;
         final Iterator val$iterator;

         {
            this.this$0 = var1;
            this.val$iterator = var2;
         }

         @Override
         public boolean hasNext() {
            return this.val$iterator.hasNext();
         }

         public Entry<K, V> next() {
            Entry var1 = (Entry)this.val$iterator.next();
            this.entry = var1;
            return this.this$0.new BiMapEntry(this.this$0, var1);
         }

         @Override
         public void remove() {
            Entry var1 = this.entry;
            if (var1 != null) {
               Object var2 = var1.getValue();
               this.val$iterator.remove();
               this.this$0.removeFromInverseMap(var2);
               this.entry = null;
            } else {
               throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
         }
      };
   }

   @CheckForNull
   @Override
   public V forcePut(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.putInBothMaps((K)var1, (V)var2, true);
   }

   @Override
   public BiMap<V, K> inverse() {
      return this.inverse;
   }

   @Override
   public Set<K> keySet() {
      Set var2 = this.keySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new AbstractBiMap.KeySet(this);
         this.keySet = (Set<K>)var1;
      }

      return (Set<K>)var1;
   }

   AbstractBiMap<V, K> makeInverse(Map<V, K> var1) {
      return new AbstractBiMap.Inverse<>(var1, this);
   }

   @CheckForNull
   @Override
   public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.putInBothMaps((K)var1, (V)var2, false);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1) {
      if (this.containsKey(var1)) {
         var1 = this.removeFromBothMaps(var1);
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   void setDelegates(Map<K, V> var1, Map<V, K> var2) {
      Map var5 = this.delegate;
      boolean var4 = true;
      boolean var3;
      if (var5 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      if (this.inverse == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      Preconditions.checkArgument(var1.isEmpty());
      Preconditions.checkArgument(var2.isEmpty());
      if (var1 != var2) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.delegate = var1;
      this.inverse = this.makeInverse(var2);
   }

   void setInverse(AbstractBiMap<V, K> var1) {
      this.inverse = var1;
   }

   @Override
   public Set<V> values() {
      Set var2 = this.valueSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new AbstractBiMap.ValueSet(this);
         this.valueSet = (Set<V>)var1;
      }

      return (Set<V>)var1;
   }

   class BiMapEntry extends ForwardingMapEntry<K, V> {
      private final Entry<K, V> delegate;
      final AbstractBiMap this$0;

      BiMapEntry(Entry<K, V> var1, Entry var2) {
         this.this$0 = var1;
         this.delegate = var2;
      }

      @Override
      protected Entry<K, V> delegate() {
         return this.delegate;
      }

      @Override
      public V setValue(V var1) {
         this.this$0.checkValue(var1);
         Preconditions.checkState(this.this$0.entrySet().contains(this), "entry no longer in map");
         if (Objects.equal(var1, this.getValue())) {
            return (V)var1;
         } else {
            Preconditions.checkArgument(this.this$0.containsValue(var1) ^ true, "value already present: %s", var1);
            Object var2 = this.delegate.setValue((V)var1);
            Preconditions.checkState(Objects.equal(var1, this.this$0.get(this.getKey())), "entry no longer in map");
            this.this$0.updateInverseMap(this.getKey(), true, var2, var1);
            return (V)var2;
         }
      }
   }

   private class EntrySet extends ForwardingSet<Entry<K, V>> {
      final Set<Entry<K, V>> esDelegate;
      final AbstractBiMap this$0;

      private EntrySet(AbstractBiMap var1) {
         this.this$0 = var1;
         this.esDelegate = var1.delegate.entrySet();
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return Maps.containsEntryImpl(this.delegate(), var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.standardContainsAll(var1);
      }

      @Override
      protected Set<Entry<K, V>> delegate() {
         return this.esDelegate;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return this.this$0.entrySetIterator();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (this.esDelegate.contains(var1) && var1 instanceof Entry) {
            var1 = var1;
            this.this$0.inverse.delegate.remove(var1.getValue());
            this.esDelegate.remove(var1);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray((T[])var1);
      }
   }

   static class Inverse<K, V> extends AbstractBiMap<K, V> {
      private static final long serialVersionUID = 0L;

      Inverse(Map<K, V> var1, AbstractBiMap<V, K> var2) {
         super(var1, var2);
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.setInverse((AbstractBiMap<V, K>)var1.readObject());
      }

      private void writeObject(ObjectOutputStream var1) throws IOException {
         var1.defaultWriteObject();
         var1.writeObject(this.inverse());
      }

      @ParametricNullness
      @Override
      K checkKey(@ParametricNullness K var1) {
         return this.inverse.checkValue((K)var1);
      }

      @ParametricNullness
      @Override
      V checkValue(@ParametricNullness V var1) {
         return this.inverse.checkKey((V)var1);
      }

      Object readResolve() {
         return this.inverse().inverse();
      }
   }

   private class KeySet extends ForwardingSet<K> {
      final AbstractBiMap this$0;

      private KeySet(AbstractBiMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      protected Set<K> delegate() {
         return this.this$0.delegate.keySet();
      }

      @Override
      public Iterator<K> iterator() {
         return Maps.keyIterator(this.this$0.entrySet().iterator());
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (!this.contains(var1)) {
            return false;
         } else {
            this.this$0.removeFromBothMaps(var1);
            return true;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }
   }

   private class ValueSet extends ForwardingSet<V> {
      final AbstractBiMap this$0;
      final Set<V> valuesDelegate;

      private ValueSet(AbstractBiMap var1) {
         this.this$0 = var1;
         this.valuesDelegate = var1.inverse.keySet();
      }

      @Override
      protected Set<V> delegate() {
         return this.valuesDelegate;
      }

      @Override
      public Iterator<V> iterator() {
         return Maps.valueIterator(this.this$0.entrySet().iterator());
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray((T[])var1);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }
   }
}
