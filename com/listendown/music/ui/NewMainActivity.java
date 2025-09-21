package com.listendown.music.ui

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.listendown.music.plus.databinding.ActivityNewMainBinding
import com.listendown.music.ui.ai_music.AiCreateMusicHomeFragment
import com.listendown.music.ui.base.MusicBaseActivity
import com.listendown.music.ui.fragment.HomeFragment
import com.nmmedit.protect.NativeUtil
import com.one.security.http.entity.ResponseData
import kotlin.jvm.functions.Function0

class NewMainActivity : MusicBaseActivity {
   @JvmStatic
   public NewMainActivity.Companion Companion = new NewMainActivity.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "NewMainActivity";

   private final val aiCreateMusicHomeFragment: AiCreateMusicHomeFragment
      private final get() {
      }

   private final val binding: ActivityNewMainBinding by LazyKt.lazy((new Function0<ActivityNewMainBinding>(this) {
      final NewMainActivity this$0;

      static {
         NativeUtil.classes2Init0(96);
      }

      {
         super(0);
         this.this$0 = var1;
      }

      public final native ActivityNewMainBinding invoke();
   }) as Function0)
      private final get() {
      }

   private final val homeFragment: HomeFragment by LazyKt.lazy(<unrepresentable>.INSTANCE)
      private final get() {
      }

   private final var isClickAiMusic: Boolean
   private final var mCurrentFragment: Fragment?
   private final var startValues: String

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(179);
   }


   private fun adjustIcon(index: Int) {
   }

   private fun getStartValues() {
   }

   private fun initHost() {
   }

   private fun initOneHttp() {
   }

   @JvmStatic
   fun `initOneHttp$lambda-8`(var0: NewMainActivity)

   @JvmStatic
   fun `initOneHttp$lambda-8$lambda-7`(var0: NewMainActivity)

   private fun initUpDate() {
   }

   @JvmStatic
   fun `initUpDate$lambda-9`(var0: NewMainActivity, var1: Boolean, var2: ResponseData)

   private fun isIgnoringBatteryOptimizations() {
   }

   @JvmStatic
   fun `isIgnoringBatteryOptimizations$lambda-6`(var0: NewMainActivity)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: View, var1: WindowInsetsCompat): WindowInsetsCompat

   @JvmStatic
   fun `onCreate$lambda-1`(var0: NewMainActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-2`(var0: NewMainActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-3`(var0: NewMainActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-4`(var0: NewMainActivity, var1: View)

   private fun startFragmentAdd(fragment: Fragment) {
   }

   private fun startValuesPlay() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   protected open fun onResume() {
   }

   companion object Companion private constructor() {
      private const val TAG: String

   }
}
