package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater.Factory2;
import android.view.View.OnAttachStateChangeListener;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;

class FragmentLayoutInflaterFactory implements Factory2 {
   private static final String TAG = "FragmentManager";
   final FragmentManager mFragmentManager;

   FragmentLayoutInflaterFactory(FragmentManager var1) {
      this.mFragmentManager = var1;
   }

   public View onCreateView(View var1, String var2, Context var3, AttributeSet var4) {
      if (FragmentContainerView.class.getName().equals(var2)) {
         return new FragmentContainerView(var3, var4, this.mFragmentManager);
      } else {
         boolean var8 = "fragment".equals(var2);
         Fragment var17 = null;
         if (!var8) {
            return null;
         } else {
            String var9 = var4.getAttributeValue(null, "class");
            TypedArray var12 = var3.obtainStyledAttributes(var4, R.styleable.Fragment);
            String var10 = var9;
            if (var9 == null) {
               var10 = var12.getString(R.styleable.Fragment_android_name);
            }

            int var7 = var12.getResourceId(R.styleable.Fragment_android_id, -1);
            String var11 = var12.getString(R.styleable.Fragment_android_tag);
            var12.recycle();
            if (var10 != null && FragmentFactory.isFragmentClass(var3.getClassLoader(), var10)) {
               int var5;
               if (var1 != null) {
                  var5 = var1.getId();
               } else {
                  var5 = 0;
               }

               if (var5 == -1 && var7 == -1 && var11 == null) {
                  StringBuilder var16 = new StringBuilder();
                  var16.append(var4.getPositionDescription());
                  var16.append(": Must specify unique android:id, android:tag, or have a parent with an id for ");
                  var16.append(var10);
                  throw new IllegalArgumentException(var16.toString());
               } else {
                  if (var7 != -1) {
                     var17 = this.mFragmentManager.findFragmentById(var7);
                  }

                  Fragment var24 = var17;
                  if (var17 == null) {
                     var24 = var17;
                     if (var11 != null) {
                        var24 = this.mFragmentManager.findFragmentByTag(var11);
                     }
                  }

                  Fragment var18 = var24;
                  if (var24 == null) {
                     var18 = var24;
                     if (var5 != -1) {
                        var18 = this.mFragmentManager.findFragmentById(var5);
                     }
                  }

                  Fragment var20;
                  FragmentStateManager var23;
                  if (var18 == null) {
                     Fragment var19 = this.mFragmentManager.getFragmentFactory().instantiate(var3.getClassLoader(), var10);
                     var19.mFromLayout = true;
                     int var6;
                     if (var7 != 0) {
                        var6 = var7;
                     } else {
                        var6 = var5;
                     }

                     var19.mFragmentId = var6;
                     var19.mContainerId = var5;
                     var19.mTag = var11;
                     var19.mInLayout = true;
                     var19.mFragmentManager = this.mFragmentManager;
                     var19.mHost = this.mFragmentManager.getHost();
                     var19.onInflate(this.mFragmentManager.getHost().getContext(), var4, var19.mSavedFragmentState);
                     FragmentStateManager var25 = this.mFragmentManager.addFragment(var19);
                     var20 = var19;
                     var23 = var25;
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var21 = new StringBuilder();
                        var21.append("Fragment ");
                        var21.append(var19);
                        var21.append(" has been inflated via the <fragment> tag: id=0x");
                        var21.append(Integer.toHexString(var7));
                        Log.v("FragmentManager", var21.toString());
                        var20 = var19;
                        var23 = var25;
                     }
                  } else {
                     if (var18.mInLayout) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append(var4.getPositionDescription());
                        var15.append(": Duplicate id 0x");
                        var15.append(Integer.toHexString(var7));
                        var15.append(", tag ");
                        var15.append(var11);
                        var15.append(", or parent id 0x");
                        var15.append(Integer.toHexString(var5));
                        var15.append(" with another fragment for ");
                        var15.append(var10);
                        throw new IllegalArgumentException(var15.toString());
                     }

                     var18.mInLayout = true;
                     var18.mFragmentManager = this.mFragmentManager;
                     var18.mHost = this.mFragmentManager.getHost();
                     var18.onInflate(this.mFragmentManager.getHost().getContext(), var4, var18.mSavedFragmentState);
                     FragmentStateManager var26 = this.mFragmentManager.createOrGetFragmentStateManager(var18);
                     var20 = var18;
                     var23 = var26;
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var22 = new StringBuilder();
                        var22.append("Retained Fragment ");
                        var22.append(var18);
                        var22.append(" has been re-attached via the <fragment> tag: id=0x");
                        var22.append(Integer.toHexString(var7));
                        Log.v("FragmentManager", var22.toString());
                        var23 = var26;
                        var20 = var18;
                     }
                  }

                  ViewGroup var13 = (ViewGroup)var1;
                  FragmentStrictMode.onFragmentTagUsage(var20, var13);
                  var20.mContainer = var13;
                  var23.moveToExpectedState();
                  var23.ensureInflatedView();
                  if (var20.mView != null) {
                     if (var7 != 0) {
                        var20.mView.setId(var7);
                     }

                     if (var20.mView.getTag() == null) {
                        var20.mView.setTag(var11);
                     }

                     var20.mView
                        .addOnAttachStateChangeListener(
                           new OnAttachStateChangeListener(this, var23) {
                              final FragmentLayoutInflaterFactory this$0;
                              final FragmentStateManager val$fragmentStateManager;

                              {
                                 this.this$0 = var1;
                                 this.val$fragmentStateManager = var2;
                              }

                              public void onViewAttachedToWindow(View var1) {
                                 Fragment var2 = this.val$fragmentStateManager.getFragment();
                                 this.val$fragmentStateManager.moveToExpectedState();
                                 SpecialEffectsController.getOrCreateController((ViewGroup)var2.mView.getParent(), this.this$0.mFragmentManager)
                                    .forceCompleteAllOperations();
                              }

                              public void onViewDetachedFromWindow(View var1) {
                              }
                           }
                        );
                     return var20.mView;
                  } else {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Fragment ");
                     var14.append(var10);
                     var14.append(" did not create a view.");
                     throw new IllegalStateException(var14.toString());
                  }
               }
            } else {
               return null;
            }
         }
      }
   }

   public View onCreateView(String var1, Context var2, AttributeSet var3) {
      return this.onCreateView(null, var1, var2, var3);
   }
}
