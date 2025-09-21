package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class MultiEdgesConnecting<E> extends AbstractSet<E> {
   private final Map<E, ?> outEdgeToNode;
   private final Object targetNode;

   MultiEdgesConnecting(Map<E, ?> var1, Object var2) {
      this.outEdgeToNode = Preconditions.checkNotNull(var1);
      this.targetNode = Preconditions.checkNotNull(var2);
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.targetNode.equals(this.outEdgeToNode.get(var1));
   }

   public UnmodifiableIterator<E> iterator() {
      return new AbstractIterator<E>(this, this.outEdgeToNode.entrySet().iterator()) {
         final MultiEdgesConnecting this$0;
         final Iterator val$entries;

         {
            this.this$0 = var1;
            this.val$entries = var2;
         }

         @CheckForNull
         @Override
         protected E computeNext() {
            while (this.val$entries.hasNext()) {
               Entry var1 = (Entry)this.val$entries.next();
               if (this.this$0.targetNode.equals(var1.getValue())) {
                  return (E)var1.getKey();
               }
            }

            return (E)this.endOfData();
         }
      };
   }
}
