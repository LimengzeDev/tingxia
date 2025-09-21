package org.jaudiotagger.tag;

public interface TagTextField extends TagField {
   String getContent();

   String getEncoding();

   void setContent(String var1);

   void setEncoding(String var1);
}
