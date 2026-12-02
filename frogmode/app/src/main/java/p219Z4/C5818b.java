package p219Z4;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p180V0.C4871t;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: Z4.b */
/* loaded from: classes3.dex */
public final class C5818b implements InterfaceC5045f {

    /* renamed from: n */
    public static final C5818b f22965n = new C5818b(0);

    /* renamed from: o */
    public static final C5818b f22966o = new C5818b(1);

    /* renamed from: p */
    public static final C5818b f22967p = new C5818b(2);

    /* renamed from: q */
    public static final C5818b f22968q = new C5818b(3);

    /* renamed from: r */
    public static final C5818b f22969r = new C5818b(4);

    /* renamed from: s */
    public static final C5818b f22970s = new C5818b(5);

    /* renamed from: m */
    public final /* synthetic */ int f22971m;

    public /* synthetic */ C5818b(int i8) {
        this.f22971m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f22971m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Done", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Stop", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 6, 0, 131070);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Close", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 6, 0, 131070);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b("They match", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 196614, 0, 131038);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Try again", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131070);
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Connect", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
