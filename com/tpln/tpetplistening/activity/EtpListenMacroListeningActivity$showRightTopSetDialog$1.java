package com.tpln.tpetplistening.activity;

import com.tpln.tpetplistening.bean.EtpListenMacroTimingStopItem;
import com.tpln.tpetplistening.dialog.EtpListenMacroRightTopSetDialog.RightTopSetEnum;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/tpetplistening/dialog/EtpListenMacroRightTopSetDialog$RightTopSetEnum;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EtpListenMacroListeningActivity.kt */
final class EtpListenMacroListeningActivity$showRightTopSetDialog$1 extends Lambda implements Function1<RightTopSetEnum, Unit> {
    final /* synthetic */ EtpListenMacroListeningActivity this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "jsonStr", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EtpListenMacroListeningActivity.kt */
    /* renamed from: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity$showRightTopSetDialog$1$1 */
    static final class AnonymousClass1 extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ EtpListenMacroListeningActivity this$0;

        AnonymousClass1(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
            	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        public final void invoke(@org.jetbrains.annotations.Nullable java.lang.String r4) {
            /*
            r3 = this;
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity.showRightTopSetDialog.1.1.invoke(java.lang.String):void");
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/tpetplistening/bean/EtpListenMacroTimingStopItem;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EtpListenMacroListeningActivity.kt */
    /* renamed from: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity$showRightTopSetDialog$1$3 */
    static final class AnonymousClass3 extends Lambda implements Function1<EtpListenMacroTimingStopItem, Unit> {
        final /* synthetic */ EtpListenMacroListeningActivity this$0;

        AnonymousClass3(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
        }

        public final void invoke(@NotNull EtpListenMacroTimingStopItem etpListenMacroTimingStopItem) {
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EtpListenMacroListeningActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RightTopSetEnum.values().length];
            iArr[RightTopSetEnum.WORD_ANNOTATION.ordinal()] = 1;
            iArr[RightTopSetEnum.TIMING_STOP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EtpListenMacroListeningActivity$showRightTopSetDialog$1(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public final void invoke(@NotNull RightTopSetEnum rightTopSetEnum) {
    }
}