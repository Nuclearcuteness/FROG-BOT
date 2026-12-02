package p167T4;

import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: T4.a */
/* loaded from: classes3.dex */
public final class C4551a implements InterfaceC5045f {

    /* renamed from: m */
    public static final C4551a f17663m = new C4551a();

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "<this>");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        }
        return C0900B.f3255a;
    }
}
