package com.tpln.audiovisual.ui.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J<\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J4\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualFollowReadActivity;", "Lcom/tpln/audiovisual/ui/activity/AudioVisualFollowReadPActivity;", "()V", "mEvaluationEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "initEngine", "", "resCachePath", "", "handlingStartInit", "Lkotlin/Function0;", "handlingInitSuccess", "handlingInitFailed", "releaseEngine", "removeEngine", "startEvaluation", "content", "bIsReading", "", "bookId", "currentIndex", "", "textTime", "", "stopEvaluationWithOutResult", "stopEvaluationWithResult", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视听跟读页", path = "/audiovisual/follow_read")
/* compiled from: AudioVisualFollowReadActivity.kt */
public final class AudioVisualFollowReadActivity extends AudioVisualFollowReadPActivity {
    @NotNull
    private TPXsEngineListener mEvaluationEngineListener;

    public void initEngine(@Nullable String str, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function0<Unit> function03) {
    }

    public void releaseEngine() {
    }

    public void removeEngine() {
    }

    public void startEvaluation(@Nullable String str, boolean z, @Nullable String str2, int i, long j) {
    }

    public void stopEvaluationWithOutResult() {
    }

    public void stopEvaluationWithResult() {
    }
}