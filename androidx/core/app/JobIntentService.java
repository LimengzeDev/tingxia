package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.app.job.JobInfo.Builder;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Build.VERSION;
import android.os.PowerManager.WakeLock;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
public abstract class JobIntentService extends Service {
   static final boolean DEBUG = false;
   static final String TAG = "JobIntentService";
   static final HashMap<ComponentName, JobIntentService.WorkEnqueuer> sClassWorkEnqueuer = new HashMap<>();
   static final Object sLock = new Object();
   final ArrayList<JobIntentService.CompatWorkItem> mCompatQueue;
   JobIntentService.WorkEnqueuer mCompatWorkEnqueuer;
   JobIntentService.CommandProcessor mCurProcessor;
   boolean mDestroyed;
   boolean mInterruptIfStopped = false;
   JobIntentService.CompatJobEngine mJobImpl;
   boolean mStopped = false;

   public JobIntentService() {
      this.mDestroyed = false;
      if (VERSION.SDK_INT >= 26) {
         this.mCompatQueue = null;
      } else {
         this.mCompatQueue = new ArrayList<>();
      }
   }

   public static void enqueueWork(Context param0, ComponentName param1, int param2, Intent param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 3
      // 01: ifnull 28
      // 04: getstatic androidx/core/app/JobIntentService.sLock Ljava/lang/Object;
      // 07: astore 4
      // 09: aload 4
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: aload 1
      // 0e: bipush 1
      // 0f: iload 2
      // 10: invokestatic androidx/core/app/JobIntentService.getWorkEnqueuer (Landroid/content/Context;Landroid/content/ComponentName;ZI)Landroidx/core/app/JobIntentService$WorkEnqueuer;
      // 13: astore 0
      // 14: aload 0
      // 15: iload 2
      // 16: invokevirtual androidx/core/app/JobIntentService$WorkEnqueuer.ensureJobId (I)V
      // 19: aload 0
      // 1a: aload 3
      // 1b: invokevirtual androidx/core/app/JobIntentService$WorkEnqueuer.enqueueWork (Landroid/content/Intent;)V
      // 1e: aload 4
      // 20: monitorexit
      // 21: return
      // 22: astore 0
      // 23: aload 4
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: new java/lang/IllegalArgumentException
      // 2b: dup
      // 2c: ldc "work must not be null"
      // 2e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 31: athrow
   }

   public static void enqueueWork(Context var0, Class<?> var1, int var2, Intent var3) {
      enqueueWork(var0, new ComponentName(var0, var1), var2, var3);
   }

