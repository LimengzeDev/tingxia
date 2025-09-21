package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

public final class FirebaseOptions {
   private static final String API_KEY_RESOURCE_NAME = "google_api_key";
   private static final String APP_ID_RESOURCE_NAME = "google_app_id";
   private static final String DATABASE_URL_RESOURCE_NAME = "firebase_database_url";
   private static final String GA_TRACKING_ID_RESOURCE_NAME = "ga_trackingId";
   private static final String GCM_SENDER_ID_RESOURCE_NAME = "gcm_defaultSenderId";
   private static final String PROJECT_ID_RESOURCE_NAME = "project_id";
   private static final String STORAGE_BUCKET_RESOURCE_NAME = "google_storage_bucket";
   private final String apiKey;
   private final String applicationId;
   private final String databaseUrl;
   private final String gaTrackingId;
   private final String gcmSenderId;
   private final String projectId;
   private final String storageBucket;

   private FirebaseOptions(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      Preconditions.checkState(Strings.isEmptyOrWhitespace(var1) ^ true, "ApplicationId must be set.");
      this.applicationId = var1;
      this.apiKey = var2;
      this.databaseUrl = var3;
      this.gaTrackingId = var4;
      this.gcmSenderId = var5;
      this.storageBucket = var6;
      this.projectId = var7;
   }

   public static FirebaseOptions fromResource(Context var0) {
      StringResourceValueReader var1 = new StringResourceValueReader(var0);
      String var2 = var1.getString("google_app_id");
      return TextUtils.isEmpty(var2)
         ? null
         : new FirebaseOptions(
            var2,
            var1.getString("google_api_key"),
            var1.getString("firebase_database_url"),
            var1.getString("ga_trackingId"),
            var1.getString("gcm_defaultSenderId"),
            var1.getString("google_storage_bucket"),
            var1.getString("project_id")
         );
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FirebaseOptions;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (Objects.equal(this.applicationId, var1.applicationId)) {
            var2 = var3;
            if (Objects.equal(this.apiKey, var1.apiKey)) {
               var2 = var3;
               if (Objects.equal(this.databaseUrl, var1.databaseUrl)) {
                  var2 = var3;
                  if (Objects.equal(this.gaTrackingId, var1.gaTrackingId)) {
                     var2 = var3;
                     if (Objects.equal(this.gcmSenderId, var1.gcmSenderId)) {
                        var2 = var3;
                        if (Objects.equal(this.storageBucket, var1.storageBucket)) {
                           var2 = var3;
                           if (Objects.equal(this.projectId, var1.projectId)) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   public String getApiKey() {
      return this.apiKey;
   }

   public String getApplicationId() {
      return this.applicationId;
   }

   public String getDatabaseUrl() {
      return this.databaseUrl;
   }

   public String getGaTrackingId() {
      return this.gaTrackingId;
   }

   public String getGcmSenderId() {
      return this.gcmSenderId;
   }

   public String getProjectId() {
      return this.projectId;
   }

   public String getStorageBucket() {
      return this.storageBucket;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this)
         .add("applicationId", this.applicationId)
         .add("apiKey", this.apiKey)
         .add("databaseUrl", this.databaseUrl)
         .add("gcmSenderId", this.gcmSenderId)
         .add("storageBucket", this.storageBucket)
         .add("projectId", this.projectId)
         .toString();
   }

   public static final class Builder {
      private String apiKey;
      private String applicationId;
      private String databaseUrl;
      private String gaTrackingId;
      private String gcmSenderId;
      private String projectId;
      private String storageBucket;

      public Builder() {
      }

      public Builder(FirebaseOptions var1) {
         this.applicationId = var1.applicationId;
         this.apiKey = var1.apiKey;
         this.databaseUrl = var1.databaseUrl;
         this.gaTrackingId = var1.gaTrackingId;
         this.gcmSenderId = var1.gcmSenderId;
         this.storageBucket = var1.storageBucket;
         this.projectId = var1.projectId;
      }

      public FirebaseOptions build() {
         return new FirebaseOptions(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
      }

      public FirebaseOptions.Builder setApiKey(String var1) {
         this.apiKey = Preconditions.checkNotEmpty(var1, "ApiKey must be set.");
         return this;
      }

      public FirebaseOptions.Builder setApplicationId(String var1) {
         this.applicationId = Preconditions.checkNotEmpty(var1, "ApplicationId must be set.");
         return this;
      }

      public FirebaseOptions.Builder setDatabaseUrl(String var1) {
         this.databaseUrl = var1;
         return this;
      }

      public FirebaseOptions.Builder setGaTrackingId(String var1) {
         this.gaTrackingId = var1;
         return this;
      }

      public FirebaseOptions.Builder setGcmSenderId(String var1) {
         this.gcmSenderId = var1;
         return this;
      }

      public FirebaseOptions.Builder setProjectId(String var1) {
         this.projectId = var1;
         return this;
      }

      public FirebaseOptions.Builder setStorageBucket(String var1) {
         this.storageBucket = var1;
         return this;
      }
   }
}
