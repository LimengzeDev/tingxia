package com.google.android.exoplayer2.text.span;

public final class RubySpan implements LanguageFeatureSpan {
   public final int position;
   public final String rubyText;

   public RubySpan(String var1, int var2) {
      this.rubyText = var1;
      this.position = var2;
   }
}
