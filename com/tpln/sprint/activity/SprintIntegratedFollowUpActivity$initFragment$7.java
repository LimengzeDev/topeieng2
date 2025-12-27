package com.tpln.sprint.activity;

import com.tpln.readbook.readutils.ReadResultStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: SprintIntegratedFollowUpActivity.kt */
final class SprintIntegratedFollowUpActivity$initFragment$7 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ SprintIntegratedFollowUpActivity this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SprintIntegratedFollowUpActivity.kt */
    /* renamed from: com.tpln.sprint.activity.SprintIntegratedFollowUpActivity$initFragment$7$1 */
    static final class AnonymousClass1 extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SprintIntegratedFollowUpActivity this$0;

        AnonymousClass1(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
        }

        public final void invoke(int i) {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: SprintIntegratedFollowUpActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadResultStatus.values().length];
            iArr[ReadResultStatus.MODEL_PASS.ordinal()] = 1;
            iArr[ReadResultStatus.MODEL_NO_PASS.ordinal()] = 2;
            iArr[ReadResultStatus.READ_TO_REPEAT.ordinal()] = 3;
            iArr[ReadResultStatus.READ_TO_HIGH_REPEAT.ordinal()] = 4;
            iArr[ReadResultStatus.REPEAT_TO_HIGH_REPEAT.ordinal()] = 5;
            iArr[ReadResultStatus.REPEAT_TO_READ.ordinal()] = 6;
            iArr[ReadResultStatus.HIGH_REPEAT_TO_REPEAT.ordinal()] = 7;
            iArr[ReadResultStatus.JUMP_SENTENCES.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    SprintIntegratedFollowUpActivity$initFragment$7(SprintIntegratedFollowUpActivity sprintIntegratedFollowUpActivity) {
    }

    public final Object invoke(Object obj) {
        return;
    }
}