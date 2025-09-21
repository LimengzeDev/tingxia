package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import top.zibin.luban.io.ArrayPoolProvide;

public class Luban implements Callback {
   private static final String DEFAULT_DISK_CACHE_DIR = "luban_disk_cache";
   private static final String KEY_SOURCE = "source";
   private static final int MSG_COMPRESS_ERROR = 2;
   private static final int MSG_COMPRESS_START = 1;
   private static final int MSG_COMPRESS_SUCCESS = 0;
   private static final String TAG = "Luban";
   private boolean focusAlpha;
   private boolean isUseIOBufferPool;
   private OnCompressListener mCompressListener;
   private CompressionPredicate mCompressionPredicate;
   private Handler mHandler;
   private int mLeastCompressSize;
   private OnNewCompressListener mNewCompressListener;
   private OnRenameListener mRenameListener;
   private List<InputStreamProvider> mStreamProviders;
   private String mTargetDir;

   private Luban(Luban.Builder var1) {
      this.mTargetDir = var1.mTargetDir;
      this.focusAlpha = var1.focusAlpha;
      this.isUseIOBufferPool = var1.isUseBufferPool;
      this.mRenameListener = var1.mRenameListener;
      this.mStreamProviders = var1.mStreamProviders;
      this.mCompressListener = var1.mCompressListener;
      this.mNewCompressListener = var1.mNewCompressListener;
      this.mLeastCompressSize = var1.mLeastCompressSize;
      this.mCompressionPredicate = var1.mCompressionPredicate;
      this.mHandler = new Handler(Looper.getMainLooper(), this);
   }

   private File compress(Context var1, InputStreamProvider var2) throws IOException {
      try {
         var5 = this.compressReal(var1, var2);
      } finally {
         var2.close();
      }

      return var5;
   }

   private File compressReal(Context var1, InputStreamProvider var2) throws IOException {
      File var4 = this.getImageCacheFile(var1, Checker.SINGLE.extSuffix(var2));
      String var3;
      if (Checker.isContent(var2.getPath())) {
         var3 = LubanUtils.getPath(var1, Uri.parse(var2.getPath()));
      } else {
         var3 = var2.getPath();
      }

      OnRenameListener var5 = this.mRenameListener;
      if (var5 != null) {
         var4 = this.getImageCustomFile(var1, var5.rename(var3));
      }

      CompressionPredicate var6 = this.mCompressionPredicate;
      File var7;
      if (var6 != null) {
         if (var6.apply(var3) && Checker.SINGLE.needCompress(this.mLeastCompressSize, var3)) {
            var7 = new Engine(var2, var4, this.focusAlpha).compress();
         } else {
            var7 = new File("");
         }
      } else if (Checker.SINGLE.needCompress(this.mLeastCompressSize, var3)) {
         var7 = new Engine(var2, var4, this.focusAlpha).compress();
      } else {
         var7 = new File(var3);
      }

      return var7;
   }

   private File get(InputStreamProvider var1, Context var2) throws IOException {
      try {
         Engine var3 = new Engine(var1, this.getImageCacheFile(var2, Checker.SINGLE.extSuffix(var1)), this.focusAlpha);
         var6 = var3.compress();
      } finally {
         var1.close();
      }

      return var6;
   }

   private List<File> get(Context var1) throws IOException {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.mStreamProviders.iterator();

      while (var3.hasNext()) {
         var2.add(this.compress(var1, (InputStreamProvider)var3.next()));
         var3.remove();
      }

      return var2;
   }

   private File getImageCacheDir(Context var1) {
      return getImageCacheDir(var1, "luban_disk_cache");
   }

   private static File getImageCacheDir(Context var0, String var1) {
      File var2 = var0.getExternalCacheDir();
      if (var2 == null) {
         if (Log.isLoggable("Luban", 6)) {
            Log.e("Luban", "default disk cache dir is null");
         }

         return null;
      } else {
         File var3 = new File(var2, var1);
         return var3.mkdirs() || var3.exists() && var3.isDirectory() ? var3 : null;
      }
   }

   private File getImageCacheFile(Context var1, String var2) {
      if (TextUtils.isEmpty(this.mTargetDir)) {
         this.mTargetDir = this.getImageCacheDir(var1).getAbsolutePath();
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.mTargetDir);
      var3.append("/");
      var3.append(System.currentTimeMillis());
      var3.append((int)(Math.random() * 1000.0));
      String var4 = var2;
      if (TextUtils.isEmpty(var2)) {
         var4 = ".jpg";
      }

      var3.append(var4);
      return new File(var3.toString());
   }

