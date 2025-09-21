package com.luck.picture.lib.loader;

import android.content.Context;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaExtraInfo;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SortUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.io.File;
import java.io.FileFilter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

public final class SandboxFileLoader {
   public static ArrayList<LocalMedia> loadInAppSandboxFile(Context var0, String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         ArrayList var18 = new ArrayList();
         File var21 = new File(var1);
         if (var21.exists()) {
            File[] var20 = var21.listFiles(new FileFilter() {
               @Override
               public boolean accept(File var1) {
                  return var1.isDirectory() ^ true;
               }
            });
            if (var20 == null) {
               return var18;
            }

            PictureSelectionConfig var19 = PictureSelectionConfig.getInstance();

            try {
               var26 = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException var25) {
               var25.printStackTrace();
               var26 = null;
            }

            for (File var23 : var20) {
               String var22 = MediaUtils.getMimeTypeFromMediaUrl(var23.getAbsolutePath());
               if ((PictureSelectionConfig.onQueryFilterListener == null || !PictureSelectionConfig.onQueryFilterListener.onFilter(var23.getAbsolutePath()))
                  && (
                     var19.chooseMode == SelectMimeType.ofImage()
                        ? PictureMimeType.isHasImage(var22)
                        : (
                           var19.chooseMode == SelectMimeType.ofVideo()
                              ? PictureMimeType.isHasVideo(var22)
                              : var19.chooseMode != SelectMimeType.ofAudio() || PictureMimeType.isHasAudio(var22)
                        )
                  )
                  && (var19.queryOnlyList == null || var19.queryOnlyList.size() <= 0 || var19.queryOnlyList.contains(var22))
                  && (var19.isGif || !PictureMimeType.isHasGif(var22))) {
                  String var17 = var23.getAbsolutePath();
                  long var11 = var23.length();
                  if (var11 > 0L) {
                     long var9;
                     if (var26 != null) {
                        var26.update(var17.getBytes());
                        var9 = new BigInteger(1, var26.digest()).longValue();
                     } else {
                        var9 = var23.lastModified() / 1000L;
                     }

                     int var5;
                     long var7;
                     long var13;
                     long var15;
                     int var28;
                     label94: {
                        var15 = ValueOf.toLong(var21.getName().hashCode());
                        var13 = var23.lastModified() / 1000L;
                        int var2;
                        if (PictureMimeType.isHasVideo(var22)) {
                           MediaExtraInfo var24 = MediaUtils.getVideoSize(var0, var17);
                           var28 = var24.getWidth();
                           var2 = var24.getHeight();
                           var7 = var24.getDuration();
                        } else {
                           if (!PictureMimeType.isHasAudio(var22)) {
                              MediaExtraInfo var31 = MediaUtils.getImageSize(var0, var17);
                              var2 = var31.getWidth();
                              var28 = var31.getHeight();
                              var7 = 0L;
                              var5 = var2;
                              break label94;
                           }

                           MediaExtraInfo var30 = MediaUtils.getAudioSize(var0, var17);
                           var28 = var30.getWidth();
                           var2 = var30.getHeight();
                           var7 = var30.getDuration();
                        }

                        var5 = var28;
                        var28 = var2;
                     }

                     if (!PictureMimeType.isHasVideo(var22) && !PictureMimeType.isHasAudio(var22)
                        || (var19.filterVideoMinSecond <= 0 || var7 >= (long)var19.filterVideoMinSecond)
                           && (var19.filterVideoMaxSecond <= 0 || var7 <= (long)var19.filterVideoMaxSecond)
                           && var7 != 0L) {
                        LocalMedia var29 = LocalMedia.parseLocalMedia(
                           var9, var17, var17, var23.getName(), var21.getName(), var7, var19.chooseMode, var22, var5, var28, var11, var15, var13
                        );
                        if (!SdkVersionUtils.isQ()) {
                           var17 = null;
                        }

                        var29.setSandboxPath(var17);
                        var18.add(var29);
                     }
                  }
               }
            }
         }

         return var18;
      }
   }

   public static LocalMediaFolder loadInAppSandboxFolderFile(Context var0, String var1) {
      ArrayList var4 = loadInAppSandboxFile(var0, var1);
      LocalMediaFolder var3;
      if (var4 != null && var4.size() > 0) {
         SortUtils.sortLocalMediaAddedTime(var4);
         LocalMedia var2 = (LocalMedia)var4.get(0);
         var3 = new LocalMediaFolder();
         var3.setFolderName(var2.getParentFolderName());
         var3.setFirstImagePath(var2.getPath());
         var3.setFirstMimeType(var2.getMimeType());
         var3.setBucketId(var2.getBucketId());
         var3.setFolderTotalNum(var4.size());
         var3.setData(var4);
      } else {
         var3 = null;
      }

      return var3;
   }
}
