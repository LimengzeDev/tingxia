package com.luck.picture.lib.adapter.holder;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.AnimUtils;
import com.luck.picture.lib.utils.StyleUtils;
import com.luck.picture.lib.utils.ValueOf;

public class BaseRecyclerMediaHolder extends ViewHolder {
   public View btnCheck;
   public PictureSelectionConfig config;
   private ColorFilter defaultColorFilter;
   public boolean isHandleMask;
   public boolean isSelectNumberStyle;
   public ImageView ivPicture;
   private PictureImageGridAdapter.OnItemClickListener listener;
   public Context mContext;
   private ColorFilter maskWhiteColorFilter;
   private ColorFilter selectColorFilter;
   public TextView tvCheck;

   public BaseRecyclerMediaHolder(View var1) {
      super(var1);
   }

   public BaseRecyclerMediaHolder(View var1, PictureSelectionConfig var2) {
      super(var1);
      this.config = var2;
      Context var9 = var1.getContext();
      this.mContext = var9;
      this.defaultColorFilter = StyleUtils.getColorFilter(var9, R.color.ps_color_20);
      this.selectColorFilter = StyleUtils.getColorFilter(this.mContext, R.color.ps_color_80);
      this.maskWhiteColorFilter = StyleUtils.getColorFilter(this.mContext, R.color.ps_color_half_white);
      SelectMainStyle var20 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      this.isSelectNumberStyle = var20.isSelectNumberStyle();
      this.ivPicture = (ImageView)var1.findViewById(R.id.ivPicture);
      this.tvCheck = (TextView)var1.findViewById(R.id.tvCheck);
      this.btnCheck = var1.findViewById(R.id.btnCheck);
      int var3 = var2.selectionMode;
      int var4 = 0;
      boolean var8 = true;
      if (var3 == 1 && var2.isDirectReturnSingle) {
         this.tvCheck.setVisibility(8);
         this.btnCheck.setVisibility(8);
      } else {
         this.tvCheck.setVisibility(0);
         this.btnCheck.setVisibility(0);
      }

      boolean var7;
      label61: {
         if (!var2.isDirectReturnSingle) {
            var7 = var8;
            if (var2.selectionMode == 1) {
               break label61;
            }

            if (var2.selectionMode == 2) {
               var7 = var8;
               break label61;
            }
         }

         var7 = false;
      }

      this.isHandleMask = var7;
      var3 = var20.getAdapterSelectTextSize();
      if (StyleUtils.checkSizeValidity(var3)) {
         this.tvCheck.setTextSize((float)var3);
      }

      var3 = var20.getAdapterSelectTextColor();
      if (StyleUtils.checkStyleValidity(var3)) {
         this.tvCheck.setTextColor(var3);
      }

      var3 = var20.getSelectBackground();
      if (StyleUtils.checkStyleValidity(var3)) {
         this.tvCheck.setBackgroundResource(var3);
      }

      int[] var10 = var20.getAdapterSelectStyleGravity();
      if (StyleUtils.checkArrayValidity(var10)) {
         if (this.tvCheck.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams)this.tvCheck.getLayoutParams()).removeRule(21);

            for (int var6 : var10) {
               ((LayoutParams)this.tvCheck.getLayoutParams()).addRule(var6);
            }
         }

