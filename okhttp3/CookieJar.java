package okhttp3

interface CookieJar {
   @JvmStatic
   CookieJar.Companion Companion = new CookieJar.Companion(null);
   @JvmStatic
   CookieJar NO_COOKIES = new CookieJar.Companion.NoCookies();

   public abstract fun loadForRequest(url: HttpUrl): List<Cookie> {
   }

   public abstract fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
   }

   companion object Companion private constructor() {
      @JvmStatic
      CookieJar.Companion $$INSTANCE;

      public final val NO_COOKIES: CookieJar


      private class NoCookies : CookieJar {
         public override fun loadForRequest(url: HttpUrl): List<Cookie> {
            return CollectionsKt.emptyList();
         }

         public override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
         }
      }
   }
}
