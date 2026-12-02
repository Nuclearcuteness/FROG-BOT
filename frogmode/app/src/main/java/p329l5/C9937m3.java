package p329l5;

import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p320k5.C9203X2;

/* renamed from: l5.m3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9937m3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42452m;

    /* renamed from: n */
    public final /* synthetic */ Object f42453n;

    public /* synthetic */ C9937m3(int i8, Object obj) {
        this.f42452m = i8;
        this.f42453n = obj;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object obj = this.f42453n;
        switch (this.f42452m) {
            case 0:
                return AbstractC5157r.m8564S(((C9203X2) obj).f38789b, C5112U.f20651r);
            default:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5180o0(((EnumC2941u) obj).m5225a());
                return C0900B.f3255a;
        }
    }
}
