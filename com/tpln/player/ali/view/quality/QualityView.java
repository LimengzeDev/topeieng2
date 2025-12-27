package com.tpln.player.ali.view.quality;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliyun.player.nativeclass.TrackInfo;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;
import java.util.List;

public class QualityView extends FrameLayout implements ITheme {
   private String currentQuality;
   private boolean isMtsSource;
   private BaseAdapter mAdapter;
   private ListView mListView;
   private QualityView.OnQualityClickListener mOnQualityClickListener;
   private List<TrackInfo> mQualityItems;
   private int themeColorResId;

   public QualityView(@NonNull Context var1) {
   }

   public QualityView(@NonNull Context var1, @Nullable AttributeSet var2) {
   }

   public QualityView(@NonNull Context var1, @Nullable AttributeSet var2, @AttrRes int var3) {
   }

   private void init() {
   }

   private List<TrackInfo> sortQuality(List<TrackInfo> var1) {
      return null;
   }

   public void hide() {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return false;
   }

   public void setIsMtsSource(boolean var1) {
   }

   public void setOnQualityClickListener(QualityView.OnQualityClickListener var1) {
   }

   public void setQuality(List<TrackInfo> var1, String var2) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public void showAtTop(View var1) {
   }

   public interface OnQualityClickListener {
      void onQualityClick(TrackInfo var1);
   }

   private class QualityAdapter extends BaseAdapter {
      final QualityView this$0;

      private QualityAdapter(QualityView var1) {
      }

      public int getCount() {
         return 0;
      }

      public Object getItem(int var1) {
         return null;
      }

      public long getItemId(int var1) {
         return (long)var1;
      }

      public View getView(int var1, View var2, ViewGroup var3) {
         return null;
      }
   }
}
