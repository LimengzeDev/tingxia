package org.jaudiotagger.tag.id3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import org.jaudiotagger.tag.datatype.AbstractDataType;

public abstract class AbstractTagFrameBody extends AbstractTagItem {
   private AbstractTagFrame header;
   protected ArrayList<AbstractDataType> objectList = new ArrayList<>();

   protected AbstractTagFrameBody() {
      this.setupObjectList();
   }

   protected AbstractTagFrameBody(AbstractTagFrameBody var1) {
      for (int var2 = 0; var2 < var1.objectList.size(); var2++) {
         AbstractDataType var3 = (AbstractDataType)ID3Tags.copyObject(var1.objectList.get(var2));
         var3.setBody(this);
         this.objectList.add(var3);
      }
   }

   public void createStructure() {
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof AbstractTagFrameBody;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         AbstractTagFrameBody var4 = (AbstractTagFrameBody)var1;
         var2 = var3;
         if (this.objectList.equals(var4.objectList)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public String getBriefDescription() {
      Iterator var2 = this.objectList.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         AbstractDataType var4 = (AbstractDataType)var2.next();
         if (var4.toString() != null && var4.toString().length() > 0) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append(var4.getIdentifier());
            var3.append("=\"");
            var3.append(var4.toString());
            var3.append("\"; ");
            var1 = var3.toString();
         }
      }

      return var1;
   }

   public AbstractTagFrame getHeader() {
      return this.header;
   }

   public final String getLongDescription() {
      Iterator var2 = this.objectList.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         AbstractDataType var3 = (AbstractDataType)var2.next();
         if (var3.toString() != null && var3.toString().length() > 0) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var1);
            var4.append(var3.getIdentifier());
            var4.append(" = ");
            var4.append(var3.toString());
            var4.append("\n");
            var1 = var4.toString();
         }
      }

      return var1;
   }

   public final AbstractDataType getObject(String var1) {
      for (AbstractDataType var3 : this.objectList) {
         if (var3.getIdentifier().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public final Object getObjectValue(String var1) {
      return this.getObject(var1).getValue();
   }

   @Override
   public int getSize() {
      ListIterator var2 = this.objectList.listIterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((AbstractDataType)var2.next()).getSize();
      }

      return var1;
   }

   public final byte getTextEncoding() {
      AbstractDataType var1 = this.getObject("TextEncoding");
      return var1 != null ? ((Long)var1.getValue()).byteValue() : 0;
   }

   public String getUserFriendlyValue() {
      return this.toString();
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      if (!(var1 instanceof AbstractTagFrameBody)) {
         return false;
      } else {
         ArrayList var3 = ((AbstractTagFrameBody)var1).objectList;

         for (AbstractDataType var4 : this.objectList) {
            if (var4.getValue() != null && !var3.contains(var4)) {
               return false;
            }
         }

         return true;
      }
   }

   public Iterator iterator() {
      return this.objectList.iterator();
   }

   public void setHeader(AbstractTagFrame var1) {
      this.header = var1;
   }

   public final void setObjectValue(String var1, Object var2) {
      for (AbstractDataType var3 : this.objectList) {
         if (var3.getIdentifier().equals(var1)) {
            var3.setValue(var2);
         }
      }
   }

   public final void setTextEncoding(byte var1) {
      this.setObjectValue("TextEncoding", var1);
   }

   protected abstract void setupObjectList();

   @Override
   public String toString() {
      return this.getBriefDescription();
   }
}
