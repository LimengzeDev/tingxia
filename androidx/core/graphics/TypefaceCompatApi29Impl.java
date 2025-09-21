package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.Typeface.CustomFallbackBuilder;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.Font.Builder;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.InputStream;

public class TypefaceCompatApi29Impl extends TypefaceCompatBaseImpl {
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
      // 00: aconst_null
      // 01: astore 9
      // 03: aload 2
      // 04: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries ()[Landroidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry;
      // 07: astore 10
      // 09: aload 10
      // 0b: arraylength
      // 0c: istore 8
      // 0e: bipush 0
      // 0f: istore 7
      // 11: aconst_null
      // 12: astore 1
      // 13: bipush 0
      // 14: istore 5
      // 16: bipush 1
      // 17: istore 6
      // 19: iload 5
      // 1b: iload 8
      // 1d: if_icmpge 87
      // 20: aload 10
      // 22: iload 5
      // 24: aaload
      // 25: astore 2
      // 26: new android/graphics/fonts/Font$Builder
      // 29: astore 11
      // 2b: aload 11
      // 2d: aload 3
      // 2e: aload 2
      // 2f: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getResourceId ()I
      // 32: invokespecial android/graphics/fonts/Font$Builder.<init> (Landroid/content/res/Resources;I)V
      // 35: aload 11
      // 37: aload 2
      // 38: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getWeight ()I
      // 3b: invokevirtual android/graphics/fonts/Font$Builder.setWeight (I)Landroid/graphics/fonts/Font$Builder;
      // 3e: astore 11
      // 40: aload 2
      // 41: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.isItalic ()Z
      // 44: ifeq 4a
      // 47: goto 4d
      // 4a: bipush 0
      // 4b: istore 6
      // 4d: aload 11
      // 4f: iload 6
      // 51: invokevirtual android/graphics/fonts/Font$Builder.setSlant (I)Landroid/graphics/fonts/Font$Builder;
      // 54: aload 2
      // 55: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getTtcIndex ()I
      // 58: invokevirtual android/graphics/fonts/Font$Builder.setTtcIndex (I)Landroid/graphics/fonts/Font$Builder;
      // 5b: aload 2
      // 5c: invokevirtual androidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry.getVariationSettings ()Ljava/lang/String;
      // 5f: invokevirtual android/graphics/fonts/Font$Builder.setFontVariationSettings (Ljava/lang/String;)Landroid/graphics/fonts/Font$Builder;
      // 62: invokevirtual android/graphics/fonts/Font$Builder.build ()Landroid/graphics/fonts/Font;
      // 65: astore 11
      // 67: aload 1
      // 68: ifnonnull 7a
      // 6b: new android/graphics/fonts/FontFamily$Builder
      // 6e: astore 2
      // 6f: aload 2
      // 70: aload 11
      // 72: invokespecial android/graphics/fonts/FontFamily$Builder.<init> (Landroid/graphics/fonts/Font;)V
      // 75: aload 2
      // 76: astore 1
      // 77: goto 81
      // 7a: aload 1
      // 7b: aload 11
      // 7d: invokevirtual android/graphics/fonts/FontFamily$Builder.addFont (Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/FontFamily$Builder;
      // 80: pop
      // 81: iinc 5 1
      // 84: goto 16
      // 87: aload 1
      // 88: ifnonnull 8d
      // 8b: aconst_null
      // 8c: areturn
      // 8d: new android/graphics/fonts/FontStyle
      // 90: astore 2
      // 91: iload 4
      // 93: bipush 1
      // 94: iand
      // 95: ifeq a0
      // 98: sipush 700
      // 9b: istore 5
      // 9d: goto a5
      // a0: sipush 400
      // a3: istore 5
      // a5: iload 7
      // a7: istore 6
      // a9: iload 4
      // ab: bipush 2
      // ac: iand
      // ad: ifeq b3
      // b0: bipush 1
      // b1: istore 6
      // b3: aload 2
      // b4: iload 5
      // b6: iload 6
      // b8: invokespecial android/graphics/fonts/FontStyle.<init> (II)V
      // bb: new android/graphics/Typeface$CustomFallbackBuilder
      // be: astore 3
      // bf: aload 3
      // c0: aload 1
      // c1: invokevirtual android/graphics/fonts/FontFamily$Builder.build ()Landroid/graphics/fonts/FontFamily;
      // c4: invokespecial android/graphics/Typeface$CustomFallbackBuilder.<init> (Landroid/graphics/fonts/FontFamily;)V
      // c7: aload 3
      // c8: aload 2
      // c9: invokevirtual android/graphics/Typeface$CustomFallbackBuilder.setStyle (Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;
      // cc: invokevirtual android/graphics/Typeface$CustomFallbackBuilder.build ()Landroid/graphics/Typeface;
      // cf: astore 1
      // d0: aload 1
      // d1: areturn
      // d2: astore 1
      // d3: aload 9
      // d5: astore 1
      // d6: goto d0
      // d9: astore 2
      // da: goto 81
   }

   @Override
   public Typeface createFromFontInfo(Context param1, CancellationSignal param2, FontsContractCompat.FontInfo[] param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 004: astore 10
      // 006: aload 3
      // 007: arraylength
      // 008: istore 8
      // 00a: bipush 0
      // 00b: istore 7
      // 00d: aconst_null
      // 00e: astore 1
      // 00f: bipush 0
      // 010: istore 5
      // 012: bipush 1
      // 013: istore 6
      // 015: iload 5
      // 017: iload 8
      // 019: if_icmpge 0da
      // 01c: aload 3
      // 01d: iload 5
      // 01f: aaload
      // 020: astore 12
      // 022: aload 1
      // 023: astore 9
      // 025: aload 10
      // 027: aload 12
      // 029: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getUri ()Landroid/net/Uri;
      // 02c: ldc "r"
      // 02e: aload 2
      // 02f: invokevirtual android/content/ContentResolver.openFileDescriptor (Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;
      // 032: astore 11
      // 034: aload 11
      // 036: ifnonnull 04f
      // 039: aload 1
      // 03a: astore 9
      // 03c: aload 11
      // 03e: ifnull 0d1
      // 041: aload 1
      // 042: astore 9
      // 044: aload 11
      // 046: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 049: aload 1
      // 04a: astore 9
      // 04c: goto 0d1
      // 04f: new android/graphics/fonts/Font$Builder
      // 052: astore 9
      // 054: aload 9
      // 056: aload 11
      // 058: invokespecial android/graphics/fonts/Font$Builder.<init> (Landroid/os/ParcelFileDescriptor;)V
      // 05b: aload 9
      // 05d: aload 12
      // 05f: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getWeight ()I
      // 062: invokevirtual android/graphics/fonts/Font$Builder.setWeight (I)Landroid/graphics/fonts/Font$Builder;
      // 065: astore 9
      // 067: aload 12
      // 069: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.isItalic ()Z
      // 06c: ifeq 072
      // 06f: goto 075
      // 072: bipush 0
      // 073: istore 6
      // 075: aload 9
      // 077: iload 6
      // 079: invokevirtual android/graphics/fonts/Font$Builder.setSlant (I)Landroid/graphics/fonts/Font$Builder;
      // 07c: aload 12
      // 07e: invokevirtual androidx/core/provider/FontsContractCompat$FontInfo.getTtcIndex ()I
      // 081: invokevirtual android/graphics/fonts/Font$Builder.setTtcIndex (I)Landroid/graphics/fonts/Font$Builder;
      // 084: invokevirtual android/graphics/fonts/Font$Builder.build ()Landroid/graphics/fonts/Font;
      // 087: astore 9
      // 089: aload 1
      // 08a: ifnonnull 09e
      // 08d: new android/graphics/fonts/FontFamily$Builder
      // 090: dup
      // 091: aload 9
      // 093: invokespecial android/graphics/fonts/FontFamily$Builder.<init> (Landroid/graphics/fonts/Font;)V
      // 096: astore 9
      // 098: aload 9
      // 09a: astore 1
      // 09b: goto 0a5
      // 09e: aload 1
      // 09f: aload 9
      // 0a1: invokevirtual android/graphics/fonts/FontFamily$Builder.addFont (Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/FontFamily$Builder;
      // 0a4: pop
      // 0a5: aload 1
      // 0a6: astore 9
      // 0a8: aload 11
      // 0aa: ifnull 0d1
      // 0ad: goto 041
      // 0b0: astore 12
      // 0b2: aload 11
      // 0b4: ifnull 0cb
      // 0b7: aload 11
      // 0b9: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 0bc: goto 0cb
      // 0bf: astore 11
      // 0c1: aload 1
      // 0c2: astore 9
      // 0c4: aload 12
      // 0c6: aload 11
      // 0c8: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0cb: aload 1
      // 0cc: astore 9
      // 0ce: aload 12
      // 0d0: athrow
      // 0d1: iinc 5 1
      // 0d4: aload 9
      // 0d6: astore 1
      // 0d7: goto 012
      // 0da: aload 1
      // 0db: ifnonnull 0e0
      // 0de: aconst_null
      // 0df: areturn
      // 0e0: new android/graphics/fonts/FontStyle
      // 0e3: astore 2
      // 0e4: iload 4
      // 0e6: bipush 1
      // 0e7: iand
      // 0e8: ifeq 0f3
      // 0eb: sipush 700
      // 0ee: istore 5
      // 0f0: goto 0f8
      // 0f3: sipush 400
      // 0f6: istore 5
      // 0f8: iload 7
      // 0fa: istore 6
      // 0fc: iload 4
      // 0fe: bipush 2
      // 0ff: iand
      // 100: ifeq 106
      // 103: bipush 1
      // 104: istore 6
      // 106: aload 2
      // 107: iload 5
      // 109: iload 6
      // 10b: invokespecial android/graphics/fonts/FontStyle.<init> (II)V
      // 10e: new android/graphics/Typeface$CustomFallbackBuilder
      // 111: astore 3
      // 112: aload 3
      // 113: aload 1
      // 114: invokevirtual android/graphics/fonts/FontFamily$Builder.build ()Landroid/graphics/fonts/FontFamily;
      // 117: invokespecial android/graphics/Typeface$CustomFallbackBuilder.<init> (Landroid/graphics/fonts/FontFamily;)V
      // 11a: aload 3
      // 11b: aload 2
      // 11c: invokevirtual android/graphics/Typeface$CustomFallbackBuilder.setStyle (Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;
      // 11f: invokevirtual android/graphics/Typeface$CustomFallbackBuilder.build ()Landroid/graphics/Typeface;
      // 122: astore 1
      // 123: aload 1
      // 124: areturn
      // 125: astore 1
      // 126: aconst_null
      // 127: areturn
      // 128: astore 1
      // 129: goto 0d1
   }

   @Override
   protected Typeface createFromInputStream(Context var1, InputStream var2) {
      throw new RuntimeException("Do not use this function in API 29 or later.");
   }

   @Override
   public Typeface createFromResourcesFontFile(Context var1, Resources var2, int var3, String var4, int var5) {
      try {
         Builder var7 = new Builder(var2, var3);
         Font var8 = var7.build();
         android.graphics.fonts.FontFamily.Builder var9 = new android.graphics.fonts.FontFamily.Builder(var8);
         FontFamily var10 = var9.build();
         CustomFallbackBuilder var11 = new CustomFallbackBuilder(var10);
         return var11.setStyle(var8.getStyle()).build();
      } catch (Exception var6) {
         return null;
      }
   }

   @Override
   protected FontsContractCompat.FontInfo findBestInfo(FontsContractCompat.FontInfo[] var1, int var2) {
      throw new RuntimeException("Do not use this function in API 29 or later.");
   }
}
