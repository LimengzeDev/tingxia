package org.slf4j.spi;

import java.util.Map;

public interface MDCAdapter {
   void clear();

   String get(String var1);

   Map<String, String> getCopyOfContextMap();

   void put(String var1, String var2);

   void remove(String var1);

   void setContextMap(Map<String, String> var1);
}
