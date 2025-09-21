package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.SynchronisedTempoCode;
import org.jaudiotagger.tag.datatype.SynchronisedTempoCodeList;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTimestampTypes;

public class FrameBodySYTC extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public static final int MILLISECONDS = 2;
   public static final int MPEG_FRAMES = 1;

   public FrameBodySYTC() {
      this.setObjectValue("TimeStampFormat", Integer.valueOf(2));
   }

   public FrameBodySYTC(int var1, byte[] var2) {
      this.setObjectValue("TimeStampFormat", Integer.valueOf(var1));
      this.setObjectValue("SynchronisedTempoList", var2);
   }

   public FrameBodySYTC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodySYTC(FrameBodySYTC var1) {
      super(var1);
   }

   public void addTempo(long var1, int var3) {
      this.removeTempo(var1);
      List var9 = (List)this.getObjectValue("SynchronisedTempoList");
      boolean var7 = var9.isEmpty();
      byte var6 = 0;
      int var4 = 0;
      int var5 = var6;
      if (!var7) {
         var5 = var6;
         if (((SynchronisedTempoCode)var9.get(0)).getTimestamp() <= var1) {
            Iterator var8 = var9.iterator();

            while (true) {
               var5 = var4;
               if (!var8.hasNext()) {
                  break;
               }

               if (var1 < ((SynchronisedTempoCode)var8.next()).getTimestamp()) {
                  var5 = var4;
                  break;
               }

               var4++;
            }
         }
      }

      var9.add(var5, new SynchronisedTempoCode("SynchronisedTempo", this, var3, var1));
   }

   public void clearTempi() {
      ((List)this.getObjectValue("SynchronisedTempoList")).clear();
   }

   @Override
   public String getIdentifier() {
      return "SYTC";
   }

   public Map<Long, Integer> getTempi() {
      LinkedHashMap var2 = new LinkedHashMap();

      for (SynchronisedTempoCode var1 : (List)this.getObjectValue("SynchronisedTempoList")) {
         var2.put(var1.getTimestamp(), var1.getTempo());
      }

      return Collections.unmodifiableMap(var2);
   }

   public int getTimestampFormat() {
      return ((Number)this.getObjectValue("TimeStampFormat")).intValue();
   }

   public List<Long> getTimestamps() {
      ArrayList var1 = new ArrayList();
      Iterator var2 = ((List)this.getObjectValue("SynchronisedTempoList")).iterator();

      while (var2.hasNext()) {
         var1.add(((SynchronisedTempoCode)var2.next()).getTimestamp());
      }

      return Collections.unmodifiableList(var1);
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      super.read(var1);
      Iterator var4 = ((List)this.getObjectValue("SynchronisedTempoList")).iterator();
      long var2 = 0L;

      while (var4.hasNext()) {
         SynchronisedTempoCode var5 = (SynchronisedTempoCode)var4.next();
         if (var5.getTimestamp() < var2) {
            Logger var6 = logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("Synchronised tempo codes are not in chronological order. ");
            var7.append(var2);
            var7.append(" is followed by ");
            var7.append(var5.getTimestamp());
            var7.append(".");
            var6.warning(var7.toString());
         }

         var2 = var5.getTimestamp();
      }
   }

   public boolean removeTempo(long var1) {
      ListIterator var6 = ((List)this.getObjectValue("SynchronisedTempoList")).listIterator();
      boolean var3 = false;

      boolean var4;
      SynchronisedTempoCode var5;
      do {
         var4 = var3;
         if (!var6.hasNext()) {
            break;
         }

         var5 = (SynchronisedTempoCode)var6.next();
         var4 = var3;
         if (var1 == var5.getTimestamp()) {
            var6.remove();
            var4 = true;
         }

         var3 = var4;
      } while (var1 <= var5.getTimestamp());

      return var4;
   }

   public void setTimestampFormat(int var1) {
      if (EventTimingTimestampTypes.getInstanceOf().getValueForId(var1) != null) {
         this.setObjectValue("TimeStampFormat", Integer.valueOf(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Timestamp format must be 1 or 2 (ID3v2.4, 4.7): ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TimeStampFormat", this, 1));
      this.objectList.add(new SynchronisedTempoCodeList(this));
   }
}
