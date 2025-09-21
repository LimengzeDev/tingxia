package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {
   protected ForwardingMap() {
   }

   @Override
   public void clear() {
      this.delegate().clear();
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.delegate().containsKey(var1);
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      return this.delegate().containsValue(var1);
   }

   protected abstract Map<K, V> delegate();

   @Override
   public Set<Entry<K, V>> entrySet() {
      return this.delegate().entrySet();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != this && !this.delegate().equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      return this.delegate().get(var1);
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @Override
   public boolean isEmpty() {
      return this.delegate().isEmpty();
   }

   @Override
   public Set<K> keySet() {
      return this.delegate().keySet();
   }

   @CheckForNull
   @Override
   public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.delegate().put((K)var1, (V)var2);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      this.delegate().putAll(var1);
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1) {
      return this.delegate().remove(var1);
   }

   @Override
   public int size() {
      return this.delegate().size();
   }

   protected void standardClear() {
      Iterators.clear(this.entrySet().iterator());
   }

   protected boolean standardContainsKey(@CheckForNull Object var1) {
      return Maps.containsKeyImpl(this, var1);
   }

   protected boolean standardContainsValue(@CheckForNull Object var1) {
      return Maps.containsValueImpl(this, var1);
   }

   protected boolean standardEquals(@CheckForNull Object var1) {
      return Maps.equalsImpl(this, var1);
   }

   protected int standardHashCode() {
      return Sets.hashCodeImpl(this.entrySet());
   }

   protected boolean standardIsEmpty() {
      return this.entrySet().iterator().hasNext() ^ true;
   }

   protected void standardPutAll(Map<? extends K, ? extends V> var1) {
      Maps.putAllImpl(this, var1);
   }

   @CheckForNull
   protected V standardRemove(@CheckForNull Object var1) {
      Iterator var2 = this.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (Objects.equal(var3.getKey(), var1)) {
            var1 = var3.getValue();
            var2.remove();
            return (V)var1;
         }
      }

      return null;
   }

   protected String standardToString() {
      return Maps.toStringImpl(this);
   }

   @Override
   public Collection<V> values() {
      return this.delegate().values();
   }

   protected abstract class StandardEntrySet extends Maps.EntrySet<K, V> {
      final ForwardingMap this$0;

      public StandardEntrySet(ForwardingMap var1) {
         this.this$0 = var1;
      }

      @Override
      Map<K, V> map() {
         return this.this$0;
      }
   }

   protected class StandardKeySet extends Maps.KeySet<K, V> {
      public StandardKeySet(ForwardingMap var1) {
         super(var1);
      }
   }

   protected class StandardValues extends Maps.Values<K, V> {
      public StandardValues(ForwardingMap var1) {
         super(var1);
      }
   }
}
