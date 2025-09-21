package com.listendown.music.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.listendown.music.plus.databinding.FragmentHomeBinding
import com.listendown.music.ui.base.BaseFragment
import com.nmmedit.protect.NativeUtil
import kotlin.jvm.functions.Function0

class HomeFragment : BaseFragment {
   @JvmStatic
   public HomeFragment.Companion Companion = new HomeFragment.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "HomeFragment";

   private final val binding: FragmentHomeBinding by LazyKt.lazy((new Function0<FragmentHomeBinding>(this) {
      final HomeFragment this$0;

      static {
         NativeUtil.classes2Init0(146);
      }

      {
         super(0);
         this.this$0 = var1;
      }

      public final native FragmentHomeBinding invoke();
   }) as Function0)
      private final get() {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(230);
   }


   private fun initBanner() {
   }

   @JvmStatic
   fun `initBanner$lambda-10`(var0: HomeFragment, var1: Any, var2: Int)

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-0`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-1`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-2`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-3`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-4`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-5`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-6`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-7`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-8`(var0: HomeFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-9`(var0: View): Boolean

   public override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
   }

   companion object Companion private constructor() {
      private const val TAG: String

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(261);
      }


      public fun newInstance(): HomeFragment {
      }
   }
}
