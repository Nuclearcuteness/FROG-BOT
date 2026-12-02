package p035E;

import p004A3.C0109A;
import p062H0.InterfaceC1409t0;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3214b;
import p121O0.C3221i;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p195W6.AbstractC5444k;
import p249c7.InterfaceC6564c;
import p249c7.InterfaceC6566e;
import p295i0.AbstractC7737p;
import p432y.EnumC11999d0;

/* renamed from: E.j0 */
/* loaded from: classes.dex */
public final class C0688j0 extends AbstractC7737p implements InterfaceC1409t0 {

    /* renamed from: A */
    public InterfaceC0680f0 f2416A;

    /* renamed from: B */
    public EnumC11999d0 f2417B;

    /* renamed from: C */
    public boolean f2418C;

    /* renamed from: D */
    public boolean f2419D;

    /* renamed from: E */
    public C3221i f2420E;

    /* renamed from: F */
    public final C0684h0 f2421F = new C0684h0(this, 0);

    /* renamed from: G */
    public C0684h0 f2422G;

    /* renamed from: z */
    public InterfaceC6564c f2423z;

    public C0688j0(InterfaceC6564c interfaceC6564c, InterfaceC0680f0 interfaceC0680f0, EnumC11999d0 enumC11999d0, boolean z8, boolean z9) {
        this.f2423z = interfaceC6564c;
        this.f2416A = interfaceC0680f0;
        this.f2417B = enumC11999d0;
        this.f2418C = z8;
        this.f2419D = z9;
        m1549y0();
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        AbstractC3234v.m5641l(c3223k);
        c3223k.m5610h(C3231s.f11653E, this.f2421F);
        if (this.f2417B == EnumC11999d0.f50656m) {
            C3221i c3221i = this.f2420E;
            if (c3221i == null) {
                AbstractC5444k.m9032l("scrollAxisRange");
                throw null;
            }
            C3235w c3235w = C3231s.f11671p;
            InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[11];
            c3235w.m5642a(c3223k, c3221i);
        } else {
            C3221i c3221i2 = this.f2420E;
            if (c3221i2 == null) {
                AbstractC5444k.m9032l("scrollAxisRange");
                throw null;
            }
            C3235w c3235w2 = C3231s.f11670o;
            InterfaceC6566e interfaceC6566e2 = AbstractC3234v.f11684a[10];
            c3235w2.m5642a(c3223k, c3221i2);
        }
        C0684h0 c0684h0 = this.f2422G;
        if (c0684h0 != null) {
            c3223k.m5610h(AbstractC3222j.f11601f, new C3213a(null, c0684h0));
        }
        c3223k.m5610h(AbstractC3222j.f11595A, new C3213a(null, new C0109A(15, new C0682g0(this, 0))));
        C3214b mo977c = this.f2416A.mo977c();
        C3235w c3235w3 = C3231s.f11661f;
        InterfaceC6566e interfaceC6566e3 = AbstractC3234v.f11684a[20];
        c3235w3.m5642a(c3223k, mo977c);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    /* renamed from: y0 */
    public final void m1549y0() {
        this.f2420E = new C3221i(new C0682g0(this, 1), new C0682g0(this, 2), this.f2419D);
        this.f2422G = this.f2418C ? new C0684h0(this, 1) : null;
    }
}
