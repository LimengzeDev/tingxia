package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.R;

public class AppCompatRatingBar extends RatingBar {
   private final AppCompatProgressBarHelper mAppCompatProgressBarHelper;

   public AppCompatRatingBar(Context var1) {
      this(var1, null);
   }

   public AppCompatRatingBar(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.ratingBarStyle);
   }

   public AppCompatRatingBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      ThemeUtils.checkAppCompatTheme(this, this.getContext());
      AppCompatProgressBarHelper var4 = new AppCompatProgressBarHelper(this);
      this.mAppCompatProgressBarHelper = var4;
      var4.loadFromAttributes(var2, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void onMeasure(int var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            Bitmap var3;
            try {
               super.onMeasure(var1, var2);
               var3 = this.mAppCompatProgressBarHelper.getSampleTile();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            if (var3 == null) {
               break label55;
            }

            label50:
            try {
               this.setMeasuredDimension(View.resolveSizeAndState(var3.getWidth() * this.getNumStars(), var1, 0), this.getMeasuredHeight());
               break label55;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label50;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }
}
