package p407v;

import p129P.AbstractC3487a;
import p247c4.C6502k;
import p395t2.AbstractC10980c;

/* renamed from: v.E */
/* loaded from: classes.dex */
public final class C11331E implements InterfaceC11327C {

    /* renamed from: a */
    public final int f48079a;

    /* renamed from: b */
    public final int f48080b;

    /* renamed from: c */
    public final InterfaceC11409z f48081c;

    /* renamed from: d */
    public final long f48082d;

    /* renamed from: e */
    public final long f48083e;

    public C11331E(int i8, int i9, InterfaceC11409z interfaceC11409z) {
        this.f48079a = i8;
        this.f48080b = i9;
        this.f48081c = interfaceC11409z;
        this.f48082d = i8 * 1000000;
        this.f48083e = i9 * 1000000;
    }

    @Override // p407v.InterfaceC11327C, p407v.InterfaceC11381l
    /* renamed from: a */
    public final /* synthetic */ C6502k mo18541a(C11328C0 c11328c0) {
        return AbstractC10980c.m17924e(this);
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: b */
    public final float mo18542b(long j8, float f8, float f9, float f10) {
        float m6303G = this.f48079a == 0 ? 1.0f : AbstractC3487a.m6303G(j8 - this.f48083e, 0L, this.f48082d) / this.f48082d;
        if (m6303G < 0.0f) {
            m6303G = 0.0f;
        }
        float mo926a = this.f48081c.mo926a(m6303G <= 1.0f ? m6303G : 1.0f);
        C11328C0 c11328c0 = AbstractC11330D0.f48070a;
        return (f9 * mo926a) + ((1 - mo926a) * f8);
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: c */
    public final float mo18543c(long j8, float f8, float f9, float f10) {
        long m6303G = AbstractC3487a.m6303G(j8 - this.f48083e, 0L, this.f48082d);
        if (m6303G < 0) {
            return 0.0f;
        }
        if (m6303G == 0) {
            return f10;
        }
        return (mo18542b(m6303G, f8, f9, f10) - mo18542b(m6303G - 1000000, f8, f9, f10)) * 1000.0f;
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: d */
    public final long mo18544d(float f8, float f9, float f10) {
        return (this.f48080b + this.f48079a) * 1000000;
    }

    @Override // p407v.InterfaceC11327C
    /* renamed from: e */
    public final /* synthetic */ float mo18545e(float f8, float f9, float f10) {
        return AbstractC10980c.m17920a(this, f8, f9, f10);
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        C6502k mo18541a;
        mo18541a = mo18541a(c11328c0);
        return mo18541a;
    }
}
