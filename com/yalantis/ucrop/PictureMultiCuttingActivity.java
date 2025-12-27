package com.yalantis.ucrop;

import android.net.Uri;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import s.h.e.l.l.C;

public class PictureMultiCuttingActivity extends UCropActivity {
   private static final int MIN_NUM = 1;
   private int cutIndex;
   private boolean isAnimation;
   private boolean isCamera;
   private boolean isWithVideoImage;
   private final ArrayList<LocalMedia> list;
   private PicturePhotoGalleryAdapter mAdapter;
   private RecyclerView mRecyclerView;
   private int oldCutIndex;
   private String renameCropFilename;

   static {
      C.i(167772196);
   }

   private void addPhotoRecyclerView() {
   }

   private void changeLayoutParams(boolean var1) {
   }

   private void getIndex(int var1) {
   }

   private void initLoadCutData() {
   }

   private void refreshPhotoRecyclerData() {
   }

   private void resetCutDataStatus() {
   }

   private void resetLastCropStatus() {
   }

   @Override
   public native void onCreate(Bundle var1);

   protected void onDestroy() {
   }

   protected void resetCutData() {
   }

   @Override
   protected void setResultUri(Uri var1, float var2, int var3, int var4, int var5, int var6) {
   }
}
