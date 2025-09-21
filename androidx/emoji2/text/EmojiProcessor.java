package androidx.emoji2.text;

import android.os.Build.VERSION;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.core.graphics.PaintCompat;
import java.util.Arrays;

final class EmojiProcessor {
   private static final int ACTION_ADVANCE_BOTH = 1;
   private static final int ACTION_ADVANCE_END = 2;
   private static final int ACTION_FLUSH = 3;
   private final int[] mEmojiAsDefaultStyleExceptions;
   private EmojiCompat.GlyphChecker mGlyphChecker;
   private final MetadataRepo mMetadataRepo;
   private final EmojiCompat.SpanFactory mSpanFactory;
   private final boolean mUseEmojiAsDefaultStyle;

   EmojiProcessor(MetadataRepo var1, EmojiCompat.SpanFactory var2, EmojiCompat.GlyphChecker var3, boolean var4, int[] var5) {
      this.mSpanFactory = var2;
      this.mMetadataRepo = var1;
      this.mGlyphChecker = var3;
      this.mUseEmojiAsDefaultStyle = var4;
      this.mEmojiAsDefaultStyleExceptions = var5;
   }

   private void addEmoji(Spannable var1, EmojiMetadata var2, int var3, int var4) {
      var1.setSpan(this.mSpanFactory.createSpan(var2), var3, var4, 33);
   }

