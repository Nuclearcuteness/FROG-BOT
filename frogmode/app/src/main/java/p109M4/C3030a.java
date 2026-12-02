package p109M4;

import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: M4.a */
/* loaded from: classes3.dex */
public final class C3030a implements InterfaceC5045f {

    /* renamed from: m */
    public static final C3030a f10933m = new C3030a();

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b("Remove", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 6, 0, 131070);
        }
        return C0900B.f3255a;
    }
}
