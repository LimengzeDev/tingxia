package com.chad.library.adapter.base

import android.animation.Animator
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.view.ViewGroup.LayoutParams
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import androidx.recyclerview.widget.DiffUtil.DiffResult
import androidx.recyclerview.widget.DiffUtil.ItemCallback
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.chad.library.adapter.base.animation.AlphaInAnimation
import com.chad.library.adapter.base.animation.BaseAnimation
import com.chad.library.adapter.base.animation.ScaleInAnimation
import com.chad.library.adapter.base.animation.SlideInBottomAnimation
import com.chad.library.adapter.base.animation.SlideInLeftAnimation
import com.chad.library.adapter.base.animation.SlideInRightAnimation
import com.chad.library.adapter.base.diff.BrvahAsyncDiffer
import com.chad.library.adapter.base.diff.BrvahAsyncDifferConfig
import com.chad.library.adapter.base.diff.BrvahListUpdateCallback
import com.chad.library.adapter.base.listener.GridSpanSizeLookup
import com.chad.library.adapter.base.listener.OnItemChildClickListener
import com.chad.library.adapter.base.listener.OnItemChildLongClickListener
import com.chad.library.adapter.base.listener.OnItemClickListener
import com.chad.library.adapter.base.listener.OnItemLongClickListener
import com.chad.library.adapter.base.module.BaseDraggableModule
import com.chad.library.adapter.base.module.BaseLoadMoreModule
import com.chad.library.adapter.base.module.BaseUpFetchModule
import com.chad.library.adapter.base.module.DraggableModule
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.module.UpFetchModule
import com.chad.library.adapter.base.util.AdapterUtilsKt
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import java.lang.reflect.Constructor
import java.lang.reflect.GenericSignatureFormatError
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.MalformedParameterizedTypeException
import java.lang.reflect.Modifier
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import java.util.ArrayList
import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics

abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> : RecyclerView.Adapter<VH> {
   @JvmStatic
   public BaseQuickAdapter.Companion Companion = new BaseQuickAdapter.Companion(null);
   @JvmStatic
   public int EMPTY_VIEW = 268436821;
   @JvmStatic
   public int FOOTER_VIEW = 268436275;
   @JvmStatic
   public int HEADER_VIEW = 268435729;
   @JvmStatic
   public int LOAD_MORE_VIEW = 268436002;

   public final var adapterAnimation: BaseAnimation?
      internal final set(value) {
         this.animationEnable = true;
         this.adapterAnimation = var1;
      }

   public final var animationEnable: Boolean
      internal set
   private final val childClickViewIds: LinkedHashSet<Int>
   private final val childLongClickViewIds: LinkedHashSet<Int>
   public final val context: Context
      public final get() {
         var var1: Context = this.getRecyclerView().getContext();
         return var1;
      }

   public final var data: MutableList<Any>
      internal final set(<set-?>) {
         this.data = var1;
      }

   public final val draggableModule: BaseDraggableModule
      public final get() {
         var var1: BaseDraggableModule = this.mDraggableModule;
         if (this.mDraggableModule != null) {
            return var1;
         } else {
            throw (new IllegalStateException("Please first implements DraggableModule".toString())) as java.lang.Throwable;
         }
      }

   public final val emptyLayout: FrameLayout?
      public final get() {
         var var1: FrameLayout;
         if (this.mEmptyLayout != null) {
            var1 = this.mEmptyLayout;
            if (this.mEmptyLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var1 = null;
            }
         } else {
            var1 = null as FrameLayout;
         }

         return var1;
      }

   public final val footerLayout: LinearLayout?
      public final get() {
         var var1: LinearLayout;
         if (this.mFooterLayout != null) {
            var1 = this.mFooterLayout;
            if (this.mFooterLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var1 = null;
            }
         } else {
            var1 = null as LinearLayout;
         }

         return var1;
      }

   public final val footerLayoutCount: Int
      public final get() {
         return this.hasFooterLayout();
      }

   public final var footerViewAsFlow: Boolean
      internal set
   public final val footerViewPosition: Int
      public final get() {
         if (this.hasEmptyView()) {
            var var1: Byte = 1;
            if (this.headerWithEmptyEnable) {
               var1 = 1;
               if (this.hasHeaderLayout()) {
                  var1 = 2;
               }
            }

            return if (this.footerWithEmptyEnable) var1 else -1;
         } else {
            return this.getHeaderLayoutCount() + this.data.size();
         }
      }

   public final var footerWithEmptyEnable: Boolean
      internal set
   public final val headerLayout: LinearLayout?
      public final get() {
         var var1: LinearLayout;
         if (this.mHeaderLayout != null) {
            var1 = this.mHeaderLayout;
            if (this.mHeaderLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var1 = null;
            }
         } else {
            var1 = null as LinearLayout;
         }

         return var1;
      }

   public final val headerLayoutCount: Int
      public final get() {
         return this.hasHeaderLayout();
      }

   public final var headerViewAsFlow: Boolean
      internal set
   public final val headerViewPosition: Int
      public final get() {
         if (this.hasEmptyView()) {
            return if (this.headerWithEmptyEnable) 0 else -1;
         } else {
            return 0;
         }
      }

   public final var headerWithEmptyEnable: Boolean
      internal set
   public final var isAnimationFirstOnly: Boolean
      internal set
   public final var isUseEmpty: Boolean
      internal set
   private final val layoutResId: Int
   public final val loadMoreModule: BaseLoadMoreModule
      public final get() {
         var var1: BaseLoadMoreModule = this.mLoadMoreModule;
         if (this.mLoadMoreModule != null) {
            return var1;
         } else {
            throw (new IllegalStateException("Please first implements LoadMoreModule".toString())) as java.lang.Throwable;
         }
      }

   private final var mDiffHelper: BrvahAsyncDiffer<Any>?
   private final var mDraggableModule: BaseDraggableModule?
   private final lateinit var mEmptyLayout: FrameLayout
   private final lateinit var mFooterLayout: LinearLayout
   private final lateinit var mHeaderLayout: LinearLayout
   private final var mLastPosition: Int
   internal final var mLoadMoreModule: BaseLoadMoreModule?
   private final var mOnItemChildClickListener: OnItemChildClickListener?
   private final var mOnItemChildLongClickListener: OnItemChildLongClickListener?
   private final var mOnItemClickListener: OnItemClickListener?
   private final var mOnItemLongClickListener: OnItemLongClickListener?
   private final var mSpanSizeLookup: GridSpanSizeLookup?
   private final var mUpFetchModule: BaseUpFetchModule?
   public final val recyclerView: RecyclerView
      public final get() {
         var var1: RecyclerView = this.recyclerViewOrNull;
         if (this.recyclerViewOrNull != null) {
            return var1;
         } else {
            throw (new IllegalStateException("Please get it after onAttachedToRecyclerView()".toString())) as java.lang.Throwable;
         }
      }

   public final var recyclerViewOrNull: RecyclerView?
      private set
   public final val upFetchModule: BaseUpFetchModule
      public final get() {
         var var1: BaseUpFetchModule = this.mUpFetchModule;
         if (this.mUpFetchModule != null) {
            return var1;
         } else {
            throw (new IllegalStateException("Please first implements UpFetchModule".toString())) as java.lang.Throwable;
         }
      }


   open fun BaseQuickAdapter(var1: Int) {
      this(var1, null, 2, null);
   }

   open fun BaseQuickAdapter(var1: Int, var2: MutableList<T>) {
      this.layoutResId = var1;
      var var3: java.util.List = var2;
      if (var2 == null) {
         var3 = new ArrayList();
      }

      this.data = var3;
      this.isUseEmpty = true;
      this.isAnimationFirstOnly = true;
      this.mLastPosition = -1;
      this.checkModule();
      this.childClickViewIds = new LinkedHashSet<>();
      this.childLongClickViewIds = new LinkedHashSet<>();
   }

   private fun addAnimation(holder: ViewHolder) {
      if (this.animationEnable && (!this.isAnimationFirstOnly || var1.getLayoutPosition() > this.mLastPosition)) {
         var var4: BaseAnimation = this.adapterAnimation;
         if (this.adapterAnimation == null) {
            var4 = new AlphaInAnimation(0.0F, 1, null);
         }

         var var7: View = var1.itemView;
         var var6: Array<Animator> = var4.animators(var7);
         var var3: Int = var6.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.startAnim(var6[var2], var1.getLayoutPosition());
         }

         this.mLastPosition = var1.getLayoutPosition();
      }
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-12$lambda-11$lambda-10`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View) {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 != -1) {
         var var4: Int = var1.getHeaderLayoutCount();
         var1.setOnItemChildClick(var2, var3 - var4);
      }
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-15$lambda-14$lambda-13`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View): Boolean {
      var var4: Int = var0.getBindingAdapterPosition();
      if (var4 == -1) {
         return false;
      } else {
         var var3: Int = var1.getHeaderLayoutCount();
         return var1.setOnItemChildLongClick(var2, var4 - var3);
      }
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-7$lambda-6`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View) {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 != -1) {
         var var4: Int = var1.getHeaderLayoutCount();
         var1.setOnItemClick(var2, var3 - var4);
      }
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-9$lambda-8`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View): Boolean {
      var var3: Int = var0.getBindingAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         var var4: Int = var1.getHeaderLayoutCount();
         return var1.setOnItemLongClick(var2, var3 - var4);
      }
   }

   private fun checkModule() {
      if (this is LoadMoreModule) {
         this.mLoadMoreModule = (this as LoadMoreModule).addLoadMoreModule(this);
      }

      if (this is UpFetchModule) {
         this.mUpFetchModule = (this as UpFetchModule).addUpFetchModule(this);
      }

      if (this is DraggableModule) {
         this.mDraggableModule = (this as DraggableModule).addDraggableModule(this);
      }
   }

   private fun createBaseGenericKInstance(z: Class<*>, view: View): Any? {
      var var49: NoSuchMethodException;
      label128: {
         label129: {
            label130: {
               label118: {
                  var var3: Boolean;
                  try {
                     var3 = var1.isMemberClass();
                  } catch (NoSuchMethodException var32) {
                     var49 = var32;
                     break label128;
                  } catch (IllegalAccessException var33) {
                     var48 = var33;
                     break label129;
                  } catch (InstantiationException var34) {
                     var47 = var34;
                     break label130;
                  } catch (InvocationTargetException var35) {
                     var10000 = var35;
                     break label118;
                  }

                  label119: {
                     label120: {
                        if (var3) {
                           try {
                              if (!Modifier.isStatic(var1.getModifiers())) {
                                 var var40: Constructor = var1.getDeclaredConstructor(this.getClass(), View.class);
                                 var40.setAccessible(true);
                                 var41 = var40.newInstance(this, var2);
                                 break label120;
                              }
                           } catch (NoSuchMethodException var28) {
                              var49 = var28;
                              break label128;
                           } catch (IllegalAccessException var29) {
                              var48 = var29;
                              break label129;
                           } catch (InstantiationException var30) {
                              var47 = var30;
                              break label130;
                           } catch (InvocationTargetException var31) {
                              var10000 = var31;
                              break label118;
                           }
                        }

                        try {
                           var var36: Constructor = var1.getDeclaredConstructor(View.class);
                           var36.setAccessible(true);
                           var37 = var36.newInstance(var2);
                        } catch (NoSuchMethodException var24) {
                           var49 = var24;
                           break label128;
                        } catch (IllegalAccessException var25) {
                           var48 = var25;
                           break label129;
                        } catch (InstantiationException var26) {
                           var47 = var26;
                           break label130;
                        } catch (InvocationTargetException var27) {
                           var10000 = var27;
                           break label118;
                        }

                        if (var37 == null) {
                           try {
                              throw new NullPointerException("null cannot be cast to non-null type VH of com.chad.library.adapter.base.BaseQuickAdapter");
                           } catch (NoSuchMethodException var12) {
                              var49 = var12;
                              break label128;
                           } catch (IllegalAccessException var13) {
                              var48 = var13;
                              break label129;
                           } catch (InstantiationException var14) {
                              var47 = var14;
                              break label130;
                           } catch (InvocationTargetException var15) {
                              var10000 = var15;
                              break label118;
                           }
                        }

                        try {
                           var38 = var37 as BaseViewHolder;
                           break label119;
                        } catch (NoSuchMethodException var16) {
                           var49 = var16;
                           break label128;
                        } catch (IllegalAccessException var17) {
                           var48 = var17;
                           break label129;
                        } catch (InstantiationException var18) {
                           var47 = var18;
                           break label130;
                        } catch (InvocationTargetException var19) {
                           var10000 = var19;
                           break label118;
                        }
                     }

                     if (var41 == null) {
                        try {
                           throw new NullPointerException("null cannot be cast to non-null type VH of com.chad.library.adapter.base.BaseQuickAdapter");
                        } catch (NoSuchMethodException var4) {
                           var49 = var4;
                           break label128;
                        } catch (IllegalAccessException var5) {
                           var48 = var5;
                           break label129;
                        } catch (InstantiationException var6) {
                           var47 = var6;
                           break label130;
                        } catch (InvocationTargetException var7) {
                           var10000 = var7;
                           break label118;
                        }
                     }

                     try {
                        var38 = var41 as BaseViewHolder;
                     } catch (NoSuchMethodException var20) {
                        var49 = var20;
                        break label128;
                     } catch (IllegalAccessException var21) {
                        var48 = var21;
                        break label129;
                     } catch (InstantiationException var22) {
                        var47 = var22;
                        break label130;
                     } catch (InvocationTargetException var23) {
                        var10000 = var23;
                        break label118;
                     }
                  }

                  try {
                     return (VH)var38;
                  } catch (InvocationTargetException var8) {
                     var10000 = var8;
                  } catch (InstantiationException var9) {
                     var47 = var9;
                     break label130;
                  } catch (NoSuchMethodException var10) {
                     var49 = var10;
                     break label128;
                  } catch (IllegalAccessException var11) {
                     var48 = var11;
                     break label129;
                  }
               }

               var10000.printStackTrace();
               return null;
            }

            var47.printStackTrace();
            return null;
         }

         var48.printStackTrace();
         return null;
      }

      var49.printStackTrace();
      return null;
   }

   private fun getInstancedGenericKClass(z: Class<*>): Class<*>? {
      var var34: GenericSignatureFormatError;
      label122: {
         label123: {
            label112: {
               try {
                  var var27: Type = var1.getGenericSuperclass();
                  if (var27 !is ParameterizedType) {
                     return null;
                  }

                  var28 = (var27 as ParameterizedType).getActualTypeArguments();
               } catch (GenericSignatureFormatError var24) {
                  var34 = var24;
                  break label122;
               } catch (TypeNotPresentException var25) {
                  var33 = var25;
                  break label123;
               } catch (MalformedParameterizedTypeException var26) {
                  var10000 = var26;
                  break label112;
               }

               var var2: Int = 0;

               var var4: Int;
               try {
                  var4 = var28.length;
               } catch (GenericSignatureFormatError var21) {
                  var34 = var21;
                  break label122;
               } catch (TypeNotPresentException var22) {
                  var33 = var22;
                  break label123;
               } catch (MalformedParameterizedTypeException var23) {
                  var10000 = var23;
                  break label112;
               }

               while (true) {
                  if (var2 >= var4) {
                     return null;
                  }

                  var var5: Type = var28[var2];
                  var var3: Int = var2 + 1;

                  label114: {
                     try {
                        if (var5 is Class<*>) {
                           break label114;
                        }
                     } catch (GenericSignatureFormatError var18) {
                        var34 = var18;
                        break label122;
                     } catch (TypeNotPresentException var19) {
                        var33 = var19;
                        break label123;
                     } catch (MalformedParameterizedTypeException var20) {
                        var10000 = var20;
                        break;
                     }

                     var2 += 1;

                     try {
                        if (var5 !is ParameterizedType) {
                           continue;
                        }

                        var5 = (var5 as ParameterizedType).getRawType();
                     } catch (GenericSignatureFormatError var15) {
                        var34 = var15;
                        break label122;
                     } catch (TypeNotPresentException var16) {
                        var33 = var16;
                        break label123;
                     } catch (MalformedParameterizedTypeException var17) {
                        var10000 = var17;
                        break;
                     }

                     var2 = var3;

                     try {
                        if (var5 !is Class<*>) {
                           continue;
                        }
                     } catch (GenericSignatureFormatError var12) {
                        var34 = var12;
                        break label122;
                     } catch (TypeNotPresentException var13) {
                        var33 = var13;
                        break label123;
                     } catch (MalformedParameterizedTypeException var14) {
                        var10000 = var14;
                        break;
                     }

                     var2 = var3;

                     try {
                        if (BaseViewHolder.class.isAssignableFrom(var5 as Class<*>)) {
                           return var5 as Class<*>;
                        }
                        continue;
                     } catch (GenericSignatureFormatError var9) {
                        var34 = var9;
                        break label122;
                     } catch (TypeNotPresentException var10) {
                        var33 = var10;
                        break label123;
                     } catch (MalformedParameterizedTypeException var11) {
                        var10000 = var11;
                        break;
                     }
                  }

                  var2 += 1;

                  try {
                     if (BaseViewHolder.class.isAssignableFrom(var5 as Class<*>)) {
                        return var5 as Class<*>;
                     }
                  } catch (GenericSignatureFormatError var6) {
                     var34 = var6;
                     break label122;
                  } catch (TypeNotPresentException var7) {
                     var33 = var7;
                     break label123;
                  } catch (MalformedParameterizedTypeException var8) {
                     var10000 = var8;
                     break;
                  }
               }
            }

            var10000.printStackTrace();
            return null;
         }

         var33.printStackTrace();
         return null;
      }

      var34.printStackTrace();
      return null;
   }

   public fun addChildClickViewIds(viewIds: IntArray) {
      var var3: Int = var1.length;
      var var2: Int = 0;

      while (var2 < var3) {
         var var4: Int = var1[var2];
         var2++;
         this.childClickViewIds.add(Integer.valueOf(var4));
      }
   }

   public fun addChildLongClickViewIds(viewIds: IntArray) {
      var var3: Int = var1.length;
      var var2: Int = 0;

      while (var2 < var3) {
         var var4: Int = var1[var2];
         var2++;
         this.childLongClickViewIds.add(Integer.valueOf(var4));
      }
   }

   public open fun addData(position: Int, data: Any) {
      this.data.add(var1, (T)var2);
      this.notifyItemInserted(var1 + this.getHeaderLayoutCount());
      this.compatibilityDataSizeChanged(1);
   }

   public open fun addData(position: Int, newData: Collection<Any>) {
      this.data.addAll(var1, var2);
      this.notifyItemRangeInserted(var1 + this.getHeaderLayoutCount(), var2.size());
      this.compatibilityDataSizeChanged(var2.size());
   }

   public open fun addData(data: Any) {
      this.data.add((T)var1);
      this.notifyItemInserted(this.data.size() + this.getHeaderLayoutCount());
      this.compatibilityDataSizeChanged(1);
   }

   public open fun addData(newData: Collection<Any>) {
      this.data.addAll(var1);
      this.notifyItemRangeInserted(this.data.size() - var1.size() + this.getHeaderLayoutCount(), var1.size());
      this.compatibilityDataSizeChanged(var1.size());
   }

   fun addFooterView(var1: View): Int {
      return addFooterView$default(this, var1, 0, 0, 6, null);
   }

   fun addFooterView(var1: View, var2: Int): Int {
      return addFooterView$default(this, var1, var2, 0, 4, null);
   }

   public fun addFooterView(view: View, index: Int, orientation: Int): Int {
      if (this.mFooterLayout == null) {
         var var11: LinearLayout = new LinearLayout(var1.getContext());
         this.mFooterLayout = var11;
         var11.setOrientation(var3);
         var11 = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var11 = null;
         }

         var var15: LayoutParams;
         if (var3 == 1) {
            var15 = (new RecyclerView.LayoutParams(-1, -2)) as LayoutParams;
         } else {
            var15 = (new RecyclerView.LayoutParams(-2, -1)) as LayoutParams;
         }

         var11.setLayoutParams(var15);
      }

      var var13: LinearLayout = this.mFooterLayout;
      if (this.mFooterLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var13 = null;
      }

      label39: {
         var var4: Int = var13.getChildCount();
         if (var2 >= 0) {
            var3 = var2;
            if (var2 <= var4) {
               break label39;
            }
         }

         var3 = var4;
      }

      var13 = this.mFooterLayout;
      if (this.mFooterLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var13 = null;
      }

      var13.addView(var1, var3);
      var var8: LinearLayout = this.mFooterLayout;
      if (this.mFooterLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var8 = null;
      }

      if (var8.getChildCount() == 1) {
         var2 = this.getFooterViewPosition();
         if (var2 != -1) {
            this.notifyItemInserted(var2);
         }
      }

      return var3;
   }

   fun addHeaderView(var1: View): Int {
      return addHeaderView$default(this, var1, 0, 0, 6, null);
   }

   fun addHeaderView(var1: View, var2: Int): Int {
      return addHeaderView$default(this, var1, var2, 0, 4, null);
   }

   public fun addHeaderView(view: View, index: Int, orientation: Int): Int {
      if (this.mHeaderLayout == null) {
         var var11: LinearLayout = new LinearLayout(var1.getContext());
         this.mHeaderLayout = var11;
         var11.setOrientation(var3);
         var11 = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var11 = null;
         }

         var var15: LayoutParams;
         if (var3 == 1) {
            var15 = (new RecyclerView.LayoutParams(-1, -2)) as LayoutParams;
         } else {
            var15 = (new RecyclerView.LayoutParams(-2, -1)) as LayoutParams;
         }

         var11.setLayoutParams(var15);
      }

      var var13: LinearLayout = this.mHeaderLayout;
      if (this.mHeaderLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var13 = null;
      }

      label39: {
         var var4: Int = var13.getChildCount();
         if (var2 >= 0) {
            var3 = var2;
            if (var2 <= var4) {
               break label39;
            }
         }

         var3 = var4;
      }

      var13 = this.mHeaderLayout;
      if (this.mHeaderLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var13 = null;
      }

      var13.addView(var1, var3);
      var var8: LinearLayout = this.mHeaderLayout;
      if (this.mHeaderLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var8 = null;
      }

      if (var8.getChildCount() == 1) {
         var2 = this.getHeaderViewPosition();
         if (var2 != -1) {
            this.notifyItemInserted(var2);
         }
      }

      return var3;
   }

   protected open fun bindViewClickListener(viewHolder: Any, viewType: Int) {
      if (this.mOnItemClickListener != null) {
         var1.itemView.setOnClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda0(var1, this));
      }

      if (this.mOnItemLongClickListener != null) {
         var1.itemView.setOnLongClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda2(var1, this));
      }

      if (this.mOnItemChildClickListener != null) {
         for (Integer var4 : this.getChildClickViewIds()) {
            var var5: View = var1.itemView;
            var var7: View = var5.findViewById(var4);
            if (var7 != null) {
               if (!var7.isClickable()) {
                  var7.setClickable(true);
               }

               var7.setOnClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda1(var1, this));
            }
         }
      }

      if (this.mOnItemChildLongClickListener != null) {
         for (Integer var10 : this.getChildLongClickViewIds()) {
            var var8: View = var1.itemView;
            var8 = var8.findViewById(var10);
            if (var8 != null) {
               if (!var8.isLongClickable()) {
                  var8.setLongClickable(true);
               }

               var8.setOnLongClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda3(var1, this));
            }
         }
      }
   }

   protected fun compatibilityDataSizeChanged(size: Int) {
      if (this.data.size() == var1) {
         this.notifyDataSetChanged();
      }
   }

   protected abstract fun convert(holder: Any, item: Any) {
   }

   protected open fun convert(holder: Any, item: Any, payloads: List<Any>) {
   }

   protected open fun createBaseViewHolder(view: View): Any {
      var var2: Class = this.getClass();

      var var3: Class;
      for (var3 = null; var3 == null && var2 != null; var2 = var2.getSuperclass()) {
         var3 = this.getInstancedGenericKClass(var2);
      }

      var var4: BaseViewHolder;
      if (var3 == null) {
         var4 = new BaseViewHolder(var1);
      } else {
         var4 = this.createBaseGenericKInstance(var3, var1);
      }

      var var5: BaseViewHolder = var4;
      if (var4 == null) {
         var5 = new BaseViewHolder(var1);
      }

      return (VH)var5;
   }

   protected open fun createBaseViewHolder(parent: ViewGroup, layoutResId: Int): Any {
      return this.createBaseViewHolder(AdapterUtilsKt.getItemView(var1, var2));
   }

   public fun getChildClickViewIds(): LinkedHashSet<Int> {
      return this.childClickViewIds;
   }

   public fun getChildLongClickViewIds(): LinkedHashSet<Int> {
      return this.childLongClickViewIds;
   }

   protected open fun getDefItemCount(): Int {
      return this.data.size();
   }

   protected open fun getDefItemViewType(position: Int): Int {
      return super.getItemViewType(var1);
   }

   @Deprecated(message = "User getDiffer()", replaceWith = @ReplaceWith(expression = "getDiffer()", imports = []))
   public fun getDiffHelper(): BrvahAsyncDiffer<Any> {
      return this.getDiffer();
   }

   public fun getDiffer(): BrvahAsyncDiffer<Any> {
      var var1: BrvahAsyncDiffer = this.mDiffHelper;
      if (this.mDiffHelper != null) {
         return var1;
      } else {
         throw (new IllegalStateException("Please use setDiffCallback() or setDiffConfig() first!".toString())) as java.lang.Throwable;
      }
   }

   public open fun getItem(position: Int): Any {
      return this.data.get(var1);
   }

   public override fun getItemCount(): Int {
      var var3: Boolean = this.hasEmptyView();
      var var1: Byte = 1;
      if (var3) {
         var1 = 1;
         if (this.headerWithEmptyEnable) {
            var1 = 1;
            if (this.hasHeaderLayout()) {
               var1 = 2;
            }
         }

         var var6: Int = var1;
         if (this.footerWithEmptyEnable) {
            var6 = var1;
            if (this.hasFooterLayout()) {
               var6 = var1 + 1;
            }
         }

         return var6;
      } else {
         if (this.mLoadMoreModule == null || !this.mLoadMoreModule.hasLoadMoreView()) {
            var1 = 0;
         }

         return this.getHeaderLayoutCount() + this.getDefItemCount() + this.getFooterLayoutCount() + var1;
      }
   }

   public override fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public open fun getItemOrNull(position: Int): Any? {
      return (T)CollectionsKt.getOrNull(this.data, var1);
   }

   public open fun getItemPosition(item: Any?): Int {
      var var2: Int;
      if (var1 != null && this.data.isEmpty() xor true) {
         var2 = this.data.indexOf(var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   public override fun getItemViewType(position: Int): Int {
      if (!this.hasEmptyView()) {
         var var10: Boolean = this.hasHeaderLayout();
         if (var10 && var1 == 0) {
            return 268435729;
         } else {
            var var9: Int = var1;
            if (var10) {
               var9 = var1 - 1;
            }

            var1 = this.data.size();
            if (var9 < var1) {
               var1 = this.getDefItemViewType(var9);
            } else if (var9 - var1 < this.hasFooterLayout()) {
               var1 = 268436275;
            } else {
               var1 = 268436002;
            }

            return var1;
         }
      } else {
         var var2: Boolean;
         if (this.headerWithEmptyEnable && this.hasHeaderLayout()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var1 != 0) {
            if (if (var1 != 1) var1 == 2 else !var2) {
               return 268436275;
            }
         } else if (var2) {
            return 268435729;
         }

         return 268436821;
      }
   }

   public fun getOnItemChildClickListener(): OnItemChildClickListener? {
      return this.mOnItemChildClickListener;
   }

   public fun getOnItemChildLongClickListener(): OnItemChildLongClickListener? {
      return this.mOnItemChildLongClickListener;
   }

   public fun getOnItemClickListener(): OnItemClickListener? {
      return this.mOnItemClickListener;
   }

   public fun getOnItemLongClickListener(): OnItemLongClickListener? {
      return this.mOnItemLongClickListener;
   }

   public fun getViewByPosition(position: Int, viewId: Int): View? {
      if (this.recyclerViewOrNull == null) {
         return null;
      } else {
         var var4: BaseViewHolder = this.recyclerViewOrNull.findViewHolderForLayoutPosition(var1) as BaseViewHolder;
         return if (var4 == null) null else var4.getViewOrNull(var2);
      }
   }

   public fun hasEmptyView(): Boolean {
      if (this.mEmptyLayout != null) {
         var var1: FrameLayout = this.mEmptyLayout;
         if (this.mEmptyLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            var1 = null;
         }

         if (var1.getChildCount() != 0) {
            if (!this.isUseEmpty) {
               return false;
            }

            return this.data.isEmpty();
         }
      }

      return false;
   }

   public fun hasFooterLayout(): Boolean {
      if (this.mFooterLayout != null) {
         var var1: LinearLayout = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var1 = null;
         }

         if (var1.getChildCount() > 0) {
            return true;
         }
      }

      return false;
   }

   public fun hasHeaderLayout(): Boolean {
      if (this.mHeaderLayout != null) {
         var var1: LinearLayout = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var1 = null;
         }

         if (var1.getChildCount() > 0) {
            return true;
         }
      }

      return false;
   }

   protected open fun isFixedViewType(type: Int): Boolean {
      var var2: Boolean;
      if (var1 != 268436821 && var1 != 268435729 && var1 != 268436275 && var1 != 268436002) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public override fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
      super.onAttachedToRecyclerView(var1);
      this.recyclerViewOrNull = var1;
      if (this.mDraggableModule != null) {
         this.mDraggableModule.attachToRecyclerView(var1);
      }

      var var4: RecyclerView.LayoutManager = var1.getLayoutManager();
      if (var4 is GridLayoutManager) {
         (var4 as GridLayoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this, var4, (var4 as GridLayoutManager).getSpanSizeLookup()) {
            final GridLayoutManager.SpanSizeLookup $defSpanSizeLookup;
            final RecyclerView.LayoutManager $manager;
            final BaseQuickAdapter<T, VH> this$0;

            {
               this.this$0 = var1;
               this.$manager = var2;
               this.$defSpanSizeLookup = var3;
            }

            @Override
            public int getSpanSize(int var1) {
               var var2: Int = this.this$0.getItemViewType(var1);
               if (var2 == 268435729 && this.this$0.getHeaderViewAsFlow()) {
                  return 1;
               } else if (var2 == 268436275 && this.this$0.getFooterViewAsFlow()) {
                  return 1;
               } else {
                  if (BaseQuickAdapter.access$getMSpanSizeLookup$p(this.this$0) == null) {
                     if (this.this$0.isFixedViewType(var2)) {
                        var1 = (this.$manager as GridLayoutManager).getSpanCount();
                     } else {
                        var1 = this.$defSpanSizeLookup.getSpanSize(var1);
                     }
                  } else if (this.this$0.isFixedViewType(var2)) {
                     var1 = (this.$manager as GridLayoutManager).getSpanCount();
                  } else {
                     var var3: GridSpanSizeLookup = BaseQuickAdapter.access$getMSpanSizeLookup$p(this.this$0);
                     var1 = var3.getSpanSize(this.$manager as GridLayoutManager, var2, var1 - this.this$0.getHeaderLayoutCount());
                  }

                  return var1;
               }
            }
         });
      }
   }

   public open fun onBindViewHolder(holder: Any, position: Int) {
      if (this.mUpFetchModule != null) {
         this.mUpFetchModule.autoUpFetch$com_github_CymChad_brvah(var2);
      }

      if (this.mLoadMoreModule != null) {
         this.mLoadMoreModule.autoLoadMore$com_github_CymChad_brvah(var2);
      }

      switch (var1.getItemViewType()) {
         case 268435729:
         case 268436275:
         case 268436821:
            break;
         case 268436002:
            var var5: BaseLoadMoreModule = this.mLoadMoreModule;
            if (this.mLoadMoreModule != null) {
               this.mLoadMoreModule.getLoadMoreView().convert(var1, var2, var5.getLoadMoreStatus());
            }
            break;
         default:
            this.convert((VH)var1, this.getItem(var2 - this.getHeaderLayoutCount()));
      }
   }

   public open fun onBindViewHolder(holder: Any, position: Int, payloads: MutableList<Any>) {
      if (var3.isEmpty()) {
         this.onBindViewHolder((VH)var1, var2);
      } else {
         if (this.mUpFetchModule != null) {
            this.mUpFetchModule.autoUpFetch$com_github_CymChad_brvah(var2);
         }

         if (this.mLoadMoreModule != null) {
            this.mLoadMoreModule.autoLoadMore$com_github_CymChad_brvah(var2);
         }

         switch (var1.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
               break;
            case 268436002:
               var var5: BaseLoadMoreModule = this.mLoadMoreModule;
               if (this.mLoadMoreModule != null) {
                  this.mLoadMoreModule.getLoadMoreView().convert(var1, var2, var5.getLoadMoreStatus());
               }
               break;
            default:
               this.convert((VH)var1, this.getItem(var2 - this.getHeaderLayoutCount()), var3);
         }
      }
   }

   protected open fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): Any {
      return this.createBaseViewHolder(var1, this.layoutResId);
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Any {
      var var6: BaseViewHolder;
      switch (var2) {
         case 268435729:
            var var15: LinearLayout = this.mHeaderLayout;
            if (this.mHeaderLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var15 = null;
            }

            var var16: ViewParent = var15.getParent();
            if (var16 is ViewGroup) {
               var var28: ViewGroup = var16 as ViewGroup;
               var var17: LinearLayout = this.mHeaderLayout;
               if (this.mHeaderLayout == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
                  var17 = null;
               }

               var28.removeView(var17 as View);
            }

            var var18: LinearLayout = this.mHeaderLayout;
            if (this.mHeaderLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var18 = null;
            }

            var6 = this.createBaseViewHolder(var18 as View);
            break;
         case 268436002:
            var var22: BaseLoadMoreModule = this.mLoadMoreModule;
            var6 = this.createBaseViewHolder(var22.getLoadMoreView().getRootView(var1));
            var22 = this.mLoadMoreModule;
            var22.setupViewHolder$com_github_CymChad_brvah(var6);
            break;
         case 268436275:
            var var11: LinearLayout = this.mFooterLayout;
            if (this.mFooterLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var11 = null;
            }

            var var12: ViewParent = var11.getParent();
            if (var12 is ViewGroup) {
               var var30: ViewGroup = var12 as ViewGroup;
               var var13: LinearLayout = this.mFooterLayout;
               if (this.mFooterLayout == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
                  var13 = null;
               }

               var30.removeView(var13 as View);
            }

            var var14: LinearLayout = this.mFooterLayout;
            if (this.mFooterLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var14 = null;
            }

            var6 = this.createBaseViewHolder(var14 as View);
            break;
         case 268436821:
            var var7: FrameLayout = this.mEmptyLayout;
            if (this.mEmptyLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var7 = null;
            }

            var var8: ViewParent = var7.getParent();
            if (var8 is ViewGroup) {
               var var29: ViewGroup = var8 as ViewGroup;
               var var9: FrameLayout = this.mEmptyLayout;
               if (this.mEmptyLayout == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
                  var9 = null;
               }

               var29.removeView(var9 as View);
            }

            var var10: FrameLayout = this.mEmptyLayout;
            if (this.mEmptyLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var10 = null;
            }

            var6 = this.createBaseViewHolder(var10 as View);
            break;
         default:
            var6 = this.onCreateDefViewHolder(var1, var2);
            this.bindViewClickListener((VH)var6, var2);
            if (this.mDraggableModule != null) {
               this.mDraggableModule.initView$com_github_CymChad_brvah(var6);
            }

            this.onItemViewHolderCreated((VH)var6, var2);
      }

      return (VH)var6;
   }

   public override fun onDetachedFromRecyclerView(recyclerView: RecyclerView) {
      super.onDetachedFromRecyclerView(var1);
      this.recyclerViewOrNull = null;
   }

   protected open fun onItemViewHolderCreated(viewHolder: Any, viewType: Int) {
   }

   public open fun onViewAttachedToWindow(holder: Any) {
      var var2: RecyclerView.ViewHolder = var1;
      super.onViewAttachedToWindow((VH)var1);
      if (this.isFixedViewType(var1.getItemViewType())) {
         this.setFullSpan(var2);
      } else {
         this.addAnimation(var2);
      }
   }

   @Deprecated(message = "Please use removeAt()", replaceWith = @ReplaceWith(expression = "removeAt(position)", imports = []))
   public open fun remove(position: Int) {
      this.removeAt(var1);
   }

   public open fun remove(data: Any) {
      var var2: Int = this.data.indexOf(var1);
      if (var2 != -1) {
         this.removeAt(var2);
      }
   }

   public fun removeAllFooterView() {
      if (this.hasFooterLayout()) {
         var var2: LinearLayout = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var2 = null;
         }

         var2.removeAllViews();
         var var1: Int = this.getFooterViewPosition();
         if (var1 != -1) {
            this.notifyItemRemoved(var1);
         }
      }
   }

   public fun removeAllHeaderView() {
      if (this.hasHeaderLayout()) {
         var var2: LinearLayout = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var2 = null;
         }

         var2.removeAllViews();
         var var1: Int = this.getHeaderViewPosition();
         if (var1 != -1) {
            this.notifyItemRemoved(var1);
         }
      }
   }

   public open fun removeAt(position: Int) {
      if (var1 < this.data.size()) {
         this.data.remove(var1);
         var1 = var1 + this.getHeaderLayoutCount();
         this.notifyItemRemoved(var1);
         this.compatibilityDataSizeChanged(0);
         this.notifyItemRangeChanged(var1, this.data.size() - var1);
      }
   }

   public fun removeEmptyView() {
      if (this.mEmptyLayout != null) {
         var var1: FrameLayout = this.mEmptyLayout;
         if (this.mEmptyLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            var1 = null;
         }

         var1.removeAllViews();
      }
   }

   public fun removeFooterView(footer: View) {
      if (this.hasFooterLayout()) {
         var var3: LinearLayout = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var3 = null;
         }

         var3.removeView(var1);
         var var6: LinearLayout = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var6 = null;
         }

         if (var6.getChildCount() == 0) {
            var var2: Int = this.getFooterViewPosition();
            if (var2 != -1) {
               this.notifyItemRemoved(var2);
            }
         }
      }
   }

   public fun removeHeaderView(header: View) {
      if (this.hasHeaderLayout()) {
         var var3: LinearLayout = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var3 = null;
         }

         var3.removeView(var1);
         var var6: LinearLayout = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var6 = null;
         }

         if (var6.getChildCount() == 0) {
            var var2: Int = this.getHeaderViewPosition();
            if (var2 != -1) {
               this.notifyItemRemoved(var2);
            }
         }
      }
   }

   @Deprecated(message = "Please use setData()", replaceWith = @ReplaceWith(expression = "setList(newData)", imports = []))
   public open fun replaceData(newData: Collection<Any>) {
      this.setList(var1);
   }

   public fun setAnimationWithDefault(animationType: com.chad.library.adapter.base.BaseQuickAdapter.AnimationType) {
      var var2: Int = BaseQuickAdapter.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      var var3: BaseAnimation;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 != 5) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var3 = new SlideInRightAnimation();
               } else {
                  var3 = new SlideInLeftAnimation();
               }
            } else {
               var3 = new SlideInBottomAnimation();
            }
         } else {
            var3 = new ScaleInAnimation(0.0F, 1, null);
         }
      } else {
         var3 = new AlphaInAnimation(0.0F, 1, null);
      }

      this.setAdapterAnimation(var3);
   }

   public open fun setData(index: Int, data: Any) {
      if (var1 < this.data.size()) {
         this.data.set(var1, (T)var2);
         this.notifyItemChanged(var1 + this.getHeaderLayoutCount());
      }
   }

   public fun setDiffCallback(diffCallback: ItemCallback<Any>) {
      this.setDiffConfig(new BrvahAsyncDifferConfig.Builder<T>(var1).build());
   }

   public fun setDiffConfig(config: BrvahAsyncDifferConfig<Any>) {
      this.mDiffHelper = new BrvahAsyncDiffer<>(this, var1);
   }

   public open fun setDiffNewData(diffResult: DiffResult, list: MutableList<Any>) {
      if (this.hasEmptyView()) {
         this.setNewInstance(var2);
      } else {
         var1.dispatchUpdatesTo(new BrvahListUpdateCallback(this));
         this.data = var2;
      }
   }

   fun setDiffNewData(var1: MutableList<T>) {
      setDiffNewData$default(this, var1, null, 2, null);
   }

   public open fun setDiffNewData(list: MutableList<Any>?, commitCallback: Runnable?) {
      if (this.hasEmptyView()) {
         this.setNewInstance(var1);
         if (var2 != null) {
            var2.run();
         }
      } else {
         if (this.mDiffHelper != null) {
            this.mDiffHelper.submitList(var1, var2);
         }
      }
   }

   public fun setEmptyView(layoutResId: Int) {
      var var2: RecyclerView = this.recyclerViewOrNull;
      if (this.recyclerViewOrNull != null) {
         var var3: View = LayoutInflater.from(this.recyclerViewOrNull.getContext()).inflate(var1, var2, false);
         this.setEmptyView(var3);
      }
   }

   public fun setEmptyView(emptyView: View) {
      var var4: Int = this.getItemCount();
      var var2: Boolean;
      if (this.mEmptyLayout == null) {
         var var8: FrameLayout = new FrameLayout(var1.getContext());
         this.mEmptyLayout = var8;
         var var11: LayoutParams = var1.getLayoutParams();
         if (var11 == null) {
            var11 = null;
         } else {
            var11 = new LayoutParams(var11.width, var11.height);
         }

         var var6: LayoutParams = var11;
         if (var11 == null) {
            var6 = new LayoutParams(-1, -1);
         }

         var8.setLayoutParams(var6);
         var2 = 1;
      } else {
         var var9: LayoutParams = var1.getLayoutParams();
         if (var9 != null) {
            var var13: FrameLayout = this.mEmptyLayout;
            if (this.mEmptyLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var13 = null;
            }

            var var20: LayoutParams = var13.getLayoutParams();
            var20.width = var9.width;
            var20.height = var9.height;
            var13 = this.mEmptyLayout;
            if (this.mEmptyLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var13 = null;
            }

            var13.setLayoutParams(var20);
         }

         var2 = 0;
      }

      var var15: FrameLayout = this.mEmptyLayout;
      if (this.mEmptyLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
         var15 = null;
      }

      var15.removeAllViews();
      var15 = this.mEmptyLayout;
      if (this.mEmptyLayout == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
         var15 = null;
      }

      var15.addView(var1);
      this.isUseEmpty = true;
      if (var2 && this.hasEmptyView()) {
         var2 = 0;
         if (this.headerWithEmptyEnable) {
            var2 = 0;
            if (this.hasHeaderLayout()) {
               var2 = 1;
            }
         }

         if (this.getItemCount() > var4) {
            this.notifyItemInserted(var2);
         } else {
            this.notifyDataSetChanged();
         }
      }
   }

   fun setFooterView(var1: View): Int {
      return setFooterView$default(this, var1, 0, 0, 6, null);
   }

   fun setFooterView(var1: View, var2: Int): Int {
      return setFooterView$default(this, var1, var2, 0, 4, null);
   }

   public fun setFooterView(view: View, index: Int, orientation: Int): Int {
      if (this.mFooterLayout != null) {
         var var4: LinearLayout = this.mFooterLayout;
         if (this.mFooterLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var4 = null;
         }

         if (var4.getChildCount() > var2) {
            var4 = this.mFooterLayout;
            if (this.mFooterLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var4 = null;
            }

            var4.removeViewAt(var2);
            var4 = this.mFooterLayout;
            if (this.mFooterLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var4 = null;
            }

            var4.addView(var1, var2);
            return var2;
         }
      }

      return this.addFooterView(var1, var2, var3);
   }

   protected open fun setFullSpan(holder: ViewHolder) {
      var var2: LayoutParams = var1.itemView.getLayoutParams();
      if (var2 is StaggeredGridLayoutManager.LayoutParams) {
         (var2 as StaggeredGridLayoutManager.LayoutParams).setFullSpan(true);
      }
   }

   public fun setGridSpanSizeLookup(spanSizeLookup: GridSpanSizeLookup?) {
      this.mSpanSizeLookup = var1;
   }

   fun setHeaderView(var1: View): Int {
      return setHeaderView$default(this, var1, 0, 0, 6, null);
   }

   fun setHeaderView(var1: View, var2: Int): Int {
      return setHeaderView$default(this, var1, var2, 0, 4, null);
   }

   public fun setHeaderView(view: View, index: Int, orientation: Int): Int {
      if (this.mHeaderLayout != null) {
         var var4: LinearLayout = this.mHeaderLayout;
         if (this.mHeaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var4 = null;
         }

         if (var4.getChildCount() > var2) {
            var4 = this.mHeaderLayout;
            if (this.mHeaderLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var4 = null;
            }

            var4.removeViewAt(var2);
            var4 = this.mHeaderLayout;
            if (this.mHeaderLayout == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var4 = null;
            }

            var4.addView(var1, var2);
            return var2;
         }
      }

      return this.addHeaderView(var1, var2, var3);
   }

   public open fun setList(list: Collection<Any>?) {
      var var2: Boolean = false;
      if (var1 != this.data) {
         label32: {
            this.data.clear();
            if (var1 != null) {
               var2 = false;
               if (!var1.isEmpty()) {
                  break label32;
               }
            }

            var2 = true;
         }

         if (!var2) {
            this.data.addAll(var1);
         }
      } else {
         if (var1 == null || var1.isEmpty()) {
            var2 = true;
         }

         if (!var2) {
            var var5: ArrayList = new ArrayList(var1);
            this.data.clear();
            this.data.addAll(var5);
         } else {
            this.data.clear();
         }
      }

      if (this.mLoadMoreModule != null) {
         this.mLoadMoreModule.reset$com_github_CymChad_brvah();
      }

      this.mLastPosition = -1;
      this.notifyDataSetChanged();
      if (this.mLoadMoreModule != null) {
         this.mLoadMoreModule.checkDisableLoadMoreIfNotFullPage();
      }
   }

   @Deprecated(message = "Please use setNewInstance(), This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "setNewInstance(data)", imports = []))
   public open fun setNewData(data: MutableList<Any>?) {
      this.setNewInstance(var1);
   }

   public open fun setNewInstance(list: MutableList<Any>?) {
      if (var1 != this.data) {
         var var2: java.util.List = var1;
         if (var1 == null) {
            var2 = new ArrayList();
         }

         this.data = var2;
         if (this.mLoadMoreModule != null) {
            this.mLoadMoreModule.reset$com_github_CymChad_brvah();
         }

         this.mLastPosition = -1;
         this.notifyDataSetChanged();
         if (this.mLoadMoreModule != null) {
            this.mLoadMoreModule.checkDisableLoadMoreIfNotFullPage();
         }
      }
   }

   protected open fun setOnItemChildClick(v: View, position: Int) {
      if (this.mOnItemChildClickListener != null) {
         this.mOnItemChildClickListener.onItemChildClick(this, var1, var2);
      }
   }

   public fun setOnItemChildClickListener(listener: OnItemChildClickListener?) {
      this.mOnItemChildClickListener = var1;
   }

   protected open fun setOnItemChildLongClick(v: View, position: Int): Boolean {
      var var3: Boolean;
      if (this.mOnItemChildLongClickListener == null) {
         var3 = false;
      } else {
         var3 = this.mOnItemChildLongClickListener.onItemChildLongClick(this, var1, var2);
      }

      return var3;
   }

   public fun setOnItemChildLongClickListener(listener: OnItemChildLongClickListener?) {
      this.mOnItemChildLongClickListener = var1;
   }

   protected open fun setOnItemClick(v: View, position: Int) {
      if (this.mOnItemClickListener != null) {
         this.mOnItemClickListener.onItemClick(this, var1, var2);
      }
   }

   public fun setOnItemClickListener(listener: OnItemClickListener?) {
      this.mOnItemClickListener = var1;
   }

   protected open fun setOnItemLongClick(v: View, position: Int): Boolean {
      var var3: Boolean;
      if (this.mOnItemLongClickListener == null) {
         var3 = false;
      } else {
         var3 = this.mOnItemLongClickListener.onItemLongClick(this, var1, var2);
      }

      return var3;
   }

   public fun setOnItemLongClickListener(listener: OnItemLongClickListener?) {
      this.mOnItemLongClickListener = var1;
   }

   protected open fun startAnim(anim: Animator, index: Int) {
      var1.start();
   }

   enum class AnimationType {
      @JvmStatic
      AlphaIn,
      @JvmStatic
      ScaleIn,
      @JvmStatic
      SlideInBottom,
      @JvmStatic
      SlideInLeft,
      @JvmStatic
      SlideInRight;
      @JvmStatic
      private BaseQuickAdapter.AnimationType[] $VALUES = $values();

   }

   companion object Companion private constructor() {
      public const val EMPTY_VIEW: Int
      public const val FOOTER_VIEW: Int
      public const val HEADER_VIEW: Int
      public const val LOAD_MORE_VIEW: Int

   }
}
