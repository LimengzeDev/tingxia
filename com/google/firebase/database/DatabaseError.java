package com.google.firebase.database;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class DatabaseError {
   public static final int DATA_STALE = -1;
   public static final int DISCONNECTED = -4;
   public static final int EXPIRED_TOKEN = -6;
   public static final int INVALID_TOKEN = -7;
   public static final int MAX_RETRIES = -8;
   public static final int NETWORK_ERROR = -24;
   public static final int OPERATION_FAILED = -2;
   public static final int OVERRIDDEN_BY_SET = -9;
   public static final int PERMISSION_DENIED = -3;
   public static final int UNAVAILABLE = -10;
   public static final int UNKNOWN_ERROR = -999;
   public static final int USER_CODE_EXCEPTION = -11;
   public static final int WRITE_CANCELED = -25;
   private static final Map<String, Integer> errorCodes;
   private static final Map<Integer, String> errorReasons;
   private final int code;
   private final String details;
   private final String message;

   static {
      HashMap var11 = new HashMap();
      errorReasons = var11;
      Integer var9 = -1;
      var11.put(var9, "The transaction needs to be run again with current data");
      Integer var1 = -2;
      var11.put(var1, "The server indicated that this operation failed");
      Integer var2 = -3;
      var11.put(var2, "This client does not have permission to perform this operation");
      Integer var6 = -4;
      var11.put(var6, "The operation had to be aborted due to a network disconnect");
      Integer var7 = -6;
      var11.put(var7, "The supplied auth token has expired");
      Integer var3 = -7;
      var11.put(var3, "The supplied auth token was invalid");
      Integer var0 = -8;
      var11.put(var0, "The transaction had too many retries");
      Integer var10 = -9;
      var11.put(var10, "The transaction was overridden by a subsequent set");
      Integer var8 = -10;
      var11.put(var8, "The service is unavailable");
      var11.put(-11, "User code called from the Firebase Database runloop threw an exception:\n");
      Integer var4 = -24;
      var11.put(var4, "The operation could not be performed due to a network error");
      Integer var5 = -25;
      var11.put(var5, "The write was canceled by the user.");
      var11.put(-999, "An unknown error occurred");
      var11 = new HashMap();
      errorCodes = var11;
      var11.put("datastale", var9);
      var11.put("failure", var1);
      var11.put("permission_denied", var2);
      var11.put("disconnected", var6);
      var11.put("expired_token", var7);
      var11.put("invalid_token", var3);
      var11.put("maxretries", var0);
      var11.put("overriddenbyset", var10);
      var11.put("unavailable", var8);
      var11.put("network_error", var4);
      var11.put("write_canceled", var5);
   }

   private DatabaseError(int var1, String var2) {
      this(var1, var2, null);
   }

   private DatabaseError(int var1, String var2, String var3) {
      this.code = var1;
      this.message = var2;
      var2 = var3;
      if (var3 == null) {
         var2 = "";
      }

      this.details = var2;
   }

   public static DatabaseError fromCode(int var0) {
      Map var1 = errorReasons;
      if (var1.containsKey(var0)) {
         return new DatabaseError(var0, (String)var1.get(var0), null);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid Firebase Database error code: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static DatabaseError fromException(Throwable var0) {
      StringWriter var1 = new StringWriter();
      var0.printStackTrace(new PrintWriter(var1));
      StringBuilder var2 = new StringBuilder();
      var2.append(errorReasons.get(-11));
      var2.append(var1.toString());
      return new DatabaseError(-11, var2.toString());
   }

   public static DatabaseError fromStatus(String var0) {
      return fromStatus(var0, null);
   }

   public static DatabaseError fromStatus(String var0, String var1) {
      return fromStatus(var0, var1, null);
   }

   public static DatabaseError fromStatus(String var0, String var1, String var2) {
      Integer var3 = errorCodes.get(var0.toLowerCase(Locale.US));
      Integer var4 = var3;
      if (var3 == null) {
         var4 = -999;
      }

      String var5 = var1;
      if (var1 == null) {
         var5 = errorReasons.get(var4);
      }

      return new DatabaseError(var4, var5, var2);
   }

   public int getCode() {
      return this.code;
   }

   public String getDetails() {
      return this.details;
   }

   public String getMessage() {
      return this.message;
   }

   public DatabaseException toException() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Firebase Database error: ");
      var1.append(this.message);
      return new DatabaseException(var1.toString());
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DatabaseError: ");
      var1.append(this.message);
      return var1.toString();
   }
}
