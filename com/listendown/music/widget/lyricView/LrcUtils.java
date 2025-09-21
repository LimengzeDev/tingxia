package com.listendown.music.widget.lyricView;

import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.util.List;
import java.util.regex.Pattern;

class LrcUtils {
   private static final Pattern PATTERN_LINE = Pattern.compile("((\\[\\d\\d:\\d\\d\\.\\d{2,3}\\])+)(.+)");
   private static final Pattern PATTERN_TIME = Pattern.compile("\\[(\\d\\d):(\\d\\d)\\.(\\d{2,3})\\]");

   static {
      NativeUtil.classes2Init0(1008);
   }

   static native String formatTime(long var0);

   static native String getContentFromNetwork(String var0, String var1);

   private static native List<LrcEntry> parseLine(String var0);

   private static native List<LrcEntry> parseLrc(File var0);

   private static native List<LrcEntry> parseLrc(String var0);

   static native List<LrcEntry> parseLrc(File[] var0);

   static native List<LrcEntry> parseLrc(String[] var0);

   static native void resetDurationScale();
}
