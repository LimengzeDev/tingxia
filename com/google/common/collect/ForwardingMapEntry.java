package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Entry<K, V> {
   protected ForwardingMapEntry() {
   }

   protected abstract Entry<K, V> delegate();

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return this.delegate().equals(var1);
   }

   @ParametricNullness
   @Override
   public K getKey() {
      return this.delegate().getKey();
   }

   @ParametricNullness
   @Override
   public V getValue() {
      return this.delegate().getValue();
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @ParametricNullness
   @Override
   public V setValue(@ParametricNullness V var1) {
      return this.delegate().setValue((V)var1);
   }

   protected boolean standardEquals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Entry;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (Objects.equal(this.getKey(), var1.getKey())) {
            var2 = var3;
            if (Objects.equal(this.getValue(), var1.getValue())) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   protected int standardHashCode() {
      Object var4 = this.getKey();
      Object var3 = this.getValue();
      int var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 ^ var2;
   }

   protected String standardToString() {
      String var3 = String.valueOf(this.getKey());
      String var1 = String.valueOf(this.getValue());
      StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 1 + String.valueOf(var1).length());
      var2.append(var3);
      var2.append("=");
      var2.append(var1);
      return var2.toString();
   }
}
