package okhttp3.internal.publicsuffix

import kotlin.jvm.internal.MutablePropertyReference0Impl

@JvmSynthetic
// $VF: Class flags could not be determined
internal class `PublicSuffixDatabase$findMatchingRule$1` : MutablePropertyReference0Impl {
   fun `PublicSuffixDatabase$findMatchingRule$1`(var1: PublicSuffixDatabase) {
      super(var1, PublicSuffixDatabase::class.java, "publicSuffixListBytes", "getPublicSuffixListBytes()[B", 0);
   }

   override fun get(): Any {
      return PublicSuffixDatabase.access$getPublicSuffixListBytes$p(this.receiver as PublicSuffixDatabase);
   }

   override fun set(var1: Any) {
      PublicSuffixDatabase.access$setPublicSuffixListBytes$p(this.receiver as PublicSuffixDatabase, var1 as byte[]);
   }
}
