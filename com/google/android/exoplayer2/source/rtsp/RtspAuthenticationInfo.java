package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

final class RtspAuthenticationInfo {
   private static final String ALGORITHM = "MD5";
   public static final int BASIC = 1;
   public static final int DIGEST = 2;
   private static final String DIGEST_FORMAT = "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"";
   private static final String DIGEST_FORMAT_WITH_OPAQUE = "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"";
   public final int authenticationMechanism;
   public final String nonce;
   public final String opaque;
   public final String realm;

   public RtspAuthenticationInfo(int var1, String var2, String var3, String var4) {
      this.authenticationMechanism = var1;
      this.realm = var2;
      this.nonce = var3;
      this.opaque = var4;
   }

   private String getBasicAuthorizationHeaderValue(RtspMessageUtil.RtspAuthUserInfo var1) {
      String var2 = var1.username;
      String var4 = var1.password;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 1 + String.valueOf(var4).length());
      var3.append(var2);
      var3.append(":");
      var3.append(var4);
      return Base64.encodeToString(RtspMessageUtil.getStringBytes(var3.toString()), 0);
   }

   private String getDigestAuthorizationHeaderValue(RtspMessageUtil.RtspAuthUserInfo var1, Uri var2, int var3) throws ParserException {
      try {
         MessageDigest var6 = MessageDigest.getInstance("MD5");
         String var7 = RtspMessageUtil.toMethodString(var3);
         String var8 = var1.username;
         String var10 = this.realm;
         String var11 = var1.password;
         var3 = String.valueOf(var8).length();
         int var4 = String.valueOf(var10).length();
         int var5 = String.valueOf(var11).length();
         StringBuilder var9 = new StringBuilder(var3 + 2 + var4 + var5);
         var9.append(var8);
         var9.append(":");
         var9.append(var10);
         var9.append(":");
         var9.append(var11);
         var8 = Util.toHexString(var6.digest(RtspMessageUtil.getStringBytes(var9.toString())));
         var10 = String.valueOf(var2);
         var3 = String.valueOf(var7).length();
         var4 = String.valueOf(var10).length();
         var9 = new StringBuilder(var3 + 1 + var4);
         var9.append(var7);
         var9.append(":");
         var9.append(var10);
         var7 = Util.toHexString(var6.digest(RtspMessageUtil.getStringBytes(var9.toString())));
         String var23 = this.nonce;
         var5 = String.valueOf(var8).length();
         var4 = String.valueOf(var23).length();
         var3 = String.valueOf(var7).length();
         StringBuilder var25 = new StringBuilder(var5 + 2 + var4 + var3);
         var25.append(var8);
         var25.append(":");
         var25.append(var23);
         var25.append(":");
         var25.append(var7);
         String var19 = Util.toHexString(var6.digest(RtspMessageUtil.getStringBytes(var25.toString())));
         return this.opaque.isEmpty()
            ? Util.formatInvariant(
               "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"",
               new Object[]{var1.username, this.realm, this.nonce, var2, var19}
            )
            : Util.formatInvariant(
               "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"",
               new Object[]{var1.username, this.realm, this.nonce, var2, var19, this.opaque}
            );
      } catch (NoSuchAlgorithmException var12) {
         throw ParserException.createForManifestWithUnsupportedFeature(null, var12);
      }
   }

   public String getAuthorizationHeaderValue(RtspMessageUtil.RtspAuthUserInfo var1, Uri var2, int var3) throws ParserException {
      int var4 = this.authenticationMechanism;
      if (var4 != 1) {
         if (var4 == 2) {
            return this.getDigestAuthorizationHeaderValue(var1, var2, var3);
         } else {
            throw ParserException.createForManifestWithUnsupportedFeature(null, new UnsupportedOperationException());
         }
      } else {
         return this.getBasicAuthorizationHeaderValue(var1);
      }
   }
}
