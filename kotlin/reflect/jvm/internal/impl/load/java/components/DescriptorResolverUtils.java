package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

public final class DescriptorResolverUtils {
   public static ValueParameterDescriptor getAnnotationParameterByName(Name var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(19);
      }

      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      Collection var3 = var1.getConstructors();
      if (var3.size() != 1) {
         return null;
      } else {
         for (ValueParameterDescriptor var2 : ((ClassConstructorDescriptor)var3.iterator().next()).getValueParameters()) {
            if (var2.getName().equals(var0)) {
               return var2;
            }
         }

         return null;
      }
   }

   private static <D extends CallableMemberDescriptor> Collection<D> resolveOverrides(
      Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5, boolean var6
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      if (var3 == null) {
         $$$reportNull$$$0(15);
      }

      if (var4 == null) {
         $$$reportNull$$$0(16);
      }

      if (var5 == null) {
         $$$reportNull$$$0(17);
      }

      LinkedHashSet var7 = new LinkedHashSet();
      var5.generateOverridesInFunctionGroup(var0, var1, var2, var3, new NonReportingOverrideStrategy(var4, var7, var6) {
         final ErrorReporter val$errorReporter;
         final boolean val$isStaticContext;
         final Set val$result;

         {
            this.val$errorReporter = var1;
            this.val$result = var2;
            this.val$isStaticContext = var3;
         }

         @Override
         public void addFakeOverride(CallableMemberDescriptor var1) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            OverridingUtil.resolveUnknownVisibilityForMember(var1, new Function1<CallableMemberDescriptor, Unit>(this) {
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
               }

               public Unit invoke(CallableMemberDescriptor var1) {
                  if (var1 == null) {
                     $$$reportNull$$$0(0);
                  }

                  this.this$0.val$errorReporter.reportCannotInferVisibility(var1);
                  return Unit.INSTANCE;
               }
            });
            this.val$result.add(var1);
         }

         @Override
         public void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
            if (var1 == null) {
               $$$reportNull$$$0(1);
            }

            if (var2 == null) {
               $$$reportNull$$$0(2);
            }
         }

         @Override
         public void setOverriddenDescriptors(CallableMemberDescriptor var1, Collection<? extends CallableMemberDescriptor> var2) {
            if (var1 == null) {
               $$$reportNull$$$0(3);
            }

            if (var2 == null) {
               $$$reportNull$$$0(4);
            }

            if (!this.val$isStaticContext || var1.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
               super.setOverriddenDescriptors(var1, var2);
            }
         }
      });
      return var7;
   }

   public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForNonStaticMembers(
      Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      if (var4 == null) {
         $$$reportNull$$$0(4);
      }

      if (var5 == null) {
         $$$reportNull$$$0(5);
      }

      return resolveOverrides(var0, var1, var2, var3, var4, var5, false);
   }

   public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForStaticMembers(
      Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var2 == null) {
         $$$reportNull$$$0(8);
      }

      if (var3 == null) {
         $$$reportNull$$$0(9);
      }

      if (var4 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      return resolveOverrides(var0, var1, var2, var3, var4, var5, true);
   }
}
