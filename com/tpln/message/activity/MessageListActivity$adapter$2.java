package com.tpln.message.activity;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.tpln.message.databinding.MsgItemMessageListDataBinding;
import com.tpln.message.model.MainMesssageData;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/tpln/message/activity/MessageListActivity$adapter$2$1", "invoke", "()Lcom/tpln/message/activity/MessageListActivity$adapter$2$1;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: MessageListActivity.kt */
final class MessageListActivity$adapter$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ MessageListActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, d2 = {"com/tpln/message/activity/MessageListActivity$adapter$2$1", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/message/model/MainMesssageData;", "Lcom/tpln/message/databinding/MsgItemMessageListDataBinding;", "bindOtherViewIfNeed", "", "binding", "t", "position", "", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MessageListActivity.kt */
    /* renamed from: com.tpln.message.activity.MessageListActivity$adapter$2$1 */
    public static final class AnonymousClass1 extends BaseRVSimpleAdapter<MainMesssageData, MsgItemMessageListDataBinding> {
        final /* synthetic */ MessageListActivity this$0;

        AnonymousClass1(MessageListActivity messageListActivity, int i, AnonymousClass2 anonymousClass2) {
        }

        public static /* synthetic */ void a(MsgItemMessageListDataBinding msgItemMessageListDataBinding) {
        }

        /* renamed from: bindOtherViewIfNeed$lambda-1 */
        private static final void m402bindOtherViewIfNeed$lambda-1(MsgItemMessageListDataBinding msgItemMessageListDataBinding) {
        }

        /* renamed from: bindOtherViewIfNeed$lambda-2 */
        private static final boolean m403bindOtherViewIfNeed$lambda-2(MsgItemMessageListDataBinding msgItemMessageListDataBinding, View view, MotionEvent motionEvent) {
            return false;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public void bindOtherViewIfNeed(@NotNull MsgItemMessageListDataBinding msgItemMessageListDataBinding, @NotNull MainMesssageData mainMesssageData, int i) {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "position", "", "messageData", "Lcom/tpln/message/model/MainMesssageData;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MessageListActivity.kt */
    /* renamed from: com.tpln.message.activity.MessageListActivity$adapter$2$2 */
    static final class AnonymousClass2 extends Lambda implements Function2<Integer, MainMesssageData, Unit> {
        final /* synthetic */ MessageListActivity this$0;

        AnonymousClass2(MessageListActivity messageListActivity) {
        }

        public final void invoke(int i, @NotNull MainMesssageData mainMesssageData) {
        }
    }

    MessageListActivity$adapter$2(MessageListActivity messageListActivity) {
    }

    public final AnonymousClass1 invoke() {
        return null;
    }
}