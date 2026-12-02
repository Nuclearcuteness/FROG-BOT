package p078J;

import p112N.C3117N;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p186V6.InterfaceC5045f;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;

/* renamed from: J.I */
/* loaded from: classes3.dex */
public final class C1810I extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5207u f6484n;

    /* renamed from: o */
    public final /* synthetic */ boolean f6485o;

    /* renamed from: p */
    public final /* synthetic */ C5176B f6486p;

    /* renamed from: q */
    public final /* synthetic */ C3117N f6487q;

    /* renamed from: r */
    public final /* synthetic */ C1860h0 f6488r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1810I(InterfaceC5207u interfaceC5207u, boolean z8, C5176B c5176b, C3117N c3117n, C1860h0 c1860h0) {
        super(3);
        this.f6484n = interfaceC5207u;
        this.f6485o = z8;
        this.f6486p = c5176b;
        this.f6487q = c3117n;
        this.f6488r = c1860h0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        InterfaceC5207u interfaceC5207u = this.f6484n;
        if (!booleanValue) {
            intValue = interfaceC5207u.mo3885d(intValue);
        }
        if (!booleanValue) {
            intValue2 = interfaceC5207u.mo3885d(intValue2);
        }
        boolean z8 = false;
        if (this.f6485o) {
            C5176B c5176b = this.f6486p;
            int i8 = C3616L.f13120c;
            long j8 = c5176b.f20868b;
            if (intValue != ((int) (j8 >> 32)) || intValue2 != ((int) (j8 & 4294967295L))) {
                int min = Math.min(intValue, intValue2);
                C3117N c3117n = this.f6487q;
                EnumC1837W enumC1837W = EnumC1837W.f6573m;
                if (min >= 0) {
                    int max = Math.max(intValue, intValue2);
                    C3625f c3625f = c5176b.f20867a;
                    if (max <= c3625f.f13147m.length()) {
                        if (booleanValue || intValue == intValue2) {
                            c3117n.m5526p(false);
                            c3117n.m5524n(enumC1837W);
                        } else {
                            c3117n.m5516f(true);
                        }
                        C1860h0 c1860h0 = this.f6488r;
                        c1860h0.f6661t.mo350c(new C5176B(c3625f, AbstractC3489c.m6471m(intValue, intValue2), (C3616L) null));
                        z8 = true;
                    }
                }
                c3117n.m5526p(false);
                c3117n.m5524n(enumC1837W);
            }
        }
        return Boolean.valueOf(z8);
    }
}