   private static boolean delete(Editable var0, KeyEvent var1, boolean var2) {
      if (hasModifiers(var1)) {
         return false;
      } else {
         int var4 = Selection.getSelectionStart(var0);
         int var3 = Selection.getSelectionEnd(var0);
         if (hasInvalidSelection(var4, var3)) {
            return false;
         } else {
            EmojiSpan[] var9 = (EmojiSpan[])var0.getSpans(var4, var3, EmojiSpan.class);
            if (var9 != null && var9.length > 0) {
               for (EmojiSpan var8 : var9) {
                  int var7 = var0.getSpanStart(var8);
                  int var6 = var0.getSpanEnd(var8);
                  if (var2 && var7 == var4 || !var2 && var6 == var4 || var4 > var7 && var4 < var6) {
                     var0.delete(var7, var6);
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   static boolean handleDeleteSurroundingText(InputConnection var0, Editable var1, int var2, int var3, boolean var4) {
      if (var1 != null && var0 != null && var2 >= 0 && var3 >= 0) {
         int var5 = Selection.getSelectionStart(var1);
         int var6 = Selection.getSelectionEnd(var1);
         if (hasInvalidSelection(var5, var6)) {
            return false;
         }

         if (var4) {
            var2 = EmojiProcessor.CodepointIndexFinder.findIndexBackward(var1, var5, Math.max(var2, 0));
            var5 = EmojiProcessor.CodepointIndexFinder.findIndexForward(var1, var6, Math.max(var3, 0));
            if (var2 == -1) {
               return false;
            }

            var3 = var2;
            var2 = var5;
            if (var5 == -1) {
               return false;
            }
         } else {
            var5 = Math.max(var5 - var2, 0);
            var2 = Math.min(var6 + var3, var1.length());
            var3 = var5;
         }

         EmojiSpan[] var10 = (EmojiSpan[])var1.getSpans(var3, var2, EmojiSpan.class);
         if (var10 != null && var10.length > 0) {
            int var7 = var10.length;
            int var20 = 0;
            var5 = var3;

            for (int var15 = var20; var15 < var7; var15++) {
               EmojiSpan var9 = var10[var15];
               int var8 = var1.getSpanStart(var9);
               var20 = var1.getSpanEnd(var9);
               var5 = Math.min(var8, var5);
               var2 = Math.max(var20, var2);
            }

            var3 = Math.max(var5, 0);
            var2 = Math.min(var2, var1.length());
            var0.beginBatchEdit();
            var1.delete(var3, var2);
            var0.endBatchEdit();
            return true;
         }
      }

      return false;
   }

   static boolean handleOnKeyDown(Editable var0, int var1, KeyEvent var2) {
      boolean var3;
      if (var1 != 67) {
         if (var1 != 112) {
            var3 = false;
         } else {
            var3 = delete(var0, var2, true);
         }
      } else {
         var3 = delete(var0, var2, false);
      }

      if (var3) {
         MetaKeyKeyListener.adjustMetaAfterKeypress(var0);
         return true;
      } else {
         return false;
      }
   }

   private boolean hasGlyph(CharSequence var1, int var2, int var3, EmojiMetadata var4) {
      if (var4.getHasGlyph() == 0) {
         var4.setHasGlyph(this.mGlyphChecker.hasGlyph(var1, var2, var3, var4.getSdkAdded()));
      }

      boolean var5;
      if (var4.getHasGlyph() == 2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private static boolean hasInvalidSelection(int var0, int var1) {
      boolean var2;
      if (var0 != -1 && var1 != -1 && var0 == var1) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean hasModifiers(KeyEvent var0) {
      return KeyEvent.metaStateHasNoModifiers(var0.getMetaState()) ^ true;
   }

   EmojiMetadata getEmojiMetadata(CharSequence var1) {
      EmojiProcessor.ProcessorSm var5 = new EmojiProcessor.ProcessorSm(
         this.mMetadataRepo.getRootNode(), this.mUseEmojiAsDefaultStyle, this.mEmojiAsDefaultStyleExceptions
      );
      int var3 = var1.length();
      int var2 = 0;

      while (var2 < var3) {
         int var4 = Character.codePointAt(var1, var2);
         if (var5.check(var4) != 2) {
            return null;
         }

         var2 += Character.charCount(var4);
      }

      return var5.isInFlushableState() ? var5.getCurrentMetadata() : null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   CharSequence process(CharSequence var1, int var2, int var3, int var4, boolean var5) {
      boolean var11 = var1 instanceof SpannableBuilder;
      if (var11) {
         ((SpannableBuilder)var1).beginBatchEdit();
      }

      Throwable var10000;
      label3680: {
         Object var12;
         label3681: {
            Object var13 = null;
            label3654:
            if (!var11) {
               try {
                  if (var1 instanceof Spannable) {
                     break label3654;
                  }
               } catch (Throwable var614) {
                  var10000 = var614;
                  boolean var10001 = false;
                  break label3680;
               }

               var12 = var13;

               try {
                  if (!(var1 instanceof Spanned)) {
                     break label3681;
                  }
               } catch (Throwable var613) {
                  var10000 = var613;
                  boolean var630 = false;
                  break label3680;
               }

               var12 = var13;

               try {
                  if (((Spanned)var1).nextSpanTransition(var2 - 1, var3 + 1, EmojiSpan.class) <= var3) {
                     var12 = new SpannableString(var1);
                  }
                  break label3681;
               } catch (Throwable var609) {
                  var10000 = var609;
                  boolean var631 = false;
                  break label3680;
               }
            }

            try {
               var12 = (Spannable)var1;
            } catch (Throwable var610) {
               var10000 = var610;
               boolean var632 = false;
               break label3680;
            }
         }

         int var6 = var2;
         int var7 = var3;
         if (var12 != null) {
            EmojiSpan[] var14;
            try {
               var14 = (EmojiSpan[])var12.getSpans(var2, var3, EmojiSpan.class);
            } catch (Throwable var608) {
               var10000 = var608;
               boolean var633 = false;
               break label3680;
            }

            var6 = var2;
            var7 = var3;
            label3643:
            if (var14 != null) {
               var6 = var2;
               var7 = var3;

               int var9;
               try {
                  if (var14.length <= 0) {
                     break label3643;
                  }

                  var9 = var14.length;
               } catch (Throwable var612) {
                  var10000 = var612;
                  boolean var634 = false;
                  break label3680;
               }

               int var8 = 0;

               while (true) {
                  var6 = var2;
                  var7 = var3;
                  if (var8 >= var9) {
                     break;
                  }

                  EmojiSpan var626 = var14[var8];

                  try {
                     var7 = var12.getSpanStart(var626);
                     var6 = var12.getSpanEnd(var626);
                  } catch (Throwable var607) {
                     var10000 = var607;
                     boolean var635 = false;
                     break label3680;
                  }

                  if (var7 != var3) {
                     try {
                        var12.removeSpan(var626);
                     } catch (Throwable var606) {
                        var10000 = var606;
                        boolean var636 = false;
                        break label3680;
                     }
                  }

                  try {
                     var2 = Math.min(var7, var2);
                     var3 = Math.max(var6, var3);
                  } catch (Throwable var605) {
                     var10000 = var605;
                     boolean var637 = false;
                     break label3680;
                  }

                  var8++;
               }
            }
         }

         label3629:
         if (var6 != var7) {
            try {
               if (var6 >= var1.length()) {
                  break label3629;
               }
            } catch (Throwable var611) {
               var10000 = var611;
               boolean var638 = false;
               break label3680;
            }

            int var622 = var4;
            if (var4 != Integer.MAX_VALUE) {
               var622 = var4;
               if (var12 != null) {
                  try {
                     var622 = var4 - ((EmojiSpan[])var12.getSpans(0, var12.length(), EmojiSpan.class)).length;
                  } catch (Throwable var604) {
                     var10000 = var604;
                     boolean var639 = false;
                     break label3680;
                  }
               }
            }

            int var10;
            EmojiProcessor.ProcessorSm var629;
            try {
               var629 = new EmojiProcessor.ProcessorSm(this.mMetadataRepo.getRootNode(), this.mUseEmojiAsDefaultStyle, this.mEmojiAsDefaultStyleExceptions);
               var10 = Character.codePointAt(var1, var6);
            } catch (Throwable var603) {
               var10000 = var603;
               boolean var640 = false;
               break label3680;
            }

            var4 = 0;

            label3600:
            while (true) {
               int var623 = var6;
               var3 = var6;
               var2 = var10;

               while (var3 < var7 && var4 < var622) {
                  try {
                     var6 = var629.check(var2);
                  } catch (Throwable var601) {
                     var10000 = var601;
                     boolean var641 = false;
                     break label3680;
                  }

                  if (var6 != 1) {
                     if (var6 != 2) {
                        if (var6 == 3) {
                           if (!var5) {
                              var10 = var2;
                              var6 = var3;

                              try {
                                 if (this.hasGlyph(var1, var623, var3, var629.getFlushMetadata())) {
                                    continue label3600;
                                 }
                              } catch (Throwable var602) {
                                 var10000 = var602;
                                 boolean var642 = false;
                                 break label3680;
                              }
                           }

                           Object var627 = var12;
                           if (var12 == null) {
                              try {
                                 var627 = new SpannableString(var1);
                              } catch (Throwable var600) {
                                 var10000 = var600;
                                 boolean var643 = false;
                                 break label3680;
                              }
                           }

                           try {
                              this.addEmoji((Spannable)var627, var629.getFlushMetadata(), var623, var3);
                           } catch (Throwable var599) {
                              var10000 = var599;
                              boolean var644 = false;
                              break label3680;
                           }

                           var4++;
                           var12 = var627;
                           var10 = var2;
                           var6 = var3;
                           continue label3600;
                        }
                     } else {
                        try {
                           var6 = var3 + Character.charCount(var2);
                        } catch (Throwable var598) {
                           var10000 = var598;
                           boolean var645 = false;
                           break label3680;
                        }

                        var3 = var6;
                        if (var6 < var7) {
                           try {
                              var2 = Character.codePointAt(var1, var6);
                           } catch (Throwable var597) {
                              var10000 = var597;
                              boolean var646 = false;
                              break label3680;
                           }

                           var3 = var6;
                        }
                     }
                  } else {
                     try {
                        var623 += Character.charCount(Character.codePointAt(var1, var623));
                     } catch (Throwable var596) {
                        var10000 = var596;
                        boolean var647 = false;
                        break label3680;
                     }

                     if (var623 < var7) {
                        try {
                           var2 = Character.codePointAt(var1, var623);
                        } catch (Throwable var595) {
                           var10000 = var595;
                           boolean var648 = false;
                           break label3680;
                        }
                     }

                     var3 = var623;
                  }
               }

               Object var628 = var12;

               label3564: {
                  try {
                     if (!var629.isInFlushableState()) {
                        break label3564;
                     }
                  } catch (Throwable var594) {
                     var10000 = var594;
                     boolean var649 = false;
                     break label3680;
                  }

                  var628 = var12;
                  label3560:
                  if (var4 < var622) {
                     if (!var5) {
                        var628 = var12;

                        try {
                           if (this.hasGlyph(var1, var623, var3, var629.getCurrentMetadata())) {
                              break label3560;
                           }
                        } catch (Throwable var593) {
                           var10000 = var593;
                           boolean var650 = false;
                           break label3680;
                        }
                     }

                     var628 = var12;
                     if (var12 == null) {
                        try {
                           var628 = new SpannableString(var1);
                        } catch (Throwable var592) {
                           var10000 = var592;
                           boolean var651 = false;
                           break label3680;
                        }
                     }

                     try {
                        this.addEmoji((Spannable)var628, var629.getCurrentMetadata(), var623, var3);
                     } catch (Throwable var591) {
                        var10000 = var591;
                        boolean var652 = false;
                        break label3680;
                     }
                  }
               }

               var12 = var628;
               if (var628 == null) {
                  var12 = var1;
               }

               if (var11) {
                  ((SpannableBuilder)var1).endBatchEdit();
               }

               return (CharSequence)var12;
            }
         }

         if (var11) {
            ((SpannableBuilder)var1).endBatchEdit();
         }

         return var1;
      }

      Throwable var624 = var10000;
      if (var11) {
         ((SpannableBuilder)var1).endBatchEdit();
      }

      throw var624;
   }

   private static final class CodepointIndexFinder {
      private static final int INVALID_INDEX = -1;

      static int findIndexBackward(CharSequence var0, int var1, int var2) {
         int var4 = var0.length();
         if (var1 < 0 || var4 < var1) {
            return -1;
         } else if (var2 < 0) {
            return -1;
         } else {
            label43:
            while (true) {
               boolean var5 = false;

               while (var2 != 0) {
                  if (--var1 < 0) {
                     if (var5) {
                        return -1;
                     }

                     return 0;
                  }

                  char var3 = var0.charAt(var1);
                  if (var5) {
                     if (!Character.isHighSurrogate(var3)) {
                        return -1;
                     }

                     var2--;
                     continue label43;
                  }

                  if (!Character.isSurrogate(var3)) {
                     var2--;
                  } else {
                     if (Character.isHighSurrogate(var3)) {
                        return -1;
                     }

                     var5 = true;
                  }
               }

               return var1;
            }
         }
      }

      static int findIndexForward(CharSequence var0, int var1, int var2) {
         int var5 = var0.length();
         if (var1 < 0 || var5 < var1) {
            return -1;
         } else if (var2 < 0) {
            return -1;
         } else {
            label43:
            while (true) {
               boolean var4 = false;

               while (var2 != 0) {
                  if (var1 >= var5) {
                     if (var4) {
                        return -1;
                     }

                     return var5;
                  }

                  char var3 = var0.charAt(var1);
                  if (var4) {
                     if (!Character.isLowSurrogate(var3)) {
                        return -1;
                     }

                     var2--;
                     var1++;
                     continue label43;
                  }

                  if (!Character.isSurrogate(var3)) {
                     var2--;
                     var1++;
                  } else {
                     if (Character.isLowSurrogate(var3)) {
                        return -1;
                     }

                     var1++;
                     var4 = true;
                  }
               }

               return var1;
            }
         }
      }
   }

   public static class DefaultGlyphChecker implements EmojiCompat.GlyphChecker {
      private static final int PAINT_TEXT_SIZE = 10;
      private static final ThreadLocal<StringBuilder> sStringBuilder = new ThreadLocal<>();
      private final TextPaint mTextPaint;

      DefaultGlyphChecker() {
         TextPaint var1 = new TextPaint();
         this.mTextPaint = var1;
         var1.setTextSize(10.0F);
      }

      private static StringBuilder getStringBuilder() {
         ThreadLocal var0 = sStringBuilder;
         if (var0.get() == null) {
            var0.set(new StringBuilder());
         }

         return (StringBuilder)var0.get();
      }

      @Override
      public boolean hasGlyph(CharSequence var1, int var2, int var3, int var4) {
         if (VERSION.SDK_INT < 23 && var4 > VERSION.SDK_INT) {
            return false;
         } else {
            StringBuilder var5 = getStringBuilder();
            var5.setLength(0);

            while (var2 < var3) {
               var5.append(var1.charAt(var2));
               var2++;
            }

            return PaintCompat.hasGlyph(this.mTextPaint, var5.toString());
         }
      }
   }

   static final class ProcessorSm {
      private static final int STATE_DEFAULT = 1;
      private static final int STATE_WALKING = 2;
      private int mCurrentDepth;
      private MetadataRepo.Node mCurrentNode;
      private final int[] mEmojiAsDefaultStyleExceptions;
      private MetadataRepo.Node mFlushNode;
      private int mLastCodepoint;
      private final MetadataRepo.Node mRootNode;
      private int mState = 1;
      private final boolean mUseEmojiAsDefaultStyle;

      ProcessorSm(MetadataRepo.Node var1, boolean var2, int[] var3) {
         this.mRootNode = var1;
         this.mCurrentNode = var1;
         this.mUseEmojiAsDefaultStyle = var2;
         this.mEmojiAsDefaultStyleExceptions = var3;
      }

      private static boolean isEmojiStyle(int var0) {
         boolean var1;
         if (var0 == 65039) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static boolean isTextStyle(int var0) {
         boolean var1;
         if (var0 == 65038) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private int reset() {
         this.mState = 1;
         this.mCurrentNode = this.mRootNode;
         this.mCurrentDepth = 0;
         return 1;
      }

      private boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
         if (this.mCurrentNode.getData().isDefaultEmoji()) {
            return true;
         } else if (isEmojiStyle(this.mLastCodepoint)) {
            return true;
         } else {
            if (this.mUseEmojiAsDefaultStyle) {
               if (this.mEmojiAsDefaultStyleExceptions == null) {
                  return true;
               }

               int var1 = this.mCurrentNode.getData().getCodepointAt(0);
               if (Arrays.binarySearch(this.mEmojiAsDefaultStyleExceptions, var1) < 0) {
                  return true;
               }
            }

            return false;
         }
      }

      int check(int var1) {
         int var2;
         label34: {
            MetadataRepo.Node var4 = this.mCurrentNode.get(var1);
            int var3 = this.mState;
            var2 = 3;
            if (var3 != 2) {
               if (var4 == null) {
                  var2 = this.reset();
                  break label34;
               }

               this.mState = 2;
               this.mCurrentNode = var4;
               this.mCurrentDepth = 1;
            } else if (var4 != null) {
               this.mCurrentNode = var4;
               this.mCurrentDepth++;
            } else {
               if (isTextStyle(var1)) {
                  var2 = this.reset();
                  break label34;
               }

               if (!isEmojiStyle(var1)) {
                  if (this.mCurrentNode.getData() != null) {
                     if (this.mCurrentDepth == 1) {
                        if (this.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                           this.mFlushNode = this.mCurrentNode;
                           this.reset();
                        } else {
                           var2 = this.reset();
                        }
                     } else {
                        this.mFlushNode = this.mCurrentNode;
                        this.reset();
                     }
                  } else {
                     var2 = this.reset();
                  }
                  break label34;
               }
            }

            var2 = 2;
         }

         this.mLastCodepoint = var1;
         return var2;
      }

      EmojiMetadata getCurrentMetadata() {
         return this.mCurrentNode.getData();
      }

      EmojiMetadata getFlushMetadata() {
         return this.mFlushNode.getData();
      }

      boolean isInFlushableState() {
         int var1 = this.mState;
         boolean var3 = true;
         if (var1 == 2 && this.mCurrentNode.getData() != null) {
            if (this.mCurrentDepth > 1) {
               return var3;
            }

            if (this.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
               return var3;
            }
         }

         return false;
      }
   }
}
