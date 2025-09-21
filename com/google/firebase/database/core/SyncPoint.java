package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.core.view.View;
import com.google.firebase.database.core.view.ViewCache;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class SyncPoint {
   private final PersistenceManager persistenceManager;
   private final Map<QueryParams, View> views = new HashMap<>();

   public SyncPoint(PersistenceManager var1) {
      this.persistenceManager = var1;
   }

   private List<DataEvent> applyOperationToView(View var1, Operation var2, WriteTreeRef var3, Node var4) {
      View.OperationResult var7 = var1.applyOperation(var2, var3, var4);
      if (!var1.getQuery().loadsAllData()) {
         HashSet var8 = new HashSet();
         HashSet var6 = new HashSet();

         for (Change var5 : var7.changes) {
            Event.EventType var9 = var5.getEventType();
            if (var9 == Event.EventType.CHILD_ADDED) {
               var6.add(var5.getChildKey());
            } else if (var9 == Event.EventType.CHILD_REMOVED) {
               var8.add(var5.getChildKey());
            }
         }

         if (!var6.isEmpty() || !var8.isEmpty()) {
            this.persistenceManager.updateTrackedQueryKeys(var1.getQuery(), var6, var8);
         }
      }

      return var7.events;
   }

   public List<DataEvent> addEventRegistration(EventRegistration var1, WriteTreeRef var2, CacheNode var3) {
      QuerySpec var4 = var1.getQuerySpec();
      View var7 = this.getView(var4, var2, var3);
      if (!var4.loadsAllData()) {
         HashSet var6 = new HashSet();
         Iterator var5 = var7.getEventCache().iterator();

         while (var5.hasNext()) {
            var6.add(((NamedNode)var5.next()).getName());
         }

         this.persistenceManager.setTrackedQueryKeys(var4, var6);
      }

      if (!this.views.containsKey(var4.getParams())) {
         this.views.put(var4.getParams(), var7);
      }

      this.views.put(var4.getParams(), var7);
      var7.addEventRegistration(var1);
      return var7.getInitialEvents(var1);
   }

   public List<DataEvent> applyOperation(Operation var1, WriteTreeRef var2, Node var3) {
      QueryParams var5 = var1.getSource().getQueryParams();
      if (var5 != null) {
         View var8 = this.views.get(var5);
         boolean var4;
         if (var8 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4);
         return this.applyOperationToView(var8, var1, var2, var3);
      } else {
         ArrayList var7 = new ArrayList();
         Iterator var6 = this.views.entrySet().iterator();

         while (var6.hasNext()) {
            var7.addAll(this.applyOperationToView((View)((Entry)var6.next()).getValue(), var1, var2, var3));
         }

         return var7;
      }
   }

   public Node getCompleteServerCache(Path var1) {
      for (View var3 : this.views.values()) {
         if (var3.getCompleteServerCache(var1) != null) {
            return var3.getCompleteServerCache(var1);
         }
      }

      return null;
   }

   public View getCompleteView() {
      Iterator var1 = this.views.entrySet().iterator();

      while (var1.hasNext()) {
         View var2 = (View)((Entry)var1.next()).getValue();
         if (var2.getQuery().loadsAllData()) {
            return var2;
         }
      }

      return null;
   }

   public List<View> getQueryViews() {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.views.entrySet().iterator();

      while (var3.hasNext()) {
         View var1 = (View)((Entry)var3.next()).getValue();
         if (!var1.getQuery().loadsAllData()) {
            var2.add(var1);
         }
      }

      return var2;
   }

   public View getView(QuerySpec var1, WriteTreeRef var2, CacheNode var3) {
      View var5 = this.views.get(var1.getParams());
      if (var5 == null) {
         Node var7;
         if (var3.isFullyInitialized()) {
            var7 = var3.getNode();
         } else {
            var7 = null;
         }

         Node var8 = var2.calcCompleteEventCache(var7);
         boolean var4;
         Node var6;
         if (var8 != null) {
            var4 = true;
            var6 = var8;
         } else {
            Object var9;
            if (var3.getNode() != null) {
               var9 = var3.getNode();
            } else {
               var9 = EmptyNode.Empty();
            }

            var6 = var2.calcCompleteEventChildren((Node)var9);
            var4 = false;
         }

         return new View(var1, new ViewCache(new CacheNode(IndexedNode.from(var6, var1.getIndex()), var4, false), var3));
      } else {
         return var5;
      }
   }

   Map<QueryParams, View> getViews() {
      return this.views;
   }

   public boolean hasCompleteView() {
      boolean var1;
      if (this.getCompleteView() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.views.isEmpty();
   }

   public Pair<List<QuerySpec>, List<Event>> removeEventRegistration(QuerySpec var1, EventRegistration var2, DatabaseError var3) {
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      boolean var4 = this.hasCompleteView();
      if (var1.isDefault()) {
         Iterator var7 = this.views.entrySet().iterator();

         while (var7.hasNext()) {
            View var8 = (View)((Entry)var7.next()).getValue();
            var6.addAll(var8.removeEventRegistration(var2, var3));
            if (var8.isEmpty()) {
               var7.remove();
               if (!var8.getQuery().loadsAllData()) {
                  var5.add(var8.getQuery());
               }
            }
         }
      } else {
         View var9 = this.views.get(var1.getParams());
         if (var9 != null) {
            var6.addAll(var9.removeEventRegistration(var2, var3));
            if (var9.isEmpty()) {
               this.views.remove(var1.getParams());
               if (!var9.getQuery().loadsAllData()) {
                  var5.add(var9.getQuery());
               }
            }
         }
      }

      if (var4 && !this.hasCompleteView()) {
         var5.add(QuerySpec.defaultQueryAtPath(var1.getPath()));
      }

      return new Pair<>(var5, var6);
   }

   public boolean viewExistsForQuery(QuerySpec var1) {
      boolean var2;
      if (this.viewForQuery(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public View viewForQuery(QuerySpec var1) {
      return var1.loadsAllData() ? this.getCompleteView() : this.views.get(var1.getParams());
   }
}
