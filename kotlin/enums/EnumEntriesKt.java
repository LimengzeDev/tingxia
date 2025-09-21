package kotlin.enums

import kotlin.jvm.functions.Function0

internal fun <E : Enum<E>> enumEntries(entriesProvider: () -> Array<E>): EnumEntries<E> {
   return new EnumEntriesList(var0);
}

internal fun <E : Enum<E>> enumEntries(entries: Array<E>): EnumEntries<E> {
   var var1: EnumEntriesList = new EnumEntriesList((new Function0<E[]>(var0) {
      final E[] $entries;

      {
         super(0);
         this.$entries = (E[])var1;
      }

      public final E[] invoke() {
         return this.$entries;
      }
   }) as Function0);
   var1.size();
   return var1;
}

