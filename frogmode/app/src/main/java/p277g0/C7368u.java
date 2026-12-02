package p277g0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p050F6.AbstractC1138g;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5672e;
import p214Z.InterfaceC5782c;
import p214Z.InterfaceC5783d;
import p234b0.C6282c;
import p234b0.C6284e;

/* renamed from: g0.u */
/* loaded from: classes3.dex */
public final class C7368u implements InterfaceC7341A, Map, InterfaceC5672e {

    /* renamed from: m */
    public C7367t f30204m;

    /* renamed from: n */
    public final C7362o f30205n;

    /* renamed from: o */
    public final C7362o f30206o;

    /* renamed from: p */
    public final C7362o f30207p;

    public C7368u() {
        C6282c c6282c = C6282c.f25442o;
        C7367t c7367t = new C7367t(c6282c);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C7367t c7367t2 = new C7367t(c6282c);
            c7367t2.f30126a = 1;
            c7367t.f30127b = c7367t2;
        }
        this.f30204m = c7367t;
        this.f30205n = new C7362o(this, 0);
        this.f30206o = new C7362o(this, 1);
        this.f30207p = new C7362o(this, 2);
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f30204m;
    }

    /* renamed from: c */
    public final C7367t m12748c() {
        C7367t c7367t = this.f30204m;
        AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (C7367t) AbstractC7361n.m12731u(c7367t, this);
    }

    @Override // java.util.Map
    public final void clear() {
        AbstractC7354g m12721k;
        C7367t c7367t = this.f30204m;
        AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
        C6282c c6282c = C6282c.f25442o;
        if (c6282c != c7367t2.f30202c) {
            C7367t c7367t3 = this.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, this, m12721k);
                synchronized (AbstractC7369v.f30208a) {
                    c7367t4.f30202c = c6282c;
                    c7367t4.f30203d++;
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m12748c().f30202c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m12748c().f30202c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f30205n;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return m12748c().f30202c.get(obj);
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: h */
    public final /* synthetic */ AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        return null;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((AbstractC1138g) m12748c().f30202c).isEmpty();
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f30204m = (C7367t) abstractC7343C;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f30206o;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        Object put;
        AbstractC7354g m12721k;
        boolean z8;
        do {
            Object obj3 = AbstractC7369v.f30208a;
            synchronized (obj3) {
                C7367t c7367t = this.f30204m;
                AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                interfaceC5783d = c7367t2.f30202c;
                i8 = c7367t2.f30203d;
            }
            AbstractC5444k.m9025e(interfaceC5783d);
            C6284e c6284e = (C6284e) interfaceC5783d.builder();
            put = c6284e.put(obj, obj2);
            InterfaceC5783d mo9607b = c6284e.mo9607b();
            if (AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                break;
            }
            C7367t c7367t3 = this.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, this, m12721k);
                synchronized (obj3) {
                    int i9 = c7367t4.f30203d;
                    if (i9 == i8) {
                        c7367t4.f30202c = mo9607b;
                        c7367t4.f30203d = i9 + 1;
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        AbstractC7354g m12721k;
        boolean z8;
        do {
            Object obj = AbstractC7369v.f30208a;
            synchronized (obj) {
                C7367t c7367t = this.f30204m;
                AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                interfaceC5783d = c7367t2.f30202c;
                i8 = c7367t2.f30203d;
            }
            AbstractC5444k.m9025e(interfaceC5783d);
            C6284e c6284e = (C6284e) interfaceC5783d.builder();
            c6284e.putAll(map);
            InterfaceC5783d mo9607b = c6284e.mo9607b();
            if (AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                return;
            }
            C7367t c7367t3 = this.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, this, m12721k);
                synchronized (obj) {
                    int i9 = c7367t4.f30203d;
                    if (i9 == i8) {
                        c7367t4.f30202c = mo9607b;
                        c7367t4.f30203d = i9 + 1;
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        InterfaceC5783d interfaceC5783d;
        int i8;
        Object remove;
        AbstractC7354g m12721k;
        boolean z8;
        do {
            Object obj2 = AbstractC7369v.f30208a;
            synchronized (obj2) {
                C7367t c7367t = this.f30204m;
                AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C7367t c7367t2 = (C7367t) AbstractC7361n.m12719i(c7367t);
                interfaceC5783d = c7367t2.f30202c;
                i8 = c7367t2.f30203d;
            }
            AbstractC5444k.m9025e(interfaceC5783d);
            InterfaceC5782c builder = interfaceC5783d.builder();
            remove = builder.remove(obj);
            InterfaceC5783d mo9607b = builder.mo9607b();
            if (AbstractC5444k.m9023c(mo9607b, interfaceC5783d)) {
                break;
            }
            C7367t c7367t3 = this.f30204m;
            AbstractC5444k.m9026f(c7367t3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                C7367t c7367t4 = (C7367t) AbstractC7361n.m12734x(c7367t3, this, m12721k);
                synchronized (obj2) {
                    int i9 = c7367t4.f30203d;
                    if (i9 == i8) {
                        c7367t4.f30202c = mo9607b;
                        c7367t4.f30203d = i9 + 1;
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            AbstractC7361n.m12725o(m12721k, this);
        } while (!z8);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        AbstractC1138g abstractC1138g = (AbstractC1138g) m12748c().f30202c;
        abstractC1138g.getClass();
        return ((C6282c) abstractC1138g).f25444n;
    }

    public final String toString() {
        C7367t c7367t = this.f30204m;
        AbstractC5444k.m9026f(c7367t, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((C7367t) AbstractC7361n.m12719i(c7367t)).f30202c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f30207p;
    }
}
