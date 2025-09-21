package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.view.AbstractView;

public class FastJsonJsonView extends AbstractView {
   private static final Pattern CALLBACK_PARAM_PATTERN = Pattern.compile("[0-9A-Za-z_\\.]*");
   public static final String DEFAULT_CONTENT_TYPE = "application/json;charset=UTF-8";
   public static final String DEFAULT_JSONP_CONTENT_TYPE = "application/javascript";
   @Deprecated
   protected Charset charset = Charset.forName("UTF-8");
   @Deprecated
   protected String dateFormat;
   private boolean disableCaching;
   private boolean extractValueFromSingleKeyModel;
   private FastJsonConfig fastJsonConfig;
   @Deprecated
   protected SerializerFeature[] features = new SerializerFeature[0];
   @Deprecated
   protected SerializeFilter[] filters = new SerializeFilter[0];
   private String[] jsonpParameterNames;
   private Set<String> renderedAttributes;
   private boolean updateContentLength;

   public FastJsonJsonView() {
      this.disableCaching = true;
      this.updateContentLength = true;
      this.extractValueFromSingleKeyModel = false;
      this.fastJsonConfig = new FastJsonConfig();
      this.jsonpParameterNames = new String[]{"jsonp", "callback"};
      this.setContentType("application/json;charset=UTF-8");
      this.setExposePathVariables(false);
   }

   private String getJsonpParameterValue(HttpServletRequest var1) {
      String[] var4 = this.jsonpParameterNames;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            String var5 = var1.getParameter(var4[var2]);
            if (IOUtils.isValidJsonpQueryParam(var5)) {
               return var5;
            }

            if (this.logger.isDebugEnabled()) {
               Log var6 = this.logger;
               StringBuilder var7 = new StringBuilder();
               var7.append("Ignoring invalid jsonp parameter value: ");
               var7.append(var5);
               var6.debug(var7.toString());
            }
         }
      }

      return null;
   }

   protected Object filterModel(Map<String, Object> var1) {
      HashMap var3 = new HashMap(var1.size());
      Set var2;
      if (!CollectionUtils.isEmpty(this.renderedAttributes)) {
         var2 = this.renderedAttributes;
      } else {
         var2 = var1.keySet();
      }

      for (Entry var5 : var1.entrySet()) {
         if (!(var5.getValue() instanceof BindingResult) && var2.contains(var5.getKey())) {
            var3.put(var5.getKey(), var5.getValue());
         }
      }

      if (this.extractValueFromSingleKeyModel && var3.size() == 1) {
         Iterator var6 = var3.entrySet().iterator();
         if (var6.hasNext()) {
            return ((Entry)var6.next()).getValue();
         }
      }

      return var3;
   }

   @Deprecated
   public Charset getCharset() {
      return this.fastJsonConfig.getCharset();
   }

   @Deprecated
   public String getDateFormat() {
      return this.fastJsonConfig.getDateFormat();
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   @Deprecated
   public SerializerFeature[] getFeatures() {
      return this.fastJsonConfig.getSerializerFeatures();
   }

   @Deprecated
   public SerializeFilter[] getFilters() {
      return this.fastJsonConfig.getSerializeFilters();
   }

   public boolean isExtractValueFromSingleKeyModel() {
      return this.extractValueFromSingleKeyModel;
   }

   protected void prepareResponse(HttpServletRequest var1, HttpServletResponse var2) {
      this.setResponseContentType(var1, var2);
      var2.setCharacterEncoding(this.fastJsonConfig.getCharset().name());
      if (this.disableCaching) {
         var2.addHeader("Pragma", "no-cache");
         var2.addHeader("Cache-Control", "no-cache, no-store, max-age=0");
         var2.addDateHeader("Expires", 1L);
      }
   }

   protected void renderMergedOutputModel(Map<String, Object> var1, HttpServletRequest var2, HttpServletResponse var3) throws Exception {
      ServletOutputStream var5 = (ServletOutputStream)this.filterModel(var1);
      String var7 = this.getJsonpParameterValue(var2);
      if (var7 != null) {
         JSONPObject var8 = new JSONPObject(var7);
         var8.addParameter(var5);
         var5 = var8;
      }

      ByteArrayOutputStream var9 = new ByteArrayOutputStream();
      int var4 = JSON.writeJSONStringWithFastJsonConfig(
         var9,
         this.fastJsonConfig.getCharset(),
         var5,
         this.fastJsonConfig.getSerializeConfig(),
         this.fastJsonConfig.getSerializeFilters(),
         this.fastJsonConfig.getDateFormat(),
         JSON.DEFAULT_GENERATE_FEATURE,
         this.fastJsonConfig.getSerializerFeatures()
      );
      if (this.updateContentLength) {
         var3.setContentLength(var4);
      }

      var5 = var3.getOutputStream();
      var9.writeTo(var5);
      var9.close();
      var5.flush();
   }

   @Deprecated
   public void setCharset(Charset var1) {
      this.fastJsonConfig.setCharset(var1);
   }

   @Deprecated
   public void setDateFormat(String var1) {
      this.fastJsonConfig.setDateFormat(var1);
   }

   public void setDisableCaching(boolean var1) {
      this.disableCaching = var1;
   }

   public void setExtractValueFromSingleKeyModel(boolean var1) {
      this.extractValueFromSingleKeyModel = var1;
   }

   public void setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
   }

   @Deprecated
   public void setFeatures(SerializerFeature... var1) {
      this.fastJsonConfig.setSerializerFeatures(var1);
   }

   @Deprecated
   public void setFilters(SerializeFilter... var1) {
      this.fastJsonConfig.setSerializeFilters(var1);
   }

   public void setJsonpParameterNames(Set<String> var1) {
      Assert.notEmpty(var1, "jsonpParameterName cannot be empty");
      this.jsonpParameterNames = var1.toArray(new String[var1.size()]);
   }

   public void setRenderedAttributes(Set<String> var1) {
      this.renderedAttributes = var1;
   }

   protected void setResponseContentType(HttpServletRequest var1, HttpServletResponse var2) {
      if (this.getJsonpParameterValue(var1) != null) {
         var2.setContentType("application/javascript");
      } else {
         super.setResponseContentType(var1, var2);
      }
   }

   @Deprecated
   public void setSerializerFeature(SerializerFeature... var1) {
      this.fastJsonConfig.setSerializerFeatures(var1);
   }

   public void setUpdateContentLength(boolean var1) {
      this.updateContentLength = var1;
   }
}
