package p277g0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1138g;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5671d;
import p204X6.InterfaceC5673f;
import p214Z.InterfaceC5781b;
import p214Z.InterfaceC5782c;
import p214Z.InterfaceC5783d;

/* renamed from: g0.o */
/* loaded from: classes3.dex */
public final class C7362o implements Set, InterfaceC5673f {

    /* renamed from: m */
    public final C7368u f30195m;

    /* renamed from: n */
    public final /* synthetic */ int f30196n;

    public C7362o(C7368u c7368u, int i8) {
        this.f30196n = i8;
        this.f30195m = c7368u;
    }

    /* renamed from: a */
    private final boolean m12735a(Collection collection) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        boolean z8;
        AbstractC7354g m12721k;
        Collection<Map.Entry> collection2 = collection;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(collection2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        C7368u c7368u = this.f30195m;
        boolean z9 = false;
        do {
            synchronized (AbstractC7369v.f30208a) {
                C7367t c7367t = c7368u.f30204m;
                AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                interfaceC5783d = c7367t2.f30202c;
                i8 = c7367t2.f30203d;
            }
            AbstractC5444k.m9025e(interfaceC5783d);
            InterfaceC5782c builder = interfaceC5783d.builder();
            Iterator it = c7368u.f30205n.iterator();
            while (true) {
                z8 = true;
                if (!((C7373z) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((C7373z) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !AbstractC5444k.m9023c(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    builder.remove(entry2.getKey());
                    z9 = true;
                }
            }
            InterfaceC5783d mo9607b = builder.mo9607b();
            if (AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                break;
            }
            C7367t c7367t3 = c7368u.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, c7368u, m12721k);
                synchronized (AbstractC7369v.f30208a) {
                    int i9 = c7367t4.f30203d;
                    if (i9 == i8) {
                        c7367t4.f30202c = mo9607b;
                        c7367t4.f30203d = i9 + 1;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, c7368u);
        } while (!z8);
        return z9;
    }

    /* renamed from: h */
    private final boolean m12736h(Collection collection) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        boolean z8;
        AbstractC7354g m12721k;
        Set m2337w1 = AbstractC1147p.m2337w1(collection);
        C7368u c7368u = this.f30195m;
        boolean z9 = false;
        do {
            synchronized (AbstractC7369v.f30208a) {
                C7367t c7367t = c7368u.f30204m;
                AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                interfaceC5783d = c7367t2.f30202c;
                i8 = c7367t2.f30203d;
            }
            AbstractC5444k.m9025e(interfaceC5783d);
            InterfaceC5782c builder = interfaceC5783d.builder();
            Iterator it = c7368u.f30205n.iterator();
            while (true) {
                z8 = true;
                if (!((C7373z) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((C7373z) it).next();
                if (!m2337w1.contains(entry.getKey())) {
                    builder.remove(entry.getKey());
                    z9 = true;
                }
            }
            InterfaceC5783d mo9607b = builder.mo9607b();
            if (AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                break;
            }
            C7367t c7367t3 = c7368u.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, c7368u, m12721k);
                synchronized (AbstractC7369v.f30208a) {
                    int i9 = c7367t4.f30203d;
                    if (i9 == i8) {
                        c7367t4.f30202c = mo9607b;
                        c7367t4.f30203d = i9 + 1;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, c7368u);
        } while (!z8);
        return z9;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f30196n) {
            case 0:
                AbstractC7369v.m12749a();
                throw null;
            case 1:
                AbstractC7369v.m12749a();
                throw null;
            default:
                AbstractC7369v.m12749a();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f30196n) {
            case 0:
                AbstractC7369v.m12749a();
                throw null;
            case 1:
                AbstractC7369v.m12749a();
                throw null;
            default:
                AbstractC7369v.m12749a();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f30195m.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f30196n) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof InterfaceC5668a) && !(obj instanceof InterfaceC5671d))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return AbstractC5444k.m9023c(this.f30195m.get(entry.getKey()), entry.getValue());
            case 1:
                return this.f30195m.containsKey(obj);
            default:
                return this.f30195m.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f30196n) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!this.f30195m.containsKey(it2.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!this.f30195m.containsValue(it3.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f30195m.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f30196n) {
            case 0:
                C7368u c7368u = this.f30195m;
                return new C7373z(c7368u, ((InterfaceC5781b) ((AbstractC1138g) c7368u.m12748c().f30202c).entrySet()).iterator(), 0);
            case 1:
                C7368u c7368u2 = this.f30195m;
                return new C7373z(c7368u2, ((InterfaceC5781b) ((AbstractC1138g) c7368u2.m12748c().f30202c).entrySet()).iterator(), 1);
            default:
                C7368u c7368u3 = this.f30195m;
                return new C7373z(c7368u3, ((InterfaceC5781b) ((AbstractC1138g) c7368u3.m12748c().f30202c).entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.f30196n) {
            case 0:
                if ((obj instanceof Map.Entry) && (!(obj instanceof InterfaceC5668a) || (obj instanceof InterfaceC5671d))) {
                    return this.f30195m.remove(((Map.Entry) obj).getKey()) != null;
                }
                return false;
            case 1:
                return this.f30195m.remove(obj) != null;
            default:
                C7368u c7368u = this.f30195m;
                Iterator it = c7368u.f30205n.iterator();
                while (true) {
                    if (((C7373z) it).hasNext()) {
                        obj2 = ((C7373z) it).next();
                        if (AbstractC5444k.m9023c(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry == null) {
                    return false;
                }
                c7368u.remove(entry.getKey());
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        boolean z8;
        boolean z9;
        InterfaceC5783d interfaceC5783d;
        int i8;
        boolean z10;
        AbstractC7354g m12721k;
        switch (this.f30196n) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    while (it.hasNext()) {
                        z8 = this.f30195m.remove(((Map.Entry) it.next()).getKey()) != null || z8;
                    }
                    return z8;
                    break;
                }
                break;
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    while (it2.hasNext()) {
                        z9 = this.f30195m.remove(it2.next()) != null || z9;
                    }
                    return z9;
                    break;
                }
                break;
            default:
                Set m2337w1 = AbstractC1147p.m2337w1(collection);
                C7368u c7368u = this.f30195m;
                boolean z11 = false;
                do {
                    synchronized (AbstractC7369v.f30208a) {
                        C7367t c7367t = c7368u.f30204m;
                        AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                        interfaceC5783d = c7367t2.f30202c;
                        i8 = c7367t2.f30203d;
                    }
                    AbstractC5444k.m9025e(interfaceC5783d);
                    InterfaceC5782c builder = interfaceC5783d.builder();
                    Iterator it3 = c7368u.f30205n.iterator();
                    while (true) {
                        z10 = true;
                        if (!((C7373z) it3).hasNext()) {
                            InterfaceC5783d mo9607b = builder.mo9607b();
                            if (!AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                                C7367t c7367t3 = c7368u.f30204m;
                                AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (AbstractC7361n.f30185b) {
                                    m12721k = AbstractC7361n.m12721k();
                                    C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, c7368u, m12721k);
                                    synchronized (AbstractC7369v.f30208a) {
                                        int i9 = c7367t4.f30203d;
                                        if (i9 == i8) {
                                            c7367t4.f30202c = mo9607b;
                                            c7367t4.f30203d = i9 + 1;
                                        } else {
                                            z10 = false;
                                        }
                                    }
                                }
                                AbstractC7361n.m12725o(m12721k, c7368u);
                            }
                            return z11;
                        }
                        Map.Entry entry = (Map.Entry) ((C7373z) it3).next();
                        if (m2337w1.contains(entry.getValue())) {
                            builder.remove(entry.getKey());
                            z11 = true;
                        }
                    }
                } while (!z10);
                return z11;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        boolean z8;
        AbstractC7354g m12721k;
        switch (this.f30196n) {
            case 0:
                return m12735a(collection);
            case 1:
                return m12736h(collection);
            default:
                Set m2337w1 = AbstractC1147p.m2337w1(collection);
                C7368u c7368u = this.f30195m;
                boolean z9 = false;
                do {
                    synchronized (AbstractC7369v.f30208a) {
                        C7367t c7367t = c7368u.f30204m;
                        AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                        interfaceC5783d = c7367t2.f30202c;
                        i8 = c7367t2.f30203d;
                    }
                    AbstractC5444k.m9025e(interfaceC5783d);
                    InterfaceC5782c builder = interfaceC5783d.builder();
                    Iterator it = c7368u.f30205n.iterator();
                    while (true) {
                        z8 = true;
                        if (!((C7373z) it).hasNext()) {
                            InterfaceC5783d mo9607b = builder.mo9607b();
                            if (!AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                                C7367t c7367t3 = c7368u.f30204m;
                                AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (AbstractC7361n.f30185b) {
                                    m12721k = AbstractC7361n.m12721k();
                                    C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, c7368u, m12721k);
                                    synchronized (AbstractC7369v.f30208a) {
                                        int i9 = c7367t4.f30203d;
                                        if (i9 == i8) {
                                            c7367t4.f30202c = mo9607b;
                                            c7367t4.f30203d = i9 + 1;
                                        } else {
                                            z8 = false;
                                        }
                                    }
                                }
                                AbstractC7361n.m12725o(m12721k, c7368u);
                            }
                            return z9;
                        }
                        Map.Entry entry = (Map.Entry) ((C7373z) it).next();
                        if (!m2337w1.contains(entry.getValue())) {
                            builder.remove(entry.getKey());
                            z9 = true;
                        }
                    }
                } while (!z8);
                return z9;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f30195m.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC5443j.m9020b(this, objArr);
    }
}