   static JobIntentService.WorkEnqueuer getWorkEnqueuer(Context var0, ComponentName var1, boolean var2, int var3) {
      HashMap var6 = sClassWorkEnqueuer;
      JobIntentService.WorkEnqueuer var5 = (JobIntentService.WorkEnqueuer)var6.get(var1);
      Object var4 = var5;
      if (var5 == null) {
         Object var7;
         if (VERSION.SDK_INT >= 26) {
            if (!var2) {
               throw new IllegalArgumentException("Can't be here without a job id");
            }

            var7 = new JobIntentService.JobWorkEnqueuer(var0, var1, var3);
         } else {
            var7 = new JobIntentService.CompatWorkEnqueuer(var0, var1);
         }

         var6.put(var1, var7);
         var4 = var7;
      }

      return (JobIntentService.WorkEnqueuer)var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   JobIntentService.GenericWorkItem dequeueWork() {
      JobIntentService.CompatJobEngine var1 = this.mJobImpl;
      if (var1 != null) {
         return var1.dequeueWork();
      } else {
         ArrayList var15 = this.mCompatQueue;
         synchronized (var15){} // $VF: monitorenter 

         Throwable var10000;
         label105: {
            try {
               if (this.mCompatQueue.size() > 0) {
                  JobIntentService.GenericWorkItem var16 = this.mCompatQueue.remove(0);
                  // $VF: monitorexit
                  return var16;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label105;
            }

            label99:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label99;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }
   }

   boolean doStopCurrentWork() {
      JobIntentService.CommandProcessor var1 = this.mCurProcessor;
      if (var1 != null) {
         var1.cancel(this.mInterruptIfStopped);
      }

      this.mStopped = true;
      return this.onStopCurrentWork();
   }

   void ensureProcessorRunningLocked(boolean var1) {
      if (this.mCurProcessor == null) {
         this.mCurProcessor = new JobIntentService.CommandProcessor(this);
         JobIntentService.WorkEnqueuer var2 = this.mCompatWorkEnqueuer;
         if (var2 != null && var1) {
            var2.serviceProcessingStarted();
         }

         this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
      }
   }

   public boolean isStopped() {
      return this.mStopped;
   }

   public IBinder onBind(Intent var1) {
      JobIntentService.CompatJobEngine var2 = this.mJobImpl;
      return var2 != null ? var2.compatGetBinder() : null;
   }

   public void onCreate() {
      super.onCreate();
      if (VERSION.SDK_INT >= 26) {
         this.mJobImpl = new JobIntentService.JobServiceEngineImpl(this);
         this.mCompatWorkEnqueuer = null;
      } else {
         this.mJobImpl = null;
         this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new ComponentName(this, this.getClass()), false, 0);
      }
   }

   public void onDestroy() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial android/app/Service.onDestroy ()V
      // 04: aload 0
      // 05: getfield androidx/core/app/JobIntentService.mCompatQueue Ljava/util/ArrayList;
      // 08: astore 1
      // 09: aload 1
      // 0a: ifnull 25
      // 0d: aload 1
      // 0e: monitorenter
      // 0f: aload 0
      // 10: bipush 1
      // 11: putfield androidx/core/app/JobIntentService.mDestroyed Z
      // 14: aload 0
      // 15: getfield androidx/core/app/JobIntentService.mCompatWorkEnqueuer Landroidx/core/app/JobIntentService$WorkEnqueuer;
      // 18: invokevirtual androidx/core/app/JobIntentService$WorkEnqueuer.serviceProcessingFinished ()V
      // 1b: aload 1
      // 1c: monitorexit
      // 1d: goto 25
      // 20: astore 2
      // 21: aload 1
      // 22: monitorexit
      // 23: aload 2
      // 24: athrow
      // 25: return
   }

   protected abstract void onHandleWork(Intent var1);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int onStartCommand(Intent var1, int var2, int var3) {
      if (this.mCompatQueue != null) {
         this.mCompatWorkEnqueuer.serviceStartReceived();
         ArrayList var4 = this.mCompatQueue;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label141: {
            JobIntentService.CompatWorkItem var5;
            ArrayList var6;
            try {
               var6 = this.mCompatQueue;
               var5 = new JobIntentService.CompatWorkItem;
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label141;
            }

            if (var1 == null) {
               try {
                  var1 = new Intent();
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var28 = false;
                  break label141;
               }
            }

            label128:
            try {
               var5./* $VF: Unable to resugar constructor */<init>(this, var1, var3);
               var6.add(var5);
               this.ensureProcessorRunningLocked(true);
               // $VF: monitorexit
               return 3;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var29 = false;
               break label128;
            }
         }

         while (true) {
            Throwable var27 = var10000;

            try {
               // $VF: monitorexit
               throw var27;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var30 = false;
               continue;
            }
         }
      } else {
         return 2;
      }
   }

   public boolean onStopCurrentWork() {
      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void processorFinished() {
      ArrayList var1 = this.mCompatQueue;
      if (var1 != null) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label225: {
            ArrayList var2;
            try {
               this.mCurProcessor = null;
               var2 = this.mCompatQueue;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label225;
            }

            label213: {
               if (var2 != null) {
                  try {
                     if (var2.size() > 0) {
                        this.ensureProcessorRunningLocked(false);
                        break label213;
                     }
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var34 = false;
                     break label225;
                  }
               }

               try {
                  if (!this.mDestroyed) {
                     this.mCompatWorkEnqueuer.serviceProcessingFinished();
                  }
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var35 = false;
                  break label225;
               }
            }

            label205:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var36 = false;
               break label205;
            }
         }

         while (true) {
            Throwable var33 = var10000;

            try {
               // $VF: monitorexit
               throw var33;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var37 = false;
               continue;
            }
         }
      }
   }

   public void setInterruptIfStopped(boolean var1) {
      this.mInterruptIfStopped = var1;
   }

   final class CommandProcessor extends AsyncTask<Void, Void, Void> {
      final JobIntentService this$0;

      CommandProcessor(JobIntentService var1) {
         this.this$0 = var1;
      }

      protected Void doInBackground(Void... var1) {
         while (true) {
            JobIntentService.GenericWorkItem var2 = this.this$0.dequeueWork();
            if (var2 == null) {
               return null;
            }

            this.this$0.onHandleWork(var2.getIntent());
            var2.complete();
         }
      }

