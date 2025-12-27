package ai.dui.sdk.log;

import android.content.Context;

public interface Uploader {
    void initialize(Context context, String str, String str2, String str3);

    String upload(SalvageTask salvageTask) throws Exception;
}