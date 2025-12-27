package com.tpln.orx.operating;

import com.tpln.orx.databinding.ItemOperatingActivitiesListBinding;
import com.tpln.orx.operating.bean.OperatingActivitiesItem;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/tpln/orx/operating/OperatingActivitiesActivity$adapter$2$1", "invoke", "()Lcom/tpln/orx/operating/OperatingActivitiesActivity$adapter$2$1;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: OperatingActivitiesActivity.kt */
final class OperatingActivitiesActivity$adapter$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ OperatingActivitiesActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/tpln/orx/operating/OperatingActivitiesActivity$adapter$2$1", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/orx/operating/bean/OperatingActivitiesItem;", "Lcom/tpln/orx/databinding/ItemOperatingActivitiesListBinding;", "bindOtherViewIfNeed", "", "binding", "t", "position", "", "orx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: OperatingActivitiesActivity.kt */
    /* renamed from: com.tpln.orx.operating.OperatingActivitiesActivity$adapter$2$1 */
    public static final class AnonymousClass1 extends BaseRVSimpleAdapter<OperatingActivitiesItem, ItemOperatingActivitiesListBinding> {
        AnonymousClass1(OperatingActivitiesActivity operatingActivitiesActivity, int i, int i2, AnonymousClass2 anonymousClass2) {
        }

        public void bindOtherViewIfNeed(@NotNull ItemOperatingActivitiesListBinding itemOperatingActivitiesListBinding, @NotNull OperatingActivitiesItem operatingActivitiesItem, int i) {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "item", "Lcom/tpln/orx/operating/bean/OperatingActivitiesItem;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: OperatingActivitiesActivity.kt */
    /* renamed from: com.tpln.orx.operating.OperatingActivitiesActivity$adapter$2$2 */
    static final class AnonymousClass2 extends Lambda implements Function2<Integer, OperatingActivitiesItem, Unit> {
        final /* synthetic */ OperatingActivitiesActivity this$0;

        AnonymousClass2(OperatingActivitiesActivity operatingActivitiesActivity) {
        }

        public final void invoke(int i, @NotNull OperatingActivitiesItem operatingActivitiesItem) {
        }
    }

    OperatingActivitiesActivity$adapter$2(OperatingActivitiesActivity operatingActivitiesActivity) {
    }

    public final AnonymousClass1 invoke() {
        return null;
    }
}