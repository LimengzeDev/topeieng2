package com.tpln.sprint.activity;

import com.tpln.sprint.view.SprintBottomButtonView.ButtonFunctionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/sprint/view/SprintBottomButtonView$ButtonFunctionType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnsprintTcIntegratedTrainingNewResultActivity.kt */
final class EnsprintTcIntegratedTrainingNewResultActivity$onClickListener$1 extends Lambda implements Function1<ButtonFunctionType, Unit> {
    final /* synthetic */ EnsprintTcIntegratedTrainingNewResultActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EnsprintTcIntegratedTrainingNewResultActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonFunctionType.values().length];
            iArr[ButtonFunctionType.VIEW_PARSING.ordinal()] = 1;
            iArr[ButtonFunctionType.REDO_MISTAKES.ordinal()] = 2;
            iArr[ButtonFunctionType.CONTINUE_WITH_THE_QUESTION.ordinal()] = 3;
            iArr[ButtonFunctionType.RETURN_TO_HOMEPAGE.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EnsprintTcIntegratedTrainingNewResultActivity$onClickListener$1(EnsprintTcIntegratedTrainingNewResultActivity ensprintTcIntegratedTrainingNewResultActivity) {
    }

    public final void invoke(@NotNull ButtonFunctionType buttonFunctionType) {
    }
}