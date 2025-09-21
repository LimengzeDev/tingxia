package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;

public class FrameBodyIPLS extends AbstractID3v2FrameBody implements ID3v23FrameBody {
   public FrameBodyIPLS() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
   }

   public FrameBodyIPLS(byte var1, String var2) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setText(var2);
   }

   public FrameBodyIPLS(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyIPLS(FrameBodyIPLS var1) {
      super(var1);
   }

   public FrameBodyIPLS(FrameBodyTIPL var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setText(var1.getText());
   }

   public void addPair(String var1) {
      PairedTextEncodedStringNullTerminated.ValuePairs var2 = ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue();
      StringTokenizer var3 = new StringTokenizer(var1, "\u0000");
      if (var3.hasMoreTokens()) {
         var2.add(var3.nextToken(), var3.nextToken());
      }
   }

   @Override
   public String getIdentifier() {
      return "IPLS";
   }

   public String getKeyAtIndex(int var1) {
      return ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue().getMapping().get(var1).getKey();
   }

   public int getNumberOfPairs() {
      return ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue().getNumberOfPairs();
   }

   public PairedTextEncodedStringNullTerminated.ValuePairs getPairing() {
      return (PairedTextEncodedStringNullTerminated.ValuePairs)this.getObject("Text").getValue();
   }

   public String getText() {
      PairedTextEncodedStringNullTerminated var3 = (PairedTextEncodedStringNullTerminated)this.getObject("Text");
      StringBuilder var2 = new StringBuilder();
      Iterator var4 = var3.getValue().getMapping().iterator();

      for (int var1 = 1; var4.hasNext(); var1++) {
         Pair var5 = (Pair)var4.next();
         StringBuilder var6 = new StringBuilder();
         var6.append(var5.getKey());
         var6.append('\u0000');
         var6.append(var5.getValue());
         var2.append(var6.toString());
         if (var1 != this.getNumberOfPairs()) {
            var2.append('\u0000');
         }
      }

      return var2.toString();
   }

   @Override
   public String getUserFriendlyValue() {
      return this.getText();
   }

   public String getValueAtIndex(int var1) {
      return ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue().getMapping().get(var1).getValue();
   }

   public void setText(String var1) {
      PairedTextEncodedStringNullTerminated.ValuePairs var2 = new PairedTextEncodedStringNullTerminated.ValuePairs();
      StringTokenizer var4 = new StringTokenizer(var1, "\u0000");

      while (var4.hasMoreTokens()) {
         String var3 = var4.nextToken();
         if (var4.hasMoreTokens()) {
            var2.add(var3, var4.nextToken());
         }
      }

      this.setObjectValue("Text", var2);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new PairedTextEncodedStringNullTerminated("Text", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((PairedTextEncodedStringNullTerminated)this.getObject("Text")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
