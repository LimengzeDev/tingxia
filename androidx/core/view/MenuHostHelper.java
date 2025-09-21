package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class MenuHostHelper {
   private final CopyOnWriteArrayList<MenuProvider> mMenuProviders = new CopyOnWriteArrayList<>();
   private final Runnable mOnInvalidateMenuCallback;
   private final Map<MenuProvider, MenuHostHelper.LifecycleContainer> mProviderToLifecycleContainers = new HashMap<>();

   public MenuHostHelper(Runnable var1) {
      this.mOnInvalidateMenuCallback = var1;
   }

   public void addMenuProvider(MenuProvider var1) {
      this.mMenuProviders.add(var1);
      this.mOnInvalidateMenuCallback.run();
   }

   public void addMenuProvider(MenuProvider var1, LifecycleOwner var2) {
      this.addMenuProvider(var1);
      Lifecycle var4 = var2.getLifecycle();
      MenuHostHelper.LifecycleContainer var3 = this.mProviderToLifecycleContainers.remove(var1);
      if (var3 != null) {
         var3.clearObservers();
      }

      MenuHostHelper$$ExternalSyntheticLambda0 var5 = new MenuHostHelper$$ExternalSyntheticLambda0(this, var1);
      this.mProviderToLifecycleContainers.put(var1, new MenuHostHelper.LifecycleContainer(var4, var5));
   }

   public void addMenuProvider(MenuProvider var1, LifecycleOwner var2, Lifecycle.State var3) {
      Lifecycle var5 = var2.getLifecycle();
      MenuHostHelper.LifecycleContainer var4 = this.mProviderToLifecycleContainers.remove(var1);
      if (var4 != null) {
         var4.clearObservers();
      }

      MenuHostHelper$$ExternalSyntheticLambda1 var6 = new MenuHostHelper$$ExternalSyntheticLambda1(this, var3, var1);
      this.mProviderToLifecycleContainers.put(var1, new MenuHostHelper.LifecycleContainer(var5, var6));
   }

   public void onCreateMenu(Menu var1, MenuInflater var2) {
      Iterator var3 = this.mMenuProviders.iterator();

      while (var3.hasNext()) {
         ((MenuProvider)var3.next()).onCreateMenu(var1, var2);
      }
   }

   public boolean onMenuItemSelected(MenuItem var1) {
      Iterator var2 = this.mMenuProviders.iterator();

      while (var2.hasNext()) {
         if (((MenuProvider)var2.next()).onMenuItemSelected(var1)) {
            return true;
         }
      }

      return false;
   }

   public void removeMenuProvider(MenuProvider var1) {
      this.mMenuProviders.remove(var1);
      MenuHostHelper.LifecycleContainer var2 = this.mProviderToLifecycleContainers.remove(var1);
      if (var2 != null) {
         var2.clearObservers();
      }

      this.mOnInvalidateMenuCallback.run();
   }

   private static class LifecycleContainer {
      final Lifecycle mLifecycle;
      private LifecycleEventObserver mObserver;

      LifecycleContainer(Lifecycle var1, LifecycleEventObserver var2) {
         this.mLifecycle = var1;
         this.mObserver = var2;
         var1.addObserver(var2);
      }

      void clearObservers() {
         this.mLifecycle.removeObserver(this.mObserver);
         this.mObserver = null;
      }
   }
}
