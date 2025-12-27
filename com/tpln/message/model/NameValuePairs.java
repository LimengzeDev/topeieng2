package com.tpln.message.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0017J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\u0015HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÑ\u0001\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\bHÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0012\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001a\u0010\u0013\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b+\u0010 R\u001a\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u001e\"\u0004\b,\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0001X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001a\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006Y"}, d2 = {"Lcom/tpln/message/model/NameValuePairs;", "", "goldRewardDetailId", "", "studentId", "goldCountSum", "objectId", "objectType", "", "rewardObjectId", "rewardObjectType", "goldCount", "createTime", "goldType", "rewardContent", "commentContent", "isReceive", "stealCount", "goldNum", "isRead", "teacherGoldRewardId", "", "receiveDay", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIJLjava/lang/Object;)V", "getCommentContent", "()Ljava/lang/String;", "setCommentContent", "(Ljava/lang/String;)V", "getCreateTime", "getGoldCount", "()I", "setGoldCount", "(I)V", "getGoldCountSum", "()Ljava/lang/Object;", "setGoldCountSum", "(Ljava/lang/Object;)V", "getGoldNum", "setGoldNum", "getGoldRewardDetailId", "setGoldRewardDetailId", "getGoldType", "setGoldType", "setRead", "setReceive", "getObjectId", "setObjectId", "getObjectType", "setObjectType", "getReceiveDay", "setReceiveDay", "getRewardContent", "setRewardContent", "getRewardObjectId", "setRewardObjectId", "getRewardObjectType", "setRewardObjectType", "getStealCount", "setStealCount", "getStudentId", "setStudentId", "getTeacherGoldRewardId", "()J", "setTeacherGoldRewardId", "(J)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: NameValuePairs.kt */
public final class NameValuePairs {
    @Nullable
    private String commentContent;
    @Nullable
    private final String createTime;
    private int goldCount;
    @Nullable
    private Object goldCountSum;
    private int goldNum;
    @Nullable
    private String goldRewardDetailId;
    private int goldType;
    private int isRead;
    private int isReceive;
    @Nullable
    private String objectId;
    private int objectType;
    @Nullable
    private Object receiveDay;
    @Nullable
    private String rewardContent;
    @Nullable
    private Object rewardObjectId;
    @Nullable
    private Object rewardObjectType;
    private int stealCount;
    @Nullable
    private String studentId;
    private long teacherGoldRewardId;

    public NameValuePairs(@Nullable String str, @Nullable String str2, @Nullable Object obj, @Nullable String str3, int i, @Nullable Object obj2, @Nullable Object obj3, int i2, @Nullable String str4, int i3, @Nullable String str5, @Nullable String str6, int i4, int i5, int i6, int i7, long j, @Nullable Object obj4) {
    }

    public /* synthetic */ NameValuePairs(String str, String str2, Object obj, String str3, int i, Object obj2, Object obj3, int i2, String str4, int i3, String str5, String str6, int i4, int i5, int i6, int i7, long j, Object obj4, int i8, DefaultConstructorMarker defaultConstructorMarker) {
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

    @Nullable
    public final String component12() {
        return null;
    }

    public final int component13() {
        return 0;
    }

    public final int component14() {
        return 0;
    }

    public final int component15() {
        return 0;
    }

    public final int component16() {
        return 0;
    }

    public final long component17() {
        return 0;
    }

    @Nullable
    public final Object component18() {
        return null;
    }

    @Nullable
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

    public final String component5() {
        return null;
    }

    @Nullable
    public final int component6() {
        return 0;
    }

    @Nullable
    public final int component7() {
        return 0;
    }

    public final int component8() {
        return 0;
    }

    @Nullable
    public final int component9() {
        return 0;
    }

    @NotNull
    public final NameValuePairs copy(@Nullable String str, @Nullable String str2, @Nullable Object obj, @Nullable String str3, int i, @Nullable Object obj2, @Nullable Object obj3, int i2, @Nullable String str4, int i3, @Nullable String str5, @Nullable String str6, int i4, int i5, int i6, int i7, long j, @Nullable Object obj4) {
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        return false;
    }

    @Nullable
    public final String getCommentContent() {
        return null;
    }

    @Nullable
    public final String getCreateTime() {
        return null;
    }

    public final int getGoldCount() {
        return 0;
    }

    @Nullable
    public final Object getGoldCountSum() {
        return null;
    }

    public final int getGoldNum() {
        return 0;
    }

    @Nullable
    public final String getGoldRewardDetailId() {
        return null;
    }

    public final int getGoldType() {
        return 0;
    }

    @Nullable
    public final String getObjectId() {
        return null;
    }

    public final int getObjectType() {
        return 0;
    }

    @Nullable
    public final Object getReceiveDay() {
        return null;
    }

    @Nullable
    public final String getRewardContent() {
        return null;
    }

    @Nullable
    public final Object getRewardObjectId() {
        return null;
    }

    @Nullable
    public final Object getRewardObjectType() {
        return null;
    }

    public final int getStealCount() {
        return 0;
    }

    @Nullable
    public final String getStudentId() {
        return null;
    }

    public final long getTeacherGoldRewardId() {
        return 0;
    }

    public int hashCode() {
        return 0;
    }

    public final int isRead() {
        return 0;
    }

    public final int isReceive() {
        return 0;
    }

    public final void setCommentContent(@Nullable String str) {
    }

    public final void setGoldCount(int i) {
    }

    public final void setGoldCountSum(@Nullable Object obj) {
    }

    public final void setGoldNum(int i) {
    }

    public final void setGoldRewardDetailId(@Nullable String str) {
    }

    public final void setGoldType(int i) {
    }

    public final void setObjectId(@Nullable String str) {
    }

    public final void setObjectType(int i) {
    }

    public final void setRead(int i) {
    }

    public final void setReceive(int i) {
    }

    public final void setReceiveDay(@Nullable Object obj) {
    }

    public final void setRewardContent(@Nullable String str) {
    }

    public final void setRewardObjectId(@Nullable Object obj) {
    }

    public final void setRewardObjectType(@Nullable Object obj) {
    }

    public final void setStealCount(int i) {
    }

    public final void setStudentId(@Nullable String str) {
    }

    public final void setTeacherGoldRewardId(long j) {
    }

    @NotNull
    public String toString() {
        return null;
    }
}