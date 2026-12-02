package p044F0;

import p350o0.C10336f;

/* renamed from: F0.N */
/* loaded from: classes.dex */
public final class C1001N implements InterfaceC1034k0, InterfaceC1031j {

    /* renamed from: n */
    public static final C1001N f3631n = new C1001N(0);

    /* renamed from: m */
    public final /* synthetic */ int f3632m;

    public /* synthetic */ C1001N(int i8) {
        this.f3632m = i8;
    }

    @Override // p044F0.InterfaceC1031j
    /* renamed from: a */
    public long mo2103a(long j8, long j9) {
        switch (this.f3632m) {
            case 1:
                float max = Math.max(C10336f.m16555e(j9) / C10336f.m16555e(j8), C10336f.m16552b(j9) / C10336f.m16552b(j8));
                return AbstractC1022e0.m2123a(max, max);
            case 2:
                float m16552b = C10336f.m16552b(j9) / C10336f.m16552b(j8);
                return AbstractC1022e0.m2123a(m16552b, m16552b);
            case 3:
                float m16555e = C10336f.m16555e(j9) / C10336f.m16555e(j8);
                return AbstractC1022e0.m2123a(m16555e, m16555e);
            case 4:
                float min = Math.min(C10336f.m16555e(j9) / C10336f.m16555e(j8), C10336f.m16552b(j9) / C10336f.m16552b(j8));
                return AbstractC1022e0.m2123a(min, min);
            default:
                if (C10336f.m16555e(j8) <= C10336f.m16555e(j9) && C10336f.m16552b(j8) <= C10336f.m16552b(j9)) {
                    return AbstractC1022e0.m2123a(1.0f, 1.0f);
                }
                float min2 = Math.min(C10336f.m16555e(j9) / C10336f.m16555e(j8), C10336f.m16552b(j9) / C10336f.m16552b(j8));
                return AbstractC1022e0.m2123a(min2, min2);
        }
    }

    @Override // p044F0.InterfaceC1034k0
    /* renamed from: b */
    public void mo2104b(C1032j0 c1032j0) {
        c1032j0.clear();
    }

    @Override // p044F0.InterfaceC1034k0
    /* renamed from: c */
    public boolean mo2105c(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f3632m) {
            case 6:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
