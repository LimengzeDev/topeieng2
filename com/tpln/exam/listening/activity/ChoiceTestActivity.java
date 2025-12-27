package com.tpln.exam.listening.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.exam.listening.bean.QuestionJson;
import com.tpln.exam.listening.callback.OnFinishQuestionCallback;
import com.tpln.exam.listening.widget.ChoiceView;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0011H\u0014J\b\u0010\u0018\u001a\u00020\u0011H\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/tpln/exam/listening/activity/ChoiceTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/tpln/exam/listening/callback/OnFinishQuestionCallback;", "()V", "choiceView", "Lcom/tpln/exam/listening/widget/ChoiceView;", "getChoiceView", "()Lcom/tpln/exam/listening/widget/ChoiceView;", "setChoiceView", "(Lcom/tpln/exam/listening/widget/ChoiceView;)V", "tvFinish", "Landroidx/appcompat/widget/AppCompatTextView;", "getTvFinish", "()Landroidx/appcompat/widget/AppCompatTextView;", "setTvFinish", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "onAnswerClick", "", "choiceOption", "Lcom/tpln/exam/listening/bean/QuestionJson;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ChoiceTestActivity.kt */
public final class ChoiceTestActivity extends AppCompatActivity implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private ChoiceView choiceView;
    @Nullable
    private AppCompatTextView tvFinish;

    public static /* synthetic */ void a(ChoiceTestActivity choiceTestActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: onCreate$lambda-2 */
    private static final void m251onCreate$lambda-2(ChoiceTestActivity choiceTestActivity, View view) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public final ChoiceView getChoiceView() {
        return null;
    }

    @Nullable
    public final AppCompatTextView getTvFinish() {
        return null;
    }

    public void onAnswerClick(@Nullable QuestionJson questionJson) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setChoiceView(@Nullable ChoiceView choiceView) {
    }

    public final void setTvFinish(@Nullable AppCompatTextView appCompatTextView) {
    }
}