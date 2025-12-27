package com.tpln.dub.video.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.book.model.DubAuthModel;
import com.tpln.dub.book.model.DubIpeiyinGoldModel;
import com.tpln.dub.book.model.TotalStatisticsInfo;
import com.tpln.dub.databinding.DubActivityVideoPreviewBinding;
import com.tpln.dub.video.viewmode.VideoViewMode;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "配音组件视频I配音预览", path = "/dub/video/preview")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010(\u001a\u00020\tH\u0002J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0006H\u0002J\b\u0010,\u001a\u00020 H\u0016J\u0018\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020\tH\u0016J\b\u00101\u001a\u00020\tH\u0016J\b\u00102\u001a\u00020\tH\u0016J\b\u00103\u001a\u00020\tH\u0002J\b\u00104\u001a\u00020\tH\u0016J\b\u00105\u001a\u00020\tH\u0016J\u0010\u00106\u001a\u00020\t2\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\tH\u0014J\b\u0010:\u001a\u00020\tH\u0014J\b\u0010;\u001a\u00020\tH\u0014J\b\u0010<\u001a\u00020\tH\u0002J\u0010\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\u0006H\u0016J\b\u0010A\u001a\u00020\tH\u0002J\u0010\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u0006H\u0002J\u0010\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020FH\u0003J\u0010\u0010G\u001a\u00020\t2\u0006\u0010E\u001a\u00020FH\u0003J\b\u0010H\u001a\u00020\tH\u0002J\b\u0010I\u001a\u00020\tH\u0002J\b\u0010J\u001a\u00020\tH\u0002J\u0010\u0010K\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u0006H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\t8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020\t8BX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u000bR\u0010\u0010'\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/tpln/dub/video/activity/VideoPreViewActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoPreviewBinding;", "Landroid/view/View$OnClickListener;", "()V", "bookID", "", "bookPath", "contentData", "", "getContentData", "()Lkotlin/Unit;", "coverUrl", "gold", "getGold", "initTime", "", "isPublish", "mViewModel", "Lcom/tpln/dub/video/viewmode/VideoViewMode;", "getMViewModel", "()Lcom/tpln/dub/video/viewmode/VideoViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mp3Path", "oralName", "path", "sentenceNum", "", "studentEbookId", "time", "totalStatisticsInfo", "Lcom/tpln/dub/book/model/TotalStatisticsInfo;", "uploadAuth", "getUploadAuth", "wordNum", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkNoPassSentence", "getLayoutId", "getTvContent", "ebookNum", "thumbUpNum", "initArgus", "initData", "initObserve", "initVideo", "initView", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPause", "onResume", "pauseVideo", "putMp4File", "data", "Lcom/tpln/dub/book/model/DubAuthModel;", "setTag", "showData", "showErrorInfo", "s", "showGoldAnimal", "model", "Lcom/tpln/dub/book/model/DubIpeiyinGoldModel;", "showGoldDialog", "showNone", "toFinish", "toNext", "uploadResult", "objectName", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: VideoPreViewActivity.kt */
public final class VideoPreViewActivity extends BaseDubPubActivity<DubActivityVideoPreviewBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String bookID;
    @Nullable
    private String bookPath;
    @Nullable
    private String coverUrl;
    private long initTime;
    @Nullable
    private String isPublish;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    private final Handler mainHandler;
    @Nullable
    private String mp3Path;
    @Nullable
    private String oralName;
    @Nullable
    private String path;
    private int sentenceNum;
    @Nullable
    private String studentEbookId;
    @Nullable
    private String time;
    @Nullable
    private TotalStatisticsInfo totalStatisticsInfo;
    @Nullable
    private String wordNum;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: VideoPreViewActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LanguageType.values().length];
            iArr[LanguageType.JAPAN.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: _get_uploadAuth_$lambda-10 */
    private static final void m195_get_uploadAuth_$lambda-10(VideoPreViewActivity videoPreViewActivity) {
    }

    public static /* synthetic */ void a(VideoPreViewActivity videoPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, Dialog dialog, DialogInterface dialogInterface) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(VideoPreViewActivity videoPreViewActivity) {
    }

    public static final /* synthetic */ void access$pauseVideo(VideoPreViewActivity videoPreViewActivity) {
    }

    public static final /* synthetic */ void access$putMp4File(VideoPreViewActivity videoPreViewActivity, DubAuthModel dubAuthModel) {
    }

    public static final /* synthetic */ void access$showData(VideoPreViewActivity videoPreViewActivity) {
    }

    public static final /* synthetic */ void access$showGoldAnimal(VideoPreViewActivity videoPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    public static final /* synthetic */ void access$uploadResult(VideoPreViewActivity videoPreViewActivity, String str) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(VideoPreViewActivity videoPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, Dialog dialog, View view) {
    }

    public static /* synthetic */ void c(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    private final String checkNoPassSentence() {
        return null;
    }

    public static /* synthetic */ void d(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    public static /* synthetic */ void e(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    public static /* synthetic */ void f(VideoPreViewActivity videoPreViewActivity) {
    }

    public static /* synthetic */ void g(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    private final Unit getContentData() {
        return null;
    }

    private final Unit getGold() {
        return null;
    }

    private final VideoViewMode getMViewModel() {
        return null;
    }

    private final void getTvContent(String str, String str2) {
    }

    private final Unit getUploadAuth() {
        return null;
    }

    /* renamed from: initObserve$lambda-14 */
    private static final void m196initObserve$lambda-14(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-15 */
    private static final void m197initObserve$lambda-15(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m198initObserve$lambda-16(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-19 */
    private static final void m199initObserve$lambda-19(VideoPreViewActivity videoPreViewActivity, Result result) {
    }

    private final void initVideo() {
    }

    private final void pauseVideo() {
    }

    private final void putMp4File(DubAuthModel dubAuthModel) {
    }

    private final void showData() {
    }

    private final void showErrorInfo(String str) {
    }

    @SuppressLint({"InflateParams"})
    private final void showGoldAnimal(DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    @SensorsDataInstrumented
    /* renamed from: showGoldAnimal$lambda-12 */
    private static final void m200showGoldAnimal$lambda-12(VideoPreViewActivity videoPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, Dialog dialog, View view) {
    }

    /* renamed from: showGoldAnimal$lambda-13 */
    private static final void m201showGoldAnimal$lambda-13(VideoPreViewActivity videoPreViewActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, Dialog dialog, DialogInterface dialogInterface) {
    }

    @SuppressLint({"InflateParams"})
    private final void showGoldDialog(DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    private final void showNone() {
    }

    private final void toFinish() {
    }

    private final void toNext() {
    }

    private final void uploadResult(String str) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final Handler getMainHandler() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    @NotNull
    public String setTag() {
        return null;
    }
}