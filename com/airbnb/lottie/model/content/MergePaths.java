package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Logger;

public class MergePaths implements ContentModel {
   private final boolean hidden;
   private final MergePaths.MergePathsMode mode;
   private final String name;

   public MergePaths(String var1, MergePaths.MergePathsMode var2, boolean var3) {
      this.name = var1;
      this.mode = var2;
      this.hidden = var3;
   }

   public MergePaths.MergePathsMode getMode() {
      return this.mode;
   }

   public String getName() {
      return this.name;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   @Override
   public Content toContent(LottieDrawable var1, BaseLayer var2) {
      if (!var1.enableMergePathsForKitKatAndAbove()) {
         Logger.warning("Animation contains merge paths but they are disabled.");
         return null;
      } else {
         return new MergePathsContent(this);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MergePaths{mode=");
      var1.append(this.mode);
      var1.append('}');
      return var1.toString();
   }

   public static enum MergePathsMode {
      ADD,
      EXCLUDE_INTERSECTIONS,
      INTERSECT,
      MERGE,
      SUBTRACT;
      private static final MergePaths.MergePathsMode[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MergePaths.MergePathsMode var0 = new MergePaths.MergePathsMode();
         MERGE = var0;
         MergePaths.MergePathsMode var2 = new MergePaths.MergePathsMode();
         ADD = var2;
         MergePaths.MergePathsMode var3 = new MergePaths.MergePathsMode();
         SUBTRACT = var3;
         MergePaths.MergePathsMode var4 = new MergePaths.MergePathsMode();
         INTERSECT = var4;
         MergePaths.MergePathsMode var1 = new MergePaths.MergePathsMode();
         EXCLUDE_INTERSECTIONS = var1;
         $VALUES = new MergePaths.MergePathsMode[]{var0, var2, var3, var4, var1};
      }

      public static MergePaths.MergePathsMode forId(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     return var0 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
                  } else {
                     return INTERSECT;
                  }
               } else {
                  return SUBTRACT;
               }
            } else {
               return ADD;
            }
         } else {
            return MERGE;
         }
      }
   }
}
