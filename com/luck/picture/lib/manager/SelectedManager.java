package com.luck.picture.lib.manager;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.List;

public final class SelectedManager {
   public static final int ADD_SUCCESS = 0;
   public static final int INVALID = -1;
   public static final int REMOVE = 1;
   public static final int SUCCESS = 200;
   private static final ArrayList<LocalMediaFolder> albumDataSource = new ArrayList<>();
   private static LocalMediaFolder currentLocalMediaFolder;
   private static final ArrayList<LocalMedia> dataSource = new ArrayList<>();
   private static final ArrayList<LocalMedia> selectedPreviewResult = new ArrayList<>();
   private static final ArrayList<LocalMedia> selectedResult = new ArrayList<>();

   public static void addAlbumDataSource(List<LocalMediaFolder> var0) {
      if (var0 != null) {
         clearAlbumDataSource();
         albumDataSource.addAll(var0);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void addAllSelectResult(ArrayList<LocalMedia> var0) {
      Class<SelectedManager> var1 = SelectedManager.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         selectedResult.addAll(var0);
      } finally {
         // $VF: monitorexit
      }
   }

   public static void addDataSource(ArrayList<LocalMedia> var0) {
      if (var0 != null) {
         clearDataSource();
         dataSource.addAll(var0);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void addSelectResult(LocalMedia var0) {
      Class<SelectedManager> var1 = SelectedManager.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         selectedResult.add(var0);
      } finally {
         // $VF: monitorexit
      }
   }

   public static void addSelectedPreviewResult(ArrayList<LocalMedia> var0) {
      clearPreviewData();
      selectedPreviewResult.addAll(var0);
   }

   public static void clearAlbumDataSource() {
      ArrayList var0 = albumDataSource;
      if (var0.size() > 0) {
         var0.clear();
      }
   }

   public static void clearDataSource() {
      ArrayList var0 = dataSource;
      if (var0.size() > 0) {
         var0.clear();
      }
   }

   public static void clearPreviewData() {
      ArrayList var0 = selectedPreviewResult;
      if (var0.size() > 0) {
         var0.clear();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void clearSelectResult() {
      Class<SelectedManager> var0 = SelectedManager.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         ArrayList var1 = selectedResult;
         if (var1.size() > 0) {
            var1.clear();
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public static ArrayList<LocalMediaFolder> getAlbumDataSource() {
      return albumDataSource;
   }

   public static LocalMediaFolder getCurrentLocalMediaFolder() {
      return currentLocalMediaFolder;
   }

   public static ArrayList<LocalMedia> getDataSource() {
      return dataSource;
   }

   public static int getSelectCount() {
      return selectedResult.size();
   }

   public static ArrayList<LocalMedia> getSelectedPreviewResult() {
      return selectedPreviewResult;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ArrayList<LocalMedia> getSelectedResult() {
      Class<SelectedManager> var0 = SelectedManager.class;
      synchronized (var0){} // $VF: monitorenter 

      ArrayList var1;
      try {
         var1 = selectedResult;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public static String getTopResultMimeType() {
      ArrayList var0 = selectedResult;
      String var1;
      if (var0.size() > 0) {
         var1 = ((LocalMedia)var0.get(0)).getMimeType();
      } else {
         var1 = "";
      }

      return var1;
   }

   public static void setCurrentLocalMediaFolder(LocalMediaFolder var0) {
      currentLocalMediaFolder = var0;
   }
}
