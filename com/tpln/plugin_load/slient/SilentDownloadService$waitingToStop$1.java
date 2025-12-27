package com.tpln.plugin_load.slient;

import com.qihoo360.i.IPluginManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.SilentDownloadService", f = "SilentDownloadService.kt", i = {0}, l = {42, 48}, m = "waitingToStop", n = {"this"}, s = {"L$0"})
/* compiled from: SilentDownloadService.kt */
final class SilentDownloadService$waitingToStop$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SilentDownloadService this$0;

    SilentDownloadService$waitingToStop$1(SilentDownloadService silentDownloadService, Continuation<? super SilentDownloadService$waitingToStop$1> continuation) {
        this.this$0 = silentDownloadService;
        super(continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IPluginManager.PROCESS_AUTO;
        return this.this$0.waitingToStop(this);
    }
}