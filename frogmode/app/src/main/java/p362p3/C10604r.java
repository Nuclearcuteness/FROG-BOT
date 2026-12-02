package p362p3;

import java.util.Collections;
import p029D2.C0585z;
import p038E3.C0790s;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p208Y1.AbstractC5735p;
import p208Y1.C5728i;
import p208Y1.C5731l;

/* renamed from: p3.r */
/* loaded from: classes3.dex */
public final class C10604r implements InterfaceC10594h {

    /* renamed from: a */
    public final C10582C f45168a;

    /* renamed from: b */
    public String f45169b;

    /* renamed from: c */
    public InterfaceC1724I f45170c;

    /* renamed from: d */
    public C10603q f45171d;

    /* renamed from: e */
    public boolean f45172e;

    /* renamed from: l */
    public long f45179l;

    /* renamed from: f */
    public final boolean[] f45173f = new boolean[3];

    /* renamed from: g */
    public final C0790s f45174g = new C0790s(32);

    /* renamed from: h */
    public final C0790s f45175h = new C0790s(33);

    /* renamed from: i */
    public final C0790s f45176i = new C0790s(34);

    /* renamed from: j */
    public final C0790s f45177j = new C0790s(39);

    /* renamed from: k */
    public final C0790s f45178k = new C0790s(40);

    /* renamed from: m */
    public long f45180m = -9223372036854775807L;

    /* renamed from: n */
    public final C5642y f45181n = new C5642y();

    public C10604r(C10582C c10582c) {
        this.f45168a = c10582c;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45179l = 0L;
        this.f45180m = -9223372036854775807L;
        AbstractC5735p.m9533a(this.f45173f);
        this.f45174g.m1801g();
        this.f45175h.m1801g();
        this.f45176i.m1801g();
        this.f45177j.m1801g();
        this.f45178k.m1801g();
        this.f45168a.f44950d.m1436c(0);
        C10603q c10603q = this.f45171d;
        if (c10603q != null) {
            c10603q.f45160f = false;
            c10603q.f45161g = false;
            c10603q.f45162h = false;
            c10603q.f45163i = false;
            c10603q.f45164j = false;
        }
    }

