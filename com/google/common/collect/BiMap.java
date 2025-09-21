package com.google.common.collect;

import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface BiMap<K, V> extends Map<K, V> {
   @CheckForNull
   V forcePut(@ParametricNullness K var1, @ParametricNullness V var2);

   BiMap<V, K> inverse();

   @CheckForNull
   @Override
   V put(@ParametricNullness K var1, @ParametricNullness V var2);

   @Override
   void putAll(Map<? extends K, ? extends V> var1);

   Set<V> values();
}
