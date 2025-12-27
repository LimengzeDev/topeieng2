package com.tpln.classwork.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.classword.databinding.ItemDetailListHomeworkBinding;
import com.tpln.classwork.entities.StuTask;
import com.tpln.classwork.entities.StuTaskDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J\u0014\u0010 \u001a\u00020\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\"R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\bX\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/tpln/classwork/adapter/StuTaskDetailAdapter;", "Lcom/tpln/classwork/adapter/BaseAdapter;", "Lcom/tpln/classwork/entities/StuTaskDetail;", "context", "Landroid/content/Context;", "mParentStuTask", "Lcom/tpln/classwork/entities/StuTask;", "onItemClick", "Lkotlin/Function2;", "", "", "(Landroid/content/Context;Lcom/tpln/classwork/entities/StuTask;Lkotlin/jvm/functions/Function2;)V", "isBookType", "", "isEarType", "getParentStuTask", "isPassOk", "paseType", "onBindViewHolder", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "parseMillseconds", "", "seconds", "", "secToTime", "time", "setData", "list", "", "ContentHolder", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: StuTaskDetailAdapter.kt */
public final class StuTaskDetailAdapter extends BaseAdapter<StuTaskDetail> {
    private boolean isBookType;
    private boolean isEarType;
    @NotNull
    private final StuTask mParentStuTask;
    @NotNull
    private final Function2<Integer, StuTaskDetail, Unit> onItemClick;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tpln/classwork/adapter/StuTaskDetailAdapter$ContentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tpln/classwork/adapter/StuTaskDetailAdapter;Landroid/view/View;)V", "binding", "Lcom/tpln/classword/databinding/ItemDetailListHomeworkBinding;", "getBinding", "()Lcom/tpln/classword/databinding/ItemDetailListHomeworkBinding;", "setBinding", "(Lcom/tpln/classword/databinding/ItemDetailListHomeworkBinding;)V", "updateUI", "", "position", "", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: StuTaskDetailAdapter.kt */
    private final class ContentHolder extends ViewHolder {
        @Nullable
        private ItemDetailListHomeworkBinding binding;
        final /* synthetic */ StuTaskDetailAdapter this$0;

        public ContentHolder(@NotNull StuTaskDetailAdapter stuTaskDetailAdapter, View view) {
        }

        @Nullable
        public final ItemDetailListHomeworkBinding getBinding() {
            return null;
        }

        public final void setBinding(@Nullable ItemDetailListHomeworkBinding itemDetailListHomeworkBinding) {
        }

        @SuppressLint({"SetTextI18n"})
        public final void updateUI(int i) {
        }
    }

    public StuTaskDetailAdapter(@Nullable Context context, @NotNull StuTask stuTask, @NotNull Function2<? super Integer, ? super StuTaskDetail, Unit> function2) {
    }

    private final boolean isPassOk(int i) {
        return false;
    }

    private final String secToTime(long j) {
        return null;
    }

    @NotNull
    public final StuTask getParentStuTask() {
        return null;
    }

    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int i) {
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        return null;
    }

    @Nullable
    public final String parseMillseconds(long j) {
        return null;
    }

    public final void setData(@NotNull List<? extends StuTaskDetail> list) {
    }
}