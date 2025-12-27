package com.tpln.question.callback;

import com.tpln.question.entity.StuAnswer;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;", "Ljava/io/Serializable;", "onLoadSuccess", "Lcom/tpln/question/entity/StuAnswer;", "id", "", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: OnQuestionLoadSuccessCallback.kt */
public interface OnQuestionLoadSuccessCallback extends Serializable {
    @Nullable
    StuAnswer onLoadSuccess(long j);
}