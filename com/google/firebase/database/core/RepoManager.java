package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import java.util.HashMap;
import java.util.Map;

public class RepoManager {
   private static final RepoManager instance = new RepoManager();
   private final Map<Context, Map<String, Repo>> repos = new HashMap<>();

   public static void clear() {
      instance.clearRepos();
   }

   private void clearRepos() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 0b: invokeinterface java/util/Map.clear ()V 1
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 1
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 1
      // 17: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Repo createLocalRepo(Context var1, RepoInfo var2, FirebaseDatabase var3) throws DatabaseException {
      var1.freeze();
      StringBuilder var4 = new StringBuilder();
      var4.append("https://");
      var4.append(var2.host);
      var4.append("/");
      var4.append(var2.namespace);
      String var5 = var4.toString();
      Map var30 = this.repos;
      synchronized (var30){} // $VF: monitorenter 

      Throwable var10000;
      label144: {
         try {
            if (!this.repos.containsKey(var1)) {
               HashMap var6 = new HashMap();
               this.repos.put(var1, var6);
            }
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label144;
         }

         try {
            Map var31 = this.repos.get(var1);
            if (!var31.containsKey(var5)) {
               Repo var7 = new Repo(var2, var1, var3);
               var31.put(var5, var7);
               // $VF: monitorexit
               return var7;
            }
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var32 = false;
            break label144;
         }

         label131:
         try {
            IllegalStateException var29 = new IllegalStateException("createLocalRepo() called for existing repo.");
            throw var29;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var33 = false;
            break label131;
         }
      }

