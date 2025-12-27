package com.tpln.dub.seg.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J<\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J4\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/tpln/dub/seg/activity/SegDubHomeActivity;", "Lcom/tpln/dub/seg/activity/SegDubBaseHomeActivity;", "()V", "mEvaluationEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "handlingRecordNoSoundInput", "", "handlingRecordUpdateVolume", "volume", "", "initEngine", "resCachePath", "", "handlingStartInit", "Lkotlin/Function0;", "handlingInitSuccess", "handlingInitFailed", "playAudio", "audioPath", "removeEngine", "startEvaluation", "content", "bIsReading", "", "resId", "currentIndex", "textTime", "", "stopEvaluationWithOutResult", "stopEvaluationWithResult", "stopPlayAudio", "updateScore", "score", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "配音组件i配音片段配音首页", path = "/dub/seg/home")
/* compiled from: SegDubHomeActivity.kt */
public final class SegDubHomeActivity extends SegDubBaseHomeActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private TPXsEngineListener mEvaluationEngineListener;

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void handlingRecordNoSoundInput() {
    }

    public void handlingRecordUpdateVolume(int i) {
    }

    public void initEngine(@Nullable String str, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function0<Unit> function03) {
    }

    public void playAudio(@NotNull String str) {
    }

    public void removeEngine() {
    }

    public void startEvaluation(@Nullable String str, boolean z, @Nullable String str2, int i, long j) {
    }

    public void stopEvaluationWithOutResult() {
    }

    public void stopEvaluationWithResult() {
    }

    public void stopPlayAudio() {
    }

    public void updateScore(int i) {
    }
}