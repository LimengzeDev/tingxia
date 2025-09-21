package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public class MultiTransformation<T> implements Transformation<T> {
   private final Collection<? extends Transformation<T>> transformations;

   public MultiTransformation(Collection<? extends Transformation<T>> var1) {
      if (!var1.isEmpty()) {
         this.transformations = var1;
      } else {
         throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
      }
   }

   @SafeVarargs
   public MultiTransformation(Transformation<T>... var1) {
      if (var1.length != 0) {
         this.transformations = Arrays.asList(var1);
      } else {
         throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof MultiTransformation) {
         var1 = var1;
         return this.transformations.equals(var1.transformations);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.transformations.hashCode();
   }

   @Override
   public Resource<T> transform(Context var1, Resource<T> var2, int var3, int var4) {
      Iterator var7 = this.transformations.iterator();
      Resource var5 = var2;

      while (var7.hasNext()) {
         Resource var6 = ((Transformation)var7.next()).transform(var1, var5, var3, var4);
         if (var5 != null && !var5.equals(var2) && !var5.equals(var6)) {
            var5.recycle();
         }

         var5 = var6;
      }

      return var5;
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      Iterator var2 = this.transformations.iterator();

      while (var2.hasNext()) {
         ((Transformation)var2.next()).updateDiskCacheKey(var1);
      }
   }
}
