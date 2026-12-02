package p184V4;

import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p066H4.C1453f;
import p186V6.InterfaceC5040a;
import p239b5.C6349A0;
import p239b5.C6421x;
import p239b5.C6425z;

/* renamed from: V4.l1 */
/* loaded from: classes3.dex */
public final class C4994l1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f20182m;

    /* renamed from: n */
    public final /* synthetic */ Object f20183n;

    public /* synthetic */ C4994l1(int i8, Object obj) {
        this.f20182m = i8;
        this.f20183n = obj;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f20183n;
        switch (this.f20182m) {
            case 0:
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1861r(((C0799B) obj).f2861a, true);
                break;
            default:
                C6349A0 c6349a0 = C6349A0.f25652a;
                C6349A0.m10962d(new C6421x(((C1453f) obj).f5078a, C6425z.f25928a));
                break;
        }
        return c0900b;
    }
}
