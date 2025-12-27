package com.tpln.module.errorsub.adapter.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class ViewHolderAnimator {
   public static Animator ofItemViewHeight(ViewHolder var0) {
      return null;
   }

   public static class LayoutParamsAnimatorListener extends AnimatorListenerAdapter {
      private final int _paramsHeight;
      private final int _paramsWidth;
      private final View _view;

      public LayoutParamsAnimatorListener(View var1, int var2, int var3) {
      }

      public void onAnimationEnd(Animator var1) {
      }
   }

   public static class ViewHolderAnimatorListener extends AnimatorListenerAdapter {
      private final ViewHolder _holder;

      public ViewHolderAnimatorListener(ViewHolder var1) {
      }

      public void onAnimationCancel(Animator var1) {
      }

      public void onAnimationEnd(Animator var1) {
      }

      public void onAnimationStart(Animator var1) {
      }
   }
}
