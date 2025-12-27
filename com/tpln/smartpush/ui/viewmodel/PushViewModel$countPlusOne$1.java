package com.tpln.smartpush.ui.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "requestBody", "Lokhttp3/RequestBody;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.smartpush.ui.viewmodel.PushViewModel$countPlusOne$1", f = "PushViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PushViewModel.kt */
final class PushViewModel$countPlusOne$1 extends SuspendLambda implements Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PushViewModel this$0;

    PushViewModel$countPlusOne$1(PushViewModel pushViewModel, Continuation<? super PushViewModel$countPlusOne$1> continuation) {
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull RequestBody requestBody, @Nullable Continuation<? super Unit> continuation) {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
        r14 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.smartpush.ui.viewmodel.PushViewModel$countPlusOne$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}