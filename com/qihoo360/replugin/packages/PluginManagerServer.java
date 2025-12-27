package com.qihoo360.replugin.packages;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build.VERSION;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.CertUtils;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.PluginNativeLibsHelper;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginEventCallbacks.InstallResult;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.model.PluginInfoList;
import com.qihoo360.replugin.utils.FileUtils;
import com.qihoo360.replugin.utils.pkg.PackageFilesUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PluginManagerServer {
    private static final byte[] e = new byte[0];
    private static final byte[] f = new byte[0];
    private Context a;
    private PluginInfoList b = new PluginInfoList();
    private Map<String, PluginRunningList> c = new ConcurrentHashMap();
    private IPluginManagerServer d;

    private class Stub extends com.qihoo360.replugin.packages.IPluginManagerServer.Stub {
        public void addToRunningPlugins(String str, int i, String str2) throws RemoteException {
            synchronized (PluginManagerServer.f) {
                PluginManagerServer.this.o(str, i, str2);
            }
        }

        public PluginRunningList getRunningPlugins() throws RemoteException {
            PluginRunningList n;
            synchronized (PluginManagerServer.f) {
                n = PluginManagerServer.this.s();
            }
            return n;
        }

        public String[] getRunningProcessesByPlugin(String str) throws RemoteException {
            String[] e;
            synchronized (PluginManagerServer.f) {
                e = PluginManagerServer.this.t(str);
            }
            return e;
        }

        public PluginInfo install(String str) throws RemoteException {
            PluginInfo g;
            synchronized (PluginManagerServer.f) {
                g = PluginManagerServer.this.w(str);
            }
            return g;
        }

        public boolean isPluginRunning(String str, String str2) throws RemoteException {
            boolean b;
            synchronized (PluginManagerServer.f) {
                b = PluginManagerServer.this.x(str, str2);
            }
            return b;
        }

        public List<PluginInfo> load() throws RemoteException {
            List h;
            synchronized (PluginManagerServer.f) {
                h = PluginManagerServer.this.y();
            }
            return h;
        }

        public List<PluginInfo> preInstallBuiltins(List<PluginInfo> list) throws RemoteException {
            List i;
            synchronized (PluginManagerServer.f) {
                i = PluginManagerServer.this.v(list);
            }
            return i;
        }

        public void syncRunningPlugins(PluginRunningList pluginRunningList) throws RemoteException {
            synchronized (PluginManagerServer.f) {
                PluginManagerServer.this.B(pluginRunningList);
            }
        }

        public boolean uninstall(PluginInfo pluginInfo) throws RemoteException {
            boolean m;
            synchronized (PluginManagerServer.f) {
                m = PluginManagerServer.this.D(pluginInfo);
            }
            return m;
        }

        public List<PluginInfo> updateAll() throws RemoteException {
            List j;
            synchronized (PluginManagerServer.f) {
                j = PluginManagerServer.this.G();
            }
            return j;
        }

        public void updateTP(String str, int i, String str2) throws RemoteException {
            synchronized (PluginManagerServer.f) {
                PluginManagerServer.this.L(str, i, str2);
            }
        }

        public void updateUsed(String str, boolean z) throws RemoteException {
            synchronized (PluginManagerServer.f) {
                PluginManagerServer.this.N(str, z);
            }
        }

        public void updateUsedNew(String str, String str2, int i, boolean z) throws RemoteException {
            synchronized (PluginManagerServer.f) {
                PluginManagerServer.this.M(str, str2, i, z);
            }
        }

        private Stub() {
        }
    }

    private PluginInfo w(String str) {
        boolean f = RePlugin.getConfig().f();
        PackageInfo packageArchiveInfo = this.a.getPackageManager().getPackageArchiveInfo(str, f ? 192 : 128);
        String str2 = "PluginManagerServer";
        if (packageArchiveInfo == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("installLocked: Not a valid apk. path=");
                stringBuilder.append(str);
                PluginProviderHelper.c(str2, stringBuilder.toString());
            }
            RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.READ_PKG_INFO_FAIL);
            return null;
        } else if (f && !O(packageArchiveInfo, str)) {
            return null;
        } else {
            PluginInfo parseFromPackageInfo = PluginInfo.parseFromPackageInfo(packageArchiveInfo, str);
            boolean z = LogDebug.a;
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("installLocked: Info=");
                stringBuilder2.append(parseFromPackageInfo);
                LogDebug.e(str2, stringBuilder2.toString());
            }
            parseFromPackageInfo.setType(10);
            PluginInfo b = MP.b(parseFromPackageInfo.getName(), false);
            if (b != null) {
                if (z) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("installLocked: Has installed plugin. current=");
                    stringBuilder3.append(b);
                    LogDebug.e(str2, stringBuilder3.toString());
                }
                int p = p(parseFromPackageInfo, b);
                if (p < 0) {
                    RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.VERIFY_VER_FAIL);
                    return null;
                } else if (p == 0) {
                    parseFromPackageInfo.setIsPendingCover(true);
                }
            }
            if (q(str, parseFromPackageInfo)) {
                PluginNativeLibsHelper.f(parseFromPackageInfo.getPath(), parseFromPackageInfo.getNativeLibsDir());
                str = ",address=";
                str2 = "nopn";
                StringBuilder stringBuilder4;
                if (b != null) {
                    if (z) {
                        stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("cur exist pinfo,curinfo=");
                        stringBuilder4.append(b);
                        stringBuilder4.append(str);
                        stringBuilder4.append(System.identityHashCode(b));
                        Log.d(str2, stringBuilder4.toString());
                    }
                    J(b, parseFromPackageInfo);
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("updateOrLater,mList.get=");
                    stringBuilder4.append(this.b.e(b.getName()));
                    stringBuilder4.append(str);
                    stringBuilder4.append(System.identityHashCode(this.b.e(b.getName())));
                    Log.d(str2, stringBuilder4.toString());
                } else {
                    if (z) {
                        stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("new install,pinfo=");
                        stringBuilder4.append(parseFromPackageInfo);
                        stringBuilder4.append(str);
                        stringBuilder4.append(System.identityHashCode(parseFromPackageInfo));
                        Log.d(str2, stringBuilder4.toString());
                    }
                    this.b.a(parseFromPackageInfo);
                }
                this.b.j(this.a);
                return parseFromPackageInfo;
            }
            RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.COPY_APK_FAIL);
            return null;
        }
    }

    private void J(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        String str = "PluginManagerServer";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("updateOrLater: Need update. pn=");
            stringBuilder.append(pluginInfo.getName());
            stringBuilder.append("; cur_ver=");
            stringBuilder.append(pluginInfo.getVersion());
            stringBuilder.append("; update_ver=");
            stringBuilder.append(pluginInfo2.getVersion());
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        PluginInfo pendingUpdate = pluginInfo.getPendingUpdate();
        if (pendingUpdate != null) {
            K(pluginInfo, pluginInfo2, pendingUpdate);
            return;
        }
        if (RePlugin.isPluginRunning(pluginInfo.getName())) {
            if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("updateOrLater: Plugin is running. Later. pn=");
                stringBuilder.append(pluginInfo.getName());
                LogDebug.h(str, stringBuilder.toString());
            }
            if (pluginInfo2.getVersion() > pluginInfo.getVersion()) {
                pluginInfo.setPendingUpdate(pluginInfo2);
                pluginInfo.setPendingDelete(null);
                pluginInfo.setPendingCover(null);
                if (z) {
                    LogDebug.h(str, "updateOrLater: Plugin need update high version. clear PendingDelete and PendingCover.");
                }
            } else if (pluginInfo2.getVersion() == pluginInfo.getVersion()) {
                pluginInfo.setPendingCover(pluginInfo2);
                pluginInfo.setPendingDelete(null);
                if (z) {
                    LogDebug.h(str, "updateOrLater: Plugin need update same version. clear PendingDelete.");
                }
            }
            pluginInfo2.setParentInfo(pluginInfo);
        } else {
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("updateOrLater: Not running. Update now! pn=");
                stringBuilder2.append(pluginInfo.getName());
                LogDebug.e(str, stringBuilder2.toString());
            }
            I(pluginInfo, pluginInfo2);
            this.b.b(pluginInfo2);
        }
    }

    private void z(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("move. curPi=");
            stringBuilder.append(pluginInfo.getPath());
            stringBuilder.append("; newPi=");
            stringBuilder.append(pluginInfo2.getPath());
            LogDebug.e("PluginManagerServer", stringBuilder.toString());
        }
        try {
            FileUtils.e(pluginInfo2.getApkFile(), pluginInfo.getApkFile());
            if (pluginInfo2.getDexFile().exists()) {
                FileUtils.e(pluginInfo2.getDexFile(), pluginInfo.getDexFile());
            }
            if (VERSION.SDK_INT < 21) {
                FileUtils.c(pluginInfo2.getExtraOdexDir(), pluginInfo.getExtraOdexDir());
            }
            if (pluginInfo2.getNativeLibsDir().exists()) {
                FileUtils.c(pluginInfo2.getNativeLibsDir(), pluginInfo.getNativeLibsDir());
            }
            try {
                FileUtils.l(pluginInfo2.getApkFile().getParentFile());
            } catch (IOException e) {
                e.printStackTrace();
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            FileUtils.l(pluginInfo2.getApkFile().getParentFile());
        } catch (Throwable th) {
            try {
                FileUtils.l(pluginInfo2.getApkFile().getParentFile());
            } catch (IOException e4) {
                e4.printStackTrace();
            } catch (IllegalArgumentException e5) {
                e5.printStackTrace();
            }
        }
    }

    private int p(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
        String str = "; cur_ver=";
        String str2 = "PluginManagerServer";
        StringBuilder stringBuilder;
        if (pluginInfo.getVersion() == pluginInfo2.getVersion()) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("isSameVersion: same version. inst_ver=");
                stringBuilder.append(pluginInfo.getVersion());
                stringBuilder.append(str);
                stringBuilder.append(pluginInfo2.getVersion());
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return 0;
        } else if (pluginInfo.getVersion() < pluginInfo2.getVersion()) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("checkVersion: Older than current, install fail. pn=");
                stringBuilder.append(pluginInfo2.getName());
                stringBuilder.append("; inst_ver=");
                stringBuilder.append(pluginInfo.getVersion());
                stringBuilder.append(str);
                stringBuilder.append(pluginInfo2.getVersion());
                PluginProviderHelper.c(str2, stringBuilder.toString());
            }
            return -1;
        } else {
            PluginInfo pendingUpdate = pluginInfo2.getPendingUpdate();
            if (pendingUpdate == null || pluginInfo.getVersion() >= pendingUpdate.getVersion()) {
                return 1;
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("checkVersion: Older than updating plugin. Ignore. pn=");
                stringBuilder2.append(pluginInfo2.getName());
                stringBuilder2.append(str);
                stringBuilder2.append(pluginInfo2.getVersion());
                stringBuilder2.append("; old_ver=");
                stringBuilder2.append(pendingUpdate.getVersion());
                stringBuilder2.append("; new_ver=");
                stringBuilder2.append(pluginInfo.getVersion());
                PluginProviderHelper.c(str2, stringBuilder2.toString());
            }
            return -1;
        }
    }

    private boolean H(PluginInfo pluginInfo) {
        String str = "PluginManagerServer";
        StringBuilder stringBuilder;
        if (x(pluginInfo.getName(), null)) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("updateIfNeeded: Plugin is running. pn=");
                stringBuilder.append(pluginInfo.getName());
                LogDebug.h(str, stringBuilder.toString());
            }
            return false;
        } else if (pluginInfo.isNeedUninstall()) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("updateIfNeeded: delete plugin. pn=");
                stringBuilder.append(pluginInfo.getName());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            return E(pluginInfo.getPendingDelete());
        } else if (pluginInfo.isNeedUpdate()) {
            I(pluginInfo, pluginInfo.getPendingUpdate());
            return true;
        } else if (pluginInfo.isNeedCover()) {
            I(pluginInfo, pluginInfo.getPendingCover());
            return true;
        } else {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("updateIfNeeded: Not need to update. pn=");
                stringBuilder.append(pluginInfo.getName());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            return false;
        }
    }

    private void I(PluginInfo pluginInfo, PluginInfo pluginInfo2) {
        boolean isPendingCover = pluginInfo2.getIsPendingCover();
        if (isPendingCover) {
            z(pluginInfo, pluginInfo2);
        } else {
            r(pluginInfo);
        }
        pluginInfo2.setType(11);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("updateNow: Update. pn=");
            stringBuilder.append(pluginInfo.getVersion());
            stringBuilder.append("; cur_ver=");
            stringBuilder.append(pluginInfo.getVersion());
            stringBuilder.append("; update_ver=");
            stringBuilder.append(pluginInfo2.getVersion());
            LogDebug.e("PluginManagerServer", stringBuilder.toString());
        }
        if (isPendingCover) {
            pluginInfo.setPendingCover(null);
            pluginInfo2.setIsPendingCover(false);
            pluginInfo2.setPath(pluginInfo2.getApkFile().getPath());
            return;
        }
        pluginInfo.update(pluginInfo2);
        pluginInfo.setPendingUpdate(null);
    }

    private void K(PluginInfo pluginInfo, PluginInfo pluginInfo2, PluginInfo pluginInfo3) {
        String str = "PluginManagerServer";
        if (pluginInfo3.getVersion() < pluginInfo2.getVersion()) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("updatePendingUpdate: Found newer plugin, replace. pn=");
                stringBuilder.append(pluginInfo.getName());
                stringBuilder.append("; cur_ver=");
                stringBuilder.append(pluginInfo.getVersion());
                stringBuilder.append("; old_ver=");
                stringBuilder.append(pluginInfo3.getVersion());
                stringBuilder.append("; new_ver=");
                stringBuilder.append(pluginInfo2.getVersion());
                LogDebug.e(str, stringBuilder.toString());
            }
            pluginInfo.setPendingUpdate(pluginInfo2);
            pluginInfo2.setParentInfo(pluginInfo);
            try {
                FileUtils.l(new UniqueKeyTreeMap(pluginInfo3.getPath()));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (LogDebug.a) {
            PluginProviderHelper.c(str, "updatePendingUpdate: Older than updating plugin. But...");
        }
    }

    private boolean q(String str, PluginInfo pluginInfo) {
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        File apkFile = pluginInfo.getApkFile();
        if (apkFile.exists()) {
            FileUtils.j(apkFile);
        }
        try {
            if (RePlugin.getConfig().h()) {
                FileUtils.p(uniqueKeyTreeMap, apkFile);
            } else {
                FileUtils.e(uniqueKeyTreeMap, apkFile);
            }
            pluginInfo.setPath(apkFile.getAbsolutePath());
            pluginInfo.setType(11);
            return true;
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("copyOrMoveApk: Copy/Move Failed! src=");
            stringBuilder.append(uniqueKeyTreeMap);
            stringBuilder.append("; dest=");
            stringBuilder.append(apkFile);
            LogRelease.c("PluginManagerServer", stringBuilder.toString(), e);
            return false;
        }
    }

    private void M(String str, String str2, int i, boolean z) {
        PluginInfo b = MP.b(str, false);
        boolean z2 = LogDebug.a;
        String str3 = ",address=";
        String str4 = "nopn";
        if (z2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("prepare to update used  for :");
            stringBuilder.append(str);
            stringBuilder.append(",pi=");
            stringBuilder.append(b);
            stringBuilder.append(str3);
            stringBuilder.append(System.identityHashCode(b));
            Log.d(str4, stringBuilder.toString());
        }
        if (b != null) {
            b.setIsUsed(z);
            b.setPath(str2);
            b.setType(i);
            if (z2) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("plugin in list ,pi=");
                stringBuilder2.append(this.b.e(str));
                stringBuilder2.append(str3);
                stringBuilder2.append(System.identityHashCode(this.b.e(str)));
                Log.d(str4, stringBuilder2.toString());
            }
            this.b.j(this.a);
            PluginInfoUpdater.d(RePluginInternal.b(), str, z);
        }
    }

    private void o(String str, int i, String str2) {
        PluginRunningList pluginRunningList = (PluginRunningList) this.c.get(str);
        if (pluginRunningList == null) {
            pluginRunningList = new PluginRunningList();
            this.c.put(str, pluginRunningList);
        }
        pluginRunningList.e(str, i);
        pluginRunningList.a(str2);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("addToRunningPluginsLocked: Added! pl =");
            stringBuilder.append(pluginRunningList);
            stringBuilder.append("; map=");
            stringBuilder.append(this.c);
            PluginServiceManager.a("PluginManagerServer", stringBuilder.toString());
        }
    }

    private void r(PluginInfo pluginInfo) {
        try {
            FileUtils.l(new UniqueKeyTreeMap(pluginInfo.getPath()));
            FileUtils.l(pluginInfo.getDexFile());
            if (VERSION.SDK_INT < 21) {
                FileUtils.l(pluginInfo.getExtraOdexDir());
            }
            FileUtils.l(pluginInfo.getNativeLibsDir());
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
    }

    private void N(String str, boolean z) {
        PluginInfo b = MP.b(str, false);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("prepare to update used  for :");
            stringBuilder.append(str);
            stringBuilder.append(",pi=");
            stringBuilder.append(b);
            Log.d("nopn", stringBuilder.toString());
        }
        if (b != null) {
            b.setIsUsed(z);
            this.b.j(this.a);
            PluginInfoUpdater.d(RePluginInternal.b(), str, z);
        }
    }

    private boolean O(PackageInfo packageInfo, String str) {
        String str2 = "PluginManagerServer";
        if (CertUtils.a(packageInfo)) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("verifySignature: valid cert:  name=");
                stringBuilder.append(packageInfo);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return true;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("verifySignature: invalid cert:  name=");
            stringBuilder2.append(packageInfo);
            PluginServiceManager.a(str2, stringBuilder2.toString());
        }
        RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.VERIFY_SIGN_FAIL);
        return false;
    }

    private List<PluginInfo> v(List<PluginInfo> list) {
        if (list != null) {
            for (PluginInfo pluginInfo : list) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("installBuiltins, plugin=");
                    stringBuilder.append(pluginInfo);
                    stringBuilder.append(",address=");
                    stringBuilder.append(System.identityHashCode(pluginInfo));
                    Log.d("nopn", stringBuilder.toString());
                }
                this.b.a(pluginInfo);
            }
        }
        this.b.j(this.a);
        return this.b.d();
    }

    public PluginManagerServer(Context context) {
        this.a = context;
        this.d = new Stub();
    }

    private boolean C(PluginInfo pluginInfo) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Is running. Uninstall later! pn=");
            stringBuilder.append(pluginInfo.getName());
            PluginServiceManager.a("PluginManagerServer", stringBuilder.toString());
        }
        PluginInfo b = MP.b(pluginInfo.getName(), false);
        if (b == null) {
            return false;
        }
        b.setPendingDelete(pluginInfo);
        this.b.j(this.a);
        return false;
    }

    private boolean E(PluginInfo pluginInfo) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not running. Uninstall now! pn=");
            stringBuilder.append(pluginInfo.getName());
            LogDebug.e("PluginManagerServer", stringBuilder.toString());
        }
        PackageFilesUtil.a(pluginInfo);
        this.b.i(pluginInfo.getName());
        this.b.j(this.a);
        return true;
    }

    private void F() {
        Iterator it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (H((PluginInfo) it.next())) {
                i++;
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("updateAllIfNeeded: Updated ");
            stringBuilder.append(i);
            stringBuilder.append(" plugins");
            PluginServiceManager.a("PluginManagerServer", stringBuilder.toString());
        }
        if (i > 0) {
            this.b.j(this.a);
        }
    }

    private void L(String str, int i, String str2) {
        PluginInfo b = MP.b(str, false);
        if (b != null) {
            b.setType(i);
            b.setPath(str2);
            this.b.a(b);
            this.b.j(this.a);
        }
    }

    private PluginRunningList s() {
        PluginRunningList pluginRunningList = new PluginRunningList();
        for (PluginRunningList it : this.c.values()) {
            Iterator it2 = it.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!pluginRunningList.d(str)) {
                    pluginRunningList.a(str);
                }
            }
        }
        return pluginRunningList;
    }

    private String t(String str) {
        ArrayList arrayList = new ArrayList();
        for (PluginRunningList pluginRunningList : this.c.values()) {
            if (pluginRunningList.d(str)) {
                arrayList.add(pluginRunningList.b);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private boolean x(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            for (PluginRunningList d : this.c.values()) {
                if (d.d(str)) {
                    return true;
                }
            }
        }
        PluginRunningList pluginRunningList = (PluginRunningList) this.c.get(str2);
        if (pluginRunningList != null && pluginRunningList.d(str)) {
            return true;
        }
        return false;
    }

    public void A(String str) {
        synchronized (e) {
            this.c.remove(str);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onClientProcessKilled: Killed! process=");
                stringBuilder.append(str);
                stringBuilder.append("; remains=");
                stringBuilder.append(this.c);
                PluginServiceManager.a("PluginManagerServer", stringBuilder.toString());
            }
        }
    }

    private void B(PluginRunningList pluginRunningList) {
        this.c.put(pluginRunningList.b, new PluginRunningList(pluginRunningList));
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("syncRunningPluginsLocked: Synced! pl=");
            stringBuilder.append(pluginRunningList);
            stringBuilder.append("; map=");
            stringBuilder.append(this.c);
            PluginServiceManager.a("PluginManagerServer", stringBuilder.toString());
        }
    }

    private boolean D(PluginInfo pluginInfo) {
        if (pluginInfo == null) {
            return false;
        }
        return RePlugin.isPluginRunning(pluginInfo.getName()) ? C(pluginInfo) : E(pluginInfo);
    }

    private List<PluginInfo> G() {
        F();
        return this.b.d();
    }

    private List<PluginInfo> y() {
        return !this.b.h(this.a) ? null : G();
    }

    public IPluginManagerServer u() {
        return this.d;
    }
}