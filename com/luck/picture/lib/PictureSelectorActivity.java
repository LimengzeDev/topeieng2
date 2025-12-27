package com.luck.picture.lib;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnAlbumItemClickListener;
import com.luck.picture.lib.listener.OnItemClickListener;
import com.luck.picture.lib.listener.OnPhotoSelectChangedListener;
import com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.widget.FolderPopWindow;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import s.h.e.l.l.C;

public class PictureSelectorActivity
   extends PictureBaseActivity
   implements OnClickListener,
   OnAlbumItemClickListener,
   OnPhotoSelectChangedListener<LocalMedia>,
   OnItemClickListener,
   OnRecyclerViewPreloadMoreListener {
   private static final String TAG = PictureSelectorActivity.class.getSimpleName();
   private int allFolderSize;
   protected Animation animation;
   protected PictureCustomDialog audioDialog;
   protected FolderPopWindow folderWindow;
   private long intervalClickTime;
   protected boolean isEnterSetting;
   protected boolean isPlayAudio;
   protected boolean isStartAnimation;
   protected PictureImageGridAdapter mAdapter;
   protected RelativeLayout mBottomLayout;
   protected CheckBox mCbOriginal;
   protected ImageView mIvArrow;
   protected ImageView mIvPictureLeftBack;
   private int mOpenCameraCount;
   protected RecyclerPreloadView mRecyclerView;
   public Runnable mRunnable;
   protected View mTitleBar;
   protected TextView mTvEmpty;
   protected TextView mTvMusicStatus;
   protected TextView mTvMusicTime;
   protected TextView mTvMusicTotal;
   protected TextView mTvPictureImgNum;
   protected TextView mTvPictureOk;
   protected TextView mTvPicturePreview;
   protected TextView mTvPictureRight;
   protected TextView mTvPictureTitle;
   protected TextView mTvPlayPause;
   protected TextView mTvQuit;
   protected TextView mTvStop;
   protected MediaPlayer mediaPlayer;
   protected SeekBar musicSeekBar;
   protected int oldCurrentListSize;
   protected View viewClickMask;

   static {
      C.i(167772167);
   }

   private void bothMimeTypeWith(boolean var1, List<LocalMedia> var2) {
   }

   private boolean checkVideoLegitimacy(LocalMedia var1) {
      return false;
   }

   private void dispatchHandleCamera(Intent var1) {
   }

   private void dispatchHandleMultiple(LocalMedia var1) {
   }

   private void dispatchHandleSingle(LocalMedia var1) {
   }

   private int getPageLimit() {
      return 0;
   }

   private void hideDataNull() {
   }

   private void initAllModel(List<LocalMediaFolder> var1) {
   }

   private void initPageModel(List<LocalMediaFolder> var1) {
   }

   private void initPlayer(String var1) {
   }

   private boolean isAddSameImp(int var1) {
      return false;
   }

   private boolean isCurrentCacheFolderData(int var1) {
      return false;
   }

   private boolean isLocalMediaSame(LocalMedia var1) {
      return false;
   }

   private void isNumComplete(boolean var1) {
   }

   private void loadAllMediaData() {
   }

   private void loadMoreData() {
   }

   private void manualSaveFolder(LocalMedia var1) {
   }

   private void manualSaveFolderForPageModel(LocalMedia var1) {
   }

   private void notifyAdapterData(LocalMedia var1) {
   }

   private void onComplete() {
   }

   private void onPreview() {
   }

   private void playAudio() {
   }

   private void previewCallback(Intent var1) {
   }

   private void separateMimeTypeWith(boolean var1, List<LocalMedia> var2) {
   }

   private void setLastCacheFolderData() {
   }

   private void setTitle(String var1) {
   }

   private void showDataNull(String var1, int var2) {
   }

   private void singleCropHandleResult(Intent var1) {
   }

   private void singleDirectReturnCameraHandleResult(LocalMedia var1) {
   }

   private void singleRadioMediaImage() {
   }

   private void startPlayAudioDialog(String var1) {
   }

   private void updateMediaFolder(List<LocalMediaFolder> var1, LocalMedia var2) {
   }

   protected void calculateFileTotalSize(List<LocalMedia> var1) {
   }

   protected void changeImageNumber(List<LocalMedia> var1) {
   }

   public int getResourceId() {
      return 0;
   }

   protected void initCompleteText(int var1) {
   }

   public void initPictureSelectorStyle() {
   }

   protected void initWidgets() {
   }

   protected void multiCropHandleResult(Intent var1) {
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
   }

   public void onBackPressed() {
   }

   public void onChange(List<LocalMedia> var1) {
   }

   protected void onChangeData(List<LocalMedia> var1) {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
   }

   public void onItemClick(int var1, boolean var2, long var3, String var5, List<LocalMedia> var6) {
   }

   public void onItemClick(View var1, int var2) {
   }

   public void onPictureClick(LocalMedia var1, int var2) {
   }

   public void onRecyclerViewPreloadMore() {
   }

   public void onRequestPermissionsResult(int var1, @NonNull String[] var2, @NonNull int[] var3) {
   }

   protected void onResume() {
   }

   protected void onSaveInstanceState(@NotNull Bundle var1) {
   }

   public void onTakePhoto() {
   }

   public void playOrPause() {
   }

   protected void readLocalMedia() {
   }

   protected void showPermissionsDialog(boolean var1, String[] var2, String var3) {
   }

   public void startCamera() {
   }

   public void startPreview(List<LocalMedia> var1, int var2) {
   }

   public void stop(String var1) {
   }

   public class onAudioOnClick implements OnClickListener {
      private String path;
      final PictureSelectorActivity this$0;

      public onAudioOnClick(PictureSelectorActivity var1, String var2) {
      }

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   }
}
