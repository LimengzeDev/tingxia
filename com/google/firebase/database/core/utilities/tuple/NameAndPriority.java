package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;

public class NameAndPriority implements Comparable<NameAndPriority> {
   private ChildKey name;
   private Node priority;

   public NameAndPriority(ChildKey var1, Node var2) {
      this.name = var1;
      this.priority = var2;
   }

   public int compareTo(NameAndPriority var1) {
      return NodeUtilities.nameAndPriorityCompare(this.name, this.priority, var1.name, var1.priority);
   }

   public ChildKey getName() {
      return this.name;
   }

   public Node getPriority() {
      return this.priority;
   }
}
