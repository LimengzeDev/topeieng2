package com.tpln.dub.seg.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.IAVTempProvider;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.dub.BaseDubPubActivity;
import com.tpln.dub.book.model.DubAuthModel;
import com.tpln.dub.book.model.DubIpeiyinGoldModel;
import com.tpln.dub.databinding.DubActivityVideoPreviewBinding;
import com.tpln.dub.seg.mode.FReadParams;
import com.tpln.dub.seg.mode.SegDubResModel;
import com.tpln.dub.seg.viewmode.SegViewMode;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "配音组件i配音片段配音发布页", path = "/dub/seg/publish")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u00103\u001a\u00020\nH\u0002J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020.H\u0016J\u0018\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006H\u0002J\b\u0010:\u001a\u00020\nH\u0016J\b\u0010;\u001a\u00020\nH\u0016J\b\u0010<\u001a\u00020\nH\u0016J\b\u0010=\u001a\u00020\nH\u0002J\b\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020\u0014H\u0016J\b\u0010@\u001a\u00020\u0016H\u0016J\u0010\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020\nH\u0014J\b\u0010E\u001a\u00020\nH\u0014J\b\u0010F\u001a\u00020\nH\u0014J\b\u0010G\u001a\u00020\nH\u0002J\b\u0010H\u001a\u00020\nH\u0002J\u0010\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020KH\u0002J\u000e\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0014J\b\u0010N\u001a\u00020\u0006H\u0016J\b\u0010O\u001a\u00020\nH\u0002J\u0010\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0006H\u0002J\u0010\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020TH\u0003J\u0010\u0010U\u001a\u00020\n2\u0006\u0010S\u001a\u00020TH\u0003J\b\u0010V\u001a\u00020\nH\u0002J\b\u0010W\u001a\u00020\nH\u0002J\u0010\u0010X\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u0006H\u0002J\u0006\u0010Z\u001a\u00020\nR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\fR\u0010\u00102\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/tpln/dub/seg/activity/SegDubPublishActivity;", "Lcom/tpln/dub/BaseDubPubActivity;", "Lcom/tpln/dub/databinding/DubActivityVideoPreviewBinding;", "Landroid/view/View$OnClickListener;", "()V", "bookID", "", "bookPath", "book_path", "contentData", "", "getContentData", "()Lkotlin/Unit;", "coverUrl", "data_json", "fReadParams", "Lcom/tpln/dub/seg/mode/FReadParams;", "gold", "getGold", "hasKipSentence", "", "initTime", "", "isInitOk", "isPublish", "mViewModel", "Lcom/tpln/dub/seg/viewmode/SegViewMode;", "getMViewModel", "()Lcom/tpln/dub/seg/viewmode/SegViewMode;", "mViewModel$delegate", "Lkotlin/Lazy;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mp3Path", "noPassSentenceIndexs", "oralName", "path", "receiver", "Landroid/content/BroadcastReceiver;", "segResMode", "Lcom/tpln/dub/seg/mode/SegDubResModel;", "segUserPath", "segZipPath", "sentenceNum", "", "time", "uploadAuth", "getUploadAuth", "wordNum", "assignViews", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getTvContent", "ebookNum", "thumbUpNum", "initArgus", "initData", "initObserve", "initVideo", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPause", "onResume", "pauseVideo", "processFinish", "putMp4File", "data", "Lcom/tpln/dub/book/model/DubAuthModel;", "saveClickEnable", "enable", "setTag", "showData", "showError", "s", "showGoldAnimal", "model", "Lcom/tpln/dub/book/model/DubIpeiyinGoldModel;", "showGoldDialog", "showNone", "toFinish", "uploadResult", "objectName", "uploadSegOperations", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SegDubPublishActivity.kt */
public final class SegDubPublishActivity extends BaseDubPubActivity<DubActivityVideoPreviewBinding> implements OnClickListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String bookID;
    @Nullable
    private String bookPath;
    @Nullable
    private String book_path;
    @Nullable
    private String coverUrl;
    @Nullable
    private String data_json;
    @Nullable
    private FReadParams fReadParams;
    private boolean hasKipSentence;
    private long initTime;
    private boolean isInitOk;
    @Nullable
    private String isPublish;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    private final Handler mainHandler;
    @Nullable
    private String mp3Path;
    @Nullable
    private String noPassSentenceIndexs;
    @Nullable
    private String oralName;
    @Nullable
    private String path;
    @NotNull
    private final BroadcastReceiver receiver;
    @Nullable
    private SegDubResModel segResMode;
    @Nullable
    private String segUserPath;
    @Nullable
    private String segZipPath;
    private int sentenceNum;
    @Nullable
    private String time;
    @Nullable
    private String wordNum;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SegDubPublishActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LanguageType.values().length];
            iArr[LanguageType.JAPAN.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: _get_uploadAuth_$lambda-15 */
    private static final void m153_get_uploadAuth_$lambda-15(SegDubPublishActivity segDubPublishActivity) {
    }

    public static /* synthetic */ void a(SegDubPublishActivity segDubPublishActivity) {
    }

    public static final /* synthetic */ void access$dismissPubLoading(SegDubPublishActivity segDubPublishActivity) {
    }

    public static final /* synthetic */ void access$pauseVideo(SegDubPublishActivity segDubPublishActivity) {
    }

    public static final /* synthetic */ void access$putMp4File(SegDubPublishActivity segDubPublishActivity, DubAuthModel dubAuthModel) {
    }

    public static final /* synthetic */ void access$showData(SegDubPublishActivity segDubPublishActivity) {
    }

    public static final /* synthetic */ void access$showGoldAnimal(SegDubPublishActivity segDubPublishActivity, DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    public static final /* synthetic */ void access$toFinish(SegDubPublishActivity segDubPublishActivity) {
    }

    public static final /* synthetic */ void access$uploadResult(SegDubPublishActivity segDubPublishActivity, String str) {
    }

    private final void assignViews() {
    }

    public static /* synthetic */ void b(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    public static /* synthetic */ void c(SegDubPublishActivity segDubPublishActivity) {
    }

    public static /* synthetic */ void d(DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, SegDubPublishActivity segDubPublishActivity, Dialog dialog, View view) {
    }

    public static /* synthetic */ void e(SegDubPublishActivity segDubPublishActivity, IAVTempProvider iAVTempProvider, Result result) {
    }

    public static /* synthetic */ void f(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    public static /* synthetic */ void g(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    private final Unit getContentData() {
        return null;
    }

    private final Unit getGold() {
        return null;
    }

    private final SegViewMode getMViewModel() {
        return null;
    }

    private final void getTvContent(String str, String str2) {
    }

    private final Unit getUploadAuth() {
        return null;
    }

    public static /* synthetic */ void h(DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, SegDubPublishActivity segDubPublishActivity, Dialog dialog, DialogInterface dialogInterface) {
    }

    public static /* synthetic */ void i(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-21 */
    private static final void m154initObserve$lambda-21(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-22 */
    private static final void m155initObserve$lambda-22(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-23 */
    private static final void m156initObserve$lambda-23(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-26 */
    private static final void m157initObserve$lambda-26(SegDubPublishActivity segDubPublishActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-28 */
    private static final void m158initObserve$lambda-28(SegDubPublishActivity segDubPublishActivity, IAVTempProvider iAVTempProvider, Result result) {
    }

    private final void initVideo() {
    }

    private final void pauseVideo() {
    }

    private final void processFinish() {
    }

    private final void putMp4File(DubAuthModel dubAuthModel) {
    }

    /* renamed from: putMp4File$lambda-16 */
    private static final void m159putMp4File$lambda-16(SegDubPublishActivity segDubPublishActivity) {
    }

    private final void showData() {
    }

    private final void showError(String str) {
    }

    @SuppressLint({"InflateParams"})
    private final void showGoldAnimal(DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    @SensorsDataInstrumented
    /* renamed from: showGoldAnimal$lambda-17 */
    private static final void m160showGoldAnimal$lambda-17(DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, SegDubPublishActivity segDubPublishActivity, Dialog dialog, View view) {
    }

    /* renamed from: showGoldAnimal$lambda-18 */
    private static final void m161showGoldAnimal$lambda-18(DubIpeiyinGoldModel dubIpeiyinGoldModel, Animation animation, ImageView imageView, SegDubPublishActivity segDubPublishActivity, Dialog dialog, DialogInterface dialogInterface) {
    }

    @SuppressLint({"InflateParams"})
    private final void showGoldDialog(DubIpeiyinGoldModel dubIpeiyinGoldModel) {
    }

    private final void showNone() {
    }

    private final void toFinish() {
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

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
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

    public final void saveClickEnable(boolean z) {
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public final void uploadSegOperations() {
    }
}