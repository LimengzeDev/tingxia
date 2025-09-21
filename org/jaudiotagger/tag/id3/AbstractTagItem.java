package org.jaudiotagger.tag.id3;

import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.tag.TagException;

public abstract class AbstractTagItem {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   public AbstractTagItem() {
   }

   public AbstractTagItem(AbstractTagItem var1) {
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 ? true : var1 instanceof AbstractTagItem;
   }

   public abstract String getIdentifier();

   public abstract int getSize();

   public boolean isSubsetOf(Object var1) {
      return var1 instanceof AbstractTagItem;
   }

   public abstract void read(ByteBuffer var1) throws TagException;
}
