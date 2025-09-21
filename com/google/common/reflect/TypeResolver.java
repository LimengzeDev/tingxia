package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class TypeResolver {
   private final TypeResolver.TypeTable typeTable;

   public TypeResolver() {
      this.typeTable = new TypeResolver.TypeTable();
   }

   private TypeResolver(TypeResolver.TypeTable var1) {
      this.typeTable = var1;
   }

   static TypeResolver covariantly(Type var0) {
      return new TypeResolver().where(TypeResolver.TypeMappingIntrospector.getTypeMappings(var0));
   }

   private static <T> T expectArgument(Class<T> var0, Object var1) {
      try {
         return (T)var0.cast(var1);
      } catch (ClassCastException var3) {
         var1 = String.valueOf(var1);
         String var2 = var0.getSimpleName();
         StringBuilder var4 = new StringBuilder(String.valueOf(var1).length() + 10 + String.valueOf(var2).length());
         var4.append(var1);
         var4.append(" is not a ");
         var4.append(var2);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   static TypeResolver invariantly(Type var0) {
      var0 = TypeResolver.WildcardCapturer.INSTANCE.capture(var0);
      return new TypeResolver().where(TypeResolver.TypeMappingIntrospector.getTypeMappings(var0));
   }

   private static void populateTypeMappings(Map<TypeResolver.TypeVariableKey, Type> var0, Type var1, Type var2) {
      if (!var1.equals(var2)) {
         (new TypeVisitor(var0, var2) {
            final Map val$mappings;
            final Type val$to;

            {
               this.val$mappings = var1;
               this.val$to = var2;
            }

            @Override
            void visitClass(Class<?> var1) {
               if (!(this.val$to instanceof WildcardType)) {
                  String var4 = String.valueOf(var1);
                  String var3 = String.valueOf(this.val$to);
                  StringBuilder var2 = new StringBuilder(String.valueOf(var4).length() + 25 + String.valueOf(var3).length());
                  var2.append("No type mapping from ");
                  var2.append(var4);
                  var2.append(" to ");
                  var2.append(var3);
                  throw new IllegalArgumentException(var2.toString());
               }
            }

            @Override
            void visitGenericArrayType(GenericArrayType var1) {
               Type var3 = this.val$to;
               if (!(var3 instanceof WildcardType)) {
                  var3 = Types.getComponentType(var3);
                  boolean var2;
                  if (var3 != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  Preconditions.checkArgument(var2, "%s is not an array type.", this.val$to);
                  TypeResolver.populateTypeMappings(this.val$mappings, var1.getGenericComponentType(), var3);
               }
            }

            @Override
            void visitParameterizedType(ParameterizedType var1) {
               Type var6 = this.val$to;
               if (!(var6 instanceof WildcardType)) {
                  ParameterizedType var7 = TypeResolver.expectArgument(ParameterizedType.class, var6);
                  if (var1.getOwnerType() != null && var7.getOwnerType() != null) {
                     TypeResolver.populateTypeMappings(this.val$mappings, var1.getOwnerType(), var7.getOwnerType());
                  }

                  Preconditions.checkArgument(var1.getRawType().equals(var7.getRawType()), "Inconsistent raw type: %s vs. %s", var1, this.val$to);
                  Type[] var9 = var1.getActualTypeArguments();
                  Type[] var8 = var7.getActualTypeArguments();
                  int var3 = var9.length;
                  int var4 = var8.length;
                  int var2 = 0;
                  boolean var5;
                  if (var3 == var4) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  Preconditions.checkArgument(var5, "%s not compatible with %s", var1, var7);

                  while (var2 < var9.length) {
                     TypeResolver.populateTypeMappings(this.val$mappings, var9[var2], var8[var2]);
                     var2++;
                  }
               }
            }

            @Override
            void visitTypeVariable(TypeVariable<?> var1) {
               this.val$mappings.put(new TypeResolver.TypeVariableKey(var1), this.val$to);
            }

            @Override
            void visitWildcardType(WildcardType var1) {
               Type var6 = this.val$to;
               if (var6 instanceof WildcardType) {
                  WildcardType var9 = (WildcardType)var6;
                  Type[] var8 = var1.getUpperBounds();
                  Type[] var7 = var9.getUpperBounds();
                  Type[] var12 = var1.getLowerBounds();
                  Type[] var13 = var9.getLowerBounds();
                  int var3 = var8.length;
                  int var2 = var7.length;
                  byte var4 = 0;
                  boolean var5;
                  if (var3 == var2 && var12.length == var13.length) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  Preconditions.checkArgument(var5, "Incompatible type: %s vs. %s", var1, this.val$to);
                  var2 = 0;

                  while (true) {
                     var3 = var4;
                     if (var2 >= var8.length) {
                        while (var3 < var12.length) {
                           TypeResolver.populateTypeMappings(this.val$mappings, var12[var3], var13[var3]);
                           var3++;
                        }

                        return;
                     }

                     TypeResolver.populateTypeMappings(this.val$mappings, var8[var2], var7[var2]);
                     var2++;
                  }
               }
            }
         }).visit(new Type[]{var1});
      }
   }

   private Type resolveGenericArrayType(GenericArrayType var1) {
      return Types.newArrayType(this.resolveType(var1.getGenericComponentType()));
   }

   private ParameterizedType resolveParameterizedType(ParameterizedType var1) {
      Type var2 = var1.getOwnerType();
      if (var2 == null) {
         var2 = null;
      } else {
         var2 = this.resolveType(var2);
      }

      Type var3 = this.resolveType(var1.getRawType());
      Type[] var4 = this.resolveTypes(var1.getActualTypeArguments());
      return Types.newParameterizedTypeWithOwner(var2, (Class<?>)var3, var4);
   }

   private Type[] resolveTypes(Type[] var1) {
      Type[] var3 = new Type[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = this.resolveType(var1[var2]);
      }

      return var3;
   }

   private WildcardType resolveWildcardType(WildcardType var1) {
      Type[] var2 = var1.getLowerBounds();
      Type[] var3 = var1.getUpperBounds();
      return new Types.WildcardTypeImpl(this.resolveTypes(var2), this.resolveTypes(var3));
   }

   public Type resolveType(Type var1) {
      Preconditions.checkNotNull(var1);
      if (var1 instanceof TypeVariable) {
         return this.typeTable.resolve((TypeVariable<?>)var1);
      } else if (var1 instanceof ParameterizedType) {
         return this.resolveParameterizedType((ParameterizedType)var1);
      } else if (var1 instanceof GenericArrayType) {
         return this.resolveGenericArrayType((GenericArrayType)var1);
      } else {
         Object var2 = var1;
         if (var1 instanceof WildcardType) {
            var2 = this.resolveWildcardType((WildcardType)var1);
         }

         return (Type)var2;
      }
   }

   Type[] resolveTypesInPlace(Type[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.resolveType(var1[var2]);
      }

      return var1;
   }

   public TypeResolver where(Type var1, Type var2) {
      HashMap var3 = Maps.newHashMap();
      populateTypeMappings(var3, Preconditions.checkNotNull(var1), Preconditions.checkNotNull(var2));
      return this.where(var3);
   }

   TypeResolver where(Map<TypeResolver.TypeVariableKey, ? extends Type> var1) {
      return new TypeResolver(this.typeTable.where(var1));
   }

   private static final class TypeMappingIntrospector extends TypeVisitor {
      private final Map<TypeResolver.TypeVariableKey, Type> mappings = Maps.newHashMap();

      static ImmutableMap<TypeResolver.TypeVariableKey, Type> getTypeMappings(Type var0) {
         Preconditions.checkNotNull(var0);
         TypeResolver.TypeMappingIntrospector var1 = new TypeResolver.TypeMappingIntrospector();
         var1.visit(new Type[]{var0});
         return ImmutableMap.copyOf(var1.mappings);
      }

      private void map(TypeResolver.TypeVariableKey var1, Type var2) {
         if (!this.mappings.containsKey(var1)) {
            for (Type var3 = var2; var3 != null; var3 = this.mappings.get(TypeResolver.TypeVariableKey.forLookup(var3))) {
               if (var1.equalsType(var3)) {
                  while (var2 != null) {
                     var2 = this.mappings.remove(TypeResolver.TypeVariableKey.forLookup(var2));
                  }

                  return;
               }
            }

            this.mappings.put(var1, var2);
         }
      }

      @Override
      void visitClass(Class<?> var1) {
         this.visit(new Type[]{var1.getGenericSuperclass()});
         this.visit(var1.getGenericInterfaces());
      }

      @Override
      void visitParameterizedType(ParameterizedType var1) {
         Class var6 = (Class)var1.getRawType();
         TypeVariable[] var4 = var6.getTypeParameters();
         Type[] var5 = var1.getActualTypeArguments();
         boolean var3;
         if (var4.length == var5.length) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkState(var3);

         for (int var2 = 0; var2 < var4.length; var2++) {
            this.map(new TypeResolver.TypeVariableKey(var4[var2]), var5[var2]);
         }

         this.visit(new Type[]{var6});
         this.visit(new Type[]{var1.getOwnerType()});
      }

      @Override
      void visitTypeVariable(TypeVariable<?> var1) {
         this.visit(var1.getBounds());
      }

      @Override
      void visitWildcardType(WildcardType var1) {
         this.visit(var1.getUpperBounds());
      }
   }

   private static class TypeTable {
      private final ImmutableMap<TypeResolver.TypeVariableKey, Type> map;

      TypeTable() {
         this.map = ImmutableMap.of();
      }

      private TypeTable(ImmutableMap<TypeResolver.TypeVariableKey, Type> var1) {
         this.map = var1;
      }

      final Type resolve(TypeVariable<?> var1) {
         return this.resolveInternal(var1, new TypeResolver.TypeTable(this, var1, this) {
            final TypeResolver.TypeTable val$unguarded;
            final TypeVariable val$var;

            {
               this.val$var = var2;
               this.val$unguarded = var3;
            }

            @Override
            public Type resolveInternal(TypeVariable<?> var1, TypeResolver.TypeTable var2) {
               return (Type)(var1.getGenericDeclaration().equals(this.val$var.getGenericDeclaration()) ? var1 : this.val$unguarded.resolveInternal(var1, var2));
            }
         });
      }

      Type resolveInternal(TypeVariable<?> var1, TypeResolver.TypeTable var2) {
         Type var3 = this.map.get(new TypeResolver.TypeVariableKey(var1));
         if (var3 == null) {
            Type[] var5 = var1.getBounds();
            if (var5.length == 0) {
               return var1;
            } else {
               Type[] var4 = new TypeResolver(var2).resolveTypes(var5);
               return Types.NativeTypeVariableEquals.NATIVE_TYPE_VARIABLE_ONLY && Arrays.equals((Object[])var5, (Object[])var4)
                  ? var1
                  : Types.newArtificialTypeVariable(var1.getGenericDeclaration(), var1.getName(), var4);
            }
         } else {
            return new TypeResolver(var2).resolveType(var3);
         }
      }

      final TypeResolver.TypeTable where(Map<TypeResolver.TypeVariableKey, ? extends Type> var1) {
         ImmutableMap.Builder var2 = ImmutableMap.builder();
         var2.putAll(this.map);

         for (Entry var4 : var1.entrySet()) {
            TypeResolver.TypeVariableKey var3 = (TypeResolver.TypeVariableKey)var4.getKey();
            Type var6 = (Type)var4.getValue();
            Preconditions.checkArgument(var3.equalsType(var6) ^ true, "Type variable %s bound to itself", var3);
            var2.put(var3, var6);
         }

         return new TypeResolver.TypeTable(var2.build());
      }
   }

   static final class TypeVariableKey {
      private final TypeVariable<?> var;

      TypeVariableKey(TypeVariable<?> var1) {
         this.var = Preconditions.checkNotNull(var1);
      }

      private boolean equalsTypeVariable(TypeVariable<?> var1) {
         boolean var2;
         if (this.var.getGenericDeclaration().equals(var1.getGenericDeclaration()) && this.var.getName().equals(var1.getName())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @CheckForNull
      static TypeResolver.TypeVariableKey forLookup(Type var0) {
         return var0 instanceof TypeVariable ? new TypeResolver.TypeVariableKey((TypeVariable<?>)var0) : null;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         return var1 instanceof TypeResolver.TypeVariableKey ? this.equalsTypeVariable(((TypeResolver.TypeVariableKey)var1).var) : false;
      }

      boolean equalsType(Type var1) {
         return var1 instanceof TypeVariable ? this.equalsTypeVariable((TypeVariable<?>)var1) : false;
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.var.getGenericDeclaration(), this.var.getName());
      }

      @Override
      public String toString() {
         return this.var.toString();
      }
   }

   private static class WildcardCapturer {
      static final TypeResolver.WildcardCapturer INSTANCE = new TypeResolver.WildcardCapturer();
      private final AtomicInteger id;

      private WildcardCapturer() {
         this(new AtomicInteger());
      }

      private WildcardCapturer(AtomicInteger var1) {
         this.id = var1;
      }

      @CheckForNull
      private Type captureNullable(@CheckForNull Type var1) {
         return var1 == null ? null : this.capture(var1);
      }

      private TypeResolver.WildcardCapturer forTypeVariable(TypeVariable<?> var1) {
         return new TypeResolver.WildcardCapturer(this, this.id, var1) {
            final TypeVariable val$typeParam;

            {
               this.val$typeParam = var3;
            }

            @Override
            TypeVariable<?> captureAsTypeVariable(Type[] var1) {
               LinkedHashSet var2 = new LinkedHashSet<>(Arrays.asList(var1));
               var2.addAll(Arrays.asList(this.val$typeParam.getBounds()));
               if (var2.size() > 1) {
                  var2.remove(Object.class);
               }

               return super.captureAsTypeVariable(var2.toArray(new Type[0]));
            }
         };
      }

      private TypeResolver.WildcardCapturer notForTypeVariable() {
         return new TypeResolver.WildcardCapturer(this.id);
      }

      final Type capture(Type var1) {
         Preconditions.checkNotNull(var1);
         if (var1 instanceof Class) {
            return var1;
         } else if (var1 instanceof TypeVariable) {
            return var1;
         } else if (var1 instanceof GenericArrayType) {
            var1 = var1;
            return Types.newArrayType(this.notForTypeVariable().capture(var1.getGenericComponentType()));
         } else if (!(var1 instanceof ParameterizedType)) {
            if (var1 instanceof WildcardType) {
               WildcardType var8 = (WildcardType)var1;
               if (var8.getLowerBounds().length == 0) {
                  var1 = this.captureAsTypeVariable(var8.getUpperBounds());
               }

               return var1;
            } else {
               throw new AssertionError("must have been one of the known types");
            }
         } else {
            ParameterizedType var6 = (ParameterizedType)var1;
            Class var5 = (Class)var6.getRawType();
            TypeVariable[] var4 = var5.getTypeParameters();
            Type[] var3 = var6.getActualTypeArguments();

            for (int var2 = 0; var2 < var3.length; var2++) {
               var3[var2] = this.forTypeVariable(var4[var2]).capture(var3[var2]);
            }

            return Types.newParameterizedTypeWithOwner(this.notForTypeVariable().captureNullable(var6.getOwnerType()), var5, var3);
         }
      }

      TypeVariable<?> captureAsTypeVariable(Type[] var1) {
         int var2 = this.id.incrementAndGet();
         String var4 = Joiner.on('&').join(var1);
         StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 33);
         var3.append("capture#");
         var3.append(var2);
         var3.append("-of ? extends ");
         var3.append(var4);
         return Types.newArtificialTypeVariable(TypeResolver.WildcardCapturer.class, var3.toString(), var1);
      }
   }
}
