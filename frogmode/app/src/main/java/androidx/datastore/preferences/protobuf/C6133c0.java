package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: androidx.datastore.preferences.protobuf.c0 */
/* loaded from: classes.dex */
public final class C6133c0 extends AbstractMap {

    /* renamed from: r */
    public static final /* synthetic */ int f24674r = 0;

    /* renamed from: m */
    public List f24675m;

    /* renamed from: n */
    public Map f24676n;

    /* renamed from: o */
    public boolean f24677o;

    /* renamed from: p */
    public volatile C6139f0 f24678p;

    /* renamed from: q */
    public Map f24679q;

    /* renamed from: g */
    public static C6133c0 m10409g() {
        C6133c0 c6133c0 = new C6133c0();
        c6133c0.f24675m = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c6133c0.f24676n = map;
        c6133c0.f24679q = map;
        return c6133c0;
    }

    /* renamed from: a */
    public final int m10410a(Comparable comparable) {
        int i8;
        int size = this.f24675m.size();
        int i9 = size - 1;
        if (i9 >= 0) {
            int compareTo = comparable.compareTo(((C6135d0) this.f24675m.get(i9)).m10417a());
            if (compareTo > 0) {
                i8 = size + 1;
                return -i8;
            }
            if (compareTo == 0) {
                return i9;
            }
        }
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) / 2;
            int compareTo2 = comparable.compareTo(((C6135d0) this.f24675m.get(i11)).m10417a());
            if (compareTo2 < 0) {
                i9 = i11 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i11;
                }
                i10 = i11 + 1;
            }
        }
        i8 = i10 + 1;
        return -i8;
    }

    /* renamed from: c */
    public final void m10411c() {
        if (this.f24677o) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m10411c();
        if (!this.f24675m.isEmpty()) {
            this.f24675m.clear();
        }
        if (this.f24676n.isEmpty()) {
            return;
        }
        this.f24676n.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m10410a(comparable) >= 0 || this.f24676n.containsKey(comparable);
    }

    /* renamed from: d */
    public final Map.Entry m10412d(int i8) {
        return (Map.Entry) this.f24675m.get(i8);
    }

    /* renamed from: e */
    public final Set m10413e() {
        return this.f24676n.isEmpty() ? Collections.EMPTY_SET : this.f24676n.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f24678p == null) {
            this.f24678p = new C6139f0(0, this);
        }
        return this.f24678p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6133c0)) {
            return super.equals(obj);
        }
        C6133c0 c6133c0 = (C6133c0) obj;
        int size = size();
        if (size == c6133c0.size()) {
            int size2 = this.f24675m.size();
            if (size2 != c6133c0.f24675m.size()) {
                return ((AbstractSet) entrySet()).equals(c6133c0.entrySet());
            }
            for (int i8 = 0; i8 < size2; i8++) {
                if (m10412d(i8).equals(c6133c0.m10412d(i8))) {
                }
            }
            if (size2 != size) {
                return this.f24676n.equals(c6133c0.f24676n);
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final SortedMap m10414f() {
        m10411c();
        if (this.f24676n.isEmpty() && !(this.f24676n instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f24676n = treeMap;
            this.f24679q = treeMap.descendingMap();
        }
        return (SortedMap) this.f24676n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int m10410a = m10410a(comparable);
        return m10410a >= 0 ? ((C6135d0) this.f24675m.get(m10410a)).getValue() : this.f24676n.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m10411c();
        int m10410a = m10410a(comparable);
        if (m10410a >= 0) {
            return ((C6135d0) this.f24675m.get(m10410a)).setValue(obj);
        }
        m10411c();
        if (this.f24675m.isEmpty() && !(this.f24675m instanceof ArrayList)) {
            this.f24675m = new ArrayList(16);
        }
        int i8 = -(m10410a + 1);
        if (i8 >= 16) {
            return m10414f().put(comparable, obj);
        }
        if (this.f24675m.size() == 16) {
            C6135d0 c6135d0 = (C6135d0) this.f24675m.remove(15);
            m10414f().put(c6135d0.m10417a(), c6135d0.getValue());
        }
        this.f24675m.add(i8, new C6135d0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f24675m.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += ((C6135d0) this.f24675m.get(i9)).hashCode();
        }
        return this.f24676n.size() > 0 ? this.f24676n.hashCode() + i8 : i8;
    }

    /* renamed from: i */
    public final Object m10416i(int i8) {
        m10411c();
        Object value = ((C6135d0) this.f24675m.remove(i8)).getValue();
        if (!this.f24676n.isEmpty()) {
            Iterator it = m10414f().entrySet().iterator();
            this.f24675m.add(new C6135d0(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m10411c();
        Comparable comparable = (Comparable) obj;
        int m10410a = m10410a(comparable);
        if (m10410a >= 0) {
            return m10416i(m10410a);
        }
        if (this.f24676n.isEmpty()) {
            return null;
        }
        return this.f24676n.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f24676n.size() + this.f24675m.size();
    }
}
