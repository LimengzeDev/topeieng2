package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.QuestionItemEntity;
import com.tpln.sprint.databinding.ActivityDifficultsentenceDrillBinding;
import com.tpln.sprint.databinding.ItemQuestionnumBinding;
import com.tpln.sprint.fragment.DifficultSentenceDrillFragment;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J \u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u000eH\u0002J\b\u0010#\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\u001bH\u0016J\b\u0010%\u001a\u00020\u001bH\u0016J\b\u0010&\u001a\u00020\u001bH\u0016J\b\u0010'\u001a\u00020\u001bH\u0016J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0017H\u0016J\b\u00101\u001a\u00020\u0017H\u0016J\b\u00102\u001a\u00020\u0017H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u00108BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/tpln/sprint/activity/DifficultSentenceDrillActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/sprint/databinding/ActivityDifficultsentenceDrillBinding;", "()V", "entityJson", "", "firstTime", "", "fragmentLists", "", "Lcom/tpln/sprint/fragment/DifficultSentenceDrillFragment;", "ldsqData", "Lcom/tpln/question/entity/QuestionEntity;", "questinNumList", "Lcom/tpln/question/entity/QuestionItemEntity;", "questionNumAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/databinding/ItemQuestionnumBinding;", "getQuestionNumAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "questionNumAdapter$delegate", "Lkotlin/Lazy;", "selectIndexFragment", "", "selectorIndex", "sprintCourseId", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "goLongDifficultSentenceQuestion", "selectIndex", "remainTime", "questionItemEntity", "initArgus", "initData", "initObserve", "initView", "onBackClick", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "providerHeaderBinding", "headerBinding", "Lcom/tpln/core/databinding/ViewNavigationBarBinding;", "setNavigationBarBgRes", "setTextColor", "setTextTitle", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "长难句训练", path = "/difficultsentence/drill")
/* compiled from: DifficultSentenceDrillActivity.kt */
public final class DifficultSentenceDrillActivity extends UiBarStateActivity<ActivityDifficultsentenceDrillBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String entityJson;
    private long firstTime;
    @NotNull
    private List<DifficultSentenceDrillFragment> fragmentLists;
    @Nullable
    private QuestionEntity ldsqData;
    @Nullable
    private List<QuestionItemEntity> questinNumList;
    @NotNull
    private final Lazy questionNumAdapter$delegate;
    private int selectIndexFragment;
    @Autowired(name = "currentIndex")
    @JvmField
    public int selectorIndex;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;

    public static final /* synthetic */ void access$goLongDifficultSentenceQuestion(DifficultSentenceDrillActivity difficultSentenceDrillActivity, int i, long j, QuestionItemEntity questionItemEntity) {
    }

    public static final /* synthetic */ void access$setFirstTime$p(DifficultSentenceDrillActivity difficultSentenceDrillActivity, long j) {
    }

    public static final /* synthetic */ void access$setSelectIndexFragment$p(DifficultSentenceDrillActivity difficultSentenceDrillActivity, int i) {
    }

    private final void back() {
    }

    private final BaseRVSimpleAdapter<QuestionItemEntity, ItemQuestionnumBinding> getQuestionNumAdapter() {
        return null;
    }

    private final void goLongDifficultSentenceQuestion(int i, long j, QuestionItemEntity questionItemEntity) {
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

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public void providerHeaderBinding(@NotNull ViewNavigationBarBinding viewNavigationBarBinding) {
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
}