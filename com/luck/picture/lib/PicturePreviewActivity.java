package com.luck.picture.lib;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter.OnCallBackActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import s.h.e.l.l.C;

public class PicturePreviewActivity extends PictureBaseActivity implements OnClickListener, OnCallBackActivity {
    public static final String TAG = PicturePreviewActivity.class.getSimpleName();
    protected PictureSimpleFragmentAdapter adapter;
    protected Animation animation;
    protected View btnCheck;
    protected TextView check;
    protected String currentDirectory;
    protected String fileSize;
    protected int index;
    protected boolean isBottomPreview;
    protected boolean isChangeSelectedData;
    protected boolean isCompleteOrSelected;
    protected boolean isShowCamera;
    protected CheckBox mCbOriginal;
    protected ImageView mIvArrow;
    private int mPage;
    protected TextView mPictureEditor;
    protected View mPicturePreview;
    protected ViewGroup mTitleBar;
    protected TextView mTvPictureOk;
    protected TextView mTvPictureRight;
    protected ImageView pictureLeftBack;
    protected int position;
    protected boolean refresh;
    protected int screenWidth;
    protected RelativeLayout selectBarLayout;
    protected List<LocalMedia> selectData;
    private int totalNumber;
    protected TextView tvMediaNum;
    protected TextView tvTitle;
    protected PreviewViewPager viewPager;

    /* renamed from: com.luck.picture.lib.PicturePreviewActivity$1 */
    class AnonymousClass1 extends OnQueryDataResultListener<LocalMediaFolder> {
        final /* synthetic */ PicturePreviewActivity this$0;
        final /* synthetic */ List val$allAlbumList;

        AnonymousClass1(PicturePreviewActivity picturePreviewActivity, List list) {
        }

        public void onComplete(LocalMediaFolder localMediaFolder) {
        }
    }

    static {
        C.i(167772166);
    }

    static /* synthetic */ void access$000(PicturePreviewActivity picturePreviewActivity, List list) {
    }

    static /* synthetic */ void access$100(PicturePreviewActivity picturePreviewActivity, boolean z, int i, int i2) {
    }

    static /* synthetic */ void access$200(PicturePreviewActivity picturePreviewActivity) {
    }

    static /* synthetic */ void access$300(PicturePreviewActivity picturePreviewActivity, LocalMedia localMedia) {
    }

    static /* synthetic */ void access$400(PicturePreviewActivity picturePreviewActivity) {
    }

    @SensorsDataInstrumented
    private /* synthetic */ void b(CompoundButton compoundButton, boolean z) {
    }

    private void bothMimeTypeWith(String str, LocalMedia localMedia) {
    }

    private void initViewPageAdapterData(List<LocalMedia> list) {
    }

    private void isPreviewEggs(boolean z, int i, int i2) {
    }

    private void loadData() {
    }

    private void loadMoreData() {
    }

    private void notifyCheckChanged(LocalMedia localMedia) {
    }

    private void separateMimeTypeWith(String str, LocalMedia localMedia) {
    }

    private void setNewTitle() {
    }

    private void setTitle() {
    }

    private void subSelectPosition() {
    }

    private void updateResult() {
    }

    public /* synthetic */ void c(CompoundButton compoundButton, boolean z) {
    }

    public int getResourceId() {
        return 0;
    }

    protected void initCompleteText(int i) {
    }

    public void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    protected boolean isSelected(LocalMedia localMedia) {
        return false;
    }

    public void onActivityBackPressed() {
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onBackPressed() {
    }

    protected void onCheckedComplete() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    protected void onComplete() {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    protected void onEditorImage() {
    }

    public void onImageChecked(int i) {
    }

    protected void onPageSelectedChange(LocalMedia localMedia) {
    }

    protected void onSaveInstanceState(@NotNull Bundle bundle) {
    }

    protected void onSelectNumChange(boolean z) {
    }

    protected void onSelectedChange(boolean z, LocalMedia localMedia) {
    }

    protected void onUpdateGalleryChange(LocalMedia localMedia) {
    }

    protected void onUpdateSelectedChange(LocalMedia localMedia) {
    }
}