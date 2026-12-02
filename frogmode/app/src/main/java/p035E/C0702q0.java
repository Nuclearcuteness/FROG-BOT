package p035E;

import android.os.Trace;
import java.util.List;
import p004A3.C0109A;
import p044F0.C1028h0;
import p044F0.InterfaceC1024f0;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p244c1.C6446a;
import p247c4.C6491A;
import p271f3.AbstractC7166j;
import p384s.C10845y;

/* renamed from: E.q0 */
/* loaded from: classes.dex */
public final class C0702q0 implements InterfaceC0674c0 {

    /* renamed from: a */
    public final int f2467a;

    /* renamed from: b */
    public final long f2468b;

    /* renamed from: c */
    public final C0704r0 f2469c;

    /* renamed from: d */
    public InterfaceC1024f0 f2470d;

    /* renamed from: e */
    public boolean f2471e;

    /* renamed from: f */
    public boolean f2472f;

    /* renamed from: g */
    public boolean f2473g;

    /* renamed from: h */
    public C0700p0 f2474h;

    /* renamed from: i */
    public boolean f2475i;

    /* renamed from: j */
    public final /* synthetic */ C6491A f2476j;

    public C0702q0(C6491A c6491a, int i8, long j8, C0704r0 c0704r0) {
        this.f2476j = c6491a;
        this.f2467a = i8;
        this.f2468b = j8;
        this.f2469c = c0704r0;
    }

