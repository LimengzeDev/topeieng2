package com.qihoo360.replugin.utils.basic;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

abstract class MapCollections<K, V> {
    EntrySet a;
    KeySet b;
    ValuesCollection c;

    final class ArrayIterator<T> implements Iterator<T> {
        final int a;
        int b;
        int c;
        boolean d = false;

        public void remove() {
            if (this.d) {
                int i = this.c - 1;
                this.c = i;
                this.b--;
                this.d = false;
                MapCollections.this.h(i);
                return;
            }
            throw new IllegalStateException();
        }

        ArrayIterator(int i) {
            this.a = i;
            this.b = MapCollections.this.d();
        }

        public T next() {
            boolean b = MapCollections.this.b(this.c, this.a);
            this.c++;
            this.d = true;
            return b;
        }

        public boolean hasNext() {
            return this.c < this.b;
        }
    }

    final class EntrySet implements Set<Entry<K, V>> {
        public boolean contains(Object obj) {
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            int e = MapCollections.this.e(entry.getKey());
            return e < 0 ? false : ContainerHelpers.b(MapCollections.this.b(e, 1), entry.getValue());
        }

        public int hashCode() {
            int i = 0;
            for (int d = MapCollections.this.d() - 1; d >= 0; d--) {
                boolean b = MapCollections.this.b(d, 0);
                boolean b2 = MapCollections.this.b(d, 1);
                i += (!b ? 0 : b.hashCode()) ^ (!b2 ? 0 : b2.hashCode());
            }
            return i;
        }

        public boolean addAll(Collection<? extends Entry<K, V>> collection) {
            int d = MapCollections.this.d();
            for (Entry entry : collection) {
                MapCollections.this.g(entry.getKey(), entry.getValue());
            }
            return d != MapCollections.this.d();
        }

        public boolean containsAll(Collection<?> collection) {
            for (Object contains : collection) {
                if (!contains(contains)) {
                    return false;
                }
            }
            return true;
        }

        EntrySet() {
        }

        public boolean a(Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            a((Entry) obj);
            throw null;
        }

        public void clear() {
            MapCollections.this.a();
        }

        public boolean equals(Object obj) {
            return MapCollections.k(this, obj);
        }

        public boolean isEmpty() {
            return MapCollections.this.d() == 0;
        }

