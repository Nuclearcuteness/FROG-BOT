package p300i5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p359p0.C10548x;
import p399u.InterfaceC11202y;

/* renamed from: i5.s */
/* loaded from: classes3.dex */
public final class C8220s implements InterfaceC5045f {

    /* renamed from: n */
    public static final C8220s f35211n = new C8220s(0);

    /* renamed from: o */
    public static final C8220s f35212o = new C8220s(1);

    /* renamed from: p */
    public static final C8220s f35213p = new C8220s(2);

    /* renamed from: q */
    public static final C8220s f35214q = new C8220s(3);

    /* renamed from: r */
    public static final C8220s f35215r = new C8220s(4);

    /* renamed from: s */
    public static final C8220s f35216s = new C8220s(5);

    /* renamed from: m */
    public final /* synthetic */ int f35217m;

    public /* synthetic */ C8220s(int i8) {
        this.f35217m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f35217m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                AbstractC4237E3.m7395b("Screen locked", AbstractC6075a.m10198i(AbstractC6065a.m10176b(C7735n.f31624m, C10548x.m17061c(0.6f, C10548x.f44714b), AbstractC1523g.f5359a), 14, 7), C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q, 390, 0, 65528);
                break;
            case 1:
                InterfaceC0267y0 interfaceC0267y0 = (InterfaceC0267y0) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC0267y0, "$this$PlayerSliderRow");
                if ((intValue & 6) == 0) {
                    intValue |= c5155q2.m8520g(interfaceC0267y0) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC8134j3.m13762b(48, null, c5155q2, interfaceC0267y0.mo536a(C7735n.f31624m, 1.0f, true), true);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4759u.m7893n(c5155q3, AbstractC6079e.m10216g(C7735n.f31624m, 28));
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Close", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 6, 0, 131070);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue4 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Open in web player", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4759u.m7893n(c5155q6, AbstractC6079e.m10216g(C7735n.f31624m, 24));
                }
                break;
        }
        return C0900B.f3255a;
    }
}
