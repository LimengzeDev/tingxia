package com.listendown.music.utils;

import com.nmmedit.protect.NativeUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexMatch {
   private Matcher matcher = null;
   private Pattern pattern = null;

   static {
      NativeUtil.classes2Init0(340);
   }

   public RegexMatch(String var1, boolean var2, boolean var3) {
      if (var2 && var3) {
         this.pattern = Pattern.compile(var1, 10);
      } else if (!var2 && !var3) {
         this.pattern = Pattern.compile(var1);
      } else if (var2 && !var3) {
         this.pattern = Pattern.compile(var1, 2);
      } else if (!var2 && var3) {
         this.pattern = Pattern.compile(var1, 8);
      }
   }

   public native String ReplaceAll(String var1);

   public native int getEnd();

   public native int getGroupCount();

   public native String getGroupText(int var1);

   public native String getMatchText();

   public native int getStart();

   public native boolean isNextOne();

   public native String[] regexMatch(String var1, String var2);

   public native void start(String var1);
}
