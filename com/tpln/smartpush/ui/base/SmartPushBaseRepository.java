package com.tpln.smartpush.ui.base;

import com.tpln.mvvm.repo.BaseRepository;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J(\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¨\u0006\n"}, d2 = {"Lcom/tpln/smartpush/ui/base/SmartPushBaseRepository;", "T", "Lcom/tpln/mvvm/repo/BaseRepository;", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "provideHeaders", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SmartPushBaseRepository.kt */
public class SmartPushBaseRepository<T> extends BaseRepository<T> {
    public SmartPushBaseRepository(@NotNull Class<T> cls) {
    }

    @Nullable
    public HashMap<String, String> provideHeaders() {
        return null;
    }
}