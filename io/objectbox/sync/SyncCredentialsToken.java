package io.objectbox.sync;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import javax.annotation.Nullable;

public class SyncCredentialsToken extends SyncCredentials {
   private volatile boolean cleared;
   @Nullable
   private byte[] token;
   private final SyncCredentials.CredentialsType type;

   SyncCredentialsToken(SyncCredentials.CredentialsType var1) {
      this.type = var1;
      this.token = null;
   }

   SyncCredentialsToken(SyncCredentials.CredentialsType var1, String var2) {
      this(var1, asUtf8Bytes(var2));
   }

   SyncCredentialsToken(SyncCredentials.CredentialsType var1, byte[] var2) {
      this(var1);
      if (var2 != null && var2.length != 0) {
         this.token = var2;
      } else {
         throw new IllegalArgumentException("Token must not be empty");
      }
   }

   private static byte[] asUtf8Bytes(String var0) {
      try {
         return var0.getBytes("UTF-8");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException(var1);
      }
   }

   public void clear() {
      this.cleared = true;
      byte[] var1 = this.token;
      if (var1 != null) {
         Arrays.fill(var1, (byte)0);
      }

      this.token = null;
   }

   @Nullable
   public byte[] getTokenBytes() {
      if (!this.cleared) {
         return this.token;
      } else {
         throw new IllegalStateException("Credentials already have been cleared");
      }
   }

   public long getTypeId() {
      return this.type.id;
   }
}
