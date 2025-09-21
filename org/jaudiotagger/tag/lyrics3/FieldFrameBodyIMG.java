package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.Lyrics3Image;

public class FieldFrameBodyIMG extends AbstractLyrics3v2FieldFrameBody {
   private ArrayList<Lyrics3Image> images;

   public FieldFrameBodyIMG() {
      this.images = new ArrayList<>();
   }

   public FieldFrameBodyIMG(String var1) {
      this.images = new ArrayList<>();
      this.readString(var1);
   }

   public FieldFrameBodyIMG(ByteBuffer var1) throws InvalidTagException {
      this.images = new ArrayList<>();
      this.read(var1);
   }

   public FieldFrameBodyIMG(Lyrics3Image var1) {
      ArrayList var2 = new ArrayList();
      this.images = var2;
      var2.add(var1);
   }

   public FieldFrameBodyIMG(FieldFrameBodyIMG var1) {
      super(var1);
      this.images = new ArrayList<>();

      for (int var2 = 0; var2 < var1.images.size(); var2++) {
         Lyrics3Image var3 = var1.images.get(var2);
         this.images.add(new Lyrics3Image(var3));
      }
   }

   private void readString(String var1) {
      int var3 = var1.indexOf(Lyrics3v2Fields.CRLF);
      this.images = new ArrayList<>();

      int var2;
      for (var2 = 0; var3 >= 0; var3 = var1.indexOf(Lyrics3v2Fields.CRLF, var2)) {
         String var4 = var1.substring(var2, var3);
         Lyrics3Image var5 = new Lyrics3Image("Image", this);
         var5.setFilename(var4);
         this.images.add(var5);
         var2 = Lyrics3v2Fields.CRLF.length() + var3;
      }

      if (var2 < var1.length()) {
         String var7 = var1.substring(var2);
         Lyrics3Image var6 = new Lyrics3Image("Image", this);
         var6.setFilename(var7);
         this.images.add(var6);
      }
   }

   private String writeString() {
      Iterator var2 = this.images.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         Lyrics3Image var4 = (Lyrics3Image)var2.next();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(var4.writeString());
         var3.append(Lyrics3v2Fields.CRLF);
         var1 = var3.toString();
      }

      return var1.length() > 2 ? var1.substring(0, var1.length() - 2) : var1;
   }

   public void addImage(Lyrics3Image var1) {
      this.images.add(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FieldFrameBodyIMG;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FieldFrameBodyIMG var4 = (FieldFrameBodyIMG)var1;
         var2 = var3;
         if (this.images.equals(var4.images)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getIdentifier() {
      return "IMG";
   }

   @Override
   public int getSize() {
      Iterator var2 = this.images.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Lyrics3Image)var2.next()).getSize() + 2;
      }

      return var1 - 2;
   }

   public String getValue() {
      return this.writeString();
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      if (!(var1 instanceof FieldFrameBodyIMG)) {
         return false;
      } else {
         ArrayList var2 = ((FieldFrameBodyIMG)var1).images;
         Iterator var3 = this.images.iterator();

         while (var3.hasNext()) {
            if (!var2.contains(var3.next())) {
               return false;
            }
         }

         return super.isSubsetOf(var1);
      }
   }

   @Override
   public Iterator<Lyrics3Image> iterator() {
      return this.images.iterator();
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      byte[] var3 = new byte[5];
      var1.get(var3, 0, 5);
      int var2 = Integer.parseInt(new String(var3, 0, 5));
      if (var2 == 0 && !TagOptionSingleton.getInstance().isLyrics3KeepEmptyFieldIfRead()) {
         throw new InvalidTagException("Lyircs3v2 Field has size of zero.");
      } else {
         var3 = new byte[var2];
         var1.get(var3);
         this.readString(new String(var3));
      }
   }

   public void setValue(String var1) {
      this.readString(var1);
   }

   @Override
   protected void setupObjectList() {
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getIdentifier());
      var1.append(" : ");
      String var5 = var1.toString();

      for (Object var3 : this.images) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var5);
         var4.append(var3.toString());
         var4.append(" ; ");
         var5 = var4.toString();
      }

      return var5;
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      byte[] var6 = new byte[5];
      int var4 = this.getSize();
      String var7 = Integer.toString(var4);
      byte var3 = 0;

      for (int var2 = 0; var2 < 5 - var7.length(); var2++) {
         var6[var2] = 48;
      }

      int var5 = var7.length();

      for (int var8 = 0; var8 < var7.length(); var8++) {
         var6[var8 + 5 - var5 + 0] = (byte)var7.charAt(var8);
      }

      var7.length();
      var1.write(var6, 0, 5);
      if (var4 > 0) {
         String var10 = this.writeString();
         byte[] var11 = new byte[var10.length()];

         for (int var9 = var3; var9 < var10.length(); var9++) {
            var11[var9] = (byte)var10.charAt(var9);
         }

         var1.write(var11);
      }
   }
}
