package io.objectbox.sync;

public class SyncCredentials {
   SyncCredentials() {
   }

   public static SyncCredentials google(String var0) {
      return new SyncCredentialsToken(SyncCredentials.CredentialsType.GOOGLE, var0);
   }

   public static SyncCredentials none() {
      return new SyncCredentialsToken(SyncCredentials.CredentialsType.NONE);
   }

   public static SyncCredentials sharedSecret(String var0) {
      return new SyncCredentialsToken(SyncCredentials.CredentialsType.SHARED_SECRET, var0);
   }

   public static SyncCredentials sharedSecret(byte[] var0) {
      return new SyncCredentialsToken(SyncCredentials.CredentialsType.SHARED_SECRET, var0);
   }

   public static enum CredentialsType {
      GOOGLE,
      NONE,
      SHARED_SECRET;

      private static final SyncCredentials.CredentialsType[] $VALUES;
      public final long id;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         SyncCredentials.CredentialsType var1 = new SyncCredentials.CredentialsType(1L);
         NONE = var1;
         SyncCredentials.CredentialsType var2 = new SyncCredentials.CredentialsType(2L);
         SHARED_SECRET = var2;
         SyncCredentials.CredentialsType var0 = new SyncCredentials.CredentialsType(3L);
         GOOGLE = var0;
         $VALUES = new SyncCredentials.CredentialsType[]{var1, var2, var0};
      }

      private CredentialsType(long var3) {
         this.id = var3;
      }
   }
}
