package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.mediacodec.DefaultMediaCodecAdapterFactory;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.spherical.CameraMotionRenderer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

public class DefaultRenderersFactory implements RenderersFactory {
   public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000L;
   public static final int EXTENSION_RENDERER_MODE_OFF = 0;
   public static final int EXTENSION_RENDERER_MODE_ON = 1;
   public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
   public static final int MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY = 50;
   private static final String TAG = "DefaultRenderersFactory";
   private long allowedVideoJoiningTimeMs;
   private final DefaultMediaCodecAdapterFactory codecAdapterFactory;
   private final Context context;
   private boolean enableAudioTrackPlaybackParams;
   private boolean enableDecoderFallback;
   private boolean enableFloatOutput;
   private boolean enableOffload;
   private int extensionRendererMode;
   private MediaCodecSelector mediaCodecSelector;

   public DefaultRenderersFactory(Context var1) {
      this.context = var1;
      this.codecAdapterFactory = new DefaultMediaCodecAdapterFactory();
      this.extensionRendererMode = 0;
      this.allowedVideoJoiningTimeMs = 5000L;
      this.mediaCodecSelector = MediaCodecSelector.DEFAULT;
   }

   protected void buildAudioRenderers(
      Context param1,
      int param2,
      MediaCodecSelector param3,
      boolean param4,
      AudioSink param5,
      Handler param6,
      AudioRendererEventListener param7,
      ArrayList<Renderer> param8
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 8
      // 002: new com/google/android/exoplayer2/audio/MediaCodecAudioRenderer
      // 005: dup
      // 006: aload 1
      // 007: aload 0
      // 008: invokevirtual com/google/android/exoplayer2/DefaultRenderersFactory.getCodecAdapterFactory ()Lcom/google/android/exoplayer2/mediacodec/MediaCodecAdapter$Factory;
      // 00b: aload 3
      // 00c: iload 4
      // 00e: aload 6
      // 010: aload 7
      // 012: aload 5
      // 014: invokespecial com/google/android/exoplayer2/audio/MediaCodecAudioRenderer.<init> (Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecAdapter$Factory;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;ZLandroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/audio/AudioSink;)V
      // 017: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 01a: pop
      // 01b: iload 2
      // 01c: ifne 020
      // 01f: return
      // 020: aload 8
      // 022: invokevirtual java/util/ArrayList.size ()I
      // 025: istore 10
      // 027: iload 10
      // 029: istore 9
      // 02b: iload 2
      // 02c: bipush 2
      // 02d: if_icmpne 036
      // 030: iload 10
      // 032: bipush 1
      // 033: isub
      // 034: istore 9
      // 036: ldc "com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer"
      // 038: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 03b: bipush 3
      // 03c: anewarray 93
      // 03f: dup
      // 040: bipush 0
      // 041: ldc android/os/Handler
      // 043: aastore
      // 044: dup
      // 045: bipush 1
      // 046: ldc com/google/android/exoplayer2/audio/AudioRendererEventListener
      // 048: aastore
      // 049: dup
      // 04a: bipush 2
      // 04b: ldc com/google/android/exoplayer2/audio/AudioSink
      // 04d: aastore
      // 04e: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 051: bipush 3
      // 052: anewarray 4
      // 055: dup
      // 056: bipush 0
      // 057: aload 6
      // 059: aastore
      // 05a: dup
      // 05b: bipush 1
      // 05c: aload 7
      // 05e: aastore
      // 05f: dup
      // 060: bipush 2
      // 061: aload 5
      // 063: aastore
      // 064: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 067: checkcast com/google/android/exoplayer2/Renderer
      // 06a: astore 1
      // 06b: iload 9
      // 06d: bipush 1
      // 06e: iadd
      // 06f: istore 2
      // 070: aload 8
      // 072: iload 9
      // 074: aload 1
      // 075: invokevirtual java/util/ArrayList.add (ILjava/lang/Object;)V
      // 078: ldc "DefaultRenderersFactory"
      // 07a: ldc "Loaded LibopusAudioRenderer."
      // 07c: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 07f: goto 098
      // 082: astore 1
      // 083: iload 2
      // 084: istore 9
      // 086: goto 095
      // 089: astore 1
      // 08a: new java/lang/RuntimeException
      // 08d: dup
      // 08e: ldc "Error instantiating Opus extension"
      // 090: aload 1
      // 091: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 094: athrow
      // 095: iload 9
      // 097: istore 2
      // 098: ldc "com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer"
      // 09a: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 09d: bipush 3
      // 09e: anewarray 93
      // 0a1: dup
      // 0a2: bipush 0
      // 0a3: ldc android/os/Handler
      // 0a5: aastore
      // 0a6: dup
      // 0a7: bipush 1
      // 0a8: ldc com/google/android/exoplayer2/audio/AudioRendererEventListener
      // 0aa: aastore
      // 0ab: dup
      // 0ac: bipush 2
      // 0ad: ldc com/google/android/exoplayer2/audio/AudioSink
      // 0af: aastore
      // 0b0: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 0b3: bipush 3
      // 0b4: anewarray 4
      // 0b7: dup
      // 0b8: bipush 0
      // 0b9: aload 6
      // 0bb: aastore
      // 0bc: dup
      // 0bd: bipush 1
      // 0be: aload 7
      // 0c0: aastore
      // 0c1: dup
      // 0c2: bipush 2
      // 0c3: aload 5
      // 0c5: aastore
      // 0c6: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 0c9: checkcast com/google/android/exoplayer2/Renderer
      // 0cc: astore 1
      // 0cd: iload 2
      // 0ce: bipush 1
      // 0cf: iadd
      // 0d0: istore 9
      // 0d2: aload 8
      // 0d4: iload 2
      // 0d5: aload 1
      // 0d6: invokevirtual java/util/ArrayList.add (ILjava/lang/Object;)V
      // 0d9: ldc "DefaultRenderersFactory"
      // 0db: ldc "Loaded LibflacAudioRenderer."
      // 0dd: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 0e0: goto 0f9
      // 0e3: astore 1
      // 0e4: iload 9
      // 0e6: istore 2
      // 0e7: goto 0f6
      // 0ea: astore 1
      // 0eb: new java/lang/RuntimeException
      // 0ee: dup
      // 0ef: ldc "Error instantiating FLAC extension"
      // 0f1: aload 1
      // 0f2: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0f5: athrow
      // 0f6: iload 2
      // 0f7: istore 9
      // 0f9: aload 8
      // 0fb: iload 9
      // 0fd: ldc "com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer"
      // 0ff: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 102: bipush 3
      // 103: anewarray 93
      // 106: dup
      // 107: bipush 0
      // 108: ldc android/os/Handler
      // 10a: aastore
      // 10b: dup
      // 10c: bipush 1
      // 10d: ldc com/google/android/exoplayer2/audio/AudioRendererEventListener
      // 10f: aastore
      // 110: dup
      // 111: bipush 2
      // 112: ldc com/google/android/exoplayer2/audio/AudioSink
      // 114: aastore
      // 115: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 118: bipush 3
      // 119: anewarray 4
      // 11c: dup
      // 11d: bipush 0
      // 11e: aload 6
      // 120: aastore
      // 121: dup
      // 122: bipush 1
      // 123: aload 7
      // 125: aastore
      // 126: dup
      // 127: bipush 2
      // 128: aload 5
      // 12a: aastore
      // 12b: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 12e: checkcast com/google/android/exoplayer2/Renderer
      // 131: invokevirtual java/util/ArrayList.add (ILjava/lang/Object;)V
      // 134: ldc "DefaultRenderersFactory"
      // 136: ldc "Loaded FfmpegAudioRenderer."
      // 138: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 13b: goto 14a
      // 13e: astore 1
      // 13f: new java/lang/RuntimeException
      // 142: dup
      // 143: ldc "Error instantiating FFmpeg extension"
      // 145: aload 1
      // 146: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 149: athrow
      // 14a: return
      // 14b: astore 1
      // 14c: goto 095
      // 14f: astore 1
      // 150: goto 0f6
      // 153: astore 1
      // 154: goto 14a
   }

