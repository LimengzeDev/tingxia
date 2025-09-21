package com.google.firebase.database;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Map;

public class OnDisconnect {
   private Path path;
   private Repo repo;

   OnDisconnect(Repo var1, Path var2) {
      this.repo = var1;
      this.path = var2;
   }

   private Task<Void> cancelInternal(DatabaseReference.CompletionListener var1) {
      Pair var2 = Utilities.wrapOnComplete(var1);
      this.repo.scheduleNow(new Runnable(this, var2) {
         final OnDisconnect this$0;
         final Pair val$wrapped;

         {
            this.this$0 = var1;
            this.val$wrapped = var2;
         }

         @Override
         public void run() {
            this.this$0.repo.onDisconnectCancel(this.this$0.path, (DatabaseReference.CompletionListener)this.val$wrapped.getSecond());
         }
      });
      return (Task<Void>)var2.getFirst();
   }

   private Task<Void> onDisconnectSetInternal(Object var1, Node var2, DatabaseReference.CompletionListener var3) {
      Validation.validateWritablePath(this.path);
      ValidationPath.validateWithObject(this.path, var1);
      var1 = CustomClassMapper.convertToPlainJavaTypes(var1);
      Validation.validateWritableObject(var1);
      var1 = NodeUtilities.NodeFromJSON(var1, var2);
      Pair var6 = Utilities.wrapOnComplete(var3);
      this.repo.scheduleNow(new Runnable(this, var1, var6) {
         final OnDisconnect this$0;
         final Node val$node;
         final Pair val$wrapped;

         {
            this.this$0 = var1;
            this.val$node = var2;
            this.val$wrapped = var3;
         }

         @Override
         public void run() {
            this.this$0.repo.onDisconnectSetValue(this.this$0.path, this.val$node, (DatabaseReference.CompletionListener)this.val$wrapped.getSecond());
         }
      });
      return (Task<Void>)var6.getFirst();
   }

   private Task<Void> updateChildrenInternal(Map<String, Object> var1, DatabaseReference.CompletionListener var2) {
      Map var3 = Validation.parseAndValidateUpdate(this.path, var1);
      Pair var4 = Utilities.wrapOnComplete(var2);
      this.repo
         .scheduleNow(
            new Runnable(this, var3, var4, var1) {
               final OnDisconnect this$0;
               final Map val$parsedUpdate;
               final Map val$update;
               final Pair val$wrapped;

               {
                  this.this$0 = var1;
                  this.val$parsedUpdate = var2;
                  this.val$wrapped = var3;
                  this.val$update = var4;
               }

               @Override
               public void run() {
                  this.this$0
                     .repo
                     .onDisconnectUpdate(
                        this.this$0.path, this.val$parsedUpdate, (DatabaseReference.CompletionListener)this.val$wrapped.getSecond(), this.val$update
                     );
               }
            }
         );
      return (Task<Void>)var4.getFirst();
   }

   public Task<Void> cancel() {
      return this.cancelInternal(null);
   }

   public void cancel(DatabaseReference.CompletionListener var1) {
      this.cancelInternal(var1);
   }

   public Task<Void> removeValue() {
      return this.setValue(null);
   }

   public void removeValue(DatabaseReference.CompletionListener var1) {
      this.setValue(null, var1);
   }

   public Task<Void> setValue(Object var1) {
      return this.onDisconnectSetInternal(var1, PriorityUtilities.NullPriority(), null);
   }

   public Task<Void> setValue(Object var1, double var2) {
      return this.onDisconnectSetInternal(var1, PriorityUtilities.parsePriority(this.path, var2), null);
   }

   public Task<Void> setValue(Object var1, String var2) {
      return this.onDisconnectSetInternal(var1, PriorityUtilities.parsePriority(this.path, var2), null);
   }

   public void setValue(Object var1, double var2, DatabaseReference.CompletionListener var4) {
      this.onDisconnectSetInternal(var1, PriorityUtilities.parsePriority(this.path, var2), var4);
   }

   public void setValue(Object var1, DatabaseReference.CompletionListener var2) {
      this.onDisconnectSetInternal(var1, PriorityUtilities.NullPriority(), var2);
   }

   public void setValue(Object var1, String var2, DatabaseReference.CompletionListener var3) {
      this.onDisconnectSetInternal(var1, PriorityUtilities.parsePriority(this.path, var2), var3);
   }

   public void setValue(Object var1, Map var2, DatabaseReference.CompletionListener var3) {
      this.onDisconnectSetInternal(var1, PriorityUtilities.parsePriority(this.path, var2), var3);
   }

   public Task<Void> updateChildren(Map<String, Object> var1) {
      return this.updateChildrenInternal(var1, null);
   }

   public void updateChildren(Map<String, Object> var1, DatabaseReference.CompletionListener var2) {
      this.updateChildrenInternal(var1, var2);
   }
}
