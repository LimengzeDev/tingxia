package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class NameResolverImpl implements NameResolver {
   private final ProtoBuf.QualifiedNameTable qualifiedNames;
   private final ProtoBuf.StringTable strings;

   public NameResolverImpl(ProtoBuf.StringTable var1, ProtoBuf.QualifiedNameTable var2) {
      Intrinsics.checkNotNullParameter(var1, "strings");
      Intrinsics.checkNotNullParameter(var2, "qualifiedNames");
      super();
      this.strings = var1;
      this.qualifiedNames = var2;
   }

   private final Triple<List<String>, List<String>, Boolean> traverseIds(int var1) {
      LinkedList var5 = new LinkedList();
      LinkedList var3 = new LinkedList();
      boolean var2 = false;

      while (var1 != -1) {
         ProtoBuf.QualifiedNameTable.QualifiedName var6 = this.qualifiedNames.getQualifiedName(var1);
         String var7 = this.strings.getString(var6.getShortName());
         ProtoBuf.QualifiedNameTable.QualifiedName.Kind var4 = var6.getKind();
         Intrinsics.checkNotNull(var4);
         var1 = NameResolverImpl.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  var3.addFirst(var7);
                  var2 = true;
               }
            } else {
               var5.addFirst(var7);
            }
         } else {
            var3.addFirst(var7);
         }

         var1 = var6.getParentQualifiedName();
      }

      return new Triple<>(var5, var3, var2);
   }

   @Override
   public String getQualifiedClassName(int var1) {
      Triple var2 = this.traverseIds(var1);
      List var3 = (List)var2.component1();
      String var5 = CollectionsKt.joinToString$default((List)var2.component2(), ".", null, null, 0, null, null, 62, null);
      if (!var3.isEmpty()) {
         StringBuilder var4 = new StringBuilder();
         var4.append(CollectionsKt.joinToString$default(var3, "/", null, null, 0, null, null, 62, null));
         var4.append('/');
         var4.append(var5);
         var5 = var4.toString();
      }

      return var5;
   }

   @Override
   public String getString(int var1) {
      String var2 = this.strings.getString(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "strings.getString(index)");
      return var2;
   }

   @Override
   public boolean isLocalClassName(int var1) {
      return this.traverseIds(var1).getThird();
   }
}
