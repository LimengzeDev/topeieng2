package com.tpln.sprint.activity;

import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.EnCommonTipsDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "etd", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "dbt", "Lcom/tpln/view/dialog/DialogButtonType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnsprintLongDifficultSentenceQuestionActivity.kt */
final class EnsprintLongDifficultSentenceQuestionActivity$initObserve$1$7 extends Lambda implements Function2<EnCommonTipsDialog, DialogButtonType, Unit> {
    final /* synthetic */ SprintUpdateReturnBean $it;
    final /* synthetic */ EnsprintLongDifficultSentenceQuestionActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EnsprintLongDifficultSentenceQuestionActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonType.values().length];
            iArr[DialogButtonType.CANCEL.ordinal()] = 1;
            iArr[DialogButtonType.SURE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EnsprintLongDifficultSentenceQuestionActivity$initObserve$1$7(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public final void invoke(@NotNull EnCommonTipsDialog enCommonTipsDialog, @NotNull DialogButtonType dialogButtonType) {
    }
}