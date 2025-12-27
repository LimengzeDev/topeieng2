package com.qihoo360.replugin.packages;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.FileUtils;
import java.io.File;
import java.io.IOException;

public class RePluginInstaller {
    public static File b(Context context, String str) {
        File e = RePlugin.getConfig().e();
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        String str2 = "p-n-";
        if (uniqueKeyTreeMap.getName().startsWith(str2)) {
            return a(uniqueKeyTreeMap, e);
        }
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 128);
        String str3 = "RePluginInstaller";
        StringBuilder stringBuilder;
        if (packageArchiveInfo == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("covertToPnFile: Not a valid apk. path=");
                stringBuilder.append(str);
                PluginProviderHelper.c(str3, stringBuilder.toString());
            }
            return null;
        }
        PluginInfo parseFromPackageInfo = PluginInfo.parseFromPackageInfo(packageArchiveInfo, str);
        if (parseFromPackageInfo == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("covertToPnFile: MetaData Invalid! Are you define com.qihoo360.plugin.name and others? path=");
                stringBuilder.append(str);
                PluginProviderHelper.c(str3, stringBuilder.toString());
            }
            return null;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(parseFromPackageInfo.getName());
        stringBuilder2.append(".jar");
        File file = new File(e, stringBuilder2.toString());
        if (PluginPublishFileGenerator.a(str, file.getAbsolutePath(), parseFromPackageInfo.getLowInterfaceApi(), parseFromPackageInfo.getHighInterfaceApi(), parseFromPackageInfo.getVersion())) {
            return file;
        }
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("covertToPnFile: Write to publish file error! path=");
            stringBuilder.append(str);
            stringBuilder.append("; publish=");
            stringBuilder.append(file.getAbsolutePath());
            PluginProviderHelper.c(str3, stringBuilder.toString());
        }
        return null;
    }

    private static File a(File file, File file2) {
        String str = "RePluginInstaller";
        StringBuilder stringBuilder;
        if (file.getParentFile().equals(file2)) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("copyPnToInstallPathIfNeeded: Already p-n file in install path. Ignore. path=");
                stringBuilder.append(file.getAbsolutePath());
                LogDebug.e(str, stringBuilder.toString());
            }
            return file;
        }
        File file3 = new File(file2, file.getName());
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("copyPnToInstallPathIfNeeded: Already p-n file, copy to install path. src=");
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append("; dest=");
            stringBuilder.append(file3.getAbsolutePath());
            LogDebug.e(str, stringBuilder.toString());
        }
        try {
            FileUtils.e(file, file3);
            return file3;
        } catch (IOException e) {
            if (LogDebug.a) {
                LogDebug.d(str, "copyPnToInstallPathIfNeeded: Copy fail!", e);
            }
            return null;
        }
    }
}