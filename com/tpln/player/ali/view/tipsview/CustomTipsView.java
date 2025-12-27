package com.tpln.player.ali.view.tipsview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;

public class CustomTipsView extends RelativeLayout {
   private ImageView mBackImageView;
   private TextView mContinuePlayTextView;
   private TextView mMsgTextView;
   private OnTipsViewBackClickListener mOnTipsViewBackClickListener;
   private CustomTipsView.OnTipsViewClickListener mOnTipsViewClickListener;
   private TextView mStopPlayBtn;

   public CustomTipsView(Context var1) {
   }

   public CustomTipsView(Context var1, AttributeSet var2) {
   }

   public CustomTipsView(Context var1, AttributeSet var2, int var3) {
   }

   private void init() {
   }

   public void setCancelText(String var1) {
   }

   public void setConfirmText(String var1) {
   }

   public void setOnBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void setOnTipsViewClickListener(CustomTipsView.OnTipsViewClickListener var1) {
   }

   public void setTipsText(String var1) {
   }

   public interface OnTipsViewClickListener {
      void onExit();

      void onWait();
   }
}
