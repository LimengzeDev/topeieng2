package com.tpln.view.adapter.adapterHelper;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.view.adapter.adapterHelper.provider.BaseItemProvider;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0014H\u0014¢\u0006\u0002\u0010\u001bJ+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0014¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0014J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001e\u0010\"\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u001a\u001a\u00020\u0014H$J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006("}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseProviderMultiAdapter;", "T", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "mItemProviders", "Landroid/util/SparseArray;", "Lcom/tpln/view/adapter/adapterHelper/provider/BaseItemProvider;", "getMItemProviders", "()Landroid/util/SparseArray;", "mItemProviders$delegate", "Lkotlin/Lazy;", "addItemProvider", "", "provider", "bindChildClick", "viewHolder", "viewType", "", "bindClick", "bindViewClickListener", "convert", "holder", "item", "position", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;I)V", "payloads", "", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getDefItemViewType", "getItemProvider", "getItemType", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BaseProviderMultiAdapter.kt */
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {
    @NotNull
    private final Lazy mItemProviders$delegate;

    public BaseProviderMultiAdapter(@Nullable List<T> list) {
    }

    public /* synthetic */ BaseProviderMultiAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    @SensorsDataInstrumented
    /* renamed from: bindChildClick$lambda-6$lambda-5$lambda-4 */
    private static final void m664bindChildClick$lambda-6$lambda-5$lambda-4(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, BaseItemProvider baseItemProvider, View view) {
    }

    /* renamed from: bindChildClick$lambda-9$lambda-8$lambda-7 */
    private static final boolean m665bindChildClick$lambda-9$lambda-8$lambda-7(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, BaseItemProvider baseItemProvider, View view) {
        return false;
    }

    @SensorsDataInstrumented
    /* renamed from: bindClick$lambda-2 */
    private static final void m666bindClick$lambda-2(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, View view) {
    }

    /* renamed from: bindClick$lambda-3 */
    private static final boolean m667bindClick$lambda-3(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, View view) {
        return false;
    }

    public static /* synthetic */ void c(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, View view) {
    }

    public static /* synthetic */ void e(BaseViewHolder baseViewHolder, BaseProviderMultiAdapter baseProviderMultiAdapter, BaseItemProvider baseItemProvider, View view) {
    }

    private final SparseArray<BaseItemProvider<T>> getMItemProviders() {
        return null;
    }

    public void addItemProvider(@NotNull BaseItemProvider<T> baseItemProvider) {
    }

    protected void bindChildClick(@NotNull BaseViewHolder baseViewHolder, int i) {
    }

    protected void bindClick(@NotNull BaseViewHolder baseViewHolder) {
    }

    protected void bindViewClickListener(@NotNull BaseViewHolder baseViewHolder, int i) {
    }

    protected void convert(@NotNull BaseViewHolder baseViewHolder, T t, int i) {
    }

    protected void convert(@NotNull BaseViewHolder baseViewHolder, T t, @NotNull List<? extends Object> list) {
    }

    protected int getDefItemViewType(int i) {
        return 0;
    }

    @Nullable
    protected BaseItemProvider<T> getItemProvider(int i) {
        return null;
    }

    protected abstract int getItemType(@NotNull List<? extends T> list, int i);

    @NotNull
    protected BaseViewHolder onCreateDefViewHolder(@NotNull ViewGroup viewGroup, int i) {
        return null;
    }

    public void onViewAttachedToWindow(@NotNull BaseViewHolder baseViewHolder) {
    }

    public void onViewDetachedFromWindow(@NotNull BaseViewHolder baseViewHolder) {
    }
}