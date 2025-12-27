package s.h.e.l.l;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;

public final class N {
    static boolean la = true;

    /* JADX WARNING: Removed duplicated region for block: B:35:0x006e A:{SYNTHETIC, Splitter: B:35:0x006e} */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x001d A:{Catch:{ Throwable -> 0x0083 }} */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0056 A:{SYNTHETIC, Splitter: B:20:0x0056} */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005b A:{SYNTHETIC, Splitter: B:23:0x005b} */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x001d A:{Catch:{ Throwable -> 0x0083 }} */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006e A:{SYNTHETIC, Splitter: B:35:0x006e} */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0065 A:{SYNTHETIC, Splitter: B:29:0x0065} */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006a A:{SYNTHETIC, Splitter: B:32:0x006a} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static {
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                if (la) {
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            if (la) {
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        try {
            if (la) {
                System.load(new UniqueKeyTreeMap(String.valueOf(S.p)).append("/libexec.so").toString());
                if (S.m) {
                    System.load(new UniqueKeyTreeMap(String.valueOf(S.p)).append("/libexecmain.so").toString());
                }
            } else if (x()) {
                try {
                    System.loadLibrary("exec_x86");
                    if (S.m) {
                        System.loadLibrary("execmain_x86");
                    }
                } catch (Throwable th5) {
                    System.loadLibrary("exec");
                    if (S.m) {
                        System.loadLibrary("execmain");
                    }
                }
            } else {
                System.loadLibrary("exec");
                if (S.m) {
                    System.loadLibrary("execmain");
                }
            }
        } catch (Throwable th6) {
        }
    }

    public static native ClassLoader al(ClassLoader classLoader, ApplicationInfo applicationInfo, String str, String str2);

    public static native byte[] b2b(byte[] bArr, int i);

    public static native boolean l(Application application, String str);

    public static native void m(String str, int i);

    public static native boolean r(Application application, String str);

    public static native boolean ra(Application application, String str);

    public static native void sa(String str, String str2);

    public static boolean x() {
        try {
            String a = S.a();
            if (a != null && a.contains("x86")) {
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }
}