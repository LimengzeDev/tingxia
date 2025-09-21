package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Options;
import java.io.InputStream;

public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {
   private static final String TAG = "ResourceLoader";
   private final Resources resources;
   private final ModelLoader<Uri, Data> uriLoader;

   public ResourceLoader(Resources var1, ModelLoader<Uri, Data> var2) {
      this.resources = var1;
      this.uriLoader = var2;
   }

   private Uri getResourceUri(Integer var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("android.resource://");
         var2.append(this.resources.getResourcePackageName(var1));
         var2.append('/');
         var2.append(this.resources.getResourceTypeName(var1));
         var2.append('/');
         var2.append(this.resources.getResourceEntryName(var1));
         return Uri.parse(var2.toString());
      } catch (NotFoundException var4) {
         if (Log.isLoggable("ResourceLoader", 5)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Received invalid resource id: ");
            var3.append(var1);
            Log.w("ResourceLoader", var3.toString(), var4);
         }

         return null;
      }
   }

   public ModelLoader.LoadData<Data> buildLoadData(Integer var1, int var2, int var3, Options var4) {
      Uri var5 = this.getResourceUri(var1);
      ModelLoader.LoadData var6;
      if (var5 == null) {
         var6 = null;
      } else {
         var6 = this.uriLoader.buildLoadData(var5, var2, var3, var4);
      }

      return var6;
   }

   public boolean handles(Integer var1) {
      return true;
   }

   public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Integer, AssetFileDescriptor> {
      private final Resources resources;

      public AssetFileDescriptorFactory(Resources var1) {
         this.resources = var1;
      }

      @Override
      public ModelLoader<Integer, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader<>(this.resources, var1.build(Uri.class, AssetFileDescriptor.class));
      }

      @Override
      public void teardown() {
      }
   }

   public static class FileDescriptorFactory implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {
      private final Resources resources;

      public FileDescriptorFactory(Resources var1) {
         this.resources = var1;
      }

      @Override
      public ModelLoader<Integer, ParcelFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader<>(this.resources, var1.build(Uri.class, ParcelFileDescriptor.class));
      }

      @Override
      public void teardown() {
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<Integer, InputStream> {
      private final Resources resources;

      public StreamFactory(Resources var1) {
         this.resources = var1;
      }

      @Override
      public ModelLoader<Integer, InputStream> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader<>(this.resources, var1.build(Uri.class, InputStream.class));
      }

      @Override
      public void teardown() {
      }
   }

   public static class UriFactory implements ModelLoaderFactory<Integer, Uri> {
      private final Resources resources;

      public UriFactory(Resources var1) {
         this.resources = var1;
      }

      @Override
      public ModelLoader<Integer, Uri> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader<>(this.resources, UnitModelLoader.getInstance());
      }

      @Override
      public void teardown() {
      }
   }
}
