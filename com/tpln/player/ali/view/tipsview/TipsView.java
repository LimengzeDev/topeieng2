package com.tpln.player.ali.view.tipsview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;

public class TipsView extends RelativeLayout {
   private static final String TAG = TipsView.class.getSimpleName();
   private boolean isErrorViewBackBtnHide;
   private boolean isNetChangeViewBackBtnHide;
   public LoadingView mBufferLoadingView;
   private CustomTipsView mCustomTipsView;
   private int mErrorCode;
   private ErrorView mErrorView;
   private NetChangeView mNetChangeView;
   public LoadingView mNetLoadingView;
   public TipsView.OnTipClickListener mOnTipClickListener;
   private OnTipsViewBackClickListener mOnTipsViewBackClickListener;
   private CustomTipsView.OnTipsViewClickListener mOnTipsViewClickListener;
   private ReplayView mReplayView;
   private NetChangeView.OnNetChangeClickListener onNetChangeClickListener;
   private ReplayView.OnReplayClickListener onReplayClickListener;
   private ErrorView.OnRetryClickListener onRetryClickListener;
   private OnTipsViewBackClickListener onTipsViewBackClickListener;

   public TipsView(Context var1) {
   }

   public TipsView(Context var1, AttributeSet var2) {
   }

   public TipsView(Context var1, AttributeSet var2, int var3) {
   }

   public ErrorView addCustomErrorView() {
      return null;
   }

   public LoadingView addCustomLoadingView() {
      return null;
   }

   public NetChangeView addCustomNetChangeView() {
      return null;
   }

   public ReplayView addCustomReplayView() {
      return null;
   }

   public void addSubView(View var1) {
   }

   public void hideAll() {
   }

   public void hideBackBtn(boolean var1) {
   }

   public void hideBufferLoadingTipView() {
   }

   public void hideCustomTipView() {
   }

   public void hideErrorTipView() {
   }

   public void hideNetChangeTipView() {
   }

   public void hideNetErrorTipView() {
   }

   public void hideNetLoadingTipView() {
   }

   public void hideReplayTipView() {
   }

   public boolean isErrorShow() {
      return false;
   }

   public void setErrorView(ErrorView var1) {
   }

   public void setOnTipClickListener(TipsView.OnTipClickListener var1) {
   }

   public void setOnTipsViewBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void showBufferLoadingTipView() {
   }

   public void showCustomTipView(String var1, String var2, String var3) {
   }

   public void showErrorTipView(int var1, String var2, String var3) {
   }

   public void showErrorTipViewWithoutCode(String var1) {
   }

   public void showNetChangeTipView() {
   }

   public void showNetLoadingTipView() {
   }

   public void showReplayTipView() {
   }

   public void updateLoadingPercent(int var1) {
   }

   public interface OnTipClickListener {
      void onContinuePlay();

      void onExit();

      void onRefreshSts();

      void onReplay();

      void onRetryPlay(int var1);

      void onStopPlay();

      void onWait();
   }
}
