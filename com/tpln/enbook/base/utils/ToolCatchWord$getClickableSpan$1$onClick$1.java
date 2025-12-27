package com.tpln.enbook.base.utils;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.enbook.base.utils.ToolCatchWord$getClickableSpan$1$onClick$1", f = "ToolCatchWord.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: ToolCatchWord.kt */
final class ToolCatchWord$getClickableSpan$1$onClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    final /* synthetic */ String $sentencesIndex;
    final /* synthetic */ int $start;
    final /* synthetic */ String $text;
    final /* synthetic */ View $widget;
    final /* synthetic */ int $wordIndex;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ToolCatchWord this$0;

    ToolCatchWord$getClickableSpan$1$onClick$1(View view, ToolCatchWord toolCatchWord, int i, String str, int i2, int i3, String str2, Continuation<? super ToolCatchWord$getClickableSpan$1$onClick$1> continuation) {
    }

    public static /* synthetic */ void a(int i, ToolCatchWord toolCatchWord, String str, String str2, int i2, int i3, String str3) {
    }

    /* renamed from: invokeSuspend$lambda-0 */
    private static final void m210invokeSuspend$lambda-0(int i, ToolCatchWord toolCatchWord, String str, String str2, int i2, int i3, String str3) {
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return null;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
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
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
        r10 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.base.utils.ToolCatchWord$getClickableSpan$1$onClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}