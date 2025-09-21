package kotlin.reflect.jvm.internal.pcollections;

final class IntTreePMap<V> {
   private static final IntTreePMap<Object> EMPTY = new IntTreePMap<>(IntTree.EMPTYNODE);
   private final IntTree<V> root;

   private IntTreePMap(IntTree<V> var1) {
      this.root = var1;
   }

   public static <V> IntTreePMap<V> empty() {
      return (IntTreePMap<V>)EMPTY;
   }

   private IntTreePMap<V> withRoot(IntTree<V> var1) {
      return var1 == this.root ? this : new IntTreePMap<>(var1);
   }

   public V get(int var1) {
      return this.root.get((long)var1);
   }

   public IntTreePMap<V> minus(int var1) {
      return this.withRoot(this.root.minus((long)var1));
   }

   public IntTreePMap<V> plus(int var1, V var2) {
      return this.withRoot(this.root.plus((long)var1, (V)var2));
   }
}
