package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.os.Message;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.download.DownloadUnZipUtil;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.CourseInfoBean;
import com.tpln.sprint.bean.RepeatInfo;
import com.tpln.sprint.bean.SprintErrorCourse;
import com.tpln.sprint.bean.SprintLoadingPageEntity;
import com.tpln.sprint.databinding.SprintLoadingPageActivityLayoutBinding;
import com.tpln.view.dialog.LoadingDialog;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020:H\u0002J\u001a\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u000eH\u0002J\u0010\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020 H\u0002J\u0010\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\u0005H\u0016J\u0012\u0010C\u001a\u0004\u0018\u00010\u00072\u0006\u0010D\u001a\u00020\u0007H\u0002J\u0010\u0010E\u001a\u00020:2\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u00020:H\u0016J\b\u0010I\u001a\u00020:H\u0016J\b\u0010J\u001a\u00020:H\u0016J\b\u0010K\u001a\u00020:H\u0017J\b\u0010L\u001a\u00020\u000eH\u0002J\b\u0010M\u001a\u00020:H\u0014J\u0012\u0010N\u001a\u00020:2\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0002J8\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\b\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010S\u001a\u00020\u00052\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010U\u001a\u00020:2\b\b\u0002\u0010A\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b%\u0010&R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050)X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/tpln/sprint/activity/SprintLoadingPageActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintLoadingPageActivityLayoutBinding;", "()V", "DELAY_HANDLER_ID", "", "compMasterCourseId", "", "courseName", "currentPosition", "downloadUnZipUtil", "Lcom/tpln/core/utils/download/DownloadUnZipUtil;", "isComplete", "isScreenOn", "", "ldsqData", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "listenReadJson", "listenType", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "mDelayTime", "", "mId", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mSprintErrorCourse", "Lcom/tpln/sprint/bean/SprintErrorCourse;", "mSprintLoadingPageEntity", "Lcom/tpln/sprint/bean/SprintLoadingPageEntity;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "mfinishList", "", "mparagraphNoList", "repeatInfo", "Lcom/tpln/sprint/bean/RepeatInfo;", "getRepeatInfo", "()Lcom/tpln/sprint/bean/RepeatInfo;", "setRepeatInfo", "(Lcom/tpln/sprint/bean/RepeatInfo;)V", "rescourseChannel", "secondCourseId", "senNumber", "sprintCourseId", "subjectType", "wordNmber", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "deleteCacheFile", "", "download", "it", "Lcom/tpln/sprint/bean/CourseInfoBean;", "isNewBook", "sprintErrorCourse", "downloadV2", "path", "getLayoutId", "getSaveFilePath", "fileName", "handlerMessage", "msg", "Landroid/os/Message;", "initArgus", "initData", "initObserve", "initView", "isSyncCourse", "onDestroy", "openFunction", "showView", "title", "name", "content", "logo", "imageUrl", "toActivity", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺加载页", path = "/sprint/loading_Page")
/* compiled from: SprintLoadingPageActivity.kt */
public final class SprintLoadingPageActivity extends UiStateActivity<SprintLoadingPageActivityLayoutBinding> {
    private final int DELAY_HANDLER_ID;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String compMasterCourseId;
    @NotNull
    private String courseName;
    private int currentPosition;
    @Nullable
    private DownloadUnZipUtil downloadUnZipUtil;
    private int isComplete;
    private boolean isScreenOn;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private String listenReadJson;
    private int listenType;
    @Nullable
    private LoadingDialog loadingDialog;
    private long mDelayTime;
    private long mId;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @Nullable
    private SprintErrorCourse mSprintErrorCourse;
    @Nullable
    private SprintLoadingPageEntity mSprintLoadingPageEntity;
    @NotNull
    private final Lazy mainViewModel$delegate;
    @NotNull
    private List<Integer> mfinishList;
    @NotNull
    private List<Integer> mparagraphNoList;
    @Nullable
    private RepeatInfo repeatInfo;
    @NotNull
    private String rescourseChannel;
    private long secondCourseId;
    private int senNumber;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    @Autowired(name = "sprint_loading_type_key")
    @JvmField
    public int subjectType;
    private int wordNmber;

