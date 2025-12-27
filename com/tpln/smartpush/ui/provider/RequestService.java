package com.tpln.smartpush.ui.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/tpln/smartpush/ui/provider/RequestService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "getAge", "", "getModuleType", "getPass", "getStudentId", "", "getUseTime", "", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: RequestService.kt */
public interface RequestService extends IProvider {
    int getAge();

    int getModuleType();

    int getPass();

    @NotNull
    String getStudentId();

    long getUseTime();
}