package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9117N5;
import p320k5.C9180U6;
import p349o.AbstractC10303E;

/* renamed from: l5.M */
/* loaded from: classes3.dex */
public final class C9696M implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40953m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f40954n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f40955o;

    public /* synthetic */ C9696M(int i8, InterfaceC5122Z interfaceC5122Z, C9180U6 c9180u6) {
        this.f40953m = i8;
        this.f40954n = c9180u6;
        this.f40955o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        C9180U6 c9180u6 = this.f40954n;
        InterfaceC5122Z interfaceC5122Z = this.f40955o;
        switch (this.f40953m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    float f8 = 10;
                    InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6079e.m10214e(c7735n, 1.0f), f8, 17, f8, 7);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10200k);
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
                    C3617M c3617m = AbstractC9820Z7.f41710i;
                    long j8 = c9180u6.f38620a;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    AbstractC4237E3.m7395b("MEDIA POSTS", new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 1572864, 65528);
                    AbstractC4237E3.m7395b(AbstractC0203L.m511l(((List) interfaceC5122Z.getValue()).size(), " LOADED"), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
                    c5155q.m8536q(true);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    List list = AbstractC9761T2.f41287a;
                    AbstractC4237E3.m7395b(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Hide TBCPL source coverage" : AbstractC0203L.m513n("TBCPL source coverage · ", C9117N5.f38294d.size(), " sites"), null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q2, 0, 1572864, 65530);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("No episode matches “", (String) interfaceC5122Z.getValue(), "”. Try a number, title, or clear the search."), AbstractC6075a.m10198i(c7735n, 20, 12), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q3, 48, 1572864, 65528);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("No chapter matches “", (String) interfaceC5122Z.getValue(), "”. Try a number, title, or clear the search."), AbstractC6075a.m10198i(c7735n, 20, 12), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q4, 48, 1572864, 65528);
                }
                return c0900b;
            default:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("No episode matches “", (String) interfaceC5122Z.getValue(), "”. Try a number, title, or clear the search."), AbstractC6075a.m10198i(c7735n, 20, 12), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q5, 48, 1572864, 65528);
                }
                return c0900b;
        }
    }
}
