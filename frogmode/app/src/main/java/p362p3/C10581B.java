package p362p3;

import p072I2.InterfaceC1745q;
import p199X1.AbstractC5617G;
import p199X1.C5615E;
import p199X1.C5642y;

/* renamed from: p3.B */
/* loaded from: classes3.dex */
public final class C10581B implements InterfaceC10586G {

    /* renamed from: a */
    public final InterfaceC10580A f44941a;

    /* renamed from: b */
    public final C5642y f44942b = new C5642y(32);

    /* renamed from: c */
    public int f44943c;

    /* renamed from: d */
    public int f44944d;

    /* renamed from: e */
    public boolean f44945e;

    /* renamed from: f */
    public boolean f44946f;

    public C10581B(InterfaceC10580A interfaceC10580A) {
        this.f44941a = interfaceC10580A;
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: a */
    public final void mo17099a() {
        this.f44946f = true;
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: b */
    public final void mo17100b(C5615E c5615e, InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        this.f44941a.mo4583b(c5615e, interfaceC1745q, c10585f);
        this.f44946f = true;
    }

    @Override // p362p3.InterfaceC10586G
    /* renamed from: c */
    public final void mo17101c(int i8, C5642y c5642y) {
        boolean z8 = (i8 & 1) != 0;
        int m9396B = z8 ? c5642y.f22536b + c5642y.m9396B() : -1;
        if (this.f44946f) {
            if (!z8) {
                return;
            }
            this.f44946f = false;
            c5642y.m9408N(m9396B);
            this.f44944d = 0;
        }
        while (c5642y.m9410a() > 0) {
            int i9 = this.f44944d;
            C5642y c5642y2 = this.f44942b;
            if (i9 < 3) {
                if (i9 == 0) {
                    int m9396B2 = c5642y.m9396B();
                    c5642y.m9408N(c5642y.f22536b - 1);
                    if (m9396B2 == 255) {
                        this.f44946f = true;
                        return;
                    }
                }
                int min = Math.min(c5642y.m9410a(), 3 - this.f44944d);
                c5642y.m9418l(c5642y2.f22535a, this.f44944d, min);
                int i10 = this.f44944d + min;
                this.f44944d = i10;
                if (i10 == 3) {
                    c5642y2.m9408N(0);
                    c5642y2.m9407M(3);
                    c5642y2.m9409O(1);
                    int m9396B3 = c5642y2.m9396B();
                    int m9396B4 = c5642y2.m9396B();
                    this.f44945e = (m9396B3 & 128) != 0;
                    int i11 = (((m9396B3 & 15) << 8) | m9396B4) + 3;
                    this.f44943c = i11;
                    byte[] bArr = c5642y2.f22535a;
                    if (bArr.length < i11) {
                        c5642y2.m9412d(Math.min(4098, Math.max(i11, bArr.length * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c5642y.m9410a(), this.f44943c - this.f44944d);
                c5642y.m9418l(c5642y2.f22535a, this.f44944d, min2);
                int i12 = this.f44944d + min2;
                this.f44944d = i12;
                int i13 = this.f44943c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (!this.f44945e) {
                        c5642y2.m9407M(i13);
                    } else {
                        if (AbstractC5617G.m9306m(0, i13, -1, c5642y2.f22535a) != 0) {
                            this.f44946f = true;
                            return;
                        }
                        c5642y2.m9407M(this.f44943c - 4);
                    }
                    c5642y2.m9408N(0);
                    this.f44941a.mo4584c(c5642y2);
                    this.f44944d = 0;
                }
            }
        }
    }
}
