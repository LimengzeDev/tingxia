package com.efs.sdk.base.http;

import java.io.File;
import java.util.Map;

public interface IHttpUtil {
   HttpResponse get(String var1, Map<String, String> var2);

   HttpResponse post(String var1, Map<String, String> var2, File var3);

   HttpResponse post(String var1, Map<String, String> var2, byte[] var3);

   HttpResponse postAsFile(String var1, Map<String, String> var2, byte[] var3);
}