      protected void onCancelled(Void var1) {
         this.this$0.processorFinished();
      }

      protected void onPostExecute(Void var1) {
         this.this$0.processorFinished();
      }
   }

   interface CompatJobEngine {
      IBinder compatGetBinder();

      JobIntentService.GenericWorkItem dequeueWork();
   }

   static final class CompatWorkEnqueuer extends JobIntentService.WorkEnqueuer {
      private final Context mContext;
      private final WakeLock mLaunchWakeLock;
      boolean mLaunchingService;
      private final WakeLock mRunWakeLock;
      boolean mServiceProcessing;

      CompatWorkEnqueuer(Context var1, ComponentName var2) {
         super(var2);
         this.mContext = var1.getApplicationContext();
         PowerManager var4 = (PowerManager)var1.getSystemService("power");
         StringBuilder var3 = new StringBuilder();
         var3.append(var2.getClassName());
         var3.append(":launch");
         WakeLock var6 = var4.newWakeLock(1, var3.toString());
         this.mLaunchWakeLock = var6;
         var6.setReferenceCounted(false);
         var3 = new StringBuilder();
         var3.append(var2.getClassName());
         var3.append(":run");
         WakeLock var5 = var4.newWakeLock(1, var3.toString());
         this.mRunWakeLock = var5;
         var5.setReferenceCounted(false);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      void enqueueWork(Intent var1) {
         var1 = new Intent(var1);
         var1.setComponent(this.mComponentName);
         if (this.mContext.startService(var1) != null) {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label113: {
               try {
                  if (!this.mLaunchingService) {
                     this.mLaunchingService = true;
                     if (!this.mServiceProcessing) {
                        this.mLaunchWakeLock.acquire(60000L);
                     }
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label113;
               }

               label110:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label110;
               }
            }

            while (true) {
               Throwable var15 = var10000;

               try {
                  // $VF: monitorexit
                  throw var15;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var17 = false;
                  continue;
               }
            }
         }
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void serviceProcessingFinished() {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label199: {
            label194: {
               try {
                  if (!this.mServiceProcessing) {
                     break label194;
                  }

                  if (this.mLaunchingService) {
                     this.mLaunchWakeLock.acquire(60000L);
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var10001 = false;
                  break label199;
               }

               try {
                  this.mServiceProcessing = false;
                  this.mRunWakeLock.release();
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var32 = false;
                  break label199;
               }
            }

            try {
               // $VF: monitorexit
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var33 = false;
               break label199;
            }

            label181:
            try {
               return;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var34 = false;
               break label181;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var35 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void serviceProcessingStarted() {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (!this.mServiceProcessing) {
                  this.mServiceProcessing = true;
                  this.mRunWakeLock.acquire(600000L);
                  this.mLaunchWakeLock.release();
               }

               // $VF: monitorexit
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var14 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var15 = false;
               continue;
            }
         }
      }

      @Override
      public void serviceStartReceived() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 0: aload 0
         // 1: monitorenter
         // 2: aload 0
         // 3: bipush 0
         // 4: putfield androidx/core/app/JobIntentService$CompatWorkEnqueuer.mLaunchingService Z
         // 7: aload 0
         // 8: monitorexit
         // 9: return
         // a: astore 1
         // b: aload 0
         // c: monitorexit
         // d: aload 1
         // e: athrow
      }
   }

   final class CompatWorkItem implements JobIntentService.GenericWorkItem {
      final Intent mIntent;
      final int mStartId;
      final JobIntentService this$0;

      CompatWorkItem(JobIntentService var1, Intent var2, int var3) {
         this.this$0 = var1;
         this.mIntent = var2;
         this.mStartId = var3;
      }

      @Override
      public void complete() {
         this.this$0.stopSelf(this.mStartId);
      }

      @Override
      public Intent getIntent() {
         return this.mIntent;
      }
   }

   interface GenericWorkItem {
      void complete();

      Intent getIntent();
   }

   static final class JobServiceEngineImpl extends JobServiceEngine implements JobIntentService.CompatJobEngine {
      static final boolean DEBUG = false;
      static final String TAG = "JobServiceEngineImpl";
      final Object mLock = new Object();
      JobParameters mParams;
      final JobIntentService mService;

      JobServiceEngineImpl(JobIntentService var1) {
         super(var1);
         this.mService = var1;
      }

      @Override
      public IBinder compatGetBinder() {
         return this.getBinder();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public JobIntentService.GenericWorkItem dequeueWork() {
         Object var1 = this.mLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label137: {
            JobParameters var2;
            try {
               var2 = this.mParams;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label137;
            }

            if (var2 == null) {
               label130:
               try {
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label130;
               }
            } else {
               label141: {
                  try {
                     var24 = var2.dequeueWork();
                     // $VF: monitorexit
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var26 = false;
                     break label141;
                  }

                  if (var24 != null) {
                     var24.getIntent().setExtrasClassLoader(this.mService.getClassLoader());
                     return new JobIntentService.JobServiceEngineImpl.WrapperWorkItem(this, var24);
                  }

                  return null;
               }
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      }

      public boolean onStartJob(JobParameters var1) {
         this.mParams = var1;
         this.mService.ensureProcessorRunningLocked(false);
         return true;
      }

      public boolean onStopJob(JobParameters param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/core/app/JobIntentService$JobServiceEngineImpl.mService Landroidx/core/app/JobIntentService;
         // 04: invokevirtual androidx/core/app/JobIntentService.doStopCurrentWork ()Z
         // 07: istore 2
         // 08: aload 0
         // 09: getfield androidx/core/app/JobIntentService$JobServiceEngineImpl.mLock Ljava/lang/Object;
         // 0c: astore 3
         // 0d: aload 3
         // 0e: monitorenter
         // 0f: aload 0
         // 10: aconst_null
         // 11: putfield androidx/core/app/JobIntentService$JobServiceEngineImpl.mParams Landroid/app/job/JobParameters;
         // 14: aload 3
         // 15: monitorexit
         // 16: iload 2
         // 17: ireturn
         // 18: astore 1
         // 19: aload 3
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: athrow
      }

      final class WrapperWorkItem implements JobIntentService.GenericWorkItem {
         final JobWorkItem mJobWork;
         final JobIntentService.JobServiceEngineImpl this$0;

         WrapperWorkItem(JobIntentService.JobServiceEngineImpl var1, JobWorkItem var2) {
            this.this$0 = var1;
            this.mJobWork = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // $VF: Could not create synchronized statement, marking monitor enters and exits
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void complete() {
            Object var2 = this.this$0.mLock;
            synchronized (var2){} // $VF: monitorenter 

            Throwable var10000;
            label96: {
               try {
                  if (this.this$0.mParams != null) {
                     this.this$0.mParams.completeWork(this.mJobWork);
                  }

                  // $VF: monitorexit
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label96;
               }

               label93:
               try {
                  return;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var15 = false;
                  break label93;
               }
            }

            while (true) {
               Throwable var1 = var10000;

               try {
                  // $VF: monitorexit
                  throw var1;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  continue;
               }
            }
         }

         @Override
         public Intent getIntent() {
            return this.mJobWork.getIntent();
         }
      }
   }

   static final class JobWorkEnqueuer extends JobIntentService.WorkEnqueuer {
      private final JobInfo mJobInfo;
      private final JobScheduler mJobScheduler;

      JobWorkEnqueuer(Context var1, ComponentName var2, int var3) {
         super(var2);
         this.ensureJobId(var3);
         this.mJobInfo = new Builder(var3, this.mComponentName).setOverrideDeadline(0L).build();
         this.mJobScheduler = (JobScheduler)var1.getApplicationContext().getSystemService("jobscheduler");
      }

      @Override
      void enqueueWork(Intent var1) {
         this.mJobScheduler.enqueue(this.mJobInfo, new JobWorkItem(var1));
      }
   }

   abstract static class WorkEnqueuer {
      final ComponentName mComponentName;
      boolean mHasJobId;
      int mJobId;

      WorkEnqueuer(ComponentName var1) {
         this.mComponentName = var1;
      }

      abstract void enqueueWork(Intent var1);

      void ensureJobId(int var1) {
         if (!this.mHasJobId) {
            this.mHasJobId = true;
            this.mJobId = var1;
         } else if (this.mJobId != var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Given job ID ");
            var2.append(var1);
            var2.append(" is different than previous ");
            var2.append(this.mJobId);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public void serviceProcessingFinished() {
      }

      public void serviceProcessingStarted() {
      }

      public void serviceStartReceived() {
      }
   }
}
