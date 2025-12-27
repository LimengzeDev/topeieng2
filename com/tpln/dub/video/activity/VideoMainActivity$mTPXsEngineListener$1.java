package com.tpln.dub.video.activity;

import com.tpln.xsengine.interfaces.TPXsEngineListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¨\u0006\u0014"}, d2 = {"com/tpln/dub/video/activity/VideoMainActivity$mTPXsEngineListener$1", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "onBegin", "", "onError", "code", "", "msg", "", "onPlayCompleted", "onRecordLengthOut", "onRecordStatus", "status", "", "onResult", "result", "Lcom/tpln/xsengine/WordScoreModel;", "onStop", "onUpdateVolume", "volume", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: VideoMainActivity.kt */
public final class VideoMainActivity$mTPXsEngineListener$1 implements TPXsEngineListener {
    final /* synthetic */ VideoMainActivity this$0;

    VideoMainActivity$mTPXsEngineListener$1(VideoMainActivity videoMainActivity) {
    }

    public void onBegin() {
    }

    public void onError(int i, @NotNull String str) {
    }

    public void onPlayCompleted() {
    }

    public void onRecordLengthOut() {
    }

    public void onRecordStatus(boolean z) {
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
    public void onResult(@org.jetbrains.annotations.NotNull com.tpln.xsengine.WordScoreModel r8) {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dub.video.activity.VideoMainActivity$mTPXsEngineListener$1.onResult(com.tpln.xsengine.WordScoreModel):void");
    }

    public void onStop() {
    }

    public void onUpdateVolume(int i) {
    }
}