package com.google.firebase.database.core.utilities;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.StandardComparator;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

public final class ImmutableTree<T> implements Iterable<Entry<Path, T>> {
   private static final ImmutableTree EMPTY;
   private static final ImmutableSortedMap EMPTY_CHILDREN;
   private final ImmutableSortedMap<ChildKey, ImmutableTree<T>> children;
   private final T value;

   static {
      ImmutableSortedMap var0 = ImmutableSortedMap.Builder.emptyMap(StandardComparator.getComparator(ChildKey.class));
      EMPTY_CHILDREN = var0;
      EMPTY = new ImmutableTree(null, var0);
   }

   public ImmutableTree(T var1) {
      this((T)var1, EMPTY_CHILDREN);
   }

   public ImmutableTree(T var1, ImmutableSortedMap<ChildKey, ImmutableTree<T>> var2) {
      this.value = (T)var1;
      this.children = var2;
   }

   public static <V> ImmutableTree<V> emptyInstance() {
      return EMPTY;
   }

   private <R> R fold(Path var1, ImmutableTree.TreeVisitor<? super T, R> var2, R var3) {
      for (Entry var5 : this.children) {
         var3 = ((ImmutableTree)var5.getValue()).fold(var1.child((ChildKey)var5.getKey()), var2, var3);
      }

      Object var7 = this.value;
      Object var6 = var3;
      if (var7 != null) {
         var6 = var2.onNodeValue(var1, var7, var3);
      }

      return (R)var6;
   }

