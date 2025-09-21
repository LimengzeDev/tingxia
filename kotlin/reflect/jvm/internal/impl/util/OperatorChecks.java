package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class OperatorChecks extends AbstractModifierChecks {
   public static final OperatorChecks INSTANCE = new OperatorChecks();
   private static final List<Checks> checks;

   static {
      Checks var0 = new Checks(
         OperatorNameConventions.GET, new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, new ValueParameterCountCheck.AtLeast(1)}, null, 4, null
      );
      Name var4 = OperatorNameConventions.SET;
      Check var1 = MemberKindCheck.MemberOrExtension.INSTANCE;
      Check var3 = new ValueParameterCountCheck.AtLeast(2);
      Function1 var2 = <unrepresentable>.INSTANCE;
      Checks var19 = new Checks(var4, new Check[]{var1, var3}, var2);
      Checks var8 = new Checks(
         OperatorNameConventions.GET_VALUE,
         new Check[]{
            MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(2), IsKPropertyCheck.INSTANCE
         },
         null,
         4,
         null
      );
      Checks var20 = new Checks(
         OperatorNameConventions.SET_VALUE,
         new Check[]{
            MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.AtLeast(3), IsKPropertyCheck.INSTANCE
         },
         null,
         4,
         null
      );
      Checks var6 = new Checks(
         OperatorNameConventions.PROVIDE_DELEGATE,
         new Check[]{
            MemberKindCheck.MemberOrExtension.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE, new ValueParameterCountCheck.Equals(2), IsKPropertyCheck.INSTANCE
         },
         null,
         4,
         null
      );
      Checks var18 = new Checks(OperatorNameConventions.INVOKE, new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE}, null, 4, null);
      Checks var10 = new Checks(
         OperatorNameConventions.CONTAINS,
         new Check[]{
            MemberKindCheck.MemberOrExtension.INSTANCE,
            ValueParameterCountCheck.SingleValueParameter.INSTANCE,
            NoDefaultAndVarargsCheck.INSTANCE,
            ReturnsCheck.ReturnsBoolean.INSTANCE
         },
         null,
         4,
         null
      );
      Checks var21 = new Checks(
         OperatorNameConventions.ITERATOR,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE},
         null,
         4,
         null
      );
      Checks var5 = new Checks(
         OperatorNameConventions.NEXT,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE},
         null,
         4,
         null
      );
      Checks var9 = new Checks(
         OperatorNameConventions.HAS_NEXT,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE, ReturnsCheck.ReturnsBoolean.INSTANCE},
         null,
         4,
         null
      );
      Checks var7 = new Checks(
         OperatorNameConventions.RANGE_TO,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE},
         null,
         4,
         null
      );
      Name var11 = OperatorNameConventions.EQUALS;
      Check var12 = MemberKindCheck.Member.INSTANCE;
      Function1 var13 = <unrepresentable>.INSTANCE;
      Checks var24 = new Checks(var11, new Check[]{var12}, var13);
      Checks var22 = new Checks(
         OperatorNameConventions.COMPARE_TO,
         new Check[]{
            MemberKindCheck.MemberOrExtension.INSTANCE,
            ReturnsCheck.ReturnsInt.INSTANCE,
            ValueParameterCountCheck.SingleValueParameter.INSTANCE,
            NoDefaultAndVarargsCheck.INSTANCE
         },
         null,
         4,
         null
      );
      Checks var16 = new Checks(
         OperatorNameConventions.BINARY_OPERATION_NAMES,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.SingleValueParameter.INSTANCE, NoDefaultAndVarargsCheck.INSTANCE},
         null,
         4,
         null
      );
      Checks var15 = new Checks(
         OperatorNameConventions.SIMPLE_UNARY_OPERATION_NAMES,
         new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE},
         null,
         4,
         null
      );
      Collection var17 = CollectionsKt.listOf(new Name[]{OperatorNameConventions.INC, OperatorNameConventions.DEC});
      var12 = MemberKindCheck.MemberOrExtension.INSTANCE;
      Function1 var14 = <unrepresentable>.INSTANCE;
      checks = CollectionsKt.listOf(
         new Checks[]{
            var0,
            var19,
            var8,
            var20,
            var6,
            var18,
            var10,
            var21,
            var5,
            var9,
            var7,
            var24,
            var22,
            var16,
            var15,
            new Checks(var17, new Check[]{var12}, var14),
            new Checks(
               OperatorNameConventions.ASSIGNMENT_OPERATIONS,
               new Check[]{
                  MemberKindCheck.MemberOrExtension.INSTANCE,
                  ReturnsCheck.ReturnsUnit.INSTANCE,
                  ValueParameterCountCheck.SingleValueParameter.INSTANCE,
                  NoDefaultAndVarargsCheck.INSTANCE
               },
               null,
               4,
               null
            ),
            new Checks(
               OperatorNameConventions.COMPONENT_REGEX,
               new Check[]{MemberKindCheck.MemberOrExtension.INSTANCE, ValueParameterCountCheck.NoValueParameters.INSTANCE},
               null,
               4,
               null
            )
         }
      );
   }

   private OperatorChecks() {
   }

   @Override
   public List<Checks> getChecks$descriptors() {
      return checks;
   }
}
