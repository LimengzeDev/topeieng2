package com.qihoo360.replugin.utils.basic;

import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.Map;

public class SimpleArrayMap<K, V> {
    static Object[] d;
    static int e;
    static Object[] f;
    static int g;
    int[] a = ContainerHelpers.a;
    Object[] b = ContainerHelpers.b;
    int c = 0;

    private void a(int i) {
        Object[] objArr;
        if (i == 8) {
            synchronized (ArrayMap.class) {
                objArr = f;
                if (objArr != null) {
                    this.b = objArr;
                    f = (Object[]) objArr[0];
                    this.a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    g--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArrayMap.class) {
                objArr = d;
                if (objArr != null) {
                    this.b = objArr;
                    d = (Object[]) objArr[0];
                    this.a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    e--;
                    return;
                }
            }
        }
        this.a = new int[i];
        this.b = new Object[(i << 1)];
    }

    public V i(int i) {
        Object[] objArr = this.b;
        int i2 = i << 1;
        V v = objArr[i2 + 1];
        int i3 = this.c;
        if (i3 <= 1) {
            c(this.a, objArr, i3);
            this.a = ContainerHelpers.a;
            this.b = ContainerHelpers.b;
            this.c = 0;
        } else {
            int[] iArr = this.a;
            int i4 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                int i5;
                i3--;
                this.c = i3;
                if (i < i3) {
                    i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i3 - i);
                    Object[] objArr2 = this.b;
                    System.arraycopy(objArr2, i5 << 1, objArr2, i2, (this.c - i) << 1);
                }
                Object[] objArr3 = this.b;
                i5 = this.c;
                objArr3[i5 << 1] = null;
                objArr3[(i5 << 1) + 1] = null;
            } else {
                if (i3 > 8) {
                    i4 = i3 + (i3 >> 1);
                }
                a(i4);
                this.c--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.a, 0, i);
                    System.arraycopy(objArr, 0, this.b, 0, i2);
                }
                i3 = this.c;
                if (i < i3) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.a, i, i3 - i);
                    System.arraycopy(objArr, i6 << 1, this.b, i2, (this.c - i) << 1);
                }
            }
        }
        return v;
    }

    public V put(K k, V v) {
        int f;
        int i;
        if (k == null) {
            f = f();
            i = 0;
        } else {
            f = k.hashCode();
            i = f;
            f = d(k, f);
        }
        Object[] objArr;
        if (f >= 0) {
            int i2 = (f << 1) + 1;
            objArr = this.b;
            V v2 = objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        f = ~f;
        int i3 = this.c;
        int[] iArr = this.a;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr2 = this.b;
            a(i4);
            int[] iArr2 = this.a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.b, 0, objArr2.length);
            }
            c(iArr, objArr2, this.c);
        }
        int i5 = this.c;
        if (f < i5) {
            int[] iArr3 = this.a;
            int i6 = f + 1;
            System.arraycopy(iArr3, f, iArr3, i6, i5 - f);
            objArr = this.b;
            System.arraycopy(objArr, f << 1, objArr, i6 << 1, (this.c - f) << 1);
        }
        this.a[f] = i;
        objArr = this.b;
        f <<= 1;
        objArr[f] = k;
        objArr[f + 1] = v;
        this.c++;
        return null;
    }

    private static void c(int[] iArr, Object[] objArr, int i) {
        int i2;
        if (iArr.length == 8) {
            synchronized (ArrayMap.class) {
                if (g < 10) {
                    objArr[0] = f;
                    objArr[1] = iArr;
                    for (i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f = objArr;
                    g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArrayMap.class) {
                if (e < 10) {
                    objArr[0] = d;
                    objArr[1] = iArr;
                    for (i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    d = objArr;
                    e++;
                }
            }
        }
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(this.c * 28);
        cancelableCountDownLatch.append('{');
        for (int i = 0; i < this.c; i++) {
            if (i > 0) {
                cancelableCountDownLatch.append(", ");
            }
            SimpleArrayMap h = h(i);
            String str = "(this Map)";
            if (h != this) {
                cancelableCountDownLatch.append(h);
            } else {
                cancelableCountDownLatch.append(str);
            }
            cancelableCountDownLatch.append('=');
            h = k(i);
            if (h != this) {
                cancelableCountDownLatch.append(h);
            } else {
                cancelableCountDownLatch.append(str);
            }
        }
        cancelableCountDownLatch.append('}');
        return cancelableCountDownLatch.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:? A:{SYNTHETIC, Splitter: B:9:0x0017, ExcHandler: java.lang.NullPointerException (unused java.lang.NullPointerException)} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            int i = 0;
            while (i < this.c) {
                try {
                    Object h = h(i);
                    Object k = k(i);
                    Object obj2 = map.get(h);
                    if (k == null) {
                        if (obj2 != null || !map.containsKey(h)) {
                            return false;
                        }
                    } else if (!k.equals(obj2)) {
                        return false;
                    }
                    i++;
                } catch (NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            Object[] objArr = this.b;
            a(i);
            i = this.c;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.a, 0, i);
                System.arraycopy(objArr, 0, this.b, 0, this.c << 1);
            }
            c(iArr, objArr, this.c);
        }
    }

    int d(Object obj, int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.a(this.a, i2, i);
        if (a < 0 || obj.equals(this.b[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.a[i3] == i) {
            if (obj.equals(this.b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        a--;
        while (a >= 0 && this.a[a] == i) {
            if (obj.equals(this.b[a << 1])) {
                return a;
            }
            a--;
        }
        return ~i3;
    }

    int f() {
        int i = this.c;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.a(this.a, i, 0);
        if (a < 0 || this.b[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.a[i2] == 0) {
            if (this.b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        a--;
        while (a >= 0 && this.a[a] == 0) {
            if (this.b[a << 1] == null) {
                return a;
            }
            a--;
        }
        return ~i2;
    }

    public void clear() {
        int i = this.c;
        if (i != 0) {
            c(this.a, this.b, i);
            this.a = ContainerHelpers.a;
            this.b = ContainerHelpers.b;
            this.c = 0;
        }
    }

    public int hashCode() {
        int[] iArr = this.a;
        Object[] objArr = this.b;
        int i = this.c;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    int g(Object obj) {
        int i = this.c * 2;
        Object[] objArr = this.b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
        } else {
            for (int i3 = 1; i3 < i; i3 += 2) {
                if (obj.equals(objArr[i3])) {
                    return i3 >> 1;
                }
            }
        }
        return -1;
    }

    public V get(Object obj) {
        int e = e(obj);
        return e >= 0 ? this.b[(e << 1) + 1] : null;
    }

    public V j(int i, V v) {
        i = (i << 1) + 1;
        Object[] objArr = this.b;
        V v2 = objArr[i];
        objArr[i] = v;
        return v2;
    }

    public V remove(Object obj) {
        int e = e(obj);
        return e >= 0 ? i(e) : null;
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public int e(Object obj) {
        return obj == null ? f() : d(obj, obj.hashCode());
    }

    public K h(int i) {
        return this.b[i << 1];
    }

    public boolean isEmpty() {
        return this.c <= 0;
    }

    public V k(int i) {
        return this.b[(i << 1) + 1];
    }

    public int size() {
        return this.c;
    }
}