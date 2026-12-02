package p441z;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p407v.C11379k;
import p432y.C11949F0;

/* renamed from: z.k */
/* loaded from: classes3.dex */
public final class C12288k extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f51906n = 1;

    /* renamed from: o */
    public final /* synthetic */ float f51907o;

    /* renamed from: p */
    public final /* synthetic */ C5454u f51908p;

    /* renamed from: q */
    public final /* synthetic */ C11949F0 f51909q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC5445l f51910r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12288k(float f8, C5454u c5454u, C11949F0 c11949f0, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f51907o = f8;
        this.f51908p = c5454u;
        this.f51909q = c11949f0;
        this.f51910r = (AbstractC5445l) interfaceC5042c;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f51906n) {
            case 0:
                C11379k c11379k = (C11379k) obj;
                float abs = Math.abs(((Number) c11379k.f48287e.getValue()).floatValue());
                float f8 = this.f51907o;
                float abs2 = Math.abs(f8);
                C5454u c5454u = this.f51908p;
                C5136g0 c5136g0 = c11379k.f48287e;
                C12282e c12282e = (C12282e) this.f51910r;
                C11949F0 c11949f0 = this.f51909q;
                if (abs >= abs2) {
                    float m19503c = AbstractC12290m.m19503c(((Number) c5136g0.getValue()).floatValue(), f8);
                    float f9 = m19503c - c5454u.f22110m;
                    float mo19180a = c11949f0.mo19180a(f9);
                    c12282e.mo350c(Float.valueOf(mo19180a));
                    if (Math.abs(f9 - mo19180a) > 0.5f) {
                        c11379k.m18604a();
                    }
                    c11379k.m18604a();
                    c5454u.f22110m = m19503c;
                } else {
                    float floatValue = ((Number) c5136g0.getValue()).floatValue() - c5454u.f22110m;
                    float mo19180a2 = c11949f0.mo19180a(floatValue);
                    c12282e.mo350c(Float.valueOf(mo19180a2));
                    if (Math.abs(floatValue - mo19180a2) > 0.5f) {
                        c11379k.m18604a();
                    }
                    c5454u.f22110m = ((Number) c5136g0.getValue()).floatValue();
                }
                break;
            default:
                C11379k c11379k2 = (C11379k) obj;
                float m19503c2 = AbstractC12290m.m19503c(((Number) c11379k2.f48287e.getValue()).floatValue(), this.f51907o);
                C5454u c5454u2 = this.f51908p;
                float f10 = m19503c2 - c5454u2.f22110m;
                float mo19180a3 = this.f51909q.mo19180a(f10);
                this.f51910r.mo350c(Float.valueOf(mo19180a3));
                if (Math.abs(f10 - mo19180a3) > 0.5f || m19503c2 != ((Number) c11379k2.f48287e.getValue()).floatValue()) {
                    c11379k2.m18604a();
                }
                c5454u2.f22110m += mo19180a3;
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12288k(float f8, C5454u c5454u, C11949F0 c11949f0, C12282e c12282e) {
        super(1);
        this.f51907o = f8;
        this.f51908p = c5454u;
        this.f51909q = c11949f0;
        this.f51910r = c12282e;
    }
}
