package com.google.android.gms.internal.cast;

import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import p040E5.C0883k;
import p040E5.C0891s;
import p049F5.AbstractC1099g;
import p049F5.InterfaceC1101i;
import p058G5.C1305h;
import p058G5.C1307j;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p283g6.InterfaceC7514b;
import p283g6.InterfaceC7515c;
import p287h1.C7534h;

/* renamed from: com.google.android.gms.internal.cast.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6741r implements InterfaceC7515c, InterfaceC7514b, InterfaceC1101i {

    /* renamed from: m */
    public final /* synthetic */ C6749t f27163m;

    public /* synthetic */ C6741r(C6749t c6749t) {
        this.f27163m = c6749t;
    }

    @Override // p283g6.InterfaceC7514b
    /* renamed from: J */
    public void mo1738J(Exception exc) {
        C6749t c6749t = this.f27163m;
        c6749t.getClass();
        C1930b c1930b = C6749t.f27167i;
        Log.w(c1930b.f6967a, c1930b.m3979d("Fail to store SessionState", new Object[0]), exc);
        c6749t.m12042b(100);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo1068a(AbstractC1099g abstractC1099g, int i8) {
    }

    @Override // p283g6.InterfaceC7515c
    /* renamed from: d */
    public void mo2178d(Object obj) {
        C6749t c6749t = this.f27163m;
        c6749t.f27175h = (C0891s) obj;
        C7534h c7534h = c6749t.f27174g;
        if (c7534h != null) {
            c7534h.m13049a(null);
        }
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: g */
    public void mo1072g(AbstractC1099g abstractC1099g, int i8) {
        C1930b c1930b = C6749t.f27167i;
        c1930b.m3977b("onSessionEnded with error = %d", Integer.valueOf(i8));
        C6749t c6749t = this.f27163m;
        int i9 = c6749t.f27172e;
        if (i9 != 0) {
            if (c6749t.f27175h != null) {
                c1930b.m3977b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(i9), c6749t.f27175h);
                Iterator it = new HashSet(c6749t.f27169b).iterator();
                while (it.hasNext()) {
                    C6686d0 c6686d0 = (C6686d0) it.next();
                    int i10 = c6749t.f27172e;
                    switch (c6686d0.f26977a) {
                        case 0:
                            C6694f0.f27016j.m3977b("onTransferred with type = %d", Integer.valueOf(i10));
                            C6694f0 c6694f0 = (C6694f0) c6686d0.f26978b;
                            c6694f0.m11985c();
                            C6758v0 m11996b = c6694f0.f27019c.m11996b(c6694f0.f27023g);
                            C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
                            m12027m.m11999c();
                            C6742r0.m12036v((C6742r0) m12027m.f27051n, i10);
                            m11996b.m12049e((C6742r0) m12027m.m11997a());
                            c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 231);
                            c6694f0.f27025i = false;
                            c6694f0.f27023g = null;
                            break;
                    }
                }
            } else {
                c1930b.m3977b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            c1930b.m3977b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (c6749t.f27172e == 2) {
            return;
        }
        c6749t.m12043c();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: h */
    public void mo1073h(AbstractC1099g abstractC1099g, String str) {
        C0883k c0883k;
        int i8 = 1;
        C1930b c1930b = C6749t.f27167i;
        C6749t c6749t = this.f27163m;
        c1930b.m3977b("onSessionStarted with transferType = %d", Integer.valueOf(c6749t.f27172e));
        if (c6749t.f27168a.f3887z && c6749t.f27172e == 2) {
            if (c6749t.f27175h == null) {
                c1930b.m3977b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                C1305h m12041a = c6749t.m12041a();
                if (m12041a == null) {
                    c1930b.m3977b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    c1930b.m3977b("resume SessionState to current session", new Object[0]);
                    C0891s c0891s = c6749t.f27175h;
                    if (c0891s != null && (c0883k = c0891s.f3222m) != null) {
                        C1305h.f4506l.m3977b("resume SessionState", new Object[0]);
                        AbstractC3556s.m6541b();
                        if (m12041a.m2776x()) {
                            C1305h.m2753y(new C1307j(m12041a, c0883k, i8));
                        } else {
                            C1305h.m2752s();
                        }
                    }
                }
            }
        }
        c6749t.m12043c();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: i */
    public /* bridge */ /* synthetic */ void mo1074i(AbstractC1099g abstractC1099g, String str) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: o */
    public /* bridge */ /* synthetic */ void mo1076o(AbstractC1099g abstractC1099g) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: p */
    public /* bridge */ /* synthetic */ void mo1077p(AbstractC1099g abstractC1099g, boolean z8) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: r */
    public /* bridge */ /* synthetic */ void mo1078r(AbstractC1099g abstractC1099g, int i8) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: t */
    public /* bridge */ /* synthetic */ void mo1080t(AbstractC1099g abstractC1099g) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: w */
    public /* bridge */ /* synthetic */ void mo1083w(AbstractC1099g abstractC1099g, int i8) {
    }
}
