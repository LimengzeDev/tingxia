package com.lihang;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import android.view.View.OnLayoutChangeListener;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

class GlideRoundUtils {
   public static void setCorners(View var0, Drawable var1, float var2, float var3, float var4, float var5, String var6) {
      if (var2 == 0.0F && var3 == 0.0F && var4 == 0.0F && var5 == 0.0F) {
         var0.addOnLayoutChangeListener(
            new OnLayoutChangeListener(var0, var1, var6) {
               final String val$currentTag;
               final Drawable val$resourceId;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
                  this.val$currentTag = var3;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  this.val$view.removeOnLayoutChangeListener(this);
                  ((RequestBuilder)Glide.with(this.val$view)
                        .load(this.val$resourceId)
                        .override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight()))
                     .into(new CustomTarget<Drawable>(this) {
                        final <unrepresentable> this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onLoadCleared(Drawable var1) {
                        }

                        public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                           if (((String)this.this$0.val$view.getTag(R.id.action_container)).equals(this.this$0.val$currentTag)) {
                              if (VERSION.SDK_INT <= 16) {
                                 this.this$0.val$view.setBackgroundDrawable(var1);
                              } else {
                                 this.this$0.val$view.setBackground(var1);
                              }
                           }
                        }
                     });
               }
            }
         );
         if (var0.getMeasuredWidth() != 0 || var0.getMeasuredHeight() != 0) {
            ((RequestBuilder)Glide.with(var0).load(var1).override(var0.getMeasuredWidth(), var0.getMeasuredHeight())).into(new CustomTarget<Drawable>(var0) {
               final View val$view;

               {
                  this.val$view = var1;
               }

               public void onLoadCleared(Drawable var1) {
               }

               public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                  if (VERSION.SDK_INT <= 16) {
                     this.val$view.setBackgroundDrawable(var1);
                  } else {
                     this.val$view.setBackground(var1);
                  }
               }
            });
         }
      } else {
         GlideRoundTransform var7 = new GlideRoundTransform(var0.getContext(), var2, var3, var4, var5);
         var0.addOnLayoutChangeListener(
            new OnLayoutChangeListener(var0, var1, var7, var6) {
               final String val$currentTag;
               final Drawable val$resourceId;
               final GlideRoundTransform val$transform;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
                  this.val$transform = var3;
                  this.val$currentTag = var4;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  this.val$view.removeOnLayoutChangeListener(this);
                  ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view).load(this.val$resourceId).transform(this.val$transform))
                        .override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight()))
                     .into(new CustomTarget<Drawable>(this) {
                        final <unrepresentable> this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onLoadCleared(Drawable var1) {
                        }

                        public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                           if (((String)this.this$0.val$view.getTag(R.id.action_container)).equals(this.this$0.val$currentTag)) {
                              if (VERSION.SDK_INT <= 16) {
                                 this.this$0.val$view.setBackgroundDrawable(var1);
                              } else {
                                 this.this$0.val$view.setBackground(var1);
                              }
                           }
                        }
                     });
               }
            }
         );
         if (var0.getMeasuredWidth() != 0 || var0.getMeasuredHeight() != 0) {
            ((RequestBuilder)((RequestBuilder)Glide.with(var0).load(var1).transform(var7)).override(var0.getMeasuredWidth(), var0.getMeasuredHeight()))
               .into(new CustomTarget<Drawable>(var0, var6) {
                  final String val$currentTag;
                  final View val$view;

                  {
                     this.val$view = var1;
                     this.val$currentTag = var2;
                  }

                  public void onLoadCleared(Drawable var1) {
                  }

                  public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                     if (((String)this.val$view.getTag(R.id.action_container)).equals(this.val$currentTag)) {
                        if (VERSION.SDK_INT <= 16) {
                           this.val$view.setBackgroundDrawable(var1);
                        } else {
                           this.val$view.setBackground(var1);
                        }
                     }
                  }
               });
         }
      }
   }

   public static void setRoundCorner(View var0, Drawable var1, float var2, String var3) {
      if (var2 == 0.0F) {
         var0.addOnLayoutChangeListener(
            new OnLayoutChangeListener(var0, var1, var3) {
               final String val$currentTag;
               final Drawable val$resourceId;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
                  this.val$currentTag = var3;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  this.val$view.removeOnLayoutChangeListener(this);
                  ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view).asDrawable().load(this.val$resourceId).transform(new CenterCrop()))
                        .override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight()))
                     .into(new CustomTarget<Drawable>(this) {
                        final <unrepresentable> this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onLoadCleared(Drawable var1) {
                        }

                        public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                           if (((String)this.this$0.val$view.getTag(R.id.action_container)).equals(this.this$0.val$currentTag)) {
                              if (VERSION.SDK_INT <= 16) {
                                 this.this$0.val$view.setBackgroundDrawable(var1);
                              } else {
                                 this.this$0.val$view.setBackground(var1);
                              }
                           }
                        }
                     });
               }
            }
         );
         if (var0.getMeasuredWidth() != 0 || var0.getMeasuredHeight() != 0) {
            ((RequestBuilder)((RequestBuilder)Glide.with(var0).asDrawable().load(var1).transform(new CenterCrop()))
                  .override(var0.getMeasuredWidth(), var0.getMeasuredHeight()))
               .into(new CustomTarget<Drawable>(var0) {
                  final View val$view;

                  {
                     this.val$view = var1;
                  }

                  public void onLoadCleared(Drawable var1) {
                  }

                  public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                     if (VERSION.SDK_INT <= 16) {
                        this.val$view.setBackgroundDrawable(var1);
                     } else {
                        this.val$view.setBackground(var1);
                     }
                  }
               });
         }
      } else {
         var0.addOnLayoutChangeListener(
            new OnLayoutChangeListener(var0, var1, var2, var3) {
               final float val$cornerDipValue;
               final String val$currentTag;
               final Drawable val$resourceId;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
                  this.val$cornerDipValue = var3;
                  this.val$currentTag = var4;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  this.val$view.removeOnLayoutChangeListener(this);
                  ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view)
                           .load(this.val$resourceId)
                           .transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int)this.val$cornerDipValue)}))
                        .override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight()))
                     .into(new CustomTarget<Drawable>(this) {
                        final <unrepresentable> this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onLoadCleared(Drawable var1) {
                        }

                        public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                           if (((String)this.this$0.val$view.getTag(R.id.action_container)).equals(this.this$0.val$currentTag)) {
                              if (VERSION.SDK_INT <= 16) {
                                 this.this$0.val$view.setBackgroundDrawable(var1);
                              } else {
                                 this.this$0.val$view.setBackground(var1);
                              }
                           }
                        }
                     });
               }
            }
         );
         if (var0.getMeasuredWidth() != 0 || var0.getMeasuredHeight() != 0) {
            ((RequestBuilder)((RequestBuilder)Glide.with(var0).load(var1).transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int)var2)}))
                  .override(var0.getMeasuredWidth(), var0.getMeasuredHeight()))
               .into(new CustomTarget<Drawable>(var0) {
                  final View val$view;

                  {
                     this.val$view = var1;
                  }

                  public void onLoadCleared(Drawable var1) {
                  }

                  public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                     if (VERSION.SDK_INT <= 16) {
                        this.val$view.setBackgroundDrawable(var1);
                     } else {
                        this.val$view.setBackground(var1);
                     }
                  }
               });
         }
      }
   }
}
