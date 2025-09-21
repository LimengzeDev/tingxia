package org.jaudiotagger.tag.datatype;

import java.util.Collections;
import java.util.Map.Entry;

public class AbstractIntStringValuePair extends AbstractValuePair<Integer, String> {
   protected Integer key = null;

   protected void createMaps() {
      for (Entry var2 : this.idToValue.entrySet()) {
         this.valueToId.put((String)var2.getValue(), (Integer)var2.getKey());
      }

      this.valueList.addAll(this.idToValue.values());
      Collections.sort(this.valueList);
   }

   public Integer getIdForValue(String var1) {
      return this.valueToId.get(var1);
   }

   public String getValueForId(int var1) {
      return this.idToValue.get(var1);
   }
}
