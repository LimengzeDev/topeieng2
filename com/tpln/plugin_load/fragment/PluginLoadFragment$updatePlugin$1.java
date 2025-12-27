package com.tpln.plugin_load.fragment;

import com.qihoo360.i.IPluginManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment", f = "PluginLoadFragment.kt", i = {}, l = {269}, m = "updatePlugin", n = {}, s = {})
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$updatePlugin$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PluginLoadFragment this$0;

    PluginLoadFragment$updatePlugin$1(PluginLoadFragment pluginLoadFragment, Continuation<? super PluginLoadFragment$updatePlugin$1> continuation) {
        this.this$0 = pluginLoadFragment;
        super(continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IPluginManager.PROCESS_AUTO;
        return this.this$0.updatePlugin(null, this);
    }
}