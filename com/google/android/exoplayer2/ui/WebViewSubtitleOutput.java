package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout.Alignment;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.Output {
   private static final float CSS_LINE_HEIGHT = 1.2F;
   private static final String DEFAULT_BACKGROUND_CSS_CLASS = "default_bg";
   private float bottomPaddingFraction;
   private final CanvasSubtitleOutput canvasSubtitleOutput;
   private float defaultTextSize;
   private int defaultTextSizeType;
   private CaptionStyleCompat style;
   private List<Cue> textCues = Collections.emptyList();
   private final WebView webView;

   public WebViewSubtitleOutput(Context var1) {
      this(var1, null);
   }

   public WebViewSubtitleOutput(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.style = CaptionStyleCompat.DEFAULT;
      this.defaultTextSize = 0.0533F;
      this.defaultTextSizeType = 0;
      this.bottomPaddingFraction = 0.08F;
      CanvasSubtitleOutput var3 = new CanvasSubtitleOutput(var1, var2);
      this.canvasSubtitleOutput = var3;
      WebView var4 = new WebView(this, var1, var2) {
         public boolean onTouchEvent(MotionEvent var1) {
            super.onTouchEvent(var1);
            return false;
         }

         public boolean performClick() {
            super.performClick();
            return false;
         }
      };
      this.webView = var4;
      var4.setBackgroundColor(0);
      this.addView(var3);
      this.addView(var4);
   }

   private static int anchorTypeToTranslatePercent(int var0) {
      if (var0 != 1) {
         return var0 != 2 ? 0 : -100;
      } else {
         return -50;
      }
   }

   private static String convertAlignmentToCss(Alignment var0) {
      if (var0 == null) {
         return "center";
      } else {
         int var1 = <unrepresentable>.$SwitchMap$android$text$Layout$Alignment[var0.ordinal()];
         if (var1 != 1) {
            return var1 != 2 ? "center" : "end";
         } else {
            return "start";
         }
      }
   }

   private static String convertCaptionStyleToCssTextShadow(CaptionStyleCompat var0) {
      int var1 = var0.edgeType;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               return var1 != 4 ? "unset" : Util.formatInvariant("-0.05em -0.05em 0.15em %s", HtmlUtils.toCssRgba(var0.edgeColor));
            } else {
               return Util.formatInvariant("0.06em 0.08em 0.15em %s", HtmlUtils.toCssRgba(var0.edgeColor));
            }
         } else {
            return Util.formatInvariant("0.1em 0.12em 0.15em %s", HtmlUtils.toCssRgba(var0.edgeColor));
         }
      } else {
         return Util.formatInvariant("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", HtmlUtils.toCssRgba(var0.edgeColor));
      }
   }

   private String convertTextSizeToCss(int var1, float var2) {
      var2 = SubtitleViewUtils.resolveTextSize(var1, var2, this.getHeight(), this.getHeight() - this.getPaddingTop() - this.getPaddingBottom());
      return var2 == -Float.MAX_VALUE ? "unset" : Util.formatInvariant("%.2fpx", var2 / this.getContext().getResources().getDisplayMetrics().density);
   }

   private static String convertVerticalTypeToCss(int var0) {
      if (var0 != 1) {
         return var0 != 2 ? "horizontal-tb" : "vertical-lr";
      } else {
         return "vertical-rl";
      }
   }

   private static String getBlockShearTransformFunction(Cue var0) {
      if (var0.shearDegrees == 0.0F) {
         return "";
      } else {
         String var1;
         if (var0.verticalType != 2 && var0.verticalType != 1) {
            var1 = "skewX";
         } else {
            var1 = "skewY";
         }

         return Util.formatInvariant("%s(%.2fdeg)", var1, var0.shearDegrees);
      }
   }

   private void updateWebView() {
      StringBuilder var16 = new StringBuilder();
      var16.append(
         Util.formatInvariant(
            "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>",
            HtmlUtils.toCssRgba(this.style.foregroundColor),
            this.convertTextSizeToCss(this.defaultTextSizeType, this.defaultTextSize),
            1.2F,
            convertCaptionStyleToCssTextShadow(this.style)
         )
      );
      HashMap var15 = new HashMap();
      var15.put(
         HtmlUtils.cssAllClassDescendantsSelector("default_bg"), Util.formatInvariant("background-color:%s;", HtmlUtils.toCssRgba(this.style.backgroundColor))
      );

      for (int var3 = 0; var3 < this.textCues.size(); var3++) {
         Cue var17 = this.textCues.get(var3);
         float var1;
         if (var17.position != -Float.MAX_VALUE) {
            var1 = var17.position * 100.0F;
         } else {
            var1 = 50.0F;
         }

         int var2;
         int var4;
         boolean var5;
         String var9;
         label103: {
            var4 = anchorTypeToTranslatePercent(var17.positionAnchor);
            String var8;
            if (var17.line != -Float.MAX_VALUE) {
               if (var17.lineType != 1) {
                  var8 = Util.formatInvariant("%.2f%%", var17.line * 100.0F);
                  if (var17.verticalType == 1) {
                     var2 = -anchorTypeToTranslatePercent(var17.lineAnchor);
                  } else {
                     var2 = anchorTypeToTranslatePercent(var17.lineAnchor);
                  }
               } else {
                  if (!(var17.line >= 0.0F)) {
                     var9 = Util.formatInvariant("%.2fem", (-var17.line - 1.0F) * 1.2F);
                     var2 = 0;
                     var5 = 1;
                     break label103;
                  }

                  var8 = Util.formatInvariant("%.2fem", var17.line * 1.2F);
                  var2 = 0;
               }
            } else {
               var8 = Util.formatInvariant("%.2f%%", (1.0F - this.bottomPaddingFraction) * 100.0F);
               var2 = -100;
            }

            var5 = 0;
            var9 = var8;
         }

         String var10;
         if (var17.size != -Float.MAX_VALUE) {
            var10 = Util.formatInvariant("%.2f%%", var17.size * 100.0F);
         } else {
            var10 = "fit-content";
         }

         String var19 = convertAlignmentToCss(var17.textAlignment);
         String var20 = convertVerticalTypeToCss(var17.verticalType);
         String var18 = this.convertTextSizeToCss(var17.textSizeType, var17.textSize);
         int var6;
         if (var17.windowColorSet) {
            var6 = var17.windowColor;
         } else {
            var6 = this.style.windowColor;
         }

         String var21;
         String var26;
         String var30;
         label95: {
            label94: {
               var21 = HtmlUtils.toCssRgba(var6);
               var6 = var17.verticalType;
               var30 = "right";
               String var12 = "left";
               var26 = "top";
               if (var6 != 1) {
                  if (var6 != 2) {
                     var30 = var12;
                     if (var5) {
                        var26 = "bottom";
                        var30 = var12;
                     }
                     break label95;
                  }

                  if (var5) {
                     var26 = var30;
                     break label94;
                  }
               } else {
                  var26 = var30;
                  if (!var5) {
                     break label94;
                  }
               }

               var26 = "left";
            }

            var30 = "top";
         }

         String var31;
         if (var17.verticalType != 2 && var17.verticalType != 1) {
            var31 = "width";
            var5 = var2;
         } else {
            var31 = "height";
            var5 = var4;
            var4 = var2;
         }

         SpannedToHtmlConverter.HtmlAndCss var14 = SpannedToHtmlConverter.convert(var17.text, this.getContext().getResources().getDisplayMetrics().density);

         for (String var23 : var15.keySet()) {
            String var22 = (String)var15.put(var23, (String)var15.get(var23));
            boolean var7;
            if (var22 != null && !var22.equals(var15.get(var23))) {
               var7 = false;
            } else {
               var7 = true;
            }

            Assertions.checkState(var7);
         }

         var16.append(
            Util.formatInvariant(
               "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>",
               var3,
               var30,
               var1,
               var26,
               var9,
               var31,
               var10,
               var19,
               var20,
               var18,
               var21,
               var4,
               var5,
               getBlockShearTransformFunction(var17)
            )
         );
         var16.append(Util.formatInvariant("<span class='%s'>", "default_bg"));
         if (var17.multiRowAlignment != null) {
            var16.append(Util.formatInvariant("<span style='display:inline-block; text-align:%s;'>", convertAlignmentToCss(var17.multiRowAlignment)));
            var16.append(var14.html);
            var16.append("</span>");
         } else {
            var16.append(var14.html);
         }

         var16.append("</span>");
         var16.append("</div>");
      }

      var16.append("</div></body></html>");
      StringBuilder var29 = new StringBuilder();
      var29.append("<html><head><style>");

      for (String var27 : var15.keySet()) {
         var29.append(var27);
         var29.append("{");
         var29.append((String)var15.get(var27));
         var29.append("}");
      }

      var29.append("</style></head>");
      var16.insert(0, var29.toString());
      this.webView.loadData(Base64.encodeToString(var16.toString().getBytes(Charsets.UTF_8), 1), "text/html", "base64");
   }

   public void destroy() {
      this.webView.destroy();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (var1 && !this.textCues.isEmpty()) {
         this.updateWebView();
      }
   }

   @Override
   public void update(List<Cue> var1, CaptionStyleCompat var2, float var3, int var4, float var5) {
      this.style = var2;
      this.defaultTextSize = var3;
      this.defaultTextSizeType = var4;
      this.bottomPaddingFraction = var5;
      ArrayList var9 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (int var6 = 0; var6 < var1.size(); var6++) {
         Cue var8 = (Cue)var1.get(var6);
         if (var8.bitmap != null) {
            var9.add(var8);
         } else {
            var7.add(var8);
         }
      }

      if (!this.textCues.isEmpty() || !var7.isEmpty()) {
         this.textCues = var7;
         this.updateWebView();
      }

      this.canvasSubtitleOutput.update(var9, var2, var3, var4, var5);
      this.invalidate();
   }
}
