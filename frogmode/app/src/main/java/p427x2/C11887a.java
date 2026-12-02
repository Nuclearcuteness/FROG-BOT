package p427x2;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p003A2.C0047P;
import p003A2.C0059b;
import p011B2.AbstractC0322f;
import p011B2.AbstractC0328l;
import p011B2.C0320d;
import p011B2.C0321e;
import p011B2.C0326j;
import p011B2.InterfaceC0325i;
import p011B2.InterfaceC0329m;
import p029D2.InterfaceC0583x;
import p037E2.C0727i;
import p037E2.InterfaceC0735q;
import p058G5.AbstractC1302e;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p246c3.C6479i;
import p246c3.C6487q;
import p246c3.C6488r;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p301i6.C8354n0;
import p308j2.C8921j;
import p435y2.C12059a;
import p435y2.C12060b;
import p435y2.C12061c;

/* renamed from: x2.a */
/* loaded from: classes3.dex */
public final class C11887a implements InterfaceC0325i {

    /* renamed from: a */
    public final InterfaceC0735q f50227a;

    /* renamed from: b */
    public final int f50228b;

    /* renamed from: c */
    public final C0321e[] f50229c;

    /* renamed from: d */
    public final InterfaceC5884h f50230d;

    /* renamed from: e */
    public InterfaceC0583x f50231e;

    /* renamed from: f */
    public C12061c f50232f;

    /* renamed from: g */
    public int f50233g;

    /* renamed from: h */
    public C0059b f50234h;