    @Override // p035E.InterfaceC0674c0
    /* renamed from: a */
    public final void mo1543a() {
        this.f2475i = true;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [V6.c, W6.l] */
    /* renamed from: b */
    public final boolean m1571b(C0669a c0669a) {
        List list;
        C0700p0 c0700p0;
        if (m1572c()) {
            Object mo993d = ((InterfaceC0658O) ((C0656M) this.f2476j.f26214n).f2331b.mo15a()).mo993d(this.f2467a);
            boolean z8 = this.f2470d != null;
            C0704r0 c0704r0 = this.f2469c;
            if (!z8) {
                long m17459c = (mo993d == null || c0704r0.f2480a.m17458b(mo993d) < 0) ? c0704r0.f2482c : c0704r0.f2480a.m17459c(mo993d);
                long m1539a = c0669a.m1539a();
                if ((!this.f2475i || m1539a <= 0) && m17459c >= m1539a) {
                    return true;
                }
                long nanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    m1573d();
                    Trace.endSection();
                    long nanoTime2 = System.nanoTime() - nanoTime;
                    if (mo993d != null) {
                        C10845y c10845y = c0704r0.f2480a;
                        int m17458b = c10845y.m17458b(mo993d);
                        c0704r0.f2480a.m17461e(C0704r0.m1575a(c0704r0, nanoTime2, m17458b >= 0 ? c10845y.f46114c[m17458b] : 0L), mo993d);
                    }
                    c0704r0.f2482c = C0704r0.m1575a(c0704r0, nanoTime2, c0704r0.f2482c);
                } finally {
                }
            }
            if (!this.f2475i) {
                if (!this.f2473g) {
                    if (c0669a.m1539a() <= 0) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        InterfaceC1024f0 interfaceC1024f0 = this.f2470d;
                        if (interfaceC1024f0 == null) {
                            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                        }
                        C5457x c5457x = new C5457x();
                        interfaceC1024f0.mo2068c(new C0109A(5, c5457x));
                        List list2 = (List) c5457x.f22113m;
                        if (list2 != null) {
                            c0700p0 = new C0700p0();
                            c0700p0.f2466e = this;
                            c0700p0.f2464c = list2;
                            c0700p0.f2465d = new List[list2.size()];
                            if (list2.isEmpty()) {
                                throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                            }
                        } else {
                            c0700p0 = null;
                        }
                        this.f2474h = c0700p0;
                        this.f2473g = true;
                    } finally {
                    }
                }
                C0700p0 c0700p02 = this.f2474h;
                if (c0700p02 != null) {
                    List[] listArr = (List[]) c0700p02.f2465d;
                    int i8 = c0700p02.f2462a;
                    List list3 = (List) c0700p02.f2464c;
                    if (i8 < list3.size()) {
                        if (((C0702q0) c0700p02.f2466e).f2472f) {
                            throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:nested");
                        while (c0700p02.f2462a < list3.size()) {
                            try {
                                if (listArr[c0700p02.f2462a] == null) {
                                    if (c0669a.m1539a() <= 0) {
                                        return true;
                                    }
                                    int i9 = c0700p02.f2462a;
                                    C0676d0 c0676d0 = (C0676d0) list3.get(i9);
                                    ?? r11 = c0676d0.f2386a;
                                    if (r11 == 0) {
                                        list = C1157z.f3959m;
                                    } else {
                                        C0672b0 c0672b0 = new C0672b0(c0676d0);
                                        r11.mo350c(c0672b0);
                                        list = c0672b0.f2378a;
                                    }
                                    listArr[i9] = list;
                                }
                                List list4 = listArr[c0700p02.f2462a];
                                AbstractC5444k.m9025e(list4);
                                while (c0700p02.f2463b < list4.size()) {
                                    if (((C0702q0) list4.get(c0700p02.f2463b)).m1571b(c0669a)) {
                                        return true;
                                    }
                                    c0700p02.f2463b++;
                                }
                                c0700p02.f2463b = 0;
                                c0700p02.f2462a++;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
            if (!this.f2471e) {
                long j8 = this.f2468b;
                if (!C6446a.m11064k(j8)) {
                    long m17459c2 = (mo993d == null || c0704r0.f2481b.m17458b(mo993d) < 0) ? c0704r0.f2483d : c0704r0.f2481b.m17459c(mo993d);
                    long m1539a2 = c0669a.m1539a();
                    if ((!this.f2475i || m1539a2 <= 0) && m17459c2 >= m1539a2) {
                        return true;
                    }
                    long nanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        m1574e(j8);
                        Trace.endSection();
                        long nanoTime4 = System.nanoTime() - nanoTime3;
                        if (mo993d != null) {
                            C10845y c10845y2 = c0704r0.f2481b;
                            int m17458b2 = c10845y2.m17458b(mo993d);
                            c0704r0.f2481b.m17461e(C0704r0.m1575a(c0704r0, nanoTime4, m17458b2 >= 0 ? c10845y2.f46114c[m17458b2] : 0L), mo993d);
                        }
                        c0704r0.f2483d = C0704r0.m1575a(c0704r0, nanoTime4, c0704r0.f2483d);
                        return false;
                    } finally {
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m1572c() {
        if (this.f2472f) {
            return false;
        }
        int mo990a = ((InterfaceC0658O) ((C0656M) this.f2476j.f26214n).f2331b.mo15a()).mo990a();
        int i8 = this.f2467a;
        return i8 >= 0 && i8 < mo990a;
    }

    @Override // p035E.InterfaceC0674c0
    public final void cancel() {
        if (this.f2472f) {
            return;
        }
        this.f2472f = true;
        InterfaceC1024f0 interfaceC1024f0 = this.f2470d;
        if (interfaceC1024f0 != null) {
            interfaceC1024f0.mo2066a();
        }
        this.f2470d = null;
    }

    /* renamed from: d */
    public final void m1573d() {
        if (!m1572c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.f2470d != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        C6491A c6491a = this.f2476j;
        InterfaceC0658O interfaceC0658O = (InterfaceC0658O) ((C0656M) c6491a.f26214n).f2331b.mo15a();
        int i8 = this.f2467a;
        Object mo992c = interfaceC0658O.mo992c(i8);
        this.f2470d = ((C1028h0) c6491a.f26215o).m2130a().m2076f(mo992c, ((C0656M) c6491a.f26214n).m1529a(mo992c, i8, interfaceC0658O.mo993d(i8)));
    }

    /* renamed from: e */
    public final void m1574e(long j8) {
        if (this.f2472f) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f2471e) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.f2471e = true;
        InterfaceC1024f0 interfaceC1024f0 = this.f2470d;
        if (interfaceC1024f0 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int mo2067b = interfaceC1024f0.mo2067b();
        for (int i8 = 0; i8 < mo2067b; i8++) {
            interfaceC1024f0.mo2069d(i8, j8);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f2467a);
        sb.append(", constraints = ");
        sb.append((Object) C6446a.m11065l(this.f2468b));
        sb.append(", isComposed = ");
        sb.append(this.f2470d != null);
        sb.append(", isMeasured = ");
        sb.append(this.f2471e);
        sb.append(", isCanceled = ");
        return AbstractC7166j.m12520n(" }", sb, this.f2472f);
    }
}
