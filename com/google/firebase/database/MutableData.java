package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.SnapshotHolder;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MutableData {
   private final SnapshotHolder holder;
   private final Path prefixPath;

   private MutableData(SnapshotHolder var1, Path var2) {
      this.holder = var1;
      this.prefixPath = var2;
      ValidationPath.validateWithObject(var2, this.getValue());
   }

   MutableData(Node var1) {
      this(new SnapshotHolder(var1), new Path(""));
   }

   public MutableData child(String var1) {
      Validation.validatePathString(var1);
      return new MutableData(this.holder, this.prefixPath.child(new Path(var1)));
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof MutableData) {
         SnapshotHolder var3 = this.holder;
         var1 = var1;
         if (var3.equals(var1.holder) && this.prefixPath.equals(var1.prefixPath)) {
            return true;
         }
      }

      return false;
   }

   public Iterable<MutableData> getChildren() {
      Node var1 = this.getNode();
      return !var1.isEmpty() && !var1.isLeafNode() ? new Iterable<MutableData>(this, IndexedNode.from(var1).iterator()) {
         final MutableData this$0;
         final Iterator val$iter;

         {
            this.this$0 = var1;
            this.val$iter = var2;
         }

         @Override
         public Iterator<MutableData> iterator() {
            return new Iterator<MutableData>(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public boolean hasNext() {
                  return this.this$1.val$iter.hasNext();
               }

               public MutableData next() {
                  NamedNode var1 = (NamedNode)this.this$1.val$iter.next();
                  return new MutableData(this.this$1.this$0.holder, this.this$1.this$0.prefixPath.child(var1.getName()));
               }

               @Override
               public void remove() {
                  throw new UnsupportedOperationException("remove called on immutable collection");
               }
            };
         }
      } : new Iterable<MutableData>(this) {
         final MutableData this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public Iterator<MutableData> iterator() {
            return new Iterator<MutableData>(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public boolean hasNext() {
                  return false;
               }

               public MutableData next() {
                  throw new NoSuchElementException();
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
      return (long)this.getNode().getChildCount();
   }

   public String getKey() {
      String var1;
      if (this.prefixPath.getBack() != null) {
         var1 = this.prefixPath.getBack().asString();
      } else {
         var1 = null;
      }

      return var1;
   }

   Node getNode() {
      return this.holder.getNode(this.prefixPath);
   }

   public Object getPriority() {
      return this.getNode().getPriority().getValue();
   }

   public Object getValue() {
      return this.getNode().getValue();
   }

   public <T> T getValue(GenericTypeIndicator<T> var1) {
      return CustomClassMapper.convertToCustomClass(this.getNode().getValue(), var1);
   }

   public <T> T getValue(Class<T> var1) {
      return CustomClassMapper.convertToCustomClass(this.getNode().getValue(), var1);
   }

   public boolean hasChild(String var1) {
      return this.getNode().getChild(new Path(var1)).isEmpty() ^ true;
   }

   public boolean hasChildren() {
      Node var2 = this.getNode();
      boolean var1;
      if (!var2.isLeafNode() && !var2.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setPriority(Object var1) {
      this.holder.update(this.prefixPath, this.getNode().updatePriority(PriorityUtilities.parsePriority(this.prefixPath, var1)));
   }

   public void setValue(Object var1) throws DatabaseException {
      ValidationPath.validateWithObject(this.prefixPath, var1);
      var1 = CustomClassMapper.convertToPlainJavaTypes(var1);
      Validation.validateWritableObject(var1);
      this.holder.update(this.prefixPath, NodeUtilities.NodeFromJSON(var1));
   }

   @Override
   public String toString() {
      ChildKey var1 = this.prefixPath.getFront();
      StringBuilder var2 = new StringBuilder();
      var2.append("MutableData { key = ");
      String var3;
      if (var1 != null) {
         var3 = var1.asString();
      } else {
         var3 = "<none>";
      }

      var2.append(var3);
      var2.append(", value = ");
      var2.append(this.holder.getRootNode().getValue(true));
      var2.append(" }");
      return var2.toString();
   }
}
