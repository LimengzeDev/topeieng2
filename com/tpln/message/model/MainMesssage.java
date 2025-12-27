package com.tpln.message.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018¨\u0006;"}, d2 = {"Lcom/tpln/message/model/MainMesssage;", "Ljava/io/Serializable;", "title", "", "numCount", "", "messageUrl", "messageContent", "sendTime", "messageSendID", "messageType", "messageReceiveID", "isRead", "imageResId", "themeIcon", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;)V", "getImageResId", "()I", "setImageResId", "(I)V", "setRead", "getMessageContent", "()Ljava/lang/String;", "setMessageContent", "(Ljava/lang/String;)V", "getMessageReceiveID", "setMessageReceiveID", "getMessageSendID", "setMessageSendID", "getMessageType", "setMessageType", "getMessageUrl", "setMessageUrl", "getNumCount", "setNumCount", "getSendTime", "setSendTime", "getThemeIcon", "setThemeIcon", "getTitle", "setTitle", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MainMesssage.kt */
public final class MainMesssage implements Serializable {
    private int imageResId;
    private int isRead;
    @Nullable
    private String messageContent;
    private int messageReceiveID;
    private int messageSendID;
    private int messageType;
    @Nullable
    private String messageUrl;
    private int numCount;
    @Nullable
    private String sendTime;
    @Nullable
    private String themeIcon;
    @Nullable
    private String title;

    public MainMesssage(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, int i3, int i4, int i5, int i6, @Nullable String str5) {
    }

    public /* synthetic */ MainMesssage(String str, int i, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, String str5, int i7, DefaultConstructorMarker defaultConstructorMarker) {
    }

    @Nullable
    public final String component1() {
        return null;
    }

    public final int component10() {
        return 0;
    }

    @Nullable
    public final String component11() {
        return null;
    }

    public final int component2() {
        return 0;
    }

    @Nullable
    public final String component3() {
        return null;
    }

    @Nullable
    public final String component4() {
        return null;
    }

    @Nullable
    public final String component5() {
        return null;
    }

    public final int component6() {
        return 0;
    }

    public final int component7() {
        return 0;
    }

    public final int component8() {
        return 0;
    }

    public final int component9() {
        return 0;
    }

    @NotNull
    public final MainMesssage copy(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, int i3, int i4, int i5, int i6, @Nullable String str5) {
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        return false;
    }

    public final int getImageResId() {
        return 0;
    }

    @Nullable
    public final String getMessageContent() {
        return null;
    }

    public final int getMessageReceiveID() {
        return 0;
    }

    public final int getMessageSendID() {
        return 0;
    }

    public final int getMessageType() {
        return 0;
    }

    @Nullable
    public final String getMessageUrl() {
        return null;
    }

    public final int getNumCount() {
        return 0;
    }

    @Nullable
    public final String getSendTime() {
        return null;
    }

    @Nullable
    public final String getThemeIcon() {
        return null;
    }

    @Nullable
    public final String getTitle() {
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public final int isRead() {
        return 0;
    }

    public final void setImageResId(int i) {
    }

    public final void setMessageContent(@Nullable String str) {
    }

    public final void setMessageReceiveID(int i) {
    }

    public final void setMessageSendID(int i) {
    }

    public final void setMessageType(int i) {
    }

    public final void setMessageUrl(@Nullable String str) {
    }

    public final void setNumCount(int i) {
    }

    public final void setRead(int i) {
    }

    public final void setSendTime(@Nullable String str) {
    }

    public final void setThemeIcon(@Nullable String str) {
    }

    public final void setTitle(@Nullable String str) {
    }

    @NotNull
    public String toString() {
        return null;
    }
}