package com.tpln.player.ali.view.trailers;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class TrailersView extends RelativeLayout {
   public TrailersView.OnTrailerViewClickListener mListener;
   private TextView mTrailerOpenTextView;
   private LinearLayout mTrailerPlayAgainRootView;
   private LinearLayout mTrailerPlayTipsRoot;
   private FrameLayout mTrailerTipsRootView;
   private View view;

   public TrailersView(Context var1) {
   }

   public TrailersView(Context var1, AttributeSet var2) {
   }

   public TrailersView(Context var1, AttributeSet var2, int var3) {
   }

   private void init() {
   }

   private void initListener() {
   }

   private void initView() {
   }

   public void hideAll() {
   }

   public void setOnTrailerViewClickListener(TrailersView.OnTrailerViewClickListener var1) {
   }

   public void trailerPlayTipsIsShow(boolean var1) {
   }

   public interface OnTrailerViewClickListener {
      void onOpenVipClick();

      void onTrailerPlayAgainClick();
   }
}
