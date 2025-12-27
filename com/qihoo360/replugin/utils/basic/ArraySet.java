package com.qihoo360.replugin.utils.basic;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class ArraySet<E> implements Collection<E>, Set<E> {
    static Object[] e;
    static int f;
    static Object[] g;
    static int h;
    int[] a = ContainerHelpers.a;
    Object[] b = ContainerHelpers.b;
    int c = 0;
    MapCollections<E, E> d;

    private void a(int i) {
        Object[] objArr;
        if (i == 8) {
            synchronized (ArraySet.class) {
                objArr = g;
                if (objArr != null) {
                    this.b = objArr;
                    g = (Object[]) objArr[0];
                    this.a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    h--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (ArraySet.class) {
                objArr = e;
                if (objArr != null) {
                    this.b = objArr;
                    e = (Object[]) objArr[0];
                    this.a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f--;
                    return;
                }
            }
        }
        this.a = new int[i];
        this.b = new Object[i];
    }

    private static void c(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (ArraySet.class) {
                if (h < 10) {
                    objArr[0] = g;
                    objArr[1] = iArr;
                    for (i--; i >= 2; i--) {
                        objArr[i] = null;
                    }
                    g = objArr;
                    h++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (ArraySet.class) {
                if (f < 10) {
                    objArr[0] = e;
                    objArr[1] = iArr;
                    for (i--; i >= 2; i--) {
                        objArr[i] = null;
                    }
                    e = objArr;
                    f++;
                }
            }
        }
    }

    public E g(int i) {
        Object[] objArr = this.b;
        E e = objArr[i];
        int i2 = this.c;
        if (i2 <= 1) {
            c(this.a, objArr, i2);
            this.a = ContainerHelpers.a;
            this.b = ContainerHelpers.b;
            this.c = 0;
        } else {
            int[] iArr = this.a;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                i2--;
                this.c = i2;
                if (i < i2) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i2 - i);
                    Object[] objArr2 = this.b;
                    System.arraycopy(objArr2, i4, objArr2, i, this.c - i);
                }
                this.b[this.c] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                a(i3);
                this.c--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.a, 0, i);
                    System.arraycopy(objArr, 0, this.b, 0, i);
                }
                i2 = this.c;
                if (i < i2) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, this.a, i, i2 - i);
                    System.arraycopy(objArr, i5, this.b, i, this.c - i);
                }
            }
        }
        return e;
    }

    public boolean add(E e) {
        int f;
        int i;
        if (e == null) {
            f = f();
            i = 0;
        } else {
            f = e.hashCode();
            i = f;
            f = e(e, f);
        }
        if (f >= 0) {
            return false;
        }
        f = ~f;
        int i2 = this.c;
        int[] iArr = this.a;
        if (i2 >= iArr.length) {
            int i3 = 4;
            if (i2 >= 8) {
                i3 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i3 = 8;
            }
            Object[] objArr = this.b;
            a(i3);
            int[] iArr2 = this.a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.b, 0, objArr.length);
            }
            c(iArr, objArr, this.c);
        }
        int i4 = this.c;
        if (f < i4) {
            int[] iArr3 = this.a;
            int i5 = f + 1;
            System.arraycopy(iArr3, f, iArr3, i5, i4 - f);
            Object[] objArr2 = this.b;
            System.arraycopy(objArr2, f, objArr2, i5, this.c - f);
        }
        this.a[f] = i;
        this.b[f] = e;
        this.c++;
        return true;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(this.c * 14);
        cancelableCountDownLatch.append('{');
        for (int i = 0; i < this.c; i++) {
            if (i > 0) {
                cancelableCountDownLatch.append(", ");
            }
            ArraySet h = h(i);
            if (h != this) {
                cancelableCountDownLatch.append(h);
            } else {
                cancelableCountDownLatch.append("(this Set)");
            }
        }
        cancelableCountDownLatch.append('}');
        return cancelableCountDownLatch.toString();
    }

    private int e(Object obj, int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int a = ContainerHelpers.a(this.a, i2, i);
        if (a < 0 || obj.equals(this.b[a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.a[i3] == i) {
            if (obj.equals(this.b[i3])) {
                return i3;
            }
            i3++;
        }
        a--;
        while (a >= 0 && this.a[a] == i) {
            if (obj.equals(this.b[a])) {
                return a;
            }
            a--;
        }
        return ~i3;
    }

    private int f() {
        int i = this.c;
        if (i == 0) {
            return -1;
        }
        int a = ContainerHelpers.a(this.a, i, 0);
        if (a < 0 || this.b[a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.a[i2] == 0) {
            if (this.b[i2] == null) {
                return i2;
            }
            i2++;
        }
        a--;
        while (a >= 0 && this.a[a] == 0) {
            if (this.b[a] == null) {
                return a;
            }
            a--;
        }
        return ~i2;
    }

    public void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            Object[] objArr = this.b;
            a(i);
            i = this.c;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.a, 0, i);
                System.arraycopy(objArr, 0, this.b, 0, this.c);
            }
            c(iArr, objArr, this.c);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:? A:{SYNTHETIC, Splitter: B:9:0x0017, ExcHandler: java.lang.NullPointerException (unused java.lang.NullPointerException)} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            int i = 0;
            while (i < this.c) {
                try {
                    if (!set.contains(h(i))) {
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

    public void clear() {
        int i = this.c;
        if (i != 0) {
            c(this.a, this.b, i);
            this.a = ContainerHelpers.a;
            this.b = ContainerHelpers.b;
            this.c = 0;
        }
    }

    public <T> T[] toArray(T[] tArr) {
        Object tArr2;
        if (tArr2.length < this.c) {
            tArr2 = (Object[]) Array.newInstance(tArr2.getClass().getComponentType(), this.c);
        }
        System.arraycopy(this.b, 0, tArr2, 0, this.c);
        int length = tArr2.length;
        int i = this.c;
        if (length > i) {
            tArr2[i] = null;
        }
        return tArr2;
    }

    private MapCollections<E, E> d() {
        if (this.d == null) {
            this.d = new MapCollections<E, E>() {
                protected void a() {
                    ArraySet.this.clear();
                }

                protected boolean b(int i, int i2) {
                    return ArraySet.this.b[i];
                }

                protected Map<E, E> c() {
                    throw new UniqueKeyTreeMap("not a map");
                }

                protected int d() {
                    return ArraySet.this.c;
                }

                protected int e(Object obj) {
                    return ArraySet.this.indexOf(obj);
                }

                protected int f(Object obj) {
                    return ArraySet.this.indexOf(obj);
                }

                protected void g(E e, E e2) {
                    ArraySet.this.add(e);
                }

                protected void h(int i) {
                    ArraySet.this.g(i);
                }

                protected E i(int i, E e) {
                    throw new UniqueKeyTreeMap("not a map");
                }
            };
        }
        return this.d;
    }

    public boolean addAll(Collection<? extends E> collection) {
        b(this.c + collection.size());
        int i = 0;
        for (Object add : collection) {
            i |= add(add);
        }
        return i;
    }

    public boolean containsAll(Collection<?> collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int[] iArr = this.a;
        int i = 0;
        for (int i2 = 0; i2 < this.c; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.c - 1; i >= 0; i--) {
            if (!collection.contains(this.b[i])) {
                g(i);
                z = true;
            }
        }
        return z;
    }

    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        g(indexOf);
        return true;
    }

    public boolean removeAll(Collection<?> collection) {
        int i = 0;
        for (Object remove : collection) {
            i |= remove(remove);
        }
        return i;
    }

    public Object[] toArray() {
        int i = this.c;
        Object[] objArr = new Object[i];
        System.arraycopy(this.b, 0, objArr, 0, i);
        return objArr;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public E h(int i) {
        return this.b[i];
    }

    public int indexOf(Object obj) {
        return obj == null ? f() : e(obj, obj.hashCode());
    }

    public boolean isEmpty() {
        return this.c <= 0;
    }

    public Iterator<E> iterator() {
        return d().m().iterator();
    }

    public int size() {
        return this.c;
    }
}