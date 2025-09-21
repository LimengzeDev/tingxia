package com.listendown.music.ui.ai_music

import android.content.Context
import android.view.View
import com.hjq.shape.view.ShapeTextView
import com.nmmedit.protect.NativeUtil
import kotlin.jvm.functions.Function2

object AiCreateMusicHelper private constructor() {
   @JvmStatic
   public AiCreateMusicHelper INSTANCE = new AiCreateMusicHelper();

   public final val musictagJSON: String =
      "{\n  \"data\": {\n    \"list\": [\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Bluegrass(草莓乐)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Country(多村音乐)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Dubstep(配音步)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Ambient(环境音)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Folk(民谣)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Afro-Cuban(阿弗罗-古巴)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"House(浩室音乐)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Drum'n'bass(鼓与贝斯)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Synthwave(合成波)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"High-NRG(高能量)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Techno(技术音乐)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Trap(陷阱音乐)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Bebop(比博普)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Dub(配音)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Reggae(雷鬼)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Reggaeton(雷盖顿)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Afrobeat(非洲节奏)\"\n      },\n      {\n        \"scene\": \"普通\",\n        \"text\": \"Forró(弗约罗)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Dance Pop(流行舞曲)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Synthpop(合成流行)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Forró(弗约罗)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Kpop(韩流音乐)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Jpop(日流音乐)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Pop Rock(流行摇滚)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Pop(流行音乐)\"\n      },\n      {\n        \"scene\": \"流行\",\n        \"text\": \"Chinese pop(中国流行音乐)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Classic Rock(经典摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Blues Rock(布鲁斯摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Emo(情绪)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Glam Rock(华丽摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Indie(独立音乐)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Industrial Rock(工业摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Punk(朋克摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Rock(摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Skate Rock(滑板摇滚)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Skatecore(滑板核)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Jazz(爵士)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Latin Jazz(拉丁爵士)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Bossa Nova(波萨诺瓦)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Reggae(雷鬼)\"\n      },\n      {\n        \"scene\": \"摇滚\",\n        \"text\": \"Afrobeat(非洲节奏)\"\n      },\n      {\n        \"scene\": \"蓝调\",\n        \"text\": \"Gospel(福音)\"\n      },\n      {\n        \"scene\": \"蓝调\",\n        \"text\": \"RnB(节奏蓝调)\"\n      },\n      {\n        \"scene\": \"蓝调\",\n        \"text\": \"Soul(灵魂乐)\"\n      },\n      {\n        \"scene\": \"蓝调\",\n        \"text\": \"Reggae(雷鬼)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Disco Funk(迪斯科放克)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"EDM(电子舞曲)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Electro(电子)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Trance(迷幻舞曲)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Disco(迪斯科)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Electronic(电子音乐)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"IDM(智能舞曲)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Salsa(萨尔萨舞)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Reggaeton(雷盖顿)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Tango(探戈)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Dancehall(舞厅)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Cabaret(歌舞表演)\"\n      },\n      {\n        \"scene\": \"舞曲\",\n        \"text\": \"Bangra(班格拉舞)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Deathcore(死亡核)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Death Metal(死亡金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Festive Heavy Metal(节日重金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Heavy Metal(重金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Black Metal(黑金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Nu Metal(新金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Power Metal(力量金属)\"\n      },\n      {\n        \"scene\": \"金属\",\n        \"text\": \"Metalcore(金属核)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Progressive(进步)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Aggressive(激进)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Banger(热门曲目)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Power(力量)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Stomp(重踏)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Stadium(体育场)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Broadway(百老汇)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Lounge(酒吧歌手)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Operatic(歌剧式的)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Vegas(拉斯维加斯风格)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Storytelling(讲故事)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Torch-Lounge(酒吧歌曲)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Theatrical(戏剧性的)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Mysterious(神秘)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Troubadour(吟游诗人)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Ethereal(虚幻)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Majestic(雄伟)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Ambient(环境音乐)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Cinematic(电影)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Slow(缓慢)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Sparse(稀疏)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Glam(华丽)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Glitter(闪耀)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Groovy(悠扬)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Grooveout(活力爆发)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Ambient(环境音乐)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Chillwave(轻松浪潮)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Intimate(亲密)\"\n      },\n      {\n        \"scene\": \"其他\",\n        \"text\": \"Carnival(嘉年华)\"\n      }\n    ]\n  }\n}\n"

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(922);
   }


   @JvmStatic
   fun `newItemView$lambda-4$lambda-3`(var0: ShapeTextView, var1: java.util.List, var2: Function2, var3: View)

   public fun download(
      context: Context,
      taskId: String,
      url: String,
      fileDir: String,
      fileName: String,
      toast: Boolean,
      autoDown: Boolean,
      onDownloadComplete: ((String) -> Unit)?
   ) {
   }

   public fun getTag(scene: String?): Map<String, List<com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag>> {
   }

   public fun itemClick(view: ShapeTextView, selectedList: MutableList<String>, onClick: (String, Boolean) -> Unit) {
   }

   public fun newItemView(context: Context, text: String, selectedList: MutableList<String>, onClick: (String, Boolean) -> Unit): ShapeTextView {
   }

   object Http private constructor() {
      @JvmStatic
      public AiCreateMusicHelper.Http INSTANCE = new AiCreateMusicHelper.Http();

   }

   data class MusicTag(scene: String, text: String) {
      public final val scene: String
      public final val text: String

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(925);
      }

      init {
         this.scene = var1;
         this.text = var2;
      }

      public operator fun component1(): String {
      }

      public operator fun component2(): String {
      }

      public fun copy(scene: String, text: String): com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag {
      }

      public override operator fun equals(other: Any?): Boolean {
      }

      public override fun hashCode(): Int {
      }

      public override fun toString(): String {
      }
   }

   data class MusicTagData(list: List<com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag>) {
      public final val list: List<com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag>

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(229);
      }

      init {
         this.list = var1;
      }

      public operator fun component1(): List<com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag> {
      }

      public fun copy(list: List<com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTag>): com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagData {
      }

      public override operator fun equals(other: Any?): Boolean {
      }

      public override fun hashCode(): Int {
      }

      public override fun toString(): String {
      }
   }

   data class MusicTagResponse(data: com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagData) {
      public final val data: com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagData

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(346);
      }

      init {
         this.data = var1;
      }

      public operator fun component1(): com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagData {
      }

      public fun copy(data: com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagData): com.listendown.music.ui.ai_music.AiCreateMusicHelper.MusicTagResponse {
      }

      public override operator fun equals(other: Any?): Boolean {
      }

      public override fun hashCode(): Int {
      }

      public override fun toString(): String {
      }
   }
}
