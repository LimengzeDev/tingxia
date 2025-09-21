package com.google.firebase.database;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.core.ChildEventRegistration;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.ValueEventRegistration;
import com.google.firebase.database.core.ZombieEventManager;
import com.google.firebase.database.core.utilities.PushIdGenerator;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.BooleanNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.DoubleNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.KeyIndex;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.PathIndex;
import com.google.firebase.database.snapshot.PriorityIndex;
import com.google.firebase.database.snapshot.PriorityUtilities;
import com.google.firebase.database.snapshot.StringNode;
import com.google.firebase.database.snapshot.ValueIndex;

public class Query {
   private final boolean orderByCalled;
   protected final QueryParams params;
   protected final Path path;
   protected final Repo repo;

   Query(Repo var1, Path var2) {
      this.repo = var1;
      this.path = var2;
      this.params = QueryParams.DEFAULT_PARAMS;
      this.orderByCalled = false;
   }

   Query(Repo var1, Path var2, QueryParams var3, boolean var4) throws DatabaseException {
      this.repo = var1;
      this.path = var2;
      this.params = var3;
      this.orderByCalled = var4;
      Utilities.hardAssert(var3.isValid(), "Validation of queries failed.");
   }

   private void addEventRegistration(EventRegistration var1) {
      ZombieEventManager.getInstance().recordEventRegistration(var1);
      this.repo.scheduleNow(new Runnable(this, var1) {
         final Query this$0;
         final EventRegistration val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         @Override
         public void run() {
            this.this$0.repo.addEventCallback(this.val$listener);
         }
      });
   }

   private Query endAt(Node var1, String var2) {
      Validation.validateNullableKey(var2);
      if (!var1.isLeafNode() && !var1.isEmpty()) {
         throw new IllegalArgumentException("Can only use simple values for endAt()");
      } else {
         ChildKey var4;
         if (var2 != null) {
            var4 = ChildKey.fromString(var2);
         } else {
            var4 = null;
         }

         if (!this.params.hasEnd()) {
            QueryParams var3 = this.params.endAt(var1, var4);
            this.validateLimit(var3);
            this.validateQueryEndpoints(var3);
            Utilities.hardAssert(var3.isValid());
            return new Query(this.repo, this.path, var3, this.orderByCalled);
         } else {
            throw new IllegalArgumentException("Can't call endAt() or equalTo() multiple times");
         }
      }
   }

   private Query endBefore(Node var1, String var2) {
      return this.endAt(var1, PushIdGenerator.predecessor(var2));
   }

   private void removeEventRegistration(EventRegistration var1) {
      ZombieEventManager.getInstance().zombifyForRemove(var1);
      this.repo.scheduleNow(new Runnable(this, var1) {
         final Query this$0;
         final EventRegistration val$registration;

         {
            this.this$0 = var1;
            this.val$registration = var2;
         }

         @Override
         public void run() {
            this.this$0.repo.removeEventCallback(this.val$registration);
         }
      });
   }

   private Query startAfter(Node var1, String var2) {
      return this.startAt(var1, PushIdGenerator.successor(var2));
   }

   private Query startAt(Node var1, String var2) {
      Validation.validateNullableKey(var2);
      if (!var1.isLeafNode() && !var1.isEmpty()) {
         throw new IllegalArgumentException("Can only use simple values for startAt() and startAfter()");
      } else if (!this.params.hasStart()) {
         ChildKey var3 = null;
         if (var2 != null) {
            if (var2.equals("[MIN_NAME]")) {
               var3 = ChildKey.getMinName();
            } else if (var2.equals("[MAX_KEY]")) {
               var3 = ChildKey.getMaxName();
            } else {
               var3 = ChildKey.fromString(var2);
            }
         }

         QueryParams var4 = this.params.startAt(var1, var3);
         this.validateLimit(var4);
         this.validateQueryEndpoints(var4);
         Utilities.hardAssert(var4.isValid());
         return new Query(this.repo, this.path, var4, this.orderByCalled);
      } else {
         throw new IllegalArgumentException("Can't call startAt(), startAfte(), or equalTo() multiple times");
      }
   }

