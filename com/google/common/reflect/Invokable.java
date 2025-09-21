package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class Invokable<T, R> implements AnnotatedElement, Member {
   private final AccessibleObject accessibleObject;
   private final Member member;

   <M extends AccessibleObject & Member> Invokable(M var1) {
      Preconditions.checkNotNull(var1);
      this.accessibleObject = var1;
      this.member = (Member)var1;
   }

   public static <T> Invokable<T, T> from(Constructor<T> var0) {
      return new Invokable.ConstructorInvokable<>(var0);
   }

   public static Invokable<?, Object> from(Method var0) {
      return new Invokable.MethodInvokable(var0);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Invokable;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.getOwnerType().equals(var1.getOwnerType())) {
            var2 = var3;
            if (this.member.equals(var1.member)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   @CheckForNull
   @Override
   public final <A extends Annotation> A getAnnotation(Class<A> var1) {
      return this.accessibleObject.getAnnotation(var1);
   }

   @Override
   public final Annotation[] getAnnotations() {
      return this.accessibleObject.getAnnotations();
   }

   @Override
   public final Annotation[] getDeclaredAnnotations() {
      return this.accessibleObject.getDeclaredAnnotations();
   }

   @Override
   public final Class<? super T> getDeclaringClass() {
      return (Class<? super T>)this.member.getDeclaringClass();
   }

   public final ImmutableList<TypeToken<? extends Throwable>> getExceptionTypes() {
      ImmutableList.Builder var3 = ImmutableList.builder();
      Type[] var4 = this.getGenericExceptionTypes();
      int var2 = var4.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(TypeToken.of(var4[var1]));
      }

      return var3.build();
   }

   abstract Type[] getGenericExceptionTypes();

   abstract Type[] getGenericParameterTypes();

   abstract Type getGenericReturnType();

   @Override
   public final int getModifiers() {
      return this.member.getModifiers();
   }

   @Override
   public final String getName() {
      return this.member.getName();
   }

   public TypeToken<T> getOwnerType() {
      return TypeToken.of((Class<T>)this.getDeclaringClass());
   }

   abstract Annotation[][] getParameterAnnotations();

   public final ImmutableList<Parameter> getParameters() {
      Type[] var4 = this.getGenericParameterTypes();
      Annotation[][] var2 = this.getParameterAnnotations();
      ImmutableList.Builder var3 = ImmutableList.builder();

      for (int var1 = 0; var1 < var4.length; var1++) {
         var3.add(new Parameter(this, var1, TypeToken.of(var4[var1]), var2[var1]));
      }

      return var3.build();
   }

   public final TypeToken<? extends R> getReturnType() {
      return (TypeToken<? extends R>)TypeToken.of(this.getGenericReturnType());
   }

   public abstract TypeVariable<?>[] getTypeParameters();

   @Override
   public int hashCode() {
      return this.member.hashCode();
   }

   @CheckForNull
   public final R invoke(@CheckForNull T var1, Object... var2) throws InvocationTargetException, IllegalAccessException {
      return (R)this.invokeInternal(var1, Preconditions.checkNotNull(var2));
   }

   @CheckForNull
   abstract Object invokeInternal(@CheckForNull Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException;

   public final boolean isAbstract() {
      return Modifier.isAbstract(this.getModifiers());
   }

   public final boolean isAccessible() {
      return this.accessibleObject.isAccessible();
   }

   @Override
   public final boolean isAnnotationPresent(Class<? extends Annotation> var1) {
      return this.accessibleObject.isAnnotationPresent(var1);
   }

   public final boolean isFinal() {
      return Modifier.isFinal(this.getModifiers());
   }

   public final boolean isNative() {
      return Modifier.isNative(this.getModifiers());
   }

   public abstract boolean isOverridable();

   public final boolean isPackagePrivate() {
      boolean var1;
      if (!this.isPrivate() && !this.isPublic() && !this.isProtected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isPrivate() {
      return Modifier.isPrivate(this.getModifiers());
   }

   public final boolean isProtected() {
      return Modifier.isProtected(this.getModifiers());
   }

   public final boolean isPublic() {
      return Modifier.isPublic(this.getModifiers());
   }

   public final boolean isStatic() {
      return Modifier.isStatic(this.getModifiers());
   }

   public final boolean isSynchronized() {
      return Modifier.isSynchronized(this.getModifiers());
   }

   @Override
   public final boolean isSynthetic() {
      return this.member.isSynthetic();
   }

   final boolean isTransient() {
      return Modifier.isTransient(this.getModifiers());
   }

   public abstract boolean isVarArgs();

   final boolean isVolatile() {
      return Modifier.isVolatile(this.getModifiers());
   }

   public final <R1 extends R> Invokable<T, R1> returning(TypeToken<R1> var1) {
      if (var1.isSupertypeOf(this.getReturnType())) {
         return this;
      } else {
         String var2 = String.valueOf(this.getReturnType());
         String var3 = String.valueOf(var1);
         StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + 35 + String.valueOf(var3).length());
         var4.append("Invokable is known to return ");
         var4.append(var2);
         var4.append(", not ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public final <R1 extends R> Invokable<T, R1> returning(Class<R1> var1) {
      return this.returning(TypeToken.of(var1));
   }

   public final void setAccessible(boolean var1) {
      this.accessibleObject.setAccessible(var1);
   }

   @Override
   public String toString() {
      return this.member.toString();
   }

   public final boolean trySetAccessible() {
      try {
         this.accessibleObject.setAccessible(true);
         return true;
      } catch (RuntimeException var2) {
         return false;
      }
   }

   static class ConstructorInvokable<T> extends Invokable<T, T> {
      final Constructor<?> constructor;

      ConstructorInvokable(Constructor<?> var1) {
         super(var1);
         this.constructor = var1;
      }

      private boolean mayNeedHiddenThis() {
         Class var2 = this.constructor.getDeclaringClass();
         Constructor var3 = var2.getEnclosingConstructor();
         boolean var1 = true;
         if (var3 != null) {
            return true;
         } else {
            Method var4 = var2.getEnclosingMethod();
            if (var4 != null) {
               return Modifier.isStatic(var4.getModifiers()) ^ true;
            } else {
               if (var2.getEnclosingClass() == null || Modifier.isStatic(var2.getModifiers())) {
                  var1 = false;
               }

               return var1;
            }
         }
      }

      @Override
      Type[] getGenericExceptionTypes() {
         return this.constructor.getGenericExceptionTypes();
      }

      @Override
      Type[] getGenericParameterTypes() {
         Type[] var2 = this.constructor.getGenericParameterTypes();
         Type[] var1 = var2;
         if (var2.length > 0) {
            var1 = var2;
            if (this.mayNeedHiddenThis()) {
               Class[] var3 = this.constructor.getParameterTypes();
               var1 = var2;
               if (var2.length == var3.length) {
                  var1 = var2;
                  if (var3[0] == this.getDeclaringClass().getEnclosingClass()) {
                     var1 = Arrays.copyOfRange(var2, 1, var2.length);
                  }
               }
            }
         }

         return var1;
      }

      @Override
      Type getGenericReturnType() {
         Class var2 = this.getDeclaringClass();
         TypeVariable[] var3 = var2.getTypeParameters();
         Object var1 = var2;
         if (var3.length > 0) {
            var1 = Types.newParameterizedType(var2, var3);
         }

         return (Type)var1;
      }

      @Override
      final Annotation[][] getParameterAnnotations() {
         return this.constructor.getParameterAnnotations();
      }

      @Override
      public final TypeVariable<?>[] getTypeParameters() {
         TypeVariable[] var1 = this.getDeclaringClass().getTypeParameters();
         TypeVariable[] var2 = this.constructor.getTypeParameters();
         TypeVariable[] var3 = new TypeVariable[var1.length + var2.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);
         System.arraycopy(var2, 0, var3, var1.length, var2.length);
         return var3;
      }

      @Override
      final Object invokeInternal(@CheckForNull Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException {
         try {
            return this.constructor.newInstance(var2);
         } catch (InstantiationException var4) {
            String var3 = String.valueOf(this.constructor);
            var1 = new StringBuilder(String.valueOf(var3).length() + 8);
            var1.append(var3);
            var1.append(" failed.");
            throw new RuntimeException(var1.toString(), var4);
         }
      }

      @Override
      public final boolean isOverridable() {
         return false;
      }

      @Override
      public final boolean isVarArgs() {
         return this.constructor.isVarArgs();
      }
   }

   static class MethodInvokable<T> extends Invokable<T, Object> {
      final Method method;

      MethodInvokable(Method var1) {
         super(var1);
         this.method = var1;
      }

      @Override
      Type[] getGenericExceptionTypes() {
         return this.method.getGenericExceptionTypes();
      }

      @Override
      Type[] getGenericParameterTypes() {
         return this.method.getGenericParameterTypes();
      }

      @Override
      Type getGenericReturnType() {
         return this.method.getGenericReturnType();
      }

      @Override
      final Annotation[][] getParameterAnnotations() {
         return this.method.getParameterAnnotations();
      }

      @Override
      public final TypeVariable<?>[] getTypeParameters() {
         return this.method.getTypeParameters();
      }

      @CheckForNull
      @Override
      final Object invokeInternal(@CheckForNull Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException {
         return this.method.invoke(var1, var2);
      }

      @Override
      public final boolean isOverridable() {
         boolean var1;
         if (!this.isFinal() && !this.isPrivate() && !this.isStatic() && !Modifier.isFinal(this.getDeclaringClass().getModifiers())) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public final boolean isVarArgs() {
         return this.method.isVarArgs();
      }
   }
}
