package p264e5;

import p026D.C0488K;
import p026D.C0517y;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;

/* renamed from: e5.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7014r implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28266m;

    /* renamed from: n */
    public final /* synthetic */ C0488K f28267n;

    public /* synthetic */ C7014r(C0488K c0488k, int i8) {
        this.f28266m = i8;
        this.f28267n = c0488k;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28266m) {
            case 0:
                C0488K c0488k = this.f28267n;
                return Boolean.valueOf(((C5130d0) c0488k.f1735b.f1700c).m8389f() == 0 && ((C5130d0) c0488k.f1735b.f1701d).m8389f() == 0);
            case 1:
                C0517y c0517y = (C0517y) AbstractC1147p.m2308T0(this.f28267n.m1261g().f1832g);
                return Integer.valueOf(c0517y != null ? c0517y.f1840a : 0);
            default:
                C0488K c0488k2 = this.f28267n;
                return new C0911j(Integer.valueOf(((C5130d0) c0488k2.f1735b.f1700c).m8389f()), Integer.valueOf(((C5130d0) c0488k2.f1735b.f1701d).m8389f()));
        }
    }
}
