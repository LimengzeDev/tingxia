package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Parameter implements AnnotatedElement {
   private final ImmutableList<Annotation> annotations;
   private final Invokable<?, ?> declaration;
   private final int position;
   private final TypeToken<?> type;

   Parameter(Invokable<?, ?> var1, int var2, TypeToken<?> var3, Annotation[] var4) {
      this.declaration = var1;
      this.position = var2;
      this.type = var3;
      this.annotations = ImmutableList.copyOf(var4);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Parameter;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.position == var1.position) {
            var2 = var3;
            if (this.declaration.equals(var1.declaration)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   @CheckForNull
   @Override
   public <A extends Annotation> A getAnnotation(Class<A> var1) {
      Preconditions.checkNotNull(var1);

      for (Annotation var3 : this.annotations) {
         if (var1.isInstance(var3)) {
            return (A)var1.cast(var3);
         }
      }

      return null;
   }

   @Override
   public Annotation[] getAnnotations() {
      return this.getDeclaredAnnotations();
   }

   @Override
   public <A extends Annotation> A[] getAnnotationsByType(Class<A> var1) {
      return (A[])this.getDeclaredAnnotationsByType(var1);
   }

   @CheckForNull
   @Override
   public <A extends Annotation> A getDeclaredAnnotation(Class<A> var1) {
      Preconditions.checkNotNull(var1);
      return FluentIterable.from(this.annotations).<A>filter(var1).first().orNull();
   }

   @Override
   public Annotation[] getDeclaredAnnotations() {
      return this.annotations.toArray(new Annotation[0]);
   }

   @Override
   public <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> var1) {
      return (A[])FluentIterable.from(this.annotations).filter(var1).toArray(var1);
   }

   public Invokable<?, ?> getDeclaringInvokable() {
      return this.declaration;
   }

   public TypeToken<?> getType() {
      return this.type;
   }

   @Override
   public int hashCode() {
      return this.position;
   }

   @Override
   public boolean isAnnotationPresent(Class<? extends Annotation> var1) {
      boolean var2;
      if (this.getAnnotation(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.type);
      int var1 = this.position;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 15);
      var3.append(var2);
      var3.append(" arg");
      var3.append(var1);
      return var3.toString();
   }
}
