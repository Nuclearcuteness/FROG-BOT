package p396t3;

import android.os.Looper;
import p021C3.RunnableC0450b;
import p129P.AbstractC3489c;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p339m6.C10162B;
import p339m6.EnumC10198w;

/* renamed from: t3.c0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11063c0 implements InterfaceC11072f0 {

    /* renamed from: m */
    public final /* synthetic */ int f47053m;

    /* renamed from: n */
    public final /* synthetic */ int f47054n;

    /* renamed from: o */
    public final /* synthetic */ C8354n0 f47055o;

    public /* synthetic */ C11063c0(int i8, C8354n0 c8354n0, int i9) {
        this.f47053m = i9;
        this.f47054n = i8;
        this.f47055o = c8354n0;
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public final void mo259j(C11046V c11046v) {
        switch (this.f47053m) {
            case 0:
                if (c11046v.mo18156v()) {
                    C8354n0 c8354n0 = c11046v.f46964t;
                    C8354n0 c8354n02 = c11046v.f46965u;
                    C8354n0 c8354n03 = this.f47055o;
                    c11046v.f46963s = AbstractC8318Q.m13922p(c8354n03);
                    C8354n0 m18050t1 = C11046V.m18050t1(c8354n03, c11046v.f46962r, c11046v.f46966v, c11046v.f46969y, c11046v.f46944I);
                    c11046v.f46964t = m18050t1;
                    c11046v.f46965u = C11046V.m18049s1(m18050t1, c11046v.f46962r, c11046v.f46944I, c11046v.f46966v, c11046v.f46969y);
                    C8354n0 c8354n04 = c11046v.f46964t;
                    c8354n04.getClass();
                    boolean m13983l = AbstractC8367u.m13983l(c8354n04, c8354n0);
                    C8354n0 c8354n05 = c11046v.f46965u;
                    c8354n05.getClass();
                    AbstractC8367u.m13983l(c8354n05, c8354n02);
                    C11122w c11122w = c11046v.f46945a;
                    c11122w.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                    C8354n0 c8354n06 = c11046v.f46965u;
                    InterfaceC11116u interfaceC11116u = c11122w.f47354p;
                    C10162B mo16774w = interfaceC11116u.mo16774w(c11122w, c8354n06);
                    if (!m13983l) {
                        interfaceC11116u.mo16762E();
                    }
                    mo16774w.mo11832c(new RunnableC0450b(c11046v, mo16774w, this.f47054n, 5), EnumC10198w.f43564m);
                    break;
                }
                break;
            default:
                if (c11046v.mo18156v()) {
                    C8354n0 c8354n07 = c11046v.f46964t;
                    C8354n0 c8354n08 = c11046v.f46965u;
                    C8354n0 c8354n09 = this.f47055o;
                    c11046v.f46962r = AbstractC8318Q.m13922p(c8354n09);
                    C8354n0 m18050t12 = C11046V.m18050t1(c11046v.f46963s, c8354n09, c11046v.f46966v, c11046v.f46969y, c11046v.f46944I);
                    c11046v.f46964t = m18050t12;
                    c11046v.f46965u = C11046V.m18049s1(m18050t12, c8354n09, c11046v.f46944I, c11046v.f46966v, c11046v.f46969y);
                    C8354n0 c8354n010 = c11046v.f46964t;
                    c8354n010.getClass();
                    boolean m13983l2 = AbstractC8367u.m13983l(c8354n010, c8354n07);
                    C8354n0 c8354n011 = c11046v.f46965u;
                    c8354n011.getClass();
                    AbstractC8367u.m13983l(c8354n011, c8354n08);
                    C11122w c11122w2 = c11046v.f46945a;
                    c11122w2.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w2.f47355q.getLooper());
                    C8354n0 c8354n012 = c11046v.f46965u;
                    InterfaceC11116u interfaceC11116u2 = c11122w2.f47354p;
                    C10162B mo16774w2 = interfaceC11116u2.mo16774w(c11122w2, c8354n012);
                    if (!m13983l2) {
                        interfaceC11116u2.mo16762E();
                    }
                    mo16774w2.mo11832c(new RunnableC0450b(c11046v, mo16774w2, this.f47054n, 5), EnumC10198w.f43564m);
                    break;
                }
                break;
        }
    }
}
