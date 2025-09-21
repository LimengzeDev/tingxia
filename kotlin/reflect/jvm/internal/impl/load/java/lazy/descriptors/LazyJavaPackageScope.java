package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

public final class LazyJavaPackageScope extends LazyJavaStaticScope {
   private final MemoizedFunctionToNullable<LazyJavaPackageScope.FindClassRequest, ClassDescriptor> classes;
   private final JavaPackage jPackage;
   private final NullableLazyValue<Set<String>> knownClassNamesInPackage;
   private final LazyJavaPackageFragment ownerDescriptor;

   public LazyJavaPackageScope(LazyJavaResolverContext var1, JavaPackage var2, LazyJavaPackageFragment var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jPackage");
      Intrinsics.checkNotNullParameter(var3, "ownerDescriptor");
      super(var1);
      this.jPackage = var2;
      this.ownerDescriptor = var3;
      this.knownClassNamesInPackage = var1.getStorageManager()
         .createNullableLazyValue((Function0<? extends Set<String>>)(new Function0<Set<? extends String>>(var1, this) {
            final LazyJavaResolverContext $c;
            final LazyJavaPackageScope this$0;

            {
               this.$c = var1;
               this.this$0 = var2;
            }

            public final Set<String> invoke() {
               return this.$c.getComponents().getFinder().knownClassNamesInPackage(this.this$0.getOwnerDescriptor().getFqName());
            }
         }));
      this.classes = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues(
            (Function1<? super LazyJavaPackageScope.FindClassRequest, ? extends ClassDescriptor>)(
               new Function1<LazyJavaPackageScope.FindClassRequest, ClassDescriptor>(this, var1) {
                  final LazyJavaResolverContext $c;
                  final LazyJavaPackageScope this$0;

                  {
                     this.this$0 = var1;
                     this.$c = var2;
                  }

                  public final ClassDescriptor invoke(LazyJavaPackageScope.FindClassRequest var1) {
                     Intrinsics.checkNotNullParameter(var1, "request");
                     ClassId var7 = new ClassId(this.this$0.getOwnerDescriptor().getFqName(), var1.getName());
                     KotlinClassFinder.Result var2;
                     if (var1.getJavaClass() != null) {
                        var2 = this.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(var1.getJavaClass());
                     } else {
                        var2 = this.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(var7);
                     }

                     Object var6 = null;
                     Object var5 = null;
                     KotlinJvmBinaryClass var3;
                     if (var2 == null) {
                        var3 = null;
                     } else {
                        var3 = var2.toKotlinJvmBinaryClass();
                     }

                     ClassId var4;
                     if (var3 == null) {
                        var4 = null;
                     } else {
                        var4 = var3.getClassId();
                     }

                     if (var4 == null || !var4.isNestedClass() && !var4.isLocal()) {
                        LazyJavaPackageScope.KotlinClassLookupResult var16 = this.this$0.resolveKotlinBinaryClass(var3);
                        ClassDescriptor var8;
                        if (var16 instanceof LazyJavaPackageScope.KotlinClassLookupResult.Found) {
                           var8 = ((LazyJavaPackageScope.KotlinClassLookupResult.Found)var16).getDescriptor();
                        } else if (var16 instanceof LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass) {
                           var8 = (ClassDescriptor)var6;
                        } else {
                           if (!(var16 instanceof LazyJavaPackageScope.KotlinClassLookupResult.NotFound)) {
                              throw new NoWhenBranchMatchedException();
                           }

                           JavaClass var17 = var1.getJavaClass();
                           JavaClass var9 = var17;
                           if (var17 == null) {
                              label70: {
                                 var18 = this.$c.getComponents().getFinder();
                                 if (var2 != null) {
                                    KotlinClassFinder.Result var10 = var2;
                                    if (!(var2 instanceof KotlinClassFinder.Result.ClassFileContent)) {
                                       var10 = null;
                                    }

                                    KotlinClassFinder.Result.ClassFileContent var11 = (KotlinClassFinder.Result.ClassFileContent)var10;
                                    if (var11 != null) {
                                       var12 = var11.getContent();
                                       break label70;
                                    }
                                 }

                                 var12 = null;
                              }

                              var9 = var18.findClass(new JavaClassFinder.Request(var7, var12, null, 4, null));
                           }

                           LightClassOriginKind var13;
                           if (var9 == null) {
                              var13 = null;
                           } else {
                              var13 = var9.getLightClassOriginKind();
                           }

                           if (var13 == LightClassOriginKind.BINARY) {
                              StringBuilder var15 = new StringBuilder();
                              var15.append("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                              var15.append(var9);
                              var15.append("\nClassId: ");
                              var15.append(var7);
                              var15.append("\nfindKotlinClass(JavaClass) = ");
                              var15.append(KotlinClassFinderKt.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), var9));
                              var15.append("\nfindKotlinClass(ClassId) = ");
                              var15.append(KotlinClassFinderKt.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), var7));
                              var15.append('\n');
                              throw new IllegalStateException(var15.toString());
                           }

                           FqName var14;
                           if (var9 == null) {
                              var14 = null;
                           } else {
                              var14 = var9.getFqName();
                           }

                           LazyJavaClassDescriptor var19 = (LazyJavaClassDescriptor)var5;
                           if (var14 != null) {
                              var19 = (LazyJavaClassDescriptor)var5;
                              if (!var14.isRoot()) {
                                 if (!Intrinsics.areEqual(var14.parent(), this.this$0.getOwnerDescriptor().getFqName())) {
                                    var19 = (LazyJavaClassDescriptor)var5;
                                 } else {
                                    var19 = new LazyJavaClassDescriptor(this.$c, this.this$0.getOwnerDescriptor(), var9, null, 8, null);
                                    this.$c.getComponents().getJavaClassesTracker().reportClass(var19);
                                 }
                              }
                           }

                           var8 = var19;
                        }

                        return var8;
                     } else {
                        return null;
                     }
                  }
               }
            )
         );
   }

   private final ClassDescriptor findClassifier(Name var1, JavaClass var2) {
      if (!SpecialNames.isSafeIdentifier(var1)) {
         return null;
      } else {
         Set var3 = this.knownClassNamesInPackage.invoke();
         return var2 == null && var3 != null && !var3.contains(var1.asString())
            ? null
            : this.classes.invoke(new LazyJavaPackageScope.FindClassRequest(var1, var2));
      }
   }

   private final LazyJavaPackageScope.KotlinClassLookupResult resolveKotlinBinaryClass(KotlinJvmBinaryClass var1) {
      LazyJavaPackageScope.KotlinClassLookupResult var2;
      if (var1 == null) {
         var2 = LazyJavaPackageScope.KotlinClassLookupResult.NotFound.INSTANCE;
      } else if (var1.getClassHeader().getKind() == KotlinClassHeader.Kind.CLASS) {
         ClassDescriptor var3 = this.getC().getComponents().getDeserializedDescriptorResolver().resolveClass(var1);
         if (var3 != null) {
            var2 = new LazyJavaPackageScope.KotlinClassLookupResult.Found(var3);
         } else {
            var2 = LazyJavaPackageScope.KotlinClassLookupResult.NotFound.INSTANCE;
         }
      } else {
         var2 = LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass.INSTANCE;
      }

      return var2;
   }

   @Override
   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      if (!var1.acceptsKinds(DescriptorKindFilter.Companion.getNON_SINGLETON_CLASSIFIERS_MASK())) {
         return SetsKt.emptySet();
      } else {
         Set var4 = this.knownClassNamesInPackage.invoke();
         if (var4 == null) {
            JavaPackage var3 = this.jPackage;
            Function1 var6 = var2;
            if (var2 == null) {
               var6 = FunctionsKt.alwaysTrue();
            }

            Iterable var7 = var3.getClasses(var6);
            Collection var12 = new LinkedHashSet();

            for (JavaClass var8 : var7) {
               Name var9;
               if (var8.getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
                  var9 = null;
               } else {
                  var9 = var8.getName();
               }

               if (var9 != null) {
                  var12.add(var9);
               }
            }

            return (Set<Name>)var12;
         } else {
            Iterable var10 = var4;
            Collection var5 = new HashSet();
            Iterator var11 = var10.iterator();

            while (var11.hasNext()) {
               var5.add(Name.identifier((String)var11.next()));
            }

            return (Set<Name>)var5;
         }
      }
   }

   @Override
   protected Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   @Override
   protected DeclaredMemberIndex computeMemberIndex() {
      return DeclaredMemberIndex.Empty.INSTANCE;
   }

   @Override
   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
   }

   @Override
   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      return this.findClassifier(var1.getName(), var1);
   }

   public ClassDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.findClassifier(var1, null);
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Collection var7;
      if (!var1.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK() | DescriptorKindFilter.Companion.getNON_SINGLETON_CLASSIFIERS_MASK())) {
         var7 = CollectionsKt.emptyList();
      } else {
         Iterable var4 = this.getAllDescriptors().invoke();
         Collection var8 = new ArrayList();

         for (var4 : var4) {
            boolean var3;
            label21: {
               DeclarationDescriptor var6 = (DeclarationDescriptor)var4;
               if (var6 instanceof ClassDescriptor) {
                  Name var10 = ((ClassDescriptor)var6).getName();
                  Intrinsics.checkNotNullExpressionValue(var10, "it.name");
                  if ((Boolean)var2.invoke(var10)) {
                     var3 = true;
                     break label21;
                  }
               }

               var3 = false;
            }

            if (var3) {
               var8.add(var4);
            }
         }

         var7 = (List)var8;
      }

      return var7;
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return CollectionsKt.emptyList();
   }

   protected LazyJavaPackageFragment getOwnerDescriptor() {
      return this.ownerDescriptor;
   }

   private static final class FindClassRequest {
      private final JavaClass javaClass;
      private final Name name;

      public FindClassRequest(Name var1, JavaClass var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         super();
         this.name = var1;
         this.javaClass = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof LazyJavaPackageScope.FindClassRequest && Intrinsics.areEqual(this.name, ((LazyJavaPackageScope.FindClassRequest)var1).name)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final JavaClass getJavaClass() {
         return this.javaClass;
      }

      public final Name getName() {
         return this.name;
      }

      @Override
      public int hashCode() {
         return this.name.hashCode();
      }
   }

   private abstract static class KotlinClassLookupResult {
      private KotlinClassLookupResult() {
      }

      public static final class Found extends LazyJavaPackageScope.KotlinClassLookupResult {
         private final ClassDescriptor descriptor;

         public Found(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "descriptor");
            super(null);
            this.descriptor = var1;
         }

         public final ClassDescriptor getDescriptor() {
            return this.descriptor;
         }
      }

      public static final class NotFound extends LazyJavaPackageScope.KotlinClassLookupResult {
         public static final LazyJavaPackageScope.KotlinClassLookupResult.NotFound INSTANCE = new LazyJavaPackageScope.KotlinClassLookupResult.NotFound();

         private NotFound() {
            super(null);
         }
      }

      public static final class SyntheticClass extends LazyJavaPackageScope.KotlinClassLookupResult {
         public static final LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass INSTANCE = new LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass();

         private SyntheticClass() {
            super(null);
         }
      }
   }
}
