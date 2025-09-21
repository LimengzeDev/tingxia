package kotlin.text

import java.util.ArrayList
import kotlin.jvm.functions.Function1

// $VF: Class flags could not be determined
internal class StringsKt__IndentKt : StringsKt__AppendableKt {
   open fun StringsKt__IndentKt() {
   }

   @JvmStatic
   private fun getIndentFunction(indent: String): (String) -> String {
      var var1: Boolean;
      if (var0.length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      var var2: Function1;
      if (var1) {
         var2 = <unrepresentable>.INSTANCE;
      } else {
         var2 = (new Function1<java.lang.String, java.lang.String>(var0) {
            final java.lang.String $indent;

            {
               super(1);
               this.$indent = var1;
            }

            public final java.lang.String invoke(java.lang.String var1) {
               var var2: StringBuilder = new StringBuilder();
               var2.append(this.$indent);
               var2.append(var1);
               return var2.toString();
            }
         }) as Function1;
      }

      return var2;
   }

   @JvmStatic
   private fun String.indentWidth(): Int {
      var var3: java.lang.CharSequence = var0;
      var var2: Int = var0.length();
      var var1: Int = 0;

      while (true) {
         if (var1 >= var2) {
            var1 = -1;
            break;
         }

         if (CharsKt.isWhitespace(var3.charAt(var1)) xor true) {
            break;
         }

         var1++;
      }

      var2 = var1;
      if (var1 == -1) {
         var2 = var0.length();
      }

      return var2;
   }

   @JvmStatic
   public fun String.prependIndent(indent: String): String {
      return SequencesKt.joinToString$default(SequencesKt.map(StringsKt.lineSequence(var0), (new Function1<java.lang.String, java.lang.String>(var1) {
         final java.lang.String $indent;

         {
            super(1);
            this.$indent = var1;
         }

         public final java.lang.String invoke(java.lang.String var1) {
            var var2: java.lang.String;
            if (StringsKt.isBlank(var1)) {
               var2 = var1;
               if (var1.length() < this.$indent.length()) {
                  var2 = this.$indent;
               }
            } else {
               var var3: StringBuilder = new StringBuilder();
               var3.append(this.$indent);
               var3.append(var1);
               var2 = var3.toString();
            }

            return var2;
         }
      }) as Function1), "\n", null, null, 0, null, null, 62, null);
   }

   @JvmStatic
   private inline fun List<String>.reindent(resultSizeEstimate: Int, indentAddFunction: (String) -> String, indentCutFunction: (String) -> String?): String {
      var var5: Int = CollectionsKt.getLastIndex(var0);
      var var10: java.lang.Iterable = var0;
      var var7: java.util.Collection = new ArrayList();
      var var8: java.util.Iterator = var10.iterator();

      for (int var4 = 0; var8.hasNext(); var4++) {
         var var11: Any = var8.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var var6: java.lang.String = var11 as java.lang.String;
         if ((var4 == 0 || var4 == var5) && StringsKt.isBlank(var11 as java.lang.String)) {
            var11 = null;
         } else {
            var var9: java.lang.String = var3.invoke(var6) as java.lang.String;
            var11 = var6;
            if (var9 != null) {
               var11 = var2.invoke(var9) as java.lang.String;
               if (var11 == null) {
                  var11 = var6;
               }
            }
         }

         if (var11 != null) {
            var7.add(var11);
         }
      }

      var var13: java.lang.String = (CollectionsKt.joinTo$default(var7 as java.util.List, new StringBuilder(var1), "\n", null, null, 0, null, null, 124, null) as StringBuilder)
         .toString();
      return var13;
   }

   @JvmStatic
   public fun String.replaceIndent(newIndent: String): String {
      var var10: java.util.List = StringsKt.lines(var0);
      var var8: java.lang.Iterable = var10;
      var var12: java.util.Collection = new ArrayList();

      for (Object var11 : var8) {
         if (StringsKt.isBlank(var11 as java.lang.String) xor true) {
            var12.add(var11);
         }
      }

      var var18: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var12 as java.util.List, 10));
      var var23: java.util.Iterator = (var12 as java.util.List).iterator();