   private void validateEqualToCall() {
      if (!this.params.hasStart()) {
         if (this.params.hasEnd()) {
            throw new IllegalArgumentException("Cannot combine equalTo() with endAt() or endBefore()");
         }
      } else {
         throw new IllegalArgumentException("Cannot combine equalTo() with startAt() or startAfter()");
      }
   }

   private void validateLimit(QueryParams var1) {
      if (var1.hasStart() && var1.hasEnd() && var1.hasLimit() && !var1.hasAnchoredLimit()) {
         throw new IllegalArgumentException(
            "Can't combine startAt(), startAfter(), endAt(), endBefore(), and limit(). Use limitToFirst() or limitToLast() instead"
         );
      }
   }

   private void validateNoOrderByCall() {
      if (this.orderByCalled) {
         throw new IllegalArgumentException("You can't combine multiple orderBy calls!");
      }
   }

   private void validateQueryEndpoints(QueryParams var1) {
      if (var1.getIndex().equals(KeyIndex.getInstance())) {
         if (var1.hasStart()) {
            Node var2 = var1.getIndexStartValue();
            if (!Objects.equal(var1.getIndexStartName(), ChildKey.getMinName()) || !(var2 instanceof StringNode)) {
               throw new IllegalArgumentException(
                  "You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported"
               );
            }
         }

         if (var1.hasEnd()) {
            Node var3 = var1.getIndexEndValue();
            if (!var1.getIndexEndName().equals(ChildKey.getMaxName()) || !(var3 instanceof StringNode)) {
               throw new IllegalArgumentException(
                  "You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported"
               );
            }
         }
      } else if (var1.getIndex().equals(PriorityIndex.getInstance())
         && (
            var1.hasStart() && !PriorityUtilities.isValidPriority(var1.getIndexStartValue())
               || var1.hasEnd() && !PriorityUtilities.isValidPriority(var1.getIndexEndValue())
         )) {
         throw new IllegalArgumentException(
            "When using orderByPriority(), values provided to startAt(), startAfter(), endAt(), endBefore(), or equalTo() must be valid priorities."
         );
      }
   }

   public ChildEventListener addChildEventListener(ChildEventListener var1) {
      this.addEventRegistration(new ChildEventRegistration(this.repo, var1, this.getSpec()));
      return var1;
   }

   public void addListenerForSingleValueEvent(ValueEventListener var1) {
      this.addEventRegistration(new ValueEventRegistration(this.repo, new ValueEventListener(this, var1) {
         final Query this$0;
         final ValueEventListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         @Override
         public void onCancelled(DatabaseError var1) {
            this.val$listener.onCancelled(var1);
         }

         @Override
         public void onDataChange(DataSnapshot var1) {
            this.this$0.removeEventListener(this);
            this.val$listener.onDataChange(var1);
         }
      }, this.getSpec()));
   }

   public ValueEventListener addValueEventListener(ValueEventListener var1) {
      this.addEventRegistration(new ValueEventRegistration(this.repo, var1, this.getSpec()));
      return var1;
   }

   public Query endAt(double var1) {
      return this.endAt(var1, null);
   }

   public Query endAt(double var1, String var3) {
      return this.endAt(new DoubleNode(var1, PriorityUtilities.NullPriority()), var3);
   }

   public Query endAt(String var1) {
      return this.endAt(var1, null);
   }

   public Query endAt(String var1, String var2) {
      Object var3;
      if (var1 != null) {
         var3 = new StringNode(var1, PriorityUtilities.NullPriority());
      } else {
         var3 = EmptyNode.Empty();
      }

      return this.endAt((Node)var3, var2);
   }

   public Query endAt(boolean var1) {
      return this.endAt(var1, null);
   }

   public Query endAt(boolean var1, String var2) {
      return this.endAt(new BooleanNode(var1, PriorityUtilities.NullPriority()), var2);
   }

