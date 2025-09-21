package com.google.firebase.database.core.utilities;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.Map;

public class Utilities {
   private static final char[] HEX_CHARACTERS = "0123456789abcdef".toCharArray();

   public static <C> C castOrNull(Object var0, Class<C> var1) {
      return (C)(var1.isAssignableFrom(var0.getClass()) ? var0 : null);
   }

   public static int compareInts(int var0, int var1) {
      if (var0 < var1) {
         return -1;
      } else {
         return var0 == var1 ? 0 : 1;
      }
   }

   public static int compareLongs(long var0, long var2) {
      long var5;
      int var4 = (var5 = var0 - var2) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (var4 < 0) {
         return -1;
      } else {
         return var4 == 0 ? 0 : 1;
      }
   }

   public static String doubleToHashString(double var0) {
      StringBuilder var6 = new StringBuilder(16);
      long var4 = Double.doubleToLongBits(var0);

      for (int var2 = 7; var2 >= 0; var2--) {
         int var3 = (int)(var4 >>> var2 * 8 & 255L);
         char[] var7 = HEX_CHARACTERS;
         var6.append(var7[var3 >> 4 & 15]);
         var6.append(var7[var3 & 15]);
      }

      return var6.toString();
   }

   public static boolean equals(Object var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else {
         return var0 != null && var1 != null ? var0.equals(var1) : false;
      }
   }

   private static String extractPathString(String var0) {
      int var1 = var0.indexOf("//");
      if (var1 != -1) {
         var0 = var0.substring(var1 + 2);
         int var2 = var0.indexOf("/");
         if (var2 != -1) {
            var1 = var0.indexOf("?");
            return var1 != -1 ? var0.substring(var2 + 1, var1) : var0.substring(var2 + 1);
         } else {
            return "";
         }
      } else {
         throw new DatabaseException("Firebase Database URL is missing URL scheme");
      }
   }

   public static <C> C getOrNull(Object var0, String var1, Class<C> var2) {
      if (var0 == null) {
         return null;
      } else {
         var0 = castOrNull(var0, Map.class).get(var1);
         return var0 != null ? castOrNull(var0, var2) : null;
      }
   }

   public static void hardAssert(boolean var0) {
      hardAssert(var0, "");
   }

