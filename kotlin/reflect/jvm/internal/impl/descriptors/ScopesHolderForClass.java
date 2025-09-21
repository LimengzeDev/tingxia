package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class ScopesHolderForClass<T extends MemberScope> {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(ScopesHolderForClass.class),
            "scopeForOwnerModule",
            "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"
         )
      )
   };
   public static final ScopesHolderForClass.Companion Companion = new ScopesHolderForClass.Companion(null);
   private final ClassDescriptor classDescriptor;
   private final KotlinTypeRefiner kotlinTypeRefinerForOwnerModule;
   private final Function1<KotlinTypeRefiner, T> scopeFactory;
   private final NotNullLazyValue scopeForOwnerModule$delegate;

   private ScopesHolderForClass(ClassDescriptor var1, StorageManager var2, Function1<? super KotlinTypeRefiner, ? extends T> var3, KotlinTypeRefiner var4) {
      this.classDescriptor = var1;
      this.scopeFactory = var3;
      this.kotlinTypeRefinerForOwnerModule = var4;
      this.scopeForOwnerModule$delegate = var2.createLazyValue((Function0<? extends T>)(new Function0<T>(this) {
         final ScopesHolderForClass<T> this$0;

         {
            this.this$0 = var1;
         }

         public final T invoke() {
            return this.this$0.scopeFactory.invoke(this.this$0.kotlinTypeRefinerForOwnerModule);
         }
      }));
   }

   private final T getScopeForOwnerModule() {
      return StorageKt.getValue(this.scopeForOwnerModule$delegate, this, $$delegatedProperties[0]);
   }

   public final T getScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      if (!var1.isRefinementNeededForModule(DescriptorUtilsKt.getModule(this.classDescriptor))) {
         return this.getScopeForOwnerModule();
      } else {
         TypeConstructor var2 = this.classDescriptor.getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var2, "classDescriptor.typeConstructor");
         return !var1.isRefinementNeededForTypeConstructor(var2)
            ? this.getScopeForOwnerModule()
            : var1.getOrPutScopeForClass(this.classDescriptor, (Function0<? extends T>)(new Function0<T>(this, var1) {
               final KotlinTypeRefiner $kotlinTypeRefiner;
               final ScopesHolderForClass<T> this$0;

               {
                  this.this$0 = var1;
                  this.$kotlinTypeRefiner = var2;
               }

               public final T invoke() {
                  return this.this$0.scopeFactory.invoke(this.$kotlinTypeRefiner);
               }
            }));
      }
   }

   public static final class Companion {
      private Companion() {
      }

      public final <T extends MemberScope> ScopesHolderForClass<T> create(
         ClassDescriptor var1, StorageManager var2, KotlinTypeRefiner var3, Function1<? super KotlinTypeRefiner, ? extends T> var4
      ) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         Intrinsics.checkNotNullParameter(var2, "storageManager");
         Intrinsics.checkNotNullParameter(var3, "kotlinTypeRefinerForOwnerModule");
         Intrinsics.checkNotNullParameter(var4, "scopeFactory");
         return new ScopesHolderForClass<>(var1, var2, var4, var3, null);
      }
   }
}
