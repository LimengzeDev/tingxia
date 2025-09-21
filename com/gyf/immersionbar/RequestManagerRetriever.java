package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class RequestManagerRetriever implements Callback {
   private static final int ID_REMOVE_FRAGMENT_MANAGER = 1;
   private static final int ID_REMOVE_FRAGMENT_MANAGER_REMOVE = 3;
   private static final int ID_REMOVE_SUPPORT_FRAGMENT_MANAGER = 2;
   private static final int ID_REMOVE_SUPPORT_FRAGMENT_MANAGER_REMOVE = 4;
   private final Handler mHandler;
   private final String mNotOnly;
   private final Map<FragmentManager, RequestBarManagerFragment> mPendingFragments;
   private final Map<String, RequestBarManagerFragment> mPendingRemoveFragments;
   private final Map<androidx.fragment.app.FragmentManager, SupportRequestBarManagerFragment> mPendingSupportFragments;
   private final Map<String, SupportRequestBarManagerFragment> mPendingSupportRemoveFragments;
   private final String mTag;

   private RequestManagerRetriever() {
      StringBuilder var1 = new StringBuilder();
      var1.append(ImmersionBar.class.getName());
      var1.append(".");
      this.mTag = var1.toString();
      this.mNotOnly = ".tag.notOnly.";
      this.mPendingFragments = new HashMap<>();
      this.mPendingSupportFragments = new HashMap<>();
      this.mPendingRemoveFragments = new HashMap<>();
      this.mPendingSupportRemoveFragments = new HashMap<>();
      this.mHandler = new Handler(Looper.getMainLooper(), this);
   }

   private static <T> void checkNotNull(T var0, String var1) {
      Objects.requireNonNull(var0, var1);
   }

   private RequestBarManagerFragment getFragment(FragmentManager var1, String var2) {
      return this.getFragment(var1, var2, false);
   }

   private RequestBarManagerFragment getFragment(FragmentManager var1, String var2, boolean var3) {
      RequestBarManagerFragment var5 = (RequestBarManagerFragment)var1.findFragmentByTag(var2);
      RequestBarManagerFragment var4 = var5;
      if (var5 == null) {
         var5 = this.mPendingFragments.get(var1);
         var4 = var5;
         if (var5 == null) {
            if (var3) {
               return null;
            }

            if (VERSION.SDK_INT >= 26) {
               for (Fragment var9 : var1.getFragments()) {
                  if (var9 instanceof RequestBarManagerFragment) {
                     String var7 = var9.getTag();
                     if (var7 == null) {
                        var1.beginTransaction().remove(var9).commitAllowingStateLoss();
                     } else if (var7.contains(".tag.notOnly.")) {
                        var1.beginTransaction().remove(var9).commitAllowingStateLoss();
                     }
                  }
               }
            }

            var4 = new RequestBarManagerFragment();
            this.mPendingFragments.put(var1, var4);
            var1.beginTransaction().add(var4, var2).commitAllowingStateLoss();
            this.mHandler.obtainMessage(1, var1).sendToTarget();
         }
      }

      if (var3) {
         if (this.mPendingRemoveFragments.get(var2) == null) {
            this.mPendingRemoveFragments.put(var2, var4);
            var1.beginTransaction().remove(var4).commitAllowingStateLoss();
            this.mHandler.obtainMessage(3, var2).sendToTarget();
         }

         return null;
      } else {
         return var4;
      }
   }

   static RequestManagerRetriever getInstance() {
      return RequestManagerRetriever.Holder.INSTANCE;
   }

   private SupportRequestBarManagerFragment getSupportFragment(androidx.fragment.app.FragmentManager var1, String var2) {
      return this.getSupportFragment(var1, var2, false);
   }

   private SupportRequestBarManagerFragment getSupportFragment(androidx.fragment.app.FragmentManager var1, String var2, boolean var3) {
      SupportRequestBarManagerFragment var5 = (SupportRequestBarManagerFragment)var1.findFragmentByTag(var2);
      SupportRequestBarManagerFragment var4 = var5;
      if (var5 == null) {
         var5 = this.mPendingSupportFragments.get(var1);
         var4 = var5;
         if (var5 == null) {
            if (var3) {
               return null;
            }

            for (androidx.fragment.app.Fragment var7 : var1.getFragments()) {
               if (var7 instanceof SupportRequestBarManagerFragment) {
                  String var6 = var7.getTag();
                  if (var6 == null) {
                     var1.beginTransaction().remove(var7).commitAllowingStateLoss();
                  } else if (var6.contains(".tag.notOnly.")) {
                     var1.beginTransaction().remove(var7).commitAllowingStateLoss();
                  }
               }
            }

            var4 = new SupportRequestBarManagerFragment();
            this.mPendingSupportFragments.put(var1, var4);
            var1.beginTransaction().add(var4, var2).commitAllowingStateLoss();
            this.mHandler.obtainMessage(2, var1).sendToTarget();
         }
      }

      if (var3) {
         if (this.mPendingSupportRemoveFragments.get(var2) == null) {
            this.mPendingSupportRemoveFragments.put(var2, var4);
            var1.beginTransaction().remove(var4).commitAllowingStateLoss();
            this.mHandler.obtainMessage(4, var2).sendToTarget();
         }

         return null;
      } else {
         return var4;
      }
   }

   public void destroy(Activity var1, Dialog var2, boolean var3) {
      if (var1 != null && var2 != null) {
         String var4 = this.mTag;
         StringBuilder var5 = new StringBuilder();
         var5.append(var4);
         var5.append(var2.getClass().getName());
         String var8 = var5.toString();
         var4 = var8;
         if (!var3) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var8);
            var7.append(System.identityHashCode(var2));
            var7.append(".tag.notOnly.");
            var4 = var7.toString();
         }

         if (var1 instanceof FragmentActivity) {
            this.getSupportFragment(((FragmentActivity)var1).getSupportFragmentManager(), var4, true);
         } else {
            this.getFragment(var1.getFragmentManager(), var4, true);
         }
      }
   }

   public void destroy(Fragment var1, boolean var2) {
      if (var1 != null) {
         String var3 = this.mTag;
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append(var1.getClass().getName());
         String var7 = var4.toString();
         var3 = var7;
         if (!var2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var7);
            var6.append(System.identityHashCode(var1));
            var6.append(".tag.notOnly.");
            var3 = var6.toString();
         }

         this.getFragment(var1.getChildFragmentManager(), var3, true);
      }
   }

   public void destroy(androidx.fragment.app.Fragment var1, boolean var2) {
      if (var1 != null) {
         String var3 = this.mTag;
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append(var1.getClass().getName());
         String var7 = var4.toString();
         var3 = var7;
         if (!var2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var7);
            var6.append(System.identityHashCode(var1));
            var6.append(".tag.notOnly.");
            var3 = var6.toString();
         }

         this.getSupportFragment(var1.getChildFragmentManager(), var3, true);
      }
   }

   public ImmersionBar get(Activity var1, Dialog var2, boolean var3) {
      checkNotNull(var1, "activity is null");
      checkNotNull(var2, "dialog is null");
      String var4 = this.mTag;
      StringBuilder var5 = new StringBuilder();
      var5.append(var4);
      var5.append(var2.getClass().getName());
      String var8 = var5.toString();
      var4 = var8;
      if (!var3) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var8);
         var7.append(System.identityHashCode(var2));
         var7.append(".tag.notOnly.");
         var4 = var7.toString();
      }

      return var1 instanceof FragmentActivity
         ? this.getSupportFragment(((FragmentActivity)var1).getSupportFragmentManager(), var4).get(var1, var2)
         : this.getFragment(var1.getFragmentManager(), var4).get(var1, var2);
   }

   public ImmersionBar get(Activity var1, boolean var2) {
      checkNotNull(var1, "activity is null");
      String var4 = this.mTag;
      StringBuilder var3 = new StringBuilder();
      var3.append(var4);
      var3.append(var1.getClass().getName());
      var4 = var3.toString();
      String var5 = var4;
      if (!var2) {
         var3 = new StringBuilder();
         var3.append(var4);
         var3.append(System.identityHashCode(var1));
         var3.append(".tag.notOnly.");
         var5 = var3.toString();
      }

      return var1 instanceof FragmentActivity
         ? this.getSupportFragment(((FragmentActivity)var1).getSupportFragmentManager(), var5).get(var1)
         : this.getFragment(var1.getFragmentManager(), var5).get(var1);
   }

   public ImmersionBar get(Fragment var1, boolean var2) {
      checkNotNull(var1, "fragment is null");
      checkNotNull(var1.getActivity(), "fragment.getActivity() is null");
      if (var1 instanceof DialogFragment) {
         checkNotNull(((DialogFragment)var1).getDialog(), "fragment.getDialog() is null");
      }

      String var4 = this.mTag;
      StringBuilder var3 = new StringBuilder();
      var3.append(var4);
      var3.append(var1.getClass().getName());
      var4 = var3.toString();
      String var5 = var4;
      if (!var2) {
         var3 = new StringBuilder();
         var3.append(var4);
         var3.append(System.identityHashCode(var1));
         var3.append(".tag.notOnly.");
         var5 = var3.toString();
      }

      return this.getFragment(var1.getChildFragmentManager(), var5).get(var1);
   }

   public ImmersionBar get(androidx.fragment.app.Fragment var1, boolean var2) {
      checkNotNull(var1, "fragment is null");
      checkNotNull(var1.getActivity(), "fragment.getActivity() is null");
      if (var1 instanceof androidx.fragment.app.DialogFragment) {
         checkNotNull(((androidx.fragment.app.DialogFragment)var1).getDialog(), "fragment.getDialog() is null");
      }

      String var3 = this.mTag;
      StringBuilder var4 = new StringBuilder();
      var4.append(var3);
      var4.append(var1.getClass().getName());
      String var7 = var4.toString();
      var3 = var7;
      if (!var2) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var7);
         var6.append(System.identityHashCode(var1));
         var6.append(".tag.notOnly.");
         var3 = var6.toString();
      }

      return this.getSupportFragment(var1.getChildFragmentManager(), var3).get(var1);
   }

   public boolean handleMessage(Message var1) {
      int var2 = var1.what;
      boolean var3 = true;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  var3 = false;
               } else {
                  String var4 = (String)var1.obj;
                  this.mPendingSupportRemoveFragments.remove(var4);
               }
            } else {
               String var5 = (String)var1.obj;
               this.mPendingRemoveFragments.remove(var5);
            }
         } else {
            androidx.fragment.app.FragmentManager var6 = (androidx.fragment.app.FragmentManager)var1.obj;
            this.mPendingSupportFragments.remove(var6);
         }
      } else {
         FragmentManager var7 = (FragmentManager)var1.obj;
         this.mPendingFragments.remove(var7);
      }

      return var3;
   }

   private static class Holder {
      private static final RequestManagerRetriever INSTANCE = new RequestManagerRetriever();
   }
}
