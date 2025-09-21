package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimationUtilsCompat {
   private AnimationUtilsCompat() {
   }

   private static Interpolator createInterpolatorFromXml(Context var0, Resources var1, Theme var2, XmlPullParser var3) throws XmlPullParserException, IOException {
      int var5 = var3.getDepth();
      Object var7 = null;

      while (true) {
         int var4 = var3.next();
         if (var4 == 3 && var3.getDepth() <= var5 || var4 == 1) {
            return (Interpolator)var7;
         }

         if (var4 == 2) {
            AttributeSet var9 = Xml.asAttributeSet(var3);
            String var8 = var3.getName();
            if (var8.equals("linearInterpolator")) {
               var7 = new LinearInterpolator();
            } else if (var8.equals("accelerateInterpolator")) {
               var7 = new AccelerateInterpolator(var0, var9);
            } else if (var8.equals("decelerateInterpolator")) {
               var7 = new DecelerateInterpolator(var0, var9);
            } else if (var8.equals("accelerateDecelerateInterpolator")) {
               var7 = new AccelerateDecelerateInterpolator();
            } else if (var8.equals("cycleInterpolator")) {
               var7 = new CycleInterpolator(var0, var9);
            } else if (var8.equals("anticipateInterpolator")) {
               var7 = new AnticipateInterpolator(var0, var9);
            } else if (var8.equals("overshootInterpolator")) {
               var7 = new OvershootInterpolator(var0, var9);
            } else if (var8.equals("anticipateOvershootInterpolator")) {
               var7 = new AnticipateOvershootInterpolator(var0, var9);
            } else if (var8.equals("bounceInterpolator")) {
               var7 = new BounceInterpolator();
            } else {
               if (!var8.equals("pathInterpolator")) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Unknown interpolator name: ");
                  var6.append(var3.getName());
                  throw new RuntimeException(var6.toString());
               }

               var7 = new PathInterpolatorCompat(var0, var9, var3);
            }
         }
      }
   }

   public static Interpolator loadInterpolator(Context param0, int param1) throws NotFoundException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic android/os/Build$VERSION.SDK_INT I
      // 003: bipush 21
      // 005: if_icmplt 00e
      // 008: aload 0
      // 009: iload 1
      // 00a: invokestatic android/view/animation/AnimationUtils.loadInterpolator (Landroid/content/Context;I)Landroid/view/animation/Interpolator;
      // 00d: areturn
      // 00e: aconst_null
      // 00f: astore 3
      // 010: aconst_null
      // 011: astore 4
      // 013: aconst_null
      // 014: astore 2
      // 015: iload 1
      // 016: ldc 17563663
      // 018: if_icmpne 030
      // 01b: new androidx/interpolator/view/animation/FastOutLinearInInterpolator
      // 01e: dup
      // 01f: invokespecial androidx/interpolator/view/animation/FastOutLinearInInterpolator.<init> ()V
      // 022: areturn
      // 023: astore 0
      // 024: goto 107
      // 027: astore 4
      // 029: goto 07d
      // 02c: astore 3
      // 02d: goto 0be
      // 030: iload 1
      // 031: ldc 17563661
      // 033: if_icmpne 03e
      // 036: new androidx/interpolator/view/animation/FastOutSlowInInterpolator
      // 039: dup
      // 03a: invokespecial androidx/interpolator/view/animation/FastOutSlowInInterpolator.<init> ()V
      // 03d: areturn
      // 03e: iload 1
      // 03f: ldc 17563662
      // 041: if_icmpne 04c
      // 044: new androidx/interpolator/view/animation/LinearOutSlowInInterpolator
      // 047: dup
      // 048: invokespecial androidx/interpolator/view/animation/LinearOutSlowInInterpolator.<init> ()V
      // 04b: areturn
      // 04c: aload 0
      // 04d: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 050: iload 1
      // 051: invokevirtual android/content/res/Resources.getAnimation (I)Landroid/content/res/XmlResourceParser;
      // 054: astore 5
      // 056: aload 5
      // 058: astore 2
      // 059: aload 5
      // 05b: astore 3
      // 05c: aload 5
      // 05e: astore 4
      // 060: aload 0
      // 061: aload 0
      // 062: invokevirtual android/content/Context.getResources ()Landroid/content/res/Resources;
      // 065: aload 0
      // 066: invokevirtual android/content/Context.getTheme ()Landroid/content/res/Resources$Theme;
      // 069: aload 5
      // 06b: invokestatic androidx/vectordrawable/graphics/drawable/AnimationUtilsCompat.createInterpolatorFromXml (Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)Landroid/view/animation/Interpolator;
      // 06e: astore 0
      // 06f: aload 5
      // 071: ifnull 07b
      // 074: aload 5
      // 076: invokeinterface android/content/res/XmlResourceParser.close ()V 1
      // 07b: aload 0
      // 07c: areturn
      // 07d: aload 3
      // 07e: astore 2
      // 07f: new android/content/res/Resources$NotFoundException
      // 082: astore 5
      // 084: aload 3
      // 085: astore 2
      // 086: new java/lang/StringBuilder
      // 089: astore 0
      // 08a: aload 3
      // 08b: astore 2
      // 08c: aload 0
      // 08d: invokespecial java/lang/StringBuilder.<init> ()V
      // 090: aload 3
      // 091: astore 2
      // 092: aload 0
      // 093: ldc "Can't load animation resource ID #0x"
      // 095: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 098: pop
      // 099: aload 3
      // 09a: astore 2
      // 09b: aload 0
      // 09c: iload 1
      // 09d: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 0a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a3: pop
      // 0a4: aload 3
      // 0a5: astore 2
      // 0a6: aload 5
      // 0a8: aload 0
      // 0a9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ac: invokespecial android/content/res/Resources$NotFoundException.<init> (Ljava/lang/String;)V
      // 0af: aload 3
      // 0b0: astore 2
      // 0b1: aload 5
      // 0b3: aload 4
      // 0b5: invokevirtual android/content/res/Resources$NotFoundException.initCause (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b8: pop
      // 0b9: aload 3
      // 0ba: astore 2
      // 0bb: aload 5
      // 0bd: athrow
      // 0be: aload 4
      // 0c0: astore 2
      // 0c1: new android/content/res/Resources$NotFoundException
      // 0c4: astore 0
      // 0c5: aload 4
      // 0c7: astore 2
      // 0c8: new java/lang/StringBuilder
      // 0cb: astore 5
      // 0cd: aload 4
      // 0cf: astore 2
      // 0d0: aload 5
      // 0d2: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d5: aload 4
      // 0d7: astore 2
      // 0d8: aload 5
      // 0da: ldc "Can't load animation resource ID #0x"
      // 0dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0df: pop
      // 0e0: aload 4
      // 0e2: astore 2
      // 0e3: aload 5
      // 0e5: iload 1
      // 0e6: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 0e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ec: pop
      // 0ed: aload 4
      // 0ef: astore 2
      // 0f0: aload 0
      // 0f1: aload 5
      // 0f3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f6: invokespecial android/content/res/Resources$NotFoundException.<init> (Ljava/lang/String;)V
      // 0f9: aload 4
      // 0fb: astore 2
      // 0fc: aload 0
      // 0fd: aload 3
      // 0fe: invokevirtual android/content/res/Resources$NotFoundException.initCause (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 101: pop
      // 102: aload 4
      // 104: astore 2
      // 105: aload 0
      // 106: athrow
      // 107: aload 2
      // 108: ifnull 111
      // 10b: aload 2
      // 10c: invokeinterface android/content/res/XmlResourceParser.close ()V 1
      // 111: aload 0
      // 112: athrow
   }
}
