package org.jaudiotagger.tag.id3.valuepair;

import org.jaudiotagger.tag.datatype.AbstractIntStringValuePair;

public class InterpolationTypes extends AbstractIntStringValuePair {
   private static InterpolationTypes interpolationTypes;

   private InterpolationTypes() {
      this.idToValue.put(0, "Band");
      this.idToValue.put(1, "Linear");
      this.createMaps();
   }

   public static InterpolationTypes getInstanceOf() {
      if (interpolationTypes == null) {
         interpolationTypes = new InterpolationTypes();
      }

      return interpolationTypes;
   }
}
