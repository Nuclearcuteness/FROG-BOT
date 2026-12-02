package p159S4;

import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: S4.a */
/* loaded from: classes.dex */
public final class C4130a implements InterfaceC5045f {

    /* renamed from: n */
    public static final C4130a f15273n = new C4130a(0);

    /* renamed from: o */
    public static final C4130a f15274o = new C4130a(1);

    /* renamed from: m */
    public final /* synthetic */ int f15275m;

    public /* synthetic */ C4130a(int i8) {
        this.f15275m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f15275m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4167m0.m7355l(54, c5155q, "No episode information is available yet.", false);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4167m0.m7355l(54, c5155q2, "Loading episodes…", true);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