   public Query endBefore(double var1) {
      return this.endAt(var1, ChildKey.getMinName().asString());
   }

   public Query endBefore(double var1, String var3) {
      return this.endBefore(new DoubleNode(var1, PriorityUtilities.NullPriority()), var3);
   }

   public Query endBefore(String var1) {
      return var1 != null && this.params.getIndex().equals(KeyIndex.getInstance())
         ? this.endAt(PushIdGenerator.predecessor(var1))
         : this.endAt(var1, ChildKey.getMinName().asString());
   }

   public Query endBefore(String var1, String var2) {
      String var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (this.params.getIndex().equals(KeyIndex.getInstance())) {
            var3 = PushIdGenerator.predecessor(var1);
         }
      }

      Object var4;
      if (var3 != null) {
         var4 = new StringNode(var3, PriorityUtilities.NullPriority());
      } else {
         var4 = EmptyNode.Empty();
      }

      return this.endBefore((Node)var4, var2);
   }

   public Query endBefore(boolean var1) {
      return this.endAt(var1, ChildKey.getMinName().asString());
   }

   public Query endBefore(boolean var1, String var2) {
      return this.endBefore(new BooleanNode(var1, PriorityUtilities.NullPriority()), var2);
   }

   public Query equalTo(double var1) {
      this.validateEqualToCall();
      return this.startAt(var1).endAt(var1);
   }

   public Query equalTo(double var1, String var3) {
      this.validateEqualToCall();
      return this.startAt(var1, var3).endAt(var1, var3);
   }

   public Query equalTo(String var1) {
      this.validateEqualToCall();
      return this.startAt(var1).endAt(var1);
   }

   public Query equalTo(String var1, String var2) {
      this.validateEqualToCall();
      return this.startAt(var1, var2).endAt(var1, var2);
   }

   public Query equalTo(boolean var1) {
      this.validateEqualToCall();
      return this.startAt(var1).endAt(var1);
   }

   public Query equalTo(boolean var1, String var2) {
      this.validateEqualToCall();
      return this.startAt(var1, var2).endAt(var1, var2);
   }

   public Task<DataSnapshot> get() {
      return this.repo.getValue(this);
   }

   public Path getPath() {
      return this.path;
   }

   public DatabaseReference getRef() {
      return new DatabaseReference(this.repo, this.getPath());
   }

   public Repo getRepo() {
      return this.repo;
   }

   public QuerySpec getSpec() {
      return new QuerySpec(this.path, this.params);
   }

   public void keepSynced(boolean var1) {
      if (!this.path.isEmpty() && this.path.getFront().equals(ChildKey.getInfoKey())) {
         throw new DatabaseException("Can't call keepSynced() on .info paths.");
      } else {
         this.repo.scheduleNow(new Runnable(this, var1) {
            final Query this$0;
            final boolean val$keepSynced;

            {
               this.this$0 = var1;
               this.val$keepSynced = var2;
            }

            @Override
            public void run() {
               this.this$0.repo.keepSynced(this.this$0.getSpec(), this.val$keepSynced);
            }
         });
      }
   }

   public Query limitToFirst(int var1) {
      if (var1 > 0) {
         if (!this.params.hasLimit()) {
            return new Query(this.repo, this.path, this.params.limitToFirst(var1), this.orderByCalled);
         } else {
            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
         }
      } else {
         throw new IllegalArgumentException("Limit must be a positive integer!");
      }
   }

   public Query limitToLast(int var1) {
      if (var1 > 0) {
         if (!this.params.hasLimit()) {
            return new Query(this.repo, this.path, this.params.limitToLast(var1), this.orderByCalled);
         } else {
            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
         }
      } else {
         throw new IllegalArgumentException("Limit must be a positive integer!");
      }
   }

   public Query orderByChild(String var1) {
      java.util.Objects.requireNonNull(var1, "Key can't be null");
      if (var1.equals("$key") || var1.equals(".key")) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Can't use '");
         var6.append(var1);
         var6.append("' as path, please use orderByKey() instead!");
         throw new IllegalArgumentException(var6.toString());
      } else if (var1.equals("$priority") || var1.equals(".priority")) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Can't use '");
         var5.append(var1);
         var5.append("' as path, please use orderByPriority() instead!");
         throw new IllegalArgumentException(var5.toString());
      } else if (!var1.equals("$value") && !var1.equals(".value")) {
         Validation.validatePathString(var1);
         this.validateNoOrderByCall();
         Path var3 = new Path(var1);
         if (var3.size() != 0) {
            PathIndex var4 = new PathIndex(var3);
            return new Query(this.repo, this.path, this.params.orderBy(var4), true);
         } else {
            throw new IllegalArgumentException("Can't use empty path, use orderByValue() instead!");
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Can't use '");
         var2.append(var1);
         var2.append("' as path, please use orderByValue() instead!");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public Query orderByKey() {
      this.validateNoOrderByCall();
      QueryParams var1 = this.params.orderBy(KeyIndex.getInstance());
      this.validateQueryEndpoints(var1);
      return new Query(this.repo, this.path, var1, true);
   }

   public Query orderByPriority() {
      this.validateNoOrderByCall();
      QueryParams var1 = this.params.orderBy(PriorityIndex.getInstance());
      this.validateQueryEndpoints(var1);
      return new Query(this.repo, this.path, var1, true);
   }

   public Query orderByValue() {
      this.validateNoOrderByCall();
      return new Query(this.repo, this.path, this.params.orderBy(ValueIndex.getInstance()), true);
   }

   public void removeEventListener(ChildEventListener var1) {
      java.util.Objects.requireNonNull(var1, "listener must not be null");
      this.removeEventRegistration(new ChildEventRegistration(this.repo, var1, this.getSpec()));
   }

   public void removeEventListener(ValueEventListener var1) {
      java.util.Objects.requireNonNull(var1, "listener must not be null");
      this.removeEventRegistration(new ValueEventRegistration(this.repo, var1, this.getSpec()));
   }

   public Query startAfter(double var1) {
      return this.startAt(var1, ChildKey.getMaxName().asString());
   }

   public Query startAfter(double var1, String var3) {
      return this.startAfter(new DoubleNode(var1, PriorityUtilities.NullPriority()), var3);
   }

   public Query startAfter(String var1) {
      return var1 != null && this.params.getIndex().equals(KeyIndex.getInstance())
         ? this.startAt(PushIdGenerator.successor(var1))
         : this.startAt(var1, ChildKey.getMaxName().asString());
   }

   public Query startAfter(String var1, String var2) {
      String var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (this.params.getIndex().equals(KeyIndex.getInstance())) {
            var3 = PushIdGenerator.successor(var1);
         }
      }

      Object var4;
      if (var3 != null) {
         var4 = new StringNode(var3, PriorityUtilities.NullPriority());
      } else {
         var4 = EmptyNode.Empty();
      }

      return this.startAfter((Node)var4, var2);
   }

   public Query startAfter(boolean var1) {
      return this.startAt(var1, ChildKey.getMaxName().asString());
   }

   public Query startAfter(boolean var1, String var2) {
      return this.startAfter(new BooleanNode(var1, PriorityUtilities.NullPriority()), var2);
   }

   public Query startAt(double var1) {
      return this.startAt(var1, null);
   }

   public Query startAt(double var1, String var3) {
      return this.startAt(new DoubleNode(var1, PriorityUtilities.NullPriority()), var3);
   }

   public Query startAt(String var1) {
      return this.startAt(var1, null);
   }

   public Query startAt(String var1, String var2) {
      Object var3;
      if (var1 != null) {
         var3 = new StringNode(var1, PriorityUtilities.NullPriority());
      } else {
         var3 = EmptyNode.Empty();
      }

      return this.startAt((Node)var3, var2);
   }

   public Query startAt(boolean var1) {
      return this.startAt(var1, null);
   }

   public Query startAt(boolean var1, String var2) {
      return this.startAt(new BooleanNode(var1, PriorityUtilities.NullPriority()), var2);
   }
}
