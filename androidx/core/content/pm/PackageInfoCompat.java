package androidx.core.content.pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PackageInfoCompat {
   private PackageInfoCompat() {
   }

   private static boolean byteArrayContains(byte[][] var0, byte[] var1) {
      int var3 = var0.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (Arrays.equals(var1, var0[var2])) {
            return true;
         }
      }

      return false;
   }

   private static byte[] computeSHA256Digest(byte[] var0) {
      try {
         return MessageDigest.getInstance("SHA256").digest(var0);
      } catch (NoSuchAlgorithmException var1) {
         throw new RuntimeException("Device doesn't support SHA256 cert checking", var1);
      }
   }

   public static long getLongVersionCode(PackageInfo var0) {
      return VERSION.SDK_INT >= 28 ? var0.getLongVersionCode() : (long)var0.versionCode;
   }

   public static List<Signature> getSignatures(PackageManager var0, String var1) throws NameNotFoundException {
      Signature[] var3;
      if (VERSION.SDK_INT >= 28) {
         SigningInfo var2 = var0.getPackageInfo(var1, 134217728).signingInfo;
         if (PackageInfoCompat.Api28Impl.hasMultipleSigners(var2)) {
            var3 = PackageInfoCompat.Api28Impl.getApkContentsSigners(var2);
         } else {
            var3 = PackageInfoCompat.Api28Impl.getSigningCertificateHistory(var2);
         }
      } else {
         var3 = var0.getPackageInfo(var1, 64).signatures;
      }

      return var3 == null ? Collections.emptyList() : Arrays.asList(var3);
   }

   public static boolean hasSignatures(PackageManager var0, String var1, Map<byte[], Integer> var2, boolean var3) throws NameNotFoundException {
      if (var2.isEmpty()) {
         return false;
      } else {
         Set var6 = var2.keySet();

         for (byte[] var5 : var6) {
            if (var5 == null) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Cert byte array cannot be null when verifying ");
               var10.append(var1);
               throw new IllegalArgumentException(var10.toString());
            }

            Integer var19 = (Integer)var2.get(var5);
            if (var19 == null) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Type must be specified for cert when verifying ");
               var9.append(var1);
               throw new IllegalArgumentException(var9.toString());
            }

            int var4 = var19;
            if (var4 != 0 && var4 != 1) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Unsupported certificate type ");
               var8.append(var19);
               var8.append(" when verifying ");
               var8.append(var1);
               throw new IllegalArgumentException(var8.toString());
            }
         }

         List var20 = getSignatures(var0, var1);
         if (!var3 && VERSION.SDK_INT >= 28) {
            for (byte[] var23 : var6) {
               if (!PackageInfoCompat.Api28Impl.hasSigningCertificate(var0, var1, var23, (Integer)var2.get(var23))) {
                  return false;
               }
            }

            return true;
         } else {
            if (var20.size() != 0 && var2.size() <= var20.size() && (!var3 || var2.size() == var20.size())) {
               var3 = var2.containsValue(1);
               byte[][] var11 = null;
               if (var3) {
                  byte[][] var13 = new byte[var20.size()][];
                  int var17 = 0;

                  while (true) {
                     var11 = var13;
                     if (var17 >= var20.size()) {
                        break;
                     }

                     var13[var17] = computeSHA256Digest(((Signature)var20.get(var17)).toByteArray());
                     var17++;
                  }
               }

               Iterator var14 = var6.iterator();
               if (var14.hasNext()) {
                  byte[] var22 = (byte[])var14.next();
                  Integer var15 = (Integer)var2.get(var22);
                  int var18 = var15;
                  if (var18 != 0) {
                     if (var18 != 1) {
                        StringBuilder var12 = new StringBuilder();
                        var12.append("Unsupported certificate type ");
                        var12.append(var15);
                        throw new IllegalArgumentException(var12.toString());
                     }

                     if (!byteArrayContains(var11, var22)) {
                        return false;
                     }
                  } else if (!var20.contains(new Signature(var22))) {
                     return false;
                  }

                  return true;
               }
            }

            return false;
         }
      }
   }

   private static class Api28Impl {
      static Signature[] getApkContentsSigners(SigningInfo var0) {
         return var0.getApkContentsSigners();
      }

      static Signature[] getSigningCertificateHistory(SigningInfo var0) {
         return var0.getSigningCertificateHistory();
      }

      static boolean hasMultipleSigners(SigningInfo var0) {
         return var0.hasMultipleSigners();
      }

      static boolean hasSigningCertificate(PackageManager var0, String var1, byte[] var2, int var3) {
         return var0.hasSigningCertificate(var1, var2, var3);
      }
   }
}
