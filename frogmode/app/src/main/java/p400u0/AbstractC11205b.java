package p400u0;

import p009B0.C0307x;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p359p0.C10533i;
import p377r0.InterfaceC10742d;

/* renamed from: u0.b */
/* loaded from: classes.dex */
public abstract class AbstractC11205b {

    /* renamed from: m */
    public C10533i f47648m;

    /* renamed from: n */
    public AbstractC10549y f47649n;

    /* renamed from: o */
    public float f47650o = 1.0f;

    /* renamed from: p */
    public EnumC6458m f47651p = EnumC6458m.f25999m;

    /* renamed from: a */
    public abstract void mo13176a(float f8);

    /* renamed from: e */
    public abstract void mo13177e(AbstractC10549y abstractC10549y);

    /* renamed from: g */
    public final void m18416g(InterfaceC10742d interfaceC10742d, long j8, float f8, AbstractC10549y abstractC10549y) {
        if (this.f47650o != f8) {
            mo13176a(f8);
            this.f47650o = f8;
        }
        if (!AbstractC5444k.m9023c(this.f47649n, abstractC10549y)) {
            mo13177e(abstractC10549y);
            this.f47649n = abstractC10549y;
        }
        EnumC6458m layoutDirection = interfaceC10742d.getLayoutDirection();
        if (this.f47651p != layoutDirection) {
            mo16261f(layoutDirection);
            this.f47651p = layoutDirection;
        }
        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) - C10336f.m16555e(j8);
        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c()) - C10336f.m16552b(j8);
        ((C0307x) interfaceC10742d.mo2890C().f26214n).m713D(0.0f, 0.0f, m16555e, m16552b);
        if (f8 > 0.0f) {
            try {
                if (C10336f.m16555e(j8) > 0.0f && C10336f.m16552b(j8) > 0.0f) {
                    mo13179j(interfaceC10742d);
                }
            } finally {
                ((C0307x) interfaceC10742d.mo2890C().f26214n).m713D(-0.0f, -0.0f, -m16555e, -m16552b);
            }
        }
    }

    /* renamed from: i */
    public abstract long mo13178i();

    /* renamed from: j */
    public abstract void mo13179j(InterfaceC10742d interfaceC10742d);

    /* renamed from: f */
    public void mo16261f(EnumC6458m enumC6458m) {
    }
}
