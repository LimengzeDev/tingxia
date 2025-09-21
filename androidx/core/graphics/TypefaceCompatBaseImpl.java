package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

class TypefaceCompatBaseImpl {
   private static final int INVALID_KEY = 0;
   private static final String TAG = "TypefaceCompatBaseImpl";
   private ConcurrentHashMap<Long, FontResourcesParserCompat.FontFamilyFilesResourceEntry> mFontFamilies = new ConcurrentHashMap<>();

   private void addFontFamily(Typeface var1, FontResourcesParserCompat.FontFamilyFilesResourceEntry var2) {
      long var3 = getUniqueKey(var1);
      if (var3 != 0L) {
         this.mFontFamilies.put(var3, var2);
      }
   }

   private FontResourcesParserCompat.FontFileResourceEntry findBestEntry(FontResourcesParserCompat.FontFamilyFilesResourceEntry var1, int var2) {
      return findBestFont(var1.getEntries(), var2, new TypefaceCompatBaseImpl.StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry>(this) {
         final TypefaceCompatBaseImpl this$0;

         {
            this.this$0 = var1;
         }

         public int getWeight(FontResourcesParserCompat.FontFileResourceEntry var1) {
            return var1.getWeight();
         }

         public boolean isItalic(FontResourcesParserCompat.FontFileResourceEntry var1) {
            return var1.isItalic();
         }
      });
   }