   private File getImageCustomFile(Context var1, String var2) {
      if (TextUtils.isEmpty(this.mTargetDir)) {
         this.mTargetDir = this.getImageCacheDir(var1).getAbsolutePath();
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.mTargetDir);
      var3.append("/");
      var3.append(var2);
      return new File(var3.toString());
   }

   private void launch(Context var1) {
      List var2 = this.mStreamProviders;
      if (var2 != null && var2.size() != 0) {
         Iterator var6 = this.mStreamProviders.iterator();

         while (var6.hasNext()) {
            InputStreamProvider var3 = (InputStreamProvider)var6.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable(this, var1, var3) {
               final Luban this$0;
               final Context val$context;
               final InputStreamProvider val$path;

               {
                  this.this$0 = var1;
                  this.val$context = var2;
                  this.val$path = var3;
               }

               @Override
               public void run() {
                  try {
                     this.this$0.mHandler.sendMessage(this.this$0.mHandler.obtainMessage(1));
                     File var5 = this.this$0.compress(this.val$context, this.val$path);
                     Message var4 = this.this$0.mHandler.obtainMessage(0);
                     var4.arg1 = this.val$path.getIndex();
                     var4.obj = var5;
                     Bundle var6 = new Bundle();
                     var6.putString("source", this.val$path.getPath());
                     var4.setData(var6);
                     this.this$0.mHandler.sendMessage(var4);
                  } catch (Exception var3) {
                     Message var1 = this.this$0.mHandler.obtainMessage(2);
                     var1.arg1 = this.val$path.getIndex();
                     Bundle var2 = new Bundle();
                     var2.putString("source", this.val$path.getPath());
                     var1.setData(var2);
                     this.this$0.mHandler.sendMessage(var1);
                  }
               }
            });
            var6.remove();
         }
      } else {
         OnCompressListener var4 = this.mCompressListener;
         if (var4 != null) {
            var4.onError(-1, new NullPointerException("image file cannot be null"));
         }

         OnNewCompressListener var5 = this.mNewCompressListener;
         if (var5 != null) {
            var5.onError("", new NullPointerException("image file cannot be null"));
         }
      }
   }

   public static Luban.Builder with(Context var0) {
      return new Luban.Builder(var0);
   }

   public boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               OnCompressListener var3 = this.mCompressListener;
               if (var3 != null) {
                  var3.onError(var1.arg1, (Throwable)var1.obj);
               }

               OnNewCompressListener var6 = this.mNewCompressListener;
               if (var6 != null) {
                  var6.onError(var1.getData().getString("source"), (Throwable)var1.obj);
               }
            }
         } else {
            OnCompressListener var4 = this.mCompressListener;
            if (var4 != null) {
               var4.onStart();
            }

            OnNewCompressListener var5 = this.mNewCompressListener;
            if (var5 != null) {
               var5.onStart();
            }
         }
      } else {
         OnCompressListener var7 = this.mCompressListener;
         if (var7 != null) {
            var7.onSuccess(var1.arg1, (File)var1.obj);
         }

         OnNewCompressListener var8 = this.mNewCompressListener;
         if (var8 != null) {
            var8.onSuccess(var1.getData().getString("source"), (File)var1.obj);
         }
      }

      return false;
   }

   public static class Builder {
      private Context context;
      private boolean focusAlpha;
      private boolean isUseBufferPool = true;
      private OnCompressListener mCompressListener;
      private CompressionPredicate mCompressionPredicate;
      private int mLeastCompressSize = 100;
      private OnNewCompressListener mNewCompressListener;
      private OnRenameListener mRenameListener;
      private List<InputStreamProvider> mStreamProviders;
      private String mTargetDir;

      Builder(Context var1) {
         this.context = var1;
         this.mStreamProviders = new ArrayList<>();
      }

      private Luban build() {
         return new Luban(this);
      }

      private Luban.Builder load(Uri var1, int var2) {
         this.mStreamProviders
            .add(
               new InputStreamAdapter(this, var1, var2) {
                  final Luban.Builder this$0;
                  final int val$index;
                  final Uri val$uri;

                  {
                     this.this$0 = var1;
                     this.val$uri = var2;
                     this.val$index = var3;
                  }

                  @Override
                  public int getIndex() {
                     return this.val$index;
                  }

                  @Override
                  public String getPath() {
                     String var1;
                     if (Checker.isContent(this.val$uri.toString())) {
                        var1 = this.val$uri.toString();
                     } else {
                        var1 = this.val$uri.getPath();
                     }

                     return var1;
                  }

                  @Override
                  public InputStream openInternal() throws IOException {
                     return this.this$0.isUseBufferPool
                        ? ArrayPoolProvide.getInstance().openInputStream(this.this$0.context.getContentResolver(), this.val$uri)
                        : this.this$0.context.getContentResolver().openInputStream(this.val$uri);
                  }
               }
            );
         return this;
      }

      private Luban.Builder load(File var1, int var2) {
         this.mStreamProviders.add(new InputStreamAdapter(this, var1, var2) {
            final Luban.Builder this$0;
            final File val$file;
            final int val$index;

            {
               this.this$0 = var1;
               this.val$file = var2;
               this.val$index = var3;
            }

            @Override
            public int getIndex() {
               return this.val$index;
            }

            @Override
            public String getPath() {
               return this.val$file.getAbsolutePath();
            }

            @Override
            public InputStream openInternal() {
               return ArrayPoolProvide.getInstance().openInputStream(this.val$file.getAbsolutePath());
            }
         });
         return this;
      }

      private Luban.Builder load(String var1, int var2) {
         this.mStreamProviders.add(new InputStreamAdapter(this, var1, var2) {
            final Luban.Builder this$0;
            final int val$index;
            final String val$string;

            {
               this.this$0 = var1;
               this.val$string = var2;
               this.val$index = var3;
            }

            @Override
            public int getIndex() {
               return this.val$index;
            }

            @Override
            public String getPath() {
               return this.val$string;
            }

            @Override
            public InputStream openInternal() {
               return ArrayPoolProvide.getInstance().openInputStream(this.val$string);
            }
         });
         return this;
      }

      public Luban.Builder filter(CompressionPredicate var1) {
         this.mCompressionPredicate = var1;
         return this;
      }

      public File get(String var1) throws IOException {
         return this.get(var1, 0);
      }

      public File get(String var1, int var2) throws IOException {
         return this.build().get(new InputStreamAdapter(this, var1, var2) {
            final Luban.Builder this$0;
            final int val$index;
            final String val$path;

            {
               this.this$0 = var1;
               this.val$path = var2;
               this.val$index = var3;
            }

            @Override
            public int getIndex() {
               return this.val$index;
            }

            @Override
            public String getPath() {
               return this.val$path;
            }

            @Override
            public InputStream openInternal() {
               return ArrayPoolProvide.getInstance().openInputStream(this.val$path);
            }
         }, this.context);
      }

      public List<File> get() throws IOException {
         return this.build().get(this.context);
      }

      public Luban.Builder ignoreBy(int var1) {
         this.mLeastCompressSize = var1;
         return this;
      }

      public Luban.Builder isUseIOBufferPool(boolean var1) {
         this.isUseBufferPool = var1;
         return this;
      }

      public void launch() {
         this.build().launch(this.context);
      }

      public Luban.Builder load(Uri var1) {
         this.load(var1, 0);
         return this;
      }

      public Luban.Builder load(File var1) {
         this.load(var1, 0);
         return this;
      }

      public Luban.Builder load(String var1) {
         this.load(var1, 0);
         return this;
      }

      public <T> Luban.Builder load(List<T> var1) {
         Iterator var4 = var1.iterator();
         int var2 = -1;

         while (var4.hasNext()) {
            Object var3 = var4.next();
            var2++;
            if (var3 instanceof String) {
               this.load((String)var3, var2);
            } else if (var3 instanceof File) {
               this.load((File)var3, var2);
            } else {
               if (!(var3 instanceof Uri)) {
                  throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
               }

               this.load((Uri)var3, var2);
            }
         }

         return this;
      }

      public Luban.Builder load(InputStreamProvider var1) {
         this.mStreamProviders.add(var1);
         return this;
      }

      @Deprecated
      public Luban.Builder putGear(int var1) {
         return this;
      }

      public Luban.Builder setCompressListener(OnCompressListener var1) {
         this.mCompressListener = var1;
         return this;
      }

      public Luban.Builder setCompressListener(OnNewCompressListener var1) {
         this.mNewCompressListener = var1;
         return this;
      }

      @Deprecated
      public Luban.Builder setFocusAlpha(boolean var1) {
         this.focusAlpha = var1;
         return this;
      }

      public Luban.Builder setRenameListener(OnRenameListener var1) {
         this.mRenameListener = var1;
         return this;
      }

      public Luban.Builder setTargetDir(String var1) {
         this.mTargetDir = var1;
         return this;
      }
   }
}