   protected AudioSink buildAudioSink(Context var1, boolean var2, boolean var3, boolean var4) {
      return new DefaultAudioSink.Builder()
         .setAudioCapabilities(AudioCapabilities.getCapabilities(var1))
         .setEnableFloatOutput(var2)
         .setEnableAudioTrackPlaybackParams(var3)
         .setOffloadMode(var4)
         .build();
   }

   protected void buildCameraMotionRenderers(Context var1, int var2, ArrayList<Renderer> var3) {
      var3.add(new CameraMotionRenderer());
   }

   protected void buildMetadataRenderers(Context var1, MetadataOutput var2, Looper var3, int var4, ArrayList<Renderer> var5) {
      var5.add(new MetadataRenderer(var2, var3));
   }

   protected void buildMiscellaneousRenderers(Context var1, Handler var2, int var3, ArrayList<Renderer> var4) {
   }

   protected void buildTextRenderers(Context var1, TextOutput var2, Looper var3, int var4, ArrayList<Renderer> var5) {
      var5.add(new TextRenderer(var2, var3));
   }

   protected void buildVideoRenderers(
      Context param1,
      int param2,
      MediaCodecSelector param3,
      boolean param4,
      Handler param5,
      VideoRendererEventListener param6,
      long param7,
      ArrayList<Renderer> param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 9
      // 002: new com/google/android/exoplayer2/video/MediaCodecVideoRenderer
      // 005: dup
      // 006: aload 1
      // 007: aload 0
      // 008: invokevirtual com/google/android/exoplayer2/DefaultRenderersFactory.getCodecAdapterFactory ()Lcom/google/android/exoplayer2/mediacodec/MediaCodecAdapter$Factory;
      // 00b: aload 3
      // 00c: lload 7
      // 00e: iload 4
      // 010: aload 5
      // 012: aload 6
      // 014: bipush 50
      // 016: invokespecial com/google/android/exoplayer2/video/MediaCodecVideoRenderer.<init> (Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecAdapter$Factory;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;JZLandroid/os/Handler;Lcom/google/android/exoplayer2/video/VideoRendererEventListener;I)V
      // 019: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 01c: pop
      // 01d: iload 2
      // 01e: ifne 022
      // 021: return
      // 022: aload 9
      // 024: invokevirtual java/util/ArrayList.size ()I
      // 027: istore 11
      // 029: iload 11
      // 02b: istore 10
      // 02d: iload 2
      // 02e: bipush 2
      // 02f: if_icmpne 038
      // 032: iload 11
      // 034: bipush 1
      // 035: isub
      // 036: istore 10
      // 038: ldc "com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer"
      // 03a: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 03d: bipush 4
      // 03e: anewarray 93
      // 041: dup
      // 042: bipush 0
      // 043: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 046: aastore
      // 047: dup
      // 048: bipush 1
      // 049: ldc android/os/Handler
      // 04b: aastore
      // 04c: dup
      // 04d: bipush 2
      // 04e: ldc com/google/android/exoplayer2/video/VideoRendererEventListener
      // 050: aastore
      // 051: dup
      // 052: bipush 3
      // 053: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 056: aastore
      // 057: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 05a: bipush 4
      // 05b: anewarray 4
      // 05e: dup
      // 05f: bipush 0
      // 060: lload 7
      // 062: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065: aastore
      // 066: dup
      // 067: bipush 1
      // 068: aload 5
      // 06a: aastore
      // 06b: dup
      // 06c: bipush 2
      // 06d: aload 6
      // 06f: aastore
      // 070: dup
      // 071: bipush 3
      // 072: bipush 50
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: aastore
      // 078: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 07b: checkcast com/google/android/exoplayer2/Renderer
      // 07e: astore 1
      // 07f: iload 10
      // 081: bipush 1
      // 082: iadd
      // 083: istore 2
      // 084: aload 9
      // 086: iload 10
      // 088: aload 1
      // 089: invokevirtual java/util/ArrayList.add (ILjava/lang/Object;)V
      // 08c: ldc "DefaultRenderersFactory"
      // 08e: ldc "Loaded LibvpxVideoRenderer."
      // 090: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 093: goto 0ac
      // 096: astore 1
      // 097: iload 2
      // 098: istore 10
      // 09a: goto 0a9
      // 09d: astore 1
      // 09e: new java/lang/RuntimeException
      // 0a1: dup
      // 0a2: ldc "Error instantiating VP9 extension"
      // 0a4: aload 1
      // 0a5: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0a8: athrow
      // 0a9: iload 10
      // 0ab: istore 2
      // 0ac: aload 9
      // 0ae: iload 2
      // 0af: ldc "com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer"
      // 0b1: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 0b4: bipush 4
      // 0b5: anewarray 93
      // 0b8: dup
      // 0b9: bipush 0
      // 0ba: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 0bd: aastore
      // 0be: dup
      // 0bf: bipush 1
      // 0c0: ldc android/os/Handler
      // 0c2: aastore
      // 0c3: dup
      // 0c4: bipush 2
      // 0c5: ldc com/google/android/exoplayer2/video/VideoRendererEventListener
      // 0c7: aastore
      // 0c8: dup
      // 0c9: bipush 3
      // 0ca: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0cd: aastore
      // 0ce: invokevirtual java/lang/Class.getConstructor ([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
      // 0d1: bipush 4
      // 0d2: anewarray 4
      // 0d5: dup
      // 0d6: bipush 0
      // 0d7: lload 7
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: aastore
      // 0dd: dup
      // 0de: bipush 1
      // 0df: aload 5
      // 0e1: aastore
      // 0e2: dup
      // 0e3: bipush 2
      // 0e4: aload 6
      // 0e6: aastore
      // 0e7: dup
      // 0e8: bipush 3
      // 0e9: bipush 50
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: aastore
      // 0ef: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 0f2: checkcast com/google/android/exoplayer2/Renderer
      // 0f5: invokevirtual java/util/ArrayList.add (ILjava/lang/Object;)V
      // 0f8: ldc "DefaultRenderersFactory"
      // 0fa: ldc "Loaded Libgav1VideoRenderer."
      // 0fc: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 0ff: goto 10e
      // 102: astore 1
      // 103: new java/lang/RuntimeException
      // 106: dup
      // 107: ldc "Error instantiating AV1 extension"
      // 109: aload 1
      // 10a: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 10d: athrow
      // 10e: return
      // 10f: astore 1
      // 110: goto 0a9
      // 113: astore 1
      // 114: goto 10e
   }

