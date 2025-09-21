package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeCheckerImpl;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class OverridingUtil {
   static final boolean $assertionsDisabled = false;
   public static final OverridingUtil DEFAULT;
   private static final KotlinTypeChecker.TypeConstructorEquality DEFAULT_TYPE_CONSTRUCTOR_EQUALITY;
   private static final List<ExternalOverridabilityCondition> EXTERNAL_CONDITIONS = CollectionsKt.toList(
      ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader())
   );
   private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
   private final KotlinTypeRefiner kotlinTypeRefiner;

   static {
      KotlinTypeChecker.TypeConstructorEquality var0 = new KotlinTypeChecker.TypeConstructorEquality() {
         @Override
         public boolean equals(TypeConstructor var1, TypeConstructor var2) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            if (var2 == null) {
               $$$reportNull$$$0(1);
            }

            return var1.equals(var2);
         }
      };
      DEFAULT_TYPE_CONSTRUCTOR_EQUALITY = var0;
      DEFAULT = new OverridingUtil(var0, KotlinTypeRefiner.Default.INSTANCE);
   }

   private OverridingUtil(KotlinTypeChecker.TypeConstructorEquality var1, KotlinTypeRefiner var2) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      super();
      this.equalityAxioms = var1;
      this.kotlinTypeRefiner = var2;
   }

   private static boolean allHasSameContainingDeclaration(Collection<CallableMemberDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(61);
      }

      return var0.size() < 2
         ? true
         : CollectionsKt.all(
            var0, new Function1<CallableMemberDescriptor, Boolean>(((CallableMemberDescriptor)var0.iterator().next()).getContainingDeclaration()) {
               final DeclarationDescriptor val$containingDeclaration;

               {
                  this.val$containingDeclaration = var1;
               }

               public Boolean invoke(CallableMemberDescriptor var1) {
                  boolean var2;
                  if (var1.getContainingDeclaration() == this.val$containingDeclaration) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }
            }
         );
   }

   private boolean areTypeParametersEquivalent(
      TypeParameterDescriptor var1, TypeParameterDescriptor var2, Pair<NewKotlinTypeCheckerImpl, ClassicTypeCheckerContext> var3
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(47);
      }

      if (var2 == null) {
         $$$reportNull$$$0(48);
      }

      if (var3 == null) {
         $$$reportNull$$$0(49);
      }

      List var4 = var1.getUpperBounds();
      ArrayList var6 = new ArrayList<>(var2.getUpperBounds());
      if (var4.size() != var6.size()) {
         return false;
      } else {
         label37:
         for (KotlinType var5 : var4) {
            ListIterator var8 = var6.listIterator();

            while (var8.hasNext()) {
               if (this.areTypesEquivalent(var5, (KotlinType)var8.next(), var3)) {
                  var8.remove();
                  continue label37;
               }
            }

            return false;
         }

         return true;
      }
   }

   private boolean areTypesEquivalent(KotlinType var1, KotlinType var2, Pair<NewKotlinTypeCheckerImpl, ClassicTypeCheckerContext> var3) {
      if (var1 == null) {
         $$$reportNull$$$0(44);
      }

      if (var2 == null) {
         $$$reportNull$$$0(45);
      }

      if (var3 == null) {
         $$$reportNull$$$0(46);
      }

      boolean var4;
      if (KotlinTypeKt.isError(var1) && KotlinTypeKt.isError(var2)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4 ? true : ((NewKotlinTypeCheckerImpl)var3.getFirst()).equalTypes((ClassicTypeCheckerContext)var3.getSecond(), var1.unwrap(), var2.unwrap());
   }

   private static OverridingUtil.OverrideCompatibilityInfo checkReceiverAndParameterCount(CallableDescriptor var0, CallableDescriptor var1) {
      ReceiverParameterDescriptor var4 = var0.getExtensionReceiverParameter();
      boolean var3 = true;
      boolean var2;
      if (var4 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var1.getExtensionReceiverParameter() != null) {
         var3 = false;
      }

      if (var2 != var3) {
         return OverridingUtil.OverrideCompatibilityInfo.incompatible("Receiver presence mismatch");
      } else {
         return var0.getValueParameters().size() != var1.getValueParameters().size()
            ? OverridingUtil.OverrideCompatibilityInfo.incompatible("Value parameter number mismatch")
            : null;
      }
   }

   private static void collectOverriddenDeclarations(CallableMemberDescriptor var0, Set<CallableMemberDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      if (var0.getKind().isReal()) {
         var1.add(var0);
      } else {
         if (var0.getOverriddenDescriptors().isEmpty()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("No overridden descriptors found for (fake override) ");
            var3.append(var0);
            throw new IllegalStateException(var3.toString());
         }

         Iterator var2 = var0.getOverriddenDescriptors().iterator();

         while (var2.hasNext()) {
            collectOverriddenDeclarations((CallableMemberDescriptor)var2.next(), var1);
         }
      }
   }

   private static List<KotlinType> compiledValueParameters(CallableDescriptor var0) {
      ReceiverParameterDescriptor var2 = var0.getExtensionReceiverParameter();
      ArrayList var1 = new ArrayList();
      if (var2 != null) {
         var1.add(var2.getType());
      }

      Iterator var3 = var0.getValueParameters().iterator();

      while (var3.hasNext()) {
         var1.add(((ValueParameterDescriptor)var3.next()).getType());
      }

      return var1;
   }

   private static DescriptorVisibility computeVisibilityToInherit(CallableMemberDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(106);
      }

      Collection var2 = var0.getOverriddenDescriptors();
      DescriptorVisibility var1 = findMaxVisibility(var2);
      if (var1 == null) {
         return null;
      } else if (var0.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         for (CallableMemberDescriptor var3 : var2) {
            if (var3.getModality() != Modality.ABSTRACT && !var3.getVisibility().equals(var1)) {
               return null;
            }
         }

         return var1;
      } else {
         return var1.normalize();
      }
   }

   public static OverridingUtil create(KotlinTypeRefiner var0, KotlinTypeChecker.TypeConstructorEquality var1) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return new OverridingUtil(var1, var0);
   }

   private static void createAndBindFakeOverride(Collection<CallableMemberDescriptor> var0, ClassDescriptor var1, OverridingStrategy var2) {
      if (var0 == null) {
         $$$reportNull$$$0(83);
      }

      if (var1 == null) {
         $$$reportNull$$$0(84);
      }

      if (var2 == null) {
         $$$reportNull$$$0(85);
      }

      Collection var4 = filterVisibleFakeOverrides(var1, var0);
      boolean var3 = var4.isEmpty();
      if (!var3) {
         var0 = var4;
      }

      Modality var5 = determineModalityForFakeOverride(var0, var1);
      DescriptorVisibility var7;
      if (var3) {
         var7 = DescriptorVisibilities.INVISIBLE_FAKE;
      } else {
         var7 = DescriptorVisibilities.INHERITED;
      }

      CallableMemberDescriptor var6 = selectMostSpecificMember(var0, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
         public CallableMemberDescriptor invoke(CallableMemberDescriptor var1) {
            return var1;
         }
      }).copy(var1, var5, var7, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
      var2.setOverriddenDescriptors(var6, var0);
      var2.addFakeOverride(var6);
   }

   private static void createAndBindFakeOverrides(ClassDescriptor var0, Collection<CallableMemberDescriptor> var1, OverridingStrategy var2) {
      if (var0 == null) {
         $$$reportNull$$$0(62);
      }

      if (var1 == null) {
         $$$reportNull$$$0(63);
      }

      if (var2 == null) {
         $$$reportNull$$$0(64);
      }

      if (allHasSameContainingDeclaration(var1)) {
         Iterator var4 = var1.iterator();

         while (var4.hasNext()) {
            createAndBindFakeOverride(Collections.singleton((CallableMemberDescriptor)var4.next()), var0, var2);
         }
      } else {
         LinkedList var3 = new LinkedList(var1);

         while (!var3.isEmpty()) {
            createAndBindFakeOverride(extractMembersOverridableInBothWays(VisibilityUtilKt.findMemberWithMaxVisibility(var3), var3, var2), var0, var2);
         }
      }
   }

   private Pair<NewKotlinTypeCheckerImpl, ClassicTypeCheckerContext> createTypeChecker(List<TypeParameterDescriptor> var1, List<TypeParameterDescriptor> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(40);
      }

      if (var2 == null) {
         $$$reportNull$$$0(41);
      }

      return new Pair<>(new NewKotlinTypeCheckerImpl(this.kotlinTypeRefiner), this.createTypeCheckerContext(var1, var2));
   }

   private OverridingUtil.OverridingUtilTypeCheckerContext createTypeCheckerContext(List<TypeParameterDescriptor> var1, List<TypeParameterDescriptor> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(42);
      }

      if (var2 == null) {
         $$$reportNull$$$0(43);
      }

      if (var1.isEmpty()) {
         return new OverridingUtil.OverridingUtilTypeCheckerContext(this, null);
      } else {
         HashMap var4 = new HashMap();

         for (int var3 = 0; var3 < var1.size(); var3++) {
            var4.put(((TypeParameterDescriptor)var1.get(var3)).getTypeConstructor(), ((TypeParameterDescriptor)var2.get(var3)).getTypeConstructor());
         }

         return new OverridingUtil.OverridingUtilTypeCheckerContext(this, var4);
      }
   }

   public static OverridingUtil createWithTypeRefiner(KotlinTypeRefiner var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      return new OverridingUtil(DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, var0);
   }

   private static Modality determineModalityForFakeOverride(Collection<CallableMemberDescriptor> var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(86);
      }

      if (var1 == null) {
         $$$reportNull$$$0(87);
      }

      Iterator var8 = var0.iterator();
      boolean var6 = false;
      boolean var3 = false;
      boolean var2 = false;

      while (var8.hasNext()) {
         CallableMemberDescriptor var7 = (CallableMemberDescriptor)var8.next();
         int var4 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$descriptors$Modality[var7.getModality().ordinal()];
         if (var4 == 1) {
            Modality var10 = Modality.FINAL;
            if (var10 == null) {
               $$$reportNull$$$0(88);
            }

            return var10;
         }

         if (var4 == 2) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Member cannot have SEALED modality: ");
            var9.append(var7);
            throw new IllegalStateException(var9.toString());
         }

         if (var4 != 3) {
            if (var4 == 4) {
               var2 = true;
            }
         } else {
            var3 = true;
         }
      }

      boolean var5 = var6;
      if (var1.isExpect()) {
         var5 = var6;
         if (var1.getModality() != Modality.ABSTRACT) {
            var5 = var6;
            if (var1.getModality() != Modality.SEALED) {
               var5 = true;
            }
         }
      }

      if (var3 && !var2) {
         Modality var13 = Modality.OPEN;
         if (var13 == null) {
            $$$reportNull$$$0(89);
         }

         return var13;
      } else if (!var3 && var2) {
         Modality var12;
         if (var5) {
            var12 = var1.getModality();
         } else {
            var12 = Modality.ABSTRACT;
         }

         if (var12 == null) {
            $$$reportNull$$$0(90);
         }

         return var12;
      } else {
         HashSet var14 = new HashSet();
         Iterator var11 = var0.iterator();

         while (var11.hasNext()) {
            var14.addAll(getOverriddenDeclarations((CallableMemberDescriptor)var11.next()));
         }

         return getMinimalModality(filterOutOverridden(var14), var5, var1.getModality());
      }
   }

   private Collection<CallableMemberDescriptor> extractAndBindOverridesForMember(
      CallableMemberDescriptor var1, Collection<? extends CallableMemberDescriptor> var2, ClassDescriptor var3, OverridingStrategy var4
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(57);
      }

      if (var2 == null) {
         $$$reportNull$$$0(58);
      }

      if (var3 == null) {
         $$$reportNull$$$0(59);
      }

      if (var4 == null) {
         $$$reportNull$$$0(60);
      }

      ArrayList var8 = new ArrayList(var2.size());
      SmartSet var7 = SmartSet.create();

      for (CallableMemberDescriptor var11 : var2) {
         OverridingUtil.OverrideCompatibilityInfo.Result var9 = this.isOverridableBy(var11, var1, var3).getResult();
         boolean var6 = isVisibleForOverride(var1, var11);
         int var5 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result[var9.ordinal()];
         if (var5 != 1) {
            if (var5 == 2) {
               if (var6) {
                  var4.overrideConflict(var11, var1);
               }

               var8.add(var11);
            }
         } else {
            if (var6) {
               var7.add(var11);
            }

            var8.add(var11);
         }
      }

      var4.setOverriddenDescriptors(var1, var7);
      return var8;
   }

   public static <H> Collection<H> extractMembersOverridableInBothWays(
      H var0, Collection<H> var1, Function1<H, CallableDescriptor> var2, Function1<H, Unit> var3
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(97);
      }

      if (var1 == null) {
         $$$reportNull$$$0(98);
      }

      if (var2 == null) {
         $$$reportNull$$$0(99);
      }

      if (var3 == null) {
         $$$reportNull$$$0(100);
      }

      ArrayList var5 = new ArrayList();
      var5.add(var0);
      CallableDescriptor var4 = (CallableDescriptor)var2.invoke(var0);
      Iterator var6 = var1.iterator();

      while (var6.hasNext()) {
         Object var8 = var6.next();
         CallableDescriptor var7 = (CallableDescriptor)var2.invoke(var8);
         if (var0 == var8) {
            var6.remove();
         } else {
            OverridingUtil.OverrideCompatibilityInfo.Result var9 = getBothWaysOverridability(var4, var7);
            if (var9 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
               var5.add(var8);
               var6.remove();
            } else if (var9 == OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT) {
               var3.invoke(var8);
               var6.remove();
            }
         }
      }

      return var5;
   }

   private static Collection<CallableMemberDescriptor> extractMembersOverridableInBothWays(
      CallableMemberDescriptor var0, Queue<CallableMemberDescriptor> var1, OverridingStrategy var2
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(102);
      }

      if (var1 == null) {
         $$$reportNull$$$0(103);
      }

      if (var2 == null) {
         $$$reportNull$$$0(104);
      }

      return extractMembersOverridableInBothWays(var0, var1, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
         public CallableDescriptor invoke(CallableMemberDescriptor var1) {
            return var1;
         }
      }, new Function1<CallableMemberDescriptor, Unit>(var2, var0) {
         final CallableMemberDescriptor val$overrider;
         final OverridingStrategy val$strategy;

         {
            this.val$strategy = var1;
            this.val$overrider = var2;
         }

         public Unit invoke(CallableMemberDescriptor var1) {
            this.val$strategy.inheritanceConflict(this.val$overrider, var1);
            return Unit.INSTANCE;
         }
      });
   }

   public static <D extends CallableDescriptor> Set<D> filterOutOverridden(Set<D> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      boolean var1;
      if (!var0.isEmpty() && DescriptorUtilsKt.isTypeRefinementEnabled(DescriptorUtilsKt.getModule((DeclarationDescriptor)var0.iterator().next()))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return filterOverrides(var0, var1, null, new Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>>() {
         public Pair<CallableDescriptor, CallableDescriptor> invoke(D var1, D var2) {
            return new Pair<>(var1, var2);
         }
      });
   }

   public static <D> Set<D> filterOverrides(
      Set<D> var0, boolean var1, Function0<?> var2, Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> var3
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var0.size() <= 1) {
         if (var0 == null) {
            $$$reportNull$$$0(9);
         }

         return var0;
      } else {
         LinkedHashSet var4 = new LinkedHashSet();

         label45:
         for (Object var6 : var0) {
            if (var2 != null) {
               var2.invoke();
            }

            Iterator var9 = var4.iterator();

            while (var9.hasNext()) {
               Pair var8 = (Pair)var3.invoke(var6, var9.next());
               CallableDescriptor var7 = (CallableDescriptor)var8.component1();
               CallableDescriptor var10 = (CallableDescriptor)var8.component2();
               if (overrides(var7, var10, var1, true)) {
                  var9.remove();
               } else if (overrides(var10, var7, var1, true)) {
                  continue label45;
               }
            }

            var4.add(var6);
         }

         return var4;
      }
   }

   private static Collection<CallableMemberDescriptor> filterVisibleFakeOverrides(ClassDescriptor var0, Collection<CallableMemberDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(94);
      }

      if (var1 == null) {
         $$$reportNull$$$0(95);
      }

      List var2 = CollectionsKt.filter(var1, new Function1<CallableMemberDescriptor, Boolean>(var0) {
         final ClassDescriptor val$current;

         {
            this.val$current = var1;
         }

         public Boolean invoke(CallableMemberDescriptor var1) {
            boolean var2;
            if (!DescriptorVisibilities.isPrivate(var1.getVisibility()) && DescriptorVisibilities.isVisibleIgnoringReceiver(var1, this.val$current)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      });
      if (var2 == null) {
         $$$reportNull$$$0(96);
      }

      return var2;
   }

   public static DescriptorVisibility findMaxVisibility(Collection<? extends CallableMemberDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(107);
      }

      if (var0.isEmpty()) {
         return DescriptorVisibilities.DEFAULT_VISIBILITY;
      } else {
         Iterator var3 = var0.iterator();

         label51:
         while (true) {
            DescriptorVisibility var1 = null;

            while (var3.hasNext()) {
               DescriptorVisibility var2 = ((CallableMemberDescriptor)var3.next()).getVisibility();
               if (var1 != null) {
                  Integer var4 = DescriptorVisibilities.compare(var2, var1);
                  if (var4 == null) {
                     continue label51;
                  }

                  if (var4 <= 0) {
                     continue;
                  }
               }

               var1 = var2;
            }

            if (var1 == null) {
               return null;
            }

            Iterator var6 = var0.iterator();

            while (var6.hasNext()) {
               Integer var5 = DescriptorVisibilities.compare(var1, ((CallableMemberDescriptor)var6.next()).getVisibility());
               if (var5 == null || var5 < 0) {
                  return null;
               }
            }

            return var1;
         }
      }
   }

   public static OverridingUtil.OverrideCompatibilityInfo getBasicOverridabilityProblem(CallableDescriptor var0, CallableDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(38);
      }

      if (var1 == null) {
         $$$reportNull$$$0(39);
      }

      boolean var2 = var0 instanceof FunctionDescriptor;
      if (!var2 || var1 instanceof FunctionDescriptor) {
         boolean var3 = var0 instanceof PropertyDescriptor;
         if (!var3 || var1 instanceof PropertyDescriptor) {
            if (!var2 && !var3) {
               StringBuilder var5 = new StringBuilder();
               var5.append("This type of CallableDescriptor cannot be checked for overridability: ");
               var5.append(var0);
               throw new IllegalArgumentException(var5.toString());
            }

            if (!var0.getName().equals(var1.getName())) {
               return OverridingUtil.OverrideCompatibilityInfo.incompatible("Name mismatch");
            }

            OverridingUtil.OverrideCompatibilityInfo var4 = checkReceiverAndParameterCount(var0, var1);
            if (var4 != null) {
               return var4;
            }

            return null;
         }
      }

      return OverridingUtil.OverrideCompatibilityInfo.incompatible("Member kind mismatch");
   }

   public static OverridingUtil.OverrideCompatibilityInfo.Result getBothWaysOverridability(CallableDescriptor var0, CallableDescriptor var1) {
      OverridingUtil var3 = DEFAULT;
      OverridingUtil.OverrideCompatibilityInfo.Result var2 = var3.isOverridableBy(var1, var0, null).getResult();
      OverridingUtil.OverrideCompatibilityInfo.Result var4 = var3.isOverridableBy(var0, var1, null).getResult();
      OverridingUtil.OverrideCompatibilityInfo.Result var5;
      if (var2 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && var4 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var5 = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
      } else if (var2 != OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT && var4 != OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT) {
         var5 = OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE;
      } else {
         var5 = OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT;
      }

      return var5;
   }

   private static Modality getMinimalModality(Collection<CallableMemberDescriptor> var0, boolean var1, Modality var2) {
      if (var0 == null) {
         $$$reportNull$$$0(91);
      }

      if (var2 == null) {
         $$$reportNull$$$0(92);
      }

      Modality var3 = Modality.ABSTRACT;

      for (CallableMemberDescriptor var5 : var0) {
         Modality var6;
         if (var1 && var5.getModality() == Modality.ABSTRACT) {
            var6 = var2;
         } else {
            var6 = var5.getModality();
         }

         if (var6.compareTo(var3) < 0) {
            var3 = var6;
         }
      }

      if (var3 == null) {
         $$$reportNull$$$0(93);
      }

      return var3;
   }

   public static Set<CallableMemberDescriptor> getOverriddenDeclarations(CallableMemberDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      LinkedHashSet var1 = new LinkedHashSet();
      collectOverriddenDeclarations(var0, var1);
      return var1;
   }

   private static boolean isAccessorMoreSpecific(PropertyAccessorDescriptor var0, PropertyAccessorDescriptor var1) {
      return var0 != null && var1 != null ? isVisibilityMoreSpecific(var0, var1) : true;
   }

   public static boolean isMoreSpecific(CallableDescriptor var0, CallableDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(65);
      }

      if (var1 == null) {
         $$$reportNull$$$0(66);
      }

      KotlinType var8 = var0.getReturnType();
      KotlinType var6 = var1.getReturnType();
      boolean var2 = isVisibilityMoreSpecific(var0, var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Pair var4 = DEFAULT.createTypeChecker(var0.getTypeParameters(), var1.getTypeParameters());
         if (var0 instanceof FunctionDescriptor) {
            return isReturnTypeMoreSpecific(var0, var8, var1, var6, var4);
         } else if (!(var0 instanceof PropertyDescriptor)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Unexpected callable: ");
            var9.append(var0.getClass());
            throw new IllegalArgumentException(var9.toString());
         } else {
            PropertyDescriptor var7 = (PropertyDescriptor)var0;
            PropertyDescriptor var5 = (PropertyDescriptor)var1;
            if (!isAccessorMoreSpecific(var7.getSetter(), var5.getSetter())) {
               return false;
            } else if (var7.isVar() && var5.isVar()) {
               return ((NewKotlinTypeCheckerImpl)var4.getFirst()).equalTypes((ClassicTypeCheckerContext)var4.getSecond(), var8.unwrap(), var6.unwrap());
            } else if (!var7.isVar() && var5.isVar()) {
               return var3;
            } else {
               var2 = var3;
               if (isReturnTypeMoreSpecific(var0, var8, var1, var6, var4)) {
                  var2 = true;
               }

               return var2;
            }
         }
      }
   }

   private static boolean isMoreSpecificThenAllOf(CallableDescriptor var0, Collection<CallableDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(69);
      }

      if (var1 == null) {
         $$$reportNull$$$0(70);
      }

      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!isMoreSpecific(var0, (CallableDescriptor)var2.next())) {
            return false;
         }
      }

      return true;
   }

   private static boolean isReturnTypeMoreSpecific(
      CallableDescriptor var0, KotlinType var1, CallableDescriptor var2, KotlinType var3, Pair<NewKotlinTypeCheckerImpl, ClassicTypeCheckerContext> var4
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(71);
      }

      if (var1 == null) {
         $$$reportNull$$$0(72);
      }

      if (var2 == null) {
         $$$reportNull$$$0(73);
      }

      if (var3 == null) {
         $$$reportNull$$$0(74);
      }

      if (var4 == null) {
         $$$reportNull$$$0(75);
      }

      return ((NewKotlinTypeCheckerImpl)var4.getFirst()).isSubtypeOf((ClassicTypeCheckerContext)var4.getSecond(), var1.unwrap(), var3.unwrap());
   }

   private static boolean isVisibilityMoreSpecific(DeclarationDescriptorWithVisibility var0, DeclarationDescriptorWithVisibility var1) {
      if (var0 == null) {
         $$$reportNull$$$0(67);
      }

      if (var1 == null) {
         $$$reportNull$$$0(68);
      }

      Integer var3 = DescriptorVisibilities.compare(var0.getVisibility(), var1.getVisibility());
      boolean var2;
      if (var3 != null && var3 < 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static boolean isVisibleForOverride(MemberDescriptor var0, MemberDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(55);
      }

      if (var1 == null) {
         $$$reportNull$$$0(56);
      }

      boolean var2;
      if (!DescriptorVisibilities.isPrivate(var1.getVisibility()) && DescriptorVisibilities.isVisibleIgnoringReceiver(var1, var0)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static <D extends CallableDescriptor> boolean overrides(D var0, D var1, boolean var2, boolean var3) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      if (!var0.equals(var1) && DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(var0.getOriginal(), var1.getOriginal(), var2, var3)) {
         return true;
      } else {
         var1 = var1.getOriginal();

         for (var0 : DescriptorUtils.getAllOverriddenDescriptors(var0)) {
            if (DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(var1, var0, var2, var3)) {
               return true;
            }
         }

         return false;
      }
   }

   public static void resolveUnknownVisibilityForMember(CallableMemberDescriptor var0, Function1<CallableMemberDescriptor, Unit> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(105);
      }

      for (CallableMemberDescriptor var2 : var0.getOverriddenDescriptors()) {
         if (var2.getVisibility() == DescriptorVisibilities.INHERITED) {
            resolveUnknownVisibilityForMember(var2, var1);
         }
      }

      if (var0.getVisibility() == DescriptorVisibilities.INHERITED) {
         DescriptorVisibility var9 = computeVisibilityToInherit(var0);
         DescriptorVisibility var7;
         if (var9 == null) {
            if (var1 != null) {
               var1.invoke(var0);
            }

            var7 = DescriptorVisibilities.PUBLIC;
         } else {
            var7 = var9;
         }

         if (var0 instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl)var0).setVisibility(var7);

            for (PropertyAccessorDescriptor var8 : ((PropertyDescriptor)var0).getAccessors()) {
               Function1 var5;
               if (var9 == null) {
                  var5 = null;
               } else {
                  var5 = var1;
               }

               resolveUnknownVisibilityForMember(var8, var5);
            }
         } else if (var0 instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl)var0).setVisibility(var7);
         } else {
            PropertyAccessorDescriptorImpl var6 = (PropertyAccessorDescriptorImpl)var0;
            var6.setVisibility(var7);
            if (var7 != var6.getCorrespondingProperty().getVisibility()) {
               var6.setDefault(false);
            }
         }
      }
   }

   public static <H> H selectMostSpecificMember(Collection<H> var0, Function1<H, CallableDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(76);
      }

      if (var1 == null) {
         $$$reportNull$$$0(77);
      }

      if (var0.size() == 1) {
         Object var12 = CollectionsKt.first(var0);
         if (var12 == null) {
            $$$reportNull$$$0(78);
         }

         return (H)var12;
      } else {
         ArrayList var3 = new ArrayList(2);
         List var5 = CollectionsKt.map(var0, var1);
         Object var2 = CollectionsKt.first(var0);
         CallableDescriptor var4 = (CallableDescriptor)var1.invoke(var2);
         Iterator var6 = var0.iterator();
         Object var8 = var2;

         while (var6.hasNext()) {
            var2 = var6.next();
            CallableDescriptor var7 = (CallableDescriptor)var1.invoke(var2);
            if (isMoreSpecificThenAllOf(var7, var5)) {
               var3.add(var2);
            }

            if (isMoreSpecific(var7, var4) && !isMoreSpecific(var4, var7)) {
               var8 = var2;
            }
         }

         if (var3.isEmpty()) {
            if (var8 == null) {
               $$$reportNull$$$0(79);
            }

            return (H)var8;
         } else if (var3.size() == 1) {
            var8 = CollectionsKt.first(var3);
            if (var8 == null) {
               $$$reportNull$$$0(80);
            }

            return (H)var8;
         } else {
            var2 = null;
            Iterator var15 = var3.iterator();

            do {
               var8 = var2;
               if (!var15.hasNext()) {
                  break;
               }

               var8 = var15.next();
            } while (FlexibleTypesKt.isFlexible(((CallableDescriptor)var1.invoke(var8)).getReturnType()));

            if (var8 != null) {
               if (var8 == null) {
                  $$$reportNull$$$0(81);
               }

               return (H)var8;
            } else {
               var8 = CollectionsKt.first(var3);
               if (var8 == null) {
                  $$$reportNull$$$0(82);
               }

               return (H)var8;
            }
         }
      }
   }

   public void generateOverridesInFunctionGroup(
      Name var1,
      Collection<? extends CallableMemberDescriptor> var2,
      Collection<? extends CallableMemberDescriptor> var3,
      ClassDescriptor var4,
      OverridingStrategy var5
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(50);
      }

      if (var2 == null) {
         $$$reportNull$$$0(51);
      }

      if (var3 == null) {
         $$$reportNull$$$0(52);
      }

      if (var4 == null) {
         $$$reportNull$$$0(53);
      }

      if (var5 == null) {
         $$$reportNull$$$0(54);
      }

      LinkedHashSet var6 = new LinkedHashSet(var2);
      Iterator var7 = var3.iterator();

      while (var7.hasNext()) {
         var6.removeAll(this.extractAndBindOverridesForMember((CallableMemberDescriptor)var7.next(), var2, var4, var5));
      }

      createAndBindFakeOverrides(var4, var6, var5);
   }

   public OverridingUtil.OverrideCompatibilityInfo isOverridableBy(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      if (var2 == null) {
         $$$reportNull$$$0(18);
      }

      OverridingUtil.OverrideCompatibilityInfo var4 = this.isOverridableBy(var1, var2, var3, false);
      if (var4 == null) {
         $$$reportNull$$$0(19);
      }

      return var4;
   }

   public OverridingUtil.OverrideCompatibilityInfo isOverridableBy(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3, boolean var4) {
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      if (var2 == null) {
         $$$reportNull$$$0(21);
      }

      OverridingUtil.OverrideCompatibilityInfo var8 = this.isOverridableByWithoutExternalConditions(var1, var2, var4);
      boolean var5;
      if (var8.getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      for (ExternalOverridabilityCondition var9 : EXTERNAL_CONDITIONS) {
         if (var9.getContract() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY
            && (!var5 || var9.getContract() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
            ExternalOverridabilityCondition.Result var19 = var9.isOverridable(var1, var2, var3);
            int var6 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result[var19.ordinal()];
            if (var6 != 1) {
               if (var6 == 2) {
                  OverridingUtil.OverrideCompatibilityInfo var11 = OverridingUtil.OverrideCompatibilityInfo.conflict("External condition failed");
                  if (var11 == null) {
                     $$$reportNull$$$0(22);
                  }

                  return var11;
               }

               if (var6 == 3) {
                  OverridingUtil.OverrideCompatibilityInfo var10 = OverridingUtil.OverrideCompatibilityInfo.incompatible("External condition");
                  if (var10 == null) {
                     $$$reportNull$$$0(23);
                  }

                  return var10;
               }
            } else {
               var5 = 1;
            }
         }
      }

      if (!var5) {
         if (var8 == null) {
            $$$reportNull$$$0(24);
         }

         return var8;
      } else {
         for (ExternalOverridabilityCondition var17 : EXTERNAL_CONDITIONS) {
            if (var17.getContract() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
               ExternalOverridabilityCondition.Result var20 = var17.isOverridable(var1, var2, var3);
               var5 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result[var20.ordinal()];
               if (var5 == 1) {
                  StringBuilder var14 = new StringBuilder();
                  var14.append("Contract violation in ");
                  var14.append(var17.getClass().getName());
                  var14.append(" condition. It's not supposed to end with success");
                  throw new IllegalStateException(var14.toString());
               }

               if (var5 == 2) {
                  OverridingUtil.OverrideCompatibilityInfo var13 = OverridingUtil.OverrideCompatibilityInfo.conflict("External condition failed");
                  if (var13 == null) {
                     $$$reportNull$$$0(25);
                  }

                  return var13;
               }

               if (var5 == 3) {
                  OverridingUtil.OverrideCompatibilityInfo var12 = OverridingUtil.OverrideCompatibilityInfo.incompatible("External condition");
                  if (var12 == null) {
                     $$$reportNull$$$0(26);
                  }

                  return var12;
               }
            }
         }

         OverridingUtil.OverrideCompatibilityInfo var15 = OverridingUtil.OverrideCompatibilityInfo.success();
         if (var15 == null) {
            $$$reportNull$$$0(27);
         }

         return var15;
      }
   }

   public OverridingUtil.OverrideCompatibilityInfo isOverridableByWithoutExternalConditions(CallableDescriptor var1, CallableDescriptor var2, boolean var3) {
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      if (var2 == null) {
         $$$reportNull$$$0(29);
      }

      OverridingUtil.OverrideCompatibilityInfo var8 = getBasicOverridabilityProblem(var1, var2);
      if (var8 != null) {
         if (var8 == null) {
            $$$reportNull$$$0(30);
         }

         return var8;
      } else {
         List var9 = compiledValueParameters(var1);
         List var12 = compiledValueParameters(var2);
         List var10 = var1.getTypeParameters();
         List var11 = var2.getTypeParameters();
         int var7 = var10.size();
         int var6 = var11.size();
         boolean var5 = false;
         int var4 = 0;
         if (var7 != var6) {
            while (var4 < var9.size()) {
               if (!KotlinTypeChecker.DEFAULT.equalTypes((KotlinType)var9.get(var4), (KotlinType)var12.get(var4))) {
                  OverridingUtil.OverrideCompatibilityInfo var19 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Type parameter number mismatch");
                  if (var19 == null) {
                     $$$reportNull$$$0(31);
                  }

                  return var19;
               }

               var4++;
            }

            OverridingUtil.OverrideCompatibilityInfo var20 = OverridingUtil.OverrideCompatibilityInfo.conflict("Type parameter number mismatch");
            if (var20 == null) {
               $$$reportNull$$$0(32);
            }

            return var20;
         } else {
            Pair var25 = this.createTypeChecker(var10, var11);

            for (int var22 = 0; var22 < var10.size(); var22++) {
               if (!this.areTypeParametersEquivalent((TypeParameterDescriptor)var10.get(var22), (TypeParameterDescriptor)var11.get(var22), var25)) {
                  OverridingUtil.OverrideCompatibilityInfo var13 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Type parameter bounds mismatch");
                  if (var13 == null) {
                     $$$reportNull$$$0(33);
                  }

                  return var13;
               }
            }

            for (int var23 = 0; var23 < var9.size(); var23++) {
               if (!this.areTypesEquivalent((KotlinType)var9.get(var23), (KotlinType)var12.get(var23), var25)) {
                  OverridingUtil.OverrideCompatibilityInfo var14 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Value parameter type mismatch");
                  if (var14 == null) {
                     $$$reportNull$$$0(34);
                  }

                  return var14;
               }
            }

            if (var1 instanceof FunctionDescriptor
               && var2 instanceof FunctionDescriptor
               && ((FunctionDescriptor)var1).isSuspend() != ((FunctionDescriptor)var2).isSuspend()) {
               OverridingUtil.OverrideCompatibilityInfo var18 = OverridingUtil.OverrideCompatibilityInfo.conflict("Incompatible suspendability");
               if (var18 == null) {
                  $$$reportNull$$$0(35);
               }

               return var18;
            } else {
               if (var3) {
                  KotlinType var15 = var1.getReturnType();
                  KotlinType var21 = var2.getReturnType();
                  if (var15 != null && var21 != null) {
                     boolean var24 = var5;
                     if (KotlinTypeKt.isError(var21)) {
                        var24 = var5;
                        if (KotlinTypeKt.isError(var15)) {
                           var24 = true;
                        }
                     }

                     if (!var24
                        && !((NewKotlinTypeCheckerImpl)var25.getFirst())
                           .isSubtypeOf((ClassicTypeCheckerContext)var25.getSecond(), var21.unwrap(), var15.unwrap())) {
                        OverridingUtil.OverrideCompatibilityInfo var17 = OverridingUtil.OverrideCompatibilityInfo.conflict("Return type mismatch");
                        if (var17 == null) {
                           $$$reportNull$$$0(36);
                        }

                        return var17;
                     }
                  }
               }

               OverridingUtil.OverrideCompatibilityInfo var16 = OverridingUtil.OverrideCompatibilityInfo.success();
               if (var16 == null) {
                  $$$reportNull$$$0(37);
               }

               return var16;
            }
         }
      }
   }

   public static class OverrideCompatibilityInfo {
      private static final OverridingUtil.OverrideCompatibilityInfo SUCCESS = new OverridingUtil.OverrideCompatibilityInfo(
         OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE, "SUCCESS"
      );
      private final String debugMessage;
      private final OverridingUtil.OverrideCompatibilityInfo.Result overridable;

      public OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result var1, String var2) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }

         super();
         this.overridable = var1;
         this.debugMessage = var2;
      }

      public static OverridingUtil.OverrideCompatibilityInfo conflict(String var0) {
         if (var0 == null) {
            $$$reportNull$$$0(2);
         }

         return new OverridingUtil.OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT, var0);
      }

      public static OverridingUtil.OverrideCompatibilityInfo incompatible(String var0) {
         if (var0 == null) {
            $$$reportNull$$$0(1);
         }

         return new OverridingUtil.OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE, var0);
      }

      public static OverridingUtil.OverrideCompatibilityInfo success() {
         OverridingUtil.OverrideCompatibilityInfo var0 = SUCCESS;
         if (var0 == null) {
            $$$reportNull$$$0(0);
         }

         return var0;
      }

      public OverridingUtil.OverrideCompatibilityInfo.Result getResult() {
         OverridingUtil.OverrideCompatibilityInfo.Result var1 = this.overridable;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      public static enum Result {
         CONFLICT,
         INCOMPATIBLE,
         OVERRIDABLE;
         private static final OverridingUtil.OverrideCompatibilityInfo.Result[] $VALUES;

         // $VF: Failed to inline enum fields
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         static {
            OverridingUtil.OverrideCompatibilityInfo.Result var1 = new OverridingUtil.OverrideCompatibilityInfo.Result();
            OVERRIDABLE = var1;
            OverridingUtil.OverrideCompatibilityInfo.Result var2 = new OverridingUtil.OverrideCompatibilityInfo.Result();
            INCOMPATIBLE = var2;
            OverridingUtil.OverrideCompatibilityInfo.Result var0 = new OverridingUtil.OverrideCompatibilityInfo.Result();
            CONFLICT = var0;
            $VALUES = new OverridingUtil.OverrideCompatibilityInfo.Result[]{var1, var2, var0};
         }
      }
   }

   private class OverridingUtilTypeCheckerContext extends ClassicTypeCheckerContext {
      private final Map<TypeConstructor, TypeConstructor> matchingTypeConstructors;
      final OverridingUtil this$0;

      public OverridingUtilTypeCheckerContext(Map<TypeConstructor, TypeConstructor> var1, Map var2) {
         super(true, true, true, var1.kotlinTypeRefiner);
         this.this$0 = var1;
         this.matchingTypeConstructors = var2;
      }

      private boolean areEqualTypeConstructorsByAxioms(TypeConstructor var1, TypeConstructor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         boolean var3 = this.this$0.equalityAxioms.equals(var1, var2);
         boolean var4 = true;
         if (var3) {
            return true;
         } else {
            Map var5 = this.matchingTypeConstructors;
            if (var5 == null) {
               return false;
            } else {
               TypeConstructor var8 = (TypeConstructor)var5.get(var1);
               TypeConstructor var6 = this.matchingTypeConstructors.get(var2);
               if (var8 != null && var8.equals(var2)) {
                  return var4;
               } else {
                  if (var6 != null && var6.equals(var1)) {
                     var3 = var4;
                  } else {
                     var3 = false;
                  }

                  return var3;
               }
            }
         }
      }

      @Override
      public boolean areEqualTypeConstructors(TypeConstructor var1, TypeConstructor var2) {
         boolean var3 = false;
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (super.areEqualTypeConstructors(var1, var2) || this.areEqualTypeConstructorsByAxioms(var1, var2)) {
            var3 = true;
         }

         return var3;
      }
   }
}
