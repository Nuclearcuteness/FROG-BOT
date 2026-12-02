package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.foundation.layout.LayoutWeightElement;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p129P.AbstractC3487a;
import p137Q0.C3615K;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p244c1.InterfaceC6447b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p349o.AbstractC10303E;

/* renamed from: l5.D1 */
/* loaded from: classes3.dex */
public final class C9617D1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC6447b f40527m;

    /* renamed from: n */
    public final /* synthetic */ C3615K f40528n;

    /* renamed from: o */
    public final /* synthetic */ String f40529o;

    /* renamed from: p */
    public final /* synthetic */ C3617M f40530p;

    /* renamed from: q */
    public final /* synthetic */ int f40531q;

    /* renamed from: r */
    public final /* synthetic */ int f40532r;

    /* renamed from: s */
    public final /* synthetic */ C9180U6 f40533s;

    public C9617D1(InterfaceC6447b interfaceC6447b, C3615K c3615k, String str, C3617M c3617m, int i8, int i9, C9180U6 c9180u6) {
        this.f40527m = interfaceC6447b;
        this.f40528n = c3615k;
        this.f40529o = str;
        this.f40530p = c3617m;
        this.f40531q = i8;
        this.f40532r = i9;
        this.f40533s = c9180u6;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float m10204c = c6077c.m10204c();
            String str = this.f40529o;
            C3617M c3617m = this.f40530p;
            float mo622i0 = this.f40527m.mo622i0((int) (C3615K.m6714a(this.f40528n, str, c3617m).f13107c >> 32));
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC9635F1.m15902b(this.f40531q, this.f40532r, ((C6450e) AbstractC3487a.m6298B(new C6450e((m10204c - mo622i0) - 12), new C6450e(0))).f25985m, c5155q, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4759u.m7893n(c5155q, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            AbstractC4237E3.m7395b(this.f40529o, null, this.f40533s.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 0, 3456, 53242);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
