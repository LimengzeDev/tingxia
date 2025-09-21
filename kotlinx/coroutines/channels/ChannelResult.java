package kotlinx.coroutines.channels

@JvmInline
inline class ChannelResult<T> {
   @JvmStatic
   public ChannelResult.Companion Companion = new ChannelResult.Companion(null);
   @JvmStatic
   private ChannelResult.Failed failed = new ChannelResult.Failed();

   internal final val holder: Any?
   public final val isClosed: Boolean
      public final get() {
         return var0 is ChannelResult.Closed;
      }

   public final val isFailure: Boolean
      public final get() {
         return var0 is ChannelResult.Failed;
      }

   public final val isSuccess: Boolean
      public final get() {
         return var0 is ChannelResult.Failed xor true;
      }


   @JvmStatic
   fun <T> `constructor-impl`(var0: Any): Any {
      return var0;
   }

   @JvmStatic
   public open operator fun equals(other: Any?): Boolean {
      if (var1 !is ChannelResult) {
         return false;
      } else {
         return var0 == (var1 as ChannelResult).unbox-impl();
      }
   }

   @JvmStatic
   fun `equals-impl0`(var0: Any, var1: Any): Boolean {
      return var0 == var1;
   }

   @JvmStatic
   public fun exceptionOrNull(): Throwable? {
      var var1: Boolean = var0 is ChannelResult.Closed;
      var var2: java.lang.Throwable = null;
      if (var1) {
         var0 = var0;
      } else {
         var0 = null;
      }

      if (var0 != null) {
         var2 = var0.cause;
      }

      return var2;
   }

   @JvmStatic
   public fun getOrNull(): Any? {
      if (var0 is ChannelResult.Failed) {
         var0 = null;
      }

      return (T)var0;
   }

   @JvmStatic
   public fun getOrThrow(): Any {
      if (var0 !is ChannelResult.Failed) {
         return (T)var0;
      } else {
         if (var0 is ChannelResult.Closed) {
            var var1: ChannelResult.Closed = var0 as ChannelResult.Closed;
            if ((var0 as ChannelResult.Closed).cause != null) {
               throw var1.cause;
            }
         }

         var var2: StringBuilder = new StringBuilder();
         var2.append("Trying to call 'getOrThrow' on a failed channel result: ");
         var2.append(var0);
         throw new IllegalStateException(var2.toString().toString());
      }
   }

   @JvmStatic
   public open fun hashCode(): Int {
      var var1: Int;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.hashCode();
      }

      return var1;
   }

   @JvmStatic
   public open fun toString(): String {
      if (var0 is ChannelResult.Closed) {
         var0 = (var0 as ChannelResult.Closed).toString();
      } else {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Value(");
         var1.append((Object)var0);
         var1.append(')');
         var0 = var1.toString();
      }

      return var0;
   }

   override fun equals(var1: Any): Boolean {
      return equals-impl(this.holder, var1);
   }

   override fun hashCode(): Int {
      return hashCode-impl(this.holder);
   }

   override fun toString(): java.lang.String {
      return toString-impl(this.holder);
   }

   internal class Closed(cause: Throwable?) : ChannelResult.Failed {
      public final val cause: Throwable?

      init {
         this.cause = var1;
      }

      public override operator fun equals(other: Any?): Boolean {
         var var2: Boolean;
         if (var1 is ChannelResult.Closed && this.cause == (var1 as ChannelResult.Closed).cause) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public override fun hashCode(): Int {
         var var1: Int;
         if (this.cause != null) {
            var1 = this.cause.hashCode();
         } else {
            var1 = 0;
         }

         return var1;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Closed(");
         var1.append(this.cause);
         var1.append(')');
         return var1.toString();
      }
   }

   companion object Companion private constructor() {
      private final val failed: kotlinx.coroutines.channels.ChannelResult.Failed


      public fun <E> closed(cause: Throwable?): ChannelResult<E> {
         return ChannelResult.constructor-impl(new ChannelResult.Closed(var1));
      }

      public fun <E> failure(): ChannelResult<E> {
         return ChannelResult.constructor-impl(ChannelResult.access$getFailed$cp());
      }

      public fun <E> success(value: E): ChannelResult<E> {
         return ChannelResult.constructor-impl(var1);
      }
   }

   internal open class Failed {
      public override fun toString(): String {
         return "Failed";
      }
   }
}
