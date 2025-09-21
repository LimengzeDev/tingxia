package com.danikula.videocache.headers;

import java.util.HashMap;
import java.util.Map;

public class EmptyHeadersInjector implements HeaderInjector {
   @Override
   public Map<String, String> addHeaders(String var1) {
      return new HashMap<>();
   }
}
