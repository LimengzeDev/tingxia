package com.google.firebase.database;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoManager;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.ParsedUrl;
import com.google.firebase.database.core.utilities.PushIdGenerator;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Objects;

public class DatabaseReference extends Query {
   private static DatabaseConfig defaultConfig;

   DatabaseReference(Repo var1, Path var2) {
      super(var1, var2);
   }

   private DatabaseReference(ParsedUrl var1, DatabaseConfig var2) {
      this(RepoManager.getRepo(var2, var1.repoInfo), var1.path);
   }

   DatabaseReference(String var1, DatabaseConfig var2) {
      this(Utilities.parseUrl(var1), var2);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static DatabaseConfig getDefaultConfig() {
      Class<DatabaseReference> var0 = DatabaseReference.class;
      synchronized (var0){} // $VF: monitorenter 

      DatabaseConfig var4;
      try {
         if (defaultConfig == null) {
            var4 = new DatabaseConfig();
            defaultConfig = var4;
         }

         var4 = defaultConfig;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public static void goOffline() {
      goOffline(getDefaultConfig());
   }

   static void goOffline(DatabaseConfig var0) {
      RepoManager.interrupt(var0);
   }

   public static void goOnline() {
      goOnline(getDefaultConfig());
   }

   static void goOnline(DatabaseConfig var0) {
      RepoManager.resume(var0);
   }

   private Task<Void> setPriorityInternal(Node var1, DatabaseReference.CompletionListener var2) {
      Validation.validateWritablePath(this.getPath());
      Pair var3 = Utilities.wrapOnComplete(var2);
      this.repo
         .scheduleNow(
            new Runnable(this, var1, var3) {
               final DatabaseReference this$0;
               final Node val$priority;
               final Pair val$wrapped;

               {
                  this.this$0 = var1;
                  this.val$priority = var2;
                  this.val$wrapped = var3;
               }

               @Override
               public void run() {
                  this.this$0
                     .repo
                     .setValue(
                        this.this$0.getPath().child(ChildKey.getPriorityKey()),
                        this.val$priority,
                        (DatabaseReference.CompletionListener)this.val$wrapped.getSecond()
                     );
               }
            }
         );
      return (Task<Void>)var3.getFirst();
   }

   private Task<Void> setValueInternal(Object var1, Node var2, DatabaseReference.CompletionListener var3) {
      Validation.validateWritablePath(this.getPath());
      ValidationPath.validateWithObject(this.getPath(), var1);
      var1 = CustomClassMapper.convertToPlainJavaTypes(var1);
      Validation.validateWritableObject(var1);
      var1 = NodeUtilities.NodeFromJSON(var1, var2);
      Pair var6 = Utilities.wrapOnComplete(var3);
      this.repo.scheduleNow(new Runnable(this, var1, var6) {
         final DatabaseReference this$0;
         final Node val$node;
         final Pair val$wrapped;

         {
            this.this$0 = var1;
            this.val$node = var2;
            this.val$wrapped = var3;
         }

         @Override
         public void run() {
            this.this$0.repo.setValue(this.this$0.getPath(), this.val$node, (DatabaseReference.CompletionListener)this.val$wrapped.getSecond());
         }
      });
      return (Task<Void>)var6.getFirst();
   }

   private Task<Void> updateChildrenInternal(Map<String, Object> var1, DatabaseReference.CompletionListener var2) {
      Objects.requireNonNull(var1, "Can't pass null for argument 'update' in updateChildren()");
      Map var3 = CustomClassMapper.convertToPlainJavaTypes(var1);
      CompoundWrite var4 = CompoundWrite.fromPathMerge(Validation.parseAndValidateUpdate(this.getPath(), var3));
      Pair var5 = Utilities.wrapOnComplete(var2);
      this.repo
         .scheduleNow(
            new Runnable(this, var4, var5, var3) {
               final DatabaseReference this$0;
               final Map val$bouncedUpdate;
               final CompoundWrite val$merge;
               final Pair val$wrapped;

               {
                  this.this$0 = var1;
                  this.val$merge = var2;
                  this.val$wrapped = var3;
                  this.val$bouncedUpdate = var4;
               }

               @Override
               public void run() {
                  this.this$0
                     .repo
                     .updateChildren(
                        this.this$0.getPath(), this.val$merge, (DatabaseReference.CompletionListener)this.val$wrapped.getSecond(), this.val$bouncedUpdate
                     );
               }
            }
         );
      return (Task<Void>)var5.getFirst();
   }

   public DatabaseReference child(String var1) {
      Objects.requireNonNull(var1, "Can't pass null for argument 'pathString' in child()");
      if (this.getPath().isEmpty()) {
         Validation.validateRootPathString(var1);
      } else {
         Validation.validatePathString(var1);
      }

      Path var2 = this.getPath().child(new Path(var1));
      return new DatabaseReference(this.repo, var2);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof DatabaseReference && this.toString().equals(var1.toString())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public FirebaseDatabase getDatabase() {
      return this.repo.getDatabase();
   }

   public String getKey() {
      return this.getPath().isEmpty() ? null : this.getPath().getBack().asString();
   }

   public DatabaseReference getParent() {
      Path var1 = this.getPath().getParent();
      return var1 != null ? new DatabaseReference(this.repo, var1) : null;
   }

   public DatabaseReference getRoot() {
      return new DatabaseReference(this.repo, new Path(""));
   }

   @Override
   public int hashCode() {
      return this.toString().hashCode();
   }

   public OnDisconnect onDisconnect() {
      Validation.validateWritablePath(this.getPath());
      return new OnDisconnect(this.repo, this.getPath());
   }

   public DatabaseReference push() {
      ChildKey var1 = ChildKey.fromString(PushIdGenerator.generatePushChildName(this.repo.getServerTime()));
      return new DatabaseReference(this.repo, this.getPath().child(var1));
   }

   public Task<Void> removeValue() {
      return this.setValue(null);
   }

   public void removeValue(DatabaseReference.CompletionListener var1) {
      this.setValue(null, var1);
   }

   public void runTransaction(Transaction.Handler var1) {
      this.runTransaction(var1, true);
   }

   public void runTransaction(Transaction.Handler var1, boolean var2) {
      Objects.requireNonNull(var1, "Can't pass null for argument 'handler' in runTransaction()");
      Validation.validateWritablePath(this.getPath());
      this.repo.scheduleNow(new Runnable(this, var1, var2) {
         final DatabaseReference this$0;
         final boolean val$fireLocalEvents;
         final Transaction.Handler val$handler;

         {
            this.this$0 = var1;
            this.val$handler = var2;
            this.val$fireLocalEvents = var3;
         }

         @Override
         public void run() {
            this.this$0.repo.startTransaction(this.this$0.getPath(), this.val$handler, this.val$fireLocalEvents);
         }
      });
   }

   void setHijackHash(boolean var1) {
      this.repo.scheduleNow(new Runnable(this, var1) {
         final DatabaseReference this$0;
         final boolean val$hijackHash;

         {
            this.this$0 = var1;
            this.val$hijackHash = var2;
         }

         @Override
         public void run() {
            this.this$0.repo.setHijackHash(this.val$hijackHash);
         }
      });
   }

   public Task<Void> setPriority(Object var1) {
      return this.setPriorityInternal(PriorityUtilities.parsePriority(this.path, var1), null);
   }

   public void setPriority(Object var1, DatabaseReference.CompletionListener var2) {
      this.setPriorityInternal(PriorityUtilities.parsePriority(this.path, var1), var2);
   }

   public Task<Void> setValue(Object var1) {
      return this.setValueInternal(var1, PriorityUtilities.parsePriority(this.path, null), null);
   }

   public Task<Void> setValue(Object var1, Object var2) {
      return this.setValueInternal(var1, PriorityUtilities.parsePriority(this.path, var2), null);
   }

   public void setValue(Object var1, DatabaseReference.CompletionListener var2) {
      this.setValueInternal(var1, PriorityUtilities.parsePriority(this.path, null), var2);
   }

   public void setValue(Object var1, Object var2, DatabaseReference.CompletionListener var3) {
      this.setValueInternal(var1, PriorityUtilities.parsePriority(this.path, var2), var3);
   }

   @Override
   public String toString() {
      DatabaseReference var2 = this.getParent();
      if (var2 == null) {
         return this.repo.toString();
      } else {
         try {
            StringBuilder var4 = new StringBuilder();
            var4.append(var2.toString());
            var4.append("/");
            var4.append(URLEncoder.encode(this.getKey(), "UTF-8").replace("+", "%20"));
            return var4.toString();
         } catch (UnsupportedEncodingException var3) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Failed to URLEncode key: ");
            var1.append(this.getKey());
            throw new DatabaseException(var1.toString(), var3);
         }
      }
   }

   public Task<Void> updateChildren(Map<String, Object> var1) {
      return this.updateChildrenInternal(var1, null);
   }

   public void updateChildren(Map<String, Object> var1, DatabaseReference.CompletionListener var2) {
      this.updateChildrenInternal(var1, var2);
   }

   public interface CompletionListener {
      void onComplete(DatabaseError var1, DatabaseReference var2);
   }
}
