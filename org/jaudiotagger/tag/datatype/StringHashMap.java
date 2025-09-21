package org.jaudiotagger.tag.datatype;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.reference.Languages;

public class StringHashMap extends StringFixedLength implements HashMapInterface<String, String> {
   boolean hasEmptyValue;
   Map<String, String> keyToValue = null;
   Map<String, String> valueToKey = null;

   public StringHashMap(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2, var3);
      this.hasEmptyValue = false;
      if (var1.equals("Language")) {
         this.valueToKey = Languages.getInstanceOf().getValueToIdMap();
         this.keyToValue = Languages.getInstanceOf().getIdToValueMap();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Hashmap identifier not defined in this class: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public StringHashMap(StringHashMap var1) {
      super(var1);
      this.hasEmptyValue = false;
      this.hasEmptyValue = var1.hasEmptyValue;
      this.keyToValue = var1.keyToValue;
      this.valueToKey = var1.valueToKey;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof StringHashMap)) {
         return false;
      } else {
         StringHashMap var3 = (StringHashMap)var1;
         if (this.hasEmptyValue != var3.hasEmptyValue) {
            return false;
         } else {
            Map var2 = this.keyToValue;
            if (var2 == null) {
               if (var3.keyToValue != null) {
                  return false;
               }
            } else if (!var2.equals(var3.keyToValue)) {
               return false;
            }

            if (this.keyToValue == null) {
               if (var3.keyToValue != null) {
                  return false;
               }
            } else if (!this.valueToKey.equals(var3.valueToKey)) {
               return false;
            }

            return super.equals(var1);
         }
      }
   }

   @Override
   public Map<String, String> getKeyToValue() {
      return this.keyToValue;
   }

   @Override
   protected String getTextEncodingCharSet() {
      return "ISO-8859-1";
   }

   @Override
   public Map<String, String> getValueToKey() {
      return this.valueToKey;
   }

   @Override
   public Iterator<String> iterator() {
      if (this.keyToValue == null) {
         return null;
      } else {
         TreeSet var1 = new TreeSet<>(this.keyToValue.values());
         if (this.hasEmptyValue) {
            var1.add("");
         }

         return var1.iterator();
      }
   }

   @Override
   public void setValue(Object var1) {
      if (var1 instanceof String) {
         if (var1.equals("XXX")) {
            this.value = var1.toString();
         } else {
            this.value = ((String)var1).toLowerCase();
         }
      } else {
         this.value = var1;
      }
   }

   @Override
   public String toString() {
      if (this.value == null) {
         return "";
      } else {
         return this.keyToValue.get(this.value) == null ? "" : this.keyToValue.get(this.value);
      }
   }
}