         if (this.btnCheck.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams)this.btnCheck.getLayoutParams()).removeRule(21);
            int var19 = var10.length;

            for (int var16 = var4; var16 < var19; var16++) {
               var4 = var10[var16];
               ((LayoutParams)this.btnCheck.getLayoutParams()).addRule(var4);
            }
         }

         var3 = var20.getAdapterSelectClickArea();
         if (StyleUtils.checkSizeValidity(var3)) {
            android.view.ViewGroup.LayoutParams var11 = this.btnCheck.getLayoutParams();
            var11.width = var3;
            var11.height = var3;
         }
      }
   }

   private void dispatchHandleMask(LocalMedia var1) {
      int var4;
      label55: {
         label54: {
            if (SelectedManager.getSelectCount() > 0 && !SelectedManager.getSelectedResult().contains(var1)) {
               boolean var3 = this.config.isWithVideoImage;
               var4 = Integer.MAX_VALUE;
               if (var3) {
                  if (this.config.selectionMode == 1
                     ? SelectedManager.getSelectCount() == Integer.MAX_VALUE
                     : SelectedManager.getSelectCount() == this.config.maxSelectNum) {
                     break label54;
                  }
               } else if (PictureMimeType.isHasVideo(SelectedManager.getTopResultMimeType())) {
                  if (this.config.selectionMode != 1) {
                     if (this.config.maxVideoSelectNum > 0) {
                        var4 = this.config.maxVideoSelectNum;
                     } else {
                        var4 = this.config.maxSelectNum;
                     }
                  }

                  if (SelectedManager.getSelectCount() == var4 || PictureMimeType.isHasImage(var1.getMimeType())) {
                     break label54;
                  }
               } else {
                  if (this.config.selectionMode != 1) {
                     var4 = this.config.maxSelectNum;
                  }

                  if (SelectedManager.getSelectCount() == var4 || PictureMimeType.isHasVideo(var1.getMimeType())) {
                     break label54;
                  }
               }
            }

            var4 = 0;
            break label55;
         }

         var4 = 1;
      }

      if (var4) {
         this.ivPicture.setColorFilter(this.maskWhiteColorFilter);
         var1.setMaxSelectEnabledMask(true);
      } else {
         var1.setMaxSelectEnabledMask(false);
      }
   }

   public static BaseRecyclerMediaHolder generate(ViewGroup var0, int var1, int var2, PictureSelectionConfig var3) {
      View var4 = LayoutInflater.from(var0.getContext()).inflate(var2, var0, false);
      if (var1 != 1) {
         if (var1 != 3) {
            return (BaseRecyclerMediaHolder)(var1 != 4 ? new ImageViewHolder(var4, var3) : new AudioViewHolder(var4, var3));
         } else {
            return new VideoViewHolder(var4, var3);
         }
      } else {
         return new CameraViewHolder(var4);
      }
   }

   private boolean isSelected(LocalMedia var1) {
      boolean var2 = SelectedManager.getSelectedResult().contains(var1);
      if (var2) {
         LocalMedia var3 = var1.getCompareLocalMedia();
         if (var3 != null && var3.isEditorImage()) {
            var1.setCutPath(var3.getCutPath());
            var1.setCut(TextUtils.isEmpty(var3.getCutPath()) ^ true);
            var1.setEditorImage(var3.isEditorImage());
         }
      }

      return var2;
   }

   private void notifySelectNumberStyle(LocalMedia var1) {
      this.tvCheck.setText("");

      for (int var2 = 0; var2 < SelectedManager.getSelectCount(); var2++) {
         LocalMedia var3 = SelectedManager.getSelectedResult().get(var2);
         if (TextUtils.equals(var3.getPath(), var1.getPath()) || var3.getId() == var1.getId()) {
            var1.setNum(var3.getNum());
            var3.setPosition(var1.getPosition());
            this.tvCheck.setText(ValueOf.toString(var1.getNum()));
         }
      }
   }

   private void selectedMedia(boolean var1) {
      if (this.tvCheck.isSelected() != var1) {
         this.tvCheck.setSelected(var1);
      }

      if (this.config.isDirectReturnSingle) {
         this.ivPicture.setColorFilter(this.defaultColorFilter);
      } else {
         ImageView var3 = this.ivPicture;
         ColorFilter var2;
         if (var1) {
            var2 = this.selectColorFilter;
         } else {
            var2 = this.defaultColorFilter;
         }

         var3.setColorFilter(var2);
      }
   }

   public void bindData(LocalMedia var1, int var2) {
      var1.position = this.getAbsoluteAdapterPosition();
      this.selectedMedia(this.isSelected(var1));
      if (this.isSelectNumberStyle) {
         this.notifySelectNumberStyle(var1);
      }

      if (this.isHandleMask && this.config.isMaxSelectEnabledMask) {
         this.dispatchHandleMask(var1);
      }

      String var3 = var1.getPath();
      if (var1.isEditorImage()) {
         var3 = var1.getCutPath();
      }

      this.loadCover(var3);
      this.tvCheck.setOnClickListener(new OnClickListener(this) {
         final BaseRecyclerMediaHolder this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.btnCheck.performClick();
         }
      });
      this.btnCheck.setOnClickListener(new OnClickListener(this, var1, var2) {
         final BaseRecyclerMediaHolder this$0;
         final LocalMedia val$media;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$media = var2;
            this.val$position = var3;
         }

         public void onClick(View var1) {
            if (!this.val$media.isMaxSelectEnabledMask() && this.this$0.listener != null) {
               int var2 = this.this$0.listener.onSelected(this.this$0.tvCheck, this.val$position, this.val$media);
               if (var2 == -1) {
                  return;
               }

               if (var2 == 0 && this.this$0.config.isSelectZoomAnim) {
                  AnimUtils.selectZoom(this.this$0.ivPicture);
               }

               BaseRecyclerMediaHolder var3 = this.this$0;
               var3.selectedMedia(var3.isSelected(this.val$media));
            }
         }
      });
      this.itemView.setOnLongClickListener(new OnLongClickListener(this, var2) {
         final BaseRecyclerMediaHolder this$0;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$position = var2;
         }

         public boolean onLongClick(View var1) {
            if (this.this$0.listener != null) {
               this.this$0.listener.onItemLongClick(var1, this.val$position);
            }

            return false;
         }
      });
      this.itemView.setOnClickListener(new OnClickListener(this, var1, var2) {
         final BaseRecyclerMediaHolder this$0;
         final LocalMedia val$media;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$media = var2;
            this.val$position = var3;
         }

         public void onClick(View var1) {
            if (!this.val$media.isMaxSelectEnabledMask() && this.this$0.listener != null) {
               boolean var2;
               label43: {
                  boolean var4 = PictureMimeType.isHasImage(this.val$media.getMimeType());
                  boolean var3 = true;
                  if (var4) {
                     var2 = var3;
                     if (this.this$0.config.isEnablePreviewImage) {
                        break label43;
                     }
                  }

                  var2 = var3;
                  label34:
                  if (!this.this$0.config.isDirectReturnSingle) {
                     if (PictureMimeType.isHasVideo(this.val$media.getMimeType())) {
                        var2 = var3;
                        if (this.this$0.config.isEnablePreviewVideo) {
                           break label34;
                        }

                        var2 = var3;
                        if (this.this$0.config.selectionMode == 1) {
                           break label34;
                        }
                     }

                     if (PictureMimeType.isHasAudio(this.val$media.getMimeType())) {
                        var2 = var3;
                        if (this.this$0.config.isEnablePreviewAudio) {
                           break label34;
                        }

                        if (this.this$0.config.selectionMode == 1) {
                           var2 = var3;
                           break label34;
                        }
                     }

                     var2 = false;
                  }
               }

               if (var2) {
                  this.this$0.listener.onItemClick(this.this$0.tvCheck, this.val$position, this.val$media);
               } else {
                  this.this$0.btnCheck.performClick();
               }
            }
         }
      });
   }

   protected void loadCover(String var1) {
      if (PictureSelectionConfig.imageEngine != null) {
         PictureSelectionConfig.imageEngine.loadGridImage(this.ivPicture.getContext(), var1, this.ivPicture);
      }
   }

   public void setOnItemClickListener(PictureImageGridAdapter.OnItemClickListener var1) {
      this.listener = var1;
   }
}
