package com.tpln.grindingears.ui.activity;

import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.task.IMedTask;
import com.tpln.grindingears.task.TaskInfo;
import com.tpln.grindingears.task.TaskParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0017\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003XD¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"com/tpln/grindingears/ui/activity/GrindingEarsVideoPlayActivity$initTaskImpl$1", "Lcom/tpln/grindingears/task/IMedTask;", "TAG", "", "isFirstPlay", "", "()Z", "setFirstPlay", "(Z)V", "mtaskInfo", "Lcom/tpln/grindingears/task/TaskInfo;", "fixPlayMode", "", "getTaskParams", "Lcom/tpln/grindingears/task/TaskParams;", "isFinishOnce", "(Ljava/lang/Boolean;)Lcom/tpln/grindingears/task/TaskParams;", "getVideoCacheTime", "", "hideOthers", "init", "taskInfo", "geVideoInfo", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "isFinishedAll", "playStart", "saveVideoCacheTime", "showFinishDialog", "updateFrequency", "videoTrackControl", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GrindingEarsVideoPlayActivity.kt */
public final class GrindingEarsVideoPlayActivity$initTaskImpl$1 implements IMedTask {
    final /* synthetic */ TaskInfo $taskInfo;
    @NotNull
    private final String TAG;
    private boolean isFirstPlay;
    @Nullable
    private TaskInfo mtaskInfo;
    final /* synthetic */ GrindingEarsVideoPlayActivity this$0;

    GrindingEarsVideoPlayActivity$initTaskImpl$1(GrindingEarsVideoPlayActivity grindingEarsVideoPlayActivity, TaskInfo taskInfo) {
    }

    public void fixPlayMode() {
    }

    @NotNull
    public TaskParams getTaskParams(@Nullable Boolean bool) {
        return null;
    }

    public long getVideoCacheTime() {
        return 0;
    }

    public void hideOthers() {
    }

    public void init(@NotNull TaskInfo taskInfo, @NotNull GEVideoInfo gEVideoInfo) {
    }

    public boolean isFinishedAll() {
        return false;
    }

    public final boolean isFirstPlay() {
        return false;
    }

    public void playStart() {
    }

    public void saveVideoCacheTime() {
    }

    public final void setFirstPlay(boolean z) {
    }

    public void showFinishDialog() {
    }

    public void updateFrequency() {
    }

    public void videoTrackControl() {
    }
}