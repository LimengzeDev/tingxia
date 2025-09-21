package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

public abstract class StreamChunk extends Chunk {
   static final boolean $assertionsDisabled = false;
   private boolean contentEncrypted;
   private int streamNumber;
   private long streamSpecificDataSize;
   private long timeOffset;
   private final GUID type;
   private long typeSpecificDataSize;

   public StreamChunk(GUID var1, BigInteger var2) {
      super(GUID.GUID_STREAM, var2);
      this.type = var1;
   }

   public int getStreamNumber() {
      return this.streamNumber;
   }

   public long getStreamSpecificDataSize() {
      return this.streamSpecificDataSize;
   }

   public GUID getStreamType() {
      return this.type;
   }

   public long getTimeOffset() {
      return this.timeOffset;
   }

   public long getTypeSpecificDataSize() {
      return this.typeSpecificDataSize;
   }

   public boolean isContentEncrypted() {
      return this.contentEncrypted;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      var2.append(var1);
      var2.append("  |-> Stream number: ");
      var2.append(this.getStreamNumber());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Type specific data size  : ");
      var2.append(this.getTypeSpecificDataSize());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Stream specific data size: ");
      var2.append(this.getStreamSpecificDataSize());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Time Offset              : ");
      var2.append(this.getTimeOffset());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Content Encryption       : ");
      var2.append(this.isContentEncrypted());
      var2.append(Utils.LINE_SEPARATOR);
      return var2.toString();
   }

   public void setContentEncrypted(boolean var1) {
      this.contentEncrypted = var1;
   }

   public void setStreamNumber(int var1) {
      this.streamNumber = var1;
   }

   public void setStreamSpecificDataSize(long var1) {
      this.streamSpecificDataSize = var1;
   }

   public void setTimeOffset(long var1) {
      this.timeOffset = var1;
   }

   public void setTypeSpecificDataSize(long var1) {
      this.typeSpecificDataSize = var1;
   }
}
