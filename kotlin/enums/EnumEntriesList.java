package kotlin.enums

import java.io.Serializable

private class EnumEntriesList<T extends java.lang.Enum<T>>(entriesProvider: () -> Array<Any>) : AbstractList<T>, EnumEntries<T>, Serializable {
   @Volatile
   private T[] _entries;

   private final var _entries: Array<Any>?
   private final val entries: Array<Any>
      private final get() {
         if (this._entries != null) {
            return this._entries;
         } else {
            var var2: Array<java.lang.Enum> = this.entriesProvider.invoke() as java.lang.Enum[];
            this._entries = (T[])var2;
            return (T[])var2;
         }
      }

   private final val entriesProvider: () -> Array<Any>
   public open val size: Int
      public open get() {
         return this.getEntries().length;
      }


   init {
      this.entriesProvider = var1;
   }

   private fun writeReplace(): Any {
      return new EnumEntriesSerializationProxy<>(this.getEntries());
   }

   public open operator fun contains(element: Any): Boolean {
      var var2: Boolean;
      if (ArraysKt.getOrNull(this.getEntries(), var1.ordinal()) as java.lang.Enum === var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public open operator fun get(index: Int): Any {
      var var2: Array<java.lang.Enum> = this.getEntries();
      AbstractList.Companion.checkElementIndex$kotlin_stdlib(var1, var2.length);
      return (T)var2[var1];
   }

   public open fun indexOf(element: Any): Int {
      var var2: Int = var1.ordinal();
      if (ArraysKt.getOrNull(this.getEntries(), var2) as java.lang.Enum != var1) {
         var2 = -1;
      }

      return var2;
   }

   public open fun lastIndexOf(element: Any): Int {
      return this.indexOf(var1);
   }
}