   @Override
   public Renderer[] createRenderers(Handler var1, VideoRendererEventListener var2, AudioRendererEventListener var3, TextOutput var4, MetadataOutput var5) {
      ArrayList var6 = new ArrayList();
      this.buildVideoRenderers(
         this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, var1, var2, this.allowedVideoJoiningTimeMs, var6
      );
      AudioSink var7 = this.buildAudioSink(this.context, this.enableFloatOutput, this.enableAudioTrackPlaybackParams, this.enableOffload);
      if (var7 != null) {
         this.buildAudioRenderers(this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, var7, var1, var3, var6);
      }

      this.buildTextRenderers(this.context, var4, var1.getLooper(), this.extensionRendererMode, var6);
      this.buildMetadataRenderers(this.context, var5, var1.getLooper(), this.extensionRendererMode, var6);
      this.buildCameraMotionRenderers(this.context, this.extensionRendererMode, var6);
      this.buildMiscellaneousRenderers(this.context, var1, this.extensionRendererMode, var6);
      return var6.toArray(new Renderer[0]);
   }

   public DefaultRenderersFactory experimentalSetImmediateCodecStartAfterFlushEnabled(boolean var1) {
      this.codecAdapterFactory.experimentalSetImmediateCodecStartAfterFlushEnabled(var1);
      return this;
   }

