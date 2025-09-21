package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;

public abstract class AbstractTypeConstructor implements TypeConstructor {
   private int hashCode;
   private final boolean shouldReportCyclicScopeWithCompanionWarning;
   private final NotNullLazyValue<AbstractTypeConstructor.Supertypes> supertypes;

   public AbstractTypeConstructor(StorageManager var1) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      super();
      this.supertypes = var1.createLazyValueWithPostCompute(
         (Function0<? extends AbstractTypeConstructor.Supertypes>)(new Function0<AbstractTypeConstructor.Supertypes>(this) {
            final AbstractTypeConstructor this$0;

            {
               this.this$0 = var1;
            }

            public final AbstractTypeConstructor.Supertypes invoke() {
               return new AbstractTypeConstructor.Supertypes(this.this$0.computeSupertypes());
            }
         }),
         <unrepresentable>.INSTANCE,
         (Function1<? super AbstractTypeConstructor.Supertypes, Unit>)(
            new Function1<AbstractTypeConstructor.Supertypes, Unit>(this) {
               final AbstractTypeConstructor this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(AbstractTypeConstructor.Supertypes var1) {
                  Intrinsics.checkNotNullParameter(var1, "supertypes");
                  Collection var4 = this.this$0
                     .getSupertypeLoopChecker()
                     .findLoopsInSupertypesAndDisconnect(
                        this.this$0,
                        var1.getAllSupertypes(),
                        (Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>>)(
                           new Function1<TypeConstructor, Iterable<? extends KotlinType>>(this.this$0) {
                              final AbstractTypeConstructor this$0;

                              {
                                 this.this$0 = var1;
                              }

                              public final Iterable<KotlinType> invoke(TypeConstructor var1) {
                                 Intrinsics.checkNotNullParameter(var1, "it");
                                 return this.this$0.computeNeighbours(var1, false);
                              }
                           }
                        ),
                        (Function1<? super KotlinType, Unit>)(new Function1<KotlinType, Unit>(this.this$0) {
                           final AbstractTypeConstructor this$0;

                           {
                              this.this$0 = var1;
                           }

                           public final void invoke(KotlinType var1) {
                              Intrinsics.checkNotNullParameter(var1, "it");
                              this.this$0.reportSupertypeLoopError(var1);
                           }
                        })
                     );
                  boolean var2 = var4.isEmpty();
                  Object var5 = null;
                  if (var2) {
                     KotlinType var3 = this.this$0.defaultSupertypeIfEmpty();
                     List var7;
                     if (var3 == null) {
                        var7 = null;
                     } else {
                        var7 = CollectionsKt.listOf(var3);
                     }

                     if (var7 == null) {
                        var7 = CollectionsKt.emptyList();
                     }

                     var4 = var7;
                  }

                  if (this.this$0.getShouldReportCyclicScopeWithCompanionWarning()) {
                     this.this$0
                        .getSupertypeLoopChecker()
                        .findLoopsInSupertypesAndDisconnect(
                           this.this$0,
                           var4,
                           (Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>>)(
                              new Function1<TypeConstructor, Iterable<? extends KotlinType>>(this.this$0) {
                                 final AbstractTypeConstructor this$0;

                                 {
                                    this.this$0 = var1;
                                 }

                                 public final Iterable<KotlinType> invoke(TypeConstructor var1) {
                                    Intrinsics.checkNotNullParameter(var1, "it");
                                    return this.this$0.computeNeighbours(var1, true);
                                 }
                              }
                           ),
                           (Function1<? super KotlinType, Unit>)(new Function1<KotlinType, Unit>(this.this$0) {
                              final AbstractTypeConstructor this$0;

                              {
                                 this.this$0 = var1;
                              }

                              public final void invoke(KotlinType var1) {
                                 Intrinsics.checkNotNullParameter(var1, "it");
                                 this.this$0.reportScopesLoopError(var1);
                              }
                           })
                        );
                  }

                  AbstractTypeConstructor var6 = this.this$0;
                  List var8 = (List)var5;
                  if (var4 instanceof List) {
                     var8 = (List)var4;
                  }

                  var5 = var8;
                  if (var8 == null) {
                     var5 = CollectionsKt.toList(var4);
                  }

                  var1.setSupertypesWithoutCycles(var6.processSupertypesWithoutCycles((List<KotlinType>)var5));
               }
            }
         )
      );
   }

   private final Collection<KotlinType> computeNeighbours(TypeConstructor var1, boolean var2) {
      boolean var3 = var1 instanceof AbstractTypeConstructor;
      Object var5 = null;
      AbstractTypeConstructor var4;
      if (var3) {
         var4 = (AbstractTypeConstructor)var1;
      } else {
         var4 = null;
      }

      List var7;
      if (var4 == null) {
         var7 = (List)var5;
      } else {
         var7 = CollectionsKt.plus(var4.supertypes.invoke().getAllSupertypes(), var4.getAdditionalNeighboursInSupertypeGraph(var2));
      }

      Collection var6;
      if (var7 == null) {
         var6 = var1.getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var6, "supertypes");
      } else {
         var6 = var7;
      }

      return var6;
   }

   private final boolean hasMeaningfulFqName(ClassifierDescriptor var1) {
      DeclarationDescriptor var3 = var1;
      boolean var2;
      if (!ErrorUtils.isError(var3) && !DescriptorUtils.isLocal(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected final boolean areFqNamesEqual(ClassifierDescriptor var1, ClassifierDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "first");
      Intrinsics.checkNotNullParameter(var2, "second");
      boolean var3 = Intrinsics.areEqual(var1.getName(), var2.getName());
      boolean var4 = false;
      if (!var3) {
         return false;
      } else {
         DeclarationDescriptor var5 = var1.getContainingDeclaration();
         DeclarationDescriptor var6 = var2.getContainingDeclaration();

         for (DeclarationDescriptor var7 = var5; var7 != null && var6 != null; var6 = var6.getContainingDeclaration()) {
            if (var7 instanceof ModuleDescriptor) {
               return var6 instanceof ModuleDescriptor;
            }

            if (var6 instanceof ModuleDescriptor) {
               return false;
            }

            if (var7 instanceof PackageFragmentDescriptor) {
               var3 = var4;
               if (var6 instanceof PackageFragmentDescriptor) {
                  var3 = var4;
                  if (Intrinsics.areEqual(((PackageFragmentDescriptor)var7).getFqName(), ((PackageFragmentDescriptor)var6).getFqName())) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (var6 instanceof PackageFragmentDescriptor) {
               return false;
            }

            if (!Intrinsics.areEqual(var7.getName(), var6.getName())) {
               return false;
            }

            var7 = var7.getContainingDeclaration();
         }

         return true;
      }
   }

   protected abstract Collection<KotlinType> computeSupertypes();

   protected KotlinType defaultSupertypeIfEmpty() {
      return null;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TypeConstructor)) {
         return false;
      } else if (var1.hashCode() != this.hashCode()) {
         return false;
      } else {
         TypeConstructor var2 = (TypeConstructor)var1;
         if (var2.getParameters().size() != this.getParameters().size()) {
            return false;
         } else {
            var1 = this.getDeclarationDescriptor();
            ClassifierDescriptor var4 = var2.getDeclarationDescriptor();
            if (var4 == null) {
               return false;
            } else {
               return this.hasMeaningfulFqName(var1) && this.hasMeaningfulFqName(var4) ? this.isSameClassifier(var4) : false;
            }
         }
      }
   }

   protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(boolean var1) {
      return CollectionsKt.emptyList();
   }

   @Override
   public abstract ClassifierDescriptor getDeclarationDescriptor();

   protected boolean getShouldReportCyclicScopeWithCompanionWarning() {
      return this.shouldReportCyclicScopeWithCompanionWarning;
   }

   protected abstract SupertypeLoopChecker getSupertypeLoopChecker();

   public List<KotlinType> getSupertypes() {
      return this.supertypes.invoke().getSupertypesWithoutCycles();
   }

   @Override
   public int hashCode() {
      int var1 = this.hashCode;
      if (var1 != 0) {
         return var1;
      } else {
         ClassifierDescriptor var2 = this.getDeclarationDescriptor();
         if (this.hasMeaningfulFqName(var2)) {
            var1 = DescriptorUtils.getFqName(var2).hashCode();
         } else {
            var1 = System.identityHashCode(this);
         }

         this.hashCode = var1;
         return var1;
      }
   }

   protected abstract boolean isSameClassifier(ClassifierDescriptor var1);

   protected List<KotlinType> processSupertypesWithoutCycles(List<KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "supertypes");
      return var1;
   }

   @Override
   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new AbstractTypeConstructor.ModuleViewTypeConstructor(this, var1);
   }

   protected void reportScopesLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   protected void reportSupertypeLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   private final class ModuleViewTypeConstructor implements TypeConstructor {
      private final KotlinTypeRefiner kotlinTypeRefiner;
      private final Lazy refinedSupertypes$delegate;
      final AbstractTypeConstructor this$0;

      public ModuleViewTypeConstructor(KotlinTypeRefiner var1, KotlinTypeRefiner var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
         this.this$0 = var1;
         super();
         this.kotlinTypeRefiner = var2;
         this.refinedSupertypes$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<List<? extends KotlinType>>(this, var1) {
            final AbstractTypeConstructor.ModuleViewTypeConstructor this$0;
            final AbstractTypeConstructor this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final List<KotlinType> invoke() {
               return KotlinTypeRefinerKt.refineTypes(this.this$0.kotlinTypeRefiner, this.this$1.getSupertypes());
            }
         }));
      }

      private final List<KotlinType> getRefinedSupertypes() {
         return (List<KotlinType>)this.refinedSupertypes$delegate.getValue();
      }

      @Override
      public boolean equals(Object var1) {
         return this.this$0.equals(var1);
      }

      @Override
      public KotlinBuiltIns getBuiltIns() {
         KotlinBuiltIns var1 = this.this$0.getBuiltIns();
         Intrinsics.checkNotNullExpressionValue(var1, "this@AbstractTypeConstructor.builtIns");
         return var1;
      }

      @Override
      public ClassifierDescriptor getDeclarationDescriptor() {
         return this.this$0.getDeclarationDescriptor();
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         List var1 = this.this$0.getParameters();
         Intrinsics.checkNotNullExpressionValue(var1, "this@AbstractTypeConstructor.parameters");
         return var1;
      }

      public List<KotlinType> getSupertypes() {
         return this.getRefinedSupertypes();
      }

      @Override
      public int hashCode() {
         return this.this$0.hashCode();
      }

      @Override
      public boolean isDenotable() {
         return this.this$0.isDenotable();
      }

      @Override
      public TypeConstructor refine(KotlinTypeRefiner var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
         return this.this$0.refine(var1);
      }

      @Override
      public String toString() {
         return this.this$0.toString();
      }
   }

   private static final class Supertypes {
      private final Collection<KotlinType> allSupertypes;
      private List<? extends KotlinType> supertypesWithoutCycles;

      public Supertypes(Collection<? extends KotlinType> var1) {
         Intrinsics.checkNotNullParameter(var1, "allSupertypes");
         super();
         this.allSupertypes = var1;
         this.supertypesWithoutCycles = CollectionsKt.listOf(ErrorUtils.ERROR_TYPE_FOR_LOOP_IN_SUPERTYPES);
      }

      public final Collection<KotlinType> getAllSupertypes() {
         return this.allSupertypes;
      }

      public final List<KotlinType> getSupertypesWithoutCycles() {
         return this.supertypesWithoutCycles;
      }

      public final void setSupertypesWithoutCycles(List<? extends KotlinType> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.supertypesWithoutCycles = var1;
      }
   }
}
