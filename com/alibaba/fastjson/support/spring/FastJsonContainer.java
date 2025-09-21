package com.alibaba.fastjson.support.spring;

public class FastJsonContainer {
   private PropertyPreFilters filters;
   private Object value;

   FastJsonContainer(Object var1) {
      this.value = var1;
   }

   public PropertyPreFilters getFilters() {
      return this.filters;
   }

   public Object getValue() {
      return this.value;
   }

   public void setFilters(PropertyPreFilters var1) {
      this.filters = var1;
   }

   public void setValue(Object var1) {
      this.value = var1;
   }
}
