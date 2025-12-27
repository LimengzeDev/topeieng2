package com.tpln.player.ali.view.tipsview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;

public class ErrorView extends RelativeLayout {
   private FrameLayout flControlView;
   public ImageView mBackImageView;
   public TextView mCodeView;
   public TextView mMsgView;
   public ErrorView.OnRetryClickListener mOnRetryClickListener;
   private OnTipsViewBackClickListener mOnTipsViewBackClickListener;
   public TextView mRetryBtn;
   public View mRetryView;
   private RelativeLayout rlControlView;

   public ErrorView(Context var1) {
   }

   public ErrorView(Context var1, AttributeSet var2) {
   }

   public ErrorView(Context var1, AttributeSet var2, int var3) {
   }

   private void init() {
   }

   public void customErrorViewListener() {
   }

   public void findCustomViews() {
   }

   public int getLayoutId() {
      return 0;
   }

   public void hideBackBtn(boolean var1) {
   }

   public void setOnBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void setOnRetryClickListener(ErrorView.OnRetryClickListener var1) {
   }

   public void updateTips(int var1, String var2, String var3) {
   }

   public void updateTipsWithoutCode(String var1) {
   }

   public interface OnRetryClickListener {
      void onRetryClick();
   }
}