   private static <T> T findBestFont(T[] var0, int var1, TypefaceCompatBaseImpl.StyleExtractor<T> var2) {
      short var3;
      if ((var1 & 1) == 0) {
         var3 = 400;
      } else {
         var3 = 700;
      }

      boolean var8;
      if ((var1 & 2) != 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      Object var9 = null;
      int var4 = Integer.MAX_VALUE;
      int var7 = var0.length;
      var1 = 0;

      while (var1 < var7) {
         Object var10 = var0[var1];
         int var6 = Math.abs(var2.getWeight(var10) - var3);
         byte var5;
         if (var2.isItalic(var10) == var8) {
            var5 = 0;
         } else {
            var5 = 1;
         }

         label31: {
            var6 = var6 * 2 + var5;
            if (var9 != null) {
               var5 = var4;
               if (var4 <= var6) {
                  break label31;
               }
            }

            var9 = var10;
            var5 = var6;
         }

         var1++;
         var4 = var5;
      }

      return (T)var9;
   }

   private static long getUniqueKey(Typeface var0) {
      if (var0 == null) {
         return 0L;
      } else {
         try {
            Field var3 = Typeface.class.getDeclaredField("native_instance");
            var3.setAccessible(true);
            return ((Number)var3.get(var0)).longValue();
         } catch (NoSuchFieldException var4) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", var4);
            return 0L;
         } catch (IllegalAccessException var5) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", var5);
            return 0L;
         }
      }
   }

   public Typeface createFromFontFamilyFilesResourceEntry(Context var1, FontResourcesParserCompat.FontFamilyFilesResourceEntry var2, Resources var3, int var4) {
      FontResourcesParserCompat.FontFileResourceEntry var5 = this.findBestEntry(var2, var4);
      if (var5 == null) {
         return null;
      } else {
         Typeface var6 = TypefaceCompat.createFromResourcesFontFile(var1, var3, var5.getResourceId(), var5.getFileName(), var4);
         this.addFontFamily(var6, var2);
         return var6;
      }
   }

   public Typeface createFromFontInfo(Context var1, CancellationSignal var2, FontsContractCompat.FontInfo[] var3, int var4) {
      int var5 = var3.length;
      Object var6 = null;
      if (var5 < 1) {
         return null;
      } else {
         FontsContractCompat.FontInfo var19 = this.findBestInfo(var3, var4);

         label78: {
            label77: {
               label76: {
                  try {
                     var20 = var1.getContentResolver().openInputStream(var19.getUri());
                     break label76;
                  } catch (IOException var17) {
                  } finally {
                     ;
                  }

                  var20 = null;
                  break label77;
               }

               try {
                  var1 = this.createFromInputStream((Context)var1, var20);
                  break label78;
               } catch (IOException var15) {
                  var1 = var15;
               } finally {
                  TypefaceCompatUtil.closeQuietly(var20);
                  throw var1;
               }
            }

            TypefaceCompatUtil.closeQuietly(var20);
            return null;
         }

         TypefaceCompatUtil.closeQuietly(var20);
         return (Typeface)var1;
      }
   }

   protected Typeface createFromInputStream(Context param1, InputStream param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic androidx/core/graphics/TypefaceCompatUtil.getTempFile (Landroid/content/Context;)Ljava/io/File;
      // 04: astore 1
      // 05: aload 1
      // 06: ifnonnull 0b
      // 09: aconst_null
      // 0a: areturn
      // 0b: aload 1
      // 0c: aload 2
      // 0d: invokestatic androidx/core/graphics/TypefaceCompatUtil.copyToFile (Ljava/io/File;Ljava/io/InputStream;)Z
      // 10: istore 3
      // 11: iload 3
      // 12: ifne 1c
      // 15: aload 1
      // 16: invokevirtual java/io/File.delete ()Z
      // 19: pop
      // 1a: aconst_null
      // 1b: areturn
      // 1c: aload 1
      // 1d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 20: invokestatic android/graphics/Typeface.createFromFile (Ljava/lang/String;)Landroid/graphics/Typeface;
      // 23: astore 2
      // 24: aload 1
      // 25: invokevirtual java/io/File.delete ()Z
      // 28: pop
      // 29: aload 2
      // 2a: areturn
      // 2b: astore 2
      // 2c: aload 1
      // 2d: invokevirtual java/io/File.delete ()Z
      // 30: pop
      // 31: aload 2
      // 32: athrow
      // 33: astore 2
      // 34: aload 1
      // 35: invokevirtual java/io/File.delete ()Z
      // 38: pop
      // 39: aconst_null
      // 3a: areturn
   }

   public Typeface createFromResourcesFontFile(Context param1, Resources param2, int param3, String param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic androidx/core/graphics/TypefaceCompatUtil.getTempFile (Landroid/content/Context;)Ljava/io/File;
      // 04: astore 1
      // 05: aload 1
      // 06: ifnonnull 0b
      // 09: aconst_null
      // 0a: areturn
      // 0b: aload 1
      // 0c: aload 2
      // 0d: iload 3
      // 0e: invokestatic androidx/core/graphics/TypefaceCompatUtil.copyToFile (Ljava/io/File;Landroid/content/res/Resources;I)Z
      // 11: istore 6
      // 13: iload 6
      // 15: ifne 1f
      // 18: aload 1
      // 19: invokevirtual java/io/File.delete ()Z
      // 1c: pop
      // 1d: aconst_null
      // 1e: areturn
      // 1f: aload 1
      // 20: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 23: invokestatic android/graphics/Typeface.createFromFile (Ljava/lang/String;)Landroid/graphics/Typeface;
      // 26: astore 2
      // 27: aload 1
      // 28: invokevirtual java/io/File.delete ()Z
      // 2b: pop
      // 2c: aload 2
      // 2d: areturn
      // 2e: astore 2
      // 2f: aload 1
      // 30: invokevirtual java/io/File.delete ()Z
      // 33: pop
      // 34: aload 2
      // 35: athrow
      // 36: astore 2
      // 37: aload 1
      // 38: invokevirtual java/io/File.delete ()Z
      // 3b: pop
      // 3c: aconst_null
      // 3d: areturn
   }

   protected FontsContractCompat.FontInfo findBestInfo(FontsContractCompat.FontInfo[] var1, int var2) {
      return findBestFont(var1, var2, new TypefaceCompatBaseImpl.StyleExtractor<FontsContractCompat.FontInfo>(this) {
         final TypefaceCompatBaseImpl this$0;

         {
            this.this$0 = var1;
         }

         public int getWeight(FontsContractCompat.FontInfo var1) {
            return var1.getWeight();
         }

         public boolean isItalic(FontsContractCompat.FontInfo var1) {
            return var1.isItalic();
         }
      });
   }

   FontResourcesParserCompat.FontFamilyFilesResourceEntry getFontFamily(Typeface var1) {
      long var2 = getUniqueKey(var1);
      return var2 == 0L ? null : this.mFontFamilies.get(var2);
   }

   private interface StyleExtractor<T> {
      int getWeight(T var1);

      boolean isItalic(T var1);
   }
}
