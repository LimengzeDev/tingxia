package com.google.firebase.database.core.view;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.filter.IndexedFilter;
import com.google.firebase.database.core.view.filter.LimitedFilter;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.core.view.filter.RangedFilter;
import com.google.firebase.database.snapshot.BooleanNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.DoubleNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.LongNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityIndex;
import com.google.firebase.database.snapshot.PriorityUtilities;
import com.google.firebase.database.snapshot.StringNode;
import com.google.firebase.database.util.JsonMapper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public final class QueryParams {
   public static final QueryParams DEFAULT_PARAMS = new QueryParams();
   private static final String INDEX = "i";
   private static final String INDEX_END_NAME = "en";
   private static final String INDEX_END_VALUE = "ep";
   private static final String INDEX_START_NAME = "sn";
   private static final String INDEX_START_VALUE = "sp";
   private static final String LIMIT = "l";
   private static final String VIEW_FROM = "vf";
   private Index index;
   private ChildKey indexEndName;
   private Node indexEndValue;
   private ChildKey indexStartName;
   private Node indexStartValue = null;
   private String jsonSerialization;
   private Integer limit;
   private QueryParams.ViewFrom viewFrom;

   public QueryParams() {
      this.indexStartName = null;
      this.indexEndValue = null;
      this.indexEndName = null;
      this.index = PriorityIndex.getInstance();
      this.jsonSerialization = null;
   }

   private QueryParams copy() {
      QueryParams var1 = new QueryParams();
      var1.limit = this.limit;
      var1.indexStartValue = this.indexStartValue;
      var1.indexStartName = this.indexStartName;
      var1.indexEndValue = this.indexEndValue;
      var1.indexEndName = this.indexEndName;
      var1.viewFrom = this.viewFrom;
      var1.index = this.index;
      return var1;
   }

   public static QueryParams fromQueryObject(Map<String, Object> var0) {
      QueryParams var2 = new QueryParams();
      var2.limit = (Integer)var0.get("l");
      if (var0.containsKey("sp")) {
         var2.indexStartValue = normalizeValue(NodeUtilities.NodeFromJSON(var0.get("sp")));
         String var1 = (String)var0.get("sn");
         if (var1 != null) {
            var2.indexStartName = ChildKey.fromString(var1);
         }
      }

      if (var0.containsKey("ep")) {
         var2.indexEndValue = normalizeValue(NodeUtilities.NodeFromJSON(var0.get("ep")));
         String var4 = (String)var0.get("en");
         if (var4 != null) {
            var2.indexEndName = ChildKey.fromString(var4);
         }
      }

      String var5 = (String)var0.get("vf");
      if (var5 != null) {
         QueryParams.ViewFrom var6;
         if (var5.equals("l")) {
            var6 = QueryParams.ViewFrom.LEFT;
         } else {
            var6 = QueryParams.ViewFrom.RIGHT;
         }

         var2.viewFrom = var6;
      }

      String var3 = (String)var0.get("i");
      if (var3 != null) {
         var2.index = Index.fromQueryDefinition(var3);
      }

      return var2;
   }

   private static Node normalizeValue(Node var0) {
      if (var0 instanceof StringNode || var0 instanceof BooleanNode || var0 instanceof DoubleNode || var0 instanceof EmptyNode) {
         return var0;
      } else if (var0 instanceof LongNode) {
         return new DoubleNode(((Long)var0.getValue()).doubleValue(), PriorityUtilities.NullPriority());
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unexpected value passed to normalizeValue: ");
         var1.append(var0.getValue());
         throw new IllegalStateException(var1.toString());
      }
   }

   public QueryParams endAt(Node var1, ChildKey var2) {
      boolean var3;
      if (!var1.isLeafNode() && !var1.isEmpty()) {
         var3 = false;
      } else {
         var3 = true;
      }

      Utilities.hardAssert(var3);
      Utilities.hardAssert(var1 instanceof LongNode ^ true);
      QueryParams var4 = this.copy();
      var4.indexEndValue = var1;
      var4.indexEndName = var2;
      return var4;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         Integer var2 = this.limit;
         if (var2 != null ? var2.equals(var1.limit) : var1.limit == null) {
            Index var4 = this.index;
            if (var4 != null ? var4.equals(var1.index) : var1.index == null) {
               ChildKey var5 = this.indexEndName;
               if (var5 != null ? var5.equals(var1.indexEndName) : var1.indexEndName == null) {
                  Node var6 = this.indexEndValue;
                  if (var6 != null ? var6.equals(var1.indexEndValue) : var1.indexEndValue == null) {
                     ChildKey var7 = this.indexStartName;
                     if (var7 != null ? var7.equals(var1.indexStartName) : var1.indexStartName == null) {
                        Node var8 = this.indexStartValue;
                        return (var8 != null ? var8.equals(var1.indexStartValue) : var1.indexStartValue == null)
                           ? this.isViewFromLeft() == var1.isViewFromLeft()
                           : false;
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public Index getIndex() {
      return this.index;
   }

   public ChildKey getIndexEndName() {
      if (this.hasEnd()) {
         ChildKey var1 = this.indexEndName;
         return var1 != null ? var1 : ChildKey.getMaxName();
      } else {
         throw new IllegalArgumentException("Cannot get index end name if start has not been set");
      }
   }

   public Node getIndexEndValue() {
      if (this.hasEnd()) {
         return this.indexEndValue;
      } else {
         throw new IllegalArgumentException("Cannot get index end value if start has not been set");
      }
   }

   public ChildKey getIndexStartName() {
      if (this.hasStart()) {
         ChildKey var1 = this.indexStartName;
         return var1 != null ? var1 : ChildKey.getMinName();
      } else {
         throw new IllegalArgumentException("Cannot get index start name if start has not been set");
      }
   }

   public Node getIndexStartValue() {
      if (this.hasStart()) {
         return this.indexStartValue;
      } else {
         throw new IllegalArgumentException("Cannot get index start value if start has not been set");
      }
   }

   public int getLimit() {
      if (this.hasLimit()) {
         return this.limit;
      } else {
         throw new IllegalArgumentException("Cannot get limit if limit has not been set");
      }
   }

   public NodeFilter getNodeFilter() {
      if (this.loadsAllData()) {
         return new IndexedFilter(this.getIndex());
      } else {
         return (NodeFilter)(this.hasLimit() ? new LimitedFilter(this) : new RangedFilter(this));
      }
   }

   public Map<String, Object> getWireProtocolParams() {
      HashMap var4 = new HashMap();
      if (this.hasStart()) {
         var4.put("sp", this.indexStartValue.getValue());
         ChildKey var2 = this.indexStartName;
         if (var2 != null) {
            var4.put("sn", var2.asString());
         }
      }

      if (this.hasEnd()) {
         var4.put("ep", this.indexEndValue.getValue());
         ChildKey var5 = this.indexEndName;
         if (var5 != null) {
            var4.put("en", var5.asString());
         }
      }

      Integer var6 = this.limit;
      if (var6 != null) {
         var4.put("l", var6);
         QueryParams.ViewFrom var3 = this.viewFrom;
         QueryParams.ViewFrom var7 = var3;
         if (var3 == null) {
            if (this.hasStart()) {
               var7 = QueryParams.ViewFrom.LEFT;
            } else {
               var7 = QueryParams.ViewFrom.RIGHT;
            }
         }

         int var1 = <unrepresentable>.$SwitchMap$com$google$firebase$database$core$view$QueryParams$ViewFrom[var7.ordinal()];
         if (var1 != 1) {
            if (var1 == 2) {
               var4.put("vf", "r");
            }
         } else {
            var4.put("vf", "l");
         }
      }

      if (!this.index.equals(PriorityIndex.getInstance())) {
         var4.put("i", this.index.getQueryDefinition());
      }

      return var4;
   }

   public boolean hasAnchoredLimit() {
      boolean var1;
      if (this.hasLimit() && this.viewFrom != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasEnd() {
      boolean var1;
      if (this.indexEndValue != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasLimit() {
      boolean var1;
      if (this.limit != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasStart() {
      boolean var1;
      if (this.indexStartValue != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public int hashCode() {
      Integer var8 = this.limit;
      int var7 = 0;
      int var1;
      if (var8 != null) {
         var1 = var8;
      } else {
         var1 = 0;
      }

      short var2;
      if (this.isViewFromLeft()) {
         var2 = 1231;
      } else {
         var2 = 1237;
      }

      Node var9 = this.indexStartValue;
      int var3;
      if (var9 != null) {
         var3 = var9.hashCode();
      } else {
         var3 = 0;
      }

      ChildKey var10 = this.indexStartName;
      int var4;
      if (var10 != null) {
         var4 = var10.hashCode();
      } else {
         var4 = 0;
      }

      Node var11 = this.indexEndValue;
      int var5;
      if (var11 != null) {
         var5 = var11.hashCode();
      } else {
         var5 = 0;
      }

      ChildKey var12 = this.indexEndName;
      int var6;
      if (var12 != null) {
         var6 = var12.hashCode();
      } else {
         var6 = 0;
      }

      Index var13 = this.index;
      if (var13 != null) {
         var7 = var13.hashCode();
      }

      return (((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7;
   }

   public boolean isDefault() {
      boolean var1;
      if (this.loadsAllData() && this.index.equals(PriorityIndex.getInstance())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValid() {
      boolean var1;
      if (this.hasStart() && this.hasEnd() && this.hasLimit() && !this.hasAnchoredLimit()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isViewFromLeft() {
      QueryParams.ViewFrom var2 = this.viewFrom;
      boolean var1;
      if (var2 != null) {
         if (var2 == QueryParams.ViewFrom.LEFT) {
            var1 = true;
         } else {
            var1 = false;
         }
      } else {
         var1 = this.hasStart();
      }

      return var1;
   }

   public QueryParams limitToFirst(int var1) {
      QueryParams var2 = this.copy();
      var2.limit = var1;
      var2.viewFrom = QueryParams.ViewFrom.LEFT;
      return var2;
   }

   public QueryParams limitToLast(int var1) {
      QueryParams var2 = this.copy();
      var2.limit = var1;
      var2.viewFrom = QueryParams.ViewFrom.RIGHT;
      return var2;
   }

   public boolean loadsAllData() {
      boolean var1;
      if (!this.hasStart() && !this.hasEnd() && !this.hasLimit()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public QueryParams orderBy(Index var1) {
      QueryParams var2 = this.copy();
      var2.index = var1;
      return var2;
   }

   public QueryParams startAt(Node var1, ChildKey var2) {
      boolean var3;
      if (!var1.isLeafNode() && !var1.isEmpty()) {
         var3 = false;
      } else {
         var3 = true;
      }

      Utilities.hardAssert(var3);
      Utilities.hardAssert(var1 instanceof LongNode ^ true);
      QueryParams var4 = this.copy();
      var4.indexStartValue = var1;
      var4.indexStartName = var2;
      return var4;
   }

   public String toJSON() {
      if (this.jsonSerialization == null) {
         try {
            this.jsonSerialization = JsonMapper.serializeJson(this.getWireProtocolParams());
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      }

      return this.jsonSerialization;
   }

   @Override
   public String toString() {
      return this.getWireProtocolParams().toString();
   }

   private static enum ViewFrom {
      LEFT,
      RIGHT;
      private static final QueryParams.ViewFrom[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         QueryParams.ViewFrom var0 = new QueryParams.ViewFrom();
         LEFT = var0;
         QueryParams.ViewFrom var1 = new QueryParams.ViewFrom();
         RIGHT = var1;
         $VALUES = new QueryParams.ViewFrom[]{var0, var1};
      }
   }
}