   public boolean containsMatchingValue(Predicate<? super T> var1) {
      Object var2 = this.value;
      if (var2 != null && var1.evaluate(var2)) {
         return true;
      } else {
         var2 = this.children.iterator();

         while (var2.hasNext()) {
            if (((ImmutableTree)((Entry)var2.next()).getValue()).containsMatchingValue(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ImmutableTree var2 = (ImmutableTree)var1;
         var1 = this.children;
         if (var1 != null ? var1.equals(var2.children) : var2.children == null) {
            var1 = this.value;
            Object var5 = var2.value;
            return var1 != null ? var1.equals(var5) : var5 == null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public Path findRootMostMatchingPath(Path var1, Predicate<? super T> var2) {
      Object var3 = this.value;
      if (var3 != null && var2.evaluate(var3)) {
         return Path.getEmptyPath();
      } else if (var1.isEmpty()) {
         return null;
      } else {
         var3 = var1.getFront();
         ImmutableTree var4 = this.children.get((ChildKey)var3);
         if (var4 != null) {
            var1 = var4.findRootMostMatchingPath(var1.popFront(), var2);
            if (var1 != null) {
               return new Path((ChildKey)var3).child(var1);
            }
         }

         return null;
      }
   }

   public Path findRootMostPathWithValue(Path var1) {
      return this.findRootMostMatchingPath(var1, Predicate.TRUE);
   }

   public <R> R fold(R var1, ImmutableTree.TreeVisitor<? super T, R> var2) {
      return this.fold(Path.getEmptyPath(), var2, (R)var1);
   }

   public void foreach(ImmutableTree.TreeVisitor<T, Void> var1) {
      this.fold(Path.getEmptyPath(), var1, null);
   }

   public T get(Path var1) {
      if (var1.isEmpty()) {
         return this.value;
      } else {
         ChildKey var2 = var1.getFront();
         ImmutableTree var3 = this.children.get(var2);
         return (T)(var3 != null ? var3.get(var1.popFront()) : null);
      }
   }

   public ImmutableTree<T> getChild(ChildKey var1) {
      ImmutableTree var2 = this.children.get(var1);
      return var2 != null ? var2 : emptyInstance();
   }

   public ImmutableSortedMap<ChildKey, ImmutableTree<T>> getChildren() {
      return this.children;
   }

   public T getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      ImmutableSortedMap var3 = this.value;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.children;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.value == null && this.children.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<Entry<Path, T>> iterator() {
      ArrayList var1 = new ArrayList();
      this.foreach(new ImmutableTree.TreeVisitor<T, Void>(this, var1) {
         final ImmutableTree this$0;
         final List val$list;

         {
            this.this$0 = var1;
            this.val$list = var2;
         }

         public Void onNodeValue(Path var1, T var2, Void var3) {
            this.val$list.add(new SimpleImmutableEntry<>(var1, var2));
            return null;
         }
      });
      return var1.iterator();
   }

   public T leafMostValue(Path var1) {
      return this.leafMostValueMatching(var1, Predicate.TRUE);
   }

   public T leafMostValueMatching(Path var1, Predicate<? super T> var2) {
      Object var3 = this.value;
      if (var3 != null && var2.evaluate(var3)) {
         var3 = this.value;
      } else {
         var3 = null;
      }

      Iterator var5 = var1.iterator();
      ImmutableTree var7 = this;

      while (var5.hasNext()) {
         ChildKey var4 = (ChildKey)var5.next();
         ImmutableTree var9 = var7.children.get(var4);
         if (var9 == null) {
            return (T)var3;
         }

         Object var6 = var9.value;
         var7 = var9;
         if (var6 != null) {
            var7 = var9;
            if (var2.evaluate(var6)) {
               var3 = var9.value;
               var7 = var9;
            }
         }
      }

      return (T)var3;
   }

   public ImmutableTree<T> remove(Path var1) {
      if (var1.isEmpty()) {
         return this.children.isEmpty() ? emptyInstance() : new ImmutableTree<>(null, this.children);
      } else {
         ChildKey var2 = var1.getFront();
         ImmutableTree var3 = this.children.get(var2);
         if (var3 != null) {
            ImmutableTree var4 = var3.remove(var1.popFront());
            ImmutableSortedMap var5;
            if (var4.isEmpty()) {
               var5 = this.children.remove(var2);
            } else {
               var5 = this.children.insert(var2, var4);
            }

            return this.value == null && var5.isEmpty() ? emptyInstance() : new ImmutableTree<>(this.value, var5);
         } else {
            return this;
         }
      }
   }

   public T rootMostValue(Path var1) {
      return this.rootMostValueMatching(var1, Predicate.TRUE);
   }

   public T rootMostValueMatching(Path var1, Predicate<? super T> var2) {
      ImmutableTree var3 = this.value;
      if (var3 != null && var2.evaluate(var3)) {
         return this.value;
      } else {
         Iterator var4 = var1.iterator();
         ImmutableTree var6 = this;

         while (var4.hasNext()) {
            var3 = (ChildKey)var4.next();
            var3 = var6.children.get((ChildKey)var3);
            if (var3 == null) {
               return null;
            }

            Object var5 = var3.value;
            var6 = var3;
            if (var5 != null) {
               var6 = var3;
               if (var2.evaluate(var5)) {
                  return var3.value;
               }
            }
         }

         return null;
      }
   }

   public ImmutableTree<T> set(Path var1, T var2) {
      if (var1.isEmpty()) {
         return new ImmutableTree<>((T)var2, this.children);
      } else {
         ChildKey var5 = var1.getFront();
         ImmutableTree var4 = this.children.get(var5);
         ImmutableTree var3 = var4;
         if (var4 == null) {
            var3 = emptyInstance();
         }

         ImmutableTree var6 = var3.set(var1.popFront(), var2);
         ImmutableSortedMap var7 = this.children.insert(var5, var6);
         return new ImmutableTree<>(this.value, var7);
      }
   }

   public ImmutableTree<T> setTree(Path var1, ImmutableTree<T> var2) {
      if (var1.isEmpty()) {
         return var2;
      } else {
         ChildKey var5 = var1.getFront();
         ImmutableTree var4 = this.children.get(var5);
         ImmutableTree var3 = var4;
         if (var4 == null) {
            var3 = emptyInstance();
         }

         ImmutableTree var6 = var3.setTree(var1.popFront(), var2);
         ImmutableSortedMap var7;
         if (var6.isEmpty()) {
            var7 = this.children.remove(var5);
         } else {
            var7 = this.children.insert(var5, var6);
         }

         return new ImmutableTree<>(this.value, var7);
      }
   }

   public ImmutableTree<T> subtree(Path var1) {
      if (var1.isEmpty()) {
         return this;
      } else {
         ChildKey var2 = var1.getFront();
         ImmutableTree var3 = this.children.get(var2);
         return var3 != null ? var3.subtree(var1.popFront()) : emptyInstance();
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ImmutableTree { value=");
      var1.append(this.getValue());
      var1.append(", children={");

      for (Entry var3 : this.children) {
         var1.append(((ChildKey)var3.getKey()).asString());
         var1.append("=");
         var1.append(var3.getValue());
      }

      var1.append("} }");
      return var1.toString();
   }

   public Collection<T> values() {
      ArrayList var1 = new ArrayList();
      this.foreach(new ImmutableTree.TreeVisitor<T, Void>(this, var1) {
         final ImmutableTree this$0;
         final ArrayList val$list;

         {
            this.this$0 = var1;
            this.val$list = var2;
         }

         public Void onNodeValue(Path var1, T var2, Void var3) {
            this.val$list.add(var2);
            return null;
         }
      });
      return var1;
   }

   public interface TreeVisitor<T, R> {
      R onNodeValue(Path var1, T var2, R var3);
   }
}
