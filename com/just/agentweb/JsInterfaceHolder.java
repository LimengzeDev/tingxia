package com.just.agentweb;

import java.util.Map;

public interface JsInterfaceHolder {
   JsInterfaceHolder addJavaObject(String var1, Object var2);

   JsInterfaceHolder addJavaObjects(Map<String, Object> var1);

   boolean checkObject(Object var1);
}
