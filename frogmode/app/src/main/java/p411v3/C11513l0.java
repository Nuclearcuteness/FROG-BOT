package p411v3;

import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p003A2.C0064d0;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4648D;
import p172U1.C4662M;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4724y0;
import p199X1.AbstractC5617G;
import p244c1.AbstractC6453h;
import p270f2.C7154x;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8354n0;
import p335m2.C10127h;
import p379r2.AbstractC10773y;
import p396t3.C11053Y0;

/* renamed from: v3.l0 */
/* loaded from: classes3.dex */
public final class C11513l0 implements InterfaceC11494c {

    /* renamed from: m */
    public final int f48966m;

    /* renamed from: n */
    public final C11534z f48967n;

    /* renamed from: o */
    public final C11512l f48968o;

    /* renamed from: p */
    public final C11501f0 f48969p;

    /* renamed from: q */
    public final C11498e f48970q;

    /* renamed from: r */
    public final C7154x f48971r;

    /* renamed from: s */
    public final C3540c f48972s;

    /* renamed from: t */
    public final C4693j f48973t;

    /* renamed from: u */
    public final LogSessionId f48974u;

    /* renamed from: v */
    public long f48975v;

    /* renamed from: w */
    public final /* synthetic */ C11515m0 f48976w;

    public C11513l0(C11515m0 c11515m0, int i8, C11512l c11512l, C11501f0 c11501f0, C11498e c11498e, C7154x c7154x, C3540c c3540c, C4693j c4693j, LogSessionId logSessionId) {
        this.f48976w = c11515m0;
        this.f48966m = i8;
        this.f48967n = (C11534z) ((C11465A) c11512l.f48961a.get(i8)).f48698a.get(0);
        this.f48968o = c11512l;
        this.f48969p = c11501f0;
        this.f48970q = c11498e;
        this.f48971r = c7154x;
        this.f48972s = c3540c;
        this.f48973t = c4693j;
        this.f48974u = logSessionId;
    }

