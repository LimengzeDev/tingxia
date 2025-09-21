package com.google.firebase.database.connection;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.connection.util.RetryHelper;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import com.google.firebase.database.util.GAuthToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class PersistentConnectionImpl implements Connection.Delegate, PersistentConnection {
   private static final String IDLE_INTERRUPT_REASON = "connection_idle";
   private static final long IDLE_TIMEOUT = 60000L;
   private static final String INVALID_APP_CHECK_TOKEN = "Invalid appcheck token";
   private static final long INVALID_TOKEN_THRESHOLD = 3L;
   private static final String REQUEST_ACTION = "a";
   private static final String REQUEST_ACTION_APPCHECK = "appcheck";
   private static final String REQUEST_ACTION_AUTH = "auth";
   private static final String REQUEST_ACTION_GAUTH = "gauth";
   private static final String REQUEST_ACTION_GET = "g";
   private static final String REQUEST_ACTION_MERGE = "m";
   private static final String REQUEST_ACTION_ONDISCONNECT_CANCEL = "oc";
   private static final String REQUEST_ACTION_ONDISCONNECT_MERGE = "om";
   private static final String REQUEST_ACTION_ONDISCONNECT_PUT = "o";
   private static final String REQUEST_ACTION_PUT = "p";
   private static final String REQUEST_ACTION_QUERY = "q";
   private static final String REQUEST_ACTION_QUERY_UNLISTEN = "n";
   private static final String REQUEST_ACTION_STATS = "s";
   private static final String REQUEST_ACTION_UNAPPCHECK = "unappcheck";
   private static final String REQUEST_ACTION_UNAUTH = "unauth";
   private static final String REQUEST_APPCHECK_TOKEN = "token";
   private static final String REQUEST_AUTHVAR = "authvar";
   private static final String REQUEST_COMPOUND_HASH = "ch";
   private static final String REQUEST_COMPOUND_HASH_HASHES = "hs";
   private static final String REQUEST_COMPOUND_HASH_PATHS = "ps";
   private static final String REQUEST_COUNTERS = "c";
   private static final String REQUEST_CREDENTIAL = "cred";
   private static final String REQUEST_DATA_HASH = "h";
   private static final String REQUEST_DATA_PAYLOAD = "d";
   private static final String REQUEST_ERROR = "error";
   private static final String REQUEST_NUMBER = "r";
   private static final String REQUEST_PATH = "p";
   private static final String REQUEST_PAYLOAD = "b";
   private static final String REQUEST_QUERIES = "q";
   private static final String REQUEST_STATUS = "s";
   private static final String REQUEST_TAG = "t";
   private static final String RESPONSE_FOR_REQUEST = "b";
   private static final String SERVER_ASYNC_ACTION = "a";
   private static final String SERVER_ASYNC_APP_CHECK_REVOKED = "apc";
   private static final String SERVER_ASYNC_AUTH_REVOKED = "ac";
   private static final String SERVER_ASYNC_DATA_MERGE = "m";
   private static final String SERVER_ASYNC_DATA_RANGE_MERGE = "rm";
   private static final String SERVER_ASYNC_DATA_UPDATE = "d";
   private static final String SERVER_ASYNC_LISTEN_CANCELLED = "c";
   private static final String SERVER_ASYNC_PAYLOAD = "b";
   private static final String SERVER_ASYNC_SECURITY_DEBUG = "sd";
   private static final String SERVER_DATA_END_PATH = "e";
   private static final String SERVER_DATA_RANGE_MERGE = "m";
   private static final String SERVER_DATA_START_PATH = "s";
   private static final String SERVER_DATA_TAG = "t";
   private static final String SERVER_DATA_UPDATE_BODY = "d";
   private static final String SERVER_DATA_UPDATE_PATH = "p";
   private static final String SERVER_DATA_WARNINGS = "w";
   private static final String SERVER_KILL_INTERRUPT_REASON = "server_kill";
   private static final String SERVER_RESPONSE_DATA = "d";
   private static final long SUCCESSFUL_CONNECTION_ESTABLISHED_DELAY = 30000L;
   private static final String TOKEN_REFRESH_INTERRUPT_REASON = "token_refresh";
   private static long connectionIds;
   private String appCheckToken;
   private final ConnectionTokenProvider appCheckTokenProvider;
   private String authToken;
   private final ConnectionTokenProvider authTokenProvider;
   private String cachedHost;
   private PersistentConnectionImpl.ConnectionState connectionState;
   private final ConnectionContext context;
   private long currentGetTokenAttempt;
   private final PersistentConnection.Delegate delegate;
   private final ScheduledExecutorService executorService;
   private boolean firstConnection;
   private boolean forceAppCheckTokenRefresh;
   private boolean forceAuthTokenRefresh;
   private boolean hasOnDisconnects;
   private final HostInfo hostInfo;
   private ScheduledFuture<?> inactivityTimer;
   private HashSet<String> interruptReasons = new HashSet<>();
   private int invalidAppCheckTokenCount;
   private int invalidAuthTokenCount;
   private long lastConnectionEstablishedTime;
   private String lastSessionId;
   private long lastWriteTimestamp;
   private Map<PersistentConnectionImpl.QuerySpec, PersistentConnectionImpl.OutstandingListen> listens;
   private final LogWrapper logger;
   private List<PersistentConnectionImpl.OutstandingDisconnect> onDisconnectRequestQueue;
   private Map<Long, PersistentConnectionImpl.OutstandingGet> outstandingGets;
   private Map<Long, PersistentConnectionImpl.OutstandingPut> outstandingPuts;
   private long readCounter;
   private Connection realtime;
   private Map<Long, PersistentConnectionImpl.ConnectionRequestCallback> requestCBHash;
   private long requestCounter;
   private final RetryHelper retryHelper;
   private long writeCounter;

   public PersistentConnectionImpl(ConnectionContext var1, HostInfo var2, PersistentConnection.Delegate var3) {
      this.firstConnection = true;
      this.connectionState = PersistentConnectionImpl.ConnectionState.Disconnected;
      this.writeCounter = 0L;
      this.readCounter = 0L;
      this.requestCounter = 0L;
      this.currentGetTokenAttempt = 0L;
      this.invalidAuthTokenCount = 0;
      this.invalidAppCheckTokenCount = 0;
      this.inactivityTimer = null;
      this.delegate = var3;
      this.context = var1;
      ScheduledExecutorService var8 = var1.getExecutorService();
      this.executorService = var8;
      this.authTokenProvider = var1.getAuthTokenProvider();
      this.appCheckTokenProvider = var1.getAppCheckTokenProvider();
      this.hostInfo = var2;
      this.listens = new HashMap<>();
      this.requestCBHash = new HashMap<>();
      this.outstandingPuts = new HashMap<>();
      this.outstandingGets = new ConcurrentHashMap<>();
      this.onDisconnectRequestQueue = new ArrayList<>();
      this.retryHelper = new RetryHelper.Builder(var8, var1.getLogger(), "ConnectionRetryHelper")
         .withMinDelayAfterFailure(1000L)
         .withRetryExponent(1.3)
         .withMaxDelay(30000L)
         .withJitterFactor(0.7)
         .build();
      long var4 = (long)(connectionIds++);
      Logger var6 = var1.getLogger();
      StringBuilder var7 = new StringBuilder();
      var7.append("pc_");
      var7.append(var4);
      this.logger = new LogWrapper(var6, "PersistentConnection", var7.toString());
      this.lastSessionId = null;
      this.doIdleCheck();
   }

   private boolean canSendReads() {
      boolean var1;
      if (this.connectionState == PersistentConnectionImpl.ConnectionState.Connected) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean canSendWrites() {
      boolean var1;
      if (this.connectionState == PersistentConnectionImpl.ConnectionState.Connected) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void cancelSentTransactions() {
      ArrayList var2 = new ArrayList();
      Iterator var1 = this.outstandingPuts.entrySet().iterator();

      while (var1.hasNext()) {
         PersistentConnectionImpl.OutstandingPut var3 = (PersistentConnectionImpl.OutstandingPut)((Entry)var1.next()).getValue();
         if (var3.getRequest().containsKey("h") && var3.wasSent()) {
            var2.add(var3);
            var1.remove();
         }
      }

      var1 = var2.iterator();

      while (var1.hasNext()) {
         ((PersistentConnectionImpl.OutstandingPut)var1.next()).getOnComplete().onRequestResult("disconnected", null);
      }
   }

   private boolean connected() {
      boolean var1;
      if (this.connectionState != PersistentConnectionImpl.ConnectionState.Authenticating
         && this.connectionState != PersistentConnectionImpl.ConnectionState.Connected) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void doIdleCheck() {
      if (this.isIdle()) {
         ScheduledFuture var1 = this.inactivityTimer;
         if (var1 != null) {
            var1.cancel(false);
         }

         this.inactivityTimer = this.executorService.schedule(new Runnable(this) {
            final PersistentConnectionImpl this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.inactivityTimer = null;
               if (this.this$0.idleHasTimedOut()) {
                  this.this$0.interrupt("connection_idle");
               } else {
                  this.this$0.doIdleCheck();
               }
            }
         }, 60000L, TimeUnit.MILLISECONDS);
      } else if (this.isInterrupted("connection_idle")) {
         ConnectionUtils.hardAssert(this.isIdle() ^ true);
         this.resume("connection_idle");
      }
   }

   private Task<String> fetchAppCheckToken(boolean var1) {
      TaskCompletionSource var2 = new TaskCompletionSource();
      this.logger.debug("Trying to fetch app check token");
      this.appCheckTokenProvider.getToken(var1, new ConnectionTokenProvider.GetTokenCallback(this, var2) {
         final PersistentConnectionImpl this$0;
         final TaskCompletionSource val$taskCompletionSource;

         {
            this.this$0 = var1;
            this.val$taskCompletionSource = var2;
         }

         @Override
         public void onError(String var1) {
            this.val$taskCompletionSource.setException(new Exception(var1));
         }

         @Override
         public void onSuccess(String var1) {
            this.val$taskCompletionSource.setResult(var1);
         }
      });
      return var2.getTask();
   }

   private Task<String> fetchAuthToken(boolean var1) {
      TaskCompletionSource var2 = new TaskCompletionSource();
      this.logger.debug("Trying to fetch auth token");
      this.authTokenProvider.getToken(var1, new ConnectionTokenProvider.GetTokenCallback(this, var2) {
         final PersistentConnectionImpl this$0;
         final TaskCompletionSource val$taskCompletionSource;

         {
            this.this$0 = var1;
            this.val$taskCompletionSource = var2;
         }

         @Override
         public void onError(String var1) {
            this.val$taskCompletionSource.setException(new Exception(var1));
         }

         @Override
         public void onSuccess(String var1) {
            this.val$taskCompletionSource.setResult(var1);
         }
      });
      return var2.getTask();
   }

   private Map<String, Object> getPutObject(List<String> var1, Object var2, String var3) {
      HashMap var4 = new HashMap();
      var4.put("p", ConnectionUtils.pathToString(var1));
      var4.put("d", var2);
      if (var3 != null) {
         var4.put("h", var3);
      }

      return var4;
   }

   private void handleTimestamp(long var1) {
      if (this.logger.logsDebug()) {
         this.logger.debug("handling timestamp");
      }

      long var3 = System.currentTimeMillis();
      HashMap var5 = new HashMap();
      var5.put("serverTimeOffset", var1 - var3);
      this.delegate.onServerInfoUpdate(var5);
   }

   private boolean idleHasTimedOut() {
      long var2 = System.currentTimeMillis();
      boolean var1;
      if (this.isIdle() && var2 > this.lastWriteTimestamp + 60000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isIdle() {
      boolean var1;
      if (this.listens.isEmpty() && this.outstandingGets.isEmpty() && this.requestCBHash.isEmpty() && !this.hasOnDisconnects && this.outstandingPuts.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private long nextRequestNumber() {
      return (long)(this.requestCounter++);
   }

   private void onAppCheckRevoked(String var1, String var2) {
      LogWrapper var4 = this.logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("App check token revoked: ");
      var3.append(var1);
      var3.append(" (");
      var3.append(var2);
      var3.append(")");
      var4.debug(var3.toString());
      this.appCheckToken = null;
      this.forceAppCheckTokenRefresh = true;
   }

   private void onAuthRevoked(String var1, String var2) {
      LogWrapper var4 = this.logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Auth token revoked: ");
      var3.append(var1);
      var3.append(" (");
      var3.append(var2);
      var3.append(")");
      var4.debug(var3.toString());
      this.authToken = null;
      this.forceAuthTokenRefresh = true;
      this.delegate.onConnectionStatus(false);
      this.realtime.close();
   }

   private void onDataPush(String var1, Map<String, Object> var2) {
      if (this.logger.logsDebug()) {
         LogWrapper var5 = this.logger;
         StringBuilder var4 = new StringBuilder();
         var4.append("handleServerMessage: ");
         var4.append(var1);
         var4.append(" ");
         var4.append(var2);
         var5.debug(var4.toString());
      }

      if (var1.equals("d") || var1.equals("m")) {
         boolean var3 = var1.equals("m");
         var1 = (String)var2.get("p");
         StringBuilder var25 = (StringBuilder)var2.get("d");
         Long var21 = ConnectionUtils.longFromObject(var2.get("t"));
         if (!var3 || !(var25 instanceof Map) || ((Map)var25).size() != 0) {
            List var17 = ConnectionUtils.stringToPath(var1);
            this.delegate.onDataUpdate(var17, var25, var3, var21);
         } else if (this.logger.logsDebug()) {
            LogWrapper var22 = this.logger;
            var25 = new StringBuilder();
            var25.append("ignoring empty merge for path ");
            var25.append(var1);
            var22.debug(var25.toString());
         }
      } else if (var1.equals("rm")) {
         String var23 = (String)var2.get("p");
         List var27 = ConnectionUtils.stringToPath(var23);
         LogWrapper var11 = (LogWrapper)var2.get("d");
         Long var6 = ConnectionUtils.longFromObject(var2.get("t"));
         var11 = (List)var11;
         ArrayList var7 = new ArrayList();

         for (Map var9 : var11) {
            var11 = (String)var9.get("s");
            String var10 = (String)var9.get("e");
            List var18 = null;
            if (var11 != null) {
               var11 = ConnectionUtils.stringToPath((String)var11);
            } else {
               var11 = null;
            }

            if (var10 != null) {
               var18 = ConnectionUtils.stringToPath(var10);
            }

            var7.add(new RangeMerge((List<String>)var11, var18, var9.get("m")));
         }

         if (var7.isEmpty()) {
            if (this.logger.logsDebug()) {
               var11 = this.logger;
               StringBuilder var19 = new StringBuilder();
               var19.append("Ignoring empty range merge for path ");
               var19.append(var23);
               var11.debug(var19.toString());
            }
         } else {
            this.delegate.onRangeMergeUpdate(var27, var7, var6);
         }
      } else if (var1.equals("c")) {
         this.onListenRevoked(ConnectionUtils.stringToPath((String)var2.get("p")));
      } else if (var1.equals("ac")) {
         this.onAuthRevoked((String)var2.get("s"), (String)var2.get("d"));
      } else if (var1.equals("apc")) {
         this.onAppCheckRevoked((String)var2.get("s"), (String)var2.get("d"));
      } else if (var1.equals("sd")) {
         this.onSecurityDebugPacket(var2);
      } else if (this.logger.logsDebug()) {
         LogWrapper var24 = this.logger;
         StringBuilder var20 = new StringBuilder();
         var20.append("Unrecognized action from server: ");
         var20.append(var1);
         var24.debug(var20.toString());
      }
   }

   private void onListenRevoked(List<String> var1) {
      Collection var2 = this.removeListens(var1);
      if (var2 != null) {
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            ((PersistentConnectionImpl.OutstandingListen)var3.next()).resultCallback.onRequestResult("permission_denied", null);
         }
      }
   }

   private void onSecurityDebugPacket(Map<String, Object> var1) {
      this.logger.info((String)var1.get("msg"));
   }

   private void putInternal(String var1, List<String> var2, Object var3, String var4, RequestResultCallback var5) {
      Map var8 = this.getPutObject(var2, var3, var4);
      long var6 = (long)(this.writeCounter++);
      this.outstandingPuts.put(var6, new PersistentConnectionImpl.OutstandingPut(var1, var8, var5));
      if (this.canSendWrites()) {
         this.sendPut(var6);
      }

      this.lastWriteTimestamp = System.currentTimeMillis();
      this.doIdleCheck();
   }

   private PersistentConnectionImpl.OutstandingListen removeListen(PersistentConnectionImpl.QuerySpec var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("removing query ");
         var2.append(var1);
         var3.debug(var2.toString());
      }

      if (!this.listens.containsKey(var1)) {
         if (this.logger.logsDebug()) {
            LogWrapper var5 = this.logger;
            StringBuilder var6 = new StringBuilder();
            var6.append("Trying to remove listener for QuerySpec ");
            var6.append(var1);
            var6.append(" but no listener exists.");
            var5.debug(var6.toString());
         }

         return null;
      } else {
         PersistentConnectionImpl.OutstandingListen var4 = this.listens.get(var1);
         this.listens.remove(var1);
         this.doIdleCheck();
         return var4;
      }
   }

   private Collection<PersistentConnectionImpl.OutstandingListen> removeListens(List<String> var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("removing all listens at path ");
         var2.append(var1);
         var3.debug(var2.toString());
      }

      ArrayList var7 = new ArrayList();

      for (Entry var5 : this.listens.entrySet()) {
         PersistentConnectionImpl.QuerySpec var4 = (PersistentConnectionImpl.QuerySpec)var5.getKey();
         PersistentConnectionImpl.OutstandingListen var10 = (PersistentConnectionImpl.OutstandingListen)var5.getValue();
         if (var4.path.equals(var1)) {
            var7.add(var10);
         }
      }

      for (PersistentConnectionImpl.OutstandingListen var9 : var7) {
         this.listens.remove(var9.getQuery());
      }

      this.doIdleCheck();
      return var7;
   }

   private void restoreState() {
      boolean var1;
      if (this.connectionState == PersistentConnectionImpl.ConnectionState.Connected) {
         var1 = true;
      } else {
         var1 = false;
      }

      ConnectionUtils.hardAssert(var1, "Should be connected if we're restoring state, but we are: %s", this.connectionState);
      if (this.logger.logsDebug()) {
         this.logger.debug("Restoring outstanding listens");
      }

      for (PersistentConnectionImpl.OutstandingListen var5 : this.listens.values()) {
         if (this.logger.logsDebug()) {
            LogWrapper var2 = this.logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("Restoring listen ");
            var4.append(var5.getQuery());
            var2.debug(var4.toString());
         }

         this.sendListen(var5);
      }

      if (this.logger.logsDebug()) {
         this.logger.debug("Restoring writes.");
      }

      ArrayList var6 = new ArrayList<>(this.outstandingPuts.keySet());
      Collections.sort(var6);
      Iterator var7 = var6.iterator();

      while (var7.hasNext()) {
         this.sendPut((Long)var7.next());
      }

      for (PersistentConnectionImpl.OutstandingDisconnect var8 : this.onDisconnectRequestQueue) {
         this.sendOnDisconnect(var8.getAction(), var8.getPath(), var8.getData(), var8.getOnComplete());
      }

      this.onDisconnectRequestQueue.clear();
      if (this.logger.logsDebug()) {
         this.logger.debug("Restoring reads.");
      }

      var6 = new ArrayList<>(this.outstandingGets.keySet());
      Collections.sort(var6);
      Iterator var10 = var6.iterator();

      while (var10.hasNext()) {
         this.sendGet((Long)var10.next());
      }
   }

   private void restoreTokens() {
      if (this.logger.logsDebug()) {
         this.logger.debug("calling restore tokens");
      }

      boolean var1;
      if (this.connectionState == PersistentConnectionImpl.ConnectionState.Connecting) {
         var1 = true;
      } else {
         var1 = false;
      }

      ConnectionUtils.hardAssert(var1, "Wanted to restore tokens, but was in wrong state: %s", this.connectionState);
      if (this.authToken != null) {
         if (this.logger.logsDebug()) {
            this.logger.debug("Restoring auth.");
         }

         this.connectionState = PersistentConnectionImpl.ConnectionState.Authenticating;
         this.sendAuthAndRestoreState();
      } else {
         if (this.logger.logsDebug()) {
            this.logger.debug("Not restoring auth because auth token is null.");
         }

         this.connectionState = PersistentConnectionImpl.ConnectionState.Connected;
         this.sendAppCheckTokenHelper(true);
      }
   }

   private void sendAction(String var1, Map<String, Object> var2, PersistentConnectionImpl.ConnectionRequestCallback var3) {
      this.sendSensitive(var1, false, var2, var3);
   }

   private void sendAppCheckTokenHelper(boolean var1) {
      if (this.appCheckToken == null) {
         this.restoreState();
      } else {
         ConnectionUtils.hardAssert(this.connected(), "Must be connected to send auth, but was: %s", this.connectionState);
         if (this.logger.logsDebug()) {
            this.logger.debug("Sending app check.");
         }

         PersistentConnectionImpl$$ExternalSyntheticLambda3 var2 = new PersistentConnectionImpl$$ExternalSyntheticLambda3(this, var1);
         HashMap var3 = new HashMap();
         if (this.appCheckToken != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         ConnectionUtils.hardAssert(var1, "App check token must be set!");
         var3.put("token", this.appCheckToken);
         this.sendSensitive("appcheck", true, var3, var2);
      }
   }

   private void sendAuthAndRestoreState() {
      this.sendAuthHelper(true);
   }

   private void sendAuthHelper(boolean var1) {
      ConnectionUtils.hardAssert(this.connected(), "Must be connected to send auth, but was: %s", this.connectionState);
      if (this.logger.logsDebug()) {
         this.logger.debug("Sending auth.");
      }

      PersistentConnectionImpl.ConnectionRequestCallback var3 = new PersistentConnectionImpl.ConnectionRequestCallback(this, var1) {
         final PersistentConnectionImpl this$0;
         final boolean val$restoreStateAfterComplete;

         {
            this.this$0 = var1;
            this.val$restoreStateAfterComplete = var2;
         }

         @Override
         public void onResponse(Map<String, Object> var1) {
            String var2 = (String)var1.get("s");
            if (var2.equals("ok")) {
               this.this$0.connectionState = PersistentConnectionImpl.ConnectionState.Connected;
               this.this$0.invalidAuthTokenCount = 0;
               this.this$0.sendAppCheckTokenHelper(this.val$restoreStateAfterComplete);
            } else {
               this.this$0.authToken = null;
               this.this$0.forceAuthTokenRefresh = true;
               this.this$0.delegate.onConnectionStatus(false);
               String var3 = (String)var1.get("d");
               LogWrapper var5 = this.this$0.logger;
               StringBuilder var4 = new StringBuilder();
               var4.append("Authentication failed: ");
               var4.append(var2);
               var4.append(" (");
               var4.append(var3);
               var4.append(")");
               var5.debug(var4.toString());
               this.this$0.realtime.close();
               if (var2.equals("invalid_token")) {
                  this.this$0.invalidAuthTokenCount++;
                  if ((long)this.this$0.invalidAuthTokenCount >= 3L) {
                     this.this$0.retryHelper.setMaxDelay();
                     this.this$0
                        .logger
                        .warn(
                           "Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/."
                        );
                  }
               }
            }
         }
      };
      HashMap var4 = new HashMap();
      GAuthToken var2 = GAuthToken.tryParseFromString(this.authToken);
      if (var2 != null) {
         var4.put("cred", var2.getToken());
         if (var2.getAuth() != null) {
            var4.put("authvar", var2.getAuth());
         }

         this.sendSensitive("gauth", true, var4, var3);
      } else {
         var4.put("cred", this.authToken);
         this.sendSensitive("auth", true, var4, var3);
      }
   }

   private void sendConnectStats() {
      HashMap var2 = new HashMap();
      boolean var1 = this.context.isPersistenceEnabled();
      Integer var4 = 1;
      if (var1) {
         var2.put("persistence.android.enabled", var4);
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("sdk.android.");
      var3.append(this.context.getClientSdkVersion().replace('.', '-'));
      var2.put(var3.toString(), var4);
      if (this.logger.logsDebug()) {
         this.logger.debug("Sending first connection stats");
      }

      this.sendStats(var2);
   }

   private void sendGet(Long var1) {
      ConnectionUtils.hardAssert(this.canSendReads(), "sendGet called when we can't send gets");
      PersistentConnectionImpl.OutstandingGet var2 = this.outstandingGets.get(var1);
      if (!var2.markSent() && this.logger.logsDebug()) {
         LogWrapper var4 = this.logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("get");
         var3.append(var1);
         var3.append(" cancelled, ignoring.");
         var4.debug(var3.toString());
      } else {
         this.sendAction("g", var2.getRequest(), new PersistentConnectionImpl.ConnectionRequestCallback(this, var1, var2) {
            final PersistentConnectionImpl this$0;
            final PersistentConnectionImpl.OutstandingGet val$get;
            final Long val$readId;

            {
               this.this$0 = var1;
               this.val$readId = var2;
               this.val$get = var3;
            }

            @Override
            public void onResponse(Map<String, Object> var1) {
               if (this.this$0.outstandingGets.get(this.val$readId) == this.val$get) {
                  this.this$0.outstandingGets.remove(this.val$readId);
                  this.val$get.getOnComplete().onResponse(var1);
               } else if (this.this$0.logger.logsDebug()) {
                  LogWrapper var2 = this.this$0.logger;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Ignoring on complete for get ");
                  var3.append(this.val$readId);
                  var3.append(" because it was removed already.");
                  var2.debug(var3.toString());
               }
            }
         });
      }
   }

   private void sendListen(PersistentConnectionImpl.OutstandingListen var1) {
      HashMap var2 = new HashMap();
      var2.put("p", ConnectionUtils.pathToString(var1.getQuery().path));
      Long var3 = var1.getTag();
      if (var3 != null) {
         var2.put("q", var1.query.queryParams);
         var2.put("t", var3);
      }

      ListenHashProvider var6 = var1.getHashFunction();
      var2.put("h", var6.getSimpleHash());
      if (var6.shouldIncludeCompoundHash()) {
         CompoundHash var7 = var6.getCompoundHash();
         ArrayList var4 = new ArrayList();
         Iterator var5 = var7.getPosts().iterator();

         while (var5.hasNext()) {
            var4.add(ConnectionUtils.pathToString((List<String>)var5.next()));
         }

         HashMap var8 = new HashMap();
         var8.put("hs", var7.getHashes());
         var8.put("ps", var4);
         var2.put("ch", var8);
      }

      this.sendAction("q", var2, new PersistentConnectionImpl.ConnectionRequestCallback(this, var1) {
         final PersistentConnectionImpl this$0;
         final PersistentConnectionImpl.OutstandingListen val$listen;

         {
            this.this$0 = var1;
            this.val$listen = var2;
         }

         @Override
         public void onResponse(Map<String, Object> var1) {
            String var2 = (String)var1.get("s");
            if (var2.equals("ok")) {
               Map var3 = (Map)var1.get("d");
               if (var3.containsKey("w")) {
                  List var5 = (List)var3.get("w");
                  this.this$0.warnOnListenerWarnings(var5, this.val$listen.query);
               }
            }

            if (this.this$0.listens.get(this.val$listen.getQuery()) == this.val$listen) {
               if (!var2.equals("ok")) {
                  this.this$0.removeListen(this.val$listen.getQuery());
                  String var4 = (String)var1.get("d");
                  this.val$listen.resultCallback.onRequestResult(var2, var4);
               } else {
                  this.val$listen.resultCallback.onRequestResult(null, null);
               }
            }
         }
      });
   }

   private void sendOnDisconnect(String var1, List<String> var2, Object var3, RequestResultCallback var4) {
      HashMap var5 = new HashMap();
      var5.put("p", ConnectionUtils.pathToString(var2));
      var5.put("d", var3);
      this.sendAction(var1, var5, new PersistentConnectionImpl.ConnectionRequestCallback(this, var4) {
         final PersistentConnectionImpl this$0;
         final RequestResultCallback val$onComplete;

         {
            this.this$0 = var1;
            this.val$onComplete = var2;
         }

         @Override
         public void onResponse(Map<String, Object> var1) {
            String var4 = (String)var1.get("s");
            boolean var2 = var4.equals("ok");
            String var3 = null;
            String var5;
            if (!var2) {
               var3 = (String)var1.get("d");
               var5 = var4;
            } else {
               var5 = null;
            }

            RequestResultCallback var6 = this.val$onComplete;
            if (var6 != null) {
               var6.onRequestResult(var5, var3);
            }
         }
      });
   }

   private void sendPut(long var1) {
      ConnectionUtils.hardAssert(this.canSendWrites(), "sendPut called when we can't send writes (we're disconnected or writes are paused).");
      PersistentConnectionImpl.OutstandingPut var3 = this.outstandingPuts.get(var1);
      RequestResultCallback var5 = var3.getOnComplete();
      String var4 = var3.getAction();
      var3.markSent();
      this.sendAction(var4, var3.getRequest(), new PersistentConnectionImpl.ConnectionRequestCallback(this, var4, var1, var3, var5) {
         final PersistentConnectionImpl this$0;
         final String val$action;
         final RequestResultCallback val$onComplete;
         final PersistentConnectionImpl.OutstandingPut val$put;
         final long val$putId;

         {
            this.this$0 = var1;
            this.val$action = var2;
            this.val$putId = var3;
            this.val$put = var5;
            this.val$onComplete = var6;
         }

         @Override
         public void onResponse(Map<String, Object> var1) {
            if (this.this$0.logger.logsDebug()) {
               LogWrapper var2 = this.this$0.logger;
               StringBuilder var3 = new StringBuilder();
               var3.append(this.val$action);
               var3.append(" response: ");
               var3.append(var1);
               var2.debug(var3.toString());
            }

            if (this.this$0.outstandingPuts.get(this.val$putId) == this.val$put) {
               this.this$0.outstandingPuts.remove(this.val$putId);
               if (this.val$onComplete != null) {
                  String var6 = (String)var1.get("s");
                  if (var6.equals("ok")) {
                     this.val$onComplete.onRequestResult(null, null);
                  } else {
                     String var4 = (String)var1.get("d");
                     this.val$onComplete.onRequestResult(var6, var4);
                  }
               }
            } else if (this.this$0.logger.logsDebug()) {
               LogWrapper var5 = this.this$0.logger;
               StringBuilder var7 = new StringBuilder();
               var7.append("Ignoring on complete for put ");
               var7.append(this.val$putId);
               var7.append(" because it was removed already.");
               var5.debug(var7.toString());
            }

            this.this$0.doIdleCheck();
         }
      });
   }

   private void sendSensitive(String var1, boolean var2, Map<String, Object> var3, PersistentConnectionImpl.ConnectionRequestCallback var4) {
      long var5 = this.nextRequestNumber();
      HashMap var7 = new HashMap();
      var7.put("r", var5);
      var7.put("a", var1);
      var7.put("b", var3);
      this.realtime.sendRequest(var7, var2);
      this.requestCBHash.put(var5, var4);
   }

   private void sendStats(Map<String, Integer> var1) {
      if (!var1.isEmpty()) {
         HashMap var2 = new HashMap();
         var2.put("c", var1);
         this.sendAction("s", var2, new PersistentConnectionImpl.ConnectionRequestCallback(this) {
            final PersistentConnectionImpl this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onResponse(Map<String, Object> var1) {
               String var2 = (String)var1.get("s");
               if (!var2.equals("ok")) {
                  String var4 = (String)var1.get("d");
                  if (this.this$0.logger.logsDebug()) {
                     LogWrapper var5 = this.this$0.logger;
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Failed to send stats: ");
                     var3.append(var2);
                     var3.append(" (message: ");
                     var3.append(var4);
                     var3.append(")");
                     var5.debug(var3.toString());
                  }
               }
            }
         });
      } else if (this.logger.logsDebug()) {
         this.logger.debug("Not sending stats because stats are empty");
      }
   }

   private void sendUnAppCheck() {
      ConnectionUtils.hardAssert(this.connected(), "Must be connected to send unauth.");
      boolean var1;
      if (this.appCheckToken == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      ConnectionUtils.hardAssert(var1, "App check token must not be set.");
      this.sendAction("unappcheck", Collections.emptyMap(), null);
   }

   private void sendUnauth() {
      ConnectionUtils.hardAssert(this.connected(), "Must be connected to send unauth.");
      boolean var1;
      if (this.authToken == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      ConnectionUtils.hardAssert(var1, "Auth token must not be set.");
      this.sendAction("unauth", Collections.emptyMap(), null);
   }

   private void sendUnlisten(PersistentConnectionImpl.OutstandingListen var1) {
      HashMap var3 = new HashMap();
      var3.put("p", ConnectionUtils.pathToString(var1.query.path));
      Long var2 = var1.getTag();
      if (var2 != null) {
         var3.put("q", var1.getQuery().queryParams);
         var3.put("t", var2);
      }

      this.sendAction("n", var3, null);
   }

   private void tryScheduleReconnect() {
      if (this.shouldReconnect()) {
         boolean var1;
         if (this.connectionState == PersistentConnectionImpl.ConnectionState.Disconnected) {
            var1 = true;
         } else {
            var1 = false;
         }

         ConnectionUtils.hardAssert(var1, "Not in disconnected state: %s", this.connectionState);
         var1 = this.forceAuthTokenRefresh;
         boolean var2 = this.forceAppCheckTokenRefresh;
         this.logger.debug("Scheduling connection attempt");
         this.forceAuthTokenRefresh = false;
         this.forceAppCheckTokenRefresh = false;
         this.retryHelper.retry(new PersistentConnectionImpl$$ExternalSyntheticLambda4(this, var1, var2));
      }
   }

   private void upgradeAppCheck() {
      this.sendAppCheckTokenHelper(false);
   }

   private void upgradeAuth() {
      this.sendAuthHelper(false);
   }

   private void warnOnListenerWarnings(List<String> var1, PersistentConnectionImpl.QuerySpec var2) {
      if (var1.contains("no_index")) {
         StringBuilder var5 = new StringBuilder();
         var5.append("\".indexOn\": \"");
         var5.append(var2.queryParams.get("i"));
         var5.append('"');
         String var3 = var5.toString();
         LogWrapper var6 = this.logger;
         StringBuilder var4 = new StringBuilder();
         var4.append("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '");
         var4.append(var3);
         var4.append("' at ");
         var4.append(ConnectionUtils.pathToString(var2.path));
         var4.append(" to your security and Firebase Database rules for better performance");
         var6.warn(var4.toString());
      }
   }

   @Override
   public void compareAndPut(List<String> var1, Object var2, String var3, RequestResultCallback var4) {
      this.putInternal("p", var1, var2, var3, var4);
   }

   @Override
   public Task<Object> get(List<String> var1, Map<String, Object> var2) {
      PersistentConnectionImpl.QuerySpec var5 = new PersistentConnectionImpl.QuerySpec(var1, var2);
      TaskCompletionSource var6 = new TaskCompletionSource();
      long var3 = (long)(this.readCounter++);
      HashMap var7 = new HashMap();
      var7.put("p", ConnectionUtils.pathToString(var5.path));
      var7.put("q", var5.queryParams);
      PersistentConnectionImpl.OutstandingGet var8 = new PersistentConnectionImpl.OutstandingGet(
         "g", var7, new PersistentConnectionImpl$$ExternalSyntheticLambda2(this, var5, var6)
      );
      this.outstandingGets.put(var3, var8);
      if (this.canSendReads()) {
         this.sendGet(var3);
      }

      this.doIdleCheck();
      return var6.getTask();
   }

   @Override
   public void initialize() {
      this.tryScheduleReconnect();
   }

   public void injectConnectionFailure() {
      Connection var1 = this.realtime;
      if (var1 != null) {
         var1.injectConnectionFailure();
      }
   }

   @Override
   public void interrupt(String var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("Connection interrupted for: ");
         var2.append(var1);
         var3.debug(var2.toString());
      }

      this.interruptReasons.add(var1);
      Connection var4 = this.realtime;
      if (var4 != null) {
         var4.close();
         this.realtime = null;
      } else {
         this.retryHelper.cancel();
         this.connectionState = PersistentConnectionImpl.ConnectionState.Disconnected;
      }

      this.retryHelper.signalSuccess();
   }

   @Override
   public boolean isInterrupted(String var1) {
      return this.interruptReasons.contains(var1);
   }

   @Override
   public void listen(List<String> var1, Map<String, Object> var2, ListenHashProvider var3, Long var4, RequestResultCallback var5) {
      PersistentConnectionImpl.QuerySpec var7 = new PersistentConnectionImpl.QuerySpec(var1, var2);
      if (this.logger.logsDebug()) {
         LogWrapper var8 = this.logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("Listening on ");
         var6.append(var7);
         var8.debug(var6.toString());
      }

      ConnectionUtils.hardAssert(this.listens.containsKey(var7) ^ true, "listen() called twice for same QuerySpec.");
      if (this.logger.logsDebug()) {
         LogWrapper var11 = this.logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("Adding listen query: ");
         var9.append(var7);
         var11.debug(var9.toString());
      }

      PersistentConnectionImpl.OutstandingListen var10 = new PersistentConnectionImpl.OutstandingListen(var5, var7, var4, var3);
      this.listens.put(var7, var10);
      if (this.connected()) {
         this.sendListen(var10);
      }

      this.doIdleCheck();
   }

   @Override
   public void merge(List<String> var1, Map<String, Object> var2, RequestResultCallback var3) {
      this.putInternal("m", var1, var2, null, var3);
   }

   @Override
   public void onCacheHost(String var1) {
      this.cachedHost = var1;
   }

   @Override
   public void onDataMessage(Map<String, Object> var1) {
      if (var1.containsKey("r")) {
         long var2 = (long)((Integer)var1.get("r")).intValue();
         PersistentConnectionImpl.ConnectionRequestCallback var4 = this.requestCBHash.remove(var2);
         if (var4 != null) {
            var4.onResponse((Map<String, Object>)var1.get("b"));
         }
      } else if (!var1.containsKey("error")) {
         if (var1.containsKey("a")) {
            this.onDataPush((String)var1.get("a"), (Map<String, Object>)var1.get("b"));
         } else if (this.logger.logsDebug()) {
            LogWrapper var5 = this.logger;
            StringBuilder var6 = new StringBuilder();
            var6.append("Ignoring unknown message: ");
            var6.append(var1);
            var5.debug(var6.toString());
         }
      }
   }

   @Override
   public void onDisconnect(Connection.DisconnectReason var1) {
      boolean var4 = this.logger.logsDebug();
      boolean var3 = false;
      if (var4) {
         LogWrapper var10 = this.logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("Got on disconnect due to ");
         var9.append(var1.name());
         var10.debug(var9.toString());
      }

      this.connectionState = PersistentConnectionImpl.ConnectionState.Disconnected;
      this.realtime = null;
      this.hasOnDisconnects = false;
      this.requestCBHash.clear();
      this.cancelSentTransactions();
      if (this.shouldReconnect()) {
         long var5 = System.currentTimeMillis();
         long var7 = this.lastConnectionEstablishedTime;
         boolean var2 = var3;
         if (var7 > 0L) {
            var2 = var3;
            if (var5 - var7 > 30000L) {
               var2 = true;
            }
         }

         if (var1 == Connection.DisconnectReason.SERVER_RESET || var2) {
            this.retryHelper.signalSuccess();
         }

         this.tryScheduleReconnect();
      }

      this.lastConnectionEstablishedTime = 0L;
      this.delegate.onDisconnect();
   }

   @Override
   public void onDisconnectCancel(List<String> var1, RequestResultCallback var2) {
      if (this.canSendWrites()) {
         this.sendOnDisconnect("oc", var1, null, var2);
      } else {
         this.onDisconnectRequestQueue.add(new PersistentConnectionImpl.OutstandingDisconnect("oc", var1, null, var2));
      }

      this.doIdleCheck();
   }

   @Override
   public void onDisconnectMerge(List<String> var1, Map<String, Object> var2, RequestResultCallback var3) {
      this.hasOnDisconnects = true;
      if (this.canSendWrites()) {
         this.sendOnDisconnect("om", var1, var2, var3);
      } else {
         this.onDisconnectRequestQueue.add(new PersistentConnectionImpl.OutstandingDisconnect("om", var1, var2, var3));
      }

      this.doIdleCheck();
   }

   @Override
   public void onDisconnectPut(List<String> var1, Object var2, RequestResultCallback var3) {
      this.hasOnDisconnects = true;
      if (this.canSendWrites()) {
         this.sendOnDisconnect("o", var1, var2, var3);
      } else {
         this.onDisconnectRequestQueue.add(new PersistentConnectionImpl.OutstandingDisconnect("o", var1, var2, var3));
      }

      this.doIdleCheck();
   }

   @Override
   public void onKill(String var1) {
      if (var1.equals("Invalid appcheck token")) {
         int var2 = this.invalidAppCheckTokenCount;
         if ((long)var2 < 3L) {
            this.invalidAppCheckTokenCount = var2 + 1;
            LogWrapper var5 = this.logger;
            StringBuilder var6 = new StringBuilder();
            var6.append("Detected invalid AppCheck token. Reconnecting (");
            var6.append(3L - (long)this.invalidAppCheckTokenCount);
            var6.append(" attempts remaining)");
            var5.warn(var6.toString());
            return;
         }
      }

      LogWrapper var3 = this.logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: ");
      var4.append(var1);
      var3.warn(var4.toString());
      this.interrupt("server_kill");
   }

   @Override
   public void onReady(long var1, String var3) {
      if (this.logger.logsDebug()) {
         this.logger.debug("onReady");
      }

      this.lastConnectionEstablishedTime = System.currentTimeMillis();
      this.handleTimestamp(var1);
      if (this.firstConnection) {
         this.sendConnectStats();
      }

      this.restoreTokens();
      this.firstConnection = false;
      this.lastSessionId = var3;
      this.delegate.onConnect();
   }

   public void openNetworkConnection(String var1, String var2) {
      boolean var3;
      if (this.connectionState == PersistentConnectionImpl.ConnectionState.GettingToken) {
         var3 = true;
      } else {
         var3 = false;
      }

      ConnectionUtils.hardAssert(var3, "Trying to open network connection while in the wrong state: %s", this.connectionState);
      if (var1 == null) {
         this.delegate.onConnectionStatus(false);
      }

      this.authToken = var1;
      this.appCheckToken = var2;
      this.connectionState = PersistentConnectionImpl.ConnectionState.Connecting;
      Connection var4 = new Connection(this.context, this.hostInfo, this.cachedHost, this, this.lastSessionId, var2);
      this.realtime = var4;
      var4.open();
   }

   @Override
   public void purgeOutstandingWrites() {
      for (PersistentConnectionImpl.OutstandingPut var1 : this.outstandingPuts.values()) {
         if (var1.onComplete != null) {
            var1.onComplete.onRequestResult("write_canceled", null);
         }
      }

      for (PersistentConnectionImpl.OutstandingDisconnect var4 : this.onDisconnectRequestQueue) {
         if (var4.onComplete != null) {
            var4.onComplete.onRequestResult("write_canceled", null);
         }
      }

      this.outstandingPuts.clear();
      this.onDisconnectRequestQueue.clear();
      if (!this.connected()) {
         this.hasOnDisconnects = false;
      }

      this.doIdleCheck();
   }

   @Override
   public void put(List<String> var1, Object var2, RequestResultCallback var3) {
      this.putInternal("p", var1, var2, null, var3);
   }

   @Override
   public void refreshAppCheckToken() {
      this.logger.debug("App check token refresh requested");
      this.interrupt("token_refresh");
      this.resume("token_refresh");
   }

   @Override
   public void refreshAppCheckToken(String var1) {
      this.logger.debug("App check token refreshed.");
      this.appCheckToken = var1;
      if (this.connected()) {
         if (var1 != null) {
            this.upgradeAppCheck();
         } else {
            this.sendUnAppCheck();
         }
      }
   }

   @Override
   public void refreshAuthToken() {
      this.logger.debug("Auth token refresh requested");
      this.interrupt("token_refresh");
      this.resume("token_refresh");
   }

   @Override
   public void refreshAuthToken(String var1) {
      this.logger.debug("Auth token refreshed.");
      this.authToken = var1;
      if (this.connected()) {
         if (var1 != null) {
            this.upgradeAuth();
         } else {
            this.sendUnauth();
         }
      }
   }

   @Override
   public void resume(String var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var2 = this.logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Connection no longer interrupted for: ");
         var3.append(var1);
         var2.debug(var3.toString());
      }

      this.interruptReasons.remove(var1);
      if (this.shouldReconnect() && this.connectionState == PersistentConnectionImpl.ConnectionState.Disconnected) {
         this.tryScheduleReconnect();
      }
   }

   boolean shouldReconnect() {
      boolean var1;
      if (this.interruptReasons.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void shutdown() {
      this.interrupt("shutdown");
   }

   @Override
   public void unlisten(List<String> var1, Map<String, Object> var2) {
      PersistentConnectionImpl.QuerySpec var4 = new PersistentConnectionImpl.QuerySpec(var1, var2);
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("unlistening on ");
         var6.append(var4);
         var3.debug(var6.toString());
      }

      PersistentConnectionImpl.OutstandingListen var5 = this.removeListen(var4);
      if (var5 != null && this.connected()) {
         this.sendUnlisten(var5);
      }

      this.doIdleCheck();
   }

   private interface ConnectionRequestCallback {
      void onResponse(Map<String, Object> var1);
   }

   private static enum ConnectionState {
      Authenticating,
      Connected,
      Connecting,
      Disconnected,
      GettingToken;
      private static final PersistentConnectionImpl.ConnectionState[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         PersistentConnectionImpl.ConnectionState var4 = new PersistentConnectionImpl.ConnectionState();
         Disconnected = var4;
         PersistentConnectionImpl.ConnectionState var1 = new PersistentConnectionImpl.ConnectionState();
         GettingToken = var1;
         PersistentConnectionImpl.ConnectionState var0 = new PersistentConnectionImpl.ConnectionState();
         Connecting = var0;
         PersistentConnectionImpl.ConnectionState var3 = new PersistentConnectionImpl.ConnectionState();
         Authenticating = var3;
         PersistentConnectionImpl.ConnectionState var2 = new PersistentConnectionImpl.ConnectionState();
         Connected = var2;
         $VALUES = new PersistentConnectionImpl.ConnectionState[]{var4, var1, var0, var3, var2};
      }
   }

   private static class OutstandingDisconnect {
      private final String action;
      private final Object data;
      private final RequestResultCallback onComplete;
      private final List<String> path;

      private OutstandingDisconnect(String var1, List<String> var2, Object var3, RequestResultCallback var4) {
         this.action = var1;
         this.path = var2;
         this.data = var3;
         this.onComplete = var4;
      }

      public String getAction() {
         return this.action;
      }

      public Object getData() {
         return this.data;
      }

      public RequestResultCallback getOnComplete() {
         return this.onComplete;
      }

      public List<String> getPath() {
         return this.path;
      }
   }

   private static class OutstandingGet {
      private final PersistentConnectionImpl.ConnectionRequestCallback onComplete;
      private final Map<String, Object> request;
      private boolean sent;

      private OutstandingGet(String var1, Map<String, Object> var2, PersistentConnectionImpl.ConnectionRequestCallback var3) {
         this.request = var2;
         this.onComplete = var3;
         this.sent = false;
      }

      private PersistentConnectionImpl.ConnectionRequestCallback getOnComplete() {
         return this.onComplete;
      }

      private Map<String, Object> getRequest() {
         return this.request;
      }

      private boolean markSent() {
         if (this.sent) {
            return false;
         } else {
            this.sent = true;
            return true;
         }
      }
   }

   private static class OutstandingListen {
      private final ListenHashProvider hashFunction;
      private final PersistentConnectionImpl.QuerySpec query;
      private final RequestResultCallback resultCallback;
      private final Long tag;

      private OutstandingListen(RequestResultCallback var1, PersistentConnectionImpl.QuerySpec var2, Long var3, ListenHashProvider var4) {
         this.resultCallback = var1;
         this.query = var2;
         this.hashFunction = var4;
         this.tag = var3;
      }

      public ListenHashProvider getHashFunction() {
         return this.hashFunction;
      }

      public PersistentConnectionImpl.QuerySpec getQuery() {
         return this.query;
      }

      public Long getTag() {
         return this.tag;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.query.toString());
         var1.append(" (Tag: ");
         var1.append(this.tag);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class OutstandingPut {
      private String action;
      private RequestResultCallback onComplete;
      private Map<String, Object> request;
      private boolean sent;

      private OutstandingPut(String var1, Map<String, Object> var2, RequestResultCallback var3) {
         this.action = var1;
         this.request = var2;
         this.onComplete = var3;
      }

      public String getAction() {
         return this.action;
      }

      public RequestResultCallback getOnComplete() {
         return this.onComplete;
      }

      public Map<String, Object> getRequest() {
         return this.request;
      }

      public void markSent() {
         this.sent = true;
      }

      public boolean wasSent() {
         return this.sent;
      }
   }

   private static class QuerySpec {
      private final List<String> path;
      private final Map<String, Object> queryParams;

      public QuerySpec(List<String> var1, Map<String, Object> var2) {
         this.path = var1;
         this.queryParams = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof PersistentConnectionImpl.QuerySpec)) {
            return false;
         } else {
            var1 = var1;
            return !this.path.equals(var1.path) ? false : this.queryParams.equals(var1.queryParams);
         }
      }

      @Override
      public int hashCode() {
         return this.path.hashCode() * 31 + this.queryParams.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(ConnectionUtils.pathToString(this.path));
         var1.append(" (params: ");
         var1.append(this.queryParams);
         var1.append(")");
         return var1.toString();
      }
   }
}
