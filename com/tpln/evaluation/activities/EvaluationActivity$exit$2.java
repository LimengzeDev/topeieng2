package com.tpln.evaluation.activities;

import com.tpln.evaluation.view.EvEnCommonTipsDialog;
import com.tpln.view.dialog.DialogButtonType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/tpln/evaluation/view/EvEnCommonTipsDialog;", "dbt", "Lcom/tpln/view/dialog/DialogButtonType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EvaluationActivity.kt */
final class EvaluationActivity$exit$2 extends Lambda implements Function2<EvEnCommonTipsDialog, DialogButtonType, Unit> {
    final /* synthetic */ boolean $isPlayAudio;
    final /* synthetic */ EvaluationActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EvaluationActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonType.values().length];
            iArr[DialogButtonType.SURE.ordinal()] = 1;
            iArr[DialogButtonType.CANCEL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EvaluationActivity$exit$2(EvaluationActivity evaluationActivity, boolean z) {
    }

    public final void invoke(@NotNull EvEnCommonTipsDialog evEnCommonTipsDialog, @NotNull DialogButtonType dialogButtonType) {
    }
}