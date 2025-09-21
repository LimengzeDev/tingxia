package androidx.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {
   MapCollections<K, V> mCollections;

   public ArrayMap() {
   }

   public ArrayMap(int var1) {
      super(var1);
   }

   public ArrayMap(SimpleArrayMap var1) {
      super(var1);
   }

   private MapCollections<K, V> getCollection() {
      if (this.mCollections == null) {
         this.mCollections = new MapCollections<K, V>(this) {
            final ArrayMap this$0;

            {
               this.this$0 = var1;
            }

            @Override
            protected void colClear() {
               this.this$0.clear();
            }

            @Override
            protected Object colGetEntry(int var1, int var2) {
               return this.this$0.mArray[(var1 << 1) + var2];
            }

            @Override
            protected Map<K, V> colGetMap() {
               return this.this$0;
            }

            @Override
            protected int colGetSize() {
               return this.this$0.mSize;
            }

            @Override
            protected int colIndexOfKey(Object var1) {
               return this.this$0.indexOfKey(var1);
            }

            @Override
            protected int colIndexOfValue(Object var1) {
               return this.this$0.indexOfValue(var1);
            }

            @Override
            protected void colPut(K var1, V var2) {
               this.this$0.put(var1, var2);
            }

            @Override
            protected void colRemoveAt(int var1) {
               this.this$0.removeAt(var1);
            }

            @Override
            protected V colSetValue(int var1, V var2) {
               return (V)this.this$0.setValueAt(var1, var2);
            }
         };
      }

      return this.mCollections;
   }

   public boolean containsAll(Collection<?> var1) {
      return MapCollections.containsAllHelper(this, var1);
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      return this.getCollection().getEntrySet();
   }

   @Override
   public Set<K> keySet() {
      return this.getCollection().getKeySet();
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      this.ensureCapacity(this.mSize + var1.size());

      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   public boolean removeAll(Collection<?> var1) {
      return MapCollections.removeAllHelper(this, var1);
   }

   public boolean retainAll(Collection<?> var1) {
      return MapCollections.retainAllHelper(this, var1);
   }

   @Override
   public Collection<V> values() {
      return this.getCollection().getValues();
   }
}
