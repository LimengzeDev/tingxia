package org.jaudiotagger.tag.id3;

import org.jaudiotagger.utils.EqualsUtil;

public abstract class AbstractTagFrame extends AbstractTagItem {
   protected AbstractTagFrameBody frameBody;

   public AbstractTagFrame() {
   }

   public AbstractTagFrame(AbstractTagFrame var1) {
      AbstractTagFrameBody var2 = (AbstractTagFrameBody)ID3Tags.copyObject(var1.frameBody);
      this.frameBody = var2;
      var2.setHeader(this);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbstractTagFrame)) {
         return false;
      } else {
         var1 = var1;
         if (!EqualsUtil.areEqual(this.getIdentifier(), var1.getIdentifier()) || !EqualsUtil.areEqual(this.frameBody, var1.frameBody) || !super.equals(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   public AbstractTagFrameBody getBody() {
      return this.frameBody;
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      boolean var2 = var1 instanceof AbstractTagFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         AbstractTagFrameBody var5 = this.frameBody;
         if (var5 == null && ((AbstractTagFrame)var1).frameBody == null) {
            return true;
         } else {
            var2 = var3;
            if (var5 != null) {
               AbstractTagFrameBody var4 = ((AbstractTagFrame)var1).frameBody;
               if (var4 == null) {
                  var2 = var3;
               } else {
                  var2 = var3;
                  if (var5.isSubsetOf(var4)) {
                     var2 = var3;
                     if (super.isSubsetOf(var1)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }
      }
   }

   public void setBody(AbstractTagFrameBody var1) {
      this.frameBody = var1;
      var1.setHeader(this);
   }

   @Override
   public String toString() {
      return this.getBody().toString();
   }
}
