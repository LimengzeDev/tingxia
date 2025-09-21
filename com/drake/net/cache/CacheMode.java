package com.drake.net.cache

enum class CacheMode {
   @JvmStatic
   READ,
   @JvmStatic
   READ_THEN_REQUEST,
   @JvmStatic
   REQUEST_THEN_READ,
   @JvmStatic
   WRITE;
   @JvmStatic
   private CacheMode[] $VALUES = $values();

}
