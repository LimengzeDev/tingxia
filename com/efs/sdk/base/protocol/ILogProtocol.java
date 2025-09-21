package com.efs.sdk.base.protocol;

import com.efs.sdk.base.core.config.a;

public interface ILogProtocol {
   String KEY_PREFIX_NUM = "wl_";
   String KEY_PREFIX_STRING = "wk_";
   String KEY_PREFIX_TIMESTAMP = "wd_";
   int LOG_BODY_TYPE_BYTE_ARRAY = 0;
   int LOG_BODY_TYPE_FILE_PATH = 1;
   String LOG_KEY_TYPE = "type";
   byte LOG_PROTOCOL_FILE = 2;
   byte LOG_PROTOCOL_MIXED = 3;
   byte LOG_PROTOCOL_NONE = 0;
   byte LOG_PROTOCOL_RECORD = 1;

   byte[] generate();

   String generateString();

   int getBodyType();

   String getFilePath();

   String getLinkId();

   String getLinkKey();

   byte getLogProtocol();

   String getLogType();

   void insertGlobal(a var1);
}