      while (var23.hasNext()) {
         var18.add(indentWidth$StringsKt__IndentKt(var23.next() as java.lang.String));
      }

      var var19: Int = CollectionsKt.minOrNull(var18);
      var var3: Int = 0;
      var var2: Int;
      if (var19 != null) {
         var2 = var19;
      } else {
         var2 = 0;
      }

      var var4: Int = var0.length();
      var var6: Int = var1.length();
      var var7: Int = var10.size();
      var var20: Function1 = getIndentFunction$StringsKt__IndentKt(var1);
      var var5: Int = CollectionsKt.getLastIndex(var10);
      var var21: java.util.Collection = new ArrayList();

      for (Object var13 : var8) {
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var1 = var13 as java.lang.String;
         if ((var3 == 0 || var3 == var5) && StringsKt.isBlank(var13 as java.lang.String)) {
            var0 = null;
         } else {
            var var24: java.lang.String = StringsKt.drop(var1, var2);
            var0 = var1;
            if (var24 != null) {
               var0 = var20.invoke(var24) as java.lang.String;
               if (var0 == null) {
                  var0 = var1;
               }
            }
         }

         if (var0 != null) {
            var21.add(var0);
         }

         var3++;
      }

      var0 = (CollectionsKt.joinTo$default(var21 as java.util.List, new StringBuilder(var4 + var6 * var7), "\n", null, null, 0, null, null, 124, null) as StringBuilder)
         .toString();
      return var0;
   }

   @JvmStatic
   public fun String.replaceIndentByMargin(newIndent: String, marginPrefix: String): String {
      if (!(StringsKt.isBlank(var2) xor true)) {
         throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
      } else {
         var var10: java.util.List = StringsKt.lines(var0);
         var var7: Int = var0.length();
         var var8: Int = var1.length();
         var var5: Int = var10.size();
         var var11: Function1 = getIndentFunction$StringsKt__IndentKt(var1);
         var var6: Int = CollectionsKt.getLastIndex(var10);
         var var14: java.lang.Iterable = var10;
         var var12: java.util.Collection = new ArrayList();
         var var13: java.util.Iterator = var14.iterator();

         for (int var4 = 0; var13.hasNext(); var4++) {
            var var15: Any = var13.next();
            if (var4 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            var var21: java.lang.String = var15 as java.lang.String;
            var1 = null;
            if ((var4 == 0 || var4 == var6) && StringsKt.isBlank(var21)) {
               var15 = null;
            } else {
               var15 = var21;
               var var9: Int = var21.length();
               var var3: Int = 0;

               while (true) {
                  if (var3 >= var9) {
                     var3 = -1;
                     break;
                  }

                  if (CharsKt.isWhitespace(var15.charAt(var3)) xor true) {
                     break;
                  }

                  var3++;
               }

               if (var3 != -1 && StringsKt.startsWith$default(var21, var2, var3, false, 4, null)) {
                  var9 = var2.length();
                  var1 = var21.substring(var3 + var9);
               }

               var15 = var21;
               if (var1 != null) {
                  var15 = var11.invoke(var1) as java.lang.String;
                  if (var15 == null) {
                     var15 = var21;
                  }
               }
            }

            if (var15 != null) {
               var12.add(var15);
            }
         }

         var0 = (CollectionsKt.joinTo$default(var12 as java.util.List, new StringBuilder(var7 + var8 * var5), "\n", null, null, 0, null, null, 124, null) as StringBuilder)
            .toString();
         return var0;
      }
   }

   @JvmStatic
   public fun String.trimIndent(): String {
      return StringsKt.replaceIndent(var0, "");
   }

   @JvmStatic
   public fun String.trimMargin(marginPrefix: String): String {
      return StringsKt.replaceIndentByMargin(var0, "", var1);
   }
}
