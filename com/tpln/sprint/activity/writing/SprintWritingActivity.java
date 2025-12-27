package com.tpln.sprint.activity.writing;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.WritingQuestionEntity;
import com.tpln.sprint.activity.SprintSpecialTrainingBaseActivity;
import com.tpln.sprint.bean.SprintSpecialQuestionEntity;
import com.tpln.sprint.databinding.SprintActivityWritingBinding;
import com.tpln.sprint.global.SprintLoadingType;
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/sprint/sprint_special_writing")
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0003J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\u0019\u0010$\u001a\u00020\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u001eH\u0002J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\fH\u0016J\b\u0010.\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020\u001e2\b\b\u0002\u00100\u001a\u00020\fJ\b\u00101\u001a\u00020\u001eH\u0016J\b\u00102\u001a\u00020\u001eH\u0016J\b\u00103\u001a\u00020\u001eH\u0016J\b\u00104\u001a\u00020\"H\u0002J\u0012\u00105\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020\"H\u0002J\u0014\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140908H\u0002J\b\u0010:\u001a\u00020\u001eH\u0016J\"\u0010;\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010>\u001a\u0004\u0018\u00010?H\u0014J\b\u0010@\u001a\u00020\u001eH\u0016J\b\u0010A\u001a\u00020\u001eH\u0016J\b\u0010B\u001a\u00020\u001eH\u0014J\b\u0010C\u001a\u00020\u001eH\u0014J\b\u0010D\u001a\u00020\u001eH\u0016J\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u00020\u001eH\u0002J\b\u0010I\u001a\u00020\u001eH\u0016J<\u0010J\u001a6\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L09080Kj\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0908`MH\u0002J\b\u0010N\u001a\u00020\u001eH\u0002J\b\u0010O\u001a\u00020\u001eH\u0016J\b\u0010P\u001a\u00020\u001eH\u0016J\b\u0010Q\u001a\u00020\u001eH\u0016J\u0010\u0010R\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020\"H\u0002J\"\u0010T\u001a\u00020\u001e2\u0018\u0010U\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0VH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/tpln/sprint/activity/writing/SprintWritingActivity;", "Lcom/tpln/sprint/activity/SprintSpecialTrainingBaseActivity;", "Lcom/tpln/sprint/databinding/SprintActivityWritingBinding;", "Lcom/tpln/sprint/activity/writing/ISprintWritingFragmentListener;", "()V", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "mCurrentFragment", "Landroidx/fragment/app/Fragment;", "mCurrentType", "Lcom/tpln/sprint/global/SprintLoadingType;", "mEnterDictationType", "", "mRightView", "Landroid/view/View;", "getMRightView", "()Landroid/view/View;", "setMRightView", "(Landroid/view/View;)V", "mStudentArticle", "", "mSwitchView", "mTimeView", "mWritingQuestionEntity", "Lcom/tpln/question/entity/WritingQuestionEntity;", "remainingTime", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateMenuPosition", "", "changeProgressBtnStatus", "changeQuestion", "isNext", "", "convertData", "covertType", "type", "(Ljava/lang/Integer;)Lcom/tpln/sprint/global/SprintLoadingType;", "createTiming", "textview", "Landroid/widget/TextView;", "dictationBack", "getDefaultQuestionData", "Lcom/tpln/question/entity/QuestionEntity;", "getLayoutId", "getQuestion", "handleVisibility", "visibility", "initData", "initObserve", "initView", "isModelEssayDictation", "isVisibleTime", "visible", "leftChooseMenu", "", "Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "limitTime", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackClick", "onBackPressed", "onPause", "onResume", "onRightClick", "providerHeaderBinding", "headerBinding", "Lcom/tpln/core/databinding/ViewNavigationBarBinding;", "refreshPage", "resetTime", "rightChooseMenu", "Ljava/util/HashMap;", "Lcom/tpln/sprint/bean/SprintSpecialQuestionEntity;", "Lkotlin/collections/HashMap;", "showProgressTitle", "startTime", "stopTime", "timeOver", "updateIvNextState", "light", "uploadProgress", "callback", "Lkotlin/Function2;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SprintWritingActivity.kt */
public final class SprintWritingActivity extends SprintSpecialTrainingBaseActivity<SprintActivityWritingBinding> implements ISprintWritingFragmentListener {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private LexiconProvider lexiconProvider;
    @Nullable
    private Fragment mCurrentFragment;
    @NotNull
    private SprintLoadingType mCurrentType;
    private int mEnterDictationType;
    @Nullable
    private View mRightView;
    @NotNull
    private String mStudentArticle;
    @Nullable
    private View mSwitchView;
    @Nullable
    private View mTimeView;
    @Nullable
    private WritingQuestionEntity mWritingQuestionEntity;
    private long remainingTime;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SprintWritingActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SprintLoadingType.values().length];
            iArr[SprintLoadingType.WRITING_TEMPLATE_DESC.ordinal()] = 1;
            iArr[SprintLoadingType.WRITING_MODEL_ESSAY_ANALYZE.ordinal()] = 2;
            iArr[SprintLoadingType.WRITING_MODEL_ESSAY_RECITE.ordinal()] = 3;
            iArr[SprintLoadingType.WRITING_MODEL_ESSAY_DICTATION.ordinal()] = 4;
            iArr[SprintLoadingType.WRITING_KNOWLEDGE_DEVELOPMENT.ordinal()] = 5;
            iArr[SprintLoadingType.WRITING_TEST_YOUR_SKILLS.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ void access$changeQuestion(SprintWritingActivity sprintWritingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$isVisibleTime(SprintWritingActivity sprintWritingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$refreshPage(SprintWritingActivity sprintWritingActivity) {
    }

    public static final /* synthetic */ void access$setMCurrentType$p(SprintWritingActivity sprintWritingActivity, SprintLoadingType sprintLoadingType) {
    }

    public static final /* synthetic */ void access$setMEnterDictationType$p(SprintWritingActivity sprintWritingActivity, int i) {
    }

    public static final /* synthetic */ void access$setMMenuStepName(SprintWritingActivity sprintWritingActivity, String str) {
    }

    public static final /* synthetic */ void access$setMQuestionEntity(SprintWritingActivity sprintWritingActivity, QuestionEntity questionEntity) {
    }

    public static final /* synthetic */ void access$setTimingEffect(SprintWritingActivity sprintWritingActivity, boolean z) {
    }

    public static final /* synthetic */ void access$updateIvNextState(SprintWritingActivity sprintWritingActivity, boolean z) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void changeProgressBtnStatus() {
    }

    private final void changeQuestion(boolean z) {
    }

    private final void convertData() {
    }

    private final SprintLoadingType covertType(Integer num) {
        return null;
    }

    private final void dictationBack() {
    }

    private final QuestionEntity getQuestion() {
        return null;
    }

    public static /* synthetic */ void handleVisibility$default(SprintWritingActivity sprintWritingActivity, int i, int i2, Object obj) {
    }

    private final boolean isModelEssayDictation() {
        return false;
    }

    private final void isVisibleTime(boolean z) {
    }

    static /* synthetic */ void isVisibleTime$default(SprintWritingActivity sprintWritingActivity, boolean z, int i, Object obj) {
    }

    private final List<DoubleScrollListItemEntity<String>> leftChooseMenu() {
        return null;
    }

    private final void refreshPage() {
    }

    private final HashMap<String, List<DoubleScrollListItemEntity<SprintSpecialQuestionEntity>>> rightChooseMenu() {
        return null;
    }

    private final void showProgressTitle() {
    }

    private final void updateIvNextState(boolean z) {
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

    public void calculateMenuPosition() {
    }

    public void createTiming(@NotNull TextView textView) {
    }

    @Nullable
    public QuestionEntity getDefaultQuestionData() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final View getMRightView() {
        return null;
    }

    public final void handleVisibility(int i) {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void limitTime() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public void onBackClick() {
    }

    public void onBackPressed() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void onRightClick() {
    }

    public void providerHeaderBinding(@NotNull ViewNavigationBarBinding viewNavigationBarBinding) {
    }

    public void resetTime() {
    }

    public final void setMRightView(@Nullable View view) {
    }

    public void startTime() {
    }

    public void stopTime() {
    }

    public void timeOver() {
    }

    public void uploadProgress(@NotNull Function2<? super Boolean, ? super String, Unit> function2) {
    }
}