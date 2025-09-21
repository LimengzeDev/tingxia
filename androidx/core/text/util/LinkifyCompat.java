package androidx.core.text.util;

import android.os.Build.VERSION;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.text.util.Linkify.MatchFilter;
import android.text.util.Linkify.TransformFilter;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.util.PatternsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LinkifyCompat {
   private static final Comparator<LinkifyCompat.LinkSpec> COMPARATOR = new Comparator<LinkifyCompat.LinkSpec>() {
      public int compare(LinkifyCompat.LinkSpec var1, LinkifyCompat.LinkSpec var2) {
         if (var1.start < var2.start) {
            return -1;
         } else if (var1.start > var2.start) {
            return 1;
         } else if (var1.end < var2.end) {
            return 1;
         } else {
            return var1.end > var2.end ? -1 : 0;
         }
      }
   };
   private static final String[] EMPTY_STRING = new String[0];

   private LinkifyCompat() {
   }

   private static void addLinkMovementMethod(TextView var0) {
      if (!(var0.getMovementMethod() instanceof LinkMovementMethod) && var0.getLinksClickable()) {
         var0.setMovementMethod(LinkMovementMethod.getInstance());
      }
   }

   public static void addLinks(TextView var0, Pattern var1, String var2) {
      if (shouldAddLinksFallbackToFramework()) {
         Linkify.addLinks(var0, var1, var2);
      } else {
         addLinks(var0, var1, var2, null, null, null);
      }
   }

   public static void addLinks(TextView var0, Pattern var1, String var2, MatchFilter var3, TransformFilter var4) {
      if (shouldAddLinksFallbackToFramework()) {
         Linkify.addLinks(var0, var1, var2, var3, var4);
      } else {
         addLinks(var0, var1, var2, null, var3, var4);
      }
   }

   public static void addLinks(TextView var0, Pattern var1, String var2, String[] var3, MatchFilter var4, TransformFilter var5) {
      if (shouldAddLinksFallbackToFramework()) {
         Linkify.addLinks(var0, var1, var2, var3, var4, var5);
      } else {
         SpannableString var6 = SpannableString.valueOf(var0.getText());
         if (addLinks(var6, var1, var2, var3, var4, var5)) {
            var0.setText(var6);
            addLinkMovementMethod(var0);
         }
      }
   }

   public static boolean addLinks(Spannable var0, int var1) {
      if (shouldAddLinksFallbackToFramework()) {
         return Linkify.addLinks(var0, var1);
      } else if (var1 == 0) {
         return false;
      } else {
         URLSpan[] var3 = (URLSpan[])var0.getSpans(0, var0.length(), URLSpan.class);

         for (int var2 = var3.length - 1; var2 >= 0; var2--) {
            var0.removeSpan(var3[var2]);
         }

         if ((var1 & 4) != 0) {
            Linkify.addLinks(var0, 4);
         }

         ArrayList var6 = new ArrayList();
         if ((var1 & 1) != 0) {
            Pattern var4 = PatternsCompat.AUTOLINK_WEB_URL;
            MatchFilter var5 = Linkify.sUrlMatchFilter;
            gatherLinks(var6, var0, var4, new String[]{"http://", "https://", "rtsp://"}, var5, null);
         }

         if ((var1 & 2) != 0) {
            gatherLinks(var6, var0, PatternsCompat.AUTOLINK_EMAIL_ADDRESS, new String[]{"mailto:"}, null, null);
         }

         if ((var1 & 8) != 0) {
            gatherMapLinks(var6, var0);
         }

         pruneOverlaps(var6, var0);
         if (var6.size() == 0) {
            return false;
         } else {
            for (LinkifyCompat.LinkSpec var7 : var6) {
               if (var7.frameworkAddedSpan == null) {
                  applyLink(var7.url, var7.start, var7.end, var0);
               }
            }

            return true;
         }
      }
   }

   public static boolean addLinks(Spannable var0, Pattern var1, String var2) {
      return shouldAddLinksFallbackToFramework() ? Linkify.addLinks(var0, var1, var2) : addLinks(var0, var1, var2, null, null, null);
   }

   public static boolean addLinks(Spannable var0, Pattern var1, String var2, MatchFilter var3, TransformFilter var4) {
      return shouldAddLinksFallbackToFramework() ? Linkify.addLinks(var0, var1, var2, var3, var4) : addLinks(var0, var1, var2, null, var3, var4);
   }

   public static boolean addLinks(Spannable var0, Pattern var1, String var2, String[] var3, MatchFilter var4, TransformFilter var5) {
      if (shouldAddLinksFallbackToFramework()) {
         return Linkify.addLinks(var0, var1, var2, var3, var4, var5);
      } else {
         String var10 = var2;
         if (var2 == null) {
            var10 = "";
         }

         label42: {
            if (var3 != null) {
               var2 = var3;
               if (var3.length >= 1) {
                  break label42;
               }
            }

            var2 = EMPTY_STRING;
         }

         String[] var11 = new String[var2.length + 1];
         var11[0] = var10.toLowerCase(Locale.ROOT);
         int var6 = 0;

         while (var6 < var2.length) {
            String var14 = var2[var6];
            var6++;
            String var15;
            if (var14 == null) {
               var15 = "";
            } else {
               var15 = var14.toLowerCase(Locale.ROOT);
            }

            var11[var6] = var15;
         }

         Matcher var12 = var1.matcher(var0);
         boolean var8 = false;

         while (var12.find()) {
            int var7 = var12.start();
            var6 = var12.end();
            boolean var9;
            if (var4 != null) {
               var9 = var4.acceptMatch(var0, var7, var6);
            } else {
               var9 = true;
            }

            if (var9) {
               applyLink(makeUrl(var12.group(0), var11, var12, var5), var7, var6, var0);
               var8 = true;
            }
         }

         return var8;
      }
   }

   public static boolean addLinks(TextView var0, int var1) {
      if (shouldAddLinksFallbackToFramework()) {
         return Linkify.addLinks(var0, var1);
      } else if (var1 == 0) {
         return false;
      } else {
         CharSequence var2 = var0.getText();
         if (var2 instanceof Spannable) {
            if (addLinks((Spannable)var2, var1)) {
               addLinkMovementMethod(var0);
               return true;
            } else {
               return false;
            }
         } else {
            SpannableString var3 = SpannableString.valueOf(var2);
            if (addLinks(var3, var1)) {
               addLinkMovementMethod(var0);
               var0.setText(var3);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private static void applyLink(String var0, int var1, int var2, Spannable var3) {
      var3.setSpan(new URLSpan(var0), var1, var2, 33);
   }

   private static String findAddress(String var0) {
      return VERSION.SDK_INT >= 28 ? WebView.findAddress(var0) : FindAddress.findAddress(var0);
   }

   private static void gatherLinks(ArrayList<LinkifyCompat.LinkSpec> var0, Spannable var1, Pattern var2, String[] var3, MatchFilter var4, TransformFilter var5) {
      Matcher var9 = var2.matcher(var1);

      while (var9.find()) {
         int var6 = var9.start();
         int var7 = var9.end();
         if (var4 == null || var4.acceptMatch(var1, var6, var7)) {
            LinkifyCompat.LinkSpec var8 = new LinkifyCompat.LinkSpec();
            var8.url = makeUrl(var9.group(0), var3, var9, var5);
            var8.start = var6;
            var8.end = var7;
            var0.add(var8);
         }
      }
   }

   private static void gatherMapLinks(ArrayList<LinkifyCompat.LinkSpec> param0, Spannable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 04: astore 1
      // 05: bipush 0
      // 06: istore 2
      // 07: aload 1
      // 08: invokestatic androidx/core/text/util/LinkifyCompat.findAddress (Ljava/lang/String;)Ljava/lang/String;
      // 0b: astore 6
      // 0d: aload 6
      // 0f: ifnull 87
      // 12: aload 1
      // 13: aload 6
      // 15: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
      // 18: istore 4
      // 1a: iload 4
      // 1c: ifge 22
      // 1f: goto 87
      // 22: new androidx/core/text/util/LinkifyCompat$LinkSpec
      // 25: astore 5
      // 27: aload 5
      // 29: invokespecial androidx/core/text/util/LinkifyCompat$LinkSpec.<init> ()V
      // 2c: aload 6
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: iload 4
      // 33: iadd
      // 34: istore 3
      // 35: aload 5
      // 37: iload 4
      // 39: iload 2
      // 3a: iadd
      // 3b: putfield androidx/core/text/util/LinkifyCompat$LinkSpec.start I
      // 3e: iload 2
      // 3f: iload 3
      // 40: iadd
      // 41: istore 2
      // 42: aload 5
      // 44: iload 2
      // 45: putfield androidx/core/text/util/LinkifyCompat$LinkSpec.end I
      // 48: aload 1
      // 49: iload 3
      // 4a: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 4d: astore 1
      // 4e: aload 6
      // 50: ldc_w "UTF-8"
      // 53: invokestatic java/net/URLEncoder.encode (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 56: astore 6
      // 58: new java/lang/StringBuilder
      // 5b: astore 7
      // 5d: aload 7
      // 5f: invokespecial java/lang/StringBuilder.<init> ()V
      // 62: aload 7
      // 64: ldc_w "geo:0,0?q="
      // 67: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6a: pop
      // 6b: aload 7
      // 6d: aload 6
      // 6f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 72: pop
      // 73: aload 5
      // 75: aload 7
      // 77: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7a: putfield androidx/core/text/util/LinkifyCompat$LinkSpec.url Ljava/lang/String;
      // 7d: aload 0
      // 7e: aload 5
      // 80: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 83: pop
      // 84: goto 07
      // 87: return
      // 88: astore 0
      // 89: goto 87
      // 8c: astore 5
      // 8e: goto 07
   }

   private static String makeUrl(String var0, String[] var1, Matcher var2, TransformFilter var3) {
      String var7 = var0;
      if (var3 != null) {
         var7 = var3.transformUrl(var2, var0);
      }

      int var4 = 0;

      int var12;
      while (true) {
         var12 = var1.length;
         boolean var6 = true;
         if (var4 >= var12) {
            var12 = 0;
            var0 = var7;
            break;
         }

         if (var7.regionMatches(true, 0, var1[var4], 0, var1[var4].length())) {
            var12 = var6;
            var0 = var7;
            if (!var7.regionMatches(false, 0, var1[var4], 0, var1[var4].length())) {
               StringBuilder var9 = new StringBuilder();
               var9.append(var1[var4]);
               var9.append(var7.substring(var1[var4].length()));
               var0 = var9.toString();
               var12 = var6;
            }
            break;
         }

         var4++;
      }

      String var10 = var0;
      if (!var12) {
         var10 = var0;
         if (var1.length > 0) {
            StringBuilder var11 = new StringBuilder();
            var11.append(var1[0]);
            var11.append(var0);
            var10 = var11.toString();
         }
      }

      return var10;
   }

   private static void pruneOverlaps(ArrayList<LinkifyCompat.LinkSpec> var0, Spannable var1) {
      int var2 = var1.length();
      int var3 = 0;
      URLSpan[] var6 = (URLSpan[])var1.getSpans(0, var2, URLSpan.class);

      for (int var8 = 0; var8 < var6.length; var8++) {
         LinkifyCompat.LinkSpec var7 = new LinkifyCompat.LinkSpec();
         var7.frameworkAddedSpan = var6[var8];
         var7.start = var1.getSpanStart(var6[var8]);
         var7.end = var1.getSpanEnd(var6[var8]);
         var0.add(var7);
      }

      Collections.sort(var0, COMPARATOR);
      int var4 = var0.size();
      var2 = var3;

      while (var2 < var4 - 1) {
         LinkifyCompat.LinkSpec var11 = (LinkifyCompat.LinkSpec)var0.get(var2);
         int var5 = var2 + 1;
         LinkifyCompat.LinkSpec var13 = (LinkifyCompat.LinkSpec)var0.get(var5);
         if (var11.start <= var13.start && var11.end > var13.start) {
            if (var13.end <= var11.end || var11.end - var11.start > var13.end - var13.start) {
               var3 = var5;
            } else if (var11.end - var11.start < var13.end - var13.start) {
               var3 = var2;
            } else {
               var3 = -1;
            }

            if (var3 != -1) {
               URLSpan var12 = ((LinkifyCompat.LinkSpec)var0.get(var3)).frameworkAddedSpan;
               if (var12 != null) {
                  var1.removeSpan(var12);
               }

               var0.remove(var3);
               var4--;
               continue;
            }
         }

         var2 = var5;
      }
   }

   private static boolean shouldAddLinksFallbackToFramework() {
      boolean var0;
      if (VERSION.SDK_INT >= 28) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static class LinkSpec {
      int end;
      URLSpan frameworkAddedSpan;
      int start;
      String url;

      LinkSpec() {
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface LinkifyMask {
   }
}
