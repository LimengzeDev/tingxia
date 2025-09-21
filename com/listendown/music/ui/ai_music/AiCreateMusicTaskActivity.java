package com.listendown.music.ui.ai_music

import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import com.chad.library.adapter.base.BaseQuickAdapter
import com.listendown.music.plus.databinding.ActivityAiCreateMusicTaskBinding
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList
import kotlin.jvm.functions.Function0

class AiCreateMusicTaskActivity : AiCreateMusicBaseActivity {
   @JvmStatic
   public AiCreateMusicTaskActivity.Companion Companion = new AiCreateMusicTaskActivity.Companion(null);

   public final val adapter: MusicTaskCompletedAdapter
      public final get() {
      }

   private final val binding: ActivityAiCreateMusicTaskBinding by LazyKt.lazy((new Function0<ActivityAiCreateMusicTaskBinding>(this) {
      final AiCreateMusicTaskActivity this$0;

      static {
         NativeUtil.classes2Init0(223);
      }

      {
         super(0);
         this.this$0 = var1;
      }

      public final native ActivityAiCreateMusicTaskBinding invoke();
   }) as Function0)
      private final get() {
      }

   public final val failureMsgList: MutableList<String> = (new ArrayList()) as java.util.List
   public final var taskFailureCount: Int
      internal set
   public final var taskFinishCount: Int
      internal set
   public final var taskIdList: ArrayList<String>?
      internal set
   public final var taskSuccessCount: Int
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(1017);
   }


   private fun getMusicStatus(taskId: String) {
   }

   @JvmStatic
   fun `onBackPressed$lambda-12$lambda-10`(var0: AiCreateMusicTaskActivity, var1: DialogInterface, var2: Int)

   @JvmStatic
   fun `onBackPressed$lambda-12$lambda-11`(var0: DialogInterface, var1: Int)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: AiCreateMusicTaskActivity)

   @JvmStatic
   fun `onCreate$lambda-1`(var0: AiCreateMusicTaskActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-4$lambda-3`(var0: AiCreateMusicTaskActivity, var1: BaseQuickAdapter, var2: View, var3: Int)

   private fun restitutionConut() {
   }

   private fun setState(text: String) {
   }

   private fun showDataLayout() {
   }

   @JvmStatic
   fun `showDataLayout$lambda-7`(var0: AiCreateMusicTaskActivity)

   private fun showErrorLayout() {
   }

   @JvmStatic
   fun `showErrorLayout$lambda-8`(var0: AiCreateMusicTaskActivity)

   private fun showLoadingLayout() {
   }

   @JvmStatic
   fun `showLoadingLayout$lambda-6`(var0: AiCreateMusicTaskActivity)

   @JvmStatic
   fun test(var0: Context)

   public open fun onBackPressed() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(669);
      }


      public fun start(context: Context, taskIdList: List<String>) {
      }

      public fun test(context: Context) {
      }
   }
}
