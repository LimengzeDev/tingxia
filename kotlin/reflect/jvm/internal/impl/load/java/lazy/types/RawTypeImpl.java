package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt;

public final class RawTypeImpl extends FlexibleType implements RawType {
   public RawTypeImpl(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      this(var1, var2, false);
   }

   private RawTypeImpl(SimpleType var1, SimpleType var2, boolean var3) {
      super(var1, var2);
      if (!var3) {
         KotlinTypeChecker.DEFAULT.isSubtypeOf(var1, var2);
      }
   }

   private static final boolean render$onlyOutDiffers(String var0, String var1) {
      boolean var2;
      if (!Intrinsics.areEqual(var0, StringsKt.removePrefix(var1, "out ")) && !Intrinsics.areEqual(var1, "*")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static final List<String> render$renderArguments(DescriptorRenderer var0, KotlinType var1) {
      Iterable var2 = var1.getArguments();
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var3.add(var0.renderTypeProjection((TypeProjection)var4.next()));
      }

      return (List<String>)var3;
   }

   private static final String render$replaceArgs(String var0, String var1) {
      if (!StringsKt.contains$default(var0, '<', false, 2, null)) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(StringsKt.substringBefore$default(var0, '<', null, 2, null));
         var2.append('<');
         var2.append(var1);
         var2.append('>');
         var2.append(StringsKt.substringAfterLast$default(var0, '>', null, 2, null));
         return var2.toString();
      }
   }

   @Override
   public SimpleType getDelegate() {
      return this.getLowerBound();
   }

   @Override
   public MemberScope getMemberScope() {
      ClassifierDescriptor var1 = this.getConstructor().getDeclarationDescriptor();
      ClassDescriptor var2;
      if (var1 instanceof ClassDescriptor) {
         var2 = (ClassDescriptor)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         MemberScope var3 = var2.getMemberScope(RawSubstitution.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var3, "classDescriptor.getMemberScope(RawSubstitution)");
         return var3;
      } else {
         throw (Throwable)(
            new IllegalStateException(Intrinsics.stringPlus("Incorrect classifier: ", this.getConstructor().getDeclarationDescriptor()).toString())
         );
      }
   }

   public RawTypeImpl makeNullableAsSpecified(boolean var1) {
      return new RawTypeImpl(this.getLowerBound().makeNullableAsSpecified(var1), this.getUpperBound().makeNullableAsSpecified(var1));
   }

   public FlexibleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new RawTypeImpl((SimpleType)var1.refineType(this.getLowerBound()), (SimpleType)var1.refineType(this.getUpperBound()), true);
   }

   @Override
   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      String var7 = var1.renderType(this.getLowerBound());
      String var6 = var1.renderType(this.getUpperBound());
      if (var2.getDebugMode()) {
         StringBuilder var10 = new StringBuilder();
         var10.append("raw (");
         var10.append(var7);
         var10.append("..");
         var10.append(var6);
         var10.append(')');
         return var10.toString();
      } else if (this.getUpperBound().getArguments().isEmpty()) {
         return var1.renderFlexibleType(var7, var6, TypeUtilsKt.getBuiltIns(this));
      } else {
         List var8 = render$renderArguments(var1, this.getLowerBound());
         List var11 = render$renderArguments(var1, this.getUpperBound());
         Iterable var9 = var8;
         String var16 = CollectionsKt.joinToString$default(var9, ", ", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null);
         Iterable var12 = CollectionsKt.zip(var9, var11);
         boolean var5 = var12 instanceof Collection;
         boolean var4 = true;
         boolean var3;
         if (var5 && ((Collection)var12).isEmpty()) {
            var3 = var4;
         } else {
            Iterator var13 = var12.iterator();

            while (true) {
               var3 = var4;
               if (!var13.hasNext()) {
                  break;
               }

               Pair var17 = (Pair)var13.next();
               if (!render$onlyOutDiffers((String)var17.getFirst(), (String)var17.getSecond())) {
                  var3 = false;
                  break;
               }
            }
         }

         String var14 = var6;
         if (var3) {
            var14 = render$replaceArgs(var6, var16);
         }

         var6 = render$replaceArgs(var7, var16);
         return Intrinsics.areEqual(var6, var14) ? var6 : var1.renderFlexibleType(var6, var14, TypeUtilsKt.getBuiltIns(this));
      }
   }

   public RawTypeImpl replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new RawTypeImpl(this.getLowerBound().replaceAnnotations(var1), this.getUpperBound().replaceAnnotations(var1));
   }
}
