package org.jaudiotagger.tag.datatype;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.ChannelTypes;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTimestampTypes;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTypes;
import org.jaudiotagger.tag.id3.valuepair.InterpolationTypes;
import org.jaudiotagger.tag.id3.valuepair.ReceivedAsTypes;
import org.jaudiotagger.tag.id3.valuepair.SynchronisedLyricsContentType;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.tag.reference.GenreTypes;
import org.jaudiotagger.tag.reference.PictureTypes;
import org.jaudiotagger.utils.EqualsUtil;

public class NumberHashMap extends NumberFixedLength implements HashMapInterface<Integer, String> {
   private boolean hasEmptyValue;
   private Map<Integer, String> keyToValue = null;
   private Map<String, Integer> valueToKey = null;

   public NumberHashMap(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2, var3);
      this.hasEmptyValue = false;
      if (var1.equals("Genre")) {
         this.valueToKey = GenreTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = GenreTypes.getInstanceOf().getIdToValueMap();
         this.hasEmptyValue = true;
      } else if (var1.equals("TextEncoding")) {
         this.valueToKey = TextEncoding.getInstanceOf().getValueToIdMap();
         this.keyToValue = TextEncoding.getInstanceOf().getIdToValueMap();
      } else if (var1.equals("InterpolationMethod")) {
         this.valueToKey = InterpolationTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = InterpolationTypes.getInstanceOf().getIdToValueMap();
      } else if (var1.equals("PictureType")) {
         this.valueToKey = PictureTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = PictureTypes.getInstanceOf().getIdToValueMap();
         this.hasEmptyValue = true;
      } else if (var1.equals("TypeOfEvent")) {
         this.valueToKey = EventTimingTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = EventTimingTypes.getInstanceOf().getIdToValueMap();
      } else if (var1.equals("TimeStampFormat")) {
         this.valueToKey = EventTimingTimestampTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = EventTimingTimestampTypes.getInstanceOf().getIdToValueMap();
      } else if (var1.equals("TypeOfChannel")) {
         this.valueToKey = ChannelTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = ChannelTypes.getInstanceOf().getIdToValueMap();
      } else if (var1.equals("RecievedAs")) {
         this.valueToKey = ReceivedAsTypes.getInstanceOf().getValueToIdMap();
         this.keyToValue = ReceivedAsTypes.getInstanceOf().getIdToValueMap();
      } else {
         if (!var1.equals("contentType")) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Hashmap identifier not defined in this class: ");
            var4.append(var1);
            throw new IllegalArgumentException(var4.toString());
         }

         this.valueToKey = SynchronisedLyricsContentType.getInstanceOf().getValueToIdMap();
         this.keyToValue = SynchronisedLyricsContentType.getInstanceOf().getIdToValueMap();
      }
   }

   public NumberHashMap(NumberHashMap var1) {
      super(var1);
      this.hasEmptyValue = false;
      this.hasEmptyValue = var1.hasEmptyValue;
      this.keyToValue = var1.keyToValue;
      this.valueToKey = var1.valueToKey;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof NumberHashMap)) {
         return false;
      } else {
         var1 = var1;
         if (!EqualsUtil.areEqual(this.hasEmptyValue, var1.hasEmptyValue)
            || !EqualsUtil.areEqual(this.keyToValue, var1.keyToValue)
            || !EqualsUtil.areEqual(this.valueToKey, var1.valueToKey)
            || !super.equals(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public Map<Integer, String> getKeyToValue() {
      return this.keyToValue;
   }

   @Override
   public Map<String, Integer> getValueToKey() {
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
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      super.readByteArray(var1, var2);
      Integer var3 = ((Long)this.value).intValue();
      if (!this.keyToValue.containsKey(var3)) {
         if (!this.hasEmptyValue) {
            throw new InvalidDataTypeException(ErrorMessage.MP3_REFERENCE_KEY_INVALID.getMsg(this.identifier, var3));
         }

         if (this.identifier.equals("PictureType")) {
            logger.warning(ErrorMessage.MP3_PICTURE_TYPE_INVALID.getMsg(this.value));
         }
      }
   }

   @Override
   public void setValue(Object var1) {
      if (var1 instanceof Byte) {
         this.value = (long)((Byte)var1).byteValue();
      } else if (var1 instanceof Short) {
         this.value = (long)((Short)var1).shortValue();
      } else if (var1 instanceof Integer) {
         this.value = (long)((Integer)var1).intValue();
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
