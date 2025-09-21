package com.listendown.music.ui.ai_music

import com.nmmedit.protect.NativeUtil
import java.io.Serializable

data class MusicSquareData(id: Int,
      uid: Int,
      taskId: String,
      title: String,
      tags: String,
      prompt: String,
      audioUrl: String,
      imageUrl: String,
      status: Int,
      downnum: Int,
      zan: Int,
      xzan: Int,
      bo: Int,
      addtime: String,
      mv: String,
      nickname: String,
      actiontime: Long,
      mver: String,
      progress: Int
   ) :
   Serializable {
   public final val actiontime: Long
   public final val addtime: String
   public final val audioUrl: String
   public final var bo: Int
      internal set
   public final var downnum: Int
      internal set
   public final val id: Int
   public final val imageUrl: String
   public final val mv: String
   public final val mver: String
   public final val nickname: String
   public final val progress: Int
   public final val prompt: String
   public final val status: Int
   public final val tags: String
   public final val taskId: String
   public final val title: String
   public final val uid: Int
   public final val xzan: Int
   public final var zan: Int
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(612);
   }

   init {
      this.id = var1;
      this.uid = var2;
      this.taskId = var3;
      this.title = var4;
      this.tags = var5;
      this.prompt = var6;
      this.audioUrl = var7;
      this.imageUrl = var8;
      this.status = var9;
      this.downnum = var10;
      this.zan = var11;
      this.xzan = var12;
      this.bo = var13;
      this.addtime = var14;
      this.mv = var15;
      this.nickname = var16;
      this.actiontime = var17;
      this.mver = var19;
      this.progress = var20;
   }

   public operator fun component1(): Int {
   }

   public operator fun component10(): Int {
   }

   public operator fun component11(): Int {
   }

   public operator fun component12(): Int {
   }

   public operator fun component13(): Int {
   }

   public operator fun component14(): String {
   }

   public operator fun component15(): String {
   }

   public operator fun component16(): String {
   }

   public operator fun component17(): Long {
   }

   public operator fun component18(): String {
   }

   public operator fun component19(): Int {
   }

   public operator fun component2(): Int {
   }

   public operator fun component3(): String {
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

   public operator fun component9(): Int {
   }

   public fun copy(
      id: Int,
      uid: Int,
      taskId: String,
      title: String,
      tags: String,
      prompt: String,
      audioUrl: String,
      imageUrl: String,
      status: Int,
      downnum: Int,
      zan: Int,
      xzan: Int,
      bo: Int,
      addtime: String,
      mv: String,
      nickname: String,
      actiontime: Long,
      mver: String,
      progress: Int
   ): MusicSquareData {
   }

   public override operator fun equals(other: Any?): Boolean {
   }

   public override fun hashCode(): Int {
   }

   public override fun toString(): String {
   }
}
