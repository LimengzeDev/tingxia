package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
public class RequestManagerFragment extends Fragment {
   private static final String TAG = "RMFragment";
   private final Set<RequestManagerFragment> childRequestManagerFragments;
   private final ActivityFragmentLifecycle lifecycle;
   private Fragment parentFragmentHint;
   private RequestManager requestManager;
   private final RequestManagerTreeNode requestManagerTreeNode = new RequestManagerFragment.FragmentRequestManagerTreeNode(this);
   private RequestManagerFragment rootRequestManagerFragment;

   public RequestManagerFragment() {
      this(new ActivityFragmentLifecycle());
   }

   RequestManagerFragment(ActivityFragmentLifecycle var1) {
      this.childRequestManagerFragments = new HashSet<>();
      this.lifecycle = var1;
   }

   private void addChildRequestManagerFragment(RequestManagerFragment var1) {
      this.childRequestManagerFragments.add(var1);
   }

   private Fragment getParentFragmentUsingHint() {
      Fragment var1;
      if (VERSION.SDK_INT >= 17) {
         var1 = this.getParentFragment();
      } else {
         var1 = null;
      }

      if (var1 == null) {
         var1 = this.parentFragmentHint;
      }

      return var1;
   }

   private boolean isDescendant(Fragment var1) {
      Fragment var2 = this.getParentFragment();

      while (true) {
         Fragment var3 = var1.getParentFragment();
         if (var3 == null) {
            return false;
         }

         if (var3.equals(var2)) {
            return true;
         }

         var1 = var1.getParentFragment();
      }
   }

   private void registerFragmentWithRoot(Activity var1) {
      this.unregisterFragmentWithRoot();
      RequestManagerFragment var2 = Glide.get(var1).getRequestManagerRetriever().getRequestManagerFragment(var1);
      this.rootRequestManagerFragment = var2;
      if (!this.equals(var2)) {
         this.rootRequestManagerFragment.addChildRequestManagerFragment(this);
      }
   }

   private void removeChildRequestManagerFragment(RequestManagerFragment var1) {
      this.childRequestManagerFragments.remove(var1);
   }

   private void unregisterFragmentWithRoot() {
      RequestManagerFragment var1 = this.rootRequestManagerFragment;
      if (var1 != null) {
         var1.removeChildRequestManagerFragment(this);
         this.rootRequestManagerFragment = null;
      }
   }

   Set<RequestManagerFragment> getDescendantRequestManagerFragments() {
      if (this.equals(this.rootRequestManagerFragment)) {
         return Collections.unmodifiableSet(this.childRequestManagerFragments);
      } else if (this.rootRequestManagerFragment != null && VERSION.SDK_INT >= 17) {
         HashSet var1 = new HashSet();

         for (RequestManagerFragment var3 : this.rootRequestManagerFragment.getDescendantRequestManagerFragments()) {
            if (this.isDescendant(var3.getParentFragment())) {
               var1.add(var3);
            }
         }

         return Collections.unmodifiableSet(var1);
      } else {
         return Collections.emptySet();
      }
   }

   ActivityFragmentLifecycle getGlideLifecycle() {
      return this.lifecycle;
   }

   public RequestManager getRequestManager() {
      return this.requestManager;
   }

   public RequestManagerTreeNode getRequestManagerTreeNode() {
      return this.requestManagerTreeNode;
   }

   public void onAttach(Activity var1) {
      super.onAttach(var1);

      try {
         this.registerFragmentWithRoot(var1);
      } catch (IllegalStateException var2) {
         if (Log.isLoggable("RMFragment", 5)) {
            Log.w("RMFragment", "Unable to register fragment with root", var2);
         }
      }
   }

   public void onDestroy() {
      super.onDestroy();
      this.lifecycle.onDestroy();
      this.unregisterFragmentWithRoot();
   }

   public void onDetach() {
      super.onDetach();
      this.unregisterFragmentWithRoot();
   }

   public void onStart() {
      super.onStart();
      this.lifecycle.onStart();
   }

   public void onStop() {
      super.onStop();
      this.lifecycle.onStop();
   }

   void setParentFragmentHint(Fragment var1) {
      this.parentFragmentHint = var1;
      if (var1 != null && var1.getActivity() != null) {
         this.registerFragmentWithRoot(var1.getActivity());
      }
   }

   public void setRequestManager(RequestManager var1) {
      this.requestManager = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(super.toString());
      var1.append("{parent=");
      var1.append(this.getParentFragmentUsingHint());
      var1.append("}");
      return var1.toString();
   }

   private class FragmentRequestManagerTreeNode implements RequestManagerTreeNode {
      final RequestManagerFragment this$0;

      FragmentRequestManagerTreeNode(RequestManagerFragment var1) {
         this.this$0 = var1;
      }

      @Override
      public Set<RequestManager> getDescendants() {
         Set var2 = this.this$0.getDescendantRequestManagerFragments();
         HashSet var1 = new HashSet(var2.size());

         for (RequestManagerFragment var4 : var2) {
            if (var4.getRequestManager() != null) {
               var1.add(var4.getRequestManager());
            }
         }

         return var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(super.toString());
         var1.append("{fragment=");
         var1.append(this.this$0);
         var1.append("}");
         return var1.toString();
      }
   }
}
