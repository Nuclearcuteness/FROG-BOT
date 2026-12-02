package p150R4;

import p001A0.InterfaceC0019a;
import p093K6.InterfaceC2717d;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p244c1.C6462q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: R4.z2 */
/* loaded from: classes.dex */
public final class C3985z2 implements InterfaceC0019a {

    /* renamed from: m */
    public final C3757A2 f14667m;

    /* renamed from: n */
    public final C3950s2 f14668n;

    /* renamed from: o */
    public final C3950s2 f14669o;

    public C3985z2(C3757A2 c3757a2, C3950s2 c3950s2, C3950s2 c3950s22) {
        AbstractC5444k.m9028h(c3757a2, "state");
        this.f14667m = c3757a2;
        this.f14668n = c3950s2;
        this.f14669o = c3950s22;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (i8 != 1 || C10333c.m16534g(j9) >= 0.0f || !((Boolean) this.f14668n.mo15a()).booleanValue()) {
            return 0L;
        }
        float f8 = -C10333c.m16534g(j9);
        C5128c0 c5128c0 = this.f14667m.f13581b;
        float m8386f = c5128c0.m8386f() + f8;
        if (m8386f < 0.0f) {
            m8386f = 0.0f;
        }
        float m8386f2 = m8386f - c5128c0.m8386f();
        c5128c0.m8387g(m8386f);
        return AbstractC10102f.m16042I(0.0f, -m8386f2);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        if (i8 != 1 || C10333c.m16534g(j8) <= 0.0f) {
            return 0L;
        }
        C3757A2 c3757a2 = this.f14667m;
        if (c3757a2.f13581b.m8386f() <= 0.0f) {
            return 0L;
        }
        float f8 = -C10333c.m16534g(j8);
        C5128c0 c5128c0 = c3757a2.f13581b;
        float m8386f = c5128c0.m8386f() + f8;
        if (m8386f < 0.0f) {
            m8386f = 0.0f;
        }
        float m8386f2 = m8386f - c5128c0.m8386f();
        c5128c0.m8387g(m8386f);
        return AbstractC10102f.m16042I(0.0f, -m8386f2);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        C3757A2 c3757a2 = this.f14667m;
        if (c3757a2.f13581b.m8386f() <= 0.0f) {
            return C6462q.m11157a(0L);
        }
        C5128c0 c5128c0 = c3757a2.f13581b;
        boolean z8 = c5128c0.m8386f() >= c3757a2.f13580a;
        c5128c0.m8387g(0.0f);
        if (z8) {
            this.f14669o.mo15a();
        }
        return C6462q.m11157a(j8);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        return C6462q.m11157a(0L);
    }
}
