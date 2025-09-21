package com.xieqing.yfoo.advertising.client;

import com.nmmedit.protect.NativeUtil;
import java.util.HashMap;

public class ClientMap extends HashMap<String, String> {
   static {
      NativeUtil.classes2Init0(117);
   }

   public native ClientMap putValue(String var1, String var2);
}
