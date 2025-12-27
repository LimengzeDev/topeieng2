package com.tpln.question.callback;

import androidx.lifecycle.MutableLiveData;
import com.tpln.question.entity.StuAnswer;
import com.tpln.question.entity.TabMark;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u001a\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tpln/question/callback/GlobalAnswerSelect;", "", "()V", "mAnswerSelect", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tpln/question/entity/StuAnswer;", "mTabMarkChange", "", "", "Lcom/tpln/question/entity/TabMark;", "getMarkEvent", "getSelectEvent", "postSelect", "", "answer", "postTabMarkChange", "tabMark", "Companion", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GlobalAnswerSelect.kt */
public final class GlobalAnswerSelect {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    private static final Lazy<GlobalAnswerSelect> instance$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, GlobalAnswerSelect$Companion$instance$2.INSTANCE);
    @NotNull
    private final MutableLiveData<StuAnswer> mAnswerSelect;
    @NotNull
    private final MutableLiveData<Map<Long, TabMark>> mTabMarkChange;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tpln/question/callback/GlobalAnswerSelect$Companion;", "", "()V", "instance", "Lcom/tpln/question/callback/GlobalAnswerSelect;", "getInstance", "()Lcom/tpln/question/callback/GlobalAnswerSelect;", "instance$delegate", "Lkotlin/Lazy;", "question_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: GlobalAnswerSelect.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final GlobalAnswerSelect getInstance() {
            return null;
        }
    }

    @NotNull
    public final MutableLiveData<Map<Long, TabMark>> getMarkEvent() {
        return null;
    }

    @NotNull
    public final MutableLiveData<StuAnswer> getSelectEvent() {
        return null;
    }

    public final void postSelect(@NotNull StuAnswer stuAnswer) {
    }

    public final void postTabMarkChange(@NotNull Map<Long, TabMark> map) {
    }
}