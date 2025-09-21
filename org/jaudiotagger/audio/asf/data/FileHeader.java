package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.Date;
import org.jaudiotagger.audio.asf.util.Utils;

public class FileHeader extends Chunk {
   private final BigInteger duration;
   private final Date fileCreationTime;
   private final BigInteger fileSize;
   private final long flags;
   private final long maxPackageSize;
   private final long minPackageSize;
   private final BigInteger packageCount;
   private final BigInteger timeEndPos;
   private final BigInteger timeStartPos;
   private final long uncompressedFrameSize;

   public FileHeader(
      BigInteger var1,
      BigInteger var2,
      BigInteger var3,
      BigInteger var4,
      BigInteger var5,
      BigInteger var6,
      BigInteger var7,
      long var8,
      long var10,
      long var12,
      long var14
   ) {
      super(GUID.GUID_FILE, var1);
      this.fileSize = var2;
      this.packageCount = var4;
      this.duration = var5;
      this.timeStartPos = var6;
      this.timeEndPos = var7;
      this.flags = var8;
      this.minPackageSize = var10;
      this.maxPackageSize = var12;
      this.uncompressedFrameSize = var14;
      this.fileCreationTime = Utils.getDateOf(var3).getTime();
   }

   public BigInteger getDuration() {
      return this.duration;
   }

   public int getDurationInSeconds() {
      return this.duration.divide(new BigInteger("10000000")).intValue();
   }

   public Date getFileCreationTime() {
      return new Date(this.fileCreationTime.getTime());
   }

   public BigInteger getFileSize() {
      return this.fileSize;
   }

   public long getFlags() {
      return this.flags;
   }

   public long getMaxPackageSize() {
      return this.maxPackageSize;
   }

   public long getMinPackageSize() {
      return this.minPackageSize;
   }

   public BigInteger getPackageCount() {
      return this.packageCount;
   }

   public float getPreciseDuration() {
      return (float)(this.getDuration().doubleValue() / 1.0E7);
   }

   public BigInteger getTimeEndPos() {
      return this.timeEndPos;
   }

   public BigInteger getTimeStartPos() {
      return this.timeStartPos;
   }

   public long getUncompressedFrameSize() {
      return this.uncompressedFrameSize;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      var2.append(var1);
      var2.append("  |-> Filesize      = ");
      var2.append(this.getFileSize().toString());
      var2.append(" Bytes");
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Media duration= ");
      var2.append(this.getDuration().divide(new BigInteger("10000")).toString());
      var2.append(" ms");
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |-> Created at    = ");
      var2.append(this.getFileCreationTime());
      var2.append(Utils.LINE_SEPARATOR);
      return var2.toString();
   }
}
