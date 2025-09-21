package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Editable.Factory;
import androidx.emoji2.text.SpannableBuilder;

final class EmojiEditableFactory extends Factory {
   private static final Object INSTANCE_LOCK = new Object();
   private static volatile Factory sInstance;
   private static Class<?> sWatcherClass;

   private EmojiEditableFactory() {
      try {
         sWatcherClass = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, this.getClass().getClassLoader());
      } finally {
         return;
      }
   }

   public static Factory getInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic androidx/emoji2/viewsintegration/EmojiEditableFactory.sInstance Landroid/text/Editable$Factory;
      // 03: ifnonnull 28
      // 06: getstatic androidx/emoji2/viewsintegration/EmojiEditableFactory.INSTANCE_LOCK Ljava/lang/Object;
      // 09: astore 0
      // 0a: aload 0
      // 0b: monitorenter
      // 0c: getstatic androidx/emoji2/viewsintegration/EmojiEditableFactory.sInstance Landroid/text/Editable$Factory;
      // 0f: ifnonnull 1e
      // 12: new androidx/emoji2/viewsintegration/EmojiEditableFactory
      // 15: astore 1
      // 16: aload 1
      // 17: invokespecial androidx/emoji2/viewsintegration/EmojiEditableFactory.<init> ()V
      // 1a: aload 1
      // 1b: putstatic androidx/emoji2/viewsintegration/EmojiEditableFactory.sInstance Landroid/text/Editable$Factory;
      // 1e: aload 0
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 1
      // 24: aload 0
      // 25: monitorexit
      // 26: aload 1
      // 27: athrow
      // 28: getstatic androidx/emoji2/viewsintegration/EmojiEditableFactory.sInstance Landroid/text/Editable$Factory;
      // 2b: areturn
   }

   public Editable newEditable(CharSequence var1) {
      Class var2 = sWatcherClass;
      return (Editable)(var2 != null ? SpannableBuilder.create(var2, var1) : super.newEditable(var1));
   }
}
