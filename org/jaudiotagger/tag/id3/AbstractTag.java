package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;

public abstract class AbstractTag extends AbstractTagItem {
   protected static final String TYPE_TAG = "tag";

   public AbstractTag() {
   }

   public AbstractTag(AbstractTag var1) {
      super(var1);
   }

   public abstract void delete(RandomAccessFile var1) throws IOException;

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof AbstractTag && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public abstract Iterator iterator();

   public abstract boolean seek(ByteBuffer var1);

   public abstract void write(RandomAccessFile var1) throws IOException;
}
