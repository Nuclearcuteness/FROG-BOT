package p044F0;

import p041E6.C0900B;
import p062H0.C1351G;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5161t;
import p195W6.AbstractC5445l;

/* renamed from: F0.g0 */
/* loaded from: classes.dex */
public final class C1026g0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f3671n;

    /* renamed from: o */
    public final /* synthetic */ C1028h0 f3672o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1026g0(C1028h0 c1028h0, int i8) {
        super(2);
        this.f3671n = i8;
        this.f3672o = c1028h0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f3671n) {
            case 0:
                this.f3672o.m2130a().f3614n = (AbstractC5161t) obj2;
                break;
            case 1:
                C0993F m2130a = this.f3672o.m2130a();
                ((C1351G) obj).m2861Y(new C0990C(m2130a, (InterfaceC5044e) obj2, m2130a.f3612B));
                break;
            default:
                C1351G c1351g = (C1351G) obj;
                C0993F c0993f = c1351g.f4653L;
                C1028h0 c1028h0 = this.f3672o;
                if (c0993f == null) {
                    c0993f = new C0993F(c1351g, c1028h0.f3674a);
                    c1351g.f4653L = c0993f;
                }
                c1028h0.f3675b = c0993f;
                c1028h0.m2130a().m2072b();
                C0993F m2130a2 = c1028h0.m2130a();
                InterfaceC1034k0 interfaceC1034k0 = m2130a2.f3615o;
                InterfaceC1034k0 interfaceC1034k02 = c1028h0.f3674a;
                if (interfaceC1034k0 != interfaceC1034k02) {
                    m2130a2.f3615o = interfaceC1034k02;
                    m2130a2.m2073c(false);
                    C1351G.m2839T(m2130a2.f3613m, false, 7);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
