package com.drake.net.request

import okhttp3.MediaType

object MediaConst private constructor() {
   @JvmStatic
   public MediaConst INSTANCE = new MediaConst();

   public final val FORM: MediaType = MediaType.Companion.get("multipart/form-data")
   public final val GIF: MediaType = MediaType.Companion.get("image/gif")
   public final val HTML: MediaType = MediaType.Companion.get("text/html")
   public final val IMG: MediaType = MediaType.Companion.get("image/*")
   public final val JPEG: MediaType = MediaType.Companion.get("image/jpeg")
   public final val JSON: MediaType = MediaType.Companion.get("application/json; charset=utf-8")
   public final val MP4: MediaType = MediaType.Companion.get("video/mpeg")
   public final val OCTET_STREAM: MediaType = MediaType.Companion.get("application/octet-stream")
   public final val PNG: MediaType = MediaType.Companion.get("image/png")
   public final val TXT: MediaType = MediaType.Companion.get("text/plain")
   public final val URLENCODED: MediaType = MediaType.Companion.get("application/x-www-form-urlencoded")
   public final val XML: MediaType = MediaType.Companion.get("application/xml")

}
