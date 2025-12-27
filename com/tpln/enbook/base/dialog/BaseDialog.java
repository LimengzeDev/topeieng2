package com.tpln.enbook.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView.BufferType;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.enbook.R;
import com.tpln.enbook.readBook.dialog.DialogInterface;
import com.tpln.enbook.readBook.dialog.DialogInterface.onDialogAccpetClickListener;
import com.tpln.enbook.readBook.dialog.DialogInterface.onDialogCancelClickListener;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;

public class BaseDialog implements DialogInterface, OnCheckedChangeListener {
   protected View containerView;
   private Context context;
   protected Dialog dialog;
   protected int height;
   protected boolean isCancelable = false;
   protected boolean isCanceledOnTouchOutside = false;
   private boolean isPlayMp3;
   private boolean isSetLayout;
   private boolean isShow;
   protected ImageView ivClose;
   protected View logoView;
   private Object obj;
   protected CheckBox rbAccpet;
   protected View topBg;
   protected TextView tvAccpet;
   protected TextView tvAccpetText;
   protected TextView tvCancel;
   private TextView tvClose;
   protected TextView tvContent;
   protected TextView tvTitle;
   protected int width;
   private int xmlLayout = 0;

   public BaseDialog() {
      this.isSetLayout = false;
      this.isPlayMp3 = false;
      this.isShow = false;
      this.isSetLayout = false;
   }

   public BaseDialog(int var1) {
      this.isSetLayout = false;
      this.isPlayMp3 = false;
      this.isShow = false;
      this.xmlLayout = var1;
      this.isSetLayout = true;
   }

   public BaseDialog create(Context var1) {
      this.context = var1;
      View var3 = LayoutInflater.from(var1).inflate(this.setLayoutXml(), null);
      this.tvContent = (TextView)var3.findViewById(R.id.tv_dialog_content);
      this.tvTitle = (TextView)var3.findViewById(R.id.tv_dialog_title);
      this.tvAccpet = (TextView)var3.findViewById(R.id.tv_dialog_accpet);
      this.tvCancel = (TextView)var3.findViewById(R.id.tv_dialog_cancel);
      this.logoView = var3.findViewById(R.id.logoView);
      this.topBg = var3.findViewById(R.id.topBg);
      this.containerView = var3.findViewById(R.id.containerView);
      this.tvCancel.setVisibility(8);
      this.tvAccpet.setVisibility(8);
      this.tvTitle.setVisibility(8);
      this.tvContent.setVisibility(8);
      CheckBox var4 = this.rbAccpet;
      if (var4 != null) {
         var4.setOnCheckedChangeListener(this);
         this.rbAccpet.setChecked(false);
      }

      if (this.height == 0) {
         this.height = -2;
      }

      if (this.width == 0) {
         this.width = var1.getResources().getDimensionPixelOffset(R.dimen.dp_450);
      }

      Dialog var7 = new Dialog(var1, R.style.common_base_dialog);
      this.dialog = var7;
      var7.setCancelable(this.isCancelable);
      this.dialog.setCanceledOnTouchOutside(this.isCanceledOnTouchOutside);
      this.dialog.setContentView(var3, new LayoutParams(this.width, this.height));
      this.dialog.getWindow().setGravity(17);
      Drawable var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var1, "theme_common_icon_common_dialog_top");
      if (var5 != null) {
         this.logoView.setVisibility(8);
         this.topBg.setVisibility(0);
         this.topBg.setBackground(var5);
         TextView var6 = this.tvAccpet;
         int var2 = R.drawable.shape_enbook_sure_bt;
         var6.setBackgroundResource(var2);
         this.tvCancel.setBackgroundResource(var2);
         ThemeExpandKt.setViewThemeDrawableColor(this.tvAccpet, "theme_commom_color_transparent", "theme_commom_color_dialog_cancel_bg", 1.5F);
         ThemeExpandKt.setViewThemeDrawableColor(this.tvCancel, "theme_commom_color_dialog_sure_bg", "theme_commom_color_dialog_sure_bg", 1.5F);
         ThemeExpandKt.setViewThemeColor(this.tvAccpet, "theme_commom_color_dialog_sure_txt");
         ThemeExpandKt.setViewThemeColor(this.tvCancel, "theme_commom_color_dialog_sure_txt");
         ThemeExpandKt.setViewThemeDrawableColor(this.containerView, "theme_common_color_common_dialog_bottom", null, 1.0F);
      } else {
         this.logoView.setVisibility(0);
         this.topBg.setVisibility(8);
         this.tvAccpet.setBackgroundResource(R.drawable.btn_accpet_set);
         this.tvCancel.setBackgroundResource(R.drawable.btn_cancel_set);
         this.tvAccpet.setTextColor(-1);
         this.tvCancel.setTextColor(-1);
      }

