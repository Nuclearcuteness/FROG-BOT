package p361p2;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.C0047P;
import p003A2.C0105y;
import p037E2.C0727i;
import p037E2.C0734p;
import p037E2.C0737s;
import p037E2.InterfaceC0728j;
import p037E2.InterfaceC0730l;
import p101L5.C2967i;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p225a2.C5872G;
import p320k5.C9091K6;
import p344n2.C10282l;

/* renamed from: p2.c */
/* loaded from: classes3.dex */
public final class C10562c implements InterfaceC0728j {

    /* renamed from: A */
    public static final C9091K6 f44749A = new C9091K6(5);

    /* renamed from: m */
    public final C5179E f44750m;

    /* renamed from: n */
    public final InterfaceC10578s f44751n;

    /* renamed from: o */
    public final C2967i f44752o;

    /* renamed from: r */
    public C0047P f44755r;

    /* renamed from: s */
    public C0734p f44756s;

    /* renamed from: t */
    public Handler f44757t;

    /* renamed from: u */
    public C10282l f44758u;

    /* renamed from: v */
    public C10574o f44759v;

    /* renamed from: w */
    public Uri f44760w;

    /* renamed from: x */
    public C10571l f44761x;

    /* renamed from: y */
    public boolean f44762y;

    /* renamed from: q */
    public final CopyOnWriteArrayList f44754q = new CopyOnWriteArrayList();

    /* renamed from: p */
    public final HashMap f44753p = new HashMap();

    /* renamed from: z */
    public long f44763z = -9223372036854775807L;

    public C10562c(C5179E c5179e, C2967i c2967i, InterfaceC10578s interfaceC10578s) {
        this.f44750m = c5179e;
        this.f44751n = interfaceC10578s;
        this.f44752o = c2967i;
    }

    /* renamed from: a */
    public final C10571l m17082a(boolean z8, Uri uri) {
        HashMap hashMap = this.f44753p;
        C10571l c10571l = ((C10561b) hashMap.get(uri)).f44740p;
        if (c10571l != null && z8) {
            if (!uri.equals(this.f44760w)) {
                List list = this.f44759v.f44857e;
                int i8 = 0;
                while (true) {
                    if (i8 >= list.size()) {
                        break;
                    }
                    if (uri.equals(((C10573n) list.get(i8)).f44849a)) {
                        C10571l c10571l2 = this.f44761x;
                        if (c10571l2 == null || !c10571l2.f44836o) {
                            this.f44760w = uri;
                            C10561b c10561b = (C10561b) hashMap.get(uri);
                            C10571l c10571l3 = c10561b.f44740p;
                            if (c10571l3 == null || !c10571l3.f44836o) {
                                c10561b.m17080e(m17083b(uri));
                            } else {
                                this.f44761x = c10571l3;
                                this.f44758u.m16399z(c10571l3);
                            }
                        }
                    } else {
                        i8++;
                    }
                }
            }
            C10561b c10561b2 = (C10561b) hashMap.get(uri);
            C10571l c10571l4 = c10561b2.f44740p;
            if (!c10561b2.f44747w) {
                c10561b2.f44747w = true;
                if (c10571l4 != null && !c10571l4.f44836o) {
                    c10561b2.m17078c(true);
                }
            }
        }
        return c10571l;
    }

    /* renamed from: b */
    public final Uri m17083b(Uri uri) {
        C10567h c10567h;
        C10571l c10571l = this.f44761x;
        if (c10571l == null || !c10571l.f44843v.f44824e || (c10567h = (C10567h) c10571l.f44841t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c10567h.f44805b));
        int i8 = c10567h.f44806c;
        if (i8 != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i8));
        }
        return buildUpon.build();
    }

    /* renamed from: c */
    public final boolean m17084c(Uri uri) {
        int i8;
        C10561b c10561b = (C10561b) this.f44753p.get(uri);
        if (c10561b.f44740p == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, AbstractC5617G.m9307m0(c10561b.f44740p.f44842u));
        C10571l c10571l = c10561b.f44740p;
        return c10571l.f44836o || (i8 = c10571l.f44825d) == 2 || i8 == 1 || c10561b.f44741q + max > elapsedRealtime;
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: k */
    public final C0727i mo244k(InterfaceC0730l interfaceC0730l, long j8, long j9, IOException iOException, int i8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        long mo5258C = this.f44752o.mo5258C(new C0047P(c0105y, iOException, i8, 3));
        boolean z8 = mo5258C == -9223372036854775807L;
        this.f44755r.m122t(c0105y, c0737s.f2574o, iOException, z8);
        return z8 ? C0734p.f2568r : new C0727i(0, mo5258C, false);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: n */
    public final void mo245n(InterfaceC0730l interfaceC0730l, long j8, long j9) {
        C10574o c10574o;
        C0737s c0737s = (C0737s) interfaceC0730l;
        AbstractC10575p abstractC10575p = (AbstractC10575p) c0737s.f2577r;
        boolean z8 = abstractC10575p instanceof C10571l;
        if (z8) {
            String str = abstractC10575p.f44864a;
            C10574o c10574o2 = C10574o.f44855l;
            Uri parse = Uri.parse(str);
            C4709r c4709r = new C4709r();
            c4709r.f18468a = "0";
            c4709r.f18479l = AbstractC4668T.m7742q("application/x-mpegURL");
            List singletonList = Collections.singletonList(new C10573n(parse, new C4711s(c4709r), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            c10574o = new C10574o("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            c10574o = (C10574o) abstractC10575p;
        }
        this.f44759v = c10574o;
        this.f44760w = ((C10573n) c10574o.f44857e.get(0)).f44849a;
        this.f44754q.add(new C10560a(this));
        List list2 = c10574o.f44856d;
        int size = list2.size();
        for (int i8 = 0; i8 < size; i8++) {
            Uri uri = (Uri) list2.get(i8);
            this.f44753p.put(uri, new C10561b(this, uri));
        }
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        C10561b c10561b = (C10561b) this.f44753p.get(this.f44760w);
        if (z8) {
            c10561b.m17081f((C10571l) abstractC10575p, c0105y);
        } else {
            c10561b.m17078c(false);
        }
        this.f44752o.getClass();
        this.f44755r.m119q(c0105y, 4);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: q */
    public final void mo246q(InterfaceC0730l interfaceC0730l, long j8, long j9, int i8) {
        C0105y c0105y;
        C0737s c0737s = (C0737s) interfaceC0730l;
        if (i8 == 0) {
            long j10 = c0737s.f2572m;
            c0105y = new C0105y(c0737s.f2573n);
        } else {
            long j11 = c0737s.f2572m;
            C5872G c5872g = c0737s.f2575p;
            c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        }
        this.f44755r.m124v(c0105y, c0737s.f2574o, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i8);
    }

    @Override // p037E2.InterfaceC0728j
    /* renamed from: y */
    public final void mo250y(InterfaceC0730l interfaceC0730l, long j8, long j9, boolean z8) {
        C0737s c0737s = (C0737s) interfaceC0730l;
        long j10 = c0737s.f2572m;
        C5872G c5872g = c0737s.f2575p;
        C0105y c0105y = new C0105y(c5872g.f23125o, j9, c5872g.f23124n);
        this.f44752o.getClass();
        this.f44755r.m116n(c0105y, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
