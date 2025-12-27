package com.tpln.enbook.base.global;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/tpln/enbook/base/global/EnBookConstants;", "", "()V", "kefPhoneCN", "", "getKefPhoneCN", "()Ljava/lang/String;", "kefPhoneTW", "getKefPhoneTW", "kefTimeCN", "getKefTimeCN", "kefTimeTW", "getKefTimeTW", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnBookConstants.kt */
public final class EnBookConstants {
    @NotNull
    public static final EnBookConstants INSTANCE = new EnBookConstants();
    @NotNull
    private static final String kefPhoneCN = "(010)-52527739";
    @NotNull
    private static final String kefPhoneTW = "02-23036122";
    @NotNull
    private static final String kefTimeCN = "09:00-21:30";
    @NotNull
    private static final String kefTimeTW = "09:00-18:00";

    private EnBookConstants() {
    }

    @NotNull
    public final String getKefPhoneCN() {
        return null;
    }

    @NotNull
    public final String getKefPhoneTW() {
        return null;
    }

    @NotNull
    public final String getKefTimeCN() {
        return null;
    }

    @NotNull
    public final String getKefTimeTW() {
        return null;
    }
}