package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
   private static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
   private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
   private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
   private static final String TAG = "TypefaceCompatApi21Impl";
   private static Method sAddFontWeightStyle;
   private static Method sCreateFromFamiliesWithDefault;
   private static Class<?> sFontFamily;
   private static Constructor<?> sFontFamilyCtor;
   private static boolean sHasInitBeenCalled;

   private static boolean addFontWeightStyle(Object var0, String var1, int var2, boolean var3) {
      init();

      try {
         return (Boolean)sAddFontWeightStyle.invoke(var0, var1, var2, var3);
      } catch (IllegalAccessException var4) {
         var0 = var4;
      } catch (InvocationTargetException var5) {
         var0 = var5;
      }

      throw new RuntimeException((Throwable)var0);
   }

   private static Typeface createFromFamiliesWithDefault(Object var0) {
      init();

      try {
         Object var1 = Array.newInstance(sFontFamily, 1);
         Array.set(var1, 0, var0);
         return (Typeface)sCreateFromFamiliesWithDefault.invoke(null, var1);
      } catch (IllegalAccessException var2) {
         var0 = var2;
      } catch (InvocationTargetException var3) {
         var0 = var3;
      }

      throw new RuntimeException((Throwable)var0);
   }

   private File getFile(ParcelFileDescriptor var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("/proc/self/fd/");
         var2.append(var1.getFd());
         String var4 = Os.readlink(var2.toString());
         if (OsConstants.S_ISREG(Os.stat(var4).st_mode)) {
            return new File(var4);
         }
      } catch (ErrnoException var3) {
      }

      return null;
   }

   private static void init() {
      if (!sHasInitBeenCalled) {
         sHasInitBeenCalled = true;
         Constructor var1 = null;

         Method var2;
         Class var3;
         Object var7;
         label20: {
            Constructor var4;
            label19: {
               try {
                  var3 = Class.forName("android.graphics.FontFamily");
                  var4 = var3.getConstructor();
                  var7 = var3.getMethod("addFontWeightStyle", String.class, int.class, boolean.class);
                  var2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(var3, 1).getClass());
                  break label19;
               } catch (ClassNotFoundException var5) {
                  var7 = var5;
               } catch (NoSuchMethodException var6) {
                  var7 = var6;
               }

               Log.e("TypefaceCompatApi21Impl", var7.getClass().getName(), (Throwable)var7);
               var2 = null;
               var3 = null;
               var7 = var3;
               break label20;
            }

            var1 = var4;
         }

         sFontFamilyCtor = var1;
         sFontFamily = var3;
         sAddFontWeightStyle = (Method)var7;
         sCreateFromFamiliesWithDefault = var2;
      }
   }

   private static Object newFamily() {
      init();

      Object var0;
      try {
         return sFontFamilyCtor.newInstance();
      } catch (IllegalAccessException var1) {
         var0 = var1;
      } catch (InstantiationException var2) {
         var0 = var2;
      } catch (InvocationTargetException var3) {
         var0 = var3;
      }

      throw new RuntimeException((Throwable)var0);
   }

   @Override
   public Typeface createFromFontFamilyFilesResourceEntry(
      Context param1, FontResourcesParserCompat.FontFamilyFilesResourceEntry param2, Resources param3, int param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic androidx/core/graphics/TypefaceCompatApi21Impl.newFamily ()Ljava/lang/Object;
      // 03: astore 7
      // 05: aload 2
      // 06: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries ()[Landroidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry;
      // 09: astore 8
      // 0b: aload 8
      // 0d: arraylength
      // 0e: istore 5
      // 10: bipush 0
      // 11: istore 4
      // 13: iload 4
      // 15: iload 5
      // 17: if_icmpge 80
      // 1a: aload 8
      // 1c: iload 4
      // 1e: aaload
      // 1f: astore 9
      // 21: aload 1
      // 22: invokestatic androidx/core/graphics/TypefaceCompatUtil.getTempFile (Landroid/content/Context;)Ljava/io/File;
      // 25: astore 2
      // 26: aload 2
      // 27: ifnonnull 2c
      // 2a: aconst_null
      // 2b: areturn
      // 2c: aload 2
      // 2d: aload 3
      // 2e: aload 9
      // 30: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getResourceId ()I
      // 33: invokestatic androidx/core/graphics/TypefaceCompatUtil.copyToFile (Ljava/io/File;Landroid/content/res/Resources;I)Z
      // 36: istore 6
      // 38: iload 6
      // 3a: ifne 44
      // 3d: aload 2
      // 3e: invokevirtual java/io/File.delete ()Z
      // 41: pop
      // 42: aconst_null
      // 43: areturn
      // 44: aload 7
      // 46: aload 2
      // 47: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 4a: aload 9
      // 4c: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getWeight ()I
      // 4f: aload 9
      // 51: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.isItalic ()Z
      // 54: invokestatic androidx/core/graphics/TypefaceCompatApi21Impl.addFontWeightStyle (Ljava/lang/Object;Ljava/lang/String;IZ)Z
      // 57: istore 6
      // 59: iload 6
      // 5b: ifne 65
      // 5e: aload 2
      // 5f: invokevirtual java/io/File.delete ()Z
      // 62: pop
      // 63: aconst_null
      // 64: areturn
      // 65: aload 2
      // 66: invokevirtual java/io/File.delete ()Z
      // 69: pop
      // 6a: iinc 4 1
      // 6d: goto 13
      // 70: astore 1
      // 71: aload 2
      // 72: invokevirtual java/io/File.delete ()Z
      // 75: pop
      // 76: aload 1
      // 77: athrow
      // 78: astore 1
      // 79: aload 2
      // 7a: invokevirtual java/io/File.delete ()Z
      // 7d: pop
      // 7e: aconst_null
      // 7f: areturn
      // 80: aload 7
      // 82: invokestatic androidx/core/graphics/TypefaceCompatApi21Impl.createFromFamiliesWithDefault (Ljava/lang/Object;)Landroid/graphics/Typeface;
      // 85: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Typeface createFromFontInfo(Context var1, CancellationSignal var2, FontsContractCompat.FontInfo[] var3, int var4) {
      if (var3.length < 1) {
         return null;
      } else {
         FontsContractCompat.FontInfo var5 = this.findBestInfo(var3, var4);
         ContentResolver var188 = var1.getContentResolver();

         try {
            var186 = var188.openFileDescriptor(var5.getUri(), "r", var2);
         } catch (IOException var181) {
            boolean var10001 = false;
            return null;
         }

         if (var186 == null) {
            if (var186 != null) {
               try {
                  var186.close();
               } catch (IOException var170) {
                  boolean var192 = false;
                  return null;
               }
            }

            return null;
         } else {
            Throwable var10000;
            label855: {
               try {
                  var189 = this.getFile(var186);
               } catch (Throwable var180) {
                  var10000 = var180;
                  boolean var193 = false;
                  break label855;
               }

               label856: {
                  if (var189 != null) {
                     try {
                        if (var189.canRead()) {
                           break label856;
                        }
                     } catch (Throwable var179) {
                        var10000 = var179;
                        boolean var194 = false;
                        break label855;
                     }
                  }

                  try {
                     var190 = new FileInputStream(var186.getFileDescriptor());
                  } catch (Throwable var178) {
                     var10000 = var178;
                     boolean var195 = false;
                     break label855;
                  }

                  try {
                     var183 = super.createFromInputStream(var1, var190);
                  } catch (Throwable var177) {
                     Throwable var182 = var177;

                     try {
                        var190.close();
                     } catch (Throwable var174) {
                        Throwable var191 = var174;

                        label815:
                        try {
                           var182.addSuppressed(var191);
                           break label815;
                        } catch (Throwable var173) {
                           var10000 = var173;
                           boolean var196 = false;
                           break label855;
                        }
                     }

                     try {
                        throw var182;
                     } catch (Throwable var169) {
                        var10000 = var169;
                        boolean var197 = false;
                        break label855;
                     }
                  }

                  try {
                     var190.close();
                  } catch (Throwable var176) {
                     var10000 = var176;
                     boolean var198 = false;
                     break label855;
                  }

                  if (var186 != null) {
                     try {
                        var186.close();
                     } catch (IOException var172) {
                        boolean var199 = false;
                        return null;
                     }
                  }

                  return var183;
               }

               try {
                  var185 = Typeface.createFromFile(var189);
               } catch (Throwable var175) {
                  var10000 = var175;
                  boolean var200 = false;
                  break label855;
               }

               if (var186 != null) {
                  try {
                     var186.close();
                  } catch (IOException var171) {
                     boolean var203 = false;
                     return null;
                  }
               }

               return var185;
            }

            Throwable var184 = var10000;
            if (var186 != null) {
               try {
                  var186.close();
               } catch (Throwable var168) {
                  Throwable var187 = var168;

                  label793:
                  try {
                     var184.addSuppressed(var187);
                     break label793;
                  } catch (IOException var167) {
                     boolean var201 = false;
                     return null;
                  }
               }
            }

            try {
               throw var184;
            } catch (IOException var166) {
               boolean var202 = false;
               return null;
            }
         }
      }
   }
}