    public static /* synthetic */ void a(SprintLoadingPageActivity sprintLoadingPageActivity, String str) {
    }

    public static final /* synthetic */ void access$setMSprintErrorCourse$p(SprintLoadingPageActivity sprintLoadingPageActivity, SprintErrorCourse sprintErrorCourse) {
    }

    public static final /* synthetic */ void access$setScreenOn$p(SprintLoadingPageActivity sprintLoadingPageActivity, boolean z) {
    }

    public static final /* synthetic */ void access$toActivity(SprintLoadingPageActivity sprintLoadingPageActivity, String str) {
    }

    public static /* synthetic */ void b(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    public static /* synthetic */ void c(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    public static /* synthetic */ void d(SprintLoadingPageActivity sprintLoadingPageActivity, SprintErrorCourse sprintErrorCourse) {
    }

    private final void deleteCacheFile() {
    }

    private final void download(CourseInfoBean courseInfoBean, boolean z) {
    }

    private final void download(SprintErrorCourse sprintErrorCourse) {
    }

    static /* synthetic */ void download$default(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean, boolean z, int i, Object obj) {
    }

    private final void downloadV2(String str) {
    }

    public static /* synthetic */ void e(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    public static /* synthetic */ void f(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    public static /* synthetic */ void g(SprintLoadingPageActivity sprintLoadingPageActivity, SprintLoadingPageEntity sprintLoadingPageEntity) {
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    private final String getSaveFilePath(String str) {
        return null;
    }

    public static /* synthetic */ void h(SprintLoadingPageActivity sprintLoadingPageActivity, SprintErrorCourse sprintErrorCourse) {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m526initObserve$lambda-0(SprintLoadingPageActivity sprintLoadingPageActivity, SprintErrorCourse sprintErrorCourse) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m527initObserve$lambda-1(SprintLoadingPageActivity sprintLoadingPageActivity, SprintErrorCourse sprintErrorCourse) {
    }

    /* renamed from: initObserve$lambda-16 */
    private static final void m528initObserve$lambda-16(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    /* renamed from: initObserve$lambda-16$lambda-12 */
    private static final void m529initObserve$lambda-16$lambda-12(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    /* renamed from: initObserve$lambda-16$lambda-15 */
    private static final void m530initObserve$lambda-16$lambda-15(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    /* renamed from: initObserve$lambda-18 */
    private static final void m531initObserve$lambda-18(SprintLoadingPageActivity sprintLoadingPageActivity, SprintLoadingPageEntity sprintLoadingPageEntity) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m532initObserve$lambda-4(SprintLoadingPageActivity sprintLoadingPageActivity, CourseInfoBean courseInfoBean) {
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m533initObserve$lambda-5(SprintLoadingPageActivity sprintLoadingPageActivity, String str) {
    }

    private final boolean isSyncCourse() {
        return false;
    }

    private final void openFunction(String str) {
    }

    private final void showView(String str, String str2, String str3, int i, String str4) {
    }

    static /* synthetic */ void showView$default(SprintLoadingPageActivity sprintLoadingPageActivity, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
    }

    private final void toActivity(String str) {
    }

    static /* synthetic */ void toActivity$default(SprintLoadingPageActivity sprintLoadingPageActivity, String str, int i, Object obj) {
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

    @Nullable
    public final RepeatInfo getRepeatInfo() {
        return null;
    }

    public void handlerMessage(@NotNull Message message) {
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    @SuppressLint({"SetTextI18n"})
    public void initView() {
    }

    protected void onDestroy() {
    }

    public final void setRepeatInfo(@Nullable RepeatInfo repeatInfo) {
    }
}