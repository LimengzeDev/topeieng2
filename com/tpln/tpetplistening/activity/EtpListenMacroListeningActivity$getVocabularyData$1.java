package com.tpln.tpetplistening.activity;

import com.tpln.tpetplistening.dialog.EtpListenMacroVocabularyMarkDialog.MarkState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "jsonStr", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: EtpListenMacroListeningActivity.kt */
final class EtpListenMacroListeningActivity$getVocabularyData$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ boolean $isFistLoad;
    final /* synthetic */ ObjectRef<List<String>> $mvocabularyList;
    final /* synthetic */ Function1<List<String>, Unit> $onSuccess;
    final /* synthetic */ EtpListenMacroListeningActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: EtpListenMacroListeningActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarkState.values().length];
            iArr[MarkState.STATE_0.ordinal()] = 1;
            iArr[MarkState.STATE_1.ordinal()] = 2;
            iArr[MarkState.STATE_2.ordinal()] = 3;
            iArr[MarkState.STATE_3.ordinal()] = 4;
            iArr[MarkState.STATE_4.ordinal()] = 5;
            iArr[MarkState.STATE_5.ordinal()] = 6;
            iArr[MarkState.STATE_6.ordinal()] = 7;
            iArr[MarkState.STATE_7.ordinal()] = 8;
            iArr[MarkState.STATE_8.ordinal()] = 9;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EtpListenMacroListeningActivity$getVocabularyData$1(boolean z, EtpListenMacroListeningActivity etpListenMacroListeningActivity, ObjectRef<List<String>> objectRef, Function1<? super List<String>, Unit> function1) {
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
    public final void invoke(@org.jetbrains.annotations.Nullable java.lang.String r5) {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity$getVocabularyData$1.invoke(java.lang.String):void");
    }
}