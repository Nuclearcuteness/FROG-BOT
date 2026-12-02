package p228a5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p140Q3.AbstractC3656a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: a5.m */
/* loaded from: classes3.dex */
public final class C5996m implements InterfaceC5045f {

    /* renamed from: n */
    public static final C5996m f23790n = new C5996m(0);

    /* renamed from: o */
    public static final C5996m f23791o = new C5996m(1);

    /* renamed from: p */
    public static final C5996m f23792p = new C5996m(2);

    /* renamed from: q */
    public static final C5996m f23793q = new C5996m(3);

    /* renamed from: r */
    public static final C5996m f23794r = new C5996m(4);

    /* renamed from: s */
    public static final C5996m f23795s = new C5996m(5);

    /* renamed from: t */
    public static final C5996m f23796t = new C5996m(6);

    /* renamed from: u */
    public static final C5996m f23797u = new C5996m(7);

    /* renamed from: m */
    public final /* synthetic */ int f23798m;

    public /* synthetic */ C5996m(int i8) {
        this.f23798m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f23798m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Keep waiting", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Retry", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 6, 0, 131070);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Retry", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 6, 0, 131070);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC5927D0.m9811a("Nothing watched yet", c5155q4, 6);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC5927D0.m9811a("Choose a list above to show it here", c5155q5, 6);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C11428g m6818y = AbstractC3656a.m6818y();
                    C7735n c7735n = C7735n.f31624m;
                    AbstractC4239F0.m7398b(m6818y, null, AbstractC6079e.m10221l(c7735n, 18), 0L, c5155q6, 432, 8);
                    AbstractC4759u.m7893n(c5155q6, AbstractC6079e.m10225p(c7735n, 6));
                    AbstractC4237E3.m7395b("Edit", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131070);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Next", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q7, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Done", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 6, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
