package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;

public class FrameBodyTIPL extends AbstractID3v2FrameBody implements ID3v24FrameBody {
   public static final String ARRANGER = "arranger";
   public static final String DJMIXER = "DJ-mix";
   public static final String ENGINEER = "engineer";
   public static final String MIXER = "mix";
   public static final String PRODUCER = "producer";

   public FrameBodyTIPL() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
   }

   public FrameBodyTIPL(byte var1, String var2) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setText(var2);
   }

   public FrameBodyTIPL(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTIPL(FrameBodyIPLS var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setObjectValue("Text", var1.getPairing());
   }

   public void addPair(String var1) {
      StringTokenizer var2 = new StringTokenizer(var1, "\u0000");
      if (var2.countTokens() == 2) {
         this.addPair(var2.nextToken(), var2.nextToken());
      }
   }

   public void addPair(String var1, String var2) {
      ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue().add(var1, var2);
   }

   @Override
   public String getIdentifier() {
      return "TIPL";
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
      Iterator var5 = var3.getValue().getMapping().iterator();

      for (int var1 = 1; var5.hasNext(); var1++) {
         Pair var6 = (Pair)var5.next();
         StringBuilder var4 = new StringBuilder();
         var4.append(var6.getKey());
         var4.append('\u0000');
         var4.append(var6.getValue());
         var2.append(var4.toString());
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

   public void resetPairs() {
      ((PairedTextEncodedStringNullTerminated)this.getObject("Text")).getValue().getMapping().clear();
   }

   public void setText(String var1) {
      PairedTextEncodedStringNullTerminated.ValuePairs var2 = new PairedTextEncodedStringNullTerminated.ValuePairs();
      StringTokenizer var3 = new StringTokenizer(var1, "\u0000");

      while (var3.hasMoreTokens()) {
         var1 = var3.nextToken();
         if (var3.hasMoreTokens()) {
            var2.add(var1, var3.nextToken());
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
