package com.tpln.speech;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/tpln/speech/TPSpeechFunType;", "", "index", "", "engName", "", "aliasName", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getAliasName", "()Ljava/lang/String;", "getEngName", "getIndex", "()I", "FUN_TYPE_BOOK", "UNKNOWN", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: TPSpeechFunType.kt */
public enum TPSpeechFunType {
    FUN_TYPE_BOOK(0, "study_lsw", "书籍-听说写作"),
    UNKNOWN(-1, "unknown", "未知");
    
    @NotNull
    private final String aliasName;
    @NotNull
    private final String engName;
    private final int index;

    private TPSpeechFunType(int i, String str, String str2) {
        this.index = i;
        this.engName = str;
        this.aliasName = str2;
    }

    @NotNull
    public final String getAliasName() {
        return this.aliasName;
    }

    @NotNull
    public final String getEngName() {
        return this.engName;
    }

    public final int getIndex() {
        return this.index;
    }
}