   public static void hardAssert(boolean var0, String var1) {
      if (!var0) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Assertion failed: ");
         var2.append(var1);
         Log.w("FirebaseDatabase", var2.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static ParsedUrl parseUrl(String var0) throws DatabaseException {
      Exception var10000;
      label87: {
         Uri var5;
         String var6;
         try {
            var5 = Uri.parse(var0);
            var6 = var5.getScheme();
         } catch (Exception var19) {
            var10000 = var19;
            boolean var10001 = false;
            break label87;
         }

         label84:
         if (var6 != null) {
            String var7;
            try {
               var7 = var5.getHost();
            } catch (Exception var17) {
               var10000 = var17;
               boolean var29 = false;
               break label84;
            }

            label78:
            if (var7 != null) {
               String var4;
               try {
                  var4 = var5.getQueryParameter("ns");
               } catch (Exception var15) {
                  var10000 = var15;
                  boolean var30 = false;
                  break label78;
               }

               boolean var2 = false;
               String var3 = var4;
               if (var4 == null) {
                  try {
                     var3 = var7.split("\\.", -1)[0].toLowerCase(Locale.US);
                  } catch (Exception var14) {
                     var10000 = var14;
                     boolean var31 = false;
                     break label78;
                  }
               }

               int var1;
               try {
                  var24 = new RepoInfo();
                  var24.host = var7.toLowerCase(Locale.US);
                  var1 = var5.getPort();
               } catch (Exception var13) {
                  var10000 = var13;
                  boolean var32 = false;
                  break label78;
               }

               if (var1 != -1) {
                  label62: {
                     label61: {
                        try {
                           if (var6.equals("https")) {
                              break label61;
                           }
                        } catch (Exception var12) {
                           var10000 = var12;
                           boolean var33 = false;
                           break label78;
                        }

                        try {
                           if (!var6.equals("wss")) {
                              break label62;
                           }
                        } catch (Exception var11) {
                           var10000 = var11;
                           boolean var34 = false;
                           break label78;
                        }
                     }

                     var2 = true;
                  }

                  try {
                     var24.secure = var2;
                     StringBuilder var26 = new StringBuilder();
                     var26.append(var24.host);
                     var26.append(":");
                     var26.append(var1);
                     var24.host = var26.toString();
                  } catch (Exception var10) {
                     var10000 = var10;
                     boolean var35 = false;
                     break label78;
                  }
               } else {
                  try {
                     var24.secure = true;
                  } catch (Exception var9) {
                     var10000 = var9;
                     boolean var36 = false;
                     break label78;
                  }
               }

               try {
                  var24.internalHost = var24.host;
                  var24.namespace = var3;
                  var3 = extractPathString(var0).replace("+", " ");
                  Validation.validateRootPathString(var3);
                  ParsedUrl var27 = new ParsedUrl();
                  Path var28 = new Path(var3);
                  var27.path = var28;
                  var27.repoInfo = var24;
                  return var27;
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var37 = false;
               }
            } else {
               try {
                  IllegalArgumentException var21 = new IllegalArgumentException("Database URL does not specify a valid host");
                  throw var21;
               } catch (Exception var16) {
                  var10000 = var16;
                  boolean var38 = false;
               }
            }
         } else {
            try {
               IllegalArgumentException var23 = new IllegalArgumentException("Database URL does not specify a URL scheme");
               throw var23;
            } catch (Exception var18) {
               var10000 = var18;
               boolean var39 = false;
            }
         }
      }

      Exception var25 = var10000;
      StringBuilder var22 = new StringBuilder();
      var22.append("Invalid Firebase Database url specified: ");
      var22.append(var0);
      throw new DatabaseException(var22.toString(), var25);
   }

   public static String sha1HexDigest(String var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA-1");
         var1.update(var0.getBytes("UTF-8"));
         return Base64.encodeToString(var1.digest(), 2);
      } catch (NoSuchAlgorithmException var2) {
         throw new RuntimeException("Missing SHA-1 MessageDigest provider.", var2);
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException("UTF-8 encoding is required for Firebase Database to run!");
      }
   }

   public static String stringHashV2Representation(String var0) {
      String var1;
      if (var0.indexOf(92) != -1) {
         var1 = var0.replace("\\", "\\\\");
      } else {
         var1 = var0;
      }

      String var2 = var1;
      if (var0.indexOf(34) != -1) {
         var2 = var1.replace("\"", "\\\"");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append('"');
      var3.append(var2);
      var3.append('"');
      return var3.toString();
   }

   public static Integer tryParseInt(String var0) {
      if (var0.length() <= 11 && var0.length() != 0) {
         int var1 = 0;
         char var3 = var0.charAt(0);
         boolean var2 = true;
         if (var3 == '-') {
            if (var0.length() == 1) {
               return null;
            }

            var1 = 1;
         } else {
            var2 = false;
         }

         long var4;
         for (var4 = 0L; var1 < var0.length(); var1++) {
            var3 = var0.charAt(var1);
            if (var3 < '0' || var3 > '9') {
               return null;
            }

            var4 = var4 * 10L + (long)(var3 - '0');
         }

         if (var2) {
            var4 = -var4;
            return var4 < -2147483648L ? null : (int)var4;
         } else {
            return var4 > 2147483647L ? null : (int)var4;
         }
      } else {
         return null;
      }
   }

   public static Pair<Task<Void>, DatabaseReference.CompletionListener> wrapOnComplete(DatabaseReference.CompletionListener var0) {
      if (var0 == null) {
         TaskCompletionSource var2 = new TaskCompletionSource();
         DatabaseReference.CompletionListener var1 = new DatabaseReference.CompletionListener(var2) {
            final TaskCompletionSource val$source;

            {
               this.val$source = var1;
            }

            @Override
            public void onComplete(DatabaseError var1, DatabaseReference var2) {
               if (var1 != null) {
                  this.val$source.setException(var1.toException());
               } else {
                  this.val$source.setResult(null);
               }
            }
         };
         return new Pair<>(var2.getTask(), var1);
      } else {
         return new Pair<>(null, var0);
      }
   }
}
