package com.listendown.music.utils;

import com.listendown.music.entity.music.LocalMusic;
import com.nmmedit.protect.NativeUtil;
import org.jaudiotagger.audio.mp3.MP3File;

public class LocalMusicUtil {
   private static final String ALBUM_KEY = "TALB";
   private static final String ARTIST_KEY = "TPE1";
   private static final String SONG_NAME_KEY = "TIT2";

   static {
      NativeUtil.classes2Init0(918);
   }

   public static native long getAudioFileVoiceTime(String var0);

   private static native String getInfoFromFrameMap(MP3File var0, String var1) throws Exception;

   public static native LocalMusic getMusicInfo(String var0);

   private static native String reg(String var0);
}