   public DefaultRenderersFactory experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean var1) {
      this.codecAdapterFactory.experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(var1);
      return this;
   }

   public DefaultRenderersFactory forceDisableMediaCodecAsynchronousQueueing() {
      this.codecAdapterFactory.forceDisableAsynchronous();
      return this;
   }

   public DefaultRenderersFactory forceEnableMediaCodecAsynchronousQueueing() {
      this.codecAdapterFactory.forceEnableAsynchronous();
      return this;
   }

   protected MediaCodecAdapter.Factory getCodecAdapterFactory() {
      return this.codecAdapterFactory;
   }

   public DefaultRenderersFactory setAllowedVideoJoiningTimeMs(long var1) {
      this.allowedVideoJoiningTimeMs = var1;
      return this;
   }

   public DefaultRenderersFactory setEnableAudioFloatOutput(boolean var1) {
      this.enableFloatOutput = var1;
      return this;
   }

   public DefaultRenderersFactory setEnableAudioOffload(boolean var1) {
      this.enableOffload = var1;
      return this;
   }

   public DefaultRenderersFactory setEnableAudioTrackPlaybackParams(boolean var1) {
      this.enableAudioTrackPlaybackParams = var1;
      return this;
   }

   public DefaultRenderersFactory setEnableDecoderFallback(boolean var1) {
      this.enableDecoderFallback = var1;
      return this;
   }

   public DefaultRenderersFactory setExtensionRendererMode(int var1) {
      this.extensionRendererMode = var1;
      return this;
   }

   public DefaultRenderersFactory setMediaCodecSelector(MediaCodecSelector var1) {
      this.mediaCodecSelector = var1;
      return this;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ExtensionRendererMode {
   }
}
