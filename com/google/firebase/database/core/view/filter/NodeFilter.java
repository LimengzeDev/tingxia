package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;

public interface NodeFilter {
   boolean filtersNodes();

   Index getIndex();

   NodeFilter getIndexedFilter();

   IndexedNode updateChild(IndexedNode var1, ChildKey var2, Node var3, Path var4, NodeFilter.CompleteChildSource var5, ChildChangeAccumulator var6);

   IndexedNode updateFullNode(IndexedNode var1, IndexedNode var2, ChildChangeAccumulator var3);

   IndexedNode updatePriority(IndexedNode var1, Node var2);

   public interface CompleteChildSource {
      NamedNode getChildAfterChild(Index var1, NamedNode var2, boolean var3);

      Node getCompleteChild(ChildKey var1);
   }
}
