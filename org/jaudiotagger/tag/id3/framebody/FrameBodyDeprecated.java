package org.jaudiotagger.tag.id3.framebody;

public class FrameBodyDeprecated extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   private AbstractID3v2FrameBody originalFrameBody;

   public FrameBodyDeprecated(AbstractID3v2FrameBody var1) {
      this.originalFrameBody = var1;
   }

   public FrameBodyDeprecated(FrameBodyDeprecated var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FrameBodyDeprecated;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FrameBodyDeprecated var4 = (FrameBodyDeprecated)var1;
         var2 = var3;
         if (this.getIdentifier().equals(var4.getIdentifier())) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getBriefDescription() {
      AbstractID3v2FrameBody var1 = this.originalFrameBody;
      return var1 != null ? var1.getBriefDescription() : "";
   }

   @Override
   public String getIdentifier() {
      return this.originalFrameBody.getIdentifier();
   }

   public AbstractID3v2FrameBody getOriginalFrameBody() {
      return this.originalFrameBody;
   }

   @Override
   public int getSize() {
      return this.originalFrameBody.getSize();
   }

   @Override
   protected void setupObjectList() {
   }

   @Override
   public String toString() {
      return this.getIdentifier();
   }
}
