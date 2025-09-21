package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.prefill.BitmapPreFiller;
import com.bumptech.glide.load.engine.prefill.PreFillType;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.load.resource.bitmap.InputStreamBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.ParcelFileDescriptorBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ResourceBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.UnitBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bytes.ByteBufferRewinder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.drawable.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.file.FileDecoder;
import com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import com.bumptech.glide.load.resource.gif.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.gif.StreamGifDecoder;
import com.bumptech.glide.load.resource.transcode.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.module.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Glide implements ComponentCallbacks2 {
   private static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
   private static final String TAG = "Glide";
   private static volatile Glide glide;
   private static volatile boolean isInitializing;
   private final ArrayPool arrayPool;
   private final BitmapPool bitmapPool;
   private BitmapPreFiller bitmapPreFiller;
   private final ConnectivityMonitorFactory connectivityMonitorFactory;
   private final Glide.RequestOptionsFactory defaultRequestOptionsFactory;
   private final Engine engine;
   private final GlideContext glideContext;
   private final List<RequestManager> managers;
   private final MemoryCache memoryCache;
   private MemoryCategory memoryCategory;
   private final Registry registry;
   private final RequestManagerRetriever requestManagerRetriever;

   Glide(
      Context var1,
      Engine var2,
      MemoryCache var3,
      BitmapPool var4,
      ArrayPool var5,
      RequestManagerRetriever var6,
      ConnectivityMonitorFactory var7,
      int var8,
      Glide.RequestOptionsFactory var9,
      Map<Class<?>, TransitionOptions<?, ?>> var10,
      List<RequestListener<Object>> var11,
      GlideExperiments var12
   ) {
      Class<byte[]> var13 = byte[].class;
      super();
      this.managers = new ArrayList<>();
      this.memoryCategory = MemoryCategory.NORMAL;
      this.engine = var2;
      this.bitmapPool = var4;
      this.arrayPool = var5;
      this.memoryCache = var3;
      this.requestManagerRetriever = var6;
      this.connectivityMonitorFactory = var7;
      this.defaultRequestOptionsFactory = var9;
      Resources var14 = var1.getResources();
      Registry var31 = new Registry();
      this.registry = var31;
      var31.register(new DefaultImageHeaderParser());
      if (VERSION.SDK_INT >= 27) {
         var31.register(new ExifInterfaceImageHeaderParser());
      }

      List var16 = var31.getImageHeaderParsers();
      ByteBufferGifDecoder var15 = new ByteBufferGifDecoder(var1, var16, var4, var5);
      ResourceDecoder var17 = VideoDecoder.parcel(var4);
      Downsampler var18 = new Downsampler(var31.getImageHeaderParsers(), var14.getDisplayMetrics(), var4, var5);
      Object var28;
      Object var30;
      if (var12.isEnabled(GlideBuilder.EnableImageDecoderForBitmaps.class) && VERSION.SDK_INT >= 28) {
         var30 = new InputStreamBitmapImageDecoderResourceDecoder();
         var28 = new ByteBufferBitmapImageDecoderResourceDecoder();
      } else {
         var28 = new ByteBufferBitmapDecoder(var18);
         var30 = new StreamBitmapDecoder(var18, var5);
      }

      ResourceDrawableDecoder var27 = new ResourceDrawableDecoder(var1);
      ResourceLoader.StreamFactory var25 = new ResourceLoader.StreamFactory(var14);
      ResourceLoader.UriFactory var19 = new ResourceLoader.UriFactory(var14);
      ResourceLoader.FileDescriptorFactory var24 = new ResourceLoader.FileDescriptorFactory(var14);
      ResourceLoader.AssetFileDescriptorFactory var21 = new ResourceLoader.AssetFileDescriptorFactory(var14);
      BitmapEncoder var20 = new BitmapEncoder(var5);
      BitmapBytesTranscoder var23 = new BitmapBytesTranscoder();
      GifDrawableBytesTranscoder var22 = new GifDrawableBytesTranscoder();
      ContentResolver var26 = var1.getContentResolver();
      var31.append(ByteBuffer.class, new ByteBufferEncoder())
         .append(InputStream.class, new StreamEncoder(var5))
         .append("Bitmap", ByteBuffer.class, Bitmap.class, (ResourceDecoder<ByteBuffer, Bitmap>)var28)
         .append("Bitmap", InputStream.class, Bitmap.class, (ResourceDecoder<InputStream, Bitmap>)var30);
      if (ParcelFileDescriptorRewinder.isSupported()) {
         var31.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(var18));
      }

      var31.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, var17)
         .append("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.asset(var4))
         .append(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.getInstance())
         .append("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder())
         .append(Bitmap.class, var20)
         .append("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder<>(var14, (ResourceDecoder<ByteBuffer, Bitmap>)var28))
         .append("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder<>(var14, (ResourceDecoder<InputStream, Bitmap>)var30))
         .append("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder<>(var14, var17))
         .append(BitmapDrawable.class, new BitmapDrawableEncoder(var4, var20))
         .append("Gif", InputStream.class, GifDrawable.class, new StreamGifDecoder(var16, var15, var5))
         .append("Gif", ByteBuffer.class, GifDrawable.class, var15)
         .append(GifDrawable.class, new GifDrawableEncoder())
         .append(GifDecoder.class, GifDecoder.class, UnitModelLoader.Factory.getInstance())
         .append("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(var4))
         .append(Uri.class, Drawable.class, var27)
         .append(Uri.class, Bitmap.class, new ResourceBitmapDecoder(var27, var4))
         .register(new ByteBufferRewinder.Factory())
         .append(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory())
         .append(File.class, InputStream.class, new FileLoader.StreamFactory())
         .append(File.class, File.class, new FileDecoder())
         .append(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory())
         .append(File.class, File.class, UnitModelLoader.Factory.getInstance())
         .register(new InputStreamRewinder.Factory(var5));
      if (ParcelFileDescriptorRewinder.isSupported()) {
         var31.register(new ParcelFileDescriptorRewinder.Factory());
      }

      var31.append(int.class, InputStream.class, var25)
         .append(int.class, ParcelFileDescriptor.class, var24)
         .append(Integer.class, InputStream.class, var25)
         .append(Integer.class, ParcelFileDescriptor.class, var24)
         .append(Integer.class, Uri.class, var19)
         .append(int.class, AssetFileDescriptor.class, var21)
         .append(Integer.class, AssetFileDescriptor.class, var21)
         .append(int.class, Uri.class, var19)
         .append(String.class, InputStream.class, new DataUrlLoader.StreamFactory<>())
         .append(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory<>())
         .append(String.class, InputStream.class, new StringLoader.StreamFactory())
         .append(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory())
         .append(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory())
         .append(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(var1.getAssets()))
         .append(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(var1.getAssets()))
         .append(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(var1))
         .append(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(var1));
      if (VERSION.SDK_INT >= 29) {
         var31.append(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(var1));
         var31.append(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(var1));
      }

      var31.append(Uri.class, InputStream.class, new UriLoader.StreamFactory(var26))
         .append(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(var26))
         .append(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(var26))
         .append(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory())
         .append(URL.class, InputStream.class, new UrlLoader.StreamFactory())
         .append(Uri.class, File.class, new MediaStoreFileLoader.Factory(var1))
         .append(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.Factory())
         .append(var13, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory())
         .append(var13, InputStream.class, new ByteArrayLoader.StreamFactory())
         .append(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance())
         .append(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance())
         .append(Drawable.class, Drawable.class, new UnitDrawableDecoder())
         .register(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(var14))
         .register(Bitmap.class, var13, var23)
         .register(Drawable.class, var13, new DrawableBytesTranscoder(var4, var23, var22))
         .register(GifDrawable.class, var13, var22);
      if (VERSION.SDK_INT >= 23) {
         var28 = VideoDecoder.byteBuffer(var4);
         var31.append(ByteBuffer.class, Bitmap.class, (ResourceDecoder<ByteBuffer, Bitmap>)var28);
         var31.append(ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder<>(var14, (ResourceDecoder<ByteBuffer, Bitmap>)var28));
      }

      this.glideContext = new GlideContext(var1, var5, var31, new ImageViewTargetFactory(), var9, var10, var11, var2, var12, var8);
   }

   private static void checkAndInitializeGlide(Context var0, GeneratedAppGlideModule var1) {
      if (!isInitializing) {
         isInitializing = true;
         initializeGlide(var0, var1);
         isInitializing = false;
      } else {
         throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
      }
   }

   public static void enableHardwareBitmaps() {
      HardwareConfigState.getInstance().unblockHardwareBitmaps();
   }

   public static Glide get(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/bumptech/glide/Glide.glide Lcom/bumptech/glide/Glide;
      // 03: ifnonnull 28
      // 06: aload 0
      // 07: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0a: invokestatic com/bumptech/glide/Glide.getAnnotationGeneratedGlideModules (Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;
      // 0d: astore 2
      // 0e: ldc com/bumptech/glide/Glide
      // 10: astore 1
      // 11: aload 1
      // 12: monitorenter
      // 13: getstatic com/bumptech/glide/Glide.glide Lcom/bumptech/glide/Glide;
      // 16: ifnonnull 1e
      // 19: aload 0
      // 1a: aload 2
      // 1b: invokestatic com/bumptech/glide/Glide.checkAndInitializeGlide (Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
      // 1e: aload 1
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 0
      // 24: aload 1
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: getstatic com/bumptech/glide/Glide.glide Lcom/bumptech/glide/Glide;
      // 2b: areturn
   }

   private static GeneratedAppGlideModule getAnnotationGeneratedGlideModules(Context var0) {
      try {
         return (GeneratedAppGlideModule)Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl")
            .getDeclaredConstructor(Context.class)
            .newInstance(var0.getApplicationContext());
      } catch (ClassNotFoundException var1) {
         if (Log.isLoggable("Glide", 5)) {
            Log.w(
               "Glide",
               "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored"
            );
         }
      } catch (InstantiationException var2) {
         throwIncorrectGlideModule(var2);
      } catch (IllegalAccessException var3) {
         throwIncorrectGlideModule(var3);
      } catch (NoSuchMethodException var4) {
         throwIncorrectGlideModule(var4);
      } catch (InvocationTargetException var5) {
         throwIncorrectGlideModule(var5);
      }

      return null;
   }

   public static File getPhotoCacheDir(Context var0) {
      return getPhotoCacheDir(var0, "image_manager_disk_cache");
   }

   public static File getPhotoCacheDir(Context var0, String var1) {
      File var2 = var0.getCacheDir();
      if (var2 != null) {
         File var3 = new File(var2, var1);
         return !var3.isDirectory() && !var3.mkdirs() ? null : var3;
      } else {
         if (Log.isLoggable("Glide", 6)) {
            Log.e("Glide", "default disk cache dir is null");
         }

         return null;
      }
   }

   private static RequestManagerRetriever getRetriever(Context var0) {
      Preconditions.checkNotNull(
         var0,
         "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."
      );
      return get(var0).getRequestManagerRetriever();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void init(Context var0, GlideBuilder var1) {
      GeneratedAppGlideModule var3 = getAnnotationGeneratedGlideModules(var0);
      Class<Glide> var2 = Glide.class;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (glide != null) {
               tearDown();
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            initializeGlide(var0, var1, var3);
            // $VF: monitorexit
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public static void init(Glide var0) {
      Class<Glide> var1 = Glide.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (glide != null) {
            tearDown();
         }

         glide = var0;
      } finally {
         // $VF: monitorexit
      }
   }

   private static void initializeGlide(Context var0, GeneratedAppGlideModule var1) {
      initializeGlide(var0, new GlideBuilder(), var1);
   }

   private static void initializeGlide(Context var0, GlideBuilder var1, GeneratedAppGlideModule var2) {
      Context var4 = var0.getApplicationContext();
      List var9 = Collections.emptyList();
      if (var2 == null || var2.isManifestParsingEnabled()) {
         var9 = new ManifestParser(var4).parse();
      }

      if (var2 != null && !var2.getExcludedModuleClasses().isEmpty()) {
         Set var3 = var2.getExcludedModuleClasses();
         Iterator var6 = var9.iterator();

         while (var6.hasNext()) {
            GlideModule var5 = (GlideModule)var6.next();
            if (var3.contains(var5.getClass())) {
               if (Log.isLoggable("Glide", 3)) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("AppGlideModule excludes manifest GlideModule: ");
                  var7.append(var5);
                  Log.d("Glide", var7.toString());
               }

               var6.remove();
            }
         }
      }

      if (Log.isLoggable("Glide", 3)) {
         for (GlideModule var13 : var9) {
            StringBuilder var18 = new StringBuilder();
            var18.append("Discovered GlideModule from manifest: ");
            var18.append(var13.getClass());
            Log.d("Glide", var18.toString());
         }
      }

      RequestManagerRetriever.RequestManagerFactory var14;
      if (var2 != null) {
         var14 = var2.getRequestManagerFactory();
      } else {
         var14 = null;
      }

      var1.setRequestManagerFactory(var14);
      Iterator var15 = var9.iterator();

      while (var15.hasNext()) {
         ((GlideModule)var15.next()).applyOptions(var4, var1);
      }

      if (var2 != null) {
         var2.applyOptions(var4, var1);
      }

      Glide var11 = var1.build(var4);

      for (GlideModule var10 : var9) {
         try {
            var10.registerComponents(var4, var11, var11.registry);
         } catch (AbstractMethodError var8) {
            StringBuilder var12 = new StringBuilder();
            var12.append(
               "Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: "
            );
            var12.append(var10.getClass().getName());
            throw new IllegalStateException(var12.toString(), var8);
         }
      }

      if (var2 != null) {
         var2.registerComponents(var4, var11, var11.registry);
      }

      var4.registerComponentCallbacks(var11);
      glide = var11;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void tearDown() {
      Class<Glide> var0 = Glide.class;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (glide != null) {
               glide.getContext().getApplicationContext().unregisterComponentCallbacks(glide);
               glide.engine.shutdown();
            }

            glide = null;
            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }

   private static void throwIncorrectGlideModule(Exception var0) {
      throw new IllegalStateException(
         "GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.",
         var0
      );
   }

   public static RequestManager with(Activity var0) {
      return getRetriever(var0).get(var0);
   }

   @Deprecated
   public static RequestManager with(Fragment var0) {
      return getRetriever(var0.getActivity()).get(var0);
   }

   public static RequestManager with(Context var0) {
      return getRetriever(var0).get(var0);
   }

   public static RequestManager with(View var0) {
      return getRetriever(var0.getContext()).get(var0);
   }

   public static RequestManager with(androidx.fragment.app.Fragment var0) {
      return getRetriever(var0.getContext()).get(var0);
   }

   public static RequestManager with(FragmentActivity var0) {
      return getRetriever(var0).get(var0);
   }

   public void clearDiskCache() {
      Util.assertBackgroundThread();
      this.engine.clearDiskCache();
   }

   public void clearMemory() {
      Util.assertMainThread();
      this.memoryCache.clearMemory();
      this.bitmapPool.clearMemory();
      this.arrayPool.clearMemory();
   }

   public ArrayPool getArrayPool() {
      return this.arrayPool;
   }

   public BitmapPool getBitmapPool() {
      return this.bitmapPool;
   }

   ConnectivityMonitorFactory getConnectivityMonitorFactory() {
      return this.connectivityMonitorFactory;
   }

   public Context getContext() {
      return this.glideContext.getBaseContext();
   }

   GlideContext getGlideContext() {
      return this.glideContext;
   }

   public Registry getRegistry() {
      return this.registry;
   }

   public RequestManagerRetriever getRequestManagerRetriever() {
      return this.requestManagerRetriever;
   }

   public void onConfigurationChanged(Configuration var1) {
   }

   public void onLowMemory() {
      this.clearMemory();
   }

   public void onTrimMemory(int var1) {
      this.trimMemory(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void preFillBitmapPool(PreFillType.Builder... var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.bitmapPreFiller == null) {
            DecodeFormat var2 = this.defaultRequestOptionsFactory.build().getOptions().get(Downsampler.DECODE_FORMAT);
            BitmapPreFiller var3 = new BitmapPreFiller(this.memoryCache, this.bitmapPool, var2);
            this.bitmapPreFiller = var3;
         }

         this.bitmapPreFiller.preFill(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void registerRequestManager(RequestManager var1) {
      List var2 = this.managers;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            if (!this.managers.contains(var1)) {
               this.managers.add(var1);
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            IllegalStateException var16 = new IllegalStateException("Cannot register already registered manager");
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean removeFromManagers(Target<?> var1) {
      List var2 = this.managers;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label150: {
         Iterator var3;
         try {
            var3 = this.managers.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label150;
         }

         try {
            while (var3.hasNext()) {
               if (((RequestManager)var3.next()).untrack(var1)) {
                  // $VF: monitorexit
                  return true;
               }
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var25 = false;
            break label150;
         }

         label140:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label140;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public MemoryCategory setMemoryCategory(MemoryCategory var1) {
      Util.assertMainThread();
      this.memoryCache.setSizeMultiplier(var1.getMultiplier());
      this.bitmapPool.setSizeMultiplier(var1.getMultiplier());
      MemoryCategory var2 = this.memoryCategory;
      this.memoryCategory = var1;
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void trimMemory(int var1) {
      Util.assertMainThread();
      List var2 = this.managers;
      synchronized (var2){} // $VF: monitorenter 

      label159: {
         Throwable var10000;
         label154: {
            Iterator var3;
            try {
               var3 = this.managers.iterator();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label154;
            }

            while (true) {
               try {
                  if (var3.hasNext()) {
                     ((RequestManager)var3.next()).onTrimMemory(var1);
                     continue;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var25 = false;
                  break;
               }

               try {
                  // $VF: monitorexit
                  break label159;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               continue;
            }
         }
      }

      this.memoryCache.trimMemory(var1);
      this.bitmapPool.trimMemory(var1);
      this.arrayPool.trimMemory(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void unregisterRequestManager(RequestManager var1) {
      List var2 = this.managers;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            if (this.managers.contains(var1)) {
               this.managers.remove(var1);
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            IllegalStateException var16 = new IllegalStateException("Cannot unregister not yet registered manager");
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   public interface RequestOptionsFactory {
      RequestOptions build();
   }
}
