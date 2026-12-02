package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: l5.H0 */
/* loaded from: classes3.dex */
public final class C9652H0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40725m = 0;

    /* renamed from: n */
    public final /* synthetic */ C9193W1 f40726n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f40727o;

    public C9652H0(C9193W1 c9193w1, C9181U7 c9181u7) {
        this.f40726n = c9193w1;
        this.f40727o = c9181u7;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40725m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 16, 0.0f, 0.0f, 13);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    List m15346n = this.f40726n.m15346n();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : m15346n) {
                        if (AbstractC5444k.m9023c(((C9132P2) obj4).f38354e, "MIX")) {
                            arrayList.add(obj4);
                        }
                    }
                    AbstractC6569A.m11661l(this.f40727o, arrayList, c5155q, 0);
                    c5155q.m8536q(true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, 16);
                    C0230g m577h = AbstractC0240l.m577h(8);
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 4, 0.0f, 10, 5);
                    c5155q2.m8506Y(-1633490746);
                    C9193W1 c9193w1 = this.f40726n;
                    boolean m8520g = c5155q2.m8520g(c9193w1);
                    C9181U7 c9181u7 = this.f40727o;
                    boolean m8520g2 = m8520g | c5155q2.m8520g(c9181u7);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C9950n7(c9193w1, 1, c9181u7);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19527d(m10201l2, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q2, 24966, 234);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9652H0(C9181U7 c9181u7, C9193W1 c9193w1) {
        this.f40727o = c9181u7;
        this.f40726n = c9193w1;
    }
}
