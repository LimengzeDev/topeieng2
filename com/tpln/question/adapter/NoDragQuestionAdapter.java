package com.tpln.question.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Lifecycle;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.callback.OnQuestionLoadSuccessCallback;
import com.tpln.question.entity.QuestionItemEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tpln/question/adapter/NoDragQuestionAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "Lcom/tpln/question/entity/QuestionItemEntity;", "callback", "Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;", "finish", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "localPath", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/List;Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;Lcom/tpln/question/callback/OnFinishQuestionCallback;Ljava/lang/String;)V", "isShowAnalysis", "", "()Z", "setShowAnalysis", "(Z)V", "getLocalPath", "()Ljava/lang/String;", "setLocalPath", "(Ljava/lang/String;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: NoDragQuestionAdapter.kt */
public final class NoDragQuestionAdapter extends FragmentStatePagerAdapter {
    @Nullable
    private final OnQuestionLoadSuccessCallback callback;
    @Nullable
    private final OnFinishQuestionCallback finish;
    private boolean isShowAnalysis;
    @NotNull
    private final List<QuestionItemEntity> list;
    @NotNull
    private String localPath;

    public NoDragQuestionAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull List<QuestionItemEntity> list, @Nullable OnQuestionLoadSuccessCallback onQuestionLoadSuccessCallback, @Nullable OnFinishQuestionCallback onFinishQuestionCallback, @NotNull String str) {
    }

    public /* synthetic */ NoDragQuestionAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, List list, OnQuestionLoadSuccessCallback onQuestionLoadSuccessCallback, OnFinishQuestionCallback onFinishQuestionCallback, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public int getCount() {
        return 0;
    }

    @NotNull
    public Object getItem(int i) {
        return null;
    }

    @NotNull
    public final String getLocalPath() {
        return null;
    }

    public final boolean isShowAnalysis() {
        return false;
    }

    public final void setLocalPath(@NotNull String str) {
    }

    public final void setShowAnalysis(boolean z) {
    }
}