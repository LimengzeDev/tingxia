package com.listendown.music.ui.ai_music

import android.os.Parcel
import android.os.Parcelable
import android.os.Parcelable.Creator
import com.nmmedit.protect.NativeUtil
import org.litepal.crud.LitePalSupport

data class MusicTaskCompletedModel(audioUrl: String,
      code: Int,
      duration: Double,
      imageUrl: String,
      model: String,
      msg: String,
      prompt: String,
      tags: String,
      taskId: String,
      title: String
   )
   : LitePalSupport,
   Parcelable {
   @JvmStatic
   public MusicTaskCompletedModel.CREATOR CREATOR = new MusicTaskCompletedModel.CREATOR(null);

   public final var audioUrl: String
   public final var code: Int
      internal set
   public final var duration: Double
      internal set
   public final var imageUrl: String
   public final var model: String
      internal set
   public final var msg: String
      internal set
   public final var prompt: String
      internal set
   public final var tags: String
      internal set
   public final var taskId: String
   public final var time: Long
      internal set
   public final var title: String
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(85);
   }

   init {
      this.audioUrl = var1;
      this.code = var2;
      this.duration = var3;
      this.imageUrl = var5;
      this.model = var6;
      this.msg = var7;
      this.prompt = var8;
      this.tags = var9;
      this.taskId = var10;
      this.title = var11;
      this.time = System.currentTimeMillis();
   }

   public operator fun component1(): String {
   }

   public operator fun component10(): String {
   }

   public operator fun component2(): Int {
   }

   public operator fun component3(): Double {
   }

   public operator fun component4(): String {
   }

   public operator fun component5(): String {
   }

   public operator fun component6(): String {
   }

   public operator fun component7(): String {
   }

   public operator fun component8(): String {
   }

   public operator fun component9(): String {
   }

   public fun copy(
      audioUrl: String,
      code: Int,
      duration: Double,
      imageUrl: String,
      model: String,
      msg: String,
      prompt: String,
      tags: String,
      taskId: String,
      title: String
   ): MusicTaskCompletedModel {
   }

   public open fun describeContents(): Int {
   }

   public open operator fun equals(other: Any?): Boolean {
   }

   public open fun hashCode(): Int {
   }

   public fun saveCompletedMusicTask(): Boolean {
   }

   public fun saveOrUpdateCompletedTask(): Boolean {
   }

   public open fun toString(): String {
   }

   public open fun writeToParcel(parcel: Parcel, flags: Int) {
   }

   companion object CREATOR private constructor() : Creator<MusicTaskCompletedModel> {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(929);
      }


      public open fun createFromParcel(parcel: Parcel): MusicTaskCompletedModel {
      }

      public fun deleteByTaskId(taskId: String): Int {
      }

      public fun findAllOrderByLatestTime(): List<MusicTaskCompletedModel> {
      }

      public fun findByTaskId(taskId: String): MusicTaskCompletedModel? {
      }

      public open fun newArray(size: Int): Array<MusicTaskCompletedModel?> {
      }
   }
}
