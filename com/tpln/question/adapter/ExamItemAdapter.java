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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001dH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019¨\u0006!"}, d2 = {"Lcom/tpln/question/adapter/ExamItemAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "Lcom/tpln/question/entity/QuestionItemEntity;", "callback", "Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;", "finish", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "localPath", "", "ossBaseUrl", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/List;Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;Lcom/tpln/question/callback/OnFinishQuestionCallback;Ljava/lang/String;Ljava/lang/String;)V", "isShowAnalysis", "", "()Z", "setShowAnalysis", "(Z)V", "getLocalPath", "()Ljava/lang/String;", "setLocalPath", "(Ljava/lang/String;)V", "getOssBaseUrl", "setOssBaseUrl", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ExamItemAdapter.kt */
public final class ExamItemAdapter extends FragmentStatePagerAdapter {
    @Nullable
    private final OnQuestionLoadSuccessCallback callback;
    @Nullable
    private final OnFinishQuestionCallback finish;
    private boolean isShowAnalysis;
    @NotNull
    private final List<QuestionItemEntity> list;
    @NotNull
    private String localPath;
    @NotNull
    private String ossBaseUrl;

    public ExamItemAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull List<QuestionItemEntity> list, @Nullable OnQuestionLoadSuccessCallback onQuestionLoadSuccessCallback, @Nullable OnFinishQuestionCallback onFinishQuestionCallback, @NotNull String str, @NotNull String str2) {
    }

    public /* synthetic */ ExamItemAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, List list, OnQuestionLoadSuccessCallback onQuestionLoadSuccessCallback, OnFinishQuestionCallback onFinishQuestionCallback, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    @NotNull
    public final String getOssBaseUrl() {
        return null;
    }

    public final boolean isShowAnalysis() {
        return false;
    }

    public final void setLocalPath(@NotNull String str) {
    }

    public final void setOssBaseUrl(@NotNull String str) {
    }

    public final void setShowAnalysis(boolean z) {
    }
}