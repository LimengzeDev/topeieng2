package com.tpln.classwork.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.classword.databinding.ItemDetailListHomeworkBinding;
import com.tpln.classword.databinding.ItemListHomeworkNewBinding;
import com.tpln.classwork.entities.StuTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016H\u0016R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/tpln/classwork/adapter/StudentTaskAdapter;", "Lcom/tpln/classwork/adapter/BaseAdapter;", "Lcom/tpln/classwork/entities/StuTask;", "context", "Landroid/content/Context;", "onItemClick", "Lkotlin/Function2;", "", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "onBindViewHolder", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refreshTask", "taskId", "", "dataList", "", "setDatas", "currentPage", "list", "ContentHolder", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: StudentTaskAdapter.kt */
public final class StudentTaskAdapter extends BaseAdapter<StuTask> {
    @NotNull
    private final Function2<Integer, StuTask, Unit> onItemClick;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/tpln/classwork/adapter/StudentTaskAdapter$ContentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tpln/classwork/adapter/StudentTaskAdapter;Landroid/view/View;)V", "binding", "Lcom/tpln/classword/databinding/ItemListHomeworkNewBinding;", "getBinding", "()Lcom/tpln/classword/databinding/ItemListHomeworkNewBinding;", "updateUI", "", "position", "", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: StudentTaskAdapter.kt */
    public final class ContentHolder extends ViewHolder {
        @Nullable
        private final ItemListHomeworkNewBinding binding;
        final /* synthetic */ StudentTaskAdapter this$0;

        public ContentHolder(@NotNull StudentTaskAdapter studentTaskAdapter, View view) {
        }

        public static /* synthetic */ void b(StudentTaskAdapter studentTaskAdapter, View view) {
        }

        /* renamed from: updateUI$lambda-2$lambda-0 */
        private static final boolean m98updateUI$lambda-2$lambda-0(View view, MotionEvent motionEvent) {
            return false;
        }

        @SensorsDataInstrumented
        /* renamed from: updateUI$lambda-2$lambda-1 */
        private static final void m99updateUI$lambda-2$lambda-1(StudentTaskAdapter studentTaskAdapter, View view) {
        }

        @Nullable
        public final ItemDetailListHomeworkBinding getBinding() {
            return null;
        }

        @SuppressLint({"SetTextI18n", "ClickableViewAccessibility"})
        public final void updateUI(int i) {
        }
    }

    public StudentTaskAdapter(@NotNull Context context, @NotNull Function2<? super Integer, ? super StuTask, Unit> function2) {
    }

    public /* synthetic */ StudentTaskAdapter(Context context, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int i) {
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        return null;
    }

    public final void refreshTask(@NotNull String str, @Nullable List<StuTask> list) {
    }

    public void setDatas(int i, @Nullable List<StuTask> list) {
    }
}