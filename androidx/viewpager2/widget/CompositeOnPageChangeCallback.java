package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

final class CompositeOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
   private final List<ViewPager2.OnPageChangeCallback> mCallbacks;

   CompositeOnPageChangeCallback(int var1) {
      this.mCallbacks = new ArrayList<>(var1);
   }

   private void throwCallbackListModifiedWhileInUse(ConcurrentModificationException var1) {
      throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", var1);
   }

   void addOnPageChangeCallback(ViewPager2.OnPageChangeCallback var1) {
      this.mCallbacks.add(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void onPageScrollStateChanged(int var1) {
      ConcurrentModificationException var10000;
      label24: {
         Iterator var2;
         try {
            var2 = this.mCallbacks.iterator();
         } catch (ConcurrentModificationException var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label24;
         }

         while (true) {
            try {
               if (!var2.hasNext()) {
                  return;
               }

               ((ViewPager2.OnPageChangeCallback)var2.next()).onPageScrollStateChanged(var1);
            } catch (ConcurrentModificationException var3) {
               var10000 = var3;
               boolean var6 = false;
               break;
            }
         }
      }

      ConcurrentModificationException var5 = var10000;
      this.throwCallbackListModifiedWhileInUse(var5);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void onPageScrolled(int var1, float var2, int var3) {
      ConcurrentModificationException var10000;
      label24: {
         Iterator var4;
         try {
            var4 = this.mCallbacks.iterator();
         } catch (ConcurrentModificationException var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label24;
         }

         while (true) {
            try {
               if (!var4.hasNext()) {
                  return;
               }

               ((ViewPager2.OnPageChangeCallback)var4.next()).onPageScrolled(var1, var2, var3);
            } catch (ConcurrentModificationException var5) {
               var10000 = var5;
               boolean var8 = false;
               break;
            }
         }
      }

      ConcurrentModificationException var7 = var10000;
      this.throwCallbackListModifiedWhileInUse(var7);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void onPageSelected(int var1) {
      ConcurrentModificationException var10000;
      label24: {
         Iterator var2;
         try {
            var2 = this.mCallbacks.iterator();
         } catch (ConcurrentModificationException var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label24;
         }

         while (true) {
            try {
               if (!var2.hasNext()) {
                  return;
               }

               ((ViewPager2.OnPageChangeCallback)var2.next()).onPageSelected(var1);
            } catch (ConcurrentModificationException var3) {
               var10000 = var3;
               boolean var6 = false;
               break;
            }
         }
      }

      ConcurrentModificationException var5 = var10000;
      this.throwCallbackListModifiedWhileInUse(var5);
   }

   void removeOnPageChangeCallback(ViewPager2.OnPageChangeCallback var1) {
      this.mCallbacks.remove(var1);
   }
}
