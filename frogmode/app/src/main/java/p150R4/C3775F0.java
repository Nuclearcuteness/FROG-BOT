package p150R4;

import android.os.Build;
import p015B6.C0368f;
import p015B6.C0371i;
import p041E6.C0900B;
import p133P4.C3518i;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p359p0.C10505M;
import p359p0.C10516Y;
import p359p0.C10542r;

/* renamed from: R4.F0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3775F0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13663m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5113U0 f13664n;

    public /* synthetic */ C3775F0(InterfaceC5113U0 interfaceC5113U0, int i8) {
        this.f13663m = i8;
        this.f13664n = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10542r c10542r;
        switch (this.f13663m) {
            case 0:
                C0368f c0368f = (C0368f) obj;
                AbstractC5444k.m9028h(c0368f, "$this$hazeEffect");
                float floatValue = ((Number) this.f13664n.getValue()).floatValue();
                if (floatValue != c0368f.f1274R) {
                    c0368f.f1260D |= 2048;
                    c0368f.f1274R = floatValue;
                }
                C10505M c10505m = AbstractC3783H0.f13692b;
                if (!AbstractC5444k.m9023c(c10505m, c0368f.f1270N)) {
                    c0368f.f1260D |= 128;
                    c0368f.f1270N = c10505m;
                }
                c0368f.m873C0(new C0371i());
                c0368f.m872B0(new C3518i(18));
                break;
            case 1:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                InterfaceC5113U0 interfaceC5113U0 = this.f13664n;
                float floatValue2 = ((Number) interfaceC5113U0.getValue()).floatValue() * 3.0f;
                if (floatValue2 > 1.0f) {
                    floatValue2 = 1.0f;
                }
                c10516y.m16921a(floatValue2);
                float floatValue3 = (((Number) interfaceC5113U0.getValue()).floatValue() * 0.45f) + 0.55f;
                c10516y.m16930l(floatValue3);
                c10516y.m16931m(floatValue3);
                break;
            case 2:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                InterfaceC5113U0 interfaceC5113U02 = this.f13664n;
                float floatValue4 = ((Number) interfaceC5113U02.getValue()).floatValue() * 3.0f;
                if (floatValue4 > 1.0f) {
                    floatValue4 = 1.0f;
                }
                c10516y2.m16921a(floatValue4);
                float floatValue5 = (((Number) interfaceC5113U02.getValue()).floatValue() * 0.45f) + 0.55f;
                c10516y2.m16930l(floatValue5);
                c10516y2.m16931m(floatValue5);
                break;
            case 3:
                C10516Y c10516y3 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y3, "$this$graphicsLayer");
                InterfaceC5113U0 interfaceC5113U03 = this.f13664n;
                c10516y3.m16930l(((Number) interfaceC5113U03.getValue()).floatValue());
                c10516y3.m16931m(((Number) interfaceC5113U03.getValue()).floatValue());
                break;
            case 4:
                C10516Y c10516y4 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y4, "$this$graphicsLayer");
                InterfaceC5113U0 interfaceC5113U04 = this.f13664n;
                c10516y4.m16930l(((Number) interfaceC5113U04.getValue()).floatValue());
                c10516y4.m16931m(((Number) interfaceC5113U04.getValue()).floatValue());
                break;
            case 5:
                C10516Y c10516y5 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y5, "$this$graphicsLayer");
                c10516y5.m16921a(((Number) this.f13664n.getValue()).floatValue());
                break;
            case 6:
                C10516Y c10516y6 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y6, "$this$graphicsLayer");
                c10516y6.m16921a(((Number) this.f13664n.getValue()).floatValue());
                break;
            default:
                C10516Y c10516y7 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y7, "$this$graphicsLayer");
                float floatValue6 = ((Number) this.f13664n.getValue()).floatValue();
                if (floatValue6 <= 0.02f || Build.VERSION.SDK_INT < 31) {
                    c10542r = null;
                } else {
                    float f8 = 10;
                    c10542r = new C10542r(c10516y7.f44640E.mo615b() * f8 * floatValue6, c10516y7.f44640E.mo615b() * f8 * floatValue6, 0);
                }
                c10516y7.m16926h(c10542r);
                break;
        }
        return C0900B.f3255a;
    }
}
