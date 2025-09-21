package org.greenrobot.essentials.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class Multimap<K, V> extends AbstractMultimap<K, V, List<V>> {
   private final Multimap.ListType listType;

   protected Multimap(Map<K, List<V>> var1, Multimap.ListType var2) {
      super(var1);
      this.listType = var2;
      if (var2 == null) {
         throw new IllegalArgumentException("List type may not be null");
      }
   }

   public static <K, V> Multimap<K, V> create() {
      return create(Multimap.ListType.REGULAR);
   }

   public static <K, V> Multimap<K, V> create(Multimap.ListType var0) {
      return new Multimap<>(new HashMap<>(), var0);
   }

   protected List<V> createNewCollection() {
      int var1 = <unrepresentable>.$SwitchMap$org$greenrobot$essentials$collections$Multimap$ListType[this.listType.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               return new LinkedList<>();
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unknown list type: ");
               var2.append(this.listType);
               throw new IllegalStateException(var2.toString());
            }
         } else {
            return new CopyOnWriteArrayList<>();
         }
      } else {
         return new ArrayList<>();
      }
   }

   public static enum ListType {
      LINKED,
      REGULAR,
      THREAD_SAFE;
      private static final Multimap.ListType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Multimap.ListType var1 = new Multimap.ListType();
         REGULAR = var1;
         Multimap.ListType var0 = new Multimap.ListType();
         THREAD_SAFE = var0;
         Multimap.ListType var2 = new Multimap.ListType();
         LINKED = var2;
         $VALUES = new Multimap.ListType[]{var1, var0, var2};
      }
   }
}
