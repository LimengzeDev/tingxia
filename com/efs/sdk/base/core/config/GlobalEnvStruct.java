package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GlobalEnvStruct {
   private String a;
   private String b;
   private boolean c = true;
   public long configRefreshDelayMills;
   private boolean d = true;
   private boolean e = false;
   private Boolean f = null;
   private boolean g = false;
   private String h;
   private boolean i = false;
   private long j;
   private long k;
   private Map<String, String> l;
   private ILogEncryptAction m;
   public Context mAppContext;
   private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> n;
   private List<IEfsReporterObserver> o;

   public GlobalEnvStruct() {
      this.configRefreshDelayMills = 5000L;
      this.j = 10000L;
      this.k = 10000L;
      this.l = new HashMap<>(5);
      this.n = new ConcurrentHashMap<>();
      this.o = new ArrayList<>(5);
   }

   public void addConfigObserver(IEfsReporterObserver var1) {
      if (!this.o.contains(var1)) {
         this.o.add(var1);
      }
   }

   public void addPublicParams(Map<String, String> var1) {
      if (var1 != null && var1.size() > 0) {
         HashMap var2 = new HashMap<>(this.l);
         var2.putAll(var1);
         this.l = var2;
      }
   }

   public String getAppid() {
      return this.a;
   }

   public List<ValueCallback<Pair<Message, Message>>> getCallback(int var1) {
      return this.n.containsKey(var1) && this.n.get(var1) != null ? this.n.get(var1) : Collections.emptyList();
   }

   public List<IEfsReporterObserver> getEfsReporterObservers() {
      return this.o;
   }

   public ILogEncryptAction getLogEncryptAction() {
      return this.m;
   }

   public long getLogSendDelayMills() {
      return this.j;
   }

   public long getLogSendIntervalMills() {
      return this.k;
   }

   public Map<String, String> getPublicParamMap() {
      Map var2 = this.l;
      Map var1 = var2;
      if (var2 == null) {
         var1 = Collections.emptyMap();
      }

      return var1;
   }

   public String getSecret() {
      return this.b;
   }

   public String getUid() {
      return this.h;
   }

   public boolean isDebug() {
      return this.e;
   }

   public boolean isEnableSendLog() {
      return this.d;
   }

   public boolean isEnableWaStat() {
      return this.c;
   }

   public boolean isIntl() {
      return this.i;
   }

   public boolean isPrintLogDetail() {
      return this.g;
   }

   public void registerCallback(int var1, ValueCallback<Pair<Message, Message>> var2) {
      if (var2 != null) {
         List var4 = this.n.get(var1);
         Object var3 = var4;
         if (var4 == null) {
            var3 = new LinkedList();
            this.n.putIfAbsent(var1, (List<ValueCallback<Pair<Message, Message>>>)var3);
         }

         var3.add(var2);
      }
   }

   public void setAppid(String var1) {
      this.a = var1;
   }

   public void setDebug(boolean var1) {
      this.e = var1;
   }

   public void setEnableSendLog(boolean var1) {
      this.d = var1;
   }

   public void setEnableWaStat(boolean var1) {
      this.c = var1;
   }

   public void setIsIntl(boolean var1) {
      this.i = var1;
   }

   public void setLogEncryptAction(ILogEncryptAction var1) {
      this.m = var1;
   }

   public void setPrintLogDetail(boolean var1) {
      this.g = var1;
   }

   public void setSecret(String var1) {
      this.b = var1;
   }

   public void setUid(String var1) {
      this.h = var1;
   }
}
