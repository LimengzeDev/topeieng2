package com.tpln.sprint.activity;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.ListenResult;
import com.tpln.sprint.bean.Paragraph;
import com.tpln.sprint.bean.SprintTvClickBean;
import com.tpln.sprint.databinding.SpurtLayoutListwritPreviewBinding;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "听写训练预览界面", path = "/listenwrit/preview")
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0005¢\u0006\u0002\u0010\u0003J\n\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\nH\u0002J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050-2\u0006\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010/J\u0018\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0005H\u0002J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\b\u00107\u001a\u000205H\u0016J\b\u00108\u001a\u000205H\u0016J\b\u00109\u001a\u000205H\u0016J\b\u0010:\u001a\u000205H\u0016J\b\u0010;\u001a\u000205H\u0014J\b\u0010<\u001a\u000205H\u0014J\u0010\u0010=\u001a\u0002052\u0006\u0010>\u001a\u00020\fH\u0016J\b\u0010?\u001a\u00020\u0005H\u0016J\b\u0010@\u001a\u00020\u0005H\u0016J\b\u0010A\u001a\u00020\u0005H\u0016J\b\u0010B\u001a\u000205H\u0002J\u0016\u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001` X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/tpln/sprint/activity/SpurtLisWrtPreviewActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/sprint/databinding/SpurtLayoutListwritPreviewBinding;", "()V", "STATE_CANT_WRITE", "", "STATE_FINISH_WRITE", "STATE_NO_WRITE", "STATE_WRITEING", "firstLongDifcltParagraph", "Lcom/tpln/sprint/bean/Paragraph;", "isActivityVisible", "", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "loadingDialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/BaseLoadingDialog;", "setLoadingDialog", "(Lcom/tpln/view/dialog/BaseLoadingDialog;)V", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "Lkotlin/Lazy;", "readList", "Ljava/util/ArrayList;", "Lcom/tpln/sprint/bean/SprintTvClickBean;", "Lkotlin/collections/ArrayList;", "result", "Lcom/tpln/sprint/bean/ListenResult;", "serverName", "", "typeFace", "Landroid/graphics/Typeface;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getParagraphState", "para", "getStateColorRes", "", "state", "(I)[Ljava/lang/Integer;", "getTextViewSelectionBottomY", "tv", "Landroid/widget/TextView;", "index", "initArgus", "", "initData", "initObserve", "initView", "onBackClick", "onBackPressed", "onPause", "onResume", "onWindowFocusChanged", "hasFocus", "setNavigationBarBgRes", "setTextColor", "setTextTitle", "setViews", "showLoadDialog", "activity", "Landroid/app/Activity;", "string", "Companion", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SpurtLisWrtPreviewActivity.kt */
public final class SpurtLisWrtPreviewActivity extends UiBarStateActivity<SpurtLayoutListwritPreviewBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @Nullable
    private static List<Paragraph> canReadList;
    private static int currentIndexMax;
    private static boolean maxIsComplete;
    @NotNull
    private static String readingCourseId = "";
    private static int readingIndex;
    private final int STATE_CANT_WRITE;
    private final int STATE_FINISH_WRITE;
    private final int STATE_NO_WRITE;
    private final int STATE_WRITEING;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private Paragraph firstLongDifcltParagraph;
    private boolean isActivityVisible;
    @Nullable
    private LexiconProvider lexiconProvider;
    @Nullable
    private BaseLoadingDialog loadingDialog;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private final Lazy mainViewModel$delegate;
    @Nullable
    private ArrayList<SprintTvClickBean> readList;
    private ListenResult result;
    @NotNull
    private String serverName;
    @Nullable
    private Typeface typeFace;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/tpln/sprint/activity/SpurtLisWrtPreviewActivity$Companion;", "", "()V", "canReadList", "", "Lcom/tpln/sprint/bean/Paragraph;", "getCanReadList", "()Ljava/util/List;", "setCanReadList", "(Ljava/util/List;)V", "currentIndexMax", "", "getCurrentIndexMax", "()I", "setCurrentIndexMax", "(I)V", "maxIsComplete", "", "getMaxIsComplete", "()Z", "setMaxIsComplete", "(Z)V", "readingCourseId", "", "getReadingCourseId", "()Ljava/lang/String;", "setReadingCourseId", "(Ljava/lang/String;)V", "readingIndex", "getReadingIndex", "setReadingIndex", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SpurtLisWrtPreviewActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @Nullable
        public final List<Paragraph> getCanReadList() {
            return null;
        }

        public final int getCurrentIndexMax() {
            return 0;
        }

        public final boolean getMaxIsComplete() {
            return false;
        }

        @NotNull
        public final String getReadingCourseId() {
            return null;
        }

        public final int getReadingIndex() {
            return 0;
        }

        public final void setCanReadList(@Nullable List<Paragraph> list) {
        }

        public final void setCurrentIndexMax(int i) {
        }

        public final void setMaxIsComplete(boolean z) {
        }

        public final void setReadingCourseId(@NotNull String str) {
        }

        public final void setReadingIndex(int i) {
        }
    }

    public static /* synthetic */ void a(SpurtLisWrtPreviewActivity spurtLisWrtPreviewActivity) {
    }

    public static final /* synthetic */ void access$onBackPressed$s799902785(SpurtLisWrtPreviewActivity spurtLisWrtPreviewActivity) {
    }

    public static final /* synthetic */ void access$setCanReadList$cp(List list) {
    }

    public static final /* synthetic */ void access$setCurrentIndexMax$cp(int i) {
    }

    public static final /* synthetic */ void access$setMaxIsComplete$cp(boolean z) {
    }

    public static final /* synthetic */ void access$setReadingCourseId$cp(String str) {
    }

    public static final /* synthetic */ void access$setReadingIndex$cp(int i) {
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final int getParagraphState(Paragraph paragraph) {
        return 0;
    }

    private final Integer[] getStateColorRes(int i) {
        return null;
    }

    private final int getTextViewSelectionBottomY(TextView textView, int i) {
        return 0;
    }

    /* renamed from: onWindowFocusChanged$lambda-6 */
    private static final void m583onWindowFocusChanged$lambda-6(SpurtLisWrtPreviewActivity spurtLisWrtPreviewActivity) {
    }

    private final void setViews() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final BaseLoadingDialog getLoadingDialog() {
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

    public void onBackClick() {
    }

    public void onBackPressed() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public final void setLoadingDialog(@Nullable BaseLoadingDialog baseLoadingDialog) {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }

    public int setTextColor() {
        return 0;
    }

    public int setTextTitle() {
        return 0;
    }

    public final void showLoadDialog(@NotNull Activity activity, @NotNull String str) {
    }
}