package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p320k5.C9180U6;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: l5.N1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9707N1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41010m;

    /* renamed from: n */
    public final /* synthetic */ C11363c f41011n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f41012o;

    public /* synthetic */ C9707N1(C11363c c11363c, C9180U6 c9180u6, int i8) {
        this.f41010m = i8;
        this.f41011n = c11363c;
        this.f41012o = c9180u6;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        switch (this.f41010m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float mo627y = interfaceC10742d.mo627y(2);
                float f8 = 24;
                float m16555e = (C10336f.m16555e(interfaceC10742d.mo2902c()) - (23 * mo627y)) / f8;
                float floatValue = ((Number) this.f41011n.m18567d()).floatValue() * f8;
                int i8 = 0;
                while (i8 < 24) {
                    float f9 = i8;
                    C9180U6 c9180u6 = this.f41012o;
                    AbstractC10303E.m16458l(interfaceC10742d, f9 < floatValue ? i8 >= 20 ? c9180u6.f38621b : c9180u6.f38620a : C10548x.m17061c(0.7f, c9180u6.f38629j), AbstractC10102f.m16042I((m16555e + mo627y) * f9, 0.0f), AbstractC10102f.m16043J(m16555e, C10336f.m16552b(interfaceC10742d.mo2902c())), 0.0f, null, 0, 120);
                    i8++;
                }
                break;
            default:
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float floatValue2 = ((Number) this.f41011n.m18567d()).floatValue();
                if (floatValue2 > 0.0f) {
                    C9180U6 c9180u62 = this.f41012o;
                    float f10 = 1.0f - floatValue2;
                    AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(0.55f * floatValue2, c9180u62.f38620a), AbstractC10303E.m16461o(f10, 0.5f, 0.42f, C10336f.m16554d(interfaceC10742d.mo2902c())), 0L, new C10746h(interfaceC10742d.mo627y(3), 0.0f, 0, 0, 30), 108);
                    AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(floatValue2 * 0.4f, c9180u62.f38621b), AbstractC10303E.m16461o(f10, 0.75f, 0.3f, C10336f.m16554d(interfaceC10742d.mo2902c())), 0L, new C10746h(interfaceC10742d.mo627y((float) 1.5d), 0.0f, 0, 0, 30), 108);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
