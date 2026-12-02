package p264e5;

import p026D.C0488K;
import p026D.C0516x;
import p026D.C0517y;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;

/* renamed from: e5.A */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6944A implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27808m;

    /* renamed from: n */
    public final /* synthetic */ C0488K f27809n;

    /* renamed from: o */
    public final /* synthetic */ int f27810o;

    public /* synthetic */ C6944A(C0488K c0488k, int i8, int i9) {
        this.f27808m = i9;
        this.f27809n = c0488k;
        this.f27810o = i8;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27808m) {
            case 0:
                C0517y c0517y = (C0517y) AbstractC1147p.m2301M0(this.f27809n.m1261g().f1832g);
                return Boolean.valueOf(c0517y != null && c0517y.f1840a == 0 && ((int) (c0517y.f1859t & 4294967295L)) > (-this.f27810o));
            default:
                C0516x m1261g = this.f27809n.m1261g();
                C0517y c0517y2 = (C0517y) AbstractC1147p.m2308T0(m1261g.f1832g);
                int i8 = c0517y2 != null ? c0517y2.f1840a : -1;
                int i9 = this.f27810o * 3;
                int i10 = m1261g.f1835j;
                return Boolean.valueOf(i10 > 0 && i8 >= i10 - i9);
        }
    }
}
