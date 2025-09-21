package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

@ElementTypesAreNonnullByDefault
abstract class TypeVisitor {
   private final Set<Type> visited = Sets.newHashSet();

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void visit(Type... var1) {
      for (Type var4 : var1) {
         if (var4 != null && this.visited.add(var4)) {
            boolean var8 = false /* VF: Semaphore variable */;

            try {
               var8 = true;
               if (var4 instanceof TypeVariable) {
                  this.visitTypeVariable((TypeVariable<?>)var4);
                  var8 = false;
               } else if (var4 instanceof WildcardType) {
                  this.visitWildcardType((WildcardType)var4);
                  var8 = false;
               } else if (var4 instanceof ParameterizedType) {
                  this.visitParameterizedType((ParameterizedType)var4);
                  var8 = false;
               } else if (var4 instanceof Class) {
                  this.visitClass((Class<?>)var4);
                  var8 = false;
               } else {
                  if (!(var4 instanceof GenericArrayType)) {
                     String var6 = String.valueOf(var4);
                     int var11 = String.valueOf(var6).length();
                     StringBuilder var10 = new StringBuilder(var11 + 14);
                     var10.append("Unknown type: ");
                     var10.append(var6);
                     AssertionError var5 = new AssertionError(var10.toString());
                     throw var5;
                  }

                  this.visitGenericArrayType((GenericArrayType)var4);
                  var8 = false;
               }
            } finally {
               if (var8) {
                  this.visited.remove(var4);
               }
            }
         }
      }
   }

   void visitClass(Class<?> var1) {
   }

   void visitGenericArrayType(GenericArrayType var1) {
   }

   void visitParameterizedType(ParameterizedType var1) {
   }

   void visitTypeVariable(TypeVariable<?> var1) {
   }

   void visitWildcardType(WildcardType var1) {
   }
}
