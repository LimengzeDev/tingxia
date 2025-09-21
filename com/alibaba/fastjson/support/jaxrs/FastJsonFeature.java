package com.alibaba.fastjson.support.jaxrs;

import java.util.Map;
import javax.ws.rs.RuntimeType;
import javax.ws.rs.core.Configuration;
import javax.ws.rs.core.Feature;
import javax.ws.rs.core.FeatureContext;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;
import org.glassfish.jersey.CommonProperties;
import org.glassfish.jersey.internal.util.PropertiesHelper;

public class FastJsonFeature implements Feature {
   private static final String JSON_FEATURE = "FastJsonFeature";

   public boolean configure(FeatureContext var1) {
      try {
         Configuration var2 = var1.getConfiguration();
         Map var5 = var2.getProperties();
         RuntimeType var3 = var2.getRuntimeType();
         String var4 = JSON_FEATURE;
         if (!var4.equalsIgnoreCase((String)CommonProperties.getValue(var5, var3, "jersey.config.jsonFeature", var4, String.class))) {
            return false;
         }

         var1.property(PropertiesHelper.getPropertyNameForRuntime("jersey.config.jsonFeature", var2.getRuntimeType()), var4);
         if (!var2.isRegistered(FastJsonProvider.class)) {
            var1.register(FastJsonProvider.class, new Class[]{MessageBodyReader.class, MessageBodyWriter.class});
         }
      } catch (NoSuchMethodError var6) {
      }

      return true;
   }
}
