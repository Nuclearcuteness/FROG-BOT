package p078J;

import p041E6.C0900B;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p112N.C3117N;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;
import p342n0.C10257p;
import p350o0.C10333c;
import p359p0.C10516Y;
import p359p0.C10529f0;
import p407v.C11347N;
import p407v.C11394r0;

/* renamed from: J.G */
/* loaded from: classes3.dex */
public final class C1806G extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6464n = 0;

    /* renamed from: o */
    public final /* synthetic */ boolean f6465o;

    /* renamed from: p */
    public final /* synthetic */ Object f6466p;

    /* renamed from: q */
    public final /* synthetic */ Object f6467q;

    /* renamed from: r */
    public final /* synthetic */ Object f6468r;

    /* renamed from: s */
    public final /* synthetic */ Object f6469s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1806G(C1860h0 c1860h0, C10257p c10257p, boolean z8, C3117N c3117n, InterfaceC5207u interfaceC5207u) {
        super(1);
        this.f6466p = c1860h0;
        this.f6467q = c10257p;
        this.f6465o = z8;
        this.f6468r = c3117n;
        this.f6469s = interfaceC5207u;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6464n) {
            case 0:
                long j8 = ((C10333c) obj).f44133a;
                C1860h0 c1860h0 = (C1860h0) this.f6466p;
                if (c1860h0.m3919b()) {
                    InterfaceC1599e1 interfaceC1599e1 = c1860h0.f6644c;
                    if (interfaceC1599e1 != null) {
                        ((C1655x0) interfaceC1599e1).m3564b();
                    }
                } else {
                    ((C10257p) this.f6467q).m16366b();
                }
                if (c1860h0.m3919b() && this.f6465o) {
                    if (c1860h0.m3918a() != EnumC1837W.f6574n) {
                        C1825P0 m3921d = c1860h0.m3921d();
                        if (m3921d != null) {
                            int mo3885d = ((InterfaceC5207u) this.f6469s).mo3885d(m3921d.m3874b(j8, true));
                            c1860h0.f6661t.mo350c(C5176B.m8653a((C5176B) c1860h0.f6645d.f9798n, null, AbstractC3489c.m6471m(mo3885d, mo3885d), 5));
                            if (c1860h0.f6642a.f6786a.f13147m.length() > 0) {
                                c1860h0.f6652k.setValue(EnumC1837W.f6575o);
                            }
                        }
                    } else {
                        ((C3117N) this.f6468r).m5515e(new C10333c(j8));
                    }
                }
                break;
            default:
                C10516Y c10516y = (C10516Y) obj;
                C11347N c11347n = (C11347N) this.f6466p;
                float f8 = 0.8f;
                C11394r0 c11394r0 = (C11394r0) this.f6468r;
                float f9 = 1.0f;
                C5136g0 c5136g0 = c11347n.f48134c;
                boolean z8 = this.f6465o;
                c10516y.m16930l(!z8 ? ((Number) c11394r0.f48342v.getValue()).floatValue() : ((Boolean) c5136g0.getValue()).booleanValue() ? 1.0f : 0.8f);
                if (!z8) {
                    f8 = ((Number) c11394r0.f48342v.getValue()).floatValue();
                } else if (((Boolean) c5136g0.getValue()).booleanValue()) {
                    f8 = 1.0f;
                }
                c10516y.m16931m(f8);
                if (!z8) {
                    f9 = ((Number) ((C11394r0) this.f6469s).f48342v.getValue()).floatValue();
                } else if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                    f9 = 0.0f;
                }
                c10516y.m16921a(f9);
                c10516y.m16935r(((C10529f0) ((InterfaceC5122Z) this.f6467q).getValue()).f44685a);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1806G(boolean z8, C11347N c11347n, InterfaceC5122Z interfaceC5122Z, C11394r0 c11394r0, C11394r0 c11394r02) {
        super(1);
        this.f6465o = z8;
        this.f6466p = c11347n;
        this.f6467q = interfaceC5122Z;
        this.f6468r = c11394r0;
        this.f6469s = c11394r02;
    }
}
