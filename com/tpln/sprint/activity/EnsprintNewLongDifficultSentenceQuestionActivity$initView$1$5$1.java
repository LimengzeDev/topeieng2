package com.tpln.sprint.activity;

import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.SubmitTypeEnum;
import com.tpln.sprint.databinding.EnsprintActivityNewLongDifficultSentenceQuestionBinding;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006"}, d2 = {"com/tpln/sprint/activity/EnsprintNewLongDifficultSentenceQuestionActivity$initView$1$5$1", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "onAnswerCallback", "", "answer", "Lcom/tpln/question/entity/StuAnswer;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnsprintNewLongDifficultSentenceQuestionActivity.kt */
public final class EnsprintNewLongDifficultSentenceQuestionActivity$initView$1$5$1 implements OnFinishQuestionCallback {
    final /* synthetic */ EnsprintActivityNewLongDifficultSentenceQuestionBinding $this_run;
    final /* synthetic */ EnsprintNewLongDifficultSentenceQuestionActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EnsprintNewLongDifficultSentenceQuestionActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubmitTypeEnum.values().length];
            iArr[SubmitTypeEnum.FIRST_STEP.ordinal()] = 1;
            iArr[SubmitTypeEnum.NEXT_ERROR.ordinal()] = 2;
            iArr[SubmitTypeEnum.NEXT_STEP.ordinal()] = 3;
            iArr[SubmitTypeEnum.NEXT_LEVEL.ordinal()] = 4;
            iArr[SubmitTypeEnum.NEXT_QUESTION.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EnsprintNewLongDifficultSentenceQuestionActivity$initView$1$5$1(EnsprintNewLongDifficultSentenceQuestionActivity ensprintNewLongDifficultSentenceQuestionActivity, EnsprintActivityNewLongDifficultSentenceQuestionBinding ensprintActivityNewLongDifficultSentenceQuestionBinding) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @android.annotation.SuppressLint({"SuspiciousIndentation"})
    public void onAnswerCallback(@org.jetbrains.annotations.NotNull com.tpln.question.entity.StuAnswer r18) {
        /*
        r17 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.sprint.activity.EnsprintNewLongDifficultSentenceQuestionActivity$initView$1$5$1.onAnswerCallback(com.tpln.question.entity.StuAnswer):void");
    }
}