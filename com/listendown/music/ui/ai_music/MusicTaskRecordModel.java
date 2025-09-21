package com.listendown.music.ui.ai_music

import com.nmmedit.protect.NativeUtil
import org.litepal.crud.LitePalSupport

data class MusicTaskRecordModel(advancedModel: Boolean, paramJson: String, taskIdJson: String, time: Long) : LitePalSupport {
   @JvmStatic
   public MusicTaskRecordModel.Companion Companion = new MusicTaskRecordModel.Companion(null);

   public final val advancedModel: Boolean
   public final val id: Long
   public final val paramJson: String
   public final val taskId: List<String>
      public final get() {
      }

   public final var taskIdJson: String
      internal set
   public final val time: Long

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(3);
   }

   init {
      this.advancedModel = var1;
      this.paramJson = var2;
      this.taskIdJson = var3;
      this.time = var4;
   }

   public operator fun component1(): Boolean {
   }

   public operator fun component2(): String {
   }

   public operator fun component3(): String {
   }

   public operator fun component4(): Long {
   }

   public fun copy(advancedModel: Boolean, paramJson: String, taskIdJson: String, time: Long): MusicTaskRecordModel {
   }

   public open operator fun equals(other: Any?): Boolean {
   }

   public open fun hashCode(): Int {
   }

   public fun saveMusicTask(): Boolean {
   }

   public fun setTaskId(taskIdList: List<String>) {
   }

   public open fun toString(): String {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(383);
      }


      public fun deleteByTaskIds(taskId: String): Int {
      }

      public fun deleteByTaskIds(taskIdList: List<String>): Int {
      }

      public fun findAllOrderByLatestTime(): List<MusicTaskRecordModel> {
      }

      public fun findLatestModel(): MusicTaskRecordModel? {
      }
   }
}
