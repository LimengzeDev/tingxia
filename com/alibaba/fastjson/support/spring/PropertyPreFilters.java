package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import java.util.ArrayList;
import java.util.List;

public class PropertyPreFilters {
   private List<PropertyPreFilters.MySimplePropertyPreFilter> filters = new ArrayList<>();

   public PropertyPreFilters.MySimplePropertyPreFilter addFilter() {
      PropertyPreFilters.MySimplePropertyPreFilter var1 = new PropertyPreFilters.MySimplePropertyPreFilter(this);
      this.filters.add(var1);
      return var1;
   }

   public PropertyPreFilters.MySimplePropertyPreFilter addFilter(Class<?> var1, String... var2) {
      PropertyPreFilters.MySimplePropertyPreFilter var3 = new PropertyPreFilters.MySimplePropertyPreFilter(this, var1, var2);
      this.filters.add(var3);
      return var3;
   }

   public PropertyPreFilters.MySimplePropertyPreFilter addFilter(String... var1) {
      PropertyPreFilters.MySimplePropertyPreFilter var2 = new PropertyPreFilters.MySimplePropertyPreFilter(this, var1);
      this.filters.add(var2);
      return var2;
   }

   public List<PropertyPreFilters.MySimplePropertyPreFilter> getFilters() {
      return this.filters;
   }

   public void setFilters(List<PropertyPreFilters.MySimplePropertyPreFilter> var1) {
      this.filters = var1;
   }

   public PropertyPreFilters.MySimplePropertyPreFilter[] toFilters() {
      return this.filters.toArray(new PropertyPreFilters.MySimplePropertyPreFilter[0]);
   }

   public class MySimplePropertyPreFilter extends SimplePropertyPreFilter {
      final PropertyPreFilters this$0;

      public MySimplePropertyPreFilter(PropertyPreFilters var1) {
         super();
         this.this$0 = var1;
      }

      public MySimplePropertyPreFilter(Class<?> var1, String[] var2, String... var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      public MySimplePropertyPreFilter(PropertyPreFilters var1, String... var2) {
         super(var2);
         this.this$0 = var1;
      }

      public PropertyPreFilters.MySimplePropertyPreFilter addExcludes(String... var1) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            this.getExcludes().add(var1[var2]);
         }

         return this;
      }

      public PropertyPreFilters.MySimplePropertyPreFilter addIncludes(String... var1) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            this.getIncludes().add(var1[var2]);
         }

         return this;
      }
   }
}
