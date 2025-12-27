package com.tpln.dailystory.activity;

import android.media.MediaPlayer;
import com.tpln.dailystory.serivce.PlayStoryMP3Service.OnProgressListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\"\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"com/tpln/dailystory/activity/ListenStoryWebViewActivity$connection$1$onServiceConnected$1", "Lcom/tpln/dailystory/serivce/PlayStoryMP3Service$OnProgressListener;", "onBufferingUpdate", "", "percent", "", "duration", "onCompletion", "onError", "mp", "Landroid/media/MediaPlayer;", "what", "extra", "onPrepared", "onProgress", "currentPosition", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ListenStoryWebViewActivity.kt */
public final class ListenStoryWebViewActivity$connection$1$onServiceConnected$1 implements OnProgressListener {
    final /* synthetic */ ListenStoryWebViewActivity this$0;

    ListenStoryWebViewActivity$connection$1$onServiceConnected$1(ListenStoryWebViewActivity listenStoryWebViewActivity) {
    }

    public void onBufferingUpdate(int i, int i2) {
    }

    public void onCompletion() {
    }

    public boolean onError(@Nullable MediaPlayer mediaPlayer, int i, int i2) {
        return;
    }

    public void onPrepared() {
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
    public void onProgress(int r8, int r9) {
        /*
        r7 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.dailystory.activity.ListenStoryWebViewActivity$connection$1$onServiceConnected$1.onProgress(int, int):void");
    }
}