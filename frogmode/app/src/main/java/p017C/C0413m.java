package p017C;

import p035E.C0683h;
import p035E.C0698o0;
import p035E.InterfaceC0658O;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0978q;
import p043F.C0987z;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: C.m */
/* loaded from: classes.dex */
public final class C0413m extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f1413n;

    /* renamed from: o */
    public final /* synthetic */ int f1414o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0658O f1415p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0413m(InterfaceC0658O interfaceC0658O, int i8, int i9) {
        super(2);
        this.f1413n = i9;
        this.f1415p = interfaceC0658O;
        this.f1414o = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f1413n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C0415o c0415o = (C0415o) this.f1415p;
                    C0698o0 c0698o0 = c0415o.f1421b.f1411b;
                    int i8 = this.f1414o;
                    C0683h m1561e = c0698o0.m1561e(i8);
                    int i9 = i8 - m1561e.f2395a;
                    ((C0408h) m1561e.f2397c).f1404c.mo358l(c0415o.f1422c, Integer.valueOf(i9), c5155q, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0698o0 c0698o02 = ((C0987z) this.f1415p).f3597b.f3595b;
                    int i10 = this.f1414o;
                    C0683h m1561e2 = c0698o02.m1561e(i10);
                    int i11 = i10 - m1561e2.f2395a;
                    C0978q c0978q = (C0978q) m1561e2.f2397c;
                    c0978q.f3551b.mo358l(C0948D.f3417a, Integer.valueOf(i11), c5155q2, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
