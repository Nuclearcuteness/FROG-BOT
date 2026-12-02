package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;

/* renamed from: l5.G0 */
/* loaded from: classes3.dex */
public final class C9643G0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40690m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40691n;

    /* renamed from: o */
    public final /* synthetic */ int f40692o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5113U0 f40693p;

    public /* synthetic */ C9643G0(C9181U7 c9181u7, int i8, InterfaceC5113U0 interfaceC5113U0, int i9) {
        this.f40690m = i9;
        this.f40691n = c9181u7;
        this.f40692o = i8;
        this.f40693p = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40690m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC9802X7.m16007t(this.f40692o, 48, c5155q, "Continue listening", (List) this.f40693p.getValue(), this.f40691n);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC9802X7.m15996i(this.f40692o, 3072, c5155q2, "continue", (List) this.f40693p.getValue(), this.f40691n);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