        public Iterator<Entry<K, V>> iterator() {
            return new MapIterator();
        }

        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public int size() {
            return MapCollections.this.d();
        }

        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }
    }

    final class KeySet implements Set<K> {
        public int hashCode() {
            int i = 0;
            for (int d = MapCollections.this.d() - 1; d >= 0; d--) {
                boolean b = MapCollections.this.b(d, 0);
                i += !b ? 0 : b.hashCode();
            }
            return i;
        }

        public boolean remove(Object obj) {
            int e = MapCollections.this.e(obj);
            if (e < 0) {
                return false;
            }
            MapCollections.this.h(e);
            return true;
        }

        KeySet() {
        }

        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            MapCollections.this.a();
        }

        public boolean contains(Object obj) {
            return MapCollections.this.e(obj) >= 0;
        }

        public boolean containsAll(Collection<?> collection) {
            return MapCollections.j(MapCollections.this.c(), collection);
        }

        public boolean equals(Object obj) {
            return MapCollections.k(this, obj);
        }

        public boolean isEmpty() {
            return MapCollections.this.d() == 0;
        }

        public Iterator<K> iterator() {
            return new ArrayIterator(0);
        }

        public boolean removeAll(Collection<?> collection) {
            return MapCollections.o(MapCollections.this.c(), collection);
        }

        public boolean retainAll(Collection<?> collection) {
            return MapCollections.p(MapCollections.this.c(), collection);
        }

        public int size() {
            return MapCollections.this.d();
        }

        public Object[] toArray() {
            return MapCollections.this.q(0);
        }

        public <T> T[] toArray(T[] tArr) {
            return MapCollections.this.r(tArr, 0);
        }
    }

    final class MapIterator implements Iterator<Entry<K, V>>, Entry<K, V> {
        int a;
        int b;
        boolean c = false;

        public final boolean equals(Object obj) {
            if (this.c) {
                boolean z = false;
                if (!(obj instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) obj;
                if (ContainerHelpers.b(entry.getKey(), MapCollections.this.b(this.b, 0)) && ContainerHelpers.b(entry.getValue(), MapCollections.this.b(this.b, 1))) {
                    z = true;
                }
                return z;
            }
            throw new UniqueKeyTreeMap("This container does not support retaining Map.Entry objects");
        }

        public final int hashCode() {
            if (this.c) {
                int i = 0;
                boolean b = MapCollections.this.b(this.b, 0);
                boolean b2 = MapCollections.this.b(this.b, 1);
                int hashCode = !b ? 0 : b.hashCode();
                if (b2) {
                    i = b2.hashCode();
                }
                return hashCode ^ i;
            }
            throw new UniqueKeyTreeMap("This container does not support retaining Map.Entry objects");
        }

        public void remove() {
            if (this.c) {
                MapCollections.this.h(this.b);
                this.b--;
                this.a--;
                this.c = false;
                return;
            }
            throw new IllegalStateException();
        }

        MapIterator() {
            this.a = MapCollections.this.d() - 1;
            this.b = -1;
        }

        public K getKey() {
            if (this.c) {
                return MapCollections.this.b(this.b, 0);
            }
            throw new UniqueKeyTreeMap("This container does not support retaining Map.Entry objects");
        }

        public V getValue() {
            if (this.c) {
                return MapCollections.this.b(this.b, 1);
            }
            throw new UniqueKeyTreeMap("This container does not support retaining Map.Entry objects");
        }

        public V setValue(V v) {
            if (this.c) {
                return MapCollections.this.i(this.b, v);
            }
            throw new UniqueKeyTreeMap("This container does not support retaining Map.Entry objects");
        }

        public Entry<K, V> b() {
            this.b++;
            this.c = true;
            return this;
        }

        public boolean hasNext() {
            return this.b < this.a;
        }

        public /* bridge */ /* synthetic */ Object next() {
            b();
            return this;
        }

        public final String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getKey());
            stringBuilder.append("=");
            stringBuilder.append(getValue());
            return stringBuilder.toString();
        }
    }

    final class ValuesCollection implements Collection<V> {
        public boolean removeAll(Collection<?> collection) {
            int d = MapCollections.this.d();
            int i = 0;
            boolean z = false;
            while (i < d) {
                if (collection.contains(MapCollections.this.b(i, 1))) {
                    MapCollections.this.h(i);
                    i--;
                    d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        public boolean retainAll(Collection<?> collection) {
            int d = MapCollections.this.d();
            int i = 0;
            boolean z = false;
            while (i < d) {
                if (!collection.contains(MapCollections.this.b(i, 1))) {
                    MapCollections.this.h(i);
                    i--;
                    d--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        public boolean containsAll(Collection<?> collection) {
            for (Object contains : collection) {
                if (!contains(contains)) {
                    return false;
                }
            }
            return true;
        }

        public boolean remove(Object obj) {
            int f = MapCollections.this.f(obj);
            if (f < 0) {
                return false;
            }
            MapCollections.this.h(f);
            return true;
        }

        ValuesCollection() {
        }

        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            MapCollections.this.a();
        }

        public boolean contains(Object obj) {
            return MapCollections.this.f(obj) >= 0;
        }

        public boolean isEmpty() {
            return MapCollections.this.d() == 0;
        }

        public Iterator<V> iterator() {
            return new ArrayIterator(1);
        }

        public int size() {
            return MapCollections.this.d();
        }

        public Object[] toArray() {
            return MapCollections.this.q(1);
        }

        public <T> T[] toArray(T[] tArr) {
            return MapCollections.this.r(tArr, 1);
        }
    }

    public static <K, V> boolean p(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public <T> T[] r(T[] tArr, int i) {
        int d = d();
        if (tArr.length < d) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), d);
        }
        for (int i2 = 0; i2 < d; i2++) {
            tArr[i2] = b(i2, i);
        }
        if (tArr.length > d) {
            tArr[d] = null;
        }
        return tArr;
    }

    public static <K, V> boolean o(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        for (Object remove : collection) {
            map.remove(remove);
        }
        return size != map.size();
    }

    public static <K, V> boolean j(Map<K, V> map, Collection<?> collection) {
        for (Object containsKey : collection) {
            if (!map.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:? A:{SYNTHETIC, Splitter: B:6:0x000b, ExcHandler: java.lang.NullPointerException (unused java.lang.NullPointerException)} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> boolean k(Set<T> set, Object obj) {
        boolean z = true;
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() != set2.size() || !set.containsAll(set2)) {
                    z = false;
                }
                return z;
            } catch (NullPointerException unused) {
            }
        }
        return false;
    }

    public Set<Entry<K, V>> l() {
        if (this.a == null) {
            this.a = new EntrySet();
        }
        return this.a;
    }

    public Set<K> m() {
        if (this.b == null) {
            this.b = new KeySet();
        }
        return this.b;
    }

    public Collection<V> n() {
        if (this.c == null) {
            this.c = new ValuesCollection();
        }
        return this.c;
    }

    public Object[] q(int i) {
        int d = d();
        Object[] objArr = new Object[d];
        for (int i2 = 0; i2 < d; i2++) {
            objArr[i2] = b(i2, i);
        }
        return objArr;
    }

    MapCollections() {
    }

    protected abstract void a();

    protected abstract boolean b(int i, int i2);

    protected abstract Map<K, V> c();

    protected abstract int d();

    protected abstract int e(Object obj);

    protected abstract int f(Object obj);

    protected abstract void g(K k, V v);

    protected abstract void h(int i);

    protected abstract V i(int i, V v);
}