      return this;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public BaseDialog dismiss() {
      Exception var10000;
      label36: {
         Dialog var1;
         try {
            this.isShow = false;
            var1 = this.dialog;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label36;
         }

         if (var1 != null) {
            try {
               if (var1.getContext() != null && this.dialog.isShowing()) {
                  this.dialog.dismiss();
               }
            } catch (Exception var3) {
               var10000 = var3;
               boolean var6 = false;
               break label36;
            }
         }

         try {
            if (this.isPlayMp3) {
               this.isPlayMp3 = false;
            }

            return this;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var7 = false;
         }
      }

      Exception var5 = var10000;
      var5.printStackTrace();
      return this;
   }

   public TextView getCancelButton() {
      return this.tvCancel;
   }

   public boolean getCheckBoxStatus() {
      return this.rbAccpet.isChecked();
   }

   public void init() {
   }

   public boolean isNeedReset() {
      boolean var1;
      if (this.dialog == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isShow() {
      return this.isShow;
   }

   public boolean isShowing() {
      Dialog var2 = this.dialog;
      boolean var1;
      if (var2 != null && var2.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @SensorsDataInstrumented
   public void onCheckedChanged(CompoundButton var1, boolean var2) {
      if (var2) {
         this.tvAccpetText.setTextColor(this.context.getResources().getColor(R.color.color_3bccff));
      } else {
         this.tvAccpetText.setTextColor(this.context.getResources().getColor(R.color.color_cfcece));
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public BaseDialog setAccept(String var1, float var2, onDialogAccpetClickListener var3) {
      TextView var4 = this.tvAccpet;
      if (var4 != null) {
         var4.setVisibility(0);
         this.tvAccpet.setTextSize(0, var2);
         this.tvAccpet.setText(var1);
         this.tvAccpet.setOnClickListener(new OnClickListener(this, var3, var1) {
            final BaseDialog this$0;
            final String val$accpet;
            final onDialogAccpetClickListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
               this.val$accpet = var3;
            }

            @SensorsDataInstrumented
            public void onClick(View var1) {
               onDialogAccpetClickListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.accept(this.val$accpet, this.this$0);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         });
      }

      return this;
   }

   public BaseDialog setAccept(String var1, onDialogAccpetClickListener var2) {
      TextView var3 = this.tvAccpet;
      if (var3 != null) {
         var3.setVisibility(0);
         this.tvAccpet.setText(var1);
         this.tvAccpet.setOnClickListener(new OnClickListener(this, var2, var1) {
            final BaseDialog this$0;
            final String val$accept;
            final onDialogAccpetClickListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
               this.val$accept = var3;
            }

            @SensorsDataInstrumented
            public void onClick(View var1) {
               onDialogAccpetClickListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.accept(this.val$accept, this.this$0);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         });
      }

      return this;
   }

   public BaseDialog setCancel(String var1, float var2, onDialogCancelClickListener var3) {
      TextView var4 = this.tvCancel;
      if (var4 != null) {
         var4.setVisibility(0);
         this.tvCancel.setTextSize(0, var2);
         this.tvCancel.setText(var1);
         this.tvCancel.setOnClickListener(new OnClickListener(this, var3, var1) {
            final BaseDialog this$0;
            final String val$cancel;
            final onDialogCancelClickListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
               this.val$cancel = var3;
            }

            @SensorsDataInstrumented
            public void onClick(View var1) {
               onDialogCancelClickListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.cancel(this.val$cancel, this.this$0);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         });
      }

      TextView var5 = this.tvAccpet;
      if (var5 != null && this.isSetLayout && var5.getVisibility() == 8 && this.tvCancel != null) {
         LayoutParams var6 = new LayoutParams(
            (int)this.context.getResources().getDimension(R.dimen.dp_150), (int)this.context.getResources().getDimension(R.dimen.dp_40)
         );
         this.tvCancel.setLayoutParams(var6);
         this.tvCancel.setBackgroundResource(R.drawable.icon_button_blue_long);
      }

      return this;
   }

   public BaseDialog setCancel(String var1, onDialogCancelClickListener var2) {
      TextView var3 = this.tvCancel;
      if (var3 != null) {
         var3.setVisibility(0);
         this.tvCancel.setText(var1);
         this.tvCancel.setOnClickListener(new OnClickListener(this, var2, var1) {
            final BaseDialog this$0;
            final String val$cancel;
            final onDialogCancelClickListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
               this.val$cancel = var3;
            }

            @SensorsDataInstrumented
            public void onClick(View var1) {
               onDialogCancelClickListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.cancel(this.val$cancel, this.this$0);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         });
      }

      TextView var4 = this.tvAccpet;
      if (var4 != null && this.isSetLayout && var4.getVisibility() == 8 && this.tvCancel != null) {
         LayoutParams var5 = new LayoutParams(
            (int)this.context.getResources().getDimension(R.dimen.dp_150), (int)this.context.getResources().getDimension(R.dimen.dp_40)
         );
         this.tvCancel.setLayoutParams(var5);
         this.tvCancel.setBackgroundResource(R.drawable.icon_button_blue_long);
      }

      return this;
   }

   public BaseDialog setCloseShow(boolean var1) {
      ImageView var3 = this.ivClose;
      if (var3 != null) {
         byte var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var3.setVisibility(var2);
         if (var1) {
            this.ivClose.setOnClickListener(new OnClickListener(this) {
               final BaseDialog this$0;

               {
                  this.this$0 = var1;
               }

               @SensorsDataInstrumented
               public void onClick(View var1) {
                  this.this$0.dismiss();
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         }
      }

      return this;
   }

   public BaseDialog setCloseShow(boolean var1, String var2, onDialogCancelClickListener var3) {
      ImageView var5 = this.ivClose;
      if (var5 != null) {
         byte var4 = 8;
         var5.setVisibility(8);
         TextView var6 = this.tvClose;
         if (var6 != null) {
            if (var1) {
               var4 = 0;
            }

            var6.setVisibility(var4);
            this.tvClose.setText(var2);
            this.tvClose.setOnClickListener(new OnClickListener(this, var3, var2) {
               final BaseDialog this$0;
               final onDialogCancelClickListener val$listener;
               final String val$text;

               {
                  this.this$0 = var1;
                  this.val$listener = var2;
                  this.val$text = var3;
               }

               @SensorsDataInstrumented
               public void onClick(View var1) {
                  onDialogCancelClickListener var2 = this.val$listener;
                  if (var2 != null) {
                     var2.cancel(this.val$text, this.this$0);
                  }

                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         }

         if (var1) {
            this.ivClose.setOnClickListener(new OnClickListener(this, var3, var2) {
               final BaseDialog this$0;
               final onDialogCancelClickListener val$listener;
               final String val$text;

               {
                  this.this$0 = var1;
                  this.val$listener = var2;
                  this.val$text = var3;
               }

               @SensorsDataInstrumented
               public void onClick(View var1) {
                  onDialogCancelClickListener var2 = this.val$listener;
                  if (var2 != null) {
                     var2.cancel(this.val$text, this.this$0);
                  }

                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         }
      }

      return this;
   }

   public BaseDialog setContent(SpannableStringBuilder var1) {
      TextView var2 = this.tvContent;
      if (var2 != null) {
         var2.setMovementMethod(LinkMovementMethod.getInstance());
         this.tvContent.setHighlightColor(0);
         this.tvContent.setText(var1, BufferType.SPANNABLE);
         this.tvContent.setVisibility(0);
      }

      return this;
   }

   public BaseDialog setContent(String var1) {
      TextView var2 = this.tvContent;
      if (var2 != null) {
         var2.setText(var1);
         this.tvContent.setVisibility(0);
      }

      return this;
   }

   public BaseDialog setContent(String var1, float var2, int var3) {
      TextView var4 = this.tvContent;
      if (var4 != null) {
         var4.setText(var1);
         this.tvContent.setGravity(var3);
         if (var2 > 0.0F) {
            this.tvContent.setTextSize(0, var2);
         }

         this.tvContent.setVisibility(0);
      }

      return this;
   }

   public BaseDialog setHw(int var1, int var2) {
      this.height = var1;
      this.width = var2;
      return this;
   }

   public BaseDialog setIsCancelable(boolean var1) {
      this.isCancelable = var1;
      Dialog var2 = this.dialog;
      if (var2 != null) {
         var2.setCancelable(var1);
      }

      return this;
   }

   public BaseDialog setIsCanceledOnTouchOutside(boolean var1) {
      this.isCanceledOnTouchOutside = var1;
      Dialog var2 = this.dialog;
      if (var2 != null) {
         var2.setCanceledOnTouchOutside(var1);
      }

      return this;
   }

   public int setLayoutXml() {
      if (!this.isSetLayout) {
         return R.layout.enbook_common_base_dialog;
      } else {
         int var2 = this.xmlLayout;
         int var1 = var2;
         if (var2 == 0) {
            var1 = R.layout.enbook_common_base_dialog;
         }

         return var1;
      }
   }

   public BaseDialog setObj(Object var1) {
      this.obj = var1;
      return this;
   }

   public BaseDialog setTitle(String var1) {
      TextView var2 = this.tvTitle;
      if (var2 != null) {
         var2.setText(var1);
         this.tvTitle.setVisibility(0);
      }

      return this;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public BaseDialog show() {
      Exception var10000;
      label27: {
         Dialog var1;
         try {
            this.isShow = true;
            var1 = this.dialog;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var10001 = false;
            break label27;
         }

         if (var1 == null) {
            return this;
         }

         try {
            if (var1.getContext() != null) {
               this.dialog.show();
            }

            return this;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var5 = false;
         }
      }

      Exception var4 = var10000;
      var4.printStackTrace();
      return this;
   }

   public BaseDialog showTitle(boolean var1) {
      TextView var3 = this.tvTitle;
      if (var3 != null) {
         byte var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var3.setVisibility(var2);
      }

      return this;
   }
}
