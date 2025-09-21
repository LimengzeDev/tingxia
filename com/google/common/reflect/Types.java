package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class Types {
   private static final Joiner COMMA_JOINER = Joiner.on(", ").useForNull("null");
   private static final Function<Type, String> TYPE_NAME = new Function<Type, String>() {
      public String apply(Type var1) {
         return Types.JavaVersion.CURRENT.typeName(var1);
      }
   };

   private Types() {
   }

   private static void disallowPrimitiveType(Type[] var0, String var1) {
      for (Type var4 : var0) {
         if (var4 instanceof Class) {
            Class var5 = (Class)var4;
            Preconditions.checkArgument(var5.isPrimitive() ^ true, "Primitive type '%s' used as %s", var5, var1);
         }
      }
   }

   private static Iterable<Type> filterUpperBounds(Iterable<Type> var0) {
      return Iterables.filter(var0, Predicates.not(Predicates.equalTo(Object.class)));
   }

   static Class<?> getArrayClass(Class<?> var0) {
      return Array.newInstance(var0, 0).getClass();
   }

   @CheckForNull
   static Type getComponentType(Type var0) {
      Preconditions.checkNotNull(var0);
      AtomicReference var1 = new AtomicReference();
      (new TypeVisitor(var1) {
         final AtomicReference val$result;

         {
            this.val$result = var1;
         }

         @Override
         void visitClass(Class<?> var1) {
            this.val$result.set(var1.getComponentType());
         }

         @Override
         void visitGenericArrayType(GenericArrayType var1) {
            this.val$result.set(var1.getGenericComponentType());
         }

         @Override
         void visitTypeVariable(TypeVariable<?> var1) {
            this.val$result.set(Types.subtypeOfComponentType(var1.getBounds()));
         }

         @Override
         void visitWildcardType(WildcardType var1) {
            this.val$result.set(Types.subtypeOfComponentType(var1.getUpperBounds()));
         }
      }).visit(new Type[]{var0});
      return (Type)var1.get();
   }

   static Type newArrayType(Type var0) {
      if (var0 instanceof WildcardType) {
         WildcardType var4 = (WildcardType)var0;
         Type[] var5 = var4.getLowerBounds();
         int var1 = var5.length;
         boolean var3 = true;
         boolean var2;
         if (var1 <= 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Wildcard cannot have more than one lower bounds.");
         if (var5.length == 1) {
            return supertypeOf(newArrayType(var5[0]));
         } else {
            Type[] var6 = var4.getUpperBounds();
            if (var6.length == 1) {
               var2 = var3;
            } else {
               var2 = false;
            }

            Preconditions.checkArgument(var2, "Wildcard should have only one upper bound.");
            return subtypeOf(newArrayType(var6[0]));
         }
      } else {
         return Types.JavaVersion.CURRENT.newArrayType(var0);
      }
   }

   static <D extends GenericDeclaration> TypeVariable<D> newArtificialTypeVariable(D var0, String var1, Type... var2) {
      Type[] var3 = var2;
      if (var2.length == 0) {
         var3 = new Type[]{Object.class};
      }

      return newTypeVariableImpl((D)var0, var1, var3);
   }

   static ParameterizedType newParameterizedType(Class<?> var0, Type... var1) {
      return new Types.ParameterizedTypeImpl(Types.ClassOwnership.JVM_BEHAVIOR.getOwnerType(var0), var0, var1);
   }

   static ParameterizedType newParameterizedTypeWithOwner(@CheckForNull Type var0, Class<?> var1, Type... var2) {
      if (var0 == null) {
         return newParameterizedType(var1, var2);
      } else {
         Preconditions.checkNotNull(var2);
         boolean var3;
         if (var1.getEnclosingClass() != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "Owner type for unenclosed %s", var1);
         return new Types.ParameterizedTypeImpl(var0, var1, var2);
      }
   }

   private static <D extends GenericDeclaration> TypeVariable<D> newTypeVariableImpl(D var0, String var1, Type[] var2) {
      return Reflection.newProxy(TypeVariable.class, new Types.TypeVariableInvocationHandler(new Types.TypeVariableImpl<>(var0, var1, var2)));
   }

   static WildcardType subtypeOf(Type var0) {
      return new Types.WildcardTypeImpl(new Type[0], new Type[]{var0});
   }

   @CheckForNull
   private static Type subtypeOfComponentType(Type[] var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Type var3 = getComponentType(var0[var1]);
         if (var3 != null) {
            if (var3 instanceof Class) {
               Class var4 = (Class)var3;
               if (var4.isPrimitive()) {
                  return var4;
               }
            }

            return subtypeOf(var3);
         }
      }

      return null;
   }

   static WildcardType supertypeOf(Type var0) {
      return new Types.WildcardTypeImpl(new Type[]{var0}, new Type[]{Object.class});
   }

   private static Type[] toArray(Collection<Type> var0) {
      return var0.toArray(new Type[0]);
   }

   static String toString(Type var0) {
      String var1;
      if (var0 instanceof Class) {
         var1 = ((Class)var0).getName();
      } else {
         var1 = var0.toString();
      }

      return var1;
   }

   private static enum ClassOwnership {
      LOCAL_CLASS_HAS_NO_OWNER {
         @CheckForNull
         @Override
         Class<?> getOwnerType(Class<?> var1) {
            return var1.isLocalClass() ? null : var1.getEnclosingClass();
         }
      },
      OWNED_BY_ENCLOSING_CLASS {
         @CheckForNull
         @Override
         Class<?> getOwnerType(Class<?> var1) {
            return var1.getEnclosingClass();
         }
      };
      private static final Types.ClassOwnership[] $VALUES = $values();
      static final Types.ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();

      private ClassOwnership() {
      }

      private static Types.ClassOwnership detectJvmBehavior() {
         ParameterizedType var2 = (ParameterizedType)(new Types$ClassOwnership$1LocalClass<String>() {
         }).getClass().getGenericSuperclass();
         Objects.requireNonNull(var2);
         ParameterizedType var4 = var2;

         for (Types.ClassOwnership var3 : values()) {
            if (var3.getOwnerType(Types$ClassOwnership$1LocalClass.class) == var4.getOwnerType()) {
               return var3;
            }
         }

         throw new AssertionError();
      }

      @CheckForNull
      abstract Class<?> getOwnerType(Class<?> var1);
   }

   private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
      private static final long serialVersionUID = 0L;
      private final Type componentType;

      GenericArrayTypeImpl(Type var1) {
         this.componentType = Types.JavaVersion.CURRENT.usedInGenericType(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof GenericArrayType) {
            var1 = var1;
            return com.google.common.base.Objects.equal(this.getGenericComponentType(), var1.getGenericComponentType());
         } else {
            return false;
         }
      }

      @Override
      public Type getGenericComponentType() {
         return this.componentType;
      }

      @Override
      public int hashCode() {
         return this.componentType.hashCode();
      }

      @Override
      public String toString() {
         return String.valueOf(Types.toString(this.componentType)).concat("[]");
      }
   }

   static enum JavaVersion {
      JAVA6,
      JAVA7,
      JAVA8,
      JAVA9;
      private static final Types.JavaVersion[] $VALUES = $values();
      static final Types.JavaVersion CURRENT;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Types.JavaVersion var2 = new Types.JavaVersion() {
            GenericArrayType newArrayType(Type var1) {
               return new Types.GenericArrayTypeImpl(var1);
            }

            @Override
            Type usedInGenericType(Type var1) {
               Preconditions.checkNotNull(var1);
               Object var2 = var1;
               if (var1 instanceof Class) {
                  Class var3 = (Class)var1;
                  var2 = var1;
                  if (var3.isArray()) {
                     var2 = new Types.GenericArrayTypeImpl(var3.getComponentType());
                  }
               }

               return (Type)var2;
            }
         };
         JAVA6 = var2;
         Types.JavaVersion var1 = new Types.JavaVersion() {
            @Override
            Type newArrayType(Type var1) {
               return (Type)(var1 instanceof Class ? Types.getArrayClass((Class<?>)var1) : new Types.GenericArrayTypeImpl(var1));
            }

            @Override
            Type usedInGenericType(Type var1) {
               return Preconditions.checkNotNull(var1);
            }
         };
         JAVA7 = var1;
         Types.JavaVersion var0 = new Types.JavaVersion() {
            @Override
            Type newArrayType(Type var1) {
               return JAVA7.newArrayType(var1);
            }

            @Override
            String typeName(Type var1) {
               try {
                  return (String)Type.class.getMethod("getTypeName").invoke(var1);
               } catch (NoSuchMethodException var2) {
                  throw new AssertionError("Type.getTypeName should be available in Java 8");
               } catch (InvocationTargetException var3) {
                  throw new RuntimeException(var3);
               } catch (IllegalAccessException var4) {
                  throw new RuntimeException(var4);
               }
            }

            @Override
            Type usedInGenericType(Type var1) {
               return JAVA7.usedInGenericType(var1);
            }
         };
         JAVA8 = var0;
         Types.JavaVersion var3 = new Types.JavaVersion() {
            @Override
            boolean jdkTypeDuplicatesOwnerName() {
               return false;
            }

            @Override
            Type newArrayType(Type var1) {
               return JAVA8.newArrayType(var1);
            }

            @Override
            String typeName(Type var1) {
               return JAVA8.typeName(var1);
            }

            @Override
            Type usedInGenericType(Type var1) {
               return JAVA8.usedInGenericType(var1);
            }
         };
         JAVA9 = var3;
         if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if ((new TypeCapture<Entry<String, int[][]>>() {
            }).capture().toString().contains("java.util.Map.java.util.Map")) {
               CURRENT = var0;
            } else {
               CURRENT = var3;
            }
         } else if ((new TypeCapture<int[]>() {
         }).capture() instanceof Class) {
            CURRENT = var1;
         } else {
            CURRENT = var2;
         }
      }

      private JavaVersion() {
      }

      boolean jdkTypeDuplicatesOwnerName() {
         return true;
      }

      abstract Type newArrayType(Type var1);

      String typeName(Type var1) {
         return Types.toString(var1);
      }

      final ImmutableList<Type> usedInGenericType(Type[] var1) {
         ImmutableList.Builder var4 = ImmutableList.builder();
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4.add(this.usedInGenericType(var1[var2]));
         }

         return var4.build();
      }

      abstract Type usedInGenericType(Type var1);
   }

   static final class NativeTypeVariableEquals<X> {
      static final boolean NATIVE_TYPE_VARIABLE_ONLY;

      static {
         Class<Types.NativeTypeVariableEquals> var0 = Types.NativeTypeVariableEquals.class;
         NATIVE_TYPE_VARIABLE_ONLY = var0.getTypeParameters()[0].equals(Types.newArtificialTypeVariable(var0, "X")) ^ true;
      }
   }

   private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
      private static final long serialVersionUID = 0L;
      private final ImmutableList<Type> argumentsList;
      @CheckForNull
      private final Type ownerType;
      private final Class<?> rawType;

      ParameterizedTypeImpl(@CheckForNull Type var1, Class<?> var2, Type[] var3) {
         Preconditions.checkNotNull(var2);
         boolean var4;
         if (var3.length == var2.getTypeParameters().length) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4);
         Types.disallowPrimitiveType(var3, "type parameter");
         this.ownerType = var1;
         this.rawType = var2;
         this.argumentsList = Types.JavaVersion.CURRENT.usedInGenericType(var3);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = var1 instanceof ParameterizedType;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            var1 = var1;
            var2 = var3;
            if (this.getRawType().equals(var1.getRawType())) {
               var2 = var3;
               if (com.google.common.base.Objects.equal(this.getOwnerType(), var1.getOwnerType())) {
                  var2 = var3;
                  if (Arrays.equals((Object[])this.getActualTypeArguments(), (Object[])var1.getActualTypeArguments())) {
                     var2 = true;
                  }
               }
            }

            return var2;
         }
      }

      @Override
      public Type[] getActualTypeArguments() {
         return Types.toArray(this.argumentsList);
      }

      @CheckForNull
      @Override
      public Type getOwnerType() {
         return this.ownerType;
      }

      @Override
      public Type getRawType() {
         return this.rawType;
      }

      @Override
      public int hashCode() {
         Type var2 = this.ownerType;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         return var1 ^ this.argumentsList.hashCode() ^ this.rawType.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.ownerType != null && Types.JavaVersion.CURRENT.jdkTypeDuplicatesOwnerName()) {
            var1.append(Types.JavaVersion.CURRENT.typeName(this.ownerType));
            var1.append('.');
         }

         var1.append(this.rawType.getName());
         var1.append('<');
         var1.append(Types.COMMA_JOINER.join(Iterables.transform(this.argumentsList, Types.TYPE_NAME)));
         var1.append('>');
         return var1.toString();
      }
   }

   private static final class TypeVariableImpl<D extends GenericDeclaration> {
      private final ImmutableList<Type> bounds;
      private final D genericDeclaration;
      private final String name;

      TypeVariableImpl(D var1, String var2, Type[] var3) {
         Types.disallowPrimitiveType(var3, "bound for type variable");
         this.genericDeclaration = Preconditions.checkNotNull((D)var1);
         this.name = Preconditions.checkNotNull(var2);
         this.bounds = ImmutableList.copyOf(var3);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = Types.NativeTypeVariableEquals.NATIVE_TYPE_VARIABLE_ONLY;
         boolean var2 = true;
         boolean var3 = true;
         if (var4) {
            if (var1 != null && Proxy.isProxyClass(var1.getClass()) && Proxy.getInvocationHandler(var1) instanceof Types.TypeVariableInvocationHandler) {
               var1 = ((Types.TypeVariableInvocationHandler)Proxy.getInvocationHandler(var1)).typeVariableImpl;
               if (this.name.equals(var1.getName()) && this.genericDeclaration.equals(var1.getGenericDeclaration()) && this.bounds.equals(var1.bounds)) {
                  var2 = var3;
               } else {
                  var2 = false;
               }

               return var2;
            } else {
               return false;
            }
         } else if (!(var1 instanceof TypeVariable)) {
            return false;
         } else {
            TypeVariable var5 = (TypeVariable)var1;
            if (!this.name.equals(var5.getName()) || !this.genericDeclaration.equals(var5.getGenericDeclaration())) {
               var2 = false;
            }

            return var2;
         }
      }

      public Type[] getBounds() {
         return Types.toArray(this.bounds);
      }

      public D getGenericDeclaration() {
         return this.genericDeclaration;
      }

      public String getName() {
         return this.name;
      }

      public String getTypeName() {
         return this.name;
      }

      @Override
      public int hashCode() {
         return this.genericDeclaration.hashCode() ^ this.name.hashCode();
      }

      @Override
      public String toString() {
         return this.name;
      }
   }

   private static final class TypeVariableInvocationHandler implements InvocationHandler {
      private static final ImmutableMap<String, Method> typeVariableMethods;
      private final Types.TypeVariableImpl<?> typeVariableImpl;

      static {
         ImmutableMap.Builder var5 = ImmutableMap.builder();

         for (Method var3 : Types.TypeVariableImpl.class.getMethods()) {
            if (var3.getDeclaringClass().equals(Types.TypeVariableImpl.class)) {
               try {
                  var3.setAccessible(true);
               } catch (AccessControlException var6) {
               }

               var5.put(var3.getName(), var3);
            }
         }

         typeVariableMethods = var5.build();
      }

      TypeVariableInvocationHandler(Types.TypeVariableImpl<?> var1) {
         this.typeVariableImpl = var1;
      }

      @CheckForNull
      @Override
      public Object invoke(Object var1, Method var2, @CheckForNull Object[] var3) throws Throwable {
         String var6 = var2.getName();
         var1 = typeVariableMethods.get(var6);
         if (var1 != null) {
            try {
               return var1.invoke(this.typeVariableImpl, var3);
            } catch (InvocationTargetException var4) {
               throw var4.getCause();
            }
         } else {
            throw new UnsupportedOperationException(var6);
         }
      }
   }

   static final class WildcardTypeImpl implements WildcardType, Serializable {
      private static final long serialVersionUID = 0L;
      private final ImmutableList<Type> lowerBounds;
      private final ImmutableList<Type> upperBounds;

      WildcardTypeImpl(Type[] var1, Type[] var2) {
         Types.disallowPrimitiveType(var1, "lower bound for wildcard");
         Types.disallowPrimitiveType(var2, "upper bound for wildcard");
         this.lowerBounds = Types.JavaVersion.CURRENT.usedInGenericType(var1);
         this.upperBounds = Types.JavaVersion.CURRENT.usedInGenericType(var2);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof WildcardType;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.lowerBounds.equals(Arrays.asList(var1.getLowerBounds()))) {
               var2 = var3;
               if (this.upperBounds.equals(Arrays.asList(var1.getUpperBounds()))) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public Type[] getLowerBounds() {
         return Types.toArray(this.lowerBounds);
      }

      @Override
      public Type[] getUpperBounds() {
         return Types.toArray(this.upperBounds);
      }

      @Override
      public int hashCode() {
         return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("?");

         for (Type var2 : this.lowerBounds) {
            var1.append(" super ");
            var1.append(Types.JavaVersion.CURRENT.typeName(var2));
         }

         for (Type var5 : Types.filterUpperBounds(this.upperBounds)) {
            var1.append(" extends ");
            var1.append(Types.JavaVersion.CURRENT.typeName(var5));
         }

         return var1.toString();
      }
   }
}
