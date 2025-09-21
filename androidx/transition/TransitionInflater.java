package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.content.res.Resources.NotFoundException;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class TransitionInflater {
   private static final ArrayMap<String, Constructor<?>> CONSTRUCTORS = new ArrayMap<>();
   private static final Class<?>[] CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class};
   private final Context mContext;

   private TransitionInflater(Context var1) {
      this.mContext = var1;
   }

   private Object createCustom(AttributeSet param1, Class<?> param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: aconst_null
      // 02: ldc "class"
      // 04: invokeinterface android/util/AttributeSet.getAttributeValue (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 09: astore 5
      // 0b: aload 5
      // 0d: ifnull ae
      // 10: getstatic androidx/transition/TransitionInflater.CONSTRUCTORS Landroidx/collection/ArrayMap;
      // 13: astore 6
      // 15: aload 6
      // 17: monitorenter
      // 18: aload 6
      // 1a: aload 5
      // 1c: invokevirtual androidx/collection/ArrayMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1f: checkcast java/lang/reflect/Constructor
      // 22: astore 4
      // 24: aload 4
      // 26: astore 3
      // 27: aload 4
      // 29: ifnonnull 5e
      // 2c: aload 5
      // 2e: bipush 0
      // 2f: aload 0
      // 30: getfield androidx/transition/TransitionInflater.mContext Landroid/content/Context;
      // 33: invokevirtual android/content/Context.getClassLoader ()Ljava/lang/ClassLoader;
      // 36: invokestatic java/lang/Class.forName (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
      // 39: aload 2
      // 3a: invokevirtual java/lang/Class.asSubclass (Ljava/lang/Class;)Ljava/lang/Class;
      // 3d: astore 7
      // 3f: aload 4
      // 41: astore 3
      // 42: aload 7
      // 44: ifnull 5e
      // 47: aload 7
      // 49: getstatic androidx/transition/TransitionInflater.CONSTRUCTOR_SIGNATURE [Ljava/lang/Class;
      // 4c: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 4f: astore 3
      // 50: aload 3
      // 51: bipush 1
      // 52: invokevirtual java/lang/reflect/Constructor.setAccessible (Z)V
      // 55: aload 6
      // 57: aload 5
      // 59: aload 3
      // 5a: invokevirtual androidx/collection/ArrayMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 5d: pop
      // 5e: aload 3
      // 5f: bipush 2
      // 60: anewarray 4
      // 63: dup
      // 64: bipush 0
      // 65: aload 0
      // 66: getfield androidx/transition/TransitionInflater.mContext Landroid/content/Context;
      // 69: aastore
      // 6a: dup
      // 6b: bipush 1
      // 6c: aload 1
      // 6d: aastore
      // 6e: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 71: astore 1
      // 72: aload 6
      // 74: monitorexit
      // 75: aload 1
      // 76: areturn
      // 77: astore 1
      // 78: aload 6
      // 7a: monitorexit
      // 7b: aload 1
      // 7c: athrow
      // 7d: astore 1
      // 7e: new java/lang/StringBuilder
      // 81: dup
      // 82: invokespecial java/lang/StringBuilder.<init> ()V
      // 85: astore 3
      // 86: aload 3
      // 87: ldc "Could not instantiate "
      // 89: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 8c: pop
      // 8d: aload 3
      // 8e: aload 2
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: aload 3
      // 94: ldc " class "
      // 96: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 99: pop
      // 9a: aload 3
      // 9b: aload 5
      // 9d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // a0: pop
      // a1: new android/view/InflateException
      // a4: dup
      // a5: aload 3
      // a6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // a9: aload 1
      // aa: invokespecial android/view/InflateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // ad: athrow
      // ae: new java/lang/StringBuilder
      // b1: dup
      // b2: invokespecial java/lang/StringBuilder.<init> ()V
      // b5: astore 1
      // b6: aload 1
      // b7: aload 3
      // b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // bb: pop
      // bc: aload 1
      // bd: ldc " tag must have a 'class' attribute"
      // bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // c2: pop
      // c3: new android/view/InflateException
      // c6: dup
      // c7: aload 1
      // c8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // cb: invokespecial android/view/InflateException.<init> (Ljava/lang/String;)V
      // ce: athrow
   }

   private Transition createTransitionFromXml(XmlPullParser var1, AttributeSet var2, Transition var3) throws XmlPullParserException, IOException {
      int var5 = var1.getDepth();
      TransitionSet var7;
      if (var3 instanceof TransitionSet) {
         var7 = (TransitionSet)var3;
      } else {
         var7 = null;
      }

      while (true) {
         Object var8 = null;

         while (true) {
            int var4 = var1.next();
            if (var4 == 3 && var1.getDepth() <= var5 || var4 == 1) {
               return (Transition)var8;
            }

            if (var4 == 2) {
               String var6 = var1.getName();
               if ("fade".equals(var6)) {
                  var6 = new Fade(this.mContext, var2);
               } else if ("changeBounds".equals(var6)) {
                  var6 = new ChangeBounds(this.mContext, var2);
               } else if ("slide".equals(var6)) {
                  var6 = new Slide(this.mContext, var2);
               } else if ("explode".equals(var6)) {
                  var6 = new Explode(this.mContext, var2);
               } else if ("changeImageTransform".equals(var6)) {
                  var6 = new ChangeImageTransform(this.mContext, var2);
               } else if ("changeTransform".equals(var6)) {
                  var6 = new ChangeTransform(this.mContext, var2);
               } else if ("changeClipBounds".equals(var6)) {
                  var6 = new ChangeClipBounds(this.mContext, var2);
               } else if ("autoTransition".equals(var6)) {
                  var6 = new AutoTransition(this.mContext, var2);
               } else if ("changeScroll".equals(var6)) {
                  var6 = new ChangeScroll(this.mContext, var2);
               } else if ("transitionSet".equals(var6)) {
                  var6 = new TransitionSet(this.mContext, var2);
               } else if ("transition".equals(var6)) {
                  var6 = (Transition)this.createCustom(var2, Transition.class, "transition");
               } else if ("targets".equals(var6)) {
                  this.getTargetIds(var1, var2, var3);
                  var6 = (String)var8;
               } else if ("arcMotion".equals(var6)) {
                  if (var3 == null) {
                     throw new RuntimeException("Invalid use of arcMotion element");
                  }

                  var3.setPathMotion(new ArcMotion(this.mContext, var2));
                  var6 = (String)var8;
               } else if ("pathMotion".equals(var6)) {
                  if (var3 == null) {
                     throw new RuntimeException("Invalid use of pathMotion element");
                  }

                  var3.setPathMotion((PathMotion)this.createCustom(var2, PathMotion.class, "pathMotion"));
                  var6 = (String)var8;
               } else {
                  if (!"patternPathMotion".equals(var6)) {
                     StringBuilder var9 = new StringBuilder();
                     var9.append("Unknown scene name: ");
                     var9.append(var1.getName());
                     throw new RuntimeException(var9.toString());
                  }

                  if (var3 == null) {
                     throw new RuntimeException("Invalid use of patternPathMotion element");
                  }

                  var3.setPathMotion(new PatternPathMotion(this.mContext, var2));
                  var6 = (String)var8;
               }

               var8 = var6;
               if (var6 != null) {
                  if (!var1.isEmptyElementTag()) {
                     this.createTransitionFromXml(var1, var2, var6);
                  }

                  if (var7 != null) {
                     var7.addTransition(var6);
                     break;
                  }

                  if (var3 != null) {
                     throw new InflateException("Could not add transition to another transition.");
                  }

                  var8 = var6;
               }
            }
         }
      }
   }

   private TransitionManager createTransitionManagerFromXml(XmlPullParser var1, AttributeSet var2, ViewGroup var3) throws XmlPullParserException, IOException {
      int var4 = var1.getDepth();
      TransitionManager var6 = null;

      while (true) {
         int var5 = var1.next();
         if (var5 == 3 && var1.getDepth() <= var4 || var5 == 1) {
            return var6;
         }

         if (var5 == 2) {
            String var7 = var1.getName();
            if (var7.equals("transitionManager")) {
               var6 = new TransitionManager();
            } else {
               if (!var7.equals("transition") || var6 == null) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Unknown scene name: ");
                  var8.append(var1.getName());
                  throw new RuntimeException(var8.toString());
               }

               this.loadTransition(var2, var1, var3, var6);
            }
         }
      }
   }

   public static TransitionInflater from(Context var0) {
      return new TransitionInflater(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void getTargetIds(XmlPullParser var1, AttributeSet var2, Transition var3) throws XmlPullParserException, IOException {
      int var4 = var1.getDepth();

      while (true) {
         int var5 = var1.next();
         if (var5 == 3 && var1.getDepth() <= var4 || var5 == 1) {
            return;
         }

         if (var5 == 2) {
            if (!var1.getName().equals("target")) {
               StringBuilder var14 = new StringBuilder();
               var14.append("Unknown scene name: ");
               var14.append(var1.getName());
               throw new RuntimeException(var14.toString());
            }

            TypedArray var8 = this.mContext.obtainStyledAttributes(var2, Styleable.TRANSITION_TARGET);
            var5 = TypedArrayUtils.getNamedResourceId(var8, var1, "targetId", 1, 0);
            if (var5 != 0) {
               var3.addTarget(var5);
            } else {
               var5 = TypedArrayUtils.getNamedResourceId(var8, var1, "excludeId", 2, 0);
               if (var5 != 0) {
                  var3.excludeTarget(var5, true);
               } else {
                  String var6 = TypedArrayUtils.getNamedString(var8, var1, "targetName", 4);
                  if (var6 != null) {
                     var3.addTarget(var6);
                  } else {
                     var6 = TypedArrayUtils.getNamedString(var8, var1, "excludeName", 5);
                     if (var6 != null) {
                        var3.excludeTarget(var6, true);
                     } else {
                        label86: {
                           String var7 = TypedArrayUtils.getNamedString(var8, var1, "excludeClass", 3);
                           ClassNotFoundException var10000;
                           if (var7 != null) {
                              var6 = var7;

                              try {
                                 var3.excludeTarget(Class.forName(var7), true);
                                 break label86;
                              } catch (ClassNotFoundException var9) {
                                 var10000 = var9;
                                 boolean var10001 = false;
                              }
                           } else {
                              label81: {
                                 var6 = var7;

                                 try {
                                    var7 = TypedArrayUtils.getNamedString(var8, var1, "targetClass", 0);
                                 } catch (ClassNotFoundException var11) {
                                    var10000 = var11;
                                    boolean var20 = false;
                                    break label81;
                                 }

                                 if (var7 == null) {
                                    break label86;
                                 }

                                 var6 = var7;

                                 try {
                                    var3.addTarget(Class.forName(var7));
                                    break label86;
                                 } catch (ClassNotFoundException var10) {
                                    var10000 = var10;
                                    boolean var21 = false;
                                 }
                              }
                           }

                           ClassNotFoundException var12 = var10000;
                           var8.recycle();
                           StringBuilder var13 = new StringBuilder();
                           var13.append("Could not create ");
                           var13.append(var6);
                           throw new RuntimeException(var13.toString(), var12);
                        }
                     }
                  }
               }
            }

            var8.recycle();
         }
      }
   }

   private void loadTransition(AttributeSet var1, XmlPullParser var2, ViewGroup var3, TransitionManager var4) throws NotFoundException {
      TypedArray var8 = this.mContext.obtainStyledAttributes(var1, Styleable.TRANSITION_MANAGER);
      int var5 = TypedArrayUtils.getNamedResourceId(var8, var2, "transition", 2, -1);
      int var6 = TypedArrayUtils.getNamedResourceId(var8, var2, "fromScene", 0, -1);
      Object var7 = null;
      Scene var9;
      if (var6 < 0) {
         var9 = null;
      } else {
         var9 = Scene.getSceneForLayout(var3, var6, this.mContext);
      }

      var6 = TypedArrayUtils.getNamedResourceId(var8, var2, "toScene", 1, -1);
      Scene var11;
      if (var6 < 0) {
         var11 = (Scene)var7;
      } else {
         var11 = Scene.getSceneForLayout(var3, var6, this.mContext);
      }

      if (var5 >= 0) {
         Transition var12 = this.inflateTransition(var5);
         if (var12 != null) {
            if (var11 == null) {
               StringBuilder var10 = new StringBuilder();
               var10.append("No toScene for transition ID ");
               var10.append(var5);
               throw new RuntimeException(var10.toString());
            }

            if (var9 == null) {
               var4.setTransition(var11, var12);
            } else {
               var4.setTransition(var9, var11, var12);
            }
         }
      }

      var8.recycle();
   }

   public Transition inflateTransition(int var1) {
      XmlResourceParser var2 = this.mContext.getResources().getXml(var1);

      Transition var13;
      try {
         var13 = this.createTransitionFromXml(var2, Xml.asAttributeSet(var2), null);
      } catch (XmlPullParserException var9) {
         InflateException var12 = new InflateException(var9.getMessage(), var9);
         throw var12;
      } catch (IOException var10) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2.getPositionDescription());
         var3.append(": ");
         var3.append(var10.getMessage());
         InflateException var5 = new InflateException(var3.toString(), var10);
         throw var5;
      } finally {
         var2.close();
      }

      return var13;
   }

   public TransitionManager inflateTransitionManager(int var1, ViewGroup var2) {
      XmlResourceParser var3 = this.mContext.getResources().getXml(var1);

      try {
         var13 = this.createTransitionManagerFromXml(var3, Xml.asAttributeSet(var3), var2);
      } catch (XmlPullParserException var9) {
         InflateException var4 = new InflateException(var9.getMessage());
         var4.initCause(var9);
         throw var4;
      } catch (IOException var10) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var3.getPositionDescription());
         var5.append(": ");
         var5.append(var10.getMessage());
         InflateException var12 = new InflateException(var5.toString());
         var12.initCause(var10);
         throw var12;
      } finally {
         var3.close();
      }

      return var13;
   }
}
