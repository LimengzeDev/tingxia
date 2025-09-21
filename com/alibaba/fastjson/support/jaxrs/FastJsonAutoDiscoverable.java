package com.alibaba.fastjson.support.jaxrs;

import javax.annotation.Priority;
import javax.ws.rs.core.FeatureContext;
import org.glassfish.jersey.internal.spi.AutoDiscoverable;

@Priority(1999)
public class FastJsonAutoDiscoverable implements AutoDiscoverable {
   public static final String FASTJSON_AUTO_DISCOVERABLE = "fastjson.auto.discoverable";
   public static volatile boolean autoDiscover;

   static {
      label16:
      try {
         autoDiscover = Boolean.parseBoolean(System.getProperty("fastjson.auto.discoverable", String.valueOf(autoDiscover)));
      } finally {
         break label16;
      }
   }

   public void configure(FeatureContext var1) {
      if (!var1.getConfiguration().isRegistered(FastJsonFeature.class) && autoDiscover) {
         var1.register(FastJsonFeature.class);
      }
   }
}
