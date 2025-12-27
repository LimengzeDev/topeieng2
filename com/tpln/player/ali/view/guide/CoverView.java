package com.tpln.player.ali.view.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView.ScaleType;
import androidx.annotation.Nullable;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;

public class CoverView extends LinearLayout implements ITheme {
   public CoverView.OnCoverViewClickListener mOnCoverViewClickListener;
   private ImageView mVideoImage;
   private TextView mVideoTitle;

   public CoverView(Context var1) {
   }

   public CoverView(Context var1, @Nullable AttributeSet var2) {
   }

   public CoverView(Context var1, @Nullable AttributeSet var2, int var3) {
   }

   private void init() {
   }

   public void setCoverScaleType(ScaleType var1) {
   }

   public void setCoverUrl(String var1) {
   }

   public void setHideCoverView(boolean var1) {
   }

   public void setOnCoverClickListener(CoverView.OnCoverViewClickListener var1) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public void updateTitle(String var1) {
   }

   public interface OnCoverViewClickListener {
      void onCoverViewClick();
   }
}
