package p362p3;

import p072I2.C1716A;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;

/* renamed from: p3.t */
/* loaded from: classes3.dex */
public final class C10606t implements InterfaceC10594h {

    /* renamed from: a */
    public final C5642y f45204a;

    /* renamed from: b */
    public final C1716A f45205b;

    /* renamed from: c */
    public final String f45206c;

    /* renamed from: d */
    public final int f45207d;

    /* renamed from: e */
    public final String f45208e;

    /* renamed from: f */
    public InterfaceC1724I f45209f;

    /* renamed from: g */
    public String f45210g;

    /* renamed from: h */
    public int f45211h = 0;

    /* renamed from: i */
    public int f45212i;

    /* renamed from: j */
    public boolean f45213j;

    /* renamed from: k */
    public boolean f45214k;

    /* renamed from: l */
    public long f45215l;

    /* renamed from: m */
    public int f45216m;

    /* renamed from: n */
    public long f45217n;

    public C10606t(String str, int i8, String str2) {
        C5642y c5642y = new C5642y(4);
        this.f45204a = c5642y;
        c5642y.f22535a[0] = -1;
        this.f45205b = new C1716A();
        this.f45217n = -9223372036854775807L;
        this.f45206c = str;
        this.f45207d = i8;
        this.f45208e = str2;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        this.f45211h = 0;
        this.f45212i = 0;
        this.f45214k = false;
        this.f45217n = -9223372036854775807L;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        AbstractC3489c.m6427G(this.f45209f);
        while (c5642y.m9410a() > 0) {
            int i8 = this.f45211h;
            C5642y c5642y2 = this.f45204a;
            if (i8 == 0) {
                byte[] bArr = c5642y.f22535a;
                int i9 = c5642y.f22536b;
                int i10 = c5642y.f22537c;
                while (true) {
                    if (i9 >= i10) {
                        c5642y.m9408N(i10);
                        break;
                    }
                    byte b8 = bArr[i9];
                    boolean z8 = (b8 & 255) == 255;
                    boolean z9 = this.f45214k && (b8 & 224) == 224;
                    this.f45214k = z8;
                    if (z9) {
                        c5642y.m9408N(i9 + 1);
                        this.f45214k = false;
                        c5642y2.f22535a[1] = bArr[i9];
                        this.f45212i = 2;
                        this.f45211h = 1;
                        break;
                    }
                    i9++;
                }
            } else if (i8 == 1) {
                int min = Math.min(c5642y.m9410a(), 4 - this.f45212i);
                c5642y.m9418l(c5642y2.f22535a, this.f45212i, min);
                int i11 = this.f45212i + min;
                this.f45212i = i11;
                if (i11 >= 4) {
                    c5642y2.m9408N(0);
                    int m9420n = c5642y2.m9420n();
                    C1716A c1716a = this.f45205b;
                    if (c1716a.m3762a(m9420n)) {
                        this.f45216m = c1716a.f6106b;
                        if (!this.f45213j) {
                            this.f45215l = (c1716a.f6110f * 1000000) / c1716a.f6107c;
                            C4709r c4709r = new C4709r();
                            c4709r.f18468a = this.f45210g;
                            c4709r.f18479l = AbstractC4668T.m7742q(this.f45208e);
                            c4709r.f18480m = AbstractC4668T.m7742q((String) c1716a.f6111g);
                            c4709r.f18481n = 4096;
                            c4709r.f18458E = c1716a.f6108d;
                            c4709r.f18459F = c1716a.f6107c;
                            c4709r.f18471d = this.f45206c;
                            c4709r.f18473f = this.f45207d;
                            this.f45209f.mo298f(new C4711s(c4709r));
                            this.f45213j = true;
                        }
                        c5642y2.m9408N(0);
                        this.f45209f.mo296d(4, c5642y2);
                        this.f45211h = 2;
                    } else {
                        this.f45212i = 0;
                        this.f45211h = 1;
                    }
                }
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                int min2 = Math.min(c5642y.m9410a(), this.f45216m - this.f45212i);
                this.f45209f.mo296d(min2, c5642y);
                int i12 = this.f45212i + min2;
                this.f45212i = i12;
                if (i12 >= this.f45216m) {
                    AbstractC3489c.m6426F(this.f45217n != -9223372036854775807L);
                    this.f45209f.mo294b(this.f45217n, 1, this.f45216m, 0, null);
                    this.f45217n += this.f45215l;
                    this.f45212i = 0;
                    this.f45211h = 0;
                }
            }
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        this.f45217n = j8;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        c10585f.m17104a();
        c10585f.m17105b();
        this.f45210g = c10585f.f44977e;
        c10585f.m17105b();
        this.f45209f = interfaceC1745q.mo233B(c10585f.f44976d, 1);
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
    }
}
