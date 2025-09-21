package androidx.databinding;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public class DataBindingUtil {
   private static DataBindingComponent sDefaultComponent = null;
   private static DataBinderMapper sMapper = new DataBinderMapperImpl();

   private DataBindingUtil() {
   }

   public static <T extends ViewDataBinding> T bind(View var0) {
      return bind(var0, sDefaultComponent);
   }

   public static <T extends ViewDataBinding> T bind(View var0, DataBindingComponent var1) {
      ViewDataBinding var3 = getBinding(var0);
      if (var3 != null) {
         return (T)var3;
      } else {
         Object var6 = var0.getTag();
         if (var6 instanceof String) {
            String var4 = (String)var6;
            int var2 = sMapper.getLayoutId(var4);
            if (var2 != 0) {
               return (T)sMapper.getDataBinder(var1, var0, var2);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("View is not a binding layout. Tag: ");
               var5.append(var6);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            throw new IllegalArgumentException("View is not a binding layout");
         }
      }
   }

   static <T extends ViewDataBinding> T bind(DataBindingComponent var0, View var1, int var2) {
      return (T)sMapper.getDataBinder(var0, var1, var2);
   }

   static <T extends ViewDataBinding> T bind(DataBindingComponent var0, View[] var1, int var2) {
      return (T)sMapper.getDataBinder(var0, var1, var2);
   }

   private static <T extends ViewDataBinding> T bindToAddedViews(DataBindingComponent var0, ViewGroup var1, int var2, int var3) {
      int var4 = var1.getChildCount();
      int var5 = var4 - var2;
      if (var5 == 1) {
         return bind(var0, var1.getChildAt(var4 - 1), var3);
      } else {
         View[] var6 = new View[var5];

         for (int var7 = 0; var7 < var5; var7++) {
            var6[var7] = var1.getChildAt(var7 + var2);
         }

         return bind(var0, var6, var3);
      }
   }

   public static String convertBrIdToString(int var0) {
      return sMapper.convertBrIdToString(var0);
   }

   public static <T extends ViewDataBinding> T findBinding(View var0) {
      while (var0 != null) {
         ViewDataBinding var6 = ViewDataBinding.getBinding(var0);
         if (var6 != null) {
            return (T)var6;
         }

         String var8 = (String)var0.getTag();
         if (var8 instanceof String) {
            var8 = var8;
            if (var8.startsWith("layout") && var8.endsWith("_0")) {
               boolean var1;
               label37: {
                  char var4 = var8.charAt(6);
                  int var5 = var8.indexOf(47, 7);
                  boolean var2 = true;
                  boolean var3 = false;
                  if (var4 == '/') {
                     if (var5 == -1) {
                        var1 = var2;
                        break label37;
                     }
                  } else {
                     var1 = var3;
                     if (var4 != '-') {
                        break label37;
                     }

                     var1 = var3;
                     if (var5 == -1) {
                        break label37;
                     }

                     if (var8.indexOf(47, var5 + 1) == -1) {
                        var1 = var2;
                        break label37;
                     }
                  }

                  var1 = false;
               }

               if (var1) {
                  return null;
               }
            }
         }

         ViewParent var7 = var0.getParent();
         if (var7 instanceof View) {
            var0 = (View)var7;
         } else {
            var0 = null;
         }
      }

      return null;
   }

   public static <T extends ViewDataBinding> T getBinding(View var0) {
      return (T)ViewDataBinding.getBinding(var0);
   }

   public static DataBindingComponent getDefaultComponent() {
      return sDefaultComponent;
   }

   public static <T extends ViewDataBinding> T inflate(LayoutInflater var0, int var1, ViewGroup var2, boolean var3) {
      return inflate(var0, var1, var2, var3, sDefaultComponent);
   }

   public static <T extends ViewDataBinding> T inflate(LayoutInflater var0, int var1, ViewGroup var2, boolean var3, DataBindingComponent var4) {
      int var6 = 0;
      boolean var5;
      if (var2 != null && var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         var6 = var2.getChildCount();
      }

      View var7 = var0.inflate(var1, var2, var3);
      return var5 ? bindToAddedViews(var4, var2, var6, var1) : bind(var4, var7, var1);
   }

   public static <T extends ViewDataBinding> T setContentView(Activity var0, int var1) {
      return setContentView(var0, var1, sDefaultComponent);
   }

   public static <T extends ViewDataBinding> T setContentView(Activity var0, int var1, DataBindingComponent var2) {
      var0.setContentView(var1);
      return bindToAddedViews(var2, (ViewGroup)var0.getWindow().getDecorView().findViewById(16908290), 0, var1);
   }

   public static void setDefaultComponent(DataBindingComponent var0) {
      sDefaultComponent = var0;
   }
}
