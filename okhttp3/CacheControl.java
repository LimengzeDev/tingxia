package okhttp3

import java.util.Objects
import java.util.concurrent.TimeUnit
import okhttp3.internal.Util

class CacheControl private constructor(noCache: Boolean,
   noStore: Boolean,
   maxAgeSeconds: Int,
   sMaxAgeSeconds: Int,
   isPrivate: Boolean,
   isPublic: Boolean,
   mustRevalidate: Boolean,
   maxStaleSeconds: Int,
   minFreshSeconds: Int,
   onlyIfCached: Boolean,
   noTransform: Boolean,
   immutable: Boolean,
   headerValue: String?
) {
   @JvmStatic
   public CacheControl.Companion Companion = new CacheControl.Companion(null);
   @JvmStatic
   public CacheControl FORCE_CACHE = new CacheControl.Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
   @JvmStatic
   public CacheControl FORCE_NETWORK = new CacheControl.Builder().noCache().build();

   private final var headerValue: String?
   public final val immutable: Boolean
   public final val isPrivate: Boolean
   public final val isPublic: Boolean
   public final val maxAgeSeconds: Int
   public final val maxStaleSeconds: Int
   public final val minFreshSeconds: Int
   public final val mustRevalidate: Boolean
   public final val noCache: Boolean
   public final val noStore: Boolean
   public final val noTransform: Boolean
   public final val onlyIfCached: Boolean
   public final val sMaxAgeSeconds: Int

   init {
      this.noCache = var1;
      this.noStore = var2;
      this.maxAgeSeconds = var3;
      this.sMaxAgeSeconds = var4;
      this.isPrivate = var5;
      this.isPublic = var6;
      this.mustRevalidate = var7;
      this.maxStaleSeconds = var8;
      this.minFreshSeconds = var9;
      this.onlyIfCached = var10;
      this.noTransform = var11;
      this.immutable = var12;
      this.headerValue = var13;
   }

   @JvmStatic
   fun parse(var0: Headers): CacheControl {
      return Companion.parse(var0);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "immutable", imports = []))
   public fun immutable(): Boolean {
      return this.immutable;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxAgeSeconds", imports = []))
   public fun maxAgeSeconds(): Int {
      return this.maxAgeSeconds;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxStaleSeconds", imports = []))
   public fun maxStaleSeconds(): Int {
      return this.maxStaleSeconds;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "minFreshSeconds", imports = []))
   public fun minFreshSeconds(): Int {
      return this.minFreshSeconds;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "mustRevalidate", imports = []))
   public fun mustRevalidate(): Boolean {
      return this.mustRevalidate;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noCache", imports = []))
   public fun noCache(): Boolean {
      return this.noCache;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noStore", imports = []))
   public fun noStore(): Boolean {
      return this.noStore;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noTransform", imports = []))
   public fun noTransform(): Boolean {
      return this.noTransform;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "onlyIfCached", imports = []))
   public fun onlyIfCached(): Boolean {
      return this.onlyIfCached;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sMaxAgeSeconds", imports = []))
   public fun sMaxAgeSeconds(): Int {
      return this.sMaxAgeSeconds;
   }

   public override fun toString(): String {
      var var2: java.lang.String = this.headerValue;
      if (this.headerValue == null) {
         var var4: StringBuilder = new StringBuilder();
         if (this.noCache) {
            var4.append("no-cache, ");
         }

         if (this.noStore) {
            var4.append("no-store, ");
         }

         if (this.maxAgeSeconds != -1) {
            var4.append("max-age=");
            var4.append(this.maxAgeSeconds);
            var4.append(", ");
         }

         if (this.sMaxAgeSeconds != -1) {
            var4.append("s-maxage=");
            var4.append(this.sMaxAgeSeconds);
            var4.append(", ");
         }

         if (this.isPrivate) {
            var4.append("private, ");
         }

         if (this.isPublic) {
            var4.append("public, ");
         }

         if (this.mustRevalidate) {
            var4.append("must-revalidate, ");
         }

         if (this.maxStaleSeconds != -1) {
            var4.append("max-stale=");
            var4.append(this.maxStaleSeconds);
            var4.append(", ");
         }

         if (this.minFreshSeconds != -1) {
            var4.append("min-fresh=");
            var4.append(this.minFreshSeconds);
            var4.append(", ");
         }

         if (this.onlyIfCached) {
            var4.append("only-if-cached, ");
         }

         if (this.noTransform) {
            var4.append("no-transform, ");
         }

         if (this.immutable) {
            var4.append("immutable, ");
         }

         var var1: Boolean;
         if (var4.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return "";
         }

         var4.delete(var4.length() - 2, var4.length());
         var2 = var4.toString();
         this.headerValue = var2;
      }

      return var2;
   }

   class Builder {
      private final var immutable: Boolean
      private final var maxAgeSeconds: Int = -1
      private final var maxStaleSeconds: Int = -1
      private final var minFreshSeconds: Int = -1
      private final var noCache: Boolean
      private final var noStore: Boolean
      private final var noTransform: Boolean
      private final var onlyIfCached: Boolean


      private fun Long.clampToInt(): Int {
         var var3: Int = Integer.MAX_VALUE;
         if (var1 <= (long)Integer.MAX_VALUE) {
            var3 = (int)var1;
         }

         return var3;
      }

      public fun build(): CacheControl {
         return new CacheControl(
            this.noCache,
            this.noStore,
            this.maxAgeSeconds,
            -1,
            false,
            false,
            false,
            this.maxStaleSeconds,
            this.minFreshSeconds,
            this.onlyIfCached,
            this.noTransform,
            this.immutable,
            null,
            null
         );
      }

      public fun immutable(): okhttp3.CacheControl.Builder {
         var var1: CacheControl.Builder = this;
         this.immutable = true;
         return var1;
      }

      public fun maxAge(maxAge: Int, timeUnit: TimeUnit): okhttp3.CacheControl.Builder {
         var var4: CacheControl.Builder = this;
         var var3: Boolean;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var4.maxAgeSeconds = var4.clampToInt(var2.toSeconds((long)var1));
            return var4;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("maxAge < 0: ");
            var5.append(var1);
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun maxStale(maxStale: Int, timeUnit: TimeUnit): okhttp3.CacheControl.Builder {
         var var4: CacheControl.Builder = this;
         var var3: Boolean;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var4.maxStaleSeconds = var4.clampToInt(var2.toSeconds((long)var1));
            return var4;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("maxStale < 0: ");
            var5.append(var1);
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun minFresh(minFresh: Int, timeUnit: TimeUnit): okhttp3.CacheControl.Builder {
         var var4: CacheControl.Builder = this;
         var var3: Boolean;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var4.minFreshSeconds = var4.clampToInt(var2.toSeconds((long)var1));
            return var4;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("minFresh < 0: ");
            var5.append(var1);
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun noCache(): okhttp3.CacheControl.Builder {
         var var1: CacheControl.Builder = this;
         this.noCache = true;
         return var1;
      }

      public fun noStore(): okhttp3.CacheControl.Builder {
         var var1: CacheControl.Builder = this;
         this.noStore = true;
         return var1;
      }

      public fun noTransform(): okhttp3.CacheControl.Builder {
         var var1: CacheControl.Builder = this;
         this.noTransform = true;
         return var1;
      }

      public fun onlyIfCached(): okhttp3.CacheControl.Builder {
         var var1: CacheControl.Builder = this;
         this.onlyIfCached = true;
         return var1;
      }
   }

   companion object Companion private constructor() {
      public final val FORCE_CACHE: CacheControl
      public final val FORCE_NETWORK: CacheControl


      private fun String.indexOfElement(characters: String, startIndex: Int): Int {
         var var4: Int = var1.length();

         while (var3 < var4) {
            if (StringsKt.contains$default(var2, var1.charAt(var3), false, 2, null)) {
               return var3;
            }

            var3++;
         }

         return var1.length();
      }

      public fun parse(headers: Headers): CacheControl {
         var var31: java.lang.String = null as java.lang.String;
         var var5: Int = var1.size();
         var var22: Boolean = true;
         var var32: java.lang.String = var31;
         var var9: Int = 0;
         var var7: Boolean = true;
         var var14: Boolean = false;
         var var21: Boolean = false;
         var var4: Int = -1;
         var var3: Int = -1;
         var var20: Boolean = false;
         var var19: Boolean = false;
         var var18: Boolean = false;
         var var6: Int = -1;
         var var2: Int = -1;
         var var17: Boolean = false;
         var var16: Boolean = false;

         var var15: Boolean;
         for (var15 = false; var9 < var5; var9++) {
            var var34: java.lang.String;
            label98: {
               var var33: java.lang.String = var1.name(var9);
               var34 = var1.value(var9);
               if (StringsKt.equals(var33, "Cache-Control", var22)) {
                  if (var32 == null) {
                     var32 = var34;
                     break label98;
                  }
               } else if (!StringsKt.equals(var33, "Pragma", var22)) {
                  continue;
               }

               var7 = false;
            }

            var5 = 0;

            while (var5 < var34.length()) {
               var var43: CacheControl.Companion = this;
               var var38: Int = this.indexOfElement(var34, "=,;", var5);
               Objects.requireNonNull(var34, "null cannot be cast to non-null type java.lang.String");
               var var35: java.lang.String = var34.substring(var5, var38);
               Objects.requireNonNull(var35, "null cannot be cast to non-null type kotlin.CharSequence");
               var35 = StringsKt.trim(var35).toString();
               var var44: java.lang.String;
               if (var38 != var34.length() && var34.charAt(var38) != ',' && var34.charAt(var38) != ';') {
                  var38 = Util.indexOfNonWhitespace(var34, var38 + 1);
                  if (var38 < var34.length() && var34.charAt(var38) == '"') {
                     var5 = var38 + 1;
                     var38 = StringsKt.indexOf$default(var34, '"', var38 + 1, false, 4, null);
                     Objects.requireNonNull(var34, "null cannot be cast to non-null type java.lang.String");
                     var44 = var34.substring(var5, var38);
                     var5 = var38 + 1;
                  } else {
                     var5 = var43.indexOfElement(var34, ",;", var38);
                     Objects.requireNonNull(var34, "null cannot be cast to non-null type java.lang.String");
                     var var45: java.lang.String = var34.substring(var38, var5);
                     Objects.requireNonNull(var45, "null cannot be cast to non-null type kotlin.CharSequence");
                     var44 = StringsKt.trim(var45).toString();
                  }
               } else {
                  var5 = var38 + 1;
                  var44 = var31;
               }

               var var11: Int;
               var var12: Int;
               var var13: Int;
               var var23: Boolean;
               var var24: Boolean;
               var var25: Boolean;
               var var26: Boolean;
               var var27: Boolean;
               var var28: Boolean;
               if (StringsKt.equals("no-cache", var35, true)) {
                  var14 = true;
                  var23 = var21;
                  var38 = var4;
                  var11 = var3;
                  var24 = var20;
                  var25 = var19;
                  var26 = var18;
                  var12 = var6;
                  var13 = var2;
                  var27 = var17;
                  var28 = var16;
               } else if (StringsKt.equals("no-store", var35, true)) {
                  var23 = true;
                  var38 = var4;
                  var11 = var3;
                  var24 = var20;
                  var25 = var19;
                  var26 = var18;
                  var12 = var6;
                  var13 = var2;
                  var27 = var17;
                  var28 = var16;
               } else {
                  label78: {
                     if (StringsKt.equals("max-age", var35, true)) {
                        var4 = Util.toNonNegativeInt(var44, -1);
                     } else if (StringsKt.equals("s-maxage", var35, true)) {
                        var3 = Util.toNonNegativeInt(var44, -1);
                     } else {
                        if (StringsKt.equals("private", var35, true)) {
                           var24 = true;
                           var23 = var21;
                           var38 = var4;
                           var11 = var3;
                           var25 = var19;
                           var26 = var18;
                           var12 = var6;
                           var13 = var2;
                           var27 = var17;
                           var28 = var16;
                           break label78;
                        }

                        if (StringsKt.equals("public", var35, true)) {
                           var25 = true;
                           var23 = var21;
                           var38 = var4;
                           var11 = var3;
                           var24 = var20;
                           var26 = var18;
                           var12 = var6;
                           var13 = var2;
                           var27 = var17;
                           var28 = var16;
                           break label78;
                        }

                        if (StringsKt.equals("must-revalidate", var35, true)) {
                           var26 = true;
                           var23 = var21;
                           var38 = var4;
                           var11 = var3;
                           var24 = var20;
                           var25 = var19;
                           var12 = var6;
                           var13 = var2;
                           var27 = var17;
                           var28 = var16;
                           break label78;
                        }

                        if (StringsKt.equals("max-stale", var35, true)) {
                           var12 = Util.toNonNegativeInt(var44, Integer.MAX_VALUE);
                           var23 = var21;
                           var38 = var4;
                           var11 = var3;
                           var24 = var20;
                           var25 = var19;
                           var26 = var18;
                           var13 = var2;
                           var27 = var17;
                           var28 = var16;
                           break label78;
                        }

                        if (!StringsKt.equals("min-fresh", var35, true)) {
                           if (StringsKt.equals("only-if-cached", var35, true)) {
                              var27 = true;
                              var23 = var21;
                              var38 = var4;
                              var11 = var3;
                              var24 = var20;
                              var25 = var19;
                              var26 = var18;
                              var12 = var6;
                              var13 = var2;
                              var28 = var16;
                           } else if (StringsKt.equals("no-transform", var35, true)) {
                              var28 = true;
                              var23 = var21;
                              var38 = var4;
                              var11 = var3;
                              var24 = var20;
                              var25 = var19;
                              var26 = var18;
                              var12 = var6;
                              var13 = var2;
                              var27 = var17;
                           } else {
                              var var30: Boolean = StringsKt.equals("immutable", var35, true);
                              var22 = var14;
                              var14 = var14;
                              var23 = var21;
                              var38 = var4;
                              var11 = var3;
                              var24 = var20;
                              var25 = var19;
                              var26 = var18;
                              var12 = var6;
                              var13 = var2;
                              var27 = var17;
                              var28 = var16;
                              if (var30) {
                                 var15 = true;
                                 var28 = var16;
                                 var27 = var17;
                                 var13 = var2;
                                 var12 = var6;
                                 var26 = var18;
                                 var25 = var19;
                                 var24 = var20;
                                 var11 = var3;
                                 var38 = var4;
                                 var23 = var21;
                                 var14 = var22;
                              }
                           }
                           break label78;
                        }

                        var2 = Util.toNonNegativeInt(var44, -1);
                     }

                     var23 = var21;
                     var38 = var4;
                     var11 = var3;
                     var24 = var20;
                     var25 = var19;
                     var26 = var18;
                     var12 = var6;
                     var13 = var2;
                     var27 = var17;
                     var28 = var16;
                  }
               }

               var22 = true;
               var21 = var23;
               var4 = var38;
               var3 = var11;
               var20 = var24;
               var19 = var25;
               var18 = var26;
               var6 = var12;
               var2 = var13;
               var17 = var27;
               var16 = var28;
            }

            var5 = var5;
         }

         if (var7) {
            var31 = var32;
         }

         return new CacheControl(var14, var21, var4, var3, var20, var19, var18, var6, var2, var17, var16, var15, var31, null);
      }
   }
}
