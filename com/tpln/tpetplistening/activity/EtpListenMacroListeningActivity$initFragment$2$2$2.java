package com.tpln.tpetplistening.activity;

import defpackage.EtpListenConstant$PlayStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "playStatus", "LEtpListenConstant$PlayStatus;", "i", "", "time", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EtpListenMacroListeningActivity.kt */
final class EtpListenMacroListeningActivity$initFragment$2$2$2 extends Lambda implements Function3<EtpListenConstant$PlayStatus, Integer, Long, Unit> {
    final /* synthetic */ EtpListenMacroListeningActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EtpListenMacroListeningActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EtpListenConstant$PlayStatus.values().length];
            iArr[EtpListenConstant$PlayStatus.PLAYING.ordinal()] = 1;
            iArr[EtpListenConstant$PlayStatus.COMPLETION.ordinal()] = 2;
            iArr[EtpListenConstant$PlayStatus.ERROR.ordinal()] = 3;
            iArr[EtpListenConstant$PlayStatus.LAST.ordinal()] = 4;
            iArr[EtpListenConstant$PlayStatus.PAUSE.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EtpListenMacroListeningActivity$initFragment$2$2$2(EtpListenMacroListeningActivity etpListenMacroListeningActivity) {
    }

    public final void invoke(@NotNull EtpListenConstant$PlayStatus etpListenConstant$PlayStatus, int i, long j) {
    }
}