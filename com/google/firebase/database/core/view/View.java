package com.google.firebase.database.core.view;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.WriteTreeRef;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.filter.IndexedFilter;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class View {
   private final EventGenerator eventGenerator;
   private final List<EventRegistration> eventRegistrations;
   private final ViewProcessor processor;
   private final QuerySpec query;
   private ViewCache viewCache;

   public View(QuerySpec var1, ViewCache var2) {
      this.query = var1;
      IndexedFilter var4 = new IndexedFilter(var1.getIndex());
      NodeFilter var3 = var1.getParams().getNodeFilter();
      this.processor = new ViewProcessor(var3);
      CacheNode var5 = var2.getServerCache();
      CacheNode var8 = var2.getEventCache();
      IndexedNode var7 = IndexedNode.from(EmptyNode.Empty(), var1.getIndex());
      IndexedNode var6 = var4.updateFullNode(var7, var5.getIndexedNode(), null);
      var7 = var3.updateFullNode(var7, var8.getIndexedNode(), null);
      CacheNode var9 = new CacheNode(var6, var5.isFullyInitialized(), var4.filtersNodes());
      this.viewCache = new ViewCache(new CacheNode(var7, var8.isFullyInitialized(), var3.filtersNodes()), var9);
      this.eventRegistrations = new ArrayList<>();
      this.eventGenerator = new EventGenerator(var1);
   }

   private List<DataEvent> generateEventsForChanges(List<Change> var1, IndexedNode var2, EventRegistration var3) {
      List var4;
      if (var3 == null) {
         var4 = this.eventRegistrations;
      } else {
         var4 = Arrays.asList(var3);
      }

      return this.eventGenerator.generateEventsForChanges(var1, var2, var4);
   }

   public void addEventRegistration(EventRegistration var1) {
      this.eventRegistrations.add(var1);
   }

   public View.OperationResult applyOperation(Operation var1, WriteTreeRef var2, Node var3) {
      Operation.OperationType var7 = var1.getType();
      Operation.OperationType var6 = Operation.OperationType.Merge;
      boolean var5 = false;
      if (var7 == var6 && var1.getSource().getQueryParams() != null) {
         boolean var4;
         if (this.viewCache.getCompleteServerSnap() != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "We should always have a full cache before handling merges");
         if (this.viewCache.getCompleteEventSnap() != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "Missing event cache, even though we have a server cache");
      }

      boolean var10;
      label26: {
         ViewCache var11 = this.viewCache;
         var8 = this.processor.applyOperation(var11, var1, var2, var3);
         if (!var8.viewCache.getServerCache().isFullyInitialized()) {
            var10 = var5;
            if (var11.getServerCache().isFullyInitialized()) {
               break label26;
            }
         }

         var10 = true;
      }

      Utilities.hardAssert(var10, "Once a server snap is complete, it should never go back");
      this.viewCache = var8.viewCache;
      return new View.OperationResult(this.generateEventsForChanges(var8.changes, var8.viewCache.getEventCache().getIndexedNode(), null), var8.changes);
   }

   public Node getCompleteNode() {
      return this.viewCache.getCompleteEventSnap();
   }

   public Node getCompleteServerCache(Path var1) {
      Node var2 = this.viewCache.getCompleteServerSnap();
      return var2 == null || !this.query.loadsAllData() && (var1.isEmpty() || var2.getImmediateChild(var1.getFront()).isEmpty()) ? null : var2.getChild(var1);
   }

   public Node getEventCache() {
      return this.viewCache.getEventCache().getNode();
   }

   List<EventRegistration> getEventRegistrations() {
      return this.eventRegistrations;
   }

   public List<DataEvent> getInitialEvents(EventRegistration var1) {
      CacheNode var3 = this.viewCache.getEventCache();
      ArrayList var2 = new ArrayList();

      for (NamedNode var5 : var3.getNode()) {
         var2.add(Change.childAddedChange(var5.getName(), var5.getNode()));
      }

      if (var3.isFullyInitialized()) {
         var2.add(Change.valueChange(var3.getIndexedNode()));
      }

      return this.generateEventsForChanges(var2, var3.getIndexedNode(), var1);
   }

   public QuerySpec getQuery() {
      return this.query;
   }

   public Node getServerCache() {
      return this.viewCache.getServerCache().getNode();
   }

   public boolean isEmpty() {
      return this.eventRegistrations.isEmpty();
   }

   public List<Event> removeEventRegistration(EventRegistration var1, DatabaseError var2) {
      int var3 = 0;
      Object var6;
      if (var2 != null) {
         ArrayList var7 = new ArrayList();
         boolean var5;
         if (var1 == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Utilities.hardAssert(var5, "A cancel should cancel all event registrations");
         Path var9 = this.query.getPath();
         Iterator var8 = this.eventRegistrations.iterator();

         while (true) {
            var6 = var7;
            if (!var8.hasNext()) {
               break;
            }

            var7.add(new CancelEvent((EventRegistration)var8.next(), var2, var9));
         }
      } else {
         var6 = Collections.emptyList();
      }

      if (var1 != null) {
         int var4 = -1;

         while (true) {
            if (var3 >= this.eventRegistrations.size()) {
               var3 = var4;
               break;
            }

            EventRegistration var12 = this.eventRegistrations.get(var3);
            if (var12.isSameListener(var1)) {
               if (var12.isZombied()) {
                  break;
               }

               var4 = var3;
            }

            var3++;
         }

         if (var3 != -1) {
            var1 = this.eventRegistrations.get(var3);
            this.eventRegistrations.remove(var3);
            var1.zombify();
         }
      } else {
         Iterator var11 = this.eventRegistrations.iterator();

         while (var11.hasNext()) {
            ((EventRegistration)var11.next()).zombify();
         }

         this.eventRegistrations.clear();
      }

      return (List<Event>)var6;
   }

   public static class OperationResult {
      public final List<Change> changes;
      public final List<DataEvent> events;

      public OperationResult(List<DataEvent> var1, List<Change> var2) {
         this.events = var1;
         this.changes = var2;
      }
   }
}
