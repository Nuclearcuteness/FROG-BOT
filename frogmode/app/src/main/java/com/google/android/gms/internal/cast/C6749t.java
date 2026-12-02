package com.google.android.gms.internal.cast;

import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p003A2.C0047P;
import p007A7.C0178b;
import p040E5.C0891s;
import p049F5.C1095c;
import p049F5.C1096d;
import p049F5.C1100h;
import p058G5.C1305h;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;
import p287h1.C7534h;
import p287h1.C7537k;

/* renamed from: com.google.android.gms.internal.cast.t */
/* loaded from: classes3.dex */
public final class C6749t {

    /* renamed from: i */
    public static final C1930b f27167i = new C1930b("SessionTransController", null);

    /* renamed from: a */
    public final C1095c f27168a;

    /* renamed from: f */
    public C1100h f27173f;

    /* renamed from: g */
    public C7534h f27174g;

    /* renamed from: h */
    public C0891s f27175h;

    /* renamed from: b */
    public final Set f27169b = Collections.synchronizedSet(new HashSet());

    /* renamed from: e */
    public int f27172e = 0;

    /* renamed from: c */
    public final HandlerC5847e f27170c = new HandlerC5847e(Looper.getMainLooper(), 3);

    /* renamed from: d */
    public final RunnableC6745s f27171d = new RunnableC6745s(this, 0);

    public C6749t(C1095c c1095c) {
        this.f27168a = c1095c;
    }

    /* renamed from: a */
    public final C1305h m12041a() {
        C1100h c1100h = this.f27173f;
        C1930b c1930b = f27167i;
        if (c1100h == null) {
            c1930b.m3977b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        C1096d m2217c = c1100h.m2217c();
        if (m2217c == null) {
            c1930b.m3977b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        AbstractC3556s.m6541b();
        return m2217c.f3896j;
    }

    /* renamed from: b */
    public final void m12042b(int i8) {
        C7534h c7534h = this.f27174g;
        if (c7534h != null) {
            c7534h.f31023d = true;
            C7537k c7537k = c7534h.f31021b;
            if (c7537k != null && c7537k.f31026n.cancel(true)) {
                c7534h.f31020a = null;
                c7534h.f31021b = null;
                c7534h.f31022c = null;
            }
        }
        f27167i.m3977b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.f27172e), Integer.valueOf(i8));
        Iterator it = new HashSet(this.f27169b).iterator();
        while (it.hasNext()) {
            C6686d0 c6686d0 = (C6686d0) it.next();
            int i9 = this.f27172e;
            switch (c6686d0.f26977a) {
                case 0:
                    C6694f0.f27016j.m3977b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(i9), Integer.valueOf(i8));
                    C6694f0 c6694f0 = (C6694f0) c6686d0.f26978b;
                    c6694f0.m11985c();
                    C6758v0 m11996b = c6694f0.f27019c.m11996b(c6694f0.f27023g);
                    C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
                    m12027m.m11999c();
                    C6742r0.m12036v((C6742r0) m12027m.f27051n, i9);
                    m12027m.m11999c();
                    C6742r0.m12037w((C6742r0) m12027m.f27051n, i8);
                    m11996b.m12049e((C6742r0) m12027m.m11997a());
                    c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 232);
                    c6694f0.f27025i = false;
                    break;
                default:
                    C0047P c0047p = new C0047P(11, 8);
                    c0047p.f106o = Integer.valueOf(i8);
                    C0178b c0178b = (C0178b) c6686d0.f26978b;
                    c0047p.f107p = Boolean.valueOf(((BinderC6681c) c0178b.f633n).f26969h == 2);
                    C0178b.m427A(c0178b, new C6676a3(c0047p));
                    break;
            }
        }
        m12043c();
    }

    /* renamed from: c */
    public final void m12043c() {
        HandlerC5847e handlerC5847e = this.f27170c;
        AbstractC3556s.m6544e(handlerC5847e);
        RunnableC6745s runnableC6745s = this.f27171d;
        AbstractC3556s.m6544e(runnableC6745s);
        handlerC5847e.removeCallbacks(runnableC6745s);
        this.f27172e = 0;
        this.f27175h = null;
    }
}
