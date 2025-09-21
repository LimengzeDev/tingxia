package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

public class KeyFrames {
   private static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
   private static final String CUSTOM_METHOD = "CustomMethod";
   private static final String TAG = "KeyFrames";
   public static final int UNSET = -1;
   static HashMap<String, Constructor<? extends Key>> sKeyMakers;
   private HashMap<Integer, ArrayList<Key>> mFramesMap = new HashMap<>();

   static {
      HashMap var0 = new HashMap();
      sKeyMakers = var0;

      try {
         var0.put("KeyAttribute", KeyAttributes.class.getConstructor());
         sKeyMakers.put("KeyPosition", KeyPosition.class.getConstructor());
         sKeyMakers.put("KeyCycle", KeyCycle.class.getConstructor());
         sKeyMakers.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor());
         sKeyMakers.put("KeyTrigger", KeyTrigger.class.getConstructor());
      } catch (NoSuchMethodException var1) {
         Log.e("KeyFrames", "unable to load", var1);
      }
   }

   public KeyFrames() {
   }

   public KeyFrames(Context param1, XmlPullParser param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokespecial java/lang/Object.<init> ()V
      // 004: aload 0
      // 005: new java/util/HashMap
      // 008: dup
      // 009: invokespecial java/util/HashMap.<init> ()V
      // 00c: putfield androidx/constraintlayout/motion/widget/KeyFrames.mFramesMap Ljava/util/HashMap;
      // 00f: aconst_null
      // 010: astore 5
      // 012: aload 2
      // 013: invokeinterface org/xmlpull/v1/XmlPullParser.getEventType ()I 1
      // 018: istore 3
      // 019: iload 3
      // 01a: bipush 1
      // 01b: if_icmpeq 160
      // 01e: iload 3
      // 01f: bipush 2
      // 020: if_icmpeq 042
      // 023: iload 3
      // 024: bipush 3
      // 025: if_icmpeq 02f
      // 028: aload 5
      // 02a: astore 6
      // 02c: goto 145
      // 02f: aload 5
      // 031: astore 6
      // 033: ldc "KeyFrameSet"
      // 035: aload 2
      // 036: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 03b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 03e: ifeq 145
      // 041: return
      // 042: aload 2
      // 043: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 048: astore 7
      // 04a: getstatic androidx/constraintlayout/motion/widget/KeyFrames.sKeyMakers Ljava/util/HashMap;
      // 04d: aload 7
      // 04f: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 052: istore 4
      // 054: iload 4
      // 056: ifeq 0e4
      // 059: getstatic androidx/constraintlayout/motion/widget/KeyFrames.sKeyMakers Ljava/util/HashMap;
      // 05c: aload 7
      // 05e: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 061: checkcast java/lang/reflect/Constructor
      // 064: astore 6
      // 066: aload 6
      // 068: ifnull 099
      // 06b: aload 6
      // 06d: bipush 0
      // 06e: anewarray 4
      // 071: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 074: checkcast androidx/constraintlayout/motion/widget/Key
      // 077: astore 6
      // 079: aload 6
      // 07b: aload 1
      // 07c: aload 2
      // 07d: invokestatic android/util/Xml.asAttributeSet (Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;
      // 080: invokevirtual androidx/constraintlayout/motion/widget/Key.load (Landroid/content/Context;Landroid/util/AttributeSet;)V
      // 083: aload 0
      // 084: aload 6
      // 086: invokevirtual androidx/constraintlayout/motion/widget/KeyFrames.addKey (Landroidx/constraintlayout/motion/widget/Key;)V
      // 089: aload 6
      // 08b: astore 5
      // 08d: goto 0dd
      // 090: astore 7
      // 092: aload 6
      // 094: astore 5
      // 096: goto 0d3
      // 099: new java/lang/NullPointerException
      // 09c: astore 6
      // 09e: new java/lang/StringBuilder
      // 0a1: astore 8
      // 0a3: aload 8
      // 0a5: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a8: aload 8
      // 0aa: ldc "Keymaker for "
      // 0ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0af: pop
      // 0b0: aload 8
      // 0b2: aload 7
      // 0b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b7: pop
      // 0b8: aload 8
      // 0ba: ldc " not found"
      // 0bc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bf: pop
      // 0c0: aload 6
      // 0c2: aload 8
      // 0c4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c7: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0ca: aload 6
      // 0cc: athrow
      // 0cd: astore 6
      // 0cf: aload 6
      // 0d1: astore 7
      // 0d3: ldc "KeyFrames"
      // 0d5: ldc "unable to create "
      // 0d7: aload 7
      // 0d9: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0dc: pop
      // 0dd: aload 5
      // 0df: astore 6
      // 0e1: goto 145
      // 0e4: aload 7
      // 0e6: ldc "CustomAttribute"
      // 0e8: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0eb: ifeq 114
      // 0ee: aload 5
      // 0f0: astore 6
      // 0f2: aload 5
      // 0f4: ifnull 145
      // 0f7: aload 5
      // 0f9: astore 6
      // 0fb: aload 5
      // 0fd: getfield androidx/constraintlayout/motion/widget/Key.mCustomConstraints Ljava/util/HashMap;
      // 100: ifnull 145
      // 103: aload 1
      // 104: aload 2
      // 105: aload 5
      // 107: getfield androidx/constraintlayout/motion/widget/Key.mCustomConstraints Ljava/util/HashMap;
      // 10a: invokestatic androidx/constraintlayout/widget/ConstraintAttribute.parse (Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Ljava/util/HashMap;)V
      // 10d: aload 5
      // 10f: astore 6
      // 111: goto 145
      // 114: aload 5
      // 116: astore 6
      // 118: aload 7
      // 11a: ldc "CustomMethod"
      // 11c: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 11f: ifeq 145
      // 122: aload 5
      // 124: astore 6
      // 126: aload 5
      // 128: ifnull 145
      // 12b: aload 5
      // 12d: astore 6
      // 12f: aload 5
      // 131: getfield androidx/constraintlayout/motion/widget/Key.mCustomConstraints Ljava/util/HashMap;
      // 134: ifnull 145
      // 137: aload 1
      // 138: aload 2
      // 139: aload 5
      // 13b: getfield androidx/constraintlayout/motion/widget/Key.mCustomConstraints Ljava/util/HashMap;
      // 13e: invokestatic androidx/constraintlayout/widget/ConstraintAttribute.parse (Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Ljava/util/HashMap;)V
      // 141: aload 5
      // 143: astore 6
      // 145: aload 2
      // 146: invokeinterface org/xmlpull/v1/XmlPullParser.next ()I 1
      // 14b: istore 3
      // 14c: aload 6
      // 14e: astore 5
      // 150: goto 019
      // 153: astore 1
      // 154: aload 1
      // 155: invokevirtual java/io/IOException.printStackTrace ()V
      // 158: goto 160
      // 15b: astore 1
      // 15c: aload 1
      // 15d: invokevirtual org/xmlpull/v1/XmlPullParserException.printStackTrace ()V
      // 160: return
   }

   static String name(int var0, Context var1) {
      return var1.getResources().getResourceEntryName(var0);
   }

   public void addAllFrames(MotionController var1) {
      ArrayList var2 = this.mFramesMap.get(-1);
      if (var2 != null) {
         var1.addKeys(var2);
      }
   }

   public void addFrames(MotionController var1) {
      ArrayList var2 = this.mFramesMap.get(var1.mId);
      if (var2 != null) {
         var1.addKeys(var2);
      }

      var2 = this.mFramesMap.get(-1);
      if (var2 != null) {
         for (Key var3 : var2) {
            if (var3.matches(((ConstraintLayout.LayoutParams)var1.mView.getLayoutParams()).constraintTag)) {
               var1.addKey(var3);
            }
         }
      }
   }

   public void addKey(Key var1) {
      if (!this.mFramesMap.containsKey(var1.mTargetId)) {
         this.mFramesMap.put(var1.mTargetId, new ArrayList<>());
      }

      ArrayList var2 = this.mFramesMap.get(var1.mTargetId);
      if (var2 != null) {
         var2.add(var1);
      }
   }

   public ArrayList<Key> getKeyFramesForView(int var1) {
      return this.mFramesMap.get(var1);
   }

   public Set<Integer> getKeys() {
      return this.mFramesMap.keySet();
   }
}
