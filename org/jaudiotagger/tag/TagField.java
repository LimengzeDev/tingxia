package org.jaudiotagger.tag;

import java.io.UnsupportedEncodingException;

public interface TagField {
   void copyContent(TagField var1);

   String getId();

   byte[] getRawContent() throws UnsupportedEncodingException;

   void isBinary(boolean var1);

   boolean isBinary();

   boolean isCommon();

   boolean isEmpty();

   @Override
   String toString();
}
