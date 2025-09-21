package com.drake.net.log

enum class MessageType {
   @JvmStatic
   REQUEST_BODY("RQB"),
   @JvmStatic
   REQUEST_END("RQD"),
   @JvmStatic
   REQUEST_HEADER("RQH"),
   @JvmStatic
   REQUEST_METHOD("RQM"),
   @JvmStatic
   REQUEST_TIME("RQT"),
   @JvmStatic
   REQUEST_URL("RQU"),
   @JvmStatic
   RESPONSE_BODY("RSB"),
   @JvmStatic
   RESPONSE_END("RSD"),
   @JvmStatic
   RESPONSE_ERROR("REE"),
   @JvmStatic
   RESPONSE_HEADER("RSH"),
   @JvmStatic
   RESPONSE_STATUS("RSS"),
   @JvmStatic
   RESPONSE_TIME("RST"),
   @JvmStatic
   UNKNOWN("UNKNOWN");

   @JvmStatic
   private MessageType[] $VALUES = $values();

   public final var type: String
      internal set

   init {
      this.type = var3;
   }
}
