package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class SerializeFilterable {
   protected List<AfterFilter> afterFilters;
   protected List<BeforeFilter> beforeFilters = null;
   protected List<ContextValueFilter> contextValueFilters;
   protected List<LabelFilter> labelFilters;
   protected List<NameFilter> nameFilters;
   protected List<PropertyFilter> propertyFilters;
   protected List<PropertyPreFilter> propertyPreFilters;
   protected List<ValueFilter> valueFilters;
   protected boolean writeDirect;

   public SerializeFilterable() {
      this.afterFilters = null;
      this.propertyFilters = null;
      this.valueFilters = null;
      this.nameFilters = null;
      this.propertyPreFilters = null;
      this.labelFilters = null;
      this.contextValueFilters = null;
      this.writeDirect = true;
   }

   public void addFilter(SerializeFilter var1) {
      if (var1 != null) {
         if (var1 instanceof PropertyPreFilter) {
            this.getPropertyPreFilters().add((PropertyPreFilter)var1);
         }

         if (var1 instanceof NameFilter) {
            this.getNameFilters().add((NameFilter)var1);
         }

         if (var1 instanceof ValueFilter) {
            this.getValueFilters().add((ValueFilter)var1);
         }

         if (var1 instanceof ContextValueFilter) {
            this.getContextValueFilters().add((ContextValueFilter)var1);
         }

         if (var1 instanceof PropertyFilter) {
            this.getPropertyFilters().add((PropertyFilter)var1);
         }

         if (var1 instanceof BeforeFilter) {
            this.getBeforeFilters().add((BeforeFilter)var1);
         }

         if (var1 instanceof AfterFilter) {
            this.getAfterFilters().add((AfterFilter)var1);
         }

         if (var1 instanceof LabelFilter) {
            this.getLabelFilters().add((LabelFilter)var1);
         }
      }
   }

   public boolean apply(JSONSerializer var1, Object var2, String var3, Object var4) {
      if (var1.propertyFilters != null) {
         Iterator var5 = var1.propertyFilters.iterator();

         while (var5.hasNext()) {
            if (!((PropertyFilter)var5.next()).apply(var2, var3, var4)) {
               return false;
            }
         }
      }

      List var6 = this.propertyFilters;
      if (var6 != null) {
         Iterator var7 = var6.iterator();

         while (var7.hasNext()) {
            if (!((PropertyFilter)var7.next()).apply(var2, var3, var4)) {
               return false;
            }
         }
      }

      return true;
   }

   public boolean applyName(JSONSerializer var1, Object var2, String var3) {
      if (var1.propertyPreFilters != null) {
         Iterator var4 = var1.propertyPreFilters.iterator();

         while (var4.hasNext()) {
            if (!((PropertyPreFilter)var4.next()).apply(var1, var2, var3)) {
               return false;
            }
         }
      }

      List var5 = this.propertyPreFilters;
      if (var5 != null) {
         Iterator var6 = var5.iterator();

         while (var6.hasNext()) {
            if (!((PropertyPreFilter)var6.next()).apply(var1, var2, var3)) {
               return false;
            }
         }
      }

      return true;
   }

   public List<AfterFilter> getAfterFilters() {
      if (this.afterFilters == null) {
         this.afterFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.afterFilters;
   }

   public List<BeforeFilter> getBeforeFilters() {
      if (this.beforeFilters == null) {
         this.beforeFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.beforeFilters;
   }

   public List<ContextValueFilter> getContextValueFilters() {
      if (this.contextValueFilters == null) {
         this.contextValueFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.contextValueFilters;
   }

   public List<LabelFilter> getLabelFilters() {
      if (this.labelFilters == null) {
         this.labelFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.labelFilters;
   }

   public List<NameFilter> getNameFilters() {
      if (this.nameFilters == null) {
         this.nameFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.nameFilters;
   }

   public List<PropertyFilter> getPropertyFilters() {
      if (this.propertyFilters == null) {
         this.propertyFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.propertyFilters;
   }

   public List<PropertyPreFilter> getPropertyPreFilters() {
      if (this.propertyPreFilters == null) {
         this.propertyPreFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.propertyPreFilters;
   }

   public List<ValueFilter> getValueFilters() {
      if (this.valueFilters == null) {
         this.valueFilters = new ArrayList<>();
         this.writeDirect = false;
      }

      return this.valueFilters;
   }

   protected String processKey(JSONSerializer var1, Object var2, String var3, Object var4) {
      String var5 = var3;
      if (var1.nameFilters != null) {
         Iterator var6 = var1.nameFilters.iterator();

         while (true) {
            var5 = var3;
            if (!var6.hasNext()) {
               break;
            }

            var3 = ((NameFilter)var6.next()).process(var2, var3, var4);
         }
      }

      List var8 = this.nameFilters;
      String var7 = var5;
      if (var8 != null) {
         Iterator var9 = var8.iterator();

         while (true) {
            var7 = var5;
            if (!var9.hasNext()) {
               break;
            }

            var5 = ((NameFilter)var9.next()).process(var2, var5, var4);
         }
      }

      return var7;
   }

   protected Object processValue(JSONSerializer var1, BeanContext var2, Object var3, String var4, Object var5) {
      return this.processValue(var1, var2, var3, var4, var5, 0);
   }

   protected Object processValue(JSONSerializer var1, BeanContext var2, Object var3, String var4, Object var5, int var6) {
      Object var8;
      var8 = (List)var5;
      label84:
      if (var5 != null) {
         if (SerializerFeature.isEnabled(var1.out.features, var6, SerializerFeature.WriteNonStringValueAsString)
            || var2 != null && (var2.getFeatures() & SerializerFeature.WriteNonStringValueAsString.mask) != 0) {
            boolean var7 = var5 instanceof Number;
            if (var7 || var5 instanceof Boolean) {
               Object var9 = null;
               var8 = var9;
               if (var7) {
                  var8 = var9;
                  if (var2 != null) {
                     var8 = var2.getFormat();
                  }
               }

               if (var8 != null) {
                  var8 = new DecimalFormat((String)var8).format(var5);
               } else {
                  var8 = var5.toString();
               }
               break label84;
            }
         }

         var8 = (List)var5;
         if (var2 != null) {
            var8 = (List)var5;
            if (var2.isJsonDirect()) {
               var8 = (List)JSON.parse((String)var5);
            }
         }
      }

      var5 = var8;
      if (var1.valueFilters != null) {
         Iterator var18 = var1.valueFilters.iterator();

         while (true) {
            var5 = var8;
            if (!var18.hasNext()) {
               break;
            }

            var8 = (List)((ValueFilter)var18.next()).process(var3, var4, var8);
         }
      }

      List var19 = this.valueFilters;
      var8 = var5;
      if (var19 != null) {
         Iterator var20 = var19.iterator();

         while (true) {
            var8 = var5;
            if (!var20.hasNext()) {
               break;
            }

            var5 = ((ValueFilter)var20.next()).process(var3, var4, var5);
         }
      }

      var5 = var8;
      if (var1.contextValueFilters != null) {
         Iterator var10 = var1.contextValueFilters.iterator();

         while (true) {
            var5 = var8;
            if (!var10.hasNext()) {
               break;
            }

            var8 = ((ContextValueFilter)var10.next()).process(var2, var3, var4, var8);
         }
      }

      var8 = this.contextValueFilters;
      Object var11 = var5;
      if (var8 != null) {
         Iterator var17 = var8.iterator();

         while (true) {
            var11 = var5;
            if (!var17.hasNext()) {
               break;
            }

            var5 = ((ContextValueFilter)var17.next()).process(var2, var3, var4, var5);
         }
      }

      return var11;
   }

   protected boolean writeDirect(JSONSerializer var1) {
      boolean var2;
      if (var1.out.writeDirect && this.writeDirect && var1.writeDirect) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
