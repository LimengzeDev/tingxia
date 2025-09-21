package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

public abstract class PagerAdapter {
   public static final int POSITION_NONE = -2;
   public static final int POSITION_UNCHANGED = -1;
   private final DataSetObservable mObservable = new DataSetObservable();
   private DataSetObserver mViewPagerObserver;

   @Deprecated
   public void destroyItem(View var1, int var2, Object var3) {
      throw new UnsupportedOperationException("Required method destroyItem was not overridden");
   }

   public void destroyItem(ViewGroup var1, int var2, Object var3) {
      this.destroyItem((View)var1, var2, var3);
   }

   @Deprecated
   public void finishUpdate(View var1) {
   }

   public void finishUpdate(ViewGroup var1) {
      this.finishUpdate((View)var1);
   }

   public abstract int getCount();

   public int getItemPosition(Object var1) {
      return -1;
   }

   public CharSequence getPageTitle(int var1) {
      return null;
   }

   public float getPageWidth(int var1) {
      return 1.0F;
   }

   @Deprecated
   public Object instantiateItem(View var1, int var2) {
      throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
   }

   public Object instantiateItem(ViewGroup var1, int var2) {
      return this.instantiateItem((View)var1, var2);
   }

   public abstract boolean isViewFromObject(View var1, Object var2);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void notifyDataSetChanged() {
      synchronized (this){} // $VF: monitorenter 

      label137: {
         Throwable var10000;
         label138: {
            DataSetObserver var1;
            try {
               var1 = this.mViewPagerObserver;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label138;
            }

            if (var1 != null) {
               try {
                  var1.onChanged();
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var23 = false;
                  break label138;
               }
            }

            label125:
            try {
               // $VF: monitorexit
               break label137;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var24 = false;
               break label125;
            }
         }

         while (true) {
            Throwable var22 = var10000;

            try {
               // $VF: monitorexit
               throw var22;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var25 = false;
               continue;
            }
         }
      }

      this.mObservable.notifyChanged();
   }

   public void registerDataSetObserver(DataSetObserver var1) {
      this.mObservable.registerObserver(var1);
   }

   public void restoreState(Parcelable var1, ClassLoader var2) {
   }

   public Parcelable saveState() {
      return null;
   }

   @Deprecated
   public void setPrimaryItem(View var1, int var2, Object var3) {
   }

   public void setPrimaryItem(ViewGroup var1, int var2, Object var3) {
      this.setPrimaryItem((View)var1, var2, var3);
   }

   void setViewPagerObserver(DataSetObserver param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 0: aload 0
      // 1: monitorenter
      // 2: aload 0
      // 3: aload 1
      // 4: putfield androidx/viewpager/widget/PagerAdapter.mViewPagerObserver Landroid/database/DataSetObserver;
      // 7: aload 0
      // 8: monitorexit
      // 9: return
      // a: astore 1
      // b: aload 0
      // c: monitorexit
      // d: aload 1
      // e: athrow
   }

   @Deprecated
   public void startUpdate(View var1) {
   }

   public void startUpdate(ViewGroup var1) {
      this.startUpdate((View)var1);
   }

   public void unregisterDataSetObserver(DataSetObserver var1) {
      this.mObservable.unregisterObserver(var1);
   }
}
