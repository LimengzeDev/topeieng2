package com.tpln.player.ali.view.tipsview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;

public class NetChangeView extends RelativeLayout implements ITheme {
   private FrameLayout flControlView;
   private LinearLayout ll_style_one;
   private LinearLayout ll_style_two;
   public ImageView mBackImageView;
   private NetChangeView.OnNetChangeClickListener mOnNetChangeClickListener;
   private OnTipsViewBackClickListener mOnTipsViewBackClickListener;
   public TextView mStopPlayBtn;
   private RelativeLayout rlControlView;

   public NetChangeView(Context var1) {
   }

   public NetChangeView(Context var1, AttributeSet var2) {
   }

   public NetChangeView(Context var1, AttributeSet var2, int var3) {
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

   public void hideBackBtn(boolean var1) {
   }

   public void setOnBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void setOnNetChangeClickListener(NetChangeView.OnNetChangeClickListener var1) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public interface OnNetChangeClickListener {
      void onContinuePlay();

      void onStopPlay();
   }
}
