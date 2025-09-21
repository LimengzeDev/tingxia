package kotlinx.android.extensions

enum class CacheImplementation {
   @JvmStatic
   HASH_MAP,
   @JvmStatic
   NO_CACHE,
   @JvmStatic
   SPARSE_ARRAY;
   @JvmStatic
   private CacheImplementation[] $VALUES;
   @JvmStatic
   public CacheImplementation.Companion Companion = new CacheImplementation.Companion(null);
   @JvmStatic
   private CacheImplementation DEFAULT;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      var var0: CacheImplementation = new CacheImplementation();
      SPARSE_ARRAY = var0;
      var var2: CacheImplementation = new CacheImplementation();
      HASH_MAP = var2;
      var var1: CacheImplementation = new CacheImplementation();
      NO_CACHE = var1;
      $VALUES = new CacheImplementation[]{var0, var2, var1};
      DEFAULT = var2;
   }


   companion object Companion private constructor() {
      public final val DEFAULT: CacheImplementation

   }
}
