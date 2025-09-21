package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ResolutionScope {
   ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2);

   Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   Collection<? extends FunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2);

   void recordLookup(Name var1, LookupLocation var2);

   public static final class DefaultImpls {
      public static void recordLookup(ResolutionScope var0, Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         var0.getContributedFunctions(var1, var2);
      }
   }
}
