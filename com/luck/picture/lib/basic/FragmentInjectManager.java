package com.luck.picture.lib.basic;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.R;
import com.luck.picture.lib.utils.ActivityCompatHelper;

public class FragmentInjectManager {
   public static void injectFragment(FragmentActivity var0, String var1, Fragment var2) {
      if (ActivityCompatHelper.checkFragmentNonExits(var0, var1)) {
         var0.getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, var2, var1).addToBackStack(var1).commitAllowingStateLoss();
      }
   }

   public static void injectSystemRoomFragment(FragmentManager var0, String var1, Fragment var2) {
      var0.beginTransaction().add(16908290, var2, var1).addToBackStack(var1).commitAllowingStateLoss();
   }
}
