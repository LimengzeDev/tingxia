package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.extractor.jpeg.JpegExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import com.google.android.exoplayer2.extractor.ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.exoplayer2.util.FileTypes;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class DefaultExtractorsFactory implements ExtractorsFactory {
   private static final int[] DEFAULT_EXTRACTOR_ORDER = new int[]{5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
   private static final DefaultExtractorsFactory.FlacExtensionLoader FLAC_EXTENSION_LOADER = new DefaultExtractorsFactory.FlacExtensionLoader();
   private int adtsFlags;
   private int amrFlags;
   private boolean constantBitrateSeekingAlwaysEnabled;
   private boolean constantBitrateSeekingEnabled;
   private int flacFlags;
   private int fragmentedMp4Flags;
   private int matroskaFlags;
   private int mp3Flags;
   private int mp4Flags;
   private int tsFlags;
   private int tsMode = 1;
   private int tsTimestampSearchBytes = 112800;

   private void addExtractorsForFileType(int var1, List<Extractor> var2) {
      byte var3 = 2;
      switch (var1) {
         case 0:
            var2.add(new Ac3Extractor());
            break;
         case 1:
            var2.add(new Ac4Extractor());
            break;
         case 2:
            var1 = this.adtsFlags;
            byte var10 = this.constantBitrateSeekingEnabled;
            if (!this.constantBitrateSeekingAlwaysEnabled) {
               var3 = 0;
            }

            var2.add(new AdtsExtractor(var3 | var1 | var10));
            break;
         case 3:
            var1 = this.amrFlags;
            byte var9 = this.constantBitrateSeekingEnabled;
            if (!this.constantBitrateSeekingAlwaysEnabled) {
               var3 = 0;
            }

            var2.add(new AmrExtractor(var3 | var1 | var9));
            break;
         case 4:
            Extractor var5 = FLAC_EXTENSION_LOADER.getExtractor(this.flacFlags);
            if (var5 != null) {
               var2.add(var5);
            } else {
               var2.add(new FlacExtractor(this.flacFlags));
            }
            break;
         case 5:
            var2.add(new FlvExtractor());
            break;
         case 6:
            var2.add(new MatroskaExtractor(this.matroskaFlags));
            break;
         case 7:
            var1 = this.mp3Flags;
            byte var4 = this.constantBitrateSeekingEnabled;
            if (!this.constantBitrateSeekingAlwaysEnabled) {
               var3 = 0;
            }

            var2.add(new Mp3Extractor(var3 | var1 | var4));
            break;
         case 8:
            var2.add(new FragmentedMp4Extractor(this.fragmentedMp4Flags));
            var2.add(new Mp4Extractor(this.mp4Flags));
            break;
         case 9:
            var2.add(new OggExtractor());
            break;
         case 10:
            var2.add(new PsExtractor());
            break;
         case 11:
            var2.add(new TsExtractor(this.tsMode, this.tsFlags, this.tsTimestampSearchBytes));
            break;
         case 12:
            var2.add(new WavExtractor());
         case 13:
         default:
            break;
         case 14:
            var2.add(new JpegExtractor());
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Extractor[] createExtractors() {
      synchronized (this){} // $VF: monitorenter 

      Extractor[] var5;
      try {
         Uri var1 = Uri.EMPTY;
         HashMap var2 = new HashMap();
         var5 = this.createExtractors(var1, var2);
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Extractor[] createExtractors(Uri var1, Map<String, List<String>> var2) {
      synchronized (this){} // $VF: monitorenter 

      label340: {
         Throwable var10000;
         label344: {
            int var5;
            ArrayList var8;
            try {
               var8 = new ArrayList(14);
               var5 = FileTypes.inferFileTypeFromResponseHeaders(var2);
            } catch (Throwable var64) {
               var10000 = var64;
               boolean var10001 = false;
               break label344;
            }

            if (var5 != -1) {
               try {
                  this.addExtractorsForFileType(var5, var8);
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var68 = false;
                  break label344;
               }
            }

            int var6;
            try {
               var6 = FileTypes.inferFileTypeFromUri(var1);
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var69 = false;
               break label344;
            }

            if (var6 != -1 && var6 != var5) {
               try {
                  this.addExtractorsForFileType(var6, var8);
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var70 = false;
                  break label344;
               }
            }

            int var4;
            try {
               var65 = DEFAULT_EXTRACTOR_ORDER;
               var4 = var65.length;
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var71 = false;
               break label344;
            }

            int var3 = 0;

            while (true) {
               if (var3 >= var4) {
                  try {
                     var67 = var8.toArray(new Extractor[var8.size()]);
                     break label340;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var73 = false;
                     break;
                  }
               }

               int var7 = var65[var3];
               if (var7 != var5 && var7 != var6) {
                  try {
                     this.addExtractorsForFileType(var7, var8);
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var72 = false;
                     break;
                  }
               }

               var3++;
            }
         }

         Throwable var66 = var10000;
         // $VF: monitorexit
         throw var66;
      }

      // $VF: monitorexit
      return var67;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setAdtsExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.adtsFlags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setAmrExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.amrFlags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setConstantBitrateSeekingAlwaysEnabled(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.constantBitrateSeekingAlwaysEnabled = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setConstantBitrateSeekingEnabled(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.constantBitrateSeekingEnabled = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setFlacExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.flacFlags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setFragmentedMp4ExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.fragmentedMp4Flags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setMatroskaExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.matroskaFlags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setMp3ExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mp3Flags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setMp4ExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mp4Flags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setTsExtractorFlags(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.tsFlags = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setTsExtractorMode(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.tsMode = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DefaultExtractorsFactory setTsExtractorTimestampSearchBytes(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.tsTimestampSearchBytes = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   private static final class FlacExtensionLoader {
      private final AtomicBoolean extensionLoaded = new AtomicBoolean(false);
      private Constructor<? extends Extractor> extractorConstructor;

      public FlacExtensionLoader() {
      }

      private Constructor<? extends Extractor> maybeLoadExtractorConstructor() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extensionLoaded Ljava/util/concurrent/atomic/AtomicBoolean;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extensionLoaded Ljava/util/concurrent/atomic/AtomicBoolean;
         // 0b: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
         // 0e: ifeq 1a
         // 11: aload 0
         // 12: getfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extractorConstructor Ljava/lang/reflect/Constructor;
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: areturn
         // 1a: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
         // 1d: ldc "com.google.android.exoplayer2.ext.flac.FlacLibrary"
         // 1f: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
         // 22: ldc "isAvailable"
         // 24: bipush 0
         // 25: anewarray 47
         // 28: invokevirtual java/lang/Class.getMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
         // 2b: aconst_null
         // 2c: bipush 0
         // 2d: anewarray 4
         // 30: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
         // 33: invokevirtual java/lang/Boolean.equals (Ljava/lang/Object;)Z
         // 36: ifeq 65
         // 39: aload 0
         // 3a: ldc "com.google.android.exoplayer2.ext.flac.FlacExtractor"
         // 3c: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
         // 3f: ldc com/google/android/exoplayer2/extractor/Extractor
         // 41: invokevirtual java/lang/Class.asSubclass (Ljava/lang/Class;)Ljava/lang/Class;
         // 44: bipush 1
         // 45: anewarray 47
         // 48: dup
         // 49: bipush 0
         // 4a: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
         // 4d: aastore
         // 4e: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
         // 51: putfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extractorConstructor Ljava/lang/reflect/Constructor;
         // 54: goto 65
         // 57: astore 2
         // 58: new java/lang/RuntimeException
         // 5b: astore 3
         // 5c: aload 3
         // 5d: ldc "Error instantiating FLAC extension"
         // 5f: aload 2
         // 60: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
         // 63: aload 3
         // 64: athrow
         // 65: aload 0
         // 66: getfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extensionLoaded Ljava/util/concurrent/atomic/AtomicBoolean;
         // 69: bipush 1
         // 6a: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
         // 6d: aload 0
         // 6e: getfield com/google/android/exoplayer2/extractor/DefaultExtractorsFactory$FlacExtensionLoader.extractorConstructor Ljava/lang/reflect/Constructor;
         // 71: astore 2
         // 72: aload 1
         // 73: monitorexit
         // 74: aload 2
         // 75: areturn
         // 76: astore 2
         // 77: aload 1
         // 78: monitorexit
         // 79: aload 2
         // 7a: athrow
         // 7b: astore 2
         // 7c: goto 65
      }

      public Extractor getExtractor(int var1) {
         Constructor var2 = this.maybeLoadExtractorConstructor();
         if (var2 == null) {
            return null;
         } else {
            try {
               return (Extractor)var2.newInstance(var1);
            } catch (Exception var3) {
               throw new IllegalStateException("Unexpected error creating FLAC extractor", var3);
            }
         }
      }
   }
}
