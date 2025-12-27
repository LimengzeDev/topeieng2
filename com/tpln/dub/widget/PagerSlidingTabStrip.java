package com.tpln.dub.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.BaseSavedState;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import java.util.Locale;

public class PagerSlidingTabStrip extends HorizontalScrollView {
   private static final int[] ATTRS = new int[]{16842901, 16842904};
   private final int CENTER;
   private final int LEFT;
   private int currentPosition;
   private float currentPositionOffset;
   private final LayoutParams defaultTabLayoutParams;
   public OnPageChangeListener delegatePageListener;
   private int dividerColor;
   private int dividerPadding;
   private final Paint dividerPaint;
   private int dividerWidth;
   private final LayoutParams expandedTabLayoutParams;
   private final int gravity;
   private int indicatorColor;
   private int indicatorConer;
   private int indicatorHeight;
   private int indicatorWidth;
   private int indicatorpadding;
   private int lastScrollX;
   private Locale locale;
   private final PagerSlidingTabStrip.PageListener pageListener;
   private ViewPager pager;
   private TextView point_text;
   private final Paint rectPaint;
   private int scrollOffset;
   private int selectedPosition;
   private int selectedTabTextSize;
   private int selectedtabTextColor;
   private boolean shouldExpand;
   private int tabBackgroundResId;
   private int tabCount;
   private int tabPadding;
   private int tabTextColor;
   private int tabTextSize;
   private Typeface tabTypeface;
   private int tabTypefaceStyle;
   private final LinearLayout tabsContainer;
   private TextView text;
   private boolean textAllCaps;
   private int textBgPadding;
   private boolean textHasBg;
   private int underlineColor;
   private int underlineHeight;

   public PagerSlidingTabStrip(Context var1) {
   }

   public PagerSlidingTabStrip(Context var1, AttributeSet var2) {
   }

   public PagerSlidingTabStrip(Context var1, AttributeSet var2, int var3) {
   }

   private void addCustomerTab(int var1, View var2) {
   }

   private void addIconTab(int var1, int var2) {
   }

   private void addSelfTab(int var1, String var2, int var3) {
   }

   private void addTab(int var1, View var2) {
   }

   private void addTextTab(int var1, String var2) {
   }

   private void scrollToChild(int var1, int var2) {
   }

   private void updateTabStyles() {
   }

   public int getDividerColor() {
      return 0;
   }

   public int getDividerPadding() {
      return 0;
   }

   public int getIndicatorColor() {
      return 0;
   }

   public int getIndicatorHeight() {
      return 0;
   }

   public int getScrollOffset() {
      return 0;
   }

   public int getSelectedTabTextSize() {
      return 0;
   }

   public int getSelectedtabTextColor() {
      return 0;
   }

   public boolean getShouldExpand() {
      return false;
   }

   public int getTabBackground() {
      return 0;
   }

   public int getTabPaddingLeftRight() {
      return 0;
   }

   public int getTextColor() {
      return 0;
   }

   public int getTextSize() {
      return 0;
   }

   public int getUnderlineColor() {
      return 0;
   }

   public int getUnderlineHeight() {
      return 0;
   }

   public boolean isTextAllCaps() {
      return false;
   }

   public void notifyDataSetChanged() {
   }

   public void notifyTitleDataSetChanged() {
   }

   protected void onDraw(Canvas var1) {
   }

   public void onRestoreInstanceState(Parcelable var1) {
   }

   public Parcelable onSaveInstanceState() {
      return null;
   }

   public void setAllCaps(boolean var1) {
   }

   public void setDividerColor(int var1) {
   }

   public void setDividerColorResource(int var1) {
   }

   public void setDividerPadding(int var1) {
   }

   public void setIndicatorColor(int var1) {
   }

   public void setIndicatorColorResource(int var1) {
   }

   public void setIndicatorHeight(int var1) {
   }

   public void setOnPageChangeListener(OnPageChangeListener var1) {
   }

   public void setScrollOffset(int var1) {
   }

   public void setSelectedTabTextSize(int var1) {
   }

   public void setSelectedtabTextColor(int var1) {
   }

   public void setShouldExpand(boolean var1) {
   }

   public void setTabBackground(int var1) {
   }

   public void setTabPaddingLeftRight(int var1) {
   }

   public void setTextColor(int var1) {
   }

   public void setTextColorResource(int var1) {
   }

   public void setTextSize(int var1) {
   }

   public void setTypeface(Typeface var1, int var2) {
   }

   public void setUnderlineColor(int var1) {
   }

   public void setUnderlineColorResource(int var1) {
   }

   public void setUnderlineHeight(int var1) {
   }

   public void setViewPager(ViewPager var1) {
   }

   public interface CustomerProvider {
      View getView(int var1);
   }

   public interface IconTabProvider {
      int getPageIconResId(int var1);
   }

   private class PageListener implements OnPageChangeListener {
      final PagerSlidingTabStrip this$0;

      private PageListener(PagerSlidingTabStrip var1) {
      }

      public void onPageScrollStateChanged(int var1) {
      }

      public void onPageScrolled(int var1, float var2, int var3) {
      }

      public void onPageSelected(int var1) {
      }
   }

   static class SavedState extends BaseSavedState {
      public static final Creator<PagerSlidingTabStrip.SavedState> CREATOR = new Creator<PagerSlidingTabStrip.SavedState>() {
         public PagerSlidingTabStrip.SavedState createFromParcel(Parcel var1) {
            return null;
         }

         public PagerSlidingTabStrip.SavedState[] newArray(int var1) {
            return null;
         }
      };
      int currentPosition;

      private SavedState(Parcel var1) {
      }

      public SavedState(Parcelable var1) {
      }

      public void writeToParcel(Parcel var1, int var2) {
      }
   }

   public interface SelfTabProvider {
      int getNum(int var1);
   }
}
