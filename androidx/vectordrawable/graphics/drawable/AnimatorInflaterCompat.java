package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimatorInflaterCompat {
   private static final boolean DBG_ANIMATOR_INFLATER = false;
   private static final int MAX_NUM_POINTS = 100;
   private static final String TAG = "AnimatorInflater";
   private static final int TOGETHER = 0;
   private static final int VALUE_TYPE_COLOR = 3;
   private static final int VALUE_TYPE_FLOAT = 0;
   private static final int VALUE_TYPE_INT = 1;
   private static final int VALUE_TYPE_PATH = 2;
   private static final int VALUE_TYPE_UNDEFINED = 4;

   private AnimatorInflaterCompat() {
   }

   private static Animator createAnimatorFromXml(Context var0, Resources var1, Theme var2, XmlPullParser var3, float var4) throws XmlPullParserException, IOException {
      return createAnimatorFromXml(var0, var1, var2, var3, Xml.asAttributeSet(var3), null, 0, var4);
   }

   private static Animator createAnimatorFromXml(
      Context var0, Resources var1, Theme var2, XmlPullParser var3, AttributeSet var4, AnimatorSet var5, int var6, float var7
   ) throws XmlPullParserException, IOException {
      int var10 = var3.getDepth();
      Object var14 = null;
      ArrayList var13 = null;

      while (true) {
         int var11 = var3.next();
         int var9 = 0;
         boolean var8 = false;
         if (var11 == 3 && var3.getDepth() <= var10 || var11 == 1) {
            if (var5 != null && var13 != null) {
               Animator[] var17 = new Animator[var13.size()];
               Iterator var18 = var13.iterator();

               for (int var19 = var9; var18.hasNext(); var19++) {
                  var17[var19] = (Animator)var18.next();
               }

               if (var6 == 0) {
                  var5.playTogether(var17);
               } else {
                  var5.playSequentially(var17);
               }
            }

            return (Animator)var14;
         }

         if (var11 == 2) {
            String var12 = var3.getName();
            if (var12.equals("objectAnimator")) {
               var12 = loadObjectAnimator(var0, var1, var2, var4, var7, var3);
            } else if (var12.equals("animator")) {
               var12 = loadAnimator(var0, var1, var2, var4, null, var7, var3);
            } else if (var12.equals("set")) {
               var12 = new AnimatorSet();
               TypedArray var23 = TypedArrayUtils.obtainAttributes(var1, var2, var4, AndroidResources.STYLEABLE_ANIMATOR_SET);
               var9 = TypedArrayUtils.getNamedInt(var23, var3, "ordering", 0, 0);
               createAnimatorFromXml(var0, var1, var2, var3, var4, (AnimatorSet)var12, var9, var7);
               var23.recycle();
            } else {
               if (!var12.equals("propertyValuesHolder")) {
                  StringBuilder var16 = new StringBuilder();
                  var16.append("Unknown animator name: ");
                  var16.append(var3.getName());
                  throw new RuntimeException(var16.toString());
               }

               PropertyValuesHolder[] var22 = loadValues(var0, var1, var2, var3, Xml.asAttributeSet(var3));
               if (var22 != null && var14 instanceof ValueAnimator) {
                  ((ValueAnimator)var14).setValues(var22);
               }

               var8 = true;
               var12 = (String)var14;
            }

            var14 = var12;
            if (var5 != null) {
               var14 = var12;
               if (!var8) {
                  ArrayList var15 = var13;
                  if (var13 == null) {
                     var15 = new ArrayList();
                  }

                  var15.add(var12);
                  var14 = var12;
                  var13 = var15;
               }
            }
         }
      }
   }

   private static Keyframe createNewKeyframe(Keyframe var0, float var1) {
      if (var0.getType() == float.class) {
         var0 = Keyframe.ofFloat(var1);
      } else if (var0.getType() == int.class) {
         var0 = Keyframe.ofInt(var1);
      } else {
         var0 = Keyframe.ofObject(var1);
      }

      return var0;
   }

   private static void distributeKeyframes(Keyframe[] var0, float var1, int var2, int var3) {
      for (float var4 = var1 / (float)(var3 - var2 + 2); var2 <= var3; var2++) {
         var0[var2].setFraction(var0[var2 - 1].getFraction() + var4);
      }
   }

   private static void dumpKeyframes(Object[] var0, String var1) {
      if (var0 != null && var0.length != 0) {
         Log.d("AnimatorInflater", var1);
         int var4 = var0.length;

         for (int var3 = 0; var3 < var4; var3++) {
            Keyframe var7 = (Keyframe)var0[var3];
            StringBuilder var6 = new StringBuilder();
            var6.append("Keyframe ");
            var6.append(var3);
            var6.append(": fraction ");
            float var2 = var7.getFraction();
            String var5 = "null";
            Object var8;
            if (var2 < 0.0F) {
               var8 = "null";
            } else {
               var8 = var7.getFraction();
            }

            var6.append(var8);
            var6.append(", , value : ");
            var8 = var5;
            if (var7.hasValue()) {
               var8 = var7.getValue();
            }

            var6.append(var8);
            Log.d("AnimatorInflater", var6.toString());
         }
      }
   }

   private static PropertyValuesHolder getPVH(TypedArray var0, int var1, int var2, int var3, String var4) {
      TypedValue var12 = var0.peekValue(var2);
      boolean var8;
      if (var12 != null) {
         var8 = true;
      } else {
         var8 = false;
      }

      int var10;
      if (var8) {
         var10 = var12.type;
      } else {
         var10 = 0;
      }

      var12 = var0.peekValue(var3);
      boolean var9;
      if (var12 != null) {
         var9 = true;
      } else {
         var9 = false;
      }

      int var11;
      if (var9) {
         var11 = var12.type;
      } else {
         var11 = 0;
      }

      int var7 = var1;
      if (var1 == 4) {
         if ((!var8 || !isColorType(var10)) && (!var9 || !isColorType(var11))) {
            var7 = 0;
         } else {
            var7 = 3;
         }
      }

      boolean var21;
      if (var7 == 0) {
         var21 = 1;
      } else {
         var21 = 0;
      }

      PropertyValuesHolder var27 = null;
      Object var14 = null;
      PropertyValuesHolder var17;
      if (var7 == 2) {
         String var13 = var0.getString(var2);
         var14 = var0.getString(var3);
         PathParser.PathDataNode[] var16 = PathParser.createNodesFromPathData(var13);
         PathParser.PathDataNode[] var15 = PathParser.createNodesFromPathData((String)var14);
         if (var16 == null && var15 == null) {
            return var27;
         }

         if (var16 != null) {
            AnimatorInflaterCompat.PathDataEvaluator var18 = new AnimatorInflaterCompat.PathDataEvaluator();
            if (var15 != null) {
               if (!PathParser.canMorph(var16, var15)) {
                  StringBuilder var19 = new StringBuilder();
                  var19.append(" Can't morph from ");
                  var19.append(var13);
                  var19.append(" to ");
                  var19.append((String)var14);
                  throw new InflateException(var19.toString());
               }

               var17 = PropertyValuesHolder.ofObject(var4, var18, new Object[]{var16, var15});
            } else {
               var17 = PropertyValuesHolder.ofObject(var4, var18, new Object[]{var16});
            }
         } else {
            var17 = var27;
            if (var15 != null) {
               var17 = PropertyValuesHolder.ofObject(var4, new AnimatorInflaterCompat.PathDataEvaluator(), new Object[]{var15});
            }
         }
      } else {
         ArgbEvaluator var29;
         if (var7 == 3) {
            var29 = ArgbEvaluator.getInstance();
         } else {
            var29 = null;
         }

         if (var21) {
            PropertyValuesHolder var20;
            if (var8) {
               float var5;
               if (var10 == 5) {
                  var5 = var0.getDimension(var2, 0.0F);
               } else {
                  var5 = var0.getFloat(var2, 0.0F);
               }

               if (var9) {
                  float var6;
                  if (var11 == 5) {
                     var6 = var0.getDimension(var3, 0.0F);
                  } else {
                     var6 = var0.getFloat(var3, 0.0F);
                  }

                  var20 = PropertyValuesHolder.ofFloat(var4, new float[]{var5, var6});
               } else {
                  var20 = PropertyValuesHolder.ofFloat(var4, new float[]{var5});
               }
            } else {
               float var25;
               if (var11 == 5) {
                  var25 = var0.getDimension(var3, 0.0F);
               } else {
                  var25 = var0.getFloat(var3, 0.0F);
               }

               var20 = PropertyValuesHolder.ofFloat(var4, new float[]{var25});
            }

            var27 = var20;
         } else if (var8) {
            if (var10 == 5) {
               var21 = (int)var0.getDimension(var2, 0.0F);
            } else if (isColorType(var10)) {
               var21 = var0.getColor(var2, 0);
            } else {
               var21 = var0.getInt(var2, 0);
            }

            if (var9) {
               if (var11 == 5) {
                  var2 = (int)var0.getDimension(var3, 0.0F);
               } else if (isColorType(var11)) {
                  var2 = var0.getColor(var3, 0);
               } else {
                  var2 = var0.getInt(var3, 0);
               }

               var27 = PropertyValuesHolder.ofInt(var4, new int[]{var21, var2});
            } else {
               var27 = PropertyValuesHolder.ofInt(var4, new int[]{var21});
            }
         } else {
            var27 = (PropertyValuesHolder)var14;
            if (var9) {
               if (var11 == 5) {
                  var21 = (int)var0.getDimension(var3, 0.0F);
               } else if (isColorType(var11)) {
                  var21 = var0.getColor(var3, 0);
               } else {
                  var21 = var0.getInt(var3, 0);
               }

               var27 = PropertyValuesHolder.ofInt(var4, new int[]{var21});
            }
         }

         var17 = var27;
         if (var27 != null) {
            var17 = var27;
            if (var29 != null) {
               var27.setEvaluator(var29);
               var17 = var27;
            }
         }
      }

      return var17;
   }

   private static int inferValueTypeFromValues(TypedArray var0, int var1, int var2) {
      TypedValue var6 = var0.peekValue(var1);
      int var4 = 1;
      byte var5 = 0;
      boolean var8;
      if (var6 != null) {
         var8 = true;
      } else {
         var8 = false;
      }

      int var3;
      if (var8) {
         var3 = var6.type;
      } else {
         var3 = 0;
      }

      TypedValue var7 = var0.peekValue(var2);
      boolean var10;
      if (var7 != null) {
         var10 = (boolean)var4;
      } else {
         var10 = false;
      }

      if (var10) {
         var4 = var7.type;
      } else {
         var4 = 0;
      }

      if (!var8 || !isColorType(var3)) {
         if (!var10) {
            return var5;
         }

         if (!isColorType(var4)) {
            return var5;
         }
      }

      return 3;
   }

   private static int inferValueTypeOfKeyframe(Resources var0, Theme var1, AttributeSet var2, XmlPullParser var3) {
      TypedArray var7 = TypedArrayUtils.obtainAttributes(var0, var1, var2, AndroidResources.STYLEABLE_KEYFRAME);
      byte var6 = 0;
      TypedValue var8 = TypedArrayUtils.peekNamedValue(var7, var3, "value", 0);
      boolean var5;
      if (var8 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      byte var4 = var6;
      if (var5) {
         var4 = var6;
         if (isColorType(var8.type)) {
            var4 = 3;
         }
      }

      var7.recycle();
      return var4;
   }

   private static boolean isColorType(int var0) {
      boolean var1;
      if (var0 >= 28 && var0 <= 31) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static Animator loadAnimator(Context var0, int var1) throws NotFoundException {
      Animator var2;
      if (VERSION.SDK_INT >= 24) {
         var2 = AnimatorInflater.loadAnimator(var0, var1);
      } else {
         var2 = loadAnimator(var0, var0.getResources(), var0.getTheme(), var1);
      }

      return var2;
   }

   public static Animator loadAnimator(Context var0, Resources var1, Theme var2, int var3) throws NotFoundException {
      return loadAnimator(var0, var1, var2, var3, 1.0F);
   }

   public static Animator loadAnimator(Context param0, Resources param1, Theme param2, int param3, float param4) throws NotFoundException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 6
      // 03: aconst_null
      // 04: astore 7
      // 06: aconst_null
      // 07: astore 5
      // 09: aload 1
      // 0a: iload 3
      // 0b: invokevirtual android/content/res/Resources.getAnimation (I)Landroid/content/res/XmlResourceParser;
      // 0e: astore 8
      // 10: aload 8
      // 12: astore 5
      // 14: aload 8
      // 16: astore 6
      // 18: aload 8
      // 1a: astore 7
      // 1c: aload 0
      // 1d: aload 1
      // 1e: aload 2
      // 1f: aload 8
      // 21: fload 4
      // 23: invokestatic androidx/vectordrawable/graphics/drawable/AnimatorInflaterCompat.createAnimatorFromXml (Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;F)Landroid/animation/Animator;
      // 26: astore 0
      // 27: aload 8
      // 29: ifnull 33
      // 2c: aload 8
      // 2e: invokeinterface android/content/res/XmlResourceParser.close ()V 1
      // 33: aload 0
      // 34: areturn
      // 35: astore 0
      // 36: goto d5
      // 39: astore 1
      // 3a: aload 6
      // 3c: astore 5
      // 3e: new android/content/res/Resources$NotFoundException
      // 41: astore 2
      // 42: aload 6
      // 44: astore 5
      // 46: new java/lang/StringBuilder
      // 49: astore 0
      // 4a: aload 6
      // 4c: astore 5
      // 4e: aload 0
      // 4f: invokespecial java/lang/StringBuilder.<init> ()V
      // 52: aload 6
      // 54: astore 5
      // 56: aload 0
      // 57: ldc_w "Can't load animation resource ID #0x"
      // 5a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5d: pop
      // 5e: aload 6
      // 60: astore 5
      // 62: aload 0
      // 63: iload 3
      // 64: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 67: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6a: pop
      // 6b: aload 6
      // 6d: astore 5
      // 6f: aload 2
      // 70: aload 0
      // 71: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 74: invokespecial android/content/res/Resources$NotFoundException.<init> (Ljava/lang/String;)V
      // 77: aload 6
      // 79: astore 5
      // 7b: aload 2
      // 7c: aload 1
      // 7d: invokevirtual android/content/res/Resources$NotFoundException.initCause (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 80: pop
      // 81: aload 6
      // 83: astore 5
      // 85: aload 2
      // 86: athrow
      // 87: astore 1
      // 88: aload 7
      // 8a: astore 5
      // 8c: new android/content/res/Resources$NotFoundException
      // 8f: astore 0
      // 90: aload 7
      // 92: astore 5
      // 94: new java/lang/StringBuilder
      // 97: astore 2
      // 98: aload 7
      // 9a: astore 5
      // 9c: aload 2
      // 9d: invokespecial java/lang/StringBuilder.<init> ()V
      // a0: aload 7
      // a2: astore 5
      // a4: aload 2
      // a5: ldc_w "Can't load animation resource ID #0x"
      // a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ab: pop
      // ac: aload 7
      // ae: astore 5
      // b0: aload 2
      // b1: iload 3
      // b2: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b8: pop
      // b9: aload 7
      // bb: astore 5
      // bd: aload 0
      // be: aload 2
      // bf: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // c2: invokespecial android/content/res/Resources$NotFoundException.<init> (Ljava/lang/String;)V
      // c5: aload 7
      // c7: astore 5
      // c9: aload 0
      // ca: aload 1
      // cb: invokevirtual android/content/res/Resources$NotFoundException.initCause (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // ce: pop
      // cf: aload 7
      // d1: astore 5
      // d3: aload 0
      // d4: athrow
      // d5: aload 5
      // d7: ifnull e1
      // da: aload 5
      // dc: invokeinterface android/content/res/XmlResourceParser.close ()V 1
      // e1: aload 0
      // e2: athrow
   }

   private static ValueAnimator loadAnimator(Context var0, Resources var1, Theme var2, AttributeSet var3, ValueAnimator var4, float var5, XmlPullParser var6) throws NotFoundException {
      TypedArray var8 = TypedArrayUtils.obtainAttributes(var1, var2, var3, AndroidResources.STYLEABLE_ANIMATOR);
      TypedArray var10 = TypedArrayUtils.obtainAttributes(var1, var2, var3, AndroidResources.STYLEABLE_PROPERTY_ANIMATOR);
      ValueAnimator var9 = var4;
      if (var4 == null) {
         var9 = new ValueAnimator();
      }

      parseAnimatorFromTypeArray(var9, var8, var10, var5, var6);
      int var7 = TypedArrayUtils.getNamedResourceId(var8, var6, "interpolator", 0, 0);
      if (var7 > 0) {
         var9.setInterpolator(AnimationUtilsCompat.loadInterpolator(var0, var7));
      }

      var8.recycle();
      if (var10 != null) {
         var10.recycle();
      }

      return var9;
   }

   private static Keyframe loadKeyframe(Context var0, Resources var1, Theme var2, AttributeSet var3, int var4, XmlPullParser var5) throws XmlPullParserException, IOException {
      TypedArray var11 = TypedArrayUtils.obtainAttributes(var1, var2, var3, AndroidResources.STYLEABLE_KEYFRAME);
      float var6 = TypedArrayUtils.getNamedFloat(var11, var5, "fraction", 3, -1.0F);
      TypedValue var9 = TypedArrayUtils.peekNamedValue(var11, var5, "value", 0);
      boolean var8;
      if (var9 != null) {
         var8 = true;
      } else {
         var8 = false;
      }

      int var7 = var4;
      if (var4 == 4) {
         if (var8 && isColorType(var9.type)) {
            var7 = 3;
         } else {
            var7 = 0;
         }
      }

      Keyframe var10;
      if (var8) {
         if (var7 != 0) {
            if (var7 != 1 && var7 != 3) {
               var10 = null;
            } else {
               var10 = Keyframe.ofInt(var6, TypedArrayUtils.getNamedInt(var11, var5, "value", 0, 0));
            }
         } else {
            var10 = Keyframe.ofFloat(var6, TypedArrayUtils.getNamedFloat(var11, var5, "value", 0, 0.0F));
         }
      } else if (var7 == 0) {
         var10 = Keyframe.ofFloat(var6);
      } else {
         var10 = Keyframe.ofInt(var6);
      }

      var4 = TypedArrayUtils.getNamedResourceId(var11, var5, "interpolator", 1, 0);
      if (var4 > 0) {
         var10.setInterpolator(AnimationUtilsCompat.loadInterpolator(var0, var4));
      }

      var11.recycle();
      return var10;
   }

   private static ObjectAnimator loadObjectAnimator(Context var0, Resources var1, Theme var2, AttributeSet var3, float var4, XmlPullParser var5) throws NotFoundException {
      ObjectAnimator var6 = new ObjectAnimator();
      loadAnimator(var0, var1, var2, var3, var6, var4, var5);
      return var6;
   }

   private static PropertyValuesHolder loadPvh(Context var0, Resources var1, Theme var2, XmlPullParser var3, String var4, int var5) throws XmlPullParserException, IOException {
      Object var14 = null;
      ArrayList var12 = null;
      int var8 = var5;

      while (true) {
         var5 = var3.next();
         if (var5 == 3 || var5 == 1) {
            PropertyValuesHolder var16 = (PropertyValuesHolder)var14;
            if (var12 != null) {
               int var9 = var12.size();
               var16 = (PropertyValuesHolder)var14;
               if (var9 > 0) {
                  int var7 = 0;
                  Keyframe var19 = (Keyframe)var12.get(0);
                  Keyframe var17 = (Keyframe)var12.get(var9 - 1);
                  float var6 = var17.getFraction();
                  var5 = var9;
                  if (var6 < 1.0F) {
                     if (var6 < 0.0F) {
                        var17.setFraction(1.0F);
                        var5 = var9;
                     } else {
                        var12.add(var12.size(), createNewKeyframe(var17, 1.0F));
                        var5 = var9 + 1;
                     }
                  }

                  var6 = var19.getFraction();
                  var9 = var5;
                  if (var6 != 0.0F) {
                     if (var6 < 0.0F) {
                        var19.setFraction(0.0F);
                        var9 = var5;
                     } else {
                        var12.add(0, createNewKeyframe(var19, 0.0F));
                        var9 = var5 + 1;
                     }
                  }

                  Keyframe[] var18 = new Keyframe[var9];
                  var12.toArray(var18);

                  for (int var25 = var7; var25 < var9; var25++) {
                     Keyframe var20 = var18[var25];
                     if (var20.getFraction() < 0.0F) {
                        if (var25 == 0) {
                           var20.setFraction(0.0F);
                        } else {
                           int var11 = var9 - 1;
                           if (var25 == var11) {
                              var20.setFraction(1.0F);
                           } else {
                              var7 = var25 + 1;
                              int var10 = var25;

                              while (var7 < var11 && !(var18[var7].getFraction() >= 0.0F)) {
                                 var10 = var7++;
                              }

                              distributeKeyframes(var18, var18[var10 + 1].getFraction() - var18[var25 - 1].getFraction(), var25, var10);
                           }
                        }
                     }
                  }

                  PropertyValuesHolder var21 = PropertyValuesHolder.ofKeyframe(var4, var18);
                  var16 = var21;
                  if (var8 == 3) {
                     var21.setEvaluator(ArgbEvaluator.getInstance());
                     var16 = var21;
                  }
               }
            }

            return var16;
         }

         if (var3.getName().equals("keyframe")) {
            var5 = var8;
            if (var8 == 4) {
               var5 = inferValueTypeOfKeyframe(var1, var2, Xml.asAttributeSet(var3), var3);
            }

            Keyframe var15 = loadKeyframe(var0, var1, var2, Xml.asAttributeSet(var3), var5, var3);
            ArrayList var13 = var12;
            if (var15 != null) {
               var13 = var12;
               if (var12 == null) {
                  var13 = new ArrayList();
               }

               var13.add(var15);
            }

            var3.next();
            var12 = var13;
            var8 = var5;
         }
      }
   }

   private static PropertyValuesHolder[] loadValues(Context var0, Resources var1, Theme var2, XmlPullParser var3, AttributeSet var4) throws XmlPullParserException, IOException {
      Object var10 = null;
      ArrayList var7 = null;

      while (true) {
         int var6 = var3.getEventType();
         int var5 = 0;
         if (var6 == 3 || var6 == 1) {
            PropertyValuesHolder[] var13 = (PropertyValuesHolder[])var10;
            if (var7 != null) {
               var6 = var7.size();
               PropertyValuesHolder[] var14 = new PropertyValuesHolder[var6];

               while (true) {
                  var13 = var14;
                  if (var5 >= var6) {
                     break;
                  }

                  var14[var5] = (PropertyValuesHolder)var7.get(var5);
                  var5++;
               }
            }

            return var13;
         }

         if (var6 != 2) {
            var3.next();
         } else {
            if (var3.getName().equals("propertyValuesHolder")) {
               TypedArray var11 = TypedArrayUtils.obtainAttributes(var1, var2, var4, AndroidResources.STYLEABLE_PROPERTY_VALUES_HOLDER);
               String var12 = TypedArrayUtils.getNamedString(var11, var3, "propertyName", 3);
               var5 = TypedArrayUtils.getNamedInt(var11, var3, "valueType", 2, 4);
               PropertyValuesHolder var8 = loadPvh(var0, var1, var2, var3, var12, var5);
               PropertyValuesHolder var9 = var8;
               if (var8 == null) {
                  var9 = getPVH(var11, var5, 0, 1, var12);
               }

               ArrayList var17 = var7;
               if (var9 != null) {
                  var17 = var7;
                  if (var7 == null) {
                     var17 = new ArrayList();
                  }

                  var17.add(var9);
               }

               var11.recycle();
               var7 = var17;
            }

            var3.next();
         }
      }
   }

   private static void parseAnimatorFromTypeArray(ValueAnimator var0, TypedArray var1, TypedArray var2, float var3, XmlPullParser var4) {
      long var8 = (long)TypedArrayUtils.getNamedInt(var1, var4, "duration", 1, 300);
      long var10 = (long)TypedArrayUtils.getNamedInt(var1, var4, "startOffset", 2, 0);
      int var6 = TypedArrayUtils.getNamedInt(var1, var4, "valueType", 7, 4);
      int var7 = var6;
      if (TypedArrayUtils.hasAttribute(var4, "valueFrom")) {
         var7 = var6;
         if (TypedArrayUtils.hasAttribute(var4, "valueTo")) {
            int var5 = var6;
            if (var6 == 4) {
               var5 = inferValueTypeFromValues(var1, 5, 6);
            }

            PropertyValuesHolder var12 = getPVH(var1, var5, 5, 6, "");
            var7 = var5;
            if (var12 != null) {
               var0.setValues(new PropertyValuesHolder[]{var12});
               var7 = var5;
            }
         }
      }

      var0.setDuration(var8);
      var0.setStartDelay(var10);
      var0.setRepeatCount(TypedArrayUtils.getNamedInt(var1, var4, "repeatCount", 3, 0));
      var0.setRepeatMode(TypedArrayUtils.getNamedInt(var1, var4, "repeatMode", 4, 1));
      if (var2 != null) {
         setupObjectAnimator(var0, var2, var7, var3, var4);
      }
   }

   private static void setupObjectAnimator(ValueAnimator var0, TypedArray var1, int var2, float var3, XmlPullParser var4) {
      ObjectAnimator var7 = (ObjectAnimator)var0;
      String var6 = TypedArrayUtils.getNamedString(var1, var4, "pathData", 1);
      if (var6 != null) {
         String var5 = TypedArrayUtils.getNamedString(var1, var4, "propertyXName", 2);
         String var9 = TypedArrayUtils.getNamedString(var1, var4, "propertyYName", 3);
         if (var2 != 2) {
         }

         if (var5 == null && var9 == null) {
            StringBuilder var8 = new StringBuilder();
            var8.append(var1.getPositionDescription());
            var8.append(" propertyXName or propertyYName is needed for PathData");
            throw new InflateException(var8.toString());
         }

         setupPathMotion(PathParser.createPathFromPathData(var6), var7, var3 * 0.5F, var5, var9);
      } else {
         var7.setPropertyName(TypedArrayUtils.getNamedString(var1, var4, "propertyName", 0));
      }
   }

   private static void setupPathMotion(Path var0, ObjectAnimator var1, float var2, String var3, String var4) {
      PathMeasure var13 = new PathMeasure(var0, false);
      ArrayList var15 = new ArrayList();
      float var6 = 0.0F;
      var15.add(0.0F);
      float var5 = 0.0F;

      float var7;
      do {
         var7 = var5 + var13.getLength();
         var15.add(var7);
         var5 = var7;
      } while (var13.nextContour());

      PathMeasure var17 = new PathMeasure(var0, false);
      int var12 = Math.min(100, (int)(var7 / var2) + 1);
      float[] var18 = new float[var12];
      float[] var14 = new float[var12];
      float[] var16 = new float[2];
      var5 = var7 / (float)(var12 - 1);
      int var8 = 0;
      int var9 = 0;
      var2 = var6;

      while (true) {
         Object var23 = null;
         if (var8 >= var12) {
            PropertyValuesHolder var19;
            if (var3 != null) {
               var19 = PropertyValuesHolder.ofFloat(var3, var18);
            } else {
               var19 = null;
            }

            PropertyValuesHolder var21 = (PropertyValuesHolder)var23;
            if (var4 != null) {
               var21 = PropertyValuesHolder.ofFloat(var4, var14);
            }

            if (var19 == null) {
               var1.setValues(new PropertyValuesHolder[]{var21});
            } else if (var21 == null) {
               var1.setValues(new PropertyValuesHolder[]{var19});
            } else {
               var1.setValues(new PropertyValuesHolder[]{var19, var21});
            }

            return;
         }

         var17.getPosTan(var2 - (Float)var15.get(var9), var16, null);
         var18[var8] = var16[0];
         var14[var8] = var16[1];
         var2 += var5;
         int var11 = var9 + 1;
         int var10 = var9;
         if (var11 < var15.size()) {
            var10 = var9;
            if (var2 > (Float)var15.get(var11)) {
               var17.nextContour();
               var10 = var11;
            }
         }

         var8++;
         var9 = var10;
      }
   }

   private static class PathDataEvaluator implements TypeEvaluator<PathParser.PathDataNode[]> {
      private PathParser.PathDataNode[] mNodeArray;

      PathDataEvaluator() {
      }

      PathDataEvaluator(PathParser.PathDataNode[] var1) {
         this.mNodeArray = var1;
      }

      public PathParser.PathDataNode[] evaluate(float var1, PathParser.PathDataNode[] var2, PathParser.PathDataNode[] var3) {
         if (!PathParser.canMorph(var2, var3)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
         } else {
            if (!PathParser.canMorph(this.mNodeArray, var2)) {
               this.mNodeArray = PathParser.deepCopyNodes(var2);
            }

            for (int var4 = 0; var4 < var2.length; var4++) {
               this.mNodeArray[var4].interpolatePathDataNode(var2[var4], var3[var4], var1);
            }

            return this.mNodeArray;
         }
      }
   }
}
