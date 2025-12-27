package com.tpln.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0006BM\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\u0016\u0010\u001d\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J!\u0010\u001f\u001a\u00020\u00102\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000!\"\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J%\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00028\u00012\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0002\u0010'J\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0015\u0010)\u001a\u00028\u00002\u0006\u0010*\u001a\u00020\fH\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\fH\u0016J\b\u0010-\u001a\u00020\fH\u0016J\u001e\u0010.\u001a\u00020\u00102\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010&\u001a\u00020\fH\u0016J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\fH\u0016J\u0015\u00104\u001a\u00020\u00102\u0006\u0010%\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020\u00102\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016R\u001a\u0010\u0012\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0004¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "T", "B", "Landroidx/databinding/ViewDataBinding;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/view/adapter/RVHolder;", "Lcom/tpln/view/adapter/IPageAdapter;", "mContext", "Landroid/content/Context;", "mDataList", "", "mLayoutId", "", "mVariableId", "itemClick", "Lkotlin/Function2;", "", "(Landroid/content/Context;Ljava/util/List;IILkotlin/jvm/functions/Function2;)V", "indexTemp", "getIndexTemp", "()I", "setIndexTemp", "(I)V", "mAllList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getMAllList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setMAllList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "addMoreData", "dataList", "addMoreItem", "data", "", "([Ljava/lang/Object;)V", "bindOtherViewIfNeed", "binding", "t", "position", "(Landroidx/databinding/ViewDataBinding;Ljava/lang/Object;I)V", "getData", "getItem", "index", "(I)Ljava/lang/Object;", "getItemClickTips", "getItemCount", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeData", "(Ljava/lang/Object;)V", "setData", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseRVSimpleAdapter.kt */
public class BaseRVSimpleAdapter<T, B extends ViewDataBinding> extends Adapter<RVHolder<B>> implements IPageAdapter<T> {
    private int indexTemp;
    @Nullable
    private final Function2<Integer, T, Unit> itemClick;
    @NotNull
    private CopyOnWriteArrayList<T> mAllList;
    @NotNull
    private final Context mContext;
    private final int mLayoutId;
    private final int mVariableId;

    public BaseRVSimpleAdapter(@NotNull Context context, @Nullable List<? extends T> list, int i, int i2, @Nullable Function2<? super Integer, ? super T, Unit> function2) {
    }

    public /* synthetic */ BaseRVSimpleAdapter(Context context, List list, int i, int i2, Function2 function2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public void addMoreData(@NotNull List<? extends T> list) {
    }

    public void addMoreItem(@NotNull T... tArr) {
    }

    public void bindOtherViewIfNeed(@NotNull B b, T t, int i) {
    }

    @NotNull
    public final CopyOnWriteArrayList<T> getData() {
        return null;
    }

    public final int getIndexTemp() {
        return 0;
    }

    public T getItem(int i) {
        return null;
    }

    public int getItemClickTips() {
        return 0;
    }

    public int getItemCount() {
        return 0;
    }

    @NotNull
    public final CopyOnWriteArrayList<T> getMAllList() {
        return null;
    }

    public void onBindViewHolder(@NotNull RVHolder<B> rVHolder, int i) {
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return null;
    }

    public void removeData(T t) {
    }

    public void setData(@Nullable List<? extends T> list) {
    }

    public final void setIndexTemp(int i) {
    }

    public final void setMAllList(@NotNull CopyOnWriteArrayList<T> copyOnWriteArrayList) {
    }
}