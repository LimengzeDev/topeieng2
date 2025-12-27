package com.tpln.question.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.callback.OnSubmitClickCallback;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.QuestionItemEntity;
import com.tpln.question.entity.QuestionTypeEntity;
import com.tpln.question.entity.StuAnswer;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0014H&J\b\u0010-\u001a\u00020\u0014H\u0016J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020%H\u0016J$\u00101\u001a\u00020/2\u0006\u00102\u001a\u0002032\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000eH\u0016J$\u00104\u001a\u00020/2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000eH\u0016J.\u00105\u001a\u00020/2\u0006\u00102\u001a\u0002062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00107\u001a\u00020/2\u0006\u00108\u001a\u00020\u001fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/tpln/question/base/BaseQuestionView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "entityInfo", "Lcom/tpln/question/entity/QuestionItemEntity;", "getEntityInfo", "()Lcom/tpln/question/entity/QuestionItemEntity;", "setEntityInfo", "(Lcom/tpln/question/entity/QuestionItemEntity;)V", "finishCallback", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "getFinishCallback", "()Lcom/tpln/question/callback/OnFinishQuestionCallback;", "setFinishCallback", "(Lcom/tpln/question/callback/OnFinishQuestionCallback;)V", "isAnalysis", "", "()Z", "setAnalysis", "(Z)V", "localpath", "", "getLocalpath", "()Ljava/lang/String;", "setLocalpath", "(Ljava/lang/String;)V", "ownAnswer", "Lcom/tpln/question/entity/StuAnswer;", "getOwnAnswer", "()Lcom/tpln/question/entity/StuAnswer;", "setOwnAnswer", "(Lcom/tpln/question/entity/StuAnswer;)V", "submitCallback", "Lcom/tpln/question/callback/OnSubmitClickCallback;", "getSubmitCallback", "()Lcom/tpln/question/callback/OnSubmitClickCallback;", "setSubmitCallback", "(Lcom/tpln/question/callback/OnSubmitClickCallback;)V", "getQuestionScore", "", "isFinish", "isStuAnswerRight", "setOnSubmitClickCallback", "", "callback", "setQuestionItem", "entity", "Lcom/tpln/question/entity/QuestionEntity;", "setQuestionItemInfo", "setQuestionTypeEntity", "Lcom/tpln/question/entity/QuestionTypeEntity;", "setStuAnswer", "stuAnswer", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseQuestionView.kt */
public abstract class BaseQuestionView extends LinearLayout {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private QuestionItemEntity entityInfo;
    @Nullable
    private OnFinishQuestionCallback finishCallback;
    private boolean isAnalysis;
    @NotNull
    private String localpath;
    @Nullable
    private StuAnswer ownAnswer;
    @Nullable
    private OnSubmitClickCallback submitCallback;

    public BaseQuestionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
    }

    public static /* synthetic */ void setQuestionItem$default(BaseQuestionView baseQuestionView, QuestionEntity questionEntity, boolean z, OnFinishQuestionCallback onFinishQuestionCallback, int i, Object obj) {
    }

    public static /* synthetic */ void setQuestionItemInfo$default(BaseQuestionView baseQuestionView, QuestionItemEntity questionItemEntity, boolean z, OnFinishQuestionCallback onFinishQuestionCallback, int i, Object obj) {
    }

    public static /* synthetic */ void setQuestionTypeEntity$default(BaseQuestionView baseQuestionView, QuestionTypeEntity questionTypeEntity, boolean z, OnFinishQuestionCallback onFinishQuestionCallback, String str, int i, Object obj) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public final QuestionItemEntity getEntityInfo() {
        return null;
    }

    @Nullable
    public final OnFinishQuestionCallback getFinishCallback() {
        return null;
    }

    @NotNull
    public final String getLocalpath() {
        return null;
    }

    @Nullable
    public final StuAnswer getOwnAnswer() {
        return null;
    }

    public double getQuestionScore() {
        return 0.0d;
    }

    @Nullable
    public final OnSubmitClickCallback getSubmitCallback() {
        return null;
    }

    public final boolean isAnalysis() {
        return false;
    }

    public abstract boolean isFinish();

    public boolean isStuAnswerRight() {
        return false;
    }

    public final void setAnalysis(boolean z) {
    }

    public final void setEntityInfo(@Nullable QuestionItemEntity questionItemEntity) {
    }

    public final void setFinishCallback(@Nullable OnFinishQuestionCallback onFinishQuestionCallback) {
    }

    public final void setLocalpath(@NotNull String str) {
    }

    public void setOnSubmitClickCallback(@NotNull OnSubmitClickCallback onSubmitClickCallback) {
    }

    public final void setOwnAnswer(@Nullable StuAnswer stuAnswer) {
    }

    public void setQuestionItem(@NotNull QuestionEntity questionEntity, boolean z, @Nullable OnFinishQuestionCallback onFinishQuestionCallback) {
    }

    public void setQuestionItemInfo(@NotNull QuestionItemEntity questionItemEntity, boolean z, @Nullable OnFinishQuestionCallback onFinishQuestionCallback) {
    }

    public abstract void setQuestionTypeEntity(@NotNull QuestionTypeEntity questionTypeEntity, boolean z, @Nullable OnFinishQuestionCallback onFinishQuestionCallback, @NotNull String str);

    public void setStuAnswer(@NotNull StuAnswer stuAnswer) {
    }

    public final void setSubmitCallback(@Nullable OnSubmitClickCallback onSubmitClickCallback) {
    }
}