package com.tpln.enbook.chinese2Eng.activity;

import android.content.Context;
import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.EnCommonTipsDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "etd", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "dbt", "Lcom/tpln/view/dialog/DialogButtonType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: Chinese2EngActivity.kt */
final class Chinese2EngActivity$generate40SettlementErrorDialog$3 extends Lambda implements Function2<EnCommonTipsDialog, DialogButtonType, Unit> {
    final /* synthetic */ Function0<Unit> $cancel;
    final /* synthetic */ Function0<Unit> $clickOk;
    final /* synthetic */ Context $context;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: Chinese2EngActivity.kt */
    /* renamed from: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity$generate40SettlementErrorDialog$3$1 */
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;

        AnonymousClass1(Context context) {
        }

        public final Object invoke() {
            return;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: Chinese2EngActivity.kt */
    /* renamed from: com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity$generate40SettlementErrorDialog$3$2 */
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $cancel;

        AnonymousClass2(Function0<Unit> function0) {
        }

        public final Object invoke() {
            return null;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: Chinese2EngActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonType.values().length];
            iArr[DialogButtonType.SURE.ordinal()] = 1;
            iArr[DialogButtonType.CANCEL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    Chinese2EngActivity$generate40SettlementErrorDialog$3(Function0<Unit> function0, Function0<Unit> function02, Context context) {
    }

    public final void invoke(@NotNull EnCommonTipsDialog enCommonTipsDialog, @NotNull DialogButtonType dialogButtonType) {
    }
}