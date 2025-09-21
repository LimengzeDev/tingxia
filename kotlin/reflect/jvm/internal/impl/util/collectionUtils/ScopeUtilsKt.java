package kotlin.reflect.jvm.internal.impl.util.collectionUtils;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class ScopeUtilsKt {
   public static final <T> Collection<T> concat(Collection<? extends T> var0, Collection<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "collection");
      if (var1.isEmpty()) {
         return var0;
      } else if (var0 == null) {
         return var1;
      } else if (var0 instanceof LinkedHashSet) {
         ((LinkedHashSet)var0).addAll(var1);
         return var0;
      } else {
         LinkedHashSet var2 = new LinkedHashSet(var0);
         var2.addAll(var1);
         return var2;
      }
   }

   public static final SmartList<MemberScope> listOfNonEmptyScopes(Iterable<? extends MemberScope> var0) {
      Intrinsics.checkNotNullParameter(var0, "scopes");
      Collection var2 = new SmartList();

      for (Object var3 : var0) {
         MemberScope var5 = (MemberScope)var3;
         boolean var1;
         if (var5 != null && var5 != MemberScope.Empty.INSTANCE) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2.add(var3);
         }
      }

      return (SmartList<MemberScope>)var2;
   }
}
