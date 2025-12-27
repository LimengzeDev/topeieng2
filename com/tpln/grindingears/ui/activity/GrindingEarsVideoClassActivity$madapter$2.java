package com.tpln.grindingears.ui.activity;

import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.databinding.ItemGrindingEarsVideoCategoryBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/tpln/grindingears/ui/activity/GrindingEarsVideoClassActivity$madapter$2$1", "invoke", "()Lcom/tpln/grindingears/ui/activity/GrindingEarsVideoClassActivity$madapter$2$1;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: GrindingEarsVideoClassActivity.kt */
final class GrindingEarsVideoClassActivity$madapter$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ GrindingEarsVideoClassActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/tpln/grindingears/ui/activity/GrindingEarsVideoClassActivity$madapter$2$1", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "Lcom/tpln/grindingears/databinding/ItemGrindingEarsVideoCategoryBinding;", "bindOtherViewIfNeed", "", "binding", "item", "position", "", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: GrindingEarsVideoClassActivity.kt */
    /* renamed from: com.tpln.grindingears.ui.activity.GrindingEarsVideoClassActivity$madapter$2$1 */
    public static final class AnonymousClass1 extends BaseRVSimpleAdapter<GEVideoInfo, ItemGrindingEarsVideoCategoryBinding> {
        AnonymousClass1(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity, int i, int i2, AnonymousClass2 anonymousClass2) {
        }

        public void bindOtherViewIfNeed(@NotNull ItemGrindingEarsVideoCategoryBinding itemGrindingEarsVideoCategoryBinding, @NotNull GEVideoInfo gEVideoInfo, int i) {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "item", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: GrindingEarsVideoClassActivity.kt */
    /* renamed from: com.tpln.grindingears.ui.activity.GrindingEarsVideoClassActivity$madapter$2$2 */
    static final class AnonymousClass2 extends Lambda implements Function2<Integer, GEVideoInfo, Unit> {
        final /* synthetic */ GrindingEarsVideoClassActivity this$0;

        AnonymousClass2(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity) {
        }

        public final void invoke(int i, @NotNull GEVideoInfo gEVideoInfo) {
        }
    }

    GrindingEarsVideoClassActivity$madapter$2(GrindingEarsVideoClassActivity grindingEarsVideoClassActivity) {
    }

    public final AnonymousClass1 invoke() {
        return null;
    }
}