    /* renamed from: b */
    public final void m17125b(int i8, int i9, long j8, long j9) {
        C10603q c10603q = this.f45171d;
        boolean z8 = this.f45172e;
        if (c10603q.f45164j && c10603q.f45161g) {
            c10603q.f45167m = c10603q.f45157c;
            c10603q.f45164j = false;
        } else if (c10603q.f45162h || c10603q.f45161g) {
            if (z8 && c10603q.f45163i) {
                c10603q.m17124a(i8 + ((int) (j8 - c10603q.f45156b)));
            }
            c10603q.f45165k = c10603q.f45156b;
            c10603q.f45166l = c10603q.f45159e;
            c10603q.f45167m = c10603q.f45157c;
            c10603q.f45163i = true;
        }
        boolean z9 = this.f45172e;
        C0585z c0585z = this.f45168a.f44950d;
        if (!z9) {
            C0790s c0790s = this.f45174g;
            c0790s.m1799e(i9);
            C0790s c0790s2 = this.f45175h;
            c0790s2.m1799e(i9);
            C0790s c0790s3 = this.f45176i;
            c0790s3.m1799e(i9);
            if (c0790s.f2831d && c0790s2.f2831d && c0790s3.f2831d) {
                String str = this.f45169b;
                int i10 = c0790s.f2832e;
                byte[] bArr = new byte[c0790s2.f2832e + i10 + c0790s3.f2832e];
                System.arraycopy((byte[]) c0790s.f2833f, 0, bArr, 0, i10);
                System.arraycopy((byte[]) c0790s2.f2833f, 0, bArr, c0790s.f2832e, c0790s2.f2832e);
                System.arraycopy((byte[]) c0790s3.f2833f, 0, bArr, c0790s.f2832e + c0790s2.f2832e, c0790s3.f2832e);
                String str2 = null;
                C5731l m9540h = AbstractC5735p.m9540h((byte[]) c0790s2.f2833f, 3, c0790s2.f2832e, null);
                C5728i c5728i = m9540h.f22704b;
                if (c5728i != null) {
                    int i11 = c5728i.f22692c;
                    int i12 = c5728i.f22693d;
                    str2 = AbstractC5623f.m9367b(c5728i.f22690a, i11, i12, c5728i.f22695f, c5728i.f22691b, c5728i.f22694e);
                }
                C4709r c4709r = new C4709r();
                c4709r.f18468a = str;
                c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                c4709r.f18480m = AbstractC4668T.m7742q("video/hevc");
                c4709r.f18477j = str2;
                c4709r.f18487t = m9540h.f22707e;
                c4709r.f18488u = m9540h.f22708f;
                c4709r.f18489v = m9540h.f22709g;
                c4709r.f18490w = m9540h.f22710h;
                c4709r.f18456C = new C4689h(m9540h.f22713k, m9540h.f22714l, m9540h.f22715m, m9540h.f22705c + 8, m9540h.f22706d + 8, null);
                c4709r.f18493z = m9540h.f22711i;
                c4709r.f18482o = m9540h.f22712j;
                c4709r.f18457D = m9540h.f22703a + 1;
                c4709r.f18483p = Collections.singletonList(bArr);
                C4711s c4711s = new C4711s(c4709r);
                this.f45170c.mo298f(c4711s);
                int i13 = c4711s.f18566p;
                if (i13 == -1) {
                    throw new IllegalStateException();
                }
                c0585z.m1445l(i13);
                this.f45172e = true;
            }
        }
        C0790s c0790s4 = this.f45177j;
        boolean m1799e = c0790s4.m1799e(i9);
        C5642y c5642y = this.f45181n;
        if (m1799e) {
            c5642y.m9406L(AbstractC5735p.m9545m(c0790s4.f2832e, (byte[]) c0790s4.f2833f), (byte[]) c0790s4.f2833f);
            c5642y.m9409O(5);
            c0585z.m1434a(j9, c5642y);
        }
        C0790s c0790s5 = this.f45178k;
        if (c0790s5.m1799e(i9)) {
            c5642y.m9406L(AbstractC5735p.m9545m(c0790s5.f2832e, (byte[]) c0790s5.f2833f), (byte[]) c0790s5.f2833f);
            c5642y.m9409O(5);
            c0585z.m1434a(j9, c5642y);
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        int i8;
        AbstractC3489c.m6427G(this.f45170c);
        String str = AbstractC5617G.f22445a;
        while (c5642y.m9410a() > 0) {
            int i9 = c5642y.f22536b;
            int i10 = c5642y.f22537c;
            byte[] bArr = c5642y.f22535a;
            this.f45179l += c5642y.m9410a();
            this.f45170c.mo296d(c5642y.m9410a(), c5642y);
            while (i9 < i10) {
                int m9534b = AbstractC5735p.m9534b(bArr, i9, i10, this.f45173f);
                if (m9534b == i10) {
                    m17126g(bArr, i9, i10);
                    return;
                }
                int i11 = (bArr[m9534b + 3] & 126) >> 1;
                if (m9534b <= 0 || bArr[m9534b - 1] != 0) {
                    i8 = 3;
                } else {
                    m9534b--;
                    i8 = 4;
                }
                int i12 = m9534b;
                int i13 = i12 - i9;
                if (i13 > 0) {
                    m17126g(bArr, i9, i12);
                }
                int i14 = i10 - i12;
                long j8 = this.f45179l - i14;
                m17125b(i14, i13 < 0 ? -i13 : 0, j8, this.f45180m);
                m17127h(i14, i11, j8, this.f45180m);
                i9 = i12 + i8;
            }
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        AbstractC3489c.m6427G(this.f45170c);
        String str = AbstractC5617G.f22445a;
        if (z8) {
            this.f45168a.f44950d.m1436c(0);
            m17125b(0, 0, this.f45179l, this.f45180m);
            m17127h(0, 48, this.f45179l, this.f45180m);
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45180m = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45169b = c10585f.f44977e;
        c10585f.m17105b();
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 2);
        this.f45170c = mo233B;
        this.f45171d = new C10603q(mo233B);
        this.f45168a.m17103b(interfaceC1745q, c10585f);
    }

    /* renamed from: g */
    public final void m17126g(byte[] bArr, int i8, int i9) {
        C10603q c10603q = this.f45171d;
        if (c10603q.f45160f) {
            int i10 = c10603q.f45158d;
            int i11 = (i8 + 2) - i10;
            if (i11 < i9) {
                c10603q.f45161g = (bArr[i11] & 128) != 0;
                c10603q.f45160f = false;
            } else {
                c10603q.f45158d = (i9 - i8) + i10;
            }
        }
        if (!this.f45172e) {
            this.f45174g.m1795a(bArr, i8, i9);
            this.f45175h.m1795a(bArr, i8, i9);
            this.f45176i.m1795a(bArr, i8, i9);
        }
        this.f45177j.m1795a(bArr, i8, i9);
        this.f45178k.m1795a(bArr, i8, i9);
    }

    /* renamed from: h */
    public final void m17127h(int i8, int i9, long j8, long j9) {
        C10603q c10603q = this.f45171d;
        boolean z8 = this.f45172e;
        c10603q.f45161g = false;
        c10603q.f45162h = false;
        c10603q.f45159e = j9;
        c10603q.f45158d = 0;
        c10603q.f45156b = j8;
        if (i9 >= 32 && i9 != 40) {
            if (c10603q.f45163i && !c10603q.f45164j) {
                if (z8) {
                    c10603q.m17124a(i8);
                }
                c10603q.f45163i = false;
            }
            if ((32 <= i9 && i9 <= 35) || i9 == 39) {
                c10603q.f45162h = !c10603q.f45164j;
                c10603q.f45164j = true;
            }
        }
        boolean z9 = i9 >= 16 && i9 <= 21;
        c10603q.f45157c = z9;
        c10603q.f45160f = z9 || i9 <= 9;
        if (!this.f45172e) {
            this.f45174g.m1802h(i9);
            this.f45175h.m1802h(i9);
            this.f45176i.m1802h(i9);
        }
        this.f45177j.m1802h(i9);
        this.f45178k.m1802h(i9);
    }
}
