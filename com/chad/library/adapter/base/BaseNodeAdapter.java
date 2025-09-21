package com.chad.library.adapter.base

import androidx.recyclerview.widget.DiffUtil.DiffResult
import com.chad.library.adapter.base.entity.node.BaseExpandNode
import com.chad.library.adapter.base.entity.node.BaseNode
import com.chad.library.adapter.base.entity.node.NodeFooterImp
import com.chad.library.adapter.base.provider.BaseItemProvider
import com.chad.library.adapter.base.provider.BaseNodeProvider
import java.util.ArrayList
import java.util.HashSet

abstract class BaseNodeAdapter : BaseProviderMultiAdapter<BaseNode> {
   private final val fullSpanNodeTypeSet: HashSet<Int> = new HashSet()

   open fun BaseNodeAdapter() {
      this(null, 1, null);
   }

   open fun BaseNodeAdapter(var1: MutableList<BaseNode>) {
      super(null);
      var var3: java.util.Collection = var1;
      var var2: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         this.getData().addAll(flatData$default(this, var3, null, 2, null));
      }
   }

   private fun collapse(position: Int, isChangeChildCollapse: Boolean, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      var var7: BaseNode = this.getData().get(var1);
      if (var7 is BaseExpandNode) {
         var var8: BaseExpandNode = var7 as BaseExpandNode;
         if ((var7 as BaseExpandNode).isExpanded()) {
            var var6: Int = var1 + this.getHeaderLayoutCount();
            var8.setExpanded(false);
            var var14: java.util.Collection = var7.getChildNode();
            var var9: Boolean;
            if (var14 != null && !var14.isEmpty()) {
               var9 = 0;
            } else {
               var9 = 1;
            }

            if (var9) {
               this.notifyItemChanged(var6, var5);
               return 0;
            }

            var var11: java.util.List = var7.getChildNode();
            var var15: java.util.Collection = var11;
            var var12: java.lang.Boolean;
            if (var2) {
               var12 = false;
            } else {
               var12 = null;
            }

            var var13: java.util.List = this.flatData(var15, var12);
            var9 = var13.size();
            this.getData().removeAll(var13);
            if (var4) {
               if (var3) {
                  this.notifyItemChanged(var6, var5);
                  this.notifyItemRangeRemoved(var6 + 1, var9);
               } else {
                  this.notifyDataSetChanged();
               }
            }

            return var9;
         }
      }

      return 0;
   }

   private fun expand(position: Int, isChangeChildExpand: Boolean, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      var var8: BaseNode = this.getData().get(var1);
      if (var8 is BaseExpandNode) {
         var var9: BaseExpandNode = var8 as BaseExpandNode;
         if (!(var8 as BaseExpandNode).isExpanded()) {
            var var7: Int = this.getHeaderLayoutCount() + var1;
            var9.setExpanded(true);
            var var14: java.util.Collection = var8.getChildNode();
            var var6: Boolean;
            if (var14 != null && !var14.isEmpty()) {
               var6 = 0;
            } else {
               var6 = 1;
            }

            if (var6) {
               this.notifyItemChanged(var7, var5);
               return 0;
            }

            var var11: java.util.List = var8.getChildNode();
            var var15: java.util.Collection = var11;
            var var12: java.lang.Boolean;
            if (var2) {
               var12 = true;
            } else {
               var12 = null;
            }

            var var13: java.util.List = this.flatData(var15, var12);
            var6 = var13.size();
            this.getData().addAll(var1 + 1, var13);
            if (var4) {
               if (var3) {
                  this.notifyItemChanged(var7, var5);
                  this.notifyItemRangeInserted(var7 + 1, var6);
               } else {
                  this.notifyDataSetChanged();
               }
            }

            return var6;
         }
      }

      return 0;
   }

   private fun flatData(list: Collection<BaseNode>, isExpanded: Boolean?): MutableList<BaseNode> {
      var var6: ArrayList = new ArrayList();

      for (BaseNode var7 : var1) {
         var6.add(var7);
         var var5: Boolean = var7 is BaseExpandNode;
         var var3: Boolean = false;
         if (var5) {
            if (var2 == true || (var7 as BaseExpandNode).isExpanded()) {
               var var8: java.util.Collection;
               label40: {
                  var8 = var7.getChildNode();
                  if (var8 != null) {
                     var3 = false;
                     if (!var8.isEmpty()) {
                        break label40;
                     }
                  }

                  var3 = true;
               }

               if (!var3) {
                  var6.addAll(this.flatData(var8, var2));
               }
            }

            if (var2 != null) {
               (var7 as BaseExpandNode).setExpanded(var2);
            }
         } else {
            var var13: java.util.Collection = var7.getChildNode();
            if (var13 == null || var13.isEmpty()) {
               var3 = true;
            }

            if (!var3) {
               var6.addAll(this.flatData(var13, var2));
            }
         }

         if (var7 is NodeFooterImp) {
            var7 = (var7 as NodeFooterImp).getFooterNode();
            if (var7 != null) {
               var6.add(var7);
            }
         }
      }

      return var6;
   }

   private fun removeChildAt(position: Int): Int {
      if (var1 >= this.getData().size()) {
         return 0;
      } else {
         var var5: BaseNode = this.getData().get(var1);
         var var4: java.util.Collection = var5.getChildNode();
         var var7: Boolean;
         if (var4 != null && !var4.isEmpty()) {
            var7 = false;
         } else {
            var7 = true;
         }

         var1 = 0;
         if (!var7) {
            if (var5 is BaseExpandNode) {
               var1 = 0;
               if ((var5 as BaseExpandNode).isExpanded()) {
                  var var8: java.util.List = var5.getChildNode();
                  var var9: java.util.List = flatData$default(this, var8, null, 2, null);
                  this.getData().removeAll(var9);
                  var1 = var9.size();
               }
            } else {
               var var10: java.util.List = var5.getChildNode();
               var var11: java.util.List = flatData$default(this, var10, null, 2, null);
               this.getData().removeAll(var11);
               var1 = var11.size();
            }
         }

         return var1;
      }
   }

   private fun removeNodesAt(position: Int): Int {
      if (var1 >= this.getData().size()) {
         return 0;
      } else {
         var var2: Int = this.removeChildAt(var1);
         this.getData().remove(var1);
         var var3: Int = var2 + 1;
         var var4: BaseNode = this.getData().get(var1);
         var2 = var3;
         if (var4 is NodeFooterImp) {
            var2 = var3;
            if ((var4 as NodeFooterImp).getFooterNode() != null) {
               this.getData().remove(var1);
               var2 = var3 + 1;
            }
         }

         return var2;
      }
   }

   public open fun addData(position: Int, data: BaseNode) {
      this.addData(var1, CollectionsKt.arrayListOf(new BaseNode[]{var2}));
   }

   public override fun addData(position: Int, newData: Collection<BaseNode>) {
      super.addData(var1, flatData$default(this, var2, null, 2, null));
   }

   public open fun addData(data: BaseNode) {
      this.addData(CollectionsKt.arrayListOf(new BaseNode[]{var1}));
   }

   public override fun addData(newData: Collection<BaseNode>) {
      super.addData(flatData$default(this, var1, null, 2, null));
   }

   public fun addFooterNodeProvider(provider: BaseNodeProvider) {
      this.addFullSpanNodeProvider(var1);
   }

   public fun addFullSpanNodeProvider(provider: BaseNodeProvider) {
      this.fullSpanNodeTypeSet.add(var1.getItemViewType());
      this.addItemProvider(var1);
   }

   public override fun addItemProvider(provider: BaseItemProvider<BaseNode>) {
      if (var1 is BaseNodeProvider) {
         super.addItemProvider(var1);
      } else {
         throw new IllegalStateException("Please add BaseNodeProvider, no BaseItemProvider!");
      }
   }

   public fun addNodeProvider(provider: BaseNodeProvider) {
      this.addItemProvider(var1);
   }

   fun collapse(var1: Int): Int {
      return collapse$default(this, var1, false, false, null, 14, null);
   }

   fun collapse(var1: Int, var2: Boolean): Int {
      return collapse$default(this, var1, var2, false, null, 12, null);
   }

   fun collapse(var1: Int, var2: Boolean, var3: Boolean): Int {
      return collapse$default(this, var1, var2, var3, null, 8, null);
   }

   public fun collapse(position: Int, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      return this.collapse(var1, false, var2, var3, var4);
   }

   fun collapseAndChild(var1: Int): Int {
      return collapseAndChild$default(this, var1, false, false, null, 14, null);
   }

   fun collapseAndChild(var1: Int, var2: Boolean): Int {
      return collapseAndChild$default(this, var1, var2, false, null, 12, null);
   }

   fun collapseAndChild(var1: Int, var2: Boolean, var3: Boolean): Int {
      return collapseAndChild$default(this, var1, var2, var3, null, 8, null);
   }

   public fun collapseAndChild(position: Int, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      return this.collapse(var1, true, var2, var3, var4);
   }

   fun expand(var1: Int): Int {
      return expand$default(this, var1, false, false, null, 14, null);
   }

   fun expand(var1: Int, var2: Boolean): Int {
      return expand$default(this, var1, var2, false, null, 12, null);
   }

   fun expand(var1: Int, var2: Boolean, var3: Boolean): Int {
      return expand$default(this, var1, var2, var3, null, 8, null);
   }

   public fun expand(position: Int, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      return this.expand(var1, false, var2, var3, var4);
   }

   fun expandAndChild(var1: Int): Int {
      return expandAndChild$default(this, var1, false, false, null, 14, null);
   }

   fun expandAndChild(var1: Int, var2: Boolean): Int {
      return expandAndChild$default(this, var1, var2, false, null, 12, null);
   }

   fun expandAndChild(var1: Int, var2: Boolean, var3: Boolean): Int {
      return expandAndChild$default(this, var1, var2, var3, null, 8, null);
   }

   public fun expandAndChild(position: Int, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      return this.expand(var1, true, var2, var3, var4);
   }

   fun expandAndCollapseOther(var1: Int) {
      expandAndCollapseOther$default(this, var1, false, false, false, false, null, null, 126, null);
   }

   fun expandAndCollapseOther(var1: Int, var2: Boolean) {
      expandAndCollapseOther$default(this, var1, var2, false, false, false, null, null, 124, null);
   }

   fun expandAndCollapseOther(var1: Int, var2: Boolean, var3: Boolean) {
      expandAndCollapseOther$default(this, var1, var2, var3, false, false, null, null, 120, null);
   }

   fun expandAndCollapseOther(var1: Int, var2: Boolean, var3: Boolean, var4: Boolean) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, false, null, null, 112, null);
   }

   fun expandAndCollapseOther(var1: Int, var2: Boolean, var3: Boolean, var4: Boolean, var5: Boolean) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, var5, null, null, 96, null);
   }

   fun expandAndCollapseOther(var1: Int, var2: Boolean, var3: Boolean, var4: Boolean, var5: Boolean, var6: Any) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, var5, var6, null, 64, null);
   }

   public fun expandAndCollapseOther(
      position: Int,
      isExpandedChild: Boolean,
      isCollapseChild: Boolean,
      animate: Boolean,
      notify: Boolean,
      expandPayload: Any?,
      collapsePayload: Any?
   ) {
      var var12: Int = this.expand(var1, var2, var4, var5, var6);
      if (var12 != 0) {
         var var13: Int = this.findParentNode(var1);
         var var8: Int;
         if (var13 == -1) {
            var8 = 0;
         } else {
            var8 = var13 + 1;
         }

         if (var1 - var8 > 0) {
            var var18: Int = var1;
            var1 = var8;

            var var11: Int;
            var var23: Int;
            do {
               var23 = this.collapse(var1, var3, var4, var5, var7);
               var11 = var1 + 1;
               var23 = var18 - var23;
               var18 -= var23;
               var1 = var11;
            } while (var11 < var23);

            var8 = var23;
         } else {
            var8 = var1;
         }

         if (var13 == -1) {
            var1 = this.getData().size() - 1;
         } else {
            var6 = this.getData().get(var13).getChildNode();
            if (var6 == null) {
               var1 = 0;
            } else {
               var1 = var6.size();
            }

            var1 = var13 + var1 + var12;
         }

         var8 = var8 + var12;
         if (var8 + var12 < var1) {
            var8++;

            while (var8 <= var1) {
               var var24: Int = this.collapse(var8, var3, var4, var5, var7);
               var8++;
               var1 -= var24;
            }
         }
      }
   }

   fun expandOrCollapse(var1: Int): Int {
      return expandOrCollapse$default(this, var1, false, false, null, 14, null);
   }

   fun expandOrCollapse(var1: Int, var2: Boolean): Int {
      return expandOrCollapse$default(this, var1, var2, false, null, 12, null);
   }

   fun expandOrCollapse(var1: Int, var2: Boolean, var3: Boolean): Int {
      return expandOrCollapse$default(this, var1, var2, var3, null, 8, null);
   }

   public fun expandOrCollapse(position: Int, animate: Boolean, notify: Boolean, parentPayload: Any?): Int {
      var var5: BaseNode = this.getData().get(var1);
      if (var5 is BaseExpandNode) {
         if ((var5 as BaseExpandNode).isExpanded()) {
            var1 = this.collapse(var1, false, var2, var3, var4);
         } else {
            var1 = this.expand(var1, false, var2, var3, var4);
         }

         return var1;
      } else {
         return 0;
      }
   }

   public fun findParentNode(position: Int): Int {
      if (var1 == 0) {
         return -1;
      } else {
         var var5: BaseNode = this.getData().get(var1);
         if (--var1 >= 0) {
            while (true) {
               var var3: Int = var1 - 1;
               var var4: java.util.List = this.getData().get(var1).getChildNode();
               var var2: Boolean = false;
               if (var4 != null && var4.contains(var5)) {
                  var2 = true;
               }

               if (var2) {
                  return var1;
               }

               if (var3 < 0) {
                  break;
               }

               var1 = var3;
            }
         }

         return -1;
      }
   }

   public fun findParentNode(node: BaseNode): Int {
      var var2: Int = this.getData().indexOf(var1);
      if (var2 != -1 && var2 != 0) {
         if (--var2 >= 0) {
            while (true) {
               var var4: Int = var2 - 1;
               var var5: java.util.List = this.getData().get(var2).getChildNode();
               var var3: Boolean = false;
               if (var5 != null && var5.contains(var1)) {
                  var3 = true;
               }

               if (var3) {
                  return var2;
               }

               if (var4 < 0) {
                  break;
               }

               var2 = var4;
            }
         }
      }

      return -1;
   }

   protected override fun isFixedViewType(type: Int): Boolean {
      var var2: Boolean;
      if (!super.isFixedViewType(var1) && !this.fullSpanNodeTypeSet.contains(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public fun nodeAddData(parentNode: BaseNode, childIndex: Int, data: BaseNode) {
      var var4: java.util.List = var1.getChildNode();
      if (var4 != null) {
         var4.add(var2, var3);
         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + 1 + var2, var3);
      }
   }

   public fun nodeAddData(parentNode: BaseNode, childIndex: Int, newData: Collection<BaseNode>) {
      var var4: java.util.List = var1.getChildNode();
      if (var4 != null) {
         var4.addAll(var2, var3);
         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + 1 + var2, var3);
      }
   }

   public fun nodeAddData(parentNode: BaseNode, data: BaseNode) {
      var var3: java.util.List = var1.getChildNode();
      if (var3 != null) {
         var3.add(var2);
         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + var3.size(), var2);
      }
   }

   public fun nodeRemoveData(parentNode: BaseNode, childIndex: Int) {
      var var3: java.util.List = var1.getChildNode();
      if (var3 != null) {
         if (var2 >= var3.size()) {
            return;
         }

         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            var3.remove(var2);
            return;
         }

         this.remove(this.getData().indexOf(var1) + 1 + var2);
         var1 = var3.remove(var2) as BaseNode;
      }
   }

   public fun nodeRemoveData(parentNode: BaseNode, childNode: BaseNode) {
      var var3: java.util.List = var1.getChildNode();
      if (var3 != null) {
         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            var3.remove(var2);
            return;
         }

         this.remove(var2);
         var3.remove(var2);
      }
   }

   public fun nodeReplaceChildData(parentNode: BaseNode, newData: Collection<BaseNode>) {
      var var5: java.util.List = var1.getChildNode();
      if (var5 != null) {
         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            var5.clear();
            var5.addAll(var2);
            return;
         }

         var var4: Int = this.getData().indexOf(var1);
         var var3: Int = this.removeChildAt(var4);
         var5.clear();
         var5.addAll(var2);
         var var7: java.util.List = flatData$default(this, var2, null, 2, null);
         this.getData().addAll(++var4, var7);
         var4 = var4 + this.getHeaderLayoutCount();
         if (var3 == var7.size()) {
            this.notifyItemRangeChanged(var4, var3);
         } else {
            this.notifyItemRangeRemoved(var4, var3);
            this.notifyItemRangeInserted(var4, var7.size());
         }
      }
   }

   public fun nodeSetData(parentNode: BaseNode, childIndex: Int, data: BaseNode) {
      var var4: java.util.List = var1.getChildNode();
      if (var4 != null) {
         if (var2 >= var4.size()) {
            return;
         }

         if (var1 is BaseExpandNode && !(var1 as BaseExpandNode).isExpanded()) {
            var4.set(var2, var3);
            return;
         }

         this.setData(this.getData().indexOf(var1) + 1 + var2, var3);
         var4.set(var2, var3);
      }
   }

   public override fun removeAt(position: Int) {
      this.notifyItemRangeRemoved(var1 + this.getHeaderLayoutCount(), this.removeNodesAt(var1));
      this.compatibilityDataSizeChanged(0);
   }

   public open fun setData(index: Int, data: BaseNode) {
      var var3: Int = this.removeNodesAt(var1);
      var var4: java.util.List = flatData$default(this, CollectionsKt.arrayListOf(new BaseNode[]{var2}), null, 2, null);
      this.getData().addAll(var1, var4);
      if (var3 == var4.size()) {
         this.notifyItemRangeChanged(var1 + this.getHeaderLayoutCount(), var3);
      } else {
         this.notifyItemRangeRemoved(this.getHeaderLayoutCount() + var1, var3);
         this.notifyItemRangeInserted(var1 + this.getHeaderLayoutCount(), var4.size());
      }
   }

   public override fun setDiffNewData(diffResult: DiffResult, list: MutableList<BaseNode>) {
      if (this.hasEmptyView()) {
         this.setNewInstance(var2);
      } else {
         super.setDiffNewData(var1, flatData$default(this, var2, null, 2, null));
      }
   }

   public override fun setDiffNewData(list: MutableList<BaseNode>?, commitCallback: Runnable?) {
      if (this.hasEmptyView()) {
         this.setNewInstance(var1);
      } else {
         var var3: Any = var1;
         if (var1 == null) {
            var3 = new ArrayList();
         }

         super.setDiffNewData(flatData$default(this, var3 as java.util.Collection, null, 2, null), var2);
      }
   }

   public override fun setList(list: Collection<BaseNode>?) {
      var var2: java.util.Collection = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      super.setList(flatData$default(this, var2, null, 2, null));
   }

   public override fun setNewInstance(list: MutableList<BaseNode>?) {
      var var2: Any = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      super.setNewInstance(flatData$default(this, var2 as java.util.Collection, null, 2, null));
   }
}
