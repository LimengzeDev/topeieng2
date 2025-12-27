package com.tpln.dub.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class NoScrollViewPager extends ViewPager {
   private boolean isNoScroll;

   public NoScrollViewPager(Context var1) {
   }

   public NoScrollViewPager(Context var1, AttributeSet var2) {
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      return false;
   }

   @SuppressLint({"ClickableViewAccessibility"})
   public boolean onTouchEvent(MotionEvent var1) {
      return false;
   }

   public void scrollTo(int var1, int var2) {
   }

   public void setIsNoScroll(boolean var1) {
   }
}
