package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.Path.Op;
import android.os.Build.VERSION;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class MergePathsContent implements PathContent, GreedyContent {
   private final Path firstPath = new Path();
   private final MergePaths mergePaths;
   private final String name;
   private final Path path;
   private final List<PathContent> pathContents;
   private final Path remainderPath = new Path();

   public MergePathsContent(MergePaths var1) {
      this.path = new Path();
      this.pathContents = new ArrayList<>();
      if (VERSION.SDK_INT >= 19) {
         this.name = var1.getName();
         this.mergePaths = var1;
      } else {
         throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
      }
   }

   private void addPaths() {
      for (int var1 = 0; var1 < this.pathContents.size(); var1++) {
         this.path.addPath(this.pathContents.get(var1).getPath());
      }
   }

   private void opFirstPathWithRest(Op var1) {
      this.remainderPath.reset();
      this.firstPath.reset();

      for (int var2 = this.pathContents.size() - 1; var2 >= 1; var2--) {
         PathContent var4 = this.pathContents.get(var2);
         if (var4 instanceof ContentGroup) {
            ContentGroup var6 = (ContentGroup)var4;
            List var8 = var6.getPathList();

            for (int var3 = var8.size() - 1; var3 >= 0; var3--) {
               Path var5 = ((PathContent)var8.get(var3)).getPath();
               var5.transform(var6.getTransformationMatrix());
               this.remainderPath.addPath(var5);
            }
         } else {
            this.remainderPath.addPath(var4.getPath());
         }
      }

      List var9 = this.pathContents;
      int var7 = 0;
      PathContent var10 = (PathContent)var9.get(0);
      if (var10 instanceof ContentGroup) {
         ContentGroup var12 = (ContentGroup)var10;

         for (List var13 = var12.getPathList(); var7 < var13.size(); var7++) {
            Path var11 = ((PathContent)var13.get(var7)).getPath();
            var11.transform(var12.getTransformationMatrix());
            this.firstPath.addPath(var11);
         }
      } else {
         this.firstPath.set(var10.getPath());
      }

      this.path.op(this.firstPath, this.remainderPath, var1);
   }

   @Override
   public void absorbContent(ListIterator<Content> var1) {
      while (var1.hasPrevious() && var1.previous() != this) {
      }

      while (var1.hasPrevious()) {
         Content var2 = (Content)var1.previous();
         if (var2 instanceof PathContent) {
            this.pathContents.add((PathContent)var2);
            var1.remove();
         }
      }
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public Path getPath() {
      this.path.reset();
      if (this.mergePaths.isHidden()) {
         return this.path;
      } else {
         int var1 = <unrepresentable>.$SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[this.mergePaths.getMode().ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 == 5) {
                        this.opFirstPathWithRest(Op.XOR);
                     }
                  } else {
                     this.opFirstPathWithRest(Op.INTERSECT);
                  }
               } else {
                  this.opFirstPathWithRest(Op.REVERSE_DIFFERENCE);
               }
            } else {
               this.opFirstPathWithRest(Op.UNION);
            }
         } else {
            this.addPaths();
         }

         return this.path;
      }
   }

   @Override
   public void setContents(List<Content> var1, List<Content> var2) {
      for (int var3 = 0; var3 < this.pathContents.size(); var3++) {
         this.pathContents.get(var3).setContents(var1, var2);
      }
   }
}
