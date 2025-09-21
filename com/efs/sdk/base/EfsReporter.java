package com.efs.sdk.base;

import android.app.Application;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.b.e;
import com.efs.sdk.base.core.c.d;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.a.c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EfsReporter {
   private static ControllerCenter sControllerCenter;

   private EfsReporter(EfsReporter.Builder var1) {
      sControllerCenter = new ControllerCenter(var1);
   }

   private GlobalEnvStruct getGlobalEnvStruct() {
      return ControllerCenter.getGlobalEnvStruct();
   }

   public void addPublicParams(Map<String, String> var1) {
      if (var1.size() > 0) {
         this.getGlobalEnvStruct().addPublicParams(var1);
      }
   }

   public void flushRecordLogImmediately(String var1) {
      e var2 = a.b.a().c.a((byte)1);
      if (var2 != null) {
         var2.a(var1);
      }
   }

   public Map<String, String> getAllConfig() {
      return c.a().c();
   }

   public Map<String, Object> getAllSdkConfig() {
      return new HashMap<>(c.a().d.f);
   }

   public void getAllSdkConfig(String[] var1, IConfigCallback var2) {
      c var3 = c.a();
      var3.e.put(var2, var1);
      if (!var3.d.f.isEmpty()) {
         var3.d();
      }
   }

   public void refreshConfig(String var1) {
      c.a().a(var1);
   }

   public void registerCallback(int var1, ValueCallback<Pair<Message, Message>> var2) {
      this.getGlobalEnvStruct().registerCallback(var1, var2);
   }

   public void send(ILogProtocol var1) {
      sControllerCenter.send(var1);
   }

   public HttpResponse sendSyncImediatelly(String var1, int var2, String var3, File var4) {
      return this.sendSyncImediatelly(var1, var2, var3, true, var4);
   }

   public HttpResponse sendSyncImediatelly(String var1, int var2, String var3, boolean var4, File var5) {
      return sControllerCenter.sendSyncImmediately(var1, var2, var3, var4, var5);
   }

   public void setEnableRefreshConfigFromRemote(boolean var1) {
      c.a().c = var1;
   }

   public static class Builder {
      private static Map<String, EfsReporter> sInstanceMap = new ConcurrentHashMap<>();
      private static boolean sUseAppContext = true;
      private final String TAG = "efs.reporter.builder";
      private GlobalEnvStruct mGlobalEnvStruct;

      public Builder(Application var1, String var2, String var3) {
         this(var1.getApplicationContext(), var2, var3);
      }

      public Builder(Context var1, String var2, String var3) {
         Context var4 = checkContext(var1);
         if (!TextUtils.isEmpty(var2)) {
            if (!TextUtils.isEmpty(var3)) {
               GlobalEnvStruct var5 = new GlobalEnvStruct();
               this.mGlobalEnvStruct = var5;
               var5.mAppContext = var4;
               this.mGlobalEnvStruct.setAppid(var2);
               this.mGlobalEnvStruct.setSecret(var3);
            } else {
               throw new RuntimeException("EfsReporter init, secret is empty");
            }
         } else {
            throw new RuntimeException("EfsReporter init, appid is empty");
         }
      }

      private static Context checkContext(Context var0) {
         if (var0 == null) {
            Log.e("context can not be null!");
            throw null;
         } else {
            Context var1 = var0;
            if (sUseAppContext) {
               var1 = var0;
               if (!(var0 instanceof Application)) {
                  var1 = var0.getApplicationContext();
                  if (var1 == null || !(var1 instanceof Application)) {
                     Log.e("Can not get Application context from given context!");
                     throw new IllegalArgumentException("Can not get Application context from given context!");
                  }
               }
            }

            return var1;
         }
      }

      private void checkParam(String var1) {
         GlobalEnvStruct var3 = sInstanceMap.get(var1).getGlobalEnvStruct();
         if (var3.mAppContext.equals(this.getGlobalEnvStruct().mAppContext)) {
            if (!TextUtils.isEmpty(var3.getSecret()) && !var3.getSecret().equals(this.getGlobalEnvStruct().getSecret())) {
               StringBuilder var6 = new StringBuilder();
               var6.append("efs-core: duplicate init, but ");
               var6.append("secret is different");
               throw new RuntimeException(var6.toString());
            } else if (var3.isIntl() == this.getGlobalEnvStruct().isIntl()) {
               if (!TextUtils.isEmpty(this.getGlobalEnvStruct().getUid()) && !this.getGlobalEnvStruct().getUid().equals(var3.getUid())) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("efs-core: duplicate init, but ");
                  var2.append(" uid is different");
                  Log.w("efs.reporter.builder", var2.toString());
               }

               if (this.getGlobalEnvStruct().getPublicParamMap() != null && this.getGlobalEnvStruct().getPublicParamMap().size() > 0) {
                  var3.addPublicParams(this.getGlobalEnvStruct().getPublicParamMap());
               }
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("efs-core: duplicate init, but ");
               var5.append("intl setting is different");
               throw new RuntimeException(var5.toString());
            }
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("efs-core: duplicate init, but ");
            var4.append("application context is different");
            throw new RuntimeException(var4.toString());
         }
      }

      public EfsReporter.Builder addEfsReporterObserver(IEfsReporterObserver var1) {
         this.mGlobalEnvStruct.addConfigObserver(var1);
         return this;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public EfsReporter build() {
         String var2;
         var2 = this.getGlobalEnvStruct().getAppid();
         label100:
         if (!sInstanceMap.containsKey(var2)) {
            Class<EfsReporter> var1 = EfsReporter.class;
            synchronized (var1){} // $VF: monitorenter 

            Throwable var10000;
            label109: {
               try {
                  if (!sInstanceMap.containsKey(var2)) {
                     EfsReporter var3 = new EfsReporter(this);
                     sInstanceMap.put(var2, var3);
                     // $VF: monitorexit
                     return var3;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label109;
               }

               label103:
               try {
                  // $VF: monitorexit
                  break label100;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var17 = false;
                  break label103;
               }
            }

            while (true) {
               Throwable var16 = var10000;

               try {
                  // $VF: monitorexit
                  throw var16;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var18 = false;
                  continue;
               }
            }
         }

         Log.w("efs.reporter.builder", "efs-core: duplicate init");
         this.checkParam(var2);
         return sInstanceMap.get(var2);
      }

      public EfsReporter.Builder configRefreshAction(IConfigRefreshAction var1) {
         c.a().b = var1;
         return this;
      }

      public EfsReporter.Builder configRefreshDelayMills(long var1) {
         this.mGlobalEnvStruct.configRefreshDelayMills = var1;
         return this;
      }

      public EfsReporter.Builder debug(boolean var1) {
         this.mGlobalEnvStruct.setDebug(var1);
         return this;
      }

      public EfsReporter.Builder efsDirRootName(String var1) {
         com.efs.sdk.base.core.util.a.a(var1);
         return this;
      }

      public EfsReporter.Builder enableSendLog(boolean var1) {
         this.mGlobalEnvStruct.setEnableSendLog(var1);
         return this;
      }

      public EfsReporter.Builder enableWaStat(boolean var1) {
         this.mGlobalEnvStruct.setEnableWaStat(var1);
         return this;
      }

      public GlobalEnvStruct getGlobalEnvStruct() {
         return this.mGlobalEnvStruct;
      }

      public EfsReporter.Builder intl(boolean var1) {
         this.mGlobalEnvStruct.setIsIntl(var1);
         return this;
      }

      public EfsReporter.Builder logEncryptAction(ILogEncryptAction var1) {
         this.mGlobalEnvStruct.setLogEncryptAction(var1);
         return this;
      }

      public EfsReporter.Builder maxConcurrentUploadCnt(int var1) {
         d.a().a = var1;
         return this;
      }

      public EfsReporter.Builder printLogDetail(boolean var1) {
         this.mGlobalEnvStruct.setPrintLogDetail(var1);
         return this;
      }

      public EfsReporter.Builder publicParams(EfsReporter.Builder.IPublicParams var1) {
         if (var1.getRecordHeaders() != null && var1.getRecordHeaders().size() > 0) {
            this.mGlobalEnvStruct.addPublicParams(var1.getRecordHeaders());
         }

         return this;
      }

      public EfsReporter.Builder publicParams(Map<String, String> var1) {
         if (var1.size() > 0) {
            this.mGlobalEnvStruct.addPublicParams(var1);
         }

         return this;
      }

      public EfsReporter.Builder uid(String var1) {
         this.mGlobalEnvStruct.setUid(var1);
         return this;
      }

      public interface IPublicParams {
         Map<String, String> getRecordHeaders();
      }
   }
}
