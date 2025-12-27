package com.tpln.view.adapter;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil.ItemCallback;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004BM\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J!\u0010\u0018\u001a\u00020\u000e2\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001a\"\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\nH\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!H&J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0016R!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/tpln/view/adapter/BaseDiffAdapter;", "T", "B", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mContext", "Landroid/content/Context;", "mDataList", "", "mLayoutId", "", "mVariableId", "itemClick", "Lkotlin/Function2;", "", "(Landroid/content/Context;Ljava/util/List;IILkotlin/jvm/functions/Function2;)V", "asyncListDiffer", "Landroidx/recyclerview/widget/AsyncListDiffer;", "getAsyncListDiffer", "()Landroidx/recyclerview/widget/AsyncListDiffer;", "asyncListDiffer$delegate", "Lkotlin/Lazy;", "addMoreData", "dataList", "addMoreItem", "data", "", "([Ljava/lang/Object;)V", "getItem", "index", "(I)Ljava/lang/Object;", "getItemCount", "providerCallBack", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "removeData", "t", "(Ljava/lang/Object;)V", "setData", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseDiffAdapter.kt */
public abstract class BaseDiffAdapter<T, B extends ViewDataBinding> extends BaseRVSimpleAdapter<T, B> {
    @NotNull
    private final Lazy asyncListDiffer$delegate;

    public BaseDiffAdapter(@NotNull Context context, @Nullable List<? extends T> list, int i, int i2, @Nullable Function2<? super Integer, ? super T, Unit> function2) {
    }

    public /* synthetic */ BaseDiffAdapter(Context context, List list, int i, int i2, Function2 function2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
    }

    private final AsyncListDiffer<T> getAsyncListDiffer() {
        return null;
    }

    public void addMoreData(@NotNull List<? extends T> list) {
    }

    public void addMoreItem(@NotNull T... tArr) {
    }

    public T getItem(int i) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }

    @NotNull
    public abstract ItemCallback<T> providerCallBack();

    public void removeData(T t) {
    }

    public void setData(@Nullable List<? extends T> list) {
    }
}