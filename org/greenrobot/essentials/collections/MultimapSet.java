package org.greenrobot.essentials.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class MultimapSet<K, V> extends AbstractMultimap<K, V, Set<V>> {
   private final MultimapSet.SetType setType;

   protected MultimapSet(Map<K, Set<V>> var1, MultimapSet.SetType var2) {
      super(var1);
      this.setType = var2;
   }

   public static <K, V> MultimapSet<K, V> create() {
      return create(MultimapSet.SetType.REGULAR);
   }

   public static <K, V> MultimapSet<K, V> create(MultimapSet.SetType var0) {
      return new MultimapSet<>(new HashMap<>(), var0);
   }

   protected Set<V> createNewCollection() {
      int var1 = <unrepresentable>.$SwitchMap$org$greenrobot$essentials$collections$MultimapSet$SetType[this.setType.ordinal()];
      if (var1 != 1) {
         if (var1 == 2) {
            return new CopyOnWriteArraySet<>();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Unknown set type: ");
            var2.append(this.setType);
            throw new IllegalStateException(var2.toString());
         }
      } else {
         return new HashSet<>();
      }
   }

   public static enum SetType {
      REGULAR,
      THREAD_SAFE;
      private static final MultimapSet.SetType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MultimapSet.SetType var0 = new MultimapSet.SetType();
         REGULAR = var0;
         MultimapSet.SetType var1 = new MultimapSet.SetType();
         THREAD_SAFE = var1;
         $VALUES = new MultimapSet.SetType[]{var0, var1};
      }
   }
}
