package com.luck.picture.lib;

import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;

public class PictureExternalPreviewActivity extends PictureBaseActivity implements OnClickListener {
   private PictureExternalPreviewActivity.SimpleFragmentAdapter adapter;
   private String downloadPath;
   private ImageButton ibDelete;
   private ImageButton ibLeftBack;
   private final List<LocalMedia> images;
   private String mMimeType;
   private int mScreenHeight;
   private int mScreenWidth;
   private View mTitleBar;
   private int position;
   private TextView tvTitle;
   private PreviewViewPager viewPager;

   private void displayLongPic(Uri var1, SubsamplingScaleImageView var2) {
   }

   private void exitAnimation() {
   }

   private void initViewPageAdapterData() {
   }

   private void onSuccessful(String var1) {
   }

   private void savePictureAlbum() {
   }

   private void savePictureAlbumAndroidQ(Uri var1) {
   }

   private void showDownLoadDialog() {
   }

   public void finish() {
   }

   public int getResourceId() {
      return 0;
   }

   public void initPictureSelectorStyle() {
   }

   protected void initWidgets() {
   }

   public void onBackPressed() {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
   }

   public void onRequestPermissionsResult(int var1, @NonNull String[] var2, @NonNull int[] var3) {
   }

   public String showLoadingImage(String var1) {
      return null;
   }

   public class SimpleFragmentAdapter extends PagerAdapter {
      private static final int MAX_CACHE_SIZE = 20;
      private final SparseArray<View> mCacheView;
      final PictureExternalPreviewActivity this$0;

      public SimpleFragmentAdapter(PictureExternalPreviewActivity var1) {
      }

      private void clear() {
      }

      public void destroyItem(ViewGroup var1, int var2, Object var3) {
      }

      public int getCount() {
         return 0;
      }

      public int getItemPosition(@NonNull Object var1) {
         return -2;
      }

      public Object instantiateItem(ViewGroup var1, int var2) {
         return null;
      }

      public boolean isViewFromObject(View var1, Object var2) {
         return false;
      }

      public void removeCacheView(int var1) {
      }
   }
}