    /* renamed from: a */
    public final void m18773a(C4711s c4711s) {
        C4711s c4711s2;
        boolean z8;
        int m11102v = AbstractC6453h.m11102v(c4711s.f18564n);
        C11515m0 c11515m0 = this.f48976w;
        AbstractC3489c.m6426F(((AbstractC11491a0) ((SparseArray) c11515m0.f48994m.f164o).get(m11102v)) == null);
        C0064d0 c0064d0 = c11515m0.f48994m;
        SparseArray sparseArray = ((C11509j0) ((ArrayList) c0064d0.f163n).get(this.f48966m)).f48956a;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, m11102v));
        C4711s c4711s3 = (C4711s) sparseArray.get(m11102v);
        String str = c4711s.f18564n;
        boolean m7737l = AbstractC4668T.m7737l(str);
        C10127h c10127h = c11515m0.f48985d;
        C11512l c11512l = this.f48968o;
        if (m7737l) {
            c0064d0.m200E(1, new C11508j(c4711s3, c4711s, this.f48969p, this.f48967n, c11512l.f48963c.f48709a, this.f48970q, c10127h, c11515m0.f48996o, this.f48972s, this.f48974u));
            return;
        }
        if (AbstractC4668T.m7741p(str)) {
            boolean z9 = this.f48969p.f48875d == 1;
            C4689h c4689h = c4711s3.f18538D;
            if (c4689h == null || !c4689h.m7777e()) {
                c4689h = C4689h.f18339h;
            }
            if (z9 && C4689h.m7773g(c4689h)) {
                c4689h = C4689h.f18339h;
            }
            C4709r m7810a = c4711s3.m7810a();
            m7810a.f18456C = c4689h;
            c4711s2 = new C4711s(m7810a);
        } else {
            if (!AbstractC4668T.m7739n(str)) {
                throw C11478N.m18735d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            C4709r m7810a2 = c4711s.m7810a();
            C4689h c4689h2 = c4711s.f18538D;
            if (c4689h2 == null || !c4689h2.m7777e()) {
                c4689h2 = C4689h.f18339h;
            }
            m7810a2.f18456C = c4689h2;
            c4711s2 = new C4711s(m7810a2);
        }
        C4711s c4711s4 = c4711s2;
        C4724y0 c4724y0 = c11512l.f48962b;
        AbstractC8318Q abstractC8318Q = c11512l.f48963c.f48710b;
        C11053Y0 c11053y0 = new C11053Y0(6, this);
        ArrayList arrayList = (ArrayList) c0064d0.f163n;
        if (arrayList.size() >= 2) {
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                if (AbstractC5617G.m9302k(((C11509j0) arrayList.get(i9)).f48956a, 2)) {
                    i8++;
                }
            }
            if (i8 > 1) {
                z8 = true;
                c0064d0.m200E(2, new C11525r0(c11515m0.f48982a, c4711s4, this.f48969p, c4724y0, abstractC8318Q, this.f48971r, c10127h, c11515m0.f48996o, c11053y0, this.f48972s, this.f48973t, c11515m0.f48989h, z8, c11515m0.f49002u, c11515m0.f49003v, this.f48974u));
            }
        }
        z8 = false;
        c0064d0.m200E(2, new C11525r0(c11515m0.f48982a, c4711s4, this.f48969p, c4724y0, abstractC8318Q, this.f48971r, c10127h, c11515m0.f48996o, c11053y0, this.f48972s, this.f48973t, c11515m0.f48989h, z8, c11515m0.f49002u, c11515m0.f49003v, this.f48974u));
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: b */
    public final boolean mo10091b(int i8, C4711s c4711s) {
        boolean m18775e;
        boolean z8;
        int m11102v = AbstractC6453h.m11102v(c4711s.f18564n);
        synchronized (this.f48976w.f48993l) {
            try {
                C0064d0 c0064d0 = this.f48976w.f48994m;
                int i9 = this.f48966m;
                c0064d0.getClass();
                int m11102v2 = AbstractC6453h.m11102v(c4711s.f18564n);
                SparseArray sparseArray = ((C11509j0) ((ArrayList) c0064d0.f163n).get(i9)).f48956a;
                boolean z9 = true;
                AbstractC3489c.m6426F(!AbstractC5617G.m9302k(sparseArray, m11102v2));
                sparseArray.put(m11102v2, c4711s);
                if (this.f48976w.f48994m.m227w()) {
                    C0064d0 c0064d02 = this.f48976w.f48994m;
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) c0064d02.f163n;
                        if (i10 >= arrayList.size()) {
                            break;
                        }
                        SparseArray sparseArray2 = ((C11509j0) arrayList.get(i10)).f48956a;
                        if (AbstractC5617G.m9302k(sparseArray2, 1)) {
                            i11 = 1;
                        }
                        if (sparseArray2.indexOfKey(2) >= 0) {
                            i12 = 1;
                        }
                        i10++;
                    }
                    int i13 = i11 + i12;
                    C11487X c11487x = this.f48976w.f48996o;
                    if (c11487x.f48817n != 2) {
                        AbstractC3489c.m6425E("The track count cannot be changed after adding track formats.", c11487x.f48807d.size() == 0);
                        c11487x.f48822s = i13;
                    }
                    ((AtomicInteger) this.f48972s.f12847q).set(i13);
                }
                m18775e = m18775e(i8, c4711s);
                if (!m18775e && AbstractC6453h.m11102v(c4711s.f18564n) == 2) {
                    C11487X c11487x2 = this.f48976w.f48996o;
                    float m11106z = AbstractC6453h.m11106z(c4711s, this.f48967n.f49116f.f48710b);
                    if (m11106z == 90.0f || m11106z == 180.0f || m11106z == 270.0f) {
                        int round = 360 - Math.round(m11106z);
                        if (c11487x2.f48807d.size() != 0 && c11487x2.f48821r != round) {
                            z8 = false;
                            AbstractC3489c.m6425E("The additional rotation cannot be changed after adding track formats.", z8);
                            c11487x2.f48821r = round;
                        }
                        z8 = true;
                        AbstractC3489c.m6425E("The additional rotation cannot be changed after adding track formats.", z8);
                        c11487x2.f48821r = round;
                    }
                }
                SparseArray sparseArray3 = (SparseArray) this.f48976w.f48994m.f165p;
                if (AbstractC5617G.m9302k(sparseArray3, m11102v)) {
                    if (m18775e != ((Boolean) sparseArray3.get(m11102v)).booleanValue()) {
                        z9 = false;
                    }
                    AbstractC3489c.m6426F(z9);
                } else {
                    sparseArray3.put(m11102v, Boolean.valueOf(m18775e));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m18775e;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:4:0x0005, B:6:0x0010, B:9:0x0015, B:11:0x0037, B:12:0x0045, B:14:0x004f, B:19:0x0062, B:21:0x0066, B:22:0x006d, B:24:0x007d, B:26:0x007f, B:31:0x00a5, B:34:0x00b7, B:36:0x00cf, B:37:0x00da, B:38:0x00e6, B:40:0x00f0, B:42:0x00fe, B:44:0x0100, B:47:0x0103, B:49:0x0113, B:50:0x0123, B:16:0x005e, B:56:0x006a), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:4:0x0005, B:6:0x0010, B:9:0x0015, B:11:0x0037, B:12:0x0045, B:14:0x004f, B:19:0x0062, B:21:0x0066, B:22:0x006d, B:24:0x007d, B:26:0x007f, B:31:0x00a5, B:34:0x00b7, B:36:0x00cf, B:37:0x00da, B:38:0x00e6, B:40:0x00f0, B:42:0x00fe, B:44:0x0100, B:47:0x0103, B:49:0x0113, B:50:0x0123, B:16:0x005e, B:56:0x006a), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103 A[EDGE_INSN: B:46:0x0103->B:47:0x0103 BREAK  A[LOOP:1: B:38:0x00e6->B:44:0x0100], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:4:0x0005, B:6:0x0010, B:9:0x0015, B:11:0x0037, B:12:0x0045, B:14:0x004f, B:19:0x0062, B:21:0x0066, B:22:0x006d, B:24:0x007d, B:26:0x007f, B:31:0x00a5, B:34:0x00b7, B:36:0x00cf, B:37:0x00da, B:38:0x00e6, B:40:0x00f0, B:42:0x00fe, B:44:0x0100, B:47:0x0103, B:49:0x0113, B:50:0x0123, B:16:0x005e, B:56:0x006a), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    @Override // p411v3.InterfaceC11494c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC11489Z mo10092c(C4711s c4711s) {
        boolean z8;
        C0064d0 c0064d0;
        int i8;
        ArrayList arrayList;
        synchronized (this.f48976w.f48993l) {
            try {
                if (!this.f48976w.f48994m.m227w()) {
                    return null;
                }
                final int m11102v = AbstractC6453h.m11102v(c4711s.f18564n);
                SparseArray sparseArray = (SparseArray) this.f48976w.f48994m.f165p;
                AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, m11102v));
                int i9 = 0;
                if (((Boolean) sparseArray.get(m11102v)).booleanValue()) {
                    C0064d0 c0064d02 = this.f48976w.f48994m;
                    AbstractC3489c.m6425E("Primary track can only be queried after all tracks are added.", c0064d02.m227w());
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList2 = (ArrayList) c0064d02.f163n;
                        if (i10 >= arrayList2.size()) {
                            i10 = -1;
                            break;
                        }
                        if (AbstractC5617G.m9302k(((C11509j0) arrayList2.get(i10)).f48956a, m11102v)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 == this.f48966m) {
                        m18773a(c4711s);
                    }
                } else {
                    m18774d(m11102v);
                }
                AbstractC11491a0 abstractC11491a0 = (AbstractC11491a0) ((SparseArray) this.f48976w.f48994m.f164o).get(m11102v);
                if (abstractC11491a0 == null) {
                    return null;
                }
                final InterfaceC11482S mo18706j = abstractC11491a0.mo18706j(this.f48967n, c4711s, this.f48966m);
                InterfaceC11488Y interfaceC11488Y = new InterfaceC11488Y() { // from class: v3.k0
                    @Override // p411v3.InterfaceC11488Y
                    /* renamed from: e */
                    public final void mo18702e(C11534z c11534z, long j8, C4711s c4711s2, boolean z9) {
                        InterfaceC11482S interfaceC11482S = mo18706j;
                        C11513l0 c11513l0 = C11513l0.this;
                        int i11 = m11102v;
                        C11515m0 c11515m0 = c11513l0.f48976w;
                        if (c11515m0.f48984c) {
                            synchronized (c11515m0.f48993l) {
                                try {
                                    boolean z10 = true;
                                    if (((C11509j0) ((ArrayList) c11513l0.f48976w.f48994m.f163n).get(c11513l0.f48966m)).f48956a.size() <= 1 || i11 != 2) {
                                        ((C11465A) c11513l0.f48968o.f48961a.get(c11513l0.f48966m)).getClass();
                                        AbstractC3489c.m6425E("MediaItem duration required for sequence looping could not be extracted.", j8 != -9223372036854775807L);
                                        c11513l0.f48975v += j8;
                                        synchronized (c11513l0.f48976w.f48998q) {
                                            if (z9) {
                                                try {
                                                    c11513l0.f48976w.f49007z--;
                                                } finally {
                                                }
                                            }
                                            C11515m0 c11515m02 = c11513l0.f48976w;
                                            if (c11515m02.f49007z != 0) {
                                                z10 = false;
                                            }
                                            long j9 = c11513l0.f48975v;
                                            long j10 = c11515m02.f49006y;
                                            if (j9 > j10 || z10) {
                                                c11515m02.f49006y = Math.max(j9, j10);
                                                for (int i12 = 0; i12 < c11513l0.f48976w.f48992k.size(); i12++) {
                                                    C11499e0 c11499e0 = (C11499e0) c11513l0.f48976w.f48992k.get(i12);
                                                    long j11 = c11513l0.f48976w.f49006y;
                                                    c11499e0.getClass();
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        interfaceC11482S.mo18702e(c11534z, j8, c4711s2, z9);
                    }
                };
                C11499e0 c11499e0 = (C11499e0) this.f48976w.f48992k.get(this.f48966m);
                c11499e0.getClass();
                if (m11102v != 1 && m11102v != 2) {
                    z8 = false;
                    AbstractC3489c.m6489z(z8);
                    Integer valueOf = Integer.valueOf(m11102v);
                    HashMap hashMap = c11499e0.f48862s;
                    AbstractC3489c.m6489z(hashMap.get(valueOf) != null);
                    hashMap.put(Integer.valueOf(m11102v), interfaceC11488Y);
                    SparseArray sparseArray2 = (SparseArray) this.f48976w.f48994m.f166q;
                    sparseArray2.put(m11102v, Integer.valueOf(AbstractC5617G.m9302k(sparseArray2, m11102v) ? 1 + ((Integer) sparseArray2.get(m11102v)).intValue() : 1));
                    c0064d0 = this.f48976w.f48994m;
                    i8 = 0;
                    while (true) {
                        arrayList = (ArrayList) c0064d0.f163n;
                        if (i9 < arrayList.size()) {
                            break;
                        }
                        if (AbstractC5617G.m9302k(((C11509j0) arrayList.get(i9)).f48956a, m11102v)) {
                            i8++;
                        }
                        i9++;
                    }
                    if (((Integer) ((SparseArray) c0064d0.f166q).get(m11102v)).intValue() == i8) {
                        this.f48976w.m18782g();
                        this.f48976w.f48991j.m9243c(2, abstractC11491a0).m9239b();
                    }
                    return mo18706j;
                }
                z8 = true;
                AbstractC3489c.m6489z(z8);
                Integer valueOf2 = Integer.valueOf(m11102v);
                HashMap hashMap2 = c11499e0.f48862s;
                AbstractC3489c.m6489z(hashMap2.get(valueOf2) != null);
                hashMap2.put(Integer.valueOf(m11102v), interfaceC11488Y);
                SparseArray sparseArray22 = (SparseArray) this.f48976w.f48994m.f166q;
                sparseArray22.put(m11102v, Integer.valueOf(AbstractC5617G.m9302k(sparseArray22, m11102v) ? 1 + ((Integer) sparseArray22.get(m11102v)).intValue() : 1));
                c0064d0 = this.f48976w.f48994m;
                i8 = 0;
                while (true) {
                    arrayList = (ArrayList) c0064d0.f163n;
                    if (i9 < arrayList.size()) {
                    }
                    i9++;
                }
                if (((Integer) ((SparseArray) c0064d0.f166q).get(m11102v)).intValue() == i8) {
                }
                return mo18706j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final void m18774d(int i8) {
        C11515m0 c11515m0 = this.f48976w;
        AbstractC3489c.m6426F(((AbstractC11491a0) ((SparseArray) c11515m0.f48994m.f164o).get(i8)) == null);
        AbstractC8318Q abstractC8318Q = this.f48968o.f48961a;
        int i9 = this.f48966m;
        AbstractC3489c.m6488y("Gaps can not be transmuxed.", !((C11465A) abstractC8318Q.get(i9)).m18690a());
        C0064d0 c0064d0 = c11515m0.f48994m;
        SparseArray sparseArray = ((C11509j0) ((ArrayList) c0064d0.f163n).get(i9)).f48956a;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, i8));
        c0064d0.m200E(i8, new C11470F((C4711s) sparseArray.get(i8), this.f48969p, c11515m0.f48996o, this.f48972s, c11515m0.f48989h));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x015a, code lost:
    
        if (r2.f18026g == false) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162 A[ADDED_TO_REGION] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m18775e(int i8, C4711s c4711s) {
        boolean z8;
        boolean z9;
        String str;
        String str2;
        boolean z10 = true;
        boolean z11 = (i8 & 1) != 0;
        int m11102v = AbstractC6453h.m11102v(c4711s.f18564n);
        if (!z11) {
            return true;
        }
        C11515m0 c11515m0 = this.f48976w;
        if (m11102v == 1) {
            C10127h c10127h = c11515m0.f48985d;
            int i9 = this.f48966m;
            C11501f0 c11501f0 = this.f48969p;
            C11512l c11512l = this.f48968o;
            C11487X c11487x = c11515m0.f48996o;
            if (c11512l.f48961a.size() <= 1) {
                AbstractC8318Q abstractC8318Q = c11512l.f48961a;
                if (((C11465A) abstractC8318Q.get(i9)).f48698a.f35982p <= 1) {
                    boolean z12 = false;
                    int i10 = 0;
                    while (true) {
                        AbstractC8318Q abstractC8318Q2 = c11512l.f48961a;
                        if (i10 >= abstractC8318Q2.size()) {
                            break;
                        }
                        if (((C11465A) abstractC8318Q2.get(i10)).m18690a()) {
                            z12 = true;
                            break;
                        }
                        i10++;
                    }
                    if (!z12 && !c10127h.mo16229d() && (((str2 = c11501f0.f48873b) == null || str2.equals(c4711s.f18564n)) && ((c11501f0.f48873b != null || c11487x.m18742d(c4711s.f18564n)) && ((C11534z) ((C11465A) abstractC8318Q.get(i9)).f48698a.get(0)).f49116f.f48709a.isEmpty() && c11512l.f48963c.f48709a.isEmpty()))) {
                    }
                }
            }
            return true;
        }
        if (m11102v == 2) {
            C10127h c10127h2 = c11515m0.f48985d;
            int i11 = this.f48966m;
            C11501f0 c11501f02 = this.f48969p;
            C11512l c11512l2 = this.f48968o;
            C11487X c11487x2 = c11515m0.f48996o;
            boolean z13 = true;
            if (c11512l2.f48961a.size() <= 1) {
                AbstractC8318Q abstractC8318Q3 = c11512l2.f48961a;
                if (((C11465A) abstractC8318Q3.get(i11)).f48698a.f35982p <= 1) {
                    if (!c10127h2.mo16231g() && c11501f02.f48875d == 0 && (((str = c11501f02.f48874c) == null || str.equals(c4711s.f18564n) || str.equals(AbstractC10773y.m17328b(c4711s))) && ((str != null || c11487x2.m18742d(c4711s.f18564n) || c11487x2.m18742d(AbstractC10773y.m17328b(c4711s))) && c4711s.f18535A == 1.0f))) {
                        C11534z c11534z = (C11534z) ((C11465A) abstractC8318Q3.get(i11)).f48698a.get(0);
                        C8315N c8315n = new C8315N(4);
                        c8315n.m13908e(c11534z.f49116f.f48710b);
                        c8315n.m13908e(c11512l2.f48963c.f48710b);
                        C8354n0 m13918i = c8315n.m13918i();
                        if (m13918i.isEmpty() || AbstractC6453h.m11106z(c4711s, m13918i) != -1.0f) {
                            z13 = false;
                        }
                    }
                    z8 = c11515m0.f49004w;
                    if (!z13) {
                        C4662M c4662m = this.f48967n.f49111a;
                        if (!z8) {
                            C4648D c4648d = c4662m.f18124e;
                            if (c4648d.f18020a > 0) {
                            }
                        }
                        z9 = false;
                        if (z8 && z9) {
                            z10 = false;
                        }
                        AbstractC3489c.m6425E("Transcoding is required for track " + c4711s + " but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", z10);
                        return z9;
                    }
                    z9 = true;
                    if (z8) {
                        z10 = false;
                    }
                    AbstractC3489c.m6425E("Transcoding is required for track " + c4711s + " but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", z10);
                    return z9;
                }
            }
            z13 = true ^ c11512l2.f48964d;
            z8 = c11515m0.f49004w;
            if (!z13) {
            }
            z9 = true;
            if (z8) {
            }
            AbstractC3489c.m6425E("Transcoding is required for track " + c4711s + " but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", z10);
            return z9;
        }
        return false;
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: g */
    public final void mo10096g(int i8) {
        if (i8 <= 0) {
            mo10100i(C11478N.m18732a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.f48976w.f48993l) {
            C0064d0 c0064d0 = this.f48976w.f48994m;
            ((C11509j0) ((ArrayList) c0064d0.f163n).get(this.f48966m)).f48957b = i8;
        }
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: i */
    public final void mo10100i(C11478N c11478n) {
        this.f48976w.m18779d(c11478n);
    }

    @Override // p411v3.InterfaceC11494c
    /* renamed from: h */
    public final void mo10098h(long j8) {
    }
}
