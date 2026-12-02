package p150R4;

import p001A0.InterfaceC0019a;
import p093K6.InterfaceC2717d;
import p188W.InterfaceC5122Z;
import p244c1.C6462q;
import p350o0.C10333c;

/* renamed from: R4.Y */
/* loaded from: classes3.dex */
public final class C3849Y implements InterfaceC0019a {

    /* renamed from: m */
    public float f13992m;

    /* renamed from: n */
    public final /* synthetic */ boolean f13993n;

    /* renamed from: o */
    public final /* synthetic */ float f13994o;

    /* renamed from: p */
    public final /* synthetic */ C3858a0 f13995p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13996q;

    public C3849Y(boolean z8, float f8, C3858a0 c3858a0, InterfaceC5122Z interfaceC5122Z) {
        this.f13993n = z8;
        this.f13994o = f8;
        this.f13995p = c3858a0;
        this.f13996q = interfaceC5122Z;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (!this.f13993n && !((Boolean) this.f13996q.getValue()).booleanValue() && C10333c.m16534g(j8) != 0.0f) {
            if ((this.f13992m < 0.0f) != (C10333c.m16534g(j8) < 0.0f)) {
                this.f13992m = 0.0f;
            }
            float m16534g = C10333c.m16534g(j8) + this.f13992m;
            this.f13992m = m16534g;
            float f8 = this.f13994o;
            float f9 = -f8;
            C3858a0 c3858a0 = this.f13995p;
            if (m16534g < f9 && c3858a0.m7073a()) {
                c3858a0.m7075c(false);
                return 0L;
            }
            if (this.f13992m > f8 && !c3858a0.m7073a()) {
                c3858a0.m7075c(true);
            }
        }
        return 0L;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final /* synthetic */ long mo11d0(int i8, long j8) {
        return 0L;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        return new C6462q(0L);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        return new C6462q(0L);
    }
}
