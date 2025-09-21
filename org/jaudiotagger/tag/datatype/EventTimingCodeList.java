package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.framebody.FrameBodyETCO;

public class EventTimingCodeList extends AbstractDataTypeList<EventTimingCode> {
   public EventTimingCodeList(EventTimingCodeList var1) {
      super(var1);
   }

   public EventTimingCodeList(FrameBodyETCO var1) {
      super("TimedEventList", var1);
   }

   protected EventTimingCode createListElement() {
      return new EventTimingCode("TimedEvent", this.frameBody);
   }
}
