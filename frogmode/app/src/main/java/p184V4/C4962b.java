package p184V4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1957d;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: V4.b */
/* loaded from: classes3.dex */
public final class C4962b implements InterfaceC5045f {

    /* renamed from: n */
    public static final C4962b f19950n = new C4962b(0);

    /* renamed from: o */
    public static final C4962b f19951o = new C4962b(1);

    /* renamed from: m */
    public final /* synthetic */ int f19952m;

    public /* synthetic */ C4962b(int i8) {
        this.f19952m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f19952m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C11428g m4089x = AbstractC1957d.m4089x();
                    C7735n c7735n = C7735n.f31624m;
                    AbstractC4239F0.m7398b(m4089x, null, AbstractC6079e.m10221l(c7735n, 18), 0L, c5155q, 432, 8);
                    AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10225p(c7735n, 6));
                    AbstractC4237E3.m7395b("Arrange Home", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n2, AbstractC4925I1.f19758b), 0.6666667f), AbstractC4925I1.f19761e), C10548x.m17061c(0.06f, C10548x.f44717e), AbstractC10513V.f44630a);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10176b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    AbstractC4352e2.m7457b(2, 0, 390, 24, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, c5155q2, AbstractC6079e.m10221l(c7735n2, 26));
                    c5155q2.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
