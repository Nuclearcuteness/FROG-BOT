package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: T4.d */
/* loaded from: classes3.dex */
public final class C4557d implements InterfaceC5044e {

    /* renamed from: n */
    public static final C4557d f17673n = new C4557d(0);

    /* renamed from: o */
    public static final C4557d f17674o = new C4557d(1);

    /* renamed from: m */
    public final /* synthetic */ int f17675m;

    public /* synthetic */ C4557d(int i8) {
        this.f17675m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17675m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
