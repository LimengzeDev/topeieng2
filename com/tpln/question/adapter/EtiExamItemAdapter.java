package com.tpln.question.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.callback.OnQuestionLoadSuccessCallback;
import com.tpln.question.entity.QuestionItemEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/tpln/question/adapter/EtiExamItemAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "Lcom/tpln/question/entity/QuestionItemEntity;", "callback", "Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;", "finish", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/List;Lcom/tpln/question/callback/OnQuestionLoadSuccessCallback;Lcom/tpln/question/callback/OnFinishQuestionCallback;)V", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EtiExamItemAdapter.kt */
public final class EtiExamItemAdapter extends FragmentStateAdapter {
    @Nullable
    private final OnQuestionLoadSuccessCallback callback;
    @Nullable
    private final OnFinishQuestionCallback finish;
    @NotNull
    private final List<QuestionItemEntity> list;

    public EtiExamItemAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull List<QuestionItemEntity> list, @Nullable OnQuestionLoadSuccessCallback onQuestionLoadSuccessCallback, @Nullable OnFinishQuestionCallback onFinishQuestionCallback) {
    }

    @NotNull
    public Fragment createFragment(int i) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }
}