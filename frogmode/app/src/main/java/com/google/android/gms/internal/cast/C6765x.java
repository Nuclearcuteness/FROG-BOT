package com.google.android.gms.internal.cast;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p083J5.C1930b;
import p210Y3.C5747d;
import p304j$.util.DesugarCollections;
import p316k1.AbstractC8970b;

/* renamed from: com.google.android.gms.internal.cast.x */
/* loaded from: classes3.dex */
public final class C6765x implements InterfaceC6757v {

    /* renamed from: j */
    public static final C1930b f27185j = new C1930b("ConnectivityMonitor", null);

    /* renamed from: a */
    public final InterfaceExecutorServiceC6631P1 f27186a;

    /* renamed from: c */
    public final ConnectivityManager f27188c;

    /* renamed from: f */
    public boolean f27191f;

    /* renamed from: g */
    public final Context f27192g;

    /* renamed from: h */
    public final Object f27193h = new Object();

    /* renamed from: i */
    public final Set f27194i = Collections.synchronizedSet(new HashSet());

    /* renamed from: d */
    public final Map f27189d = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: e */
    public final List f27190e = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public final C5747d f27187b = new C5747d(this);

    public C6765x(Context context, InterfaceExecutorServiceC6631P1 interfaceExecutorServiceC6631P1) {
        this.f27186a = interfaceExecutorServiceC6631P1;
        this.f27192g = context;
        this.f27188c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6757v
    /* renamed from: a */
    public final void mo11867a() {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        LinkProperties linkProperties;
        f27185j.m3977b("Start monitoring connectivity changes", new Object[0]);
        if (this.f27191f || (connectivityManager = this.f27188c) == null || AbstractC8970b.m15025j(this.f27192g, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return;
        }
        activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
            m12065b(activeNetwork, linkProperties);
        }
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.f27187b);
        this.f27191f = true;
    }

    /* renamed from: b */
    public final void m12065b(Network network, LinkProperties linkProperties) {
        synchronized (this.f27193h) {
            try {
                if (this.f27189d != null && this.f27190e != null) {
                    f27185j.m3977b("a new network is available", new Object[0]);
                    if (this.f27189d.containsKey(network)) {
                        this.f27190e.remove(network);
                    }
                    this.f27189d.put(network, linkProperties);
                    this.f27190e.add(network);
                    m12066c();
                }
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final void m12066c() {
        if (this.f27186a == null) {
            return;
        }
        synchronized (this.f27194i) {
            try {
                Iterator it = this.f27194i.iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    if (!((C6635Q1) this.f27186a).f26874m.isShutdown()) {
                        ((C6635Q1) this.f27186a).execute(new RunnableC6761w(0, this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
