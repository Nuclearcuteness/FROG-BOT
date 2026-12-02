package p396t3;

import android.os.Looper;
import p129P.AbstractC3489c;
import p172U1.C4676a0;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: t3.d0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11066d0 implements InterfaceC11072f0, InterfaceC11005A0 {

    /* renamed from: m */
    public final /* synthetic */ C4676a0 f47059m;

    public /* synthetic */ C11066d0(C4676a0 c4676a0) {
        this.f47059m = c4676a0;
    }

    @Override // p396t3.InterfaceC11005A0
    /* renamed from: e */
    public void mo255e(InterfaceC11111s0 interfaceC11111s0, int i8) {
        interfaceC11111s0.mo15114i(i8, this.f47059m);
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        boolean z8;
        boolean z9;
        if (c11046v.mo18156v()) {
            C4676a0 c4676a0 = c11046v.f46968x;
            C4676a0 c4676a02 = this.f47059m;
            if (Objects.equals(c4676a0, c4676a02)) {
                return;
            }
            c11046v.f46968x = c4676a02;
            C4676a0 c4676a03 = c11046v.f46969y;
            C4676a0 m18041X0 = C11046V.m18041X0(c11046v.f46967w, c4676a02);
            c11046v.f46969y = m18041X0;
            if (m18041X0.equals(c4676a03)) {
                z8 = false;
                z9 = false;
            } else {
                C8354n0 c8354n0 = c11046v.f46964t;
                C8354n0 c8354n02 = c11046v.f46965u;
                C8354n0 m18050t1 = C11046V.m18050t1(c11046v.f46963s, c11046v.f46962r, c11046v.f46966v, c11046v.f46969y, c11046v.f46944I);
                c11046v.f46964t = m18050t1;
                c11046v.f46965u = C11046V.m18049s1(m18050t1, c11046v.f46962r, c11046v.f46944I, c11046v.f46966v, c11046v.f46969y);
                C8354n0 c8354n03 = c11046v.f46964t;
                c8354n03.getClass();
                z8 = !AbstractC8367u.m13983l(c8354n03, c8354n0);
                C8354n0 c8354n04 = c11046v.f46965u;
                c8354n04.getClass();
                z9 = !AbstractC8367u.m13983l(c8354n04, c8354n02);
                c11046v.f46953i.m9387f(13, new C11128y(c11046v, 19));
            }
            C11122w c11122w = c11046v.f46945a;
            if (z9) {
                c11122w.getClass();
                AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                c11122w.f47354p.getClass();
            }
            if (z8) {
                c11122w.getClass();
                AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                c11122w.f47354p.mo16762E();
            }
        }
    }
}
