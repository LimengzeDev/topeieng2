package com.tpln.message.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\tH&J\u0012\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\fH&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\tH&J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0012H&J\b\u0010\u0016\u001a\u00020\tH&R\u0018\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/tpln/message/provider/MessageService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "entranceClass", "Ljava/lang/Class;", "getEntranceClass", "()Ljava/lang/Class;", "getGoldRingtone", "", "grabGoldCoins", "", "isMatchJumpDub", "isMatchJump", "", "logOut", "openLoginPath", "isFromOtherApp", "readNun", "readNum", "", "sendRecommend", "showGetGoldFragment", "mNotGetGoldCount", "toLearningCenter", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MessageService.kt */
public interface MessageService extends IProvider {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MessageService.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ void isMatchJumpDub$default(MessageService messageService, boolean z, int i, Object obj) {
        }

        public static /* synthetic */ void openLoginPath$default(MessageService messageService, boolean z, int i, Object obj) {
        }
    }

    @Nullable
    Class<?> getEntranceClass();

    @Nullable
    String getGoldRingtone();

    void grabGoldCoins();

    void isMatchJumpDub(boolean z);

    void logOut();

    void openLoginPath(boolean z);

    void readNun(int i);

    void sendRecommend();

    void showGetGoldFragment(int i);

    void toLearningCenter();
}