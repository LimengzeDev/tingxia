package androidx.core.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class ShortcutXmlParser {
   private static final String ATTR_SHORTCUT_ID = "shortcutId";
   private static final Object GET_INSTANCE_LOCK = new Object();
   private static final String META_DATA_APP_SHORTCUTS = "android.app.shortcuts";
   private static final String TAG = "ShortcutXmlParser";
   private static final String TAG_SHORTCUT = "shortcut";
   private static volatile ArrayList<String> sShortcutIds;

   private ShortcutXmlParser() {
   }

   private static String getAttributeValue(XmlPullParser var0, String var1) {
      String var3 = var0.getAttributeValue("http://schemas.android.com/apk/res/android", var1);
      String var2 = var3;
      if (var3 == null) {
         var2 = var0.getAttributeValue(null, var1);
      }

      return var2;
   }

   public static List<String> getShortcutIds(Context param0) {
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
      // 00: getstatic androidx/core/content/pm/ShortcutXmlParser.sShortcutIds Ljava/util/ArrayList;
      // 03: ifnonnull 33
      // 06: getstatic androidx/core/content/pm/ShortcutXmlParser.GET_INSTANCE_LOCK Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: getstatic androidx/core/content/pm/ShortcutXmlParser.sShortcutIds Ljava/util/ArrayList;
      // 0f: ifnonnull 29
      // 12: new java/util/ArrayList
      // 15: astore 2
      // 16: aload 2
      // 17: invokespecial java/util/ArrayList.<init> ()V
      // 1a: aload 2
      // 1b: putstatic androidx/core/content/pm/ShortcutXmlParser.sShortcutIds Ljava/util/ArrayList;
      // 1e: getstatic androidx/core/content/pm/ShortcutXmlParser.sShortcutIds Ljava/util/ArrayList;
      // 21: aload 0
      // 22: invokestatic androidx/core/content/pm/ShortcutXmlParser.parseShortcutIds (Landroid/content/Context;)Ljava/util/Set;
      // 25: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 28: pop
      // 29: aload 1
      // 2a: monitorexit
      // 2b: goto 33
      // 2e: astore 0
      // 2f: aload 1
      // 30: monitorexit
      // 31: aload 0
      // 32: athrow
      // 33: getstatic androidx/core/content/pm/ShortcutXmlParser.sShortcutIds Ljava/util/ArrayList;
      // 36: areturn
   }

   private static XmlResourceParser getXmlResourceParser(Context var0, ActivityInfo var1) {
      XmlResourceParser var2 = var1.loadXmlMetaData(var0.getPackageManager(), "android.app.shortcuts");
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Failed to open android.app.shortcuts meta-data resource of ");
         var3.append(var1.name);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static List<String> parseShortcutIds(XmlPullParser var0) throws IOException, XmlPullParserException {
      ArrayList var3 = new ArrayList(1);

      while (true) {
         int var2 = var0.next();
         if (var2 == 1 || var2 == 3 && var0.getDepth() <= 0) {
            return var3;
         }

         int var1 = var0.getDepth();
         String var4 = var0.getName();
         if (var2 == 2 && var1 == 2 && "shortcut".equals(var4)) {
            var4 = getAttributeValue(var0, "shortcutId");
            if (var4 != null) {
               var3.add(var4);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Set<String> parseShortcutIds(Context var0) {
      HashSet var1 = new HashSet();
      Intent var2 = new Intent("android.intent.action.MAIN");
      var2.addCategory("android.intent.category.LAUNCHER");
      var2.setPackage(var0.getPackageName());
      List var31 = var0.getPackageManager().queryIntentActivities(var2, 128);
      if (var31 != null && var31.size() != 0) {
         Exception var10000;
         label160: {
            try {
               var32 = var31.iterator();
            } catch (Exception var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label160;
            }

            while (true) {
               ActivityInfo var3;
               Bundle var4;
               try {
                  if (!var32.hasNext()) {
                     return var1;
                  }

                  var3 = ((ResolveInfo)var32.next()).activityInfo;
                  var4 = var3.metaData;
               } catch (Exception var27) {
                  var10000 = var27;
                  boolean var35 = false;
                  break;
               }

               if (var4 != null) {
                  try {
                     if (!var4.containsKey("android.app.shortcuts")) {
                        continue;
                     }

                     var34 = getXmlResourceParser(var0, var3);
                  } catch (Exception var26) {
                     var10000 = var26;
                     boolean var36 = false;
                     break;
                  }

                  try {
                     var1.addAll(parseShortcutIds(var34));
                  } catch (Throwable var25) {
                     Throwable var29 = var25;
                     if (var34 != null) {
                        try {
                           var34.close();
                        } catch (Throwable var23) {
                           Throwable var33 = var23;

                           label136:
                           try {
                              var29.addSuppressed(var33);
                              break label136;
                           } catch (Exception var22) {
                              var10000 = var22;
                              boolean var37 = false;
                              break;
                           }
                        }
                     }

                     try {
                        throw var29;
                     } catch (Exception var21) {
                        var10000 = var21;
                        boolean var38 = false;
                        break;
                     }
                  }

                  if (var34 != null) {
                     try {
                        var34.close();
                     } catch (Exception var24) {
                        var10000 = var24;
                        boolean var39 = false;
                        break;
                     }
                  }
               }
            }
         }

         Exception var30 = var10000;
         Log.e("ShortcutXmlParser", "Failed to parse the Xml resource: ", var30);
      }

      return var1;
   }
}
