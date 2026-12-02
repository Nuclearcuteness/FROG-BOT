package p437y4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p247c4.C6491A;

/* renamed from: y4.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12121C implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ C12221l1 f51143m;

    /* renamed from: n */
    public final /* synthetic */ int f51144n;

    /* renamed from: o */
    public final /* synthetic */ double f51145o;

    /* renamed from: p */
    public final /* synthetic */ String f51146p;

    public /* synthetic */ C12121C(C12221l1 c12221l1, int i8, double d8, String str) {
        this.f51143m = c12221l1;
        this.f51144n = i8;
        this.f51145o = d8;
        this.f51146p = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C12117A1 c12117a1 = (C12117A1) obj;
        AbstractC5444k.m9028h(c12117a1, "candidate");
        String str = c12117a1.f51131a;
        long m19389O = C12221l1.m19389O(this.f51146p, str);
        C6491A c6491a = this.f51143m.f51600m;
        EnumC12162P1 enumC12162P1 = EnumC12162P1.f51304n;
        int i8 = this.f51144n;
        double d8 = this.f51145o;
        long m11261P = C6491A.m11261P(c6491a, str, i8, d8, enumC12162P1, null, c12117a1.f51133c, null, null, 208);
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m519t = AbstractC0203L.m519t("Source resolve timeout provider=", str, " variant=", c12117a1.f51133c.getRoute(), " id=");
        m519t.append(i8);
        m519t.append(" episode=");
        m519t.append(d8);
        m519t.append(" afterMs=");
        m519t.append(m19389O);
        m519t.append(" cooldownMs=");
        m519t.append(m11261P);
        c3057n0.m5415e(m519t.toString());
        return C0900B.f3255a;
    }
}
