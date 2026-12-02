package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p003A2.C0047P;
import p008B.AbstractC0203L;
import p040E5.AbstractC0898z;
import p083J5.C1930b;
import p095L.C2770w;
import p220Z5.HandlerC5847e;
import p304j$.util.DesugarCollections;
import p436y3.AbstractC12105q;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: com.google.android.gms.internal.cast.m */
/* loaded from: classes3.dex */
public final class C6721m extends AbstractC12105q {

    /* renamed from: f */
    public static final C1930b f27126f = new C1930b("MRDiscoveryCallback", null);

    /* renamed from: e */
    public final C2770w f27131e;

    /* renamed from: c */
    public final Map f27129c = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: d */
    public final LinkedHashSet f27130d = new LinkedHashSet();

    /* renamed from: b */
    public final Set f27128b = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: a */
    public final C6717l f27127a = new C6717l(this);

    public C6721m(Context context) {
        this.f27131e = new C2770w(context, 27);
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: d */
    public final void mo10621d(C12068C c12068c, C12066A c12066a) {
        f27126f.m3977b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        m12018o(c12066a, true);
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: e */
    public final void mo10622e(C12068C c12068c, C12066A c12066a) {
        f27126f.m3977b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        m12018o(c12066a, true);
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: f */
    public final void mo10623f(C12068C c12068c, C12066A c12066a) {
        f27126f.m3977b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        m12018o(c12066a, false);
    }

    /* renamed from: m */
    public final void m12016m() {
        C1930b c1930b = f27126f;
        c1930b.m3977b(AbstractC0203L.m513n("Starting RouteDiscovery with ", this.f27130d.size(), " IDs"), new Object[0]);
        c1930b.m3977b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.f27129c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m12017n();
        } else {
            new HandlerC5847e(Looper.getMainLooper(), 3).post(new RunnableC6709j(this, 1));
        }
    }

    /* renamed from: n */
    public final void m12017n() {
        C2770w c2770w = this.f27131e;
        if (((C12068C) c2770w.f9799o) == null) {
            c2770w.f9799o = C12068C.m19245d((Context) c2770w.f9798n);
        }
        C12068C c12068c = (C12068C) c2770w.f9799o;
        if (c12068c != null) {
            c12068c.m19253j(this);
        }
        synchronized (this.f27130d) {
            try {
                Iterator it = this.f27130d.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    String m1982a = AbstractC0898z.m1982a(str);
                    if (m1982a == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (!arrayList.contains(m1982a)) {
                        arrayList.add(m1982a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    C12104p c12104p = new C12104p(bundle, arrayList);
                    if (((C6713k) this.f27129c.get(str)) == null) {
                        this.f27129c.put(str, new C6713k(c12104p));
                    }
                    f27126f.m3977b("Adding mediaRouter callback for control category " + AbstractC0898z.m1982a(str), new Object[0]);
                    C2770w c2770w2 = this.f27131e;
                    if (((C12068C) c2770w2.f9799o) == null) {
                        c2770w2.f9799o = C12068C.m19245d((Context) c2770w2.f9798n);
                    }
                    ((C12068C) c2770w2.f9799o).m19252a(c12104p, this, 4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f27126f.m3977b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.f27129c.keySet())), new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x018d, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01aa, code lost:
    
        throw r11;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12018o(C12066A c12066a, boolean z8) {
        boolean z9;
        Set m11869l;
        boolean remove;
        C1930b c1930b = f27126f;
        c1930b.m3977b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z8), c12066a);
        synchronized (this.f27129c) {
            try {
                c1930b.m3977b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.f27129c.keySet())), new Object[0]);
                z9 = false;
                for (Map.Entry entry : this.f27129c.entrySet()) {
                    String str = (String) entry.getKey();
                    C6713k c6713k = (C6713k) entry.getValue();
                    if (c12066a.m19231h(c6713k.f27118b)) {
                        if (z8) {
                            C1930b c1930b2 = f27126f;
                            c1930b2.m3977b("Adding/updating route for appId " + str, new Object[0]);
                            remove = c6713k.f27117a.add(c12066a);
                            if (!remove) {
                                Log.w(c1930b2.f6967a, c1930b2.m3979d("Route " + String.valueOf(c12066a) + " already exists for appId " + str, new Object[0]));
                            }
                        } else {
                            C1930b c1930b3 = f27126f;
                            c1930b3.m3977b("Removing route for appId " + str, new Object[0]);
                            remove = c6713k.f27117a.remove(c12066a);
                            if (!remove) {
                                Log.w(c1930b3.f6967a, c1930b3.m3979d("Route " + String.valueOf(c12066a) + " already removed from appId " + str, new Object[0]));
                            }
                        }
                        z9 = remove;
                    }
                }
            } finally {
            }
        }
        if (z9) {
            f27126f.m3977b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.f27128b) {
                try {
                    HashMap hashMap = new HashMap();
                    synchronized (this.f27129c) {
                        for (String str2 : this.f27129c.keySet()) {
                            C6713k c6713k2 = (C6713k) this.f27129c.get(AbstractC6773z.m12079E(str2));
                            if (c6713k2 == null) {
                                int i8 = AbstractC6621N.f26859o;
                                m11869l = C6660X.f26923v;
                            } else {
                                LinkedHashSet linkedHashSet = c6713k2.f27117a;
                                int i9 = AbstractC6621N.f26859o;
                                Object[] array = linkedHashSet.toArray();
                                m11869l = AbstractC6621N.m11869l(array.length, array);
                            }
                            if (!m11869l.isEmpty()) {
                                hashMap.put(str2, m11869l);
                            }
                        }
                    }
                    Set entrySet = hashMap.entrySet();
                    int size = entrySet instanceof Collection ? entrySet.size() : 4;
                    C0047P c0047p = new C0047P(7, (byte) 0);
                    c0047p.f106o = new Object[size + size];
                    c0047p.f105n = 0;
                    c0047p.m103J(entrySet);
                    C6613L c6613l = (C6613L) c0047p.f107p;
                    if (c6613l != null) {
                        throw c6613l.m11835a();
                    }
                    C6656W.m11886e(c0047p.f105n, (Object[]) c0047p.f106o, c0047p);
                    C6613L c6613l2 = (C6613L) c0047p.f107p;
                    if (c6613l2 != null) {
                        throw c6613l2.m11835a();
                    }
                    Iterator it = this.f27128b.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                } finally {
                }
            }
        }
    }
}
