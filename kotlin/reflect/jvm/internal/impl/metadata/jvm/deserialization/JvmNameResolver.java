package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.StringsKt;

public final class JvmNameResolver implements NameResolver {
   public static final JvmNameResolver.Companion Companion = new JvmNameResolver.Companion(null);
   private static final List<String> PREDEFINED_STRINGS;
   private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
   private static final String kotlin;
   private final Set<Integer> localNameIndices;
   private final List<JvmProtoBuf.StringTableTypes.Record> records;
   private final String[] strings;
   private final JvmProtoBuf.StringTableTypes types;

   static {
      String var0 = CollectionsKt.joinToString$default(
         CollectionsKt.listOf(new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, 0, null, null, 62, null
      );
      kotlin = var0;
      List var3 = CollectionsKt.listOf(
         new String[]{
            Intrinsics.stringPlus(var0, "/Any"),
            Intrinsics.stringPlus(var0, "/Nothing"),
            Intrinsics.stringPlus(var0, "/Unit"),
            Intrinsics.stringPlus(var0, "/Throwable"),
            Intrinsics.stringPlus(var0, "/Number"),
            Intrinsics.stringPlus(var0, "/Byte"),
            Intrinsics.stringPlus(var0, "/Double"),
            Intrinsics.stringPlus(var0, "/Float"),
            Intrinsics.stringPlus(var0, "/Int"),
            Intrinsics.stringPlus(var0, "/Long"),
            Intrinsics.stringPlus(var0, "/Short"),
            Intrinsics.stringPlus(var0, "/Boolean"),
            Intrinsics.stringPlus(var0, "/Char"),
            Intrinsics.stringPlus(var0, "/CharSequence"),
            Intrinsics.stringPlus(var0, "/String"),
            Intrinsics.stringPlus(var0, "/Comparable"),
            Intrinsics.stringPlus(var0, "/Enum"),
            Intrinsics.stringPlus(var0, "/Array"),
            Intrinsics.stringPlus(var0, "/ByteArray"),
            Intrinsics.stringPlus(var0, "/DoubleArray"),
            Intrinsics.stringPlus(var0, "/FloatArray"),
            Intrinsics.stringPlus(var0, "/IntArray"),
            Intrinsics.stringPlus(var0, "/LongArray"),
            Intrinsics.stringPlus(var0, "/ShortArray"),
            Intrinsics.stringPlus(var0, "/BooleanArray"),
            Intrinsics.stringPlus(var0, "/CharArray"),
            Intrinsics.stringPlus(var0, "/Cloneable"),
            Intrinsics.stringPlus(var0, "/Annotation"),
            Intrinsics.stringPlus(var0, "/collections/Iterable"),
            Intrinsics.stringPlus(var0, "/collections/MutableIterable"),
            Intrinsics.stringPlus(var0, "/collections/Collection"),
            Intrinsics.stringPlus(var0, "/collections/MutableCollection"),
            Intrinsics.stringPlus(var0, "/collections/List"),
            Intrinsics.stringPlus(var0, "/collections/MutableList"),
            Intrinsics.stringPlus(var0, "/collections/Set"),
            Intrinsics.stringPlus(var0, "/collections/MutableSet"),
            Intrinsics.stringPlus(var0, "/collections/Map"),
            Intrinsics.stringPlus(var0, "/collections/MutableMap"),
            Intrinsics.stringPlus(var0, "/collections/Map.Entry"),
            Intrinsics.stringPlus(var0, "/collections/MutableMap.MutableEntry"),
            Intrinsics.stringPlus(var0, "/collections/Iterator"),
            Intrinsics.stringPlus(var0, "/collections/MutableIterator"),
            Intrinsics.stringPlus(var0, "/collections/ListIterator"),
            Intrinsics.stringPlus(var0, "/collections/MutableListIterator")
         }
      );
      PREDEFINED_STRINGS = var3;
      Iterable var1 = CollectionsKt.withIndex(var3);
      Map var4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var1, 10)), 16));

      for (IndexedValue var5 : var1) {
         var4.put((String)var5.getValue(), var5.getIndex());
      }

      PREDEFINED_STRINGS_MAP = var4;
   }

   public JvmNameResolver(JvmProtoBuf.StringTableTypes var1, String[] var2) {
      Intrinsics.checkNotNullParameter(var1, "types");
      Intrinsics.checkNotNullParameter(var2, "strings");
      super();
      this.types = var1;
      this.strings = var2;
      List var6 = var1.getLocalNameList();
      Set var7;
      if (var6.isEmpty()) {
         var7 = SetsKt.emptySet();
      } else {
         Intrinsics.checkNotNullExpressionValue(var6, "");
         var7 = CollectionsKt.toSet(var6);
      }

      this.localNameIndices = var7;
      ArrayList var8 = new ArrayList();
      List var9 = this.getTypes().getRecordList();
      var8.ensureCapacity(var9.size());

      for (JvmProtoBuf.StringTableTypes.Record var10 : var9) {
         int var4 = var10.getRange();

         for (int var3 = 0; var3 < var4; var3++) {
            var8.add(var10);
         }
      }

      var8.trimToSize();
      Unit var11 = Unit.INSTANCE;
      this.records = var8;
   }

   @Override
   public String getQualifiedClassName(int var1) {
      return this.getString(var1);
   }

   @Override
   public String getString(int var1) {
      JvmProtoBuf.StringTableTypes.Record var6 = this.records.get(var1);
      String var4;
      if (var6.hasString()) {
         var4 = var6.getString();
      } else {
         label53: {
            if (var6.hasPredefinedIndex()) {
               List var12 = PREDEFINED_STRINGS;
               int var2 = var12.size();
               int var3 = var6.getPredefinedIndex();
               boolean var11;
               if (var3 >= 0 && var3 <= var2 - 1) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               if (var11) {
                  var4 = (String)var12.get(var6.getPredefinedIndex());
                  break label53;
               }
            }

            var4 = this.strings[var1];
         }
      }

      String var5 = var4;
      if (var6.getSubstringIndexCount() >= 2) {
         List var15 = var6.getSubstringIndexList();
         Intrinsics.checkNotNullExpressionValue(var15, "substringIndexList");
         Integer var7 = (Integer)var15.get(0);
         Integer var8 = (Integer)var15.get(1);
         Intrinsics.checkNotNullExpressionValue(var7, "begin");
         var5 = var4;
         if (var7 >= 0) {
            var1 = var7;
            Intrinsics.checkNotNullExpressionValue(var8, "end");
            var5 = var4;
            if (var1 <= var8) {
               var5 = var4;
               if (var8 <= var4.length()) {
                  Intrinsics.checkNotNullExpressionValue(var4, "string");
                  var5 = var4.substring(var7, var8);
                  Intrinsics.checkNotNullExpressionValue(var5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
               }
            }
         }
      }

      var4 = var5;
      if (var6.getReplaceCharCount() >= 2) {
         List var19 = var6.getReplaceCharList();
         Intrinsics.checkNotNullExpressionValue(var19, "replaceCharList");
         Integer var14 = (Integer)var19.get(0);
         Integer var20 = (Integer)var19.get(1);
         Intrinsics.checkNotNullExpressionValue(var5, "string");
         var4 = StringsKt.replace$default(var5, (char)var14.intValue(), (char)var20.intValue(), false, 4, null);
      }

      JvmProtoBuf.StringTableTypes.Record.Operation var18 = var6.getOperation();
      JvmProtoBuf.StringTableTypes.Record.Operation var16 = var18;
      if (var18 == null) {
         var16 = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
      }

      var1 = JvmNameResolver.WhenMappings.$EnumSwitchMapping$0[var16.ordinal()];
      if (var1 != 2) {
         if (var1 == 3) {
            var5 = var4;
            if (var4.length() >= 2) {
               Intrinsics.checkNotNullExpressionValue(var4, "string");
               var5 = var4.substring(1, var4.length() - 1);
               Intrinsics.checkNotNullExpressionValue(var5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }

            Intrinsics.checkNotNullExpressionValue(var5, "string");
            var4 = StringsKt.replace$default(var5, '$', '.', false, 4, null);
         }
      } else {
         Intrinsics.checkNotNullExpressionValue(var4, "string");
         var4 = StringsKt.replace$default(var4, '$', '.', false, 4, null);
      }

      Intrinsics.checkNotNullExpressionValue(var4, "string");
      return var4;
   }

   public final JvmProtoBuf.StringTableTypes getTypes() {
      return this.types;
   }

   @Override
   public boolean isLocalClassName(int var1) {
      return this.localNameIndices.contains(var1);
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
