package com.tpln.player.ali.view.tipsview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;

public class ReplayView extends RelativeLayout {
   private FrameLayout flControlView;
   private ImageView mBackImageView;
   private ReplayView.OnReplayClickListener mOnReplayClickListener;
   private OnTipsViewBackClickListener mOnTipsViewBackClickListener;
   public TextView mReplayBtn;
   private RelativeLayout rlControlView;

   public ReplayView(Context var1) {
   }

   public ReplayView(Context var1, AttributeSet var2) {
   }

   public ReplayView(Context var1, AttributeSet var2, int var3) {
   }

   private void init() {
   }

   public void customLoadingViewListener() {
   }

   public void findCustomViews() {
   }

   public int getLayoutId() {
      return 0;
   }

   public void setOnBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void setOnReplayClickListener(ReplayView.OnReplayClickListener var1) {
   }

   public interface OnReplayClickListener {
      void onReplay();
   }
}
