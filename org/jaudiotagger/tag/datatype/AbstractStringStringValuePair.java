package org.jaudiotagger.tag.datatype;

import java.util.Collections;

public class AbstractStringStringValuePair extends AbstractValuePair<String, String> {
   protected String lkey = null;

   protected void createMaps() {
      this.iterator = this.idToValue.keySet().iterator();

      while (this.iterator.hasNext()) {
         this.lkey = this.iterator.next();
         this.value = this.idToValue.get(this.lkey);
         this.valueToId.put(this.value, this.lkey);
      }

      this.iterator = this.idToValue.keySet().iterator();

      while (this.iterator.hasNext()) {
         this.valueList.add(this.idToValue.get(this.iterator.next()));
      }

      Collections.sort(this.valueList);
   }

   public String getIdForValue(String var1) {
      return this.valueToId.get(var1);
   }

   public String getValueForId(String var1) {
      return this.idToValue.get(var1);
   }
}
