package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.EventTimingCode;
import org.jaudiotagger.tag.datatype.EventTimingCodeList;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTimestampTypes;

public class FrameBodyETCO extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public static final int MILLISECONDS = 2;
   public static final int MPEG_FRAMES = 1;

   public FrameBodyETCO() {
      this.setObjectValue("TimeStampFormat", Integer.valueOf(2));
   }

   public FrameBodyETCO(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyETCO(FrameBodyETCO var1) {
      super(var1);
   }

   private void resolveRelativeTimestamps() {
      Iterator var3 = ((List)this.getObjectValue("TimedEventList")).iterator();
      long var1 = 0L;

      while (var3.hasNext()) {
         EventTimingCode var4 = (EventTimingCode)var3.next();
         if (var4.getTimestamp() != 0L) {
            var1 = var4.getTimestamp();
         }

         var4.setTimestamp(var1);
      }
   }

   private static Set<Integer> toSet(int... var0) {
      HashSet var3 = new HashSet();
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(var0[var1]);
      }

      return var3;
   }

   public void addTimingCode(long var1, int... var3) {
      List var11 = (List)this.getObjectValue("TimedEventList");
      int var4;
      if (!var11.isEmpty() && ((EventTimingCode)var11.get(0)).getTimestamp() <= var1) {
         Iterator var10 = var11.iterator();
         long var7 = 0L;
         int var5 = 0;

         while (true) {
            var4 = var5;
            if (!var10.hasNext()) {
               break;
            }

            EventTimingCode var9 = (EventTimingCode)var10.next();
            if (var9.getTimestamp() != 0L) {
               var7 = var9.getTimestamp();
            }

            if (var1 < var7) {
               var4 = var5;
               break;
            }

            var5++;
         }
      } else {
         var4 = 0;
      }

      int var6 = var3.length;

      for (int var12 = 0; var12 < var6; var12++) {
         var11.add(var4, new EventTimingCode("TimedEvent", this, var3[var12], var1));
         var4++;
      }
   }

   public void clearTimingCodes() {
      ((List)this.getObjectValue("TimedEventList")).clear();
   }

   @Override
   public String getIdentifier() {
      return "ETCO";
   }

   public int getTimestampFormat() {
      return ((Number)this.getObjectValue("TimeStampFormat")).intValue();
   }

   public List<Long> getTimestamps(int... var1) {
      Set var6 = toSet(var1);
      ArrayList var7 = new ArrayList();
      Iterator var9 = ((List)this.getObjectValue("TimedEventList")).iterator();
      long var2 = 0L;

      while (var9.hasNext()) {
         EventTimingCode var8 = (EventTimingCode)var9.next();
         long var4;
         if (var8.getTimestamp() == 0L) {
            var4 = var2;
         } else {
            var4 = var8.getTimestamp();
         }

         var2 = var4;
         if (var6.contains(var8.getType())) {
            var7.add(var4);
            var2 = var4;
         }
      }

      return Collections.unmodifiableList(var7);
   }

   public Map<Long, int[]> getTimingCodes() {
      LinkedHashMap var8 = new LinkedHashMap();
      Iterator var5 = ((List)this.getObjectValue("TimedEventList")).iterator();
      long var2 = 0L;

      while (var5.hasNext()) {
         EventTimingCode var7 = (EventTimingCode)var5.next();
         if (var7.getTimestamp() != 0L) {
            var2 = var7.getTimestamp();
         }

         int[] var4 = (int[])var8.get(var2);
         if (var4 == null) {
            var8.put(var2, new int[]{var7.getType()});
         } else {
            int var1 = var4.length + 1;
            int[] var6 = new int[var1];
            System.arraycopy(var4, 0, var6, 0, var4.length);
            var6[var1 - 1] = var7.getType();
            var8.put(var2, var6);
         }
      }

      return Collections.unmodifiableMap(var8);
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      super.read(var1);
      Iterator var9 = ((List)this.getObjectValue("TimedEventList")).iterator();
      long var2 = 0L;

      while (var9.hasNext()) {
         EventTimingCode var6 = (EventTimingCode)var9.next();
         long var4;
         if (var6.getTimestamp() == 0L) {
            var4 = var2;
         } else {
            var4 = var6.getTimestamp();
         }

         if (var6.getTimestamp() < var2) {
            Logger var7 = logger;
            StringBuilder var8 = new StringBuilder();
            var8.append("Event codes are not in chronological order. ");
            var8.append(var2);
            var8.append(" is followed by ");
            var8.append(var6.getTimestamp());
            var8.append(".");
            var7.warning(var8.toString());
         }

         var2 = var4;
      }
   }

   public boolean removeTimingCode(long var1, int... var3) {
      this.resolveRelativeTimestamps();
      Set var6 = toSet(var3);
      ListIterator var7 = ((List)this.getObjectValue("TimedEventList")).listIterator();
      boolean var4 = false;

      boolean var5;
      do {
         var5 = var4;
         if (!var7.hasNext()) {
            break;
         }

         var8 = (EventTimingCode)var7.next();
         var5 = var4;
         if (var1 == var8.getTimestamp()) {
            var5 = var4;
            if (var6.contains(var8.getType())) {
               var7.remove();
               var5 = true;
            }
         }

         var4 = var5;
      } while (var1 <= var8.getTimestamp());

      return var5;
   }

   public void setTimestampFormat(int var1) {
      if (EventTimingTimestampTypes.getInstanceOf().getValueForId(var1) != null) {
         this.setObjectValue("TimeStampFormat", Integer.valueOf(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Timestamp format must be 1 or 2 (ID3v2.4, 4.5): ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TimeStampFormat", this, 1));
      this.objectList.add(new EventTimingCodeList(this));
   }
}
