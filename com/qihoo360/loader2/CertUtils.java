package com.qihoo360.loader2;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.qihoo360.loader.utils.StringUtils;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

public class CertUtils {
    public static final ArrayList<String> a = new ArrayList();

    public static final boolean a(PackageInfo packageInfo) {
        String str = "ws001";
        if (packageInfo == null) {
            if (LogDebug.a) {
                PluginServiceManager.a(str, "info is null");
            }
            return false;
        }
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            if (LogDebug.a) {
                PluginServiceManager.a(str, "signatures is null");
            }
            return false;
        }
        int length = signatureArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            String str2;
            String a = StringUtils.a(c(signatureArr[i].toByteArray()));
            Iterator it = a.iterator();
            do {
                str2 = " package=";
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
            } while (!TextUtils.equals(a, (String) it.next()));
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isPluginSignatures: match. ");
                stringBuilder.append(a);
                stringBuilder.append(str2);
                stringBuilder.append(packageInfo.packageName);
                LogDebug.e(str, stringBuilder.toString());
            }
            if (z) {
                i++;
            } else {
                if (LogDebug.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("isPluginSignatures: unknown signature: ");
                    stringBuilder2.append(a);
                    stringBuilder2.append(str2);
                    stringBuilder2.append(packageInfo.packageName);
                    PluginProviderHelper.c(str, stringBuilder2.toString());
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("ibs: us ");
                stringBuilder3.append(a);
                LogRelease.b(str, stringBuilder3.toString());
                return false;
            }
        }
    }

    public static final byte[] b(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest instance = MessageDigest.getInstance("MD5");
        instance.update(bArr, 0, bArr.length);
        return instance.digest();
    }

    public static final byte[] c(byte[] bArr) {
        try {
            return b(bArr);
        } catch (NoSuchAlgorithmException e) {
            if (LogDebug.a) {
                LogDebug.b("ws001", e.getMessage(), e);
            }
            return new byte[0];
        }
    }
}