    public C11887a(InterfaceC0735q interfaceC0735q, C12061c c12061c, int i8, InterfaceC0583x interfaceC0583x, InterfaceC5884h interfaceC5884h, C5429g c5429g, boolean z8) {
        C6488r[] c6488rArr;
        this.f50227a = interfaceC0735q;
        this.f50232f = c12061c;
        this.f50228b = i8;
        this.f50231e = interfaceC0583x;
        this.f50230d = interfaceC5884h;
        C12060b c12060b = c12061c.f50877f[i8];
        this.f50229c = new C0321e[interfaceC0583x.length()];
        for (int i9 = 0; i9 < this.f50229c.length; i9++) {
            int mo140g = interfaceC0583x.mo140g(i9);
            C4711s c4711s = c12060b.f50865j[mo140g];
            if (c4711s.f18568r != null) {
                C12059a c12059a = c12061c.f50876e;
                c12059a.getClass();
                c6488rArr = c12059a.f50855c;
            } else {
                c6488rArr = null;
            }
            C6488r[] c6488rArr2 = c6488rArr;
            int i10 = c12060b.f50856a;
            int i11 = i10 == 2 ? 4 : 0;
            long j8 = c12061c.f50878g;
            this.f50229c[i9] = new C0321e(new C6479i(c5429g, !z8 ? 35 : 3, null, new C6487q(mo140g, i10, c12060b.f50858c, -9223372036854775807L, j8, j8, c4711s, 0, c6488rArr2, i11, null, null), C8354n0.f35980q, null), c12060b.f50856a, c4711s);
        }
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: a */
    public final void mo829a() {
        for (C0321e c0321e : this.f50229c) {
            c0321e.f1025m.mo327a();
        }
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: b */
    public final long mo830b(long j8, C7398A0 c7398a0) {
        C12060b c12060b = this.f50232f.f50877f[this.f50228b];
        int m9290e = AbstractC5617G.m9290e(c12060b.f50870o, j8, true);
        long[] jArr = c12060b.f50870o;
        long j9 = jArr[m9290e];
        return c7398a0.m12776a(j8, j9, (j9 >= j8 || m9290e >= c12060b.f50866k - 1) ? j9 : jArr[m9290e + 1]);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: c */
    public final void mo831c() {
        C0059b c0059b = this.f50234h;
        if (c0059b != null) {
            throw c0059b;
        }
        this.f50227a.mo1596c();
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: d */
    public final boolean mo832d(long j8, AbstractC0322f abstractC0322f, List list) {
        if (this.f50234h != null) {
            return false;
        }
        return this.f50231e.mo153t(j8, abstractC0322f, list);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: f */
    public final void mo834f(C7415Q c7415q, long j8, List list, C0320d c0320d) {
        List list2;
        int mo837a;
        long m19222c;
        if (this.f50234h != null) {
            return;
        }
        C12060b[] c12060bArr = this.f50232f.f50877f;
        int i8 = this.f50228b;
        C12060b c12060b = c12060bArr[i8];
        if (c12060b.f50866k == 0) {
            c0320d.f1022n = !r4.f50875d;
            return;
        }
        boolean isEmpty = list.isEmpty();
        long[] jArr = c12060b.f50870o;
        if (isEmpty) {
            mo837a = AbstractC5617G.m9290e(jArr, j8, true);
            list2 = list;
        } else {
            list2 = list;
            mo837a = (int) (((AbstractC0328l) list2.get(list.size() - 1)).mo837a() - this.f50233g);
            if (mo837a < 0) {
                this.f50234h = new C0059b();
                return;
            }
        }
        if (mo837a >= c12060b.f50866k) {
            c0320d.f1022n = !this.f50232f.f50875d;
            return;
        }
        long j9 = c7415q.f30485a;
        long j10 = j8 - j9;
        C12061c c12061c = this.f50232f;
        if (c12061c.f50875d) {
            C12060b c12060b2 = c12061c.f50877f[i8];
            int i9 = c12060b2.f50866k - 1;
            m19222c = (c12060b2.m19222c(i9) + c12060b2.f50870o[i9]) - j9;
        } else {
            m19222c = -9223372036854775807L;
        }
        int length = this.f50231e.length();
        InterfaceC0329m[] interfaceC0329mArr = new InterfaceC0329m[length];
        for (int i10 = 0; i10 < length; i10++) {
            this.f50231e.mo140g(i10);
            interfaceC0329mArr[i10] = new C8921j(c12060b, mo837a);
        }
        this.f50231e.mo143j(j9, j10, m19222c, list2, interfaceC0329mArr);
        long j11 = jArr[mo837a];
        long m19222c2 = c12060b.m19222c(mo837a) + j11;
        long j12 = list.isEmpty() ? j8 : -9223372036854775807L;
        int i11 = this.f50233g + mo837a;
        int mo148o = this.f50231e.mo148o();
        C0321e c0321e = this.f50229c[mo148o];
        Uri m19220a = c12060b.m19220a(this.f50231e.mo140g(mo148o), mo837a);
        SystemClock.elapsedRealtime();
        C4711s mo146m = this.f50231e.mo146m();
        int mo147n = this.f50231e.mo147n();
        Object mo151r = this.f50231e.mo151r();
        Map map = Collections.EMPTY_MAP;
        AbstractC3489c.m6428H(m19220a, "The uri must be set.");
        c0320d.f1023o = new C0326j(this.f50230d, new C5889m(m19220a, 0L, 1, null, map, 0L, -1L, null, 0), mo146m, mo147n, mo151r, j11, m19222c2, j12, -9223372036854775807L, i11, 1, j11, c0321e);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: g */
    public final int mo835g(long j8, List list) {
        return (this.f50234h != null || this.f50231e.length() < 2) ? list.size() : this.f50231e.mo141h(j8, list);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: h */
    public final boolean mo836h(AbstractC0322f abstractC0322f, boolean z8, C0047P c0047p, C2967i c2967i) {
        C0727i mo5260w = c2967i.mo5260w(AbstractC1302e.m2735q(this.f50231e), c0047p);
        if (!z8 || mo5260w == null || mo5260w.f2552a != 2) {
            return false;
        }
        InterfaceC0583x interfaceC0583x = this.f50231e;
        return interfaceC0583x.mo149p(interfaceC0583x.mo142i(abstractC0322f.f1037p), mo5260w.f2553b);
    }

    @Override // p011B2.InterfaceC0325i
    /* renamed from: e */
    public final void mo833e(AbstractC0322f abstractC0322f) {
    }
}
