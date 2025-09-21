package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.framebody.FrameBodySYTC;

public class SynchronisedTempoCodeList extends AbstractDataTypeList<SynchronisedTempoCode> {
   public SynchronisedTempoCodeList(SynchronisedTempoCodeList var1) {
      super(var1);
   }

   public SynchronisedTempoCodeList(FrameBodySYTC var1) {
      super("SynchronisedTempoList", var1);
   }

   protected SynchronisedTempoCode createListElement() {
      return new SynchronisedTempoCode("SynchronisedTempo", this.frameBody);
   }
}
