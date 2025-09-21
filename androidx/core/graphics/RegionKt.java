package androidx.core.graphics

import android.graphics.Point
import android.graphics.Rect
import android.graphics.Region
import android.graphics.RegionIterator
import android.graphics.Region.Op

public inline infix fun Region.and(r: Rect): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.INTERSECT);
   return var0;
}

public inline infix fun Region.and(r: Region): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.INTERSECT);
   return var0;
}

public inline operator fun Region.contains(p: Point): Boolean {
   return var0.contains(var1.x, var1.y);
}

public inline fun Region.forEach(action: (Rect) -> Unit) {
   var var3: RegionIterator = new RegionIterator(var0);

   while (true) {
      var var2: Rect = new Rect();
      if (!var3.next(var2)) {
         return;
      }

      var1.invoke(var2);
   }
}

public operator fun Region.iterator(): Iterator<Rect> {
   return new java.util.Iterator<Rect>(var0) {
      final Region $this_iterator;
      private boolean hasMore;
      private final RegionIterator iterator;
      private final Rect rect;

      {
         this.$this_iterator = var1;
         var var2: RegionIterator = new RegionIterator(var1);
         this.iterator = var2;
         var var3: Rect = new Rect();
         this.rect = var3;
         this.hasMore = var2.next(var3);
      }

      @Override
      public boolean hasNext() {
         return this.hasMore;
      }

      public Rect next() {
         if (this.hasMore) {
            var var1: Rect = new Rect(this.rect);
            this.hasMore = this.iterator.next(this.rect);
            return var1;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException("Operation is not supported for read-only collection");
      }
   };
}

public inline operator fun Region.minus(r: Rect): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.DIFFERENCE);
   return var0;
}

public inline operator fun Region.minus(r: Region): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.DIFFERENCE);
   return var0;
}

public inline operator fun Region.not(): Region {
   var var1: Region = new Region(var0.getBounds());
   var1.op(var0, Op.DIFFERENCE);
   return var1;
}

public inline infix fun Region.or(r: Rect): Region {
   var0 = new Region(var0);
   var0.union(var1);
   return var0;
}

public inline infix fun Region.or(r: Region): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.UNION);
   return var0;
}

public inline operator fun Region.plus(r: Rect): Region {
   var0 = new Region(var0);
   var0.union(var1);
   return var0;
}

public inline operator fun Region.plus(r: Region): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.UNION);
   return var0;
}

public inline operator fun Region.unaryMinus(): Region {
   var var1: Region = new Region(var0.getBounds());
   var1.op(var0, Op.DIFFERENCE);
   return var1;
}

public inline infix fun Region.xor(r: Rect): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.XOR);
   return var0;
}

public inline infix fun Region.xor(r: Region): Region {
   var0 = new Region(var0);
   var0.op(var1, Op.XOR);
   return var0;
}

