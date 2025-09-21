package com.google.firebase.heartbeatinfo;

import android.content.Context;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DefaultHeartBeatController implements HeartBeatController, HeartBeatInfo {
   private static final ThreadFactory THREAD_FACTORY = DefaultHeartBeatController$$ExternalSyntheticLambda4.INSTANCE;
   private final Context applicationContext;
   private final Executor backgroundExecutor;
   private final Set<HeartBeatConsumer> consumers;
   private final Provider<HeartBeatInfoStorage> storageProvider;
   private final Provider<UserAgentPublisher> userAgentProvider;

   private DefaultHeartBeatController(Context var1, String var2, Set<HeartBeatConsumer> var3, Provider<UserAgentPublisher> var4) {
      this(
         new DefaultHeartBeatController$$ExternalSyntheticLambda1(var1, var2),
         var3,
         new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), THREAD_FACTORY),
         var4,
         var1
      );
   }

   DefaultHeartBeatController(Provider<HeartBeatInfoStorage> var1, Set<HeartBeatConsumer> var2, Executor var3, Provider<UserAgentPublisher> var4, Context var5) {
      this.storageProvider = var1;
      this.consumers = var2;
      this.backgroundExecutor = var3;
      this.userAgentProvider = var4;
      this.applicationContext = var5;
   }

   public static Component<DefaultHeartBeatController> component() {
      return Component.builder(DefaultHeartBeatController.class, HeartBeatController.class, HeartBeatInfo.class)
         .add(Dependency.required(Context.class))
         .add(Dependency.required(FirebaseApp.class))
         .add(Dependency.setOf(HeartBeatConsumer.class))
         .add(Dependency.requiredProvider(UserAgentPublisher.class))
         .factory(DefaultHeartBeatController$$ExternalSyntheticLambda0.INSTANCE)
         .build();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public HeartBeatInfo.HeartBeat getHeartBeatCode(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         long var2 = System.currentTimeMillis();
         HeartBeatInfoStorage var6 = this.storageProvider.get();
         if (!var6.shouldSendGlobalHeartBeat(var2)) {
            return HeartBeatInfo.HeartBeat.NONE;
         }

         var6.postHeartBeatCleanUp();
         var7 = HeartBeatInfo.HeartBeat.GLOBAL;
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   @Override
   public Task<String> getHeartBeatsHeader() {
      return UserManagerCompat.isUserUnlocked(this.applicationContext) ^ true
         ? Tasks.forResult("")
         : Tasks.call(this.backgroundExecutor, new DefaultHeartBeatController$$ExternalSyntheticLambda2(this));
   }

   public Task<Void> registerHeartBeat() {
      if (this.consumers.size() <= 0) {
         return Tasks.forResult(null);
      } else {
         return UserManagerCompat.isUserUnlocked(this.applicationContext) ^ true
            ? Tasks.forResult(null)
            : Tasks.call(this.backgroundExecutor, new DefaultHeartBeatController$$ExternalSyntheticLambda3(this));
      }
   }
}
