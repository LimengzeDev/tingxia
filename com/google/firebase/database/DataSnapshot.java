package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import java.util.Iterator;

public class DataSnapshot {
   private final IndexedNode node;
   private final DatabaseReference query;

   DataSnapshot(DatabaseReference var1, IndexedNode var2) {
      this.node = var2;
      this.query = var1;
   }

   public DataSnapshot child(String var1) {
      return new DataSnapshot(this.query.child(var1), IndexedNode.from(this.node.getNode().getChild(new Path(var1))));
   }

   public boolean exists() {
      return this.node.getNode().isEmpty() ^ true;
   }

   public Iterable<DataSnapshot> getChildren() {
      return new Iterable<DataSnapshot>(this, this.node.iterator()) {
         final DataSnapshot this$0;
         final Iterator val$iter;

         {
            this.this$0 = var1;
            this.val$iter = var2;
         }

         @Override
         public Iterator<DataSnapshot> iterator() {
            return new Iterator<DataSnapshot>(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public boolean hasNext() {
                  return this.this$1.val$iter.hasNext();
               }

               public DataSnapshot next() {
                  NamedNode var1 = (NamedNode)this.this$1.val$iter.next();
                  return new DataSnapshot(this.this$1.this$0.query.child(var1.getName().asString()), IndexedNode.from(var1.getNode()));
               }

               @Override
               public void remove() {
                  throw new UnsupportedOperationException("remove called on immutable collection");
               }
            };
         }
      };
   }

   public long getChildrenCount() {
      return (long)this.node.getNode().getChildCount();
   }

   public String getKey() {
      return this.query.getKey();
   }

   public Object getPriority() {
      Object var2 = this.node.getNode().getPriority().getValue();
      Object var1 = var2;
      if (var2 instanceof Long) {
         var1 = (double)((Long)var2).longValue();
      }

      return var1;
   }

   public DatabaseReference getRef() {
      return this.query;
   }

   public Object getValue() {
      return this.node.getNode().getValue();
   }

   public <T> T getValue(GenericTypeIndicator<T> var1) {
      return CustomClassMapper.convertToCustomClass(this.node.getNode().getValue(), var1);
   }

   public <T> T getValue(Class<T> var1) {
      return CustomClassMapper.convertToCustomClass(this.node.getNode().getValue(), var1);
   }

   public Object getValue(boolean var1) {
      return this.node.getNode().getValue(var1);
   }

   public boolean hasChild(String var1) {
      if (this.query.getParent() == null) {
         Validation.validateRootPathString(var1);
      } else {
         Validation.validatePathString(var1);
      }

      return this.node.getNode().getChild(new Path(var1)).isEmpty() ^ true;
   }

   public boolean hasChildren() {
      boolean var1;
      if (this.node.getNode().getChildCount() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DataSnapshot { key = ");
      var1.append(this.query.getKey());
      var1.append(", value = ");
      var1.append(this.node.getNode().getValue(true));
      var1.append(" }");
      return var1.toString();
   }
}
