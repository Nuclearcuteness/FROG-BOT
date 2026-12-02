package p239b5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: b5.i */
/* loaded from: classes3.dex */
public final class C6391i implements InterfaceC5044e {

    /* renamed from: n */
    public static final C6391i f25811n = new C6391i(0);

    /* renamed from: o */
    public static final C6391i f25812o = new C6391i(1);

    /* renamed from: m */
    public final /* synthetic */ int f25813m;

    public /* synthetic */ C6391i(int i8) {
        this.f25813m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f25813m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC6426z0.m10995u(0, c5155q);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.08f, C10548x.f44717e), AbstractC10513V.f44630a), c5155q2, 6);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
