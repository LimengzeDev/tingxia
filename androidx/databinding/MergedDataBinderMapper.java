package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class MergedDataBinderMapper extends DataBinderMapper {
   private static final String TAG = "MergedDataBinderMapper";
   private Set<Class<? extends DataBinderMapper>> mExistingMappers = new HashSet<>();
   private List<String> mFeatureBindingMappers;
   private List<DataBinderMapper> mMappers = new CopyOnWriteArrayList<>();

   public MergedDataBinderMapper() {
      this.mFeatureBindingMappers = new CopyOnWriteArrayList<>();
   }

   private boolean loadFeatures() {
      Iterator var2 = this.mFeatureBindingMappers.iterator();
      boolean var1 = false;

      while (var2.hasNext()) {
         String var3 = (String)var2.next();

         try {
            Class var10 = Class.forName(var3);
            if (!DataBinderMapper.class.isAssignableFrom(var10)) {
               continue;
            }

            this.addMapper((DataBinderMapper)var10.newInstance());
            this.mFeatureBindingMappers.remove(var3);
         } catch (ClassNotFoundException var6) {
            continue;
         } catch (IllegalAccessException var7) {
            StringBuilder var9 = new StringBuilder();
            var9.append("unable to add feature mapper for ");
            var9.append(var3);
            Log.e("MergedDataBinderMapper", var9.toString(), var7);
            continue;
         } catch (InstantiationException var8) {
            StringBuilder var4 = new StringBuilder();
            var4.append("unable to add feature mapper for ");
            var4.append(var3);
            Log.e("MergedDataBinderMapper", var4.toString(), var8);
            continue;
         }

         var1 = true;
      }

      return var1;
   }

   public void addMapper(DataBinderMapper var1) {
      Class var2 = var1.getClass();
      if (this.mExistingMappers.add(var2)) {
         this.mMappers.add(var1);
         Iterator var3 = var1.collectDependencies().iterator();

         while (var3.hasNext()) {
            this.addMapper((DataBinderMapper)var3.next());
         }
      }
   }

   protected void addMapper(String var1) {
      List var2 = this.mFeatureBindingMappers;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(".DataBinderMapperImpl");
      var2.add(var3.toString());
   }

   @Override
   public String convertBrIdToString(int var1) {
      Iterator var3 = this.mMappers.iterator();

      while (var3.hasNext()) {
         String var2 = ((DataBinderMapper)var3.next()).convertBrIdToString(var1);
         if (var2 != null) {
            return var2;
         }
      }

      return this.loadFeatures() ? this.convertBrIdToString(var1) : null;
   }

   @Override
   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      Iterator var4 = this.mMappers.iterator();

      while (var4.hasNext()) {
         ViewDataBinding var5 = ((DataBinderMapper)var4.next()).getDataBinder(var1, var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      return this.loadFeatures() ? this.getDataBinder(var1, var2, var3) : null;
   }

   @Override
   public ViewDataBinding getDataBinder(DataBindingComponent var1, View[] var2, int var3) {
      Iterator var5 = this.mMappers.iterator();

      while (var5.hasNext()) {
         ViewDataBinding var4 = ((DataBinderMapper)var5.next()).getDataBinder(var1, var2, var3);
         if (var4 != null) {
            return var4;
         }
      }

      return this.loadFeatures() ? this.getDataBinder(var1, var2, var3) : null;
   }

   @Override
   public int getLayoutId(String var1) {
      Iterator var3 = this.mMappers.iterator();

      while (var3.hasNext()) {
         int var2 = ((DataBinderMapper)var3.next()).getLayoutId(var1);
         if (var2 != 0) {
            return var2;
         }
      }

      return this.loadFeatures() ? this.getLayoutId(var1) : 0;
   }
}
