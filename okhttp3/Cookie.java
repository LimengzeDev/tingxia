package okhttp3

import com.drake.net.tag.NetTag.CacheValidTime..ExternalSyntheticBackport0
import java.util.ArrayList
import java.util.Collections
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale
import java.util.Objects
import java.util.regex.Matcher
import java.util.regex.Pattern
import okhttp3.internal.HostnamesKt
import okhttp3.internal.Util
import okhttp3.internal.http.DatesKt
import okhttp3.internal.publicsuffix.PublicSuffixDatabase

class Cookie private constructor(name: String,
   value: String,
   expiresAt: Long,
   domain: String,
   path: String,
   secure: Boolean,
   httpOnly: Boolean,
   persistent: Boolean,
   hostOnly: Boolean
) {
   @JvmStatic
   public Cookie.Companion Companion = new Cookie.Companion(null);
   @JvmStatic
   private Pattern DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
   @JvmStatic
   private Pattern MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
   @JvmStatic
   private Pattern TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
   @JvmStatic
   private Pattern YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");

   public final val domain: String
   public final val expiresAt: Long
   public final val hostOnly: Boolean
   public final val httpOnly: Boolean
   public final val name: String
   public final val path: String
   public final val persistent: Boolean
   public final val secure: Boolean
   public final val value: String

   init {
      this.name = var1;
      this.value = var2;
      this.expiresAt = var3;
      this.domain = var5;
      this.path = var6;
      this.secure = var7;
      this.httpOnly = var8;
      this.persistent = var9;
      this.hostOnly = var10;
   }

   @JvmStatic
   fun parse(var0: HttpUrl, var1: java.lang.String): Cookie {
      return Companion.parse(var0, var1);
   }

   @JvmStatic
   fun parseAll(var0: HttpUrl, var1: Headers): MutableList<Cookie> {
      return Companion.parseAll(var0, var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "domain", imports = []))
   public fun domain(): String {
      return this.domain;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "expiresAt", imports = []))
   public fun expiresAt(): Long {
      return this.expiresAt;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hostOnly", imports = []))
   public fun hostOnly(): Boolean {
      return this.hostOnly;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "httpOnly", imports = []))
   public fun httpOnly(): Boolean {
      return this.httpOnly;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "name", imports = []))
   public fun name(): String {
      return this.name;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "path", imports = []))
   public fun path(): String {
      return this.path;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "persistent", imports = []))
   public fun persistent(): Boolean {
      return this.persistent;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "secure", imports = []))
   public fun secure(): Boolean {
      return this.secure;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "value", imports = []))
   public fun value(): String {
      return this.value;
   }

   public override operator fun equals(other: Any?): Boolean {
      return var1 is Cookie
         && (var1 as Cookie).name == this.name
         && (var1 as Cookie).value == this.value
         && (var1 as Cookie).expiresAt == this.expiresAt
         && (var1 as Cookie).domain == this.domain
         && (var1 as Cookie).path == this.path
         && (var1 as Cookie).secure == this.secure
         && (var1 as Cookie).httpOnly == this.httpOnly
         && (var1 as Cookie).persistent == this.persistent
         && (var1 as Cookie).hostOnly == this.hostOnly;
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            ((527 + this.name.hashCode()) * 31 + this.value.hashCode()) * 31
                                                               + ExternalSyntheticBackport0.m(this.expiresAt)
                                                         )
                                                         * 31
                                                      + this.domain.hashCode()
                                                )
                                                * 31
                                             + this.path.hashCode()
                                       )
                                       * 31
                                    + Cookie$$ExternalSyntheticBackport0.m(this.secure)
                              )
                              * 31
                           + Cookie$$ExternalSyntheticBackport0.m(this.httpOnly)
                     )
                     * 31
                  + Cookie$$ExternalSyntheticBackport0.m(this.persistent)
            )
            * 31
         + Cookie$$ExternalSyntheticBackport0.m(this.hostOnly);
   }

   public fun matches(url: HttpUrl): Boolean {
      var var2: Boolean;
      if (this.hostOnly) {
         var2 = var1.host() == this.domain;
      } else {
         var2 = Cookie.Companion.access$domainMatch(Companion, var1.host(), this.domain);
      }

      if (!var2) {
         return false;
      } else if (!Cookie.Companion.access$pathMatch(Companion, var1, this.path)) {
         return false;
      } else {
         return !this.secure || var1.isHttps();
      }
   }

   public override fun toString(): String {
      return this.toString$okhttp(false);
   }

   internal fun toString(forObsoleteRfc2965: Boolean): String {
      var var2: StringBuilder = new StringBuilder();
      var2.append(this.name);
      var2.append('=');
      var2.append(this.value);
      if (this.persistent) {
         if (this.expiresAt == java.lang.Long.MIN_VALUE) {
            var2.append("; max-age=0");
         } else {
            var2.append("; expires=");
            var2.append(DatesKt.toHttpDateString(new Date(this.expiresAt)));
         }
      }

      if (!this.hostOnly) {
         var2.append("; domain=");
         if (var1) {
            var2.append(".");
         }

         var2.append(this.domain);
      }

      var2.append("; path=");
      var2.append(this.path);
      if (this.secure) {
         var2.append("; secure");
      }

      if (this.httpOnly) {
         var2.append("; httponly");
      }

      var var3: java.lang.String = var2.toString();
      return var3;
   }

   class Builder {
      private final var domain: String?
      private final var expiresAt: Long = 253402300799999L
      private final var hostOnly: Boolean
      private final var httpOnly: Boolean
      private final var name: String?
      private final var path: String = "/"
      private final var persistent: Boolean
      private final var secure: Boolean
      private final var value: String?


      private fun domain(domain: String, hostOnly: Boolean): okhttp3.Cookie.Builder {
         var var4: Cookie.Builder = this;
         var var3: java.lang.String = HostnamesKt.toCanonicalHost(var1);
         if (var3 != null) {
            var4.domain = var3;
            var4.hostOnly = var2;
            return var4;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("unexpected domain: ");
            var5.append(var1);
            throw (new IllegalArgumentException(var5.toString())) as java.lang.Throwable;
         }
      }

      public fun build(): Cookie {
         if (this.name != null) {
            if (this.value != null) {
               if (this.domain != null) {
                  return new Cookie(
                     this.name, this.value, this.expiresAt, this.domain, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null
                  );
               } else {
                  throw (new NullPointerException("builder.domain == null")) as java.lang.Throwable;
               }
            } else {
               throw (new NullPointerException("builder.value == null")) as java.lang.Throwable;
            }
         } else {
            throw (new NullPointerException("builder.name == null")) as java.lang.Throwable;
         }
      }

      public fun domain(domain: String): okhttp3.Cookie.Builder {
         return this.domain(var1, false);
      }

      public fun expiresAt(expiresAt: Long): okhttp3.Cookie.Builder {
         var var5: Cookie.Builder = this;
         var var3: Long = var1;
         if (var1 <= 0L) {
            var3 = java.lang.Long.MIN_VALUE;
         }

         var1 = var3;
         if (var3 > 253402300799999L) {
            var1 = 253402300799999L;
         }

         var5.expiresAt = var1;
         var5.persistent = true;
         return var5;
      }

      public fun hostOnlyDomain(domain: String): okhttp3.Cookie.Builder {
         return this.domain(var1, true);
      }

      public fun httpOnly(): okhttp3.Cookie.Builder {
         var var1: Cookie.Builder = this;
         this.httpOnly = true;
         return var1;
      }

      public fun name(name: String): okhttp3.Cookie.Builder {
         var var2: Cookie.Builder = this;
         if (StringsKt.trim(var1).toString() == var1) {
            var2.name = var1;
            return var2;
         } else {
            throw (new IllegalArgumentException("name is not trimmed".toString())) as java.lang.Throwable;
         }
      }

      public fun path(path: String): okhttp3.Cookie.Builder {
         var var2: Cookie.Builder = this;
         if (StringsKt.startsWith$default(var1, "/", false, 2, null)) {
            var2.path = var1;
            return var2;
         } else {
            throw (new IllegalArgumentException("path must start with '/'".toString())) as java.lang.Throwable;
         }
      }

      public fun secure(): okhttp3.Cookie.Builder {
         var var1: Cookie.Builder = this;
         this.secure = true;
         return var1;
      }

      public fun value(value: String): okhttp3.Cookie.Builder {
         var var2: Cookie.Builder = this;
         if (StringsKt.trim(var1).toString() == var1) {
            var2.value = var1;
            return var2;
         } else {
            throw (new IllegalArgumentException("value is not trimmed".toString())) as java.lang.Throwable;
         }
      }
   }

   companion object Companion private constructor() {
      private final val DAY_OF_MONTH_PATTERN: Pattern
      private final val MONTH_PATTERN: Pattern
      private final val TIME_PATTERN: Pattern
      private final val YEAR_PATTERN: Pattern


      private fun dateCharacterOffset(input: String, pos: Int, limit: Int, invert: Boolean): Int {
         while (var2 < var3) {
            var var5: Char = var1.charAt(var2);
            var var6: Boolean;
            if ((var5 >= ' ' || var5 == '\t')
               && var5 < 127
               && ('0' > var5 || '9' < var5)
               && ('a' > var5 || 'z' < var5)
               && ('A' > var5 || 'Z' < var5)
               && var5 != ':') {
               var6 = false;
            } else {
               var6 = true;
            }

            if (var6 == (var4 xor true)) {
               return var2;
            }

            var2++;
         }

         return var3;
      }

      private fun domainMatch(urlHost: String, domain: String): Boolean {
         var var4: Boolean = var1 == var2;
         var var3: Boolean = true;
         if (var4) {
            return true;
         } else {
            if (!StringsKt.endsWith$default(var1, var2, false, 2, null)
               || var1.charAt(var1.length() - var2.length() - 1) != '.'
               || Util.canParseAsIpAddress(var1)) {
               var3 = false;
            }

            return var3;
         }
      }

      private fun parseDomain(s: String): String {
         if (StringsKt.endsWith$default(var1, ".", false, 2, null) xor true) {
            var1 = HostnamesKt.toCanonicalHost(StringsKt.removePrefix(var1, "."));
            if (var1 != null) {
               return var1;
            } else {
               throw (new IllegalArgumentException()) as java.lang.Throwable;
            }
         } else {
            throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
         }
      }

      private fun parseExpires(s: String, pos: Int, limit: Int): Long {
         var var17: Cookie.Companion = this;
         var var15: Int = this.dateCharacterOffset(var1, var2, var3, false);
         var var18: Matcher = Cookie.access$getTIME_PATTERN$cp().matcher(var1);
         var2 = -1;
         var var8: Int = -1;
         var var7: Int = -1;
         var var5: Int = -1;
         var var6: Int = -1;
         var var4: Int = -1;

         while (var15 < var3) {
            var var16: Int = var17.dateCharacterOffset(var1, var15 + 1, var3, true);
            var18.region(var15, var16);
            var var9: Int;
            var var10: Int;
            var var11: Int;
            var var12: Int;
            var var13: Int;
            var var14: Int;
            if (var8 == -1 && var18.usePattern(Cookie.access$getTIME_PATTERN$cp()).matches()) {
               var var34: java.lang.String = var18.group(1);
               var9 = Integer.parseInt(var34);
               var34 = var18.group(2);
               var13 = Integer.parseInt(var34);
               var34 = var18.group(3);
               var14 = Integer.parseInt(var34);
               var10 = var2;
               var11 = var7;
               var12 = var5;
            } else if (var7 == -1 && var18.usePattern(Cookie.access$getDAY_OF_MONTH_PATTERN$cp()).matches()) {
               var var33: java.lang.String = var18.group(1);
               var11 = Integer.parseInt(var33);
               var10 = var2;
               var9 = var8;
               var12 = var5;
               var13 = var6;
               var14 = var4;
            } else if (var5 == -1 && var18.usePattern(Cookie.access$getMONTH_PATTERN$cp()).matches()) {
               var var20: java.lang.String = var18.group(1);
               var var31: Locale = Locale.US;
               Objects.requireNonNull(var20, "null cannot be cast to non-null type java.lang.String");
               var var32: java.lang.String = var20.toLowerCase(var31);
               var20 = Cookie.access$getMONTH_PATTERN$cp().pattern();
               var12 = StringsKt.indexOf$default(var20, var32, 0, false, 6, null) / 4;
               var10 = var2;
               var9 = var8;
               var11 = var7;
               var13 = var6;
               var14 = var4;
            } else {
               var10 = var2;
               var9 = var8;
               var11 = var7;
               var12 = var5;
               var13 = var6;
               var14 = var4;
               if (var2 == -1) {
                  var10 = var2;
                  var9 = var8;
                  var11 = var7;
                  var12 = var5;
                  var13 = var6;
                  var14 = var4;
                  if (var18.usePattern(Cookie.access$getYEAR_PATTERN$cp()).matches()) {
                     var var19: java.lang.String = var18.group(1);
                     var10 = Integer.parseInt(var19);
                     var14 = var4;
                     var13 = var6;
                     var12 = var5;
                     var11 = var7;
                     var9 = var8;
                  }
               }
            }

            var15 = var17.dateCharacterOffset(var1, var16 + 1, var3, false);
            var2 = var10;
            var8 = var9;
            var7 = var11;
            var5 = var12;
            var6 = var13;
            var4 = var14;
         }

         if (70 > var2) {
            var3 = var2;
         } else {
            var3 = var2;
            if (99 >= var2) {
               var3 = var2 + 1900;
            }
         }

         if (var3 < 0) {
            var2 = var3;
         } else {
            var2 = var3;
            if (69 >= var3) {
               var2 = var3 + 2000;
            }
         }

         var var25: Boolean;
         if (var2 >= 1601) {
            var25 = true;
         } else {
            var25 = false;
         }

         if (var25) {
            if (var5 != -1) {
               var25 = true;
            } else {
               var25 = false;
            }

            if (!var25) {
               throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
            } else {
               if (1 <= var7 && 31 >= var7) {
                  var25 = true;
               } else {
                  var25 = false;
               }

               if (!var25) {
                  throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
               } else {
                  if (var8 >= 0 && 23 >= var8) {
                     var25 = true;
                  } else {
                     var25 = false;
                  }

                  if (!var25) {
                     throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
                  } else {
                     if (var6 >= 0 && 59 >= var6) {
                        var25 = true;
                     } else {
                        var25 = false;
                     }

                     if (!var25) {
                        throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
                     } else {
                        if (var4 >= 0 && 59 >= var4) {
                           var25 = true;
                        } else {
                           var25 = false;
                        }

                        if (var25) {
                           var var21: GregorianCalendar = new GregorianCalendar(Util.UTC);
                           var21.setLenient(false);
                           var21.set(1, var2);
                           var21.set(2, var5 - 1);
                           var21.set(5, var7);
                           var21.set(11, var8);
                           var21.set(12, var6);
                           var21.set(13, var4);
                           var21.set(14, 0);
                           return var21.getTimeInMillis();
                        } else {
                           throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
                        }
                     }
                  }
               }
            }
         } else {
            throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
         }
      }

      private fun parseMaxAge(s: String): Long {
         var var2: Long = java.lang.Long.MIN_VALUE;

         var var4: Long;
         try {
            var4 = java.lang.Long.parseLong(var1);
         } catch (NumberFormatException var8) {
            if (new Regex("-?\\d+").matches(var1)) {
               if (!StringsKt.startsWith$default(var1, "-", false, 2, null)) {
                  var2 = java.lang.Long.MAX_VALUE;
               }

               return var2;
            }

            throw var8 as java.lang.Throwable;
         }

         if (var4 > 0L) {
            var2 = var4;
         }

         return var2;
      }

      private fun pathMatch(url: HttpUrl, path: String): Boolean {
         var var3: java.lang.String = var1.encodedPath();
         if (var3 == var2) {
            return true;
         } else {
            if (StringsKt.startsWith$default(var3, var2, false, 2, null)) {
               if (StringsKt.endsWith$default(var2, "/", false, 2, null)) {
                  return true;
               }

               if (var3.charAt(var2.length()) == '/') {
                  return true;
               }
            }

            return false;
         }
      }

      public fun parse(url: HttpUrl, setCookie: String): Cookie? {
         return this.parse$okhttp(System.currentTimeMillis(), var1, var2);
      }

      internal fun parse(currentTimeMillis: Long, url: HttpUrl, setCookie: String): Cookie? {
         var var6: Int = Util.delimiterOffset$default(var4, ';', 0, 0, 6, null);
         var var7: Int = Util.delimiterOffset$default(var4, '=', 0, var6, 2, null);
         if (var7 == var6) {
            return null;
         } else {
            var var28: java.lang.String = Util.trimSubstring$default(var4, 0, var7, 1, null);
            var var5: Boolean;
            if (var28.length() == 0) {
               var5 = 1;
            } else {
               var5 = 0;
            }

            if (!var5 && Util.indexOfControlOrNonAscii(var28) == -1) {
               var var29: java.lang.String = Util.trimSubstring(var4, var7 + 1, var6);
               if (Util.indexOfControlOrNonAscii(var29) != -1) {
                  return null;
               } else {
                  var var25: java.lang.String = null as java.lang.String;
                  var5 = var6 + 1;
                  var6 = var4.length();
                  var var24: java.lang.String = var25;
                  var var18: Long = -1L;
                  var var11: Boolean = false;
                  var var12: Boolean = false;
                  var var10: Boolean = false;
                  var var9: Boolean = true;
                  var var16: Long = 253402300799999L;

                  while (var5 < var6) {
                     var var8: Int = Util.delimiterOffset(var4, ';', var5, var6);
                     var7 = Util.delimiterOffset(var4, '=', var5, var8);
                     var var30: java.lang.String = Util.trimSubstring(var4, var5, var7);
                     var var26: java.lang.String;
                     if (var7 < var8) {
                        var26 = Util.trimSubstring(var4, var7 + 1, var8);
                     } else {
                        var26 = "";
                     }

                     var var13: Boolean;
                     var var14: Boolean;
                     var var15: Boolean;
                     var var22: Long;
                     var var27: java.lang.String;
                     var var44: Long;
                     label119: {
                        label118: {
                           label117:
                           if (StringsKt.equals(var30, "expires", true)) {
                              try {
                                 var44 = this.parseExpires(var26, 0, var26.length());
                              } catch (IllegalArgumentException var33) {
                                 break label117;
                              }

                              var16 = var44;
                              break label118;
                           } else {
                              label113:
                              if (StringsKt.equals(var30, "max-age", true)) {
                                 try {
                                    var44 = this.parseMaxAge(var26);
                                 } catch (NumberFormatException var32) {
                                    break label113;
                                 }

                                 var18 = var44;
                                 break label118;
                              } else {
                                 label134: {
                                    if (!StringsKt.equals(var30, "domain", true)) {
                                       if (StringsKt.equals(var30, "path", true)) {
                                          var27 = var26;
                                          var26 = var25;
                                          var13 = var11;
                                          var14 = var10;
                                          var15 = var9;
                                          var44 = var18;
                                          var22 = var16;
                                       } else if (StringsKt.equals(var30, "secure", true)) {
                                          var13 = true;
                                          var26 = var25;
                                          var27 = var24;
                                          var14 = var10;
                                          var15 = var9;
                                          var44 = var18;
                                          var22 = var16;
                                       } else {
                                          var26 = var25;
                                          var27 = var24;
                                          var13 = var11;
                                          var14 = var10;
                                          var15 = var9;
                                          var44 = var18;
                                          var22 = var16;
                                          if (StringsKt.equals(var30, "httponly", true)) {
                                             var12 = true;
                                             var22 = var16;
                                             var44 = var18;
                                             var15 = var9;
                                             var14 = var10;
                                             var13 = var11;
                                             var27 = var24;
                                             var26 = var25;
                                          }
                                       }
                                       break label119;
                                    }

                                    try {
                                       var26 = this.parseDomain(var26);
                                    } catch (IllegalArgumentException var31) {
                                       break label134;
                                    }

                                    var15 = false;
                                    var27 = var24;
                                    var13 = var11;
                                    var14 = var10;
                                    var44 = var18;
                                    var22 = var16;
                                    break label119;
                                 }
                              }
                           }

                           var26 = var25;
                           var27 = var24;
                           var13 = var11;
                           var14 = var10;
                           var15 = var9;
                           var44 = var18;
                           var22 = var16;
                           break label119;
                        }

                        var14 = true;
                        var26 = var25;
                        var27 = var24;
                        var13 = var11;
                        var15 = var9;
                        var44 = var18;
                        var22 = var16;
                     }

                     var5 = var8 + 1;
                     var25 = var26;
                     var24 = var27;
                     var11 = var13;
                     var10 = var14;
                     var9 = var15;
                     var18 = var44;
                     var16 = var22;
                  }

                  if (var18 == java.lang.Long.MIN_VALUE) {
                     var1 = java.lang.Long.MIN_VALUE;
                  } else {
                     label97:
                     if (var18 != -1L) {
                        if (var18 <= 9223372036854775L) {
                           var16 = var18 * (long)1000;
                        } else {
                           var16 = java.lang.Long.MAX_VALUE;
                        }

                        var16 = var1 + var16;
                        if (var1 + var16 >= var1) {
                           var1 = var16;
                           if (var16 <= 253402300799999L) {
                              break label97;
                           }
                        }

                        var1 = 253402300799999L;
                     } else {
                        var1 = var16;
                     }
                  }

                  var var49: java.lang.String = var3.host();
                  if (var25 == null) {
                     var4 = var49;
                  } else {
                     if (!this.domainMatch(var49, var25)) {
                        return null;
                     }

                     var4 = var25;
                  }

                  if (var49.length() != var4.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(var4) == null) {
                     return null;
                  } else {
                     var var35: java.lang.String;
                     if (var24 != null && StringsKt.startsWith$default(var24, "/", false, 2, null)) {
                        var35 = var24;
                     } else {
                        var24 = var3.encodedPath();
                        var5 = StringsKt.lastIndexOf$default(var24, '/', 0, false, 6, null);
                        var35 = "/";
                        if (var5 != 0) {
                           Objects.requireNonNull(var24, "null cannot be cast to non-null type java.lang.String");
                           var35 = var24.substring(0, var5);
                        }
                     }

                     return new Cookie(var28, var29, var1, var4, var35, var11, var12, var10, var9, null);
                  }
               }
            } else {
               return null;
            }
         }
      }

      public fun parseAll(url: HttpUrl, headers: Headers): List<Cookie> {
         var var6: java.util.List = var2.values("Set-Cookie");
         var var9: java.util.List = null as java.util.List;
         var var4: Int = var6.size();
         var var3: Int = 0;

         while (var3 < var4) {
            var var7: Cookie = this.parse(var1, var6.get(var3) as java.lang.String);
            var var5: java.util.List = var9;
            if (var7 != null) {
               var5 = var9;
               if (var9 == null) {
                  var5 = new ArrayList();
               }

               var5.add(var7);
            }

            var3++;
            var9 = var5;
         }

         var var8: java.util.List;
         if (var9 != null) {
            var8 = Collections.unmodifiableList(var9);
         } else {
            var8 = CollectionsKt.emptyList();
         }

         return var8;
      }
   }
}
