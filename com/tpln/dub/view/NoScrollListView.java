package com.tpln.dub.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;

public class NoScrollListView extends ListView {
   private final int FLING_MIN_DISTANCEY;
   private boolean isDown;
   private boolean isRunning;
   private NoScrollListView.onScrollListener listener;
   private int mPosition;
   private float mY;

   public NoScrollListView(Context var1) {
   }

   public NoScrollListView(Context var1, AttributeSet var2) {
   }

   public NoScrollListView(Context var1, AttributeSet var2, int var3) {
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      return false;
   }

   public NoScrollListView.onScrollListener getListener() {
      return null;
   }

   public void setListener(NoScrollListView.onScrollListener var1) {
   }

   public void setRunning(boolean var1) {
   }

   public interface onScrollListener {
      int FLAG_DOWN = 1;
      int FLAG_UP = 0;

      boolean onItemClick(int var1);

      void onScroll(int var1);
   }
}
