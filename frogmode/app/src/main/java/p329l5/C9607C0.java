package p329l5;

import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;

/* renamed from: l5.C0 */
/* loaded from: classes3.dex */
public final class C9607C0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40496m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40497n;

    /* renamed from: o */
    public final /* synthetic */ boolean f40498o;

    public /* synthetic */ C9607C0(C9181U7 c9181u7, boolean z8, int i8) {
        this.f40496m = i8;
        this.f40497n = c9181u7;
        this.f40498o = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40496m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC9802X7.m15994g(this.f40497n, this.f40498o, c5155q, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    boolean z8 = this.f40498o;
                    C9181U7 c9181u7 = this.f40497n;
                    AbstractC9761T2.m15922k(c9181u7, z8 ? "Downloaded audio" : c9181u7.f38639a == EnumC9062H4.f37943x ? "Music" : "Audiobook", null, c5155q2, 0, 4);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC9802X7.m15994g(this.f40497n, this.f40498o, c5155q3, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
