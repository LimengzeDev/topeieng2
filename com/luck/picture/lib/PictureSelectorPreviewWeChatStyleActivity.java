package com.luck.picture.lib;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter;
import com.luck.picture.lib.entity.LocalMedia;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {
   private static final int ALPHA_DURATION = 300;
   private static final int GALLERY_MAX_COUNT = 5;
   private View bottomLine;
   private PictureWeChatPreviewGalleryAdapter mGalleryAdapter;
   private RecyclerView mRvGallery;
   private TextView mTvSelected;

   private void goneParent() {
   }

   private boolean isEqualsDirectory(String var1, String var2) {
      return false;
   }

   private void onChangeMediaStatus(LocalMedia var1) {
   }

   @Override
   public int getResourceId() {
      return 0;
   }

   @Override
   protected void initCompleteText(int var1) {
   }

   @Override
   public void initPictureSelectorStyle() {
   }

   @Override
   protected void initWidgets() {
   }

   @SensorsDataInstrumented
   @Override
   public void onClick(View var1) {
   }

   @Override
   protected void onPageSelectedChange(LocalMedia var1) {
   }

   @Override
   protected void onSelectNumChange(boolean var1) {
   }

   @Override
   protected void onSelectedChange(boolean var1, LocalMedia var2) {
   }

   @Override
   protected void onUpdateGalleryChange(LocalMedia var1) {
   }

   @Override
   protected void onUpdateSelectedChange(LocalMedia var1) {
   }
}