      while (true) {
         Throwable var28 = var10000;

         try {
            // $VF: monitorexit
            throw var28;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var34 = false;
            continue;
         }
      }
   }

   public static Repo createRepo(Context var0, RepoInfo var1, FirebaseDatabase var2) throws DatabaseException {
      return instance.createLocalRepo(var0, var1, var2);
   }

   private Repo getLocalRepo(Context param1, RepoInfo param2) throws DatabaseException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual com/google/firebase/database/core/Context.freeze ()V
      // 04: new java/lang/StringBuilder
      // 07: dup
      // 08: invokespecial java/lang/StringBuilder.<init> ()V
      // 0b: astore 3
      // 0c: aload 3
      // 0d: ldc "https://"
      // 0f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12: pop
      // 13: aload 3
      // 14: aload 2
      // 15: getfield com/google/firebase/database/core/RepoInfo.host Ljava/lang/String;
      // 18: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b: pop
      // 1c: aload 3
      // 1d: ldc "/"
      // 1f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 22: pop
      // 23: aload 3
      // 24: aload 2
      // 25: getfield com/google/firebase/database/core/RepoInfo.namespace Ljava/lang/String;
      // 28: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2b: pop
      // 2c: aload 3
      // 2d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 30: astore 4
      // 32: aload 0
      // 33: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 36: astore 3
      // 37: aload 3
      // 38: monitorenter
      // 39: aload 0
      // 3a: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 3d: aload 1
      // 3e: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 43: ifeq 5d
      // 46: aload 0
      // 47: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 4a: aload 1
      // 4b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 50: checkcast java/util/Map
      // 53: aload 4
      // 55: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 5a: ifne 69
      // 5d: invokestatic com/google/firebase/FirebaseApp.getInstance ()Lcom/google/firebase/FirebaseApp;
      // 60: aload 2
      // 61: aload 1
      // 62: checkcast com/google/firebase/database/core/DatabaseConfig
      // 65: invokestatic com/google/firebase/database/InternalHelpers.createDatabaseForTests (Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/database/core/RepoInfo;Lcom/google/firebase/database/core/DatabaseConfig;)Lcom/google/firebase/database/FirebaseDatabase;
      // 68: pop
      // 69: aload 0
      // 6a: getfield com/google/firebase/database/core/RepoManager.repos Ljava/util/Map;
      // 6d: aload 1
      // 6e: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 73: checkcast java/util/Map
      // 76: aload 4
      // 78: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 7d: checkcast com/google/firebase/database/core/Repo
      // 80: astore 1
      // 81: aload 3
      // 82: monitorexit
      // 83: aload 1
      // 84: areturn
      // 85: astore 1
      // 86: aload 3
      // 87: monitorexit
      // 88: aload 1
      // 89: athrow
   }

   public static Repo getRepo(Context var0, RepoInfo var1) throws DatabaseException {
      return instance.getLocalRepo(var0, var1);
   }

   public static void interrupt(Context var0) {
      instance.interruptInternal(var0);
   }

   public static void interrupt(Repo var0) {
      var0.scheduleNow(new Runnable(var0) {
         final Repo val$repo;

         {
            this.val$repo = var1;
         }

         @Override
         public void run() {
            this.val$repo.interrupt();
         }
      });
   }

   private void interruptInternal(Context var1) {
      RunLoop var2 = var1.getRunLoop();
      if (var2 != null) {
         var2.scheduleNow(
            new Runnable(this, var1) {
               final RepoManager this$0;
               final Context val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               @Override
               public void run() {
                  // $VF: Couldn't be decompiled
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  //
                  // Bytecode:
                  // 00: aload 0
                  // 01: getfield com/google/firebase/database/core/RepoManager$3.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 04: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 07: astore 2
                  // 08: aload 2
                  // 09: monitorenter
                  // 0a: aload 0
                  // 0b: getfield com/google/firebase/database/core/RepoManager$3.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 0e: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 11: aload 0
                  // 12: getfield com/google/firebase/database/core/RepoManager$3.val$ctx Lcom/google/firebase/database/core/Context;
                  // 15: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
                  // 1a: ifeq 75
                  // 1d: aload 0
                  // 1e: getfield com/google/firebase/database/core/RepoManager$3.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 21: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 24: aload 0
                  // 25: getfield com/google/firebase/database/core/RepoManager$3.val$ctx Lcom/google/firebase/database/core/Context;
                  // 28: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
                  // 2d: checkcast java/util/Map
                  // 30: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
                  // 35: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
                  // 3a: astore 3
                  // 3b: bipush 1
                  // 3c: istore 1
                  // 3d: aload 3
                  // 3e: invokeinterface java/util/Iterator.hasNext ()Z 1
                  // 43: ifeq 6a
                  // 46: aload 3
                  // 47: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
                  // 4c: checkcast com/google/firebase/database/core/Repo
                  // 4f: astore 4
                  // 51: aload 4
                  // 53: invokevirtual com/google/firebase/database/core/Repo.interrupt ()V
                  // 56: iload 1
                  // 57: ifeq 65
                  // 5a: aload 4
                  // 5c: invokevirtual com/google/firebase/database/core/Repo.hasListeners ()Z
                  // 5f: ifne 65
                  // 62: goto 3b
                  // 65: bipush 0
                  // 66: istore 1
                  // 67: goto 3d
                  // 6a: iload 1
                  // 6b: ifeq 75
                  // 6e: aload 0
                  // 6f: getfield com/google/firebase/database/core/RepoManager$3.val$ctx Lcom/google/firebase/database/core/Context;
                  // 72: invokevirtual com/google/firebase/database/core/Context.stop ()V
                  // 75: aload 2
                  // 76: monitorexit
                  // 77: return
                  // 78: astore 3
                  // 79: aload 2
                  // 7a: monitorexit
                  // 7b: aload 3
                  // 7c: athrow
               }
            }
         );
      }
   }

   public static void resume(Context var0) {
      instance.resumeInternal(var0);
   }

   public static void resume(Repo var0) {
      var0.scheduleNow(new Runnable(var0) {
         final Repo val$repo;

         {
            this.val$repo = var1;
         }

         @Override
         public void run() {
            this.val$repo.resume();
         }
      });
   }

   private void resumeInternal(Context var1) {
      RunLoop var2 = var1.getRunLoop();
      if (var2 != null) {
         var2.scheduleNow(
            new Runnable(this, var1) {
               final RepoManager this$0;
               final Context val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               @Override
               public void run() {
                  // $VF: Couldn't be decompiled
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  //
                  // Bytecode:
                  // 00: aload 0
                  // 01: getfield com/google/firebase/database/core/RepoManager$4.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 04: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 07: astore 1
                  // 08: aload 1
                  // 09: monitorenter
                  // 0a: aload 0
                  // 0b: getfield com/google/firebase/database/core/RepoManager$4.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 0e: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 11: aload 0
                  // 12: getfield com/google/firebase/database/core/RepoManager$4.val$ctx Lcom/google/firebase/database/core/Context;
                  // 15: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
                  // 1a: ifeq 53
                  // 1d: aload 0
                  // 1e: getfield com/google/firebase/database/core/RepoManager$4.this$0 Lcom/google/firebase/database/core/RepoManager;
                  // 21: invokestatic com/google/firebase/database/core/RepoManager.access$000 (Lcom/google/firebase/database/core/RepoManager;)Ljava/util/Map;
                  // 24: aload 0
                  // 25: getfield com/google/firebase/database/core/RepoManager$4.val$ctx Lcom/google/firebase/database/core/Context;
                  // 28: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
                  // 2d: checkcast java/util/Map
                  // 30: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
                  // 35: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
                  // 3a: astore 2
                  // 3b: aload 2
                  // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
                  // 41: ifeq 53
                  // 44: aload 2
                  // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
                  // 4a: checkcast com/google/firebase/database/core/Repo
                  // 4d: invokevirtual com/google/firebase/database/core/Repo.resume ()V
                  // 50: goto 3b
                  // 53: aload 1
                  // 54: monitorexit
                  // 55: return
                  // 56: astore 2
                  // 57: aload 1
                  // 58: monitorexit
                  // 59: aload 2
                  // 5a: athrow
               }
            }
         );
      }
   }
}
